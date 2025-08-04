/*    */ package net.minecraft.network.packet.c2s.login;
/*    */ 
/*    */ import java.security.PrivateKey;
/*    */ import java.security.PublicKey;
/*    */ import java.util.Arrays;
/*    */ import javax.crypto.SecretKey;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.encryption.NetworkEncryptionException;
/*    */ import net.minecraft.network.encryption.NetworkEncryptionUtils;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerLoginPacketListener;
/*    */ import net.minecraft.network.packet.LoginPackets;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LoginKeyC2SPacket
/*    */   implements Packet<ServerLoginPacketListener>
/*    */ {
/*    */   public static final PacketCodec<PacketByteBuf, LoginKeyC2SPacket> CODEC = Packet.createCodec(LoginKeyC2SPacket::write, LoginKeyC2SPacket::new);
/*    */   private final byte[] encryptedSecretKey;
/*    */   private final byte[] nonce;
/*    */   
/*    */   public LoginKeyC2SPacket(SecretKey secretKey, PublicKey publicKey, byte[] nonce) throws NetworkEncryptionException {
/* 31 */     this.encryptedSecretKey = NetworkEncryptionUtils.encrypt(publicKey, secretKey.getEncoded());
/* 32 */     this.nonce = NetworkEncryptionUtils.encrypt(publicKey, nonce);
/*    */   }
/*    */   
/*    */   private LoginKeyC2SPacket(PacketByteBuf buf) {
/* 36 */     this.encryptedSecretKey = buf.readByteArray();
/* 37 */     this.nonce = buf.readByteArray();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 41 */     buf.writeByteArray(this.encryptedSecretKey);
/* 42 */     buf.writeByteArray(this.nonce);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<LoginKeyC2SPacket> getPacketType() {
/* 47 */     return LoginPackets.KEY;
/*    */   }
/*    */   
/*    */   public void apply(ServerLoginPacketListener serverLoginPacketListener) {
/* 51 */     serverLoginPacketListener.onKey(this);
/*    */   }
/*    */   
/*    */   public SecretKey decryptSecretKey(PrivateKey privateKey) throws NetworkEncryptionException {
/* 55 */     return NetworkEncryptionUtils.decryptSecretKey(privateKey, this.encryptedSecretKey);
/*    */   }
/*    */   
/*    */   public boolean verifySignedNonce(byte[] nonce, PrivateKey privateKey) {
/*    */     try {
/* 60 */       return Arrays.equals(nonce, NetworkEncryptionUtils.decrypt(privateKey, this.nonce));
/* 61 */     } catch (NetworkEncryptionException networkEncryptionException) {
/* 62 */       return false;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\login\LoginKeyC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */