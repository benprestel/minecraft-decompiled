/*     */ package net.minecraft.world.gen.chunk;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.structure.StructureSet;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.world.ChunkRegion;
/*     */ import net.minecraft.world.HeightLimitView;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.biome.source.BiomeSource;
/*     */ import net.minecraft.world.chunk.Chunk;
/*     */ import net.minecraft.world.gen.StructureAccessor;
/*     */ import net.minecraft.world.gen.chunk.placement.StructurePlacementCalculator;
/*     */ import net.minecraft.world.gen.noise.NoiseConfig;
/*     */ 
/*     */ public class FlatChunkGenerator extends ChunkGenerator {
/*     */   static {
/*  28 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)FlatChunkGeneratorConfig.CODEC.fieldOf("settings").forGetter(FlatChunkGenerator::getConfig)).apply((Applicative)instance, instance.stable(FlatChunkGenerator::new)));
/*     */   }
/*     */   public static final MapCodec<FlatChunkGenerator> CODEC;
/*     */   private final FlatChunkGeneratorConfig config;
/*     */   
/*     */   public FlatChunkGenerator(FlatChunkGeneratorConfig config) {
/*  34 */     super((BiomeSource)new FixedBiomeSource(config.getBiome()), Util.memoize(config::createGenerationSettings));
/*  35 */     this.config = config;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public StructurePlacementCalculator createStructurePlacementCalculator(RegistryWrapper<StructureSet> structureSetRegistry, NoiseConfig noiseConfig, long seed) {
/*  43 */     Stream<RegistryEntry<StructureSet>> stream = this.config.getStructureOverrides().<Stream<RegistryEntry<StructureSet>>>map(RegistryEntryList::stream).orElseGet(() -> registryWrapper.streamEntries().map(()));
/*  44 */     return StructurePlacementCalculator.create(noiseConfig, seed, this.biomeSource, stream);
/*     */   }
/*     */ 
/*     */   
/*     */   protected MapCodec<? extends ChunkGenerator> getCodec() {
/*  49 */     return (MapCodec)CODEC;
/*     */   }
/*     */   
/*     */   public FlatChunkGeneratorConfig getConfig() {
/*  53 */     return this.config;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void buildSurface(ChunkRegion region, StructureAccessor structures, NoiseConfig noiseConfig, Chunk chunk) {}
/*     */ 
/*     */   
/*     */   public int getSpawnHeight(HeightLimitView world) {
/*  62 */     return world.getBottomY() + Math.min(world.getHeight(), this.config.getLayerBlocks().size());
/*     */   }
/*     */ 
/*     */   
/*     */   public CompletableFuture<Chunk> populateNoise(Blender blender, NoiseConfig noiseConfig, StructureAccessor structureAccessor, Chunk chunk) {
/*  67 */     List<BlockState> list = this.config.getLayerBlocks();
/*  68 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*  69 */     Heightmap heightmap = chunk.getHeightmap(Heightmap.Type.OCEAN_FLOOR_WG);
/*  70 */     Heightmap heightmap2 = chunk.getHeightmap(Heightmap.Type.WORLD_SURFACE_WG);
/*     */     
/*  72 */     for (int i = 0; i < Math.min(chunk.getHeight(), list.size()); i++) {
/*  73 */       BlockState blockState = list.get(i);
/*  74 */       if (blockState != null) {
/*  75 */         int j = chunk.getBottomY() + i;
/*     */         
/*  77 */         for (int k = 0; k < 16; k++) {
/*  78 */           for (int l = 0; l < 16; l++) {
/*  79 */             chunk.setBlockState((BlockPos)mutable.set(k, j, l), blockState);
/*  80 */             heightmap.trackUpdate(k, j, l, blockState);
/*  81 */             heightmap2.trackUpdate(k, j, l, blockState);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  87 */     return CompletableFuture.completedFuture(chunk);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHeight(int x, int z, Heightmap.Type heightmap, HeightLimitView world, NoiseConfig noiseConfig) {
/*  92 */     List<BlockState> list = this.config.getLayerBlocks();
/*     */     
/*  94 */     for (int i = Math.min(list.size() - 1, world.getTopYInclusive()); i >= 0; i--) {
/*  95 */       BlockState blockState = list.get(i);
/*  96 */       if (blockState != null && heightmap.getBlockPredicate().test(blockState)) {
/*  97 */         return world.getBottomY() + i + 1;
/*     */       }
/*     */     } 
/*     */     
/* 101 */     return world.getBottomY();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public VerticalBlockSample getColumnSample(int x, int z, HeightLimitView world, NoiseConfig noiseConfig) {
/* 112 */     return new VerticalBlockSample(world.getBottomY(), (BlockState[])this.config.getLayerBlocks().stream().limit(world.getHeight()).map(state -> (state == null) ? Blocks.AIR.getDefaultState() : state).toArray(i -> new BlockState[i]));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void appendDebugHudText(List<String> text, NoiseConfig noiseConfig, BlockPos pos) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void carve(ChunkRegion chunkRegion, long seed, NoiseConfig noiseConfig, BiomeAccess biomeAccess, StructureAccessor structureAccessor, Chunk chunk) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void populateEntities(ChunkRegion region) {}
/*     */ 
/*     */ 
/*     */   
/*     */   public int getMinimumY() {
/* 131 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWorldHeight() {
/* 136 */     return 384;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSeaLevel() {
/* 141 */     return -63;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\chunk\FlatChunkGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */