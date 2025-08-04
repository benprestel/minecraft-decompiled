/*    */ package net.minecraft.network.packet.s2c.config;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.List;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.network.listener.ClientConfigurationPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.ConfigPackets;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.registry.Registry;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.SerializableRegistries;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public final class DynamicRegistriesS2CPacket extends Record implements Packet<ClientConfigurationPacketListener> {
/*    */   private final RegistryKey<? extends Registry<?>> registry;
/*    */   private final List<SerializableRegistries.SerializedRegistryEntry> entries;
/*    */   private static final PacketCodec<ByteBuf, RegistryKey<? extends Registry<?>>> REGISTRY_KEY_CODEC = Identifier.PACKET_CODEC.xmap(RegistryKey::ofRegistry, RegistryKey::getValue);
/*    */   public static final PacketCodec<PacketByteBuf, DynamicRegistriesS2CPacket> CODEC = PacketCodec.tuple(REGISTRY_KEY_CODEC, DynamicRegistriesS2CPacket::registry, SerializableRegistries.SerializedRegistryEntry.PACKET_CODEC.collect(PacketCodecs.toList()), DynamicRegistriesS2CPacket::entries, DynamicRegistriesS2CPacket::new);
/*    */   
/*    */   public DynamicRegistriesS2CPacket(RegistryKey<? extends Registry<?>> registryKey, List<SerializableRegistries.SerializedRegistryEntry> list) {
/*    */     this.registry = registryKey;
/*    */     this.entries = list;
/*    */   }
/*    */   
/*    */   public PacketType<DynamicRegistriesS2CPacket> getPacketType() {
/* 31 */     return ConfigPackets.REGISTRY_DATA;
/*    */   }
/*    */   
/*    */   public void apply(ClientConfigurationPacketListener clientConfigurationPacketListener) {
/* 35 */     clientConfigurationPacketListener.onDynamicRegistries(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/config/DynamicRegistriesS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/config/DynamicRegistriesS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/config/DynamicRegistriesS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/config/DynamicRegistriesS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/config/DynamicRegistriesS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/config/DynamicRegistriesS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public RegistryKey<? extends Registry<?>> registry() {
/*    */     return this.registry;
/*    */   }
/*    */   
/*    */   public List<SerializableRegistries.SerializedRegistryEntry> entries() {
/*    */     return this.entries;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\config\DynamicRegistriesS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */