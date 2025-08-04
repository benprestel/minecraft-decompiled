/*    */ package net.minecraft.world.border;
/*    */ 
/*    */ public interface WorldBorderListener {
/*    */   void onSizeChange(WorldBorder paramWorldBorder, double paramDouble);
/*    */   
/*    */   void onInterpolateSize(WorldBorder paramWorldBorder, double paramDouble1, double paramDouble2, long paramLong);
/*    */   
/*    */   void onCenterChanged(WorldBorder paramWorldBorder, double paramDouble1, double paramDouble2);
/*    */   
/*    */   void onWarningTimeChanged(WorldBorder paramWorldBorder, int paramInt);
/*    */   
/*    */   void onWarningBlocksChanged(WorldBorder paramWorldBorder, int paramInt);
/*    */   
/*    */   void onDamagePerBlockChanged(WorldBorder paramWorldBorder, double paramDouble);
/*    */   
/*    */   void onSafeZoneChanged(WorldBorder paramWorldBorder, double paramDouble);
/*    */   
/*    */   public static class WorldBorderSyncer implements WorldBorderListener {
/*    */     private final WorldBorder border;
/*    */     
/*    */     public WorldBorderSyncer(WorldBorder border) {
/* 22 */       this.border = border;
/*    */     }
/*    */ 
/*    */     
/*    */     public void onSizeChange(WorldBorder border, double size) {
/* 27 */       this.border.setSize(size);
/*    */     }
/*    */ 
/*    */     
/*    */     public void onInterpolateSize(WorldBorder border, double fromSize, double toSize, long time) {
/* 32 */       this.border.interpolateSize(fromSize, toSize, time);
/*    */     }
/*    */ 
/*    */     
/*    */     public void onCenterChanged(WorldBorder border, double centerX, double centerZ) {
/* 37 */       this.border.setCenter(centerX, centerZ);
/*    */     }
/*    */ 
/*    */     
/*    */     public void onWarningTimeChanged(WorldBorder border, int warningTime) {
/* 42 */       this.border.setWarningTime(warningTime);
/*    */     }
/*    */ 
/*    */     
/*    */     public void onWarningBlocksChanged(WorldBorder border, int warningBlockDistance) {
/* 47 */       this.border.setWarningBlocks(warningBlockDistance);
/*    */     }
/*    */ 
/*    */     
/*    */     public void onDamagePerBlockChanged(WorldBorder border, double damagePerBlock) {
/* 52 */       this.border.setDamagePerBlock(damagePerBlock);
/*    */     }
/*    */ 
/*    */     
/*    */     public void onSafeZoneChanged(WorldBorder border, double safeZoneRadius) {
/* 57 */       this.border.setSafeZone(safeZoneRadius);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\border\WorldBorderListener.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */