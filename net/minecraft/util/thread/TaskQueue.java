/*    */ package net.minecraft.util.thread;
/*    */ 
/*    */ import com.google.common.collect.Queues;
/*    */ import java.util.Locale;
/*    */ import java.util.Queue;
/*    */ import java.util.concurrent.atomic.AtomicInteger;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public interface TaskQueue<T extends Runnable> {
/*    */   @Nullable
/*    */   Runnable poll();
/*    */   
/*    */   boolean add(T paramT);
/*    */   
/*    */   boolean isEmpty();
/*    */   
/*    */   int getSize();
/*    */   
/*    */   public static final class Prioritized implements TaskQueue<PrioritizedTask> {
/*    */     private final Queue<Runnable>[] queue;
/*    */     private final AtomicInteger queueSize;
/*    */     
/*    */     public Prioritized(int priorityCount) {
/* 24 */       this.queueSize = new AtomicInteger(); this.queue = (Queue<Runnable>[])new Queue[priorityCount];
/*    */       
/* 26 */       for (int i = 0; i < priorityCount; i++) {
/* 27 */         this.queue[i] = Queues.newConcurrentLinkedQueue();
/*    */       }
/*    */     }
/*    */ 
/*    */     
/*    */     @Nullable
/*    */     public Runnable poll() {
/* 34 */       for (Queue<Runnable> queue : this.queue) {
/* 35 */         Runnable runnable = queue.poll();
/* 36 */         if (runnable != null) {
/* 37 */           this.queueSize.decrementAndGet();
/* 38 */           return runnable;
/*    */         } 
/*    */       } 
/*    */       
/* 42 */       return null;
/*    */     }
/*    */     
/*    */     public boolean add(TaskQueue.PrioritizedTask prioritizedTask) {
/* 46 */       int i = prioritizedTask.priority;
/* 47 */       if (i >= this.queue.length || i < 0)
/*    */       {
/*    */ 
/*    */ 
/*    */         
/* 52 */         throw new IndexOutOfBoundsException(String.format(Locale.ROOT, "Priority %d not supported. Expected range [0-%d]", new Object[] { Integer.valueOf(i), Integer.valueOf(this.queue.length - 1) })); } 
/*    */       this.queue[i].add(prioritizedTask);
/*    */       this.queueSize.incrementAndGet();
/*    */       return true;
/*    */     }
/*    */     public boolean isEmpty() {
/* 58 */       return (this.queueSize.get() == 0);
/*    */     }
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
/*    */     public int getSize()
/*    */     {
/* 99 */       return this.queueSize.get(); } } public static final class PrioritizedTask extends Record implements Runnable { final int priority; private final Runnable runnable; public PrioritizedTask(int priority, Runnable runnable) { this.priority = priority; this.runnable = runnable; } public void run() { this.runnable.run(); } public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/thread/TaskQueue$PrioritizedTask;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/util/thread/TaskQueue$PrioritizedTask; } public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/thread/TaskQueue$PrioritizedTask;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/util/thread/TaskQueue$PrioritizedTask; } public final boolean equals(Object object) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/thread/TaskQueue$PrioritizedTask;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/util/thread/TaskQueue$PrioritizedTask;
/* 99 */       //   0	8	1	object	Ljava/lang/Object; } public int priority() { return this.priority; } public Runnable runnable() { return this.runnable; } } public static final class Simple implements TaskQueue<Runnable> { public int getSize() { return this.queue.size(); }
/*    */ 
/*    */     
/*    */     private final Queue<Runnable> queue;
/*    */     
/*    */     public Simple(Queue<Runnable> queue) {
/*    */       this.queue = queue;
/*    */     }
/*    */     
/*    */     @Nullable
/*    */     public Runnable poll() {
/*    */       return this.queue.poll();
/*    */     }
/*    */     
/*    */     public boolean add(Runnable runnable) {
/*    */       return this.queue.add(runnable);
/*    */     }
/*    */     
/*    */     public boolean isEmpty() {
/*    */       return this.queue.isEmpty();
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\thread\TaskQueue.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */