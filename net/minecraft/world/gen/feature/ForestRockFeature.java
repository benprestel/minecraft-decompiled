/*    */ package net.minecraft.world.gen.feature;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class ForestRockFeature extends Feature<SingleStateFeatureConfig> {
/*    */   public ForestRockFeature(Codec<SingleStateFeatureConfig> codec) {
/* 13 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<SingleStateFeatureConfig> context) {
/* 18 */     BlockPos blockPos = context.getOrigin();
/* 19 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 20 */     Random random = context.getRandom();
/*    */     
/*    */     SingleStateFeatureConfig singleStateFeatureConfig;
/* 23 */     for (singleStateFeatureConfig = (SingleStateFeatureConfig)context.getConfig(); blockPos.getY() > structureWorldAccess.getBottomY() + 3; blockPos = blockPos.down()) {
/* 24 */       if (!structureWorldAccess.isAir(blockPos.down())) {
/* 25 */         BlockState blockState = structureWorldAccess.getBlockState(blockPos.down());
/* 26 */         if (isSoil(blockState) || isStone(blockState)) {
/*    */           break;
/*    */         }
/*    */       } 
/*    */     } 
/*    */     
/* 32 */     if (blockPos.getY() <= structureWorldAccess.getBottomY() + 3) {
/* 33 */       return false;
/*    */     }
/* 35 */     for (int i = 0; i < 3; i++) {
/* 36 */       int j = random.nextInt(2);
/* 37 */       int k = random.nextInt(2);
/* 38 */       int l = random.nextInt(2);
/* 39 */       float f = (j + k + l) * 0.333F + 0.5F;
/*    */       
/* 41 */       for (BlockPos blockPos2 : BlockPos.iterate(blockPos.add(-j, -k, -l), blockPos.add(j, k, l))) {
/* 42 */         if (blockPos2.getSquaredDistance((Vec3i)blockPos) <= (f * f)) {
/* 43 */           structureWorldAccess.setBlockState(blockPos2, singleStateFeatureConfig.state, 3);
/*    */         }
/*    */       } 
/*    */       
/* 47 */       blockPos = blockPos.add(-1 + random.nextInt(2), -random.nextInt(2), -1 + random.nextInt(2));
/*    */     } 
/*    */     
/* 50 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\ForestRockFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */