package net.minecraft.block;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public final class GrowPos extends Record {
  private final BlockPos pos;
  
  private final Direction face;
  
  public GrowPos(BlockPos blockPos, Direction direction) {
    this.pos = blockPos;
    this.face = direction;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/block/MultifaceGrower$GrowPos;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/block/MultifaceGrower$GrowPos;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/block/MultifaceGrower$GrowPos;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/block/MultifaceGrower$GrowPos;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/block/MultifaceGrower$GrowPos;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/block/MultifaceGrower$GrowPos;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public BlockPos pos() {
    return this.pos;
  }
  
  public Direction face() {
    return this.face;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\MultifaceGrower$GrowPos.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */