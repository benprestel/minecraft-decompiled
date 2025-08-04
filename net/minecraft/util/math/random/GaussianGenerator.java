/*    */ package net.minecraft.util.math.random;
/*    */ 
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ 
/*    */ public class GaussianGenerator {
/*    */   public final Random baseRandom;
/*    */   private double nextNextGaussian;
/*    */   private boolean hasNextGaussian;
/*    */   
/*    */   public GaussianGenerator(Random baseRandom) {
/* 11 */     this.baseRandom = baseRandom;
/*    */   }
/*    */   
/*    */   public void reset() {
/* 15 */     this.hasNextGaussian = false;
/*    */   }
/*    */   public double next() {
/*    */     double d, e, f;
/* 19 */     if (this.hasNextGaussian) {
/* 20 */       this.hasNextGaussian = false;
/* 21 */       return this.nextNextGaussian;
/*    */     } 
/*    */ 
/*    */ 
/*    */     
/*    */     do {
/* 27 */       d = 2.0D * this.baseRandom.nextDouble() - 1.0D;
/* 28 */       e = 2.0D * this.baseRandom.nextDouble() - 1.0D;
/* 29 */       f = MathHelper.square(d) + MathHelper.square(e);
/* 30 */     } while (f >= 1.0D || f == 0.0D);
/*    */     
/* 32 */     double g = Math.sqrt(-2.0D * Math.log(f) / f);
/* 33 */     this.nextNextGaussian = e * g;
/* 34 */     this.hasNextGaussian = true;
/* 35 */     return d * g;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\random\GaussianGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */