/*    */ package net.minecraft.util.math;
/*    */ 
/*    */ import java.util.Arrays;
/*    */ import net.minecraft.util.Util;
/*    */ import org.joml.Matrix3f;
/*    */ import org.joml.Matrix3fc;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum AxisTransformation
/*    */ {
/*    */   P123(0, 1, 2),
/*    */   P213(1, 0, 2),
/*    */   P132(0, 2, 1),
/*    */   P231(1, 2, 0),
/*    */   P312(2, 0, 1),
/*    */   P321(2, 1, 0);
/*    */   private final int[] mappings;
/*    */   private final Matrix3fc matrix;
/*    */   private static final int NUM_AXES = 3;
/*    */   private static final AxisTransformation[][] COMBINATIONS;
/*    */   
/*    */   AxisTransformation(int xMapping, int yMapping, int zMapping) {
/* 41 */     this.mappings = new int[] { xMapping, yMapping, zMapping };
/* 42 */     Matrix3f matrix3f = (new Matrix3f()).zero();
/* 43 */     matrix3f.set(map(0), 0, 1.0F);
/* 44 */     matrix3f.set(map(1), 1, 1.0F);
/* 45 */     matrix3f.set(map(2), 2, 1.0F);
/* 46 */     this.matrix = (Matrix3fc)matrix3f;
/*    */   }
/*    */   
/*    */   public AxisTransformation prepend(AxisTransformation transformation) {
/* 50 */     return COMBINATIONS[ordinal()][transformation.ordinal()];
/*    */   }
/*    */   
/*    */   public int map(int oldAxis) {
/* 54 */     return this.mappings[oldAxis];
/*    */   }
/*    */   
/*    */   public Matrix3fc getMatrix() {
/* 58 */     return this.matrix;
/*    */   }
/*    */   
/*    */   static {
/*    */     COMBINATIONS = (AxisTransformation[][])Util.make(new AxisTransformation[(values()).length][(values()).length], combinations -> {
/*    */           for (AxisTransformation axisTransformation : values()) {
/*    */             for (AxisTransformation axisTransformation2 : values()) {
/*    */               int[] is = new int[3];
/*    */               for (int i = 0; i < 3; i++)
/*    */                 is[i] = axisTransformation.mappings[axisTransformation2.mappings[i]]; 
/*    */               AxisTransformation axisTransformation3 = Arrays.<AxisTransformation>stream(values()).filter(()).findFirst().get();
/*    */               combinations[axisTransformation.ordinal()][axisTransformation2.ordinal()] = axisTransformation3;
/*    */             } 
/*    */           } 
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\math\AxisTransformation.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */