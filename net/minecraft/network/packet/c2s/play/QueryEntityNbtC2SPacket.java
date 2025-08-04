/*    */ package net.minecraft.network.packet.c2s.play;
/*    */ 
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ public class QueryEntityNbtC2SPacket implements Packet<ServerPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, QueryEntityNbtC2SPacket> CODEC = Packet.createCodec(QueryEntityNbtC2SPacket::write, QueryEntityNbtC2SPacket::new);
/*    */   private final int transactionId;
/*    */   private final int entityId;
/*    */   
/*    */   public QueryEntityNbtC2SPacket(int transactionId, int entityId) {
/* 18 */     this.transactionId = transactionId;
/* 19 */     this.entityId = entityId;
/*    */   }
/*    */   
/*    */   private QueryEntityNbtC2SPacket(PacketByteBuf buf) {
/* 23 */     this.transactionId = buf.readVarInt();
/* 24 */     this.entityId = buf.readVarInt();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 28 */     buf.writeVarInt(this.transactionId);
/* 29 */     buf.writeVarInt(this.entityId);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<QueryEntityNbtC2SPacket> getPacketType() {
/* 34 */     return PlayPackets.ENTITY_TAG_QUERY;
/*    */   }
/*    */   
/*    */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 38 */     serverPlayPacketListener.onQueryEntityNbt(this);
/*    */   }
/*    */   
/*    */   public int getTransactionId() {
/* 42 */     return this.transactionId;
/*    */   }
/*    */   
/*    */   public int getEntityId() {
/* 46 */     return this.entityId;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\QueryEntityNbtC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */