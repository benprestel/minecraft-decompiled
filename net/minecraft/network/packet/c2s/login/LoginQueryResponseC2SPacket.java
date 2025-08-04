/*    */ package net.minecraft.network.packet.c2s.login;
/*    */ 
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerLoginPacketListener;
/*    */ import net.minecraft.network.packet.LoginPackets;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public final class LoginQueryResponseC2SPacket extends Record implements Packet<ServerLoginPacketListener> {
/*    */   private final int queryId;
/*    */   @Nullable
/*    */   private final LoginQueryResponsePayload response;
/*    */   
/*    */   private static LoginQueryResponseC2SPacket read(PacketByteBuf buf) {
/* 18 */     int i = buf.readVarInt();
/* 19 */     return new LoginQueryResponseC2SPacket(i, readPayload(i, buf));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final PacketCodec<PacketByteBuf, LoginQueryResponseC2SPacket> CODEC = Packet.createCodec(LoginQueryResponseC2SPacket::write, LoginQueryResponseC2SPacket::read);
/*    */   
/*    */   private static final int MAX_PAYLOAD_SIZE = 1048576;
/*    */ 
/*    */   
/*    */   private static LoginQueryResponsePayload readPayload(int queryId, PacketByteBuf buf) {
/* 30 */     return getVanillaPayload(buf);
/*    */   }
/*    */   
/*    */   private static LoginQueryResponsePayload getVanillaPayload(PacketByteBuf buf) {
/* 34 */     int i = buf.readableBytes();
/* 35 */     if (i < 0 || i > 1048576)
/*    */     {
/*    */ 
/*    */       
/* 39 */       throw new IllegalArgumentException("Payload may not be larger than 1048576 bytes"); } 
/*    */     buf.skipBytes(i);
/*    */     return UnknownLoginQueryResponsePayload.INSTANCE;
/*    */   }
/*    */   private void write(PacketByteBuf buf) {
/* 44 */     buf.writeVarInt(this.queryId);
/* 45 */     buf.writeNullable(this.response, (buf, response) -> response.write(buf));
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<LoginQueryResponseC2SPacket> getPacketType() {
/* 50 */     return LoginPackets.CUSTOM_QUERY_ANSWER;
/*    */   }
/*    */   
/*    */   public void apply(ServerLoginPacketListener serverLoginPacketListener) {
/* 54 */     serverLoginPacketListener.onQueryResponse(this);
/*    */   }
/*    */   
/*    */   public LoginQueryResponseC2SPacket(int i, @Nullable LoginQueryResponsePayload loginQueryResponsePayload) {
/*    */     this.queryId = i;
/*    */     this.response = loginQueryResponsePayload;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/c2s/login/LoginQueryResponseC2SPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/login/LoginQueryResponseC2SPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/c2s/login/LoginQueryResponseC2SPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/login/LoginQueryResponseC2SPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/c2s/login/LoginQueryResponseC2SPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/c2s/login/LoginQueryResponseC2SPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int queryId() {
/*    */     return this.queryId;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public LoginQueryResponsePayload response() {
/*    */     return this.response;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\login\LoginQueryResponseC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */