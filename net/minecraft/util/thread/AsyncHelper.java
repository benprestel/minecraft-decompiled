/*     */ package net.minecraft.util.thread;
/*     */ 
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class AsyncHelper
/*     */ {
/*     */   private static final int MAX_TASKS = 16;
/*     */   
/*     */   public static <K, U, V> CompletableFuture<Map<K, V>> mapValues(Map<K, U> futures, BiFunction<K, U, V> function, int batchSize, Executor executor) {
/*  17 */     int i = futures.size();
/*  18 */     if (i == 0)
/*  19 */       return CompletableFuture.completedFuture(Map.of()); 
/*  20 */     if (i == 1) {
/*  21 */       Map.Entry<K, U> entry = futures.entrySet().iterator().next();
/*  22 */       K object = entry.getKey();
/*  23 */       U object2 = entry.getValue();
/*     */ 
/*     */ 
/*     */       
/*  27 */       return CompletableFuture.supplyAsync(() -> { V object3 = biFunction.apply(object, object2); return (object3 != null) ? Map.<Object, V>of(object, object3) : Map.of(); }executor);
/*     */     } 
/*     */ 
/*     */     
/*  31 */     Batcher<K, U, V> batcher = (i <= batchSize) ? new Single<>(function, i) : new Batch<>(function, i, batchSize);
/*  32 */     return batcher.mapAsync(futures, executor);
/*     */   }
/*     */ 
/*     */   
/*     */   public static <K, U, V> CompletableFuture<Map<K, V>> mapValues(Map<K, U> futures, BiFunction<K, U, V> function, Executor executor) {
/*  37 */     int i = Util.getAvailableBackgroundThreads() * 16;
/*  38 */     return mapValues(futures, function, i, executor);
/*     */   }
/*     */   
/*     */   private static class Batch<K, U, V> extends Batcher<K, U, V> {
/*     */     private final Map<K, V> entries;
/*     */     private final int size;
/*     */     private final int start;
/*     */     
/*     */     Batch(BiFunction<K, U, V> biFunction, int i, int j) {
/*  47 */       super(biFunction, i, j);
/*  48 */       this.entries = new HashMap<>(i);
/*  49 */       this.size = MathHelper.ceilDiv(i, j);
/*  50 */       int k = this.size * j;
/*  51 */       int l = k - i;
/*  52 */       this.start = j - l;
/*     */       
/*  54 */       if (!field_56617 && (this.start <= 0 || this.start > j)) throw new AssertionError();
/*     */     
/*     */     }
/*     */     
/*     */     protected CompletableFuture<?> newBatch(AsyncHelper.Future<K, U, V> futures, int size, int maxCount, Executor executor) {
/*  59 */       int i = maxCount - size;
/*     */       
/*  61 */       if (!field_56617 && i != this.size && i != this.size - 1) throw new AssertionError();
/*     */       
/*  63 */       return CompletableFuture.runAsync(newTask(this.entries, size, maxCount, futures), executor);
/*     */     }
/*     */ 
/*     */     
/*     */     protected int getLastIndex(int batch) {
/*  68 */       return (batch < this.start) ? this.size : (this.size - 1);
/*     */     }
/*     */     
/*     */     private static <K, U, V> Runnable newTask(Map<K, V> futures, int size, int maxCount, AsyncHelper.Future<K, U, V> entry) {
/*  72 */       return () -> {
/*     */           for (int k = i; k < j; k++) {
/*     */             future.apply(k);
/*     */           }
/*     */           synchronized (map) {
/*     */             for (int l = i; l < j; l++) {
/*     */               future.copy(l, map);
/*     */             }
/*     */           } 
/*     */         };
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected CompletableFuture<Map<K, V>> addLastTask(CompletableFuture<?> future, AsyncHelper.Future<K, U, V> entry) {
/*  87 */       Map<K, V> map = this.entries;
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
/* 201 */       return future.thenApply(obj -> map);
/*     */     }
/*     */   }
/*     */   
/*     */   private static abstract class Batcher<K, U, V> {
/*     */     private int lastBatch;
/*     */     private int index;
/*     */     private final CompletableFuture<?>[] futures;
/*     */     private int batch;
/*     */     private final AsyncHelper.Future<K, U, V> entry;
/*     */     
/*     */     Batcher(BiFunction<K, U, V> function, int size, int startAt) {
/*     */       this.entry = new AsyncHelper.Future<>(function, size);
/*     */       this.futures = (CompletableFuture<?>[])new CompletableFuture[startAt];
/*     */     }
/*     */     
/*     */     private int nextSize() {
/*     */       return this.index - this.lastBatch;
/*     */     }
/*     */     
/*     */     public CompletableFuture<Map<K, V>> mapAsync(Map<K, U> future, Executor executor) {
/*     */       future.forEach((key, value) -> {
/*     */             this.entry.put(this.index++, (K)key, (U)value);
/*     */             if (nextSize() == getLastIndex(this.batch)) {
/*     */               this.futures[this.batch++] = newBatch(this.entry, this.lastBatch, this.index, executor);
/*     */               this.lastBatch = this.index;
/*     */             } 
/*     */           });
/*     */       if (!field_56623 && this.index != this.entry.keySize())
/*     */         throw new AssertionError(); 
/*     */       if (!field_56623 && this.lastBatch != this.index)
/*     */         throw new AssertionError(); 
/*     */       if (!field_56623 && this.batch != this.futures.length)
/*     */         throw new AssertionError(); 
/*     */       return addLastTask(CompletableFuture.allOf(this.futures), this.entry);
/*     */     }
/*     */     
/*     */     protected abstract int getLastIndex(int param1Int);
/*     */     
/*     */     protected abstract CompletableFuture<?> newBatch(AsyncHelper.Future<K, U, V> param1Future, int param1Int1, int param1Int2, Executor param1Executor);
/*     */     
/*     */     protected abstract CompletableFuture<Map<K, V>> addLastTask(CompletableFuture<?> param1CompletableFuture, AsyncHelper.Future<K, U, V> param1Future);
/*     */   }
/*     */   
/*     */   private static final class Future<K, U, V> extends Record {
/*     */     private final BiFunction<K, U, V> operation;
/*     */     private final Object[] keys;
/*     */     private final Object[] values;
/*     */     
/*     */     public Future(BiFunction<K, U, V> function, int size) {
/*     */       this(function, new Object[size], new Object[size]);
/*     */     }
/*     */     
/*     */     private Future(BiFunction<K, U, V> biFunction, Object[] objects, Object[] objects2) {
/*     */       this.operation = biFunction;
/*     */       this.keys = objects;
/*     */       this.values = objects2;
/*     */     }
/*     */     
/*     */     public void put(int index, K key, U value) {
/*     */       this.keys[index] = key;
/*     */       this.values[index] = value;
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     private K getKey(int index) {
/*     */       return (K)this.keys[index];
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     private V getValue(int index) {
/*     */       return (V)this.values[index];
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     private U getUValue(int index) {
/*     */       return (U)this.values[index];
/*     */     }
/*     */     
/*     */     public void apply(int index) {
/*     */       this.values[index] = this.operation.apply(getKey(index), getUValue(index));
/*     */     }
/*     */     
/*     */     public void copy(int index, Map<K, V> futures) {
/*     */       V object = getValue(index);
/*     */       if (object != null) {
/*     */         K object2 = getKey(index);
/*     */         futures.put(object2, object);
/*     */       } 
/*     */     }
/*     */     
/*     */     public int keySize() {
/*     */       return this.keys.length;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/thread/AsyncHelper$Future;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/thread/AsyncHelper$Future;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/util/thread/AsyncHelper$Future<TK;TU;TV;>;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/thread/AsyncHelper$Future;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/util/thread/AsyncHelper$Future;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/util/thread/AsyncHelper$Future<TK;TU;TV;>;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/thread/AsyncHelper$Future;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/util/thread/AsyncHelper$Future;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/util/thread/AsyncHelper$Future<TK;TU;TV;>;
/*     */     }
/*     */     
/*     */     public BiFunction<K, U, V> operation() {
/*     */       return this.operation;
/*     */     }
/*     */     
/*     */     public Object[] keys() {
/*     */       return this.keys;
/*     */     }
/*     */     
/*     */     public Object[] values() {
/*     */       return this.values;
/*     */     }
/*     */   }
/*     */   
/*     */   private static class Single<K, U, V> extends Batcher<K, U, V> {
/*     */     Single(BiFunction<K, U, V> function, int size) {
/*     */       super(function, size, size);
/*     */     }
/*     */     
/*     */     protected int getLastIndex(int batch) {
/*     */       return 1;
/*     */     }
/*     */     
/*     */     protected CompletableFuture<?> newBatch(AsyncHelper.Future<K, U, V> futures, int size, int maxCount, Executor executor) {
/*     */       if (!field_56621 && size + 1 != maxCount)
/*     */         throw new AssertionError(); 
/*     */       return CompletableFuture.runAsync(() -> future.apply(i), executor);
/*     */     }
/*     */     
/*     */     protected CompletableFuture<Map<K, V>> addLastTask(CompletableFuture<?> future, AsyncHelper.Future<K, U, V> entry) {
/*     */       return future.thenApply(obj -> {
/*     */             Map<K, V> map = new HashMap<>(future.keySize());
/*     */             for (int i = 0; i < future.keySize(); i++)
/*     */               future.copy(i, map); 
/*     */             return map;
/*     */           });
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\thread\AsyncHelper.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */