/*    */ package net.minecraft.network.packet.s2c.login;
/*    */ 
/*    */ import java.security.PublicKey;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.encryption.NetworkEncryptionException;
/*    */ import net.minecraft.network.encryption.NetworkEncryptionUtils;
/*    */ import net.minecraft.network.listener.ClientLoginPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.LoginPackets;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ 
/*    */ public class LoginHelloS2CPacket
/*    */   implements Packet<ClientLoginPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, LoginHelloS2CPacket> CODEC = Packet.createCodec(LoginHelloS2CPacket::write, LoginHelloS2CPacket::new);
/*    */   private final String serverId;
/*    */   
/*    */   public LoginHelloS2CPacket(String serverId, byte[] publicKey, byte[] nonce, boolean needsAuthentication) {
/* 21 */     this.serverId = serverId;
/* 22 */     this.publicKey = publicKey;
/* 23 */     this.nonce = nonce;
/* 24 */     this.needsAuthentication = needsAuthentication;
/*    */   }
/*    */   private final byte[] publicKey; private final byte[] nonce; private final boolean needsAuthentication;
/*    */   private LoginHelloS2CPacket(PacketByteBuf buf) {
/* 28 */     this.serverId = buf.readString(20);
/* 29 */     this.publicKey = buf.readByteArray();
/* 30 */     this.nonce = buf.readByteArray();
/* 31 */     this.needsAuthentication = buf.readBoolean();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 35 */     buf.writeString(this.serverId);
/* 36 */     buf.writeByteArray(this.publicKey);
/* 37 */     buf.writeByteArray(this.nonce);
/* 38 */     buf.writeBoolean(this.needsAuthentication);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<LoginHelloS2CPacket> getPacketType() {
/* 43 */     return LoginPackets.HELLO_S2C;
/*    */   }
/*    */   
/*    */   public void apply(ClientLoginPacketListener clientLoginPacketListener) {
/* 47 */     clientLoginPacketListener.onHello(this);
/*    */   }
/*    */   
/*    */   public String getServerId() {
/* 51 */     return this.serverId;
/*    */   }
/*    */   
/*    */   public PublicKey getPublicKey() throws NetworkEncryptionException {
/* 55 */     return NetworkEncryptionUtils.decodeEncodedRsaPublicKey(this.publicKey);
/*    */   }
/*    */   
/*    */   public byte[] getNonce() {
/* 59 */     return this.nonce;
/*    */   }
/*    */   
/*    */   public boolean needsAuthentication() {
/* 63 */     return this.needsAuthentication;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\login\LoginHelloS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */