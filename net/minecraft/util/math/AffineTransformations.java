/*    */ package net.minecraft.util.math;
/*    */ 
/*    */ import com.google.common.collect.Maps;
/*    */ import java.util.Map;
/*    */ import net.minecraft.util.Util;
/*    */ import org.joml.Matrix4f;
/*    */ import org.joml.Matrix4fc;
/*    */ import org.joml.Quaternionf;
/*    */ import org.joml.Vector3f;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AffineTransformations
/*    */ {
/*    */   private static final Map<Direction, AffineTransformation> DIRECTION_ROTATIONS = Maps.newEnumMap(Map.of(Direction.SOUTH, AffineTransformation.identity(), Direction.EAST, new AffineTransformation(null, (new Quaternionf()).rotateY(1.5707964F), null, null), Direction.WEST, new AffineTransformation(null, (new Quaternionf()).rotateY(-1.5707964F), null, null), Direction.NORTH, new AffineTransformation(null, (new Quaternionf()).rotateY(3.1415927F), null, null), Direction.UP, new AffineTransformation(null, (new Quaternionf()).rotateX(-1.5707964F), null, null), Direction.DOWN, new AffineTransformation(null, (new Quaternionf()).rotateX(1.5707964F), null, null)));
/*    */   private static final Map<Direction, AffineTransformation> INVERTED_DIRECTION_ROTATIONS = Maps.newEnumMap(Util.transformMapValues(DIRECTION_ROTATIONS, AffineTransformation::invert));
/*    */   
/*    */   public static AffineTransformation setupUvLock(AffineTransformation transformation) {
/* 32 */     Matrix4f matrix4f = (new Matrix4f()).translation(0.5F, 0.5F, 0.5F);
/* 33 */     matrix4f.mul(transformation.getMatrix());
/* 34 */     matrix4f.translate(-0.5F, -0.5F, -0.5F);
/* 35 */     return new AffineTransformation((Matrix4fc)matrix4f);
/*    */   }
/*    */   
/*    */   public static AffineTransformation method_35829(AffineTransformation transformation) {
/* 39 */     Matrix4f matrix4f = (new Matrix4f()).translation(-0.5F, -0.5F, -0.5F);
/* 40 */     matrix4f.mul(transformation.getMatrix());
/* 41 */     matrix4f.translate(0.5F, 0.5F, 0.5F);
/* 42 */     return new AffineTransformation((Matrix4fc)matrix4f);
/*    */   }
/*    */   
/*    */   public static AffineTransformation getTransformed(AffineTransformation affineTransformation, Direction direction) {
/* 46 */     if (MatrixUtil.isIdentity(affineTransformation.getMatrix())) {
/* 47 */       return affineTransformation;
/*    */     }
/* 49 */     AffineTransformation affineTransformation2 = DIRECTION_ROTATIONS.get(direction);
/* 50 */     affineTransformation2 = affineTransformation.multiply(affineTransformation2);
/* 51 */     Vector3f vector3f = affineTransformation2.getMatrix().transformDirection(new Vector3f(0.0F, 0.0F, 1.0F));
/* 52 */     Direction direction2 = Direction.getFacing(vector3f.x, vector3f.y, vector3f.z);
/* 53 */     return ((AffineTransformation)INVERTED_DIRECTION_ROTATIONS.get(direction2)).multiply(affineTransformation2);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\AffineTransformations.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */