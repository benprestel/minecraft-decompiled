/*    */ package net.minecraft.world.gen.trunk;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.OptionalInt;
/*    */ import java.util.function.BiConsumer;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.TestableWorld;
/*    */ import net.minecraft.world.gen.feature.TreeFeatureConfig;
/*    */ import net.minecraft.world.gen.foliage.FoliagePlacer;
/*    */ 
/*    */ public class ForkingTrunkPlacer extends TrunkPlacer {
/*    */   public static final MapCodec<ForkingTrunkPlacer> CODEC;
/*    */   
/*    */   static {
/* 19 */     CODEC = RecordCodecBuilder.mapCodec(instance -> fillTrunkPlacerFields(instance).apply((Applicative)instance, ForkingTrunkPlacer::new));
/*    */   }
/*    */   
/*    */   public ForkingTrunkPlacer(int i, int j, int k) {
/* 23 */     super(i, j, k);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TrunkPlacerType<?> getType() {
/* 28 */     return TrunkPlacerType.FORKING_TRUNK_PLACER;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<FoliagePlacer.TreeNode> generate(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, int height, BlockPos startPos, TreeFeatureConfig config) {
/* 35 */     setToDirt(world, replacer, random, startPos.down(), config);
/* 36 */     List<FoliagePlacer.TreeNode> list = Lists.newArrayList();
/* 37 */     Direction direction = Direction.Type.HORIZONTAL.random(random);
/* 38 */     int i = height - random.nextInt(4) - 1;
/* 39 */     int j = 3 - random.nextInt(3);
/* 40 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/* 41 */     int k = startPos.getX();
/* 42 */     int l = startPos.getZ();
/* 43 */     OptionalInt optionalInt = OptionalInt.empty();
/*    */     
/* 45 */     for (int m = 0; m < height; m++) {
/* 46 */       int n = startPos.getY() + m;
/* 47 */       if (m >= i && j > 0) {
/* 48 */         k += direction.getOffsetX();
/* 49 */         l += direction.getOffsetZ();
/* 50 */         j--;
/*    */       } 
/*    */       
/* 53 */       if (getAndSetState(world, replacer, random, (BlockPos)mutable.set(k, n, l), config)) {
/* 54 */         optionalInt = OptionalInt.of(n + 1);
/*    */       }
/*    */     } 
/*    */     
/* 58 */     if (optionalInt.isPresent()) {
/* 59 */       list.add(new FoliagePlacer.TreeNode(new BlockPos(k, optionalInt.getAsInt(), l), 1, false));
/*    */     }
/*    */     
/* 62 */     k = startPos.getX();
/* 63 */     l = startPos.getZ();
/* 64 */     Direction direction2 = Direction.Type.HORIZONTAL.random(random);
/* 65 */     if (direction2 != direction) {
/* 66 */       int n = i - random.nextInt(2) - 1;
/* 67 */       int o = 1 + random.nextInt(3);
/* 68 */       optionalInt = OptionalInt.empty();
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
/* 80 */       for (int p = n; p < height && o > 0; ) { if (p >= 1) { int q = startPos.getY() + p; k += direction2.getOffsetX(); l += direction2.getOffsetZ(); if (getAndSetState(world, replacer, random, (BlockPos)mutable.set(k, q, l), config)) optionalInt = OptionalInt.of(q + 1);  }  p++; o--; }
/*    */ 
/*    */       
/* 83 */       if (optionalInt.isPresent()) {
/* 84 */         list.add(new FoliagePlacer.TreeNode(new BlockPos(k, optionalInt.getAsInt(), l), 0, false));
/*    */       }
/*    */     } 
/*    */     
/* 88 */     return list;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\trunk\ForkingTrunkPlacer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */