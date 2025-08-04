/*    */ package net.minecraft.util.math.intprovider;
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
/*    */ public class ClampedNormalIntProvider extends IntProvider {
/*    */   public static final MapCodec<ClampedNormalIntProvider> CODEC;
/*    */   private final float mean;
/*    */   
/*    */   static {
/* 18 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.FLOAT.fieldOf("mean").forGetter(()), (App)Codec.FLOAT.fieldOf("deviation").forGetter(()), (App)Codec.INT.fieldOf("min_inclusive").forGetter(()), (App)Codec.INT.fieldOf("max_inclusive").forGetter(())).apply((Applicative)instance, ClampedNormalIntProvider::new)).validate(provider -> (provider.max < provider.min) ? DataResult.error(()) : DataResult.success(provider));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private final float deviation;
/*    */   
/*    */   private final int min;
/*    */   
/*    */   private final int max;
/*    */ 
/*    */   
/*    */   public static ClampedNormalIntProvider of(float mean, float deviation, int min, int max) {
/* 31 */     return new ClampedNormalIntProvider(mean, deviation, min, max);
/*    */   }
/*    */   
/*    */   private ClampedNormalIntProvider(float mean, float deviation, int min, int max) {
/* 35 */     this.mean = mean;
/* 36 */     this.deviation = deviation;
/* 37 */     this.min = min;
/* 38 */     this.max = max;
/*    */   }
/*    */ 
/*    */   
/*    */   public int get(Random random) {
/* 43 */     return next(random, this.mean, this.deviation, this.min, this.max);
/*    */   }
/*    */   
/*    */   public static int next(Random random, float mean, float deviation, float min, float max) {
/* 47 */     return (int)MathHelper.clamp(MathHelper.nextGaussian(random, mean, deviation), min, max);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getMin() {
/* 52 */     return this.min;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getMax() {
/* 57 */     return this.max;
/*    */   }
/*    */ 
/*    */   
/*    */   public IntProviderType<?> getType() {
/* 62 */     return IntProviderType.CLAMPED_NORMAL;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 66 */     return "normal(" + this.mean + ", " + this.deviation + ") in [" + this.min + "-" + this.max + "]";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\intprovider\ClampedNormalIntProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */