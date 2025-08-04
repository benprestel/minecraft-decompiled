/*    */ package net.minecraft.util.math;@FunctionalInterface
/*    */ public interface RotationAxis {
/*    */   public static final RotationAxis NEGATIVE_X;
/*    */   public static final RotationAxis POSITIVE_X;
/*    */   public static final RotationAxis NEGATIVE_Y;
/*    */   
/*    */   static {
/*  8 */     NEGATIVE_X = (rad -> (new Quaternionf()).rotationX(-rad));
/*  9 */     POSITIVE_X = (rad -> (new Quaternionf()).rotationX(rad));
/* 10 */     NEGATIVE_Y = (rad -> (new Quaternionf()).rotationY(-rad));
/* 11 */     POSITIVE_Y = (rad -> (new Quaternionf()).rotationY(rad));
/* 12 */     NEGATIVE_Z = (rad -> (new Quaternionf()).rotationZ(-rad));
/* 13 */     POSITIVE_Z = (rad -> (new Quaternionf()).rotationZ(rad));
/*    */   } public static final RotationAxis POSITIVE_Y; public static final RotationAxis NEGATIVE_Z; public static final RotationAxis POSITIVE_Z;
/*    */   static RotationAxis of(Vector3f axis) {
/* 16 */     return rad -> (new Quaternionf()).rotationAxis(rad, (Vector3fc)vector3f);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   default Quaternionf rotationDegrees(float deg) {
/* 22 */     return rotation(deg * 0.017453292F);
/*    */   }
/*    */   
/*    */   Quaternionf rotation(float paramFloat);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\RotationAxis.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */