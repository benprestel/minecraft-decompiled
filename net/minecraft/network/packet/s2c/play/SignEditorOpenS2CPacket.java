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
/*    */ public class SignEditorOpenS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, SignEditorOpenS2CPacket> CODEC = Packet.createCodec(SignEditorOpenS2CPacket::write, SignEditorOpenS2CPacket::new);
/*    */   private final BlockPos pos;
/*    */   private final boolean front;
/*    */   
/*    */   public SignEditorOpenS2CPacket(BlockPos pos, boolean front) {
/* 19 */     this.pos = pos;
/* 20 */     this.front = front;
/*    */   }
/*    */   
/*    */   private SignEditorOpenS2CPacket(PacketByteBuf buf) {
/* 24 */     this.pos = buf.readBlockPos();
/* 25 */     this.front = buf.readBoolean();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 29 */     buf.writeBlockPos(this.pos);
/* 30 */     buf.writeBoolean(this.front);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<SignEditorOpenS2CPacket> getPacketType() {
/* 35 */     return PlayPackets.OPEN_SIGN_EDITOR;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 39 */     clientPlayPacketListener.onSignEditorOpen(this);
/*    */   }
/*    */   
/*    */   public BlockPos getPos() {
/* 43 */     return this.pos;
/*    */   }
/*    */   
/*    */   public boolean isFront() {
/* 47 */     return this.front;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\SignEditorOpenS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */