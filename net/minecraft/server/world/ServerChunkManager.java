/*     */ package net.minecraft.server.world;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import com.mojang.datafixers.DataFixer;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import it.unimi.dsi.fastutil.longs.LongSet;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*     */ import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
/*     */ import java.io.IOException;
/*     */ import java.nio.file.Path;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.CompletionStage;
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.function.BooleanSupplier;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.SpawnGroup;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.server.WorldGenerationProgressListener;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.structure.StructureTemplateManager;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.annotation.Debug;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.util.path.PathUtil;
/*     */ import net.minecraft.util.profiler.Profiler;
/*     */ import net.minecraft.util.profiler.Profilers;
/*     */ import net.minecraft.util.thread.ThreadExecutor;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.LightType;
/*     */ import net.minecraft.world.PersistentState;
/*     */ import net.minecraft.world.PersistentStateManager;
/*     */ import net.minecraft.world.SpawnDensityCapper;
/*     */ import net.minecraft.world.SpawnHelper;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.chunk.AbstractChunkHolder;
/*     */ import net.minecraft.world.chunk.Chunk;
/*     */ import net.minecraft.world.chunk.ChunkManager;
/*     */ import net.minecraft.world.chunk.ChunkProvider;
/*     */ import net.minecraft.world.chunk.ChunkStatus;
/*     */ import net.minecraft.world.chunk.ChunkStatusChangeListener;
/*     */ import net.minecraft.world.chunk.WorldChunk;
/*     */ import net.minecraft.world.chunk.light.LightSourceView;
/*     */ import net.minecraft.world.chunk.light.LightingProvider;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ import net.minecraft.world.gen.chunk.placement.StructurePlacementCalculator;
/*     */ import net.minecraft.world.gen.noise.NoiseConfig;
/*     */ import net.minecraft.world.level.storage.LevelStorage;
/*     */ import net.minecraft.world.poi.PointOfInterestStorage;
/*     */ import net.minecraft.world.storage.NbtScannable;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ServerChunkManager
/*     */   extends ChunkManager
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private final ChunkLevelManager levelManager;
/*     */   private final ServerWorld world;
/*     */   final Thread serverThread;
/*     */   final ServerLightingProvider lightingProvider;
/*     */   private final MainThreadExecutor mainThreadExecutor;
/*     */   public final ServerChunkLoadingManager chunkLoadingManager;
/*     */   private final PersistentStateManager persistentStateManager;
/*     */   private final ChunkTicketManager ticketManager;
/*     */   private long lastTickTime;
/*     */   private boolean spawnMonsters;
/*     */   private boolean spawnAnimals;
/*     */   private static final int CACHE_SIZE = 4;
/*     */   private final long[] chunkPosCache;
/*     */   private final ChunkStatus[] chunkStatusCache;
/*     */   private final Chunk[] chunkCache;
/*     */   private final List<WorldChunk> spawningChunks;
/*     */   private final Set<ChunkHolder> chunksToBroadcastUpdate;
/*     */   @Nullable
/*     */   @Debug
/*     */   private SpawnHelper.Info spawnInfo;
/*     */   
/*     */   public ServerChunkManager(ServerWorld world, LevelStorage.Session session, DataFixer dataFixer, StructureTemplateManager structureTemplateManager, Executor workerExecutor, ChunkGenerator chunkGenerator, int viewDistance, int simulationDistance, boolean dsync, WorldGenerationProgressListener worldGenerationProgressListener, ChunkStatusChangeListener chunkStatusChangeListener, Supplier<PersistentStateManager> persistentStateManagerFactory) {
/*  95 */     this.spawnMonsters = true; this.spawnAnimals = true; this.chunkPosCache = new long[4]; this.chunkStatusCache = new ChunkStatus[4]; this.chunkCache = new Chunk[4]; this.spawningChunks = (List<WorldChunk>)new ObjectArrayList(); this.chunksToBroadcastUpdate = (Set<ChunkHolder>)new ReferenceOpenHashSet(); this.world = world;
/*  96 */     this.mainThreadExecutor = new MainThreadExecutor(this, world);
/*  97 */     this.serverThread = Thread.currentThread();
/*  98 */     Path path = session.getWorldDirectory(world.getRegistryKey()).resolve("data");
/*     */     
/*     */     try {
/* 101 */       PathUtil.createDirectories(path);
/* 102 */     } catch (IOException iOException) {
/* 103 */       LOGGER.error("Failed to create dimension data storage directory", iOException);
/*     */     } 
/*     */     
/* 106 */     this.persistentStateManager = new PersistentStateManager(new PersistentState.Context(world), path, dataFixer, (RegistryWrapper.WrapperLookup)world.getRegistryManager());
/* 107 */     this.ticketManager = (ChunkTicketManager)this.persistentStateManager.getOrCreate(ChunkTicketManager.STATE_TYPE);
/* 108 */     this.chunkLoadingManager = new ServerChunkLoadingManager(world, session, dataFixer, structureTemplateManager, workerExecutor, this.mainThreadExecutor, (ChunkProvider)this, chunkGenerator, worldGenerationProgressListener, chunkStatusChangeListener, persistentStateManagerFactory, this.ticketManager, viewDistance, dsync);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 124 */     this.lightingProvider = this.chunkLoadingManager.getLightingProvider();
/* 125 */     this.levelManager = this.chunkLoadingManager.getLevelManager();
/* 126 */     this.levelManager.setSimulationDistance(simulationDistance);
/* 127 */     initChunkCaches();
/*     */   }
/*     */   
/*     */   public ServerLightingProvider getLightingProvider() {
/* 131 */     return this.lightingProvider;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private ChunkHolder getChunkHolder(long pos) {
/* 136 */     return this.chunkLoadingManager.getChunkHolder(pos);
/*     */   }
/*     */   
/*     */   public int getTotalChunksLoadedCount() {
/* 140 */     return this.chunkLoadingManager.getTotalChunksLoadedCount();
/*     */   }
/*     */   
/*     */   private void putInCache(long pos, @Nullable Chunk chunk, ChunkStatus status) {
/* 144 */     for (int i = 3; i > 0; i--) {
/* 145 */       this.chunkPosCache[i] = this.chunkPosCache[i - 1];
/* 146 */       this.chunkStatusCache[i] = this.chunkStatusCache[i - 1];
/* 147 */       this.chunkCache[i] = this.chunkCache[i - 1];
/*     */     } 
/*     */     
/* 150 */     this.chunkPosCache[0] = pos;
/* 151 */     this.chunkStatusCache[0] = status;
/* 152 */     this.chunkCache[0] = chunk;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Chunk getChunk(int x, int z, ChunkStatus leastStatus, boolean create) {
/* 158 */     if (Thread.currentThread() != this.serverThread) {
/* 159 */       return CompletableFuture.<Chunk>supplyAsync(() -> getChunk(i, j, chunkStatus, bl), (Executor)this.mainThreadExecutor).join();
/*     */     }
/* 161 */     Profiler profiler = Profilers.get();
/* 162 */     profiler.visit("getChunk");
/* 163 */     long l = ChunkPos.toLong(x, z);
/*     */     
/* 165 */     for (int i = 0; i < 4; i++) {
/* 166 */       if (l == this.chunkPosCache[i] && leastStatus == this.chunkStatusCache[i]) {
/* 167 */         Chunk chunk = this.chunkCache[i];
/* 168 */         if (chunk != null || !create) {
/* 169 */           return chunk;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 174 */     profiler.visit("getChunkCacheMiss");
/* 175 */     CompletableFuture<OptionalChunk<Chunk>> completableFuture = getChunkFuture(x, z, leastStatus, create);
/* 176 */     Objects.requireNonNull(completableFuture); this.mainThreadExecutor.runTasks(completableFuture::isDone);
/* 177 */     OptionalChunk<Chunk> optionalChunk = completableFuture.join();
/* 178 */     Chunk chunk2 = optionalChunk.orElse(null);
/* 179 */     if (chunk2 == null && create) {
/* 180 */       throw (IllegalStateException)Util.getFatalOrPause(new IllegalStateException("Chunk not there when requested: " + optionalChunk.getError()));
/*     */     }
/* 182 */     putInCache(l, chunk2, leastStatus);
/* 183 */     return chunk2;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public WorldChunk getWorldChunk(int chunkX, int chunkZ) {
/* 191 */     if (Thread.currentThread() != this.serverThread) {
/* 192 */       return null;
/*     */     }
/* 194 */     Profilers.get().visit("getChunkNow");
/* 195 */     long l = ChunkPos.toLong(chunkX, chunkZ);
/*     */     
/* 197 */     for (int i = 0; i < 4; i++) {
/* 198 */       if (l == this.chunkPosCache[i] && this.chunkStatusCache[i] == ChunkStatus.FULL) {
/* 199 */         Chunk chunk1 = this.chunkCache[i];
/* 200 */         return (chunk1 instanceof WorldChunk) ? (WorldChunk)chunk1 : null;
/*     */       } 
/*     */     } 
/*     */     
/* 204 */     ChunkHolder chunkHolder = getChunkHolder(l);
/* 205 */     if (chunkHolder == null) {
/* 206 */       return null;
/*     */     }
/* 208 */     Chunk chunk = chunkHolder.getOrNull(ChunkStatus.FULL);
/* 209 */     if (chunk != null) {
/* 210 */       putInCache(l, chunk, ChunkStatus.FULL);
/* 211 */       if (chunk instanceof WorldChunk) {
/* 212 */         return (WorldChunk)chunk;
/*     */       }
/*     */     } 
/*     */     
/* 216 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void initChunkCaches() {
/* 222 */     Arrays.fill(this.chunkPosCache, ChunkPos.MARKER);
/* 223 */     Arrays.fill((Object[])this.chunkStatusCache, (Object)null);
/* 224 */     Arrays.fill((Object[])this.chunkCache, (Object)null);
/*     */   }
/*     */   public CompletableFuture<OptionalChunk<Chunk>> getChunkFutureSyncOnMainThread(int chunkX, int chunkZ, ChunkStatus leastStatus, boolean create) {
/*     */     CompletableFuture<OptionalChunk<Chunk>> completableFuture;
/* 228 */     boolean bl = (Thread.currentThread() == this.serverThread);
/*     */     
/* 230 */     if (bl) {
/* 231 */       completableFuture = getChunkFuture(chunkX, chunkZ, leastStatus, create);
/* 232 */       Objects.requireNonNull(completableFuture); this.mainThreadExecutor.runTasks(completableFuture::isDone);
/*     */     } else {
/*     */       
/* 235 */       completableFuture = CompletableFuture.supplyAsync(() -> getChunkFuture(i, j, chunkStatus, bl), (Executor)this.mainThreadExecutor).thenCompose(future -> future);
/*     */     } 
/*     */     
/* 238 */     return completableFuture;
/*     */   }
/*     */   
/*     */   private CompletableFuture<OptionalChunk<Chunk>> getChunkFuture(int chunkX, int chunkZ, ChunkStatus leastStatus, boolean create) {
/* 242 */     ChunkPos chunkPos = new ChunkPos(chunkX, chunkZ);
/* 243 */     long l = chunkPos.toLong();
/* 244 */     int i = ChunkLevels.getLevelFromStatus(leastStatus);
/* 245 */     ChunkHolder chunkHolder = getChunkHolder(l);
/* 246 */     if (create) {
/* 247 */       addTicket(new ChunkTicket(ChunkTicketType.UNKNOWN, i), chunkPos);
/* 248 */       if (isMissingForLevel(chunkHolder, i)) {
/* 249 */         Profiler profiler = Profilers.get();
/* 250 */         profiler.push("chunkLoad");
/* 251 */         updateChunks();
/* 252 */         chunkHolder = getChunkHolder(l);
/* 253 */         profiler.pop();
/* 254 */         if (isMissingForLevel(chunkHolder, i)) {
/* 255 */           throw (IllegalStateException)Util.getFatalOrPause(new IllegalStateException("No chunk holder after ticket has been added"));
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 260 */     return isMissingForLevel(chunkHolder, i) ? AbstractChunkHolder.UNLOADED_FUTURE : chunkHolder.load(leastStatus, this.chunkLoadingManager);
/*     */   }
/*     */   
/*     */   private boolean isMissingForLevel(@Nullable ChunkHolder holder, int maxLevel) {
/* 264 */     return (holder == null || holder.getLevel() > maxLevel);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isChunkLoaded(int x, int z) {
/* 269 */     ChunkHolder chunkHolder = getChunkHolder((new ChunkPos(x, z)).toLong());
/* 270 */     int i = ChunkLevels.getLevelFromStatus(ChunkStatus.FULL);
/* 271 */     return !isMissingForLevel(chunkHolder, i);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public LightSourceView getChunk(int chunkX, int chunkZ) {
/* 277 */     long l = ChunkPos.toLong(chunkX, chunkZ);
/* 278 */     ChunkHolder chunkHolder = getChunkHolder(l);
/* 279 */     return (LightSourceView)((chunkHolder == null) ? null : chunkHolder.getUncheckedOrNull(ChunkStatus.INITIALIZE_LIGHT.getPrevious()));
/*     */   }
/*     */   
/*     */   public World getWorld() {
/* 283 */     return this.world;
/*     */   }
/*     */   
/*     */   public boolean executeQueuedTasks() {
/* 287 */     return this.mainThreadExecutor.runTask();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   boolean updateChunks() {
/* 294 */     boolean bl = this.levelManager.update(this.chunkLoadingManager);
/* 295 */     boolean bl2 = this.chunkLoadingManager.updateHolderMap();
/* 296 */     this.chunkLoadingManager.updateChunks();
/* 297 */     if (bl || bl2) {
/*     */ 
/*     */       
/* 300 */       initChunkCaches();
/* 301 */       return true;
/*     */     } 
/*     */     return false;
/*     */   }
/*     */   public boolean isTickingFutureReady(long pos) {
/* 306 */     if (!this.world.shouldTickBlocksInChunk(pos)) {
/* 307 */       return false;
/*     */     }
/* 309 */     ChunkHolder chunkHolder = getChunkHolder(pos);
/* 310 */     return (chunkHolder == null) ? false : ((OptionalChunk)chunkHolder.getTickingFuture().getNow(ChunkHolder.UNLOADED_WORLD_CHUNK)).isPresent();
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(boolean flush) {
/* 315 */     updateChunks();
/* 316 */     this.chunkLoadingManager.save(flush);
/*     */   }
/*     */ 
/*     */   
/*     */   public void close() throws IOException {
/* 321 */     save(true);
/* 322 */     this.persistentStateManager.close();
/* 323 */     this.lightingProvider.close();
/* 324 */     this.chunkLoadingManager.close();
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick(BooleanSupplier shouldKeepTicking, boolean tickChunks) {
/* 329 */     Profiler profiler = Profilers.get();
/* 330 */     profiler.push("purge");
/* 331 */     if (this.world.getTickManager().shouldTick() || !tickChunks) {
/* 332 */       this.ticketManager.tick(this.chunkLoadingManager);
/*     */     }
/*     */     
/* 335 */     updateChunks();
/* 336 */     profiler.swap("chunks");
/* 337 */     if (tickChunks) {
/* 338 */       tickChunks();
/* 339 */       this.chunkLoadingManager.tickEntityMovement();
/*     */     } 
/*     */     
/* 342 */     profiler.swap("unload");
/* 343 */     this.chunkLoadingManager.tick(shouldKeepTicking);
/* 344 */     profiler.pop();
/* 345 */     initChunkCaches();
/*     */   }
/*     */   
/*     */   private void tickChunks() {
/* 349 */     long l = this.world.getTime();
/* 350 */     long m = l - this.lastTickTime;
/* 351 */     this.lastTickTime = l;
/* 352 */     if (this.world.isDebugWorld())
/* 353 */       return;  Profiler profiler = Profilers.get();
/* 354 */     profiler.push("pollingChunks");
/* 355 */     if (this.world.getTickManager().shouldTick()) {
/* 356 */       profiler.push("tickingChunks");
/* 357 */       tickChunks(profiler, m);
/* 358 */       profiler.pop();
/*     */     } 
/*     */     
/* 361 */     broadcastUpdates(profiler);
/* 362 */     profiler.pop();
/*     */   }
/*     */ 
/*     */   
/*     */   private void broadcastUpdates(Profiler profiler) {
/* 367 */     profiler.push("broadcast");
/*     */     
/* 369 */     for (ChunkHolder chunkHolder : this.chunksToBroadcastUpdate) {
/* 370 */       WorldChunk worldChunk = chunkHolder.getWorldChunk();
/* 371 */       if (worldChunk != null) {
/* 372 */         chunkHolder.flushUpdates(worldChunk);
/*     */       }
/*     */     } 
/*     */     
/* 376 */     this.chunksToBroadcastUpdate.clear();
/* 377 */     profiler.pop();
/*     */   }
/*     */   private void tickChunks(Profiler profiler, long timeDelta) {
/*     */     List<SpawnGroup> list;
/* 381 */     profiler.swap("naturalSpawnCount");
/* 382 */     int i = this.levelManager.getTickedChunkCount();
/* 383 */     SpawnHelper.Info info = SpawnHelper.setupSpawn(i, this.world.iterateEntities(), this::ifChunkLoaded, new SpawnDensityCapper(this.chunkLoadingManager));
/* 384 */     this.spawnInfo = info;
/* 385 */     profiler.swap("spawnAndTick");
/* 386 */     boolean bl = this.world.getGameRules().getBoolean(GameRules.DO_MOB_SPAWNING);
/* 387 */     int j = this.world.getGameRules().getInt(GameRules.RANDOM_TICK_SPEED);
/*     */     
/* 389 */     if (bl && (this.spawnMonsters || this.spawnAnimals)) {
/* 390 */       boolean bl2 = (this.world.getLevelProperties().getTime() % 400L == 0L);
/* 391 */       list = SpawnHelper.collectSpawnableGroups(info, this.spawnAnimals, this.spawnMonsters, bl2);
/*     */     } else {
/* 393 */       list = List.of();
/*     */     } 
/*     */     
/* 396 */     List<WorldChunk> list2 = this.spawningChunks;
/*     */     
/*     */     try {
/* 399 */       profiler.push("filteringSpawningChunks");
/* 400 */       this.chunkLoadingManager.collectSpawningChunks(list2);
/* 401 */       profiler.swap("shuffleSpawningChunks");
/* 402 */       Util.shuffle(list2, this.world.random);
/* 403 */       profiler.swap("tickSpawningChunks");
/*     */       
/* 405 */       for (WorldChunk worldChunk : list2) {
/* 406 */         tickSpawningChunk(worldChunk, timeDelta, list, info);
/*     */       }
/*     */     } finally {
/* 409 */       list2.clear();
/*     */     } 
/*     */     
/* 412 */     profiler.swap("tickTickingChunks");
/* 413 */     this.chunkLoadingManager.forEachBlockTickingChunk(chunk -> this.world.tickChunk(chunk, i));
/* 414 */     profiler.pop();
/* 415 */     profiler.swap("customSpawners");
/* 416 */     if (bl) {
/* 417 */       this.world.tickSpawners(this.spawnMonsters, this.spawnAnimals);
/*     */     }
/*     */   }
/*     */   
/*     */   private void tickSpawningChunk(WorldChunk chunk, long timeDelta, List<SpawnGroup> spawnableGroups, SpawnHelper.Info info) {
/* 422 */     ChunkPos chunkPos = chunk.getPos();
/* 423 */     chunk.increaseInhabitedTime(timeDelta);
/* 424 */     if (this.levelManager.shouldTickEntities(chunkPos.toLong())) {
/* 425 */       this.world.tickThunder(chunk);
/*     */     }
/*     */     
/* 428 */     if (spawnableGroups.isEmpty())
/* 429 */       return;  if (this.world.canSpawnEntitiesAt(chunkPos)) {
/* 430 */       SpawnHelper.spawn(this.world, chunk, info, spawnableGroups);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private void ifChunkLoaded(long pos, Consumer<WorldChunk> chunkConsumer) {
/* 436 */     ChunkHolder chunkHolder = getChunkHolder(pos);
/* 437 */     if (chunkHolder != null) {
/* 438 */       ((OptionalChunk<WorldChunk>)chunkHolder.getAccessibleFuture().getNow(ChunkHolder.UNLOADED_WORLD_CHUNK)).ifPresent(chunkConsumer);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public String getDebugString() {
/* 444 */     return Integer.toString(getLoadedChunkCount());
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public int getPendingTasks() {
/* 449 */     return this.mainThreadExecutor.getTaskCount();
/*     */   }
/*     */   
/*     */   public ChunkGenerator getChunkGenerator() {
/* 453 */     return this.chunkLoadingManager.getChunkGenerator();
/*     */   }
/*     */   
/*     */   public StructurePlacementCalculator getStructurePlacementCalculator() {
/* 457 */     return this.chunkLoadingManager.getStructurePlacementCalculator();
/*     */   }
/*     */   
/*     */   public NoiseConfig getNoiseConfig() {
/* 461 */     return this.chunkLoadingManager.getNoiseConfig();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getLoadedChunkCount() {
/* 466 */     return this.chunkLoadingManager.getLoadedChunkCount();
/*     */   }
/*     */   
/*     */   public void markForUpdate(BlockPos pos) {
/* 470 */     int i = ChunkSectionPos.getSectionCoord(pos.getX());
/* 471 */     int j = ChunkSectionPos.getSectionCoord(pos.getZ());
/* 472 */     ChunkHolder chunkHolder = getChunkHolder(ChunkPos.toLong(i, j));
/* 473 */     if (chunkHolder != null && chunkHolder.markForBlockUpdate(pos)) {
/* 474 */       this.chunksToBroadcastUpdate.add(chunkHolder);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void onLightUpdate(LightType type, ChunkSectionPos pos) {
/* 480 */     this.mainThreadExecutor.execute(() -> {
/*     */           ChunkHolder chunkHolder = getChunkHolder(chunkSectionPos.toChunkPos().toLong());
/*     */           if (chunkHolder != null && chunkHolder.markForLightUpdate(lightType, chunkSectionPos.getSectionY())) {
/*     */             this.chunksToBroadcastUpdate.add(chunkHolder);
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   public void addTicket(ChunkTicket ticket, ChunkPos pos) {
/* 489 */     this.ticketManager.addTicket(ticket, pos);
/*     */   }
/*     */   
/*     */   public void addTicket(ChunkTicketType type, ChunkPos pos, int radius) {
/* 493 */     this.ticketManager.addTicket(type, pos, radius);
/*     */   }
/*     */   
/*     */   public void removeTicket(ChunkTicketType type, ChunkPos pos, int radius) {
/* 497 */     this.ticketManager.removeTicket(type, pos, radius);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean setChunkForced(ChunkPos pos, boolean forced) {
/* 502 */     return this.ticketManager.setChunkForced(pos, forced);
/*     */   }
/*     */ 
/*     */   
/*     */   public LongSet getForcedChunks() {
/* 507 */     return this.ticketManager.getForcedChunks();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updatePosition(ServerPlayerEntity player) {
/* 518 */     if (!player.isRemoved()) {
/* 519 */       this.chunkLoadingManager.updatePosition(player);
/* 520 */       if (player.canReceiveWaypoints()) {
/* 521 */         this.world.getWaypointHandler().updatePlayerPos(player);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void unloadEntity(Entity entity) {
/* 527 */     this.chunkLoadingManager.unloadEntity(entity);
/*     */   }
/*     */   
/*     */   public void loadEntity(Entity entity) {
/* 531 */     this.chunkLoadingManager.loadEntity(entity);
/*     */   }
/*     */   
/*     */   public void sendToNearbyPlayers(Entity entity, Packet<?> packet) {
/* 535 */     this.chunkLoadingManager.sendToNearbyPlayers(entity, packet);
/*     */   }
/*     */   
/*     */   public void sendToOtherNearbyPlayers(Entity entity, Packet<?> packet) {
/* 539 */     this.chunkLoadingManager.sendToOtherNearbyPlayers(entity, packet);
/*     */   }
/*     */   
/*     */   public void applyViewDistance(int watchDistance) {
/* 543 */     this.chunkLoadingManager.setViewDistance(watchDistance);
/*     */   }
/*     */   
/*     */   public void applySimulationDistance(int simulationDistance) {
/* 547 */     this.levelManager.setSimulationDistance(simulationDistance);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setMobSpawnOptions(boolean spawnMonsters) {
/* 552 */     this.spawnMonsters = spawnMonsters;
/* 553 */     this.spawnAnimals = this.spawnAnimals;
/*     */   }
/*     */   
/*     */   public String getChunkLoadingDebugInfo(ChunkPos pos) {
/* 557 */     return this.chunkLoadingManager.getChunkLoadingDebugInfo(pos);
/*     */   }
/*     */   
/*     */   public PersistentStateManager getPersistentStateManager() {
/* 561 */     return this.persistentStateManager;
/*     */   }
/*     */   
/*     */   public PointOfInterestStorage getPointOfInterestStorage() {
/* 565 */     return this.chunkLoadingManager.getPointOfInterestStorage();
/*     */   }
/*     */   
/*     */   public NbtScannable getChunkIoWorker() {
/* 569 */     return this.chunkLoadingManager.getWorker();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   @Debug
/*     */   public SpawnHelper.Info getSpawnInfo() {
/* 575 */     return this.spawnInfo;
/*     */   }
/*     */   
/*     */   public void shutdown() {
/* 579 */     this.ticketManager.shutdown();
/*     */   }
/*     */   
/*     */   public void markForUpdate(ChunkHolder chunkHolder) {
/* 583 */     if (chunkHolder.hasPendingUpdates())
/* 584 */       this.chunksToBroadcastUpdate.add(chunkHolder); 
/*     */   }
/*     */   
/*     */   private final class MainThreadExecutor
/*     */     extends ThreadExecutor<Runnable> {
/*     */     MainThreadExecutor(ServerChunkManager serverChunkManager, World world) {
/* 590 */       super("Chunk source main thread executor for " + String.valueOf(world.getRegistryKey().getValue()));
/*     */     }
/*     */ 
/*     */     
/*     */     public void runTasks(BooleanSupplier stopCondition) {
/* 595 */       super.runTasks(() -> (MinecraftServer.checkWorldGenException() && booleanSupplier.getAsBoolean()));
/*     */     }
/*     */ 
/*     */     
/*     */     public Runnable createTask(Runnable runnable) {
/* 600 */       return runnable;
/*     */     }
/*     */ 
/*     */     
/*     */     protected boolean canExecute(Runnable task) {
/* 605 */       return true;
/*     */     }
/*     */ 
/*     */     
/*     */     protected boolean shouldExecuteAsync() {
/* 610 */       return true;
/*     */     }
/*     */ 
/*     */     
/*     */     protected Thread getThread() {
/* 615 */       return this.field_18810.serverThread;
/*     */     }
/*     */ 
/*     */     
/*     */     protected void executeTask(Runnable task) {
/* 620 */       Profilers.get().visit("runTask");
/* 621 */       super.executeTask(task);
/*     */     }
/*     */ 
/*     */     
/*     */     protected boolean runTask() {
/* 626 */       if (this.field_18810.updateChunks()) {
/* 627 */         return true;
/*     */       }
/* 629 */       this.field_18810.lightingProvider.tick();
/* 630 */       return super.runTask();
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\world\ServerChunkManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */