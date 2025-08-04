/*    */ package net.minecraft.world.gen.trunk;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.BiConsumer;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.TestableWorld;
/*    */ import net.minecraft.world.gen.feature.TreeFeatureConfig;
/*    */ import net.minecraft.world.gen.foliage.FoliagePlacer;
/*    */ 
/*    */ public class StraightTrunkPlacer extends TrunkPlacer {
/*    */   static {
/* 17 */     CODEC = RecordCodecBuilder.mapCodec(instance -> fillTrunkPlacerFields(instance).apply((Applicative)instance, StraightTrunkPlacer::new));
/*    */   }
/*    */   public static final MapCodec<StraightTrunkPlacer> CODEC;
/*    */   public StraightTrunkPlacer(int i, int j, int k) {
/* 21 */     super(i, j, k);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TrunkPlacerType<?> getType() {
/* 26 */     return TrunkPlacerType.STRAIGHT_TRUNK_PLACER;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<FoliagePlacer.TreeNode> generate(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, int height, BlockPos startPos, TreeFeatureConfig config) {
/* 33 */     setToDirt(world, replacer, random, startPos.down(), config);
/*    */     
/* 35 */     for (int i = 0; i < height; i++) {
/* 36 */       getAndSetState(world, replacer, random, startPos.up(i), config);
/*    */     }
/*    */     
/* 39 */     return (List<FoliagePlacer.TreeNode>)ImmutableList.of(new FoliagePlacer.TreeNode(startPos.up(height), 0, false));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\trunk\StraightTrunkPlacer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */