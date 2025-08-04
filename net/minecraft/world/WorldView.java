/*     */ package net.minecraft.world;
/*     */ 
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.biome.ColorResolver;
/*     */ import net.minecraft.world.biome.source.BiomeAccess;
/*     */ import net.minecraft.world.biome.source.BiomeCoords;
/*     */ import net.minecraft.world.chunk.Chunk;
/*     */ import net.minecraft.world.chunk.ChunkStatus;
/*     */ import net.minecraft.world.dimension.DimensionType;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface WorldView
/*     */   extends BlockRenderView, CollisionView, RedstoneView, BiomeAccess.Storage
/*     */ {
/*     */   @Nullable
/*     */   Chunk getChunk(int paramInt1, int paramInt2, ChunkStatus paramChunkStatus, boolean paramBoolean);
/*     */   
/*     */   @Deprecated
/*     */   boolean isChunkLoaded(int paramInt1, int paramInt2);
/*     */   
/*     */   int getTopY(Heightmap.Type paramType, int paramInt1, int paramInt2);
/*     */   
/*     */   default int getTopY(Heightmap.Type heightmap, BlockPos pos) {
/*  42 */     return getTopY(heightmap, pos.getX(), pos.getZ());
/*     */   }
/*     */   
/*     */   int getAmbientDarkness();
/*     */   
/*     */   BiomeAccess getBiomeAccess();
/*     */   
/*     */   default RegistryEntry<Biome> getBiome(BlockPos pos) {
/*  50 */     return getBiomeAccess().getBiome(pos);
/*     */   }
/*     */   
/*     */   default Stream<BlockState> getStatesInBoxIfLoaded(Box box) {
/*  54 */     int i = MathHelper.floor(box.minX);
/*  55 */     int j = MathHelper.floor(box.maxX);
/*  56 */     int k = MathHelper.floor(box.minY);
/*  57 */     int l = MathHelper.floor(box.maxY);
/*  58 */     int m = MathHelper.floor(box.minZ);
/*  59 */     int n = MathHelper.floor(box.maxZ);
/*  60 */     return isRegionLoaded(i, k, m, j, l, n) ? getStatesInBox(box) : Stream.empty();
/*     */   }
/*     */ 
/*     */   
/*     */   default int getColor(BlockPos pos, ColorResolver colorResolver) {
/*  65 */     return colorResolver.getColor((Biome)getBiome(pos).value(), pos.getX(), pos.getZ());
/*     */   }
/*     */ 
/*     */   
/*     */   default RegistryEntry<Biome> getBiomeForNoiseGen(int biomeX, int biomeY, int biomeZ) {
/*  70 */     Chunk chunk = getChunk(BiomeCoords.toChunk(biomeX), BiomeCoords.toChunk(biomeZ), ChunkStatus.BIOMES, false);
/*  71 */     return (chunk != null) ? chunk.getBiomeForNoiseGen(biomeX, biomeY, biomeZ) : getGeneratorStoredBiome(biomeX, biomeY, biomeZ);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   RegistryEntry<Biome> getGeneratorStoredBiome(int paramInt1, int paramInt2, int paramInt3);
/*     */ 
/*     */   
/*     */   boolean isClient();
/*     */ 
/*     */   
/*     */   int getSeaLevel();
/*     */ 
/*     */   
/*     */   DimensionType getDimension();
/*     */ 
/*     */   
/*     */   default int getBottomY() {
/*  89 */     return getDimension().minY();
/*     */   }
/*     */ 
/*     */   
/*     */   default int getHeight() {
/*  94 */     return getDimension().height();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default BlockPos getTopPosition(Heightmap.Type heightmap, BlockPos pos) {
/* 102 */     return new BlockPos(pos.getX(), getTopY(heightmap, pos.getX(), pos.getZ()), pos.getZ());
/*     */   }
/*     */   
/*     */   default boolean isAir(BlockPos pos) {
/* 106 */     return getBlockState(pos).isAir();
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
/*     */   default boolean isSkyVisibleAllowingSea(BlockPos pos) {
/* 119 */     if (pos.getY() >= getSeaLevel()) {
/* 120 */       return isSkyVisible(pos);
/*     */     }
/* 122 */     BlockPos blockPos = new BlockPos(pos.getX(), getSeaLevel(), pos.getZ());
/* 123 */     if (!isSkyVisible(blockPos)) {
/* 124 */       return false;
/*     */     }
/* 126 */     for (blockPos = blockPos.down(); blockPos.getY() > pos.getY(); blockPos = blockPos.down()) {
/* 127 */       BlockState blockState = getBlockState(blockPos);
/* 128 */       if (blockState.getOpacity() > 0 && !blockState.isLiquid()) {
/* 129 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 133 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   default float getPhototaxisFavor(BlockPos pos) {
/* 139 */     return getBrightness(pos) - 0.5F;
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   default float getBrightness(BlockPos pos) {
/* 144 */     float f = getLightLevel(pos) / 15.0F;
/* 145 */     float g = f / (4.0F - 3.0F * f);
/* 146 */     return MathHelper.lerp(getDimension().ambientLight(), g, 1.0F);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default Chunk getChunk(BlockPos pos) {
/* 153 */     return getChunk(ChunkSectionPos.getSectionCoord(pos.getX()), ChunkSectionPos.getSectionCoord(pos.getZ()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default Chunk getChunk(int chunkX, int chunkZ) {
/* 160 */     return getChunk(chunkX, chunkZ, ChunkStatus.FULL, true);
/*     */   }
/*     */   
/*     */   default Chunk getChunk(int chunkX, int chunkZ, ChunkStatus status) {
/* 164 */     return getChunk(chunkX, chunkZ, status, true);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   default BlockView getChunkAsView(int chunkX, int chunkZ) {
/* 170 */     return (BlockView)getChunk(chunkX, chunkZ, ChunkStatus.EMPTY, false);
/*     */   }
/*     */   
/*     */   default boolean isWater(BlockPos pos) {
/* 174 */     return getFluidState(pos).isIn(FluidTags.WATER);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default boolean containsFluid(Box box) {
/* 181 */     int i = MathHelper.floor(box.minX);
/* 182 */     int j = MathHelper.ceil(box.maxX);
/* 183 */     int k = MathHelper.floor(box.minY);
/* 184 */     int l = MathHelper.ceil(box.maxY);
/* 185 */     int m = MathHelper.floor(box.minZ);
/* 186 */     int n = MathHelper.ceil(box.maxZ);
/* 187 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */     
/* 189 */     for (int o = i; o < j; o++) {
/* 190 */       for (int p = k; p < l; p++) {
/* 191 */         for (int q = m; q < n; q++) {
/* 192 */           BlockState blockState = getBlockState((BlockPos)mutable.set(o, p, q));
/* 193 */           if (!blockState.getFluidState().isEmpty()) {
/* 194 */             return true;
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 200 */     return false;
/*     */   }
/*     */   
/*     */   default int getLightLevel(BlockPos pos) {
/* 204 */     return getLightLevel(pos, getAmbientDarkness());
/*     */   }
/*     */   
/*     */   default int getLightLevel(BlockPos pos, int ambientDarkness) {
/* 208 */     if (pos.getX() < -30000000 || pos.getZ() < -30000000 || pos.getX() >= 30000000 || pos.getZ() >= 30000000)
/*     */     {
/* 210 */       return 15; } 
/*     */     return getBaseLightLevel(pos, ambientDarkness);
/*     */   }
/*     */   @Deprecated
/*     */   default boolean isPosLoaded(int x, int z) {
/* 215 */     return isChunkLoaded(ChunkSectionPos.getSectionCoord(x), ChunkSectionPos.getSectionCoord(z));
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   default boolean isChunkLoaded(BlockPos pos) {
/* 220 */     return isPosLoaded(pos.getX(), pos.getZ());
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   default boolean isRegionLoaded(BlockPos min, BlockPos max) {
/* 225 */     return isRegionLoaded(min.getX(), min.getY(), min.getZ(), max.getX(), max.getY(), max.getZ());
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   default boolean isRegionLoaded(int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
/* 230 */     return (maxY < getBottomY() || minY > getTopYInclusive()) ? false : isRegionLoaded(minX, minZ, maxX, maxZ);
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   default boolean isRegionLoaded(int minX, int minZ, int maxX, int maxZ) {
/* 235 */     int i = ChunkSectionPos.getSectionCoord(minX);
/* 236 */     int j = ChunkSectionPos.getSectionCoord(maxX);
/* 237 */     int k = ChunkSectionPos.getSectionCoord(minZ);
/* 238 */     int l = ChunkSectionPos.getSectionCoord(maxZ);
/*     */     
/* 240 */     for (int m = i; m <= j; m++) {
/* 241 */       for (int n = k; n <= l; n++) {
/* 242 */         if (!isChunkLoaded(m, n)) {
/* 243 */           return false;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 248 */     return true;
/*     */   }
/*     */   
/*     */   DynamicRegistryManager getRegistryManager();
/*     */   
/*     */   FeatureSet getEnabledFeatures();
/*     */   
/*     */   default <T> RegistryWrapper<T> createCommandRegistryWrapper(RegistryKey<? extends Registry<? extends T>> registryRef) {
/* 256 */     Registry<T> registry = getRegistryManager().getOrThrow(registryRef);
/* 257 */     return (RegistryWrapper<T>)registry.withFeatureFilter(getEnabledFeatures());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\WorldView.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */