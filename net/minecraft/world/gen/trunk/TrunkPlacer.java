/*    */ package net.minecraft.world.gen.trunk;
/*    */ 
/*    */ import com.mojang.datafixers.Products;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import java.util.function.BiConsumer;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.tag.BlockTags;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.TestableWorld;
/*    */ import net.minecraft.world.gen.feature.Feature;
/*    */ import net.minecraft.world.gen.feature.TreeFeature;
/*    */ import net.minecraft.world.gen.feature.TreeFeatureConfig;
/*    */ import net.minecraft.world.gen.foliage.FoliagePlacer;
/*    */ 
/*    */ public abstract class TrunkPlacer {
/*    */   public static final Codec<TrunkPlacer> TYPE_CODEC = Registries.TRUNK_PLACER_TYPE.getCodec().dispatch(TrunkPlacer::getType, TrunkPlacerType::getCodec);
/*    */   private static final int MAX_BASE_HEIGHT = 32;
/*    */   private static final int MAX_RANDOM_HEIGHT = 24;
/*    */   public static final int field_31530 = 80;
/*    */   protected final int baseHeight;
/*    */   protected final int firstRandomHeight;
/*    */   protected final int secondRandomHeight;
/*    */   
/*    */   protected static <P extends TrunkPlacer> Products.P3<RecordCodecBuilder.Mu<P>, Integer, Integer, Integer> fillTrunkPlacerFields(RecordCodecBuilder.Instance<P> instance) {
/* 32 */     return instance.group(
/* 33 */         (App)Codec.intRange(0, 32).fieldOf("base_height").forGetter(placer -> Integer.valueOf(placer.baseHeight)), 
/* 34 */         (App)Codec.intRange(0, 24).fieldOf("height_rand_a").forGetter(placer -> Integer.valueOf(placer.firstRandomHeight)), 
/* 35 */         (App)Codec.intRange(0, 24).fieldOf("height_rand_b").forGetter(placer -> Integer.valueOf(placer.secondRandomHeight)));
/*    */   }
/*    */ 
/*    */   
/*    */   public TrunkPlacer(int baseHeight, int firstRandomHeight, int secondRandomHeight) {
/* 40 */     this.baseHeight = baseHeight;
/* 41 */     this.firstRandomHeight = firstRandomHeight;
/* 42 */     this.secondRandomHeight = secondRandomHeight;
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
/*    */   public int getHeight(Random random) {
/* 55 */     return this.baseHeight + random.nextInt(this.firstRandomHeight + 1) + random.nextInt(this.secondRandomHeight + 1);
/*    */   }
/*    */   
/*    */   private static boolean canGenerate(TestableWorld world, BlockPos pos) {
/* 59 */     return world.testBlockState(pos, state -> (Feature.isSoil(state) && !state.isOf(Blocks.GRASS_BLOCK) && !state.isOf(Blocks.MYCELIUM)));
/*    */   }
/*    */   
/*    */   protected static void setToDirt(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, BlockPos pos, TreeFeatureConfig config) {
/* 63 */     if (config.forceDirt || !canGenerate(world, pos)) {
/* 64 */       replacer.accept(pos, config.dirtProvider.get(random, pos));
/*    */     }
/*    */   }
/*    */   
/*    */   protected boolean getAndSetState(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, BlockPos pos, TreeFeatureConfig config) {
/* 69 */     return getAndSetState(world, replacer, random, pos, config, Function.identity());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected boolean getAndSetState(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, BlockPos pos, TreeFeatureConfig config, Function<BlockState, BlockState> function) {
/* 80 */     if (canReplace(world, pos)) {
/* 81 */       replacer.accept(pos, function.apply(config.trunkProvider.get(random, pos)));
/* 82 */       return true;
/*    */     } 
/* 84 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void trySetState(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, BlockPos.Mutable pos, TreeFeatureConfig config) {
/* 89 */     if (canReplaceOrIsLog(world, (BlockPos)pos)) {
/* 90 */       getAndSetState(world, replacer, random, (BlockPos)pos, config);
/*    */     }
/*    */   }
/*    */   
/*    */   protected boolean canReplace(TestableWorld world, BlockPos pos) {
/* 95 */     return TreeFeature.canReplace(world, pos);
/*    */   }
/*    */   
/*    */   public boolean canReplaceOrIsLog(TestableWorld world, BlockPos pos) {
/* 99 */     return (canReplace(world, pos) || world.testBlockState(pos, state -> state.isIn(BlockTags.LOGS)));
/*    */   }
/*    */   
/*    */   protected abstract TrunkPlacerType<?> getType();
/*    */   
/*    */   public abstract List<FoliagePlacer.TreeNode> generate(TestableWorld paramTestableWorld, BiConsumer<BlockPos, BlockState> paramBiConsumer, Random paramRandom, int paramInt, BlockPos paramBlockPos, TreeFeatureConfig paramTreeFeatureConfig);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\trunk\TrunkPlacer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */