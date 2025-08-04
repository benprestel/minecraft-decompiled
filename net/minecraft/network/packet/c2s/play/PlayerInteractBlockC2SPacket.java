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
/*    */ import net.minecraft.util.hit.BlockHitResult;
/*    */ 
/*    */ public class PlayerInteractBlockC2SPacket implements Packet<ServerPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, PlayerInteractBlockC2SPacket> CODEC = Packet.createCodec(PlayerInteractBlockC2SPacket::write, PlayerInteractBlockC2SPacket::new);
/*    */   private final BlockHitResult blockHitResult;
/*    */   private final Hand hand;
/*    */   private final int sequence;
/*    */   
/*    */   public PlayerInteractBlockC2SPacket(Hand hand, BlockHitResult blockHitResult, int sequence) {
/* 21 */     this.hand = hand;
/* 22 */     this.blockHitResult = blockHitResult;
/* 23 */     this.sequence = sequence;
/*    */   }
/*    */   
/*    */   private PlayerInteractBlockC2SPacket(PacketByteBuf buf) {
/* 27 */     this.hand = (Hand)buf.readEnumConstant(Hand.class);
/* 28 */     this.blockHitResult = buf.readBlockHitResult();
/* 29 */     this.sequence = buf.readVarInt();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 33 */     buf.writeEnumConstant((Enum)this.hand);
/* 34 */     buf.writeBlockHitResult(this.blockHitResult);
/* 35 */     buf.writeVarInt(this.sequence);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<PlayerInteractBlockC2SPacket> getPacketType() {
/* 40 */     return PlayPackets.USE_ITEM_ON;
/*    */   }
/*    */   
/*    */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 44 */     serverPlayPacketListener.onPlayerInteractBlock(this);
/*    */   }
/*    */   
/*    */   public Hand getHand() {
/* 48 */     return this.hand;
/*    */   }
/*    */   
/*    */   public BlockHitResult getBlockHitResult() {
/* 52 */     return this.blockHitResult;
/*    */   }
/*    */   
/*    */   public int getSequence() {
/* 56 */     return this.sequence;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\PlayerInteractBlockC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */