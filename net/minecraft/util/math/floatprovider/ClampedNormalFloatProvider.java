/*    */ package net.minecraft.util.math.floatprovider;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class ClampedNormalFloatProvider extends FloatProvider {
/*    */   public static final MapCodec<ClampedNormalFloatProvider> CODEC;
/*    */   private final float mean;
/*    */   
/*    */   static {
/* 18 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.FLOAT.fieldOf("mean").forGetter(()), (App)Codec.FLOAT.fieldOf("deviation").forGetter(()), (App)Codec.FLOAT.fieldOf("min").forGetter(()), (App)Codec.FLOAT.fieldOf("max").forGetter(())).apply((Applicative)instance, ClampedNormalFloatProvider::new)).validate(provider -> (provider.max < provider.min) ? DataResult.error(()) : DataResult.success(provider));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private final float deviation;
/*    */   
/*    */   private final float min;
/*    */   
/*    */   private final float max;
/*    */ 
/*    */   
/*    */   public static ClampedNormalFloatProvider create(float mean, float deviation, float min, float max) {
/* 31 */     return new ClampedNormalFloatProvider(mean, deviation, min, max);
/*    */   }
/*    */   
/*    */   private ClampedNormalFloatProvider(float mean, float deviation, float min, float max) {
/* 35 */     this.mean = mean;
/* 36 */     this.deviation = deviation;
/* 37 */     this.min = min;
/* 38 */     this.max = max;
/*    */   }
/*    */ 
/*    */   
/*    */   public float get(Random random) {
/* 43 */     return get(random, this.mean, this.deviation, this.min, this.max);
/*    */   }
/*    */   
/*    */   public static float get(Random random, float mean, float deviation, float min, float max) {
/* 47 */     return MathHelper.clamp(MathHelper.nextGaussian(random, mean, deviation), min, max);
/*    */   }
/*    */ 
/*    */   
/*    */   public float getMin() {
/* 52 */     return this.min;
/*    */   }
/*    */ 
/*    */   
/*    */   public float getMax() {
/* 57 */     return this.max;
/*    */   }
/*    */ 
/*    */   
/*    */   public FloatProviderType<?> getType() {
/* 62 */     return FloatProviderType.CLAMPED_NORMAL;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 66 */     return "normal(" + this.mean + ", " + this.deviation + ") in [" + this.min + "-" + this.max + "]";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\floatprovider\ClampedNormalFloatProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */