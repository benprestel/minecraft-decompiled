/*    */ package net.minecraft.world.gen.foliage;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.TestableWorld;
/*    */ import net.minecraft.world.gen.feature.TreeFeatureConfig;
/*    */ 
/*    */ public class RandomSpreadFoliagePlacer extends FoliagePlacer {
/*    */   static {
/* 14 */     CODEC = RecordCodecBuilder.mapCodec(instance -> fillFoliagePlacerFields(instance).and(instance.group((App)IntProvider.createValidatingCodec(1, 512).fieldOf("foliage_height").forGetter(()), (App)Codec.intRange(0, 256).fieldOf("leaf_placement_attempts").forGetter(()))).apply((Applicative)instance, RandomSpreadFoliagePlacer::new));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final MapCodec<RandomSpreadFoliagePlacer> CODEC;
/*    */   
/*    */   private final IntProvider foliageHeight;
/*    */   
/*    */   private final int leafPlacementAttempts;
/*    */ 
/*    */   
/*    */   public RandomSpreadFoliagePlacer(IntProvider radius, IntProvider offset, IntProvider foliageHeight, int leafPlacementAttempts) {
/* 27 */     super(radius, offset);
/* 28 */     this.foliageHeight = foliageHeight;
/* 29 */     this.leafPlacementAttempts = leafPlacementAttempts;
/*    */   }
/*    */ 
/*    */   
/*    */   protected FoliagePlacerType<?> getType() {
/* 34 */     return FoliagePlacerType.RANDOM_SPREAD_FOLIAGE_PLACER;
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
/* 49 */     BlockPos blockPos = treeNode.getCenter();
/* 50 */     BlockPos.Mutable mutable = blockPos.mutableCopy();
/*    */     
/* 52 */     for (int i = 0; i < this.leafPlacementAttempts; i++) {
/* 53 */       mutable.set((Vec3i)blockPos, random.nextInt(radius) - random.nextInt(radius), random.nextInt(foliageHeight) - random.nextInt(foliageHeight), random.nextInt(radius) - random.nextInt(radius));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 59 */       placeFoliageBlock(world, placer, random, config, (BlockPos)mutable);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public int getRandomHeight(Random random, int trunkHeight, TreeFeatureConfig config) {
/* 65 */     return this.foliageHeight.get(random);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean isInvalidForLeaves(Random random, int dx, int y, int dz, int radius, boolean giantTrunk) {
/* 70 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\foliage\RandomSpreadFoliagePlacer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */