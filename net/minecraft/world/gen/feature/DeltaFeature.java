/*    */ package net.minecraft.world.gen.feature;
/*    */ 
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.ModifiableWorld;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class DeltaFeature extends Feature<DeltaFeatureConfig> {
/*    */   private static final ImmutableList<Block> CANNOT_REPLACE_BLOCKS = ImmutableList.of(Blocks.BEDROCK, Blocks.NETHER_BRICKS, Blocks.NETHER_BRICK_FENCE, Blocks.NETHER_BRICK_STAIRS, Blocks.NETHER_WART, Blocks.CHEST, Blocks.SPAWNER);
/*    */   private static final Direction[] DIRECTIONS = Direction.values();
/*    */   private static final double field_31501 = 0.9D;
/*    */   
/*    */   public DeltaFeature(Codec<DeltaFeatureConfig> codec) {
/* 23 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<DeltaFeatureConfig> context) {
/* 28 */     boolean bl = false;
/* 29 */     Random random = context.getRandom();
/* 30 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 31 */     DeltaFeatureConfig deltaFeatureConfig = (DeltaFeatureConfig)context.getConfig();
/* 32 */     BlockPos blockPos = context.getOrigin();
/* 33 */     boolean bl2 = (random.nextDouble() < 0.9D);
/* 34 */     int i = bl2 ? deltaFeatureConfig.getRimSize().get(random) : 0;
/* 35 */     int j = bl2 ? deltaFeatureConfig.getRimSize().get(random) : 0;
/* 36 */     boolean bl3 = (bl2 && i != 0 && j != 0);
/* 37 */     int k = deltaFeatureConfig.getSize().get(random);
/* 38 */     int l = deltaFeatureConfig.getSize().get(random);
/* 39 */     int m = Math.max(k, l);
/*    */     
/* 41 */     for (BlockPos blockPos2 : BlockPos.iterateOutwards(blockPos, k, 0, l)) {
/* 42 */       if (blockPos2.getManhattanDistance((Vec3i)blockPos) > m) {
/*    */         break;
/*    */       }
/*    */       
/* 46 */       if (canPlace((WorldAccess)structureWorldAccess, blockPos2, deltaFeatureConfig)) {
/* 47 */         if (bl3) {
/* 48 */           bl = true;
/* 49 */           setBlockState((ModifiableWorld)structureWorldAccess, blockPos2, deltaFeatureConfig.getRim());
/*    */         } 
/*    */         
/* 52 */         BlockPos blockPos3 = blockPos2.add(i, 0, j);
/* 53 */         if (canPlace((WorldAccess)structureWorldAccess, blockPos3, deltaFeatureConfig)) {
/* 54 */           bl = true;
/* 55 */           setBlockState((ModifiableWorld)structureWorldAccess, blockPos3, deltaFeatureConfig.getContents());
/*    */         } 
/*    */       } 
/*    */     } 
/*    */     
/* 60 */     return bl;
/*    */   }
/*    */   
/*    */   private static boolean canPlace(WorldAccess world, BlockPos pos, DeltaFeatureConfig config) {
/* 64 */     BlockState blockState = world.getBlockState(pos);
/* 65 */     if (blockState.isOf(config.getContents().getBlock()))
/* 66 */       return false; 
/* 67 */     if (CANNOT_REPLACE_BLOCKS.contains(blockState.getBlock())) {
/* 68 */       return false;
/*    */     }
/* 70 */     for (Direction direction : DIRECTIONS) {
/* 71 */       boolean bl = world.getBlockState(pos.offset(direction)).isAir();
/* 72 */       if ((bl && direction != Direction.UP) || (!bl && direction == Direction.UP)) {
/* 73 */         return false;
/*    */       }
/*    */     } 
/*    */     
/* 77 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\DeltaFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */