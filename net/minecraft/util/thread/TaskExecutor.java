/*    */ package net.minecraft.util.thread;
/*    */ 
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import java.util.concurrent.Executor;
/*    */ import java.util.function.Consumer;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface TaskExecutor<R extends Runnable>
/*    */   extends AutoCloseable
/*    */ {
/*    */   default void close() {}
/*    */   
/*    */   default <Source> CompletableFuture<Source> executeAsync(Consumer<CompletableFuture<Source>> future) {
/* 18 */     CompletableFuture<Source> completableFuture = new CompletableFuture<>();
/* 19 */     send(createTask(() -> consumer.accept(completableFuture)));
/* 20 */     return completableFuture;
/*    */   }
/*    */   
/*    */   static TaskExecutor<Runnable> of(String name, Executor executor) {
/* 24 */     return new TaskExecutor<Runnable>(name, executor)
/*    */       {
/*    */         public String getName() {
/* 27 */           return this.field_54078;
/*    */         }
/*    */ 
/*    */         
/*    */         public void send(Runnable runnable) {
/* 32 */           this.field_54079.execute(runnable);
/*    */         }
/*    */ 
/*    */         
/*    */         public Runnable createTask(Runnable runnable) {
/* 37 */           return runnable;
/*    */         }
/*    */         
/*    */         public String toString() {
/* 41 */           return this.field_54078;
/*    */         }
/*    */       };
/*    */   }
/*    */   
/*    */   String getName();
/*    */   
/*    */   void send(R paramR);
/*    */   
/*    */   R createTask(Runnable paramRunnable);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\thread\TaskExecutor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */