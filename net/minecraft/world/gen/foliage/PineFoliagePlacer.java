/*    */ package net.minecraft.world.gen.foliage;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.TestableWorld;
/*    */ import net.minecraft.world.gen.feature.TreeFeatureConfig;
/*    */ 
/*    */ public class PineFoliagePlacer extends FoliagePlacer {
/*    */   static {
/* 12 */     CODEC = RecordCodecBuilder.mapCodec(instance -> fillFoliagePlacerFields(instance).and((App)IntProvider.createValidatingCodec(0, 24).fieldOf("height").forGetter(())).apply((Applicative)instance, PineFoliagePlacer::new));
/*    */   }
/*    */   
/*    */   public static final MapCodec<PineFoliagePlacer> CODEC;
/*    */   private final IntProvider height;
/*    */   
/*    */   public PineFoliagePlacer(IntProvider radius, IntProvider offset, IntProvider height) {
/* 19 */     super(radius, offset);
/* 20 */     this.height = height;
/*    */   }
/*    */ 
/*    */   
/*    */   protected FoliagePlacerType<?> getType() {
/* 25 */     return FoliagePlacerType.PINE_FOLIAGE_PLACER;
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
/* 40 */     int i = 0;
/*    */     
/* 42 */     for (int j = offset; j >= offset - foliageHeight; j--) {
/* 43 */       generateSquare(world, placer, random, config, treeNode.getCenter(), i, j, treeNode.isGiantTrunk());
/* 44 */       if (i >= 1 && j == offset - foliageHeight + 1) {
/* 45 */         i--;
/* 46 */       } else if (i < radius + treeNode.getFoliageRadius()) {
/* 47 */         i++;
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public int getRandomRadius(Random random, int baseHeight) {
/* 54 */     return super.getRandomRadius(random, baseHeight) + random.nextInt(Math.max(baseHeight + 1, 1));
/*    */   }
/*    */ 
/*    */   
/*    */   public int getRandomHeight(Random random, int trunkHeight, TreeFeatureConfig config) {
/* 59 */     return this.height.get(random);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean isInvalidForLeaves(Random random, int dx, int y, int dz, int radius, boolean giantTrunk) {
/* 64 */     return (dx == radius && dz == radius && radius > 0);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\foliage\PineFoliagePlacer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */