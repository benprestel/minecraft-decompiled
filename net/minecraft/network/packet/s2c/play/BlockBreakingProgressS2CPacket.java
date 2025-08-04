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
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public class BlockBreakingProgressS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, BlockBreakingProgressS2CPacket> CODEC = Packet.createCodec(BlockBreakingProgressS2CPacket::write, BlockBreakingProgressS2CPacket::new);
/*    */   private final int entityId;
/*    */   private final BlockPos pos;
/*    */   private final int progress;
/*    */   
/*    */   public BlockBreakingProgressS2CPacket(int entityId, BlockPos pos, int progress) {
/* 20 */     this.entityId = entityId;
/* 21 */     this.pos = pos;
/* 22 */     this.progress = progress;
/*    */   }
/*    */   
/*    */   private BlockBreakingProgressS2CPacket(PacketByteBuf buf) {
/* 26 */     this.entityId = buf.readVarInt();
/* 27 */     this.pos = buf.readBlockPos();
/* 28 */     this.progress = buf.readUnsignedByte();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 32 */     buf.writeVarInt(this.entityId);
/* 33 */     buf.writeBlockPos(this.pos);
/* 34 */     buf.writeByte(this.progress);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<BlockBreakingProgressS2CPacket> getPacketType() {
/* 39 */     return PlayPackets.BLOCK_DESTRUCTION;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 43 */     clientPlayPacketListener.onBlockBreakingProgress(this);
/*    */   }
/*    */   
/*    */   public int getEntityId() {
/* 47 */     return this.entityId;
/*    */   }
/*    */   
/*    */   public BlockPos getPos() {
/* 51 */     return this.pos;
/*    */   }
/*    */   
/*    */   public int getProgress() {
/* 55 */     return this.progress;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\BlockBreakingProgressS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */