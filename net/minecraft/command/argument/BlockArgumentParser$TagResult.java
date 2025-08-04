package net.minecraft.command.argument;

import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.entry.RegistryEntryList;
import org.jetbrains.annotations.Nullable;

public final class TagResult extends Record {
  private final RegistryEntryList<Block> tag;
  
  private final Map<String, String> vagueProperties;
  
  @Nullable
  private final NbtCompound nbt;
  
  public TagResult(RegistryEntryList<Block> registryEntryList, Map<String, String> map, @Nullable NbtCompound nbtCompound) {
    this.tag = registryEntryList;
    this.vagueProperties = map;
    this.nbt = nbtCompound;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/command/argument/BlockArgumentParser$TagResult;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/command/argument/BlockArgumentParser$TagResult;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/command/argument/BlockArgumentParser$TagResult;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/command/argument/BlockArgumentParser$TagResult;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/command/argument/BlockArgumentParser$TagResult;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/command/argument/BlockArgumentParser$TagResult;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public RegistryEntryList<Block> tag() {
    return this.tag;
  }
  
  public Map<String, String> vagueProperties() {
    return this.vagueProperties;
  }
  
  @Nullable
  public NbtCompound nbt() {
    return this.nbt;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\BlockArgumentParser$TagResult.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */