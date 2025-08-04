/*     */ package net.minecraft.world.storage;
/*     */ 
/*     */ import com.mojang.datafixers.DataFixer;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.io.IOException;
/*     */ import java.nio.file.Path;
/*     */ import java.util.Optional;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.SharedConstants;
/*     */ import net.minecraft.datafixer.DataFixTypes;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtHelper;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.util.crash.CrashException;
/*     */ import net.minecraft.util.crash.CrashReport;
/*     */ import net.minecraft.util.crash.CrashReportSection;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.world.FeatureUpdater;
/*     */ import net.minecraft.world.PersistentStateManager;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class VersionedChunkStorage
/*     */   implements AutoCloseable
/*     */ {
/*     */   public static final int FEATURE_UPDATING_VERSION = 1493;
/*     */   private final StorageIoWorker worker;
/*     */   
/*     */   public VersionedChunkStorage(StorageKey storageKey, Path directory, DataFixer dataFixer, boolean dsync) {
/*  33 */     this.dataFixer = dataFixer;
/*  34 */     this.worker = new StorageIoWorker(storageKey, directory, dsync);
/*     */   } protected final DataFixer dataFixer; @Nullable
/*     */   private volatile FeatureUpdater featureUpdater;
/*     */   public boolean needsBlending(ChunkPos chunkPos, int checkRadius) {
/*  38 */     return this.worker.needsBlending(chunkPos, checkRadius);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NbtCompound updateChunkNbt(RegistryKey<World> worldKey, Supplier<PersistentStateManager> persistentStateManagerFactory, NbtCompound nbt, Optional<RegistryKey<MapCodec<? extends ChunkGenerator>>> generatorCodecKey) {
/*  47 */     int i = getDataVersion(nbt);
/*  48 */     if (i == SharedConstants.getGameVersion().dataVersion().id()) {
/*  49 */       return nbt;
/*     */     }
/*     */     try {
/*  52 */       if (i < 1493) {
/*  53 */         nbt = DataFixTypes.CHUNK.update(this.dataFixer, nbt, i, 1493);
/*  54 */         if (((Boolean)nbt.getCompound("Level").flatMap(level -> level.getBoolean("hasLegacyStructureData")).orElse(Boolean.valueOf(false))).booleanValue()) {
/*  55 */           FeatureUpdater featureUpdater = getFeatureUpdater(worldKey, persistentStateManagerFactory);
/*  56 */           nbt = featureUpdater.getUpdatedReferences(nbt);
/*     */         } 
/*     */       } 
/*     */       
/*  60 */       saveContextToNbt(nbt, worldKey, generatorCodecKey);
/*  61 */       nbt = DataFixTypes.CHUNK.update(this.dataFixer, nbt, Math.max(1493, i));
/*  62 */       removeContext(nbt);
/*  63 */       NbtHelper.putDataVersion(nbt);
/*  64 */       return nbt;
/*  65 */     } catch (Exception exception) {
/*  66 */       CrashReport crashReport = CrashReport.create(exception, "Updated chunk");
/*  67 */       CrashReportSection crashReportSection = crashReport.addElement("Updated chunk details");
/*  68 */       crashReportSection.add("Data version", Integer.valueOf(i));
/*  69 */       throw new CrashException(crashReport);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private FeatureUpdater getFeatureUpdater(RegistryKey<World> worldKey, Supplier<PersistentStateManager> stateManagerGetter) {
/*  75 */     FeatureUpdater featureUpdater = this.featureUpdater;
/*  76 */     if (featureUpdater == null) {
/*  77 */       synchronized (this) {
/*  78 */         featureUpdater = this.featureUpdater;
/*  79 */         if (featureUpdater == null) {
/*  80 */           this.featureUpdater = featureUpdater = FeatureUpdater.create(worldKey, stateManagerGetter.get());
/*     */         }
/*     */       } 
/*     */     }
/*     */     
/*  85 */     return featureUpdater;
/*     */   }
/*     */   
/*     */   public static void saveContextToNbt(NbtCompound nbt, RegistryKey<World> worldKey, Optional<RegistryKey<MapCodec<? extends ChunkGenerator>>> generatorCodecKey) {
/*  89 */     NbtCompound nbtCompound = new NbtCompound();
/*  90 */     nbtCompound.putString("dimension", worldKey.getValue().toString());
/*  91 */     generatorCodecKey.ifPresent(key -> nbtCompound.putString("generator", key.getValue().toString()));
/*  92 */     nbt.put("__context", (NbtElement)nbtCompound);
/*     */   }
/*     */   
/*     */   private static void removeContext(NbtCompound nbt) {
/*  96 */     nbt.remove("__context");
/*     */   }
/*     */   
/*     */   public static int getDataVersion(NbtCompound nbt) {
/* 100 */     return NbtHelper.getDataVersion(nbt, -1);
/*     */   }
/*     */   
/*     */   public CompletableFuture<Optional<NbtCompound>> getNbt(ChunkPos chunkPos) {
/* 104 */     return this.worker.readChunkData(chunkPos);
/*     */   }
/*     */   
/*     */   public CompletableFuture<Void> setNbt(ChunkPos chunkPos, Supplier<NbtCompound> nbtSupplier) {
/* 108 */     markFeatureUpdateResolved(chunkPos);
/* 109 */     return this.worker.setResult(chunkPos, nbtSupplier);
/*     */   }
/*     */   
/*     */   protected void markFeatureUpdateResolved(ChunkPos chunkPos) {
/* 113 */     if (this.featureUpdater != null) {
/* 114 */       this.featureUpdater.markResolved(chunkPos.toLong());
/*     */     }
/*     */   }
/*     */   
/*     */   public void completeAll() {
/* 119 */     this.worker.completeAll(true).join();
/*     */   }
/*     */   
/*     */   public void close() throws IOException {
/* 123 */     this.worker.close();
/*     */   }
/*     */   
/*     */   public NbtScannable getWorker() {
/* 127 */     return this.worker;
/*     */   }
/*     */   
/*     */   protected StorageKey getStorageKey() {
/* 131 */     return this.worker.getStorageKey();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\storage\VersionedChunkStorage.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */