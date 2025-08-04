/*    */ package net.minecraft.world.gen.foliage;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.util.Function7;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.TestableWorld;
/*    */ import net.minecraft.world.gen.feature.TreeFeatureConfig;
/*    */ 
/*    */ public class CherryFoliagePlacer extends FoliagePlacer {
/*    */   static {
/* 14 */     CODEC = RecordCodecBuilder.mapCodec(instance -> fillFoliagePlacerFields(instance).and(instance.group((App)IntProvider.createValidatingCodec(4, 16).fieldOf("height").forGetter(()), (App)Codec.floatRange(0.0F, 1.0F).fieldOf("wide_bottom_layer_hole_chance").forGetter(()), (App)Codec.floatRange(0.0F, 1.0F).fieldOf("corner_hole_chance").forGetter(()), (App)Codec.floatRange(0.0F, 1.0F).fieldOf("hanging_leaves_chance").forGetter(()), (App)Codec.floatRange(0.0F, 1.0F).fieldOf("hanging_leaves_extension_chance").forGetter(()))).apply((Applicative)instance, CherryFoliagePlacer::new));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static final MapCodec<CherryFoliagePlacer> CODEC;
/*    */ 
/*    */ 
/*    */   
/*    */   private final IntProvider height;
/*    */ 
/*    */   
/*    */   private final float wideBottomLayerHoleChance;
/*    */ 
/*    */   
/*    */   private final float cornerHoleChance;
/*    */ 
/*    */   
/*    */   private final float hangingLeavesChance;
/*    */ 
/*    */   
/*    */   private final float hangingLeavesExtensionChance;
/*    */ 
/*    */ 
/*    */   
/*    */   public CherryFoliagePlacer(IntProvider radius, IntProvider offset, IntProvider height, float wideBottomLayerHoleChance, float cornerHoleChance, float hangingLeavesChance, float hangingLeavesExtensionChance) {
/* 41 */     super(radius, offset);
/* 42 */     this.height = height;
/* 43 */     this.wideBottomLayerHoleChance = wideBottomLayerHoleChance;
/* 44 */     this.cornerHoleChance = cornerHoleChance;
/* 45 */     this.hangingLeavesChance = hangingLeavesChance;
/* 46 */     this.hangingLeavesExtensionChance = hangingLeavesExtensionChance;
/*    */   }
/*    */ 
/*    */   
/*    */   protected FoliagePlacerType<?> getType() {
/* 51 */     return FoliagePlacerType.CHERRY_FOLIAGE_PLACER;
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
/* 66 */     boolean bl = treeNode.isGiantTrunk();
/* 67 */     BlockPos blockPos = treeNode.getCenter().up(offset);
/* 68 */     int i = radius + treeNode.getFoliageRadius() - 1;
/* 69 */     generateSquare(world, placer, random, config, blockPos, i - 2, foliageHeight - 3, bl);
/* 70 */     generateSquare(world, placer, random, config, blockPos, i - 1, foliageHeight - 4, bl);
/*    */     
/* 72 */     for (int j = foliageHeight - 5; j >= 0; j--) {
/* 73 */       generateSquare(world, placer, random, config, blockPos, i, j, bl);
/*    */     }
/*    */     
/* 76 */     generateSquareWithHangingLeaves(world, placer, random, config, blockPos, i, -1, bl, this.hangingLeavesChance, this.hangingLeavesExtensionChance);
/* 77 */     generateSquareWithHangingLeaves(world, placer, random, config, blockPos, i - 1, -2, bl, this.hangingLeavesChance, this.hangingLeavesExtensionChance);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getRandomHeight(Random random, int trunkHeight, TreeFeatureConfig config) {
/* 82 */     return this.height.get(random);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean isInvalidForLeaves(Random random, int dx, int y, int dz, int radius, boolean giantTrunk) {
/* 87 */     if (y == -1 && (dx == radius || dz == radius) && random.nextFloat() < this.wideBottomLayerHoleChance) {
/* 88 */       return true;
/*    */     }
/* 90 */     boolean bl = (dx == radius && dz == radius);
/* 91 */     boolean bl2 = (radius > 2);
/* 92 */     return bl2 ? ((bl || (dx + dz > radius * 2 - 2 && random.nextFloat() < this.cornerHoleChance))) : ((bl && random.nextFloat() < this.cornerHoleChance));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\foliage\CherryFoliagePlacer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */