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
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public class JigsawGeneratingC2SPacket implements Packet<ServerPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, JigsawGeneratingC2SPacket> CODEC = Packet.createCodec(JigsawGeneratingC2SPacket::write, JigsawGeneratingC2SPacket::new);
/*    */   private final BlockPos pos;
/*    */   private final int maxDepth;
/*    */   private final boolean keepJigsaws;
/*    */   
/*    */   public JigsawGeneratingC2SPacket(BlockPos pos, int maxDepth, boolean keepJigsaws) {
/* 20 */     this.pos = pos;
/* 21 */     this.maxDepth = maxDepth;
/* 22 */     this.keepJigsaws = keepJigsaws;
/*    */   }
/*    */   
/*    */   private JigsawGeneratingC2SPacket(PacketByteBuf buf) {
/* 26 */     this.pos = buf.readBlockPos();
/* 27 */     this.maxDepth = buf.readVarInt();
/* 28 */     this.keepJigsaws = buf.readBoolean();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 32 */     buf.writeBlockPos(this.pos);
/* 33 */     buf.writeVarInt(this.maxDepth);
/* 34 */     buf.writeBoolean(this.keepJigsaws);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<JigsawGeneratingC2SPacket> getPacketType() {
/* 39 */     return PlayPackets.JIGSAW_GENERATE;
/*    */   }
/*    */   
/*    */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 43 */     serverPlayPacketListener.onJigsawGenerating(this);
/*    */   }
/*    */   
/*    */   public BlockPos getPos() {
/* 47 */     return this.pos;
/*    */   }
/*    */   
/*    */   public int getMaxDepth() {
/* 51 */     return this.maxDepth;
/*    */   }
/*    */   
/*    */   public boolean shouldKeepJigsaws() {
/* 55 */     return this.keepJigsaws;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\JigsawGeneratingC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */