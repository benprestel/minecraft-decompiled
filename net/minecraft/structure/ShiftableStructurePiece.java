/*    */ package net.minecraft.structure;
/*    */ 
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.util.math.BlockBox;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.world.Heightmap;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ 
/*    */ public abstract class ShiftableStructurePiece
/*    */   extends StructurePiece {
/*    */   protected final int width;
/*    */   protected final int height;
/*    */   
/*    */   protected ShiftableStructurePiece(StructurePieceType type, int x, int y, int z, int width, int height, int depth, Direction orientation) {
/* 17 */     super(type, 0, StructurePiece.createBox(x, y, z, orientation, width, height, depth)); this.hPos = -1;
/* 18 */     this.width = width;
/* 19 */     this.height = height;
/* 20 */     this.depth = depth;
/* 21 */     setOrientation(orientation);
/*    */   }
/*    */   protected final int depth; protected int hPos;
/*    */   protected ShiftableStructurePiece(StructurePieceType structurePieceType, NbtCompound nbtCompound) {
/* 25 */     super(structurePieceType, nbtCompound); this.hPos = -1;
/* 26 */     this.width = nbtCompound.getInt("Width", 0);
/* 27 */     this.height = nbtCompound.getInt("Height", 0);
/* 28 */     this.depth = nbtCompound.getInt("Depth", 0);
/* 29 */     this.hPos = nbtCompound.getInt("HPos", 0);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void writeNbt(StructureContext context, NbtCompound nbt) {
/* 34 */     nbt.putInt("Width", this.width);
/* 35 */     nbt.putInt("Height", this.height);
/* 36 */     nbt.putInt("Depth", this.depth);
/* 37 */     nbt.putInt("HPos", this.hPos);
/*    */   }
/*    */   
/*    */   protected boolean adjustToAverageHeight(WorldAccess world, BlockBox boundingBox, int deltaY) {
/* 41 */     if (this.hPos >= 0) {
/* 42 */       return true;
/*    */     }
/* 44 */     int i = 0;
/* 45 */     int j = 0;
/* 46 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*    */     
/* 48 */     for (int k = this.boundingBox.getMinZ(); k <= this.boundingBox.getMaxZ(); k++) {
/* 49 */       for (int l = this.boundingBox.getMinX(); l <= this.boundingBox.getMaxX(); l++) {
/* 50 */         mutable.set(l, 64, k);
/* 51 */         if (boundingBox.contains((Vec3i)mutable)) {
/* 52 */           i += world.getTopPosition(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, (BlockPos)mutable).getY();
/* 53 */           j++;
/*    */         } 
/*    */       } 
/*    */     } 
/*    */     
/* 58 */     if (j == 0) {
/* 59 */       return false;
/*    */     }
/* 61 */     this.hPos = i / j;
/* 62 */     this.boundingBox.move(0, this.hPos - this.boundingBox.getMinY() + deltaY, 0);
/* 63 */     return true;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected boolean adjustToMinHeight(WorldAccess world, int yOffset) {
/* 69 */     if (this.hPos >= 0) {
/* 70 */       return true;
/*    */     }
/* 72 */     int i = world.getTopYInclusive() + 1;
/* 73 */     boolean bl = false;
/* 74 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*    */     
/* 76 */     for (int j = this.boundingBox.getMinZ(); j <= this.boundingBox.getMaxZ(); j++) {
/* 77 */       for (int k = this.boundingBox.getMinX(); k <= this.boundingBox.getMaxX(); k++) {
/* 78 */         mutable.set(k, 0, j);
/* 79 */         i = Math.min(i, world.getTopPosition(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, (BlockPos)mutable).getY());
/* 80 */         bl = true;
/*    */       } 
/*    */     } 
/*    */     
/* 84 */     if (!bl) {
/* 85 */       return false;
/*    */     }
/* 87 */     this.hPos = i;
/* 88 */     this.boundingBox.move(0, this.hPos - this.boundingBox.getMinY() + yOffset, 0);
/* 89 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\ShiftableStructurePiece.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */