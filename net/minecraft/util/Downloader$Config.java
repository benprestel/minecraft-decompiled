package net.minecraft.util;

import com.google.common.hash.HashFunction;
import java.net.Proxy;
import java.util.Map;

public final class Config extends Record {
  final HashFunction hashFunction;
  
  final int maxSize;
  
  final Map<String, String> headers;
  
  final Proxy proxy;
  
  final NetworkUtils.DownloadListener listener;
  
  public Config(HashFunction hashFunction, int i, Map<String, String> map, Proxy proxy, NetworkUtils.DownloadListener downloadListener) {
    this.hashFunction = hashFunction;
    this.maxSize = i;
    this.headers = map;
    this.proxy = proxy;
    this.listener = downloadListener;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/util/Downloader$Config;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/util/Downloader$Config;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/Downloader$Config;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/util/Downloader$Config;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/util/Downloader$Config;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/util/Downloader$Config;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public HashFunction hashFunction() {
    return this.hashFunction;
  }
  
  public int maxSize() {
    return this.maxSize;
  }
  
  public Map<String, String> headers() {
    return this.headers;
  }
  
  public Proxy proxy() {
    return this.proxy;
  }
  
  public NetworkUtils.DownloadListener listener() {
    return this.listener;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\Downloader$Config.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */