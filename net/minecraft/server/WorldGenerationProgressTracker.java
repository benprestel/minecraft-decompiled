/*    */ package net.minecraft.server;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
/*    */ import net.minecraft.server.world.ChunkLevels;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.world.chunk.ChunkStatus;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class WorldGenerationProgressTracker implements WorldGenerationProgressListener {
/*    */   private final WorldGenerationProgressLogger progressLogger;
/*    */   private final Long2ObjectOpenHashMap<ChunkStatus> chunkStatuses;
/*    */   private ChunkPos spawnPos;
/*    */   private final int centerSize;
/*    */   private final int radius;
/*    */   private final int size;
/*    */   private boolean running;
/*    */   
/*    */   private WorldGenerationProgressTracker(WorldGenerationProgressLogger progressLogger, int centerSize, int radius, int size) {
/* 19 */     this.chunkStatuses = new Long2ObjectOpenHashMap(); this.spawnPos = new ChunkPos(0, 0); this.progressLogger = progressLogger;
/* 20 */     this.centerSize = centerSize;
/* 21 */     this.radius = radius;
/* 22 */     this.size = size;
/*    */   }
/*    */   
/*    */   public static WorldGenerationProgressTracker create(int spawnChunkRadius) {
/* 26 */     return (spawnChunkRadius > 0) ? forSpawnChunks(spawnChunkRadius + 1) : noSpawnChunks();
/*    */   }
/*    */   
/*    */   public static WorldGenerationProgressTracker forSpawnChunks(int spawnChunkRadius) {
/* 30 */     WorldGenerationProgressLogger worldGenerationProgressLogger = WorldGenerationProgressLogger.forSpawnChunks(spawnChunkRadius);
/* 31 */     int i = WorldGenerationProgressListener.getStartRegionSize(spawnChunkRadius);
/* 32 */     int j = spawnChunkRadius + ChunkLevels.FULL_GENERATION_REQUIRED_LEVEL;
/* 33 */     int k = WorldGenerationProgressListener.getStartRegionSize(j);
/* 34 */     return new WorldGenerationProgressTracker(worldGenerationProgressLogger, i, j, k);
/*    */   }
/*    */   
/*    */   public static WorldGenerationProgressTracker noSpawnChunks() {
/* 38 */     return new WorldGenerationProgressTracker(WorldGenerationProgressLogger.noSpawnChunks(), 0, 0, 0);
/*    */   }
/*    */ 
/*    */   
/*    */   public void start(ChunkPos spawnPos) {
/* 43 */     if (!this.running)
/* 44 */       return;  this.progressLogger.start(spawnPos);
/* 45 */     this.spawnPos = spawnPos;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setChunkStatus(ChunkPos pos, @Nullable ChunkStatus status) {
/* 51 */     if (!this.running)
/* 52 */       return;  this.progressLogger.setChunkStatus(pos, status);
/* 53 */     if (status == null) {
/* 54 */       this.chunkStatuses.remove(pos.toLong());
/*    */     } else {
/* 56 */       this.chunkStatuses.put(pos.toLong(), status);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void start() {
/* 63 */     this.running = true;
/* 64 */     this.chunkStatuses.clear();
/* 65 */     this.progressLogger.start();
/*    */   }
/*    */ 
/*    */   
/*    */   public void stop() {
/* 70 */     this.running = false;
/* 71 */     this.progressLogger.stop();
/*    */   }
/*    */   
/*    */   public int getCenterSize() {
/* 75 */     return this.centerSize;
/*    */   }
/*    */   
/*    */   public int getSize() {
/* 79 */     return this.size;
/*    */   }
/*    */   
/*    */   public int getProgressPercentage() {
/* 83 */     return this.progressLogger.getProgressPercentage();
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public ChunkStatus getChunkStatus(int x, int z) {
/* 88 */     return (ChunkStatus)this.chunkStatuses.get(ChunkPos.toLong(x + this.spawnPos.x - this.radius, z + this.spawnPos.z - this.radius));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\WorldGenerationProgressTracker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */