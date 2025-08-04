/*    */ package net.minecraft.network.packet.s2c.common;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientCookieRequestPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public final class CookieRequestS2CPacket extends Record implements Packet<ClientCookieRequestPacketListener> {
/*    */   private final Identifier key;
/*    */   
/*    */   private CookieRequestS2CPacket(PacketByteBuf buf) {
/* 15 */     this(buf.readIdentifier());
/*    */   }
/*    */   public static final PacketCodec<PacketByteBuf, CookieRequestS2CPacket> CODEC = Packet.createCodec(CookieRequestS2CPacket::write, CookieRequestS2CPacket::new);
/*    */   private void write(PacketByteBuf buf) {
/* 19 */     buf.writeIdentifier(this.key);
/*    */   } public CookieRequestS2CPacket(Identifier identifier) {
/*    */     this.key = identifier;
/*    */   }
/*    */   public PacketType<CookieRequestS2CPacket> getPacketType() {
/* 24 */     return CookiePackets.COOKIE_REQUEST;
/*    */   }
/*    */   
/*    */   public void apply(ClientCookieRequestPacketListener clientCookieRequestPacketListener) {
/* 28 */     clientCookieRequestPacketListener.onCookieRequest(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/common/CookieRequestS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/common/CookieRequestS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/common/CookieRequestS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/common/CookieRequestS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/common/CookieRequestS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/common/CookieRequestS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Identifier key() {
/*    */     return this.key;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\common\CookieRequestS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */