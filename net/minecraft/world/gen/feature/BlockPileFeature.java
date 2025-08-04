/*    */ package net.minecraft.world.gen.feature;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class BlockPileFeature extends Feature<BlockPileFeatureConfig> {
/*    */   public BlockPileFeature(Codec<BlockPileFeatureConfig> codec) {
/* 16 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<BlockPileFeatureConfig> context) {
/* 21 */     BlockPos blockPos = context.getOrigin();
/* 22 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 23 */     Random random = context.getRandom();
/* 24 */     BlockPileFeatureConfig blockPileFeatureConfig = (BlockPileFeatureConfig)context.getConfig();
/* 25 */     if (blockPos.getY() < structureWorldAccess.getBottomY() + 5) {
/* 26 */       return false;
/*    */     }
/* 28 */     int i = 2 + random.nextInt(2);
/* 29 */     int j = 2 + random.nextInt(2);
/*    */     
/* 31 */     for (BlockPos blockPos2 : BlockPos.iterate(blockPos.add(-i, 0, -j), blockPos.add(i, 1, j))) {
/* 32 */       int k = blockPos.getX() - blockPos2.getX();
/* 33 */       int l = blockPos.getZ() - blockPos2.getZ();
/* 34 */       if ((k * k + l * l) <= random.nextFloat() * 10.0F - random.nextFloat() * 6.0F) {
/* 35 */         addPileBlock((WorldAccess)structureWorldAccess, blockPos2, random, blockPileFeatureConfig); continue;
/* 36 */       }  if (random.nextFloat() < 0.031D) {
/* 37 */         addPileBlock((WorldAccess)structureWorldAccess, blockPos2, random, blockPileFeatureConfig);
/*    */       }
/*    */     } 
/*    */     
/* 41 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   private boolean canPlace(WorldAccess world, BlockPos pos, Random random) {
/* 46 */     BlockPos blockPos = pos.down();
/* 47 */     BlockState blockState = world.getBlockState(blockPos);
/* 48 */     return blockState.isOf(Blocks.DIRT_PATH) ? random.nextBoolean() : blockState.isSideSolidFullSquare((BlockView)world, blockPos, Direction.UP);
/*    */   }
/*    */   
/*    */   private void addPileBlock(WorldAccess world, BlockPos pos, Random random, BlockPileFeatureConfig config) {
/* 52 */     if (world.isAir(pos) && canPlace(world, pos, random))
/* 53 */       world.setBlockState(pos, config.stateProvider.get(random, pos), 260); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\BlockPileFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */