package net.minecraft.server;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.function.Function;

public final class Favicon extends Record {
  private final byte[] iconBytes;
  
  private static final String DATA_URI_PREFIX = "data:image/png;base64,";
  
  public static final Codec<Favicon> CODEC;
  
  public Favicon(byte[] bs) {
    this.iconBytes = bs;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/server/ServerMetadata$Favicon;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/server/ServerMetadata$Favicon;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/ServerMetadata$Favicon;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/server/ServerMetadata$Favicon;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/server/ServerMetadata$Favicon;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/server/ServerMetadata$Favicon;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public byte[] iconBytes() {
    return this.iconBytes;
  }
  
  static {
    CODEC = Codec.STRING.comapFlatMap(uri -> {
          if (!uri.startsWith("data:image/png;base64,"))
            return (Function)DataResult.error(()); 
          try {
            String string = uri.substring("data:image/png;base64,".length()).replaceAll("\n", "");
            byte[] bs = Base64.getDecoder().decode(string.getBytes(StandardCharsets.UTF_8));
            return (Function)DataResult.success(new Favicon(bs));
          } catch (IllegalArgumentException illegalArgumentException) {
            return (Function)DataResult.error(());
          } 
        }iconBytes -> "data:image/png;base64," + new String(Base64.getEncoder().encode(iconBytes.iconBytes), StandardCharsets.UTF_8));
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\ServerMetadata$Favicon.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */