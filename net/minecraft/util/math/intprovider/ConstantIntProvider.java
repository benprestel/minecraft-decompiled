/*    */ package net.minecraft.util.math.intprovider;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class ConstantIntProvider extends IntProvider {
/*    */   public static final ConstantIntProvider ZERO = new ConstantIntProvider(0);
/*    */   public static final MapCodec<ConstantIntProvider> CODEC = Codec.INT.fieldOf("value").xmap(ConstantIntProvider::create, ConstantIntProvider::getValue);
/*    */   private final int value;
/*    */   
/*    */   public static ConstantIntProvider create(int value) {
/* 13 */     return (value == 0) ? ZERO : new ConstantIntProvider(value);
/*    */   }
/*    */   
/*    */   private ConstantIntProvider(int value) {
/* 17 */     this.value = value;
/*    */   }
/*    */   
/*    */   public int getValue() {
/* 21 */     return this.value;
/*    */   }
/*    */ 
/*    */   
/*    */   public int get(Random random) {
/* 26 */     return this.value;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getMin() {
/* 31 */     return this.value;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getMax() {
/* 36 */     return this.value;
/*    */   }
/*    */ 
/*    */   
/*    */   public IntProviderType<?> getType() {
/* 41 */     return IntProviderType.CONSTANT;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 45 */     return Integer.toString(this.value);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\intprovider\ConstantIntProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */