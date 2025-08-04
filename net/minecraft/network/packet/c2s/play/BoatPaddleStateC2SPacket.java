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
/*    */ public class BoatPaddleStateC2SPacket implements Packet<ServerPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, BoatPaddleStateC2SPacket> CODEC = Packet.createCodec(BoatPaddleStateC2SPacket::write, BoatPaddleStateC2SPacket::new);
/*    */   private final boolean leftPaddling;
/*    */   private final boolean rightPaddling;
/*    */   
/*    */   public BoatPaddleStateC2SPacket(boolean leftPaddling, boolean rightPaddling) {
/* 18 */     this.leftPaddling = leftPaddling;
/* 19 */     this.rightPaddling = rightPaddling;
/*    */   }
/*    */   
/*    */   private BoatPaddleStateC2SPacket(PacketByteBuf buf) {
/* 23 */     this.leftPaddling = buf.readBoolean();
/* 24 */     this.rightPaddling = buf.readBoolean();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 28 */     buf.writeBoolean(this.leftPaddling);
/* 29 */     buf.writeBoolean(this.rightPaddling);
/*    */   }
/*    */   
/*    */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 33 */     serverPlayPacketListener.onBoatPaddleState(this);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<BoatPaddleStateC2SPacket> getPacketType() {
/* 38 */     return PlayPackets.PADDLE_BOAT;
/*    */   }
/*    */   
/*    */   public boolean isLeftPaddling() {
/* 42 */     return this.leftPaddling;
/*    */   }
/*    */   
/*    */   public boolean isRightPaddling() {
/* 46 */     return this.rightPaddling;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\BoatPaddleStateC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */