/*     */ package net.minecraft.server.world;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.Queues;
/*     */ import com.google.common.collect.Sets;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectFunction;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMaps;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.longs.LongSet;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import java.io.IOException;
/*     */ import java.io.UncheckedIOException;
/*     */ import java.io.Writer;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Queue;
/*     */ import java.util.Set;
/*     */ import java.util.UUID;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.util.CsvWriter;
/*     */ import net.minecraft.util.annotation.Debug;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.world.entity.EntityChangeListener;
/*     */ import net.minecraft.world.entity.EntityHandler;
/*     */ import net.minecraft.world.entity.EntityIndex;
/*     */ import net.minecraft.world.entity.EntityLike;
/*     */ import net.minecraft.world.entity.EntityLookup;
/*     */ import net.minecraft.world.entity.EntityTrackingSection;
/*     */ import net.minecraft.world.entity.EntityTrackingStatus;
/*     */ import net.minecraft.world.entity.SectionedEntityCache;
/*     */ import net.minecraft.world.entity.SimpleEntityLookup;
/*     */ import net.minecraft.world.storage.ChunkDataAccess;
/*     */ import net.minecraft.world.storage.ChunkDataList;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class ServerEntityManager<T extends EntityLike>
/*     */   implements AutoCloseable {
/*     */   static final Logger LOGGER = LogUtils.getLogger();
/*     */   final Set<UUID> entityUuids;
/*     */   final EntityHandler<T> handler;
/*     */   private final ChunkDataAccess<T> dataAccess;
/*     */   private final EntityIndex<T> index;
/*     */   final SectionedEntityCache<T> cache;
/*     */   private final EntityLookup<T> lookup;
/*     */   private final Long2ObjectMap<EntityTrackingStatus> trackingStatuses;
/*     */   private final Long2ObjectMap<Status> managedStatuses;
/*     */   private final LongSet pendingUnloads;
/*     */   private final Queue<ChunkDataList<T>> loadingQueue;
/*     */   
/*     */   public ServerEntityManager(Class<T> entityClass, EntityHandler<T> handler, ChunkDataAccess<T> dataAccess) {
/*  59 */     this.entityUuids = Sets.newHashSet(); this.trackingStatuses = (Long2ObjectMap<EntityTrackingStatus>)new Long2ObjectOpenHashMap(); this.managedStatuses = (Long2ObjectMap<Status>)new Long2ObjectOpenHashMap(); this.pendingUnloads = (LongSet)new LongOpenHashSet(); this.loadingQueue = Queues.newConcurrentLinkedQueue(); this.index = new EntityIndex();
/*  60 */     this.cache = new SectionedEntityCache(entityClass, (Long2ObjectFunction)this.trackingStatuses);
/*  61 */     this.trackingStatuses.defaultReturnValue(EntityTrackingStatus.HIDDEN);
/*  62 */     this.managedStatuses.defaultReturnValue(Status.FRESH);
/*  63 */     this.handler = handler;
/*  64 */     this.dataAccess = dataAccess;
/*  65 */     this.lookup = (EntityLookup<T>)new SimpleEntityLookup(this.index, this.cache);
/*     */   }
/*     */   
/*     */   void entityLeftSection(long sectionPos, EntityTrackingSection<T> section) {
/*  69 */     if (section.isEmpty()) {
/*  70 */       this.cache.removeSection(sectionPos);
/*     */     }
/*     */   }
/*     */   
/*     */   private boolean addEntityUuid(T entity) {
/*  75 */     if (!this.entityUuids.add(entity.getUuid())) {
/*  76 */       LOGGER.warn("UUID of added entity already exists: {}", entity);
/*  77 */       return false;
/*     */     } 
/*  79 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean addEntity(T entity) {
/*  91 */     return addEntity(entity, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean addEntity(T entity, boolean existing) {
/* 103 */     if (!addEntityUuid(entity)) {
/* 104 */       return false;
/*     */     }
/* 106 */     long l = ChunkSectionPos.toLong(entity.getBlockPos());
/* 107 */     EntityTrackingSection<T> entityTrackingSection = this.cache.getTrackingSection(l);
/* 108 */     entityTrackingSection.add((EntityLike)entity);
/* 109 */     entity.setChangeListener(new Listener(this, entity, l, entityTrackingSection));
/* 110 */     if (!existing) {
/* 111 */       this.handler.create(entity);
/*     */     }
/*     */     
/* 114 */     EntityTrackingStatus entityTrackingStatus = getNeededLoadStatus(entity, entityTrackingSection.getStatus());
/* 115 */     if (entityTrackingStatus.shouldTrack()) {
/* 116 */       startTracking(entity);
/*     */     }
/*     */     
/* 119 */     if (entityTrackingStatus.shouldTick()) {
/* 120 */       startTicking(entity);
/*     */     }
/*     */     
/* 123 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   static <T extends EntityLike> EntityTrackingStatus getNeededLoadStatus(T entity, EntityTrackingStatus current) {
/* 128 */     return entity.isPlayer() ? EntityTrackingStatus.TICKING : current;
/*     */   }
/*     */   
/*     */   public boolean shouldTickTest(ChunkPos pos) {
/* 132 */     return ((EntityTrackingStatus)this.trackingStatuses.get(pos.toLong())).shouldTick();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void loadEntities(Stream<T> entities) {
/* 139 */     entities.forEach(entity -> addEntity((T)entity, true));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addEntities(Stream<T> entities) {
/* 146 */     entities.forEach(entity -> addEntity((T)entity, false));
/*     */   }
/*     */   
/*     */   void startTicking(T entity) {
/* 150 */     this.handler.startTicking(entity);
/*     */   }
/*     */   
/*     */   void stopTicking(T entity) {
/* 154 */     this.handler.stopTicking(entity);
/*     */   }
/*     */   
/*     */   void startTracking(T entity) {
/* 158 */     this.index.add((EntityLike)entity);
/* 159 */     this.handler.startTracking(entity);
/*     */   }
/*     */   
/*     */   void stopTracking(T entity) {
/* 163 */     this.handler.stopTracking(entity);
/* 164 */     this.index.remove((EntityLike)entity);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateTrackingStatus(ChunkPos chunkPos, ChunkLevelType levelType) {
/* 177 */     EntityTrackingStatus entityTrackingStatus = EntityTrackingStatus.fromLevelType(levelType);
/* 178 */     updateTrackingStatus(chunkPos, entityTrackingStatus);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateTrackingStatus(ChunkPos chunkPos, EntityTrackingStatus trackingStatus) {
/* 189 */     long l = chunkPos.toLong();
/* 190 */     if (trackingStatus == EntityTrackingStatus.HIDDEN) {
/* 191 */       this.trackingStatuses.remove(l);
/* 192 */       this.pendingUnloads.add(l);
/*     */     } else {
/* 194 */       this.trackingStatuses.put(l, trackingStatus);
/* 195 */       this.pendingUnloads.remove(l);
/* 196 */       readIfFresh(l);
/*     */     } 
/*     */     
/* 199 */     this.cache.getTrackingSections(l).forEach(group -> {
/*     */           EntityTrackingStatus entityTrackingStatus2 = group.swapStatus(entityTrackingStatus);
/*     */           boolean bl = entityTrackingStatus2.shouldTrack();
/*     */           boolean bl2 = entityTrackingStatus.shouldTrack();
/*     */           boolean bl3 = entityTrackingStatus2.shouldTick();
/*     */           boolean bl4 = entityTrackingStatus.shouldTick();
/*     */           if (bl3 && !bl4) {
/*     */             group.stream().filter(()).forEach(this::stopTicking);
/*     */           }
/*     */           if (bl && !bl2) {
/*     */             group.stream().filter(()).forEach(this::stopTracking);
/*     */           } else if (!bl && bl2) {
/*     */             group.stream().filter(()).forEach(this::startTracking);
/*     */           } 
/*     */           if (!bl3 && bl4) {
/*     */             group.stream().filter(()).forEach(this::startTicking);
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void readIfFresh(long chunkPos) {
/* 222 */     Status status = (Status)this.managedStatuses.get(chunkPos);
/* 223 */     if (status == Status.FRESH) {
/* 224 */       scheduleRead(chunkPos);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean trySave(long chunkPos, Consumer<T> action) {
/* 240 */     Status status = (Status)this.managedStatuses.get(chunkPos);
/* 241 */     if (status == Status.PENDING) {
/* 242 */       return false;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 247 */     List<T> list = (List<T>)this.cache.getTrackingSections(chunkPos).flatMap(section -> section.stream().filter(EntityLike::shouldSave)).collect(Collectors.toList());
/* 248 */     if (list.isEmpty()) {
/* 249 */       if (status == Status.LOADED) {
/* 250 */         this.dataAccess.writeChunkData(new ChunkDataList(new ChunkPos(chunkPos), (List)ImmutableList.of()));
/*     */       }
/*     */       
/* 253 */       return true;
/* 254 */     }  if (status == Status.FRESH) {
/* 255 */       scheduleRead(chunkPos);
/* 256 */       return false;
/*     */     } 
/* 258 */     this.dataAccess.writeChunkData(new ChunkDataList(new ChunkPos(chunkPos), list));
/* 259 */     list.forEach(action);
/* 260 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void scheduleRead(long chunkPos) {
/* 266 */     this.managedStatuses.put(chunkPos, Status.PENDING);
/* 267 */     ChunkPos chunkPos2 = new ChunkPos(chunkPos);
/* 268 */     Objects.requireNonNull(this.loadingQueue); this.dataAccess.readChunkData(chunkPos2).thenAccept(this.loadingQueue::add).exceptionally(throwable -> {
/*     */           LOGGER.error("Failed to read chunk {}", chunkPos, throwable);
/*     */           return null;
/*     */         });
/*     */   }
/*     */   
/*     */   private boolean unload(long chunkPos) {
/* 275 */     boolean bl = trySave(chunkPos, entity -> entity.streamPassengersAndSelf().forEach(this::unload));
/* 276 */     if (!bl) {
/* 277 */       return false;
/*     */     }
/* 279 */     this.managedStatuses.remove(chunkPos);
/* 280 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private void unload(EntityLike entity) {
/* 285 */     entity.setRemoved(Entity.RemovalReason.UNLOADED_TO_CHUNK);
/* 286 */     entity.setChangeListener(EntityChangeListener.NONE);
/*     */   }
/*     */   
/*     */   private void unloadChunks() {
/* 290 */     this.pendingUnloads.removeIf(pos -> (this.trackingStatuses.get(pos) != EntityTrackingStatus.HIDDEN) ? true : unload(pos));
/*     */   }
/*     */   
/*     */   public void loadChunks() {
/*     */     ChunkDataList<T> chunkDataList;
/* 295 */     while ((chunkDataList = this.loadingQueue.poll()) != null) {
/* 296 */       chunkDataList.stream().forEach(entity -> addEntity((T)entity, true));
/* 297 */       this.managedStatuses.put(chunkDataList.getChunkPos().toLong(), Status.LOADED);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void tick() {
/* 302 */     loadChunks();
/* 303 */     unloadChunks();
/*     */   }
/*     */   
/*     */   private LongSet getLoadedChunks() {
/* 307 */     LongSet longSet = this.cache.getChunkPositions();
/*     */     
/* 309 */     for (ObjectIterator<Long2ObjectMap.Entry<Status>> objectIterator = Long2ObjectMaps.fastIterable(this.managedStatuses).iterator(); objectIterator.hasNext(); ) { Long2ObjectMap.Entry<Status> entry = objectIterator.next();
/* 310 */       if (entry.getValue() == Status.LOADED) {
/* 311 */         longSet.add(entry.getLongKey());
/*     */       } }
/*     */ 
/*     */     
/* 315 */     return longSet;
/*     */   }
/*     */   
/*     */   public void save() {
/* 319 */     getLoadedChunks().forEach(pos -> {
/*     */           boolean bl = (this.trackingStatuses.get(pos) == EntityTrackingStatus.HIDDEN);
/*     */           if (bl) {
/*     */             unload(pos);
/*     */           } else {
/*     */             trySave(pos, ());
/*     */           } 
/*     */         });
/*     */   }
/*     */   
/*     */   public void flush() {
/* 330 */     LongSet longSet = getLoadedChunks();
/*     */     
/* 332 */     while (!longSet.isEmpty()) {
/* 333 */       this.dataAccess.awaitAll(false);
/* 334 */       loadChunks();
/* 335 */       longSet.removeIf(pos -> {
/*     */             boolean bl = (this.trackingStatuses.get(pos) == EntityTrackingStatus.HIDDEN);
/*     */             
/*     */             return bl ? unload(pos) : trySave(pos, ());
/*     */           });
/*     */     } 
/* 341 */     this.dataAccess.awaitAll(true);
/*     */   }
/*     */   
/*     */   public void close() throws IOException {
/* 345 */     flush();
/* 346 */     this.dataAccess.close();
/*     */   }
/*     */   
/*     */   public boolean has(UUID uuid) {
/* 350 */     return this.entityUuids.contains(uuid);
/*     */   }
/*     */   
/*     */   public EntityLookup<T> getLookup() {
/* 354 */     return this.lookup;
/*     */   }
/*     */   
/*     */   public boolean shouldTick(BlockPos pos) {
/* 358 */     return ((EntityTrackingStatus)this.trackingStatuses.get(ChunkPos.toLong(pos))).shouldTick();
/*     */   }
/*     */   
/*     */   public boolean shouldTick(ChunkPos pos) {
/* 362 */     return ((EntityTrackingStatus)this.trackingStatuses.get(pos.toLong())).shouldTick();
/*     */   }
/*     */   
/*     */   public boolean isLoaded(long chunkPos) {
/* 366 */     return (this.managedStatuses.get(chunkPos) == Status.LOADED);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dump(Writer writer) throws IOException {
/* 377 */     CsvWriter csvWriter = CsvWriter.makeHeader().addColumn("x").addColumn("y").addColumn("z").addColumn("visibility").addColumn("load_status").addColumn("entity_count").startBody(writer);
/* 378 */     this.cache.getChunkPositions().forEach(chunkPos -> {
/*     */           Status status = (Status)this.managedStatuses.get(chunkPos);
/*     */           this.cache.getSections(chunkPos).forEach(());
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Debug
/*     */   public String getDebugString() {
/* 410 */     return "" + this.entityUuids.size() + "," + this.entityUuids.size() + "," + this.index
/*     */       
/* 412 */       .size() + "," + this.cache
/*     */       
/* 414 */       .sectionCount() + "," + this.managedStatuses
/*     */       
/* 416 */       .size() + "," + this.trackingStatuses
/*     */       
/* 418 */       .size() + "," + this.loadingQueue
/*     */       
/* 420 */       .size();
/*     */   }
/*     */   
/*     */   private enum Status
/*     */   {
/*     */     FRESH, PENDING, LOADED;
/*     */   }
/*     */   
/*     */   private class Listener
/*     */     implements EntityChangeListener
/*     */   {
/*     */     private final T entity;
/*     */     private long sectionPos;
/*     */     private EntityTrackingSection<T> section;
/*     */     
/*     */     Listener(ServerEntityManager serverEntityManager, T entity, long sectionPos, EntityTrackingSection<T> section) {
/* 436 */       this.entity = entity;
/* 437 */       this.sectionPos = sectionPos;
/* 438 */       this.section = section;
/*     */     }
/*     */ 
/*     */     
/*     */     public void updateEntityPosition() {
/* 443 */       BlockPos blockPos = this.entity.getBlockPos();
/* 444 */       long l = ChunkSectionPos.toLong(blockPos);
/* 445 */       if (l != this.sectionPos) {
/* 446 */         EntityTrackingStatus entityTrackingStatus = this.section.getStatus();
/* 447 */         if (!this.section.remove((EntityLike)this.entity)) {
/* 448 */           ServerEntityManager.LOGGER.warn("Entity {} wasn't found in section {} (moving to {})", new Object[] { this.entity, ChunkSectionPos.from(this.sectionPos), Long.valueOf(l) });
/*     */         }
/*     */         
/* 451 */         this.manager.entityLeftSection(this.sectionPos, this.section);
/* 452 */         EntityTrackingSection<T> entityTrackingSection = this.manager.cache.getTrackingSection(l);
/* 453 */         entityTrackingSection.add((EntityLike)this.entity);
/* 454 */         this.section = entityTrackingSection;
/* 455 */         this.sectionPos = l;
/* 456 */         updateLoadStatus(entityTrackingStatus, entityTrackingSection.getStatus());
/*     */       } 
/*     */     }
/*     */     
/*     */     private void updateLoadStatus(EntityTrackingStatus oldStatus, EntityTrackingStatus newStatus) {
/* 461 */       EntityTrackingStatus entityTrackingStatus = ServerEntityManager.getNeededLoadStatus(this.entity, oldStatus);
/* 462 */       EntityTrackingStatus entityTrackingStatus2 = ServerEntityManager.getNeededLoadStatus(this.entity, newStatus);
/* 463 */       if (entityTrackingStatus == entityTrackingStatus2) {
/* 464 */         if (entityTrackingStatus2.shouldTrack())
/* 465 */           this.manager.handler.updateLoadStatus(this.entity); 
/*     */         return;
/*     */       } 
/* 468 */       boolean bl = entityTrackingStatus.shouldTrack();
/* 469 */       boolean bl2 = entityTrackingStatus2.shouldTrack();
/* 470 */       if (bl && !bl2) {
/* 471 */         this.manager.stopTracking(this.entity);
/* 472 */       } else if (!bl && bl2) {
/* 473 */         this.manager.startTracking(this.entity);
/*     */       } 
/*     */       
/* 476 */       boolean bl3 = entityTrackingStatus.shouldTick();
/* 477 */       boolean bl4 = entityTrackingStatus2.shouldTick();
/* 478 */       if (bl3 && !bl4) {
/* 479 */         this.manager.stopTicking(this.entity);
/* 480 */       } else if (!bl3 && bl4) {
/* 481 */         this.manager.startTicking(this.entity);
/*     */       } 
/*     */       
/* 484 */       if (bl2) {
/* 485 */         this.manager.handler.updateLoadStatus(this.entity);
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void remove(Entity.RemovalReason reason) {
/* 492 */       if (!this.section.remove((EntityLike)this.entity)) {
/* 493 */         ServerEntityManager.LOGGER.warn("Entity {} wasn't found in section {} (destroying due to {})", new Object[] { this.entity, ChunkSectionPos.from(this.sectionPos), reason });
/*     */       }
/*     */       
/* 496 */       EntityTrackingStatus entityTrackingStatus = ServerEntityManager.getNeededLoadStatus(this.entity, this.section.getStatus());
/* 497 */       if (entityTrackingStatus.shouldTick()) {
/* 498 */         this.manager.stopTicking(this.entity);
/*     */       }
/*     */       
/* 501 */       if (entityTrackingStatus.shouldTrack()) {
/* 502 */         this.manager.stopTracking(this.entity);
/*     */       }
/*     */       
/* 505 */       if (reason.shouldDestroy()) {
/* 506 */         this.manager.handler.destroy(this.entity);
/*     */       }
/*     */       
/* 509 */       this.manager.entityUuids.remove(this.entity.getUuid());
/* 510 */       this.entity.setChangeListener(NONE);
/* 511 */       this.manager.entityLeftSection(this.sectionPos, this.section); } } @Debug
/* 512 */   public int getIndexSize() { return this.index.size(); }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\world\ServerEntityManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */