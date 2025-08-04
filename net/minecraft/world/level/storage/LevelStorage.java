/*     */ package net.minecraft.world.level.storage;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.google.common.io.Files;
/*     */ import com.mojang.datafixers.DataFixer;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.Lifecycle;
/*     */ import java.io.BufferedOutputStream;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.IOException;
/*     */ import java.io.UncheckedIOException;
/*     */ import java.nio.file.FileVisitResult;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.InvalidPathException;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.PathMatcher;
/*     */ import java.nio.file.Paths;
/*     */ import java.nio.file.SimpleFileVisitor;
/*     */ import java.nio.file.attribute.BasicFileAttributes;
/*     */ import java.nio.file.attribute.FileAttribute;
/*     */ import java.time.Instant;
/*     */ import java.time.LocalDateTime;
/*     */ import java.time.format.DateTimeFormatter;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.Stream;
/*     */ import java.util.zip.ZipEntry;
/*     */ import java.util.zip.ZipOutputStream;
/*     */ import net.minecraft.datafixer.DataFixTypes;
/*     */ import net.minecraft.datafixer.Schemas;
/*     */ import net.minecraft.nbt.InvalidNbtException;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtHelper;
/*     */ import net.minecraft.nbt.NbtIo;
/*     */ import net.minecraft.nbt.NbtOps;
/*     */ import net.minecraft.nbt.NbtSizeTracker;
/*     */ import net.minecraft.nbt.scanner.ExclusiveNbtCollector;
/*     */ import net.minecraft.nbt.scanner.NbtScanQuery;
/*     */ import net.minecraft.nbt.scanner.NbtScanner;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryOps;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.resource.DataConfiguration;
/*     */ import net.minecraft.resource.ResourcePackManager;
/*     */ import net.minecraft.resource.featuretoggle.FeatureFlags;
/*     */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*     */ import net.minecraft.server.SaveLoading;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.DateTimeFormatters;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.WorldSavePath;
/*     */ import net.minecraft.util.crash.CrashException;
/*     */ import net.minecraft.util.crash.CrashMemoryReserve;
/*     */ import net.minecraft.util.crash.CrashReport;
/*     */ import net.minecraft.util.crash.CrashReportSection;
/*     */ import net.minecraft.util.path.AllowedSymlinkPathMatcher;
/*     */ import net.minecraft.util.path.PathUtil;
/*     */ import net.minecraft.util.path.SymlinkEntry;
/*     */ import net.minecraft.util.path.SymlinkFinder;
/*     */ import net.minecraft.util.path.SymlinkValidationException;
/*     */ import net.minecraft.world.PlayerSaveHandler;
/*     */ import net.minecraft.world.SaveProperties;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.dimension.DimensionOptions;
/*     */ import net.minecraft.world.dimension.DimensionOptionsRegistryHolder;
/*     */ import net.minecraft.world.dimension.DimensionType;
/*     */ import net.minecraft.world.level.LevelInfo;
/*     */ import net.minecraft.world.level.LevelProperties;
/*     */ import net.minecraft.world.level.WorldGenSettings;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class LevelStorage {
/*  88 */   static final Logger LOGGER = LogUtils.getLogger(); static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatters.create(); public static final String DATA_KEY = "Data"; private static final PathMatcher DEFAULT_ALLOWED_SYMLINK_MATCHER = path -> false;
/*     */   public static final String ALLOWED_SYMLINKS_FILE_NAME = "allowed_symlinks.txt";
/*     */   private static final int MAX_LEVEL_DATA_SIZE = 104857600;
/*     */   private static final int RECOMMENDED_USABLE_SPACE_BYTES = 67108864;
/*     */   private final Path savesDirectory;
/*     */   private final Path backupsDirectory;
/*     */   final DataFixer dataFixer;
/*     */   private final SymlinkFinder symlinkFinder;
/*     */   
/*     */   public LevelStorage(Path savesDirectory, Path backupsDirectory, SymlinkFinder symlinkFinder, DataFixer dataFixer) {
/*  98 */     this.dataFixer = dataFixer;
/*     */     
/*     */     try {
/* 101 */       PathUtil.createDirectories(savesDirectory);
/* 102 */     } catch (IOException iOException) {
/* 103 */       throw new UncheckedIOException(iOException);
/*     */     } 
/*     */     
/* 106 */     this.savesDirectory = savesDirectory;
/* 107 */     this.backupsDirectory = backupsDirectory;
/* 108 */     this.symlinkFinder = symlinkFinder;
/*     */   }
/*     */   
/*     */   public static SymlinkFinder createSymlinkFinder(Path allowedSymlinksFile) {
/* 112 */     if (Files.exists(allowedSymlinksFile, new java.nio.file.LinkOption[0])) {
/*     */ 
/*     */       
/*     */       try { 
/*     */ 
/*     */ 
/*     */         
/* 119 */         BufferedReader bufferedReader = Files.newBufferedReader(allowedSymlinksFile);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 135 */         try { SymlinkFinder symlinkFinder = new SymlinkFinder((PathMatcher)AllowedSymlinkPathMatcher.fromReader(bufferedReader));
/* 136 */           if (bufferedReader != null) bufferedReader.close();  return symlinkFinder; } catch (Throwable throwable) { if (bufferedReader != null) try { bufferedReader.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (Exception exception)
/* 137 */       { LOGGER.error("Failed to parse {}, disallowing all symbolic links", "allowed_symlinks.txt", exception); }
/*     */     
/*     */     }
/*     */     
/* 141 */     return new SymlinkFinder(DEFAULT_ALLOWED_SYMLINK_MATCHER);
/*     */   }
/*     */   
/*     */   public static LevelStorage create(Path path) {
/* 145 */     SymlinkFinder symlinkFinder = createSymlinkFinder(path.resolve("allowed_symlinks.txt"));
/* 146 */     return new LevelStorage(path, path.resolve("../backups"), symlinkFinder, Schemas.getFixer());
/*     */   }
/*     */   
/*     */   public static DataConfiguration parseDataPackSettings(Dynamic<?> dynamic) {
/* 150 */     Objects.requireNonNull(LOGGER); return DataConfiguration.CODEC.parse(dynamic).resultOrPartial(LOGGER::error).orElse(DataConfiguration.SAFE_MODE);
/*     */   }
/*     */   
/*     */   public static SaveLoading.DataPacks parseDataPacks(Dynamic<?> dynamic, ResourcePackManager dataPackManager, boolean safeMode) {
/* 154 */     return new SaveLoading.DataPacks(dataPackManager, parseDataPackSettings(dynamic), safeMode, false);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static ParsedSaveProperties parseSaveProperties(Dynamic<?> dynamic, DataConfiguration dataConfiguration, Registry<DimensionOptions> dimensionsRegistry, RegistryWrapper.WrapperLookup registries) {
/* 160 */     Dynamic<?> dynamic2 = RegistryOps.withRegistry(dynamic, registries);
/* 161 */     Dynamic<?> dynamic3 = dynamic2.get("WorldGenSettings").orElseEmptyMap();
/* 162 */     WorldGenSettings worldGenSettings = (WorldGenSettings)WorldGenSettings.CODEC.parse(dynamic3).getOrThrow();
/* 163 */     LevelInfo levelInfo = LevelInfo.fromDynamic(dynamic2, dataConfiguration);
/* 164 */     DimensionOptionsRegistryHolder.DimensionsConfig dimensionsConfig = worldGenSettings.dimensionOptionsRegistryHolder().toConfig(dimensionsRegistry);
/* 165 */     Lifecycle lifecycle = dimensionsConfig.getLifecycle().add(registries.getLifecycle());
/*     */     
/* 167 */     LevelProperties levelProperties = LevelProperties.readProperties(dynamic2, levelInfo, dimensionsConfig.specialWorldProperty(), worldGenSettings.generatorOptions(), lifecycle);
/*     */     
/* 169 */     return new ParsedSaveProperties((SaveProperties)levelProperties, dimensionsConfig);
/*     */   }
/*     */   
/*     */   public String getFormatName() {
/* 173 */     return "Anvil";
/*     */   }
/*     */   
/*     */   public LevelList getLevelList() throws LevelStorageException {
/* 177 */     if (!Files.isDirectory(this.savesDirectory, new java.nio.file.LinkOption[0])) {
/* 178 */       throw new LevelStorageException(Text.translatable("selectWorld.load_folder_access"));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 193 */     try { Stream<Path> stream = Files.list(this.savesDirectory);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       try { List<LevelSave> list = stream.filter(path -> Files.isDirectory(path, new java.nio.file.LinkOption[0])).map(LevelSave::new).filter(levelSave -> (Files.isRegularFile(levelSave.getLevelDatPath(), new java.nio.file.LinkOption[0]) || Files.isRegularFile(levelSave.getLevelDatOldPath(), new java.nio.file.LinkOption[0]))).toList();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 209 */         LevelList levelList = new LevelList(list);
/* 210 */         if (stream != null) stream.close();  return levelList; } catch (Throwable throwable) { if (stream != null) try { stream.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (IOException iOException)
/* 211 */     { throw new LevelStorageException(Text.translatable("selectWorld.load_folder_access")); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public CompletableFuture<List<LevelSummary>> loadSummaries(LevelList levels) {
/* 217 */     List<CompletableFuture<LevelSummary>> list = new ArrayList<>(levels.levels.size());
/*     */     
/* 219 */     for (Iterator<LevelSave> iterator = levels.levels.iterator(); iterator.hasNext(); ) { LevelSave levelSave = iterator.next();
/* 220 */       list.add(CompletableFuture.supplyAsync(() -> {
/*     */               boolean bl;
/*     */               try {
/*     */                 bl = SessionLock.isLocked(levelSave.path());
/* 224 */               } catch (Exception exception) {
/*     */                 LOGGER.warn("Failed to read {} lock", levelSave.path(), exception);
/*     */                 
/*     */                 return null;
/*     */               } 
/*     */               try {
/*     */                 return readSummary(levelSave, bl);
/* 231 */               } catch (OutOfMemoryError outOfMemoryError) {
/*     */                 CrashMemoryReserve.releaseMemory();
/*     */                 
/*     */                 String string = "Ran out of memory trying to read summary of world folder \"" + levelSave.getRootPath() + "\"";
/*     */                 LOGGER.error(LogUtils.FATAL_MARKER, string);
/*     */                 OutOfMemoryError outOfMemoryError2 = new OutOfMemoryError("Ran out of memory reading level data");
/*     */                 outOfMemoryError2.initCause(outOfMemoryError);
/*     */                 CrashReport crashReport = CrashReport.create(outOfMemoryError2, string);
/*     */                 CrashReportSection crashReportSection = crashReport.addElement("World details");
/*     */                 crashReportSection.add("Folder Name", levelSave.getRootPath());
/*     */                 try {
/*     */                   long l = Files.size(levelSave.getLevelDatPath());
/*     */                   crashReportSection.add("level.dat size", Long.valueOf(l));
/* 244 */                 } catch (IOException iOException) {
/*     */                   crashReportSection.add("level.dat size", iOException);
/*     */                 } 
/*     */                 
/*     */                 throw new CrashException(crashReport);
/*     */               } 
/* 250 */             }Util.getMainWorkerExecutor().named("loadLevelSummaries"))); }
/*     */ 
/*     */     
/* 253 */     return Util.combineCancellable(list).thenApply(summaries -> summaries.stream().filter(Objects::nonNull).sorted().toList());
/*     */   }
/*     */   
/*     */   private int getCurrentVersion() {
/* 257 */     return 19133;
/*     */   }
/*     */   
/*     */   static NbtCompound readLevelProperties(Path path) throws IOException {
/* 261 */     return NbtIo.readCompressed(path, NbtSizeTracker.of(104857600L));
/*     */   }
/*     */   
/*     */   static Dynamic<?> readLevelProperties(Path path, DataFixer dataFixer) throws IOException {
/* 265 */     NbtCompound nbtCompound = readLevelProperties(path);
/* 266 */     NbtCompound nbtCompound2 = nbtCompound.getCompoundOrEmpty("Data");
/* 267 */     int i = NbtHelper.getDataVersion(nbtCompound2, -1);
/* 268 */     dynamic = DataFixTypes.LEVEL.update(dataFixer, new Dynamic((DynamicOps)NbtOps.INSTANCE, nbtCompound2), i);
/* 269 */     dynamic = dynamic.update("Player", dynamic -> DataFixTypes.PLAYER.update(dataFixer, dynamic, i));
/* 270 */     return dynamic.update("WorldGenSettings", dynamic -> DataFixTypes.WORLD_GEN_SETTINGS.update(dataFixer, dynamic, i));
/*     */   }
/*     */   
/*     */   private LevelSummary readSummary(LevelSave save, boolean locked) {
/* 274 */     Path path = save.getLevelDatPath();
/* 275 */     if (Files.exists(path, new java.nio.file.LinkOption[0])) {
/*     */       try {
/* 277 */         if (Files.isSymbolicLink(path)) {
/* 278 */           List<SymlinkEntry> list = this.symlinkFinder.validate(path);
/* 279 */           if (!list.isEmpty()) {
/* 280 */             LOGGER.warn("{}", SymlinkValidationException.getMessage(path, list));
/* 281 */             return new LevelSummary.SymlinkLevelSummary(save.getRootPath(), save.getIconPath());
/*     */           } 
/*     */         } 
/*     */         
/* 285 */         NbtElement nbtElement = loadCompactLevelData(path); if (nbtElement instanceof NbtCompound) { NbtCompound nbtCompound = (NbtCompound)nbtElement;
/* 286 */           NbtCompound nbtCompound2 = nbtCompound.getCompoundOrEmpty("Data");
/* 287 */           int i = NbtHelper.getDataVersion(nbtCompound2, -1);
/* 288 */           Dynamic<?> dynamic = DataFixTypes.LEVEL_SUMMARY.update(this.dataFixer, new Dynamic((DynamicOps)NbtOps.INSTANCE, nbtCompound2), i);
/* 289 */           return parseSummary(dynamic, save, locked); }
/*     */ 
/*     */         
/* 292 */         LOGGER.warn("Invalid root tag in {}", path);
/* 293 */       } catch (Exception exception) {
/* 294 */         LOGGER.error("Exception reading {}", path, exception);
/*     */       } 
/*     */     }
/*     */     
/* 298 */     return new LevelSummary.RecoveryWarning(save.getRootPath(), save.getIconPath(), getLastModifiedTime(save));
/*     */   }
/*     */   
/*     */   private static long getLastModifiedTime(LevelSave save) {
/* 302 */     Instant instant = getLastModifiedTime(save.getLevelDatPath());
/* 303 */     if (instant == null) {
/* 304 */       instant = getLastModifiedTime(save.getLevelDatOldPath());
/*     */     }
/*     */     
/* 307 */     return (instant == null) ? -1L : instant.toEpochMilli();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   static Instant getLastModifiedTime(Path path) {
/*     */     try {
/* 313 */       return Files.getLastModifiedTime(path, new java.nio.file.LinkOption[0]).toInstant();
/* 314 */     } catch (IOException iOException) {
/* 315 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   LevelSummary parseSummary(Dynamic<?> dynamic, LevelSave save, boolean locked) {
/* 320 */     SaveVersionInfo saveVersionInfo = SaveVersionInfo.fromDynamic(dynamic);
/* 321 */     int i = saveVersionInfo.getLevelFormatVersion();
/* 322 */     if (i == 19132 || i == 19133) {
/*     */ 
/*     */       
/* 325 */       boolean bl = (i != getCurrentVersion());
/* 326 */       Path path = save.getIconPath();
/* 327 */       DataConfiguration dataConfiguration = parseDataPackSettings(dynamic);
/* 328 */       LevelInfo levelInfo = LevelInfo.fromDynamic(dynamic, dataConfiguration);
/* 329 */       FeatureSet featureSet = parseEnabledFeatures(dynamic);
/* 330 */       boolean bl2 = FeatureFlags.isNotVanilla(featureSet);
/* 331 */       return new LevelSummary(levelInfo, saveVersionInfo, save.getRootPath(), bl, locked, bl2, path);
/*     */     } 
/*     */     throw new InvalidNbtException("Unknown data version: " + Integer.toHexString(i));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static FeatureSet parseEnabledFeatures(Dynamic<?> levelData) {
/* 339 */     Set<Identifier> set = (Set<Identifier>)levelData.get("enabled_features").asStream().flatMap(featureFlag -> featureFlag.asString().result().map(Identifier::tryParse).stream()).collect(Collectors.toSet());
/* 340 */     return FeatureFlags.FEATURE_MANAGER.featureSetOf(set, id -> {
/*     */         
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private static NbtElement loadCompactLevelData(Path path) throws IOException {
/* 351 */     ExclusiveNbtCollector exclusiveNbtCollector = new ExclusiveNbtCollector(new NbtScanQuery[] { new NbtScanQuery("Data", NbtCompound.TYPE, "Player"), new NbtScanQuery("Data", NbtCompound.TYPE, "WorldGenSettings") });
/*     */     
/* 353 */     NbtIo.scanCompressed(path, (NbtScanner)exclusiveNbtCollector, NbtSizeTracker.of(104857600L));
/* 354 */     return exclusiveNbtCollector.getRoot();
/*     */   }
/*     */   
/*     */   public boolean isLevelNameValid(String name) {
/*     */     try {
/* 359 */       Path path = resolve(name);
/* 360 */       Files.createDirectory(path, (FileAttribute<?>[])new FileAttribute[0]);
/* 361 */       Files.deleteIfExists(path);
/* 362 */       return true;
/* 363 */     } catch (IOException iOException) {
/* 364 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean levelExists(String name) {
/*     */     try {
/* 370 */       return Files.isDirectory(resolve(name), new java.nio.file.LinkOption[0]);
/* 371 */     } catch (InvalidPathException invalidPathException) {
/* 372 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   public Path resolve(String name) {
/* 377 */     return this.savesDirectory.resolve(name);
/*     */   }
/*     */   
/*     */   public Path getSavesDirectory() {
/* 381 */     return this.savesDirectory;
/*     */   }
/*     */   
/*     */   public Path getBackupsDirectory() {
/* 385 */     return this.backupsDirectory;
/*     */   }
/*     */   
/*     */   public Session createSession(String directoryName) throws IOException, SymlinkValidationException {
/* 389 */     Path path = resolve(directoryName);
/* 390 */     List<SymlinkEntry> list = this.symlinkFinder.collect(path, true);
/* 391 */     if (!list.isEmpty()) {
/* 392 */       throw new SymlinkValidationException(path, list);
/*     */     }
/* 394 */     return new Session(this, directoryName, path);
/*     */   }
/*     */ 
/*     */   
/*     */   public Session createSessionWithoutSymlinkCheck(String directoryName) throws IOException {
/* 399 */     Path path = resolve(directoryName);
/* 400 */     return new Session(this, directoryName, path);
/*     */   }
/*     */   
/*     */   public SymlinkFinder getSymlinkFinder() {
/* 404 */     return this.symlinkFinder;
/*     */   } public static final class LevelList extends Record implements Iterable<LevelSave> { final List<LevelStorage.LevelSave> levels;
/*     */     public LevelList(List<LevelStorage.LevelSave> list) {
/*     */       this.levels = list;
/*     */     }
/*     */     public boolean isEmpty() {
/* 410 */       return this.levels.isEmpty();
/*     */     }
/*     */     
/*     */     public Iterator<LevelStorage.LevelSave> iterator() {
/* 414 */       return this.levels.iterator();
/*     */     } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/level/storage/LevelStorage$LevelList;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/level/storage/LevelStorage$LevelList; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/level/storage/LevelStorage$LevelList;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/level/storage/LevelStorage$LevelList; } public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/level/storage/LevelStorage$LevelList;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/level/storage/LevelStorage$LevelList;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     } public List<LevelStorage.LevelSave> levels() {
/*     */       return this.levels;
/*     */     } }
/*     */    public static final class LevelSave extends Record { final Path path; public String getRootPath() {
/* 421 */       return this.path.getFileName().toString();
/*     */     } public LevelSave(Path path) {
/*     */       this.path = path;
/*     */     } public Path getLevelDatPath() {
/* 425 */       return getPath(WorldSavePath.LEVEL_DAT);
/*     */     }
/*     */     
/*     */     public Path getLevelDatOldPath() {
/* 429 */       return getPath(WorldSavePath.LEVEL_DAT_OLD);
/*     */     }
/*     */     
/*     */     public Path getCorruptedLevelDatPath(LocalDateTime dateTime) {
/* 433 */       return this.path.resolve(WorldSavePath.LEVEL_DAT.getRelativePath() + "_corrupted_" + WorldSavePath.LEVEL_DAT.getRelativePath());
/*     */     }
/*     */     
/*     */     public Path getRawLevelDatPath(LocalDateTime dateTime) {
/* 437 */       return this.path.resolve(WorldSavePath.LEVEL_DAT.getRelativePath() + "_raw_" + WorldSavePath.LEVEL_DAT.getRelativePath());
/*     */     }
/*     */     
/*     */     public Path getIconPath() {
/* 441 */       return getPath(WorldSavePath.ICON_PNG);
/*     */     }
/*     */     
/*     */     public Path getSessionLockPath() {
/* 445 */       return getPath(WorldSavePath.SESSION_LOCK);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/level/storage/LevelStorage$LevelSave;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/level/storage/LevelStorage$LevelSave;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/level/storage/LevelStorage$LevelSave;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/level/storage/LevelStorage$LevelSave;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Path getPath(WorldSavePath savePath)
/*     */     {
/* 690 */       return this.path.resolve(savePath.getRelativePath()); } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/level/storage/LevelStorage$LevelSave;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/level/storage/LevelStorage$LevelSave;
/* 690 */       //   0	8	1	object	Ljava/lang/Object; } public Path path() { return this.path; } } public class Session implements AutoCloseable { @Nullable public Instant getLastModifiedTime(boolean old) { return LevelStorage.getLastModifiedTime(old ? this.directory.getLevelDatOldPath() : this.directory.getLevelDatPath()); }
/*     */ 
/*     */     
/*     */     final SessionLock lock;
/*     */     final LevelStorage.LevelSave directory;
/*     */     private final String directoryName;
/*     */     private final Map<WorldSavePath, Path> paths;
/*     */     
/*     */     Session(LevelStorage levelStorage, String directoryName, Path path) throws IOException {
/*     */       this.paths = Maps.newHashMap();
/*     */       this.directoryName = directoryName;
/*     */       this.directory = new LevelStorage.LevelSave(path);
/*     */       this.lock = SessionLock.create(path);
/*     */     }
/*     */     
/*     */     public long getUsableSpace() {
/*     */       try {
/*     */         return Files.getFileStore(this.directory.path).getUsableSpace();
/*     */       } catch (Exception exception) {
/*     */         return Long.MAX_VALUE;
/*     */       } 
/*     */     }
/*     */     
/*     */     public boolean shouldShowLowDiskSpaceWarning() {
/*     */       return (getUsableSpace() < 67108864L);
/*     */     }
/*     */     
/*     */     public void tryClose() {
/*     */       try {
/*     */         close();
/*     */       } catch (IOException iOException) {
/*     */         LevelStorage.LOGGER.warn("Failed to unlock access to level {}", getDirectoryName(), iOException);
/*     */       } 
/*     */     }
/*     */     
/*     */     public LevelStorage getLevelStorage() {
/*     */       return this.field_23766;
/*     */     }
/*     */     
/*     */     public LevelStorage.LevelSave getDirectory() {
/*     */       return this.directory;
/*     */     }
/*     */     
/*     */     public String getDirectoryName() {
/*     */       return this.directoryName;
/*     */     }
/*     */     
/*     */     public Path getDirectory(WorldSavePath savePath) {
/*     */       Objects.requireNonNull(this.directory);
/*     */       return this.paths.computeIfAbsent(savePath, this.directory::getPath);
/*     */     }
/*     */     
/*     */     public Path getWorldDirectory(RegistryKey<World> key) {
/*     */       return DimensionType.getSaveDirectory(key, this.directory.path());
/*     */     }
/*     */     
/*     */     private void checkValid() {
/*     */       if (!this.lock.isValid())
/*     */         throw new IllegalStateException("Lock is no longer valid"); 
/*     */     }
/*     */     
/*     */     public PlayerSaveHandler createSaveHandler() {
/*     */       checkValid();
/*     */       return new PlayerSaveHandler(this, this.field_23766.dataFixer);
/*     */     }
/*     */     
/*     */     public LevelSummary getLevelSummary(Dynamic<?> dynamic) {
/*     */       checkValid();
/*     */       return this.field_23766.parseSummary(dynamic, this.directory, false);
/*     */     }
/*     */     
/*     */     public Dynamic<?> readLevelProperties() throws IOException {
/*     */       return readLevelProperties(false);
/*     */     }
/*     */     
/*     */     public Dynamic<?> readOldLevelProperties() throws IOException {
/*     */       return readLevelProperties(true);
/*     */     }
/*     */     
/*     */     private Dynamic<?> readLevelProperties(boolean old) throws IOException {
/*     */       checkValid();
/*     */       return LevelStorage.readLevelProperties(old ? this.directory.getLevelDatOldPath() : this.directory.getLevelDatPath(), this.field_23766.dataFixer);
/*     */     }
/*     */     
/*     */     public void backupLevelDataFile(DynamicRegistryManager registryManager, SaveProperties saveProperties) {
/*     */       backupLevelDataFile(registryManager, saveProperties, null);
/*     */     }
/*     */     
/*     */     public void backupLevelDataFile(DynamicRegistryManager registryManager, SaveProperties saveProperties, @Nullable NbtCompound nbt) {
/*     */       NbtCompound nbtCompound = saveProperties.cloneWorldNbt(registryManager, nbt);
/*     */       NbtCompound nbtCompound2 = new NbtCompound();
/*     */       nbtCompound2.put("Data", (NbtElement)nbtCompound);
/*     */       save(nbtCompound2);
/*     */     }
/*     */     
/*     */     private void save(NbtCompound nbt) {
/*     */       Path path = this.directory.path();
/*     */       try {
/*     */         Path path2 = Files.createTempFile(path, "level", ".dat", (FileAttribute<?>[])new FileAttribute[0]);
/*     */         NbtIo.writeCompressed(nbt, path2);
/*     */         Path path3 = this.directory.getLevelDatOldPath();
/*     */         Path path4 = this.directory.getLevelDatPath();
/*     */         Util.backupAndReplace(path4, path2, path3);
/*     */       } catch (Exception exception) {
/*     */         LevelStorage.LOGGER.error("Failed to save level {}", path, exception);
/*     */       } 
/*     */     }
/*     */     
/*     */     public Optional<Path> getIconFile() {
/*     */       return !this.lock.isValid() ? Optional.empty() : Optional.of(this.directory.getIconPath());
/*     */     }
/*     */     
/*     */     public void deleteSessionLock() throws IOException {
/*     */       checkValid();
/*     */       Path path = this.directory.getSessionLockPath();
/*     */       LevelStorage.LOGGER.info("Deleting level {}", this.directoryName);
/*     */       for (int i = 1; i <= 5; i++) {
/*     */         LevelStorage.LOGGER.info("Attempt {}...", Integer.valueOf(i));
/*     */         try {
/*     */           Files.walkFileTree(this.directory.path(), new SimpleFileVisitor<Path>(this, path) {
/*     */                 public FileVisitResult visitFile(Path path, BasicFileAttributes basicFileAttributes) throws IOException {
/*     */                   if (!path.equals(this.field_23770)) {
/*     */                     LevelStorage.LOGGER.debug("Deleting {}", path);
/*     */                     Files.delete(path);
/*     */                   } 
/*     */                   return FileVisitResult.CONTINUE;
/*     */                 }
/*     */                 
/*     */                 public FileVisitResult postVisitDirectory(Path path, @Nullable IOException iOException) throws IOException {
/*     */                   if (iOException != null)
/*     */                     throw iOException; 
/*     */                   if (path.equals(this.field_23771.directory.path())) {
/*     */                     this.field_23771.lock.close();
/*     */                     Files.deleteIfExists(this.field_23770);
/*     */                   } 
/*     */                   Files.delete(path);
/*     */                   return FileVisitResult.CONTINUE;
/*     */                 }
/*     */               });
/*     */           break;
/*     */         } catch (IOException iOException) {
/*     */           if (i < 5) {
/*     */             LevelStorage.LOGGER.warn("Failed to delete {}", this.directory.path(), iOException);
/*     */             try {
/*     */               Thread.sleep(500L);
/*     */             } catch (InterruptedException interruptedException) {}
/*     */           } else {
/*     */             throw iOException;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/*     */     public void save(String name) throws IOException {
/*     */       save(nbt -> nbt.putString("LevelName", string.trim()));
/*     */     }
/*     */     
/*     */     public void removePlayerAndSave(String name) throws IOException {
/*     */       save(nbt -> {
/*     */             nbt.putString("LevelName", string.trim());
/*     */             nbt.remove("Player");
/*     */           });
/*     */     }
/*     */     
/*     */     private void save(Consumer<NbtCompound> nbtProcessor) throws IOException {
/*     */       checkValid();
/*     */       NbtCompound nbtCompound = LevelStorage.readLevelProperties(this.directory.getLevelDatPath());
/*     */       nbtProcessor.accept(nbtCompound.getCompoundOrEmpty("Data"));
/*     */       save(nbtCompound);
/*     */     }
/*     */     
/*     */     public long createBackup() throws IOException {
/*     */       checkValid();
/*     */       String string = LocalDateTime.now().format(LevelStorage.TIME_FORMATTER) + "_" + LocalDateTime.now().format(LevelStorage.TIME_FORMATTER);
/*     */       Path path = this.field_23766.getBackupsDirectory();
/*     */       try {
/*     */         PathUtil.createDirectories(path);
/*     */       } catch (IOException iOException) {
/*     */         throw new RuntimeException(iOException);
/*     */       } 
/*     */       Path path2 = path.resolve(PathUtil.getNextUniqueName(path, string, ".zip"));
/*     */       ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(Files.newOutputStream(path2, new java.nio.file.OpenOption[0])));
/*     */       try {
/*     */         Path path3 = Paths.get(this.directoryName, new String[0]);
/*     */         Files.walkFileTree(this.directory.path(), new SimpleFileVisitor<Path>(this, path3, zipOutputStream) {
/*     */               public FileVisitResult visitFile(Path path, BasicFileAttributes basicFileAttributes) throws IOException {
/*     */                 if (path.endsWith("session.lock"))
/*     */                   return FileVisitResult.CONTINUE; 
/*     */                 String string = this.field_204.resolve(this.field_203.directory.path().relativize(path)).toString().replace('\\', '/');
/*     */                 ZipEntry zipEntry = new ZipEntry(string);
/*     */                 this.field_201.putNextEntry(zipEntry);
/*     */                 Files.asByteSource(path.toFile()).copyTo(this.field_201);
/*     */                 this.field_201.closeEntry();
/*     */                 return FileVisitResult.CONTINUE;
/*     */               }
/*     */             });
/*     */         zipOutputStream.close();
/*     */       } catch (Throwable throwable) {
/*     */         try {
/*     */           zipOutputStream.close();
/*     */         } catch (Throwable throwable1) {
/*     */           throwable.addSuppressed(throwable1);
/*     */         } 
/*     */         throw throwable;
/*     */       } 
/*     */       return Files.size(path2);
/*     */     }
/*     */     
/*     */     public boolean levelDatExists() {
/*     */       return (Files.exists(this.directory.getLevelDatPath(), new java.nio.file.LinkOption[0]) || Files.exists(this.directory.getLevelDatOldPath(), new java.nio.file.LinkOption[0]));
/*     */     }
/*     */     
/*     */     public void close() throws IOException {
/*     */       this.lock.close();
/*     */     }
/*     */     
/*     */     public boolean tryRestoreBackup() {
/*     */       return Util.backupAndReplace(this.directory.getLevelDatPath(), this.directory.getLevelDatOldPath(), this.directory.getCorruptedLevelDatPath(LocalDateTime.now()), true);
/*     */     } }
/*     */ 
/*     */   
/*     */   class null extends SimpleFileVisitor<Path> {
/*     */     null(LevelStorage.Session session, Path path) {}
/*     */     
/*     */     public FileVisitResult visitFile(Path path, BasicFileAttributes basicFileAttributes) throws IOException {
/*     */       if (!path.equals(this.field_23770)) {
/*     */         LevelStorage.LOGGER.debug("Deleting {}", path);
/*     */         Files.delete(path);
/*     */       } 
/*     */       return FileVisitResult.CONTINUE;
/*     */     }
/*     */     
/*     */     public FileVisitResult postVisitDirectory(Path path, @Nullable IOException iOException) throws IOException {
/*     */       if (iOException != null)
/*     */         throw iOException; 
/*     */       if (path.equals(this.field_23771.directory.path())) {
/*     */         this.field_23771.lock.close();
/*     */         Files.deleteIfExists(this.field_23770);
/*     */       } 
/*     */       Files.delete(path);
/*     */       return FileVisitResult.CONTINUE;
/*     */     }
/*     */   }
/*     */   
/*     */   class null extends SimpleFileVisitor<Path> {
/*     */     null(LevelStorage.Session session, Path path, ZipOutputStream zipOutputStream) {}
/*     */     
/*     */     public FileVisitResult visitFile(Path path, BasicFileAttributes basicFileAttributes) throws IOException {
/*     */       if (path.endsWith("session.lock"))
/*     */         return FileVisitResult.CONTINUE; 
/*     */       String string = this.field_204.resolve(this.field_203.directory.path().relativize(path)).toString().replace('\\', '/');
/*     */       ZipEntry zipEntry = new ZipEntry(string);
/*     */       this.field_201.putNextEntry(zipEntry);
/*     */       Files.asByteSource(path.toFile()).copyTo(this.field_201);
/*     */       this.field_201.closeEntry();
/*     */       return FileVisitResult.CONTINUE;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\level\storage\LevelStorage.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */