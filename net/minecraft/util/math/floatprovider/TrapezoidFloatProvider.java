/*    */ package net.minecraft.util.math.floatprovider;
/*    */ 
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import com.mojang.datafixers.kinds.Applicative;
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class TrapezoidFloatProvider extends FloatProvider {
/*    */   public static final MapCodec<TrapezoidFloatProvider> CODEC;
/*    */   
/*    */   static {
/* 16 */     CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.FLOAT.fieldOf("min").forGetter(()), (App)Codec.FLOAT.fieldOf("max").forGetter(()), (App)Codec.FLOAT.fieldOf("plateau").forGetter(())).apply((Applicative)instance, TrapezoidFloatProvider::new)).validate(provider -> (provider.max < provider.min) ? DataResult.error(()) : ((provider.plateau > provider.max - provider.min) ? DataResult.error(()) : DataResult.success(provider)));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private final float min;
/*    */ 
/*    */ 
/*    */   
/*    */   private final float max;
/*    */ 
/*    */   
/*    */   private final float plateau;
/*    */ 
/*    */ 
/*    */   
/*    */   public static TrapezoidFloatProvider create(float min, float max, float plateau) {
/* 34 */     return new TrapezoidFloatProvider(min, max, plateau);
/*    */   }
/*    */   
/*    */   private TrapezoidFloatProvider(float min, float max, float plateau) {
/* 38 */     this.min = min;
/* 39 */     this.max = max;
/* 40 */     this.plateau = plateau;
/*    */   }
/*    */ 
/*    */   
/*    */   public float get(Random random) {
/* 45 */     float f = this.max - this.min;
/* 46 */     float g = (f - this.plateau) / 2.0F;
/* 47 */     float h = f - g;
/* 48 */     return this.min + random.nextFloat() * h + random.nextFloat() * g;
/*    */   }
/*    */ 
/*    */   
/*    */   public float getMin() {
/* 53 */     return this.min;
/*    */   }
/*    */ 
/*    */   
/*    */   public float getMax() {
/* 58 */     return this.max;
/*    */   }
/*    */ 
/*    */   
/*    */   public FloatProviderType<?> getType() {
/* 63 */     return FloatProviderType.TRAPEZOID;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 67 */     return "trapezoid(" + this.plateau + ") in [" + this.min + "-" + this.max + "]";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\floatprovider\TrapezoidFloatProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */