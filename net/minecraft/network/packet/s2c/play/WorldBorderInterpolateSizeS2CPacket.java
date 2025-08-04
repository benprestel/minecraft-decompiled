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
/*    */ import net.minecraft.world.border.WorldBorder;
/*    */ 
/*    */ public class WorldBorderInterpolateSizeS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, WorldBorderInterpolateSizeS2CPacket> CODEC = Packet.createCodec(WorldBorderInterpolateSizeS2CPacket::write, WorldBorderInterpolateSizeS2CPacket::new);
/*    */   private final double size;
/*    */   private final double sizeLerpTarget;
/*    */   private final long sizeLerpTime;
/*    */   
/*    */   public WorldBorderInterpolateSizeS2CPacket(WorldBorder worldBorder) {
/* 20 */     this.size = worldBorder.getSize();
/* 21 */     this.sizeLerpTarget = worldBorder.getSizeLerpTarget();
/* 22 */     this.sizeLerpTime = worldBorder.getSizeLerpTime();
/*    */   }
/*    */   
/*    */   private WorldBorderInterpolateSizeS2CPacket(PacketByteBuf buf) {
/* 26 */     this.size = buf.readDouble();
/* 27 */     this.sizeLerpTarget = buf.readDouble();
/* 28 */     this.sizeLerpTime = buf.readVarLong();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 32 */     buf.writeDouble(this.size);
/* 33 */     buf.writeDouble(this.sizeLerpTarget);
/* 34 */     buf.writeVarLong(this.sizeLerpTime);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<WorldBorderInterpolateSizeS2CPacket> getPacketType() {
/* 39 */     return PlayPackets.SET_BORDER_LERP_SIZE;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 43 */     clientPlayPacketListener.onWorldBorderInterpolateSize(this);
/*    */   }
/*    */   
/*    */   public double getSize() {
/* 47 */     return this.size;
/*    */   }
/*    */   
/*    */   public double getSizeLerpTarget() {
/* 51 */     return this.sizeLerpTarget;
/*    */   }
/*    */   
/*    */   public long getSizeLerpTime() {
/* 55 */     return this.sizeLerpTime;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\WorldBorderInterpolateSizeS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */