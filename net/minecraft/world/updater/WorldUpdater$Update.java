/*     */ package net.minecraft.world.updater;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.util.List;
/*     */ import java.util.ListIterator;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.regex.Matcher;
/*     */ import net.minecraft.datafixer.DataFixTypes;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.crash.CrashException;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.storage.RegionFile;
/*     */ import net.minecraft.world.storage.StorageKey;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ abstract class Update<T extends AutoCloseable>
/*     */ {
/*     */   private final Text upgradingText;
/*     */   private final Text finishedText;
/*     */   private final String name;
/*     */   private final String targetName;
/*     */   @Nullable
/*     */   protected CompletableFuture<Void> pendingUpdateFuture;
/*     */   protected final DataFixTypes dataFixTypes;
/*     */   
/*     */   Update(WorldUpdater worldUpdater, DataFixTypes dataFixTypes, String name, String targetName, Text upgradingText, Text finishedText) {
/* 309 */     this.dataFixTypes = dataFixTypes;
/* 310 */     this.name = name;
/* 311 */     this.targetName = targetName;
/* 312 */     this.upgradingText = upgradingText;
/* 313 */     this.finishedText = finishedText;
/*     */   }
/*     */   
/*     */   public void update() {
/* 317 */     this.field_48734.totalRegionCount = 0;
/* 318 */     this.field_48734.totalChunkCount = 0;
/* 319 */     this.field_48734.upgradedChunkCount = 0;
/* 320 */     this.field_48734.skippedChunkCount = 0;
/* 321 */     List<WorldUpdater.WorldData<T>> list = listWoldData();
/* 322 */     if (this.field_48734.totalChunkCount == 0)
/* 323 */       return;  float f = this.field_48734.totalRegionCount;
/* 324 */     this.field_48734.status = this.upgradingText;
/*     */     
/* 326 */     while (this.field_48734.keepUpgradingChunks) {
/* 327 */       boolean bl = false;
/* 328 */       float g = 0.0F;
/*     */       
/* 330 */       for (WorldUpdater.WorldData<T> worldData : list) {
/* 331 */         RegistryKey<World> registryKey = worldData.dimensionKey;
/* 332 */         ListIterator<WorldUpdater.Region> listIterator = worldData.files;
/* 333 */         AutoCloseable autoCloseable = (AutoCloseable)worldData.storage;
/* 334 */         if (listIterator.hasNext()) {
/* 335 */           WorldUpdater.Region region = listIterator.next();
/* 336 */           boolean bl2 = true;
/*     */           
/* 338 */           for (ChunkPos chunkPos : region.chunksToUpgrade) {
/* 339 */             bl2 = (bl2 && update(registryKey, (T)autoCloseable, chunkPos));
/* 340 */             bl = true;
/*     */           } 
/*     */           
/* 343 */           if (this.field_48734.recreateRegionFiles) {
/* 344 */             if (bl2) {
/* 345 */               recreate(region.file);
/*     */             } else {
/* 347 */               WorldUpdater.LOGGER.error("Failed to convert region file {}", region.file.getPath());
/*     */             } 
/*     */           }
/*     */         } 
/*     */         
/* 352 */         float h = listIterator.nextIndex() / f;
/* 353 */         this.field_48734.dimensionProgress.put(registryKey, h);
/* 354 */         g += h;
/*     */       } 
/*     */       
/* 357 */       this.field_48734.progress = g;
/* 358 */       if (!bl) {
/*     */         break;
/*     */       }
/*     */     } 
/*     */     
/* 363 */     this.field_48734.status = this.finishedText;
/*     */     
/* 365 */     for (WorldUpdater.WorldData<T> worldData2 : list) {
/*     */       try {
/* 367 */         ((AutoCloseable)worldData2.storage).close();
/* 368 */       } catch (Exception exception) {
/* 369 */         WorldUpdater.LOGGER.error("Error upgrading chunk", exception);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private List<WorldUpdater.WorldData<T>> listWoldData() {
/* 376 */     List<WorldUpdater.WorldData<T>> list = Lists.newArrayList();
/*     */     
/* 378 */     for (RegistryKey<World> registryKey : this.field_48734.worldKeys) {
/* 379 */       StorageKey storageKey = new StorageKey(this.field_48734.session.getDirectoryName(), registryKey, this.name);
/* 380 */       Path path = this.field_48734.session.getWorldDirectory(registryKey).resolve(this.targetName);
/* 381 */       T autoCloseable = openStorage(storageKey, path);
/* 382 */       ListIterator<WorldUpdater.Region> listIterator = enumerateRegions(storageKey, path);
/* 383 */       list.add(new WorldUpdater.WorldData<>(registryKey, autoCloseable, listIterator));
/*     */     } 
/*     */     
/* 386 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private ListIterator<WorldUpdater.Region> enumerateRegions(StorageKey key, Path regionDirectory) {
/* 392 */     List<WorldUpdater.Region> list = listRegions(key, regionDirectory);
/* 393 */     this.field_48734.totalRegionCount += list.size();
/* 394 */     this.field_48734.totalChunkCount += list.stream().mapToInt(region -> region.chunksToUpgrade.size()).sum();
/* 395 */     return list.listIterator();
/*     */   }
/*     */   
/*     */   private static List<WorldUpdater.Region> listRegions(StorageKey key, Path regionDirectory) {
/* 399 */     File[] files = regionDirectory.toFile().listFiles((file, name) -> name.endsWith(".mca"));
/* 400 */     if (files == null) {
/* 401 */       return List.of();
/*     */     }
/* 403 */     List<WorldUpdater.Region> list = Lists.newArrayList();
/*     */     
/* 405 */     for (File file : files) {
/* 406 */       Matcher matcher = WorldUpdater.REGION_FILE_PATTERN.matcher(file.getName());
/* 407 */       if (matcher.matches()) {
/* 408 */         int i = Integer.parseInt(matcher.group(1)) << 5;
/* 409 */         int j = Integer.parseInt(matcher.group(2)) << 5;
/* 410 */         List<ChunkPos> list2 = Lists.newArrayList();
/*     */         
/* 412 */         try { RegionFile regionFile = new RegionFile(key, file.toPath(), regionDirectory, true); 
/* 413 */           try { for (int k = 0; k < 32; k++) {
/* 414 */               for (int l = 0; l < 32; l++) {
/* 415 */                 ChunkPos chunkPos = new ChunkPos(k + i, l + j);
/* 416 */                 if (regionFile.isChunkValid(chunkPos)) {
/* 417 */                   list2.add(chunkPos);
/*     */                 }
/*     */               } 
/*     */             } 
/*     */             
/* 422 */             if (!list2.isEmpty()) {
/* 423 */               list.add(new WorldUpdater.Region(regionFile, list2));
/*     */             }
/* 425 */             regionFile.close(); } catch (Throwable throwable) { try { regionFile.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  } catch (Throwable throwable)
/* 426 */         { WorldUpdater.LOGGER.error("Failed to read chunks from region file {}", file.toPath(), throwable); }
/*     */       
/*     */       } 
/*     */     } 
/*     */     
/* 431 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean update(RegistryKey<World> worldKey, T storage, ChunkPos chunkPos) {
/* 436 */     boolean bl = false;
/*     */     
/*     */     try {
/* 439 */       bl = update(storage, chunkPos, worldKey);
/* 440 */     } catch (CrashException|java.util.concurrent.CompletionException runtimeException) {
/* 441 */       Throwable throwable = runtimeException.getCause();
/* 442 */       if (throwable instanceof IOException)
/*     */       
/*     */       { 
/*     */         
/* 446 */         WorldUpdater.LOGGER.error("Error upgrading chunk {}", chunkPos, throwable); }
/*     */       else { throw runtimeException; }
/*     */     
/* 449 */     }  if (bl) {
/* 450 */       this.field_48734.upgradedChunkCount++;
/*     */     } else {
/* 452 */       this.field_48734.skippedChunkCount++;
/*     */     } 
/*     */     
/* 455 */     return bl;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void recreate(RegionFile regionFile) {
/* 461 */     if (!this.field_48734.recreateRegionFiles)
/* 462 */       return;  if (this.pendingUpdateFuture != null) {
/* 463 */       this.pendingUpdateFuture.join();
/*     */     }
/*     */     
/* 466 */     Path path = regionFile.getPath();
/* 467 */     Path path2 = path.getParent();
/* 468 */     Path path3 = WorldUpdater.getNewDirectoryPath(path2).resolve(path.getFileName().toString());
/*     */     
/*     */     try {
/* 471 */       if (path3.toFile().exists()) {
/* 472 */         Files.delete(path);
/* 473 */         Files.move(path3, path, new java.nio.file.CopyOption[0]);
/*     */       } else {
/* 475 */         WorldUpdater.LOGGER.error("Failed to replace an old region file. New file {} does not exist.", path3);
/*     */       } 
/* 477 */     } catch (IOException iOException) {
/* 478 */       WorldUpdater.LOGGER.error("Failed to replace an old region file", iOException);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected abstract T openStorage(StorageKey paramStorageKey, Path paramPath);
/*     */   
/*     */   protected abstract boolean update(T paramT, ChunkPos paramChunkPos, RegistryKey<World> paramRegistryKey);
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\worl\\updater\WorldUpdater$Update.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */