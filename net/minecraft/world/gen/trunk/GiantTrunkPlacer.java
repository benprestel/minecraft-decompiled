/*    */ package net.minecraft.world.gen.trunk;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.BiConsumer;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.TestableWorld;
/*    */ import net.minecraft.world.gen.feature.TreeFeatureConfig;
/*    */ import net.minecraft.world.gen.foliage.FoliagePlacer;
/*    */ 
/*    */ public class GiantTrunkPlacer extends TrunkPlacer {
/*    */   static {
/* 17 */     CODEC = RecordCodecBuilder.mapCodec(instance -> fillTrunkPlacerFields(instance).apply((Applicative)instance, GiantTrunkPlacer::new));
/*    */   }
/*    */   public static final MapCodec<GiantTrunkPlacer> CODEC;
/*    */   public GiantTrunkPlacer(int i, int j, int k) {
/* 21 */     super(i, j, k);
/*    */   }
/*    */ 
/*    */   
/*    */   protected TrunkPlacerType<?> getType() {
/* 26 */     return TrunkPlacerType.GIANT_TRUNK_PLACER;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<FoliagePlacer.TreeNode> generate(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, int height, BlockPos startPos, TreeFeatureConfig config) {
/* 33 */     BlockPos blockPos = startPos.down();
/* 34 */     setToDirt(world, replacer, random, blockPos, config);
/* 35 */     setToDirt(world, replacer, random, blockPos.east(), config);
/* 36 */     setToDirt(world, replacer, random, blockPos.south(), config);
/* 37 */     setToDirt(world, replacer, random, blockPos.south().east(), config);
/* 38 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*    */     
/* 40 */     for (int i = 0; i < height; i++) {
/* 41 */       setLog(world, replacer, random, mutable, config, startPos, 0, i, 0);
/* 42 */       if (i < height - 1) {
/* 43 */         setLog(world, replacer, random, mutable, config, startPos, 1, i, 0);
/* 44 */         setLog(world, replacer, random, mutable, config, startPos, 1, i, 1);
/* 45 */         setLog(world, replacer, random, mutable, config, startPos, 0, i, 1);
/*    */       } 
/*    */     } 
/*    */     
/* 49 */     return (List<FoliagePlacer.TreeNode>)ImmutableList.of(new FoliagePlacer.TreeNode(startPos.up(height), 0, true));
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
/*    */   private void setLog(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, BlockPos.Mutable tmpPos, TreeFeatureConfig config, BlockPos startPos, int dx, int dy, int dz) {
/* 63 */     tmpPos.set((Vec3i)startPos, dx, dy, dz);
/* 64 */     trySetState(world, replacer, random, tmpPos, config);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\trunk\GiantTrunkPlacer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */