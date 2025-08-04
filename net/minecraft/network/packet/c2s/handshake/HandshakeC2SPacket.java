/*    */ package net.minecraft.network.packet.c2s.handshake;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerHandshakePacketListener;
/*    */ import net.minecraft.network.packet.HandshakePackets;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ 
/*    */ public final class HandshakeC2SPacket extends Record implements Packet<ServerHandshakePacketListener> {
/*    */   private final int protocolVersion;
/*    */   
/*    */   @Deprecated
/*    */   public HandshakeC2SPacket(int i, String string, int j, ConnectionIntent connectionIntent) {
/* 16 */     this.protocolVersion = i; this.address = string; this.port = j; this.intendedState = connectionIntent;
/*    */   }
/*    */   private final String address; private final int port; private final ConnectionIntent intendedState;
/*    */   public static final PacketCodec<PacketByteBuf, HandshakeC2SPacket> CODEC = Packet.createCodec(HandshakeC2SPacket::write, HandshakeC2SPacket::new);
/*    */   private static final int MAX_ADDRESS_LENGTH = 255;
/*    */   
/*    */   private HandshakeC2SPacket(PacketByteBuf buf) {
/* 23 */     this(buf.readVarInt(), buf.readString(255), buf.readUnsignedShort(), ConnectionIntent.byId(buf.readVarInt()));
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 27 */     buf.writeVarInt(this.protocolVersion);
/* 28 */     buf.writeString(this.address);
/* 29 */     buf.writeShort(this.port);
/* 30 */     buf.writeVarInt(this.intendedState.getId());
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<HandshakeC2SPacket> getPacketType() {
/* 35 */     return HandshakePackets.INTENTION;
/*    */   }
/*    */   
/*    */   public void apply(ServerHandshakePacketListener serverHandshakePacketListener) {
/* 39 */     serverHandshakePacketListener.onHandshake(this);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean transitionsNetworkState() {
/* 44 */     return true;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/c2s/handshake/HandshakeC2SPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/handshake/HandshakeC2SPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/c2s/handshake/HandshakeC2SPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/handshake/HandshakeC2SPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/c2s/handshake/HandshakeC2SPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/c2s/handshake/HandshakeC2SPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int protocolVersion() {
/*    */     return this.protocolVersion;
/*    */   }
/*    */   
/*    */   public String address() {
/*    */     return this.address;
/*    */   }
/*    */   
/*    */   public int port() {
/*    */     return this.port;
/*    */   }
/*    */   
/*    */   public ConnectionIntent intendedState() {
/*    */     return this.intendedState;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\handshake\HandshakeC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */