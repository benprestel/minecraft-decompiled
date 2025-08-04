/*    */ package net.minecraft.server.world;
/*    */ 
/*    */ import com.google.common.annotations.VisibleForTesting;
/*    */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*    */ import it.unimi.dsi.fastutil.longs.LongSet;
/*    */ import java.util.concurrent.Executor;
/*    */ import java.util.stream.Collectors;
/*    */ import net.minecraft.util.thread.TaskExecutor;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class ThrottledChunkTaskScheduler
/*    */   extends ChunkTaskScheduler {
/*    */   private final LongSet chunks;
/*    */   private final int maxConcurrentChunks;
/*    */   private final String name;
/*    */   
/*    */   public ThrottledChunkTaskScheduler(TaskExecutor<Runnable> executor, Executor dispatchExecutor, int maxConcurrentChunks) {
/* 18 */     super(executor, dispatchExecutor); this.chunks = (LongSet)new LongOpenHashSet();
/* 19 */     this.maxConcurrentChunks = maxConcurrentChunks;
/* 20 */     this.name = executor.getName();
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onRemove(long chunkPos) {
/* 25 */     this.chunks.remove(chunkPos);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   protected LevelPrioritizedQueue.Entry poll() {
/* 31 */     return (this.chunks.size() < this.maxConcurrentChunks) ? super.poll() : null;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void schedule(LevelPrioritizedQueue.Entry entry) {
/* 36 */     this.chunks.add(entry.chunkPos());
/* 37 */     super.schedule(entry);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   @VisibleForTesting
/*    */   public String toDumpString() {
/* 44 */     return this.name + "=[" + this.name + "], s=" + (String)this.chunks.longStream().<CharSequence>mapToObj(chunkPos -> "" + chunkPos + ":" + chunkPos).collect(Collectors.joining(","));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\world\ThrottledChunkTaskScheduler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */