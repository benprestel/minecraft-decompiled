package net.minecraft.server.command;

import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;

final class Replaced extends Record {
  final BlockPos pos;
  
  final BlockState oldState;
  
  Replaced(BlockPos blockPos, BlockState blockState) {
    this.pos = blockPos;
    this.oldState = blockState;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/server/command/FillCommand$Replaced;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/server/command/FillCommand$Replaced;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/command/FillCommand$Replaced;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/server/command/FillCommand$Replaced;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/server/command/FillCommand$Replaced;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/server/command/FillCommand$Replaced;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public BlockPos pos() {
    return this.pos;
  }
  
  public BlockState oldState() {
    return this.oldState;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\FillCommand$Replaced.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */