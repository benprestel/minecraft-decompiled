/*     */ package net.minecraft.world.entity;
/*     */ 
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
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
/*     */ class Listener
/*     */   implements EntityChangeListener
/*     */ {
/*     */   private final T entity;
/*     */   private long lastSectionPos;
/*     */   private EntityTrackingSection<T> section;
/*     */   
/*     */   Listener(ClientEntityManager clientEntityManager, T entity, long pos, EntityTrackingSection<T> section) {
/*  91 */     this.entity = entity;
/*  92 */     this.lastSectionPos = pos;
/*  93 */     this.section = section;
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateEntityPosition() {
/*  98 */     BlockPos blockPos = this.entity.getBlockPos();
/*  99 */     long l = ChunkSectionPos.toLong(blockPos);
/* 100 */     if (l != this.lastSectionPos) {
/* 101 */       EntityTrackingStatus entityTrackingStatus = this.section.getStatus();
/* 102 */       if (!this.section.remove(this.entity)) {
/* 103 */         ClientEntityManager.LOGGER.warn("Entity {} wasn't found in section {} (moving to {})", new Object[] { this.entity, ChunkSectionPos.from(this.lastSectionPos), Long.valueOf(l) });
/*     */       }
/*     */       
/* 106 */       this.manager.removeIfEmpty(this.lastSectionPos, this.section);
/* 107 */       EntityTrackingSection<T> entityTrackingSection = this.manager.cache.getTrackingSection(l);
/* 108 */       entityTrackingSection.add(this.entity);
/* 109 */       this.section = entityTrackingSection;
/* 110 */       this.lastSectionPos = l;
/* 111 */       this.manager.handler.updateLoadStatus(this.entity);
/* 112 */       if (!this.entity.isPlayer()) {
/* 113 */         boolean bl = entityTrackingStatus.shouldTick();
/* 114 */         boolean bl2 = entityTrackingSection.getStatus().shouldTick();
/* 115 */         if (bl && !bl2) {
/* 116 */           this.manager.handler.stopTicking(this.entity);
/* 117 */         } else if (!bl && bl2) {
/* 118 */           this.manager.handler.startTicking(this.entity);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void remove(Entity.RemovalReason reason) {
/* 126 */     if (!this.section.remove(this.entity)) {
/* 127 */       ClientEntityManager.LOGGER.warn("Entity {} wasn't found in section {} (destroying due to {})", new Object[] { this.entity, ChunkSectionPos.from(this.lastSectionPos), reason });
/*     */     }
/*     */ 
/*     */     
/* 131 */     EntityTrackingStatus entityTrackingStatus = this.section.getStatus();
/* 132 */     if (entityTrackingStatus.shouldTick() || this.entity.isPlayer()) {
/* 133 */       this.manager.handler.stopTicking(this.entity);
/*     */     }
/*     */     
/* 136 */     this.manager.handler.stopTracking(this.entity);
/* 137 */     this.manager.handler.destroy(this.entity);
/* 138 */     this.manager.index.remove(this.entity);
/* 139 */     this.entity.setChangeListener(NONE);
/* 140 */     this.manager.removeIfEmpty(this.lastSectionPos, this.section);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\entity\ClientEntityManager$Listener.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */