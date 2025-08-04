/*    */ package net.minecraft.network.packet.c2s.play;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.util.Hand;
/*    */ 
/*    */ public class HandSwingC2SPacket implements Packet<ServerPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, HandSwingC2SPacket> CODEC = Packet.createCodec(HandSwingC2SPacket::write, HandSwingC2SPacket::new);
/*    */   
/*    */   public HandSwingC2SPacket(Hand hand) {
/* 16 */     this.hand = hand;
/*    */   }
/*    */   private final Hand hand;
/*    */   private HandSwingC2SPacket(PacketByteBuf buf) {
/* 20 */     this.hand = (Hand)buf.readEnumConstant(Hand.class);
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 24 */     buf.writeEnumConstant((Enum)this.hand);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<HandSwingC2SPacket> getPacketType() {
/* 29 */     return PlayPackets.SWING;
/*    */   }
/*    */   
/*    */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 33 */     serverPlayPacketListener.onHandSwing(this);
/*    */   }
/*    */   
/*    */   public Hand getHand() {
/* 37 */     return this.hand;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\HandSwingC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */