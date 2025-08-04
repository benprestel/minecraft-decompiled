/*    */ package net.minecraft.server;
/*    */ 
/*    */ import com.mojang.logging.LogUtils;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.Util;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.world.chunk.ChunkStatus;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class WorldGenerationProgressLogger implements WorldGenerationProgressListener {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   private final int totalCount;
/*    */   private int generatedCount;
/*    */   private long startTime;
/*    */   private long nextMessageTime;
/*    */   
/*    */   private WorldGenerationProgressLogger(int radius) {
/* 20 */     this.nextMessageTime = Long.MAX_VALUE; this.totalCount = radius;
/*    */   }
/*    */   
/*    */   public static WorldGenerationProgressLogger create(int spawnChunkRadius) {
/* 24 */     return (spawnChunkRadius > 0) ? forSpawnChunks(spawnChunkRadius + 1) : noSpawnChunks();
/*    */   }
/*    */   
/*    */   public static WorldGenerationProgressLogger forSpawnChunks(int spawnChunkRadius) {
/* 28 */     int i = WorldGenerationProgressListener.getStartRegionSize(spawnChunkRadius);
/* 29 */     return new WorldGenerationProgressLogger(i * i);
/*    */   }
/*    */   
/*    */   public static WorldGenerationProgressLogger noSpawnChunks() {
/* 33 */     return new WorldGenerationProgressLogger(0);
/*    */   }
/*    */ 
/*    */   
/*    */   public void start(ChunkPos spawnPos) {
/* 38 */     this.nextMessageTime = Util.getMeasuringTimeMs();
/* 39 */     this.startTime = this.nextMessageTime;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setChunkStatus(ChunkPos pos, @Nullable ChunkStatus status) {
/* 44 */     if (status == ChunkStatus.FULL) {
/* 45 */       this.generatedCount++;
/*    */     }
/*    */     
/* 48 */     int i = getProgressPercentage();
/* 49 */     if (Util.getMeasuringTimeMs() > this.nextMessageTime) {
/* 50 */       this.nextMessageTime += 500L;
/* 51 */       LOGGER.info(Text.translatable("menu.preparingSpawn", new Object[] { Integer.valueOf(MathHelper.clamp(i, 0, 100)) }).getString());
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void start() {}
/*    */ 
/*    */   
/*    */   public void stop() {
/* 61 */     LOGGER.info("Time elapsed: {} ms", Long.valueOf(Util.getMeasuringTimeMs() - this.startTime));
/* 62 */     this.nextMessageTime = Long.MAX_VALUE;
/*    */   }
/*    */   
/*    */   public int getProgressPercentage() {
/* 66 */     return (this.totalCount == 0) ? 100 : MathHelper.floor(this.generatedCount * 100.0F / this.totalCount);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\WorldGenerationProgressLogger.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */