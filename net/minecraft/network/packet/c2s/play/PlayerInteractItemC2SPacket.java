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
/*    */ import net.minecraft.util.Hand;
/*    */ 
/*    */ public class PlayerInteractItemC2SPacket implements Packet<ServerPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, PlayerInteractItemC2SPacket> CODEC = Packet.createCodec(PlayerInteractItemC2SPacket::write, PlayerInteractItemC2SPacket::new);
/*    */   private final Hand hand;
/*    */   private final int sequence;
/*    */   private final float yaw;
/*    */   private final float pitch;
/*    */   
/*    */   public PlayerInteractItemC2SPacket(Hand hand, int sequence, float yaw, float pitch) {
/* 21 */     this.hand = hand;
/* 22 */     this.sequence = sequence;
/* 23 */     this.yaw = yaw;
/* 24 */     this.pitch = pitch;
/*    */   }
/*    */   
/*    */   private PlayerInteractItemC2SPacket(PacketByteBuf buf) {
/* 28 */     this.hand = (Hand)buf.readEnumConstant(Hand.class);
/* 29 */     this.sequence = buf.readVarInt();
/* 30 */     this.yaw = buf.readFloat();
/* 31 */     this.pitch = buf.readFloat();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 35 */     buf.writeEnumConstant((Enum)this.hand);
/* 36 */     buf.writeVarInt(this.sequence);
/* 37 */     buf.writeFloat(this.yaw);
/* 38 */     buf.writeFloat(this.pitch);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<PlayerInteractItemC2SPacket> getPacketType() {
/* 43 */     return PlayPackets.USE_ITEM;
/*    */   }
/*    */   
/*    */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 47 */     serverPlayPacketListener.onPlayerInteractItem(this);
/*    */   }
/*    */   
/*    */   public Hand getHand() {
/* 51 */     return this.hand;
/*    */   }
/*    */   
/*    */   public int getSequence() {
/* 55 */     return this.sequence;
/*    */   }
/*    */   
/*    */   public float getYaw() {
/* 59 */     return this.yaw;
/*    */   }
/*    */   
/*    */   public float getPitch() {
/* 63 */     return this.pitch;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\PlayerInteractItemC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */