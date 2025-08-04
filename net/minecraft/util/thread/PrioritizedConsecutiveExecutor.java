/*    */ package net.minecraft.util.thread;
/*    */ 
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import java.util.concurrent.Executor;
/*    */ import java.util.function.Consumer;
/*    */ 
/*    */ public class PrioritizedConsecutiveExecutor extends ConsecutiveExecutor<TaskQueue.PrioritizedTask> {
/*    */   public PrioritizedConsecutiveExecutor(int priorityCount, Executor executor, String name) {
/*  9 */     super(new TaskQueue.Prioritized(priorityCount), executor, name);
/* 10 */     ExecutorSampling.INSTANCE.add(this);
/*    */   }
/*    */   
/*    */   public TaskQueue.PrioritizedTask createTask(Runnable runnable) {
/* 14 */     return new TaskQueue.PrioritizedTask(0, runnable);
/*    */   }
/*    */   
/*    */   public <Source> CompletableFuture<Source> executeAsync(int priority, Consumer<CompletableFuture<Source>> future) {
/* 18 */     CompletableFuture<Source> completableFuture = new CompletableFuture<>();
/* 19 */     send(new TaskQueue.PrioritizedTask(priority, () -> consumer.accept(completableFuture)));
/* 20 */     return completableFuture;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\thread\PrioritizedConsecutiveExecutor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */