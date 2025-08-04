package net.minecraft.registry;

import io.netty.buffer.ByteBuf;
import java.util.Optional;
import java.util.function.BiFunction;
import net.minecraft.nbt.NbtElement;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.Identifier;

public final class SerializedRegistryEntry extends Record {
  private final Identifier id;
  
  private final Optional<NbtElement> data;
  
  public static final PacketCodec<ByteBuf, SerializedRegistryEntry> PACKET_CODEC = PacketCodec.tuple(Identifier.PACKET_CODEC, SerializedRegistryEntry::id, PacketCodecs.NBT_ELEMENT.collect(PacketCodecs::optional), SerializedRegistryEntry::data, SerializedRegistryEntry::new);
  
  public SerializedRegistryEntry(Identifier identifier, Optional<NbtElement> optional) {
    this.id = identifier;
    this.data = optional;
  }
  
  public final String toString() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> toString : (Lnet/minecraft/registry/SerializableRegistries$SerializedRegistryEntry;)Ljava/lang/String;
    //   6: areturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/registry/SerializableRegistries$SerializedRegistryEntry;
  }
  
  public final int hashCode() {
    // Byte code:
    //   0: aload_0
    //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/SerializableRegistries$SerializedRegistryEntry;)I
    //   6: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	7	0	this	Lnet/minecraft/registry/SerializableRegistries$SerializedRegistryEntry;
  }
  
  public final boolean equals(Object object) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: <illegal opcode> equals : (Lnet/minecraft/registry/SerializableRegistries$SerializedRegistryEntry;Ljava/lang/Object;)Z
    //   7: ireturn
    // Local variable table:
    //   start	length	slot	name	descriptor
    //   0	8	0	this	Lnet/minecraft/registry/SerializableRegistries$SerializedRegistryEntry;
    //   0	8	1	object	Ljava/lang/Object;
  }
  
  public Identifier id() {
    return this.id;
  }
  
  public Optional<NbtElement> data() {
    return this.data;
  }
}


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\SerializableRegistries$SerializedRegistryEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */