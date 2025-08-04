/*     */ package net.minecraft.world.chunk;
/*     */ import java.util.EnumSet;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.server.world.ServerLightingProvider;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.storage.NbtReadView;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.util.ErrorReporter;
/*     */ import net.minecraft.util.collection.BoundedRegionArray;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.world.ChunkRegion;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.chunk.light.LightingProvider;
/*     */ import net.minecraft.world.gen.chunk.Blender;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class ChunkGenerating {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   
/*     */   private static boolean isLightOn(Chunk chunk) {
/*  24 */     return (chunk.getStatus().isAtLeast(ChunkStatus.LIGHT) && chunk.isLightOn());
/*     */   }
/*     */   
/*     */   static CompletableFuture<Chunk> noop(ChunkGenerationContext context, ChunkGenerationStep step, BoundedRegionArray<AbstractChunkHolder> chunks, Chunk chunk) {
/*  28 */     return CompletableFuture.completedFuture(chunk);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static CompletableFuture<Chunk> generateStructures(ChunkGenerationContext context, ChunkGenerationStep step, BoundedRegionArray<AbstractChunkHolder> chunks, Chunk chunk) {
/*  34 */     ServerWorld serverWorld = context.world();
/*  35 */     if (serverWorld.getServer().getSaveProperties().getGeneratorOptions().shouldGenerateStructures()) {
/*  36 */       context.generator().setStructureStarts(serverWorld.getRegistryManager(), serverWorld.getChunkManager().getStructurePlacementCalculator(), serverWorld.getStructureAccessor(), chunk, context.structureManager(), serverWorld.getRegistryKey());
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  47 */     serverWorld.cacheStructures(chunk);
/*  48 */     return CompletableFuture.completedFuture(chunk);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static CompletableFuture<Chunk> loadStructures(ChunkGenerationContext context, ChunkGenerationStep step, BoundedRegionArray<AbstractChunkHolder> chunks, Chunk chunk) {
/*  54 */     context.world().cacheStructures(chunk);
/*  55 */     return CompletableFuture.completedFuture(chunk);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static CompletableFuture<Chunk> generateStructureReferences(ChunkGenerationContext context, ChunkGenerationStep step, BoundedRegionArray<AbstractChunkHolder> chunks, Chunk chunk) {
/*  61 */     ServerWorld serverWorld = context.world();
/*  62 */     ChunkRegion chunkRegion = new ChunkRegion(serverWorld, chunks, step, chunk);
/*  63 */     context.generator().addStructureReferences((StructureWorldAccess)chunkRegion, serverWorld.getStructureAccessor().forRegion(chunkRegion), chunk);
/*  64 */     return CompletableFuture.completedFuture(chunk);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static CompletableFuture<Chunk> populateBiomes(ChunkGenerationContext context, ChunkGenerationStep step, BoundedRegionArray<AbstractChunkHolder> chunks, Chunk chunk) {
/*  70 */     ServerWorld serverWorld = context.world();
/*  71 */     ChunkRegion chunkRegion = new ChunkRegion(serverWorld, chunks, step, chunk);
/*  72 */     return context.generator().populateBiomes(serverWorld.getChunkManager().getNoiseConfig(), Blender.getBlender(chunkRegion), serverWorld.getStructureAccessor().forRegion(chunkRegion), chunk);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static CompletableFuture<Chunk> populateNoise(ChunkGenerationContext context, ChunkGenerationStep step, BoundedRegionArray<AbstractChunkHolder> chunks, Chunk chunk) {
/*  81 */     ServerWorld serverWorld = context.world();
/*  82 */     ChunkRegion chunkRegion = new ChunkRegion(serverWorld, chunks, step, chunk);
/*  83 */     return context.generator().populateNoise(Blender.getBlender(chunkRegion), serverWorld.getChunkManager().getNoiseConfig(), serverWorld.getStructureAccessor().forRegion(chunkRegion), chunk).thenApply(populated -> {
/*     */           if (populated instanceof ProtoChunk) {
/*     */             ProtoChunk protoChunk = (ProtoChunk)populated;
/*     */             BelowZeroRetrogen belowZeroRetrogen = protoChunk.getBelowZeroRetrogen();
/*     */             if (belowZeroRetrogen != null) {
/*     */               BelowZeroRetrogen.replaceOldBedrock(protoChunk);
/*     */               if (belowZeroRetrogen.hasMissingBedrock()) {
/*     */                 belowZeroRetrogen.fillColumnsWithAirIfMissingBedrock(protoChunk);
/*     */               }
/*     */             } 
/*     */           } 
/*     */           return populated;
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static CompletableFuture<Chunk> buildSurface(ChunkGenerationContext context, ChunkGenerationStep step, BoundedRegionArray<AbstractChunkHolder> chunks, Chunk chunk) {
/* 105 */     ServerWorld serverWorld = context.world();
/* 106 */     ChunkRegion chunkRegion = new ChunkRegion(serverWorld, chunks, step, chunk);
/* 107 */     context.generator().buildSurface(chunkRegion, serverWorld.getStructureAccessor().forRegion(chunkRegion), serverWorld.getChunkManager().getNoiseConfig(), chunk);
/*     */     
/* 109 */     return CompletableFuture.completedFuture(chunk);
/*     */   }
/*     */   
/*     */   static CompletableFuture<Chunk> carve(ChunkGenerationContext context, ChunkGenerationStep step, BoundedRegionArray<AbstractChunkHolder> chunks, Chunk chunk) {
/* 113 */     ServerWorld serverWorld = context.world();
/* 114 */     ChunkRegion chunkRegion = new ChunkRegion(serverWorld, chunks, step, chunk);
/* 115 */     if (chunk instanceof ProtoChunk) { ProtoChunk protoChunk = (ProtoChunk)chunk;
/* 116 */       Blender.createCarvingMasks((StructureWorldAccess)chunkRegion, protoChunk); }
/*     */ 
/*     */     
/* 119 */     context.generator().carve(chunkRegion, serverWorld.getSeed(), serverWorld.getChunkManager().getNoiseConfig(), serverWorld.getBiomeAccess(), serverWorld.getStructureAccessor().forRegion(chunkRegion), chunk);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 128 */     return CompletableFuture.completedFuture(chunk);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static CompletableFuture<Chunk> generateFeatures(ChunkGenerationContext context, ChunkGenerationStep step, BoundedRegionArray<AbstractChunkHolder> chunks, Chunk chunk) {
/* 134 */     ServerWorld serverWorld = context.world();
/*     */     
/* 136 */     Heightmap.populateHeightmaps(chunk, EnumSet.of(Heightmap.Type.MOTION_BLOCKING, Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, Heightmap.Type.OCEAN_FLOOR, Heightmap.Type.WORLD_SURFACE));
/*     */     
/* 138 */     ChunkRegion chunkRegion = new ChunkRegion(serverWorld, chunks, step, chunk);
/* 139 */     context.generator().generateFeatures((StructureWorldAccess)chunkRegion, chunk, serverWorld.getStructureAccessor().forRegion(chunkRegion));
/* 140 */     Blender.tickLeavesAndFluids(chunkRegion, chunk);
/* 141 */     return CompletableFuture.completedFuture(chunk);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static CompletableFuture<Chunk> initializeLight(ChunkGenerationContext context, ChunkGenerationStep step, BoundedRegionArray<AbstractChunkHolder> chunks, Chunk chunk) {
/* 147 */     ServerLightingProvider serverLightingProvider = context.lightingProvider();
/* 148 */     chunk.refreshSurfaceY();
/* 149 */     ((ProtoChunk)chunk).setLightingProvider((LightingProvider)serverLightingProvider);
/* 150 */     boolean bl = isLightOn(chunk);
/* 151 */     return serverLightingProvider.initializeLight(chunk, bl);
/*     */   }
/*     */   
/*     */   static CompletableFuture<Chunk> light(ChunkGenerationContext context, ChunkGenerationStep step, BoundedRegionArray<AbstractChunkHolder> chunks, Chunk chunk) {
/* 155 */     boolean bl = isLightOn(chunk);
/* 156 */     return context.lightingProvider().light(chunk, bl);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static CompletableFuture<Chunk> generateEntities(ChunkGenerationContext context, ChunkGenerationStep step, BoundedRegionArray<AbstractChunkHolder> chunks, Chunk chunk) {
/* 162 */     if (!chunk.hasBelowZeroRetrogen()) {
/* 163 */       context.generator().populateEntities(new ChunkRegion(context.world(), chunks, step, chunk));
/*     */     }
/*     */     
/* 166 */     return CompletableFuture.completedFuture(chunk);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   static CompletableFuture<Chunk> convertToFullChunk(ChunkGenerationContext context, ChunkGenerationStep step, BoundedRegionArray<AbstractChunkHolder> chunks, Chunk chunk) {
/* 172 */     ChunkPos chunkPos = chunk.getPos();
/* 173 */     AbstractChunkHolder abstractChunkHolder = (AbstractChunkHolder)chunks.get(chunkPos.x, chunkPos.z);
/* 174 */     return CompletableFuture.supplyAsync(() -> { WorldChunk worldChunk; ProtoChunk protoChunk = (ProtoChunk)chunk; ServerWorld serverWorld = chunkGenerationContext.world(); if (protoChunk instanceof WrapperProtoChunk) { WrapperProtoChunk wrapperProtoChunk = (WrapperProtoChunk)protoChunk; worldChunk = wrapperProtoChunk.getWrappedChunk(); } else { worldChunk = new WorldChunk(serverWorld, protoChunk, ()); abstractChunkHolder.replaceWith(new WrapperProtoChunk(worldChunk, false)); }  Objects.requireNonNull(abstractChunkHolder); worldChunk.setLevelTypeProvider(abstractChunkHolder::getLevelType); worldChunk.loadEntities(); worldChunk.setLoadedToWorld(true); worldChunk.updateAllBlockEntities(); worldChunk.addChunkTickSchedulers(serverWorld); worldChunk.setUnsavedListener(chunkGenerationContext.unsavedListener()); return worldChunk; }context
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
/* 196 */         .mainThreadExecutor());
/*     */   }
/*     */   
/*     */   private static void addEntities(ServerWorld world, ReadView.ListReadView entities) {
/* 200 */     if (!entities.isEmpty())
/* 201 */       world.addEntities(EntityType.streamFromData(entities, (World)world, SpawnReason.LOAD)); 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\ChunkGenerating.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */