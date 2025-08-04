/*    */ package net.minecraft.util.shape;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.doubles.DoubleList;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ 
/*    */ public final class SimpleVoxelShape extends VoxelShape {
/*    */   protected SimpleVoxelShape(VoxelSet voxelSet) {
/*  9 */     super(voxelSet);
/*    */   }
/*    */ 
/*    */   
/*    */   public DoubleList getPointPositions(Direction.Axis axis) {
/* 14 */     return (DoubleList)new FractionalDoubleList(this.voxels.getSize(axis));
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getCoordIndex(Direction.Axis axis, double coord) {
/* 19 */     int i = this.voxels.getSize(axis);
/* 20 */     return MathHelper.floor(MathHelper.clamp(coord * i, -1.0D, i));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\shape\SimpleVoxelShape.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */