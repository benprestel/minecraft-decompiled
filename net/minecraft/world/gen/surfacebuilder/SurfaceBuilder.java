/*     */ package net.minecraft.world.gen.surfacebuilder;
/*     */ import java.util.Arrays;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.math.random.RandomSplitter;
/*     */ import net.minecraft.world.HeightLimitView;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.biome.BiomeKeys;
/*     */ import net.minecraft.world.biome.source.BiomeAccess;
/*     */ import net.minecraft.world.chunk.Chunk;
/*     */ import net.minecraft.world.dimension.DimensionType;
/*     */ import net.minecraft.world.gen.HeightContext;
/*     */ import net.minecraft.world.gen.carver.CarverContext;
/*     */ import net.minecraft.world.gen.chunk.BlockColumn;
/*     */ import net.minecraft.world.gen.chunk.ChunkNoiseSampler;
/*     */ import net.minecraft.world.gen.noise.NoiseConfig;
/*     */ import net.minecraft.world.gen.noise.NoiseParametersKeys;
/*     */ 
/*     */ public class SurfaceBuilder {
/*     */   private static final BlockState WHITE_TERRACOTTA = Blocks.WHITE_TERRACOTTA.getDefaultState();
/*     */   private static final BlockState ORANGE_TERRACOTTA = Blocks.ORANGE_TERRACOTTA.getDefaultState();
/*     */   private static final BlockState TERRACOTTA = Blocks.TERRACOTTA.getDefaultState();
/*     */   private static final BlockState YELLOW_TERRACOTTA = Blocks.YELLOW_TERRACOTTA.getDefaultState();
/*     */   private static final BlockState BROWN_TERRACOTTA = Blocks.BROWN_TERRACOTTA.getDefaultState();
/*     */   private static final BlockState RED_TERRACOTTA = Blocks.RED_TERRACOTTA.getDefaultState();
/*     */   private static final BlockState LIGHT_GRAY_TERRACOTTA = Blocks.LIGHT_GRAY_TERRACOTTA.getDefaultState();
/*     */   private static final BlockState PACKED_ICE = Blocks.PACKED_ICE.getDefaultState();
/*     */   private static final BlockState SNOW_BLOCK = Blocks.SNOW_BLOCK.getDefaultState();
/*     */   private final BlockState defaultState;
/*     */   private final int seaLevel;
/*     */   private final BlockState[] terracottaBands;
/*     */   private final DoublePerlinNoiseSampler terracottaBandsOffsetNoise;
/*     */   private final DoublePerlinNoiseSampler badlandsPillarNoise;
/*     */   private final DoublePerlinNoiseSampler badlandsPillarRoofNoise;
/*     */   private final DoublePerlinNoiseSampler badlandsSurfaceNoise;
/*     */   private final DoublePerlinNoiseSampler icebergPillarNoise;
/*     */   private final DoublePerlinNoiseSampler icebergPillarRoofNoise;
/*     */   private final DoublePerlinNoiseSampler icebergSurfaceNoise;
/*     */   private final RandomSplitter randomDeriver;
/*     */   private final DoublePerlinNoiseSampler surfaceNoise;
/*     */   private final DoublePerlinNoiseSampler surfaceSecondaryNoise;
/*     */   
/*     */   public SurfaceBuilder(NoiseConfig noiseConfig, BlockState defaultState, int seaLevel, RandomSplitter randomDeriver) {
/*  57 */     this.defaultState = defaultState;
/*  58 */     this.seaLevel = seaLevel;
/*  59 */     this.randomDeriver = randomDeriver;
/*  60 */     this.terracottaBandsOffsetNoise = noiseConfig.getOrCreateSampler(NoiseParametersKeys.CLAY_BANDS_OFFSET);
/*  61 */     this.terracottaBands = createTerracottaBands(randomDeriver.split(Identifier.ofVanilla("clay_bands")));
/*  62 */     this.surfaceNoise = noiseConfig.getOrCreateSampler(NoiseParametersKeys.SURFACE);
/*  63 */     this.surfaceSecondaryNoise = noiseConfig.getOrCreateSampler(NoiseParametersKeys.SURFACE_SECONDARY);
/*  64 */     this.badlandsPillarNoise = noiseConfig.getOrCreateSampler(NoiseParametersKeys.BADLANDS_PILLAR);
/*  65 */     this.badlandsPillarRoofNoise = noiseConfig.getOrCreateSampler(NoiseParametersKeys.BADLANDS_PILLAR_ROOF);
/*  66 */     this.badlandsSurfaceNoise = noiseConfig.getOrCreateSampler(NoiseParametersKeys.BADLANDS_SURFACE);
/*  67 */     this.icebergPillarNoise = noiseConfig.getOrCreateSampler(NoiseParametersKeys.ICEBERG_PILLAR);
/*  68 */     this.icebergPillarRoofNoise = noiseConfig.getOrCreateSampler(NoiseParametersKeys.ICEBERG_PILLAR_ROOF);
/*  69 */     this.icebergSurfaceNoise = noiseConfig.getOrCreateSampler(NoiseParametersKeys.ICEBERG_SURFACE);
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
/*     */   public void buildSurface(NoiseConfig noiseConfig, BiomeAccess biomeAccess, Registry<Biome> biomeRegistry, boolean useLegacyRandom, HeightContext heightContext, Chunk chunk, ChunkNoiseSampler chunkNoiseSampler, MaterialRules.MaterialRule materialRule) {
/*  82 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*  83 */     ChunkPos chunkPos = chunk.getPos();
/*  84 */     int i = chunkPos.getStartX();
/*  85 */     int j = chunkPos.getStartZ();
/*  86 */     BlockColumn blockColumn = new BlockColumn(this, chunk, mutable, chunkPos)
/*     */       {
/*     */         public BlockState getState(int y) {
/*  89 */           return this.field_35294.getBlockState((BlockPos)this.field_35295.setY(y));
/*     */         }
/*     */ 
/*     */         
/*     */         public void setState(int y, BlockState state) {
/*  94 */           HeightLimitView heightLimitView = this.field_35294.getHeightLimitView();
/*  95 */           if (heightLimitView.isInHeightLimit(y)) {
/*  96 */             this.field_35294.setBlockState((BlockPos)this.field_35295.setY(y), state);
/*  97 */             if (!state.getFluidState().isEmpty()) {
/*  98 */               this.field_35294.markBlockForPostProcessing((BlockPos)this.field_35295);
/*     */             }
/*     */           } 
/*     */         }
/*     */         
/*     */         public String toString() {
/* 104 */           return "ChunkBlockColumn " + String.valueOf(this.field_35296);
/*     */         }
/*     */       };
/*     */     
/* 108 */     Objects.requireNonNull(biomeAccess); MaterialRules.MaterialRuleContext materialRuleContext = new MaterialRules.MaterialRuleContext(this, noiseConfig, chunk, chunkNoiseSampler, biomeAccess::getBiome, biomeRegistry, heightContext);
/*     */     
/* 110 */     MaterialRules.BlockStateRule blockStateRule = materialRule.apply(materialRuleContext);
/* 111 */     BlockPos.Mutable mutable2 = new BlockPos.Mutable();
/*     */     
/* 113 */     for (int k = 0; k < 16; k++) {
/* 114 */       for (int l = 0; l < 16; l++) {
/* 115 */         int m = i + k;
/* 116 */         int n = j + l;
/* 117 */         int o = chunk.sampleHeightmap(Heightmap.Type.WORLD_SURFACE_WG, k, l) + 1;
/* 118 */         mutable.setX(m).setZ(n);
/* 119 */         RegistryEntry<Biome> registryEntry = biomeAccess.getBiome((BlockPos)mutable2.set(m, useLegacyRandom ? 0 : o, n));
/* 120 */         if (registryEntry.matchesKey(BiomeKeys.ERODED_BADLANDS)) {
/* 121 */           placeBadlandsPillar(blockColumn, m, n, o, (HeightLimitView)chunk);
/*     */         }
/*     */         
/* 124 */         int p = chunk.sampleHeightmap(Heightmap.Type.WORLD_SURFACE_WG, k, l) + 1;
/* 125 */         materialRuleContext.initHorizontalContext(m, n);
/* 126 */         int q = 0;
/* 127 */         int r = Integer.MIN_VALUE;
/* 128 */         int s = Integer.MAX_VALUE;
/* 129 */         int t = chunk.getBottomY();
/*     */         
/* 131 */         for (int u = p; u >= t; u--) {
/* 132 */           BlockState blockState = blockColumn.getState(u);
/* 133 */           if (blockState.isAir()) {
/* 134 */             q = 0;
/* 135 */             r = Integer.MIN_VALUE;
/* 136 */           } else if (!blockState.getFluidState().isEmpty()) {
/* 137 */             if (r == Integer.MIN_VALUE) {
/* 138 */               r = u + 1;
/*     */             }
/*     */           } else {
/* 141 */             if (s >= u) {
/* 142 */               s = DimensionType.field_35479;
/*     */               
/* 144 */               for (int i1 = u - 1; i1 >= t - 1; i1--) {
/* 145 */                 BlockState blockState2 = blockColumn.getState(i1);
/* 146 */                 if (!isDefaultBlock(blockState2)) {
/* 147 */                   s = i1 + 1;
/*     */                   
/*     */                   break;
/*     */                 } 
/*     */               } 
/*     */             } 
/* 153 */             q++;
/* 154 */             int v = u - s + 1;
/* 155 */             materialRuleContext.initVerticalContext(q, v, r, m, u, n);
/* 156 */             if (blockState == this.defaultState) {
/* 157 */               BlockState blockState2 = blockStateRule.tryApply(m, u, n);
/* 158 */               if (blockState2 != null) {
/* 159 */                 blockColumn.setState(u, blockState2);
/*     */               }
/*     */             } 
/*     */           } 
/*     */         } 
/*     */         
/* 165 */         if (registryEntry.matchesKey(BiomeKeys.FROZEN_OCEAN) || registryEntry.matchesKey(BiomeKeys.DEEP_FROZEN_OCEAN)) {
/* 166 */           placeIceberg(materialRuleContext.estimateSurfaceHeight(), (Biome)registryEntry.value(), blockColumn, mutable2, m, n, o);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   protected int sampleRunDepth(int blockX, int blockZ) {
/* 173 */     double d = this.surfaceNoise.sample(blockX, 0.0D, blockZ);
/* 174 */     return (int)(d * 2.75D + 3.0D + this.randomDeriver.split(blockX, 0, blockZ).nextDouble() * 0.25D);
/*     */   }
/*     */   
/*     */   protected double sampleSecondaryDepth(int blockX, int blockZ) {
/* 178 */     return this.surfaceSecondaryNoise.sample(blockX, 0.0D, blockZ);
/*     */   }
/*     */   
/*     */   private boolean isDefaultBlock(BlockState state) {
/* 182 */     return (!state.isAir() && state.getFluidState().isEmpty());
/*     */   }
/*     */   
/*     */   public int getSeaLevel() {
/* 186 */     return this.seaLevel;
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
/*     */   @Deprecated
/*     */   public Optional<BlockState> applyMaterialRule(MaterialRules.MaterialRule rule, CarverContext context, Function<BlockPos, RegistryEntry<Biome>> posToBiome, Chunk chunk, ChunkNoiseSampler chunkNoiseSampler, BlockPos pos, boolean hasFluid) {
/* 200 */     MaterialRules.MaterialRuleContext materialRuleContext = new MaterialRules.MaterialRuleContext(this, context.getNoiseConfig(), chunk, chunkNoiseSampler, posToBiome, context.getRegistryManager().getOrThrow(RegistryKeys.BIOME), (HeightContext)context);
/*     */     
/* 202 */     MaterialRules.BlockStateRule blockStateRule = rule.apply(materialRuleContext);
/* 203 */     int i = pos.getX();
/* 204 */     int j = pos.getY();
/* 205 */     int k = pos.getZ();
/* 206 */     materialRuleContext.initHorizontalContext(i, k);
/* 207 */     materialRuleContext.initVerticalContext(1, 1, hasFluid ? (j + 1) : Integer.MIN_VALUE, i, j, k);
/* 208 */     BlockState blockState = blockStateRule.tryApply(i, j, k);
/* 209 */     return Optional.ofNullable(blockState);
/*     */   }
/*     */   
/*     */   private void placeBadlandsPillar(BlockColumn column, int x, int z, int surfaceY, HeightLimitView chunk) {
/* 213 */     double d = 0.2D;
/* 214 */     double e = Math.min(Math.abs(this.badlandsSurfaceNoise.sample(x, 0.0D, z) * 8.25D), this.badlandsPillarNoise.sample(x * 0.2D, 0.0D, z * 0.2D) * 15.0D);
/* 215 */     if (e <= 0.0D)
/* 216 */       return;  double f = 0.75D;
/* 217 */     double g = 1.5D;
/* 218 */     double h = Math.abs(this.badlandsPillarRoofNoise.sample(x * 0.75D, 0.0D, z * 0.75D) * 1.5D);
/* 219 */     double i = 64.0D + Math.min(e * e * 2.5D, Math.ceil(h * 50.0D) + 24.0D);
/* 220 */     int j = MathHelper.floor(i);
/* 221 */     if (surfaceY > j)
/* 222 */       return;  int k; for (k = j; k >= chunk.getBottomY(); k--) {
/* 223 */       BlockState blockState = column.getState(k);
/* 224 */       if (blockState.isOf(this.defaultState.getBlock())) {
/*     */         break;
/*     */       }
/*     */       
/* 228 */       if (blockState.isOf(Blocks.WATER)) {
/*     */         return;
/*     */       }
/*     */     } 
/*     */     
/* 233 */     for (k = j; k >= chunk.getBottomY() && column.getState(k).isAir(); k--) {
/* 234 */       column.setState(k, this.defaultState);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void placeIceberg(int minY, Biome biome, BlockColumn column, BlockPos.Mutable mutablePos, int x, int z, int surfaceY) {
/* 241 */     double j, d = 1.28D;
/* 242 */     double e = Math.min(Math.abs(this.icebergSurfaceNoise.sample(x, 0.0D, z) * 8.25D), this.icebergPillarNoise.sample(x * 1.28D, 0.0D, z * 1.28D) * 15.0D);
/* 243 */     if (e <= 1.8D)
/* 244 */       return;  double f = 1.17D;
/* 245 */     double g = 1.5D;
/* 246 */     double h = Math.abs(this.icebergPillarRoofNoise.sample(x * 1.17D, 0.0D, z * 1.17D) * 1.5D);
/* 247 */     double i = Math.min(e * e * 1.2D, Math.ceil(h * 40.0D) + 14.0D);
/* 248 */     if (biome.shouldGenerateLowerFrozenOceanSurface((BlockPos)mutablePos.set(x, this.seaLevel, z), this.seaLevel)) {
/* 249 */       i -= 2.0D;
/*     */     }
/*     */ 
/*     */     
/* 253 */     if (i > 2.0D) {
/* 254 */       j = this.seaLevel - i - 7.0D;
/* 255 */       i += this.seaLevel;
/*     */     } else {
/* 257 */       i = 0.0D;
/* 258 */       j = 0.0D;
/*     */     } 
/*     */     
/* 261 */     double k = i;
/* 262 */     Random random = this.randomDeriver.split(x, 0, z);
/* 263 */     int l = 2 + random.nextInt(4);
/* 264 */     int m = this.seaLevel + 18 + random.nextInt(10);
/* 265 */     int n = 0;
/*     */     
/* 267 */     for (int o = Math.max(surfaceY, (int)k + 1); o >= minY; o--) {
/* 268 */       if ((column.getState(o).isAir() && o < (int)k && random.nextDouble() > 0.01D) || (column.getState(o).isOf(Blocks.WATER) && o > (int)j && o < this.seaLevel && j != 0.0D && random.nextDouble() > 0.15D))
/*     */       {
/* 270 */         if (n <= l && o > m) {
/* 271 */           column.setState(o, SNOW_BLOCK);
/* 272 */           n++;
/*     */         } else {
/* 274 */           column.setState(o, PACKED_ICE);
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private static BlockState[] createTerracottaBands(Random random) {
/* 282 */     BlockState[] blockStates = new BlockState[192];
/* 283 */     Arrays.fill((Object[])blockStates, TERRACOTTA);
/*     */     int i;
/* 285 */     for (i = 0; i < blockStates.length; i++) {
/* 286 */       i += random.nextInt(5) + 1;
/* 287 */       if (i < blockStates.length) {
/* 288 */         blockStates[i] = ORANGE_TERRACOTTA;
/*     */       }
/*     */     } 
/*     */     
/* 292 */     addTerracottaBands(random, blockStates, 1, YELLOW_TERRACOTTA);
/* 293 */     addTerracottaBands(random, blockStates, 2, BROWN_TERRACOTTA);
/* 294 */     addTerracottaBands(random, blockStates, 1, RED_TERRACOTTA);
/* 295 */     i = random.nextBetween(9, 15);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 308 */     for (int j = 0, k = 0; j < i && k < blockStates.length; ) {
/*     */       blockStates[k] = WHITE_TERRACOTTA; if (k - 1 > 0 && random.nextBoolean())
/*     */         blockStates[k - 1] = LIGHT_GRAY_TERRACOTTA; 
/* 311 */     }  return blockStates;
/*     */   }
/*     */   
/*     */   private static void addTerracottaBands(Random random, BlockState[] terracottaBands, int minBandSize, BlockState state) {
/* 315 */     int i = random.nextBetween(6, 15);
/*     */     
/* 317 */     for (int j = 0; j < i; j++) {
/* 318 */       int k = minBandSize + random.nextInt(3);
/* 319 */       int l = random.nextInt(terracottaBands.length);
/*     */       
/* 321 */       for (int m = 0; l + m < terracottaBands.length && m < k; m++) {
/* 322 */         terracottaBands[l + m] = state;
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   protected BlockState getTerracottaBlock(int x, int y, int z) {
/* 328 */     int i = (int)Math.round(this.terracottaBandsOffsetNoise.sample(x, 0.0D, z) * 4.0D);
/* 329 */     return this.terracottaBands[(y + i + this.terracottaBands.length) % this.terracottaBands.length];
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\surfacebuilder\SurfaceBuilder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */