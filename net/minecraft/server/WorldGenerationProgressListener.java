/*    */ package net.minecraft.server;
/*    */ 
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.world.chunk.ChunkStatus;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public interface WorldGenerationProgressListener {
/*    */   void start(ChunkPos paramChunkPos);
/*    */   
/*    */   void setChunkStatus(ChunkPos paramChunkPos, @Nullable ChunkStatus paramChunkStatus);
/*    */   
/*    */   void start();
/*    */   
/*    */   void stop();
/*    */   
/*    */   static int getStartRegionSize(int spawnChunkRadius) {
/* 17 */     return 2 * spawnChunkRadius + 1;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\WorldGenerationProgressListener.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */