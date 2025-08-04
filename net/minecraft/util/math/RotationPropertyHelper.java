/*    */ package net.minecraft.util.math;
/*    */ 
/*    */ import java.util.Optional;
/*    */ 
/*    */ public class RotationPropertyHelper {
/*    */   private static final RotationCalculator CALCULATOR = new RotationCalculator(4);
/*    */   private static final int MAX = CALCULATOR.getMax();
/*    */   private static final int NORTH = 0;
/*    */   private static final int EAST = 4;
/*    */   private static final int SOUTH = 8;
/*    */   private static final int WEST = 12;
/*    */   
/*    */   public static int getMax() {
/* 14 */     return MAX;
/*    */   }
/*    */   
/*    */   public static int fromDirection(Direction direction) {
/* 18 */     return CALCULATOR.toRotation(direction);
/*    */   }
/*    */   
/*    */   public static int fromYaw(float yaw) {
/* 22 */     return CALCULATOR.toClampedRotation(yaw);
/*    */   }
/*    */   
/*    */   public static Optional<Direction> toDirection(int rotation) {
/* 26 */     switch (rotation) { case 0: 
/*    */       case 4: 
/*    */       case 8:
/*    */       
/*    */       case 12:
/* 31 */        }  Direction direction = null;
/*    */     
/* 33 */     return Optional.ofNullable(direction);
/*    */   }
/*    */   
/*    */   public static float toDegrees(int rotation) {
/* 37 */     return CALCULATOR.toWrappedDegrees(rotation);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\RotationPropertyHelper.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */