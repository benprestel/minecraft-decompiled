package net.minecraft.command.argument;

import java.util.Map;
import net.minecraft.block.BlockState;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.state.property.Property;
import org.jetbrains.annotations.Nullable;

public final class BlockResult extends Record {
  private final BlockState blockState;
  
  private final Map<Property<?>, Comparable<?>> properties;
  
  @Nullable
  private final NbtCompound nbt;
  
  public BlockResult(BlockState blockState, Map<Property<?>, Comparable<?>> map, @Nullable NbtCompound nbtCompound) {
    this.blockState = blockState;
    this.properties = map;
    this.nbt = nbtCompound;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/command/argument/BlockArgumentParser$BlockResult;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/command/argument/BlockArgumentParser$BlockResult;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/command/argument/BlockArgumentParser$BlockResult;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/command/argument/BlockArgumentParser$BlockResult;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/command/argument/BlockArgumentParser$BlockResult;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/command/argument/BlockArgumentParser$BlockResult;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public BlockState blockState() {
    return this.blockState;
  }
  
  public Map<Property<?>, Comparable<?>> properties() {
    return this.properties;
  }
  
  @Nullable
  public NbtCompound nbt() {
    return this.nbt;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\BlockArgumentParser$BlockResult.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */