/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ public class ClearTitleS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, ClearTitleS2CPacket> CODEC = Packet.createCodec(ClearTitleS2CPacket::write, ClearTitleS2CPacket::new);
/*    */   
/*    */   public ClearTitleS2CPacket(boolean reset) {
/* 15 */     this.reset = reset;
/*    */   }
/*    */   private final boolean reset;
/*    */   private ClearTitleS2CPacket(PacketByteBuf buf) {
/* 19 */     this.reset = buf.readBoolean();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 23 */     buf.writeBoolean(this.reset);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<ClearTitleS2CPacket> getPacketType() {
/* 28 */     return PlayPackets.CLEAR_TITLES;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 32 */     clientPlayPacketListener.onTitleClear(this);
/*    */   }
/*    */   
/*    */   public boolean shouldReset() {
/* 36 */     return this.reset;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\ClearTitleS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */