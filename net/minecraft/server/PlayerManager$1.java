/*     */ package net.minecraft.server;
/*     */ 
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.WorldBorderCenterChangedS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.WorldBorderInterpolateSizeS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.WorldBorderSizeChangedS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.WorldBorderWarningBlocksChangedS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.WorldBorderWarningTimeChangedS2CPacket;
/*     */ import net.minecraft.world.border.WorldBorder;
/*     */ import net.minecraft.world.border.WorldBorderListener;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class null
/*     */   implements WorldBorderListener
/*     */ {
/*     */   null(PlayerManager playerManager) {}
/*     */   
/*     */   public void onSizeChange(WorldBorder border, double size) {
/* 265 */     this.field_14365.sendToAll((Packet<?>)new WorldBorderSizeChangedS2CPacket(border));
/*     */   }
/*     */ 
/*     */   
/*     */   public void onInterpolateSize(WorldBorder border, double fromSize, double toSize, long time) {
/* 270 */     this.field_14365.sendToAll((Packet<?>)new WorldBorderInterpolateSizeS2CPacket(border));
/*     */   }
/*     */ 
/*     */   
/*     */   public void onCenterChanged(WorldBorder border, double centerX, double centerZ) {
/* 275 */     this.field_14365.sendToAll((Packet<?>)new WorldBorderCenterChangedS2CPacket(border));
/*     */   }
/*     */ 
/*     */   
/*     */   public void onWarningTimeChanged(WorldBorder border, int warningTime) {
/* 280 */     this.field_14365.sendToAll((Packet<?>)new WorldBorderWarningTimeChangedS2CPacket(border));
/*     */   }
/*     */ 
/*     */   
/*     */   public void onWarningBlocksChanged(WorldBorder border, int warningBlockDistance) {
/* 285 */     this.field_14365.sendToAll((Packet<?>)new WorldBorderWarningBlocksChangedS2CPacket(border));
/*     */   }
/*     */   
/*     */   public void onDamagePerBlockChanged(WorldBorder border, double damagePerBlock) {}
/*     */   
/*     */   public void onSafeZoneChanged(WorldBorder border, double safeZoneRadius) {}
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\PlayerManager$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */