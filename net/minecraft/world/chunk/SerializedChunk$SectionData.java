package net.minecraft.world.chunk;

import org.jetbrains.annotations.Nullable;

public final class SectionData extends Record {
  final int y;
  
  @Nullable
  final ChunkSection chunkSection;
  
  @Nullable
  final ChunkNibbleArray blockLight;
  
  @Nullable
  final ChunkNibbleArray skyLight;
  
  public SectionData(int i, @Nullable ChunkSection chunkSection, @Nullable ChunkNibbleArray chunkNibbleArray, @Nullable ChunkNibbleArray chunkNibbleArray2) {
    this.y = i;
    this.chunkSection = chunkSection;
    this.blockLight = chunkNibbleArray;
    this.skyLight = chunkNibbleArray2;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/world/chunk/SerializedChunk$SectionData;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/world/chunk/SerializedChunk$SectionData;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/chunk/SerializedChunk$SectionData;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/world/chunk/SerializedChunk$SectionData;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/world/chunk/SerializedChunk$SectionData;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/world/chunk/SerializedChunk$SectionData;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public int y() {
    return this.y;
  }
  
  @Nullable
  public ChunkSection chunkSection() {
    return this.chunkSection;
  }
  
  @Nullable
  public ChunkNibbleArray blockLight() {
    return this.blockLight;
  }
  
  @Nullable
  public ChunkNibbleArray skyLight() {
    return this.skyLight;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\SerializedChunk$SectionData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */