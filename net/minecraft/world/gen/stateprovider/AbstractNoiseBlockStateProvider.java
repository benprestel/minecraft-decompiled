/*    */ package net.minecraft.world.gen.stateprovider;
/*    */ 
/*    */ import com.mojang.datafixers.Products;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.util.dynamic.Codecs;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
/*    */ import net.minecraft.util.math.random.CheckedRandom;
/*    */ import net.minecraft.util.math.random.ChunkRandom;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public abstract class AbstractNoiseBlockStateProvider
/*    */   extends BlockStateProvider {
/*    */   protected final long seed;
/*    */   protected final DoublePerlinNoiseSampler.NoiseParameters noiseParameters;
/*    */   protected final float scale;
/*    */   protected final DoublePerlinNoiseSampler noiseSampler;
/*    */   
/*    */   protected static <P extends AbstractNoiseBlockStateProvider> Products.P3<RecordCodecBuilder.Mu<P>, Long, DoublePerlinNoiseSampler.NoiseParameters, Float> fillCodecFields(RecordCodecBuilder.Instance<P> instance) {
/* 22 */     return instance.group((App)Codec.LONG
/* 23 */         .fieldOf("seed").forGetter(abstractNoiseBlockStateProvider -> Long.valueOf(abstractNoiseBlockStateProvider.seed)), (App)DoublePerlinNoiseSampler.NoiseParameters.CODEC
/*    */ 
/*    */         
/* 26 */         .fieldOf("noise").forGetter(abstractNoiseBlockStateProvider -> abstractNoiseBlockStateProvider.noiseParameters), (App)Codecs.POSITIVE_FLOAT
/* 27 */         .fieldOf("scale").forGetter(abstractNoiseBlockStateProvider -> Float.valueOf(abstractNoiseBlockStateProvider.scale)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected AbstractNoiseBlockStateProvider(long seed, DoublePerlinNoiseSampler.NoiseParameters noiseParameters, float scale) {
/* 32 */     this.seed = seed;
/* 33 */     this.noiseParameters = noiseParameters;
/* 34 */     this.scale = scale;
/* 35 */     this.noiseSampler = DoublePerlinNoiseSampler.create((Random)new ChunkRandom((Random)new CheckedRandom(seed)), noiseParameters);
/*    */   }
/*    */   
/*    */   protected double getNoiseValue(BlockPos pos, double scale) {
/* 39 */     return this.noiseSampler.sample(pos.getX() * scale, pos.getY() * scale, pos.getZ() * scale);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\stateprovider\AbstractNoiseBlockStateProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */