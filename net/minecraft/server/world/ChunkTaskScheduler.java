/*    */ package net.minecraft.server.world;
/*    */ 
/*    */ import com.mojang.logging.LogUtils;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import java.util.concurrent.Executor;
/*    */ import java.util.function.IntConsumer;
/*    */ import java.util.function.IntSupplier;
/*    */ import net.minecraft.util.Unit;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.util.thread.PrioritizedConsecutiveExecutor;
/*    */ import net.minecraft.util.thread.TaskExecutor;
/*    */ import net.minecraft.util.thread.TaskQueue;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class ChunkTaskScheduler implements ChunkHolder.LevelUpdateListener, AutoCloseable {
/*    */   public static final int LEVELS = 4;
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   private final LevelPrioritizedQueue queue;
/*    */   private final TaskExecutor<Runnable> executor;
/*    */   private final PrioritizedConsecutiveExecutor dispatcher;
/*    */   protected boolean pollOnUpdate;
/*    */   
/*    */   public ChunkTaskScheduler(TaskExecutor<Runnable> executor, Executor dispatchExecutor) {
/* 25 */     this.queue = new LevelPrioritizedQueue(executor.getName() + "_queue");
/* 26 */     this.executor = executor;
/* 27 */     this.dispatcher = new PrioritizedConsecutiveExecutor(4, dispatchExecutor, "dispatcher");
/* 28 */     this.pollOnUpdate = true;
/*    */   }
/*    */   
/*    */   public boolean shouldDelayShutdown() {
/* 32 */     return (this.dispatcher.hasQueuedTasks() || this.queue.hasQueuedElement());
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateLevel(ChunkPos pos, IntSupplier levelGetter, int targetLevel, IntConsumer levelSetter) {
/* 37 */     this.dispatcher.send((Runnable)new TaskQueue.PrioritizedTask(0, () -> {
/*    */             int j = intSupplier.getAsInt();
/*    */             this.queue.updateLevel(j, chunkPos, i);
/*    */             intConsumer.accept(i);
/*    */           }));
/*    */   }
/*    */   
/*    */   public void remove(long pos, Runnable callback, boolean removeElement) {
/* 45 */     this.dispatcher.send((Runnable)new TaskQueue.PrioritizedTask(1, () -> {
/*    */             this.queue.remove(l, bl);
/*    */             onRemove(l);
/*    */             if (this.pollOnUpdate) {
/*    */               this.pollOnUpdate = false;
/*    */               pollTask();
/*    */             } 
/*    */             runnable.run();
/*    */           }));
/*    */   }
/*    */ 
/*    */   
/*    */   public void add(Runnable runnable, long pos, IntSupplier levelGetter) {
/* 58 */     this.dispatcher.send((Runnable)new TaskQueue.PrioritizedTask(2, () -> {
/*    */             int i = intSupplier.getAsInt();
/*    */             this.queue.add(runnable, l, i);
/*    */             if (this.pollOnUpdate) {
/*    */               this.pollOnUpdate = false;
/*    */               pollTask();
/*    */             } 
/*    */           }));
/*    */   }
/*    */   
/*    */   protected void pollTask() {
/* 69 */     this.dispatcher.send((Runnable)new TaskQueue.PrioritizedTask(3, () -> {
/*    */             LevelPrioritizedQueue.Entry entry = poll();
/*    */             if (entry == null) {
/*    */               this.pollOnUpdate = true;
/*    */             } else {
/*    */               schedule(entry);
/*    */             } 
/*    */           }));
/*    */   }
/*    */   
/*    */   protected void schedule(LevelPrioritizedQueue.Entry entry) {
/* 80 */     CompletableFuture.allOf((CompletableFuture<?>[])entry.tasks().stream().map(runnable -> this.executor.executeAsync(()))
/*    */ 
/*    */         
/* 83 */         .toArray(i -> new CompletableFuture[i])).thenAccept(v -> pollTask());
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onRemove(long chunkPos) {}
/*    */   
/*    */   @Nullable
/*    */   protected LevelPrioritizedQueue.Entry poll() {
/* 91 */     return this.queue.poll();
/*    */   }
/*    */   
/*    */   public void close() {
/* 95 */     this.executor.close();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\world\ChunkTaskScheduler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */