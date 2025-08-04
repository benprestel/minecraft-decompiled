package net.minecraft.util;

import com.google.common.hash.HashCode;
import java.net.URL;
import org.jetbrains.annotations.Nullable;

public final class DownloadEntry extends Record {
  final URL url;
  
  @Nullable
  final HashCode hash;
  
  public DownloadEntry(URL uRL, @Nullable HashCode hashCode) {
    this.url = uRL;
    this.hash = hashCode;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/util/Downloader$DownloadEntry;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/util/Downloader$DownloadEntry;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/Downloader$DownloadEntry;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/util/Downloader$DownloadEntry;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/util/Downloader$DownloadEntry;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/util/Downloader$DownloadEntry;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public URL url() {
    return this.url;
  }
  
  @Nullable
  public HashCode hash() {
    return this.hash;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\Downloader$DownloadEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */