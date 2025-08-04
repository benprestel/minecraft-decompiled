/*    */ package net.minecraft.world;
/*    */ import com.mojang.datafixers.DataFixer;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import java.io.File;
/*    */ import java.nio.file.CopyOption;
/*    */ import java.nio.file.Files;
/*    */ import java.nio.file.Path;
/*    */ import java.nio.file.StandardCopyOption;
/*    */ import java.time.LocalDateTime;
/*    */ import java.time.format.DateTimeFormatter;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.datafixer.DataFixTypes;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.nbt.NbtCompound;
/*    */ import net.minecraft.nbt.NbtHelper;
/*    */ import net.minecraft.nbt.NbtIo;
/*    */ import net.minecraft.nbt.NbtSizeTracker;
/*    */ import net.minecraft.registry.RegistryWrapper;
/*    */ import net.minecraft.storage.NbtReadView;
/*    */ import net.minecraft.storage.NbtWriteView;
/*    */ import net.minecraft.storage.ReadView;
/*    */ import net.minecraft.util.DateTimeFormatters;
/*    */ import net.minecraft.util.ErrorReporter;
/*    */ import net.minecraft.util.Util;
/*    */ import net.minecraft.util.WorldSavePath;
/*    */ import net.minecraft.world.level.storage.LevelStorage;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class PlayerSaveHandler {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   private final File playerDataDir;
/*    */   protected final DataFixer dataFixer;
/*    */   private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatters.create();
/*    */   
/*    */   public PlayerSaveHandler(LevelStorage.Session session, DataFixer dataFixer) {
/* 36 */     this.dataFixer = dataFixer;
/* 37 */     this.playerDataDir = session.getDirectory(WorldSavePath.PLAYERDATA).toFile();
/* 38 */     this.playerDataDir.mkdirs();
/*    */   }
/*    */   public void savePlayerData(PlayerEntity player) {
/*    */     
/* 42 */     try { ErrorReporter.Logging logging = new ErrorReporter.Logging(player.getErrorReporterContext(), LOGGER); 
/* 43 */       try { NbtWriteView nbtWriteView = NbtWriteView.create((ErrorReporter)logging, (RegistryWrapper.WrapperLookup)player.getRegistryManager());
/* 44 */         player.writeData((WriteView)nbtWriteView);
/* 45 */         Path path = this.playerDataDir.toPath();
/* 46 */         Path path2 = Files.createTempFile(path, player.getUuidAsString() + "-", ".dat", (FileAttribute<?>[])new FileAttribute[0]);
/* 47 */         NbtCompound nbtCompound = nbtWriteView.getNbt();
/* 48 */         NbtIo.writeCompressed(nbtCompound, path2);
/* 49 */         Path path3 = path.resolve(player.getUuidAsString() + ".dat");
/* 50 */         Path path4 = path.resolve(player.getUuidAsString() + ".dat_old");
/* 51 */         Util.backupAndReplace(path3, path2, path4);
/* 52 */         logging.close(); } catch (Throwable throwable) { try { logging.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  } catch (Exception exception)
/* 53 */     { LOGGER.warn("Failed to save player data for {}", player.getName().getString()); }
/*    */   
/*    */   }
/*    */   
/*    */   private void backupCorruptedPlayerData(PlayerEntity player, String extension) {
/* 58 */     Path path = this.playerDataDir.toPath();
/* 59 */     Path path2 = path.resolve(player.getUuidAsString() + player.getUuidAsString());
/* 60 */     Path path3 = path.resolve(player.getUuidAsString() + "_corrupted_" + player.getUuidAsString() + LocalDateTime.now().format(DATE_TIME_FORMATTER));
/* 61 */     if (!Files.isRegularFile(path2, new java.nio.file.LinkOption[0]))
/*    */       return;  try {
/* 63 */       Files.copy(path2, path3, new CopyOption[] { StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.COPY_ATTRIBUTES });
/* 64 */     } catch (Exception exception) {
/* 65 */       LOGGER.warn("Failed to copy the player.dat file for {}", player.getName().getString(), exception);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   private Optional<NbtCompound> loadPlayerData(PlayerEntity player, String extension) {
/* 71 */     File file = new File(this.playerDataDir, player.getUuidAsString() + player.getUuidAsString());
/* 72 */     if (file.exists() && file.isFile()) {
/*    */       try {
/* 74 */         return Optional.of(NbtIo.readCompressed(file.toPath(), NbtSizeTracker.ofUnlimitedBytes()));
/* 75 */       } catch (Exception exception) {
/* 76 */         LOGGER.warn("Failed to load player data for {}", player.getName().getString());
/*    */       } 
/*    */     }
/*    */     
/* 80 */     return Optional.empty();
/*    */   }
/*    */   
/*    */   public Optional<ReadView> loadPlayerData(PlayerEntity player, ErrorReporter errorReporter) {
/* 84 */     Optional<NbtCompound> optional = loadPlayerData(player, ".dat");
/* 85 */     if (optional.isEmpty()) {
/* 86 */       backupCorruptedPlayerData(player, ".dat");
/*    */     }
/*    */     
/* 89 */     return optional.or(() -> loadPlayerData(playerEntity, ".dat_old")).map(nbt -> {
/*    */           int i = NbtHelper.getDataVersion(nbt, -1);
/*    */           nbt = DataFixTypes.PLAYER.update(this.dataFixer, nbt, i);
/*    */           ReadView readView = NbtReadView.create(errorReporter, (RegistryWrapper.WrapperLookup)playerEntity.getRegistryManager(), nbt);
/*    */           playerEntity.readData(readView);
/*    */           return readView;
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\PlayerSaveHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */