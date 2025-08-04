/*     */ package net.minecraft.world.updater;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.common.util.concurrent.ThreadFactoryBuilder;
/*     */ import com.mojang.datafixers.DataFixer;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import it.unimi.dsi.fastutil.objects.Reference2FloatMap;
/*     */ import it.unimi.dsi.fastutil.objects.Reference2FloatMaps;
/*     */ import it.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap;
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.util.List;
/*     */ import java.util.ListIterator;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.ThreadFactory;
/*     */ import java.util.regex.Matcher;
/*     */ import java.util.regex.Pattern;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.SharedConstants;
/*     */ import net.minecraft.datafixer.DataFixTypes;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtList;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.crash.CrashException;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.world.PersistentState;
/*     */ import net.minecraft.world.PersistentStateManager;
/*     */ import net.minecraft.world.SaveProperties;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.dimension.DimensionOptions;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ import net.minecraft.world.level.storage.LevelStorage;
/*     */ import net.minecraft.world.storage.ChunkPosKeyedStorage;
/*     */ import net.minecraft.world.storage.RecreatedChunkStorage;
/*     */ import net.minecraft.world.storage.RecreationStorage;
/*     */ import net.minecraft.world.storage.RegionFile;
/*     */ import net.minecraft.world.storage.StorageKey;
/*     */ import net.minecraft.world.storage.VersionedChunkStorage;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class WorldUpdater
/*     */   implements AutoCloseable
/*     */ {
/*     */   static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final ThreadFactory UPDATE_THREAD_FACTORY = (new ThreadFactoryBuilder()).setDaemon(true).build();
/*     */   private static final String NEW_PREFIX = "new_";
/*     */   static final Text UPGRADING_POI_TEXT = (Text)Text.translatable("optimizeWorld.stage.upgrading.poi");
/*     */   static final Text FINISHED_POI_TEXT = (Text)Text.translatable("optimizeWorld.stage.finished.poi");
/*     */   static final Text UPGRADING_ENTITIES_TEXT = (Text)Text.translatable("optimizeWorld.stage.upgrading.entities");
/*     */   static final Text FINISHED_ENTITIES_TEXT = (Text)Text.translatable("optimizeWorld.stage.finished.entities");
/*     */   static final Text UPGRADING_CHUNKS_TEXT = (Text)Text.translatable("optimizeWorld.stage.upgrading.chunks");
/*     */   static final Text FINISHED_CHUNKS_TEXT = (Text)Text.translatable("optimizeWorld.stage.finished.chunks");
/*     */   final Registry<DimensionOptions> dimensionOptionsRegistry;
/*     */   final Set<RegistryKey<World>> worldKeys;
/*     */   final boolean eraseCache;
/*     */   final boolean recreateRegionFiles;
/*     */   final LevelStorage.Session session;
/*     */   private final Thread updateThread;
/*     */   final DataFixer dataFixer;
/*     */   volatile boolean keepUpgradingChunks;
/*     */   private volatile boolean done;
/*     */   volatile float progress;
/*     */   volatile int totalChunkCount;
/*     */   volatile int totalRegionCount;
/*     */   volatile int upgradedChunkCount;
/*     */   volatile int skippedChunkCount;
/*     */   final Reference2FloatMap<RegistryKey<World>> dimensionProgress;
/*     */   volatile Text status;
/*     */   static final Pattern REGION_FILE_PATTERN = Pattern.compile("^r\\.(-?[0-9]+)\\.(-?[0-9]+)\\.mca$");
/*     */   final PersistentStateManager persistentStateManager;
/*     */   
/*     */   public WorldUpdater(LevelStorage.Session session, DataFixer dataFixer, SaveProperties saveProperties, DynamicRegistryManager registries, boolean eraseCache, boolean recreateRegionFiles) {
/*  89 */     this.keepUpgradingChunks = true; this.dimensionProgress = Reference2FloatMaps.synchronize((Reference2FloatMap)new Reference2FloatOpenHashMap()); this.status = (Text)Text.translatable("optimizeWorld.stage.counting"); this.dimensionOptionsRegistry = registries.getOrThrow(RegistryKeys.DIMENSION);
/*  90 */     this.worldKeys = (Set<RegistryKey<World>>)this.dimensionOptionsRegistry.getKeys().stream().map(RegistryKeys::toWorldKey).collect(Collectors.toUnmodifiableSet());
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  95 */     this.eraseCache = eraseCache;
/*  96 */     this.dataFixer = dataFixer;
/*  97 */     this.session = session;
/*  98 */     PersistentState.Context context = new PersistentState.Context(null, saveProperties.getGeneratorOptions().getSeed());
/*  99 */     this.persistentStateManager = new PersistentStateManager(context, this.session.getWorldDirectory(World.OVERWORLD).resolve("data"), dataFixer, (RegistryWrapper.WrapperLookup)registries);
/* 100 */     this.recreateRegionFiles = recreateRegionFiles;
/* 101 */     this.updateThread = UPDATE_THREAD_FACTORY.newThread(this::updateWorld);
/* 102 */     this.updateThread.setUncaughtExceptionHandler((thread, throwable) -> {
/*     */           LOGGER.error("Error upgrading world", throwable);
/*     */           this.status = (Text)Text.translatable("optimizeWorld.stage.failed");
/*     */           this.done = true;
/*     */         });
/* 107 */     this.updateThread.start();
/*     */   }
/*     */   
/*     */   public void cancel() {
/* 111 */     this.keepUpgradingChunks = false;
/*     */     
/*     */     try {
/* 114 */       this.updateThread.join();
/* 115 */     } catch (InterruptedException interruptedException) {}
/*     */   }
/*     */ 
/*     */   
/*     */   private void updateWorld() {
/* 120 */     long l = Util.getMeasuringTimeMs();
/* 121 */     LOGGER.info("Upgrading entities");
/* 122 */     (new EntitiesUpdate(this)).update();
/* 123 */     LOGGER.info("Upgrading POIs");
/* 124 */     (new PoiUpdate(this)).update();
/* 125 */     LOGGER.info("Upgrading blocks");
/* 126 */     (new RegionUpdate(this)).update();
/* 127 */     this.persistentStateManager.save();
/* 128 */     l = Util.getMeasuringTimeMs() - l;
/* 129 */     LOGGER.info("World optimizaton finished after {} seconds", Long.valueOf(l / 1000L));
/* 130 */     this.done = true;
/*     */   }
/*     */   
/*     */   public boolean isDone() {
/* 134 */     return this.done;
/*     */   }
/*     */   
/*     */   public Set<RegistryKey<World>> getWorlds() {
/* 138 */     return this.worldKeys;
/*     */   }
/*     */   
/*     */   public float getProgress(RegistryKey<World> world) {
/* 142 */     return this.dimensionProgress.getFloat(world);
/*     */   }
/*     */   
/*     */   public float getProgress() {
/* 146 */     return this.progress;
/*     */   }
/*     */   
/*     */   public int getTotalChunkCount() {
/* 150 */     return this.totalChunkCount;
/*     */   }
/*     */   
/*     */   public int getUpgradedChunkCount() {
/* 154 */     return this.upgradedChunkCount;
/*     */   }
/*     */   
/*     */   public int getSkippedChunkCount() {
/* 158 */     return this.skippedChunkCount;
/*     */   }
/*     */   
/*     */   public Text getStatus() {
/* 162 */     return this.status;
/*     */   }
/*     */   
/*     */   public void close() {
/* 166 */     this.persistentStateManager.close();
/*     */   }
/*     */   
/*     */   static Path getNewDirectoryPath(Path current) {
/* 170 */     return current.resolveSibling("new_" + current.getFileName().toString());
/*     */   }
/*     */   
/*     */   private abstract class ChunkPosKeyedStorageUpdate extends Update<ChunkPosKeyedStorage> {
/*     */     ChunkPosKeyedStorageUpdate(WorldUpdater worldUpdater, DataFixTypes dataFixTypes, String targetName, Text upgradingText, Text finishedText) {
/* 175 */       super(worldUpdater, dataFixTypes, targetName, targetName, upgradingText, finishedText);
/*     */     }
/*     */     
/*     */     protected ChunkPosKeyedStorage openStorage(StorageKey storageKey, Path path) {
/* 179 */       return this.field_48741.recreateRegionFiles ? 
/*     */         
/* 181 */         (ChunkPosKeyedStorage)new RecreationStorage(storageKey.withSuffix("source"), path, storageKey
/*     */           
/* 183 */           .withSuffix("target"), WorldUpdater.getNewDirectoryPath(path), this.field_48741.dataFixer, true, this.dataFixTypes) : 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 189 */         new ChunkPosKeyedStorage(storageKey, path, this.field_48741.dataFixer, true, this.dataFixTypes);
/*     */     }
/*     */     
/*     */     protected boolean update(ChunkPosKeyedStorage chunkPosKeyedStorage, ChunkPos chunkPos, RegistryKey<World> registryKey) {
/* 193 */       NbtCompound nbtCompound = ((Optional<NbtCompound>)chunkPosKeyedStorage.read(chunkPos).join()).orElse(null);
/* 194 */       if (nbtCompound != null) {
/* 195 */         int i = VersionedChunkStorage.getDataVersion(nbtCompound);
/* 196 */         NbtCompound nbtCompound2 = updateNbt(chunkPosKeyedStorage, nbtCompound);
/* 197 */         boolean bl = (i < SharedConstants.getGameVersion().dataVersion().id());
/* 198 */         if (bl || this.field_48741.recreateRegionFiles) {
/* 199 */           if (this.pendingUpdateFuture != null) {
/* 200 */             this.pendingUpdateFuture.join();
/*     */           }
/*     */           
/* 203 */           this.pendingUpdateFuture = chunkPosKeyedStorage.set(chunkPos, nbtCompound2);
/* 204 */           return true;
/*     */         } 
/*     */       } 
/*     */       
/* 208 */       return false;
/*     */     }
/*     */     
/*     */     protected abstract NbtCompound updateNbt(ChunkPosKeyedStorage param1ChunkPosKeyedStorage, NbtCompound param1NbtCompound);
/*     */   }
/*     */   
/*     */   private class EntitiesUpdate extends ChunkPosKeyedStorageUpdate {
/*     */     EntitiesUpdate(WorldUpdater worldUpdater) {
/* 216 */       super(worldUpdater, DataFixTypes.ENTITY_CHUNK, "entities", WorldUpdater.UPGRADING_ENTITIES_TEXT, WorldUpdater.FINISHED_ENTITIES_TEXT);
/*     */     }
/*     */ 
/*     */     
/*     */     protected NbtCompound updateNbt(ChunkPosKeyedStorage storage, NbtCompound nbt) {
/* 221 */       return storage.update(nbt, -1);
/*     */     }
/*     */   }
/*     */   
/*     */   private class PoiUpdate extends ChunkPosKeyedStorageUpdate {
/*     */     PoiUpdate(WorldUpdater worldUpdater) {
/* 227 */       super(worldUpdater, DataFixTypes.POI_CHUNK, "poi", WorldUpdater.UPGRADING_POI_TEXT, WorldUpdater.FINISHED_POI_TEXT);
/*     */     }
/*     */ 
/*     */     
/*     */     protected NbtCompound updateNbt(ChunkPosKeyedStorage storage, NbtCompound nbt) {
/* 232 */       return storage.update(nbt, 1945);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private class RegionUpdate
/*     */     extends Update<VersionedChunkStorage>
/*     */   {
/*     */     RegionUpdate(WorldUpdater worldUpdater) {
/* 241 */       super(worldUpdater, DataFixTypes.CHUNK, "chunk", "region", WorldUpdater.UPGRADING_CHUNKS_TEXT, WorldUpdater.FINISHED_CHUNKS_TEXT);
/*     */     }
/*     */     
/*     */     protected boolean update(VersionedChunkStorage versionedChunkStorage, ChunkPos chunkPos, RegistryKey<World> registryKey) {
/* 245 */       NbtCompound nbtCompound = ((Optional<NbtCompound>)versionedChunkStorage.getNbt(chunkPos).join()).orElse(null);
/* 246 */       if (nbtCompound != null) {
/* 247 */         int i = VersionedChunkStorage.getDataVersion(nbtCompound);
/* 248 */         ChunkGenerator chunkGenerator = ((DimensionOptions)this.field_48738.dimensionOptionsRegistry.getValueOrThrow(RegistryKeys.toDimensionKey(registryKey))).chunkGenerator();
/*     */         
/* 250 */         NbtCompound nbtCompound2 = versionedChunkStorage.updateChunkNbt(registryKey, () -> this.field_48738.persistentStateManager, nbtCompound, chunkGenerator.getCodecKey());
/*     */         
/* 252 */         ChunkPos chunkPos2 = new ChunkPos(nbtCompound2.getInt("xPos", 0), nbtCompound2.getInt("zPos", 0));
/* 253 */         if (!chunkPos2.equals(chunkPos)) {
/* 254 */           WorldUpdater.LOGGER.warn("Chunk {} has invalid position {}", chunkPos, chunkPos2);
/*     */         }
/*     */         
/* 257 */         boolean bl = (i < SharedConstants.getGameVersion().dataVersion().id());
/* 258 */         if (this.field_48738.eraseCache) {
/* 259 */           bl = (bl || nbtCompound2.contains("Heightmaps"));
/* 260 */           nbtCompound2.remove("Heightmaps");
/* 261 */           bl = (bl || nbtCompound2.contains("isLightOn"));
/* 262 */           nbtCompound2.remove("isLightOn");
/* 263 */           NbtList nbtList = nbtCompound2.getListOrEmpty("sections");
/*     */           
/* 265 */           for (int j = 0; j < nbtList.size(); j++) {
/* 266 */             Optional<NbtCompound> optional = nbtList.getCompound(j);
/* 267 */             if (!optional.isEmpty()) {
/* 268 */               NbtCompound nbtCompound3 = optional.get();
/* 269 */               bl = (bl || nbtCompound3.contains("BlockLight"));
/* 270 */               nbtCompound3.remove("BlockLight");
/* 271 */               bl = (bl || nbtCompound3.contains("SkyLight"));
/* 272 */               nbtCompound3.remove("SkyLight");
/*     */             } 
/*     */           } 
/*     */         } 
/*     */         
/* 277 */         if (bl || this.field_48738.recreateRegionFiles) {
/* 278 */           if (this.pendingUpdateFuture != null) {
/* 279 */             this.pendingUpdateFuture.join();
/*     */           }
/*     */           
/* 282 */           this.pendingUpdateFuture = versionedChunkStorage.setNbt(chunkPos, () -> nbtCompound);
/* 283 */           return true;
/*     */         } 
/*     */       } 
/*     */       
/* 287 */       return false;
/*     */     }
/*     */     
/*     */     protected VersionedChunkStorage openStorage(StorageKey storageKey, Path path) {
/* 291 */       return this.field_48738.recreateRegionFiles ? 
/*     */         
/* 293 */         (VersionedChunkStorage)new RecreatedChunkStorage(storageKey.withSuffix("source"), path, storageKey.withSuffix("target"), WorldUpdater.getNewDirectoryPath(path), this.field_48738.dataFixer, true) : 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 481 */         new VersionedChunkStorage(storageKey, path, this.field_48738.dataFixer, true);
/*     */     }
/*     */   }
/*     */   
/*     */   private abstract class Update<T extends AutoCloseable> {
/*     */     private final Text upgradingText;
/*     */     private final Text finishedText;
/*     */     private final String name;
/*     */     private final String targetName;
/*     */     @Nullable
/*     */     protected CompletableFuture<Void> pendingUpdateFuture;
/*     */     protected final DataFixTypes dataFixTypes;
/*     */     
/*     */     Update(WorldUpdater worldUpdater, DataFixTypes dataFixTypes, String name, String targetName, Text upgradingText, Text finishedText) {
/*     */       this.dataFixTypes = dataFixTypes;
/*     */       this.name = name;
/*     */       this.targetName = targetName;
/*     */       this.upgradingText = upgradingText;
/*     */       this.finishedText = finishedText;
/*     */     }
/*     */     
/*     */     public void update() {
/*     */       this.field_48734.totalRegionCount = 0;
/*     */       this.field_48734.totalChunkCount = 0;
/*     */       this.field_48734.upgradedChunkCount = 0;
/*     */       this.field_48734.skippedChunkCount = 0;
/*     */       List<WorldUpdater.WorldData<T>> list = listWoldData();
/*     */       if (this.field_48734.totalChunkCount == 0)
/*     */         return; 
/*     */       float f = this.field_48734.totalRegionCount;
/*     */       this.field_48734.status = this.upgradingText;
/*     */       while (this.field_48734.keepUpgradingChunks) {
/*     */         boolean bl = false;
/*     */         float g = 0.0F;
/*     */         for (WorldUpdater.WorldData<T> worldData : list) {
/*     */           RegistryKey<World> registryKey = worldData.dimensionKey;
/*     */           ListIterator<WorldUpdater.Region> listIterator = worldData.files;
/*     */           AutoCloseable autoCloseable = (AutoCloseable)worldData.storage;
/*     */           if (listIterator.hasNext()) {
/*     */             WorldUpdater.Region region = listIterator.next();
/*     */             boolean bl2 = true;
/*     */             for (ChunkPos chunkPos : region.chunksToUpgrade) {
/*     */               bl2 = (bl2 && update(registryKey, (T)autoCloseable, chunkPos));
/*     */               bl = true;
/*     */             } 
/*     */             if (this.field_48734.recreateRegionFiles)
/*     */               if (bl2) {
/*     */                 recreate(region.file);
/*     */               } else {
/*     */                 WorldUpdater.LOGGER.error("Failed to convert region file {}", region.file.getPath());
/*     */               }  
/*     */           } 
/*     */           float h = listIterator.nextIndex() / f;
/*     */           this.field_48734.dimensionProgress.put(registryKey, h);
/*     */           g += h;
/*     */         } 
/*     */         this.field_48734.progress = g;
/*     */         if (!bl)
/*     */           break; 
/*     */       } 
/*     */       this.field_48734.status = this.finishedText;
/*     */       for (WorldUpdater.WorldData<T> worldData2 : list) {
/*     */         try {
/*     */           ((AutoCloseable)worldData2.storage).close();
/*     */         } catch (Exception exception) {
/*     */           WorldUpdater.LOGGER.error("Error upgrading chunk", exception);
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/*     */     private List<WorldUpdater.WorldData<T>> listWoldData() {
/*     */       List<WorldUpdater.WorldData<T>> list = Lists.newArrayList();
/*     */       for (RegistryKey<World> registryKey : this.field_48734.worldKeys) {
/*     */         StorageKey storageKey = new StorageKey(this.field_48734.session.getDirectoryName(), registryKey, this.name);
/*     */         Path path = this.field_48734.session.getWorldDirectory(registryKey).resolve(this.targetName);
/*     */         T autoCloseable = openStorage(storageKey, path);
/*     */         ListIterator<WorldUpdater.Region> listIterator = enumerateRegions(storageKey, path);
/*     */         list.add(new WorldUpdater.WorldData<>(registryKey, autoCloseable, listIterator));
/*     */       } 
/*     */       return list;
/*     */     }
/*     */     
/*     */     private ListIterator<WorldUpdater.Region> enumerateRegions(StorageKey key, Path regionDirectory) {
/*     */       List<WorldUpdater.Region> list = listRegions(key, regionDirectory);
/*     */       this.field_48734.totalRegionCount += list.size();
/*     */       this.field_48734.totalChunkCount += list.stream().mapToInt(region -> region.chunksToUpgrade.size()).sum();
/*     */       return list.listIterator();
/*     */     }
/*     */     
/*     */     private static List<WorldUpdater.Region> listRegions(StorageKey key, Path regionDirectory) {
/*     */       File[] files = regionDirectory.toFile().listFiles((file, name) -> name.endsWith(".mca"));
/*     */       if (files == null)
/*     */         return List.of(); 
/*     */       List<WorldUpdater.Region> list = Lists.newArrayList();
/*     */       for (File file : files) {
/*     */         Matcher matcher = WorldUpdater.REGION_FILE_PATTERN.matcher(file.getName());
/*     */         if (matcher.matches()) {
/*     */           int i = Integer.parseInt(matcher.group(1)) << 5;
/*     */           int j = Integer.parseInt(matcher.group(2)) << 5;
/*     */           List<ChunkPos> list2 = Lists.newArrayList();
/*     */           try {
/*     */             RegionFile regionFile = new RegionFile(key, file.toPath(), regionDirectory, true);
/*     */             try {
/*     */               for (int k = 0; k < 32; k++) {
/*     */                 for (int l = 0; l < 32; l++) {
/*     */                   ChunkPos chunkPos = new ChunkPos(k + i, l + j);
/*     */                   if (regionFile.isChunkValid(chunkPos))
/*     */                     list2.add(chunkPos); 
/*     */                 } 
/*     */               } 
/*     */               if (!list2.isEmpty())
/*     */                 list.add(new WorldUpdater.Region(regionFile, list2)); 
/*     */               regionFile.close();
/*     */             } catch (Throwable throwable) {
/*     */               try {
/*     */                 regionFile.close();
/*     */               } catch (Throwable throwable1) {
/*     */                 throwable.addSuppressed(throwable1);
/*     */               } 
/*     */               throw throwable;
/*     */             } 
/*     */           } catch (Throwable throwable) {
/*     */             WorldUpdater.LOGGER.error("Failed to read chunks from region file {}", file.toPath(), throwable);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       return list;
/*     */     }
/*     */     
/*     */     private boolean update(RegistryKey<World> worldKey, T storage, ChunkPos chunkPos) {
/*     */       boolean bl = false;
/*     */       try {
/*     */         bl = update(storage, chunkPos, worldKey);
/*     */       } catch (CrashException|java.util.concurrent.CompletionException runtimeException) {
/*     */         Throwable throwable = runtimeException.getCause();
/*     */         if (throwable instanceof IOException) {
/*     */           WorldUpdater.LOGGER.error("Error upgrading chunk {}", chunkPos, throwable);
/*     */         } else {
/*     */           throw runtimeException;
/*     */         } 
/*     */       } 
/*     */       if (bl) {
/*     */         this.field_48734.upgradedChunkCount++;
/*     */       } else {
/*     */         this.field_48734.skippedChunkCount++;
/*     */       } 
/*     */       return bl;
/*     */     }
/*     */     
/*     */     private void recreate(RegionFile regionFile) {
/*     */       if (!this.field_48734.recreateRegionFiles)
/*     */         return; 
/*     */       if (this.pendingUpdateFuture != null)
/*     */         this.pendingUpdateFuture.join(); 
/*     */       Path path = regionFile.getPath();
/*     */       Path path2 = path.getParent();
/*     */       Path path3 = WorldUpdater.getNewDirectoryPath(path2).resolve(path.getFileName().toString());
/*     */       try {
/*     */         if (path3.toFile().exists()) {
/*     */           Files.delete(path);
/*     */           Files.move(path3, path, new java.nio.file.CopyOption[0]);
/*     */         } else {
/*     */           WorldUpdater.LOGGER.error("Failed to replace an old region file. New file {} does not exist.", path3);
/*     */         } 
/*     */       } catch (IOException iOException) {
/*     */         WorldUpdater.LOGGER.error("Failed to replace an old region file", iOException);
/*     */       } 
/*     */     }
/*     */     
/*     */     protected abstract T openStorage(StorageKey param1StorageKey, Path param1Path);
/*     */     
/*     */     protected abstract boolean update(T param1T, ChunkPos param1ChunkPos, RegistryKey<World> param1RegistryKey);
/*     */   }
/*     */   
/*     */   static final class Region extends Record {
/*     */     final RegionFile file;
/*     */     final List<ChunkPos> chunksToUpgrade;
/*     */     
/*     */     Region(RegionFile regionFile, List<ChunkPos> list) {
/*     */       this.file = regionFile;
/*     */       this.chunksToUpgrade = list;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/updater/WorldUpdater$Region;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/updater/WorldUpdater$Region;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/updater/WorldUpdater$Region;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/updater/WorldUpdater$Region;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/updater/WorldUpdater$Region;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/updater/WorldUpdater$Region;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public RegionFile file() {
/*     */       return this.file;
/*     */     }
/*     */     
/*     */     public List<ChunkPos> chunksToUpgrade() {
/*     */       return this.chunksToUpgrade;
/*     */     }
/*     */   }
/*     */   
/*     */   static final class WorldData<T> extends Record {
/*     */     final RegistryKey<World> dimensionKey;
/*     */     final T storage;
/*     */     final ListIterator<WorldUpdater.Region> files;
/*     */     
/*     */     WorldData(RegistryKey<World> registryKey, T object, ListIterator<WorldUpdater.Region> listIterator) {
/*     */       this.dimensionKey = registryKey;
/*     */       this.storage = object;
/*     */       this.files = listIterator;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/updater/WorldUpdater$WorldData;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/updater/WorldUpdater$WorldData;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/world/updater/WorldUpdater$WorldData<TT;>;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/updater/WorldUpdater$WorldData;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/updater/WorldUpdater$WorldData;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/world/updater/WorldUpdater$WorldData<TT;>;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/updater/WorldUpdater$WorldData;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/updater/WorldUpdater$WorldData;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/world/updater/WorldUpdater$WorldData<TT;>;
/*     */     }
/*     */     
/*     */     public RegistryKey<World> dimensionKey() {
/*     */       return this.dimensionKey;
/*     */     }
/*     */     
/*     */     public T storage() {
/*     */       return this.storage;
/*     */     }
/*     */     
/*     */     public ListIterator<WorldUpdater.Region> files() {
/*     */       return this.files;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\worl\\updater\WorldUpdater.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */