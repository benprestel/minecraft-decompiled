package net.minecraft.world.level.storage;

import net.minecraft.world.SaveProperties;
import net.minecraft.world.dimension.DimensionOptionsRegistryHolder;

public final class ParsedSaveProperties extends Record {
  private final SaveProperties properties;
  
  private final DimensionOptionsRegistryHolder.DimensionsConfig dimensions;
  
  public ParsedSaveProperties(SaveProperties saveProperties, DimensionOptionsRegistryHolder.DimensionsConfig dimensionsConfig) {
    this.properties = saveProperties;
    this.dimensions = dimensionsConfig;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/world/level/storage/ParsedSaveProperties;)Ljava/lang/String;
    //   6: areturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #0	-> 0
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/world/level/storage/ParsedSaveProperties;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/level/storage/ParsedSaveProperties;)I
    //   6: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #0	-> 0
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/world/level/storage/ParsedSaveProperties;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/world/level/storage/ParsedSaveProperties;Ljava/lang/Object;)Z
    //   7: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #0	-> 0
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/world/level/storage/ParsedSaveProperties;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public SaveProperties properties() {
    return this.properties;
  }
  
  public DimensionOptionsRegistryHolder.DimensionsConfig dimensions() {
    return this.dimensions;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\level\storage\ParsedSaveProperties.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */