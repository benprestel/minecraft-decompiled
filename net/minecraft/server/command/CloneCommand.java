/*     */ package net.minecraft.server.command;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.builder.ArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.util.Deque;
/*     */ import java.util.List;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.pattern.CachedBlockPosition;
/*     */ import net.minecraft.command.ArgumentGetter;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.command.argument.BlockPosArgumentType;
/*     */ import net.minecraft.command.argument.BlockPredicateArgumentType;
/*     */ import net.minecraft.command.argument.DimensionArgumentType;
/*     */ import net.minecraft.component.ComponentMap;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.storage.NbtWriteView;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.ErrorReporter;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.WorldView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class CloneCommand {
/*  41 */   private static final Logger LOGGER = LogUtils.getLogger(); private static final SimpleCommandExceptionType OVERLAP_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.clone.overlap")); private static final Dynamic2CommandExceptionType TOO_BIG_EXCEPTION; private static final SimpleCommandExceptionType FAILED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.clone.failed")); public static final Predicate<CachedBlockPosition> IS_AIR_PREDICATE; static { TOO_BIG_EXCEPTION = new Dynamic2CommandExceptionType((maxCount, count) -> Text.stringifiedTranslatable("commands.clone.toobig", new Object[] { maxCount, count })); }
/*     */   
/*     */   static {
/*  44 */     IS_AIR_PREDICATE = (pos -> !pos.getBlockState().isAir());
/*     */   }
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess commandRegistryAccess) {
/*  47 */     dispatcher.register(
/*  48 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("clone")
/*  49 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*  50 */         .then(createSourceArgs(commandRegistryAccess, context -> ((ServerCommandSource)context.getSource()).getWorld())))
/*  51 */         .then(
/*  52 */           CommandManager.literal("from")
/*  53 */           .then(
/*  54 */             CommandManager.<T>argument("sourceDimension", (ArgumentType<T>)DimensionArgumentType.dimension())
/*  55 */             .then(createSourceArgs(commandRegistryAccess, context -> DimensionArgumentType.getDimensionArgument(context, "sourceDimension"))))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static ArgumentBuilder<ServerCommandSource, ?> createSourceArgs(CommandRegistryAccess commandRegistryAccess, ArgumentGetter<CommandContext<ServerCommandSource>, ServerWorld> worldGetter) {
/*  64 */     return CommandManager.<T>argument("begin", (ArgumentType<T>)BlockPosArgumentType.blockPos())
/*  65 */       .then((
/*  66 */         (RequiredArgumentBuilder)CommandManager.<T>argument("end", (ArgumentType<T>)BlockPosArgumentType.blockPos())
/*  67 */         .then(createDestinationArgs(commandRegistryAccess, worldGetter, context -> ((ServerCommandSource)context.getSource()).getWorld())))
/*  68 */         .then(
/*  69 */           CommandManager.literal("to")
/*  70 */           .then(
/*  71 */             CommandManager.<T>argument("targetDimension", (ArgumentType<T>)DimensionArgumentType.dimension())
/*  72 */             .then(createDestinationArgs(commandRegistryAccess, worldGetter, context -> DimensionArgumentType.getDimensionArgument(context, "targetDimension"))))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static DimensionalPos createDimensionalPos(CommandContext<ServerCommandSource> context, ServerWorld world, String name) throws CommandSyntaxException {
/*  79 */     BlockPos blockPos = BlockPosArgumentType.getLoadedBlockPos(context, world, name);
/*  80 */     return new DimensionalPos(world, blockPos);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static ArgumentBuilder<ServerCommandSource, ?> createDestinationArgs(CommandRegistryAccess registries, ArgumentGetter<CommandContext<ServerCommandSource>, ServerWorld> currentWorldGetter, ArgumentGetter<CommandContext<ServerCommandSource>, ServerWorld> targetWorldGetter) {
/*  89 */     ArgumentGetter<CommandContext<ServerCommandSource>, DimensionalPos> argumentGetter = context -> createDimensionalPos(context, (ServerWorld)argumentGetter.apply(context), "begin");
/*     */ 
/*     */     
/*  92 */     ArgumentGetter<CommandContext<ServerCommandSource>, DimensionalPos> argumentGetter2 = context -> createDimensionalPos(context, (ServerWorld)argumentGetter.apply(context), "end");
/*     */ 
/*     */     
/*  95 */     ArgumentGetter<CommandContext<ServerCommandSource>, DimensionalPos> argumentGetter3 = context -> createDimensionalPos(context, (ServerWorld)argumentGetter.apply(context), "destination");
/*     */     
/*  97 */     return appendMode(registries, argumentGetter, argumentGetter2, argumentGetter3, false, (ArgumentBuilder<ServerCommandSource, ?>)CommandManager.argument("destination", (ArgumentType<?>)BlockPosArgumentType.blockPos()))
/*     */ 
/*     */       
/* 100 */       .then(appendMode(registries, argumentGetter, argumentGetter2, argumentGetter3, true, (ArgumentBuilder)CommandManager.literal("strict")));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static ArgumentBuilder<ServerCommandSource, ?> appendMode(CommandRegistryAccess registries, ArgumentGetter<CommandContext<ServerCommandSource>, DimensionalPos> beginPosGetter, ArgumentGetter<CommandContext<ServerCommandSource>, DimensionalPos> endPosGetter, ArgumentGetter<CommandContext<ServerCommandSource>, DimensionalPos> destinationPosGetter, boolean strict, ArgumentBuilder<ServerCommandSource, ?> builder) {
/* 111 */     return builder
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 117 */       .executes(context -> execute((ServerCommandSource)context.getSource(), (DimensionalPos)argumentGetter.apply(context), (DimensionalPos)argumentGetter2.apply(context), (DimensionalPos)argumentGetter3.apply(context), (), Mode.NORMAL, bl))
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 122 */       .then(createModeArgs(beginPosGetter, endPosGetter, destinationPosGetter, context -> (), strict, (ArgumentBuilder)CommandManager.literal("replace")))
/* 123 */       .then(createModeArgs(beginPosGetter, endPosGetter, destinationPosGetter, context -> IS_AIR_PREDICATE, strict, (ArgumentBuilder)CommandManager.literal("masked")))
/* 124 */       .then(
/* 125 */         CommandManager.literal("filtered")
/* 126 */         .then(
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 131 */           createModeArgs(beginPosGetter, endPosGetter, destinationPosGetter, context -> BlockPredicateArgumentType.getBlockPredicate(context, "filter"), strict, 
/*     */             
/* 133 */             (ArgumentBuilder<ServerCommandSource, ?>)CommandManager.argument("filter", (ArgumentType<?>)BlockPredicateArgumentType.blockPredicate(registries)))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static ArgumentBuilder<ServerCommandSource, ?> createModeArgs(ArgumentGetter<CommandContext<ServerCommandSource>, DimensionalPos> beginPosGetter, ArgumentGetter<CommandContext<ServerCommandSource>, DimensionalPos> endPosGetter, ArgumentGetter<CommandContext<ServerCommandSource>, DimensionalPos> destinationPosGetter, ArgumentGetter<CommandContext<ServerCommandSource>, Predicate<CachedBlockPosition>> filterGetter, boolean strict, ArgumentBuilder<ServerCommandSource, ?> builder) {
/* 147 */     return builder
/*     */       
/* 149 */       .executes(context -> execute((ServerCommandSource)context.getSource(), (DimensionalPos)argumentGetter.apply(context), (DimensionalPos)argumentGetter2.apply(context), (DimensionalPos)argumentGetter3.apply(context), (Predicate<CachedBlockPosition>)argumentGetter4.apply(context), Mode.NORMAL, bl))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 158 */       .then(
/* 159 */         CommandManager.literal("force")
/*     */ 
/*     */         
/* 162 */         .executes(context -> execute((ServerCommandSource)context.getSource(), (DimensionalPos)argumentGetter.apply(context), (DimensionalPos)argumentGetter2.apply(context), (DimensionalPos)argumentGetter3.apply(context), (Predicate<CachedBlockPosition>)argumentGetter4.apply(context), Mode.FORCE, bl)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 172 */       .then(
/* 173 */         CommandManager.literal("move")
/*     */ 
/*     */         
/* 176 */         .executes(context -> execute((ServerCommandSource)context.getSource(), (DimensionalPos)argumentGetter.apply(context), (DimensionalPos)argumentGetter2.apply(context), (DimensionalPos)argumentGetter3.apply(context), (Predicate<CachedBlockPosition>)argumentGetter4.apply(context), Mode.MOVE, bl)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 186 */       .then(
/* 187 */         CommandManager.literal("normal")
/*     */ 
/*     */         
/* 190 */         .executes(context -> execute((ServerCommandSource)context.getSource(), (DimensionalPos)argumentGetter.apply(context), (DimensionalPos)argumentGetter2.apply(context), (DimensionalPos)argumentGetter3.apply(context), (Predicate<CachedBlockPosition>)argumentGetter4.apply(context), Mode.NORMAL, bl)));
/*     */   } private static final class DimensionalPos extends Record {
/*     */     private final ServerWorld dimension; private final BlockPos position; DimensionalPos(ServerWorld serverWorld, BlockPos blockPos) {
/*     */       this.dimension = serverWorld;
/*     */       this.position = blockPos;
/*     */     } public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/server/command/CloneCommand$DimensionalPos;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/server/command/CloneCommand$DimensionalPos;
/*     */     }
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/command/CloneCommand$DimensionalPos;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/server/command/CloneCommand$DimensionalPos;
/*     */     }
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/server/command/CloneCommand$DimensionalPos;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/server/command/CloneCommand$DimensionalPos;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     public ServerWorld dimension() {
/*     */       return this.dimension;
/*     */     }
/*     */     public BlockPos position() {
/*     */       return this.position;
/*     */     } }
/*     */   private static int execute(ServerCommandSource source, DimensionalPos begin, DimensionalPos end, DimensionalPos destination, Predicate<CachedBlockPosition> filter, Mode mode, boolean strict) throws CommandSyntaxException {
/* 211 */     BlockPos blockPos = begin.position();
/* 212 */     BlockPos blockPos2 = end.position();
/* 213 */     BlockBox blockBox = BlockBox.create((Vec3i)blockPos, (Vec3i)blockPos2);
/* 214 */     BlockPos blockPos3 = destination.position();
/* 215 */     BlockPos blockPos4 = blockPos3.add(blockBox.getDimensions());
/* 216 */     BlockBox blockBox2 = BlockBox.create((Vec3i)blockPos3, (Vec3i)blockPos4);
/* 217 */     ServerWorld serverWorld = begin.dimension();
/* 218 */     ServerWorld serverWorld2 = destination.dimension();
/* 219 */     if (!mode.allowsOverlap() && serverWorld == serverWorld2 && blockBox2.intersects(blockBox)) {
/* 220 */       throw OVERLAP_EXCEPTION.create();
/*     */     }
/* 222 */     int i = blockBox.getBlockCountX() * blockBox.getBlockCountY() * blockBox.getBlockCountZ();
/* 223 */     int j = source.getWorld().getGameRules().getInt(GameRules.COMMAND_MODIFICATION_BLOCK_LIMIT);
/* 224 */     if (i > j)
/* 225 */       throw TOO_BIG_EXCEPTION.create(Integer.valueOf(j), Integer.valueOf(i)); 
/* 226 */     if (!serverWorld.isRegionLoaded(blockPos, blockPos2) || !serverWorld2.isRegionLoaded(blockPos3, blockPos4))
/* 227 */       throw BlockPosArgumentType.UNLOADED_EXCEPTION.create(); 
/* 228 */     if (serverWorld2.isDebugWorld()) {
/* 229 */       throw FAILED_EXCEPTION.create();
/*     */     }
/* 231 */     List<BlockInfo> list = Lists.newArrayList();
/* 232 */     List<BlockInfo> list2 = Lists.newArrayList();
/* 233 */     List<BlockInfo> list3 = Lists.newArrayList();
/* 234 */     Deque<BlockPos> deque = Lists.newLinkedList();
/* 235 */     int k = 0;
/* 236 */     ErrorReporter.Logging logging = new ErrorReporter.Logging(LOGGER);
/*     */ 
/*     */ 
/*     */     
/* 240 */     try { BlockPos blockPos5 = new BlockPos(blockBox2.getMinX() - blockBox.getMinX(), blockBox2.getMinY() - blockBox.getMinY(), blockBox2.getMinZ() - blockBox.getMinZ());
/*     */       
/*     */       int l;
/* 243 */       for (l = blockBox.getMinZ(); l <= blockBox.getMaxZ(); l++) {
/* 244 */         for (int m = blockBox.getMinY(); m <= blockBox.getMaxY(); m++) {
/* 245 */           for (int n = blockBox.getMinX(); n <= blockBox.getMaxX(); n++) {
/* 246 */             BlockPos blockPos6 = new BlockPos(n, m, l);
/* 247 */             BlockPos blockPos7 = blockPos6.add((Vec3i)blockPos5);
/* 248 */             CachedBlockPosition cachedBlockPosition = new CachedBlockPosition((WorldView)serverWorld, blockPos6, false);
/* 249 */             BlockState blockState = cachedBlockPosition.getBlockState();
/* 250 */             if (filter.test(cachedBlockPosition)) {
/* 251 */               BlockEntity blockEntity = serverWorld.getBlockEntity(blockPos6);
/* 252 */               if (blockEntity != null) {
/* 253 */                 NbtWriteView nbtWriteView = NbtWriteView.create(logging.makeChild(blockEntity.getReporterContext()), (RegistryWrapper.WrapperLookup)source.getRegistryManager());
/* 254 */                 blockEntity.writeComponentlessData((WriteView)nbtWriteView);
/* 255 */                 BlockEntityInfo blockEntityInfo = new BlockEntityInfo(nbtWriteView.getNbt(), blockEntity.getComponents());
/* 256 */                 list2.add(new BlockInfo(blockPos7, blockState, blockEntityInfo, serverWorld2.getBlockState(blockPos7)));
/* 257 */                 deque.addLast(blockPos6);
/* 258 */               } else if (blockState.isOpaqueFullCube() || blockState.isFullCube((BlockView)serverWorld, blockPos6)) {
/*     */ 
/*     */ 
/*     */                 
/* 262 */                 list.add(new BlockInfo(blockPos7, blockState, null, serverWorld2.getBlockState(blockPos7)));
/* 263 */                 deque.addLast(blockPos6);
/*     */               } else {
/*     */                 list3.add(new BlockInfo(blockPos7, blockState, null, serverWorld2.getBlockState(blockPos7))); deque.addFirst(blockPos6);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/* 270 */       }  l = 0x2 | (strict ? 816 : 0);
/* 271 */       if (mode == Mode.MOVE) {
/* 272 */         for (BlockPos blockPos8 : deque) {
/* 273 */           serverWorld.setBlockState(blockPos8, Blocks.BARRIER.getDefaultState(), l | 0x330);
/*     */         }
/*     */         
/* 276 */         int m = strict ? l : 3;
/*     */         
/* 278 */         for (BlockPos blockPos6 : deque) {
/* 279 */           serverWorld.setBlockState(blockPos6, Blocks.AIR.getDefaultState(), m);
/*     */         }
/*     */       } 
/*     */       
/* 283 */       List<BlockInfo> list4 = Lists.newArrayList();
/* 284 */       list4.addAll(list);
/* 285 */       list4.addAll(list2);
/* 286 */       list4.addAll(list3);
/* 287 */       List<BlockInfo> list5 = Lists.reverse(list4);
/*     */       
/* 289 */       for (BlockInfo blockInfo : list5) {
/* 290 */         serverWorld2.setBlockState(blockInfo.pos, Blocks.BARRIER.getDefaultState(), l | 0x330);
/*     */       }
/*     */       
/* 293 */       for (BlockInfo blockInfo : list4) {
/* 294 */         if (serverWorld2.setBlockState(blockInfo.pos, blockInfo.state, l)) {
/* 295 */           k++;
/*     */         }
/*     */       } 
/*     */       
/* 299 */       for (BlockInfo blockInfo : list2) {
/* 300 */         BlockEntity blockEntity2 = serverWorld2.getBlockEntity(blockInfo.pos);
/* 301 */         if (blockInfo.blockEntityInfo != null && blockEntity2 != null) {
/* 302 */           blockEntity2.readComponentlessData(NbtReadView.create(logging.makeChild(blockEntity2.getReporterContext()), (RegistryWrapper.WrapperLookup)serverWorld2.getRegistryManager(), blockInfo.blockEntityInfo.nbt));
/*     */ 
/*     */           
/* 305 */           blockEntity2.setComponents(blockInfo.blockEntityInfo.components);
/* 306 */           blockEntity2.markDirty();
/*     */         } 
/*     */         
/* 309 */         serverWorld2.setBlockState(blockInfo.pos, blockInfo.state, l);
/*     */       } 
/*     */       
/* 312 */       if (!strict) {
/* 313 */         for (BlockInfo blockInfo : list5) {
/* 314 */           serverWorld2.onStateReplacedWithCommands(blockInfo.pos, blockInfo.previousStateAtDestination);
/*     */         }
/*     */       }
/*     */       
/* 318 */       serverWorld2.getBlockTickScheduler().scheduleTicks(serverWorld.getBlockTickScheduler(), blockBox, (Vec3i)blockPos5);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 329 */       logging.close(); } catch (Throwable throwable) { try { logging.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }
/* 330 */      if (k == 0) {
/* 331 */       throw FAILED_EXCEPTION.create();
/*     */     }
/* 333 */     int o = k;
/* 334 */     source.sendFeedback(() -> Text.translatable("commands.clone.success", new Object[] { Integer.valueOf(i) }), true);
/* 335 */     return k;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private enum Mode
/*     */   {
/*     */     FORCE(true),
/*     */     MOVE(true),
/*     */     NORMAL(false);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private final boolean allowsOverlap;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     Mode(boolean allowsOverlap) {
/* 358 */       this.allowsOverlap = allowsOverlap;
/*     */     }
/*     */     
/*     */     public boolean allowsOverlap() {
/* 362 */       return this.allowsOverlap; } } private static final class BlockEntityInfo extends Record { final NbtCompound nbt; final ComponentMap components; BlockEntityInfo(NbtCompound nbtCompound, ComponentMap componentMap) { this.nbt = nbtCompound; this.components = componentMap; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/server/command/CloneCommand$BlockEntityInfo;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #362	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/* 362 */       //   0	7	0	this	Lnet/minecraft/server/command/CloneCommand$BlockEntityInfo; } public NbtCompound nbt() { return this.nbt; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/command/CloneCommand$BlockEntityInfo;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #362	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/server/command/CloneCommand$BlockEntityInfo; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/server/command/CloneCommand$BlockEntityInfo;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #362	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/server/command/CloneCommand$BlockEntityInfo;
/* 362 */       //   0	8	1	object	Ljava/lang/Object; } public ComponentMap components() { return this.components; } } private static final class BlockInfo extends Record { final BlockPos pos; final BlockState state; @Nullable final CloneCommand.BlockEntityInfo blockEntityInfo; final BlockState previousStateAtDestination; BlockInfo(BlockPos pos, BlockState state, @Nullable CloneCommand.BlockEntityInfo blockEntityInfo, BlockState blockState) { this.pos = pos; this.state = state; this.blockEntityInfo = blockEntityInfo; this.previousStateAtDestination = blockState; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/server/command/CloneCommand$BlockInfo;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #362	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/server/command/CloneCommand$BlockInfo; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/command/CloneCommand$BlockInfo;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #362	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/server/command/CloneCommand$BlockInfo; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/server/command/CloneCommand$BlockInfo;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #362	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/server/command/CloneCommand$BlockInfo;
/* 362 */       //   0	8	1	object	Ljava/lang/Object; } public BlockPos pos() { return this.pos; } public BlockState state() { return this.state; } @Nullable public CloneCommand.BlockEntityInfo blockEntityInfo() { return this.blockEntityInfo; } public BlockState previousStateAtDestination() { return this.previousStateAtDestination; }
/*     */      }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\CloneCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */