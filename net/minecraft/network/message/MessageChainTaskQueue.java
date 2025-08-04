/*    */ package net.minecraft.network.message;
/*    */ 
/*    */ import com.mojang.logging.LogUtils;
/*    */ import java.util.concurrent.CancellationException;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import java.util.concurrent.CompletionException;
/*    */ import java.util.concurrent.Executor;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.util.thread.FutureQueue;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ 
/*    */ public class MessageChainTaskQueue
/*    */   implements FutureQueue, AutoCloseable
/*    */ {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   private CompletableFuture<?> current;
/*    */   private final Executor executor;
/*    */   private volatile boolean closed;
/*    */   
/*    */   public MessageChainTaskQueue(Executor executor) {
/* 22 */     this.current = CompletableFuture.completedFuture(null); this.executor = executor;
/*    */   }
/*    */ 
/*    */   
/*    */   public <T> void append(CompletableFuture<T> completableFuture, Consumer<T> consumer) {
/* 27 */     this
/*    */ 
/*    */ 
/*    */       
/* 31 */       .current = this.current.thenCombine(completableFuture, (a, b) -> b).thenAcceptAsync(object -> { if (!this.closed) consumer.accept(object);  }this.executor).exceptionally(throwable -> {
/*    */           if (throwable instanceof CompletionException) {
/*    */             CompletionException completionException = (CompletionException)throwable;
/*    */             throwable = completionException.getCause();
/*    */           } 
/*    */           if (throwable instanceof CancellationException) {
/*    */             CancellationException cancellationException = (CancellationException)throwable;
/*    */             throw cancellationException;
/*    */           } 
/*    */           LOGGER.error("Chain link failed, continuing to next one", throwable);
/*    */           return null;
/*    */         });
/*    */   }
/*    */   
/*    */   public void close() {
/* 46 */     this.closed = true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\message\MessageChainTaskQueue.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */