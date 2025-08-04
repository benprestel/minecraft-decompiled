package net.minecraft.server;

import com.mojang.datafixers.util.Either;
import io.netty.buffer.ByteBuf;
import java.util.function.BiFunction;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.text.Text;

public final class StringifiedEntry extends Record {
  private final Either<ServerLinks.Known, Text> type;
  
  private final String link;
  
  public static final PacketCodec<ByteBuf, StringifiedEntry> CODEC = PacketCodec.tuple(ServerLinks.TYPE_CODEC, StringifiedEntry::type, PacketCodecs.STRING, StringifiedEntry::link, StringifiedEntry::new);
  
  public StringifiedEntry(Either<ServerLinks.Known, Text> either, String string) {
    this.type = either;
    this.link = string;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/server/ServerLinks$StringifiedEntry;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/server/ServerLinks$StringifiedEntry;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/ServerLinks$StringifiedEntry;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/server/ServerLinks$StringifiedEntry;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/server/ServerLinks$StringifiedEntry;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/server/ServerLinks$StringifiedEntry;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public Either<ServerLinks.Known, Text> type() {
    return this.type;
  }
  
  public String link() {
    return this.link;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\ServerLinks$StringifiedEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */