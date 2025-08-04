package net.minecraft.util.path;

import java.nio.file.Path;
import java.nio.file.attribute.FileTime;
import java.util.Comparator;

final class CacheFile extends Record {
  final Path path;
  
  private final FileTime modifiedTime;
  
  public static final Comparator<CacheFile> COMPARATOR = Comparator.<CacheFile, Comparable>comparing(CacheFile::modifiedTime).reversed();
  
  CacheFile(Path path, FileTime fileTime) {
    this.path = path;
    this.modifiedTime = fileTime;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/util/path/CacheFiles$CacheFile;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/util/path/CacheFiles$CacheFile;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/path/CacheFiles$CacheFile;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/util/path/CacheFiles$CacheFile;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/util/path/CacheFiles$CacheFile;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/util/path/CacheFiles$CacheFile;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public Path path() {
    return this.path;
  }
  
  public FileTime modifiedTime() {
    return this.modifiedTime;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\path\CacheFiles$CacheFile.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */