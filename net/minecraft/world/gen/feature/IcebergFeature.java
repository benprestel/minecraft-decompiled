/*     */ package net.minecraft.world.gen.feature;
/*     */ import com.mojang.serialization.Codec;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.ModifiableWorld;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*     */ 
/*     */ public class IcebergFeature extends Feature<SingleStateFeatureConfig> {
/*     */   public IcebergFeature(Codec<SingleStateFeatureConfig> codec) {
/*  16 */     super(codec);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean generate(FeatureContext<SingleStateFeatureConfig> context) {
/*  21 */     BlockPos blockPos = context.getOrigin();
/*  22 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/*  23 */     blockPos = new BlockPos(blockPos.getX(), context.getGenerator().getSeaLevel(), blockPos.getZ());
/*  24 */     Random random = context.getRandom();
/*  25 */     boolean bl = (random.nextDouble() > 0.7D);
/*  26 */     BlockState blockState = ((SingleStateFeatureConfig)context.getConfig()).state;
/*  27 */     double d = random.nextDouble() * 2.0D * Math.PI;
/*  28 */     int i = 11 - random.nextInt(5);
/*  29 */     int j = 3 + random.nextInt(3);
/*  30 */     boolean bl2 = (random.nextDouble() > 0.7D);
/*  31 */     int k = 11;
/*  32 */     int l = bl2 ? (random.nextInt(6) + 6) : (random.nextInt(15) + 3);
/*  33 */     if (!bl2 && random.nextDouble() > 0.9D) {
/*  34 */       l += random.nextInt(19) + 7;
/*     */     }
/*     */     
/*  37 */     int m = Math.min(l + random.nextInt(11), 18);
/*  38 */     int n = Math.min(l + random.nextInt(7) - random.nextInt(5), 11);
/*  39 */     int o = bl2 ? i : 11;
/*     */     int p;
/*  41 */     for (p = -o; p < o; p++) {
/*  42 */       for (int q = -o; q < o; q++) {
/*  43 */         for (int r = 0; r < l; r++) {
/*  44 */           int s = bl2 ? method_13417(r, l, n) : method_13419(random, r, l, n);
/*  45 */           if (bl2 || p < s) {
/*  46 */             placeAt((WorldAccess)structureWorldAccess, random, blockPos, l, p, r, q, s, o, bl2, j, d, bl, blockState);
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  52 */     method_13418((WorldAccess)structureWorldAccess, blockPos, n, l, bl2, i);
/*     */     
/*  54 */     for (p = -o; p < o; p++) {
/*  55 */       for (int q = -o; q < o; q++) {
/*  56 */         for (int r = -1; r > -m; r--) {
/*  57 */           int s = bl2 ? MathHelper.ceil(o * (1.0F - (float)Math.pow(r, 2.0D) / m * 8.0F)) : o;
/*  58 */           int t = method_13427(random, -r, m, n);
/*  59 */           if (p < t) {
/*  60 */             placeAt((WorldAccess)structureWorldAccess, random, blockPos, m, p, r, q, t, s, bl2, j, d, bl, blockState);
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  66 */     boolean bl3 = bl2 ? ((random.nextDouble() > 0.1D)) : ((random.nextDouble() > 0.7D));
/*  67 */     if (bl3) {
/*  68 */       method_13428(random, (WorldAccess)structureWorldAccess, n, l, blockPos, bl2, i, d, j);
/*     */     }
/*     */     
/*  71 */     return true;
/*     */   }
/*     */   
/*     */   private void method_13428(Random random, WorldAccess world, int i, int j, BlockPos pos, boolean bl, int k, double d, int l) {
/*  75 */     int m = random.nextBoolean() ? -1 : 1;
/*  76 */     int n = random.nextBoolean() ? -1 : 1;
/*  77 */     int o = random.nextInt(Math.max(i / 2 - 2, 1));
/*  78 */     if (random.nextBoolean()) {
/*  79 */       o = i / 2 + 1 - random.nextInt(Math.max(i - i / 2 - 1, 1));
/*     */     }
/*     */     
/*  82 */     int p = random.nextInt(Math.max(i / 2 - 2, 1));
/*  83 */     if (random.nextBoolean()) {
/*  84 */       p = i / 2 + 1 - random.nextInt(Math.max(i - i / 2 - 1, 1));
/*     */     }
/*     */     
/*  87 */     if (bl) {
/*  88 */       o = p = random.nextInt(Math.max(k - 5, 1));
/*     */     }
/*     */     
/*  91 */     BlockPos blockPos = new BlockPos(m * o, 0, n * p);
/*  92 */     double e = bl ? (d + 1.5707963267948966D) : (random.nextDouble() * 2.0D * Math.PI);
/*     */     int q;
/*  94 */     for (q = 0; q < j - 3; q++) {
/*  95 */       int r = method_13419(random, q, j, i);
/*  96 */       method_13415(r, q, pos, world, false, e, blockPos, k, l);
/*     */     } 
/*     */     
/*  99 */     for (q = -1; q > -j + random.nextInt(5); q--) {
/* 100 */       int r = method_13427(random, -q, j, i);
/* 101 */       method_13415(r, q, pos, world, true, e, blockPos, k, l);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void method_13415(int i, int y, BlockPos pos, WorldAccess world, boolean placeWater, double d, BlockPos blockPos, int j, int k) {
/* 106 */     int l = i + 1 + j / 3;
/* 107 */     int m = Math.min(i - 3, 3) + k / 2 - 1;
/*     */     
/* 109 */     for (int n = -l; n < l; n++) {
/* 110 */       for (int o = -l; o < l; o++) {
/* 111 */         double e = getDistance(n, o, blockPos, l, m, d);
/* 112 */         if (e < 0.0D) {
/* 113 */           BlockPos blockPos2 = pos.add(n, y, o);
/* 114 */           BlockState blockState = world.getBlockState(blockPos2);
/* 115 */           if (isSnowOrIce(blockState) || blockState.isOf(Blocks.SNOW_BLOCK)) {
/* 116 */             if (placeWater) {
/* 117 */               setBlockState((ModifiableWorld)world, blockPos2, Blocks.WATER.getDefaultState());
/*     */             } else {
/* 119 */               setBlockState((ModifiableWorld)world, blockPos2, Blocks.AIR.getDefaultState());
/* 120 */               clearSnowAbove(world, blockPos2);
/*     */             } 
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void clearSnowAbove(WorldAccess world, BlockPos pos) {
/* 129 */     if (world.getBlockState(pos.up()).isOf(Blocks.SNOW)) {
/* 130 */       setBlockState((ModifiableWorld)world, pos.up(), Blocks.AIR.getDefaultState());
/*     */     }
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
/*     */   private void placeAt(WorldAccess world, Random random, BlockPos pos, int height, int offsetX, int offsetY, int offsetZ, int i, int j, boolean bl, int k, double randomSine, boolean placeSnow, BlockState state) {
/* 150 */     double d = bl ? getDistance(offsetX, offsetZ, BlockPos.ORIGIN, j, decreaseValueNearTop(offsetY, height, k), randomSine) : method_13421(offsetX, offsetZ, BlockPos.ORIGIN, i, random);
/*     */ 
/*     */     
/* 153 */     if (d < 0.0D) {
/* 154 */       BlockPos blockPos = pos.add(offsetX, offsetY, offsetZ);
/* 155 */       double e = bl ? -0.5D : (-6 - random.nextInt(3));
/* 156 */       if (d > e && random.nextDouble() > 0.9D) {
/*     */         return;
/*     */       }
/*     */       
/* 160 */       placeBlockOrSnow(blockPos, world, random, height - offsetY, height, bl, placeSnow, state);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void placeBlockOrSnow(BlockPos pos, WorldAccess world, Random random, int heightRemaining, int height, boolean lessSnow, boolean placeSnow, BlockState state) {
/* 167 */     BlockState blockState = world.getBlockState(pos);
/* 168 */     if (blockState.isAir() || blockState.isOf(Blocks.SNOW_BLOCK) || blockState.isOf(Blocks.ICE) || blockState.isOf(Blocks.WATER)) {
/* 169 */       boolean bl = (!lessSnow || random.nextDouble() > 0.05D);
/* 170 */       int i = lessSnow ? 3 : 2;
/* 171 */       if (placeSnow && !blockState.isOf(Blocks.WATER) && heightRemaining <= random.nextInt(Math.max(1, height / i)) + height * 0.6D && bl) {
/* 172 */         setBlockState((ModifiableWorld)world, pos, Blocks.SNOW_BLOCK.getDefaultState());
/*     */       } else {
/* 174 */         setBlockState((ModifiableWorld)world, pos, state);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private int decreaseValueNearTop(int y, int height, int value) {
/* 180 */     int i = value;
/* 181 */     if (y > 0 && height - y <= 3) {
/* 182 */       i -= 4 - height - y;
/*     */     }
/*     */     
/* 185 */     return i;
/*     */   }
/*     */   
/*     */   private double method_13421(int x, int z, BlockPos pos, int i, Random random) {
/* 189 */     float f = 10.0F * MathHelper.clamp(random.nextFloat(), 0.2F, 0.8F) / i;
/* 190 */     return f + Math.pow((x - pos.getX()), 2.0D) + Math.pow((z - pos.getZ()), 2.0D) - Math.pow(i, 2.0D);
/*     */   }
/*     */   
/*     */   private double getDistance(int x, int z, BlockPos pos, int divisor1, int divisor2, double randomSine) {
/* 194 */     return Math.pow(((x - pos.getX()) * Math.cos(randomSine) - (z - pos.getZ()) * Math.sin(randomSine)) / divisor1, 2.0D) + Math.pow(((x - pos.getX()) * Math.sin(randomSine) + (z - pos.getZ()) * Math.cos(randomSine)) / divisor2, 2.0D) - 1.0D;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private int method_13419(Random random, int y, int height, int factor) {
/* 200 */     float f = 3.5F - random.nextFloat();
/* 201 */     float g = (1.0F - (float)Math.pow(y, 2.0D) / height * f) * factor;
/* 202 */     if (height > 15 + random.nextInt(5)) {
/* 203 */       int i = (y < 3 + random.nextInt(6)) ? (y / 2) : y;
/* 204 */       g = (1.0F - i / height * f * 0.4F) * factor;
/*     */     } 
/*     */     
/* 207 */     return MathHelper.ceil(g / 2.0F);
/*     */   }
/*     */   
/*     */   private int method_13417(int y, int height, int factor) {
/* 211 */     float f = 1.0F;
/* 212 */     float g = (1.0F - (float)Math.pow(y, 2.0D) / height * 1.0F) * factor;
/* 213 */     return MathHelper.ceil(g / 2.0F);
/*     */   }
/*     */   
/*     */   private int method_13427(Random random, int y, int height, int factor) {
/* 217 */     float f = 1.0F + random.nextFloat() / 2.0F;
/* 218 */     float g = (1.0F - y / height * f) * factor;
/* 219 */     return MathHelper.ceil(g / 2.0F);
/*     */   }
/*     */   
/*     */   private static boolean isSnowOrIce(BlockState state) {
/* 223 */     return (state.isOf(Blocks.PACKED_ICE) || state.isOf(Blocks.SNOW_BLOCK) || state.isOf(Blocks.BLUE_ICE));
/*     */   }
/*     */   
/*     */   private boolean isAirBelow(BlockView world, BlockPos pos) {
/* 227 */     return world.getBlockState(pos.down()).isAir();
/*     */   }
/*     */   
/*     */   private void method_13418(WorldAccess world, BlockPos pos, int i, int height, boolean bl, int j) {
/* 231 */     int k = bl ? j : (i / 2);
/*     */     
/* 233 */     for (int l = -k; l <= k; l++) {
/* 234 */       for (int m = -k; m <= k; m++) {
/* 235 */         for (int n = 0; n <= height; n++) {
/* 236 */           BlockPos blockPos = pos.add(l, n, m);
/* 237 */           BlockState blockState = world.getBlockState(blockPos);
/* 238 */           if (isSnowOrIce(blockState) || blockState.isOf(Blocks.SNOW))
/* 239 */             if (isAirBelow((BlockView)world, blockPos)) {
/* 240 */               setBlockState((ModifiableWorld)world, blockPos, Blocks.AIR.getDefaultState());
/* 241 */               setBlockState((ModifiableWorld)world, blockPos.up(), Blocks.AIR.getDefaultState());
/* 242 */             } else if (isSnowOrIce(blockState)) {
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 247 */               BlockState[] blockStates = { world.getBlockState(blockPos.west()), world.getBlockState(blockPos.east()), world.getBlockState(blockPos.north()), world.getBlockState(blockPos.south()) };
/*     */               
/* 249 */               int o = 0;
/*     */               
/* 251 */               for (BlockState blockState2 : blockStates) {
/* 252 */                 if (!isSnowOrIce(blockState2)) {
/* 253 */                   o++;
/*     */                 }
/*     */               } 
/*     */               
/* 257 */               if (o >= 3)
/* 258 */                 setBlockState((ModifiableWorld)world, blockPos, Blocks.AIR.getDefaultState()); 
/*     */             }  
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\IcebergFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */