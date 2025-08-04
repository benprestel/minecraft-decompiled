/*    */ package net.minecraft.util;
/*    */ 
/*    */ public class CuboidBlockIterator {
/*    */   public static final int field_33084 = 0;
/*    */   public static final int field_33085 = 1;
/*    */   public static final int field_33086 = 2;
/*    */   public static final int field_33087 = 3;
/*    */   private final int startX;
/*    */   private final int startY;
/*    */   private final int startZ;
/*    */   private final int sizeX;
/*    */   private final int sizeY;
/*    */   private final int sizeZ;
/*    */   private final int totalSize;
/*    */   private int blocksIterated;
/*    */   private int x;
/*    */   private int y;
/*    */   private int z;
/*    */   
/*    */   public CuboidBlockIterator(int startX, int startY, int startZ, int endX, int endY, int endZ) {
/* 21 */     this.startX = startX;
/* 22 */     this.startY = startY;
/* 23 */     this.startZ = startZ;
/* 24 */     this.sizeX = endX - startX + 1;
/* 25 */     this.sizeY = endY - startY + 1;
/* 26 */     this.sizeZ = endZ - startZ + 1;
/* 27 */     this.totalSize = this.sizeX * this.sizeY * this.sizeZ;
/*    */   }
/*    */   
/*    */   public boolean step() {
/* 31 */     if (this.blocksIterated == this.totalSize) {
/* 32 */       return false;
/*    */     }
/* 34 */     this.x = this.blocksIterated % this.sizeX;
/* 35 */     int i = this.blocksIterated / this.sizeX;
/* 36 */     this.y = i % this.sizeY;
/* 37 */     this.z = i / this.sizeY;
/* 38 */     this.blocksIterated++;
/* 39 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getX() {
/* 44 */     return this.startX + this.x;
/*    */   }
/*    */   
/*    */   public int getY() {
/* 48 */     return this.startY + this.y;
/*    */   }
/*    */   
/*    */   public int getZ() {
/* 52 */     return this.startZ + this.z;
/*    */   }
/*    */   
/*    */   public int getEdgeCoordinatesCount() {
/* 56 */     int i = 0;
/* 57 */     if (this.x == 0 || this.x == this.sizeX - 1) {
/* 58 */       i++;
/*    */     }
/*    */     
/* 61 */     if (this.y == 0 || this.y == this.sizeY - 1) {
/* 62 */       i++;
/*    */     }
/*    */     
/* 65 */     if (this.z == 0 || this.z == this.sizeZ - 1) {
/* 66 */       i++;
/*    */     }
/*    */     
/* 69 */     return i;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\CuboidBlockIterator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */