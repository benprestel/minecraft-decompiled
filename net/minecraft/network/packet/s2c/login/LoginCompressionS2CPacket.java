/*    */ package net.minecraft.network.packet.s2c.login;
/*    */ 
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientLoginPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.LoginPackets;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ 
/*    */ public class LoginCompressionS2CPacket implements Packet<ClientLoginPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, LoginCompressionS2CPacket> CODEC = Packet.createCodec(LoginCompressionS2CPacket::write, LoginCompressionS2CPacket::new);
/*    */   private final int compressionThreshold;
/*    */   
/*    */   public LoginCompressionS2CPacket(int compressionThreshold) {
/* 17 */     this.compressionThreshold = compressionThreshold;
/*    */   }
/*    */   
/*    */   private LoginCompressionS2CPacket(PacketByteBuf buf) {
/* 21 */     this.compressionThreshold = buf.readVarInt();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 25 */     buf.writeVarInt(this.compressionThreshold);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<LoginCompressionS2CPacket> getPacketType() {
/* 30 */     return LoginPackets.LOGIN_COMPRESSION;
/*    */   }
/*    */   
/*    */   public void apply(ClientLoginPacketListener clientLoginPacketListener) {
/* 34 */     clientLoginPacketListener.onCompression(this);
/*    */   }
/*    */   
/*    */   public int getCompressionThreshold() {
/* 38 */     return this.compressionThreshold;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\login\LoginCompressionS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */