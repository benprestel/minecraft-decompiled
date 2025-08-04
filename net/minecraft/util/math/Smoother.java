/*    */ package net.minecraft.util.math;
/*    */ 
/*    */ public class Smoother {
/*    */   private double actualSum;
/*    */   private double smoothedSum;
/*    */   private double movementLatency;
/*    */   
/*    */   public double smooth(double original, double smoother) {
/*  9 */     this.actualSum += original;
/* 10 */     double d = this.actualSum - this.smoothedSum;
/* 11 */     double e = MathHelper.lerp(0.5D, this.movementLatency, d);
/* 12 */     double f = Math.signum(d);
/* 13 */     if (f * d > f * this.movementLatency) {
/* 14 */       d = e;
/*    */     }
/*    */     
/* 17 */     this.movementLatency = e;
/* 18 */     this.smoothedSum += d * smoother;
/* 19 */     return d * smoother;
/*    */   }
/*    */   
/*    */   public void clear() {
/* 23 */     this.actualSum = 0.0D;
/* 24 */     this.smoothedSum = 0.0D;
/* 25 */     this.movementLatency = 0.0D;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\Smoother.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */