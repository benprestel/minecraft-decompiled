/*     */ package net.minecraft.world.gen.feature;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.serialization.Codec;
/*     */ import java.util.List;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.BuddingAmethystBlock;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
/*     */ import net.minecraft.util.math.random.CheckedRandom;
/*     */ import net.minecraft.util.math.random.ChunkRandom;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*     */ 
/*     */ public class GeodeFeature extends Feature<GeodeFeatureConfig> {
/*     */   public GeodeFeature(Codec<GeodeFeatureConfig> codec) {
/*  28 */     super(codec);
/*     */   }
/*     */   private static final Direction[] DIRECTIONS = Direction.values();
/*     */   
/*     */   public boolean generate(FeatureContext<GeodeFeatureConfig> context) {
/*  33 */     GeodeFeatureConfig geodeFeatureConfig = (GeodeFeatureConfig)context.getConfig();
/*  34 */     Random random = context.getRandom();
/*  35 */     BlockPos blockPos = context.getOrigin();
/*  36 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/*  37 */     int i = geodeFeatureConfig.minGenOffset;
/*  38 */     int j = geodeFeatureConfig.maxGenOffset;
/*  39 */     List<Pair<BlockPos, Integer>> list = Lists.newLinkedList();
/*  40 */     int k = geodeFeatureConfig.distributionPoints.get(random);
/*  41 */     ChunkRandom chunkRandom = new ChunkRandom((Random)new CheckedRandom(structureWorldAccess.getSeed()));
/*  42 */     DoublePerlinNoiseSampler doublePerlinNoiseSampler = DoublePerlinNoiseSampler.create((Random)chunkRandom, -4, new double[] { 1.0D });
/*  43 */     List<BlockPos> list2 = Lists.newLinkedList();
/*  44 */     double d = k / geodeFeatureConfig.outerWallDistance.getMax();
/*  45 */     GeodeLayerThicknessConfig geodeLayerThicknessConfig = geodeFeatureConfig.layerThicknessConfig;
/*  46 */     GeodeLayerConfig geodeLayerConfig = geodeFeatureConfig.layerConfig;
/*  47 */     GeodeCrackConfig geodeCrackConfig = geodeFeatureConfig.crackConfig;
/*  48 */     double e = 1.0D / Math.sqrt(geodeLayerThicknessConfig.filling);
/*  49 */     double f = 1.0D / Math.sqrt(geodeLayerThicknessConfig.innerLayer + d);
/*  50 */     double g = 1.0D / Math.sqrt(geodeLayerThicknessConfig.middleLayer + d);
/*  51 */     double h = 1.0D / Math.sqrt(geodeLayerThicknessConfig.outerLayer + d);
/*  52 */     double l = 1.0D / Math.sqrt(geodeCrackConfig.baseCrackSize + random.nextDouble() / 2.0D + ((k > 3) ? d : 0.0D));
/*  53 */     boolean bl = (random.nextFloat() < geodeCrackConfig.generateCrackChance);
/*  54 */     int m = 0;
/*     */     int n;
/*  56 */     for (n = 0; n < k; n++) {
/*  57 */       int o = geodeFeatureConfig.outerWallDistance.get(random);
/*  58 */       int p = geodeFeatureConfig.outerWallDistance.get(random);
/*  59 */       int q = geodeFeatureConfig.outerWallDistance.get(random);
/*  60 */       BlockPos blockPos2 = blockPos.add(o, p, q);
/*  61 */       BlockState blockState = structureWorldAccess.getBlockState(blockPos2);
/*  62 */       if ((blockState.isAir() || blockState.isIn(geodeLayerConfig.invalidBlocks)) && 
/*  63 */         ++m > geodeFeatureConfig.invalidBlocksThreshold) {
/*  64 */         return false;
/*     */       }
/*     */ 
/*     */       
/*  68 */       list.add(Pair.of(blockPos2, Integer.valueOf(geodeFeatureConfig.pointOffset.get(random))));
/*     */     } 
/*     */     
/*  71 */     if (bl) {
/*  72 */       n = random.nextInt(4);
/*  73 */       int o = k * 2 + 1;
/*  74 */       if (n == 0) {
/*  75 */         list2.add(blockPos.add(o, 7, 0));
/*  76 */         list2.add(blockPos.add(o, 5, 0));
/*  77 */         list2.add(blockPos.add(o, 1, 0));
/*  78 */       } else if (n == 1) {
/*  79 */         list2.add(blockPos.add(0, 7, o));
/*  80 */         list2.add(blockPos.add(0, 5, o));
/*  81 */         list2.add(blockPos.add(0, 1, o));
/*  82 */       } else if (n == 2) {
/*  83 */         list2.add(blockPos.add(o, 7, o));
/*  84 */         list2.add(blockPos.add(o, 5, o));
/*  85 */         list2.add(blockPos.add(o, 1, o));
/*     */       } else {
/*  87 */         list2.add(blockPos.add(0, 7, 0));
/*  88 */         list2.add(blockPos.add(0, 5, 0));
/*  89 */         list2.add(blockPos.add(0, 1, 0));
/*     */       } 
/*     */     } 
/*     */     
/*  93 */     List<BlockPos> list3 = Lists.newArrayList();
/*  94 */     Predicate<BlockState> predicate = notInBlockTagPredicate(geodeFeatureConfig.layerConfig.cannotReplace);
/*     */     
/*  96 */     for (BlockPos blockPos3 : BlockPos.iterate(blockPos.add(i, i, i), blockPos.add(j, j, j))) {
/*  97 */       double r = doublePerlinNoiseSampler.sample(blockPos3.getX(), blockPos3.getY(), blockPos3.getZ()) * geodeFeatureConfig.noiseMultiplier;
/*  98 */       double s = 0.0D;
/*  99 */       double t = 0.0D;
/*     */       
/* 101 */       for (Pair<BlockPos, Integer> pair : list) {
/* 102 */         s += MathHelper.inverseSqrt(blockPos3.getSquaredDistance((Vec3i)pair.getFirst()) + ((Integer)pair.getSecond()).intValue()) + r;
/*     */       }
/*     */       
/* 105 */       for (BlockPos blockPos4 : list2) {
/* 106 */         t += MathHelper.inverseSqrt(blockPos3.getSquaredDistance((Vec3i)blockPos4) + geodeCrackConfig.crackPointOffset) + r;
/*     */       }
/*     */       
/* 109 */       if (s < h)
/* 110 */         continue;  if (bl && t >= l && s < e) {
/* 111 */         setBlockStateIf(structureWorldAccess, blockPos3, Blocks.AIR.getDefaultState(), predicate);
/*     */         
/* 113 */         for (Direction direction : DIRECTIONS) {
/* 114 */           BlockPos blockPos5 = blockPos3.offset(direction);
/* 115 */           FluidState fluidState = structureWorldAccess.getFluidState(blockPos5);
/* 116 */           if (!fluidState.isEmpty())
/* 117 */             structureWorldAccess.scheduleFluidTick(blockPos5, fluidState.getFluid(), 0); 
/*     */         }  continue;
/*     */       } 
/* 120 */       if (s >= e) {
/* 121 */         setBlockStateIf(structureWorldAccess, blockPos3, geodeLayerConfig.fillingProvider.get(random, blockPos3), predicate); continue;
/* 122 */       }  if (s >= f) {
/* 123 */         boolean bl2 = (random.nextFloat() < geodeFeatureConfig.useAlternateLayer0Chance);
/* 124 */         if (bl2) {
/* 125 */           setBlockStateIf(structureWorldAccess, blockPos3, geodeLayerConfig.alternateInnerLayerProvider.get(random, blockPos3), predicate);
/*     */         } else {
/* 127 */           setBlockStateIf(structureWorldAccess, blockPos3, geodeLayerConfig.innerLayerProvider.get(random, blockPos3), predicate);
/*     */         } 
/*     */         
/* 130 */         if ((!geodeFeatureConfig.placementsRequireLayer0Alternate || bl2) && random.nextFloat() < geodeFeatureConfig.usePotentialPlacementsChance)
/* 131 */           list3.add(blockPos3.toImmutable());  continue;
/*     */       } 
/* 133 */       if (s >= g) {
/* 134 */         setBlockStateIf(structureWorldAccess, blockPos3, geodeLayerConfig.middleLayerProvider.get(random, blockPos3), predicate); continue;
/* 135 */       }  if (s >= h) {
/* 136 */         setBlockStateIf(structureWorldAccess, blockPos3, geodeLayerConfig.outerLayerProvider.get(random, blockPos3), predicate);
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 141 */     List<BlockState> list4 = geodeLayerConfig.innerBlocks;
/*     */     
/* 143 */     for (BlockPos blockPos2 : list3) {
/* 144 */       BlockState blockState = (BlockState)Util.getRandom(list4, random);
/*     */       
/* 146 */       for (Direction direction2 : DIRECTIONS) {
/* 147 */         if (blockState.contains((Property)Properties.FACING)) {
/* 148 */           blockState = (BlockState)blockState.with((Property)Properties.FACING, (Comparable)direction2);
/*     */         }
/*     */         
/* 151 */         BlockPos blockPos6 = blockPos2.offset(direction2);
/* 152 */         BlockState blockState2 = structureWorldAccess.getBlockState(blockPos6);
/* 153 */         if (blockState.contains((Property)Properties.WATERLOGGED)) {
/* 154 */           blockState = (BlockState)blockState.with((Property)Properties.WATERLOGGED, Boolean.valueOf(blockState2.getFluidState().isStill()));
/*     */         }
/*     */         
/* 157 */         if (BuddingAmethystBlock.canGrowIn(blockState2)) {
/* 158 */           setBlockStateIf(structureWorldAccess, blockPos6, blockState, predicate);
/*     */           
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } 
/* 164 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\GeodeFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */