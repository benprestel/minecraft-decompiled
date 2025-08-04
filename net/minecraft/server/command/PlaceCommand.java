/*     */ package net.minecraft.server.command;
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.arguments.FloatArgumentType;
/*     */ import com.mojang.brigadier.arguments.IntegerArgumentType;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*     */ import java.util.Optional;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.entity.StructureBlockBlockEntity;
/*     */ import net.minecraft.command.CommandSource;
/*     */ import net.minecraft.command.argument.BlockMirrorArgumentType;
/*     */ import net.minecraft.command.argument.BlockPosArgumentType;
/*     */ import net.minecraft.command.argument.BlockRotationArgumentType;
/*     */ import net.minecraft.command.argument.IdentifierArgumentType;
/*     */ import net.minecraft.command.argument.RegistryKeyArgumentType;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.structure.StructurePlacementData;
/*     */ import net.minecraft.structure.StructureStart;
/*     */ import net.minecraft.structure.StructureTemplate;
/*     */ import net.minecraft.structure.StructureTemplateManager;
/*     */ import net.minecraft.structure.pool.StructurePool;
/*     */ import net.minecraft.structure.processor.BlockRotStructureProcessor;
/*     */ import net.minecraft.structure.processor.StructureProcessor;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.math.BlockBox;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ import net.minecraft.world.gen.feature.ConfiguredFeature;
/*     */ import net.minecraft.world.gen.structure.Structure;
/*     */ 
/*     */ public class PlaceCommand {
/*  49 */   private static final SimpleCommandExceptionType FEATURE_FAILED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.place.feature.failed")); private static final SimpleCommandExceptionType JIGSAW_FAILED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.place.jigsaw.failed")); private static final SimpleCommandExceptionType STRUCTURE_FAILED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.place.structure.failed")); private static final DynamicCommandExceptionType TEMPLATE_INVALID_EXCEPTION; private static final SimpleCommandExceptionType TEMPLATE_FAILED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.place.template.failed")); private static final SuggestionProvider<ServerCommandSource> SUGGESTION_PROVIDER; static { SUGGESTION_PROVIDER = ((context, builder) -> { StructureTemplateManager structureTemplateManager = ((ServerCommandSource)context.getSource()).getWorld().getStructureTemplateManager(); return CommandSource.suggestIdentifiers(structureTemplateManager.streamTemplates(), builder); }); } static { TEMPLATE_INVALID_EXCEPTION = new DynamicCommandExceptionType(id -> Text.stringifiedTranslatable("commands.place.template.invalid", new Object[] { id })); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/*  58 */     dispatcher.register(
/*  59 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("place")
/*  60 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*  61 */         .then(
/*  62 */           CommandManager.literal("feature")
/*  63 */           .then((
/*  64 */             (RequiredArgumentBuilder)CommandManager.<T>argument("feature", (ArgumentType<T>)RegistryKeyArgumentType.registryKey(RegistryKeys.CONFIGURED_FEATURE))
/*     */ 
/*     */             
/*  67 */             .executes(context -> executePlaceFeature((ServerCommandSource)context.getSource(), RegistryKeyArgumentType.getConfiguredFeatureEntry(context, "feature"), BlockPos.ofFloored((Position)((ServerCommandSource)context.getSource()).getPosition()))))
/*     */ 
/*     */             
/*  70 */             .then(
/*  71 */               CommandManager.<T>argument("pos", (ArgumentType<T>)BlockPosArgumentType.blockPos())
/*     */ 
/*     */               
/*  74 */               .executes(context -> executePlaceFeature((ServerCommandSource)context.getSource(), RegistryKeyArgumentType.getConfiguredFeatureEntry(context, "feature"), BlockPosArgumentType.getLoadedBlockPos(context, "pos")))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  80 */         .then(
/*  81 */           CommandManager.literal("jigsaw")
/*  82 */           .then(
/*  83 */             CommandManager.<T>argument("pool", (ArgumentType<T>)RegistryKeyArgumentType.registryKey(RegistryKeys.TEMPLATE_POOL))
/*  84 */             .then(
/*  85 */               CommandManager.<T>argument("target", (ArgumentType<T>)IdentifierArgumentType.identifier())
/*  86 */               .then((
/*  87 */                 (RequiredArgumentBuilder)CommandManager.<T>argument("max_depth", (ArgumentType<T>)IntegerArgumentType.integer(1, 20))
/*     */ 
/*     */                 
/*  90 */                 .executes(context -> executePlaceJigsaw((ServerCommandSource)context.getSource(), (RegistryEntry<StructurePool>)RegistryKeyArgumentType.getStructurePoolEntry(context, "pool"), IdentifierArgumentType.getIdentifier(context, "target"), IntegerArgumentType.getInteger(context, "max_depth"), BlockPos.ofFloored((Position)((ServerCommandSource)context.getSource()).getPosition()))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/*  97 */                 .then(
/*  98 */                   CommandManager.<T>argument("position", (ArgumentType<T>)BlockPosArgumentType.blockPos())
/*     */ 
/*     */                   
/* 101 */                   .executes(context -> executePlaceJigsaw((ServerCommandSource)context.getSource(), (RegistryEntry<StructurePool>)RegistryKeyArgumentType.getStructurePoolEntry(context, "pool"), IdentifierArgumentType.getIdentifier(context, "target"), IntegerArgumentType.getInteger(context, "max_depth"), BlockPosArgumentType.getLoadedBlockPos(context, "position")))))))))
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
/* 113 */         .then(
/* 114 */           CommandManager.literal("structure")
/* 115 */           .then((
/* 116 */             (RequiredArgumentBuilder)CommandManager.<T>argument("structure", (ArgumentType<T>)RegistryKeyArgumentType.registryKey(RegistryKeys.STRUCTURE))
/*     */ 
/*     */             
/* 119 */             .executes(context -> executePlaceStructure((ServerCommandSource)context.getSource(), RegistryKeyArgumentType.getStructureEntry(context, "structure"), BlockPos.ofFloored((Position)((ServerCommandSource)context.getSource()).getPosition()))))
/*     */ 
/*     */             
/* 122 */             .then(
/* 123 */               CommandManager.<T>argument("pos", (ArgumentType<T>)BlockPosArgumentType.blockPos())
/*     */ 
/*     */               
/* 126 */               .executes(context -> executePlaceStructure((ServerCommandSource)context.getSource(), RegistryKeyArgumentType.getStructureEntry(context, "structure"), BlockPosArgumentType.getLoadedBlockPos(context, "pos")))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 132 */         .then(
/* 133 */           CommandManager.literal("template")
/* 134 */           .then((
/* 135 */             (RequiredArgumentBuilder)CommandManager.<T>argument("template", (ArgumentType<T>)IdentifierArgumentType.identifier())
/* 136 */             .suggests(SUGGESTION_PROVIDER)
/*     */ 
/*     */             
/* 139 */             .executes(context -> executePlaceTemplate((ServerCommandSource)context.getSource(), IdentifierArgumentType.getIdentifier(context, "template"), BlockPos.ofFloored((Position)((ServerCommandSource)context.getSource()).getPosition()), BlockRotation.NONE, BlockMirror.NONE, 1.0F, 0, false)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 149 */             .then((
/* 150 */               (RequiredArgumentBuilder)CommandManager.<T>argument("pos", (ArgumentType<T>)BlockPosArgumentType.blockPos())
/*     */ 
/*     */               
/* 153 */               .executes(context -> executePlaceTemplate((ServerCommandSource)context.getSource(), IdentifierArgumentType.getIdentifier(context, "template"), BlockPosArgumentType.getLoadedBlockPos(context, "pos"), BlockRotation.NONE, BlockMirror.NONE, 1.0F, 0, false)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 163 */               .then((
/* 164 */                 (RequiredArgumentBuilder)CommandManager.<T>argument("rotation", (ArgumentType<T>)BlockRotationArgumentType.blockRotation())
/*     */ 
/*     */                 
/* 167 */                 .executes(context -> executePlaceTemplate((ServerCommandSource)context.getSource(), IdentifierArgumentType.getIdentifier(context, "template"), BlockPosArgumentType.getLoadedBlockPos(context, "pos"), BlockRotationArgumentType.getBlockRotation(context, "rotation"), BlockMirror.NONE, 1.0F, 0, false)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 177 */                 .then((
/* 178 */                   (RequiredArgumentBuilder)CommandManager.<T>argument("mirror", (ArgumentType<T>)BlockMirrorArgumentType.blockMirror())
/*     */ 
/*     */                   
/* 181 */                   .executes(context -> executePlaceTemplate((ServerCommandSource)context.getSource(), IdentifierArgumentType.getIdentifier(context, "template"), BlockPosArgumentType.getLoadedBlockPos(context, "pos"), BlockRotationArgumentType.getBlockRotation(context, "rotation"), BlockMirrorArgumentType.getBlockMirror(context, "mirror"), 1.0F, 0, false)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                   
/* 191 */                   .then((
/* 192 */                     (RequiredArgumentBuilder)CommandManager.<T>argument("integrity", (ArgumentType<T>)FloatArgumentType.floatArg(0.0F, 1.0F))
/*     */ 
/*     */                     
/* 195 */                     .executes(context -> executePlaceTemplate((ServerCommandSource)context.getSource(), IdentifierArgumentType.getIdentifier(context, "template"), BlockPosArgumentType.getLoadedBlockPos(context, "pos"), BlockRotationArgumentType.getBlockRotation(context, "rotation"), BlockMirrorArgumentType.getBlockMirror(context, "mirror"), FloatArgumentType.getFloat(context, "integrity"), 0, false)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                     
/* 205 */                     .then((
/* 206 */                       (RequiredArgumentBuilder)CommandManager.<T>argument("seed", (ArgumentType<T>)IntegerArgumentType.integer())
/*     */ 
/*     */                       
/* 209 */                       .executes(context -> executePlaceTemplate((ServerCommandSource)context.getSource(), IdentifierArgumentType.getIdentifier(context, "template"), BlockPosArgumentType.getLoadedBlockPos(context, "pos"), BlockRotationArgumentType.getBlockRotation(context, "rotation"), BlockMirrorArgumentType.getBlockMirror(context, "mirror"), FloatArgumentType.getFloat(context, "integrity"), IntegerArgumentType.getInteger(context, "seed"), false)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                       
/* 219 */                       .then(
/* 220 */                         CommandManager.literal("strict")
/*     */ 
/*     */                         
/* 223 */                         .executes(context -> executePlaceTemplate((ServerCommandSource)context.getSource(), IdentifierArgumentType.getIdentifier(context, "template"), BlockPosArgumentType.getLoadedBlockPos(context, "pos"), BlockRotationArgumentType.getBlockRotation(context, "rotation"), BlockMirrorArgumentType.getBlockMirror(context, "mirror"), FloatArgumentType.getFloat(context, "integrity"), IntegerArgumentType.getInteger(context, "seed"), true)))))))))));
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
/*     */ 
/*     */ 
/*     */   
/*     */   public static int executePlaceFeature(ServerCommandSource source, RegistryEntry.Reference<ConfiguredFeature<?, ?>> feature, BlockPos pos) throws CommandSyntaxException {
/* 245 */     ServerWorld serverWorld = source.getWorld();
/* 246 */     ConfiguredFeature<?, ?> configuredFeature = (ConfiguredFeature<?, ?>)feature.value();
/* 247 */     ChunkPos chunkPos = new ChunkPos(pos);
/* 248 */     throwOnUnloadedPos(serverWorld, new ChunkPos(chunkPos.x - 1, chunkPos.z - 1), new ChunkPos(chunkPos.x + 1, chunkPos.z + 1));
/* 249 */     if (!configuredFeature.generate((StructureWorldAccess)serverWorld, serverWorld.getChunkManager().getChunkGenerator(), serverWorld.getRandom(), pos)) {
/* 250 */       throw FEATURE_FAILED_EXCEPTION.create();
/*     */     }
/* 252 */     String string = feature.registryKey().getValue().toString();
/* 253 */     source.sendFeedback(() -> Text.translatable("commands.place.feature.success", new Object[] { string, Integer.valueOf(blockPos.getX()), Integer.valueOf(blockPos.getY()), Integer.valueOf(blockPos.getZ()) }), true);
/* 254 */     return 1;
/*     */   }
/*     */ 
/*     */   
/*     */   public static int executePlaceJigsaw(ServerCommandSource source, RegistryEntry<StructurePool> structurePool, Identifier id, int maxDepth, BlockPos pos) throws CommandSyntaxException {
/* 259 */     ServerWorld serverWorld = source.getWorld();
/* 260 */     ChunkPos chunkPos = new ChunkPos(pos);
/* 261 */     throwOnUnloadedPos(serverWorld, chunkPos, chunkPos);
/* 262 */     if (!StructurePoolBasedGenerator.generate(serverWorld, structurePool, id, maxDepth, pos, false)) {
/* 263 */       throw JIGSAW_FAILED_EXCEPTION.create();
/*     */     }
/* 265 */     source.sendFeedback(() -> Text.translatable("commands.place.jigsaw.success", new Object[] { Integer.valueOf(blockPos.getX()), Integer.valueOf(blockPos.getY()), Integer.valueOf(blockPos.getZ()) }), true);
/* 266 */     return 1;
/*     */   }
/*     */ 
/*     */   
/*     */   public static int executePlaceStructure(ServerCommandSource source, RegistryEntry.Reference<Structure> structure, BlockPos pos) throws CommandSyntaxException {
/* 271 */     ServerWorld serverWorld = source.getWorld();
/* 272 */     Structure structure2 = (Structure)structure.value();
/* 273 */     ChunkGenerator chunkGenerator = serverWorld.getChunkManager().getChunkGenerator();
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
/* 286 */     StructureStart structureStart = structure2.createStructureStart((RegistryEntry)structure, serverWorld.getRegistryKey(), source.getRegistryManager(), chunkGenerator, chunkGenerator.getBiomeSource(), serverWorld.getChunkManager().getNoiseConfig(), serverWorld.getStructureTemplateManager(), serverWorld.getSeed(), new ChunkPos(pos), 0, (HeightLimitView)serverWorld, biome -> true);
/*     */     
/* 288 */     if (!structureStart.hasChildren()) {
/* 289 */       throw STRUCTURE_FAILED_EXCEPTION.create();
/*     */     }
/* 291 */     BlockBox blockBox = structureStart.getBoundingBox();
/* 292 */     ChunkPos chunkPos = new ChunkPos(ChunkSectionPos.getSectionCoord(blockBox.getMinX()), ChunkSectionPos.getSectionCoord(blockBox.getMinZ()));
/* 293 */     ChunkPos chunkPos2 = new ChunkPos(ChunkSectionPos.getSectionCoord(blockBox.getMaxX()), ChunkSectionPos.getSectionCoord(blockBox.getMaxZ()));
/* 294 */     throwOnUnloadedPos(serverWorld, chunkPos, chunkPos2);
/* 295 */     ChunkPos.stream(chunkPos, chunkPos2).forEach(chunkPos -> structureStart.place((StructureWorldAccess)serverWorld, serverWorld.getStructureAccessor(), chunkGenerator, serverWorld.getRandom(), new BlockBox(chunkPos.getStartX(), serverWorld.getBottomY(), chunkPos.getStartZ(), chunkPos.getEndX(), serverWorld.getTopYInclusive() + 1, chunkPos.getEndZ()), chunkPos));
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
/* 308 */     String string = structure.registryKey().getValue().toString();
/* 309 */     source.sendFeedback(() -> Text.translatable("commands.place.structure.success", new Object[] { string, Integer.valueOf(blockPos.getX()), Integer.valueOf(blockPos.getY()), Integer.valueOf(blockPos.getZ()) }), true);
/* 310 */     return 1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static int executePlaceTemplate(ServerCommandSource source, Identifier id, BlockPos pos, BlockRotation rotation, BlockMirror mirror, float integrity, int seed, boolean strict) throws CommandSyntaxException {
/*     */     Optional<StructureTemplate> optional;
/* 317 */     ServerWorld serverWorld = source.getWorld();
/* 318 */     StructureTemplateManager structureTemplateManager = serverWorld.getStructureTemplateManager();
/*     */ 
/*     */     
/*     */     try {
/* 322 */       optional = structureTemplateManager.getTemplate(id);
/* 323 */     } catch (InvalidIdentifierException invalidIdentifierException) {
/* 324 */       throw TEMPLATE_INVALID_EXCEPTION.create(id);
/*     */     } 
/*     */     
/* 327 */     if (optional.isEmpty()) {
/* 328 */       throw TEMPLATE_INVALID_EXCEPTION.create(id);
/*     */     }
/* 330 */     StructureTemplate structureTemplate = optional.get();
/* 331 */     throwOnUnloadedPos(serverWorld, new ChunkPos(pos), new ChunkPos(pos.add(structureTemplate.getSize())));
/* 332 */     StructurePlacementData structurePlacementData = (new StructurePlacementData()).setMirror(mirror).setRotation(rotation).setUpdateNeighbors(strict);
/* 333 */     if (integrity < 1.0F) {
/* 334 */       structurePlacementData.clearProcessors().addProcessor((StructureProcessor)new BlockRotStructureProcessor(integrity)).setRandom(StructureBlockBlockEntity.createRandom(seed));
/*     */     }
/*     */     
/* 337 */     boolean bl = structureTemplate.place((ServerWorldAccess)serverWorld, pos, pos, structurePlacementData, StructureBlockBlockEntity.createRandom(seed), 0x2 | (strict ? 816 : 0));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 345 */     if (!bl) {
/* 346 */       throw TEMPLATE_FAILED_EXCEPTION.create();
/*     */     }
/* 348 */     source.sendFeedback(() -> Text.translatable("commands.place.template.success", new Object[] { Text.of(identifier), Integer.valueOf(blockPos.getX()), Integer.valueOf(blockPos.getY()), Integer.valueOf(blockPos.getZ()) }), true);
/* 349 */     return 1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void throwOnUnloadedPos(ServerWorld world, ChunkPos pos1, ChunkPos pos2) throws CommandSyntaxException {
/* 355 */     if (ChunkPos.stream(pos1, pos2).filter(pos -> !serverWorld.isPosLoaded(pos.getStartPos())).findAny().isPresent())
/* 356 */       throw BlockPosArgumentType.UNLOADED_EXCEPTION.create(); 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\PlaceCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */