/*    */ package net.minecraft.util.shape;
/*    */ 
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ 
/*    */ public final class CroppedVoxelSet extends VoxelSet {
/*    */   private final VoxelSet parent;
/*    */   private final int minX;
/*    */   private final int minY;
/*    */   private final int minZ;
/*    */   private final int maxX;
/*    */   private final int maxY;
/*    */   private final int maxZ;
/*    */   
/*    */   protected CroppedVoxelSet(VoxelSet parent, int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
/* 16 */     super(maxX - minX, maxY - minY, maxZ - minZ);
/* 17 */     this.parent = parent;
/* 18 */     this.minX = minX;
/* 19 */     this.minY = minY;
/* 20 */     this.minZ = minZ;
/* 21 */     this.maxX = maxX;
/* 22 */     this.maxY = maxY;
/* 23 */     this.maxZ = maxZ;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean contains(int x, int y, int z) {
/* 28 */     return this.parent.contains(this.minX + x, this.minY + y, this.minZ + z);
/*    */   }
/*    */ 
/*    */   
/*    */   public void set(int x, int y, int z) {
/* 33 */     this.parent.set(this.minX + x, this.minY + y, this.minZ + z);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getMin(Direction.Axis axis) {
/* 38 */     return clamp(axis, this.parent.getMin(axis));
/*    */   }
/*    */ 
/*    */   
/*    */   public int getMax(Direction.Axis axis) {
/* 43 */     return clamp(axis, this.parent.getMax(axis));
/*    */   }
/*    */   
/*    */   private int clamp(Direction.Axis axis, int value) {
/* 47 */     int i = axis.choose(this.minX, this.minY, this.minZ);
/* 48 */     int j = axis.choose(this.maxX, this.maxY, this.maxZ);
/* 49 */     return MathHelper.clamp(value, i, j) - i;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\shape\CroppedVoxelSet.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */