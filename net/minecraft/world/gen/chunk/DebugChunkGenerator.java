/*     */ package net.minecraft.world.gen.chunk;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.registry.RegistryOps;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.ChunkRegion;
/*     */ import net.minecraft.world.HeightLimitView;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.biome.BiomeKeys;
/*     */ import net.minecraft.world.biome.source.BiomeSource;
/*     */ import net.minecraft.world.chunk.Chunk;
/*     */ import net.minecraft.world.gen.StructureAccessor;
/*     */ import net.minecraft.world.gen.noise.NoiseConfig;
/*     */ 
/*     */ public class DebugChunkGenerator extends ChunkGenerator {
/*     */   public static final MapCodec<DebugChunkGenerator> CODEC;
/*     */   
/*  33 */   static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)RegistryOps.getEntryCodec(BiomeKeys.PLAINS)).apply((Applicative)instance, instance.stable(DebugChunkGenerator::new)));
/*     */ 
/*     */ 
/*     */     
/*  37 */     BLOCK_STATES = (List<BlockState>)StreamSupport.stream(Registries.BLOCK.spliterator(), false).flatMap(block -> block.getStateManager().getStates().stream()).collect(Collectors.toList()); } private static final int field_31467 = 2; private static final List<BlockState> BLOCK_STATES; private static final int X_SIDE_LENGTH = MathHelper.ceil(MathHelper.sqrt(BLOCK_STATES.size())); private static final int Z_SIDE_LENGTH = MathHelper.ceil(BLOCK_STATES.size() / X_SIDE_LENGTH); protected static final BlockState AIR = Blocks.AIR.getDefaultState(); protected static final BlockState BARRIER = Blocks.BARRIER.getDefaultState();
/*     */ 
/*     */   
/*     */   public static final int field_31465 = 70;
/*     */ 
/*     */   
/*     */   public static final int field_31466 = 60;
/*     */ 
/*     */   
/*     */   public DebugChunkGenerator(RegistryEntry.Reference<Biome> biomeEntry) {
/*  47 */     super((BiomeSource)new FixedBiomeSource((RegistryEntry)biomeEntry));
/*     */   }
/*     */ 
/*     */   
/*     */   protected MapCodec<? extends ChunkGenerator> getCodec() {
/*  52 */     return (MapCodec)CODEC;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void buildSurface(ChunkRegion region, StructureAccessor structures, NoiseConfig noiseConfig, Chunk chunk) {}
/*     */ 
/*     */   
/*     */   public void generateFeatures(StructureWorldAccess world, Chunk chunk, StructureAccessor structureAccessor) {
/*  61 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*  62 */     ChunkPos chunkPos = chunk.getPos();
/*  63 */     int i = chunkPos.x;
/*  64 */     int j = chunkPos.z;
/*     */     
/*  66 */     for (int k = 0; k < 16; k++) {
/*  67 */       for (int l = 0; l < 16; l++) {
/*  68 */         int m = ChunkSectionPos.getOffsetPos(i, k);
/*  69 */         int n = ChunkSectionPos.getOffsetPos(j, l);
/*  70 */         world.setBlockState((BlockPos)mutable.set(m, 60, n), BARRIER, 2);
/*  71 */         BlockState blockState = getBlockState(m, n);
/*  72 */         world.setBlockState((BlockPos)mutable.set(m, 70, n), blockState, 2);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public CompletableFuture<Chunk> populateNoise(Blender blender, NoiseConfig noiseConfig, StructureAccessor structureAccessor, Chunk chunk) {
/*  79 */     return CompletableFuture.completedFuture(chunk);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getHeight(int x, int z, Heightmap.Type heightmap, HeightLimitView world, NoiseConfig noiseConfig) {
/*  84 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public VerticalBlockSample getColumnSample(int x, int z, HeightLimitView world, NoiseConfig noiseConfig) {
/*  89 */     return new VerticalBlockSample(0, new BlockState[0]);
/*     */   }
/*     */ 
/*     */   
/*     */   public void appendDebugHudText(List<String> text, NoiseConfig noiseConfig, BlockPos pos) {}
/*     */ 
/*     */   
/*     */   public static BlockState getBlockState(int x, int z) {
/*  97 */     BlockState blockState = AIR;
/*  98 */     if (x > 0 && z > 0 && x % 2 != 0 && z % 2 != 0) {
/*  99 */       x /= 2;
/* 100 */       z /= 2;
/* 101 */       if (x <= X_SIDE_LENGTH && z <= Z_SIDE_LENGTH) {
/* 102 */         int i = MathHelper.abs(x * X_SIDE_LENGTH + z);
/* 103 */         if (i < BLOCK_STATES.size()) {
/* 104 */           blockState = BLOCK_STATES.get(i);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 109 */     return blockState;
/*     */   }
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
/*     */   public int getMinimumY() {
/* 122 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWorldHeight() {
/* 127 */     return 384;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSeaLevel() {
/* 132 */     return 63;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\chunk\DebugChunkGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */