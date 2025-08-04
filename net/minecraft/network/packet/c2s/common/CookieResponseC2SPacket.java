/*    */ package net.minecraft.network.packet.c2s.common;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.codec.PacketEncoder;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerCookieResponsePacketListener;
/*    */ import net.minecraft.network.packet.CookiePackets;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.s2c.common.StoreCookieS2CPacket;
/*    */ import net.minecraft.util.Identifier;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public final class CookieResponseC2SPacket extends Record implements Packet<ServerCookieResponsePacketListener> {
/*    */   private final Identifier key;
/*    */   
/*    */   private CookieResponseC2SPacket(PacketByteBuf buf) {
/* 19 */     this(buf.readIdentifier(), (byte[])buf.readNullable((PacketDecoder)StoreCookieS2CPacket.COOKIE_PACKET_CODEC));
/*    */   } @Nullable
/*    */   private final byte[] payload; public static final PacketCodec<PacketByteBuf, CookieResponseC2SPacket> CODEC = Packet.createCodec(CookieResponseC2SPacket::write, CookieResponseC2SPacket::new);
/*    */   private void write(PacketByteBuf buf) {
/* 23 */     buf.writeIdentifier(this.key);
/* 24 */     buf.writeNullable(this.payload, (PacketEncoder)StoreCookieS2CPacket.COOKIE_PACKET_CODEC);
/*    */   } public CookieResponseC2SPacket(Identifier identifier, @Nullable byte[] bs) {
/*    */     this.key = identifier;
/*    */     this.payload = bs;
/*    */   } public PacketType<CookieResponseC2SPacket> getPacketType() {
/* 29 */     return CookiePackets.COOKIE_RESPONSE;
/*    */   }
/*    */   
/*    */   public void apply(ServerCookieResponsePacketListener serverCookieResponsePacketListener) {
/* 33 */     serverCookieResponsePacketListener.onCookieResponse(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/c2s/common/CookieResponseC2SPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/common/CookieResponseC2SPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/c2s/common/CookieResponseC2SPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/common/CookieResponseC2SPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/c2s/common/CookieResponseC2SPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/c2s/common/CookieResponseC2SPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Identifier key() {
/*    */     return this.key;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public byte[] payload() {
/*    */     return this.payload;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\common\CookieResponseC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */