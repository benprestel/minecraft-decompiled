package net.minecraft.util;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;

public enum Unit {
  INSTANCE;
  
  public static final Codec<Unit> CODEC;
  
  public static final PacketCodec<ByteBuf, Unit> PACKET_CODEC;
  
  static {
    CODEC = Codec.unit(INSTANCE);
    PACKET_CODEC = PacketCodec.unit(INSTANCE);
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\Unit.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */