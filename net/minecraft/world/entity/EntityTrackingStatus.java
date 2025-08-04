/*    */ package net.minecraft.world.entity;
/*    */ 
/*    */ import net.minecraft.server.world.ChunkLevelType;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum EntityTrackingStatus
/*    */ {
/*    */   HIDDEN(false, false),
/*    */   TRACKED(true, false),
/*    */   TICKING(true, true);
/*    */   private final boolean tracked;
/*    */   private final boolean tick;
/*    */   
/*    */   EntityTrackingStatus(boolean tracked, boolean tick) {
/* 19 */     this.tracked = tracked;
/* 20 */     this.tick = tick;
/*    */   }
/*    */   
/*    */   public boolean shouldTick() {
/* 24 */     return this.tick;
/*    */   }
/*    */   
/*    */   public boolean shouldTrack() {
/* 28 */     return this.tracked;
/*    */   }
/*    */   
/*    */   public static EntityTrackingStatus fromLevelType(ChunkLevelType levelType) {
/* 32 */     if (levelType.isAfter(ChunkLevelType.ENTITY_TICKING)) {
/* 33 */       return TICKING;
/*    */     }
/* 35 */     return levelType.isAfter(ChunkLevelType.FULL) ? TRACKED : HIDDEN;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\entity\EntityTrackingStatus.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */