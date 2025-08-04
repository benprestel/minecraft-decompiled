/*    */ package net.minecraft.world.gen.stateprovider;
/*    */ import com.mojang.datafixers.Products;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class NoiseBlockStateProvider extends AbstractNoiseBlockStateProvider {
/*    */   static {
/* 18 */     CODEC = RecordCodecBuilder.mapCodec(instance -> fillNoiseCodecFields(instance).apply((Applicative)instance, NoiseBlockStateProvider::new));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<NoiseBlockStateProvider> CODEC;
/*    */   protected final List<BlockState> states;
/*    */   
/*    */   protected static <P extends NoiseBlockStateProvider> Products.P4<RecordCodecBuilder.Mu<P>, Long, DoublePerlinNoiseSampler.NoiseParameters, Float, List<BlockState>> fillNoiseCodecFields(RecordCodecBuilder.Instance<P> instance) {
/* 26 */     return fillCodecFields((RecordCodecBuilder.Instance)instance).and((App)Codecs.nonEmptyList(BlockState.CODEC.listOf()).fieldOf("states").forGetter(noiseBlockStateProvider -> noiseBlockStateProvider.states));
/*    */   }
/*    */   
/*    */   public NoiseBlockStateProvider(long seed, DoublePerlinNoiseSampler.NoiseParameters noiseParameters, float scale, List<BlockState> states) {
/* 30 */     super(seed, noiseParameters, scale);
/* 31 */     this.states = states;
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockStateProviderType<?> getType() {
/* 36 */     return BlockStateProviderType.NOISE_PROVIDER;
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState get(Random random, BlockPos pos) {
/* 41 */     return getStateFromList(this.states, pos, this.scale);
/*    */   }
/*    */   
/*    */   protected BlockState getStateFromList(List<BlockState> states, BlockPos pos, double scale) {
/* 45 */     double d = getNoiseValue(pos, scale);
/* 46 */     return getStateAtValue(states, d);
/*    */   }
/*    */   
/*    */   protected BlockState getStateAtValue(List<BlockState> states, double value) {
/* 50 */     double d = MathHelper.clamp((1.0D + value) / 2.0D, 0.0D, 0.9999D);
/* 51 */     return states.get((int)(d * states.size()));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\stateprovider\NoiseBlockStateProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */