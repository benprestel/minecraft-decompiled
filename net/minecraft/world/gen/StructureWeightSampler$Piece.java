package net.minecraft.world.gen;

import com.google.common.annotations.VisibleForTesting;
import net.minecraft.util.math.BlockBox;

@VisibleForTesting
public final class Piece extends Record {
  private final BlockBox box;
  
  private final StructureTerrainAdaptation terrainAdjustment;
  
  private final int groundLevelDelta;
  
  public Piece(BlockBox blockBox, StructureTerrainAdaptation structureTerrainAdaptation, int i) {
    this.box = blockBox;
    this.terrainAdjustment = structureTerrainAdaptation;
    this.groundLevelDelta = i;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/StructureWeightSampler$Piece;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/world/gen/StructureWeightSampler$Piece;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/StructureWeightSampler$Piece;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/world/gen/StructureWeightSampler$Piece;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/StructureWeightSampler$Piece;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/world/gen/StructureWeightSampler$Piece;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public BlockBox box() {
    return this.box;
  }
  
  public StructureTerrainAdaptation terrainAdjustment() {
    return this.terrainAdjustment;
  }
  
  public int groundLevelDelta() {
    return this.groundLevelDelta;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\StructureWeightSampler$Piece.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */