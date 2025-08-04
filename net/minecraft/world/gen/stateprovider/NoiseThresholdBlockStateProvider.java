/*    */ package net.minecraft.world.gen.stateprovider;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function8;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.List;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.util.Util;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class NoiseThresholdBlockStateProvider
/*    */   extends AbstractNoiseBlockStateProvider
/*    */ {
/*    */   public static final MapCodec<NoiseThresholdBlockStateProvider> CODEC;
/*    */   private final float threshold;
/*    */   private final float highChance;
/*    */   private final BlockState defaultState;
/*    */   private final List<BlockState> lowStates;
/*    */   private final List<BlockState> highStates;
/*    */   
/*    */   public NoiseThresholdBlockStateProvider(long seed, DoublePerlinNoiseSampler.NoiseParameters noiseParameters, float scale, float threshold, float highChance, BlockState defaultState, List<BlockState> lowStates, List<BlockState> highStates) {
/* 48 */     super(seed, noiseParameters, scale);
/* 49 */     this.threshold = threshold;
/* 50 */     this.highChance = highChance;
/* 51 */     this.defaultState = defaultState;
/* 52 */     this.lowStates = lowStates;
/* 53 */     this.highStates = highStates;
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockStateProviderType<?> getType() {
/* 58 */     return BlockStateProviderType.NOISE_THRESHOLD_PROVIDER;
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState get(Random random, BlockPos pos) {
/* 63 */     double d = getNoiseValue(pos, this.scale);
/* 64 */     if (d < this.threshold) {
/* 65 */       return (BlockState)Util.getRandom(this.lowStates, random);
/*    */     }
/* 67 */     return (random.nextFloat() < this.highChance) ? (BlockState)Util.getRandom(this.highStates, random) : this.defaultState;
/*    */   }
/*    */   
/*    */   static {
/*    */     CODEC = RecordCodecBuilder.mapCodec(instance -> fillCodecFields(instance).and(instance.group((App)Codec.floatRange(-1.0F, 1.0F).fieldOf("threshold").forGetter(()), (App)Codec.floatRange(0.0F, 1.0F).fieldOf("high_chance").forGetter(()), (App)BlockState.CODEC.fieldOf("default_state").forGetter(()), (App)Codecs.nonEmptyList(BlockState.CODEC.listOf()).fieldOf("low_states").forGetter(()), (App)Codecs.nonEmptyList(BlockState.CODEC.listOf()).fieldOf("high_states").forGetter(()))).apply((Applicative)instance, NoiseThresholdBlockStateProvider::new));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\stateprovider\NoiseThresholdBlockStateProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */