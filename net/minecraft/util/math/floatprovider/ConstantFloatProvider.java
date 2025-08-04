/*    */ package net.minecraft.util.math.floatprovider;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class ConstantFloatProvider extends FloatProvider {
/*    */   public static final ConstantFloatProvider ZERO = new ConstantFloatProvider(0.0F);
/*    */   public static final MapCodec<ConstantFloatProvider> CODEC = Codec.FLOAT.fieldOf("value").xmap(ConstantFloatProvider::create, ConstantFloatProvider::getValue);
/*    */   private final float value;
/*    */   
/*    */   public static ConstantFloatProvider create(float value) {
/* 13 */     return (value == 0.0F) ? ZERO : new ConstantFloatProvider(value);
/*    */   }
/*    */   
/*    */   private ConstantFloatProvider(float value) {
/* 17 */     this.value = value;
/*    */   }
/*    */   
/*    */   public float getValue() {
/* 21 */     return this.value;
/*    */   }
/*    */ 
/*    */   
/*    */   public float get(Random random) {
/* 26 */     return this.value;
/*    */   }
/*    */ 
/*    */   
/*    */   public float getMin() {
/* 31 */     return this.value;
/*    */   }
/*    */ 
/*    */   
/*    */   public float getMax() {
/* 36 */     return this.value;
/*    */   }
/*    */ 
/*    */   
/*    */   public FloatProviderType<?> getType() {
/* 41 */     return FloatProviderType.CONSTANT;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 45 */     return Float.toString(this.value);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\floatprovider\ConstantFloatProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */