/*    */ package net.minecraft.util.math.floatprovider;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class UniformFloatProvider extends FloatProvider {
/*    */   static {
/* 15 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.FLOAT.fieldOf("min_inclusive").forGetter(()), (App)Codec.FLOAT.fieldOf("max_exclusive").forGetter(())).apply((Applicative)instance, UniformFloatProvider::new)).validate(provider -> (provider.max <= provider.min) ? DataResult.error(()) : DataResult.success(provider));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final MapCodec<UniformFloatProvider> CODEC;
/*    */   
/*    */   private final float min;
/*    */   
/*    */   private final float max;
/*    */   
/*    */   private UniformFloatProvider(float min, float max) {
/* 26 */     this.min = min;
/* 27 */     this.max = max;
/*    */   }
/*    */   
/*    */   public static UniformFloatProvider create(float min, float max) {
/* 31 */     if (max <= min) {
/* 32 */       throw new IllegalArgumentException("Max must exceed min");
/*    */     }
/* 34 */     return new UniformFloatProvider(min, max);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public float get(Random random) {
/* 40 */     return MathHelper.nextBetween(random, this.min, this.max);
/*    */   }
/*    */ 
/*    */   
/*    */   public float getMin() {
/* 45 */     return this.min;
/*    */   }
/*    */ 
/*    */   
/*    */   public float getMax() {
/* 50 */     return this.max;
/*    */   }
/*    */ 
/*    */   
/*    */   public FloatProviderType<?> getType() {
/* 55 */     return FloatProviderType.UNIFORM;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 59 */     return "[" + this.min + "-" + this.max + "]";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\floatprovider\UniformFloatProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */