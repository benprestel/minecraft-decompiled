/*    */ package net.minecraft.world.gen.foliage;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.TestableWorld;
/*    */ import net.minecraft.world.gen.feature.TreeFeatureConfig;
/*    */ 
/*    */ public class SpruceFoliagePlacer extends FoliagePlacer {
/*    */   static {
/* 13 */     CODEC = RecordCodecBuilder.mapCodec(instance -> fillFoliagePlacerFields(instance).and((App)IntProvider.createValidatingCodec(0, 24).fieldOf("trunk_height").forGetter(())).apply((Applicative)instance, SpruceFoliagePlacer::new));
/*    */   }
/*    */   
/*    */   public static final MapCodec<SpruceFoliagePlacer> CODEC;
/*    */   private final IntProvider trunkHeight;
/*    */   
/*    */   public SpruceFoliagePlacer(IntProvider radius, IntProvider offset, IntProvider trunkHeight) {
/* 20 */     super(radius, offset);
/* 21 */     this.trunkHeight = trunkHeight;
/*    */   }
/*    */ 
/*    */   
/*    */   protected FoliagePlacerType<?> getType() {
/* 26 */     return FoliagePlacerType.SPRUCE_FOLIAGE_PLACER;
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
/* 41 */     BlockPos blockPos = treeNode.getCenter();
/* 42 */     int i = random.nextInt(2);
/* 43 */     int j = 1;
/* 44 */     int k = 0;
/*    */     
/* 46 */     for (int l = offset; l >= -foliageHeight; l--) {
/* 47 */       generateSquare(world, placer, random, config, blockPos, i, l, treeNode.isGiantTrunk());
/* 48 */       if (i >= j) {
/* 49 */         i = k;
/* 50 */         k = 1;
/* 51 */         j = Math.min(j + 1, radius + treeNode.getFoliageRadius());
/*    */       } else {
/* 53 */         i++;
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public int getRandomHeight(Random random, int trunkHeight, TreeFeatureConfig config) {
/* 60 */     return Math.max(4, trunkHeight - this.trunkHeight.get(random));
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean isInvalidForLeaves(Random random, int dx, int y, int dz, int radius, boolean giantTrunk) {
/* 65 */     return (dx == radius && dz == radius && radius > 0);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\foliage\SpruceFoliagePlacer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */