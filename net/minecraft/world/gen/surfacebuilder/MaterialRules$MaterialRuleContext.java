/*     */ package net.minecraft.world.gen.surfacebuilder;
/*     */ 
/*     */ import com.google.common.base.Suppliers;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.chunk.Chunk;
/*     */ import net.minecraft.world.gen.HeightContext;
/*     */ import net.minecraft.world.gen.chunk.ChunkNoiseSampler;
/*     */ import net.minecraft.world.gen.noise.NoiseConfig;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class MaterialRuleContext
/*     */ {
/*     */   private static final int field_36274 = 8;
/*     */   private static final int field_36275 = 4;
/*     */   private static final int field_36276 = 16;
/*     */   private static final int field_36277 = 15;
/*     */   final SurfaceBuilder surfaceBuilder;
/*     */   final MaterialRules.BooleanSupplier biomeTemperaturePredicate;
/*     */   final MaterialRules.BooleanSupplier steepSlopePredicate;
/*     */   final MaterialRules.BooleanSupplier negativeRunDepthPredicate;
/*     */   final MaterialRules.BooleanSupplier surfacePredicate;
/*     */   final NoiseConfig noiseConfig;
/*     */   final Chunk chunk;
/*     */   private final ChunkNoiseSampler chunkNoiseSampler;
/*     */   private final Function<BlockPos, RegistryEntry<Biome>> posToBiome;
/*     */   final HeightContext heightContext;
/*     */   private long packedChunkPos;
/*     */   private final int[] estimatedSurfaceHeights;
/*     */   long uniqueHorizontalPosValue;
/*     */   int blockX;
/*     */   int blockZ;
/*     */   int runDepth;
/*     */   private long field_35677;
/*     */   private double secondaryDepth;
/*     */   private long field_35679;
/*     */   private int surfaceMinY;
/*     */   long uniquePosValue;
/*     */   final BlockPos.Mutable pos;
/*     */   Supplier<RegistryEntry<Biome>> biomeSupplier;
/*     */   int blockY;
/*     */   int fluidHeight;
/*     */   int stoneDepthBelow;
/*     */   int stoneDepthAbove;
/*     */   
/*     */   protected MaterialRuleContext(SurfaceBuilder surfaceBuilder, NoiseConfig noiseConfig, Chunk chunk, ChunkNoiseSampler chunkNoiseSampler, Function<BlockPos, RegistryEntry<Biome>> posToBiome, Registry<Biome> biomeRegistry, HeightContext heightContext) {
/* 446 */     this.biomeTemperaturePredicate = new BiomeTemperaturePredicate(this); this.steepSlopePredicate = new SteepSlopePredicate(this); this.negativeRunDepthPredicate = new NegativeRunDepthPredicate(this); this.surfacePredicate = new SurfacePredicate(this); this.packedChunkPos = Long.MAX_VALUE; this.estimatedSurfaceHeights = new int[4]; this.uniqueHorizontalPosValue = -9223372036854775807L; this.field_35677 = this.uniqueHorizontalPosValue - 1L; this.field_35679 = this.uniqueHorizontalPosValue - 1L; this.uniquePosValue = -9223372036854775807L; this.pos = new BlockPos.Mutable(); this.surfaceBuilder = surfaceBuilder;
/* 447 */     this.noiseConfig = noiseConfig;
/* 448 */     this.chunk = chunk;
/* 449 */     this.chunkNoiseSampler = chunkNoiseSampler;
/* 450 */     this.posToBiome = posToBiome;
/* 451 */     this.heightContext = heightContext;
/*     */   }
/*     */   
/*     */   protected void initHorizontalContext(int blockX, int blockZ) {
/* 455 */     this.uniqueHorizontalPosValue++;
/* 456 */     this.uniquePosValue++;
/* 457 */     this.blockX = blockX;
/* 458 */     this.blockZ = blockZ;
/* 459 */     this.runDepth = this.surfaceBuilder.sampleRunDepth(blockX, blockZ);
/*     */   }
/*     */   
/*     */   protected void initVerticalContext(int stoneDepthAbove, int stoneDepthBelow, int fluidHeight, int blockX, int blockY, int blockZ) {
/* 463 */     this.uniquePosValue++;
/* 464 */     this.biomeSupplier = (Supplier<RegistryEntry<Biome>>)Suppliers.memoize(() -> (RegistryEntry)this.posToBiome.apply(this.pos.set(i, j, k)));
/* 465 */     this.blockY = blockY;
/* 466 */     this.fluidHeight = fluidHeight;
/* 467 */     this.stoneDepthBelow = stoneDepthBelow;
/* 468 */     this.stoneDepthAbove = stoneDepthAbove;
/*     */   }
/*     */   
/*     */   protected double getSecondaryDepth() {
/* 472 */     if (this.field_35677 != this.uniqueHorizontalPosValue) {
/* 473 */       this.field_35677 = this.uniqueHorizontalPosValue;
/* 474 */       this.secondaryDepth = this.surfaceBuilder.sampleSecondaryDepth(this.blockX, this.blockZ);
/*     */     } 
/*     */     
/* 477 */     return this.secondaryDepth;
/*     */   }
/*     */   
/*     */   public int getSeaLevel() {
/* 481 */     return this.surfaceBuilder.getSeaLevel();
/*     */   }
/*     */   
/*     */   private static int blockToChunkCoord(int blockCoord) {
/* 485 */     return blockCoord >> 4;
/*     */   }
/*     */   
/*     */   private static int chunkToBlockCoord(int chunkCoord) {
/* 489 */     return chunkCoord << 4;
/*     */   }
/*     */   
/*     */   protected int estimateSurfaceHeight() {
/* 493 */     if (this.field_35679 != this.uniqueHorizontalPosValue) {
/* 494 */       this.field_35679 = this.uniqueHorizontalPosValue;
/* 495 */       int i = blockToChunkCoord(this.blockX);
/* 496 */       int j = blockToChunkCoord(this.blockZ);
/* 497 */       long l = ChunkPos.toLong(i, j);
/* 498 */       if (this.packedChunkPos != l) {
/* 499 */         this.packedChunkPos = l;
/* 500 */         this.estimatedSurfaceHeights[0] = this.chunkNoiseSampler.estimateSurfaceHeight(chunkToBlockCoord(i), chunkToBlockCoord(j));
/* 501 */         this.estimatedSurfaceHeights[1] = this.chunkNoiseSampler.estimateSurfaceHeight(chunkToBlockCoord(i + 1), chunkToBlockCoord(j));
/* 502 */         this.estimatedSurfaceHeights[2] = this.chunkNoiseSampler.estimateSurfaceHeight(chunkToBlockCoord(i), chunkToBlockCoord(j + 1));
/* 503 */         this.estimatedSurfaceHeights[3] = this.chunkNoiseSampler.estimateSurfaceHeight(chunkToBlockCoord(i + 1), chunkToBlockCoord(j + 1));
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 508 */       int k = MathHelper.floor(MathHelper.lerp2(((this.blockX & 0xF) / 16.0F), ((this.blockZ & 0xF) / 16.0F), this.estimatedSurfaceHeights[0], this.estimatedSurfaceHeights[1], this.estimatedSurfaceHeights[2], this.estimatedSurfaceHeights[3]));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 516 */       this.surfaceMinY = k + this.runDepth - 8;
/*     */     } 
/*     */     
/* 519 */     return this.surfaceMinY;
/*     */   }
/*     */   
/*     */   private static class BiomeTemperaturePredicate extends MaterialRules.FullLazyAbstractPredicate {
/*     */     BiomeTemperaturePredicate(MaterialRules.MaterialRuleContext materialRuleContext) {
/* 524 */       super(materialRuleContext);
/*     */     }
/*     */ 
/*     */     
/*     */     protected boolean test() {
/* 529 */       return ((Biome)((RegistryEntry)this.context.biomeSupplier.get()).value()).isCold((BlockPos)this.context.pos.set(this.context.blockX, this.context.blockY, this.context.blockZ), this.context.getSeaLevel());
/*     */     }
/*     */   }
/*     */   
/*     */   private static final class NegativeRunDepthPredicate
/*     */     extends MaterialRules.HorizontalLazyAbstractPredicate {
/*     */     NegativeRunDepthPredicate(MaterialRules.MaterialRuleContext materialRuleContext) {
/* 536 */       super(materialRuleContext);
/*     */     }
/*     */ 
/*     */     
/*     */     protected boolean test() {
/* 541 */       return (this.context.runDepth <= 0);
/*     */     }
/*     */   }
/*     */   
/*     */   private static class SteepSlopePredicate extends MaterialRules.HorizontalLazyAbstractPredicate {
/*     */     SteepSlopePredicate(MaterialRules.MaterialRuleContext materialRuleContext) {
/* 547 */       super(materialRuleContext);
/*     */     }
/*     */ 
/*     */     
/*     */     protected boolean test() {
/* 552 */       int i = this.context.blockX & 0xF;
/* 553 */       int j = this.context.blockZ & 0xF;
/* 554 */       int k = Math.max(j - 1, 0);
/* 555 */       int l = Math.min(j + 1, 15);
/* 556 */       Chunk chunk = this.context.chunk;
/* 557 */       int m = chunk.sampleHeightmap(Heightmap.Type.WORLD_SURFACE_WG, i, k);
/* 558 */       int n = chunk.sampleHeightmap(Heightmap.Type.WORLD_SURFACE_WG, i, l);
/* 559 */       if (n >= m + 4) {
/* 560 */         return true;
/*     */       }
/* 562 */       int o = Math.max(i - 1, 0);
/* 563 */       int p = Math.min(i + 1, 15);
/* 564 */       int q = chunk.sampleHeightmap(Heightmap.Type.WORLD_SURFACE_WG, o, j);
/* 565 */       int r = chunk.sampleHeightmap(Heightmap.Type.WORLD_SURFACE_WG, p, j);
/* 566 */       return (q >= r + 4);
/*     */     }
/*     */   }
/*     */   
/*     */   private final class SurfacePredicate implements MaterialRules.BooleanSupplier {
/*     */     SurfacePredicate(MaterialRules.MaterialRuleContext materialRuleContext) {}
/*     */     
/*     */     public boolean get() {
/* 574 */       return (this.field_35621.blockY >= this.field_35621.estimateSurfaceHeight());
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\surfacebuilder\MaterialRules$MaterialRuleContext.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */