/*     */ package net.minecraft.world.storage;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import it.unimi.dsi.fastutil.longs.LongSet;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.Executor;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtList;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.storage.NbtReadView;
/*     */ import net.minecraft.storage.NbtWriteView;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ErrorReporter;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.thread.SimpleConsecutiveExecutor;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.chunk.Chunk;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class EntityChunkDataAccess implements ChunkDataAccess<Entity> {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final String ENTITIES_KEY = "Entities";
/*     */   private static final String POSITION_KEY = "Position";
/*     */   private final ServerWorld world;
/*     */   private final ChunkPosKeyedStorage storage;
/*     */   private final LongSet emptyChunks;
/*     */   private final SimpleConsecutiveExecutor taskExecutor;
/*     */   
/*     */   public EntityChunkDataAccess(ChunkPosKeyedStorage storage, ServerWorld world, Executor executor) {
/*  38 */     this.emptyChunks = (LongSet)new LongOpenHashSet(); this.storage = storage;
/*  39 */     this.world = world;
/*  40 */     this.taskExecutor = new SimpleConsecutiveExecutor(executor, "entity-deserializer");
/*     */   }
/*     */ 
/*     */   
/*     */   public CompletableFuture<ChunkDataList<Entity>> readChunkData(ChunkPos pos) {
/*  45 */     if (this.emptyChunks.contains(pos.toLong())) {
/*  46 */       return CompletableFuture.completedFuture(emptyDataList(pos));
/*     */     }
/*  48 */     CompletableFuture<Optional<NbtCompound>> completableFuture = this.storage.read(pos);
/*  49 */     handleLoadFailure(completableFuture, pos);
/*  50 */     Objects.requireNonNull(this.taskExecutor); return completableFuture.thenApplyAsync(nbt -> {
/*     */           if (nbt.isEmpty()) {
/*     */             this.emptyChunks.add(chunkPos.toLong());
/*     */             return emptyDataList(chunkPos);
/*     */           } 
/*     */           try {
/*     */             ChunkPos chunkPos2 = ((NbtCompound)nbt.get()).get("Position", ChunkPos.CODEC).orElseThrow();
/*     */             if (!Objects.equals(chunkPos, chunkPos2)) {
/*     */               LOGGER.error("Chunk file at {} is in the wrong location. (Expected {}, got {})", new Object[] { chunkPos, chunkPos, chunkPos2 });
/*     */               this.world.getServer().onChunkMisplacement(chunkPos2, chunkPos, this.storage.getStorageKey());
/*     */             } 
/*  61 */           } catch (Exception exception) {
/*     */             LOGGER.warn("Failed to parse chunk {} position info", chunkPos, exception); this.world.getServer().onChunkLoadFailure(exception, this.storage.getStorageKey(), chunkPos);
/*     */           }  NbtCompound nbtCompound = this.storage.update(nbt.get(), -1); ErrorReporter.Logging logging = new ErrorReporter.Logging(Chunk.createErrorReporterContext(chunkPos), LOGGER); 
/*     */           try { ReadView readView = NbtReadView.create((ErrorReporter)logging, (RegistryWrapper.WrapperLookup)this.world.getRegistryManager(), nbtCompound); ReadView.ListReadView listReadView = readView.getListReadView("Entities");
/*     */             List<Entity> list = EntityType.streamFromData(listReadView, (World)this.world, SpawnReason.LOAD).toList();
/*     */             ChunkDataList<Entity> chunkDataList = new ChunkDataList<>(chunkPos, list);
/*     */             logging.close();
/*     */             return chunkDataList; }
/*  69 */           catch (Throwable throwable) { try { logging.close(); } catch (Throwable throwable1)
/*     */             { throwable.addSuppressed(throwable1); }
/*     */             
/*     */             throw throwable; }
/*     */         
/*     */         }this.taskExecutor::send);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static ChunkDataList<Entity> emptyDataList(ChunkPos pos) {
/*  83 */     return new ChunkDataList<>(pos, List.of());
/*     */   }
/*     */ 
/*     */   
/*     */   public void writeChunkData(ChunkDataList<Entity> dataList) {
/*  88 */     ChunkPos chunkPos = dataList.getChunkPos();
/*  89 */     if (dataList.isEmpty()) {
/*  90 */       if (this.emptyChunks.add(chunkPos.toLong()))
/*  91 */         handleSaveFailure(this.storage.set(chunkPos, null), chunkPos); 
/*     */       return;
/*     */     } 
/*  94 */     ErrorReporter.Logging logging = new ErrorReporter.Logging(Chunk.createErrorReporterContext(chunkPos), LOGGER); 
/*  95 */     try { NbtList nbtList = new NbtList();
/*  96 */       dataList.stream().forEach(entity -> {
/*     */             NbtWriteView nbtWriteView = NbtWriteView.create(logging.makeChild(entity.getErrorReporterContext()), (RegistryWrapper.WrapperLookup)entity.getRegistryManager());
/*     */             if (entity.saveData((WriteView)nbtWriteView)) {
/*     */               NbtCompound nbtCompound = nbtWriteView.getNbt();
/*     */               nbtList.add(nbtCompound);
/*     */             } 
/*     */           });
/* 103 */       NbtCompound nbtCompound = NbtHelper.putDataVersion(new NbtCompound());
/* 104 */       nbtCompound.put("Entities", (NbtElement)nbtList);
/* 105 */       nbtCompound.put("Position", ChunkPos.CODEC, chunkPos);
/* 106 */       handleSaveFailure(this.storage.set(chunkPos, nbtCompound), chunkPos);
/* 107 */       this.emptyChunks.remove(chunkPos.toLong());
/*     */ 
/*     */       
/* 110 */       logging.close(); } catch (Throwable throwable) { try { logging.close(); }
/*     */       catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */        throw throwable; }
/* 113 */      } private void handleSaveFailure(CompletableFuture<?> future, ChunkPos pos) { future.exceptionally(throwable -> {
/*     */           LOGGER.error("Failed to store entity chunk {}", chunkPos, throwable);
/*     */           this.world.getServer().onChunkSaveFailure(throwable, this.storage.getStorageKey(), chunkPos);
/*     */           return null;
/*     */         }); }
/*     */ 
/*     */   
/*     */   private void handleLoadFailure(CompletableFuture<?> future, ChunkPos pos) {
/* 121 */     future.exceptionally(throwable -> {
/*     */           LOGGER.error("Failed to load entity chunk {}", chunkPos, throwable);
/*     */           this.world.getServer().onChunkLoadFailure(throwable, this.storage.getStorageKey(), chunkPos);
/*     */           return null;
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public void awaitAll(boolean sync) {
/* 130 */     this.storage.completeAll(sync).join();
/* 131 */     this.taskExecutor.runAll();
/*     */   }
/*     */ 
/*     */   
/*     */   public void close() throws IOException {
/* 136 */     this.storage.close();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\storage\EntityChunkDataAccess.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */