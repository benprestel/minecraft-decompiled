/*    */ package net.minecraft.util.shape;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.doubles.DoubleList;
/*    */ import net.minecraft.util.math.Direction;
/*    */ 
/*    */ public class SlicedVoxelShape extends VoxelShape {
/*    */   private final VoxelShape shape;
/*    */   private final Direction.Axis axis;
/*    */   private static final DoubleList POINTS = (DoubleList)new FractionalDoubleList(1);
/*    */   
/*    */   public SlicedVoxelShape(VoxelShape shape, Direction.Axis axis, int sliceWidth) {
/* 12 */     super(createVoxelSet(shape.voxels, axis, sliceWidth));
/* 13 */     this.shape = shape;
/* 14 */     this.axis = axis;
/*    */   }
/*    */   
/*    */   private static VoxelSet createVoxelSet(VoxelSet voxelSet, Direction.Axis axis, int sliceWidth) {
/* 18 */     return new CroppedVoxelSet(voxelSet, axis
/*    */         
/* 20 */         .choose(sliceWidth, 0, 0), axis
/* 21 */         .choose(0, sliceWidth, 0), axis
/* 22 */         .choose(0, 0, sliceWidth), axis
/* 23 */         .choose(sliceWidth + 1, voxelSet.sizeX, voxelSet.sizeX), axis
/* 24 */         .choose(voxelSet.sizeY, sliceWidth + 1, voxelSet.sizeY), axis
/* 25 */         .choose(voxelSet.sizeZ, voxelSet.sizeZ, sliceWidth + 1));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public DoubleList getPointPositions(Direction.Axis axis) {
/* 31 */     return (axis == this.axis) ? POINTS : this.shape.getPointPositions(axis);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\shape\SlicedVoxelShape.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */