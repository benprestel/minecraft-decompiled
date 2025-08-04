/*    */ package net.minecraft.util.shape;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
/*    */ import it.unimi.dsi.fastutil.doubles.DoubleList;
/*    */ import java.util.Arrays;
/*    */ import net.minecraft.util.Util;
/*    */ import net.minecraft.util.math.Direction;
/*    */ 
/*    */ public class ArrayVoxelShape extends VoxelShape {
/*    */   private final DoubleList xPoints;
/*    */   private final DoubleList yPoints;
/*    */   private final DoubleList zPoints;
/*    */   
/*    */   protected ArrayVoxelShape(VoxelSet shape, double[] xPoints, double[] yPoints, double[] zPoints) {
/* 15 */     this(shape, 
/*    */         
/* 17 */         (DoubleList)DoubleArrayList.wrap(Arrays.copyOf(xPoints, shape.getXSize() + 1)), 
/* 18 */         (DoubleList)DoubleArrayList.wrap(Arrays.copyOf(yPoints, shape.getYSize() + 1)), 
/* 19 */         (DoubleList)DoubleArrayList.wrap(Arrays.copyOf(zPoints, shape.getZSize() + 1)));
/*    */   }
/*    */ 
/*    */   
/*    */   ArrayVoxelShape(VoxelSet shape, DoubleList xPoints, DoubleList yPoints, DoubleList zPoints) {
/* 24 */     super(shape);
/* 25 */     int i = shape.getXSize() + 1;
/* 26 */     int j = shape.getYSize() + 1;
/* 27 */     int k = shape.getZSize() + 1;
/* 28 */     if (i != xPoints.size() || j != yPoints.size() || k != zPoints.size())
/*    */     {
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 34 */       throw (IllegalArgumentException)Util.getFatalOrPause(new IllegalArgumentException("Lengths of point arrays must be consistent with the size of the VoxelShape.")); } 
/*    */     this.xPoints = xPoints;
/*    */     this.yPoints = yPoints;
/*    */     this.zPoints = zPoints;
/*    */   }
/*    */   
/*    */   public DoubleList getPointPositions(Direction.Axis axis) {
/* 41 */     switch (null.field_1364[axis.ordinal()]) { default: throw new MatchException(null, null);case 1: case 2: case 3: break; }  return 
/*    */ 
/*    */       
/* 44 */       this.zPoints;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\shape\ArrayVoxelShape.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */