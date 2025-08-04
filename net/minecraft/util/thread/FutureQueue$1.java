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
/*    */ 
/*    */ 
/*    */ class null
/*    */   implements FutureQueue
/*    */ {
/*    */   null(Executor executor) {}
/*    */   
/*    */   public <T> void append(CompletableFuture<T> completableFuture, Consumer<T> consumer) {
/* 20 */     completableFuture.thenAcceptAsync(consumer, this.field_46770).exceptionally(throwable -> {
/*    */           LOGGER.error("Task failed", throwable);
/*    */           return null;
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\thread\FutureQueue$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */