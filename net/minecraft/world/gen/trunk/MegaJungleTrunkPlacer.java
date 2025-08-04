/*    */ package net.minecraft.world.gen.trunk;
/*    */ import com.google.common.collect.Lists;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.BiConsumer;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.TestableWorld;
/*    */ import net.minecraft.world.gen.feature.TreeFeatureConfig;
/*    */ import net.minecraft.world.gen.foliage.FoliagePlacer;
/*    */ 
/*    */ public class MegaJungleTrunkPlacer extends GiantTrunkPlacer {
/*    */   static {
/* 18 */     CODEC = RecordCodecBuilder.mapCodec(instance -> fillTrunkPlacerFields(instance).apply((Applicative)instance, MegaJungleTrunkPlacer::new));
/*    */   }
/*    */   public static final MapCodec<MegaJungleTrunkPlacer> CODEC;
/*    */   public MegaJungleTrunkPlacer(int i, int j, int k) {
/* 22 */     super(i, j, k);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TrunkPlacerType<?> getType() {
/* 27 */     return TrunkPlacerType.MEGA_JUNGLE_TRUNK_PLACER;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<FoliagePlacer.TreeNode> generate(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, int height, BlockPos startPos, TreeFeatureConfig config) {
/* 34 */     List<FoliagePlacer.TreeNode> list = Lists.newArrayList();
/* 35 */     list.addAll(super.generate(world, replacer, random, height, startPos, config));
/*    */     int i;
/* 37 */     for (i = height - 2 - random.nextInt(4); i > height / 2; i -= 2 + random.nextInt(4)) {
/* 38 */       float f = random.nextFloat() * 6.2831855F;
/* 39 */       int j = 0;
/* 40 */       int k = 0;
/*    */       
/* 42 */       for (int l = 0; l < 5; l++) {
/* 43 */         j = (int)(1.5F + MathHelper.cos(f) * l);
/* 44 */         k = (int)(1.5F + MathHelper.sin(f) * l);
/* 45 */         BlockPos blockPos = startPos.add(j, i - 3 + l / 2, k);
/* 46 */         getAndSetState(world, replacer, random, blockPos, config);
/*    */       } 
/*    */       
/* 49 */       list.add(new FoliagePlacer.TreeNode(startPos.add(j, i, k), -2, false));
/*    */     } 
/*    */     
/* 52 */     return list;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\trunk\MegaJungleTrunkPlacer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */