/*    */ package net.minecraft.world.gen.feature;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class SpringFeature
/*    */   extends Feature<SpringFeatureConfig> {
/*    */   public SpringFeature(Codec<SpringFeatureConfig> codec) {
/* 12 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<SpringFeatureConfig> context) {
/* 17 */     SpringFeatureConfig springFeatureConfig = (SpringFeatureConfig)context.getConfig();
/* 18 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 19 */     BlockPos blockPos = context.getOrigin();
/* 20 */     if (!structureWorldAccess.getBlockState(blockPos.up()).isIn(springFeatureConfig.validBlocks))
/* 21 */       return false; 
/* 22 */     if (springFeatureConfig.requiresBlockBelow && !structureWorldAccess.getBlockState(blockPos.down()).isIn(springFeatureConfig.validBlocks)) {
/* 23 */       return false;
/*    */     }
/* 25 */     BlockState blockState = structureWorldAccess.getBlockState(blockPos);
/* 26 */     if (!blockState.isAir() && !blockState.isIn(springFeatureConfig.validBlocks)) {
/* 27 */       return false;
/*    */     }
/* 29 */     int i = 0;
/* 30 */     int j = 0;
/* 31 */     if (structureWorldAccess.getBlockState(blockPos.west()).isIn(springFeatureConfig.validBlocks)) {
/* 32 */       j++;
/*    */     }
/*    */     
/* 35 */     if (structureWorldAccess.getBlockState(blockPos.east()).isIn(springFeatureConfig.validBlocks)) {
/* 36 */       j++;
/*    */     }
/*    */     
/* 39 */     if (structureWorldAccess.getBlockState(blockPos.north()).isIn(springFeatureConfig.validBlocks)) {
/* 40 */       j++;
/*    */     }
/*    */     
/* 43 */     if (structureWorldAccess.getBlockState(blockPos.south()).isIn(springFeatureConfig.validBlocks)) {
/* 44 */       j++;
/*    */     }
/*    */     
/* 47 */     if (structureWorldAccess.getBlockState(blockPos.down()).isIn(springFeatureConfig.validBlocks)) {
/* 48 */       j++;
/*    */     }
/*    */     
/* 51 */     int k = 0;
/* 52 */     if (structureWorldAccess.isAir(blockPos.west())) {
/* 53 */       k++;
/*    */     }
/*    */     
/* 56 */     if (structureWorldAccess.isAir(blockPos.east())) {
/* 57 */       k++;
/*    */     }
/*    */     
/* 60 */     if (structureWorldAccess.isAir(blockPos.north())) {
/* 61 */       k++;
/*    */     }
/*    */     
/* 64 */     if (structureWorldAccess.isAir(blockPos.south())) {
/* 65 */       k++;
/*    */     }
/*    */     
/* 68 */     if (structureWorldAccess.isAir(blockPos.down())) {
/* 69 */       k++;
/*    */     }
/*    */     
/* 72 */     if (j == springFeatureConfig.rockCount && k == springFeatureConfig.holeCount) {
/* 73 */       structureWorldAccess.setBlockState(blockPos, springFeatureConfig.state.getBlockState(), 2);
/* 74 */       structureWorldAccess.scheduleFluidTick(blockPos, springFeatureConfig.state.getFluid(), 0);
/* 75 */       i++;
/*    */     } 
/*    */     
/* 78 */     return (i > 0);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\SpringFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */