package net.minecraft.world.chunk;

import java.util.List;
import java.util.Optional;
import java.util.stream.LongStream;

public final class Serialized<T> extends Record {
  private final List<T> paletteEntries;
  
  private final Optional<LongStream> storage;
  
  public Serialized(List<T> list, Optional<LongStream> optional) {
    this.paletteEntries = list;
    this.storage = optional;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/world/chunk/ReadableContainer$Serialized;)Ljava/lang/String;
    //   6: areturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #0	-> 0
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/world/chunk/ReadableContainer$Serialized;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	7	0	this	Lnet/minecraft/world/chunk/ReadableContainer$Serialized<TT;>;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/chunk/ReadableContainer$Serialized;)I
    //   6: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #0	-> 0
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/world/chunk/ReadableContainer$Serialized;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	7	0	this	Lnet/minecraft/world/chunk/ReadableContainer$Serialized<TT;>;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/world/chunk/ReadableContainer$Serialized;Ljava/lang/Object;)Z
    //   7: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #0	-> 0
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/world/chunk/ReadableContainer$Serialized;
    //   0	8	1	object	Ljava/lang/Object;
    // Local variable type table:
    //   start	length	slot	name	signature
    //   0	8	0	this	Lnet/minecraft/world/chunk/ReadableContainer$Serialized<TT;>;
  }
  
  public List<T> paletteEntries() {
    return this.paletteEntries;
  }
  
  public Optional<LongStream> storage() {
    return this.storage;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\ReadableContainer$Serialized.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */