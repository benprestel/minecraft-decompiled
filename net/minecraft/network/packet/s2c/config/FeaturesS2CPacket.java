/*    */ package net.minecraft.network.packet.s2c.config;
/*    */ import java.util.Set;
/*    */ import java.util.function.IntFunction;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientConfigurationPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public final class FeaturesS2CPacket extends Record implements Packet<ClientConfigurationPacketListener> {
/*    */   private final Set<Identifier> features;
/*    */   
/*    */   private FeaturesS2CPacket(PacketByteBuf buf) {
/* 17 */     this((Set<Identifier>)buf.readCollection(java.util.HashSet::new, PacketByteBuf::readIdentifier));
/*    */   }
/*    */   public static final PacketCodec<PacketByteBuf, FeaturesS2CPacket> CODEC = Packet.createCodec(FeaturesS2CPacket::write, FeaturesS2CPacket::new);
/*    */   private void write(PacketByteBuf buf) {
/* 21 */     buf.writeCollection(this.features, PacketByteBuf::writeIdentifier);
/*    */   } public FeaturesS2CPacket(Set<Identifier> set) {
/*    */     this.features = set;
/*    */   }
/*    */   public PacketType<FeaturesS2CPacket> getPacketType() {
/* 26 */     return ConfigPackets.UPDATE_ENABLED_FEATURES;
/*    */   }
/*    */   
/*    */   public void apply(ClientConfigurationPacketListener clientConfigurationPacketListener) {
/* 30 */     clientConfigurationPacketListener.onFeatures(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/config/FeaturesS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/config/FeaturesS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/config/FeaturesS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/config/FeaturesS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/config/FeaturesS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/config/FeaturesS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Set<Identifier> features() {
/*    */     return this.features;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\config\FeaturesS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */