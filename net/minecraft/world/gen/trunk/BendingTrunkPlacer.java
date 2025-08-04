/*    */ package net.minecraft.world.gen.trunk;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function5;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.BiConsumer;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.intprovider.IntProvider;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.TestableWorld;
/*    */ import net.minecraft.world.gen.feature.TreeFeature;
/*    */ import net.minecraft.world.gen.feature.TreeFeatureConfig;
/*    */ import net.minecraft.world.gen.foliage.FoliagePlacer;
/*    */ 
/*    */ public class BendingTrunkPlacer extends TrunkPlacer {
/*    */   static {
/* 21 */     CODEC = RecordCodecBuilder.mapCodec(instance -> fillTrunkPlacerFields(instance).and(instance.group((App)Codecs.POSITIVE_INT.optionalFieldOf("min_height_for_leaves", Integer.valueOf(1)).forGetter(()), (App)IntProvider.createValidatingCodec(1, 64).fieldOf("bend_length").forGetter(()))).apply((Applicative)instance, BendingTrunkPlacer::new));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final MapCodec<BendingTrunkPlacer> CODEC;
/*    */   
/*    */   private final int minHeightForLeaves;
/*    */   
/*    */   private final IntProvider bendLength;
/*    */ 
/*    */   
/*    */   public BendingTrunkPlacer(int baseHeight, int firstRandomHeight, int secondRandomHeight, int minHeightForLeaves, IntProvider bendLength) {
/* 34 */     super(baseHeight, firstRandomHeight, secondRandomHeight);
/* 35 */     this.minHeightForLeaves = minHeightForLeaves;
/* 36 */     this.bendLength = bendLength;
/*    */   }
/*    */ 
/*    */   
/*    */   protected TrunkPlacerType<?> getType() {
/* 41 */     return TrunkPlacerType.BENDING_TRUNK_PLACER;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<FoliagePlacer.TreeNode> generate(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, int height, BlockPos startPos, TreeFeatureConfig config) {
/* 48 */     Direction direction = Direction.Type.HORIZONTAL.random(random);
/* 49 */     int i = height - 1;
/* 50 */     BlockPos.Mutable mutable = startPos.mutableCopy();
/* 51 */     BlockPos blockPos = mutable.down();
/* 52 */     setToDirt(world, replacer, random, blockPos, config);
/* 53 */     List<FoliagePlacer.TreeNode> list = Lists.newArrayList();
/*    */     int j;
/* 55 */     for (j = 0; j <= i; j++) {
/* 56 */       if (j + 1 >= i + random.nextInt(2)) {
/* 57 */         mutable.move(direction);
/*    */       }
/*    */       
/* 60 */       if (TreeFeature.canReplace(world, (BlockPos)mutable)) {
/* 61 */         getAndSetState(world, replacer, random, (BlockPos)mutable, config);
/*    */       }
/*    */       
/* 64 */       if (j >= this.minHeightForLeaves) {
/* 65 */         list.add(new FoliagePlacer.TreeNode(mutable.toImmutable(), 0, false));
/*    */       }
/*    */       
/* 68 */       mutable.move(Direction.UP);
/*    */     } 
/*    */     
/* 71 */     j = this.bendLength.get(random);
/*    */     
/* 73 */     for (int k = 0; k <= j; k++) {
/* 74 */       if (TreeFeature.canReplace(world, (BlockPos)mutable)) {
/* 75 */         getAndSetState(world, replacer, random, (BlockPos)mutable, config);
/*    */       }
/*    */       
/* 78 */       list.add(new FoliagePlacer.TreeNode(mutable.toImmutable(), 0, false));
/* 79 */       mutable.move(direction);
/*    */     } 
/*    */     
/* 82 */     return list;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\trunk\BendingTrunkPlacer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */