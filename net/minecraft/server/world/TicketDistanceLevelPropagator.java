/*    */ package net.minecraft.server.world;
/*    */ 
/*    */ class TicketDistanceLevelPropagator extends ChunkPosDistanceLevelPropagator {
/*    */   private static final int UNLOADED = ChunkLevels.INACCESSIBLE + 1;
/*    */   private final ChunkLevelManager levelManager;
/*    */   private final ChunkTicketManager ticketManager;
/*    */   
/*    */   public TicketDistanceLevelPropagator(ChunkLevelManager levelManager, ChunkTicketManager ticketManager) {
/*  9 */     super(UNLOADED + 1, 16, 256);
/* 10 */     this.levelManager = levelManager;
/* 11 */     this.ticketManager = ticketManager;
/* 12 */     ticketManager.setLoadingLevelUpdater(this::updateLevel);
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getInitialLevel(long id) {
/* 17 */     return this.ticketManager.getLevel(id, false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getLevel(long id) {
/* 22 */     if (!this.levelManager.isUnloaded(id)) {
/* 23 */       ChunkHolder chunkHolder = this.levelManager.getChunkHolder(id);
/* 24 */       if (chunkHolder != null) {
/* 25 */         return chunkHolder.getLevel();
/*    */       }
/*    */     } 
/*    */     
/* 29 */     return UNLOADED;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void setLevel(long id, int level) {
/* 34 */     ChunkHolder chunkHolder = this.levelManager.getChunkHolder(id);
/* 35 */     int i = (chunkHolder == null) ? UNLOADED : chunkHolder.getLevel();
/* 36 */     if (i == level)
/* 37 */       return;  chunkHolder = this.levelManager.setLevel(id, level, chunkHolder, i);
/* 38 */     if (chunkHolder != null) {
/* 39 */       this.levelManager.chunkHoldersWithPendingUpdates.add(chunkHolder);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public int update(int distance) {
/* 45 */     return applyPendingUpdates(distance);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\world\TicketDistanceLevelPropagator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */