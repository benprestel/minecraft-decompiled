/*      */ package net.minecraft.server.world;
/*      */ 
/*      */ import com.google.common.annotations.VisibleForTesting;
/*      */ import com.google.common.collect.Lists;
/*      */ import com.mojang.datafixers.DataFixer;
/*      */ import com.mojang.datafixers.util.Pair;
/*      */ import com.mojang.logging.LogUtils;
/*      */ import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
/*      */ import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
/*      */ import it.unimi.dsi.fastutil.longs.LongSet;
/*      */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*      */ import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
/*      */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*      */ import it.unimi.dsi.fastutil.objects.ObjectIterator;
/*      */ import it.unimi.dsi.fastutil.objects.ObjectLinkedOpenHashSet;
/*      */ import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
/*      */ import java.io.IOException;
/*      */ import java.io.Writer;
/*      */ import java.nio.file.Files;
/*      */ import java.nio.file.Path;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Collection;
/*      */ import java.util.Comparator;
/*      */ import java.util.List;
/*      */ import java.util.Locale;
/*      */ import java.util.Objects;
/*      */ import java.util.Optional;
/*      */ import java.util.Set;
/*      */ import java.util.concurrent.Executor;
/*      */ import java.util.function.BooleanSupplier;
/*      */ import java.util.function.Function;
/*      */ import java.util.function.Predicate;
/*      */ import java.util.stream.Collectors;
/*      */ import java.util.stream.Stream;
/*      */ import net.minecraft.block.Block;
/*      */ import net.minecraft.block.BlockState;
/*      */ import net.minecraft.block.Blocks;
/*      */ import net.minecraft.block.SnowBlock;
/*      */ import net.minecraft.component.type.MapIdComponent;
/*      */ import net.minecraft.datafixer.DataFixTypes;
/*      */ import net.minecraft.entity.Entity;
/*      */ import net.minecraft.entity.EntityInteraction;
/*      */ import net.minecraft.entity.EntityType;
/*      */ import net.minecraft.entity.InteractionObserver;
/*      */ import net.minecraft.entity.LightningEntity;
/*      */ import net.minecraft.entity.LivingEntity;
/*      */ import net.minecraft.entity.SpawnGroup;
/*      */ import net.minecraft.entity.SpawnReason;
/*      */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*      */ import net.minecraft.entity.ai.pathing.PathNodeTypeCache;
/*      */ import net.minecraft.entity.boss.dragon.EnderDragonEntity;
/*      */ import net.minecraft.entity.boss.dragon.EnderDragonFight;
/*      */ import net.minecraft.entity.boss.dragon.EnderDragonPart;
/*      */ import net.minecraft.entity.damage.DamageSource;
/*      */ import net.minecraft.entity.mob.MobEntity;
/*      */ import net.minecraft.entity.mob.SkeletonHorseEntity;
/*      */ import net.minecraft.entity.player.PlayerEntity;
/*      */ import net.minecraft.fluid.Fluid;
/*      */ import net.minecraft.fluid.FluidState;
/*      */ import net.minecraft.item.FuelRegistry;
/*      */ import net.minecraft.item.map.MapState;
/*      */ import net.minecraft.network.packet.Packet;
/*      */ import net.minecraft.network.packet.s2c.play.BlockBreakingProgressS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.BlockEventS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.EntityDamageS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.GameStateChangeS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.ParticleS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.PlaySoundFromEntityS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.PlayerSpawnPositionS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.WorldEventS2CPacket;
/*      */ import net.minecraft.particle.ParticleEffect;
/*      */ import net.minecraft.recipe.BrewingRecipeRegistry;
/*      */ import net.minecraft.recipe.RecipeManager;
/*      */ import net.minecraft.recipe.ServerRecipeManager;
/*      */ import net.minecraft.registry.DynamicRegistryManager;
/*      */ import net.minecraft.registry.Registries;
/*      */ import net.minecraft.registry.RegistryKey;
/*      */ import net.minecraft.registry.RegistryKeys;
/*      */ import net.minecraft.registry.entry.RegistryEntry;
/*      */ import net.minecraft.registry.entry.RegistryEntryList;
/*      */ import net.minecraft.registry.tag.TagKey;
/*      */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*      */ import net.minecraft.scoreboard.Scoreboard;
/*      */ import net.minecraft.scoreboard.ServerScoreboard;
/*      */ import net.minecraft.server.MinecraftServer;
/*      */ import net.minecraft.server.WorldGenerationProgressListener;
/*      */ import net.minecraft.server.network.DebugInfoSender;
/*      */ import net.minecraft.server.network.ServerPlayerEntity;
/*      */ import net.minecraft.server.network.ServerWaypointHandler;
/*      */ import net.minecraft.sound.SoundCategory;
/*      */ import net.minecraft.sound.SoundEvent;
/*      */ import net.minecraft.state.property.Property;
/*      */ import net.minecraft.structure.StructureTemplateManager;
/*      */ import net.minecraft.text.MutableText;
/*      */ import net.minecraft.text.Text;
/*      */ import net.minecraft.util.CsvWriter;
/*      */ import net.minecraft.util.Identifier;
/*      */ import net.minecraft.util.ProgressListener;
/*      */ import net.minecraft.util.TypeFilter;
/*      */ import net.minecraft.util.Util;
/*      */ import net.minecraft.util.crash.CrashReport;
/*      */ import net.minecraft.util.crash.CrashReportSection;
/*      */ import net.minecraft.util.crash.ReportType;
/*      */ import net.minecraft.util.function.BooleanBiFunction;
/*      */ import net.minecraft.util.function.LazyIterationConsumer;
/*      */ import net.minecraft.util.math.BlockBox;
/*      */ import net.minecraft.util.math.BlockPos;
/*      */ import net.minecraft.util.math.Box;
/*      */ import net.minecraft.util.math.ChunkPos;
/*      */ import net.minecraft.util.math.ChunkSectionPos;
/*      */ import net.minecraft.util.math.Direction;
/*      */ import net.minecraft.util.math.MathHelper;
/*      */ import net.minecraft.util.math.Position;
/*      */ import net.minecraft.util.math.Vec3d;
/*      */ import net.minecraft.util.math.Vec3i;
/*      */ import net.minecraft.util.math.intprovider.IntProvider;
/*      */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*      */ import net.minecraft.util.math.random.Random;
/*      */ import net.minecraft.util.math.random.RandomSequencesState;
/*      */ import net.minecraft.util.profiler.Profiler;
/*      */ import net.minecraft.util.profiler.Profilers;
/*      */ import net.minecraft.util.shape.VoxelShape;
/*      */ import net.minecraft.util.shape.VoxelShapes;
/*      */ import net.minecraft.village.raid.Raid;
/*      */ import net.minecraft.village.raid.RaidManager;
/*      */ import net.minecraft.world.BlockView;
/*      */ import net.minecraft.world.EntityList;
/*      */ import net.minecraft.world.EntityLookupView;
/*      */ import net.minecraft.world.GameRules;
/*      */ import net.minecraft.world.HeightLimitView;
/*      */ import net.minecraft.world.Heightmap;
/*      */ import net.minecraft.world.IdCountsState;
/*      */ import net.minecraft.world.LocalDifficulty;
/*      */ import net.minecraft.world.MutableWorldProperties;
/*      */ import net.minecraft.world.PersistentState;
/*      */ import net.minecraft.world.PersistentStateManager;
/*      */ import net.minecraft.world.SpawnHelper;
/*      */ import net.minecraft.world.StructureLocator;
/*      */ import net.minecraft.world.StructureWorldAccess;
/*      */ import net.minecraft.world.World;
/*      */ import net.minecraft.world.WorldAccess;
/*      */ import net.minecraft.world.WorldView;
/*      */ import net.minecraft.world.biome.Biome;
/*      */ import net.minecraft.world.block.OrientationHelper;
/*      */ import net.minecraft.world.block.WireOrientation;
/*      */ import net.minecraft.world.chunk.BlockEntityTickInvoker;
/*      */ import net.minecraft.world.chunk.Chunk;
/*      */ import net.minecraft.world.chunk.ChunkManager;
/*      */ import net.minecraft.world.chunk.ChunkSection;
/*      */ import net.minecraft.world.chunk.WorldChunk;
/*      */ import net.minecraft.world.dimension.DimensionOptions;
/*      */ import net.minecraft.world.dimension.DimensionTypes;
/*      */ import net.minecraft.world.dimension.PortalForcer;
/*      */ import net.minecraft.world.entity.EntityHandler;
/*      */ import net.minecraft.world.entity.EntityLookup;
/*      */ import net.minecraft.world.event.GameEvent;
/*      */ import net.minecraft.world.event.listener.EntityGameEventHandler;
/*      */ import net.minecraft.world.event.listener.GameEventDispatchManager;
/*      */ import net.minecraft.world.explosion.Explosion;
/*      */ import net.minecraft.world.explosion.ExplosionBehavior;
/*      */ import net.minecraft.world.explosion.ExplosionImpl;
/*      */ import net.minecraft.world.gen.StructureAccessor;
/*      */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*      */ import net.minecraft.world.gen.structure.Structure;
/*      */ import net.minecraft.world.level.ServerWorldProperties;
/*      */ import net.minecraft.world.level.storage.LevelStorage;
/*      */ import net.minecraft.world.poi.PointOfInterestStorage;
/*      */ import net.minecraft.world.poi.PointOfInterestType;
/*      */ import net.minecraft.world.poi.PointOfInterestTypes;
/*      */ import net.minecraft.world.spawner.SpecialSpawner;
/*      */ import net.minecraft.world.storage.ChunkDataAccess;
/*      */ import net.minecraft.world.storage.ChunkPosKeyedStorage;
/*      */ import net.minecraft.world.storage.EntityChunkDataAccess;
/*      */ import net.minecraft.world.storage.StorageKey;
/*      */ import net.minecraft.world.tick.QueryableTickScheduler;
/*      */ import net.minecraft.world.tick.TickManager;
/*      */ import net.minecraft.world.tick.WorldTickScheduler;
/*      */ import net.minecraft.world.waypoint.ServerWaypoint;
/*      */ import org.jetbrains.annotations.NotNull;
/*      */ import org.jetbrains.annotations.Nullable;
/*      */ import org.slf4j.Logger;
/*      */ 
/*      */ 
/*      */ public class ServerWorld
/*      */   extends World
/*      */   implements EntityLookupView, StructureWorldAccess
/*      */ {
/*      */   public static final BlockPos END_SPAWN_POS = new BlockPos(100, 50, 0);
/*      */   public static final IntProvider CLEAR_WEATHER_DURATION_PROVIDER = (IntProvider)UniformIntProvider.create(12000, 180000);
/*      */   public static final IntProvider RAIN_WEATHER_DURATION_PROVIDER = (IntProvider)UniformIntProvider.create(12000, 24000);
/*      */   private static final IntProvider CLEAR_THUNDER_WEATHER_DURATION_PROVIDER = (IntProvider)UniformIntProvider.create(12000, 180000);
/*      */   public static final IntProvider THUNDER_WEATHER_DURATION_PROVIDER = (IntProvider)UniformIntProvider.create(3600, 15600);
/*      */   private static final Logger LOGGER = LogUtils.getLogger();
/*      */   private static final int SERVER_IDLE_COOLDOWN = 300;
/*      */   private static final int MAX_TICKS = 65536;
/*      */   final List<ServerPlayerEntity> players;
/*      */   private final ServerChunkManager chunkManager;
/*      */   private final MinecraftServer server;
/*      */   private final ServerWorldProperties worldProperties;
/*      */   private int spawnChunkRadius;
/*      */   final EntityList entityList;
/*      */   private final ServerWaypointHandler waypointHandler;
/*      */   private final ServerEntityManager<Entity> entityManager;
/*      */   private final GameEventDispatchManager gameEventDispatchManager;
/*      */   public boolean savingDisabled;
/*      */   private final SleepManager sleepManager;
/*      */   private int idleTimeout;
/*      */   private final PortalForcer portalForcer;
/*      */   private final WorldTickScheduler<Block> blockTickScheduler;
/*      */   private final WorldTickScheduler<Fluid> fluidTickScheduler;
/*      */   private final PathNodeTypeCache pathNodeTypeCache;
/*      */   final Set<MobEntity> loadedMobs;
/*      */   volatile boolean duringListenerUpdate;
/*      */   protected final RaidManager raidManager;
/*      */   private final ObjectLinkedOpenHashSet<BlockEvent> syncedBlockEventQueue;
/*      */   private final List<BlockEvent> blockEventQueue;
/*      */   private boolean inBlockTick;
/*      */   private final List<SpecialSpawner> spawners;
/*      */   @Nullable
/*      */   private EnderDragonFight enderDragonFight;
/*      */   final Int2ObjectMap<EnderDragonPart> enderDragonParts;
/*      */   private final StructureAccessor structureAccessor;
/*      */   private final StructureLocator structureLocator;
/*      */   private final boolean shouldTickTime;
/*      */   private final RandomSequencesState randomSequences;
/*      */   
/*      */   public ServerWorld(MinecraftServer server, Executor workerExecutor, LevelStorage.Session session, ServerWorldProperties properties, RegistryKey<World> worldKey, DimensionOptions dimensionOptions, WorldGenerationProgressListener worldGenerationProgressListener, boolean debugWorld, long seed, List<SpecialSpawner> spawners, boolean shouldTickTime, @Nullable RandomSequencesState randomSequencesState) {
/*  231 */     super((MutableWorldProperties)properties, worldKey, (DynamicRegistryManager)server.getRegistryManager(), dimensionOptions.dimensionTypeEntry(), false, debugWorld, seed, server.getMaxChainedNeighborUpdates()); this.players = Lists.newArrayList(); this.entityList = new EntityList(); this.blockTickScheduler = new WorldTickScheduler(this::isTickingFutureReady); this.fluidTickScheduler = new WorldTickScheduler(this::isTickingFutureReady); this.pathNodeTypeCache = new PathNodeTypeCache(); this.loadedMobs = (Set<MobEntity>)new ObjectOpenHashSet(); this.syncedBlockEventQueue = new ObjectLinkedOpenHashSet(); this.blockEventQueue = new ArrayList<>(64); this.enderDragonParts = (Int2ObjectMap<EnderDragonPart>)new Int2ObjectOpenHashMap();
/*      */     
/*  233 */     this.shouldTickTime = shouldTickTime;
/*  234 */     this.server = server;
/*  235 */     this.spawners = spawners;
/*  236 */     this.worldProperties = properties;
/*  237 */     ChunkGenerator chunkGenerator = dimensionOptions.chunkGenerator();
/*  238 */     boolean bl = server.syncChunkWrites();
/*  239 */     DataFixer dataFixer = server.getDataFixer();
/*      */ 
/*      */     
/*  242 */     EntityChunkDataAccess entityChunkDataAccess = new EntityChunkDataAccess(new ChunkPosKeyedStorage(new StorageKey(session.getDirectoryName(), worldKey, "entities"), session.getWorldDirectory(worldKey).resolve("entities"), dataFixer, bl, DataFixTypes.ENTITY_CHUNK), this, (Executor)server);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  251 */     this.entityManager = new ServerEntityManager<>(Entity.class, new ServerEntityHandler(this), (ChunkDataAccess<Entity>)entityChunkDataAccess);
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
/*  264 */     Objects.requireNonNull(this.entityManager); this.chunkManager = new ServerChunkManager(this, session, dataFixer, server.getStructureTemplateManager(), workerExecutor, chunkGenerator, server.getPlayerManager().getViewDistance(), server.getPlayerManager().getSimulationDistance(), bl, worldGenerationProgressListener, this.entityManager::updateTrackingStatus, () -> minecraftServer.getOverworld().getPersistentStateManager());
/*      */     
/*  266 */     this.chunkManager.getStructurePlacementCalculator().tryCalculate();
/*  267 */     this.portalForcer = new PortalForcer(this);
/*  268 */     calculateAmbientDarkness();
/*  269 */     initWeatherGradients();
/*  270 */     getWorldBorder().setMaxRadius(server.getMaxWorldBorderRadius());
/*  271 */     this.raidManager = (RaidManager)getPersistentStateManager().getOrCreate(RaidManager.getPersistentStateType(getDimensionEntry()));
/*  272 */     if (!server.isSingleplayer()) {
/*  273 */       properties.setGameMode(server.getDefaultGameMode());
/*      */     }
/*      */     
/*  276 */     long l = server.getSaveProperties().getGeneratorOptions().getSeed();
/*  277 */     this.structureLocator = new StructureLocator(this.chunkManager.getChunkIoWorker(), getRegistryManager(), server.getStructureTemplateManager(), worldKey, chunkGenerator, this.chunkManager.getNoiseConfig(), (HeightLimitView)this, chunkGenerator.getBiomeSource(), l, dataFixer);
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
/*  289 */     this.structureAccessor = new StructureAccessor((WorldAccess)this, server.getSaveProperties().getGeneratorOptions(), this.structureLocator);
/*  290 */     if (getRegistryKey() == World.END && getDimensionEntry().matchesKey(DimensionTypes.THE_END)) {
/*  291 */       this.enderDragonFight = new EnderDragonFight(this, l, server.getSaveProperties().getDragonFight());
/*      */     } else {
/*  293 */       this.enderDragonFight = null;
/*      */     } 
/*      */     
/*  296 */     this.sleepManager = new SleepManager();
/*  297 */     this.gameEventDispatchManager = new GameEventDispatchManager(this);
/*      */     
/*  299 */     this.randomSequences = Objects.<RandomSequencesState>requireNonNullElseGet(randomSequencesState, () -> (RandomSequencesState)getPersistentStateManager().getOrCreate(RandomSequencesState.STATE_TYPE));
/*      */     
/*  301 */     this.waypointHandler = new ServerWaypointHandler();
/*      */   }
/*      */   
/*      */   @Deprecated
/*      */   @VisibleForTesting
/*      */   public void setEnderDragonFight(@Nullable EnderDragonFight enderDragonFight) {
/*  307 */     this.enderDragonFight = enderDragonFight;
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
/*      */   public void setWeather(int clearDuration, int rainDuration, boolean raining, boolean thundering) {
/*  325 */     this.worldProperties.setClearWeatherTime(clearDuration);
/*  326 */     this.worldProperties.setRainTime(rainDuration);
/*  327 */     this.worldProperties.setThunderTime(rainDuration);
/*  328 */     this.worldProperties.setRaining(raining);
/*  329 */     this.worldProperties.setThundering(thundering);
/*      */   }
/*      */ 
/*      */   
/*      */   public RegistryEntry<Biome> getGeneratorStoredBiome(int biomeX, int biomeY, int biomeZ) {
/*  334 */     return getChunkManager().getChunkGenerator().getBiomeSource().getBiome(biomeX, biomeY, biomeZ, getChunkManager().getNoiseConfig().getMultiNoiseSampler());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public StructureAccessor getStructureAccessor() {
/*  341 */     return this.structureAccessor;
/*      */   }
/*      */   
/*      */   public void tick(BooleanSupplier shouldKeepTicking) {
/*  345 */     Profiler profiler = Profilers.get();
/*  346 */     this.inBlockTick = true;
/*  347 */     TickManager tickManager = getTickManager();
/*  348 */     boolean bl = tickManager.shouldTick();
/*  349 */     if (bl) {
/*  350 */       profiler.push("world border");
/*  351 */       getWorldBorder().tick();
/*  352 */       profiler.swap("weather");
/*  353 */       tickWeather();
/*  354 */       profiler.pop();
/*      */     } 
/*      */     
/*  357 */     int i = getGameRules().getInt(GameRules.PLAYERS_SLEEPING_PERCENTAGE);
/*  358 */     if (this.sleepManager.canSkipNight(i) && this.sleepManager.canResetTime(i, this.players)) {
/*  359 */       if (getGameRules().getBoolean(GameRules.DO_DAYLIGHT_CYCLE)) {
/*  360 */         long l = this.properties.getTimeOfDay() + 24000L;
/*  361 */         setTimeOfDay(l - l % 24000L);
/*      */       } 
/*      */       
/*  364 */       wakeSleepingPlayers();
/*  365 */       if (getGameRules().getBoolean(GameRules.DO_WEATHER_CYCLE) && isRaining()) {
/*  366 */         resetWeather();
/*      */       }
/*      */     } 
/*      */     
/*  370 */     calculateAmbientDarkness();
/*  371 */     if (bl) {
/*  372 */       tickTime();
/*      */     }
/*      */     
/*  375 */     profiler.push("tickPending");
/*  376 */     if (!isDebugWorld() && bl) {
/*  377 */       long l = getTime();
/*  378 */       profiler.push("blockTicks");
/*  379 */       this.blockTickScheduler.tick(l, 65536, this::tickBlock);
/*  380 */       profiler.swap("fluidTicks");
/*  381 */       this.fluidTickScheduler.tick(l, 65536, this::tickFluid);
/*  382 */       profiler.pop();
/*      */     } 
/*      */     
/*  385 */     profiler.swap("raid");
/*  386 */     if (bl) {
/*  387 */       this.raidManager.tick(this);
/*      */     }
/*      */     
/*  390 */     profiler.swap("chunkSource");
/*  391 */     getChunkManager().tick(shouldKeepTicking, true);
/*  392 */     profiler.swap("blockEvents");
/*  393 */     if (bl) {
/*  394 */       processSyncedBlockEvents();
/*      */     }
/*      */     
/*  397 */     this.inBlockTick = false;
/*  398 */     profiler.pop();
/*  399 */     boolean bl2 = (!this.players.isEmpty() || !getForcedChunks().isEmpty());
/*  400 */     if (bl2) {
/*  401 */       resetIdleTimeout();
/*      */     }
/*      */     
/*  404 */     if (bl2 || this.idleTimeout++ < 300) {
/*  405 */       profiler.push("entities");
/*  406 */       if (this.enderDragonFight != null && bl) {
/*  407 */         profiler.push("dragonFight");
/*  408 */         this.enderDragonFight.tick();
/*  409 */         profiler.pop();
/*      */       } 
/*      */       
/*  412 */       this.entityList.forEach(entity -> {
/*      */             if (entity.isRemoved()) {
/*      */               return;
/*      */             }
/*      */             if (tickManager.shouldSkipTick(entity)) {
/*      */               return;
/*      */             }
/*      */             profiler.push("checkDespawn");
/*      */             entity.checkDespawn();
/*      */             profiler.pop();
/*      */             if (!(entity instanceof ServerPlayerEntity) && !this.chunkManager.chunkLoadingManager.getLevelManager().shouldTickEntities(entity.getChunkPos().toLong()))
/*      */               return; 
/*      */             Entity entity2 = entity.getVehicle();
/*      */             if (entity2 != null)
/*      */               if (entity2.isRemoved() || !entity2.hasPassenger(entity)) {
/*      */                 entity.stopRiding();
/*      */               } else {
/*      */                 return;
/*      */               }  
/*      */             profiler.push("tick");
/*      */             tickEntity(this::tickEntity, entity);
/*      */             profiler.pop();
/*      */           });
/*  435 */       profiler.pop();
/*  436 */       tickBlockEntities();
/*      */     } 
/*      */     
/*  439 */     profiler.push("entityManagement");
/*  440 */     this.entityManager.tick();
/*  441 */     profiler.pop();
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean shouldTickBlocksInChunk(long chunkPos) {
/*  446 */     return this.chunkManager.chunkLoadingManager.getLevelManager().shouldTickBlocks(chunkPos);
/*      */   }
/*      */   
/*      */   protected void tickTime() {
/*  450 */     if (!this.shouldTickTime)
/*  451 */       return;  long l = this.properties.getTime() + 1L;
/*  452 */     this.worldProperties.setTime(l);
/*  453 */     Profilers.get().push("scheduledFunctions");
/*  454 */     this.worldProperties.getScheduledEvents().processEvents(this.server, l);
/*  455 */     Profilers.get().pop();
/*  456 */     if (this.worldProperties.getGameRules().getBoolean(GameRules.DO_DAYLIGHT_CYCLE)) {
/*  457 */       setTimeOfDay(this.properties.getTimeOfDay() + 1L);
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
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setTimeOfDay(long timeOfDay) {
/*  474 */     this.worldProperties.setTimeOfDay(timeOfDay);
/*      */   }
/*      */   
/*      */   public void tickSpawners(boolean spawnMonsters, boolean spawnAnimals) {
/*  478 */     for (SpecialSpawner specialSpawner : this.spawners) {
/*  479 */       specialSpawner.spawn(this, spawnMonsters, spawnAnimals);
/*      */     }
/*      */   }
/*      */   
/*      */   private void wakeSleepingPlayers() {
/*  484 */     this.sleepManager.clearSleeping();
/*  485 */     ((List)this.players.stream().filter(LivingEntity::isSleeping).collect(Collectors.toList())).forEach(player -> player.wakeUp(false, false));
/*      */   }
/*      */   
/*      */   public void tickChunk(WorldChunk chunk, int randomTickSpeed) {
/*  489 */     ChunkPos chunkPos = chunk.getPos();
/*  490 */     int i = chunkPos.getStartX();
/*  491 */     int j = chunkPos.getStartZ();
/*  492 */     Profiler profiler = Profilers.get();
/*  493 */     profiler.push("iceandsnow");
/*      */     
/*  495 */     for (int k = 0; k < randomTickSpeed; k++) {
/*  496 */       if (this.random.nextInt(48) == 0) {
/*  497 */         tickIceAndSnow(getRandomPosInChunk(i, 0, j, 15));
/*      */       }
/*      */     } 
/*      */     
/*  501 */     profiler.swap("tickBlocks");
/*  502 */     if (randomTickSpeed > 0) {
/*  503 */       ChunkSection[] chunkSections = chunk.getSectionArray();
/*      */       
/*  505 */       for (int l = 0; l < chunkSections.length; l++) {
/*  506 */         ChunkSection chunkSection = chunkSections[l];
/*  507 */         if (chunkSection.hasRandomTicks()) {
/*  508 */           int m = chunk.sectionIndexToCoord(l);
/*  509 */           int n = ChunkSectionPos.getBlockCoord(m);
/*      */           
/*  511 */           for (int o = 0; o < randomTickSpeed; o++) {
/*  512 */             BlockPos blockPos = getRandomPosInChunk(i, n, j, 15);
/*  513 */             profiler.push("randomTick");
/*  514 */             BlockState blockState = chunkSection.getBlockState(blockPos.getX() - i, blockPos.getY() - n, blockPos.getZ() - j);
/*  515 */             if (blockState.hasRandomTicks()) {
/*  516 */               blockState.randomTick(this, blockPos, this.random);
/*      */             }
/*      */             
/*  519 */             FluidState fluidState = blockState.getFluidState();
/*  520 */             if (fluidState.hasRandomTicks()) {
/*  521 */               fluidState.onRandomTick(this, blockPos, this.random);
/*      */             }
/*      */             
/*  524 */             profiler.pop();
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  530 */     profiler.pop();
/*      */   }
/*      */   
/*      */   public void tickThunder(WorldChunk chunk) {
/*  534 */     ChunkPos chunkPos = chunk.getPos();
/*  535 */     boolean bl = isRaining();
/*  536 */     int i = chunkPos.getStartX();
/*  537 */     int j = chunkPos.getStartZ();
/*  538 */     Profiler profiler = Profilers.get();
/*  539 */     profiler.push("thunder");
/*  540 */     if (bl && isThundering() && this.random.nextInt(100000) == 0) {
/*  541 */       BlockPos blockPos = getLightningPos(getRandomPosInChunk(i, 0, j, 15));
/*  542 */       if (hasRain(blockPos)) {
/*  543 */         LocalDifficulty localDifficulty = getLocalDifficulty(blockPos);
/*  544 */         boolean bl2 = (getGameRules().getBoolean(GameRules.DO_MOB_SPAWNING) && this.random.nextDouble() < localDifficulty.getLocalDifficulty() * 0.01D && !getBlockState(blockPos.down()).isOf(Blocks.LIGHTNING_ROD));
/*      */ 
/*      */         
/*  547 */         if (bl2) {
/*  548 */           SkeletonHorseEntity skeletonHorseEntity = (SkeletonHorseEntity)EntityType.SKELETON_HORSE.create(this, SpawnReason.EVENT);
/*  549 */           if (skeletonHorseEntity != null) {
/*  550 */             skeletonHorseEntity.setTrapped(true);
/*  551 */             skeletonHorseEntity.setBreedingAge(0);
/*  552 */             skeletonHorseEntity.setPosition(blockPos.getX(), blockPos.getY(), blockPos.getZ());
/*  553 */             spawnEntity((Entity)skeletonHorseEntity);
/*      */           } 
/*      */         } 
/*      */         
/*  557 */         LightningEntity lightningEntity = (LightningEntity)EntityType.LIGHTNING_BOLT.create(this, SpawnReason.EVENT);
/*  558 */         if (lightningEntity != null) {
/*  559 */           lightningEntity.refreshPositionAfterTeleport(Vec3d.ofBottomCenter((Vec3i)blockPos));
/*  560 */           lightningEntity.setCosmetic(bl2);
/*  561 */           spawnEntity((Entity)lightningEntity);
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/*  566 */     profiler.pop();
/*      */   }
/*      */   
/*      */   @VisibleForTesting
/*      */   public void tickIceAndSnow(BlockPos pos) {
/*  571 */     BlockPos blockPos = getTopPosition(Heightmap.Type.MOTION_BLOCKING, pos);
/*  572 */     BlockPos blockPos2 = blockPos.down();
/*  573 */     Biome biome = (Biome)getBiome(blockPos).value();
/*  574 */     if (biome.canSetIce((WorldView)this, blockPos2)) {
/*  575 */       setBlockState(blockPos2, Blocks.ICE.getDefaultState());
/*      */     }
/*      */     
/*  578 */     if (isRaining()) {
/*  579 */       int i = getGameRules().getInt(GameRules.SNOW_ACCUMULATION_HEIGHT);
/*  580 */       if (i > 0 && biome.canSetSnow((WorldView)this, blockPos)) {
/*  581 */         BlockState blockState = getBlockState(blockPos);
/*  582 */         if (blockState.isOf(Blocks.SNOW)) {
/*  583 */           int j = ((Integer)blockState.get((Property)SnowBlock.LAYERS)).intValue();
/*  584 */           if (j < Math.min(i, 8)) {
/*  585 */             BlockState blockState2 = (BlockState)blockState.with((Property)SnowBlock.LAYERS, Integer.valueOf(j + 1));
/*  586 */             Block.pushEntitiesUpBeforeBlockChange(blockState, blockState2, (WorldAccess)this, blockPos);
/*  587 */             setBlockState(blockPos, blockState2);
/*      */           } 
/*      */         } else {
/*  590 */           setBlockState(blockPos, Blocks.SNOW.getDefaultState());
/*      */         } 
/*      */       } 
/*      */       
/*  594 */       Biome.Precipitation precipitation = biome.getPrecipitation(blockPos2, getSeaLevel());
/*  595 */       if (precipitation != Biome.Precipitation.NONE) {
/*  596 */         BlockState blockState3 = getBlockState(blockPos2);
/*  597 */         blockState3.getBlock().precipitationTick(blockState3, this, blockPos2, precipitation);
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   private Optional<BlockPos> getLightningRodPos(BlockPos pos) {
/*  603 */     Optional<BlockPos> optional = getPointOfInterestStorage().getNearestPosition(poiType -> poiType.matchesKey(PointOfInterestTypes.LIGHTNING_ROD), innerPos -> (innerPos.getY() == getTopY(Heightmap.Type.WORLD_SURFACE, innerPos.getX(), innerPos.getZ()) - 1), pos, 128, PointOfInterestStorage.OccupationStatus.ANY);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  611 */     return optional.map(innerPos -> innerPos.up(1));
/*      */   }
/*      */   
/*      */   protected BlockPos getLightningPos(BlockPos pos) {
/*  615 */     BlockPos blockPos = getTopPosition(Heightmap.Type.MOTION_BLOCKING, pos);
/*  616 */     Optional<BlockPos> optional = getLightningRodPos(blockPos);
/*  617 */     if (optional.isPresent()) {
/*  618 */       return optional.get();
/*      */     }
/*  620 */     Box box = Box.enclosing(blockPos, blockPos.withY(getTopYInclusive() + 1)).expand(3.0D);
/*      */     
/*  622 */     List<LivingEntity> list = getEntitiesByClass(LivingEntity.class, box, entity -> (entity != null && entity.isAlive() && isSkyVisible(entity.getBlockPos())));
/*      */     
/*  624 */     if (!list.isEmpty()) {
/*  625 */       return ((LivingEntity)list.get(this.random.nextInt(list.size()))).getBlockPos();
/*      */     }
/*  627 */     if (blockPos.getY() == getBottomY() - 1) {
/*  628 */       blockPos = blockPos.up(2);
/*      */     }
/*      */     
/*  631 */     return blockPos;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isInBlockTick() {
/*  637 */     return this.inBlockTick;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isSleepingEnabled() {
/*  644 */     return (getGameRules().getInt(GameRules.PLAYERS_SLEEPING_PERCENTAGE) <= 100);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void sendSleepingStatus() {
/*      */     MutableText mutableText;
/*  651 */     if (!isSleepingEnabled())
/*  652 */       return;  if (getServer().isSingleplayer() && !getServer().isRemote())
/*  653 */       return;  int i = getGameRules().getInt(GameRules.PLAYERS_SLEEPING_PERCENTAGE);
/*      */     
/*  655 */     if (this.sleepManager.canSkipNight(i)) {
/*  656 */       mutableText = Text.translatable("sleep.skipping_night");
/*      */     } else {
/*  658 */       mutableText = Text.translatable("sleep.players_sleeping", new Object[] { Integer.valueOf(this.sleepManager.getSleeping()), Integer.valueOf(this.sleepManager.getNightSkippingRequirement(i)) });
/*      */     } 
/*      */     
/*  661 */     for (ServerPlayerEntity serverPlayerEntity : this.players) {
/*  662 */       serverPlayerEntity.sendMessage((Text)mutableText, true);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateSleepingPlayers() {
/*  669 */     if (!this.players.isEmpty() && this.sleepManager.update(this.players)) {
/*  670 */       sendSleepingStatus();
/*      */     }
/*      */   }
/*      */   
/*      */   public ServerScoreboard getScoreboard() {
/*  675 */     return this.server.getScoreboard();
/*      */   }
/*      */   
/*      */   public ServerWaypointHandler getWaypointHandler() {
/*  679 */     return this.waypointHandler;
/*      */   }
/*      */   
/*      */   private void tickWeather() {
/*  683 */     boolean bl = isRaining();
/*  684 */     if (getDimension().hasSkyLight()) {
/*  685 */       if (getGameRules().getBoolean(GameRules.DO_WEATHER_CYCLE)) {
/*  686 */         int i = this.worldProperties.getClearWeatherTime();
/*  687 */         int j = this.worldProperties.getThunderTime();
/*  688 */         int k = this.worldProperties.getRainTime();
/*  689 */         boolean bl2 = this.properties.isThundering();
/*  690 */         boolean bl3 = this.properties.isRaining();
/*  691 */         if (i > 0) {
/*  692 */           i--;
/*  693 */           j = bl2 ? 0 : 1;
/*  694 */           k = bl3 ? 0 : 1;
/*  695 */           bl2 = false;
/*  696 */           bl3 = false;
/*      */         } else {
/*  698 */           if (j > 0) {
/*  699 */             if (--j == 0) {
/*  700 */               bl2 = !bl2;
/*      */             }
/*  702 */           } else if (bl2) {
/*  703 */             j = THUNDER_WEATHER_DURATION_PROVIDER.get(this.random);
/*      */           } else {
/*  705 */             j = CLEAR_THUNDER_WEATHER_DURATION_PROVIDER.get(this.random);
/*      */           } 
/*      */           
/*  708 */           if (k > 0) {
/*  709 */             if (--k == 0) {
/*  710 */               bl3 = !bl3;
/*      */             }
/*  712 */           } else if (bl3) {
/*  713 */             k = RAIN_WEATHER_DURATION_PROVIDER.get(this.random);
/*      */           } else {
/*  715 */             k = CLEAR_WEATHER_DURATION_PROVIDER.get(this.random);
/*      */           } 
/*      */         } 
/*      */         
/*  719 */         this.worldProperties.setThunderTime(j);
/*  720 */         this.worldProperties.setRainTime(k);
/*  721 */         this.worldProperties.setClearWeatherTime(i);
/*  722 */         this.worldProperties.setThundering(bl2);
/*  723 */         this.worldProperties.setRaining(bl3);
/*      */       } 
/*      */       
/*  726 */       this.lastThunderGradient = this.thunderGradient;
/*  727 */       if (this.properties.isThundering()) {
/*  728 */         this.thunderGradient += 0.01F;
/*      */       } else {
/*  730 */         this.thunderGradient -= 0.01F;
/*      */       } 
/*      */       
/*  733 */       this.thunderGradient = MathHelper.clamp(this.thunderGradient, 0.0F, 1.0F);
/*  734 */       this.lastRainGradient = this.rainGradient;
/*  735 */       if (this.properties.isRaining()) {
/*  736 */         this.rainGradient += 0.01F;
/*      */       } else {
/*  738 */         this.rainGradient -= 0.01F;
/*      */       } 
/*      */       
/*  741 */       this.rainGradient = MathHelper.clamp(this.rainGradient, 0.0F, 1.0F);
/*      */     } 
/*      */     
/*  744 */     if (this.lastRainGradient != this.rainGradient) {
/*  745 */       this.server.getPlayerManager().sendToDimension((Packet)new GameStateChangeS2CPacket(GameStateChangeS2CPacket.RAIN_GRADIENT_CHANGED, this.rainGradient), getRegistryKey());
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*  750 */     if (this.lastThunderGradient != this.thunderGradient) {
/*  751 */       this.server.getPlayerManager().sendToDimension((Packet)new GameStateChangeS2CPacket(GameStateChangeS2CPacket.THUNDER_GRADIENT_CHANGED, this.thunderGradient), getRegistryKey());
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*  756 */     if (bl != isRaining()) {
/*  757 */       if (bl) {
/*  758 */         this.server.getPlayerManager().sendToAll((Packet)new GameStateChangeS2CPacket(GameStateChangeS2CPacket.RAIN_STOPPED, 0.0F));
/*      */       } else {
/*  760 */         this.server.getPlayerManager().sendToAll((Packet)new GameStateChangeS2CPacket(GameStateChangeS2CPacket.RAIN_STARTED, 0.0F));
/*      */       } 
/*      */       
/*  763 */       this.server.getPlayerManager().sendToAll((Packet)new GameStateChangeS2CPacket(GameStateChangeS2CPacket.RAIN_GRADIENT_CHANGED, this.rainGradient));
/*  764 */       this.server.getPlayerManager().sendToAll((Packet)new GameStateChangeS2CPacket(GameStateChangeS2CPacket.THUNDER_GRADIENT_CHANGED, this.thunderGradient));
/*      */     } 
/*      */   }
/*      */   
/*      */   @VisibleForTesting
/*      */   public void resetWeather() {
/*  770 */     this.worldProperties.setRainTime(0);
/*  771 */     this.worldProperties.setRaining(false);
/*  772 */     this.worldProperties.setThunderTime(0);
/*  773 */     this.worldProperties.setThundering(false);
/*      */   }
/*      */   
/*      */   public void resetIdleTimeout() {
/*  777 */     this.idleTimeout = 0;
/*      */   }
/*      */   
/*      */   private void tickFluid(BlockPos pos, Fluid fluid) {
/*  781 */     BlockState blockState = getBlockState(pos);
/*  782 */     FluidState fluidState = blockState.getFluidState();
/*  783 */     if (fluidState.isOf(fluid)) {
/*  784 */       fluidState.onScheduledTick(this, pos, blockState);
/*      */     }
/*      */   }
/*      */   
/*      */   private void tickBlock(BlockPos pos, Block block) {
/*  789 */     BlockState blockState = getBlockState(pos);
/*  790 */     if (blockState.isOf(block)) {
/*  791 */       blockState.scheduledTick(this, pos, this.random);
/*      */     }
/*      */   }
/*      */   
/*      */   public void tickEntity(Entity entity) {
/*  796 */     entity.resetPosition();
/*  797 */     Profiler profiler = Profilers.get();
/*  798 */     entity.age++;
/*  799 */     profiler.push(() -> Registries.ENTITY_TYPE.getId(entity.getType()).toString());
/*  800 */     profiler.visit("tickNonPassenger");
/*  801 */     entity.tick();
/*  802 */     profiler.pop();
/*      */     
/*  804 */     for (Entity entity2 : entity.getPassengerList()) {
/*  805 */       tickPassenger(entity, entity2);
/*      */     }
/*      */   }
/*      */   
/*      */   private void tickPassenger(Entity vehicle, Entity passenger) {
/*  810 */     if (passenger.isRemoved() || passenger.getVehicle() != vehicle) {
/*  811 */       passenger.stopRiding(); return;
/*  812 */     }  if (!(passenger instanceof PlayerEntity) && !this.entityList.has(passenger))
/*  813 */       return;  passenger.resetPosition();
/*  814 */     passenger.age++;
/*  815 */     Profiler profiler = Profilers.get();
/*  816 */     profiler.push(() -> Registries.ENTITY_TYPE.getId(entity.getType()).toString());
/*  817 */     profiler.visit("tickPassenger");
/*  818 */     passenger.tickRiding();
/*  819 */     profiler.pop();
/*      */     
/*  821 */     for (Entity entity : passenger.getPassengerList()) {
/*  822 */       tickPassenger(passenger, entity);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void onStateReplacedWithCommands(BlockPos pos, BlockState oldState) {
/*  828 */     BlockState blockState = getBlockState(pos);
/*  829 */     Block block = blockState.getBlock();
/*  830 */     boolean bl = !oldState.isOf(block);
/*  831 */     if (bl) {
/*  832 */       oldState.onStateReplaced(this, pos, false);
/*      */     }
/*      */     
/*  835 */     updateNeighbors(pos, blockState.getBlock());
/*  836 */     if (blockState.hasComparatorOutput()) {
/*  837 */       updateComparators(pos, block);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean canEntityModifyAt(Entity entity, BlockPos pos) {
/*  843 */     if (entity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)entity; if (!this.server.isSpawnProtected(this, pos, playerEntity) && getWorldBorder().contains(pos)); return false; }
/*      */   
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void save(@Nullable ProgressListener progressListener, boolean flush, boolean savingDisabled) {
/*  854 */     ServerChunkManager serverChunkManager = getChunkManager();
/*  855 */     if (savingDisabled)
/*  856 */       return;  if (progressListener != null) {
/*  857 */       progressListener.setTitle((Text)Text.translatable("menu.savingLevel"));
/*      */     }
/*      */     
/*  860 */     savePersistentState(flush);
/*  861 */     if (progressListener != null) {
/*  862 */       progressListener.setTask((Text)Text.translatable("menu.savingChunks"));
/*      */     }
/*      */     
/*  865 */     serverChunkManager.save(flush);
/*  866 */     if (flush) {
/*  867 */       this.entityManager.flush();
/*      */     } else {
/*  869 */       this.entityManager.save();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void savePersistentState(boolean flush) {
/*  875 */     if (this.enderDragonFight != null) {
/*  876 */       this.server.getSaveProperties().setDragonFight(this.enderDragonFight.toData());
/*      */     }
/*      */     
/*  879 */     PersistentStateManager persistentStateManager = getChunkManager().getPersistentStateManager();
/*  880 */     if (flush) {
/*  881 */       persistentStateManager.save();
/*      */     } else {
/*  883 */       persistentStateManager.startSaving();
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
/*      */ 
/*      */ 
/*      */   
/*      */   public <T extends Entity> List<? extends T> getEntitiesByType(TypeFilter<Entity, T> filter, Predicate<? super T> predicate) {
/*  899 */     List<T> list = Lists.newArrayList();
/*  900 */     collectEntitiesByType(filter, predicate, list);
/*  901 */     return list;
/*      */   }
/*      */   
/*      */   public <T extends Entity> void collectEntitiesByType(TypeFilter<Entity, T> filter, Predicate<? super T> predicate, List<? super T> result) {
/*  905 */     collectEntitiesByType(filter, predicate, result, 2147483647);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public <T extends Entity> void collectEntitiesByType(TypeFilter<Entity, T> filter, Predicate<? super T> predicate, List<? super T> result, int limit) {
/*  915 */     getEntityLookup().forEach(filter, entity -> {
/*      */           if (predicate.test(entity)) {
/*      */             list.add(entity);
/*      */             if (list.size() >= i) {
/*      */               return LazyIterationConsumer.NextIteration.ABORT;
/*      */             }
/*      */           } 
/*      */           return LazyIterationConsumer.NextIteration.CONTINUE;
/*      */         });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<? extends EnderDragonEntity> getAliveEnderDragons() {
/*  931 */     return getEntitiesByType((TypeFilter<Entity, EnderDragonEntity>)EntityType.ENDER_DRAGON, LivingEntity::isAlive);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<ServerPlayerEntity> getPlayers(Predicate<? super ServerPlayerEntity> predicate) {
/*  938 */     return getPlayers(predicate, 2147483647);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<ServerPlayerEntity> getPlayers(Predicate<? super ServerPlayerEntity> predicate, int limit) {
/*  945 */     List<ServerPlayerEntity> list = Lists.newArrayList();
/*      */     
/*  947 */     for (ServerPlayerEntity serverPlayerEntity : this.players) {
/*  948 */       if (predicate.test(serverPlayerEntity)) {
/*  949 */         list.add(serverPlayerEntity);
/*  950 */         if (list.size() >= limit) {
/*  951 */           return list;
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/*  956 */     return list;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public ServerPlayerEntity getRandomAlivePlayer() {
/*  964 */     List<ServerPlayerEntity> list = getPlayers(LivingEntity::isAlive);
/*  965 */     return list.isEmpty() ? null : list.get(this.random.nextInt(list.size()));
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean spawnEntity(Entity entity) {
/*  970 */     return addEntity(entity);
/*      */   }
/*      */   
/*      */   public boolean tryLoadEntity(Entity entity) {
/*  974 */     return addEntity(entity);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void onDimensionChanged(Entity entity) {
/*  983 */     if (entity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity;
/*  984 */       addPlayer(serverPlayerEntity); }
/*      */     else
/*  986 */     { addEntity(entity); }
/*      */   
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void onPlayerConnected(ServerPlayerEntity player) {
/*  994 */     addPlayer(player);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void onPlayerRespawned(ServerPlayerEntity player) {
/* 1001 */     addPlayer(player);
/*      */   }
/*      */   
/*      */   private void addPlayer(ServerPlayerEntity player) {
/* 1005 */     Entity entity = getEntity(player.getUuid());
/* 1006 */     if (entity != null) {
/* 1007 */       LOGGER.warn("Force-added player with duplicate UUID {}", player.getUuid());
/* 1008 */       entity.detach();
/* 1009 */       removePlayer((ServerPlayerEntity)entity, Entity.RemovalReason.DISCARDED);
/*      */     } 
/*      */     
/* 1012 */     this.entityManager.addEntity(player);
/*      */   }
/*      */   
/*      */   private boolean addEntity(Entity entity) {
/* 1016 */     if (entity.isRemoved()) {
/* 1017 */       LOGGER.warn("Tried to add entity {} but it was marked as removed already", EntityType.getId(entity.getType()));
/* 1018 */       return false;
/*      */     } 
/* 1020 */     return this.entityManager.addEntity(entity);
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
/*      */   public boolean spawnNewEntityAndPassengers(Entity entity) {
/* 1033 */     Objects.requireNonNull(this.entityManager); if (entity.streamSelfAndPassengers().map(Entity::getUuid).anyMatch(this.entityManager::has)) {
/* 1034 */       return false;
/*      */     }
/* 1036 */     spawnEntityAndPassengers(entity);
/* 1037 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public void unloadEntities(WorldChunk chunk) {
/* 1042 */     chunk.clear();
/* 1043 */     chunk.removeChunkTickSchedulers(this);
/*      */   }
/*      */   
/*      */   public void removePlayer(ServerPlayerEntity player, Entity.RemovalReason reason) {
/* 1047 */     player.remove(reason);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setBlockBreakingInfo(int entityId, BlockPos pos, int progress) {
/* 1052 */     for (ServerPlayerEntity serverPlayerEntity : this.server.getPlayerManager().getPlayerList()) {
/* 1053 */       if (serverPlayerEntity == null || serverPlayerEntity.getWorld() != this || serverPlayerEntity.getId() == entityId)
/* 1054 */         continue;  double d = pos.getX() - serverPlayerEntity.getX();
/* 1055 */       double e = pos.getY() - serverPlayerEntity.getY();
/* 1056 */       double f = pos.getZ() - serverPlayerEntity.getZ();
/* 1057 */       if (d * d + e * e + f * f < 1024.0D) {
/* 1058 */         serverPlayerEntity.networkHandler.sendPacket((Packet)new BlockBreakingProgressS2CPacket(entityId, pos, progress));
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void playSound(@Nullable Entity source, double x, double y, double z, RegistryEntry<SoundEvent> sound, SoundCategory category, float volume, float pitch, long seed) {
/* 1068 */     PlayerEntity playerEntity = (PlayerEntity)source; this.server.getPlayerManager().sendToAround((source instanceof PlayerEntity) ? playerEntity : null, x, y, z, ((SoundEvent)sound.value()).getDistanceToTravel(volume), getRegistryKey(), (Packet)new PlaySoundS2CPacket(sound, category, x, y, z, volume, pitch, seed));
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
/*      */   public void playSoundFromEntity(@Nullable Entity source, Entity entity, RegistryEntry<SoundEvent> sound, SoundCategory category, float volume, float pitch, long seed) {
/* 1085 */     PlayerEntity playerEntity = (PlayerEntity)source; this.server.getPlayerManager().sendToAround((source instanceof PlayerEntity) ? playerEntity : null, entity.getX(), entity.getY(), entity.getZ(), ((SoundEvent)sound.value()).getDistanceToTravel(volume), getRegistryKey(), (Packet)new PlaySoundFromEntityS2CPacket(sound, category, entity, volume, pitch, seed));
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
/*      */   public void syncGlobalEvent(int eventId, BlockPos pos, int data) {
/* 1100 */     if (getGameRules().getBoolean(GameRules.GLOBAL_SOUND_EVENTS)) {
/* 1101 */       this.server.getPlayerManager().getPlayerList().forEach(player -> {
/*      */             Vec3d vec3d2;
/*      */             
/*      */             if (player.getWorld() == this) {
/*      */               Vec3d vec3d = Vec3d.ofCenter((Vec3i)blockPos);
/*      */               if (player.squaredDistanceTo(vec3d) < MathHelper.square(32)) {
/*      */                 vec3d2 = vec3d;
/*      */               } else {
/*      */                 Vec3d vec3d3 = vec3d.subtract(player.getPos()).normalize();
/*      */                 vec3d2 = player.getPos().add(vec3d3.multiply(32.0D));
/*      */               } 
/*      */             } else {
/*      */               vec3d2 = player.getPos();
/*      */             } 
/*      */             player.networkHandler.sendPacket((Packet)new WorldEventS2CPacket(i, BlockPos.ofFloored((Position)vec3d2), j, true));
/*      */           });
/*      */     } else {
/* 1118 */       syncWorldEvent((Entity)null, eventId, pos, data);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void syncWorldEvent(@Nullable Entity source, int eventId, BlockPos pos, int data) {
/* 1124 */     PlayerEntity playerEntity = (PlayerEntity)source; this.server.getPlayerManager().sendToAround((source instanceof PlayerEntity) ? playerEntity : null, pos.getX(), pos.getY(), pos.getZ(), 64.0D, getRegistryKey(), (Packet)new WorldEventS2CPacket(eventId, pos, data, false));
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
/*      */   public int getLogicalHeight() {
/* 1138 */     return getDimension().logicalHeight();
/*      */   }
/*      */ 
/*      */   
/*      */   public void emitGameEvent(RegistryEntry<GameEvent> event, Vec3d emitterPos, GameEvent.Emitter emitter) {
/* 1143 */     this.gameEventDispatchManager.dispatch(event, emitterPos, emitter);
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateListeners(BlockPos pos, BlockState oldState, BlockState newState, int flags) {
/* 1148 */     if (this.duringListenerUpdate) {
/* 1149 */       String string = "recursive call to sendBlockUpdated";
/* 1150 */       Util.logErrorOrPause("recursive call to sendBlockUpdated", new IllegalStateException("recursive call to sendBlockUpdated"));
/*      */     } 
/*      */     
/* 1153 */     getChunkManager().markForUpdate(pos);
/* 1154 */     this.pathNodeTypeCache.invalidate(pos);
/* 1155 */     VoxelShape voxelShape = oldState.getCollisionShape((BlockView)this, pos);
/* 1156 */     VoxelShape voxelShape2 = newState.getCollisionShape((BlockView)this, pos);
/* 1157 */     if (!VoxelShapes.matchesAnywhere(voxelShape, voxelShape2, BooleanBiFunction.NOT_SAME))
/* 1158 */       return;  ObjectArrayList<EntityNavigation> objectArrayList = new ObjectArrayList();
/*      */     
/* 1160 */     for (MobEntity mobEntity : this.loadedMobs) {
/* 1161 */       EntityNavigation entityNavigation = mobEntity.getNavigation();
/* 1162 */       if (entityNavigation.shouldRecalculatePath(pos)) {
/* 1163 */         objectArrayList.add(entityNavigation);
/*      */       }
/*      */     } 
/*      */     
/*      */     try {
/* 1168 */       this.duringListenerUpdate = true;
/*      */       
/* 1170 */       for (EntityNavigation entityNavigation2 : objectArrayList) {
/* 1171 */         entityNavigation2.recalculatePath();
/*      */       }
/*      */     } finally {
/* 1174 */       this.duringListenerUpdate = false;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateNeighbors(BlockPos pos, Block block) {
/* 1181 */     updateNeighborsAlways(pos, block, OrientationHelper.getEmissionOrientation(this, null, null));
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateNeighborsAlways(BlockPos pos, Block sourceBlock, @Nullable WireOrientation orientation) {
/* 1186 */     this.neighborUpdater.updateNeighbors(pos, sourceBlock, null, orientation);
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateNeighborsExcept(BlockPos pos, Block sourceBlock, Direction direction, @Nullable WireOrientation orientation) {
/* 1191 */     this.neighborUpdater.updateNeighbors(pos, sourceBlock, direction, orientation);
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateNeighbor(BlockPos pos, Block sourceBlock, @Nullable WireOrientation orientation) {
/* 1196 */     this.neighborUpdater.updateNeighbor(pos, sourceBlock, orientation);
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateNeighbor(BlockState state, BlockPos pos, Block sourceBlock, @Nullable WireOrientation orientation, boolean notify) {
/* 1201 */     this.neighborUpdater.updateNeighbor(state, pos, sourceBlock, orientation, notify);
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendEntityStatus(Entity entity, byte status) {
/* 1206 */     getChunkManager().sendToNearbyPlayers(entity, (Packet<?>)new EntityStatusS2CPacket(entity, status));
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendEntityDamage(Entity entity, DamageSource damageSource) {
/* 1211 */     getChunkManager().sendToNearbyPlayers(entity, (Packet<?>)new EntityDamageS2CPacket(entity, damageSource));
/*      */   }
/*      */   
/*      */   public ServerChunkManager getChunkManager() {
/* 1215 */     return this.chunkManager;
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
/*      */   public void createExplosion(@Nullable Entity entity, @Nullable DamageSource damageSource, @Nullable ExplosionBehavior behavior, double x, double y, double z, float power, boolean createFire, World.ExplosionSourceType explosionSourceType, ParticleEffect smallParticle, ParticleEffect largeParticle, RegistryEntry<SoundEvent> soundEvent) {
/* 1233 */     switch (null.field_52357[explosionSourceType.ordinal()]) { default: throw new MatchException(null, null);
/*      */       case 1: 
/*      */       case 2: 
/* 1236 */       case 3: if (getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING));
/*      */       case 4:
/*      */       
/*      */       case 5:
/* 1240 */         break; }  Explosion.DestructionType destructionType = Explosion.DestructionType.TRIGGER_BLOCK;
/*      */     
/* 1242 */     Vec3d vec3d = new Vec3d(x, y, z);
/* 1243 */     ExplosionImpl explosionImpl = new ExplosionImpl(this, entity, damageSource, behavior, vec3d, power, createFire, destructionType);
/* 1244 */     explosionImpl.explode();
/* 1245 */     ParticleEffect particleEffect = explosionImpl.isSmall() ? smallParticle : largeParticle;
/*      */     
/* 1247 */     for (ServerPlayerEntity serverPlayerEntity : this.players) {
/* 1248 */       if (serverPlayerEntity.squaredDistanceTo(vec3d) < 4096.0D) {
/* 1249 */         Optional<Vec3d> optional = Optional.ofNullable((Vec3d)explosionImpl.getKnockbackByPlayer().get(serverPlayerEntity));
/* 1250 */         serverPlayerEntity.networkHandler.sendPacket((Packet)new ExplosionS2CPacket(vec3d, optional, particleEffect, soundEvent));
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   private Explosion.DestructionType getDestructionType(GameRules.Key<GameRules.BooleanRule> decayRule) {
/* 1256 */     return getGameRules().getBoolean(decayRule) ? Explosion.DestructionType.DESTROY_WITH_DECAY : Explosion.DestructionType.DESTROY;
/*      */   }
/*      */ 
/*      */   
/*      */   public void addSyncedBlockEvent(BlockPos pos, Block block, int type, int data) {
/* 1261 */     this.syncedBlockEventQueue.add(new BlockEvent(pos, block, type, data));
/*      */   }
/*      */   
/*      */   private void processSyncedBlockEvents() {
/* 1265 */     this.blockEventQueue.clear();
/*      */     
/* 1267 */     while (!this.syncedBlockEventQueue.isEmpty()) {
/* 1268 */       BlockEvent blockEvent = (BlockEvent)this.syncedBlockEventQueue.removeFirst();
/* 1269 */       if (shouldTickBlockPos(blockEvent.pos())) {
/* 1270 */         if (processBlockEvent(blockEvent)) {
/* 1271 */           this.server.getPlayerManager().sendToAround(null, blockEvent.pos().getX(), blockEvent.pos().getY(), blockEvent.pos().getZ(), 64.0D, getRegistryKey(), (Packet)new BlockEventS2CPacket(blockEvent.pos(), blockEvent.block(), blockEvent.type(), blockEvent.data()));
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*      */         continue;
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1284 */       this.blockEventQueue.add(blockEvent);
/*      */     } 
/*      */ 
/*      */     
/* 1288 */     this.syncedBlockEventQueue.addAll(this.blockEventQueue);
/*      */   }
/*      */   
/*      */   private boolean processBlockEvent(BlockEvent event) {
/* 1292 */     BlockState blockState = getBlockState(event.pos());
/* 1293 */     return blockState.isOf(event.block()) ? blockState.onSyncedBlockEvent(this, event.pos(), event.type(), event.data()) : false;
/*      */   }
/*      */   
/*      */   public WorldTickScheduler<Block> getBlockTickScheduler() {
/* 1297 */     return this.blockTickScheduler;
/*      */   }
/*      */   
/*      */   public WorldTickScheduler<Fluid> getFluidTickScheduler() {
/* 1301 */     return this.fluidTickScheduler;
/*      */   }
/*      */ 
/*      */   
/*      */   @NotNull
/*      */   public MinecraftServer getServer() {
/* 1307 */     return this.server;
/*      */   }
/*      */   
/*      */   public PortalForcer getPortalForcer() {
/* 1311 */     return this.portalForcer;
/*      */   }
/*      */   
/*      */   public StructureTemplateManager getStructureTemplateManager() {
/* 1315 */     return this.server.getStructureTemplateManager();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public <T extends ParticleEffect> int spawnParticles(T parameters, double x, double y, double z, int count, double offsetX, double offsetY, double offsetZ, double speed) {
/* 1321 */     return spawnParticles(parameters, false, false, x, y, z, count, offsetX, offsetY, offsetZ, speed);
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
/*      */   public <T extends ParticleEffect> int spawnParticles(T parameters, boolean force, boolean important, double x, double y, double z, int count, double offsetX, double offsetY, double offsetZ, double speed) {
/* 1336 */     ParticleS2CPacket particleS2CPacket = new ParticleS2CPacket((ParticleEffect)parameters, force, important, x, y, z, (float)offsetX, (float)offsetY, (float)offsetZ, (float)speed, count);
/*      */     
/* 1338 */     int i = 0;
/*      */     
/* 1340 */     for (int j = 0; j < this.players.size(); j++) {
/* 1341 */       ServerPlayerEntity serverPlayerEntity = this.players.get(j);
/* 1342 */       if (sendToPlayerIfNearby(serverPlayerEntity, force, x, y, z, (Packet<?>)particleS2CPacket)) {
/* 1343 */         i++;
/*      */       }
/*      */     } 
/*      */     
/* 1347 */     return i;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public <T extends ParticleEffect> boolean spawnParticles(ServerPlayerEntity viewer, T parameters, boolean force, boolean important, double x, double y, double z, int count, double offsetX, double offsetY, double offsetZ, double speed) {
/* 1373 */     ParticleS2CPacket particleS2CPacket = new ParticleS2CPacket((ParticleEffect)parameters, force, important, x, y, z, (float)offsetX, (float)offsetY, (float)offsetZ, (float)speed, count);
/* 1374 */     return sendToPlayerIfNearby(viewer, force, x, y, z, (Packet<?>)particleS2CPacket);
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
/*      */   public final boolean sendToPlayerIfNearby(ServerPlayerEntity player, boolean force, double x, double y, double z, Packet<?> packet) {
/* 1387 */     if (player.getWorld() != this) {
/* 1388 */       return false;
/*      */     }
/* 1390 */     BlockPos blockPos = player.getBlockPos();
/* 1391 */     if (blockPos.isWithinDistance((Position)new Vec3d(x, y, z), force ? 512.0D : 32.0D)) {
/* 1392 */       player.networkHandler.sendPacket(packet);
/* 1393 */       return true;
/*      */     } 
/* 1395 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public Entity getEntityById(int id) {
/* 1403 */     return (Entity)getEntityLookup().get(id);
/*      */   }
/*      */   
/*      */   @Deprecated
/*      */   @Nullable
/*      */   public Entity getEntityOrDragonPart(int id) {
/* 1409 */     Entity entity = (Entity)getEntityLookup().get(id);
/* 1410 */     return (entity != null) ? entity : (Entity)this.enderDragonParts.get(id);
/*      */   }
/*      */ 
/*      */   
/*      */   public Collection<EnderDragonPart> getEnderDragonParts() {
/* 1415 */     return (Collection<EnderDragonPart>)this.enderDragonParts.values();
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
/*      */   @Nullable
/*      */   public BlockPos locateStructure(TagKey<Structure> structureTag, BlockPos pos, int radius, boolean skipReferencedStructures) {
/* 1436 */     if (!this.server.getSaveProperties().getGeneratorOptions().shouldGenerateStructures()) {
/* 1437 */       return null;
/*      */     }
/* 1439 */     Optional<RegistryEntryList.Named<Structure>> optional = getRegistryManager().getOrThrow(RegistryKeys.STRUCTURE).getOptional(structureTag);
/* 1440 */     if (optional.isEmpty()) {
/* 1441 */       return null;
/*      */     }
/* 1443 */     Pair<BlockPos, RegistryEntry<Structure>> pair = getChunkManager().getChunkGenerator().locateStructure(this, (RegistryEntryList)optional.get(), pos, radius, skipReferencedStructures);
/*      */ 
/*      */     
/* 1446 */     return (pair != null) ? (BlockPos)pair.getFirst() : null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public Pair<BlockPos, RegistryEntry<Biome>> locateBiome(Predicate<RegistryEntry<Biome>> predicate, BlockPos pos, int radius, int horizontalBlockCheckInterval, int verticalBlockCheckInterval) {
/* 1455 */     return getChunkManager().getChunkGenerator().getBiomeSource().locateBiome(pos, radius, horizontalBlockCheckInterval, verticalBlockCheckInterval, predicate, getChunkManager().getNoiseConfig().getMultiNoiseSampler(), (WorldView)this);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ServerRecipeManager getRecipeManager() {
/* 1464 */     return this.server.getRecipeManager();
/*      */   }
/*      */ 
/*      */   
/*      */   public TickManager getTickManager() {
/* 1469 */     return (TickManager)this.server.getTickManager();
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isSavingDisabled() {
/* 1474 */     return this.savingDisabled;
/*      */   }
/*      */   
/*      */   public PersistentStateManager getPersistentStateManager() {
/* 1478 */     return getChunkManager().getPersistentStateManager();
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public MapState getMapState(MapIdComponent id) {
/* 1484 */     return (MapState)getServer().getOverworld().getPersistentStateManager().get(MapState.createStateType(id));
/*      */   }
/*      */   
/*      */   public void putMapState(MapIdComponent id, MapState state) {
/* 1488 */     getServer().getOverworld().getPersistentStateManager().set(MapState.createStateType(id), (PersistentState)state);
/*      */   }
/*      */   
/*      */   public MapIdComponent increaseAndGetMapId() {
/* 1492 */     return ((IdCountsState)getServer().getOverworld().getPersistentStateManager().getOrCreate(IdCountsState.STATE_TYPE)).createNextMapId();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setSpawnPos(BlockPos pos, float angle) {
/* 1502 */     BlockPos blockPos = this.properties.getSpawnPos();
/* 1503 */     float f = this.properties.getSpawnAngle();
/* 1504 */     if (!blockPos.equals(pos) || f != angle) {
/* 1505 */       this.properties.setSpawnPos(pos, angle);
/* 1506 */       getServer().getPlayerManager().sendToAll((Packet)new PlayerSpawnPositionS2CPacket(pos, angle));
/*      */     } 
/*      */     
/* 1509 */     if (this.spawnChunkRadius > 1) {
/* 1510 */       getChunkManager().removeTicket(ChunkTicketType.START, new ChunkPos(blockPos), this.spawnChunkRadius);
/*      */     }
/*      */     
/* 1513 */     int i = getGameRules().getInt(GameRules.SPAWN_CHUNK_RADIUS) + 1;
/* 1514 */     if (i > 1) {
/* 1515 */       getChunkManager().addTicket(ChunkTicketType.START, new ChunkPos(pos), i);
/*      */     }
/*      */     
/* 1518 */     this.spawnChunkRadius = i;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public LongSet getForcedChunks() {
/* 1525 */     return this.chunkManager.getForcedChunks();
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
/*      */   public boolean setChunkForced(int x, int z, boolean forced) {
/* 1539 */     boolean bl = this.chunkManager.setChunkForced(new ChunkPos(x, z), forced);
/* 1540 */     if (forced && bl) {
/* 1541 */       getChunk(x, z);
/*      */     }
/*      */     
/* 1544 */     return bl;
/*      */   }
/*      */ 
/*      */   
/*      */   public List<ServerPlayerEntity> getPlayers() {
/* 1549 */     return this.players;
/*      */   }
/*      */ 
/*      */   
/*      */   public void onBlockStateChanged(BlockPos pos, BlockState oldState, BlockState newState) {
/* 1554 */     Optional<RegistryEntry<PointOfInterestType>> optional = PointOfInterestTypes.getTypeForState(oldState);
/* 1555 */     Optional<RegistryEntry<PointOfInterestType>> optional2 = PointOfInterestTypes.getTypeForState(newState);
/* 1556 */     if (Objects.equals(optional, optional2))
/* 1557 */       return;  BlockPos blockPos = pos.toImmutable();
/* 1558 */     optional.ifPresent(oldPoiType -> getServer().execute(()));
/*      */ 
/*      */ 
/*      */     
/* 1562 */     optional2.ifPresent(newPoiType -> getServer().execute(()));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public PointOfInterestStorage getPointOfInterestStorage() {
/* 1570 */     return getChunkManager().getPointOfInterestStorage();
/*      */   }
/*      */   
/*      */   public boolean isNearOccupiedPointOfInterest(BlockPos pos) {
/* 1574 */     return isNearOccupiedPointOfInterest(pos, 1);
/*      */   }
/*      */   
/*      */   public boolean isNearOccupiedPointOfInterest(ChunkSectionPos sectionPos) {
/* 1578 */     return isNearOccupiedPointOfInterest(sectionPos.getCenterPos());
/*      */   }
/*      */   
/*      */   public boolean isNearOccupiedPointOfInterest(BlockPos pos, int maxDistance) {
/* 1582 */     return (maxDistance > 6) ? false : ((getOccupiedPointOfInterestDistance(ChunkSectionPos.from(pos)) <= maxDistance));
/*      */   }
/*      */   
/*      */   public int getOccupiedPointOfInterestDistance(ChunkSectionPos pos) {
/* 1586 */     return getPointOfInterestStorage().getDistanceFromNearestOccupied(pos);
/*      */   }
/*      */   
/*      */   public RaidManager getRaidManager() {
/* 1590 */     return this.raidManager;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public Raid getRaidAt(BlockPos pos) {
/* 1598 */     return this.raidManager.getRaidAt(pos, 9216);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean hasRaidAt(BlockPos pos) {
/* 1605 */     return (getRaidAt(pos) != null);
/*      */   }
/*      */   
/*      */   public void handleInteraction(EntityInteraction interaction, Entity entity, InteractionObserver observer) {
/* 1609 */     observer.onInteractionWith(interaction, entity);
/*      */   }
/*      */   
/*      */   public void dump(Path path) throws IOException {
/* 1613 */     ServerChunkLoadingManager serverChunkLoadingManager = (getChunkManager()).chunkLoadingManager;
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
/* 1631 */     Writer writer = Files.newBufferedWriter(path.resolve("stats.txt"), new java.nio.file.OpenOption[0]); 
/*      */     try { writer.write(String.format(Locale.ROOT, "spawning_chunks: %d\n", new Object[] { Integer.valueOf(serverChunkLoadingManager.getLevelManager().getTickedChunkCount()) })); SpawnHelper.Info info = getChunkManager().getSpawnInfo(); if (info != null)
/*      */         for (ObjectIterator<Object2IntMap.Entry<SpawnGroup>> objectIterator = info.getGroupToCount().object2IntEntrySet().iterator(); objectIterator.hasNext(); ) {
/*      */           Object2IntMap.Entry<SpawnGroup> entry = objectIterator.next();
/*      */           writer.write(String.format(Locale.ROOT, "spawn_count.%s: %d\n", new Object[] { ((SpawnGroup)entry.getKey()).getName(), Integer.valueOf(entry.getIntValue()) }));
/*      */         }  
/*      */       writer.write(String.format(Locale.ROOT, "entities: %s\n", new Object[] { this.entityManager.getDebugString() }));
/*      */       writer.write(String.format(Locale.ROOT, "block_entity_tickers: %d\n", new Object[] { Integer.valueOf(this.blockEntityTickers.size()) }));
/*      */       writer.write(String.format(Locale.ROOT, "block_ticks: %d\n", new Object[] { Integer.valueOf(getBlockTickScheduler().getTickCount()) }));
/*      */       writer.write(String.format(Locale.ROOT, "fluid_ticks: %d\n", new Object[] { Integer.valueOf(getFluidTickScheduler().getTickCount()) }));
/*      */       writer.write("distance_manager: " + serverChunkLoadingManager.getLevelManager().toDumpString() + "\n");
/*      */       writer.write(String.format(Locale.ROOT, "pending_tasks: %d\n", new Object[] { Integer.valueOf(getChunkManager().getPendingTasks()) }));
/* 1643 */       if (writer != null) writer.close();  } catch (Throwable throwable) { if (writer != null)
/*      */         try { writer.close(); }
/*      */         catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*      */           throw throwable; }
/* 1647 */      CrashReport crashReport = new CrashReport("Level dump", new Exception("dummy"));
/* 1648 */     addDetailsToCrashReport(crashReport);
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1653 */     Writer writer2 = Files.newBufferedWriter(path.resolve("example_crash.txt"), new java.nio.file.OpenOption[0]);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     try { writer2.write(crashReport.asString(ReportType.MINECRAFT_TEST_REPORT));
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1665 */       if (writer2 != null) writer2.close();  } catch (Throwable throwable) { if (writer2 != null)
/*      */         try { writer2.close(); }
/*      */         catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*      */           throw throwable; }
/* 1669 */      Path path2 = path.resolve("chunks.csv");
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1674 */     Writer writer3 = Files.newBufferedWriter(path2, new java.nio.file.OpenOption[0]);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     try { serverChunkLoadingManager.dump(writer3);
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1686 */       if (writer3 != null) writer3.close();  } catch (Throwable throwable) { if (writer3 != null)
/*      */         try { writer3.close(); }
/*      */         catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*      */           throw throwable; }
/* 1690 */      Path path3 = path.resolve("entity_chunks.csv");
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1695 */     Writer writer4 = Files.newBufferedWriter(path3, new java.nio.file.OpenOption[0]);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     try { this.entityManager.dump(writer4);
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1707 */       if (writer4 != null) writer4.close();  } catch (Throwable throwable) { if (writer4 != null)
/*      */         try { writer4.close(); }
/*      */         catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*      */           throw throwable; }
/* 1711 */      Path path4 = path.resolve("entities.csv");
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1716 */     Writer writer5 = Files.newBufferedWriter(path4, new java.nio.file.OpenOption[0]);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     try { dumpEntities(writer5, getEntityLookup().iterate());
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1728 */       if (writer5 != null) writer5.close();  } catch (Throwable throwable) { if (writer5 != null)
/*      */         try { writer5.close(); }
/*      */         catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*      */           throw throwable; }
/* 1732 */      Path path5 = path.resolve("block_entities.csv");
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1737 */     Writer writer6 = Files.newBufferedWriter(path5, new java.nio.file.OpenOption[0]);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/*      */       dumpBlockEntities(writer6);
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1749 */       if (writer6 != null) writer6.close();
/*      */     
/*      */     } catch (Throwable throwable) {
/*      */       if (writer6 != null) {
/*      */         try {
/*      */           writer6.close();
/*      */         } catch (Throwable throwable1) {
/*      */           throwable.addSuppressed(throwable1);
/*      */         } 
/*      */       }
/*      */       throw throwable;
/*      */     } 
/*      */   }
/*      */   
/*      */   private static void dumpEntities(Writer writer, Iterable<Entity> entities) throws IOException {
/* 1764 */     CsvWriter csvWriter = CsvWriter.makeHeader().addColumn("x").addColumn("y").addColumn("z").addColumn("uuid").addColumn("type").addColumn("alive").addColumn("display_name").addColumn("custom_name").startBody(writer);
/*      */     
/* 1766 */     for (Entity entity : entities) {
/* 1767 */       Text text = entity.getCustomName();
/* 1768 */       Text text2 = entity.getDisplayName();
/* 1769 */       csvWriter.printRow(new Object[] {
/* 1770 */             Double.valueOf(entity.getX()), 
/* 1771 */             Double.valueOf(entity.getY()), 
/* 1772 */             Double.valueOf(entity.getZ()), entity
/* 1773 */             .getUuid(), Registries.ENTITY_TYPE
/* 1774 */             .getId(entity.getType()), 
/* 1775 */             Boolean.valueOf(entity.isAlive()), text2
/* 1776 */             .getString(), 
/* 1777 */             (text != null) ? text.getString() : null
/*      */           });
/*      */     } 
/*      */   }
/*      */   
/*      */   private void dumpBlockEntities(Writer writer) throws IOException {
/* 1783 */     CsvWriter csvWriter = CsvWriter.makeHeader().addColumn("x").addColumn("y").addColumn("z").addColumn("type").startBody(writer);
/*      */     
/* 1785 */     for (BlockEntityTickInvoker blockEntityTickInvoker : this.blockEntityTickers) {
/* 1786 */       BlockPos blockPos = blockEntityTickInvoker.getPos();
/* 1787 */       csvWriter.printRow(new Object[] { Integer.valueOf(blockPos.getX()), Integer.valueOf(blockPos.getY()), Integer.valueOf(blockPos.getZ()), blockEntityTickInvoker.getName() });
/*      */     } 
/*      */   }
/*      */   
/*      */   @VisibleForTesting
/*      */   public void clearUpdatesInArea(BlockBox box) {
/* 1793 */     this.syncedBlockEventQueue.removeIf(event -> blockBox.contains((Vec3i)event.pos()));
/*      */   }
/*      */ 
/*      */   
/*      */   public float getBrightness(Direction direction, boolean shaded) {
/* 1798 */     return 1.0F;
/*      */   }
/*      */   
/*      */   public Iterable<Entity> iterateEntities() {
/* 1802 */     return getEntityLookup().iterate();
/*      */   }
/*      */   
/*      */   public String toString() {
/* 1806 */     return "ServerLevel[" + this.worldProperties.getLevelName() + "]";
/*      */   }
/*      */   
/*      */   public boolean isFlat() {
/* 1810 */     return this.server.getSaveProperties().isFlatWorld();
/*      */   }
/*      */ 
/*      */   
/*      */   public long getSeed() {
/* 1815 */     return this.server.getSaveProperties().getGeneratorOptions().getSeed();
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public EnderDragonFight getEnderDragonFight() {
/* 1820 */     return this.enderDragonFight;
/*      */   }
/*      */ 
/*      */   
/*      */   public ServerWorld toServerWorld() {
/* 1825 */     return this;
/*      */   }
/*      */   
/*      */   @VisibleForTesting
/*      */   public String getDebugString() {
/* 1830 */     return String.format(Locale.ROOT, "players: %s, entities: %s [%s], block_entities: %d [%s], block_ticks: %d, fluid_ticks: %d, chunk_source: %s", new Object[] {
/*      */ 
/*      */           
/* 1833 */           Integer.valueOf(this.players.size()), this.entityManager
/* 1834 */           .getDebugString(), 
/* 1835 */           getTopFive(this.entityManager.getLookup().iterate(), entity -> Registries.ENTITY_TYPE.getId(entity.getType()).toString()), 
/* 1836 */           Integer.valueOf(this.blockEntityTickers.size()), 
/* 1837 */           getTopFive(this.blockEntityTickers, BlockEntityTickInvoker::getName), 
/* 1838 */           Integer.valueOf(getBlockTickScheduler().getTickCount()), 
/* 1839 */           Integer.valueOf(getFluidTickScheduler().getTickCount()), 
/* 1840 */           asString()
/*      */         });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static <T> String getTopFive(Iterable<T> items, Function<T, String> classifier) {
/*      */     try {
/* 1853 */       Object2IntOpenHashMap<String> object2IntOpenHashMap = new Object2IntOpenHashMap();
/*      */       
/* 1855 */       for (T object : items) {
/* 1856 */         String string = classifier.apply(object);
/* 1857 */         object2IntOpenHashMap.addTo(string, 1);
/*      */       } 
/*      */       
/* 1860 */       return object2IntOpenHashMap.object2IntEntrySet().stream()
/*      */         
/* 1862 */         .sorted(Comparator.comparing(Object2IntMap.Entry::getIntValue).reversed())
/* 1863 */         .limit(5L)
/* 1864 */         .map(entry -> (String)entry.getKey() + ":" + (String)entry.getKey())
/* 1865 */         .collect(Collectors.joining(","));
/* 1866 */     } catch (Exception exception) {
/* 1867 */       return "";
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   protected EntityLookup<Entity> getEntityLookup() {
/* 1873 */     return this.entityManager.getLookup();
/*      */   }
/*      */   
/*      */   public void loadEntities(Stream<Entity> entities) {
/* 1877 */     this.entityManager.loadEntities(entities);
/*      */   }
/*      */   
/*      */   public void addEntities(Stream<Entity> entities) {
/* 1881 */     this.entityManager.addEntities(entities);
/*      */   }
/*      */   
/*      */   public void disableTickSchedulers(WorldChunk chunk) {
/* 1885 */     chunk.disableTickSchedulers(getLevelProperties().getTime());
/*      */   }
/*      */   
/*      */   public void cacheStructures(Chunk chunk) {
/* 1889 */     this.server.execute(() -> this.structureLocator.cache(chunk.getPos(), chunk.getStructureStarts()));
/*      */   }
/*      */   
/*      */   public PathNodeTypeCache getPathNodeTypeCache() {
/* 1893 */     return this.pathNodeTypeCache;
/*      */   }
/*      */   
/*      */   public void method_72079(ChunkPos chunkPos, int i) {
/* 1897 */     List<ChunkPos> list = ChunkPos.stream(chunkPos, i).toList();
/* 1898 */     this.chunkManager.addTicket(ChunkTicketType.UNKNOWN, chunkPos, i);
/* 1899 */     list.forEach(chunkPos -> getChunk(chunkPos.x, chunkPos.z));
/* 1900 */     this.server.runTasks(() -> {
/*      */           this.entityManager.loadChunks();
/*      */           for (ChunkPos chunkPos : list) {
/*      */             if (!isChunkLoaded(chunkPos.toLong())) {
/*      */               return false;
/*      */             }
/*      */           } 
/*      */           return true;
/*      */         });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void close() throws IOException {
/* 1915 */     super.close();
/* 1916 */     this.entityManager.close();
/*      */   }
/*      */ 
/*      */   
/*      */   public String asString() {
/* 1921 */     return "Chunks[S] W: " + this.chunkManager.getDebugString() + " E: " + this.entityManager.getDebugString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isChunkLoaded(long chunkPos) {
/* 1928 */     return this.entityManager.isLoaded(chunkPos);
/*      */   }
/*      */   
/*      */   public boolean isTickingFutureReady(long chunkPos) {
/* 1932 */     return (isChunkLoaded(chunkPos) && this.chunkManager.isTickingFutureReady(chunkPos));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean shouldTickEntityAt(BlockPos pos) {
/* 1939 */     return (this.entityManager.shouldTick(pos) && this.chunkManager.chunkLoadingManager.getLevelManager().shouldTickEntities(ChunkPos.toLong(pos)));
/*      */   }
/*      */   
/*      */   public boolean shouldTickTestAt(ChunkPos pos) {
/* 1943 */     return (this.entityManager.shouldTickTest(pos) && this.entityManager.isLoaded(pos.toLong()));
/*      */   }
/*      */   
/*      */   public boolean shouldTickBlockAt(BlockPos pos) {
/* 1947 */     return shouldTickChunkAt(new ChunkPos(pos));
/*      */   }
/*      */   
/*      */   public boolean shouldTickChunkAt(ChunkPos pos) {
/* 1951 */     return this.chunkManager.chunkLoadingManager.shouldTick(pos);
/*      */   }
/*      */   
/*      */   public boolean canSpawnEntitiesAt(ChunkPos pos) {
/* 1955 */     return (this.entityManager.shouldTick(pos) && getWorldBorder().contains(pos));
/*      */   }
/*      */ 
/*      */   
/*      */   public FeatureSet getEnabledFeatures() {
/* 1960 */     return this.server.getSaveProperties().getEnabledFeatures();
/*      */   }
/*      */ 
/*      */   
/*      */   public BrewingRecipeRegistry getBrewingRecipeRegistry() {
/* 1965 */     return this.server.getBrewingRecipeRegistry();
/*      */   }
/*      */ 
/*      */   
/*      */   public FuelRegistry getFuelRegistry() {
/* 1970 */     return this.server.getFuelRegistry();
/*      */   }
/*      */   
/*      */   public Random getOrCreateRandom(Identifier id) {
/* 1974 */     return this.randomSequences.getOrCreate(id);
/*      */   }
/*      */   
/*      */   public RandomSequencesState getRandomSequences() {
/* 1978 */     return this.randomSequences;
/*      */   }
/*      */   
/*      */   public GameRules getGameRules() {
/* 1982 */     return this.worldProperties.getGameRules();
/*      */   }
/*      */ 
/*      */   
/*      */   public CrashReportSection addDetailsToCrashReport(CrashReport report) {
/* 1987 */     CrashReportSection crashReportSection = super.addDetailsToCrashReport(report);
/* 1988 */     crashReportSection.add("Loaded entity count", () -> String.valueOf(this.entityManager.getIndexSize()));
/* 1989 */     return crashReportSection;
/*      */   }
/*      */ 
/*      */   
/*      */   private final class ServerEntityHandler
/*      */     implements EntityHandler<Entity>
/*      */   {
/*      */     ServerEntityHandler(ServerWorld serverWorld) {}
/*      */     
/*      */     public void create(Entity entity) {
/* 1999 */       if (entity instanceof ServerWaypoint) { ServerWaypoint serverWaypoint = (ServerWaypoint)entity; if (serverWaypoint.hasWaypoint())
/* 2000 */           this.field_26936.getWaypointHandler().onTrack(serverWaypoint);  }
/*      */     
/*      */     }
/*      */     
/*      */     public void destroy(Entity entity) {
/* 2005 */       if (entity instanceof ServerWaypoint) { ServerWaypoint serverWaypoint = (ServerWaypoint)entity;
/* 2006 */         this.field_26936.getWaypointHandler().onUntrack(serverWaypoint); }
/*      */ 
/*      */       
/* 2009 */       this.field_26936.getScoreboard().clearDeadEntity(entity);
/*      */     }
/*      */     
/*      */     public void startTicking(Entity entity) {
/* 2013 */       this.field_26936.entityList.add(entity);
/*      */     }
/*      */     
/*      */     public void stopTicking(Entity entity) {
/* 2017 */       this.field_26936.entityList.remove(entity);
/*      */     }
/*      */     
/*      */     public void startTracking(Entity entity) {
/* 2021 */       this.field_26936.getChunkManager().loadEntity(entity);
/* 2022 */       if (entity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity;
/* 2023 */         this.field_26936.players.add(serverPlayerEntity);
/* 2024 */         if (serverPlayerEntity.canReceiveWaypoints()) {
/* 2025 */           this.field_26936.getWaypointHandler().addPlayer(serverPlayerEntity);
/*      */         }
/*      */         
/* 2028 */         this.field_26936.updateSleepingPlayers(); }
/*      */ 
/*      */       
/* 2031 */       if (entity instanceof ServerWaypoint) { ServerWaypoint serverWaypoint = (ServerWaypoint)entity; if (serverWaypoint.hasWaypoint()) {
/* 2032 */           this.field_26936.getWaypointHandler().onTrack(serverWaypoint);
/*      */         } }
/*      */       
/* 2035 */       if (entity instanceof MobEntity) { MobEntity mobEntity = (MobEntity)entity;
/* 2036 */         if (this.field_26936.duringListenerUpdate) {
/* 2037 */           String string = "onTrackingStart called during navigation iteration";
/* 2038 */           Util.logErrorOrPause("onTrackingStart called during navigation iteration", new IllegalStateException("onTrackingStart called during navigation iteration"));
/*      */         } 
/*      */         
/* 2041 */         this.field_26936.loadedMobs.add(mobEntity); }
/*      */ 
/*      */       
/* 2044 */       if (entity instanceof EnderDragonEntity) { EnderDragonEntity enderDragonEntity = (EnderDragonEntity)entity;
/* 2045 */         for (EnderDragonPart enderDragonPart : enderDragonEntity.getBodyParts()) {
/* 2046 */           this.field_26936.enderDragonParts.put(enderDragonPart.getId(), enderDragonPart);
/*      */         } }
/*      */ 
/*      */       
/* 2050 */       entity.updateEventHandler(EntityGameEventHandler::onEntitySetPosCallback);
/*      */     }
/*      */     
/*      */     public void stopTracking(Entity entity) {
/* 2054 */       this.field_26936.getChunkManager().unloadEntity(entity);
/* 2055 */       if (entity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity;
/* 2056 */         this.field_26936.players.remove(serverPlayerEntity);
/* 2057 */         this.field_26936.getWaypointHandler().removePlayer(serverPlayerEntity);
/* 2058 */         this.field_26936.updateSleepingPlayers(); }
/*      */ 
/*      */       
/* 2061 */       if (entity instanceof MobEntity) { MobEntity mobEntity = (MobEntity)entity;
/* 2062 */         if (this.field_26936.duringListenerUpdate) {
/* 2063 */           String string = "onTrackingStart called during navigation iteration";
/* 2064 */           Util.logErrorOrPause("onTrackingStart called during navigation iteration", new IllegalStateException("onTrackingStart called during navigation iteration"));
/*      */         } 
/*      */         
/* 2067 */         this.field_26936.loadedMobs.remove(mobEntity); }
/*      */ 
/*      */       
/* 2070 */       if (entity instanceof EnderDragonEntity) { EnderDragonEntity enderDragonEntity = (EnderDragonEntity)entity;
/* 2071 */         for (EnderDragonPart enderDragonPart : enderDragonEntity.getBodyParts()) {
/* 2072 */           this.field_26936.enderDragonParts.remove(enderDragonPart.getId());
/*      */         } }
/*      */ 
/*      */       
/* 2076 */       entity.updateEventHandler(EntityGameEventHandler::onEntityRemoval);
/*      */     }
/*      */     
/*      */     public void updateLoadStatus(Entity entity) {
/* 2080 */       entity.updateEventHandler(EntityGameEventHandler::onEntitySetPos); } } public int getSeaLevel() {
/* 2081 */     return this.chunkManager.getChunkGenerator().getSeaLevel();
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\world\ServerWorld.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */