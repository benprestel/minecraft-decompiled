/*     */ package net.minecraft.server.command;
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.builder.ArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.pattern.CachedBlockPosition;
/*     */ import net.minecraft.command.ArgumentGetter;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.command.argument.BlockPosArgumentType;
/*     */ import net.minecraft.command.argument.BlockPredicateArgumentType;
/*     */ import net.minecraft.command.argument.BlockStateArgument;
/*     */ import net.minecraft.command.argument.BlockStateArgumentType;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.WorldView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class FillCommand {
/*  32 */   static final BlockStateArgument AIR_BLOCK_ARGUMENT = new BlockStateArgument(Blocks.AIR.getDefaultState(), Collections.emptySet(), null); private static final Dynamic2CommandExceptionType TOO_BIG_EXCEPTION; private static final SimpleCommandExceptionType FAILED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.fill.failed")); static { TOO_BIG_EXCEPTION = new Dynamic2CommandExceptionType((maxCount, count) -> Text.stringifiedTranslatable("commands.fill.toobig", new Object[] { maxCount, count })); }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess commandRegistryAccess) {
/*  38 */     dispatcher.register(
/*  39 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("fill")
/*  40 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*  41 */         .then(
/*  42 */           CommandManager.<T>argument("from", (ArgumentType<T>)BlockPosArgumentType.blockPos())
/*  43 */           .then(
/*  44 */             CommandManager.<T>argument("to", (ArgumentType<T>)BlockPosArgumentType.blockPos())
/*  45 */             .then(
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/*  52 */               buildModeTree(commandRegistryAccess, (ArgumentBuilder<ServerCommandSource, ?>)CommandManager.argument("block", (ArgumentType<?>)BlockStateArgumentType.blockState(commandRegistryAccess)), context -> BlockPosArgumentType.getLoadedBlockPos(context, "from"), context -> BlockPosArgumentType.getLoadedBlockPos(context, "to"), context -> BlockStateArgumentType.getBlockState(context, "block"), context -> null)
/*     */               
/*  54 */               .then((
/*  55 */                 (LiteralArgumentBuilder)CommandManager.literal("replace")
/*     */ 
/*     */                 
/*  58 */                 .executes(context -> execute((ServerCommandSource)context.getSource(), BlockBox.create((Vec3i)BlockPosArgumentType.getLoadedBlockPos(context, "from"), (Vec3i)BlockPosArgumentType.getLoadedBlockPos(context, "to")), BlockStateArgumentType.getBlockState(context, "block"), Mode.REPLACE, null, false)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/*  66 */                 .then(
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                   
/*  73 */                   buildModeTree(commandRegistryAccess, (ArgumentBuilder<ServerCommandSource, ?>)CommandManager.argument("filter", (ArgumentType<?>)BlockPredicateArgumentType.blockPredicate(commandRegistryAccess)), context -> BlockPosArgumentType.getLoadedBlockPos(context, "from"), context -> BlockPosArgumentType.getLoadedBlockPos(context, "to"), context -> BlockStateArgumentType.getBlockState(context, "block"), context -> BlockPredicateArgumentType.getBlockPredicate(context, "filter"))))
/*     */ 
/*     */ 
/*     */               
/*  77 */               .then(
/*  78 */                 CommandManager.literal("keep")
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/*  85 */                 .executes(context -> execute((ServerCommandSource)context.getSource(), BlockBox.create((Vec3i)BlockPosArgumentType.getLoadedBlockPos(context, "from"), (Vec3i)BlockPosArgumentType.getLoadedBlockPos(context, "to")), BlockStateArgumentType.getBlockState(context, "block"), Mode.REPLACE, (), false)))))));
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static ArgumentBuilder<ServerCommandSource, ?> buildModeTree(CommandRegistryAccess registries, ArgumentBuilder<ServerCommandSource, ?> argumentBuilder, ArgumentGetter<CommandContext<ServerCommandSource>, BlockPos> from, ArgumentGetter<CommandContext<ServerCommandSource>, BlockPos> to, ArgumentGetter<CommandContext<ServerCommandSource>, BlockStateArgument> state, OptionalArgumentResolver<CommandContext<ServerCommandSource>, Predicate<CachedBlockPosition>> filter) {
/* 104 */     return argumentBuilder
/*     */       
/* 106 */       .executes(context -> execute((ServerCommandSource)context.getSource(), BlockBox.create((Vec3i)argumentGetter.apply(context), (Vec3i)argumentGetter2.apply(context)), (BlockStateArgument)argumentGetter3.apply(context), Mode.REPLACE, optionalArgumentResolver.apply(context), false))
/*     */ 
/*     */       
/* 109 */       .then(
/* 110 */         CommandManager.literal("outline")
/*     */ 
/*     */         
/* 113 */         .executes(context -> execute((ServerCommandSource)context.getSource(), BlockBox.create((Vec3i)argumentGetter.apply(context), (Vec3i)argumentGetter2.apply(context)), (BlockStateArgument)argumentGetter3.apply(context), Mode.OUTLINE, optionalArgumentResolver.apply(context), false)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 122 */       .then(
/* 123 */         CommandManager.literal("hollow")
/*     */ 
/*     */         
/* 126 */         .executes(context -> execute((ServerCommandSource)context.getSource(), BlockBox.create((Vec3i)argumentGetter.apply(context), (Vec3i)argumentGetter2.apply(context)), (BlockStateArgument)argumentGetter3.apply(context), Mode.HOLLOW, optionalArgumentResolver.apply(context), false)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 135 */       .then(
/* 136 */         CommandManager.literal("destroy")
/*     */ 
/*     */         
/* 139 */         .executes(context -> execute((ServerCommandSource)context.getSource(), BlockBox.create((Vec3i)argumentGetter.apply(context), (Vec3i)argumentGetter2.apply(context)), (BlockStateArgument)argumentGetter3.apply(context), Mode.DESTROY, optionalArgumentResolver.apply(context), false)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 148 */       .then(
/* 149 */         CommandManager.literal("strict")
/*     */ 
/*     */         
/* 152 */         .executes(context -> execute((ServerCommandSource)context.getSource(), BlockBox.create((Vec3i)argumentGetter.apply(context), (Vec3i)argumentGetter2.apply(context)), (BlockStateArgument)argumentGetter3.apply(context), Mode.REPLACE, optionalArgumentResolver.apply(context), true)));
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
/*     */   private static int execute(ServerCommandSource source, BlockBox range, BlockStateArgument block, Mode mode, @Nullable Predicate<CachedBlockPosition> filter, boolean strict) throws CommandSyntaxException {
/* 166 */     int i = range.getBlockCountX() * range.getBlockCountY() * range.getBlockCountZ();
/* 167 */     int j = source.getWorld().getGameRules().getInt(GameRules.COMMAND_MODIFICATION_BLOCK_LIMIT);
/* 168 */     if (i > j) {
/* 169 */       throw TOO_BIG_EXCEPTION.create(Integer.valueOf(j), Integer.valueOf(i));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 174 */     List<Replaced> list = Lists.newArrayList();
/* 175 */     ServerWorld serverWorld = source.getWorld();
/* 176 */     if (serverWorld.isDebugWorld()) {
/* 177 */       throw FAILED_EXCEPTION.create();
/*     */     }
/* 179 */     int k = 0;
/*     */     
/* 181 */     for (BlockPos blockPos : BlockPos.iterate(range.getMinX(), range.getMinY(), range.getMinZ(), range.getMaxX(), range.getMaxY(), range.getMaxZ())) {
/* 182 */       if (filter != null && !filter.test(new CachedBlockPosition((WorldView)serverWorld, blockPos, true)))
/* 183 */         continue;  BlockState blockState = serverWorld.getBlockState(blockPos);
/* 184 */       boolean bl = false;
/* 185 */       if (mode.postProcessor.affect(serverWorld, blockPos)) {
/* 186 */         bl = true;
/*     */       }
/*     */       
/* 189 */       BlockStateArgument blockStateArgument = mode.filter.filter(range, blockPos, block, serverWorld);
/* 190 */       if (blockStateArgument == null) {
/* 191 */         if (bl)
/* 192 */           k++;  continue;
/*     */       } 
/* 194 */       if (!blockStateArgument.setBlockState(serverWorld, blockPos, 0x2 | (strict ? 816 : 256))) {
/*     */ 
/*     */         
/* 197 */         if (bl)
/* 198 */           k++; 
/*     */         continue;
/*     */       } 
/* 201 */       if (!strict) {
/* 202 */         list.add(new Replaced(blockPos.toImmutable(), blockState));
/*     */       }
/*     */       
/* 205 */       k++;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 210 */     for (Replaced replaced : list) {
/* 211 */       serverWorld.onStateReplacedWithCommands(replaced.pos, replaced.oldState);
/*     */     }
/*     */     
/* 214 */     if (k == 0) {
/* 215 */       throw FAILED_EXCEPTION.create();
/*     */     }
/* 217 */     int l = k;
/* 218 */     source.sendFeedback(() -> Text.translatable("commands.fill.success", new Object[] { Integer.valueOf(i) }), true);
/* 219 */     return k;
/*     */   }
/*     */   @FunctionalInterface
/*     */   public static interface Filter { public static final Filter IDENTITY;
/*     */     @Nullable
/*     */     BlockStateArgument filter(BlockBox param1BlockBox, BlockPos param1BlockPos, BlockStateArgument param1BlockStateArgument, ServerWorld param1ServerWorld);
/*     */     
/*     */     static {
/* 227 */       IDENTITY = ((box, pos, block, world) -> block);
/*     */     } }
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private enum Mode
/*     */   {
/* 257 */     REPLACE((String)FillCommand.PostProcessor.EMPTY, FillCommand.Filter.IDENTITY), OUTLINE((String)FillCommand.PostProcessor.EMPTY, FillCommand.Filter.IDENTITY), HOLLOW((String)FillCommand.PostProcessor.EMPTY, FillCommand.Filter.IDENTITY), DESTROY((String)FillCommand.PostProcessor.EMPTY, FillCommand.Filter.IDENTITY); public final FillCommand.Filter filter; static { OUTLINE = new Mode("OUTLINE", 1, FillCommand.PostProcessor.EMPTY, (range, pos, block, world) -> (pos.getX() == range.getMinX() || pos.getX() == range.getMaxX() || pos.getY() == range.getMinY() || pos.getY() == range.getMaxY() || pos.getZ() == range.getMinZ() || pos.getZ() == range.getMaxZ()) ? block : null); HOLLOW = new Mode("HOLLOW", 2, FillCommand.PostProcessor.EMPTY, (range, pos, block, world) -> (pos.getX() == range.getMinX() || pos.getX() == range.getMaxX() || pos.getY() == range.getMinY() || pos.getY() == range.getMaxY() || pos.getZ() == range.getMinZ() || pos.getZ() == range.getMaxZ()) ? block : FillCommand.AIR_BLOCK_ARGUMENT); DESTROY = new Mode("DESTROY", 3, (world, pos) -> world.breakBlock(pos, true), FillCommand.Filter.IDENTITY); }
/*     */ 
/*     */     
/*     */     public final FillCommand.PostProcessor postProcessor;
/*     */     
/*     */     Mode(FillCommand.PostProcessor postProcessor, FillCommand.Filter filter) {
/* 263 */       this.postProcessor = postProcessor;
/* 264 */       this.filter = filter;
/*     */     }
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface PostProcessor {
/*     */     public static final PostProcessor EMPTY = (world, pos) -> false;
/*     */     
/*     */     boolean affect(ServerWorld param1ServerWorld, BlockPos param1BlockPos);
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   private static interface OptionalArgumentResolver<T, R> {
/*     */     @Nullable
/*     */     R apply(T param1T) throws CommandSyntaxException;
/*     */   }
/*     */   
/*     */   static final class Replaced extends Record {
/*     */     final BlockPos pos;
/*     */     final BlockState oldState;
/*     */     
/*     */     Replaced(BlockPos blockPos, BlockState blockState) {
/*     */       this.pos = blockPos;
/*     */       this.oldState = blockState;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/server/command/FillCommand$Replaced;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/server/command/FillCommand$Replaced;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/command/FillCommand$Replaced;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/server/command/FillCommand$Replaced;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/server/command/FillCommand$Replaced;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/server/command/FillCommand$Replaced;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public BlockPos pos() {
/*     */       return this.pos;
/*     */     }
/*     */     
/*     */     public BlockState oldState() {
/*     */       return this.oldState;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\FillCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */