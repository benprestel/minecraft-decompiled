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
/*    */ public class UpdateSignC2SPacket
/*    */   implements Packet<ServerPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, UpdateSignC2SPacket> CODEC = Packet.createCodec(UpdateSignC2SPacket::write, UpdateSignC2SPacket::new);
/*    */   private static final int MAX_LINE_LENGTH = 384;
/*    */   
/*    */   public UpdateSignC2SPacket(BlockPos pos, boolean front, String line1, String line2, String line3, String line4) {
/* 19 */     this.pos = pos;
/* 20 */     this.front = front;
/* 21 */     this.text = new String[] { line1, line2, line3, line4 };
/*    */   }
/*    */   private final BlockPos pos; private final String[] text; private final boolean front;
/*    */   private UpdateSignC2SPacket(PacketByteBuf buf) {
/* 25 */     this.pos = buf.readBlockPos();
/* 26 */     this.front = buf.readBoolean();
/* 27 */     this.text = new String[4];
/*    */     
/* 29 */     for (int i = 0; i < 4; i++) {
/* 30 */       this.text[i] = buf.readString(384);
/*    */     }
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 35 */     buf.writeBlockPos(this.pos);
/* 36 */     buf.writeBoolean(this.front);
/*    */     
/* 38 */     for (int i = 0; i < 4; i++) {
/* 39 */       buf.writeString(this.text[i]);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<UpdateSignC2SPacket> getPacketType() {
/* 45 */     return PlayPackets.SIGN_UPDATE;
/*    */   }
/*    */   
/*    */   public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 49 */     serverPlayPacketListener.onUpdateSign(this);
/*    */   }
/*    */   
/*    */   public BlockPos getPos() {
/* 53 */     return this.pos;
/*    */   }
/*    */   
/*    */   public boolean isFront() {
/* 57 */     return this.front;
/*    */   }
/*    */   
/*    */   public String[] getText() {
/* 61 */     return this.text;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\UpdateSignC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */