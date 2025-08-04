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
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public class QueryBlockNbtC2SPacket implements Packet<ServerPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, QueryBlockNbtC2SPacket> CODEC = Packet.createCodec(QueryBlockNbtC2SPacket::write, QueryBlockNbtC2SPacket::new);
/*    */   
/*    */   public QueryBlockNbtC2SPacket(int transactionId, BlockPos pos) {
/* 17 */     this.transactionId = transactionId;
/* 18 */     this.pos = pos;
/*    */   }
/*    */   private final int transactionId; private final BlockPos pos;
/*    */   private QueryBlockNbtC2SPacket(PacketByteBuf buf) {
/* 22 */     this.transactionId = buf.readVarInt();
/* 23 */     this.pos = buf.readBlockPos();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 27 */     buf.writeVarInt(this.transactionId);
/* 28 */     buf.writeBlockPos(this.pos);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<QueryBlockNbtC2SPacket> getPacketType() {
/* 33 */     return PlayPackets.BLOCK_ENTITY_TAG_QUERY;
/*    */   }
/*    */   
/*    */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 37 */     serverPlayPacketListener.onQueryBlockNbt(this);
/*    */   }
/*    */   
/*    */   public int getTransactionId() {
/* 41 */     return this.transactionId;
/*    */   }
/*    */   
/*    */   public BlockPos getPos() {
/* 45 */     return this.pos;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\QueryBlockNbtC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */