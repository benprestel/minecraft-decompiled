package net.minecraft.server.command;

import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;

final class DimensionalPos extends Record {
  private final ServerWorld dimension;
  
  private final BlockPos position;
  
  DimensionalPos(ServerWorld serverWorld, BlockPos blockPos) {
    this.dimension = serverWorld;
    this.position = blockPos;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/server/command/CloneCommand$DimensionalPos;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/server/command/CloneCommand$DimensionalPos;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/command/CloneCommand$DimensionalPos;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/server/command/CloneCommand$DimensionalPos;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/server/command/CloneCommand$DimensionalPos;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/server/command/CloneCommand$DimensionalPos;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public ServerWorld dimension() {
    return this.dimension;
  }
  
  public BlockPos position() {
    return this.position;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\CloneCommand$DimensionalPos.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */