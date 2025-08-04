/*     */ package net.minecraft.world.entity;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectFunction;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.longs.LongAVLTreeSet;
/*     */ import it.unimi.dsi.fastutil.longs.LongBidirectionalIterator;
/*     */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.longs.LongSet;
/*     */ import it.unimi.dsi.fastutil.longs.LongSortedSet;
/*     */ import java.util.Objects;
/*     */ import java.util.PrimitiveIterator;
/*     */ import java.util.Spliterators;
/*     */ import java.util.stream.LongStream;
/*     */ import java.util.stream.Stream;
/*     */ import java.util.stream.StreamSupport;
/*     */ import net.minecraft.util.TypeFilter;
/*     */ import net.minecraft.util.annotation.Debug;
/*     */ import net.minecraft.util.function.LazyIterationConsumer;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SectionedEntityCache<T extends EntityLike>
/*     */ {
/*     */   public static final int field_52653 = 2;
/*     */   public static final int field_52654 = 4;
/*     */   private final Class<T> entityClass;
/*     */   private final Long2ObjectFunction<EntityTrackingStatus> posToStatus;
/*     */   private final Long2ObjectMap<EntityTrackingSection<T>> trackingSections;
/*     */   private final LongSortedSet trackedPositions;
/*     */   
/*     */   public SectionedEntityCache(Class<T> entityClass, Long2ObjectFunction<EntityTrackingStatus> chunkStatusDiscriminator) {
/*  39 */     this.trackingSections = (Long2ObjectMap<EntityTrackingSection<T>>)new Long2ObjectOpenHashMap(); this.trackedPositions = (LongSortedSet)new LongAVLTreeSet(); this.entityClass = entityClass;
/*  40 */     this.posToStatus = chunkStatusDiscriminator;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void forEachInBox(Box box, LazyIterationConsumer<EntityTrackingSection<T>> consumer) {
/*  47 */     int i = ChunkSectionPos.getSectionCoord(box.minX - 2.0D);
/*  48 */     int j = ChunkSectionPos.getSectionCoord(box.minY - 4.0D);
/*  49 */     int k = ChunkSectionPos.getSectionCoord(box.minZ - 2.0D);
/*  50 */     int l = ChunkSectionPos.getSectionCoord(box.maxX + 2.0D);
/*  51 */     int m = ChunkSectionPos.getSectionCoord(box.maxY + 0.0D);
/*  52 */     int n = ChunkSectionPos.getSectionCoord(box.maxZ + 2.0D);
/*     */     
/*  54 */     for (int o = i; o <= l; o++) {
/*  55 */       long p = ChunkSectionPos.asLong(o, 0, 0);
/*  56 */       long q = ChunkSectionPos.asLong(o, -1, -1);
/*  57 */       LongBidirectionalIterator longBidirectionalIterator = this.trackedPositions.subSet(p, q + 1L).iterator();
/*     */       
/*  59 */       while (longBidirectionalIterator.hasNext()) {
/*  60 */         long r = longBidirectionalIterator.nextLong();
/*  61 */         int s = ChunkSectionPos.unpackY(r);
/*  62 */         int t = ChunkSectionPos.unpackZ(r);
/*  63 */         if (s >= j && s <= m && t >= k && t <= n) {
/*  64 */           EntityTrackingSection<T> entityTrackingSection = (EntityTrackingSection<T>)this.trackingSections.get(r);
/*  65 */           if (entityTrackingSection != null && !entityTrackingSection.isEmpty() && entityTrackingSection.getStatus().shouldTrack())
/*     */           {
/*     */             
/*  68 */             if (consumer.accept(entityTrackingSection).shouldAbort())
/*     */               return; 
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public LongStream getSections(long chunkPos) {
/*  77 */     int i = ChunkPos.getPackedX(chunkPos);
/*  78 */     int j = ChunkPos.getPackedZ(chunkPos);
/*  79 */     LongSortedSet longSortedSet = getSections(i, j);
/*  80 */     if (longSortedSet.isEmpty()) {
/*  81 */       return LongStream.empty();
/*     */     }
/*  83 */     LongBidirectionalIterator longBidirectionalIterator = longSortedSet.iterator();
/*  84 */     return StreamSupport.longStream(Spliterators.spliteratorUnknownSize((PrimitiveIterator.OfLong)longBidirectionalIterator, 1301), false);
/*     */   }
/*     */ 
/*     */   
/*     */   private LongSortedSet getSections(int chunkX, int chunkZ) {
/*  89 */     long l = ChunkSectionPos.asLong(chunkX, 0, chunkZ);
/*  90 */     long m = ChunkSectionPos.asLong(chunkX, -1, chunkZ);
/*  91 */     return this.trackedPositions.subSet(l, m + 1L);
/*     */   }
/*     */   
/*     */   public Stream<EntityTrackingSection<T>> getTrackingSections(long chunkPos) {
/*  95 */     Objects.requireNonNull(this.trackingSections); return getSections(chunkPos).<EntityTrackingSection<T>>mapToObj(this.trackingSections::get).filter(Objects::nonNull);
/*     */   }
/*     */   
/*     */   private static long chunkPosFromSectionPos(long sectionPos) {
/*  99 */     return ChunkPos.toLong(ChunkSectionPos.unpackX(sectionPos), ChunkSectionPos.unpackZ(sectionPos));
/*     */   }
/*     */   
/*     */   public EntityTrackingSection<T> getTrackingSection(long sectionPos) {
/* 103 */     return (EntityTrackingSection<T>)this.trackingSections.computeIfAbsent(sectionPos, this::addSection);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public EntityTrackingSection<T> findTrackingSection(long sectionPos) {
/* 108 */     return (EntityTrackingSection<T>)this.trackingSections.get(sectionPos);
/*     */   }
/*     */   
/*     */   private EntityTrackingSection<T> addSection(long sectionPos) {
/* 112 */     long l = chunkPosFromSectionPos(sectionPos);
/* 113 */     EntityTrackingStatus entityTrackingStatus = (EntityTrackingStatus)this.posToStatus.get(l);
/* 114 */     this.trackedPositions.add(sectionPos);
/* 115 */     return new EntityTrackingSection<>(this.entityClass, entityTrackingStatus);
/*     */   }
/*     */   
/*     */   public LongSet getChunkPositions() {
/* 119 */     LongOpenHashSet longOpenHashSet = new LongOpenHashSet();
/* 120 */     this.trackingSections.keySet().forEach(sectionPos -> trackingSection.add(chunkPosFromSectionPos(sectionPos)));
/* 121 */     return (LongSet)longOpenHashSet;
/*     */   }
/*     */   
/*     */   public void forEachIntersects(Box box, LazyIterationConsumer<T> consumer) {
/* 125 */     forEachInBox(box, section -> section.forEach(box, lazyIterationConsumer));
/*     */   }
/*     */   
/*     */   public <U extends T> void forEachIntersects(TypeFilter<T, U> filter, Box box, LazyIterationConsumer<U> consumer) {
/* 129 */     forEachInBox(box, section -> section.forEach(typeFilter, box, lazyIterationConsumer));
/*     */   }
/*     */   
/*     */   public void removeSection(long sectionPos) {
/* 133 */     this.trackingSections.remove(sectionPos);
/* 134 */     this.trackedPositions.remove(sectionPos);
/*     */   }
/*     */   
/*     */   @Debug
/*     */   public int sectionCount() {
/* 139 */     return this.trackedPositions.size();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\entity\SectionedEntityCache.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */