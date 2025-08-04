/*    */ package net.minecraft.world.gen.feature;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class BlockColumnFeature
/*    */   extends Feature<BlockColumnFeatureConfig> {
/*    */   public BlockColumnFeature(Codec<BlockColumnFeatureConfig> codec) {
/* 12 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<BlockColumnFeatureConfig> context) {
/* 17 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 18 */     BlockColumnFeatureConfig blockColumnFeatureConfig = (BlockColumnFeatureConfig)context.getConfig();
/* 19 */     Random random = context.getRandom();
/* 20 */     int i = blockColumnFeatureConfig.layers().size();
/* 21 */     int[] is = new int[i];
/* 22 */     int j = 0;
/*    */     
/* 24 */     for (int k = 0; k < i; k++) {
/* 25 */       is[k] = ((BlockColumnFeatureConfig.Layer)blockColumnFeatureConfig.layers().get(k)).height().get(random);
/* 26 */       j += is[k];
/*    */     } 
/*    */     
/* 29 */     if (j == 0) {
/* 30 */       return false;
/*    */     }
/* 32 */     BlockPos.Mutable mutable = context.getOrigin().mutableCopy();
/* 33 */     BlockPos.Mutable mutable2 = mutable.mutableCopy().move(blockColumnFeatureConfig.direction());
/*    */     int l;
/* 35 */     for (l = 0; l < j; l++) {
/* 36 */       if (!blockColumnFeatureConfig.allowedPlacement().test(structureWorldAccess, mutable2)) {
/* 37 */         adjustLayerHeights(is, j, l, blockColumnFeatureConfig.prioritizeTip());
/*    */         
/*    */         break;
/*    */       } 
/* 41 */       mutable2.move(blockColumnFeatureConfig.direction());
/*    */     } 
/*    */     
/* 44 */     for (l = 0; l < i; l++) {
/* 45 */       int m = is[l];
/* 46 */       if (m != 0) {
/* 47 */         BlockColumnFeatureConfig.Layer layer = blockColumnFeatureConfig.layers().get(l);
/*    */         
/* 49 */         for (int n = 0; n < m; n++) {
/* 50 */           structureWorldAccess.setBlockState((BlockPos)mutable, layer.state().get(random, (BlockPos)mutable), 2);
/* 51 */           mutable.move(blockColumnFeatureConfig.direction());
/*    */         } 
/*    */       } 
/*    */     } 
/*    */     
/* 56 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   private static void adjustLayerHeights(int[] layerHeights, int expectedHeight, int actualHeight, boolean prioritizeTip) {
/* 61 */     int i = expectedHeight - actualHeight;
/* 62 */     int j = prioritizeTip ? 1 : -1;
/* 63 */     int k = prioritizeTip ? 0 : (layerHeights.length - 1);
/* 64 */     int l = prioritizeTip ? layerHeights.length : -1;
/*    */     int m;
/* 66 */     for (m = k; m != l && i > 0; m += j) {
/* 67 */       int n = layerHeights[m];
/* 68 */       int o = Math.min(n, i);
/* 69 */       i -= o;
/* 70 */       layerHeights[m] = layerHeights[m] - o;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\BlockColumnFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */