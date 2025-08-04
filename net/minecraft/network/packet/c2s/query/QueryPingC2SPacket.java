/*    */ package net.minecraft.network.packet.c2s.query;
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerQueryPingPacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PingPackets;
/*    */ 
/*    */ public class QueryPingC2SPacket implements Packet<ServerQueryPingPacketListener> {
/*    */   public static final PacketCodec<ByteBuf, QueryPingC2SPacket> CODEC = Packet.createCodec(QueryPingC2SPacket::write, QueryPingC2SPacket::new);
/*    */   
/*    */   public QueryPingC2SPacket(long startTime) {
/* 15 */     this.startTime = startTime;
/*    */   }
/*    */   private final long startTime;
/*    */   private QueryPingC2SPacket(ByteBuf buf) {
/* 19 */     this.startTime = buf.readLong();
/*    */   }
/*    */   
/*    */   private void write(ByteBuf buf) {
/* 23 */     buf.writeLong(this.startTime);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<QueryPingC2SPacket> getPacketType() {
/* 28 */     return PingPackets.PING_REQUEST;
/*    */   }
/*    */   
/*    */   public void apply(ServerQueryPingPacketListener serverQueryPingPacketListener) {
/* 32 */     serverQueryPingPacketListener.onQueryPing(this);
/*    */   }
/*    */   
/*    */   public long getStartTime() {
/* 36 */     return this.startTime;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\query\QueryPingC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */