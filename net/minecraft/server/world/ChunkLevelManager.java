/*     */ package net.minecraft.server.world;
/*     */ 
/*     */ import com.mojang.logging.LogUtils;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ByteMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ByteMaps;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2IntMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2IntMaps;
/*     */ import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.longs.LongConsumer;
/*     */ import it.unimi.dsi.fastutil.longs.LongIterator;
/*     */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.longs.LongSet;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectSet;
/*     */ import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.Executor;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.util.TriState;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.thread.TaskExecutor;
/*     */ import net.minecraft.world.SpawnHelper;
/*     */ import net.minecraft.world.chunk.WorldChunk;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public abstract class ChunkLevelManager
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   static final int NEARBY_PLAYER_TICKET_LEVEL = ChunkLevels.getLevelFromType(ChunkLevelType.ENTITY_TICKING);
/*     */   final Long2ObjectMap<ObjectSet<ServerPlayerEntity>> playersByChunkPos;
/*     */   private final TicketDistanceLevelPropagator ticketDistanceLevelPropagator;
/*     */   private final SimulationDistanceLevelPropagator simulationDistanceLevelPropagator;
/*     */   final ChunkTicketManager ticketManager;
/*     */   private final DistanceFromNearestPlayerTracker distanceFromNearestPlayerTracker;
/*     */   private final NearbyChunkTicketUpdater nearbyChunkTicketUpdater;
/*     */   protected final Set<ChunkHolder> chunkHoldersWithPendingUpdates;
/*     */   final ThrottledChunkTaskScheduler scheduler;
/*     */   final LongSet freshPlayerTicketPositions;
/*     */   final Executor mainThreadExecutor;
/*     */   private int simulationDistance;
/*     */   
/*     */   protected ChunkLevelManager(ChunkTicketManager ticketManager, Executor executor, Executor mainThreadExecutor) {
/*  50 */     this.playersByChunkPos = (Long2ObjectMap<ObjectSet<ServerPlayerEntity>>)new Long2ObjectOpenHashMap(); this.distanceFromNearestPlayerTracker = new DistanceFromNearestPlayerTracker(this, 8); this.nearbyChunkTicketUpdater = new NearbyChunkTicketUpdater(this, 32); this.chunkHoldersWithPendingUpdates = (Set<ChunkHolder>)new ReferenceOpenHashSet(); this.freshPlayerTicketPositions = (LongSet)new LongOpenHashSet(); this.simulationDistance = 10; this.ticketManager = ticketManager;
/*  51 */     this.ticketDistanceLevelPropagator = new TicketDistanceLevelPropagator(this, ticketManager);
/*  52 */     this.simulationDistanceLevelPropagator = new SimulationDistanceLevelPropagator(ticketManager);
/*  53 */     TaskExecutor<Runnable> taskExecutor = TaskExecutor.of("player ticket throttler", mainThreadExecutor);
/*  54 */     this.scheduler = new ThrottledChunkTaskScheduler(taskExecutor, executor, 4);
/*  55 */     this.mainThreadExecutor = mainThreadExecutor;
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
/*     */   public boolean update(ServerChunkLoadingManager chunkLoadingManager) {
/*  75 */     this.distanceFromNearestPlayerTracker.updateLevels();
/*  76 */     this.simulationDistanceLevelPropagator.updateLevels();
/*  77 */     this.nearbyChunkTicketUpdater.updateLevels();
/*  78 */     int i = Integer.MAX_VALUE - this.ticketDistanceLevelPropagator.update(2147483647);
/*  79 */     boolean bl = (i != 0);
/*  80 */     if (bl);
/*     */ 
/*     */     
/*  83 */     if (!this.chunkHoldersWithPendingUpdates.isEmpty()) {
/*  84 */       for (ChunkHolder chunkHolder : this.chunkHoldersWithPendingUpdates) {
/*  85 */         chunkHolder.updateStatus(chunkLoadingManager);
/*     */       }
/*     */       
/*  88 */       for (ChunkHolder chunkHolder : this.chunkHoldersWithPendingUpdates) {
/*  89 */         chunkHolder.updateFutures(chunkLoadingManager, this.mainThreadExecutor);
/*     */       }
/*     */       
/*  92 */       this.chunkHoldersWithPendingUpdates.clear();
/*  93 */       return true;
/*     */     } 
/*  95 */     if (!this.freshPlayerTicketPositions.isEmpty()) {
/*  96 */       LongIterator longIterator = this.freshPlayerTicketPositions.iterator();
/*     */       
/*  98 */       while (longIterator.hasNext()) {
/*  99 */         long l = longIterator.nextLong();
/* 100 */         if (this.ticketManager.getTickets(l).stream().anyMatch(ticket -> (ticket.getType() == ChunkTicketType.PLAYER_LOADING))) {
/* 101 */           ChunkHolder chunkHolder2 = chunkLoadingManager.getCurrentChunkHolder(l);
/* 102 */           if (chunkHolder2 == null) {
/* 103 */             throw new IllegalStateException();
/*     */           }
/*     */           
/* 106 */           CompletableFuture<OptionalChunk<WorldChunk>> completableFuture = chunkHolder2.getEntityTickingFuture();
/* 107 */           completableFuture.thenAccept(optionalChunk -> this.mainThreadExecutor.execute(()));
/*     */         } 
/*     */       } 
/*     */       
/* 111 */       this.freshPlayerTicketPositions.clear();
/*     */     } 
/*     */     
/* 114 */     return bl;
/*     */   }
/*     */ 
/*     */   
/*     */   public void handleChunkEnter(ChunkSectionPos pos, ServerPlayerEntity player) {
/* 119 */     ChunkPos chunkPos = pos.toChunkPos();
/* 120 */     long l = chunkPos.toLong();
/*     */     
/* 122 */     ((ObjectSet)this.playersByChunkPos.computeIfAbsent(l, sectionPos -> new ObjectOpenHashSet())).add(player);
/*     */     
/* 124 */     this.distanceFromNearestPlayerTracker.updateLevel(l, 0, true);
/* 125 */     this.nearbyChunkTicketUpdater.updateLevel(l, 0, true);
/* 126 */     this.ticketManager.addTicket(new ChunkTicket(ChunkTicketType.PLAYER_SIMULATION, getPlayerSimulationLevel()), chunkPos);
/*     */   }
/*     */   
/*     */   public void handleChunkLeave(ChunkSectionPos pos, ServerPlayerEntity player) {
/* 130 */     ChunkPos chunkPos = pos.toChunkPos();
/* 131 */     long l = chunkPos.toLong();
/* 132 */     ObjectSet<ServerPlayerEntity> objectSet = (ObjectSet<ServerPlayerEntity>)this.playersByChunkPos.get(l);
/* 133 */     objectSet.remove(player);
/* 134 */     if (objectSet.isEmpty()) {
/* 135 */       this.playersByChunkPos.remove(l);
/* 136 */       this.distanceFromNearestPlayerTracker.updateLevel(l, 2147483647, false);
/* 137 */       this.nearbyChunkTicketUpdater.updateLevel(l, 2147483647, false);
/* 138 */       this.ticketManager.removeTicket(new ChunkTicket(ChunkTicketType.PLAYER_SIMULATION, getPlayerSimulationLevel()), chunkPos);
/*     */     } 
/*     */   }
/*     */   
/*     */   private int getPlayerSimulationLevel() {
/* 143 */     return Math.max(0, ChunkLevels.getLevelFromType(ChunkLevelType.ENTITY_TICKING) - this.simulationDistance);
/*     */   }
/*     */   
/*     */   public boolean shouldTickEntities(long chunkPos) {
/* 147 */     return ChunkLevels.shouldTickEntities(this.simulationDistanceLevelPropagator.getLevel(chunkPos));
/*     */   }
/*     */   
/*     */   public boolean shouldTickBlocks(long chunkPos) {
/* 151 */     return ChunkLevels.shouldTickBlocks(this.simulationDistanceLevelPropagator.getLevel(chunkPos));
/*     */   }
/*     */   
/*     */   public int getLevel(long pos, boolean forSimulation) {
/* 155 */     return forSimulation ? this.simulationDistanceLevelPropagator.getLevel(pos) : this.ticketDistanceLevelPropagator.getLevel(pos);
/*     */   }
/*     */   
/*     */   protected void setWatchDistance(int viewDistance) {
/* 159 */     this.nearbyChunkTicketUpdater.setWatchDistance(viewDistance);
/*     */   }
/*     */   
/*     */   public void setSimulationDistance(int simulationDistance) {
/* 163 */     if (simulationDistance != this.simulationDistance) {
/* 164 */       this.simulationDistance = simulationDistance;
/* 165 */       this.ticketManager.updateLevel(getPlayerSimulationLevel(), ChunkTicketType.PLAYER_SIMULATION);
/*     */     } 
/*     */   }
/*     */   
/*     */   public int getTickedChunkCount() {
/* 170 */     this.distanceFromNearestPlayerTracker.updateLevels();
/* 171 */     return this.distanceFromNearestPlayerTracker.distanceFromNearestPlayer.size();
/*     */   }
/*     */   
/*     */   public TriState shouldTick(long chunkPos) {
/* 175 */     this.distanceFromNearestPlayerTracker.updateLevels();
/* 176 */     int i = this.distanceFromNearestPlayerTracker.getLevel(chunkPos);
/* 177 */     if (i <= SpawnHelper.field_56560) {
/* 178 */       return TriState.TRUE;
/*     */     }
/* 180 */     return (i > 8) ? TriState.FALSE : TriState.DEFAULT;
/*     */   }
/*     */ 
/*     */   
/*     */   public void forEachBlockTickingChunk(LongConsumer chunkPosConsumer) {
/* 185 */     for (ObjectIterator<Long2ByteMap.Entry> objectIterator = Long2ByteMaps.fastIterable(this.simulationDistanceLevelPropagator.levels).iterator(); objectIterator.hasNext(); ) { Long2ByteMap.Entry entry = objectIterator.next();
/* 186 */       byte b = entry.getByteValue();
/* 187 */       long l = entry.getLongKey();
/* 188 */       if (ChunkLevels.shouldTickEntities(b)) {
/* 189 */         chunkPosConsumer.accept(l);
/*     */       } }
/*     */   
/*     */   }
/*     */   
/*     */   public LongIterator iterateChunkPosToTick() {
/* 195 */     this.distanceFromNearestPlayerTracker.updateLevels();
/* 196 */     return this.distanceFromNearestPlayerTracker.distanceFromNearestPlayer.keySet().iterator();
/*     */   }
/*     */   
/*     */   public String toDumpString() {
/* 200 */     return this.scheduler.toDumpString();
/*     */   }
/*     */   
/*     */   public boolean shouldDelayShutdown() {
/* 204 */     return this.ticketManager.hasTickets();
/*     */   } protected abstract boolean isUnloaded(long paramLong);
/*     */   @Nullable
/*     */   protected abstract ChunkHolder getChunkHolder(long paramLong);
/*     */   @Nullable
/*     */   protected abstract ChunkHolder setLevel(long paramLong, int paramInt1, @Nullable ChunkHolder paramChunkHolder, int paramInt2);
/*     */   private class DistanceFromNearestPlayerTracker extends ChunkPosDistanceLevelPropagator { protected final Long2ByteMap distanceFromNearestPlayer;
/*     */     protected DistanceFromNearestPlayerTracker(ChunkLevelManager chunkLevelManager, int maxDistance) {
/* 212 */       super(maxDistance + 2, 16, 256); this.distanceFromNearestPlayer = (Long2ByteMap)new Long2ByteOpenHashMap();
/* 213 */       this.maxDistance = maxDistance;
/* 214 */       this.distanceFromNearestPlayer.defaultReturnValue((byte)(maxDistance + 2));
/*     */     }
/*     */     protected final int maxDistance;
/*     */     
/*     */     protected int getLevel(long id) {
/* 219 */       return this.distanceFromNearestPlayer.get(id);
/*     */     }
/*     */ 
/*     */     
/*     */     protected void setLevel(long id, int level) {
/*     */       byte b;
/* 225 */       if (level > this.maxDistance) {
/* 226 */         b = this.distanceFromNearestPlayer.remove(id);
/*     */       } else {
/* 228 */         b = this.distanceFromNearestPlayer.put(id, (byte)level);
/*     */       } 
/*     */       
/* 231 */       onDistanceChange(id, b, level);
/*     */     }
/*     */ 
/*     */     
/*     */     protected void onDistanceChange(long pos, int oldDistance, int distance) {}
/*     */ 
/*     */     
/*     */     protected int getInitialLevel(long id) {
/* 239 */       return isPlayerInChunk(id) ? 0 : Integer.MAX_VALUE;
/*     */     }
/*     */     
/*     */     private boolean isPlayerInChunk(long chunkPos) {
/* 243 */       ObjectSet<ServerPlayerEntity> objectSet = (ObjectSet<ServerPlayerEntity>)this.field_17462.playersByChunkPos.get(chunkPos);
/* 244 */       return (objectSet != null && !objectSet.isEmpty());
/*     */     }
/*     */     
/*     */     public void updateLevels() {
/* 248 */       applyPendingUpdates(2147483647);
/*     */     } }
/*     */ 
/*     */   
/*     */   private class NearbyChunkTicketUpdater extends DistanceFromNearestPlayerTracker {
/*     */     private int watchDistance;
/*     */     private final Long2IntMap distances;
/*     */     private final LongSet positionsAffected;
/*     */     
/*     */     protected NearbyChunkTicketUpdater(ChunkLevelManager chunkLevelManager, int i) {
/* 258 */       super(chunkLevelManager, i); this.distances = Long2IntMaps.synchronize((Long2IntMap)new Long2IntOpenHashMap()); this.positionsAffected = (LongSet)new LongOpenHashSet();
/* 259 */       this.watchDistance = 0;
/* 260 */       this.distances.defaultReturnValue(i + 2);
/*     */     }
/*     */ 
/*     */     
/*     */     protected void onDistanceChange(long pos, int oldDistance, int distance) {
/* 265 */       this.positionsAffected.add(pos);
/*     */     }
/*     */     
/*     */     public void setWatchDistance(int watchDistance) {
/* 269 */       for (ObjectIterator<Long2ByteMap.Entry> objectIterator = this.distanceFromNearestPlayer.long2ByteEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ByteMap.Entry entry = objectIterator.next();
/* 270 */         byte b = entry.getByteValue();
/* 271 */         long l = entry.getLongKey();
/* 272 */         updateTicket(l, b, isWithinViewDistance(b), (b <= watchDistance)); }
/*     */ 
/*     */       
/* 275 */       this.watchDistance = watchDistance;
/*     */     }
/*     */     
/*     */     private void updateTicket(long pos, int distance, boolean oldWithinViewDistance, boolean withinViewDistance) {
/* 279 */       if (oldWithinViewDistance != withinViewDistance) {
/* 280 */         ChunkTicket chunkTicket = new ChunkTicket(ChunkTicketType.PLAYER_LOADING, ChunkLevelManager.NEARBY_PLAYER_TICKET_LEVEL);
/* 281 */         if (withinViewDistance) {
/* 282 */           this.field_17463.scheduler.add(() -> this.field_17463.mainThreadExecutor.execute(()), pos, () -> i);
/*     */ 
/*     */ 
/*     */         
/*     */         }
/*     */         else {
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 292 */           this.field_17463.scheduler.remove(pos, () -> this.field_17463.mainThreadExecutor.execute(()), true);
/*     */         } 
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public void updateLevels() {
/* 299 */       super.updateLevels();
/* 300 */       if (!this.positionsAffected.isEmpty()) {
/* 301 */         LongIterator longIterator = this.positionsAffected.iterator();
/*     */         
/* 303 */         while (longIterator.hasNext()) {
/* 304 */           long l = longIterator.nextLong();
/* 305 */           int i = this.distances.get(l);
/* 306 */           int j = getLevel(l);
/* 307 */           if (i != j) {
/* 308 */             this.field_17463.scheduler.updateLevel(new ChunkPos(l), () -> this.distances.get(l), j, level -> {
/*     */                   if (level >= this.distances.defaultReturnValue()) {
/*     */                     this.distances.remove(l);
/*     */                   } else {
/*     */                     this.distances.put(l, level);
/*     */                   } 
/*     */                 });
/* 315 */             updateTicket(l, j, isWithinViewDistance(i), isWithinViewDistance(j));
/*     */           } 
/*     */         } 
/*     */         
/* 319 */         this.positionsAffected.clear();
/*     */       } 
/*     */     }
/*     */     
/*     */     private boolean isWithinViewDistance(int distance) {
/* 324 */       return (distance <= this.watchDistance);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\world\ChunkLevelManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */