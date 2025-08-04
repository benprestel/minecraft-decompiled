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
/*    */ public class WorldBorderWarningTimeChangedS2CPacket implements Packet<ClientPlayPacketListener> {
/*    */   public static final PacketCodec<PacketByteBuf, WorldBorderWarningTimeChangedS2CPacket> CODEC = Packet.createCodec(WorldBorderWarningTimeChangedS2CPacket::write, WorldBorderWarningTimeChangedS2CPacket::new);
/*    */   private final int warningTime;
/*    */   
/*    */   public WorldBorderWarningTimeChangedS2CPacket(WorldBorder worldBorder) {
/* 18 */     this.warningTime = worldBorder.getWarningTime();
/*    */   }
/*    */   
/*    */   private WorldBorderWarningTimeChangedS2CPacket(PacketByteBuf buf) {
/* 22 */     this.warningTime = buf.readVarInt();
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 26 */     buf.writeVarInt(this.warningTime);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<WorldBorderWarningTimeChangedS2CPacket> getPacketType() {
/* 31 */     return PlayPackets.SET_BORDER_WARNING_DELAY;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 35 */     clientPlayPacketListener.onWorldBorderWarningTimeChanged(this);
/*    */   }
/*    */   
/*    */   public int getWarningTime() {
/* 39 */     return this.warningTime;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\WorldBorderWarningTimeChangedS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */