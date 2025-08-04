/*    */ package net.minecraft.network.packet.s2c.common;
/*    */ 
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientCommonPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.CommonPackets;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CommonPingS2CPacket
/*    */   implements Packet<ClientCommonPacketListener>
/*    */ {
/*    */   public static final PacketCodec<PacketByteBuf, CommonPingS2CPacket> CODEC = Packet.createCodec(CommonPingS2CPacket::write, CommonPingS2CPacket::new);
/*    */   private final int parameter;
/*    */   
/*    */   public CommonPingS2CPacket(int parameter) {
/* 30 */     this.parameter = parameter;
/*    */   }
/*    */   
/*    */   private CommonPingS2CPacket(PacketByteBuf buf) {
/* 34 */     this.parameter = buf.readInt();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 38 */     buf.writeInt(this.parameter);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<CommonPingS2CPacket> getPacketType() {
/* 43 */     return CommonPackets.PING;
/*    */   }
/*    */   
/*    */   public void apply(ClientCommonPacketListener clientCommonPacketListener) {
/* 47 */     clientCommonPacketListener.onPing(this);
/*    */   }
/*    */   
/*    */   public int getParameter() {
/* 51 */     return this.parameter;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\common\CommonPingS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */