/*     */ package net.minecraft.world.gen.chunk;
/*     */ 
/*     */ import java.util.Arrays;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.math.random.RandomSplitter;
/*     */ import net.minecraft.world.biome.source.util.VanillaBiomeParameters;
/*     */ import net.minecraft.world.dimension.DimensionType;
/*     */ import net.minecraft.world.gen.densityfunction.DensityFunction;
/*     */ import net.minecraft.world.gen.noise.NoiseRouter;
/*     */ import org.apache.commons.lang3.mutable.MutableDouble;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public interface AquiferSampler
/*     */ {
/*     */   static AquiferSampler aquifer(ChunkNoiseSampler chunkNoiseSampler, ChunkPos chunkPos, NoiseRouter noiseRouter, RandomSplitter randomSplitter, int minimumY, int height, FluidLevelSampler fluidLevelSampler) {
/*  29 */     return new Impl(chunkNoiseSampler, chunkPos, noiseRouter, randomSplitter, minimumY, height, fluidLevelSampler);
/*     */   }
/*     */   
/*     */   static AquiferSampler seaLevel(FluidLevelSampler fluidLevelSampler) {
/*  33 */     return new AquiferSampler(fluidLevelSampler)
/*     */       {
/*     */         @Nullable
/*     */         public BlockState apply(DensityFunction.NoisePos pos, double density) {
/*  37 */           return (density > 0.0D) ? null : this.field_34577.getFluidLevel(pos.blockX(), pos.blockY(), pos.blockZ()).getBlockState(pos.blockY());
/*     */         }
/*     */ 
/*     */         
/*     */         public boolean needsFluidTick() {
/*  42 */           return false;
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   BlockState apply(DensityFunction.NoisePos paramNoisePos, double paramDouble);
/*     */ 
/*     */   
/*     */   boolean needsFluidTick();
/*     */ 
/*     */   
/*     */   public static class Impl
/*     */     implements AquiferSampler
/*     */   {
/*     */     private static final int field_31451 = 10;
/*     */     
/*     */     private static final int field_31452 = 9;
/*     */     
/*     */     private static final int field_31453 = 10;
/*     */     
/*     */     private static final int field_31454 = 6;
/*     */     
/*     */     private static final int field_31455 = 3;
/*     */     
/*     */     private static final int field_31456 = 6;
/*     */     
/*     */     private static final int field_31457 = 16;
/*     */     
/*     */     private static final int field_31458 = 12;
/*     */     
/*     */     private static final int field_31459 = 16;
/*     */     
/*     */     private static final int field_36220 = 11;
/*     */     
/*     */     private static final double NEEDS_FLUID_TICK_DISTANCE_THRESHOLD = maxDistance(MathHelper.square(10), MathHelper.square(12));
/*     */     
/*     */     private final ChunkNoiseSampler chunkNoiseSampler;
/*     */     
/*     */     private final DensityFunction barrierNoise;
/*     */     
/*     */     private final DensityFunction fluidLevelFloodednessNoise;
/*     */     
/*     */     private final DensityFunction fluidLevelSpreadNoise;
/*     */     private final DensityFunction fluidTypeNoise;
/*     */     private final RandomSplitter randomDeriver;
/*     */     private final AquiferSampler.FluidLevel[] waterLevels;
/*     */     private final long[] blockPositions;
/*     */     private final AquiferSampler.FluidLevelSampler fluidLevelSampler;
/*     */     private final DensityFunction erosionDensityFunction;
/*     */     private final DensityFunction depthDensityFunction;
/*     */     private boolean needsFluidTick;
/*     */     private final int startX;
/*     */     private final int startY;
/*     */     private final int startZ;
/*     */     private final int sizeX;
/*     */     private final int sizeZ;
/*     */     private static final int[][] CHUNK_POS_OFFSETS = new int[][] { 
/*     */         { 0, 0 }, { -2, -1 }, { -1, -1 }, { 0, -1 }, { 1, -1 }, { -3, 0 }, { -2, 0 }, { -1, 0 }, { 1, 0 }, { -2, 1 }, 
/*     */         { -1, 1 }, { 0, 1 }, { 1, 1 } };
/*     */     
/*     */     Impl(ChunkNoiseSampler chunkNoiseSampler, ChunkPos chunkPos, NoiseRouter noiseRouter, RandomSplitter randomSplitter, int minimumY, int height, AquiferSampler.FluidLevelSampler fluidLevelSampler) {
/* 105 */       this.chunkNoiseSampler = chunkNoiseSampler;
/* 106 */       this.barrierNoise = noiseRouter.barrierNoise();
/* 107 */       this.fluidLevelFloodednessNoise = noiseRouter.fluidLevelFloodednessNoise();
/* 108 */       this.fluidLevelSpreadNoise = noiseRouter.fluidLevelSpreadNoise();
/* 109 */       this.fluidTypeNoise = noiseRouter.lavaNoise();
/* 110 */       this.erosionDensityFunction = noiseRouter.erosion();
/* 111 */       this.depthDensityFunction = noiseRouter.depth();
/* 112 */       this.randomDeriver = randomSplitter;
/* 113 */       this.startX = getLocalX(chunkPos.getStartX()) - 1;
/* 114 */       this.fluidLevelSampler = fluidLevelSampler;
/* 115 */       int i = getLocalX(chunkPos.getEndX()) + 1;
/* 116 */       this.sizeX = i - this.startX + 1;
/* 117 */       this.startY = getLocalY(minimumY) - 1;
/* 118 */       int j = getLocalY(minimumY + height) + 1;
/* 119 */       int k = j - this.startY + 1;
/* 120 */       this.startZ = getLocalZ(chunkPos.getStartZ()) - 1;
/* 121 */       int l = getLocalZ(chunkPos.getEndZ()) + 1;
/* 122 */       this.sizeZ = l - this.startZ + 1;
/* 123 */       int m = this.sizeX * k * this.sizeZ;
/* 124 */       this.waterLevels = new AquiferSampler.FluidLevel[m];
/* 125 */       this.blockPositions = new long[m];
/* 126 */       Arrays.fill(this.blockPositions, Long.MAX_VALUE);
/*     */     }
/*     */     
/*     */     private int index(int x, int y, int z) {
/* 130 */       int i = x - this.startX;
/* 131 */       int j = y - this.startY;
/* 132 */       int k = z - this.startZ;
/* 133 */       return (j * this.sizeZ + k) * this.sizeX + i;
/*     */     }
/*     */ 
/*     */     
/*     */     @Nullable
/*     */     public BlockState apply(DensityFunction.NoisePos pos, double density) {
/* 139 */       int i = pos.blockX();
/* 140 */       int j = pos.blockY();
/* 141 */       int k = pos.blockZ();
/* 142 */       if (density > 0.0D) {
/* 143 */         this.needsFluidTick = false;
/* 144 */         return null;
/*     */       } 
/* 146 */       AquiferSampler.FluidLevel fluidLevel = this.fluidLevelSampler.getFluidLevel(i, j, k);
/* 147 */       if (fluidLevel.getBlockState(j).isOf(Blocks.LAVA)) {
/* 148 */         this.needsFluidTick = false;
/* 149 */         return Blocks.LAVA.getDefaultState();
/*     */       } 
/* 151 */       int l = Math.floorDiv(i - 5, 16);
/* 152 */       int m = Math.floorDiv(j + 1, 12);
/* 153 */       int n = Math.floorDiv(k - 5, 16);
/* 154 */       int o = Integer.MAX_VALUE;
/* 155 */       int p = Integer.MAX_VALUE;
/* 156 */       int q = Integer.MAX_VALUE;
/* 157 */       int r = Integer.MAX_VALUE;
/* 158 */       long s = 0L;
/* 159 */       long t = 0L;
/* 160 */       long u = 0L;
/* 161 */       long v = 0L;
/*     */       
/* 163 */       for (int w = 0; w <= 1; w++) {
/* 164 */         for (int x = -1; x <= 1; x++) {
/* 165 */           for (int y = 0; y <= 1; y++) {
/* 166 */             long ae; int z = l + w;
/* 167 */             int aa = m + x;
/* 168 */             int ab = n + y;
/* 169 */             int ac = index(z, aa, ab);
/* 170 */             long ad = this.blockPositions[ac];
/*     */             
/* 172 */             if (ad != Long.MAX_VALUE) {
/* 173 */               ae = ad;
/*     */             } else {
/* 175 */               Random random = this.randomDeriver.split(z, aa, ab);
/* 176 */               ae = BlockPos.asLong(z * 16 + random.nextInt(10), aa * 12 + random.nextInt(9), ab * 16 + random.nextInt(10));
/* 177 */               this.blockPositions[ac] = ae;
/*     */             } 
/*     */             
/* 180 */             int af = BlockPos.unpackLongX(ae) - i;
/* 181 */             int ag = BlockPos.unpackLongY(ae) - j;
/* 182 */             int ah = BlockPos.unpackLongZ(ae) - k;
/* 183 */             int ai = af * af + ag * ag + ah * ah;
/* 184 */             if (o >= ai) {
/* 185 */               v = u;
/* 186 */               u = t;
/* 187 */               t = s;
/* 188 */               s = ae;
/* 189 */               r = q;
/* 190 */               q = p;
/* 191 */               p = o;
/* 192 */               o = ai;
/* 193 */             } else if (p >= ai) {
/* 194 */               v = u;
/* 195 */               u = t;
/* 196 */               t = ae;
/* 197 */               r = q;
/* 198 */               q = p;
/* 199 */               p = ai;
/* 200 */             } else if (q >= ai) {
/* 201 */               v = u;
/* 202 */               u = ae;
/* 203 */               r = q;
/* 204 */               q = ai;
/* 205 */             } else if (r >= ai) {
/* 206 */               v = ae;
/* 207 */               r = ai;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 213 */       AquiferSampler.FluidLevel fluidLevel2 = getWaterLevel(s);
/* 214 */       double d = maxDistance(o, p);
/* 215 */       BlockState blockState = fluidLevel2.getBlockState(j);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 224 */       BlockState blockState2 = blockState; if (d <= 0.0D) { if (d >= NEEDS_FLUID_TICK_DISTANCE_THRESHOLD) { AquiferSampler.FluidLevel fluidLevel3 = getWaterLevel(t); this.needsFluidTick = !fluidLevel2.equals(fluidLevel3); } else { this.needsFluidTick = false; }  return blockState2; }
/* 225 */        if (blockState.isOf(Blocks.WATER) && this.fluidLevelSampler.getFluidLevel(i, j - 1, k).getBlockState(j - 1).isOf(Blocks.LAVA)) {
/* 226 */         this.needsFluidTick = true;
/* 227 */         return blockState2;
/*     */       } 
/* 229 */       MutableDouble mutableDouble = new MutableDouble(Double.NaN);
/* 230 */       AquiferSampler.FluidLevel fluidLevel4 = getWaterLevel(t);
/* 231 */       double e = d * calculateDensity(pos, mutableDouble, fluidLevel2, fluidLevel4);
/* 232 */       if (density + e > 0.0D) {
/* 233 */         this.needsFluidTick = false;
/* 234 */         return null;
/*     */       } 
/* 236 */       AquiferSampler.FluidLevel fluidLevel5 = getWaterLevel(u);
/* 237 */       double f = maxDistance(o, q);
/* 238 */       if (f > 0.0D) {
/* 239 */         double d1 = d * f * calculateDensity(pos, mutableDouble, fluidLevel2, fluidLevel5);
/* 240 */         if (density + d1 > 0.0D) {
/* 241 */           this.needsFluidTick = false;
/* 242 */           return null;
/*     */         } 
/*     */       } 
/*     */       
/* 246 */       double g = maxDistance(p, q);
/* 247 */       if (g > 0.0D) {
/* 248 */         double h = d * g * calculateDensity(pos, mutableDouble, fluidLevel4, fluidLevel5);
/* 249 */         if (density + h > 0.0D) {
/* 250 */           this.needsFluidTick = false;
/* 251 */           return null;
/*     */         } 
/*     */       } 
/*     */       
/* 255 */       boolean bl = !fluidLevel2.equals(fluidLevel4);
/* 256 */       boolean bl2 = (g >= NEEDS_FLUID_TICK_DISTANCE_THRESHOLD && !fluidLevel4.equals(fluidLevel5));
/* 257 */       boolean bl3 = (f >= NEEDS_FLUID_TICK_DISTANCE_THRESHOLD && !fluidLevel2.equals(fluidLevel5));
/* 258 */       if (bl || bl2 || bl3) {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 263 */         this.needsFluidTick = true;
/*     */       } else {
/*     */         this.needsFluidTick = (f >= NEEDS_FLUID_TICK_DISTANCE_THRESHOLD && maxDistance(o, r) >= NEEDS_FLUID_TICK_DISTANCE_THRESHOLD && !fluidLevel2.equals(getWaterLevel(v)));
/* 266 */       }  return blockState2;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean needsFluidTick() {
/* 275 */       return this.needsFluidTick;
/*     */     }
/*     */     
/*     */     private static double maxDistance(int i, int a) {
/* 279 */       double d = 25.0D;
/* 280 */       return 1.0D - Math.abs(a - i) / 25.0D;
/*     */     }
/*     */ 
/*     */     
/*     */     private double calculateDensity(DensityFunction.NoisePos pos, MutableDouble mutableDouble, AquiferSampler.FluidLevel fluidLevel, AquiferSampler.FluidLevel fluidLevel2) {
/*     */       double q, r;
/* 286 */       int i = pos.blockY();
/* 287 */       BlockState blockState = fluidLevel.getBlockState(i);
/* 288 */       BlockState blockState2 = fluidLevel2.getBlockState(i);
/* 289 */       if ((blockState.isOf(Blocks.LAVA) && blockState2.isOf(Blocks.WATER)) || (blockState.isOf(Blocks.WATER) && blockState2.isOf(Blocks.LAVA)))
/*     */       {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 339 */         return 2.0D; }  int j = Math.abs(fluidLevel.y - fluidLevel2.y); if (j == 0)
/*     */         return 0.0D;  double d = 0.5D * (fluidLevel.y + fluidLevel2.y); double e = i + 0.5D - d; double f = j / 2.0D; double g = 0.0D; double h = 2.5D; double k = 1.5D; double l = 3.0D; double m = 10.0D; double n = 3.0D; double o = f - Math.abs(e); if (e > 0.0D) { double d1 = 0.0D + o; if (d1 > 0.0D) { q = d1 / 1.5D; } else { q = d1 / 2.5D; }  } else { double d1 = 3.0D + o; if (d1 > 0.0D) { q = d1 / 3.0D; } else { q = d1 / 10.0D; }  }  double p = 2.0D; if (q < -2.0D || q > 2.0D) { r = 0.0D; }
/*     */       else { double s = mutableDouble.getValue().doubleValue(); if (Double.isNaN(s)) { double t = this.barrierNoise.sample(pos); mutableDouble.setValue(t); r = t; }
/*     */         else { r = s; }
/*     */          }
/* 344 */        return 2.0D * (r + q); } private int getLocalX(int x) { return Math.floorDiv(x, 16); }
/*     */ 
/*     */     
/*     */     private int getLocalY(int y) {
/* 348 */       return Math.floorDiv(y, 12);
/*     */     }
/*     */     
/*     */     private int getLocalZ(int z) {
/* 352 */       return Math.floorDiv(z, 16);
/*     */     }
/*     */     
/*     */     private AquiferSampler.FluidLevel getWaterLevel(long pos) {
/* 356 */       int i = BlockPos.unpackLongX(pos);
/* 357 */       int j = BlockPos.unpackLongY(pos);
/* 358 */       int k = BlockPos.unpackLongZ(pos);
/* 359 */       int l = getLocalX(i);
/* 360 */       int m = getLocalY(j);
/* 361 */       int n = getLocalZ(k);
/* 362 */       int o = index(l, m, n);
/* 363 */       AquiferSampler.FluidLevel fluidLevel = this.waterLevels[o];
/* 364 */       if (fluidLevel != null) {
/* 365 */         return fluidLevel;
/*     */       }
/* 367 */       AquiferSampler.FluidLevel fluidLevel2 = getFluidLevel(i, j, k);
/* 368 */       this.waterLevels[o] = fluidLevel2;
/* 369 */       return fluidLevel2;
/*     */     }
/*     */ 
/*     */     
/*     */     private AquiferSampler.FluidLevel getFluidLevel(int blockX, int blockY, int blockZ) {
/* 374 */       AquiferSampler.FluidLevel fluidLevel = this.fluidLevelSampler.getFluidLevel(blockX, blockY, blockZ);
/* 375 */       int i = Integer.MAX_VALUE;
/* 376 */       int j = blockY + 12;
/* 377 */       int k = blockY - 12;
/* 378 */       boolean bl = false;
/*     */       
/* 380 */       for (int[] is : CHUNK_POS_OFFSETS) {
/* 381 */         int l = blockX + ChunkSectionPos.getBlockCoord(is[0]);
/* 382 */         int m = blockZ + ChunkSectionPos.getBlockCoord(is[1]);
/* 383 */         int n = this.chunkNoiseSampler.estimateSurfaceHeight(l, m);
/* 384 */         int o = n + 8;
/* 385 */         boolean bl2 = (is[0] == 0 && is[1] == 0);
/* 386 */         if (bl2 && k > o) {
/* 387 */           return fluidLevel;
/*     */         }
/*     */         
/* 390 */         boolean bl3 = (j > o);
/* 391 */         if (bl3 || bl2) {
/* 392 */           AquiferSampler.FluidLevel fluidLevel2 = this.fluidLevelSampler.getFluidLevel(l, o, m);
/* 393 */           if (!fluidLevel2.getBlockState(o).isAir()) {
/* 394 */             if (bl2) {
/* 395 */               bl = true;
/*     */             }
/*     */             
/* 398 */             if (bl3) {
/* 399 */               return fluidLevel2;
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/* 404 */         i = Math.min(i, n);
/*     */       } 
/*     */       
/* 407 */       int p = getFluidBlockY(blockX, blockY, blockZ, fluidLevel, i, bl);
/* 408 */       return new AquiferSampler.FluidLevel(p, getFluidBlockState(blockX, blockY, blockZ, fluidLevel, p));
/*     */     } private int getFluidBlockY(int blockX, int blockY, int blockZ, AquiferSampler.FluidLevel defaultFluidLevel, int surfaceHeightEstimate, boolean bl) {
/*     */       double d, e;
/*     */       int i;
/* 412 */       DensityFunction.UnblendedNoisePos unblendedNoisePos = new DensityFunction.UnblendedNoisePos(blockX, blockY, blockZ);
/*     */ 
/*     */       
/* 415 */       if (VanillaBiomeParameters.inDeepDarkParameters(this.erosionDensityFunction, this.depthDensityFunction, (DensityFunction.NoisePos)unblendedNoisePos)) {
/* 416 */         d = -1.0D;
/* 417 */         e = -1.0D;
/*     */       } else {
/* 419 */         i = surfaceHeightEstimate + 8 - blockY;
/* 420 */         int j = 64;
/* 421 */         double f = bl ? MathHelper.clampedMap(i, 0.0D, 64.0D, 1.0D, 0.0D) : 0.0D;
/* 422 */         double g = MathHelper.clamp(this.fluidLevelFloodednessNoise.sample((DensityFunction.NoisePos)unblendedNoisePos), -1.0D, 1.0D);
/* 423 */         double h = MathHelper.map(f, 1.0D, 0.0D, -0.3D, 0.8D);
/* 424 */         double k = MathHelper.map(f, 1.0D, 0.0D, -0.8D, 0.4D);
/* 425 */         d = g - k;
/* 426 */         e = g - h;
/*     */       } 
/*     */ 
/*     */       
/* 430 */       if (e > 0.0D) {
/* 431 */         i = defaultFluidLevel.y;
/* 432 */       } else if (d > 0.0D) {
/* 433 */         i = getNoiseBasedFluidLevel(blockX, blockY, blockZ, surfaceHeightEstimate);
/*     */       } else {
/* 435 */         i = DimensionType.field_35479;
/*     */       } 
/*     */       
/* 438 */       return i;
/*     */     }
/*     */     
/*     */     private int getNoiseBasedFluidLevel(int blockX, int blockY, int blockZ, int surfaceHeightEstimate) {
/* 442 */       int i = 16;
/* 443 */       int j = 40;
/* 444 */       int k = Math.floorDiv(blockX, 16);
/* 445 */       int l = Math.floorDiv(blockY, 40);
/* 446 */       int m = Math.floorDiv(blockZ, 16);
/* 447 */       int n = l * 40 + 20;
/* 448 */       int o = 10;
/* 449 */       double d = this.fluidLevelSpreadNoise.sample((DensityFunction.NoisePos)new DensityFunction.UnblendedNoisePos(k, l, m)) * 10.0D;
/* 450 */       int p = MathHelper.roundDownToMultiple(d, 3);
/* 451 */       int q = n + p;
/* 452 */       return Math.min(surfaceHeightEstimate, q);
/*     */     }
/*     */     
/*     */     private BlockState getFluidBlockState(int blockX, int blockY, int blockZ, AquiferSampler.FluidLevel defaultFluidLevel, int fluidLevel) {
/* 456 */       BlockState blockState = defaultFluidLevel.state;
/* 457 */       if (fluidLevel <= -10 && fluidLevel != DimensionType.field_35479 && defaultFluidLevel.state != Blocks.LAVA.getDefaultState()) {
/* 458 */         int i = 64;
/* 459 */         int j = 40;
/* 460 */         int k = Math.floorDiv(blockX, 64);
/* 461 */         int l = Math.floorDiv(blockY, 40);
/* 462 */         int m = Math.floorDiv(blockZ, 64);
/* 463 */         double d = this.fluidTypeNoise.sample((DensityFunction.NoisePos)new DensityFunction.UnblendedNoisePos(k, l, m));
/* 464 */         if (Math.abs(d) > 0.3D) {
/* 465 */           blockState = Blocks.LAVA.getDefaultState();
/*     */         }
/*     */       } 
/*     */       
/* 469 */       return blockState; } } public static final class FluidLevel extends Record { final int y; final BlockState state; public FluidLevel(int y, BlockState state) { this.y = y; this.state = state; } public BlockState getBlockState(int y) { return (y < this.y) ? this.state : Blocks.AIR.getDefaultState(); }
/*     */ 
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/chunk/AquiferSampler$FluidLevel;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/chunk/AquiferSampler$FluidLevel;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/chunk/AquiferSampler$FluidLevel;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/gen/chunk/AquiferSampler$FluidLevel;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/chunk/AquiferSampler$FluidLevel;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/gen/chunk/AquiferSampler$FluidLevel;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public int y() {
/*     */       return this.y;
/*     */     }
/*     */     
/*     */     public BlockState state() {
/*     */       return this.state;
/*     */     } }
/*     */ 
/*     */   
/*     */   public static interface FluidLevelSampler {
/*     */     AquiferSampler.FluidLevel getFluidLevel(int param1Int1, int param1Int2, int param1Int3);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\chunk\AquiferSampler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */