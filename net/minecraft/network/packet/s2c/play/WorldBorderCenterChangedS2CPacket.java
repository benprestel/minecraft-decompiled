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
/*    */ public class WorldBorderCenterChangedS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, WorldBorderCenterChangedS2CPacket> CODEC = Packet.createCodec(WorldBorderCenterChangedS2CPacket::write, WorldBorderCenterChangedS2CPacket::new);
/*    */   private final double centerX;
/*    */   private final double centerZ;
/*    */   
/*    */   public WorldBorderCenterChangedS2CPacket(WorldBorder worldBorder) {
/* 19 */     this.centerX = worldBorder.getCenterX();
/* 20 */     this.centerZ = worldBorder.getCenterZ();
/*    */   }
/*    */   
/*    */   private WorldBorderCenterChangedS2CPacket(PacketByteBuf buf) {
/* 24 */     this.centerX = buf.readDouble();
/* 25 */     this.centerZ = buf.readDouble();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 29 */     buf.writeDouble(this.centerX);
/* 30 */     buf.writeDouble(this.centerZ);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<WorldBorderCenterChangedS2CPacket> getPacketType() {
/* 35 */     return PlayPackets.SET_BORDER_CENTER;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 39 */     clientPlayPacketListener.onWorldBorderCenterChanged(this);
/*    */   }
/*    */   
/*    */   public double getCenterZ() {
/* 43 */     return this.centerZ;
/*    */   }
/*    */   
/*    */   public double getCenterX() {
/* 47 */     return this.centerX;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\WorldBorderCenterChangedS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */