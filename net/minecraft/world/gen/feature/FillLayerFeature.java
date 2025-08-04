/*    */ package net.minecraft.world.gen.feature;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class FillLayerFeature
/*    */   extends Feature<FillLayerFeatureConfig> {
/*    */   public FillLayerFeature(Codec<FillLayerFeatureConfig> codec) {
/* 11 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<FillLayerFeatureConfig> context) {
/* 16 */     BlockPos blockPos = context.getOrigin();
/* 17 */     FillLayerFeatureConfig fillLayerFeatureConfig = (FillLayerFeatureConfig)context.getConfig();
/* 18 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 19 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*    */     
/* 21 */     for (int i = 0; i < 16; i++) {
/* 22 */       for (int j = 0; j < 16; j++) {
/* 23 */         int k = blockPos.getX() + i;
/* 24 */         int l = blockPos.getZ() + j;
/* 25 */         int m = structureWorldAccess.getBottomY() + fillLayerFeatureConfig.height;
/* 26 */         mutable.set(k, m, l);
/* 27 */         if (structureWorldAccess.getBlockState((BlockPos)mutable).isAir()) {
/* 28 */           structureWorldAccess.setBlockState((BlockPos)mutable, fillLayerFeatureConfig.state, 2);
/*    */         }
/*    */       } 
/*    */     } 
/*    */     
/* 33 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\FillLayerFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */