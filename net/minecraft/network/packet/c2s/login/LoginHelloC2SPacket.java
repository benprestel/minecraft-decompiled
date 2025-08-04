/*    */ package net.minecraft.network.packet.c2s.login;
/*    */ import java.util.UUID;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerLoginPacketListener;
/*    */ import net.minecraft.network.packet.LoginPackets;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ 
/*    */ public final class LoginHelloC2SPacket extends Record implements Packet<ServerLoginPacketListener> {
/*    */   private final String name;
/*    */   
/*    */   private LoginHelloC2SPacket(PacketByteBuf buf) {
/* 15 */     this(buf.readString(16), buf.readUuid());
/*    */   }
/*    */   private final UUID profileId; public static final PacketCodec<PacketByteBuf, LoginHelloC2SPacket> CODEC = Packet.createCodec(LoginHelloC2SPacket::write, LoginHelloC2SPacket::new);
/*    */   private void write(PacketByteBuf buf) {
/* 19 */     buf.writeString(this.name, 16);
/* 20 */     buf.writeUuid(this.profileId);
/*    */   } public LoginHelloC2SPacket(String string, UUID uUID) {
/*    */     this.name = string;
/*    */     this.profileId = uUID;
/*    */   } public PacketType<LoginHelloC2SPacket> getPacketType() {
/* 25 */     return LoginPackets.HELLO_C2S;
/*    */   }
/*    */   
/*    */   public void apply(ServerLoginPacketListener serverLoginPacketListener) {
/* 29 */     serverLoginPacketListener.onHello(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/c2s/login/LoginHelloC2SPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/login/LoginHelloC2SPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/c2s/login/LoginHelloC2SPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/login/LoginHelloC2SPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/c2s/login/LoginHelloC2SPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/c2s/login/LoginHelloC2SPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public String name() {
/*    */     return this.name;
/*    */   }
/*    */   
/*    */   public UUID profileId() {
/*    */     return this.profileId;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\login\LoginHelloC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */