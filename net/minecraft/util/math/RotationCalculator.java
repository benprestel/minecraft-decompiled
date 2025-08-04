/*    */ package net.minecraft.util.math;
/*    */ 
/*    */ public class RotationCalculator {
/*    */   private final int max;
/*    */   private final int precision;
/*    */   private final float rotationPerDegrees;
/*    */   private final float degreesPerRotation;
/*    */   
/*    */   public RotationCalculator(int precision) {
/* 10 */     if (precision < 2)
/* 11 */       throw new IllegalArgumentException("Precision cannot be less than 2 bits"); 
/* 12 */     if (precision > 30) {
/* 13 */       throw new IllegalArgumentException("Precision cannot be greater than 30 bits");
/*    */     }
/* 15 */     int i = 1 << precision;
/* 16 */     this.max = i - 1;
/* 17 */     this.precision = precision;
/* 18 */     this.rotationPerDegrees = i / 360.0F;
/* 19 */     this.degreesPerRotation = 360.0F / i;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean areRotationsParallel(int alpha, int beta) {
/* 24 */     int i = getMax() >> 1;
/* 25 */     return ((alpha & i) == (beta & i));
/*    */   }
/*    */   
/*    */   public int toRotation(Direction direction) {
/* 29 */     if (direction.getAxis().isVertical()) {
/* 30 */       return 0;
/*    */     }
/* 32 */     int i = direction.getHorizontalQuarterTurns();
/* 33 */     return i << this.precision - 2;
/*    */   }
/*    */ 
/*    */   
/*    */   public int toRotation(float degrees) {
/* 38 */     return Math.round(degrees * this.rotationPerDegrees);
/*    */   }
/*    */   
/*    */   public int toClampedRotation(float degrees) {
/* 42 */     return clamp(toRotation(degrees));
/*    */   }
/*    */   
/*    */   public float toDegrees(int rotation) {
/* 46 */     return rotation * this.degreesPerRotation;
/*    */   }
/*    */   
/*    */   public float toWrappedDegrees(int rotation) {
/* 50 */     float f = toDegrees(clamp(rotation));
/* 51 */     return (f >= 180.0F) ? (f - 360.0F) : f;
/*    */   }
/*    */   
/*    */   public int clamp(int rotationBits) {
/* 55 */     return rotationBits & this.max;
/*    */   }
/*    */   
/*    */   public int getMax() {
/* 59 */     return this.max;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\RotationCalculator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */