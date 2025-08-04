/*    */ package net.minecraft.world.gen.stateprovider;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.Registry;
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
/*    */ public class BlockStateProviderType<P extends BlockStateProvider>
/*    */ {
/*    */   public static final BlockStateProviderType<SimpleBlockStateProvider> SIMPLE_STATE_PROVIDER = register("simple_state_provider", SimpleBlockStateProvider.CODEC);
/*    */   public static final BlockStateProviderType<WeightedBlockStateProvider> WEIGHTED_STATE_PROVIDER = register("weighted_state_provider", WeightedBlockStateProvider.CODEC);
/*    */   public static final BlockStateProviderType<NoiseThresholdBlockStateProvider> NOISE_THRESHOLD_PROVIDER = register("noise_threshold_provider", NoiseThresholdBlockStateProvider.CODEC);
/*    */   public static final BlockStateProviderType<NoiseBlockStateProvider> NOISE_PROVIDER = register("noise_provider", NoiseBlockStateProvider.CODEC);
/*    */   public static final BlockStateProviderType<DualNoiseBlockStateProvider> DUAL_NOISE_PROVIDER = register("dual_noise_provider", DualNoiseBlockStateProvider.DUAL_CODEC);
/*    */   public static final BlockStateProviderType<PillarBlockStateProvider> ROTATED_BLOCK_PROVIDER = register("rotated_block_provider", PillarBlockStateProvider.CODEC);
/*    */   public static final BlockStateProviderType<RandomizedIntBlockStateProvider> RANDOMIZED_INT_STATE_PROVIDER = register("randomized_int_state_provider", RandomizedIntBlockStateProvider.CODEC);
/*    */   private final MapCodec<P> codec;
/*    */   
/*    */   private static <P extends BlockStateProvider> BlockStateProviderType<P> register(String id, MapCodec<P> codec) {
/* 28 */     return (BlockStateProviderType<P>)Registry.register(Registries.BLOCK_STATE_PROVIDER_TYPE, id, new BlockStateProviderType<>(codec));
/*    */   }
/*    */   
/*    */   public BlockStateProviderType(MapCodec<P> codec) {
/* 32 */     this.codec = codec;
/*    */   }
/*    */   
/*    */   public MapCodec<P> getCodec() {
/* 36 */     return this.codec;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\stateprovider\BlockStateProviderType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */