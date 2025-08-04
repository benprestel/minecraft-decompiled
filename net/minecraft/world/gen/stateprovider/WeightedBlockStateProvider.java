/*    */ package net.minecraft.world.gen.stateprovider;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.util.collection.Pool;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class WeightedBlockStateProvider extends BlockStateProvider {
/*    */   public static final MapCodec<WeightedBlockStateProvider> CODEC;
/*    */   
/*    */   static {
/* 12 */     CODEC = Pool.createNonEmptyCodec(BlockState.CODEC).comapFlatMap(WeightedBlockStateProvider::wrap, weightedBlockStateProvider -> weightedBlockStateProvider.states).fieldOf("entries");
/*    */   }
/*    */   private final Pool<BlockState> states;
/*    */   
/*    */   private static DataResult<WeightedBlockStateProvider> wrap(Pool<BlockState> states) {
/* 17 */     return states.isEmpty() ? DataResult.error(() -> "WeightedStateProvider with no states") : DataResult.success(new WeightedBlockStateProvider(states));
/*    */   }
/*    */   
/*    */   public WeightedBlockStateProvider(Pool<BlockState> states) {
/* 21 */     this.states = states;
/*    */   }
/*    */   
/*    */   public WeightedBlockStateProvider(Pool.Builder<BlockState> states) {
/* 25 */     this(states.build());
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockStateProviderType<?> getType() {
/* 30 */     return BlockStateProviderType.WEIGHTED_STATE_PROVIDER;
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState get(Random random, BlockPos pos) {
/* 35 */     return (BlockState)this.states.get(random);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\stateprovider\WeightedBlockStateProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */