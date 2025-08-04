/*     */ package net.minecraft.world.chunk;
/*     */ 
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.atomic.AtomicInteger;
/*     */ import java.util.concurrent.atomic.AtomicReference;
/*     */ import java.util.concurrent.atomic.AtomicReferenceArray;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.server.world.ChunkLevelType;
/*     */ import net.minecraft.server.world.ChunkLevels;
/*     */ import net.minecraft.server.world.OptionalChunk;
/*     */ import net.minecraft.server.world.ServerChunkLoadingManager;
/*     */ import net.minecraft.util.annotation.Debug;
/*     */ import net.minecraft.util.collection.BoundedRegionArray;
/*     */ import net.minecraft.util.crash.CrashException;
/*     */ import net.minecraft.util.crash.CrashReport;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.world.ChunkLoadingManager;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class AbstractChunkHolder {
/*     */   private static final List<ChunkStatus> STATUSES = ChunkStatus.createOrderedList();
/*     */   private static final OptionalChunk<Chunk> NOT_DONE = OptionalChunk.of("Not done yet");
/*     */   public static final OptionalChunk<Chunk> UNLOADED = OptionalChunk.of("Unloaded chunk");
/*     */   public static final CompletableFuture<OptionalChunk<Chunk>> UNLOADED_FUTURE = CompletableFuture.completedFuture(UNLOADED);
/*     */   protected final ChunkPos pos;
/*     */   @Nullable
/*     */   private volatile ChunkStatus status;
/*     */   private final AtomicReference<ChunkStatus> currentStatus;
/*     */   private final AtomicReferenceArray<CompletableFuture<OptionalChunk<Chunk>>> chunkFuturesByStatus;
/*     */   private final AtomicReference<ChunkLoader> chunkLoader;
/*     */   private final AtomicInteger refCount;
/*     */   private volatile CompletableFuture<Void> referenceFuture;
/*     */   
/*     */   public AbstractChunkHolder(ChunkPos pos) {
/*  39 */     this.currentStatus = new AtomicReference<>(); this.chunkFuturesByStatus = new AtomicReferenceArray<>(STATUSES.size()); this.chunkLoader = new AtomicReference<>(); this.refCount = new AtomicInteger(); this.referenceFuture = CompletableFuture.completedFuture(null); this.pos = pos;
/*  40 */     if (pos.getChebyshevDistance(ChunkPos.ORIGIN) > ChunkPos.MAX_COORDINATE) {
/*  41 */       throw new IllegalStateException("Trying to create chunk out of reasonable bounds: " + String.valueOf(pos));
/*     */     }
/*     */   }
/*     */   
/*     */   public CompletableFuture<OptionalChunk<Chunk>> load(ChunkStatus requestedStatus, ServerChunkLoadingManager chunkLoadingManager) {
/*  46 */     if (cannotBeLoaded(requestedStatus)) {
/*  47 */       return UNLOADED_FUTURE;
/*     */     }
/*  49 */     CompletableFuture<OptionalChunk<Chunk>> completableFuture = getOrCreateFuture(requestedStatus);
/*  50 */     if (completableFuture.isDone()) {
/*  51 */       return completableFuture;
/*     */     }
/*  53 */     ChunkLoader chunkLoader = this.chunkLoader.get();
/*  54 */     if (chunkLoader == null || requestedStatus.isLaterThan(chunkLoader.targetStatus)) {
/*  55 */       createLoader(chunkLoadingManager, requestedStatus);
/*     */     }
/*     */     
/*  58 */     return completableFuture;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   CompletableFuture<OptionalChunk<Chunk>> generate(ChunkGenerationStep step, ChunkLoadingManager chunkLoadingManager, BoundedRegionArray<AbstractChunkHolder> chunks) {
/*  66 */     if (cannotBeLoaded(step.targetStatus())) {
/*  67 */       return UNLOADED_FUTURE;
/*     */     }
/*  69 */     if (progressStatus(step.targetStatus())) return chunkLoadingManager.generate(this, step, chunks).handle((chunk, throwable) -> {
/*     */             if (throwable != null) {
/*     */               CrashReport crashReport = CrashReport.create(throwable, "Exception chunk generation/loading");
/*     */               MinecraftServer.setWorldGenException((RuntimeException)new CrashException(crashReport));
/*     */             } else {
/*     */               completeChunkFuture(chunkGenerationStep.targetStatus(), chunk);
/*     */             } 
/*     */             return OptionalChunk.of(chunk);
/*     */           }); 
/*  78 */     return getOrCreateFuture(step.targetStatus());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void updateStatus(ServerChunkLoadingManager chunkLoadingManager) {
/*  83 */     ChunkStatus chunkStatus = this.status;
/*  84 */     ChunkStatus chunkStatus2 = ChunkLevels.getStatus(getLevel());
/*  85 */     this.status = chunkStatus2;
/*  86 */     boolean bl = (chunkStatus != null && (chunkStatus2 == null || chunkStatus2.isEarlierThan(chunkStatus)));
/*  87 */     if (bl) {
/*  88 */       unload(chunkStatus2, chunkStatus);
/*  89 */       if (this.chunkLoader.get() != null) {
/*  90 */         createLoader(chunkLoadingManager, getMaxPendingStatus(chunkStatus2));
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void replaceWith(WrapperProtoChunk chunk) {
/*  96 */     CompletableFuture<OptionalChunk<Chunk>> completableFuture = CompletableFuture.completedFuture(OptionalChunk.of(chunk));
/*     */     
/*  98 */     for (int i = 0; i < this.chunkFuturesByStatus.length() - 1; i++) {
/*  99 */       CompletableFuture<OptionalChunk<Chunk>> completableFuture2 = this.chunkFuturesByStatus.get(i);
/* 100 */       Objects.requireNonNull(completableFuture2);
/* 101 */       Chunk chunk2 = (Chunk)((OptionalChunk)completableFuture2.getNow(NOT_DONE)).orElse(null);
/* 102 */       if (chunk2 instanceof ProtoChunk) {
/*     */ 
/*     */ 
/*     */         
/* 106 */         if (!this.chunkFuturesByStatus.compareAndSet(i, completableFuture2, completableFuture))
/* 107 */           throw new IllegalStateException("Future changed by other thread while trying to replace it"); 
/*     */       } else {
/*     */         throw new IllegalStateException("Trying to replace a ProtoChunk, but found " + String.valueOf(chunk2));
/*     */       } 
/*     */     } 
/*     */   } void clearLoader(ChunkLoader loader) {
/* 113 */     this.chunkLoader.compareAndSet(loader, null);
/*     */   }
/*     */   
/*     */   private void createLoader(ServerChunkLoadingManager chunkLoadingManager, @Nullable ChunkStatus requestedStatus) {
/*     */     ChunkLoader chunkLoader;
/* 118 */     if (requestedStatus != null) {
/* 119 */       chunkLoader = chunkLoadingManager.createLoader(requestedStatus, getPos());
/*     */     } else {
/* 121 */       chunkLoader = null;
/*     */     } 
/*     */     
/* 124 */     ChunkLoader chunkLoader2 = this.chunkLoader.getAndSet(chunkLoader);
/* 125 */     if (chunkLoader2 != null) {
/* 126 */       chunkLoader2.markPendingDisposal();
/*     */     }
/*     */   }
/*     */   
/*     */   private CompletableFuture<OptionalChunk<Chunk>> getOrCreateFuture(ChunkStatus status) {
/* 131 */     if (cannotBeLoaded(status)) {
/* 132 */       return UNLOADED_FUTURE;
/*     */     }
/* 134 */     int i = status.getIndex();
/* 135 */     CompletableFuture<OptionalChunk<Chunk>> completableFuture = this.chunkFuturesByStatus.get(i);
/*     */     
/* 137 */     while (completableFuture == null) {
/* 138 */       CompletableFuture<OptionalChunk<Chunk>> completableFuture2 = new CompletableFuture<>();
/* 139 */       completableFuture = this.chunkFuturesByStatus.compareAndExchange(i, null, completableFuture2);
/* 140 */       if (completableFuture == null) {
/* 141 */         if (cannotBeLoaded(status)) {
/* 142 */           unload(i, completableFuture2);
/* 143 */           return UNLOADED_FUTURE;
/*     */         } 
/*     */         
/* 146 */         return completableFuture2;
/*     */       } 
/*     */     } 
/*     */     
/* 150 */     return completableFuture;
/*     */   }
/*     */ 
/*     */   
/*     */   private void unload(@Nullable ChunkStatus from, ChunkStatus to) {
/* 155 */     int i = (from == null) ? 0 : (from.getIndex() + 1);
/* 156 */     int j = to.getIndex();
/*     */     
/* 158 */     for (int k = i; k <= j; k++) {
/* 159 */       CompletableFuture<OptionalChunk<Chunk>> completableFuture = this.chunkFuturesByStatus.get(k);
/* 160 */       if (completableFuture != null) {
/* 161 */         unload(k, completableFuture);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private void unload(int statusIndex, CompletableFuture<OptionalChunk<Chunk>> previousFuture) {
/* 167 */     if (previousFuture.complete(UNLOADED) && !this.chunkFuturesByStatus.compareAndSet(statusIndex, previousFuture, null)) {
/* 168 */       throw new IllegalStateException("Nothing else should replace the future here");
/*     */     }
/*     */   }
/*     */   
/*     */   private void completeChunkFuture(ChunkStatus status, Chunk chunk) {
/* 173 */     OptionalChunk<Chunk> optionalChunk = OptionalChunk.of(chunk);
/* 174 */     int i = status.getIndex();
/*     */     
/*     */     while (true) {
/* 177 */       CompletableFuture<OptionalChunk<Chunk>> completableFuture = this.chunkFuturesByStatus.get(i);
/* 178 */       if (completableFuture == null) {
/* 179 */         if (this.chunkFuturesByStatus.compareAndSet(i, null, CompletableFuture.completedFuture(optionalChunk)))
/*     */           return; 
/*     */         continue;
/*     */       } 
/* 183 */       if (completableFuture.complete(optionalChunk)) {
/*     */         return;
/*     */       }
/*     */       
/* 187 */       if (((OptionalChunk)completableFuture.getNow(NOT_DONE)).isPresent()) {
/* 188 */         throw new IllegalStateException("Trying to complete a future but found it to be completed successfully already");
/*     */       }
/*     */       
/* 191 */       Thread.yield();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private ChunkStatus getMaxPendingStatus(@Nullable ChunkStatus checkUpperBound) {
/* 198 */     if (checkUpperBound == null) {
/* 199 */       return null;
/*     */     }
/* 201 */     ChunkStatus chunkStatus = checkUpperBound;
/*     */     
/* 203 */     ChunkStatus chunkStatus2 = this.currentStatus.get();
/* 204 */     for (; chunkStatus2 == null || chunkStatus.isLaterThan(chunkStatus2); 
/* 205 */       chunkStatus = chunkStatus.getPrevious()) {
/*     */       
/* 207 */       if (this.chunkFuturesByStatus.get(chunkStatus.getIndex()) != null) {
/* 208 */         return chunkStatus;
/*     */       }
/*     */       
/* 211 */       if (chunkStatus == ChunkStatus.EMPTY) {
/*     */         break;
/*     */       }
/*     */     } 
/*     */     
/* 216 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean progressStatus(ChunkStatus nextStatus) {
/* 230 */     ChunkStatus chunkStatus = (nextStatus == ChunkStatus.EMPTY) ? null : nextStatus.getPrevious();
/* 231 */     ChunkStatus chunkStatus2 = this.currentStatus.compareAndExchange(chunkStatus, nextStatus);
/* 232 */     if (chunkStatus2 == chunkStatus)
/* 233 */       return true; 
/* 234 */     if (chunkStatus2 == null || nextStatus.isLaterThan(chunkStatus2))
/*     */     {
/*     */       
/* 237 */       throw new IllegalStateException("Unexpected last startedWork status: " + String.valueOf(chunkStatus2) + " while trying to start: " + String.valueOf(nextStatus)); } 
/*     */     return false;
/*     */   }
/*     */   
/*     */   private boolean cannotBeLoaded(ChunkStatus status) {
/* 242 */     ChunkStatus chunkStatus = this.status;
/* 243 */     return (chunkStatus == null || status.isLaterThan(chunkStatus));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void incrementRefCount() {
/* 249 */     if (this.refCount.getAndIncrement() == 0) {
/* 250 */       this.referenceFuture = new CompletableFuture<>();
/* 251 */       combineSavingFuture(this.referenceFuture);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void decrementRefCount() {
/* 256 */     CompletableFuture<Void> completableFuture = this.referenceFuture;
/* 257 */     int i = this.refCount.decrementAndGet();
/* 258 */     if (i == 0) {
/* 259 */       completableFuture.complete(null);
/*     */     }
/*     */     
/* 262 */     if (i < 0) {
/* 263 */       throw new IllegalStateException("More releases than claims. Count: " + i);
/*     */     }
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Chunk getUncheckedOrNull(ChunkStatus requestedStatus) {
/* 269 */     CompletableFuture<OptionalChunk<Chunk>> completableFuture = this.chunkFuturesByStatus.get(requestedStatus.getIndex());
/*     */     
/* 271 */     return (completableFuture == null) ? null : (Chunk)((OptionalChunk)completableFuture.getNow(NOT_DONE)).orElse(null);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Chunk getOrNull(ChunkStatus requestedStatus) {
/* 276 */     return cannotBeLoaded(requestedStatus) ? null : getUncheckedOrNull(requestedStatus);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Chunk getLatest() {
/* 281 */     ChunkStatus chunkStatus = this.currentStatus.get();
/* 282 */     if (chunkStatus == null) {
/* 283 */       return null;
/*     */     }
/* 285 */     Chunk chunk = getUncheckedOrNull(chunkStatus);
/* 286 */     return (chunk != null) ? chunk : getUncheckedOrNull(chunkStatus.getPrevious());
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public ChunkStatus getActualStatus() {
/* 292 */     CompletableFuture<OptionalChunk<Chunk>> completableFuture = this.chunkFuturesByStatus.get(ChunkStatus.EMPTY.getIndex());
/*     */     
/* 294 */     Chunk chunk = (completableFuture == null) ? null : (Chunk)((OptionalChunk)completableFuture.getNow(NOT_DONE)).orElse(null);
/* 295 */     return (chunk == null) ? null : chunk.getStatus();
/*     */   }
/*     */   
/*     */   public ChunkPos getPos() {
/* 299 */     return this.pos;
/*     */   }
/*     */   
/*     */   public ChunkLevelType getLevelType() {
/* 303 */     return ChunkLevels.getType(getLevel());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Debug
/*     */   public List<Pair<ChunkStatus, CompletableFuture<OptionalChunk<Chunk>>>> enumerateFutures() {
/* 312 */     List<Pair<ChunkStatus, CompletableFuture<OptionalChunk<Chunk>>>> list = new ArrayList<>();
/*     */     
/* 314 */     for (int i = 0; i < STATUSES.size(); i++) {
/* 315 */       list.add(Pair.of(STATUSES.get(i), this.chunkFuturesByStatus.get(i)));
/*     */     }
/*     */     
/* 318 */     return list;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   @Debug
/*     */   public ChunkStatus getLatestStatus() {
/* 324 */     for (int i = STATUSES.size() - 1; i >= 0; i--) {
/* 325 */       ChunkStatus chunkStatus = STATUSES.get(i);
/* 326 */       Chunk chunk = getUncheckedOrNull(chunkStatus);
/* 327 */       if (chunk != null) {
/* 328 */         return chunkStatus;
/*     */       }
/*     */     } 
/*     */     
/* 332 */     return null;
/*     */   }
/*     */   
/*     */   protected abstract void combineSavingFuture(CompletableFuture<?> paramCompletableFuture);
/*     */   
/*     */   public abstract int getLevel();
/*     */   
/*     */   public abstract int getCompletedLevel();
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\AbstractChunkHolder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */