/*    */ package net.minecraft.network.packet.c2s.query;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerQueryPacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.StatusPackets;
/*    */ 
/*    */ 
/*    */ public class QueryRequestC2SPacket
/*    */   implements Packet<ServerQueryPacketListener>
/*    */ {
/*    */   public static final QueryRequestC2SPacket INSTANCE = new QueryRequestC2SPacket();
/*    */   public static final PacketCodec<ByteBuf, QueryRequestC2SPacket> CODEC = PacketCodec.unit(INSTANCE);
/*    */   
/*    */   public PacketType<QueryRequestC2SPacket> getPacketType() {
/* 19 */     return StatusPackets.STATUS_REQUEST;
/*    */   }
/*    */   
/*    */   public void apply(ServerQueryPacketListener serverQueryPacketListener) {
/* 23 */     serverQueryPacketListener.onRequest(this);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\query\QueryRequestC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */