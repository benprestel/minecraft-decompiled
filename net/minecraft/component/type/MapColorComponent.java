package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import java.util.function.Function;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;

public final class MapColorComponent extends Record {
  private final int rgb;
  
  public static final Codec<MapColorComponent> CODEC = Codec.INT.xmap(MapColorComponent::new, MapColorComponent::rgb);
  
  public static final PacketCodec<ByteBuf, MapColorComponent> PACKET_CODEC = PacketCodecs.INTEGER.xmap(MapColorComponent::new, MapColorComponent::rgb);
  
  public static final MapColorComponent DEFAULT = new MapColorComponent(4603950);
  
  public MapColorComponent(int i) {
    this.rgb = i;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/MapColorComponent;)Ljava/lang/String;
    //   6: areturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #0	-> 0
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/component/type/MapColorComponent;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/MapColorComponent;)I
    //   6: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #0	-> 0
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/component/type/MapColorComponent;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/MapColorComponent;Ljava/lang/Object;)Z
    //   7: ireturn
    // Line number table:
    //   Java source line number -> byte code offset
    //   #0	-> 0
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/component/type/MapColorComponent;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public int rgb() {
    return this.rgb;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\MapColorComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */