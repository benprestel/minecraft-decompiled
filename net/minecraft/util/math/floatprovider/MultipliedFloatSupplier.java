/*    */ package net.minecraft.util.math.floatprovider;
/*    */ 
/*    */ import java.util.Arrays;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ 
/*    */ public class MultipliedFloatSupplier implements FloatSupplier {
/*    */   private final FloatSupplier[] multipliers;
/*    */   
/*    */   public MultipliedFloatSupplier(FloatSupplier... multipliers) {
/* 10 */     this.multipliers = multipliers;
/*    */   }
/*    */ 
/*    */   
/*    */   public float get(Random random) {
/* 15 */     float f = 1.0F;
/*    */     
/* 17 */     for (FloatSupplier floatSupplier : this.multipliers) {
/* 18 */       f *= floatSupplier.get(random);
/*    */     }
/*    */     
/* 21 */     return f;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 25 */     return "MultipliedFloats" + Arrays.toString((Object[])this.multipliers);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\floatprovider\MultipliedFloatSupplier.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */