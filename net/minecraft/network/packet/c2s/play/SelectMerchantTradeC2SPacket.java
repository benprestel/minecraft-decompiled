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
/*    */ public class SelectMerchantTradeC2SPacket implements Packet<ServerPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, SelectMerchantTradeC2SPacket> CODEC = Packet.createCodec(SelectMerchantTradeC2SPacket::write, SelectMerchantTradeC2SPacket::new);
/*    */   private final int tradeId;
/*    */   
/*    */   public SelectMerchantTradeC2SPacket(int tradeId) {
/* 17 */     this.tradeId = tradeId;
/*    */   }
/*    */   
/*    */   private SelectMerchantTradeC2SPacket(PacketByteBuf buf) {
/* 21 */     this.tradeId = buf.readVarInt();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 25 */     buf.writeVarInt(this.tradeId);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<SelectMerchantTradeC2SPacket> getPacketType() {
/* 30 */     return PlayPackets.SELECT_TRADE;
/*    */   }
/*    */   
/*    */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 34 */     serverPlayPacketListener.onSelectMerchantTrade(this);
/*    */   }
/*    */   
/*    */   public int getTradeId() {
/* 38 */     return this.tradeId;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\SelectMerchantTradeC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */