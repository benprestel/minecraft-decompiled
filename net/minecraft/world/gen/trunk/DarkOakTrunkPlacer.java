/*    */ package net.minecraft.world.gen.trunk;
/*    */ import com.google.common.collect.Lists;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.BiConsumer;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.TestableWorld;
/*    */ import net.minecraft.world.gen.feature.TreeFeature;
/*    */ import net.minecraft.world.gen.feature.TreeFeatureConfig;
/*    */ import net.minecraft.world.gen.foliage.FoliagePlacer;
/*    */ 
/*    */ public class DarkOakTrunkPlacer extends TrunkPlacer {
/*    */   static {
/* 19 */     CODEC = RecordCodecBuilder.mapCodec(instance -> fillTrunkPlacerFields(instance).apply((Applicative)instance, DarkOakTrunkPlacer::new));
/*    */   }
/*    */   public static final MapCodec<DarkOakTrunkPlacer> CODEC;
/*    */   public DarkOakTrunkPlacer(int i, int j, int k) {
/* 23 */     super(i, j, k);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TrunkPlacerType<?> getType() {
/* 28 */     return TrunkPlacerType.DARK_OAK_TRUNK_PLACER;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<FoliagePlacer.TreeNode> generate(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, int height, BlockPos startPos, TreeFeatureConfig config) {
/* 35 */     List<FoliagePlacer.TreeNode> list = Lists.newArrayList();
/* 36 */     BlockPos blockPos = startPos.down();
/* 37 */     setToDirt(world, replacer, random, blockPos, config);
/* 38 */     setToDirt(world, replacer, random, blockPos.east(), config);
/* 39 */     setToDirt(world, replacer, random, blockPos.south(), config);
/* 40 */     setToDirt(world, replacer, random, blockPos.south().east(), config);
/* 41 */     Direction direction = Direction.Type.HORIZONTAL.random(random);
/* 42 */     int i = height - random.nextInt(4);
/* 43 */     int j = 2 - random.nextInt(3);
/* 44 */     int k = startPos.getX();
/* 45 */     int l = startPos.getY();
/* 46 */     int m = startPos.getZ();
/* 47 */     int n = k;
/* 48 */     int o = m;
/* 49 */     int p = l + height - 1;
/*    */     int q;
/* 51 */     for (q = 0; q < height; q++) {
/* 52 */       if (q >= i && j > 0) {
/* 53 */         n += direction.getOffsetX();
/* 54 */         o += direction.getOffsetZ();
/* 55 */         j--;
/*    */       } 
/*    */       
/* 58 */       int r = l + q;
/* 59 */       BlockPos blockPos2 = new BlockPos(n, r, o);
/* 60 */       if (TreeFeature.isAirOrLeaves(world, blockPos2)) {
/* 61 */         getAndSetState(world, replacer, random, blockPos2, config);
/* 62 */         getAndSetState(world, replacer, random, blockPos2.east(), config);
/* 63 */         getAndSetState(world, replacer, random, blockPos2.south(), config);
/* 64 */         getAndSetState(world, replacer, random, blockPos2.east().south(), config);
/*    */       } 
/*    */     } 
/*    */     
/* 68 */     list.add(new FoliagePlacer.TreeNode(new BlockPos(n, p, o), 0, true));
/*    */     
/* 70 */     for (q = -1; q <= 2; q++) {
/* 71 */       for (int r = -1; r <= 2; r++) {
/* 72 */         if ((q < 0 || q > 1 || r < 0 || r > 1) && random.nextInt(3) <= 0) {
/* 73 */           int s = random.nextInt(3) + 2;
/*    */           
/* 75 */           for (int t = 0; t < s; t++) {
/* 76 */             getAndSetState(world, replacer, random, new BlockPos(k + q, p - t - 1, m + r), config);
/*    */           }
/*    */           
/* 79 */           list.add(new FoliagePlacer.TreeNode(new BlockPos(k + q, p, m + r), 0, false));
/*    */         } 
/*    */       } 
/*    */     } 
/*    */     
/* 84 */     return list;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\trunk\DarkOakTrunkPlacer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */