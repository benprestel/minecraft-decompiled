/*    */ package net.minecraft.util.thread;
/*    */ 
/*    */ import com.google.common.collect.Queues;
/*    */ import java.util.Locale;
/*    */ import java.util.Queue;
/*    */ import java.util.concurrent.atomic.AtomicInteger;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class Prioritized
/*    */   implements TaskQueue<TaskQueue.PrioritizedTask>
/*    */ {
/*    */   private final Queue<Runnable>[] queue;
/*    */   private final AtomicInteger queueSize;
/*    */   
/*    */   public Prioritized(int priorityCount) {
/* 24 */     this.queueSize = new AtomicInteger(); this.queue = (Queue<Runnable>[])new Queue[priorityCount];
/*    */     
/* 26 */     for (int i = 0; i < priorityCount; i++) {
/* 27 */       this.queue[i] = Queues.newConcurrentLinkedQueue();
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public Runnable poll() {
/* 34 */     for (Queue<Runnable> queue : this.queue) {
/* 35 */       Runnable runnable = queue.poll();
/* 36 */       if (runnable != null) {
/* 37 */         this.queueSize.decrementAndGet();
/* 38 */         return runnable;
/*    */       } 
/*    */     } 
/*    */     
/* 42 */     return null;
/*    */   }
/*    */   
/*    */   public boolean add(TaskQueue.PrioritizedTask prioritizedTask) {
/* 46 */     int i = prioritizedTask.priority;
/* 47 */     if (i >= this.queue.length || i < 0)
/*    */     {
/*    */ 
/*    */ 
/*    */       
/* 52 */       throw new IndexOutOfBoundsException(String.format(Locale.ROOT, "Priority %d not supported. Expected range [0-%d]", new Object[] { Integer.valueOf(i), Integer.valueOf(this.queue.length - 1) })); } 
/*    */     this.queue[i].add(prioritizedTask);
/*    */     this.queueSize.incrementAndGet();
/*    */     return true;
/*    */   }
/*    */   public boolean isEmpty() {
/* 58 */     return (this.queueSize.get() == 0);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int getSize() {
/* 99 */     return this.queueSize.get();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\thread\TaskQueue$Prioritized.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */