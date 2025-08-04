/*     */ package net.minecraft.server.world;
/*     */ 
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectList;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectListIterator;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.atomic.AtomicBoolean;
/*     */ import java.util.function.IntSupplier;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.thread.SimpleConsecutiveExecutor;
/*     */ import net.minecraft.world.LightType;
/*     */ import net.minecraft.world.chunk.Chunk;
/*     */ import net.minecraft.world.chunk.ChunkNibbleArray;
/*     */ import net.minecraft.world.chunk.ChunkProvider;
/*     */ import net.minecraft.world.chunk.ChunkSection;
/*     */ import net.minecraft.world.chunk.light.LightingProvider;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ServerLightingProvider
/*     */   extends LightingProvider
/*     */   implements AutoCloseable
/*     */ {
/*     */   public static final int field_44692 = 1000;
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private final SimpleConsecutiveExecutor processor;
/*     */   private final ObjectList<Pair<Stage, Runnable>> pendingTasks;
/*     */   private final ServerChunkLoadingManager chunkLoadingManager;
/*     */   private final ChunkTaskScheduler executor;
/*     */   private final int taskBatchSize = 1000;
/*     */   private final AtomicBoolean ticking;
/*     */   
/*     */   public ServerLightingProvider(ChunkProvider chunkProvider, ServerChunkLoadingManager chunkLoadingManager, boolean hasBlockLight, SimpleConsecutiveExecutor processor, ChunkTaskScheduler executor) {
/*  42 */     super(chunkProvider, true, hasBlockLight); this.pendingTasks = (ObjectList<Pair<Stage, Runnable>>)new ObjectArrayList(); this.taskBatchSize = 1000; this.ticking = new AtomicBoolean();
/*  43 */     this.chunkLoadingManager = chunkLoadingManager;
/*  44 */     this.executor = executor;
/*  45 */     this.processor = processor;
/*     */   }
/*     */ 
/*     */   
/*     */   public void close() {}
/*     */ 
/*     */   
/*     */   public int doLightUpdates() {
/*  53 */     throw (UnsupportedOperationException)Util.getFatalOrPause(new UnsupportedOperationException("Ran automatically on a different thread!"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void checkBlock(BlockPos pos) {
/*  58 */     BlockPos blockPos = pos.toImmutable();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  63 */     enqueue(ChunkSectionPos.getSectionCoord(pos.getX()), ChunkSectionPos.getSectionCoord(pos.getZ()), Stage.PRE_UPDATE, Util.debugRunnable(() -> super.checkBlock(blockPos), () -> "checkBlock " + String.valueOf(blockPos)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void updateChunkStatus(ChunkPos pos) {
/*  68 */     enqueue(pos.x, pos.z, () -> 0, Stage.PRE_UPDATE, Util.debugRunnable(() -> {
/*     */             super.setRetainData(chunkPos, false);
/*     */             super.setColumnEnabled(chunkPos, false);
/*     */             int i;
/*     */             for (i = getBottomY(); i < getTopY(); i++) {
/*     */               super.enqueueSectionData(LightType.BLOCK, ChunkSectionPos.from(chunkPos, i), null);
/*     */               super.enqueueSectionData(LightType.SKY, ChunkSectionPos.from(chunkPos, i), null);
/*     */             } 
/*     */             for (i = this.world.getBottomSectionCoord(); i <= this.world.getTopSectionCoord(); i++) {
/*     */               super.setSectionStatus(ChunkSectionPos.from(chunkPos, i), true);
/*     */             }
/*     */           }() -> "updateChunkStatus " + String.valueOf(chunkPos) + " true"));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setSectionStatus(ChunkSectionPos pos, boolean notReady) {
/*  90 */     enqueue(pos.getSectionX(), pos.getSectionZ(), () -> 0, Stage.PRE_UPDATE, Util.debugRunnable(() -> super.setSectionStatus(chunkSectionPos, bl), () -> "updateSectionStatus " + String.valueOf(chunkSectionPos) + " " + bl));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void propagateLight(ChunkPos chunkPos) {
/* 100 */     enqueue(chunkPos.x, chunkPos.z, Stage.PRE_UPDATE, Util.debugRunnable(() -> super.propagateLight(chunkPos), () -> "propagateLight " + String.valueOf(chunkPos)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setColumnEnabled(ChunkPos pos, boolean retainData) {
/* 110 */     enqueue(pos.x, pos.z, Stage.PRE_UPDATE, Util.debugRunnable(() -> super.setColumnEnabled(chunkPos, bl), () -> "enableLight " + String.valueOf(chunkPos) + " " + bl));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void enqueueSectionData(LightType lightType, ChunkSectionPos pos, @Nullable ChunkNibbleArray nibbles) {
/* 121 */     enqueue(pos.getSectionX(), pos.getSectionZ(), () -> 0, Stage.PRE_UPDATE, Util.debugRunnable(() -> super.enqueueSectionData(lightType, chunkSectionPos, chunkNibbleArray), () -> "queueData " + String.valueOf(chunkSectionPos)));
/*     */   }
/*     */ 
/*     */   
/*     */   private void enqueue(int x, int z, Stage stage, Runnable task) {
/* 126 */     enqueue(x, z, this.chunkLoadingManager.getCompletedLevelSupplier(ChunkPos.toLong(x, z)), stage, task);
/*     */   }
/*     */   
/*     */   private void enqueue(int x, int z, IntSupplier completedLevelSupplier, Stage stage, Runnable task) {
/* 130 */     this.executor.add(() -> {
/*     */           this.pendingTasks.add(Pair.of(stage, runnable));
/*     */           if (this.pendingTasks.size() >= 1000) {
/*     */             runTasks();
/*     */           }
/* 135 */         }ChunkPos.toLong(x, z), completedLevelSupplier);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setRetainData(ChunkPos pos, boolean retainData) {
/* 141 */     enqueue(pos.x, pos.z, () -> 0, Stage.PRE_UPDATE, Util.debugRunnable(() -> super.setRetainData(chunkPos, bl), () -> "retainData " + String.valueOf(chunkPos)));
/*     */   }
/*     */ 
/*     */   
/*     */   public CompletableFuture<Chunk> initializeLight(Chunk chunk, boolean bl) {
/* 146 */     ChunkPos chunkPos = chunk.getPos();
/* 147 */     enqueue(chunkPos.x, chunkPos.z, Stage.PRE_UPDATE, Util.debugRunnable(() -> {
/*     */             ChunkSection[] chunkSections = chunk.getSectionArray();
/*     */             
/*     */             for (int i = 0; i < chunk.countVerticalSections(); i++) {
/*     */               ChunkSection chunkSection = chunkSections[i];
/*     */               if (!chunkSection.isEmpty()) {
/*     */                 int j = this.world.sectionIndexToCoord(i);
/*     */                 super.setSectionStatus(ChunkSectionPos.from(chunkPos, j), false);
/*     */               } 
/*     */             } 
/*     */           }() -> "initializeLight: " + String.valueOf(chunkPos)));
/* 158 */     return CompletableFuture.supplyAsync(() -> {
/*     */           super.setColumnEnabled(chunkPos, bl);
/*     */           super.setRetainData(chunkPos, false);
/*     */           return chunk;
/*     */         }task -> enqueue(chunkPos.x, chunkPos.z, Stage.POST_UPDATE, task));
/*     */   }
/*     */   
/*     */   public CompletableFuture<Chunk> light(Chunk chunk, boolean excludeBlocks) {
/* 166 */     ChunkPos chunkPos = chunk.getPos();
/* 167 */     chunk.setLightOn(false);
/* 168 */     enqueue(chunkPos.x, chunkPos.z, Stage.PRE_UPDATE, Util.debugRunnable(() -> {
/*     */             if (!bl) {
/*     */               super.propagateLight(chunkPos);
/*     */             }
/*     */           }() -> "lightChunk " + String.valueOf(chunkPos) + " " + bl));
/* 173 */     return CompletableFuture.supplyAsync(() -> {
/*     */           chunk.setLightOn(true);
/*     */           return chunk;
/*     */         }task -> enqueue(chunkPos.x, chunkPos.z, Stage.POST_UPDATE, task));
/*     */   }
/*     */   
/*     */   public void tick() {
/* 180 */     if ((!this.pendingTasks.isEmpty() || hasUpdates()) && this.ticking.compareAndSet(false, true)) {
/* 181 */       this.processor.send(() -> {
/*     */             runTasks();
/*     */             this.ticking.set(false);
/*     */           });
/*     */     }
/*     */   }
/*     */   
/*     */   private void runTasks() {
/* 189 */     int i = Math.min(this.pendingTasks.size(), 1000);
/* 190 */     ObjectListIterator<Pair<Stage, Runnable>> objectListIterator = this.pendingTasks.iterator();
/*     */     
/*     */     int j;
/* 193 */     for (j = 0; objectListIterator.hasNext() && j < i; j++) {
/* 194 */       Pair<Stage, Runnable> pair = (Pair<Stage, Runnable>)objectListIterator.next();
/* 195 */       if (pair.getFirst() == Stage.PRE_UPDATE) {
/* 196 */         ((Runnable)pair.getSecond()).run();
/*     */       }
/*     */     } 
/*     */     
/* 200 */     objectListIterator.back(j);
/* 201 */     super.doLightUpdates();
/*     */     
/* 203 */     for (j = 0; objectListIterator.hasNext() && j < i; j++) {
/* 204 */       Pair<Stage, Runnable> pair = (Pair<Stage, Runnable>)objectListIterator.next();
/* 205 */       if (pair.getFirst() == Stage.POST_UPDATE) {
/* 206 */         ((Runnable)pair.getSecond()).run();
/*     */       }
/*     */       
/* 209 */       objectListIterator.remove();
/*     */     } 
/*     */   }
/*     */   
/*     */   public CompletableFuture<?> enqueue(int x, int z) {
/* 214 */     return CompletableFuture.runAsync(() -> {  }callback -> enqueue(i, j, Stage.POST_UPDATE, callback)); } private enum Stage { PRE_UPDATE, POST_UPDATE; }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\world\ServerLightingProvider.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */