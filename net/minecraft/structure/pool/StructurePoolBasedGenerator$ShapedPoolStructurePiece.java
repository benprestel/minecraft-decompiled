package net.minecraft.structure.pool;

import net.minecraft.structure.PoolStructurePiece;
import net.minecraft.util.shape.VoxelShape;
import org.apache.commons.lang3.mutable.MutableObject;

final class ShapedPoolStructurePiece extends Record {
  final PoolStructurePiece piece;
  
  final MutableObject<VoxelShape> pieceShape;
  
  final int depth;
  
  ShapedPoolStructurePiece(PoolStructurePiece piece, MutableObject<VoxelShape> pieceShape, int currentSize) {
    this.piece = piece;
    this.pieceShape = pieceShape;
    this.depth = currentSize;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/structure/pool/StructurePoolBasedGenerator$ShapedPoolStructurePiece;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/structure/pool/StructurePoolBasedGenerator$ShapedPoolStructurePiece;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/structure/pool/StructurePoolBasedGenerator$ShapedPoolStructurePiece;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/structure/pool/StructurePoolBasedGenerator$ShapedPoolStructurePiece;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/structure/pool/StructurePoolBasedGenerator$ShapedPoolStructurePiece;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/structure/pool/StructurePoolBasedGenerator$ShapedPoolStructurePiece;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public PoolStructurePiece piece() {
    return this.piece;
  }
  
  public MutableObject<VoxelShape> pieceShape() {
    return this.pieceShape;
  }
  
  public int depth() {
    return this.depth;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\pool\StructurePoolBasedGenerator$ShapedPoolStructurePiece.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */