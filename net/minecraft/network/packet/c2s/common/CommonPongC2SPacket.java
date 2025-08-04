/*    */ package net.minecraft.network.packet.c2s.common;
/*    */ 
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerCommonPacketListener;
/*    */ import net.minecraft.network.packet.CommonPackets;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CommonPongC2SPacket
/*    */   implements Packet<ServerCommonPacketListener>
/*    */ {
/*    */   public static final PacketCodec<PacketByteBuf, CommonPongC2SPacket> CODEC = Packet.createCodec(CommonPongC2SPacket::write, CommonPongC2SPacket::new);
/*    */   private final int parameter;
/*    */   
/*    */   public CommonPongC2SPacket(int parameter) {
/* 24 */     this.parameter = parameter;
/*    */   }
/*    */   
/*    */   private CommonPongC2SPacket(PacketByteBuf buf) {
/* 28 */     this.parameter = buf.readInt();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 32 */     buf.writeInt(this.parameter);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<CommonPongC2SPacket> getPacketType() {
/* 37 */     return CommonPackets.PONG;
/*    */   }
/*    */   
/*    */   public void apply(ServerCommonPacketListener serverCommonPacketListener) {
/* 41 */     serverCommonPacketListener.onPong(this);
/*    */   }
/*    */   
/*    */   public int getParameter() {
/* 45 */     return this.parameter;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\common\CommonPongC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */