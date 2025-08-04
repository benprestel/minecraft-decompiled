/*     */ package net.minecraft.world.gen.feature;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.serialization.Codec;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.ModifiableWorld;
/*     */ import net.minecraft.world.StructureWorldAccess;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BasaltColumnsFeature
/*     */   extends Feature<BasaltColumnsFeatureConfig>
/*     */ {
/*     */   private static final ImmutableList<Block> CANNOT_REPLACE_BLOCKS = ImmutableList.of(Blocks.LAVA, Blocks.BEDROCK, Blocks.MAGMA_BLOCK, Blocks.SOUL_SAND, Blocks.NETHER_BRICKS, Blocks.NETHER_BRICK_FENCE, Blocks.NETHER_BRICK_STAIRS, Blocks.NETHER_WART, Blocks.CHEST, Blocks.SPAWNER);
/*     */   private static final int field_31495 = 5;
/*     */   private static final int field_31496 = 50;
/*     */   private static final int field_31497 = 8;
/*     */   private static final int field_31498 = 15;
/*     */   
/*     */   public BasaltColumnsFeature(Codec<BasaltColumnsFeatureConfig> codec) {
/*  35 */     super(codec);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean generate(FeatureContext<BasaltColumnsFeatureConfig> context) {
/*  40 */     int i = context.getGenerator().getSeaLevel();
/*  41 */     BlockPos blockPos = context.getOrigin();
/*  42 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/*  43 */     Random random = context.getRandom();
/*  44 */     BasaltColumnsFeatureConfig basaltColumnsFeatureConfig = (BasaltColumnsFeatureConfig)context.getConfig();
/*  45 */     if (!canPlaceAt((WorldAccess)structureWorldAccess, i, blockPos.mutableCopy())) {
/*  46 */       return false;
/*     */     }
/*  48 */     int j = basaltColumnsFeatureConfig.getHeight().get(random);
/*  49 */     boolean bl = (random.nextFloat() < 0.9F);
/*  50 */     int k = Math.min(j, bl ? 5 : 8);
/*  51 */     int l = bl ? 50 : 15;
/*  52 */     boolean bl2 = false;
/*     */     
/*  54 */     for (BlockPos blockPos2 : BlockPos.iterateRandomly(random, l, blockPos.getX() - k, blockPos.getY(), blockPos.getZ() - k, blockPos.getX() + k, blockPos.getY(), blockPos.getZ() + k)) {
/*     */ 
/*     */       
/*  57 */       int m = j - blockPos2.getManhattanDistance((Vec3i)blockPos);
/*  58 */       if (m >= 0) {
/*  59 */         bl2 |= placeBasaltColumn((WorldAccess)structureWorldAccess, i, blockPos2, m, basaltColumnsFeatureConfig.getReach().get(random));
/*     */       }
/*     */     } 
/*     */     
/*  63 */     return bl2;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean placeBasaltColumn(WorldAccess world, int seaLevel, BlockPos pos, int height, int reach) {
/*  68 */     boolean bl = false;
/*     */     
/*  70 */     for (BlockPos blockPos : BlockPos.iterate(pos.getX() - reach, pos.getY(), pos.getZ() - reach, pos.getX() + reach, pos.getY(), pos.getZ() + reach)) {
/*  71 */       int i = blockPos.getManhattanDistance((Vec3i)pos);
/*  72 */       BlockPos blockPos2 = isAirOrLavaOcean(world, seaLevel, blockPos) ? moveDownToGround(world, seaLevel, blockPos.mutableCopy(), i) : moveUpToAir(world, blockPos.mutableCopy(), i);
/*     */ 
/*     */       
/*  75 */       if (blockPos2 == null)
/*  76 */         continue;  int j = height - i / 2;
/*     */       
/*  78 */       for (BlockPos.Mutable mutable = blockPos2.mutableCopy(); j >= 0; j--) {
/*  79 */         if (isAirOrLavaOcean(world, seaLevel, (BlockPos)mutable)) {
/*  80 */           setBlockState((ModifiableWorld)world, (BlockPos)mutable, Blocks.BASALT.getDefaultState());
/*  81 */           mutable.move(Direction.UP);
/*  82 */           bl = true;
/*     */         }
/*  84 */         else if (world.getBlockState((BlockPos)mutable).isOf(Blocks.BASALT)) {
/*     */ 
/*     */ 
/*     */           
/*  88 */           mutable.move(Direction.UP);
/*     */         } else {
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } 
/*  94 */     return bl;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static BlockPos moveDownToGround(WorldAccess world, int seaLevel, BlockPos.Mutable mutablePos, int distance) {
/*  99 */     while (mutablePos.getY() > world.getBottomY() + 1 && distance > 0) {
/* 100 */       distance--;
/* 101 */       if (canPlaceAt(world, seaLevel, mutablePos)) {
/* 102 */         return (BlockPos)mutablePos;
/*     */       }
/*     */       
/* 105 */       mutablePos.move(Direction.DOWN);
/*     */     } 
/*     */     
/* 108 */     return null;
/*     */   }
/*     */   
/*     */   private static boolean canPlaceAt(WorldAccess world, int seaLevel, BlockPos.Mutable mutablePos) {
/* 112 */     if (isAirOrLavaOcean(world, seaLevel, (BlockPos)mutablePos)) {
/*     */ 
/*     */       
/* 115 */       BlockState blockState = world.getBlockState((BlockPos)mutablePos.move(Direction.DOWN));
/* 116 */       mutablePos.move(Direction.UP);
/* 117 */       return (!blockState.isAir() && !CANNOT_REPLACE_BLOCKS.contains(blockState.getBlock()));
/*     */     } 
/*     */     return false;
/*     */   }
/*     */   @Nullable
/*     */   private static BlockPos moveUpToAir(WorldAccess world, BlockPos.Mutable mutablePos, int distance) {
/* 123 */     while (mutablePos.getY() <= world.getTopYInclusive() && distance > 0) {
/* 124 */       distance--;
/* 125 */       BlockState blockState = world.getBlockState((BlockPos)mutablePos);
/* 126 */       if (CANNOT_REPLACE_BLOCKS.contains(blockState.getBlock())) {
/* 127 */         return null;
/*     */       }
/*     */       
/* 130 */       if (blockState.isAir()) {
/* 131 */         return (BlockPos)mutablePos;
/*     */       }
/*     */       
/* 134 */       mutablePos.move(Direction.UP);
/*     */     } 
/*     */     
/* 137 */     return null;
/*     */   }
/*     */   
/*     */   private static boolean isAirOrLavaOcean(WorldAccess world, int seaLevel, BlockPos pos) {
/* 141 */     BlockState blockState = world.getBlockState(pos);
/* 142 */     return (blockState.isAir() || (blockState.isOf(Blocks.LAVA) && pos.getY() <= seaLevel));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\BasaltColumnsFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */