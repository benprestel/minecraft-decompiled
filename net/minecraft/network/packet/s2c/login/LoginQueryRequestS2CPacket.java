/*    */ package net.minecraft.network.packet.s2c.login;
/*    */ 
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientLoginPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.LoginPackets;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public final class LoginQueryRequestS2CPacket extends Record implements Packet<ClientLoginPacketListener> {
/*    */   private final int queryId;
/*    */   private final LoginQueryRequestPayload payload;
/*    */   public static final PacketCodec<PacketByteBuf, LoginQueryRequestS2CPacket> CODEC = Packet.createCodec(LoginQueryRequestS2CPacket::write, LoginQueryRequestS2CPacket::new);
/*    */   private static final int MAX_PAYLOAD_SIZE = 1048576;
/*    */   
/* 18 */   private LoginQueryRequestS2CPacket(PacketByteBuf buf) { this(buf.readVarInt(), readPayload(buf.readIdentifier(), buf)); }
/*    */ 
/*    */   
/*    */   private static LoginQueryRequestPayload readPayload(Identifier id, PacketByteBuf buf) {
/* 22 */     return readUnknownPayload(id, buf); } public LoginQueryRequestS2CPacket(int queryId, LoginQueryRequestPayload loginQueryRequestPayload) {
/*    */     this.queryId = queryId;
/*    */     this.payload = loginQueryRequestPayload;
/*    */   } private static UnknownLoginQueryRequestPayload readUnknownPayload(Identifier id, PacketByteBuf buf) {
/* 26 */     int i = buf.readableBytes();
/* 27 */     if (i < 0 || i > 1048576)
/*    */     {
/*    */ 
/*    */       
/* 31 */       throw new IllegalArgumentException("Payload may not be larger than 1048576 bytes"); } 
/*    */     buf.skipBytes(i);
/*    */     return new UnknownLoginQueryRequestPayload(id);
/*    */   }
/*    */   private void write(PacketByteBuf buf) {
/* 36 */     buf.writeVarInt(this.queryId);
/* 37 */     buf.writeIdentifier(this.payload.id());
/* 38 */     this.payload.write(buf);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<LoginQueryRequestS2CPacket> getPacketType() {
/* 43 */     return LoginPackets.CUSTOM_QUERY;
/*    */   }
/*    */   
/*    */   public void apply(ClientLoginPacketListener clientLoginPacketListener) {
/* 47 */     clientLoginPacketListener.onQueryRequest(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/login/LoginQueryRequestS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/login/LoginQueryRequestS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/login/LoginQueryRequestS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/login/LoginQueryRequestS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/login/LoginQueryRequestS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/login/LoginQueryRequestS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int queryId() {
/*    */     return this.queryId;
/*    */   }
/*    */   
/*    */   public LoginQueryRequestPayload payload() {
/*    */     return this.payload;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\login\LoginQueryRequestS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */