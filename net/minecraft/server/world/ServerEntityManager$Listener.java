/*     */ package net.minecraft.server.world;
/*     */ 
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.world.entity.EntityChangeListener;
/*     */ import net.minecraft.world.entity.EntityLike;
/*     */ import net.minecraft.world.entity.EntityTrackingSection;
/*     */ import net.minecraft.world.entity.EntityTrackingStatus;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/*     */   private long sectionPos;
/*     */   private EntityTrackingSection<T> section;
/*     */   
/*     */   Listener(ServerEntityManager serverEntityManager, T entity, long sectionPos, EntityTrackingSection<T> section) {
/* 436 */     this.entity = entity;
/* 437 */     this.sectionPos = sectionPos;
/* 438 */     this.section = section;
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateEntityPosition() {
/* 443 */     BlockPos blockPos = this.entity.getBlockPos();
/* 444 */     long l = ChunkSectionPos.toLong(blockPos);
/* 445 */     if (l != this.sectionPos) {
/* 446 */       EntityTrackingStatus entityTrackingStatus = this.section.getStatus();
/* 447 */       if (!this.section.remove((EntityLike)this.entity)) {
/* 448 */         ServerEntityManager.LOGGER.warn("Entity {} wasn't found in section {} (moving to {})", new Object[] { this.entity, ChunkSectionPos.from(this.sectionPos), Long.valueOf(l) });
/*     */       }
/*     */       
/* 451 */       this.manager.entityLeftSection(this.sectionPos, this.section);
/* 452 */       EntityTrackingSection<T> entityTrackingSection = this.manager.cache.getTrackingSection(l);
/* 453 */       entityTrackingSection.add((EntityLike)this.entity);
/* 454 */       this.section = entityTrackingSection;
/* 455 */       this.sectionPos = l;
/* 456 */       updateLoadStatus(entityTrackingStatus, entityTrackingSection.getStatus());
/*     */     } 
/*     */   }
/*     */   
/*     */   private void updateLoadStatus(EntityTrackingStatus oldStatus, EntityTrackingStatus newStatus) {
/* 461 */     EntityTrackingStatus entityTrackingStatus = ServerEntityManager.getNeededLoadStatus((EntityLike)this.entity, oldStatus);
/* 462 */     EntityTrackingStatus entityTrackingStatus2 = ServerEntityManager.getNeededLoadStatus((EntityLike)this.entity, newStatus);
/* 463 */     if (entityTrackingStatus == entityTrackingStatus2) {
/* 464 */       if (entityTrackingStatus2.shouldTrack())
/* 465 */         this.manager.handler.updateLoadStatus(this.entity); 
/*     */       return;
/*     */     } 
/* 468 */     boolean bl = entityTrackingStatus.shouldTrack();
/* 469 */     boolean bl2 = entityTrackingStatus2.shouldTrack();
/* 470 */     if (bl && !bl2) {
/* 471 */       this.manager.stopTracking(this.entity);
/* 472 */     } else if (!bl && bl2) {
/* 473 */       this.manager.startTracking(this.entity);
/*     */     } 
/*     */     
/* 476 */     boolean bl3 = entityTrackingStatus.shouldTick();
/* 477 */     boolean bl4 = entityTrackingStatus2.shouldTick();
/* 478 */     if (bl3 && !bl4) {
/* 479 */       this.manager.stopTicking(this.entity);
/* 480 */     } else if (!bl3 && bl4) {
/* 481 */       this.manager.startTicking(this.entity);
/*     */     } 
/*     */     
/* 484 */     if (bl2) {
/* 485 */       this.manager.handler.updateLoadStatus(this.entity);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void remove(Entity.RemovalReason reason) {
/* 492 */     if (!this.section.remove((EntityLike)this.entity)) {
/* 493 */       ServerEntityManager.LOGGER.warn("Entity {} wasn't found in section {} (destroying due to {})", new Object[] { this.entity, ChunkSectionPos.from(this.sectionPos), reason });
/*     */     }
/*     */     
/* 496 */     EntityTrackingStatus entityTrackingStatus = ServerEntityManager.getNeededLoadStatus((EntityLike)this.entity, this.section.getStatus());
/* 497 */     if (entityTrackingStatus.shouldTick()) {
/* 498 */       this.manager.stopTicking(this.entity);
/*     */     }
/*     */     
/* 501 */     if (entityTrackingStatus.shouldTrack()) {
/* 502 */       this.manager.stopTracking(this.entity);
/*     */     }
/*     */     
/* 505 */     if (reason.shouldDestroy()) {
/* 506 */       this.manager.handler.destroy(this.entity);
/*     */     }
/*     */     
/* 509 */     this.manager.entityUuids.remove(this.entity.getUuid());
/* 510 */     this.entity.setChangeListener(NONE);
/* 511 */     this.manager.entityLeftSection(this.sectionPos, this.section);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\world\ServerEntityManager$Listener.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */