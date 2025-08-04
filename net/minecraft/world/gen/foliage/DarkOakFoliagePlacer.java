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
/*    */ public class DarkOakFoliagePlacer extends FoliagePlacer {
/*    */   static {
/* 13 */     CODEC = RecordCodecBuilder.mapCodec(instance -> fillFoliagePlacerFields(instance).apply((Applicative)instance, DarkOakFoliagePlacer::new));
/*    */   }
/*    */   public static final MapCodec<DarkOakFoliagePlacer> CODEC;
/*    */   public DarkOakFoliagePlacer(IntProvider intProvider, IntProvider intProvider2) {
/* 17 */     super(intProvider, intProvider2);
/*    */   }
/*    */ 
/*    */   
/*    */   protected FoliagePlacerType<?> getType() {
/* 22 */     return FoliagePlacerType.DARK_OAK_FOLIAGE_PLACER;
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
/* 37 */     BlockPos blockPos = treeNode.getCenter().up(offset);
/* 38 */     boolean bl = treeNode.isGiantTrunk();
/* 39 */     if (bl) {
/* 40 */       generateSquare(world, placer, random, config, blockPos, radius + 2, -1, bl);
/* 41 */       generateSquare(world, placer, random, config, blockPos, radius + 3, 0, bl);
/* 42 */       generateSquare(world, placer, random, config, blockPos, radius + 2, 1, bl);
/* 43 */       if (random.nextBoolean()) {
/* 44 */         generateSquare(world, placer, random, config, blockPos, radius, 2, bl);
/*    */       }
/*    */     } else {
/* 47 */       generateSquare(world, placer, random, config, blockPos, radius + 2, -1, bl);
/* 48 */       generateSquare(world, placer, random, config, blockPos, radius + 1, 0, bl);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public int getRandomHeight(Random random, int trunkHeight, TreeFeatureConfig config) {
/* 54 */     return 4;
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean isPositionInvalid(Random random, int dx, int y, int dz, int radius, boolean giantTrunk) {
/* 59 */     if (y == 0 && giantTrunk && (dx == -radius || dx >= radius) && (dz == -radius || dz >= radius))
/*    */     {
/* 61 */       return true; } 
/*    */     return super.isPositionInvalid(random, dx, y, dz, radius, giantTrunk);
/*    */   }
/*    */   
/*    */   protected boolean isInvalidForLeaves(Random random, int dx, int y, int dz, int radius, boolean giantTrunk) {
/* 66 */     if (y == -1 && !giantTrunk) {
/* 67 */       return (dx == radius && dz == radius);
/*    */     }
/* 69 */     return (y == 1) ? ((dx + dz > radius * 2 - 2)) : false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\foliage\DarkOakFoliagePlacer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */