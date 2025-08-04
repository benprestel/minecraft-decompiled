/*    */ package net.minecraft.server;
/*    */ 
/*    */ import java.util.Objects;
/*    */ import java.util.concurrent.Executor;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.util.thread.SimpleConsecutiveExecutor;
/*    */ import net.minecraft.world.chunk.ChunkStatus;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class QueueingWorldGenerationProgressListener
/*    */   implements WorldGenerationProgressListener {
/*    */   private final WorldGenerationProgressListener progressListener;
/*    */   
/*    */   private QueueingWorldGenerationProgressListener(WorldGenerationProgressListener progressListener, Executor executor) {
/* 15 */     this.progressListener = progressListener;
/* 16 */     this.executor = new SimpleConsecutiveExecutor(executor, "progressListener");
/*    */   }
/*    */   private final SimpleConsecutiveExecutor executor; private boolean running;
/*    */   public static QueueingWorldGenerationProgressListener create(WorldGenerationProgressListener progressListener, Executor executor) {
/* 20 */     QueueingWorldGenerationProgressListener queueingWorldGenerationProgressListener = new QueueingWorldGenerationProgressListener(progressListener, executor);
/* 21 */     queueingWorldGenerationProgressListener.start();
/* 22 */     return queueingWorldGenerationProgressListener;
/*    */   }
/*    */ 
/*    */   
/*    */   public void start(ChunkPos spawnPos) {
/* 27 */     this.executor.send(() -> this.progressListener.start(chunkPos));
/*    */   }
/*    */ 
/*    */   
/*    */   public void setChunkStatus(ChunkPos pos, @Nullable ChunkStatus status) {
/* 32 */     if (this.running) {
/* 33 */       this.executor.send(() -> this.progressListener.setChunkStatus(chunkPos, chunkStatus));
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public void start() {
/* 39 */     this.running = true;
/* 40 */     Objects.requireNonNull(this.progressListener); this.executor.send(this.progressListener::start);
/*    */   }
/*    */ 
/*    */   
/*    */   public void stop() {
/* 45 */     this.running = false;
/* 46 */     Objects.requireNonNull(this.progressListener); this.executor.send(this.progressListener::stop);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\QueueingWorldGenerationProgressListener.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */