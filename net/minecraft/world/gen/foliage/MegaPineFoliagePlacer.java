/*    */ package net.minecraft.world.gen.foliage;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.TestableWorld;
/*    */ import net.minecraft.world.gen.feature.TreeFeatureConfig;
/*    */ 
/*    */ public class MegaPineFoliagePlacer extends FoliagePlacer {
/*    */   static {
/* 14 */     CODEC = RecordCodecBuilder.mapCodec(instance -> fillFoliagePlacerFields(instance).and((App)IntProvider.createValidatingCodec(0, 24).fieldOf("crown_height").forGetter(())).apply((Applicative)instance, MegaPineFoliagePlacer::new));
/*    */   }
/*    */   
/*    */   public static final MapCodec<MegaPineFoliagePlacer> CODEC;
/*    */   private final IntProvider crownHeight;
/*    */   
/*    */   public MegaPineFoliagePlacer(IntProvider radius, IntProvider offset, IntProvider crownHeight) {
/* 21 */     super(radius, offset);
/* 22 */     this.crownHeight = crownHeight;
/*    */   }
/*    */ 
/*    */   
/*    */   protected FoliagePlacerType<?> getType() {
/* 27 */     return FoliagePlacerType.MEGA_PINE_FOLIAGE_PLACER;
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
/* 42 */     BlockPos blockPos = treeNode.getCenter();
/* 43 */     int i = 0;
/*    */     
/* 45 */     for (int j = blockPos.getY() - foliageHeight + offset; j <= blockPos.getY() + offset; j++) {
/* 46 */       int m, k = blockPos.getY() - j;
/* 47 */       int l = radius + treeNode.getFoliageRadius() + MathHelper.floor(k / foliageHeight * 3.5F);
/*    */       
/* 49 */       if (k > 0 && l == i && (j & 0x1) == 0) {
/* 50 */         m = l + 1;
/*    */       } else {
/* 52 */         m = l;
/*    */       } 
/*    */       
/* 55 */       generateSquare(world, placer, random, config, new BlockPos(blockPos.getX(), j, blockPos.getZ()), m, 0, treeNode.isGiantTrunk());
/* 56 */       i = l;
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public int getRandomHeight(Random random, int trunkHeight, TreeFeatureConfig config) {
/* 62 */     return this.crownHeight.get(random);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean isInvalidForLeaves(Random random, int dx, int y, int dz, int radius, boolean giantTrunk) {
/* 67 */     return (dx + dz >= 7) ? true : ((dx * dx + dz * dz > radius * radius));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\foliage\MegaPineFoliagePlacer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */