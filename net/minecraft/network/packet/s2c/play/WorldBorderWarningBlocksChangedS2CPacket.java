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
/*    */ public class WorldBorderWarningBlocksChangedS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, WorldBorderWarningBlocksChangedS2CPacket> CODEC = Packet.createCodec(WorldBorderWarningBlocksChangedS2CPacket::write, WorldBorderWarningBlocksChangedS2CPacket::new);
/*    */   private final int warningBlocks;
/*    */   
/*    */   public WorldBorderWarningBlocksChangedS2CPacket(WorldBorder worldBorder) {
/* 18 */     this.warningBlocks = worldBorder.getWarningBlocks();
/*    */   }
/*    */   
/*    */   private WorldBorderWarningBlocksChangedS2CPacket(PacketByteBuf buf) {
/* 22 */     this.warningBlocks = buf.readVarInt();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 26 */     buf.writeVarInt(this.warningBlocks);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<WorldBorderWarningBlocksChangedS2CPacket> getPacketType() {
/* 31 */     return PlayPackets.SET_BORDER_WARNING_DISTANCE;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 35 */     clientPlayPacketListener.onWorldBorderWarningBlocksChanged(this);
/*    */   }
/*    */   
/*    */   public int getWarningBlocks() {
/* 39 */     return this.warningBlocks;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\WorldBorderWarningBlocksChangedS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */