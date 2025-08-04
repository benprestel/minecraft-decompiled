/*    */ package net.minecraft.util.thread;
/*    */ 
/*    */ import com.mojang.logging.LogUtils;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import java.util.concurrent.Executor;
/*    */ import java.util.function.Consumer;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ 
/*    */ 
/*    */ @FunctionalInterface
/*    */ public interface FutureQueue
/*    */ {
/*    */   public static final Logger LOGGER = LogUtils.getLogger();
/*    */   
/*    */   static FutureQueue immediate(Executor executor) {
/* 17 */     return new FutureQueue(executor)
/*    */       {
/*    */         public <T> void append(CompletableFuture<T> completableFuture, Consumer<T> consumer) {
/* 20 */           completableFuture.thenAcceptAsync(consumer, this.field_46770).exceptionally(throwable -> {
/*    */                 LOGGER.error("Task failed", throwable);
/*    */                 return null;
/*    */               });
/*    */         }
/*    */       };
/*    */   }
/*    */   
/*    */   default void append(Runnable callback) {
/* 29 */     append(CompletableFuture.completedFuture(null), current -> runnable.run());
/*    */   }
/*    */   
/*    */   <T> void append(CompletableFuture<T> paramCompletableFuture, Consumer<T> paramConsumer);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\thread\FutureQueue.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */