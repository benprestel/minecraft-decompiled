/*    */ package net.minecraft.world.gen.foliage;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.TestableWorld;
/*    */ import net.minecraft.world.gen.feature.TreeFeatureConfig;
/*    */ 
/*    */ public class AcaciaFoliagePlacer extends FoliagePlacer {
/*    */   static {
/* 13 */     CODEC = RecordCodecBuilder.mapCodec(instance -> fillFoliagePlacerFields(instance).apply((Applicative)instance, AcaciaFoliagePlacer::new));
/*    */   }
/*    */   public static final MapCodec<AcaciaFoliagePlacer> CODEC;
/*    */   public AcaciaFoliagePlacer(IntProvider intProvider, IntProvider intProvider2) {
/* 17 */     super(intProvider, intProvider2);
/*    */   }
/*    */ 
/*    */   
/*    */   protected FoliagePlacerType<?> getType() {
/* 22 */     return FoliagePlacerType.ACACIA_FOLIAGE_PLACER;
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
/* 37 */     boolean bl = treeNode.isGiantTrunk();
/* 38 */     BlockPos blockPos = treeNode.getCenter().up(offset);
/* 39 */     generateSquare(world, placer, random, config, blockPos, radius + treeNode.getFoliageRadius(), -1 - foliageHeight, bl);
/* 40 */     generateSquare(world, placer, random, config, blockPos, radius - 1, -foliageHeight, bl);
/* 41 */     generateSquare(world, placer, random, config, blockPos, radius + treeNode.getFoliageRadius() - 1, 0, bl);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getRandomHeight(Random random, int trunkHeight, TreeFeatureConfig config) {
/* 46 */     return 0;
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean isInvalidForLeaves(Random random, int dx, int y, int dz, int radius, boolean giantTrunk) {
/* 51 */     return (y == 0) ? (((dx > 1 || dz > 1) && dx != 0 && dz != 0)) : ((dx == radius && dz == radius && radius > 0));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\foliage\AcaciaFoliagePlacer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */