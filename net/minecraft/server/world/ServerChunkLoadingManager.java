/*      */ package net.minecraft.server.world;
/*      */ 
/*      */ import com.google.common.collect.ImmutableList;
/*      */ import com.google.common.collect.Iterables;
/*      */ import com.google.common.collect.Lists;
/*      */ import com.google.common.collect.Queues;
/*      */ import com.google.common.collect.Sets;
/*      */ import com.mojang.datafixers.DataFixer;
/*      */ import com.mojang.datafixers.util.Pair;
/*      */ import com.mojang.logging.LogUtils;
/*      */ import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
/*      */ import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
/*      */ import it.unimi.dsi.fastutil.longs.Long2ByteMap;
/*      */ import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
/*      */ import it.unimi.dsi.fastutil.longs.Long2LongMap;
/*      */ import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
/*      */ import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
/*      */ import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
/*      */ import it.unimi.dsi.fastutil.longs.LongIterator;
/*      */ import it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet;
/*      */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*      */ import it.unimi.dsi.fastutil.longs.LongSet;
/*      */ import it.unimi.dsi.fastutil.objects.ObjectBidirectionalIterator;
/*      */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*      */ import java.io.IOException;
/*      */ import java.io.Writer;
/*      */ import java.nio.file.Path;
/*      */ import java.util.ArrayList;
/*      */ import java.util.HashMap;
/*      */ import java.util.List;
/*      */ import java.util.Locale;
/*      */ import java.util.Map;
/*      */ import java.util.Objects;
/*      */ import java.util.Optional;
/*      */ import java.util.Queue;
/*      */ import java.util.Set;
/*      */ import java.util.UUID;
/*      */ import java.util.concurrent.CancellationException;
/*      */ import java.util.concurrent.CompletableFuture;
/*      */ import java.util.concurrent.CompletionException;
/*      */ import java.util.concurrent.Executor;
/*      */ import java.util.concurrent.atomic.AtomicInteger;
/*      */ import java.util.function.BooleanSupplier;
/*      */ import java.util.function.Consumer;
/*      */ import java.util.function.IntConsumer;
/*      */ import java.util.function.IntFunction;
/*      */ import java.util.function.IntSupplier;
/*      */ import java.util.function.Supplier;
/*      */ import net.minecraft.entity.Entity;
/*      */ import net.minecraft.entity.EntityType;
/*      */ import net.minecraft.nbt.NbtCompound;
/*      */ import net.minecraft.network.packet.Packet;
/*      */ import net.minecraft.network.packet.s2c.play.ChunkBiomeDataS2CPacket;
/*      */ import net.minecraft.registry.DynamicRegistryManager;
/*      */ import net.minecraft.registry.RegistryEntryLookup;
/*      */ import net.minecraft.registry.RegistryKeys;
/*      */ import net.minecraft.registry.RegistryWrapper;
/*      */ import net.minecraft.server.WorldGenerationProgressListener;
/*      */ import net.minecraft.server.network.ChunkFilter;
/*      */ import net.minecraft.server.network.EntityTrackerEntry;
/*      */ import net.minecraft.server.network.PlayerAssociatedNetworkHandler;
/*      */ import net.minecraft.server.network.ServerPlayerEntity;
/*      */ import net.minecraft.structure.StructureStart;
/*      */ import net.minecraft.structure.StructureTemplateManager;
/*      */ import net.minecraft.util.CsvWriter;
/*      */ import net.minecraft.util.TriState;
/*      */ import net.minecraft.util.Util;
/*      */ import net.minecraft.util.collection.BoundedRegionArray;
/*      */ import net.minecraft.util.crash.CrashException;
/*      */ import net.minecraft.util.crash.CrashReport;
/*      */ import net.minecraft.util.crash.CrashReportSection;
/*      */ import net.minecraft.util.math.ChunkPos;
/*      */ import net.minecraft.util.math.ChunkSectionPos;
/*      */ import net.minecraft.util.math.MathHelper;
/*      */ import net.minecraft.util.math.Vec3d;
/*      */ import net.minecraft.util.profiler.Profiler;
/*      */ import net.minecraft.util.profiler.Profilers;
/*      */ import net.minecraft.util.thread.SimpleConsecutiveExecutor;
/*      */ import net.minecraft.util.thread.TaskExecutor;
/*      */ import net.minecraft.util.thread.ThreadExecutor;
/*      */ import net.minecraft.world.ChunkLoadingManager;
/*      */ import net.minecraft.world.GameRules;
/*      */ import net.minecraft.world.HeightLimitView;
/*      */ import net.minecraft.world.PersistentStateManager;
/*      */ import net.minecraft.world.chunk.AbstractChunkHolder;
/*      */ import net.minecraft.world.chunk.Chunk;
/*      */ import net.minecraft.world.chunk.ChunkGenerationContext;
/*      */ import net.minecraft.world.chunk.ChunkGenerationStep;
/*      */ import net.minecraft.world.chunk.ChunkLoader;
/*      */ import net.minecraft.world.chunk.ChunkProvider;
/*      */ import net.minecraft.world.chunk.ChunkStatus;
/*      */ import net.minecraft.world.chunk.ChunkStatusChangeListener;
/*      */ import net.minecraft.world.chunk.ChunkType;
/*      */ import net.minecraft.world.chunk.ProtoChunk;
/*      */ import net.minecraft.world.chunk.SerializedChunk;
/*      */ import net.minecraft.world.chunk.UpgradeData;
/*      */ import net.minecraft.world.chunk.WorldChunk;
/*      */ import net.minecraft.world.entity.EntityLike;
/*      */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*      */ import net.minecraft.world.gen.chunk.ChunkGeneratorSettings;
/*      */ import net.minecraft.world.gen.chunk.NoiseChunkGenerator;
/*      */ import net.minecraft.world.gen.chunk.placement.StructurePlacementCalculator;
/*      */ import net.minecraft.world.gen.noise.NoiseConfig;
/*      */ import net.minecraft.world.level.storage.LevelStorage;
/*      */ import net.minecraft.world.poi.PointOfInterestStorage;
/*      */ import net.minecraft.world.storage.StorageKey;
/*      */ import net.minecraft.world.storage.VersionedChunkStorage;
/*      */ import org.apache.commons.lang3.mutable.MutableBoolean;
/*      */ import org.jetbrains.annotations.Nullable;
/*      */ import org.slf4j.Logger;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class ServerChunkLoadingManager
/*      */   extends VersionedChunkStorage
/*      */   implements ChunkHolder.PlayersWatchingChunkProvider, ChunkLoadingManager
/*      */ {
/*      */   private static final OptionalChunk<List<Chunk>> UNLOADED_CHUNKS = OptionalChunk.of("Unloaded chunks found in range");
/*      */   private static final CompletableFuture<OptionalChunk<List<Chunk>>> UNLOADED_CHUNKS_FUTURE = CompletableFuture.completedFuture(UNLOADED_CHUNKS);
/*      */   private static final byte PROTO_CHUNK = -1;
/*      */   private static final byte UNMARKED_CHUNK = 0;
/*      */   private static final byte LEVEL_CHUNK = 1;
/*      */   private static final Logger LOGGER = LogUtils.getLogger();
/*      */   private static final int field_29674 = 200;
/*      */   private static final int field_36291 = 20;
/*      */   private static final int field_36384 = 10000;
/*      */   private static final int field_54966 = 128;
/*      */   public static final int DEFAULT_VIEW_DISTANCE = 2;
/*      */   public static final int field_29669 = 32;
/*      */   public static final int FORCED_CHUNK_LEVEL = ChunkLevels.getLevelFromType(ChunkLevelType.ENTITY_TICKING);
/*      */   private final Long2ObjectLinkedOpenHashMap<ChunkHolder> currentChunkHolders;
/*      */   private volatile Long2ObjectLinkedOpenHashMap<ChunkHolder> chunkHolders;
/*      */   private final Long2ObjectLinkedOpenHashMap<ChunkHolder> chunksToUnload;
/*      */   private final List<ChunkLoader> loaders;
/*      */   final ServerWorld world;
/*      */   private final ServerLightingProvider lightingProvider;
/*      */   private final ThreadExecutor<Runnable> mainThreadExecutor;
/*      */   private final NoiseConfig noiseConfig;
/*      */   private final StructurePlacementCalculator structurePlacementCalculator;
/*      */   private final Supplier<PersistentStateManager> persistentStateManagerFactory;
/*      */   private final ChunkTicketManager ticketManager;
/*      */   private final PointOfInterestStorage pointOfInterestStorage;
/*      */   final LongSet unloadedChunks;
/*      */   private boolean chunkHolderListDirty;
/*      */   private final ChunkTaskScheduler worldGenScheduler;
/*      */   private final ChunkTaskScheduler lightScheduler;
/*      */   private final WorldGenerationProgressListener worldGenerationProgressListener;
/*      */   private final ChunkStatusChangeListener chunkStatusChangeListener;
/*      */   private final LevelManager levelManager;
/*      */   private final AtomicInteger totalChunksLoadedCount;
/*      */   private final String saveDir;
/*      */   private final PlayerChunkWatchingManager playerChunkWatchingManager;
/*      */   private final Int2ObjectMap<EntityTracker> entityTrackers;
/*      */   private final Long2ByteMap chunkToType;
/*      */   private final Long2LongMap chunkToNextSaveTimeMs;
/*      */   private final LongSet chunksToSave;
/*      */   private final Queue<Runnable> unloadTaskQueue;
/*      */   private final AtomicInteger chunksBeingSavedCount;
/*      */   private int watchDistance;
/*      */   private final ChunkGenerationContext generationContext;
/*      */   
/*      */   public ServerChunkLoadingManager(ServerWorld world, LevelStorage.Session session, DataFixer dataFixer, StructureTemplateManager structureTemplateManager, Executor executor, ThreadExecutor<Runnable> mainThreadExecutor, ChunkProvider chunkProvider, ChunkGenerator chunkGenerator, WorldGenerationProgressListener worldGenerationProgressListener, ChunkStatusChangeListener chunkStatusChangeListener, Supplier<PersistentStateManager> persistentStateManagerFactory, ChunkTicketManager ticketManager, int viewDistance, boolean dsync) {
/*  172 */     super(new StorageKey(session.getDirectoryName(), world.getRegistryKey(), "chunk"), session.getWorldDirectory(world.getRegistryKey()).resolve("region"), dataFixer, dsync); this.currentChunkHolders = new Long2ObjectLinkedOpenHashMap(); this.chunkHolders = this.currentChunkHolders.clone(); this.chunksToUnload = new Long2ObjectLinkedOpenHashMap(); this.loaders = new ArrayList<>(); this.unloadedChunks = (LongSet)new LongOpenHashSet(); this.totalChunksLoadedCount = new AtomicInteger(); this.playerChunkWatchingManager = new PlayerChunkWatchingManager(); this.entityTrackers = (Int2ObjectMap<EntityTracker>)new Int2ObjectOpenHashMap(); this.chunkToType = (Long2ByteMap)new Long2ByteOpenHashMap(); this.chunkToNextSaveTimeMs = (Long2LongMap)new Long2LongOpenHashMap(); this.chunksToSave = (LongSet)new LongLinkedOpenHashSet(); this.unloadTaskQueue = Queues.newConcurrentLinkedQueue(); this.chunksBeingSavedCount = new AtomicInteger();
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  177 */     Path path = session.getWorldDirectory(world.getRegistryKey());
/*  178 */     this.saveDir = path.getFileName().toString();
/*  179 */     this.world = world;
/*  180 */     DynamicRegistryManager dynamicRegistryManager = world.getRegistryManager();
/*  181 */     long l = world.getSeed();
/*  182 */     if (chunkGenerator instanceof NoiseChunkGenerator) { NoiseChunkGenerator noiseChunkGenerator = (NoiseChunkGenerator)chunkGenerator;
/*  183 */       this.noiseConfig = NoiseConfig.create((ChunkGeneratorSettings)noiseChunkGenerator.getSettings().value(), (RegistryEntryLookup)dynamicRegistryManager.getOrThrow(RegistryKeys.NOISE_PARAMETERS), l); }
/*      */     else
/*  185 */     { this.noiseConfig = NoiseConfig.create(ChunkGeneratorSettings.createMissingSettings(), (RegistryEntryLookup)dynamicRegistryManager.getOrThrow(RegistryKeys.NOISE_PARAMETERS), l); }
/*      */ 
/*      */     
/*  188 */     this.structurePlacementCalculator = chunkGenerator.createStructurePlacementCalculator((RegistryWrapper)dynamicRegistryManager.getOrThrow(RegistryKeys.STRUCTURE_SET), this.noiseConfig, l);
/*      */ 
/*      */     
/*  191 */     this.mainThreadExecutor = mainThreadExecutor;
/*  192 */     SimpleConsecutiveExecutor simpleConsecutiveExecutor = new SimpleConsecutiveExecutor(executor, "worldgen");
/*  193 */     this.worldGenerationProgressListener = worldGenerationProgressListener;
/*  194 */     this.chunkStatusChangeListener = chunkStatusChangeListener;
/*  195 */     SimpleConsecutiveExecutor simpleConsecutiveExecutor2 = new SimpleConsecutiveExecutor(executor, "light");
/*  196 */     this.worldGenScheduler = new ChunkTaskScheduler((TaskExecutor<Runnable>)simpleConsecutiveExecutor, executor);
/*  197 */     this.lightScheduler = new ChunkTaskScheduler((TaskExecutor<Runnable>)simpleConsecutiveExecutor2, executor);
/*  198 */     this.lightingProvider = new ServerLightingProvider(chunkProvider, this, this.world.getDimension().hasSkyLight(), simpleConsecutiveExecutor2, this.lightScheduler);
/*      */ 
/*      */     
/*  201 */     this.levelManager = new LevelManager(this, ticketManager, executor, (Executor)mainThreadExecutor);
/*  202 */     this.persistentStateManagerFactory = persistentStateManagerFactory;
/*  203 */     this.ticketManager = ticketManager;
/*  204 */     this.pointOfInterestStorage = new PointOfInterestStorage(new StorageKey(session.getDirectoryName(), world.getRegistryKey(), "poi"), path.resolve("poi"), dataFixer, dsync, dynamicRegistryManager, (ChunkErrorHandler)world.getServer(), (HeightLimitView)world);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  213 */     setViewDistance(viewDistance);
/*  214 */     this.generationContext = new ChunkGenerationContext(world, chunkGenerator, structureTemplateManager, this.lightingProvider, (Executor)mainThreadExecutor, this::markChunkNeedsSaving);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void markChunkNeedsSaving(ChunkPos pos) {
/*  220 */     this.chunksToSave.add(pos.toLong());
/*      */   }
/*      */   
/*      */   protected ChunkGenerator getChunkGenerator() {
/*  224 */     return this.generationContext.generator();
/*      */   }
/*      */   
/*      */   protected StructurePlacementCalculator getStructurePlacementCalculator() {
/*  228 */     return this.structurePlacementCalculator;
/*      */   }
/*      */   
/*      */   protected NoiseConfig getNoiseConfig() {
/*  232 */     return this.noiseConfig;
/*      */   }
/*      */   
/*      */   boolean isTracked(ServerPlayerEntity player, int chunkX, int chunkZ) {
/*  236 */     return (player.getChunkFilter().isWithinDistance(chunkX, chunkZ) && !player.networkHandler.chunkDataSender.isInNextBatch(ChunkPos.toLong(chunkX, chunkZ)));
/*      */   }
/*      */   
/*      */   private boolean isOnTrackEdge(ServerPlayerEntity player, int chunkX, int chunkZ) {
/*  240 */     if (!isTracked(player, chunkX, chunkZ)) {
/*  241 */       return false;
/*      */     }
/*  243 */     for (int i = -1; i <= 1; i++) {
/*  244 */       for (int j = -1; j <= 1; j++) {
/*  245 */         if ((i != 0 || j != 0) && !isTracked(player, chunkX + i, chunkZ + j)) {
/*  246 */           return true;
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/*  251 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   protected ServerLightingProvider getLightingProvider() {
/*  256 */     return this.lightingProvider;
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public ChunkHolder getCurrentChunkHolder(long pos) {
/*  261 */     return (ChunkHolder)this.currentChunkHolders.get(pos);
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   protected ChunkHolder getChunkHolder(long pos) {
/*  266 */     return (ChunkHolder)this.chunkHolders.get(pos);
/*      */   }
/*      */   
/*      */   protected IntSupplier getCompletedLevelSupplier(long pos) {
/*  270 */     return () -> {
/*      */         ChunkHolder chunkHolder = getChunkHolder(l);
/*      */         return (chunkHolder == null) ? (LevelPrioritizedQueue.LEVEL_COUNT - 1) : Math.min(chunkHolder.getCompletedLevel(), LevelPrioritizedQueue.LEVEL_COUNT - 1);
/*      */       };
/*      */   }
/*      */   
/*      */   public String getChunkLoadingDebugInfo(ChunkPos chunkPos) {
/*  277 */     ChunkHolder chunkHolder = getChunkHolder(chunkPos.toLong());
/*  278 */     if (chunkHolder == null) {
/*  279 */       return "null";
/*      */     }
/*  281 */     String string = "" + chunkHolder.getLevel() + "\n";
/*  282 */     ChunkStatus chunkStatus = chunkHolder.getLatestStatus();
/*  283 */     Chunk chunk = chunkHolder.getLatest();
/*  284 */     if (chunkStatus != null) {
/*  285 */       string = string + "St: §" + string + chunkStatus.getIndex() + "§r\n";
/*      */     }
/*      */     
/*  288 */     if (chunk != null) {
/*  289 */       string = string + "Ch: §" + string + chunk.getStatus().getIndex() + "§r\n";
/*      */     }
/*      */     
/*  292 */     ChunkLevelType chunkLevelType = chunkHolder.getLevelType();
/*  293 */     string = string + string + String.valueOf('§') + chunkLevelType.ordinal();
/*  294 */     return string + "§r";
/*      */   }
/*      */ 
/*      */   
/*      */   private CompletableFuture<OptionalChunk<List<Chunk>>> getRegion(ChunkHolder centerChunk, int margin, IntFunction<ChunkStatus> distanceToStatus) {
/*  299 */     if (margin == 0) {
/*  300 */       ChunkStatus chunkStatus = distanceToStatus.apply(0);
/*  301 */       return centerChunk.load(chunkStatus, this).thenApply(chunk -> chunk.map(List::of));
/*      */     } 
/*  303 */     int i = MathHelper.square(margin * 2 + 1);
/*  304 */     List<CompletableFuture<OptionalChunk<Chunk>>> list = new ArrayList<>(i);
/*  305 */     ChunkPos chunkPos = centerChunk.getPos();
/*      */     
/*  307 */     for (int j = -margin; j <= margin; j++) {
/*  308 */       for (int k = -margin; k <= margin; k++) {
/*  309 */         int l = Math.max(Math.abs(k), Math.abs(j));
/*  310 */         long m = ChunkPos.toLong(chunkPos.x + k, chunkPos.z + j);
/*  311 */         ChunkHolder chunkHolder = getCurrentChunkHolder(m);
/*  312 */         if (chunkHolder == null) {
/*  313 */           return UNLOADED_CHUNKS_FUTURE;
/*      */         }
/*      */         
/*  316 */         ChunkStatus chunkStatus2 = distanceToStatus.apply(l);
/*  317 */         list.add(chunkHolder.load(chunkStatus2, this));
/*      */       } 
/*      */     } 
/*      */     
/*  321 */     return Util.combineSafe(list).thenApply(chunks -> {
/*      */           List<Chunk> list = new ArrayList<>(chunks.size());
/*      */           for (OptionalChunk<Chunk> optionalChunk : (Iterable<OptionalChunk<Chunk>>)chunks) {
/*      */             if (optionalChunk == null) {
/*      */               throw crash(new IllegalStateException("At least one of the chunk futures were null"), "n/a");
/*      */             }
/*      */             Chunk chunk = optionalChunk.orElse(null);
/*      */             if (chunk == null) {
/*      */               return UNLOADED_CHUNKS;
/*      */             }
/*      */             list.add(chunk);
/*      */           } 
/*      */           return OptionalChunk.of(list);
/*      */         });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public CrashException crash(IllegalStateException exception, String details) {
/*  343 */     StringBuilder stringBuilder = new StringBuilder();
/*  344 */     Consumer<ChunkHolder> consumer = chunkHolder -> chunkHolder.enumerateFutures().forEach(());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  359 */     stringBuilder.append("Updating:").append(System.lineSeparator());
/*  360 */     this.currentChunkHolders.values().forEach(consumer);
/*  361 */     stringBuilder.append("Visible:").append(System.lineSeparator());
/*  362 */     this.chunkHolders.values().forEach(consumer);
/*  363 */     CrashReport crashReport = CrashReport.create(exception, "Chunk loading");
/*  364 */     CrashReportSection crashReportSection = crashReport.addElement("Chunk loading");
/*  365 */     crashReportSection.add("Details", details);
/*  366 */     crashReportSection.add("Futures", stringBuilder);
/*  367 */     return new CrashException(crashReport);
/*      */   }
/*      */   
/*      */   public CompletableFuture<OptionalChunk<WorldChunk>> makeChunkEntitiesTickable(ChunkHolder holder) {
/*  371 */     return getRegion(holder, 2, distance -> ChunkStatus.FULL).thenApply(chunk -> chunk.map(()));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   ChunkHolder setLevel(long pos, int level, @Nullable ChunkHolder holder, int i) {
/*  380 */     if (!ChunkLevels.isAccessible(i) && !ChunkLevels.isAccessible(level)) {
/*  381 */       return holder;
/*      */     }
/*  383 */     if (holder != null) {
/*  384 */       holder.setLevel(level);
/*      */     }
/*      */     
/*  387 */     if (holder != null) {
/*  388 */       if (!ChunkLevels.isAccessible(level)) {
/*  389 */         this.unloadedChunks.add(pos);
/*      */       } else {
/*  391 */         this.unloadedChunks.remove(pos);
/*      */       } 
/*      */     }
/*      */     
/*  395 */     if (ChunkLevels.isAccessible(level) && holder == null) {
/*  396 */       holder = (ChunkHolder)this.chunksToUnload.remove(pos);
/*  397 */       if (holder != null) {
/*  398 */         holder.setLevel(level);
/*      */       } else {
/*  400 */         holder = new ChunkHolder(new ChunkPos(pos), level, (HeightLimitView)this.world, this.lightingProvider, this::updateLevel, this);
/*      */       } 
/*      */       
/*  403 */       this.currentChunkHolders.put(pos, holder);
/*  404 */       this.chunkHolderListDirty = true;
/*      */     } 
/*      */     
/*  407 */     return holder;
/*      */   }
/*      */ 
/*      */   
/*      */   private void updateLevel(ChunkPos pos, IntSupplier levelGetter, int targetLevel, IntConsumer levelSetter) {
/*  412 */     this.worldGenScheduler.updateLevel(pos, levelGetter, targetLevel, levelSetter);
/*  413 */     this.lightScheduler.updateLevel(pos, levelGetter, targetLevel, levelSetter);
/*      */   }
/*      */ 
/*      */   
/*      */   public void close() throws IOException {
/*      */     try {
/*  419 */       this.worldGenScheduler.close();
/*  420 */       this.lightScheduler.close();
/*  421 */       this.pointOfInterestStorage.close();
/*      */     } finally {
/*  423 */       super.close();
/*      */     } 
/*      */   }
/*      */   
/*      */   protected void save(boolean flush) {
/*  428 */     if (flush) {
/*  429 */       List<ChunkHolder> list = this.chunkHolders.values().stream().filter(ChunkHolder::isAccessible).peek(ChunkHolder::updateAccessibleStatus).toList();
/*  430 */       MutableBoolean mutableBoolean = new MutableBoolean();
/*      */       
/*      */       do {
/*  433 */         mutableBoolean.setFalse();
/*  434 */         list.stream().map(holder -> {
/*      */               Objects.requireNonNull(holder); this.mainThreadExecutor.runTasks(holder::isSavable);
/*      */               return holder.getLatest();
/*  437 */             }).filter(chunk -> (chunk instanceof net.minecraft.world.chunk.WrapperProtoChunk || chunk instanceof WorldChunk)).filter(this::save).forEach(chunk -> mutableBoolean.setTrue());
/*  438 */       } while (mutableBoolean.isTrue());
/*      */       
/*  440 */       this.pointOfInterestStorage.save();
/*  441 */       unloadChunks(() -> true);
/*  442 */       completeAll();
/*      */     } else {
/*  444 */       this.chunkToNextSaveTimeMs.clear();
/*  445 */       long l = Util.getMeasuringTimeMs();
/*      */       
/*  447 */       for (ObjectIterator<ChunkHolder> objectIterator = this.chunkHolders.values().iterator(); objectIterator.hasNext(); ) { ChunkHolder chunkHolder = objectIterator.next();
/*  448 */         save(chunkHolder, l); }
/*      */     
/*      */     } 
/*      */   }
/*      */   
/*      */   protected void tick(BooleanSupplier shouldKeepTicking) {
/*  454 */     Profiler profiler = Profilers.get();
/*  455 */     profiler.push("poi");
/*  456 */     this.pointOfInterestStorage.tick(shouldKeepTicking);
/*  457 */     profiler.swap("chunk_unload");
/*  458 */     if (!this.world.isSavingDisabled()) {
/*  459 */       unloadChunks(shouldKeepTicking);
/*      */     }
/*      */     
/*  462 */     profiler.pop();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean shouldDelayShutdown() {
/*  469 */     return (this.lightingProvider.hasUpdates() || 
/*  470 */       !this.chunksToUnload.isEmpty() || 
/*  471 */       !this.currentChunkHolders.isEmpty() || this.pointOfInterestStorage
/*  472 */       .hasUnsavedElements() || 
/*  473 */       !this.unloadedChunks.isEmpty() || 
/*  474 */       !this.unloadTaskQueue.isEmpty() || this.worldGenScheduler
/*  475 */       .shouldDelayShutdown() || this.lightScheduler
/*  476 */       .shouldDelayShutdown() || this.levelManager
/*  477 */       .shouldDelayShutdown());
/*      */   }
/*      */   
/*      */   private void unloadChunks(BooleanSupplier shouldKeepTicking) {
/*  481 */     for (LongIterator longIterator = this.unloadedChunks.iterator(); longIterator.hasNext(); longIterator.remove()) {
/*  482 */       long l = longIterator.nextLong();
/*  483 */       ChunkHolder chunkHolder = (ChunkHolder)this.currentChunkHolders.get(l);
/*  484 */       if (chunkHolder != null) {
/*  485 */         this.currentChunkHolders.remove(l);
/*  486 */         this.chunksToUnload.put(l, chunkHolder);
/*  487 */         this.chunkHolderListDirty = true;
/*  488 */         tryUnloadChunk(l, chunkHolder);
/*      */       } 
/*      */     } 
/*      */     
/*  492 */     int i = Math.max(0, this.unloadTaskQueue.size() - 2000);
/*      */     
/*      */     Runnable runnable;
/*  495 */     while ((i > 0 || shouldKeepTicking.getAsBoolean()) && (runnable = this.unloadTaskQueue.poll()) != null) {
/*  496 */       i--;
/*  497 */       runnable.run();
/*      */     } 
/*      */     
/*  500 */     saveChunks(shouldKeepTicking);
/*      */   }
/*      */   
/*      */   private void saveChunks(BooleanSupplier shouldKeepTicking) {
/*  504 */     long l = Util.getMeasuringTimeMs();
/*  505 */     int i = 0;
/*  506 */     LongIterator longIterator = this.chunksToSave.iterator();
/*      */     
/*  508 */     while (i < 20 && this.chunksBeingSavedCount.get() < 128 && shouldKeepTicking.getAsBoolean() && longIterator.hasNext()) {
/*  509 */       long m = longIterator.nextLong();
/*  510 */       ChunkHolder chunkHolder = (ChunkHolder)this.chunkHolders.get(m);
/*  511 */       Chunk chunk = (chunkHolder != null) ? chunkHolder.getLatest() : null;
/*  512 */       if (chunk == null || !chunk.needsSaving()) {
/*  513 */         longIterator.remove(); continue;
/*  514 */       }  if (save(chunkHolder, l)) {
/*  515 */         i++;
/*  516 */         longIterator.remove();
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   private void tryUnloadChunk(long pos, ChunkHolder chunk) {
/*  522 */     CompletableFuture<?> completableFuture = chunk.getSavingFuture();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  545 */     Objects.requireNonNull(this.unloadTaskQueue); completableFuture.thenRunAsync(() -> { CompletableFuture<?> completableFuture2 = chunkHolder.getSavingFuture(); if (completableFuture2 != completableFuture) { tryUnloadChunk(l, chunkHolder); return; }  Chunk chunk = chunkHolder.getLatest(); if (this.chunksToUnload.remove(l, chunkHolder) && chunk != null) { if (chunk instanceof WorldChunk) { WorldChunk worldChunk = (WorldChunk)chunk; worldChunk.setLoadedToWorld(false); }  save(chunk); if (chunk instanceof WorldChunk) { WorldChunk worldChunk = (WorldChunk)chunk; this.world.unloadEntities(worldChunk); }  this.lightingProvider.updateChunkStatus(chunk.getPos()); this.lightingProvider.tick(); this.worldGenerationProgressListener.setChunkStatus(chunk.getPos(), null); this.chunkToNextSaveTimeMs.remove(chunk.getPos().toLong()); }  }this.unloadTaskQueue::add).whenComplete((void_, throwable) -> {
/*      */           if (throwable != null) {
/*      */             LOGGER.error("Failed to save chunk {}", chunkHolder.getPos(), throwable);
/*      */           }
/*      */         });
/*      */   }
/*      */   
/*      */   protected boolean updateHolderMap() {
/*  553 */     if (!this.chunkHolderListDirty) {
/*  554 */       return false;
/*      */     }
/*  556 */     this.chunkHolders = this.currentChunkHolders.clone();
/*  557 */     this.chunkHolderListDirty = false;
/*  558 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   private CompletableFuture<Chunk> loadChunk(ChunkPos pos) {
/*  563 */     CompletableFuture<Optional<SerializedChunk>> completableFuture = getUpdatedChunkNbt(pos).thenApplyAsync(optional -> optional.map(()), 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  570 */         Util.getMainWorkerExecutor().named("parseChunk"));
/*  571 */     CompletableFuture<?> completableFuture2 = this.pointOfInterestStorage.load(pos);
/*  572 */     return completableFuture.thenCombine(completableFuture2, (optional, object) -> optional).thenApplyAsync(nbt -> { Profilers.get().visit("chunkLoad"); if (nbt.isPresent()) { ProtoChunk protoChunk = ((SerializedChunk)nbt.get()).convert(this.world, this.pointOfInterestStorage, getStorageKey(), chunkPos); mark(chunkPos, protoChunk.getStatus().getChunkType()); return (Chunk)protoChunk; }  return getProtoChunk(chunkPos); }(Executor)this.mainThreadExecutor)
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  581 */       .exceptionallyAsync(throwable -> recoverFromException(throwable, chunkPos), (Executor)this.mainThreadExecutor);
/*      */   }
/*      */   
/*      */   private Chunk recoverFromException(Throwable throwable, ChunkPos chunkPos) {
/*  585 */     CompletionException completionException = (CompletionException)throwable; Throwable throwable2 = (throwable instanceof CompletionException) ? completionException.getCause() : throwable;
/*  586 */     CrashException crashException = (CrashException)throwable2; Throwable throwable3 = (throwable2 instanceof CrashException) ? crashException.getCause() : throwable2;
/*  587 */     boolean bl = throwable3 instanceof Error;
/*  588 */     boolean bl2 = (throwable3 instanceof IOException || throwable3 instanceof net.minecraft.nbt.NbtException);
/*  589 */     if (!bl) { if (!bl2);
/*      */       
/*      */        }
/*      */     
/*      */     else
/*      */     
/*      */     { 
/*  596 */       CrashReport crashReport = CrashReport.create(throwable, "Exception loading chunk");
/*  597 */       CrashReportSection crashReportSection = crashReport.addElement("Chunk being loaded");
/*  598 */       crashReportSection.add("pos", chunkPos);
/*  599 */       markAsProtoChunk(chunkPos);
/*  600 */       throw new CrashException(crashReport); }
/*      */     
/*      */     this.world.getServer().onChunkLoadFailure(throwable3, getStorageKey(), chunkPos);
/*      */     return getProtoChunk(chunkPos);
/*      */   } private Chunk getProtoChunk(ChunkPos chunkPos) {
/*  605 */     markAsProtoChunk(chunkPos);
/*  606 */     return (Chunk)new ProtoChunk(chunkPos, UpgradeData.NO_UPGRADE_DATA, (HeightLimitView)this.world, this.world.getRegistryManager().getOrThrow(RegistryKeys.BIOME), null);
/*      */   }
/*      */   
/*      */   private void markAsProtoChunk(ChunkPos pos) {
/*  610 */     this.chunkToType.put(pos.toLong(), (byte)-1);
/*      */   }
/*      */   
/*      */   private byte mark(ChunkPos pos, ChunkType type) {
/*  614 */     return this.chunkToType.put(pos.toLong(), (type == ChunkType.PROTOCHUNK) ? -1 : 1);
/*      */   }
/*      */ 
/*      */   
/*      */   public AbstractChunkHolder acquire(long pos) {
/*  619 */     ChunkHolder chunkHolder = (ChunkHolder)this.currentChunkHolders.get(pos);
/*  620 */     chunkHolder.incrementRefCount();
/*  621 */     return chunkHolder;
/*      */   }
/*      */ 
/*      */   
/*      */   public void release(AbstractChunkHolder chunkHolder) {
/*  626 */     chunkHolder.decrementRefCount();
/*      */   }
/*      */ 
/*      */   
/*      */   public CompletableFuture<Chunk> generate(AbstractChunkHolder chunkHolder, ChunkGenerationStep step, BoundedRegionArray<AbstractChunkHolder> chunks) {
/*  631 */     ChunkPos chunkPos = chunkHolder.getPos();
/*  632 */     if (step.targetStatus() == ChunkStatus.EMPTY) {
/*  633 */       return loadChunk(chunkPos);
/*      */     }
/*      */     try {
/*  636 */       AbstractChunkHolder abstractChunkHolder = (AbstractChunkHolder)chunks.get(chunkPos.x, chunkPos.z);
/*  637 */       Chunk chunk = abstractChunkHolder.getUncheckedOrNull(step.targetStatus().getPrevious());
/*  638 */       if (chunk == null) {
/*  639 */         throw new IllegalStateException("Parent chunk missing");
/*      */       }
/*  641 */       CompletableFuture<Chunk> completableFuture = step.run(this.generationContext, chunks, chunk);
/*  642 */       this.worldGenerationProgressListener.setChunkStatus(chunkPos, step.targetStatus());
/*  643 */       return completableFuture;
/*      */     }
/*  645 */     catch (Exception exception) {
/*  646 */       exception.getStackTrace();
/*  647 */       CrashReport crashReport = CrashReport.create(exception, "Exception generating new chunk");
/*  648 */       CrashReportSection crashReportSection = crashReport.addElement("Chunk to be generated");
/*  649 */       crashReportSection.add("Status being generated", () -> chunkGenerationStep.targetStatus().getId());
/*  650 */       crashReportSection.add("Location", String.format(Locale.ROOT, "%d,%d", new Object[] { Integer.valueOf(chunkPos.x), Integer.valueOf(chunkPos.z) }));
/*  651 */       crashReportSection.add("Position hash", Long.valueOf(ChunkPos.toLong(chunkPos.x, chunkPos.z)));
/*  652 */       crashReportSection.add("Generator", getChunkGenerator());
/*  653 */       this.mainThreadExecutor.execute(() -> {
/*      */             throw new CrashException(crashReport);
/*      */           });
/*  656 */       throw new CrashException(crashReport);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public ChunkLoader createLoader(ChunkStatus requestedStatus, ChunkPos pos) {
/*  663 */     ChunkLoader chunkLoader = ChunkLoader.create(this, requestedStatus, pos);
/*  664 */     this.loaders.add(chunkLoader);
/*  665 */     return chunkLoader;
/*      */   }
/*      */   
/*      */   private void schedule(ChunkLoader loader) {
/*  669 */     AbstractChunkHolder abstractChunkHolder = loader.getHolder();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  675 */     Objects.requireNonNull(abstractChunkHolder); this.worldGenScheduler.add(() -> { CompletableFuture<?> completableFuture = chunkLoader.run(); if (completableFuture == null) return;  completableFuture.thenRun(()); }abstractChunkHolder.getPos().toLong(), abstractChunkHolder::getCompletedLevel);
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateChunks() {
/*  680 */     this.loaders.forEach(this::schedule);
/*  681 */     this.loaders.clear();
/*      */   }
/*      */   
/*      */   public CompletableFuture<OptionalChunk<WorldChunk>> makeChunkTickable(ChunkHolder holder) {
/*  685 */     CompletableFuture<OptionalChunk<List<Chunk>>> completableFuture = getRegion(holder, 1, distance -> ChunkStatus.FULL);
/*  686 */     CompletableFuture<OptionalChunk<WorldChunk>> completableFuture2 = completableFuture.thenApplyAsync(optionalChunk -> optionalChunk.map(()), (Executor)this.mainThreadExecutor);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  699 */     completableFuture2.handle((chunk, throwable) -> {
/*      */           this.totalChunksLoadedCount.getAndIncrement();
/*      */           return null;
/*      */         });
/*  703 */     return completableFuture2;
/*      */   }
/*      */   
/*      */   private void sendToPlayers(ChunkHolder chunkHolder, WorldChunk chunk) {
/*  707 */     ChunkPos chunkPos = chunk.getPos();
/*      */     
/*  709 */     for (ServerPlayerEntity serverPlayerEntity : this.playerChunkWatchingManager.getPlayersWatchingChunk()) {
/*  710 */       if (serverPlayerEntity.getChunkFilter().isWithinDistance(chunkPos)) {
/*  711 */         track(serverPlayerEntity, chunk);
/*      */       }
/*      */     } 
/*      */     
/*  715 */     this.world.getChunkManager().markForUpdate(chunkHolder);
/*      */   }
/*      */   
/*      */   public CompletableFuture<OptionalChunk<WorldChunk>> makeChunkAccessible(ChunkHolder holder) {
/*  719 */     return getRegion(holder, 1, ChunkLevels::getStatusForAdditionalLevel)
/*  720 */       .thenApply(optionalChunks -> optionalChunks.map(()));
/*      */   }
/*      */   
/*      */   public int getTotalChunksLoadedCount() {
/*  724 */     return this.totalChunksLoadedCount.get();
/*      */   }
/*      */   
/*      */   private boolean save(ChunkHolder chunkHolder, long currentTime) {
/*  728 */     if (!chunkHolder.isAccessible() || !chunkHolder.isSavable())
/*      */     {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  750 */       return false; }  Chunk chunk = chunkHolder.getLatest(); if (chunk instanceof net.minecraft.world.chunk.WrapperProtoChunk || chunk instanceof WorldChunk) {
/*      */       if (!chunk.needsSaving())
/*      */         return false;  long l = chunk.getPos().toLong(); long m = this.chunkToNextSaveTimeMs.getOrDefault(l, -1L); if (currentTime < m)
/*      */         return false;  boolean bl = save(chunk); chunkHolder.updateAccessibleStatus(); if (bl)
/*      */         this.chunkToNextSaveTimeMs.put(l, currentTime + 10000L);  return bl;
/*  755 */     }  return false; } private boolean save(Chunk chunk) { this.pointOfInterestStorage.saveChunk(chunk.getPos());
/*  756 */     if (!chunk.tryMarkSaved()) {
/*  757 */       return false;
/*      */     }
/*  759 */     ChunkPos chunkPos = chunk.getPos();
/*      */     
/*      */     try {
/*  762 */       ChunkStatus chunkStatus = chunk.getStatus();
/*  763 */       if (chunkStatus.getChunkType() != ChunkType.LEVELCHUNK) {
/*  764 */         if (isLevelChunk(chunkPos)) {
/*  765 */           return false;
/*      */         }
/*      */         
/*  768 */         if (chunkStatus == ChunkStatus.EMPTY && chunk.getStructureStarts().values().stream().noneMatch(StructureStart::hasChildren)) {
/*  769 */           return false;
/*      */         }
/*      */       } 
/*      */       
/*  773 */       Profilers.get().visit("chunkSave");
/*  774 */       this.chunksBeingSavedCount.incrementAndGet();
/*  775 */       SerializedChunk serializedChunk = SerializedChunk.fromChunk(this.world, chunk);
/*  776 */       Objects.requireNonNull(serializedChunk); CompletableFuture<NbtCompound> completableFuture = CompletableFuture.supplyAsync(serializedChunk::serialize, (Executor)Util.getMainWorkerExecutor());
/*  777 */       Objects.requireNonNull(completableFuture); setNbt(chunkPos, completableFuture::join).handle((void_, exception) -> {
/*      */             if (exception != null) {
/*      */               this.world.getServer().onChunkSaveFailure(exception, getStorageKey(), chunkPos);
/*      */             }
/*      */             
/*      */             this.chunksBeingSavedCount.decrementAndGet();
/*      */             return null;
/*      */           });
/*  785 */       mark(chunkPos, chunkStatus.getChunkType());
/*  786 */       return true;
/*  787 */     } catch (Exception exception) {
/*  788 */       this.world.getServer().onChunkSaveFailure(exception, getStorageKey(), chunkPos);
/*  789 */       return false;
/*      */     }  }
/*      */ 
/*      */   
/*      */   private boolean isLevelChunk(ChunkPos pos) {
/*      */     NbtCompound nbtCompound;
/*  795 */     byte b = this.chunkToType.get(pos.toLong());
/*  796 */     if (b != 0) {
/*  797 */       return (b == 1);
/*      */     }
/*      */     
/*      */     try {
/*  801 */       nbtCompound = ((Optional<NbtCompound>)getUpdatedChunkNbt(pos).join()).orElse(null);
/*  802 */       if (nbtCompound == null) {
/*  803 */         markAsProtoChunk(pos);
/*  804 */         return false;
/*      */       } 
/*  806 */     } catch (Exception exception) {
/*  807 */       LOGGER.error("Failed to read chunk {}", pos, exception);
/*  808 */       markAsProtoChunk(pos);
/*  809 */       return false;
/*      */     } 
/*      */     
/*  812 */     ChunkType chunkType = SerializedChunk.getChunkStatus(nbtCompound).getChunkType();
/*  813 */     return (mark(pos, chunkType) == 1);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void setViewDistance(int watchDistance) {
/*  818 */     int i = MathHelper.clamp(watchDistance, 2, 32);
/*  819 */     if (i != this.watchDistance) {
/*  820 */       this.watchDistance = i;
/*  821 */       this.levelManager.setWatchDistance(this.watchDistance);
/*      */       
/*  823 */       for (ServerPlayerEntity serverPlayerEntity : this.playerChunkWatchingManager.getPlayersWatchingChunk()) {
/*  824 */         sendWatchPackets(serverPlayerEntity);
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   int getViewDistance(ServerPlayerEntity player) {
/*  830 */     return MathHelper.clamp(player.getViewDistance(), 2, this.watchDistance);
/*      */   }
/*      */   
/*      */   private void track(ServerPlayerEntity player, ChunkPos pos) {
/*  834 */     WorldChunk worldChunk = getPostProcessedChunk(pos.toLong());
/*  835 */     if (worldChunk != null) {
/*  836 */       track(player, worldChunk);
/*      */     }
/*      */   }
/*      */   
/*      */   private static void track(ServerPlayerEntity player, WorldChunk chunk) {
/*  841 */     player.networkHandler.chunkDataSender.add(chunk);
/*      */   }
/*      */   
/*      */   private static void untrack(ServerPlayerEntity player, ChunkPos pos) {
/*  845 */     player.networkHandler.chunkDataSender.unload(player, pos);
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public WorldChunk getPostProcessedChunk(long pos) {
/*  850 */     ChunkHolder chunkHolder = getChunkHolder(pos);
/*  851 */     return (chunkHolder == null) ? null : chunkHolder.getPostProcessedChunk();
/*      */   }
/*      */   
/*      */   public int getLoadedChunkCount() {
/*  855 */     return this.chunkHolders.size();
/*      */   }
/*      */   
/*      */   public ChunkLevelManager getLevelManager() {
/*  859 */     return this.levelManager;
/*      */   }
/*      */   
/*      */   protected Iterable<ChunkHolder> entryIterator() {
/*  863 */     return Iterables.unmodifiableIterable((Iterable)this.chunkHolders.values());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   void dump(Writer writer) throws IOException {
/*  884 */     CsvWriter csvWriter = CsvWriter.makeHeader().addColumn("x").addColumn("z").addColumn("level").addColumn("in_memory").addColumn("status").addColumn("full_status").addColumn("accessible_ready").addColumn("ticking_ready").addColumn("entity_ticking_ready").addColumn("ticket").addColumn("spawning").addColumn("block_entity_count").addColumn("ticking_ticket").addColumn("ticking_level").addColumn("block_ticks").addColumn("fluid_ticks").startBody(writer);
/*      */     
/*  886 */     for (ObjectBidirectionalIterator<Long2ObjectMap.Entry<ChunkHolder>> objectBidirectionalIterator = this.chunkHolders.long2ObjectEntrySet().iterator(); objectBidirectionalIterator.hasNext(); ) { Long2ObjectMap.Entry<ChunkHolder> entry = objectBidirectionalIterator.next();
/*  887 */       long l = entry.getLongKey();
/*  888 */       ChunkPos chunkPos = new ChunkPos(l);
/*  889 */       ChunkHolder chunkHolder = (ChunkHolder)entry.getValue();
/*  890 */       Optional<Chunk> optional = Optional.ofNullable(chunkHolder.getLatest());
/*  891 */       Optional<WorldChunk> optional2 = optional.flatMap(chunk -> (chunk instanceof WorldChunk) ? Optional.<WorldChunk>of((WorldChunk)chunk) : Optional.empty());
/*  892 */       csvWriter.printRow(new Object[] { 
/*  893 */             Integer.valueOf(chunkPos.x), 
/*  894 */             Integer.valueOf(chunkPos.z), 
/*  895 */             Integer.valueOf(chunkHolder.getLevel()), 
/*  896 */             Boolean.valueOf(optional.isPresent()), optional
/*  897 */             .map(Chunk::getStatus).orElse(null), optional2
/*  898 */             .map(WorldChunk::getLevelType).orElse(null), 
/*  899 */             getFutureStatus(chunkHolder.getAccessibleFuture()), 
/*  900 */             getFutureStatus(chunkHolder.getTickingFuture()), 
/*  901 */             getFutureStatus(chunkHolder.getEntityTickingFuture()), this.ticketManager
/*  902 */             .getDebugString(l, false), 
/*  903 */             Boolean.valueOf(shouldTick(chunkPos)), optional2
/*  904 */             .<Integer>map(chunk -> Integer.valueOf(chunk.getBlockEntities().size())).orElse(Integer.valueOf(0)), this.ticketManager
/*  905 */             .getDebugString(l, true), 
/*  906 */             Integer.valueOf(this.levelManager.getLevel(l, true)), optional2
/*  907 */             .<Integer>map(chunk -> Integer.valueOf(chunk.getBlockTickScheduler().getTickCount())).orElse(Integer.valueOf(0)), optional2
/*  908 */             .<Integer>map(chunk -> Integer.valueOf(chunk.getFluidTickScheduler().getTickCount())).orElse(Integer.valueOf(0)) }); }
/*      */   
/*      */   }
/*      */ 
/*      */   
/*      */   private static String getFutureStatus(CompletableFuture<OptionalChunk<WorldChunk>> future) {
/*      */     try {
/*  915 */       OptionalChunk<WorldChunk> optionalChunk = future.getNow(null);
/*  916 */       if (optionalChunk != null) {
/*  917 */         return optionalChunk.isPresent() ? "done" : "unloaded";
/*      */       }
/*  919 */       return "not completed";
/*      */     }
/*  921 */     catch (CompletionException completionException) {
/*  922 */       return "failed " + completionException.getCause().getMessage();
/*  923 */     } catch (CancellationException cancellationException) {
/*  924 */       return "cancelled";
/*      */     } 
/*      */   }
/*      */   
/*      */   private CompletableFuture<Optional<NbtCompound>> getUpdatedChunkNbt(ChunkPos chunkPos) {
/*  929 */     return getNbt(chunkPos).thenApplyAsync(nbt -> nbt.map(this::updateChunkNbt), Util.getMainWorkerExecutor().named("upgradeChunk"));
/*      */   }
/*      */   
/*      */   private NbtCompound updateChunkNbt(NbtCompound nbt) {
/*  933 */     return updateChunkNbt(this.world.getRegistryKey(), this.persistentStateManagerFactory, nbt, getChunkGenerator().getCodecKey());
/*      */   }
/*      */   
/*      */   void collectSpawningChunks(List<WorldChunk> chunks) {
/*  937 */     LongIterator longIterator = this.levelManager.iterateChunkPosToTick();
/*      */     
/*  939 */     while (longIterator.hasNext()) {
/*  940 */       ChunkHolder chunkHolder = (ChunkHolder)this.chunkHolders.get(longIterator.nextLong());
/*  941 */       if (chunkHolder == null)
/*  942 */         continue;  WorldChunk worldChunk = chunkHolder.getWorldChunk();
/*  943 */       if (worldChunk != null && isAnyPlayerTicking(chunkHolder.getPos())) {
/*  944 */         chunks.add(worldChunk);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   void forEachBlockTickingChunk(Consumer<WorldChunk> chunkConsumer) {
/*  951 */     this.levelManager.forEachBlockTickingChunk(chunkPos -> {
/*      */           ChunkHolder chunkHolder = (ChunkHolder)this.chunkHolders.get(chunkPos);
/*      */           if (chunkHolder == null)
/*      */             return; 
/*      */           WorldChunk worldChunk = chunkHolder.getWorldChunk();
/*      */           if (worldChunk == null)
/*      */             return; 
/*      */           consumer.accept(worldChunk);
/*      */         });
/*      */   }
/*      */   
/*      */   boolean shouldTick(ChunkPos pos) {
/*  963 */     TriState triState = this.levelManager.shouldTick(pos.toLong());
/*  964 */     return (triState == TriState.DEFAULT) ? isAnyPlayerTicking(pos) : triState.asBoolean(true);
/*      */   }
/*      */   
/*      */   private boolean isAnyPlayerTicking(ChunkPos pos) {
/*  968 */     for (ServerPlayerEntity serverPlayerEntity : this.playerChunkWatchingManager.getPlayersWatchingChunk()) {
/*  969 */       if (canTickChunk(serverPlayerEntity, pos)) {
/*  970 */         return true;
/*      */       }
/*      */     } 
/*      */     
/*  974 */     return false;
/*      */   }
/*      */   
/*      */   public List<ServerPlayerEntity> getPlayersWatchingChunk(ChunkPos pos) {
/*  978 */     long l = pos.toLong();
/*  979 */     if (!this.levelManager.shouldTick(l).asBoolean(true)) {
/*  980 */       return List.of();
/*      */     }
/*  982 */     ImmutableList.Builder<ServerPlayerEntity> builder = ImmutableList.builder();
/*      */     
/*  984 */     for (ServerPlayerEntity serverPlayerEntity : this.playerChunkWatchingManager.getPlayersWatchingChunk()) {
/*  985 */       if (canTickChunk(serverPlayerEntity, pos)) {
/*  986 */         builder.add(serverPlayerEntity);
/*      */       }
/*      */     } 
/*      */     
/*  990 */     return (List<ServerPlayerEntity>)builder.build();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean canTickChunk(ServerPlayerEntity player, ChunkPos pos) {
/* 1003 */     if (player.isSpectator()) {
/* 1004 */       return false;
/*      */     }
/* 1006 */     double d = getSquaredDistance(pos, player.getPos());
/* 1007 */     return (d < 16384.0D);
/*      */   }
/*      */ 
/*      */   
/*      */   private static double getSquaredDistance(ChunkPos pos, Vec3d vec3d) {
/* 1012 */     double d = ChunkSectionPos.getOffsetPos(pos.x, 8);
/* 1013 */     double e = ChunkSectionPos.getOffsetPos(pos.z, 8);
/* 1014 */     double f = d - vec3d.x;
/* 1015 */     double g = e - vec3d.z;
/* 1016 */     return f * f + g * g;
/*      */   }
/*      */   
/*      */   private boolean doesNotGenerateChunks(ServerPlayerEntity player) {
/* 1020 */     return (player.isSpectator() && !this.world.getGameRules().getBoolean(GameRules.SPECTATORS_GENERATE_CHUNKS));
/*      */   }
/*      */   
/*      */   void handlePlayerAddedOrRemoved(ServerPlayerEntity player, boolean added) {
/* 1024 */     boolean bl = doesNotGenerateChunks(player);
/* 1025 */     boolean bl2 = this.playerChunkWatchingManager.isWatchInactive(player);
/* 1026 */     if (added) {
/* 1027 */       this.playerChunkWatchingManager.add(player, bl);
/* 1028 */       updateWatchedSection(player);
/* 1029 */       if (!bl) {
/* 1030 */         this.levelManager.handleChunkEnter(ChunkSectionPos.from((EntityLike)player), player);
/*      */       }
/*      */       
/* 1033 */       player.setChunkFilter(ChunkFilter.IGNORE_ALL);
/* 1034 */       sendWatchPackets(player);
/*      */     } else {
/* 1036 */       ChunkSectionPos chunkSectionPos = player.getWatchedSection();
/* 1037 */       this.playerChunkWatchingManager.remove(player);
/* 1038 */       if (!bl2) {
/* 1039 */         this.levelManager.handleChunkLeave(chunkSectionPos, player);
/*      */       }
/*      */       
/* 1042 */       sendWatchPackets(player, ChunkFilter.IGNORE_ALL);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void updateWatchedSection(ServerPlayerEntity player) {
/* 1051 */     ChunkSectionPos chunkSectionPos = ChunkSectionPos.from((EntityLike)player);
/* 1052 */     player.setWatchedSection(chunkSectionPos);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updatePosition(ServerPlayerEntity player) {
/* 1062 */     for (ObjectIterator<EntityTracker> objectIterator = this.entityTrackers.values().iterator(); objectIterator.hasNext(); ) { EntityTracker entityTracker = objectIterator.next();
/* 1063 */       if (entityTracker.entity == player) {
/* 1064 */         entityTracker.updateTrackedStatus(this.world.getPlayers()); continue;
/*      */       } 
/* 1066 */       entityTracker.updateTrackedStatus(player); }
/*      */ 
/*      */ 
/*      */     
/* 1070 */     ChunkSectionPos chunkSectionPos = player.getWatchedSection();
/* 1071 */     ChunkSectionPos chunkSectionPos2 = ChunkSectionPos.from((EntityLike)player);
/* 1072 */     boolean bl = this.playerChunkWatchingManager.isWatchDisabled(player);
/* 1073 */     boolean bl2 = doesNotGenerateChunks(player);
/* 1074 */     boolean bl3 = (chunkSectionPos.asLong() != chunkSectionPos2.asLong());
/* 1075 */     if (bl3 || bl != bl2) {
/* 1076 */       updateWatchedSection(player);
/* 1077 */       if (!bl) {
/* 1078 */         this.levelManager.handleChunkLeave(chunkSectionPos, player);
/*      */       }
/*      */       
/* 1081 */       if (!bl2) {
/* 1082 */         this.levelManager.handleChunkEnter(chunkSectionPos2, player);
/*      */       }
/*      */       
/* 1085 */       if (!bl && bl2) {
/* 1086 */         this.playerChunkWatchingManager.disableWatch(player);
/*      */       }
/*      */       
/* 1089 */       if (bl && !bl2) {
/* 1090 */         this.playerChunkWatchingManager.enableWatch(player);
/*      */       }
/*      */       
/* 1093 */       sendWatchPackets(player);
/*      */     } 
/*      */   }
/*      */   
/*      */   private void sendWatchPackets(ServerPlayerEntity player) {
/* 1098 */     ChunkPos chunkPos = player.getChunkPos();
/* 1099 */     int i = getViewDistance(player);
/* 1100 */     ChunkFilter chunkFilter = player.getChunkFilter(); if (chunkFilter instanceof ChunkFilter.Cylindrical) { ChunkFilter.Cylindrical cylindrical = (ChunkFilter.Cylindrical)chunkFilter; if (cylindrical.center().equals(chunkPos) && cylindrical.viewDistance() == i)
/* 1101 */         return;  }  sendWatchPackets(player, ChunkFilter.cylindrical(chunkPos, i));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void sendWatchPackets(ServerPlayerEntity player, ChunkFilter chunkFilter) {
/*      */     // Byte code:
/*      */     //   0: aload_1
/*      */     //   1: invokevirtual getWorld : ()Lnet/minecraft/server/world/ServerWorld;
/*      */     //   4: aload_0
/*      */     //   5: getfield world : Lnet/minecraft/server/world/ServerWorld;
/*      */     //   8: if_acmpeq -> 12
/*      */     //   11: return
/*      */     //   12: aload_1
/*      */     //   13: invokevirtual getChunkFilter : ()Lnet/minecraft/server/network/ChunkFilter;
/*      */     //   16: astore_3
/*      */     //   17: aload_2
/*      */     //   18: instanceof net/minecraft/server/network/ChunkFilter$Cylindrical
/*      */     //   21: ifeq -> 89
/*      */     //   24: aload_2
/*      */     //   25: checkcast net/minecraft/server/network/ChunkFilter$Cylindrical
/*      */     //   28: astore #4
/*      */     //   30: aload_3
/*      */     //   31: instanceof net/minecraft/server/network/ChunkFilter$Cylindrical
/*      */     //   34: ifeq -> 59
/*      */     //   37: aload_3
/*      */     //   38: checkcast net/minecraft/server/network/ChunkFilter$Cylindrical
/*      */     //   41: astore #5
/*      */     //   43: aload #5
/*      */     //   45: invokevirtual center : ()Lnet/minecraft/util/math/ChunkPos;
/*      */     //   48: aload #4
/*      */     //   50: invokevirtual center : ()Lnet/minecraft/util/math/ChunkPos;
/*      */     //   53: invokevirtual equals : (Ljava/lang/Object;)Z
/*      */     //   56: ifne -> 89
/*      */     //   59: aload_1
/*      */     //   60: getfield networkHandler : Lnet/minecraft/server/network/ServerPlayNetworkHandler;
/*      */     //   63: new net/minecraft/network/packet/s2c/play/ChunkRenderDistanceCenterS2CPacket
/*      */     //   66: dup
/*      */     //   67: aload #4
/*      */     //   69: invokevirtual center : ()Lnet/minecraft/util/math/ChunkPos;
/*      */     //   72: getfield x : I
/*      */     //   75: aload #4
/*      */     //   77: invokevirtual center : ()Lnet/minecraft/util/math/ChunkPos;
/*      */     //   80: getfield z : I
/*      */     //   83: invokespecial <init> : (II)V
/*      */     //   86: invokevirtual sendPacket : (Lnet/minecraft/network/packet/Packet;)V
/*      */     //   89: aload_3
/*      */     //   90: aload_2
/*      */     //   91: aload_0
/*      */     //   92: aload_1
/*      */     //   93: <illegal opcode> accept : (Lnet/minecraft/server/world/ServerChunkLoadingManager;Lnet/minecraft/server/network/ServerPlayerEntity;)Ljava/util/function/Consumer;
/*      */     //   98: aload_1
/*      */     //   99: <illegal opcode> accept : (Lnet/minecraft/server/network/ServerPlayerEntity;)Ljava/util/function/Consumer;
/*      */     //   104: invokestatic forEachChangedChunk : (Lnet/minecraft/server/network/ChunkFilter;Lnet/minecraft/server/network/ChunkFilter;Ljava/util/function/Consumer;Ljava/util/function/Consumer;)V
/*      */     //   107: aload_1
/*      */     //   108: aload_2
/*      */     //   109: invokevirtual setChunkFilter : (Lnet/minecraft/server/network/ChunkFilter;)V
/*      */     //   112: return
/*      */     // Line number table:
/*      */     //   Java source line number -> byte code offset
/*      */     //   #1106	-> 0
/*      */     //   #1116	-> 11
/*      */     //   #1107	-> 12
/*      */     //   #1108	-> 17
/*      */     //   #1110	-> 59
/*      */     //   #1113	-> 89
/*      */     //   #1114	-> 107
/*      */     //   #1116	-> 112
/*      */     // Local variable table:
/*      */     //   start	length	slot	name	descriptor
/*      */     //   0	113	0	this	Lnet/minecraft/server/world/ServerChunkLoadingManager;
/*      */     //   0	113	1	player	Lnet/minecraft/server/network/ServerPlayerEntity;
/*      */     //   0	113	2	chunkFilter	Lnet/minecraft/server/network/ChunkFilter;
/*      */     //   17	96	3	chunkFilter2	Lnet/minecraft/server/network/ChunkFilter;
/*      */     //   30	59	4	cylindrical	Lnet/minecraft/server/network/ChunkFilter$Cylindrical;
/*      */     //   43	16	5	cylindrical2	Lnet/minecraft/server/network/ChunkFilter$Cylindrical;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<ServerPlayerEntity> getPlayersWatchingChunk(ChunkPos chunkPos, boolean onlyOnWatchDistanceEdge) {
/* 1120 */     Set<ServerPlayerEntity> set = this.playerChunkWatchingManager.getPlayersWatchingChunk();
/* 1121 */     ImmutableList.Builder<ServerPlayerEntity> builder = ImmutableList.builder();
/*      */     
/* 1123 */     for (ServerPlayerEntity serverPlayerEntity : set) {
/* 1124 */       if ((onlyOnWatchDistanceEdge && isOnTrackEdge(serverPlayerEntity, chunkPos.x, chunkPos.z)) || (!onlyOnWatchDistanceEdge && 
/* 1125 */         isTracked(serverPlayerEntity, chunkPos.x, chunkPos.z))) {
/* 1126 */         builder.add(serverPlayerEntity);
/*      */       }
/*      */     } 
/*      */     
/* 1130 */     return (List<ServerPlayerEntity>)builder.build();
/*      */   }
/*      */   
/*      */   protected void loadEntity(Entity entity) {
/* 1134 */     if (entity instanceof net.minecraft.entity.boss.dragon.EnderDragonPart)
/* 1135 */       return;  EntityType<?> entityType = entity.getType();
/* 1136 */     int i = entityType.getMaxTrackDistance() * 16;
/* 1137 */     if (i == 0)
/* 1138 */       return;  int j = entityType.getTrackTickInterval();
/* 1139 */     if (this.entityTrackers.containsKey(entity.getId())) {
/* 1140 */       throw (IllegalStateException)Util.getFatalOrPause(new IllegalStateException("Entity is already tracked!"));
/*      */     }
/* 1142 */     EntityTracker entityTracker = new EntityTracker(this, entity, i, j, entityType.alwaysUpdateVelocity());
/* 1143 */     this.entityTrackers.put(entity.getId(), entityTracker);
/* 1144 */     entityTracker.updateTrackedStatus(this.world.getPlayers());
/* 1145 */     if (entity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity;
/* 1146 */       handlePlayerAddedOrRemoved(serverPlayerEntity, true);
/*      */       
/* 1148 */       for (ObjectIterator<EntityTracker> objectIterator = this.entityTrackers.values().iterator(); objectIterator.hasNext(); ) { EntityTracker entityTracker2 = objectIterator.next();
/* 1149 */         if (entityTracker2.entity != serverPlayerEntity) {
/* 1150 */           entityTracker2.updateTrackedStatus(serverPlayerEntity);
/*      */         } }
/*      */        }
/*      */   
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void unloadEntity(Entity entity) {
/* 1160 */     if (entity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity;
/* 1161 */       handlePlayerAddedOrRemoved(serverPlayerEntity, false);
/*      */       
/* 1163 */       for (ObjectIterator<EntityTracker> objectIterator = this.entityTrackers.values().iterator(); objectIterator.hasNext(); ) { EntityTracker entityTracker = objectIterator.next();
/* 1164 */         entityTracker.stopTracking(serverPlayerEntity); }
/*      */        }
/*      */ 
/*      */     
/* 1168 */     EntityTracker entityTracker2 = (EntityTracker)this.entityTrackers.remove(entity.getId());
/* 1169 */     if (entityTracker2 != null) {
/* 1170 */       entityTracker2.stopTracking();
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void tickEntityMovement() {
/* 1183 */     for (ServerPlayerEntity serverPlayerEntity : this.playerChunkWatchingManager.getPlayersWatchingChunk()) {
/* 1184 */       sendWatchPackets(serverPlayerEntity);
/*      */     }
/*      */     
/* 1187 */     List<ServerPlayerEntity> list = Lists.newArrayList();
/* 1188 */     List<ServerPlayerEntity> list2 = this.world.getPlayers();
/*      */     ObjectIterator<EntityTracker> objectIterator;
/* 1190 */     for (objectIterator = this.entityTrackers.values().iterator(); objectIterator.hasNext(); ) { EntityTracker entityTracker = objectIterator.next();
/* 1191 */       ChunkSectionPos chunkSectionPos = entityTracker.trackedSection;
/* 1192 */       ChunkSectionPos chunkSectionPos2 = ChunkSectionPos.from((EntityLike)entityTracker.entity);
/* 1193 */       boolean bl = !Objects.equals(chunkSectionPos, chunkSectionPos2);
/* 1194 */       if (bl) {
/* 1195 */         entityTracker.updateTrackedStatus(list2);
/* 1196 */         Entity entity = entityTracker.entity;
/* 1197 */         if (entity instanceof ServerPlayerEntity) {
/* 1198 */           list.add((ServerPlayerEntity)entity);
/*      */         }
/*      */         
/* 1201 */         entityTracker.trackedSection = chunkSectionPos2;
/*      */       } 
/*      */       
/* 1204 */       if (bl || this.levelManager.shouldTickEntities(chunkSectionPos2.toChunkPos().toLong())) {
/* 1205 */         entityTracker.entry.tick();
/*      */       } }
/*      */ 
/*      */     
/* 1209 */     if (!list.isEmpty()) {
/* 1210 */       for (objectIterator = this.entityTrackers.values().iterator(); objectIterator.hasNext(); ) { EntityTracker entityTracker = objectIterator.next();
/* 1211 */         entityTracker.updateTrackedStatus(list); }
/*      */     
/*      */     }
/*      */   }
/*      */   
/*      */   public void sendToOtherNearbyPlayers(Entity entity, Packet<?> packet) {
/* 1217 */     EntityTracker entityTracker = (EntityTracker)this.entityTrackers.get(entity.getId());
/* 1218 */     if (entityTracker != null) {
/* 1219 */       entityTracker.sendToOtherNearbyPlayers(packet);
/*      */     }
/*      */   }
/*      */   
/*      */   protected void sendToNearbyPlayers(Entity entity, Packet<?> packet) {
/* 1224 */     EntityTracker entityTracker = (EntityTracker)this.entityTrackers.get(entity.getId());
/* 1225 */     if (entityTracker != null) {
/* 1226 */       entityTracker.sendToNearbyPlayers(packet);
/*      */     }
/*      */   }
/*      */   
/*      */   public void sendChunkBiomePackets(List<Chunk> chunks) {
/* 1231 */     Map<ServerPlayerEntity, List<WorldChunk>> map = new HashMap<>();
/*      */     
/* 1233 */     for (Chunk chunk : chunks) {
/* 1234 */       WorldChunk worldChunk2; ChunkPos chunkPos = chunk.getPos();
/*      */       
/* 1236 */       if (chunk instanceof WorldChunk) { WorldChunk worldChunk = (WorldChunk)chunk;
/* 1237 */         worldChunk2 = worldChunk; }
/*      */       else
/* 1239 */       { worldChunk2 = this.world.getChunk(chunkPos.x, chunkPos.z); }
/*      */ 
/*      */       
/* 1242 */       for (ServerPlayerEntity serverPlayerEntity : getPlayersWatchingChunk(chunkPos, false)) {
/* 1243 */         ((List<WorldChunk>)map.computeIfAbsent(serverPlayerEntity, player -> new ArrayList())).add(worldChunk2);
/*      */       }
/*      */     } 
/*      */     
/* 1247 */     map.forEach((player, chunksx) -> player.networkHandler.sendPacket((Packet)ChunkBiomeDataS2CPacket.create(chunksx)));
/*      */   }
/*      */   
/*      */   protected PointOfInterestStorage getPointOfInterestStorage() {
/* 1251 */     return this.pointOfInterestStorage;
/*      */   }
/*      */   
/*      */   public String getSaveDir() {
/* 1255 */     return this.saveDir;
/*      */   }
/*      */   
/*      */   void onChunkStatusChange(ChunkPos chunkPos, ChunkLevelType levelType) {
/* 1259 */     this.chunkStatusChangeListener.onChunkStatusChange(chunkPos, levelType);
/*      */   }
/*      */   
/*      */   public void forceLighting(ChunkPos centerPos, int radius) {
/* 1263 */     int i = radius + 1;
/* 1264 */     ChunkPos.stream(centerPos, i).forEach(pos -> {
/*      */           ChunkHolder chunkHolder = getChunkHolder(pos.toLong());
/*      */           if (chunkHolder != null) {
/*      */             chunkHolder.combinePostProcessingFuture(this.lightingProvider.enqueue(pos.x, pos.z));
/*      */           }
/*      */         });
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private class EntityTracker
/*      */   {
/*      */     final EntityTrackerEntry entry;
/*      */ 
/*      */     
/*      */     final Entity entity;
/*      */ 
/*      */     
/*      */     private final int maxDistance;
/*      */ 
/*      */     
/*      */     ChunkSectionPos trackedSection;
/*      */ 
/*      */     
/*      */     private final Set<PlayerAssociatedNetworkHandler> listeners;
/*      */ 
/*      */ 
/*      */     
/*      */     public EntityTracker(ServerChunkLoadingManager serverChunkLoadingManager, Entity entity, int maxDistance, int tickInterval, boolean alwaysUpdateVelocity) {
/* 1293 */       this.listeners = Sets.newIdentityHashSet(); this.entry = new EntityTrackerEntry(serverChunkLoadingManager.world, entity, tickInterval, alwaysUpdateVelocity, this::sendToOtherNearbyPlayers, this::sendToOtherNearbyPlayers);
/*      */ 
/*      */       
/* 1296 */       this.entity = entity;
/* 1297 */       this.maxDistance = maxDistance;
/* 1298 */       this.trackedSection = ChunkSectionPos.from((EntityLike)entity);
/*      */     }
/*      */     
/*      */     public boolean equals(Object o) {
/* 1302 */       return (o instanceof EntityTracker) ? ((((EntityTracker)o).entity.getId() == this.entity.getId())) : false;
/*      */     }
/*      */     
/*      */     public int hashCode() {
/* 1306 */       return this.entity.getId();
/*      */     }
/*      */     
/*      */     public void sendToOtherNearbyPlayers(Packet<?> packet) {
/* 1310 */       for (PlayerAssociatedNetworkHandler playerAssociatedNetworkHandler : this.listeners) {
/* 1311 */         playerAssociatedNetworkHandler.sendPacket(packet);
/*      */       }
/*      */     }
/*      */     
/*      */     public void sendToOtherNearbyPlayers(Packet<?> packet, List<UUID> except) {
/* 1316 */       for (PlayerAssociatedNetworkHandler playerAssociatedNetworkHandler : this.listeners) {
/* 1317 */         if (!except.contains(playerAssociatedNetworkHandler.getPlayer().getUuid())) {
/* 1318 */           playerAssociatedNetworkHandler.sendPacket(packet);
/*      */         }
/*      */       } 
/*      */     }
/*      */     
/*      */     public void sendToNearbyPlayers(Packet<?> packet) {
/* 1324 */       sendToOtherNearbyPlayers(packet);
/* 1325 */       if (this.entity instanceof ServerPlayerEntity) {
/* 1326 */         ((ServerPlayerEntity)this.entity).networkHandler.sendPacket(packet);
/*      */       }
/*      */     }
/*      */     
/*      */     public void stopTracking() {
/* 1331 */       for (PlayerAssociatedNetworkHandler playerAssociatedNetworkHandler : this.listeners) {
/* 1332 */         this.entry.stopTracking(playerAssociatedNetworkHandler.getPlayer());
/*      */       }
/*      */     }
/*      */     
/*      */     public void stopTracking(ServerPlayerEntity player) {
/* 1337 */       if (this.listeners.remove(player.networkHandler)) {
/* 1338 */         this.entry.stopTracking(player);
/*      */       }
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void updateTrackedStatus(ServerPlayerEntity player) {
/* 1351 */       if (player == this.entity)
/* 1352 */         return;  Vec3d vec3d = player.getPos().subtract(this.entity.getPos());
/* 1353 */       int i = this.field_18245.getViewDistance(player);
/* 1354 */       double d = Math.min(getMaxTrackDistance(), i * 16);
/* 1355 */       double e = vec3d.x * vec3d.x + vec3d.z * vec3d.z;
/* 1356 */       double f = d * d;
/* 1357 */       boolean bl = (e <= f && this.entity.canBeSpectated(player) && this.field_18245.isTracked(player, (this.entity.getChunkPos()).x, (this.entity.getChunkPos()).z));
/*      */ 
/*      */       
/* 1360 */       if (bl) {
/* 1361 */         if (this.listeners.add(player.networkHandler)) {
/* 1362 */           this.entry.startTracking(player);
/*      */         }
/* 1364 */       } else if (this.listeners.remove(player.networkHandler)) {
/* 1365 */         this.entry.stopTracking(player);
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/*      */     private int adjustTrackingDistance(int initialDistance) {
/* 1371 */       return this.field_18245.world.getServer().adjustTrackingDistance(initialDistance);
/*      */     }
/*      */     
/*      */     private int getMaxTrackDistance() {
/* 1375 */       int i = this.maxDistance;
/*      */       
/* 1377 */       for (Entity entity : this.entity.getPassengersDeep()) {
/* 1378 */         int j = entity.getType().getMaxTrackDistance() * 16;
/* 1379 */         if (j > i) {
/* 1380 */           i = j;
/*      */         }
/*      */       } 
/*      */       
/* 1384 */       return adjustTrackingDistance(i);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public void updateTrackedStatus(List<ServerPlayerEntity> players) {
/* 1393 */       for (ServerPlayerEntity serverPlayerEntity : players)
/* 1394 */         updateTrackedStatus(serverPlayerEntity); 
/*      */     }
/*      */   }
/*      */   
/*      */   private class LevelManager
/*      */     extends ChunkLevelManager {
/*      */     protected LevelManager(ServerChunkLoadingManager serverChunkLoadingManager, ChunkTicketManager ticketManager, Executor executor, Executor mainThreadExecutor) {
/* 1401 */       super(ticketManager, executor, mainThreadExecutor);
/*      */     }
/*      */ 
/*      */     
/*      */     protected boolean isUnloaded(long pos) {
/* 1406 */       return this.field_17443.unloadedChunks.contains(pos);
/*      */     }
/*      */ 
/*      */     
/*      */     @Nullable
/*      */     protected ChunkHolder getChunkHolder(long pos) {
/* 1412 */       return this.field_17443.getCurrentChunkHolder(pos);
/*      */     }
/*      */ 
/*      */     
/*      */     @Nullable
/*      */     protected ChunkHolder setLevel(long pos, int level, @Nullable ChunkHolder holder, int i) {
/* 1418 */       return this.field_17443.setLevel(pos, level, holder, i);
/*      */     }
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\world\ServerChunkLoadingManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */