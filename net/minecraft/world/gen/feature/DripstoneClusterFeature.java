/*     */ package net.minecraft.world.gen.feature;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import java.util.Optional;
/*     */ import java.util.OptionalInt;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.floatprovider.ClampedNormalFloatProvider;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.TestableWorld;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.gen.feature.util.CaveSurface;
/*     */ import net.minecraft.world.gen.feature.util.DripstoneHelper;
/*     */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*     */ 
/*     */ public class DripstoneClusterFeature extends Feature<DripstoneClusterFeatureConfig> {
/*     */   public DripstoneClusterFeature(Codec<DripstoneClusterFeatureConfig> codec) {
/*  25 */     super(codec);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean generate(FeatureContext<DripstoneClusterFeatureConfig> context) {
/*  30 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/*  31 */     BlockPos blockPos = context.getOrigin();
/*  32 */     DripstoneClusterFeatureConfig dripstoneClusterFeatureConfig = (DripstoneClusterFeatureConfig)context.getConfig();
/*  33 */     Random random = context.getRandom();
/*  34 */     if (!DripstoneHelper.canGenerate((WorldAccess)structureWorldAccess, blockPos)) {
/*  35 */       return false;
/*     */     }
/*  37 */     int i = dripstoneClusterFeatureConfig.height.get(random);
/*  38 */     float f = dripstoneClusterFeatureConfig.wetness.get(random);
/*  39 */     float g = dripstoneClusterFeatureConfig.density.get(random);
/*  40 */     int j = dripstoneClusterFeatureConfig.radius.get(random);
/*  41 */     int k = dripstoneClusterFeatureConfig.radius.get(random);
/*     */     
/*  43 */     for (int l = -j; l <= j; l++) {
/*  44 */       for (int m = -k; m <= k; m++) {
/*  45 */         double d = dripstoneChance(j, k, l, m, dripstoneClusterFeatureConfig);
/*  46 */         BlockPos blockPos2 = blockPos.add(l, 0, m);
/*  47 */         generate(structureWorldAccess, random, blockPos2, l, m, f, d, i, g, dripstoneClusterFeatureConfig);
/*     */       } 
/*     */     } 
/*     */     
/*  51 */     return true;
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
/*     */   private void generate(StructureWorldAccess world, Random random, BlockPos pos, int localX, int localZ, float wetness, double dripstoneChance, int height, float density, DripstoneClusterFeatureConfig config) {
/*     */     CaveSurface caveSurface;
/*     */     int l, j, m, t;
/*  68 */     Optional<CaveSurface> optional = CaveSurface.create((TestableWorld)world, pos, config.floorToCeilingSearchRange, DripstoneHelper::canGenerate, DripstoneHelper::cannotGenerate);
/*     */     
/*  70 */     if (optional.isEmpty())
/*  71 */       return;  OptionalInt optionalInt = ((CaveSurface)optional.get()).getCeilingHeight();
/*  72 */     OptionalInt optionalInt2 = ((CaveSurface)optional.get()).getFloorHeight();
/*  73 */     if (optionalInt.isEmpty() && optionalInt2.isEmpty())
/*  74 */       return;  boolean bl = (random.nextFloat() < wetness);
/*     */     
/*  76 */     if (bl && optionalInt2.isPresent() && canWaterSpawn(world, pos.withY(optionalInt2.getAsInt()))) {
/*  77 */       int i = optionalInt2.getAsInt();
/*  78 */       caveSurface = ((CaveSurface)optional.get()).withFloor(OptionalInt.of(i - 1));
/*  79 */       world.setBlockState(pos.withY(i), Blocks.WATER.getDefaultState(), 2);
/*     */     } else {
/*  81 */       caveSurface = optional.get();
/*     */     } 
/*     */     
/*  84 */     OptionalInt optionalInt3 = caveSurface.getFloorHeight();
/*  85 */     boolean bl2 = (random.nextDouble() < dripstoneChance);
/*     */     
/*  87 */     if (optionalInt.isPresent() && bl2 && !isLava((WorldView)world, pos.withY(optionalInt.getAsInt()))) {
/*  88 */       int k; j = config.dripstoneBlockLayerThickness.get(random);
/*  89 */       placeDripstoneBlocks(world, pos.withY(optionalInt.getAsInt()), j, Direction.UP);
/*     */       
/*  91 */       if (optionalInt3.isPresent()) {
/*  92 */         k = Math.min(height, optionalInt.getAsInt() - optionalInt3.getAsInt());
/*     */       } else {
/*  94 */         k = height;
/*     */       } 
/*     */       
/*  97 */       l = getHeight(random, localX, localZ, density, k, config);
/*     */     } else {
/*  99 */       l = 0;
/*     */     } 
/*     */     
/* 102 */     boolean bl3 = (random.nextDouble() < dripstoneChance);
/*     */     
/* 104 */     if (optionalInt3.isPresent() && bl3 && !isLava((WorldView)world, pos.withY(optionalInt3.getAsInt()))) {
/* 105 */       m = config.dripstoneBlockLayerThickness.get(random);
/* 106 */       placeDripstoneBlocks(world, pos.withY(optionalInt3.getAsInt()), m, Direction.DOWN);
/* 107 */       if (optionalInt.isPresent()) {
/* 108 */         j = Math.max(0, l + MathHelper.nextBetween(random, -config.maxStalagmiteStalactiteHeightDiff, config.maxStalagmiteStalactiteHeightDiff));
/*     */       } else {
/* 110 */         j = getHeight(random, localX, localZ, density, height, config);
/*     */       } 
/*     */     } else {
/* 113 */       j = 0;
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 118 */     if (optionalInt.isPresent() && optionalInt3.isPresent() && optionalInt.getAsInt() - l <= optionalInt3.getAsInt() + j) {
/* 119 */       int n = optionalInt3.getAsInt();
/* 120 */       int o = optionalInt.getAsInt();
/* 121 */       int p = Math.max(o - l, n + 1);
/* 122 */       int q = Math.min(n + j, o - 1);
/* 123 */       int r = MathHelper.nextBetween(random, p, q + 1);
/* 124 */       int s = r - 1;
/* 125 */       m = o - r;
/* 126 */       t = s - n;
/*     */     } else {
/* 128 */       m = l;
/* 129 */       t = j;
/*     */     } 
/*     */     
/* 132 */     boolean bl4 = (random.nextBoolean() && m > 0 && t > 0 && caveSurface.getOptionalHeight().isPresent() && m + t == caveSurface.getOptionalHeight().getAsInt());
/* 133 */     if (optionalInt.isPresent()) {
/* 134 */       DripstoneHelper.generatePointedDripstone((WorldAccess)world, pos.withY(optionalInt.getAsInt() - 1), Direction.DOWN, m, bl4);
/*     */     }
/*     */     
/* 137 */     if (optionalInt3.isPresent()) {
/* 138 */       DripstoneHelper.generatePointedDripstone((WorldAccess)world, pos.withY(optionalInt3.getAsInt() + 1), Direction.UP, t, bl4);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean isLava(WorldView world, BlockPos pos) {
/* 145 */     return world.getBlockState(pos).isOf(Blocks.LAVA);
/*     */   }
/*     */   
/*     */   private int getHeight(Random random, int localX, int localZ, float density, int height, DripstoneClusterFeatureConfig config) {
/* 149 */     if (random.nextFloat() > density) {
/* 150 */       return 0;
/*     */     }
/* 152 */     int i = Math.abs(localX) + Math.abs(localZ);
/* 153 */     float f = (float)MathHelper.clampedMap(i, 0.0D, config.maxDistanceFromCenterAffectingHeightBias, height / 2.0D, 0.0D);
/* 154 */     return (int)clampedGaussian(random, 0.0F, height, f, config.heightDeviation);
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean canWaterSpawn(StructureWorldAccess world, BlockPos pos) {
/* 159 */     BlockState blockState = world.getBlockState(pos);
/* 160 */     if (blockState.isOf(Blocks.WATER) || blockState.isOf(Blocks.DRIPSTONE_BLOCK) || blockState.isOf(Blocks.POINTED_DRIPSTONE))
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 173 */       return false; }  if (world.getBlockState(pos.up()).getFluidState().isIn(FluidTags.WATER))
/*     */       return false;  for (Direction direction : Direction.Type.HORIZONTAL) {
/*     */       if (!isStoneOrWater((WorldAccess)world, pos.offset(direction)))
/*     */         return false; 
/*     */     } 
/* 178 */     return isStoneOrWater((WorldAccess)world, pos.down()); } private boolean isStoneOrWater(WorldAccess world, BlockPos pos) { BlockState blockState = world.getBlockState(pos);
/* 179 */     return (blockState.isIn(BlockTags.BASE_STONE_OVERWORLD) || blockState.getFluidState().isIn(FluidTags.WATER)); }
/*     */ 
/*     */   
/*     */   private void placeDripstoneBlocks(StructureWorldAccess world, BlockPos pos, int height, Direction direction) {
/* 183 */     BlockPos.Mutable mutable = pos.mutableCopy();
/*     */     
/* 185 */     for (int i = 0; i < height; i++) {
/* 186 */       if (!DripstoneHelper.generateDripstoneBlock((WorldAccess)world, (BlockPos)mutable)) {
/*     */         return;
/*     */       }
/*     */       
/* 190 */       mutable.move(direction);
/*     */     } 
/*     */   }
/*     */   
/*     */   private double dripstoneChance(int radiusX, int radiusZ, int localX, int localZ, DripstoneClusterFeatureConfig config) {
/* 195 */     int i = radiusX - Math.abs(localX);
/* 196 */     int j = radiusZ - Math.abs(localZ);
/* 197 */     int k = Math.min(i, j);
/*     */     
/* 199 */     return MathHelper.clampedMap(k, 0.0F, config.maxDistanceFromCenterAffectingChanceOfDripstoneColumn, config.chanceOfDripstoneColumnAtMaxDistanceFromCenter, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   private static float clampedGaussian(Random random, float min, float max, float mean, float deviation) {
/* 204 */     return ClampedNormalFloatProvider.get(random, mean, deviation, min, max);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\DripstoneClusterFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */