/*     */ package net.minecraft.world.entity;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.longs.LongSet;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.util.annotation.Debug;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ public class ClientEntityManager<T extends EntityLike>
/*     */ {
/*     */   static final Logger LOGGER = LogUtils.getLogger();
/*     */   final EntityHandler<T> handler;
/*     */   final EntityIndex<T> index;
/*     */   
/*     */   public ClientEntityManager(Class<T> entityClass, EntityHandler<T> handler) {
/*  22 */     this.tickingChunkSections = (LongSet)new LongOpenHashSet(); this.index = new EntityIndex<>();
/*     */     
/*  24 */     this.cache = new SectionedEntityCache<>(entityClass, pos -> this.tickingChunkSections.contains(pos) ? EntityTrackingStatus.TICKING : EntityTrackingStatus.TRACKED);
/*     */     
/*  26 */     this.handler = handler;
/*  27 */     this.lookup = new SimpleEntityLookup<>(this.index, this.cache);
/*     */   }
/*     */   final SectionedEntityCache<T> cache; private final LongSet tickingChunkSections; private final EntityLookup<T> lookup;
/*     */   public void startTicking(ChunkPos pos) {
/*  31 */     long l = pos.toLong();
/*  32 */     this.tickingChunkSections.add(l);
/*  33 */     this.cache.getTrackingSections(l).forEach(sections -> {
/*     */           EntityTrackingStatus entityTrackingStatus = sections.swapStatus(EntityTrackingStatus.TICKING);
/*     */           if (!entityTrackingStatus.shouldTick()) {
/*     */             Objects.requireNonNull(this.handler);
/*     */             sections.stream().filter(()).forEach(this.handler::startTicking);
/*     */           } 
/*     */         });
/*     */   }
/*     */   public void stopTicking(ChunkPos pos) {
/*  42 */     long l = pos.toLong();
/*  43 */     this.tickingChunkSections.remove(l);
/*  44 */     this.cache.getTrackingSections(l).forEach(sections -> {
/*     */           EntityTrackingStatus entityTrackingStatus = sections.swapStatus(EntityTrackingStatus.TRACKED);
/*     */           if (entityTrackingStatus.shouldTick()) {
/*     */             Objects.requireNonNull(this.handler);
/*     */             sections.stream().filter(()).forEach(this.handler::stopTicking);
/*     */           } 
/*     */         });
/*     */   }
/*     */   public EntityLookup<T> getLookup() {
/*  53 */     return this.lookup;
/*     */   }
/*     */   
/*     */   public void addEntity(T entity) {
/*  57 */     this.index.add(entity);
/*  58 */     long l = ChunkSectionPos.toLong(entity.getBlockPos());
/*  59 */     EntityTrackingSection<T> entityTrackingSection = this.cache.getTrackingSection(l);
/*  60 */     entityTrackingSection.add(entity);
/*  61 */     entity.setChangeListener(new Listener(this, entity, l, entityTrackingSection));
/*  62 */     this.handler.create(entity);
/*  63 */     this.handler.startTracking(entity);
/*  64 */     if (entity.isPlayer() || entityTrackingSection.getStatus().shouldTick()) {
/*  65 */       this.handler.startTicking(entity);
/*     */     }
/*     */   }
/*     */   
/*     */   @Debug
/*     */   public int getEntityCount() {
/*  71 */     return this.index.size();
/*     */   }
/*     */   
/*     */   void removeIfEmpty(long packedChunkSection, EntityTrackingSection<T> entities) {
/*  75 */     if (entities.isEmpty()) {
/*  76 */       this.cache.removeSection(packedChunkSection);
/*     */     }
/*     */   }
/*     */   
/*     */   @Debug
/*     */   public String getDebugString() {
/*  82 */     return "" + this.index.size() + "," + this.index.size() + "," + this.cache.sectionCount();
/*     */   }
/*     */   
/*     */   private class Listener implements EntityChangeListener {
/*     */     private final T entity;
/*     */     private long lastSectionPos;
/*     */     private EntityTrackingSection<T> section;
/*     */     
/*     */     Listener(ClientEntityManager clientEntityManager, T entity, long pos, EntityTrackingSection<T> section) {
/*  91 */       this.entity = entity;
/*  92 */       this.lastSectionPos = pos;
/*  93 */       this.section = section;
/*     */     }
/*     */ 
/*     */     
/*     */     public void updateEntityPosition() {
/*  98 */       BlockPos blockPos = this.entity.getBlockPos();
/*  99 */       long l = ChunkSectionPos.toLong(blockPos);
/* 100 */       if (l != this.lastSectionPos) {
/* 101 */         EntityTrackingStatus entityTrackingStatus = this.section.getStatus();
/* 102 */         if (!this.section.remove(this.entity)) {
/* 103 */           ClientEntityManager.LOGGER.warn("Entity {} wasn't found in section {} (moving to {})", new Object[] { this.entity, ChunkSectionPos.from(this.lastSectionPos), Long.valueOf(l) });
/*     */         }
/*     */         
/* 106 */         this.manager.removeIfEmpty(this.lastSectionPos, this.section);
/* 107 */         EntityTrackingSection<T> entityTrackingSection = this.manager.cache.getTrackingSection(l);
/* 108 */         entityTrackingSection.add(this.entity);
/* 109 */         this.section = entityTrackingSection;
/* 110 */         this.lastSectionPos = l;
/* 111 */         this.manager.handler.updateLoadStatus(this.entity);
/* 112 */         if (!this.entity.isPlayer()) {
/* 113 */           boolean bl = entityTrackingStatus.shouldTick();
/* 114 */           boolean bl2 = entityTrackingSection.getStatus().shouldTick();
/* 115 */           if (bl && !bl2) {
/* 116 */             this.manager.handler.stopTicking(this.entity);
/* 117 */           } else if (!bl && bl2) {
/* 118 */             this.manager.handler.startTicking(this.entity);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public void remove(Entity.RemovalReason reason) {
/* 126 */       if (!this.section.remove(this.entity)) {
/* 127 */         ClientEntityManager.LOGGER.warn("Entity {} wasn't found in section {} (destroying due to {})", new Object[] { this.entity, ChunkSectionPos.from(this.lastSectionPos), reason });
/*     */       }
/*     */ 
/*     */       
/* 131 */       EntityTrackingStatus entityTrackingStatus = this.section.getStatus();
/* 132 */       if (entityTrackingStatus.shouldTick() || this.entity.isPlayer()) {
/* 133 */         this.manager.handler.stopTicking(this.entity);
/*     */       }
/*     */       
/* 136 */       this.manager.handler.stopTracking(this.entity);
/* 137 */       this.manager.handler.destroy(this.entity);
/* 138 */       this.manager.index.remove(this.entity);
/* 139 */       this.entity.setChangeListener(NONE);
/* 140 */       this.manager.removeIfEmpty(this.lastSectionPos, this.section);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\entity\ClientEntityManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */