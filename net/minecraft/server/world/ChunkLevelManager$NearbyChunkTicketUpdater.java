/*     */ package net.minecraft.server.world;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.longs.Long2ByteMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2IntMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2IntMaps;
/*     */ import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.longs.LongIterator;
/*     */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*     */ import it.unimi.dsi.fastutil.longs.LongSet;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class NearbyChunkTicketUpdater
/*     */   extends ChunkLevelManager.DistanceFromNearestPlayerTracker
/*     */ {
/*     */   private int watchDistance;
/*     */   private final Long2IntMap distances;
/*     */   private final LongSet positionsAffected;
/*     */   
/*     */   protected NearbyChunkTicketUpdater(ChunkLevelManager chunkLevelManager, int i) {
/* 258 */     super(chunkLevelManager, i); this.distances = Long2IntMaps.synchronize((Long2IntMap)new Long2IntOpenHashMap()); this.positionsAffected = (LongSet)new LongOpenHashSet();
/* 259 */     this.watchDistance = 0;
/* 260 */     this.distances.defaultReturnValue(i + 2);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onDistanceChange(long pos, int oldDistance, int distance) {
/* 265 */     this.positionsAffected.add(pos);
/*     */   }
/*     */   
/*     */   public void setWatchDistance(int watchDistance) {
/* 269 */     for (ObjectIterator<Long2ByteMap.Entry> objectIterator = this.distanceFromNearestPlayer.long2ByteEntrySet().iterator(); objectIterator.hasNext(); ) { Long2ByteMap.Entry entry = objectIterator.next();
/* 270 */       byte b = entry.getByteValue();
/* 271 */       long l = entry.getLongKey();
/* 272 */       updateTicket(l, b, isWithinViewDistance(b), (b <= watchDistance)); }
/*     */ 
/*     */     
/* 275 */     this.watchDistance = watchDistance;
/*     */   }
/*     */   
/*     */   private void updateTicket(long pos, int distance, boolean oldWithinViewDistance, boolean withinViewDistance) {
/* 279 */     if (oldWithinViewDistance != withinViewDistance) {
/* 280 */       ChunkTicket chunkTicket = new ChunkTicket(ChunkTicketType.PLAYER_LOADING, ChunkLevelManager.NEARBY_PLAYER_TICKET_LEVEL);
/* 281 */       if (withinViewDistance) {
/* 282 */         this.field_17463.scheduler.add(() -> this.field_17463.mainThreadExecutor.execute(()), pos, () -> i);
/*     */ 
/*     */ 
/*     */       
/*     */       }
/*     */       else {
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 292 */         this.field_17463.scheduler.remove(pos, () -> this.field_17463.mainThreadExecutor.execute(()), true);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLevels() {
/* 299 */     super.updateLevels();
/* 300 */     if (!this.positionsAffected.isEmpty()) {
/* 301 */       LongIterator longIterator = this.positionsAffected.iterator();
/*     */       
/* 303 */       while (longIterator.hasNext()) {
/* 304 */         long l = longIterator.nextLong();
/* 305 */         int i = this.distances.get(l);
/* 306 */         int j = getLevel(l);
/* 307 */         if (i != j) {
/* 308 */           this.field_17463.scheduler.updateLevel(new ChunkPos(l), () -> this.distances.get(l), j, level -> {
/*     */                 if (level >= this.distances.defaultReturnValue()) {
/*     */                   this.distances.remove(l);
/*     */                 } else {
/*     */                   this.distances.put(l, level);
/*     */                 } 
/*     */               });
/* 315 */           updateTicket(l, j, isWithinViewDistance(i), isWithinViewDistance(j));
/*     */         } 
/*     */       } 
/*     */       
/* 319 */       this.positionsAffected.clear();
/*     */     } 
/*     */   }
/*     */   
/*     */   private boolean isWithinViewDistance(int distance) {
/* 324 */     return (distance <= this.watchDistance);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\world\ChunkLevelManager$NearbyChunkTicketUpdater.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */