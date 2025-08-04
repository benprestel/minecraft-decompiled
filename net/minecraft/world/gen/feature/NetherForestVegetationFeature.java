/*    */ package net.minecraft.world.gen.feature;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.registry.tag.BlockTags;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class NetherForestVegetationFeature extends Feature<NetherForestVegetationFeatureConfig> {
/*    */   public NetherForestVegetationFeature(Codec<NetherForestVegetationFeatureConfig> codec) {
/* 14 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<NetherForestVegetationFeatureConfig> context) {
/* 19 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 20 */     BlockPos blockPos = context.getOrigin();
/* 21 */     BlockState blockState = structureWorldAccess.getBlockState(blockPos.down());
/* 22 */     NetherForestVegetationFeatureConfig netherForestVegetationFeatureConfig = (NetherForestVegetationFeatureConfig)context.getConfig();
/* 23 */     Random random = context.getRandom();
/* 24 */     if (!blockState.isIn(BlockTags.NYLIUM)) {
/* 25 */       return false;
/*    */     }
/* 27 */     int i = blockPos.getY();
/* 28 */     if (i < structureWorldAccess.getBottomY() + 1 || i + 1 > structureWorldAccess.getTopYInclusive())
/*    */     {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 48 */       return false; }  int j = 0; for (int k = 0; k < netherForestVegetationFeatureConfig.spreadWidth * netherForestVegetationFeatureConfig.spreadWidth; k++) { BlockPos blockPos2 = blockPos.add(random.nextInt(netherForestVegetationFeatureConfig.spreadWidth) - random.nextInt(netherForestVegetationFeatureConfig.spreadWidth), random.nextInt(netherForestVegetationFeatureConfig.spreadHeight) - random.nextInt(netherForestVegetationFeatureConfig.spreadHeight), random.nextInt(netherForestVegetationFeatureConfig.spreadWidth) - random.nextInt(netherForestVegetationFeatureConfig.spreadWidth)); BlockState blockState2 = netherForestVegetationFeatureConfig.stateProvider.get(random, blockPos2); if (structureWorldAccess.isAir(blockPos2) && blockPos2.getY() > structureWorldAccess.getBottomY()) if (blockState2.canPlaceAt((WorldView)structureWorldAccess, blockPos2)) { structureWorldAccess.setBlockState(blockPos2, blockState2, 2); j++; }   }  return (j > 0);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\NetherForestVegetationFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */