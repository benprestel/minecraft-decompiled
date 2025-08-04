/*     */ package net.minecraft.world.chunk;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import net.minecraft.server.world.OptionalChunk;
/*     */ import net.minecraft.util.collection.BoundedRegionArray;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.profiler.Profilers;
/*     */ import net.minecraft.util.profiler.ScopedProfiler;
/*     */ import net.minecraft.world.ChunkLoadingManager;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class ChunkLoader {
/*     */   private final ChunkLoadingManager chunkLoadingManager;
/*     */   private final ChunkPos pos;
/*     */   @Nullable
/*     */   private ChunkStatus currentlyLoadingStatus;
/*     */   public final ChunkStatus targetStatus;
/*     */   private volatile boolean pendingDisposal;
/*     */   private final List<CompletableFuture<OptionalChunk<Chunk>>> futures;
/*     */   private final BoundedRegionArray<AbstractChunkHolder> chunks;
/*     */   private boolean allowGeneration;
/*     */   
/*     */   private ChunkLoader(ChunkLoadingManager chunkLoadingManager, ChunkStatus targetStatus, ChunkPos pos, BoundedRegionArray<AbstractChunkHolder> chunks) {
/*  26 */     this.currentlyLoadingStatus = null; this.futures = new ArrayList<>(); this.chunkLoadingManager = chunkLoadingManager;
/*  27 */     this.targetStatus = targetStatus;
/*  28 */     this.pos = pos;
/*  29 */     this.chunks = chunks;
/*     */   }
/*     */   
/*     */   public static ChunkLoader create(ChunkLoadingManager chunkLoadingManager, ChunkStatus targetStatus, ChunkPos pos) {
/*  33 */     int i = ChunkGenerationSteps.GENERATION.get(targetStatus).getAdditionalLevel(ChunkStatus.EMPTY);
/*     */     
/*  35 */     BoundedRegionArray<AbstractChunkHolder> boundedRegionArray = BoundedRegionArray.create(pos.x, pos.z, i, (x, z) -> chunkLoadingManager.acquire(ChunkPos.toLong(x, z)));
/*     */     
/*  37 */     return new ChunkLoader(chunkLoadingManager, targetStatus, pos, boundedRegionArray);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public CompletableFuture<?> run() {
/*     */     while (true) {
/*  43 */       CompletableFuture<?> completableFuture = getLatestPendingFuture();
/*  44 */       if (completableFuture != null) {
/*  45 */         return completableFuture;
/*     */       }
/*     */       
/*  48 */       if (this.pendingDisposal || this.currentlyLoadingStatus == this.targetStatus) {
/*  49 */         dispose();
/*  50 */         return null;
/*     */       } 
/*     */       
/*  53 */       loadNextStatus();
/*     */     } 
/*     */   }
/*     */   
/*     */   private void loadNextStatus() {
/*     */     ChunkStatus chunkStatus;
/*  59 */     if (this.currentlyLoadingStatus == null) {
/*  60 */       chunkStatus = ChunkStatus.EMPTY;
/*  61 */     } else if (!this.allowGeneration && this.currentlyLoadingStatus == ChunkStatus.EMPTY && !isGenerationUnnecessary()) {
/*  62 */       this.allowGeneration = true;
/*  63 */       chunkStatus = ChunkStatus.EMPTY;
/*     */     } else {
/*  65 */       chunkStatus = ChunkStatus.createOrderedList().get(this.currentlyLoadingStatus.getIndex() + 1);
/*     */     } 
/*     */     
/*  68 */     loadAll(chunkStatus, this.allowGeneration);
/*  69 */     this.currentlyLoadingStatus = chunkStatus;
/*     */   }
/*     */   
/*     */   public void markPendingDisposal() {
/*  73 */     this.pendingDisposal = true;
/*     */   }
/*     */   
/*     */   private void dispose() {
/*  77 */     AbstractChunkHolder abstractChunkHolder = (AbstractChunkHolder)this.chunks.get(this.pos.x, this.pos.z);
/*  78 */     abstractChunkHolder.clearLoader(this);
/*  79 */     Objects.requireNonNull(this.chunkLoadingManager); this.chunks.forEach(this.chunkLoadingManager::release);
/*     */   }
/*     */   
/*     */   private boolean isGenerationUnnecessary() {
/*  83 */     if (this.targetStatus == ChunkStatus.EMPTY) {
/*  84 */       return true;
/*     */     }
/*  86 */     ChunkStatus chunkStatus = ((AbstractChunkHolder)this.chunks.get(this.pos.x, this.pos.z)).getActualStatus();
/*  87 */     if (chunkStatus == null || chunkStatus.isEarlierThan(this.targetStatus))
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 104 */       return false; }  GenerationDependencies generationDependencies = ChunkGenerationSteps.LOADING.get(this.targetStatus).accumulatedDependencies(); int i = generationDependencies.getMaxLevel(); for (int j = this.pos.x - i; j <= this.pos.x + i; j++) {
/*     */       for (int k = this.pos.z - i; k <= this.pos.z + i; k++) {
/*     */         int l = this.pos.getChebyshevDistance(j, k); ChunkStatus chunkStatus2 = generationDependencies.get(l); ChunkStatus chunkStatus3 = ((AbstractChunkHolder)this.chunks.get(j, k)).getActualStatus(); if (chunkStatus3 == null || chunkStatus3.isEarlierThan(chunkStatus2))
/*     */           return false; 
/*     */       } 
/*     */     } 
/* 110 */     return true; } public AbstractChunkHolder getHolder() { return (AbstractChunkHolder)this.chunks.get(this.pos.x, this.pos.z); }
/*     */ 
/*     */   
/*     */   private void loadAll(ChunkStatus targetStatus, boolean allowGeneration) {
/* 114 */     ScopedProfiler scopedProfiler = Profilers.get().scoped("scheduleLayer"); 
/* 115 */     try { Objects.requireNonNull(targetStatus); scopedProfiler.addLabel(targetStatus::getId);
/* 116 */       int i = getAdditionalLevel(targetStatus, allowGeneration);
/*     */       
/* 118 */       for (int j = this.pos.x - i; j <= this.pos.x + i; j++) {
/* 119 */         for (int k = this.pos.z - i; k <= this.pos.z + i; k++) {
/* 120 */           AbstractChunkHolder abstractChunkHolder = (AbstractChunkHolder)this.chunks.get(j, k);
/* 121 */           if (this.pendingDisposal || !load(targetStatus, allowGeneration, abstractChunkHolder)) { if (scopedProfiler != null) scopedProfiler.close();  return; }
/*     */         
/*     */         } 
/*     */       }  if (scopedProfiler != null)
/*     */         scopedProfiler.close();  }
/*     */     catch (Throwable throwable) { if (scopedProfiler != null)
/*     */         try { scopedProfiler.close(); }
/*     */         catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */           throw throwable; }
/* 130 */      } private int getAdditionalLevel(ChunkStatus status, boolean generate) { ChunkGenerationSteps chunkGenerationSteps = generate ? ChunkGenerationSteps.GENERATION : ChunkGenerationSteps.LOADING;
/* 131 */     return chunkGenerationSteps.get(this.targetStatus).getAdditionalLevel(status); }
/*     */ 
/*     */   
/*     */   private boolean load(ChunkStatus targetStatus, boolean allowGeneration, AbstractChunkHolder chunkHolder) {
/* 135 */     ChunkStatus chunkStatus = chunkHolder.getActualStatus();
/* 136 */     boolean bl = (chunkStatus != null && targetStatus.isLaterThan(chunkStatus));
/* 137 */     ChunkGenerationSteps chunkGenerationSteps = bl ? ChunkGenerationSteps.GENERATION : ChunkGenerationSteps.LOADING;
/* 138 */     if (bl && !allowGeneration) {
/* 139 */       throw new IllegalStateException("Can't load chunk, but didn't expect to need to generate");
/*     */     }
/* 141 */     CompletableFuture<OptionalChunk<Chunk>> completableFuture = chunkHolder.generate(chunkGenerationSteps.get(targetStatus), this.chunkLoadingManager, this.chunks);
/*     */ 
/*     */     
/* 144 */     OptionalChunk<Chunk> optionalChunk = completableFuture.getNow(null);
/* 145 */     if (optionalChunk == null) {
/* 146 */       this.futures.add(completableFuture);
/* 147 */       return true;
/* 148 */     }  if (optionalChunk.isPresent()) {
/* 149 */       return true;
/*     */     }
/* 151 */     markPendingDisposal();
/* 152 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private CompletableFuture<?> getLatestPendingFuture() {
/* 159 */     while (!this.futures.isEmpty()) {
/* 160 */       CompletableFuture<OptionalChunk<Chunk>> completableFuture = (CompletableFuture<OptionalChunk<Chunk>>)this.futures.getLast();
/* 161 */       OptionalChunk<Chunk> optionalChunk = completableFuture.getNow(null);
/* 162 */       if (optionalChunk == null) {
/* 163 */         return completableFuture;
/*     */       }
/*     */       
/* 166 */       this.futures.removeLast();
/* 167 */       if (!optionalChunk.isPresent()) {
/* 168 */         markPendingDisposal();
/*     */       }
/*     */     } 
/*     */     
/* 172 */     return null;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\chunk\ChunkLoader.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */