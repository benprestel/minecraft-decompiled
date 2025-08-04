/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.util.Hand;
/*    */ 
/*    */ public class OpenWrittenBookS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, OpenWrittenBookS2CPacket> CODEC = Packet.createCodec(OpenWrittenBookS2CPacket::write, OpenWrittenBookS2CPacket::new);
/*    */   private final Hand hand;
/*    */   
/*    */   public OpenWrittenBookS2CPacket(Hand hand) {
/* 18 */     this.hand = hand;
/*    */   }
/*    */   
/*    */   private OpenWrittenBookS2CPacket(PacketByteBuf buf) {
/* 22 */     this.hand = (Hand)buf.readEnumConstant(Hand.class);
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 26 */     buf.writeEnumConstant((Enum)this.hand);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<OpenWrittenBookS2CPacket> getPacketType() {
/* 31 */     return PlayPackets.OPEN_BOOK;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 35 */     clientPlayPacketListener.onOpenWrittenBook(this);
/*    */   }
/*    */   
/*    */   public Hand getHand() {
/* 39 */     return this.hand;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\OpenWrittenBookS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */