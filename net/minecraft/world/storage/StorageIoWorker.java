/*     */ package net.minecraft.world.storage;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
/*     */ import java.io.IOException;
/*     */ import java.nio.file.Path;
/*     */ import java.util.BitSet;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.SequencedMap;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.CompletionStage;
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.concurrent.atomic.AtomicBoolean;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtInt;
/*     */ import net.minecraft.nbt.scanner.NbtScanQuery;
/*     */ import net.minecraft.nbt.scanner.NbtScanner;
/*     */ import net.minecraft.nbt.scanner.SelectiveNbtCollector;
/*     */ import net.minecraft.util.Unit;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.thread.PrioritizedConsecutiveExecutor;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class StorageIoWorker implements NbtScannable, AutoCloseable {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private final AtomicBoolean closed;
/*     */   private final PrioritizedConsecutiveExecutor executor;
/*     */   private final RegionBasedStorage storage;
/*     */   private final SequencedMap<ChunkPos, Result> results;
/*     */   private final Long2ObjectLinkedOpenHashMap<CompletableFuture<BitSet>> blendingStatusCaches;
/*     */   private static final int MAX_CACHE_SIZE = 1024;
/*     */   
/*     */   protected StorageIoWorker(StorageKey storageKey, Path directory, boolean dsync) {
/*  39 */     this.closed = new AtomicBoolean(); this.results = (SequencedMap)new LinkedHashMap<>(); this.blendingStatusCaches = new Long2ObjectLinkedOpenHashMap(); this.storage = new RegionBasedStorage(storageKey, directory, dsync);
/*  40 */     this.executor = new PrioritizedConsecutiveExecutor((Priority.values()).length, (Executor)Util.getIoWorkerExecutor(), "IOWorker-" + storageKey.type());
/*     */   }
/*     */   
/*     */   public boolean needsBlending(ChunkPos chunkPos, int checkRadius) {
/*  44 */     ChunkPos chunkPos2 = new ChunkPos(chunkPos.x - checkRadius, chunkPos.z - checkRadius);
/*  45 */     ChunkPos chunkPos3 = new ChunkPos(chunkPos.x + checkRadius, chunkPos.z + checkRadius);
/*     */     
/*  47 */     for (int i = chunkPos2.getRegionX(); i <= chunkPos3.getRegionX(); i++) {
/*  48 */       for (int j = chunkPos2.getRegionZ(); j <= chunkPos3.getRegionZ(); j++) {
/*  49 */         BitSet bitSet = getOrComputeBlendingStatus(i, j).join();
/*  50 */         if (!bitSet.isEmpty()) {
/*  51 */           ChunkPos chunkPos4 = ChunkPos.fromRegion(i, j);
/*  52 */           int k = Math.max(chunkPos2.x - chunkPos4.x, 0);
/*  53 */           int l = Math.max(chunkPos2.z - chunkPos4.z, 0);
/*  54 */           int m = Math.min(chunkPos3.x - chunkPos4.x, 31);
/*  55 */           int n = Math.min(chunkPos3.z - chunkPos4.z, 31);
/*     */           
/*  57 */           for (int o = k; o <= m; o++) {
/*  58 */             for (int p = l; p <= n; p++) {
/*  59 */               int q = p * 32 + o;
/*  60 */               if (bitSet.get(q)) {
/*  61 */                 return true;
/*     */               }
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  69 */     return false;
/*     */   }
/*     */   
/*     */   private CompletableFuture<BitSet> getOrComputeBlendingStatus(int chunkX, int chunkZ) {
/*  73 */     long l = ChunkPos.toLong(chunkX, chunkZ);
/*  74 */     synchronized (this.blendingStatusCaches) {
/*  75 */       CompletableFuture<BitSet> completableFuture = (CompletableFuture<BitSet>)this.blendingStatusCaches.getAndMoveToFirst(l);
/*  76 */       if (completableFuture == null) {
/*  77 */         completableFuture = computeBlendingStatus(chunkX, chunkZ);
/*  78 */         this.blendingStatusCaches.putAndMoveToFirst(l, completableFuture);
/*  79 */         if (this.blendingStatusCaches.size() > 1024) {
/*  80 */           this.blendingStatusCaches.removeLast();
/*     */         }
/*     */       } 
/*     */       
/*  84 */       return completableFuture;
/*     */     } 
/*     */   }
/*     */   
/*     */   private CompletableFuture<BitSet> computeBlendingStatus(int chunkX, int chunkZ) {
/*  89 */     return CompletableFuture.supplyAsync(() -> {
/*     */           ChunkPos chunkPos = ChunkPos.fromRegion(i, j);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           ChunkPos chunkPos2 = ChunkPos.fromRegionCenter(i, j);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           BitSet bitSet = new BitSet();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           ChunkPos.stream(chunkPos, chunkPos2).forEach(());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           return bitSet;
/* 116 */         }(Executor)Util.getMainWorkerExecutor());
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean needsBlending(NbtCompound nbt) {
/* 121 */     return (nbt.getInt("DataVersion", 0) < 4295) ? true : nbt.getCompound("blending_data").isPresent();
/*     */   }
/*     */   
/*     */   public CompletableFuture<Void> setResult(ChunkPos pos, @Nullable NbtCompound nbt) {
/* 125 */     return setResult(pos, () -> nbtCompound);
/*     */   }
/*     */   
/*     */   public CompletableFuture<Void> setResult(ChunkPos pos, Supplier<NbtCompound> nbtSupplier) {
/* 129 */     return run(() -> {
/*     */           NbtCompound nbtCompound = supplier.get();
/*     */           Result result = (Result)this.results.computeIfAbsent(chunkPos, ());
/*     */           result.nbt = nbtCompound;
/*     */           return result.future;
/* 134 */         }).thenCompose(Function.identity());
/*     */   }
/*     */   
/*     */   public CompletableFuture<Optional<NbtCompound>> readChunkData(ChunkPos pos) {
/* 138 */     return run(() -> {
/*     */           Result result = (Result)this.results.get(chunkPos);
/*     */           if (result != null) {
/*     */             return Optional.ofNullable(result.copyNbt());
/*     */           }
/*     */           try {
/*     */             NbtCompound nbtCompound = this.storage.getTagAt(chunkPos);
/*     */             return Optional.ofNullable(nbtCompound);
/* 146 */           } catch (Exception exception) {
/*     */             LOGGER.warn("Failed to read chunk {}", chunkPos, exception);
/*     */             throw exception;
/*     */           } 
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public CompletableFuture<Void> completeAll(boolean sync) {
/* 156 */     CompletableFuture<Void> completableFuture = run(() -> CompletableFuture.allOf((CompletableFuture<?>[])this.results.values().stream().map(()).toArray(()))).thenCompose(Function.identity());
/*     */ 
/*     */     
/* 159 */     if (sync) return completableFuture.thenCompose(void_ -> run(()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 167 */     return completableFuture.thenCompose(void_ -> run(()));
/*     */   }
/*     */ 
/*     */   
/*     */   public CompletableFuture<Void> scanChunk(ChunkPos pos, NbtScanner scanner) {
/* 172 */     return run(() -> {
/*     */           try {
/*     */             Result result = (Result)this.results.get(chunkPos);
/*     */             
/*     */             if (result != null) {
/*     */               if (result.nbt != null) {
/*     */                 result.nbt.accept(nbtScanner);
/*     */               }
/*     */             } else {
/*     */               this.storage.scanChunk(chunkPos, nbtScanner);
/*     */             } 
/*     */             return null;
/* 184 */           } catch (Exception exception) {
/*     */             LOGGER.warn("Failed to bulk scan chunk {}", chunkPos, exception);
/*     */             throw exception;
/*     */           } 
/*     */         });
/*     */   }
/*     */   
/*     */   private <T> CompletableFuture<T> run(Callable<T> task) {
/* 192 */     return this.executor.executeAsync(Priority.FOREGROUND.ordinal(), future -> {
/*     */           if (!this.closed.get()) {
/*     */             try {
/*     */               future.complete(callable.get());
/* 196 */             } catch (Exception exception) {
/*     */               future.completeExceptionally(exception);
/*     */             } 
/*     */           }
/*     */           writeRemainingResults();
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   private <T> CompletableFuture<T> run(Supplier<T> task) {
/* 206 */     return this.executor.executeAsync(Priority.FOREGROUND.ordinal(), completableFuture -> {
/*     */           if (!this.closed.get()) {
/*     */             completableFuture.complete(supplier.get());
/*     */           }
/*     */           writeRemainingResults();
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   private void writeResult() {
/* 216 */     Map.Entry<ChunkPos, Result> entry = this.results.pollFirstEntry();
/* 217 */     if (entry == null)
/* 218 */       return;  write(entry.getKey(), entry.getValue());
/* 219 */     writeRemainingResults();
/*     */   }
/*     */ 
/*     */   
/*     */   private void writeRemainingResults() {
/* 224 */     this.executor.send((Runnable)new TaskQueue.PrioritizedTask(Priority.BACKGROUND.ordinal(), this::writeResult));
/*     */   }
/*     */   
/*     */   private void write(ChunkPos pos, Result result) {
/*     */     try {
/* 229 */       this.storage.write(pos, result.nbt);
/* 230 */       result.future.complete(null);
/* 231 */     } catch (Exception exception) {
/* 232 */       LOGGER.error("Failed to store chunk {}", pos, exception);
/* 233 */       result.future.completeExceptionally(exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void close() throws IOException {
/* 238 */     if (!this.closed.compareAndSet(false, true))
/* 239 */       return;  runRemainingTasks();
/* 240 */     this.executor.close();
/*     */     
/*     */     try {
/* 243 */       this.storage.close();
/* 244 */     } catch (Exception exception) {
/* 245 */       LOGGER.error("Failed to close storage", exception);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void runRemainingTasks() {
/* 251 */     this.executor.executeAsync(Priority.SHUTDOWN.ordinal(), future -> future.complete(Unit.INSTANCE)).join();
/*     */   }
/*     */ 
/*     */   
/*     */   private enum Priority
/*     */   {
/*     */     FOREGROUND, BACKGROUND, SHUTDOWN;
/*     */   }
/*     */ 
/*     */   
/*     */   @FunctionalInterface
/*     */   private static interface Callable<T>
/*     */   {
/*     */     @Nullable
/*     */     T get() throws Exception;
/*     */   }
/*     */ 
/*     */   
/*     */   private static class Result
/*     */   {
/*     */     @Nullable
/*     */     NbtCompound nbt;
/*     */     final CompletableFuture<Void> future;
/*     */     
/*     */     public Result(@Nullable NbtCompound nbt) {
/* 276 */       this.future = new CompletableFuture<>(); this.nbt = nbt;
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     NbtCompound copyNbt() {
/* 281 */       NbtCompound nbtCompound = this.nbt;
/* 282 */       return (nbtCompound == null) ? null : nbtCompound.copy(); } } public StorageKey getStorageKey() { return this.storage.getStorageKey(); }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\storage\StorageIoWorker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */