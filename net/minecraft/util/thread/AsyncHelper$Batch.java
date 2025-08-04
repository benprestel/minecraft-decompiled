/*     */ package net.minecraft.util.thread;
/*     */ 
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.util.math.MathHelper;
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
/*     */ class Batch<K, U, V>
/*     */   extends AsyncHelper.Batcher<K, U, V>
/*     */ {
/*     */   private final Map<K, V> entries;
/*     */   private final int size;
/*     */   private final int start;
/*     */   
/*     */   Batch(BiFunction<K, U, V> biFunction, int i, int j) {
/*  47 */     super(biFunction, i, j);
/*  48 */     this.entries = new HashMap<>(i);
/*  49 */     this.size = MathHelper.ceilDiv(i, j);
/*  50 */     int k = this.size * j;
/*  51 */     int l = k - i;
/*  52 */     this.start = j - l;
/*     */     
/*  54 */     if (!field_56617 && (this.start <= 0 || this.start > j)) throw new AssertionError();
/*     */   
/*     */   }
/*     */   
/*     */   protected CompletableFuture<?> newBatch(AsyncHelper.Future<K, U, V> futures, int size, int maxCount, Executor executor) {
/*  59 */     int i = maxCount - size;
/*     */     
/*  61 */     if (!field_56617 && i != this.size && i != this.size - 1) throw new AssertionError();
/*     */     
/*  63 */     return CompletableFuture.runAsync(newTask(this.entries, size, maxCount, futures), executor);
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getLastIndex(int batch) {
/*  68 */     return (batch < this.start) ? this.size : (this.size - 1);
/*     */   }
/*     */   
/*     */   private static <K, U, V> Runnable newTask(Map<K, V> futures, int size, int maxCount, AsyncHelper.Future<K, U, V> entry) {
/*  72 */     return () -> {
/*     */         for (int k = i; k < j; k++) {
/*     */           future.apply(k);
/*     */         }
/*     */         synchronized (map) {
/*     */           for (int l = i; l < j; l++) {
/*     */             future.copy(l, map);
/*     */           }
/*     */         } 
/*     */       };
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected CompletableFuture<Map<K, V>> addLastTask(CompletableFuture<?> future, AsyncHelper.Future<K, U, V> entry) {
/*  87 */     Map<K, V> map = this.entries;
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
/* 201 */     return future.thenApply(obj -> map);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\thread\AsyncHelper$Batch.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */