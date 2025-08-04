/*     */ package net.minecraft.world.level.storage;
/*     */ 
/*     */ import com.google.common.collect.Maps;
/*     */ import com.google.common.io.Files;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import java.io.BufferedOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.nio.file.FileVisitResult;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.Paths;
/*     */ import java.nio.file.SimpleFileVisitor;
/*     */ import java.nio.file.attribute.BasicFileAttributes;
/*     */ import java.nio.file.attribute.FileAttribute;
/*     */ import java.time.Instant;
/*     */ import java.time.LocalDateTime;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.zip.ZipEntry;
/*     */ import java.util.zip.ZipOutputStream;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtIo;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.WorldSavePath;
/*     */ import net.minecraft.util.path.PathUtil;
/*     */ import net.minecraft.world.PlayerSaveHandler;
/*     */ import net.minecraft.world.SaveProperties;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.dimension.DimensionType;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Session
/*     */   implements AutoCloseable
/*     */ {
/*     */   final SessionLock lock;
/*     */   final LevelStorage.LevelSave directory;
/*     */   private final String directoryName;
/*     */   private final Map<WorldSavePath, Path> paths;
/*     */   
/*     */   Session(LevelStorage levelStorage, String directoryName, Path path) throws IOException {
/* 460 */     this.paths = Maps.newHashMap(); this.directoryName = directoryName;
/* 461 */     this.directory = new LevelStorage.LevelSave(path);
/* 462 */     this.lock = SessionLock.create(path);
/*     */   }
/*     */   
/*     */   public long getUsableSpace() {
/*     */     try {
/* 467 */       return Files.getFileStore(this.directory.path).getUsableSpace();
/* 468 */     } catch (Exception exception) {
/* 469 */       return Long.MAX_VALUE;
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean shouldShowLowDiskSpaceWarning() {
/* 474 */     return (getUsableSpace() < 67108864L);
/*     */   }
/*     */   
/*     */   public void tryClose() {
/*     */     try {
/* 479 */       close();
/* 480 */     } catch (IOException iOException) {
/* 481 */       LevelStorage.LOGGER.warn("Failed to unlock access to level {}", getDirectoryName(), iOException);
/*     */     } 
/*     */   }
/*     */   
/*     */   public LevelStorage getLevelStorage() {
/* 486 */     return this.field_23766;
/*     */   }
/*     */   
/*     */   public LevelStorage.LevelSave getDirectory() {
/* 490 */     return this.directory;
/*     */   }
/*     */   
/*     */   public String getDirectoryName() {
/* 494 */     return this.directoryName;
/*     */   }
/*     */   
/*     */   public Path getDirectory(WorldSavePath savePath) {
/* 498 */     Objects.requireNonNull(this.directory); return this.paths.computeIfAbsent(savePath, this.directory::getPath);
/*     */   }
/*     */   
/*     */   public Path getWorldDirectory(RegistryKey<World> key) {
/* 502 */     return DimensionType.getSaveDirectory(key, this.directory.path());
/*     */   }
/*     */   
/*     */   private void checkValid() {
/* 506 */     if (!this.lock.isValid()) {
/* 507 */       throw new IllegalStateException("Lock is no longer valid");
/*     */     }
/*     */   }
/*     */   
/*     */   public PlayerSaveHandler createSaveHandler() {
/* 512 */     checkValid();
/* 513 */     return new PlayerSaveHandler(this, this.field_23766.dataFixer);
/*     */   }
/*     */   
/*     */   public LevelSummary getLevelSummary(Dynamic<?> dynamic) {
/* 517 */     checkValid();
/* 518 */     return this.field_23766.parseSummary(dynamic, this.directory, false);
/*     */   }
/*     */   
/*     */   public Dynamic<?> readLevelProperties() throws IOException {
/* 522 */     return readLevelProperties(false);
/*     */   }
/*     */   
/*     */   public Dynamic<?> readOldLevelProperties() throws IOException {
/* 526 */     return readLevelProperties(true);
/*     */   }
/*     */   
/*     */   private Dynamic<?> readLevelProperties(boolean old) throws IOException {
/* 530 */     checkValid();
/* 531 */     return LevelStorage.readLevelProperties(old ? this.directory.getLevelDatOldPath() : this.directory.getLevelDatPath(), this.field_23766.dataFixer);
/*     */   }
/*     */   
/*     */   public void backupLevelDataFile(DynamicRegistryManager registryManager, SaveProperties saveProperties) {
/* 535 */     backupLevelDataFile(registryManager, saveProperties, null);
/*     */   }
/*     */   
/*     */   public void backupLevelDataFile(DynamicRegistryManager registryManager, SaveProperties saveProperties, @Nullable NbtCompound nbt) {
/* 539 */     NbtCompound nbtCompound = saveProperties.cloneWorldNbt(registryManager, nbt);
/* 540 */     NbtCompound nbtCompound2 = new NbtCompound();
/* 541 */     nbtCompound2.put("Data", (NbtElement)nbtCompound);
/* 542 */     save(nbtCompound2);
/*     */   }
/*     */   
/*     */   private void save(NbtCompound nbt) {
/* 546 */     Path path = this.directory.path();
/*     */     
/*     */     try {
/* 549 */       Path path2 = Files.createTempFile(path, "level", ".dat", (FileAttribute<?>[])new FileAttribute[0]);
/* 550 */       NbtIo.writeCompressed(nbt, path2);
/* 551 */       Path path3 = this.directory.getLevelDatOldPath();
/* 552 */       Path path4 = this.directory.getLevelDatPath();
/* 553 */       Util.backupAndReplace(path4, path2, path3);
/* 554 */     } catch (Exception exception) {
/* 555 */       LevelStorage.LOGGER.error("Failed to save level {}", path, exception);
/*     */     } 
/*     */   }
/*     */   
/*     */   public Optional<Path> getIconFile() {
/* 560 */     return !this.lock.isValid() ? Optional.empty() : Optional.of(this.directory.getIconPath());
/*     */   }
/*     */   
/*     */   public void deleteSessionLock() throws IOException {
/* 564 */     checkValid();
/* 565 */     Path path = this.directory.getSessionLockPath();
/* 566 */     LevelStorage.LOGGER.info("Deleting level {}", this.directoryName);
/*     */     
/* 568 */     for (int i = 1; i <= 5; i++) {
/* 569 */       LevelStorage.LOGGER.info("Attempt {}...", Integer.valueOf(i));
/*     */       
/*     */       try {
/* 572 */         Files.walkFileTree(this.directory.path(), new SimpleFileVisitor<Path>(this, path) {
/*     */               public FileVisitResult visitFile(Path path, BasicFileAttributes basicFileAttributes) throws IOException {
/* 574 */                 if (!path.equals(this.field_23770)) {
/* 575 */                   LevelStorage.LOGGER.debug("Deleting {}", path);
/* 576 */                   Files.delete(path);
/*     */                 } 
/*     */                 
/* 579 */                 return FileVisitResult.CONTINUE;
/*     */               }
/*     */               
/*     */               public FileVisitResult postVisitDirectory(Path path, @Nullable IOException iOException) throws IOException {
/* 583 */                 if (iOException != null) {
/* 584 */                   throw iOException;
/*     */                 }
/* 586 */                 if (path.equals(this.field_23771.directory.path())) {
/* 587 */                   this.field_23771.lock.close();
/* 588 */                   Files.deleteIfExists(this.field_23770);
/*     */                 } 
/*     */                 
/* 591 */                 Files.delete(path);
/* 592 */                 return FileVisitResult.CONTINUE;
/*     */               }
/*     */             });
/*     */         
/*     */         break;
/* 597 */       } catch (IOException iOException) {
/* 598 */         if (i < 5) {
/*     */ 
/*     */ 
/*     */           
/* 602 */           LevelStorage.LOGGER.warn("Failed to delete {}", this.directory.path(), iOException);
/*     */           
/*     */           try {
/* 605 */             Thread.sleep(500L);
/* 606 */           } catch (InterruptedException interruptedException) {}
/*     */         } else {
/*     */           throw iOException;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   } public void save(String name) throws IOException {
/* 613 */     save(nbt -> nbt.putString("LevelName", string.trim()));
/*     */   }
/*     */   
/*     */   public void removePlayerAndSave(String name) throws IOException {
/* 617 */     save(nbt -> {
/*     */           nbt.putString("LevelName", string.trim());
/*     */           nbt.remove("Player");
/*     */         });
/*     */   }
/*     */   
/*     */   private void save(Consumer<NbtCompound> nbtProcessor) throws IOException {
/* 624 */     checkValid();
/* 625 */     NbtCompound nbtCompound = LevelStorage.readLevelProperties(this.directory.getLevelDatPath());
/* 626 */     nbtProcessor.accept(nbtCompound.getCompoundOrEmpty("Data"));
/* 627 */     save(nbtCompound);
/*     */   }
/*     */   
/*     */   public long createBackup() throws IOException {
/* 631 */     checkValid();
/* 632 */     String string = LocalDateTime.now().format(LevelStorage.TIME_FORMATTER) + "_" + LocalDateTime.now().format(LevelStorage.TIME_FORMATTER);
/* 633 */     Path path = this.field_23766.getBackupsDirectory();
/*     */     
/*     */     try {
/* 636 */       PathUtil.createDirectories(path);
/* 637 */     } catch (IOException iOException) {
/* 638 */       throw new RuntimeException(iOException);
/*     */     } 
/*     */     
/* 641 */     Path path2 = path.resolve(PathUtil.getNextUniqueName(path, string, ".zip"));
/* 642 */     ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(Files.newOutputStream(path2, new java.nio.file.OpenOption[0])));
/*     */ 
/*     */     
/* 645 */     try { Path path3 = Paths.get(this.directoryName, new String[0]);
/* 646 */       Files.walkFileTree(this.directory.path(), new SimpleFileVisitor<Path>(this, path3, zipOutputStream) {
/*     */             public FileVisitResult visitFile(Path path, BasicFileAttributes basicFileAttributes) throws IOException {
/* 648 */               if (path.endsWith("session.lock")) {
/* 649 */                 return FileVisitResult.CONTINUE;
/*     */               }
/* 651 */               String string = this.field_204.resolve(this.field_203.directory.path().relativize(path)).toString().replace('\\', '/');
/* 652 */               ZipEntry zipEntry = new ZipEntry(string);
/* 653 */               this.field_201.putNextEntry(zipEntry);
/* 654 */               Files.asByteSource(path.toFile()).copyTo(this.field_201);
/* 655 */               this.field_201.closeEntry();
/* 656 */               return FileVisitResult.CONTINUE;
/*     */             }
/*     */           });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 670 */       zipOutputStream.close(); } catch (Throwable throwable) { try { zipOutputStream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }
/* 671 */      return Files.size(path2);
/*     */   }
/*     */   
/*     */   public boolean levelDatExists() {
/* 675 */     return (Files.exists(this.directory.getLevelDatPath(), new java.nio.file.LinkOption[0]) || Files.exists(this.directory.getLevelDatOldPath(), new java.nio.file.LinkOption[0]));
/*     */   }
/*     */   
/*     */   public void close() throws IOException {
/* 679 */     this.lock.close();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean tryRestoreBackup() {
/* 684 */     return Util.backupAndReplace(this.directory.getLevelDatPath(), this.directory.getLevelDatOldPath(), this.directory.getCorruptedLevelDatPath(LocalDateTime.now()), true);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Instant getLastModifiedTime(boolean old) {
/* 690 */     return LevelStorage.getLastModifiedTime(old ? this.directory.getLevelDatOldPath() : this.directory.getLevelDatPath());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\level\storage\LevelStorage$Session.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */