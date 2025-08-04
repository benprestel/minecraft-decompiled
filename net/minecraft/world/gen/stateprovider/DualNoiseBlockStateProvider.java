/*    */ package net.minecraft.world.gen.stateprovider;
/*    */ 
/*    */ import com.google.common.collect.Lists;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function7;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ import net.minecraft.util.dynamic.Range;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
/*    */ import net.minecraft.util.math.random.CheckedRandom;
/*    */ import net.minecraft.util.math.random.ChunkRandom;
/*    */ import net.minecraft.util.math.random.Random;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DualNoiseBlockStateProvider
/*    */   extends NoiseBlockStateProvider
/*    */ {
/*    */   public static final MapCodec<DualNoiseBlockStateProvider> DUAL_CODEC;
/*    */   private final Range<Integer> variety;
/*    */   private final DoublePerlinNoiseSampler.NoiseParameters slowNoiseParameters;
/*    */   private final float slowScale;
/*    */   private final DoublePerlinNoiseSampler slowNoiseSampler;
/*    */   
/*    */   public DualNoiseBlockStateProvider(Range<Integer> variety, DoublePerlinNoiseSampler.NoiseParameters slowNoiseParameters, float slowScale, long seed, DoublePerlinNoiseSampler.NoiseParameters noiseParameters, float scale, List<BlockState> states) {
/* 44 */     super(seed, noiseParameters, scale, states);
/* 45 */     this.variety = variety;
/* 46 */     this.slowNoiseParameters = slowNoiseParameters;
/* 47 */     this.slowScale = slowScale;
/* 48 */     this.slowNoiseSampler = DoublePerlinNoiseSampler.create((Random)new ChunkRandom((Random)new CheckedRandom(seed)), slowNoiseParameters);
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockStateProviderType<?> getType() {
/* 53 */     return BlockStateProviderType.DUAL_NOISE_PROVIDER;
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState get(Random random, BlockPos pos) {
/* 58 */     double d = getSlowNoiseValue(pos);
/*    */     
/* 60 */     int i = (int)MathHelper.clampedMap(d, -1.0D, 1.0D, ((Integer)this.variety.minInclusive()).intValue(), (((Integer)this.variety.maxInclusive()).intValue() + 1));
/*    */     
/* 62 */     List<BlockState> list = Lists.newArrayListWithCapacity(i);
/*    */     
/* 64 */     for (int j = 0; j < i; j++) {
/* 65 */       list.add(getStateAtValue(this.states, getSlowNoiseValue(pos.add(j * 54545, 0, j * 34234))));
/*    */     }
/*    */     
/* 68 */     return getStateFromList(list, pos, this.scale);
/*    */   }
/*    */   
/*    */   protected double getSlowNoiseValue(BlockPos pos) {
/* 72 */     return this.slowNoiseSampler.sample((pos.getX() * this.slowScale), (pos.getY() * this.slowScale), (pos.getZ() * this.slowScale));
/*    */   }
/*    */   
/*    */   static {
/*    */     DUAL_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Range.createRangedCodec((Codec)Codec.INT, Integer.valueOf(1), Integer.valueOf(64)).fieldOf("variety").forGetter(()), (App)DoublePerlinNoiseSampler.NoiseParameters.CODEC.fieldOf("slow_noise").forGetter(()), (App)Codecs.POSITIVE_FLOAT.fieldOf("slow_scale").forGetter(())).and(fillNoiseCodecFields(instance)).apply((Applicative)instance, DualNoiseBlockStateProvider::new));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\stateprovider\DualNoiseBlockStateProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */