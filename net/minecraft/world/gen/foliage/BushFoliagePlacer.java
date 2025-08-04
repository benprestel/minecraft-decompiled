/*    */ package net.minecraft.world.gen.foliage;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.TestableWorld;
/*    */ import net.minecraft.world.gen.feature.TreeFeatureConfig;
/*    */ 
/*    */ public class BushFoliagePlacer extends BlobFoliagePlacer {
/*    */   static {
/* 11 */     CODEC = RecordCodecBuilder.mapCodec(instance -> createCodec(instance).apply((Applicative)instance, BushFoliagePlacer::new));
/*    */   } public static final MapCodec<BushFoliagePlacer> CODEC;
/*    */   public BushFoliagePlacer(IntProvider intProvider, IntProvider intProvider2, int i) {
/* 14 */     super(intProvider, intProvider2, i);
/*    */   }
/*    */ 
/*    */   
/*    */   protected FoliagePlacerType<?> getType() {
/* 19 */     return FoliagePlacerType.BUSH_FOLIAGE_PLACER;
/*    */   }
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
/*    */   protected void generate(TestableWorld world, FoliagePlacer.BlockPlacer placer, Random random, TreeFeatureConfig config, int trunkHeight, FoliagePlacer.TreeNode treeNode, int foliageHeight, int radius, int offset) {
/* 34 */     for (int i = offset; i >= offset - foliageHeight; i--) {
/* 35 */       int j = radius + treeNode.getFoliageRadius() - 1 - i;
/* 36 */       generateSquare(world, placer, random, config, treeNode.getCenter(), j, i, treeNode.isGiantTrunk());
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean isInvalidForLeaves(Random random, int dx, int y, int dz, int radius, boolean giantTrunk) {
/* 42 */     return (dx == radius && dz == radius && random.nextInt(2) == 0);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\foliage\BushFoliagePlacer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */