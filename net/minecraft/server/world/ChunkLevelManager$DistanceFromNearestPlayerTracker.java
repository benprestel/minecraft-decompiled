/*     */ package net.minecraft.server.world;
/*     */ 
/*     */ import it.unimi.dsi.fastutil.longs.Long2ByteMap;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectSet;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class DistanceFromNearestPlayerTracker
/*     */   extends ChunkPosDistanceLevelPropagator
/*     */ {
/*     */   protected final Long2ByteMap distanceFromNearestPlayer;
/*     */   protected final int maxDistance;
/*     */   
/*     */   protected DistanceFromNearestPlayerTracker(ChunkLevelManager chunkLevelManager, int maxDistance) {
/* 212 */     super(maxDistance + 2, 16, 256); this.distanceFromNearestPlayer = (Long2ByteMap)new Long2ByteOpenHashMap();
/* 213 */     this.maxDistance = maxDistance;
/* 214 */     this.distanceFromNearestPlayer.defaultReturnValue((byte)(maxDistance + 2));
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getLevel(long id) {
/* 219 */     return this.distanceFromNearestPlayer.get(id);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void setLevel(long id, int level) {
/*     */     byte b;
/* 225 */     if (level > this.maxDistance) {
/* 226 */       b = this.distanceFromNearestPlayer.remove(id);
/*     */     } else {
/* 228 */       b = this.distanceFromNearestPlayer.put(id, (byte)level);
/*     */     } 
/*     */     
/* 231 */     onDistanceChange(id, b, level);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onDistanceChange(long pos, int oldDistance, int distance) {}
/*     */ 
/*     */   
/*     */   protected int getInitialLevel(long id) {
/* 239 */     return isPlayerInChunk(id) ? 0 : Integer.MAX_VALUE;
/*     */   }
/*     */   
/*     */   private boolean isPlayerInChunk(long chunkPos) {
/* 243 */     ObjectSet<ServerPlayerEntity> objectSet = (ObjectSet<ServerPlayerEntity>)this.field_17462.playersByChunkPos.get(chunkPos);
/* 244 */     return (objectSet != null && !objectSet.isEmpty());
/*     */   }
/*     */   
/*     */   public void updateLevels() {
/* 248 */     applyPendingUpdates(2147483647);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\world\ChunkLevelManager$DistanceFromNearestPlayerTracker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */