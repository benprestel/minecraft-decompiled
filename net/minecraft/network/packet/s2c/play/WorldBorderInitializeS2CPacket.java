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
/*    */ public class WorldBorderInitializeS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, WorldBorderInitializeS2CPacket> CODEC = Packet.createCodec(WorldBorderInitializeS2CPacket::write, WorldBorderInitializeS2CPacket::new);
/*    */   private final double centerX;
/*    */   private final double centerZ;
/*    */   private final double size;
/*    */   private final double sizeLerpTarget;
/*    */   private final long sizeLerpTime;
/*    */   private final int maxRadius;
/*    */   private final int warningBlocks;
/*    */   private final int warningTime;
/*    */   
/*    */   private WorldBorderInitializeS2CPacket(PacketByteBuf buf) {
/* 25 */     this.centerX = buf.readDouble();
/* 26 */     this.centerZ = buf.readDouble();
/* 27 */     this.size = buf.readDouble();
/* 28 */     this.sizeLerpTarget = buf.readDouble();
/* 29 */     this.sizeLerpTime = buf.readVarLong();
/* 30 */     this.maxRadius = buf.readVarInt();
/* 31 */     this.warningBlocks = buf.readVarInt();
/* 32 */     this.warningTime = buf.readVarInt();
/*    */   }
/*    */   
/*    */   public WorldBorderInitializeS2CPacket(WorldBorder worldBorder) {
/* 36 */     this.centerX = worldBorder.getCenterX();
/* 37 */     this.centerZ = worldBorder.getCenterZ();
/* 38 */     this.size = worldBorder.getSize();
/* 39 */     this.sizeLerpTarget = worldBorder.getSizeLerpTarget();
/* 40 */     this.sizeLerpTime = worldBorder.getSizeLerpTime();
/* 41 */     this.maxRadius = worldBorder.getMaxRadius();
/* 42 */     this.warningBlocks = worldBorder.getWarningBlocks();
/* 43 */     this.warningTime = worldBorder.getWarningTime();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 47 */     buf.writeDouble(this.centerX);
/* 48 */     buf.writeDouble(this.centerZ);
/* 49 */     buf.writeDouble(this.size);
/* 50 */     buf.writeDouble(this.sizeLerpTarget);
/* 51 */     buf.writeVarLong(this.sizeLerpTime);
/* 52 */     buf.writeVarInt(this.maxRadius);
/* 53 */     buf.writeVarInt(this.warningBlocks);
/* 54 */     buf.writeVarInt(this.warningTime);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<WorldBorderInitializeS2CPacket> getPacketType() {
/* 59 */     return PlayPackets.INITIALIZE_BORDER;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 63 */     clientPlayPacketListener.onWorldBorderInitialize(this);
/*    */   }
/*    */   
/*    */   public double getCenterX() {
/* 67 */     return this.centerX;
/*    */   }
/*    */   
/*    */   public double getCenterZ() {
/* 71 */     return this.centerZ;
/*    */   }
/*    */   
/*    */   public double getSizeLerpTarget() {
/* 75 */     return this.sizeLerpTarget;
/*    */   }
/*    */   
/*    */   public double getSize() {
/* 79 */     return this.size;
/*    */   }
/*    */   
/*    */   public long getSizeLerpTime() {
/* 83 */     return this.sizeLerpTime;
/*    */   }
/*    */   
/*    */   public int getMaxRadius() {
/* 87 */     return this.maxRadius;
/*    */   }
/*    */   
/*    */   public int getWarningTime() {
/* 91 */     return this.warningTime;
/*    */   }
/*    */   
/*    */   public int getWarningBlocks() {
/* 95 */     return this.warningBlocks;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\WorldBorderInitializeS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */