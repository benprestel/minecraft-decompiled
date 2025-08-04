/*     */ package net.minecraft.util.thread;
/*     */ 
/*     */ import java.util.Map;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.function.BiFunction;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ abstract class Batcher<K, U, V>
/*     */ {
/*     */   private int lastBatch;
/*     */   private int index;
/*     */   private final CompletableFuture<?>[] futures;
/*     */   private int batch;
/*     */   private final AsyncHelper.Future<K, U, V> entry;
/*     */   
/*     */   Batcher(BiFunction<K, U, V> function, int size, int startAt) {
/* 100 */     this.entry = new AsyncHelper.Future<>(function, size);
/* 101 */     this.futures = (CompletableFuture<?>[])new CompletableFuture[startAt];
/*     */   }
/*     */   
/*     */   private int nextSize() {
/* 105 */     return this.index - this.lastBatch;
/*     */   }
/*     */   
/*     */   public CompletableFuture<Map<K, V>> mapAsync(Map<K, U> future, Executor executor) {
/* 109 */     future.forEach((key, value) -> {
/*     */           this.entry.put(this.index++, (K)key, (U)value);
/*     */           
/*     */           if (nextSize() == getLastIndex(this.batch)) {
/*     */             this.futures[this.batch++] = newBatch(this.entry, this.lastBatch, this.index, executor);
/*     */             this.lastBatch = this.index;
/*     */           } 
/*     */         });
/* 117 */     if (!field_56623 && this.index != this.entry.keySize()) throw new AssertionError();
/*     */     
/* 119 */     if (!field_56623 && this.lastBatch != this.index) throw new AssertionError();
/*     */     
/* 121 */     if (!field_56623 && this.batch != this.futures.length) throw new AssertionError();
/*     */     
/* 123 */     return addLastTask(CompletableFuture.allOf(this.futures), this.entry);
/*     */   }
/*     */   
/*     */   protected abstract int getLastIndex(int paramInt);
/*     */   
/*     */   protected abstract CompletableFuture<?> newBatch(AsyncHelper.Future<K, U, V> paramFuture, int paramInt1, int paramInt2, Executor paramExecutor);
/*     */   
/*     */   protected abstract CompletableFuture<Map<K, V>> addLastTask(CompletableFuture<?> paramCompletableFuture, AsyncHelper.Future<K, U, V> paramFuture);
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\thread\AsyncHelper$Batcher.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */