/*    */ package net.minecraft.network.packet.s2c.common;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientCommonPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.CommonPackets;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public final class StoreCookieS2CPacket extends Record implements Packet<ClientCommonPacketListener> {
/*    */   private final Identifier key;
/*    */   private final byte[] payload;
/*    */   
/*    */   private StoreCookieS2CPacket(PacketByteBuf buf) {
/* 19 */     this(buf.readIdentifier(), (byte[])COOKIE_PACKET_CODEC.decode(buf));
/*    */   }
/*    */   public static final PacketCodec<PacketByteBuf, StoreCookieS2CPacket> CODEC = Packet.createCodec(StoreCookieS2CPacket::write, StoreCookieS2CPacket::new); private static final int MAX_COOKIE_LENGTH = 5120; public static final PacketCodec<ByteBuf, byte[]> COOKIE_PACKET_CODEC = PacketCodecs.byteArray(5120);
/*    */   private void write(PacketByteBuf buf) {
/* 23 */     buf.writeIdentifier(this.key);
/* 24 */     COOKIE_PACKET_CODEC.encode(buf, this.payload);
/*    */   } public StoreCookieS2CPacket(Identifier identifier, byte[] bs) {
/*    */     this.key = identifier;
/*    */     this.payload = bs;
/*    */   } public PacketType<StoreCookieS2CPacket> getPacketType() {
/* 29 */     return CommonPackets.STORE_COOKIE;
/*    */   }
/*    */   
/*    */   public void apply(ClientCommonPacketListener clientCommonPacketListener) {
/* 33 */     clientCommonPacketListener.onStoreCookie(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/common/StoreCookieS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/common/StoreCookieS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/common/StoreCookieS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/common/StoreCookieS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/common/StoreCookieS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/common/StoreCookieS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Identifier key() {
/*    */     return this.key;
/*    */   }
/*    */   
/*    */   public byte[] payload() {
/*    */     return this.payload;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\common\StoreCookieS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */