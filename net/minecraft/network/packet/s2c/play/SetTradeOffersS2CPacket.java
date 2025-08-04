/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.village.TradeOfferList;
/*    */ 
/*    */ public class SetTradeOffersS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<RegistryByteBuf, SetTradeOffersS2CPacket> CODEC = Packet.createCodec(SetTradeOffersS2CPacket::write, SetTradeOffersS2CPacket::new);
/*    */   private final int syncId;
/*    */   private final TradeOfferList offers;
/*    */   private final int levelProgress;
/*    */   private final int experience;
/*    */   private final boolean leveled;
/*    */   private final boolean refreshable;
/*    */   
/*    */   public SetTradeOffersS2CPacket(int syncId, TradeOfferList offers, int levelProgress, int experience, boolean leveled, boolean refreshable) {
/* 23 */     this.syncId = syncId;
/* 24 */     this.offers = offers.copy();
/* 25 */     this.levelProgress = levelProgress;
/* 26 */     this.experience = experience;
/* 27 */     this.leveled = leveled;
/* 28 */     this.refreshable = refreshable;
/*    */   }
/*    */   
/*    */   private SetTradeOffersS2CPacket(RegistryByteBuf buf) {
/* 32 */     this.syncId = buf.readSyncId();
/* 33 */     this.offers = (TradeOfferList)TradeOfferList.PACKET_CODEC.decode(buf);
/* 34 */     this.levelProgress = buf.readVarInt();
/* 35 */     this.experience = buf.readVarInt();
/* 36 */     this.leveled = buf.readBoolean();
/* 37 */     this.refreshable = buf.readBoolean();
/*    */   }
/*    */   
/*    */   private void write(RegistryByteBuf buf) {
/* 41 */     buf.writeSyncId(this.syncId);
/* 42 */     TradeOfferList.PACKET_CODEC.encode(buf, this.offers);
/* 43 */     buf.writeVarInt(this.levelProgress);
/* 44 */     buf.writeVarInt(this.experience);
/* 45 */     buf.writeBoolean(this.leveled);
/* 46 */     buf.writeBoolean(this.refreshable);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<SetTradeOffersS2CPacket> getPacketType() {
/* 51 */     return PlayPackets.MERCHANT_OFFERS;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 55 */     clientPlayPacketListener.onSetTradeOffers(this);
/*    */   }
/*    */   
/*    */   public int getSyncId() {
/* 59 */     return this.syncId;
/*    */   }
/*    */   
/*    */   public TradeOfferList getOffers() {
/* 63 */     return this.offers;
/*    */   }
/*    */   
/*    */   public int getLevelProgress() {
/* 67 */     return this.levelProgress;
/*    */   }
/*    */   
/*    */   public int getExperience() {
/* 71 */     return this.experience;
/*    */   }
/*    */   
/*    */   public boolean isLeveled() {
/* 75 */     return this.leveled;
/*    */   }
/*    */   
/*    */   public boolean isRefreshable() {
/* 79 */     return this.refreshable;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\SetTradeOffersS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */