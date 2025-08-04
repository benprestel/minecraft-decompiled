/*      */ package net.minecraft.server;
/*      */ 
/*      */ import com.google.common.base.Preconditions;
/*      */ import com.google.common.base.Splitter;
/*      */ import com.google.common.collect.ImmutableList;
/*      */ import com.google.common.collect.Lists;
/*      */ import com.google.common.collect.Maps;
/*      */ import com.google.common.collect.Sets;
/*      */ import com.mojang.authlib.GameProfile;
/*      */ import com.mojang.authlib.GameProfileRepository;
/*      */ import com.mojang.authlib.minecraft.MinecraftSessionService;
/*      */ import com.mojang.datafixers.DataFixer;
/*      */ import com.mojang.jtracy.DiscontinuousFrame;
/*      */ import com.mojang.jtracy.TracyClient;
/*      */ import com.mojang.logging.LogUtils;
/*      */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*      */ import it.unimi.dsi.fastutil.objects.ObjectArraySet;
/*      */ import java.awt.image.BufferedImage;
/*      */ import java.io.ByteArrayOutputStream;
/*      */ import java.io.IOException;
/*      */ import java.io.Writer;
/*      */ import java.lang.management.ManagementFactory;
/*      */ import java.lang.management.ThreadInfo;
/*      */ import java.lang.management.ThreadMXBean;
/*      */ import java.net.Proxy;
/*      */ import java.nio.file.FileStore;
/*      */ import java.nio.file.Files;
/*      */ import java.nio.file.Path;
/*      */ import java.nio.file.attribute.FileAttribute;
/*      */ import java.security.KeyPair;
/*      */ import java.util.Arrays;
/*      */ import java.util.Collection;
/*      */ import java.util.Collections;
/*      */ import java.util.Comparator;
/*      */ import java.util.List;
/*      */ import java.util.Locale;
/*      */ import java.util.Map;
/*      */ import java.util.Objects;
/*      */ import java.util.Optional;
/*      */ import java.util.Set;
/*      */ import java.util.UUID;
/*      */ import java.util.concurrent.CompletableFuture;
/*      */ import java.util.concurrent.CompletionStage;
/*      */ import java.util.concurrent.Executor;
/*      */ import java.util.concurrent.RejectedExecutionException;
/*      */ import java.util.concurrent.atomic.AtomicReference;
/*      */ import java.util.concurrent.locks.LockSupport;
/*      */ import java.util.function.BooleanSupplier;
/*      */ import java.util.function.Consumer;
/*      */ import java.util.function.Function;
/*      */ import java.util.function.LongSupplier;
/*      */ import java.util.function.Supplier;
/*      */ import java.util.stream.Collectors;
/*      */ import javax.imageio.ImageIO;
/*      */ import net.minecraft.SharedConstants;
/*      */ import net.minecraft.command.DataCommandStorage;
/*      */ import net.minecraft.entity.boss.BossBarManager;
/*      */ import net.minecraft.entity.player.PlayerEntity;
/*      */ import net.minecraft.item.FuelRegistry;
/*      */ import net.minecraft.nbt.NbtElement;
/*      */ import net.minecraft.network.QueryableServer;
/*      */ import net.minecraft.network.encryption.NetworkEncryptionException;
/*      */ import net.minecraft.network.encryption.NetworkEncryptionUtils;
/*      */ import net.minecraft.network.encryption.SignatureVerifier;
/*      */ import net.minecraft.network.message.MessageDecorator;
/*      */ import net.minecraft.network.message.MessageType;
/*      */ import net.minecraft.network.packet.Packet;
/*      */ import net.minecraft.network.packet.PacketType;
/*      */ import net.minecraft.network.packet.s2c.play.DifficultyS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket;
/*      */ import net.minecraft.obfuscate.DontObfuscate;
/*      */ import net.minecraft.recipe.BrewingRecipeRegistry;
/*      */ import net.minecraft.recipe.ServerRecipeManager;
/*      */ import net.minecraft.registry.CombinedDynamicRegistries;
/*      */ import net.minecraft.registry.DynamicRegistryManager;
/*      */ import net.minecraft.registry.Registry;
/*      */ import net.minecraft.registry.RegistryEntryLookup;
/*      */ import net.minecraft.registry.RegistryKey;
/*      */ import net.minecraft.registry.RegistryKeys;
/*      */ import net.minecraft.registry.RegistryWrapper;
/*      */ import net.minecraft.registry.ReloadableRegistries;
/*      */ import net.minecraft.registry.ServerDynamicRegistryType;
/*      */ import net.minecraft.registry.entry.RegistryEntry;
/*      */ import net.minecraft.registry.tag.TagGroupLoader;
/*      */ import net.minecraft.resource.DataConfiguration;
/*      */ import net.minecraft.resource.DataPackSettings;
/*      */ import net.minecraft.resource.LifecycledResourceManager;
/*      */ import net.minecraft.resource.LifecycledResourceManagerImpl;
/*      */ import net.minecraft.resource.ResourceManager;
/*      */ import net.minecraft.resource.ResourcePackManager;
/*      */ import net.minecraft.resource.ResourcePackProfile;
/*      */ import net.minecraft.resource.ResourcePackSource;
/*      */ import net.minecraft.resource.ResourceType;
/*      */ import net.minecraft.resource.featuretoggle.FeatureFlags;
/*      */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*      */ import net.minecraft.scoreboard.ServerScoreboard;
/*      */ import net.minecraft.server.command.CommandManager;
/*      */ import net.minecraft.server.command.CommandOutput;
/*      */ import net.minecraft.server.command.ServerCommandSource;
/*      */ import net.minecraft.server.filter.TextStream;
/*      */ import net.minecraft.server.function.CommandFunctionManager;
/*      */ import net.minecraft.server.network.DemoServerPlayerInteractionManager;
/*      */ import net.minecraft.server.network.ServerPlayerEntity;
/*      */ import net.minecraft.server.network.ServerPlayerInteractionManager;
/*      */ import net.minecraft.server.network.SpawnLocating;
/*      */ import net.minecraft.server.world.ChunkErrorHandler;
/*      */ import net.minecraft.server.world.ChunkTicketManager;
/*      */ import net.minecraft.server.world.ServerChunkManager;
/*      */ import net.minecraft.server.world.ServerWorld;
/*      */ import net.minecraft.structure.StructureTemplateManager;
/*      */ import net.minecraft.test.TestManager;
/*      */ import net.minecraft.text.Text;
/*      */ import net.minecraft.util.ApiServices;
/*      */ import net.minecraft.util.Identifier;
/*      */ import net.minecraft.util.ModStatus;
/*      */ import net.minecraft.util.SystemDetails;
/*      */ import net.minecraft.util.TickDurationMonitor;
/*      */ import net.minecraft.util.TimeHelper;
/*      */ import net.minecraft.util.UserCache;
/*      */ import net.minecraft.util.Util;
/*      */ import net.minecraft.util.WinNativeModuleUtil;
/*      */ import net.minecraft.util.WorldSavePath;
/*      */ import net.minecraft.util.crash.CrashException;
/*      */ import net.minecraft.util.crash.CrashReport;
/*      */ import net.minecraft.util.crash.CrashReportSection;
/*      */ import net.minecraft.util.crash.ReportType;
/*      */ import net.minecraft.util.crash.SuppressedExceptionsTracker;
/*      */ import net.minecraft.util.function.Finishable;
/*      */ import net.minecraft.util.math.BlockPos;
/*      */ import net.minecraft.util.math.ChunkPos;
/*      */ import net.minecraft.util.math.MathHelper;
/*      */ import net.minecraft.util.math.Vec2f;
/*      */ import net.minecraft.util.math.Vec3d;
/*      */ import net.minecraft.util.math.Vec3i;
/*      */ import net.minecraft.util.math.random.Random;
/*      */ import net.minecraft.util.math.random.RandomSequencesState;
/*      */ import net.minecraft.util.path.PathUtil;
/*      */ import net.minecraft.util.profiler.DebugRecorder;
/*      */ import net.minecraft.util.profiler.DummyRecorder;
/*      */ import net.minecraft.util.profiler.EmptyProfileResult;
/*      */ import net.minecraft.util.profiler.ProfileResult;
/*      */ import net.minecraft.util.profiler.Profiler;
/*      */ import net.minecraft.util.profiler.ProfilerTiming;
/*      */ import net.minecraft.util.profiler.Profilers;
/*      */ import net.minecraft.util.profiler.RecordDumper;
/*      */ import net.minecraft.util.profiler.Recorder;
/*      */ import net.minecraft.util.profiler.SamplerSource;
/*      */ import net.minecraft.util.profiler.ServerSamplerSource;
/*      */ import net.minecraft.util.profiler.ServerTickType;
/*      */ import net.minecraft.util.profiler.log.DebugSampleLog;
/*      */ import net.minecraft.util.profiler.log.DebugSampleType;
/*      */ import net.minecraft.util.profiling.jfr.FlightProfiler;
/*      */ import net.minecraft.util.thread.ReentrantThreadExecutor;
/*      */ import net.minecraft.village.ZombieSiegeManager;
/*      */ import net.minecraft.world.Difficulty;
/*      */ import net.minecraft.world.GameMode;
/*      */ import net.minecraft.world.GameRules;
/*      */ import net.minecraft.world.HeightLimitView;
/*      */ import net.minecraft.world.Heightmap;
/*      */ import net.minecraft.world.PersistentStateManager;
/*      */ import net.minecraft.world.PlayerSaveHandler;
/*      */ import net.minecraft.world.SaveProperties;
/*      */ import net.minecraft.world.StructureWorldAccess;
/*      */ import net.minecraft.world.WanderingTraderManager;
/*      */ import net.minecraft.world.World;
/*      */ import net.minecraft.world.WorldProperties;
/*      */ import net.minecraft.world.biome.source.BiomeAccess;
/*      */ import net.minecraft.world.border.WorldBorder;
/*      */ import net.minecraft.world.border.WorldBorderListener;
/*      */ import net.minecraft.world.dimension.DimensionOptions;
/*      */ import net.minecraft.world.gen.GeneratorOptions;
/*      */ import net.minecraft.world.gen.feature.ConfiguredFeature;
/*      */ import net.minecraft.world.gen.feature.MiscConfiguredFeatures;
/*      */ import net.minecraft.world.level.LevelInfo;
/*      */ import net.minecraft.world.level.ServerWorldProperties;
/*      */ import net.minecraft.world.level.UnmodifiableLevelProperties;
/*      */ import net.minecraft.world.level.storage.LevelStorage;
/*      */ import net.minecraft.world.spawner.CatSpawner;
/*      */ import net.minecraft.world.spawner.PatrolSpawner;
/*      */ import net.minecraft.world.spawner.PhantomSpawner;
/*      */ import net.minecraft.world.storage.StorageKey;
/*      */ import org.jetbrains.annotations.Nullable;
/*      */ import org.slf4j.Logger;
/*      */ 
/*      */ public abstract class MinecraftServer
/*      */   extends ReentrantThreadExecutor<ServerTask>
/*      */   implements QueryableServer, ChunkErrorHandler, CommandOutput {
/*      */   private static final Logger LOGGER = LogUtils.getLogger();
/*      */   public static final String VANILLA = "vanilla";
/*      */   private static final float field_33212 = 0.8F;
/*      */   private static final int field_33213 = 100;
/*      */   private static final long OVERLOAD_THRESHOLD_NANOS = 20L * TimeHelper.SECOND_IN_NANOS / 20L;
/*      */   private static final int field_47144 = 20;
/*      */   private static final long OVERLOAD_WARNING_INTERVAL_NANOS = 10L * TimeHelper.SECOND_IN_NANOS;
/*      */   private static final int field_47146 = 100;
/*      */   private static final long PLAYER_SAMPLE_UPDATE_INTERVAL_NANOS = 5L * TimeHelper.SECOND_IN_NANOS;
/*      */   private static final long PREPARE_START_REGION_TICK_DELAY_NANOS = 10L * TimeHelper.MILLI_IN_NANOS;
/*      */   private static final int field_33218 = 12;
/*      */   private static final int field_48466 = 5;
/*      */   private static final int field_33220 = 6000;
/*      */   private static final int field_47149 = 100;
/*      */   private static final int field_33221 = 3;
/*      */   public static final int MAX_WORLD_BORDER_RADIUS = 29999984;
/*      */   public static final LevelInfo DEMO_LEVEL_INFO = new LevelInfo("Demo World", GameMode.SURVIVAL, false, Difficulty.NORMAL, false, new GameRules(FeatureFlags.DEFAULT_ENABLED_FEATURES), DataConfiguration.SAFE_MODE);
/*      */   public static final GameProfile ANONYMOUS_PLAYER_PROFILE = new GameProfile(Util.NIL_UUID, "Anonymous Player");
/*      */   protected final LevelStorage.Session session;
/*      */   protected final PlayerSaveHandler saveHandler;
/*      */   private final List<Runnable> serverGuiTickables;
/*      */   private Recorder recorder;
/*      */   private Consumer<ProfileResult> recorderResultConsumer = profileResult -> resetRecorder();
/*      */   private Consumer<Path> recorderDumpConsumer = path -> {
/*      */     
/*      */     };
/*      */   private boolean needsRecorderSetup;
/*      */   @Nullable
/*      */   private DebugStart debugStart;
/*      */   private boolean needsDebugSetup;
/*      */   private final ServerNetworkIo networkIo;
/*      */   private final WorldGenerationProgressListenerFactory worldGenerationProgressListenerFactory;
/*      */   @Nullable
/*      */   private ServerMetadata metadata;
/*      */   @Nullable
/*      */   private ServerMetadata.Favicon favicon;
/*  224 */   private final Random random = Random.create(); private final DataFixer dataFixer; private String serverIp; private int serverPort = -1; private final CombinedDynamicRegistries<ServerDynamicRegistryType> combinedDynamicRegistries; private final Map<RegistryKey<World>, ServerWorld> worlds = Maps.newLinkedHashMap(); private PlayerManager playerManager; private volatile boolean running = true; private boolean stopped; private int ticks; private int ticksUntilAutosave = 6000; protected final Proxy proxy; private boolean onlineMode; private boolean preventProxyConnections; private boolean pvpEnabled; private boolean flightEnabled; @Nullable private String motd; private int playerIdleTimeout; private final long[] tickTimes = new long[100]; private long recentTickTimesNanos = 0L; @Nullable private KeyPair keyPair; @Nullable private GameProfile hostProfile; private boolean demo; private volatile boolean loading; private long lastOverloadWarningNanos; protected final ApiServices apiServices; private long lastPlayerSampleUpdate; private final Thread serverThread; private long lastFullTickLogTime = Util.getMeasuringTimeNano(); private long tasksStartTime = Util.getMeasuringTimeNano(); private long waitTime; private long tickStartTimeNanos = Util.getMeasuringTimeNano(); private boolean waitingForNextTick = false; private long tickEndTimeNanos; private boolean hasJustExecutedTask; private final ResourcePackManager dataPackManager; private final ServerScoreboard scoreboard = new ServerScoreboard(this); @Nullable private DataCommandStorage dataCommandStorage; private final BossBarManager bossBarManager = new BossBarManager(); private final CommandFunctionManager commandFunctionManager; private boolean enforceWhitelist; private float averageTickTime; private final Executor workerExecutor; @Nullable private String serverId; private ResourceManagerHolder resourceManagerHolder; private final StructureTemplateManager structureTemplateManager; private final ServerTickManager tickManager; protected final SaveProperties saveProperties; private final BrewingRecipeRegistry brewingRecipeRegistry; private FuelRegistry fuelRegistry; private int idleTickCount; private volatile boolean saving; private static final AtomicReference<RuntimeException> WORLD_GEN_EXCEPTION = new AtomicReference<>(); private final SuppressedExceptionsTracker suppressedExceptionsTracker = new SuppressedExceptionsTracker();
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
/*      */   private final DiscontinuousFrame discontinuousFrame;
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
/*      */   public static <S extends MinecraftServer> S startServer(Function<Thread, S> serverFactory) {
/*  298 */     AtomicReference<S> atomicReference = new AtomicReference<>();
/*  299 */     Thread thread = new Thread(() -> ((MinecraftServer)atomicReference.get()).runServer(), "Server thread");
/*  300 */     thread.setUncaughtExceptionHandler((thread, throwable) -> LOGGER.error("Uncaught exception in server thread", throwable));
/*  301 */     if (Runtime.getRuntime().availableProcessors() > 4) {
/*  302 */       thread.setPriority(8);
/*      */     }
/*      */     
/*  305 */     MinecraftServer minecraftServer = (MinecraftServer)serverFactory.apply(thread);
/*  306 */     atomicReference.set((S)minecraftServer);
/*  307 */     thread.start();
/*  308 */     return (S)minecraftServer;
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
/*      */   public MinecraftServer(Thread serverThread, LevelStorage.Session session, ResourcePackManager dataPackManager, SaveLoader saveLoader, Proxy proxy, DataFixer dataFixer, ApiServices apiServices, WorldGenerationProgressListenerFactory worldGenerationProgressListenerFactory) {
/*  321 */     super("Server"); this.bossBarManager = new BossBarManager(); this.suppressedExceptionsTracker = new SuppressedExceptionsTracker();
/*  322 */     this.combinedDynamicRegistries = saveLoader.combinedDynamicRegistries();
/*  323 */     this.saveProperties = saveLoader.saveProperties();
/*  324 */     if (!this.combinedDynamicRegistries.getCombinedRegistryManager().getOrThrow(RegistryKeys.DIMENSION).contains(DimensionOptions.OVERWORLD)) {
/*  325 */       throw new IllegalStateException("Missing Overworld dimension data");
/*      */     }
/*  327 */     this.proxy = proxy;
/*  328 */     this.dataPackManager = dataPackManager;
/*  329 */     this.resourceManagerHolder = new ResourceManagerHolder(saveLoader.resourceManager(), saveLoader.dataPackContents());
/*  330 */     this.apiServices = apiServices;
/*  331 */     if (apiServices.userCache() != null) {
/*  332 */       apiServices.userCache().setExecutor((Executor)this);
/*      */     }
/*      */     
/*  335 */     this.networkIo = new ServerNetworkIo(this);
/*  336 */     this.tickManager = new ServerTickManager(this);
/*  337 */     this.worldGenerationProgressListenerFactory = worldGenerationProgressListenerFactory;
/*  338 */     this.session = session;
/*  339 */     this.saveHandler = session.createSaveHandler();
/*  340 */     this.dataFixer = dataFixer;
/*  341 */     this.commandFunctionManager = new CommandFunctionManager(this, this.resourceManagerHolder.dataPackContents.getFunctionLoader());
/*  342 */     RegistryWrapper.Impl impl = this.combinedDynamicRegistries.getCombinedRegistryManager().getOrThrow(RegistryKeys.BLOCK).withFeatureFilter(this.saveProperties.getEnabledFeatures());
/*      */ 
/*      */ 
/*      */     
/*  346 */     this.structureTemplateManager = new StructureTemplateManager((ResourceManager)saveLoader.resourceManager(), session, dataFixer, (RegistryEntryLookup)impl);
/*  347 */     this.serverThread = serverThread;
/*  348 */     this.workerExecutor = (Executor)Util.getMainWorkerExecutor();
/*  349 */     this.brewingRecipeRegistry = BrewingRecipeRegistry.create(this.saveProperties.getEnabledFeatures());
/*  350 */     this.resourceManagerHolder.dataPackContents.getRecipeManager().initialize(this.saveProperties.getEnabledFeatures());
/*  351 */     this.fuelRegistry = FuelRegistry.createDefault((RegistryWrapper.WrapperLookup)this.combinedDynamicRegistries.getCombinedRegistryManager(), this.saveProperties.getEnabledFeatures());
/*  352 */     this.discontinuousFrame = TracyClient.createDiscontinuousFrame("Server Tick");
/*      */   }
/*      */ 
/*      */   
/*      */   private void initScoreboard(PersistentStateManager persistentStateManager) {
/*  357 */     persistentStateManager.getOrCreate(ServerScoreboard.STATE_TYPE);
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
/*      */   protected void loadWorld() {
/*  369 */     if (!FlightProfiler.INSTANCE.isProfiling()); boolean bl = false;
/*      */ 
/*      */ 
/*      */     
/*  373 */     Finishable finishable = FlightProfiler.INSTANCE.startWorldLoadProfiling();
/*  374 */     this.saveProperties.addServerBrand(getServerModName(), getModStatus().isModded());
/*  375 */     WorldGenerationProgressListener worldGenerationProgressListener = this.worldGenerationProgressListenerFactory.create(this.saveProperties.getGameRules().getInt(GameRules.SPAWN_CHUNK_RADIUS));
/*      */     
/*  377 */     createWorlds(worldGenerationProgressListener);
/*  378 */     updateDifficulty();
/*  379 */     prepareStartRegion(worldGenerationProgressListener);
/*  380 */     if (finishable != null) {
/*  381 */       finishable.finish(true);
/*      */     }
/*      */     
/*  384 */     if (bl) {
/*      */       try {
/*  386 */         FlightProfiler.INSTANCE.stop();
/*  387 */       } catch (Throwable throwable) {
/*  388 */         LOGGER.warn("Failed to stop JFR profiling", throwable);
/*      */       } 
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   protected void updateDifficulty() {}
/*      */   
/*      */   protected void createWorlds(WorldGenerationProgressListener worldGenerationProgressListener) {
/*  397 */     ServerWorldProperties serverWorldProperties = this.saveProperties.getMainWorldProperties();
/*  398 */     boolean bl = this.saveProperties.isDebugWorld();
/*  399 */     Registry<DimensionOptions> registry = this.combinedDynamicRegistries.getCombinedRegistryManager().getOrThrow(RegistryKeys.DIMENSION);
/*  400 */     GeneratorOptions generatorOptions = this.saveProperties.getGeneratorOptions();
/*  401 */     long l = generatorOptions.getSeed();
/*  402 */     long m = BiomeAccess.hashSeed(l);
/*      */     
/*  404 */     ImmutableList immutableList = ImmutableList.of(new PhantomSpawner(), new PatrolSpawner(), new CatSpawner(), new ZombieSiegeManager(), new WanderingTraderManager(serverWorldProperties));
/*      */     
/*  406 */     DimensionOptions dimensionOptions = (DimensionOptions)registry.get(DimensionOptions.OVERWORLD);
/*      */     
/*  408 */     ServerWorld serverWorld = new ServerWorld(this, this.workerExecutor, this.session, serverWorldProperties, World.OVERWORLD, dimensionOptions, worldGenerationProgressListener, bl, m, (List)immutableList, true, null);
/*      */     
/*  410 */     this.worlds.put(World.OVERWORLD, serverWorld);
/*  411 */     PersistentStateManager persistentStateManager = serverWorld.getPersistentStateManager();
/*  412 */     initScoreboard(persistentStateManager);
/*  413 */     this.dataCommandStorage = new DataCommandStorage(persistentStateManager);
/*  414 */     WorldBorder worldBorder = serverWorld.getWorldBorder();
/*  415 */     if (!serverWorldProperties.isInitialized()) {
/*      */       try {
/*  417 */         setupSpawn(serverWorld, serverWorldProperties, generatorOptions.hasBonusChest(), bl);
/*  418 */         serverWorldProperties.setInitialized(true);
/*  419 */         if (bl) {
/*  420 */           setToDebugWorldProperties(this.saveProperties);
/*      */         }
/*  422 */       } catch (Throwable throwable) {
/*  423 */         CrashReport crashReport = CrashReport.create(throwable, "Exception initializing level");
/*      */         
/*      */         try {
/*  426 */           serverWorld.addDetailsToCrashReport(crashReport);
/*  427 */         } catch (Throwable throwable1) {}
/*      */ 
/*      */         
/*  430 */         throw new CrashException(crashReport);
/*      */       } 
/*      */       
/*  433 */       serverWorldProperties.setInitialized(true);
/*      */     } 
/*      */     
/*  436 */     getPlayerManager().setMainWorld(serverWorld);
/*  437 */     if (this.saveProperties.getCustomBossEvents() != null) {
/*  438 */       getBossBarManager().readNbt(this.saveProperties.getCustomBossEvents(), (RegistryWrapper.WrapperLookup)getRegistryManager());
/*      */     }
/*      */     
/*  441 */     RandomSequencesState randomSequencesState = serverWorld.getRandomSequences();
/*      */     
/*  443 */     for (Map.Entry<RegistryKey<DimensionOptions>, DimensionOptions> entry : (Iterable<Map.Entry<RegistryKey<DimensionOptions>, DimensionOptions>>)registry.getEntrySet()) {
/*  444 */       RegistryKey<DimensionOptions> registryKey = entry.getKey();
/*  445 */       if (registryKey == DimensionOptions.OVERWORLD)
/*  446 */         continue;  RegistryKey<World> registryKey2 = RegistryKey.of(RegistryKeys.WORLD, registryKey.getValue());
/*  447 */       UnmodifiableLevelProperties unmodifiableLevelProperties = new UnmodifiableLevelProperties(this.saveProperties, serverWorldProperties);
/*      */       
/*  449 */       ServerWorld serverWorld2 = new ServerWorld(this, this.workerExecutor, this.session, (ServerWorldProperties)unmodifiableLevelProperties, registryKey2, entry.getValue(), worldGenerationProgressListener, bl, m, (List)ImmutableList.of(), false, randomSequencesState);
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
/*  462 */       worldBorder.addListener((WorldBorderListener)new WorldBorderListener.WorldBorderSyncer(serverWorld2.getWorldBorder()));
/*  463 */       this.worlds.put(registryKey2, serverWorld2);
/*      */     } 
/*      */ 
/*      */     
/*  467 */     worldBorder.load(serverWorldProperties.getWorldBorder());
/*      */   }
/*      */   
/*      */   private static void setupSpawn(ServerWorld world, ServerWorldProperties worldProperties, boolean bonusChest, boolean debugWorld) {
/*  471 */     if (debugWorld) {
/*  472 */       worldProperties.setSpawnPos(BlockPos.ORIGIN.up(80), 0.0F); return;
/*      */     } 
/*  474 */     ServerChunkManager serverChunkManager = world.getChunkManager();
/*  475 */     ChunkPos chunkPos = new ChunkPos(serverChunkManager.getNoiseConfig().getMultiNoiseSampler().findBestSpawnPosition());
/*  476 */     int i = serverChunkManager.getChunkGenerator().getSpawnHeight((HeightLimitView)world);
/*  477 */     if (i < world.getBottomY()) {
/*  478 */       BlockPos blockPos = chunkPos.getStartPos();
/*  479 */       i = world.getTopY(Heightmap.Type.WORLD_SURFACE, blockPos.getX() + 8, blockPos.getZ() + 8);
/*      */     } 
/*      */     
/*  482 */     worldProperties.setSpawnPos(chunkPos.getStartPos().add(8, i, 8), 0.0F);
/*  483 */     int j = 0;
/*  484 */     int k = 0;
/*  485 */     int l = 0;
/*  486 */     int m = -1;
/*      */     
/*  488 */     for (int n = 0; n < MathHelper.square(11); n++) {
/*  489 */       if (j >= -5 && j <= 5 && k >= -5 && k <= 5) {
/*  490 */         BlockPos blockPos2 = SpawnLocating.findServerSpawnPoint(world, new ChunkPos(chunkPos.x + j, chunkPos.z + k));
/*  491 */         if (blockPos2 != null) {
/*  492 */           worldProperties.setSpawnPos(blockPos2, 0.0F);
/*      */           
/*      */           break;
/*      */         } 
/*      */       } 
/*  497 */       if (j == k || (j < 0 && j == -k) || (j > 0 && j == 1 - k)) {
/*  498 */         int o = l;
/*  499 */         l = -m;
/*  500 */         m = o;
/*      */       } 
/*      */       
/*  503 */       j += l;
/*  504 */       k += m;
/*      */     } 
/*      */     
/*  507 */     if (bonusChest) {
/*  508 */       world.getRegistryManager()
/*  509 */         .getOptional(RegistryKeys.CONFIGURED_FEATURE)
/*  510 */         .flatMap(featureRegistry -> featureRegistry.getOptional(MiscConfiguredFeatures.BONUS_CHEST))
/*  511 */         .ifPresent(feature -> ((ConfiguredFeature)feature.value()).generate((StructureWorldAccess)serverWorld, serverChunkManager.getChunkGenerator(), serverWorld.random, serverWorldProperties.getSpawnPos()));
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void setToDebugWorldProperties(SaveProperties properties) {
/*  519 */     properties.setDifficulty(Difficulty.PEACEFUL);
/*  520 */     properties.setDifficultyLocked(true);
/*  521 */     ServerWorldProperties serverWorldProperties = properties.getMainWorldProperties();
/*  522 */     serverWorldProperties.setRaining(false);
/*  523 */     serverWorldProperties.setThundering(false);
/*  524 */     serverWorldProperties.setClearWeatherTime(1000000000);
/*  525 */     serverWorldProperties.setTimeOfDay(6000L);
/*  526 */     serverWorldProperties.setGameMode(GameMode.SPECTATOR);
/*      */   }
/*      */   
/*      */   private void prepareStartRegion(WorldGenerationProgressListener worldGenerationProgressListener) {
/*  530 */     ServerWorld serverWorld = getOverworld();
/*  531 */     LOGGER.info("Preparing start region for dimension {}", serverWorld.getRegistryKey().getValue());
/*  532 */     BlockPos blockPos = serverWorld.getSpawnPos();
/*  533 */     worldGenerationProgressListener.start(new ChunkPos(blockPos));
/*  534 */     ServerChunkManager serverChunkManager = serverWorld.getChunkManager();
/*  535 */     this.tickStartTimeNanos = Util.getMeasuringTimeNano();
/*  536 */     serverWorld.setSpawnPos(blockPos, serverWorld.getSpawnAngle());
/*  537 */     int i = getGameRules().getInt(GameRules.SPAWN_CHUNK_RADIUS);
/*  538 */     int j = (i > 0) ? MathHelper.square(WorldGenerationProgressListener.getStartRegionSize(i)) : 0;
/*      */     
/*  540 */     while (serverChunkManager.getTotalChunksLoadedCount() < j) {
/*  541 */       this.tickStartTimeNanos = Util.getMeasuringTimeNano() + PREPARE_START_REGION_TICK_DELAY_NANOS;
/*  542 */       runTasksTillTickEnd();
/*      */     } 
/*      */     
/*  545 */     this.tickStartTimeNanos = Util.getMeasuringTimeNano() + PREPARE_START_REGION_TICK_DELAY_NANOS;
/*  546 */     runTasksTillTickEnd();
/*      */     
/*  548 */     for (ServerWorld serverWorld2 : this.worlds.values()) {
/*  549 */       ChunkTicketManager chunkTicketManager = (ChunkTicketManager)serverWorld2.getPersistentStateManager().get(ChunkTicketManager.STATE_TYPE);
/*  550 */       if (chunkTicketManager != null) {
/*  551 */         chunkTicketManager.promoteToRealTickets();
/*      */       }
/*      */     } 
/*      */     
/*  555 */     this.tickStartTimeNanos = Util.getMeasuringTimeNano() + PREPARE_START_REGION_TICK_DELAY_NANOS;
/*  556 */     runTasksTillTickEnd();
/*  557 */     worldGenerationProgressListener.stop();
/*  558 */     updateMobSpawnOptions();
/*      */   }
/*      */   
/*      */   public GameMode getDefaultGameMode() {
/*  562 */     return this.saveProperties.getGameMode();
/*      */   }
/*      */   
/*      */   public boolean isHardcore() {
/*  566 */     return this.saveProperties.isHardcore();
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
/*      */   public boolean save(boolean suppressLogs, boolean flush, boolean force) {
/*  586 */     boolean bl = false;
/*      */     
/*  588 */     for (ServerWorld serverWorld : getWorlds()) {
/*  589 */       if (!suppressLogs) {
/*  590 */         LOGGER.info("Saving chunks for level '{}'/{}", serverWorld, serverWorld.getRegistryKey().getValue());
/*      */       }
/*      */       
/*  593 */       serverWorld.save(null, flush, (serverWorld.savingDisabled && !force));
/*  594 */       bl = true;
/*      */     } 
/*      */     
/*  597 */     ServerWorld serverWorld2 = getOverworld();
/*  598 */     ServerWorldProperties serverWorldProperties = this.saveProperties.getMainWorldProperties();
/*  599 */     serverWorldProperties.setWorldBorder(serverWorld2.getWorldBorder().write());
/*  600 */     this.saveProperties.setCustomBossEvents(getBossBarManager().toNbt((RegistryWrapper.WrapperLookup)getRegistryManager()));
/*  601 */     this.session.backupLevelDataFile((DynamicRegistryManager)getRegistryManager(), this.saveProperties, getPlayerManager().getUserData());
/*  602 */     if (flush) {
/*  603 */       for (ServerWorld serverWorld3 : getWorlds()) {
/*  604 */         LOGGER.info("ThreadedAnvilChunkStorage ({}): All chunks are saved", (serverWorld3.getChunkManager()).chunkLoadingManager.getSaveDir());
/*      */       }
/*      */       
/*  607 */       LOGGER.info("ThreadedAnvilChunkStorage: All dimensions are saved");
/*      */     } 
/*      */     
/*  610 */     return bl;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean saveAll(boolean suppressLogs, boolean flush, boolean force) {
/*      */     try {
/*  616 */       this.saving = true;
/*  617 */       getPlayerManager().saveAllPlayerData();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  623 */       return save(suppressLogs, flush, force);
/*      */     } finally {
/*      */       this.saving = false;
/*      */     } 
/*      */   } public void close() {
/*  628 */     shutdown();
/*      */   }
/*      */   
/*      */   public void shutdown() {
/*  632 */     if (this.recorder.isActive()) {
/*  633 */       forceStopRecorder();
/*      */     }
/*      */     
/*  636 */     LOGGER.info("Stopping server");
/*  637 */     getNetworkIo().stop();
/*  638 */     this.saving = true;
/*  639 */     if (this.playerManager != null) {
/*  640 */       LOGGER.info("Saving players");
/*  641 */       this.playerManager.saveAllPlayerData();
/*  642 */       this.playerManager.disconnectAllPlayers();
/*      */     } 
/*      */     
/*  645 */     LOGGER.info("Saving worlds");
/*      */     
/*  647 */     for (ServerWorld serverWorld : getWorlds()) {
/*  648 */       if (serverWorld != null) {
/*  649 */         serverWorld.savingDisabled = false;
/*      */       }
/*      */     } 
/*      */     
/*  653 */     while (this.worlds.values().stream().anyMatch(world -> (world.getChunkManager()).chunkLoadingManager.shouldDelayShutdown())) {
/*  654 */       this.tickStartTimeNanos = Util.getMeasuringTimeNano() + TimeHelper.MILLI_IN_NANOS;
/*      */       
/*  656 */       for (ServerWorld serverWorld : getWorlds()) {
/*  657 */         serverWorld.getChunkManager().shutdown();
/*  658 */         serverWorld.getChunkManager().tick(() -> true, false);
/*      */       } 
/*      */       
/*  661 */       runTasksTillTickEnd();
/*      */     } 
/*      */     
/*  664 */     save(false, true, false);
/*      */     
/*  666 */     for (ServerWorld serverWorld : getWorlds()) {
/*  667 */       if (serverWorld != null) {
/*      */         try {
/*  669 */           serverWorld.close();
/*  670 */         } catch (IOException iOException) {
/*  671 */           LOGGER.error("Exception closing the level", iOException);
/*      */         } 
/*      */       }
/*      */     } 
/*      */     
/*  676 */     this.saving = false;
/*  677 */     this.resourceManagerHolder.close();
/*      */     
/*      */     try {
/*  680 */       this.session.close();
/*  681 */     } catch (IOException iOException2) {
/*  682 */       LOGGER.error("Failed to unlock level {}", this.session.getDirectoryName(), iOException2);
/*      */     } 
/*      */   }
/*      */   
/*      */   public String getServerIp() {
/*  687 */     return this.serverIp;
/*      */   }
/*      */   
/*      */   public void setServerIp(String serverIp) {
/*  691 */     this.serverIp = serverIp;
/*      */   }
/*      */   
/*      */   public boolean isRunning() {
/*  695 */     return this.running;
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
/*      */   public void stop(boolean waitForShutdown) {
/*  708 */     this.running = false;
/*  709 */     if (waitForShutdown) {
/*      */       try {
/*  711 */         this.serverThread.join();
/*  712 */       } catch (InterruptedException interruptedException) {
/*  713 */         LOGGER.error("Error while shutting down", interruptedException);
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   protected void runServer() {
/*      */     try {
/*  720 */       if (setupServer())
/*      */       
/*      */       { 
/*      */         
/*  724 */         this.tickStartTimeNanos = Util.getMeasuringTimeNano();
/*  725 */         this.favicon = loadFavicon().orElse(null);
/*  726 */         this.metadata = createMetadata();
/*      */         
/*  728 */         while (this.running)
/*      */         { long l;
/*  730 */           if (!isPaused() && this.tickManager.isSprinting() && this.tickManager.sprint()) {
/*  731 */             l = 0L;
/*  732 */             this.tickStartTimeNanos = Util.getMeasuringTimeNano();
/*  733 */             this.lastOverloadWarningNanos = this.tickStartTimeNanos;
/*      */           } else {
/*  735 */             l = this.tickManager.getNanosPerTick();
/*  736 */             long m = Util.getMeasuringTimeNano() - this.tickStartTimeNanos;
/*  737 */             if (m > OVERLOAD_THRESHOLD_NANOS + 20L * l && this.tickStartTimeNanos - this.lastOverloadWarningNanos >= OVERLOAD_WARNING_INTERVAL_NANOS + 100L * l) {
/*  738 */               long n = m / l;
/*  739 */               LOGGER.warn("Can't keep up! Is the server overloaded? Running {}ms or {} ticks behind", Long.valueOf(m / TimeHelper.MILLI_IN_NANOS), Long.valueOf(n));
/*  740 */               this.tickStartTimeNanos += n * l;
/*  741 */               this.lastOverloadWarningNanos = this.tickStartTimeNanos;
/*      */             } 
/*      */           } 
/*      */           
/*  745 */           boolean bl = (l == 0L);
/*  746 */           if (this.needsDebugSetup) {
/*  747 */             this.needsDebugSetup = false;
/*  748 */             this.debugStart = new DebugStart(Util.getMeasuringTimeNano(), this.ticks);
/*      */           } 
/*      */           
/*  751 */           this.tickStartTimeNanos += l;
/*      */           
/*  753 */           try { Profilers.Scoped scoped = Profilers.using(startTickMetrics()); 
/*  754 */             try { Profiler profiler = Profilers.get();
/*  755 */               profiler.push("tick");
/*  756 */               this.discontinuousFrame.start();
/*  757 */               tick(bl ? (() -> false) : this::shouldKeepTicking);
/*  758 */               this.discontinuousFrame.end();
/*  759 */               profiler.swap("nextTickWait");
/*  760 */               this.hasJustExecutedTask = true;
/*  761 */               this.tickEndTimeNanos = Math.max(Util.getMeasuringTimeNano() + l, this.tickStartTimeNanos);
/*  762 */               startTaskPerformanceLog();
/*  763 */               runTasksTillTickEnd();
/*  764 */               pushPerformanceLogs();
/*  765 */               if (bl) {
/*  766 */                 this.tickManager.updateSprintTime();
/*      */               }
/*      */               
/*  769 */               profiler.pop();
/*  770 */               pushFullTickLog(); if (scoped != null) scoped.close();  } catch (Throwable throwable) { if (scoped != null)
/*      */                 try { scoped.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  }
/*  772 */           finally { endTickMetrics(); }
/*      */ 
/*      */           
/*  775 */           this.loading = true;
/*  776 */           FlightProfiler.INSTANCE.onTick(this.averageTickTime); }  } else { throw new IllegalStateException("Failed to initialize server"); }
/*      */     
/*  778 */     } catch (Throwable throwable) {
/*  779 */       LOGGER.error("Encountered an unexpected exception", throwable);
/*  780 */       CrashReport crashReport = createCrashReport(throwable);
/*  781 */       addSystemDetails(crashReport.getSystemDetailsSection());
/*  782 */       Path path = getRunDirectory().resolve("crash-reports").resolve("crash-" + Util.getFormattedCurrentTime() + "-server.txt");
/*  783 */       if (crashReport.writeToFile(path, ReportType.MINECRAFT_CRASH_REPORT)) {
/*  784 */         LOGGER.error("This crash report has been saved to: {}", path.toAbsolutePath());
/*      */       } else {
/*  786 */         LOGGER.error("We were unable to save this crash report to disk.");
/*      */       } 
/*      */       
/*  789 */       setCrashReport(crashReport);
/*      */     } finally {
/*      */       try {
/*  792 */         this.stopped = true;
/*  793 */         shutdown();
/*  794 */       } catch (Throwable throwable2) {
/*  795 */         LOGGER.error("Exception stopping the server", throwable2);
/*      */       } finally {
/*  797 */         if (this.apiServices.userCache() != null) {
/*  798 */           this.apiServices.userCache().clearExecutor();
/*      */         }
/*      */         
/*  801 */         exit();
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   private void pushFullTickLog() {
/*  807 */     long l = Util.getMeasuringTimeNano();
/*  808 */     if (shouldPushTickTimeLog()) {
/*  809 */       getDebugSampleLog().push(l - this.lastFullTickLogTime);
/*      */     }
/*      */     
/*  812 */     this.lastFullTickLogTime = l;
/*      */   }
/*      */   
/*      */   private void startTaskPerformanceLog() {
/*  816 */     if (shouldPushTickTimeLog()) {
/*  817 */       this.tasksStartTime = Util.getMeasuringTimeNano();
/*  818 */       this.waitTime = 0L;
/*      */     } 
/*      */   }
/*      */   
/*      */   private void pushPerformanceLogs() {
/*  823 */     if (shouldPushTickTimeLog()) {
/*  824 */       DebugSampleLog debugSampleLog = getDebugSampleLog();
/*  825 */       debugSampleLog.push(Util.getMeasuringTimeNano() - this.tasksStartTime - this.waitTime, ServerTickType.SCHEDULED_TASKS.ordinal());
/*  826 */       debugSampleLog.push(this.waitTime, ServerTickType.IDLE.ordinal());
/*      */     } 
/*      */   }
/*      */   private static CrashReport createCrashReport(Throwable throwable) {
/*      */     CrashReport crashReport;
/*  831 */     CrashException crashException = null;
/*      */     
/*  833 */     for (Throwable throwable2 = throwable; throwable2 != null; throwable2 = throwable2.getCause()) {
/*  834 */       if (throwable2 instanceof CrashException) { CrashException crashException2 = (CrashException)throwable2;
/*  835 */         crashException = crashException2; }
/*      */     
/*      */     } 
/*      */ 
/*      */     
/*  840 */     if (crashException != null) {
/*  841 */       crashReport = crashException.getReport();
/*  842 */       if (crashException != throwable) {
/*  843 */         crashReport.addElement("Wrapped in").add("Wrapping exception", throwable);
/*      */       }
/*      */     } else {
/*  846 */       crashReport = new CrashReport("Exception in server tick loop", throwable);
/*      */     } 
/*      */     
/*  849 */     return crashReport;
/*      */   }
/*      */   
/*      */   private boolean shouldKeepTicking() {
/*  853 */     return (hasRunningTasks() || Util.getMeasuringTimeNano() < (this.hasJustExecutedTask ? this.tickEndTimeNanos : this.tickStartTimeNanos));
/*      */   }
/*      */   
/*      */   public static boolean checkWorldGenException() {
/*  857 */     RuntimeException runtimeException = WORLD_GEN_EXCEPTION.get();
/*  858 */     if (runtimeException != null) {
/*  859 */       throw runtimeException;
/*      */     }
/*  861 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public static void setWorldGenException(RuntimeException exception) {
/*  866 */     WORLD_GEN_EXCEPTION.compareAndSet(null, exception);
/*      */   }
/*      */ 
/*      */   
/*      */   public void runTasks(BooleanSupplier stopCondition) {
/*  871 */     super.runTasks(() -> (checkWorldGenException() && booleanSupplier.getAsBoolean()));
/*      */   }
/*      */   
/*      */   protected void runTasksTillTickEnd() {
/*  875 */     runTasks();
/*  876 */     this.waitingForNextTick = true;
/*      */     
/*      */     try {
/*  879 */       runTasks(() -> !shouldKeepTicking());
/*      */     } finally {
/*  881 */       this.waitingForNextTick = false;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void waitForTasks() {
/*  887 */     boolean bl = shouldPushTickTimeLog();
/*  888 */     long l = bl ? Util.getMeasuringTimeNano() : 0L;
/*  889 */     long m = this.waitingForNextTick ? (this.tickStartTimeNanos - Util.getMeasuringTimeNano()) : 100000L;
/*  890 */     LockSupport.parkNanos("waiting for tasks", m);
/*  891 */     if (bl) {
/*  892 */       this.waitTime += Util.getMeasuringTimeNano() - l;
/*      */     }
/*      */   }
/*      */   
/*      */   public ServerTask createTask(Runnable runnable) {
/*  897 */     return new ServerTask(this.ticks, runnable);
/*      */   }
/*      */   
/*      */   protected boolean canExecute(ServerTask serverTask) {
/*  901 */     return (serverTask.getCreationTicks() + 3 < this.ticks || shouldKeepTicking());
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean runTask() {
/*  906 */     boolean bl = runOneTask();
/*  907 */     this.hasJustExecutedTask = bl;
/*  908 */     return bl;
/*      */   }
/*      */   
/*      */   private boolean runOneTask() {
/*  912 */     if (super.runTask()) {
/*  913 */       return true;
/*      */     }
/*  915 */     if (this.tickManager.isSprinting() || shouldKeepTicking()) {
/*  916 */       for (ServerWorld serverWorld : getWorlds()) {
/*  917 */         if (serverWorld.getChunkManager().executeQueuedTasks()) {
/*  918 */           return true;
/*      */         }
/*      */       } 
/*      */     }
/*      */     
/*  923 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void executeTask(ServerTask serverTask) {
/*  928 */     Profilers.get().visit("runTask");
/*  929 */     super.executeTask(serverTask);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private Optional<ServerMetadata.Favicon> loadFavicon() {
/*  935 */     Optional<Path> optional = Optional.<Path>of(getPath("server-icon.png")).filter(path -> Files.isRegularFile(path, new java.nio.file.LinkOption[0])).or(() -> this.session.getIconFile().filter(()));
/*  936 */     return optional.flatMap(path -> {
/*      */           try {
/*      */             BufferedImage bufferedImage = ImageIO.read(path.toFile());
/*      */             Preconditions.checkState((bufferedImage.getWidth() == 64), "Must be 64 pixels wide");
/*      */             Preconditions.checkState((bufferedImage.getHeight() == 64), "Must be 64 pixels high");
/*      */             ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
/*      */             ImageIO.write(bufferedImage, "PNG", byteArrayOutputStream);
/*      */             return Optional.of(new ServerMetadata.Favicon(byteArrayOutputStream.toByteArray()));
/*  944 */           } catch (Exception exception) {
/*      */             LOGGER.error("Couldn't load server icon", exception);
/*      */             return Optional.empty();
/*      */           } 
/*      */         });
/*      */   }
/*      */   
/*      */   public Optional<Path> getIconFile() {
/*  952 */     return this.session.getIconFile();
/*      */   }
/*      */   
/*      */   public Path getRunDirectory() {
/*  956 */     return Path.of("", new String[0]);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setCrashReport(CrashReport report) {}
/*      */ 
/*      */   
/*      */   public void exit() {}
/*      */   
/*      */   public boolean isPaused() {
/*  966 */     return false;
/*      */   }
/*      */   
/*      */   public void tick(BooleanSupplier shouldKeepTicking) {
/*  970 */     long l = Util.getMeasuringTimeNano();
/*  971 */     int i = getPauseWhenEmptySeconds() * 20;
/*  972 */     if (i > 0) {
/*  973 */       if (this.playerManager.getCurrentPlayerCount() == 0 && !this.tickManager.isSprinting()) {
/*  974 */         this.idleTickCount++;
/*      */       } else {
/*  976 */         this.idleTickCount = 0;
/*      */       } 
/*      */       
/*  979 */       if (this.idleTickCount >= i) {
/*  980 */         if (this.idleTickCount == i) {
/*  981 */           LOGGER.info("Server empty for {} seconds, pausing", Integer.valueOf(getPauseWhenEmptySeconds()));
/*  982 */           runAutosave();
/*      */         } 
/*      */         
/*  985 */         tickNetworkIo();
/*      */         
/*      */         return;
/*      */       } 
/*      */     } 
/*  990 */     this.ticks++;
/*  991 */     this.tickManager.step();
/*  992 */     tickWorlds(shouldKeepTicking);
/*  993 */     if (l - this.lastPlayerSampleUpdate >= PLAYER_SAMPLE_UPDATE_INTERVAL_NANOS) {
/*  994 */       this.lastPlayerSampleUpdate = l;
/*  995 */       this.metadata = createMetadata();
/*      */     } 
/*      */     
/*  998 */     this.ticksUntilAutosave--;
/*  999 */     if (this.ticksUntilAutosave <= 0) {
/* 1000 */       runAutosave();
/*      */     }
/*      */     
/* 1003 */     Profiler profiler = Profilers.get();
/* 1004 */     profiler.push("tallying");
/* 1005 */     long m = Util.getMeasuringTimeNano() - l;
/* 1006 */     int j = this.ticks % 100;
/* 1007 */     this.recentTickTimesNanos -= this.tickTimes[j];
/* 1008 */     this.recentTickTimesNanos += m;
/* 1009 */     this.tickTimes[j] = m;
/* 1010 */     this.averageTickTime = this.averageTickTime * 0.8F + (float)m / (float)TimeHelper.MILLI_IN_NANOS * 0.19999999F;
/* 1011 */     pushTickLog(l);
/* 1012 */     profiler.pop();
/*      */   }
/*      */   
/*      */   private void runAutosave() {
/* 1016 */     this.ticksUntilAutosave = getAutosaveInterval();
/* 1017 */     LOGGER.debug("Autosave started");
/* 1018 */     Profiler profiler = Profilers.get();
/* 1019 */     profiler.push("save");
/* 1020 */     saveAll(true, false, false);
/* 1021 */     profiler.pop();
/* 1022 */     LOGGER.debug("Autosave finished");
/*      */   }
/*      */   
/*      */   private void pushTickLog(long tickStartTime) {
/* 1026 */     if (shouldPushTickTimeLog()) {
/* 1027 */       getDebugSampleLog().push(Util.getMeasuringTimeNano() - tickStartTime, ServerTickType.TICK_SERVER_METHOD.ordinal());
/*      */     }
/*      */   }
/*      */   
/*      */   private int getAutosaveInterval() {
/*      */     float f;
/* 1033 */     if (this.tickManager.isSprinting()) {
/* 1034 */       long l = getAverageNanosPerTick() + 1L;
/* 1035 */       f = (float)TimeHelper.SECOND_IN_NANOS / (float)l;
/*      */     } else {
/* 1037 */       f = this.tickManager.getTickRate();
/*      */     } 
/*      */     
/* 1040 */     int i = 300;
/* 1041 */     return Math.max(100, (int)(f * 300.0F));
/*      */   }
/*      */   
/*      */   public void updateAutosaveTicks() {
/* 1045 */     int i = getAutosaveInterval();
/* 1046 */     if (i < this.ticksUntilAutosave) {
/* 1047 */       this.ticksUntilAutosave = i;
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private ServerMetadata createMetadata() {
/* 1056 */     ServerMetadata.Players players = createMetadataPlayers();
/* 1057 */     return new ServerMetadata(
/* 1058 */         Text.of(this.motd), Optional.of(players), Optional.of(ServerMetadata.Version.create()), Optional.ofNullable(this.favicon), shouldEnforceSecureProfile());
/*      */   }
/*      */ 
/*      */   
/*      */   private ServerMetadata.Players createMetadataPlayers() {
/* 1063 */     List<ServerPlayerEntity> list = this.playerManager.getPlayerList();
/* 1064 */     int i = getMaxPlayerCount();
/* 1065 */     if (hideOnlinePlayers()) {
/* 1066 */       return new ServerMetadata.Players(i, list.size(), List.of());
/*      */     }
/* 1068 */     int j = Math.min(list.size(), 12);
/* 1069 */     ObjectArrayList<GameProfile> objectArrayList = new ObjectArrayList(j);
/* 1070 */     int k = MathHelper.nextInt(this.random, 0, list.size() - j);
/*      */     
/* 1072 */     for (int l = 0; l < j; l++) {
/* 1073 */       ServerPlayerEntity serverPlayerEntity = list.get(k + l);
/* 1074 */       objectArrayList.add(serverPlayerEntity.allowsServerListing() ? serverPlayerEntity.getGameProfile() : ANONYMOUS_PLAYER_PROFILE);
/*      */     } 
/*      */     
/* 1077 */     Util.shuffle((List)objectArrayList, this.random);
/* 1078 */     return new ServerMetadata.Players(i, list.size(), (List<GameProfile>)objectArrayList);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void tickWorlds(BooleanSupplier shouldKeepTicking) {
/* 1083 */     Profiler profiler = Profilers.get();
/* 1084 */     getPlayerManager().getPlayerList().forEach(player -> player.networkHandler.disableFlush());
/* 1085 */     profiler.push("commandFunctions");
/* 1086 */     getCommandFunctionManager().tick();
/* 1087 */     profiler.swap("levels");
/*      */     
/* 1089 */     for (ServerWorld serverWorld : getWorlds()) {
/* 1090 */       profiler.push(() -> String.valueOf(serverWorld) + " " + String.valueOf(serverWorld));
/* 1091 */       if (this.ticks % 20 == 0) {
/* 1092 */         profiler.push("timeSync");
/* 1093 */         sendTimeUpdatePackets(serverWorld);
/* 1094 */         profiler.pop();
/*      */       } 
/*      */       
/* 1097 */       profiler.push("tick");
/*      */       
/*      */       try {
/* 1100 */         serverWorld.tick(shouldKeepTicking);
/* 1101 */       } catch (Throwable throwable) {
/* 1102 */         CrashReport crashReport = CrashReport.create(throwable, "Exception ticking world");
/* 1103 */         serverWorld.addDetailsToCrashReport(crashReport);
/* 1104 */         throw new CrashException(crashReport);
/*      */       } 
/*      */       
/* 1107 */       profiler.pop();
/* 1108 */       profiler.pop();
/*      */     } 
/*      */     
/* 1111 */     profiler.swap("connection");
/* 1112 */     tickNetworkIo();
/* 1113 */     profiler.swap("players");
/* 1114 */     this.playerManager.updatePlayerLatency();
/* 1115 */     if (this.tickManager.shouldTick()) {
/* 1116 */       TestManager.INSTANCE.tick();
/*      */     }
/*      */     
/* 1119 */     profiler.swap("server gui refresh");
/*      */     
/* 1121 */     for (int i = 0; i < this.serverGuiTickables.size(); i++) {
/* 1122 */       ((Runnable)this.serverGuiTickables.get(i)).run();
/*      */     }
/*      */     
/* 1125 */     profiler.swap("send chunks");
/*      */     
/* 1127 */     for (ServerPlayerEntity serverPlayerEntity : this.playerManager.getPlayerList()) {
/* 1128 */       serverPlayerEntity.networkHandler.chunkDataSender.sendChunkBatches(serverPlayerEntity);
/* 1129 */       serverPlayerEntity.networkHandler.enableFlush();
/*      */     } 
/*      */     
/* 1132 */     profiler.pop();
/*      */   }
/*      */   
/*      */   public void tickNetworkIo() {
/* 1136 */     getNetworkIo().tick();
/*      */   }
/*      */   
/*      */   private void sendTimeUpdatePackets(ServerWorld world) {
/* 1140 */     this.playerManager.sendToDimension((Packet<?>)new WorldTimeUpdateS2CPacket(world.getTime(), world.getTimeOfDay(), world.getGameRules().getBoolean(GameRules.DO_DAYLIGHT_CYCLE)), world.getRegistryKey());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void sendTimeUpdatePackets() {
/* 1147 */     Profiler profiler = Profilers.get();
/* 1148 */     profiler.push("timeSync");
/*      */     
/* 1150 */     for (ServerWorld serverWorld : getWorlds()) {
/* 1151 */       sendTimeUpdatePackets(serverWorld);
/*      */     }
/*      */     
/* 1154 */     profiler.pop();
/*      */   }
/*      */   
/*      */   public boolean isWorldAllowed(World world) {
/* 1158 */     return true;
/*      */   }
/*      */   
/*      */   public void addServerGuiTickable(Runnable tickable) {
/* 1162 */     this.serverGuiTickables.add(tickable);
/*      */   }
/*      */   
/*      */   protected void setServerId(String serverId) {
/* 1166 */     this.serverId = serverId;
/*      */   }
/*      */   
/*      */   public boolean isStopping() {
/* 1170 */     return !this.serverThread.isAlive();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Path getPath(String path) {
/* 1177 */     return getRunDirectory().resolve(path);
/*      */   }
/*      */   
/*      */   public final ServerWorld getOverworld() {
/* 1181 */     return this.worlds.get(World.OVERWORLD);
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public ServerWorld getWorld(RegistryKey<World> key) {
/* 1186 */     return this.worlds.get(key);
/*      */   }
/*      */   
/*      */   public Set<RegistryKey<World>> getWorldRegistryKeys() {
/* 1190 */     return this.worlds.keySet();
/*      */   }
/*      */   
/*      */   public Iterable<ServerWorld> getWorlds() {
/* 1194 */     return this.worlds.values();
/*      */   }
/*      */ 
/*      */   
/*      */   public String getVersion() {
/* 1199 */     return SharedConstants.getGameVersion().name();
/*      */   }
/*      */ 
/*      */   
/*      */   public int getCurrentPlayerCount() {
/* 1204 */     return this.playerManager.getCurrentPlayerCount();
/*      */   }
/*      */ 
/*      */   
/*      */   public int getMaxPlayerCount() {
/* 1209 */     return this.playerManager.getMaxPlayerCount();
/*      */   }
/*      */   
/*      */   public String[] getPlayerNames() {
/* 1213 */     return this.playerManager.getPlayerNames();
/*      */   }
/*      */   
/*      */   @DontObfuscate
/*      */   public String getServerModName() {
/* 1218 */     return "vanilla";
/*      */   }
/*      */   
/*      */   public SystemDetails addSystemDetails(SystemDetails details) {
/* 1222 */     details.addSection("Server Running", () -> Boolean.toString(this.running));
/* 1223 */     if (this.playerManager != null)
/*      */     {
/*      */       
/* 1226 */       details.addSection("Player Count", () -> "" + this.playerManager.getCurrentPlayerCount() + " / " + this.playerManager.getCurrentPlayerCount() + "; " + this.playerManager.getMaxPlayerCount());
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1234 */     details.addSection("Active Data Packs", () -> ResourcePackManager.listPacks(this.dataPackManager.getEnabledProfiles()));
/* 1235 */     details.addSection("Available Data Packs", () -> ResourcePackManager.listPacks(this.dataPackManager.getProfiles()));
/* 1236 */     details.addSection("Enabled Feature Flags", () -> (String)FeatureFlags.FEATURE_MANAGER.toId(this.saveProperties.getEnabledFeatures()).stream().map(Identifier::toString).collect(Collectors.joining(", ")));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1244 */     details.addSection("World Generation", () -> this.saveProperties.getLifecycle().toString());
/* 1245 */     details.addSection("World Seed", () -> String.valueOf(this.saveProperties.getGeneratorOptions().getSeed()));
/* 1246 */     Objects.requireNonNull(this.suppressedExceptionsTracker); details.addSection("Suppressed Exceptions", this.suppressedExceptionsTracker::collect);
/* 1247 */     if (this.serverId != null) {
/* 1248 */       details.addSection("Server Id", () -> this.serverId);
/*      */     }
/*      */     
/* 1251 */     return addExtraSystemDetails(details);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public ModStatus getModStatus() {
/* 1257 */     return ModStatus.check("vanilla", this::getServerModName, "Server", MinecraftServer.class);
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendMessage(Text message) {
/* 1262 */     LOGGER.info(message.getString());
/*      */   }
/*      */   
/*      */   public KeyPair getKeyPair() {
/* 1266 */     return this.keyPair;
/*      */   }
/*      */   
/*      */   public int getServerPort() {
/* 1270 */     return this.serverPort;
/*      */   }
/*      */   
/*      */   public void setServerPort(int serverPort) {
/* 1274 */     this.serverPort = serverPort;
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public GameProfile getHostProfile() {
/* 1279 */     return this.hostProfile;
/*      */   }
/*      */   
/*      */   public void setHostProfile(@Nullable GameProfile hostProfile) {
/* 1283 */     this.hostProfile = hostProfile;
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
/*      */   public boolean isSingleplayer() {
/* 1302 */     return (this.hostProfile != null);
/*      */   }
/*      */   
/*      */   protected void generateKeyPair() {
/* 1306 */     LOGGER.info("Generating keypair");
/*      */     
/*      */     try {
/* 1309 */       this.keyPair = NetworkEncryptionUtils.generateServerKeyPair();
/* 1310 */     } catch (NetworkEncryptionException networkEncryptionException) {
/* 1311 */       throw new IllegalStateException("Failed to generate key pair", networkEncryptionException);
/*      */     } 
/*      */   }
/*      */   
/*      */   public void setDifficulty(Difficulty difficulty, boolean forceUpdate) {
/* 1316 */     if (!forceUpdate && this.saveProperties.isDifficultyLocked())
/* 1317 */       return;  this.saveProperties.setDifficulty(this.saveProperties.isHardcore() ? Difficulty.HARD : difficulty);
/* 1318 */     updateMobSpawnOptions();
/* 1319 */     getPlayerManager().getPlayerList().forEach(this::sendDifficulty);
/*      */   }
/*      */ 
/*      */   
/*      */   public int adjustTrackingDistance(int initialDistance) {
/* 1324 */     return initialDistance;
/*      */   }
/*      */   
/*      */   private void updateMobSpawnOptions() {
/* 1328 */     for (ServerWorld serverWorld : getWorlds()) {
/* 1329 */       serverWorld.setMobSpawnOptions(isMonsterSpawningEnabled());
/*      */     }
/*      */   }
/*      */   
/*      */   public void setDifficultyLocked(boolean locked) {
/* 1334 */     this.saveProperties.setDifficultyLocked(locked);
/* 1335 */     getPlayerManager().getPlayerList().forEach(this::sendDifficulty);
/*      */   }
/*      */   
/*      */   private void sendDifficulty(ServerPlayerEntity player) {
/* 1339 */     WorldProperties worldProperties = player.getWorld().getLevelProperties();
/* 1340 */     player.networkHandler.sendPacket((Packet)new DifficultyS2CPacket(worldProperties.getDifficulty(), worldProperties.isDifficultyLocked()));
/*      */   }
/*      */   
/*      */   public boolean isMonsterSpawningEnabled() {
/* 1344 */     return (this.saveProperties.getDifficulty() != Difficulty.PEACEFUL);
/*      */   }
/*      */   
/*      */   public boolean isDemo() {
/* 1348 */     return this.demo;
/*      */   }
/*      */   
/*      */   public void setDemo(boolean demo) {
/* 1352 */     this.demo = demo;
/*      */   }
/*      */   
/*      */   public Optional<ServerResourcePackProperties> getResourcePackProperties() {
/* 1356 */     return Optional.empty();
/*      */   }
/*      */   
/*      */   public boolean requireResourcePack() {
/* 1360 */     return getResourcePackProperties().filter(ServerResourcePackProperties::isRequired).isPresent();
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
/*      */   public boolean isOnlineMode() {
/* 1382 */     return this.onlineMode;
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
/*      */   public void setOnlineMode(boolean onlineMode) {
/* 1396 */     this.onlineMode = onlineMode;
/*      */   }
/*      */   
/*      */   public boolean shouldPreventProxyConnections() {
/* 1400 */     return this.preventProxyConnections;
/*      */   }
/*      */   
/*      */   public void setPreventProxyConnections(boolean preventProxyConnections) {
/* 1404 */     this.preventProxyConnections = preventProxyConnections;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isPvpEnabled() {
/* 1410 */     return this.pvpEnabled;
/*      */   }
/*      */   
/*      */   public void setPvpEnabled(boolean pvpEnabled) {
/* 1414 */     this.pvpEnabled = pvpEnabled;
/*      */   }
/*      */   
/*      */   public boolean isFlightEnabled() {
/* 1418 */     return this.flightEnabled;
/*      */   }
/*      */   
/*      */   public void setFlightEnabled(boolean flightEnabled) {
/* 1422 */     this.flightEnabled = flightEnabled;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getServerMotd() {
/* 1432 */     return this.motd;
/*      */   }
/*      */   
/*      */   public void setMotd(String motd) {
/* 1436 */     this.motd = motd;
/*      */   }
/*      */   
/*      */   public boolean isStopped() {
/* 1440 */     return this.stopped;
/*      */   }
/*      */   
/*      */   public PlayerManager getPlayerManager() {
/* 1444 */     return this.playerManager;
/*      */   }
/*      */   
/*      */   public void setPlayerManager(PlayerManager playerManager) {
/* 1448 */     this.playerManager = playerManager;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setDefaultGameMode(GameMode gameMode) {
/* 1454 */     this.saveProperties.setGameMode(gameMode);
/*      */   }
/*      */   
/*      */   public ServerNetworkIo getNetworkIo() {
/* 1458 */     return this.networkIo;
/*      */   }
/*      */   
/*      */   public boolean isLoading() {
/* 1462 */     return this.loading;
/*      */   }
/*      */   
/*      */   public boolean hasGui() {
/* 1466 */     return false;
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
/*      */   public boolean openToLan(@Nullable GameMode gameMode, boolean cheatsAllowed, int port) {
/* 1480 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getTicks() {
/* 1487 */     return this.ticks;
/*      */   }
/*      */   
/*      */   public int getSpawnProtectionRadius() {
/* 1491 */     return 16;
/*      */   }
/*      */   
/*      */   public boolean isSpawnProtected(ServerWorld world, BlockPos pos, PlayerEntity player) {
/* 1495 */     return false;
/*      */   }
/*      */   
/*      */   public boolean acceptsStatusQuery() {
/* 1499 */     return true;
/*      */   }
/*      */   
/*      */   public boolean hideOnlinePlayers() {
/* 1503 */     return false;
/*      */   }
/*      */   
/*      */   public Proxy getProxy() {
/* 1507 */     return this.proxy;
/*      */   }
/*      */   
/*      */   public int getPlayerIdleTimeout() {
/* 1511 */     return this.playerIdleTimeout;
/*      */   }
/*      */   
/*      */   public void setPlayerIdleTimeout(int playerIdleTimeout) {
/* 1515 */     this.playerIdleTimeout = playerIdleTimeout;
/*      */   }
/*      */   
/*      */   public MinecraftSessionService getSessionService() {
/* 1519 */     return this.apiServices.sessionService();
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public SignatureVerifier getServicesSignatureVerifier() {
/* 1524 */     return this.apiServices.serviceSignatureVerifier();
/*      */   }
/*      */   
/*      */   public GameProfileRepository getGameProfileRepo() {
/* 1528 */     return this.apiServices.profileRepository();
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public UserCache getUserCache() {
/* 1533 */     return this.apiServices.userCache();
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public ServerMetadata getServerMetadata() {
/* 1538 */     return this.metadata;
/*      */   }
/*      */   
/*      */   public void forcePlayerSampleUpdate() {
/* 1542 */     this.lastPlayerSampleUpdate = 0L;
/*      */   }
/*      */   
/*      */   public int getMaxWorldBorderRadius() {
/* 1546 */     return 29999984;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean shouldExecuteAsync() {
/* 1551 */     return (super.shouldExecuteAsync() && !isStopped());
/*      */   }
/*      */ 
/*      */   
/*      */   public void executeSync(Runnable runnable) {
/* 1556 */     if (isStopped()) {
/* 1557 */       throw new RejectedExecutionException("Server already shutting down");
/*      */     }
/* 1559 */     super.executeSync(runnable);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Thread getThread() {
/* 1565 */     return this.serverThread;
/*      */   }
/*      */   
/*      */   public int getNetworkCompressionThreshold() {
/* 1569 */     return 256;
/*      */   }
/*      */   
/*      */   public boolean shouldEnforceSecureProfile() {
/* 1573 */     return false;
/*      */   }
/*      */   
/*      */   public long getTimeReference() {
/* 1577 */     return this.tickStartTimeNanos;
/*      */   }
/*      */   
/*      */   public DataFixer getDataFixer() {
/* 1581 */     return this.dataFixer;
/*      */   }
/*      */   
/*      */   public int getSpawnRadius(@Nullable ServerWorld world) {
/* 1585 */     return (world != null) ? world.getGameRules().getInt(GameRules.SPAWN_RADIUS) : 10;
/*      */   }
/*      */   
/*      */   public ServerAdvancementLoader getAdvancementLoader() {
/* 1589 */     return this.resourceManagerHolder.dataPackContents.getServerAdvancementLoader();
/*      */   }
/*      */   
/*      */   public CommandFunctionManager getCommandFunctionManager() {
/* 1593 */     return this.commandFunctionManager;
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
/*      */   public CompletableFuture<Void> reloadResources(Collection<String> dataPacks) {
/* 1634 */     CompletableFuture<Void> completableFuture = CompletableFuture.supplyAsync(() -> { Objects.requireNonNull(this.dataPackManager); return (Supplier)collection.stream().map(this.dataPackManager::getProfile).filter(Objects::nonNull).map(ResourcePackProfile::createResourcePack).collect(ImmutableList.toImmutableList()); }(Executor)this).thenCompose(resourcePacks -> { LifecycledResourceManagerImpl lifecycledResourceManagerImpl = new LifecycledResourceManagerImpl(ResourceType.SERVER_DATA, (List)resourcePacks); List<Registry.PendingTagLoad<?>> list = TagGroupLoader.startReload((ResourceManager)lifecycledResourceManagerImpl, (DynamicRegistryManager)this.combinedDynamicRegistries.getCombinedRegistryManager()); return DataPackContents.reload((ResourceManager)lifecycledResourceManagerImpl, this.combinedDynamicRegistries, list, this.saveProperties.getEnabledFeatures(), isDedicated() ? CommandManager.RegistrationEnvironment.DEDICATED : CommandManager.RegistrationEnvironment.INTEGRATED, getFunctionPermissionLevel(), this.workerExecutor, (Executor)this).whenComplete(()).thenApply(()); }).thenAcceptAsync(resourceManagerHolder -> {
/*      */           this.resourceManagerHolder.close();
/*      */           this.resourceManagerHolder = resourceManagerHolder;
/*      */           this.dataPackManager.setEnabledProfiles(collection);
/*      */           DataConfiguration dataConfiguration = new DataConfiguration(createDataPackSettings(this.dataPackManager, true), this.saveProperties.getEnabledFeatures());
/*      */           this.saveProperties.updateLevelInfo(dataConfiguration);
/*      */           this.resourceManagerHolder.dataPackContents.applyPendingTagLoads();
/*      */           this.resourceManagerHolder.dataPackContents.getRecipeManager().initialize(this.saveProperties.getEnabledFeatures());
/*      */           getPlayerManager().saveAllPlayerData();
/*      */           getPlayerManager().onDataPacksReloaded();
/*      */           this.commandFunctionManager.setFunctions(this.resourceManagerHolder.dataPackContents.getFunctionLoader());
/*      */           this.structureTemplateManager.setResourceManager((ResourceManager)this.resourceManagerHolder.resourceManager);
/*      */           this.fuelRegistry = FuelRegistry.createDefault((RegistryWrapper.WrapperLookup)this.combinedDynamicRegistries.getCombinedRegistryManager(), this.saveProperties.getEnabledFeatures());
/*      */         }(Executor)this);
/* 1648 */     if (isOnThread()) {
/* 1649 */       Objects.requireNonNull(completableFuture); runTasks(completableFuture::isDone);
/*      */     } 
/*      */     
/* 1652 */     return completableFuture;
/*      */   }
/*      */   
/*      */   public static DataConfiguration loadDataPacks(ResourcePackManager resourcePackManager, DataConfiguration dataConfiguration, boolean initMode, boolean safeMode) {
/* 1656 */     DataPackSettings dataPackSettings = dataConfiguration.dataPacks();
/* 1657 */     FeatureSet featureSet = initMode ? FeatureSet.empty() : dataConfiguration.enabledFeatures();
/* 1658 */     FeatureSet featureSet2 = initMode ? FeatureFlags.FEATURE_MANAGER.getFeatureSet() : dataConfiguration.enabledFeatures();
/* 1659 */     resourcePackManager.scanPacks();
/* 1660 */     if (safeMode) {
/* 1661 */       return loadDataPacks(resourcePackManager, List.of("vanilla"), featureSet, false);
/*      */     }
/* 1663 */     Set<String> set = Sets.newLinkedHashSet();
/*      */     
/* 1665 */     for (String string : dataPackSettings.getEnabled()) {
/* 1666 */       if (resourcePackManager.hasProfile(string)) {
/* 1667 */         set.add(string); continue;
/*      */       } 
/* 1669 */       LOGGER.warn("Missing data pack {}", string);
/*      */     } 
/*      */ 
/*      */     
/* 1673 */     for (ResourcePackProfile resourcePackProfile : resourcePackManager.getProfiles()) {
/* 1674 */       String string2 = resourcePackProfile.getId();
/* 1675 */       if (dataPackSettings.getDisabled().contains(string2))
/* 1676 */         continue;  FeatureSet featureSet3 = resourcePackProfile.getRequestedFeatures();
/* 1677 */       boolean bl = set.contains(string2);
/* 1678 */       if (!bl && resourcePackProfile.getSource().canBeEnabledLater()) {
/* 1679 */         if (featureSet3.isSubsetOf(featureSet2)) {
/* 1680 */           LOGGER.info("Found new data pack {}, loading it automatically", string2);
/* 1681 */           set.add(string2);
/*      */         } else {
/* 1683 */           LOGGER.info("Found new data pack {}, but can't load it due to missing features {}", string2, FeatureFlags.printMissingFlags(featureSet2, featureSet3));
/*      */         } 
/*      */       }
/*      */       
/* 1687 */       if (bl && !featureSet3.isSubsetOf(featureSet2)) {
/* 1688 */         LOGGER.warn("Pack {} requires features {} that are not enabled for this world, disabling pack.", string2, FeatureFlags.printMissingFlags(featureSet2, featureSet3));
/*      */ 
/*      */         
/* 1691 */         set.remove(string2);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1696 */     if (set.isEmpty()) {
/* 1697 */       LOGGER.info("No datapacks selected, forcing vanilla");
/* 1698 */       set.add("vanilla");
/*      */     } 
/*      */     
/* 1701 */     return loadDataPacks(resourcePackManager, set, featureSet, true);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static DataConfiguration loadDataPacks(ResourcePackManager resourcePackManager, Collection<String> enabledProfiles, FeatureSet enabledFeatures, boolean allowEnabling) {
/* 1708 */     resourcePackManager.setEnabledProfiles(enabledProfiles);
/* 1709 */     forceEnableRequestedFeatures(resourcePackManager, enabledFeatures);
/* 1710 */     DataPackSettings dataPackSettings = createDataPackSettings(resourcePackManager, allowEnabling);
/* 1711 */     FeatureSet featureSet = resourcePackManager.getRequestedFeatures().combine(enabledFeatures);
/* 1712 */     return new DataConfiguration(dataPackSettings, featureSet);
/*      */   }
/*      */   
/*      */   private static void forceEnableRequestedFeatures(ResourcePackManager resourcePackManager, FeatureSet enabledFeatures) {
/* 1716 */     FeatureSet featureSet = resourcePackManager.getRequestedFeatures();
/* 1717 */     FeatureSet featureSet2 = enabledFeatures.subtract(featureSet);
/* 1718 */     if (featureSet2.isEmpty())
/* 1719 */       return;  ObjectArraySet<String> objectArraySet = new ObjectArraySet(resourcePackManager.getEnabledIds());
/*      */     
/* 1721 */     for (ResourcePackProfile resourcePackProfile : resourcePackManager.getProfiles()) {
/* 1722 */       if (featureSet2.isEmpty()) {
/*      */         break;
/*      */       }
/*      */       
/* 1726 */       if (resourcePackProfile.getSource() != ResourcePackSource.FEATURE)
/* 1727 */         continue;  String string = resourcePackProfile.getId();
/* 1728 */       FeatureSet featureSet3 = resourcePackProfile.getRequestedFeatures();
/* 1729 */       if (!featureSet3.isEmpty() && featureSet3.intersects(featureSet2) && featureSet3.isSubsetOf(enabledFeatures)) {
/* 1730 */         if (!objectArraySet.add(string)) {
/* 1731 */           throw new IllegalStateException("Tried to force '" + string + "', but it was already enabled");
/*      */         }
/*      */         
/* 1734 */         LOGGER.info("Found feature pack ('{}') for requested feature, forcing to enabled", string);
/* 1735 */         featureSet2 = featureSet2.subtract(featureSet3);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1740 */     resourcePackManager.setEnabledProfiles((Collection)objectArraySet);
/*      */   }
/*      */ 
/*      */   
/*      */   private static DataPackSettings createDataPackSettings(ResourcePackManager dataPackManager, boolean allowEnabling) {
/* 1745 */     Collection<String> collection = dataPackManager.getEnabledIds();
/* 1746 */     ImmutableList immutableList = ImmutableList.copyOf(collection);
/* 1747 */     List<String> list2 = allowEnabling ? dataPackManager.getIds().stream().filter(name -> !collection.contains(name)).toList() : List.<String>of();
/* 1748 */     return new DataPackSettings((List)immutableList, list2);
/*      */   }
/*      */   
/*      */   public void kickNonWhitelistedPlayers(ServerCommandSource source) {
/* 1752 */     if (!isEnforceWhitelist())
/* 1753 */       return;  PlayerManager playerManager = source.getServer().getPlayerManager();
/* 1754 */     Whitelist whitelist = playerManager.getWhitelist();
/*      */     
/* 1756 */     List<ServerPlayerEntity> list = Lists.newArrayList(playerManager.getPlayerList()); for (ServerPlayerEntity serverPlayerEntity : list) {
/* 1757 */       if (!whitelist.isAllowed(serverPlayerEntity.getGameProfile())) {
/* 1758 */         serverPlayerEntity.networkHandler.disconnect((Text)Text.translatable("multiplayer.disconnect.not_whitelisted"));
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public ResourcePackManager getDataPackManager() {
/* 1765 */     return this.dataPackManager;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public CommandManager getCommandManager() {
/* 1773 */     return this.resourceManagerHolder.dataPackContents.getCommandManager();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ServerCommandSource getCommandSource() {
/* 1780 */     ServerWorld serverWorld = getOverworld();
/*      */     
/* 1782 */     return new ServerCommandSource(this, (serverWorld == null) ? Vec3d.ZERO : Vec3d.of((Vec3i)serverWorld.getSpawnPos()), Vec2f.ZERO, serverWorld, 4, "Server", (Text)Text.literal("Server"), this, null);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean shouldReceiveFeedback() {
/* 1788 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean shouldTrackOutput() {
/* 1793 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ServerRecipeManager getRecipeManager() {
/* 1800 */     return this.resourceManagerHolder.dataPackContents.getRecipeManager();
/*      */   }
/*      */   
/*      */   public ServerScoreboard getScoreboard() {
/* 1804 */     return this.scoreboard;
/*      */   }
/*      */   
/*      */   public DataCommandStorage getDataCommandStorage() {
/* 1808 */     if (this.dataCommandStorage == null) {
/* 1809 */       throw new NullPointerException("Called before server init");
/*      */     }
/* 1811 */     return this.dataCommandStorage;
/*      */   }
/*      */ 
/*      */   
/*      */   public GameRules getGameRules() {
/* 1816 */     return getOverworld().getGameRules();
/*      */   }
/*      */   
/*      */   public BossBarManager getBossBarManager() {
/* 1820 */     return this.bossBarManager;
/*      */   }
/*      */   
/*      */   public boolean isEnforceWhitelist() {
/* 1824 */     return this.enforceWhitelist;
/*      */   }
/*      */   
/*      */   public void setEnforceWhitelist(boolean enforceWhitelist) {
/* 1828 */     this.enforceWhitelist = enforceWhitelist;
/*      */   }
/*      */   
/*      */   public float getAverageTickTime() {
/* 1832 */     return this.averageTickTime;
/*      */   }
/*      */   
/*      */   public ServerTickManager getTickManager() {
/* 1836 */     return this.tickManager;
/*      */   }
/*      */   
/*      */   public long getAverageNanosPerTick() {
/* 1840 */     return this.recentTickTimesNanos / Math.min(100, Math.max(this.ticks, 1));
/*      */   }
/*      */   
/*      */   public long[] getTickTimes() {
/* 1844 */     return this.tickTimes;
/*      */   }
/*      */   
/*      */   public int getPermissionLevel(GameProfile profile) {
/* 1848 */     if (getPlayerManager().isOperator(profile)) {
/* 1849 */       OperatorEntry operatorEntry = getPlayerManager().getOpList().get(profile);
/* 1850 */       if (operatorEntry != null)
/* 1851 */         return operatorEntry.getPermissionLevel(); 
/* 1852 */       if (isHost(profile))
/* 1853 */         return 4; 
/* 1854 */       if (isSingleplayer()) {
/* 1855 */         return getPlayerManager().areCheatsAllowed() ? 4 : 0;
/*      */       }
/* 1857 */       return getOpPermissionLevel();
/*      */     } 
/*      */     
/* 1860 */     return 0;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void dumpProperties(Path file) throws IOException {}
/*      */ 
/*      */ 
/*      */   
/*      */   private void dump(Path path) {
/* 1870 */     Path path2 = path.resolve("levels");
/*      */     
/*      */     try {
/* 1873 */       for (Map.Entry<RegistryKey<World>, ServerWorld> entry : this.worlds.entrySet()) {
/* 1874 */         Identifier identifier = ((RegistryKey)entry.getKey()).getValue();
/* 1875 */         Path path3 = path2.resolve(identifier.getNamespace()).resolve(identifier.getPath());
/* 1876 */         Files.createDirectories(path3, (FileAttribute<?>[])new FileAttribute[0]);
/* 1877 */         ((ServerWorld)entry.getValue()).dump(path3);
/*      */       } 
/*      */       
/* 1880 */       dumpGamerules(path.resolve("gamerules.txt"));
/* 1881 */       dumpClasspath(path.resolve("classpath.txt"));
/* 1882 */       dumpStats(path.resolve("stats.txt"));
/* 1883 */       dumpThreads(path.resolve("threads.txt"));
/* 1884 */       dumpProperties(path.resolve("server.properties.txt"));
/* 1885 */       dumpNativeModules(path.resolve("modules.txt"));
/* 1886 */     } catch (IOException iOException) {
/* 1887 */       LOGGER.warn("Failed to save debug report", iOException);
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
/*      */   private void dumpStats(Path path) throws IOException {
/* 1899 */     Writer writer = Files.newBufferedWriter(path, new java.nio.file.OpenOption[0]);
/*      */ 
/*      */     
/*      */     try {
/*      */       writer.write(String.format(Locale.ROOT, "pending_tasks: %d\n", new Object[] { Integer.valueOf(getTaskCount()) }));
/*      */       
/*      */       writer.write(String.format(Locale.ROOT, "average_tick_time: %f\n", new Object[] { Float.valueOf(getAverageTickTime()) }));
/*      */       
/*      */       writer.write(String.format(Locale.ROOT, "tick_times: %s\n", new Object[] { Arrays.toString(this.tickTimes) }));
/*      */       
/*      */       writer.write(String.format(Locale.ROOT, "queue: %s\n", new Object[] { Util.getMainWorkerExecutor() }));
/*      */       
/* 1911 */       if (writer != null) writer.close();
/*      */     
/*      */     } catch (Throwable throwable) {
/*      */       if (writer != null) {
/*      */         try {
/*      */           writer.close();
/*      */         } catch (Throwable throwable1) {
/*      */           throwable.addSuppressed(throwable1);
/*      */         } 
/*      */       }
/*      */       throw throwable;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void dumpGamerules(Path path) throws IOException {
/* 1932 */     Writer writer = Files.newBufferedWriter(path, new java.nio.file.OpenOption[0]);
/*      */     try {
/*      */       List<String> list = Lists.newArrayList();
/*      */       GameRules gameRules = getGameRules();
/*      */       gameRules.accept(new GameRules.Visitor(this, list, gameRules)
/*      */           {
/*      */             public <T extends GameRules.Rule<T>> void visit(GameRules.Key<T> key, GameRules.Type<T> type) {
/*      */               this.field_34851.add(String.format(Locale.ROOT, "%s=%s\n", new Object[] { key.getName(), this.field_34852.get(key) }));
/*      */             }
/*      */           });
/*      */       for (String string : list)
/*      */         writer.write(string); 
/* 1944 */       if (writer != null) writer.close();
/*      */     
/*      */     } catch (Throwable throwable) {
/*      */       if (writer != null) {
/*      */         try {
/*      */           writer.close();
/*      */         } catch (Throwable throwable1) {
/*      */           throwable.addSuppressed(throwable1);
/*      */         } 
/*      */       }
/*      */       throw throwable;
/*      */     } 
/*      */   }
/*      */   
/*      */   private void dumpClasspath(Path path) throws IOException
/*      */   {
/* 1960 */     Writer writer = Files.newBufferedWriter(path, new java.nio.file.OpenOption[0]);
/*      */ 
/*      */     
/*      */     try { String string = System.getProperty("java.class.path");
/*      */       
/*      */       String string2 = System.getProperty("path.separator");
/*      */       
/*      */       for (String string3 : Splitter.on(string2).split(string)) {
/*      */         writer.write(string3);
/*      */         
/*      */         writer.write("\n");
/*      */       } 
/* 1972 */       if (writer != null) writer.close();  }
/*      */     catch (Throwable throwable) { if (writer != null)
/*      */         try { writer.close(); }
/*      */         catch (Throwable throwable1)
/*      */         { throwable.addSuppressed(throwable1); }
/*      */           throw throwable; }
/* 1978 */      } private void dumpThreads(Path path) throws IOException { ThreadMXBean threadMXBean = ManagementFactory.getThreadMXBean();
/* 1979 */     ThreadInfo[] threadInfos = threadMXBean.dumpAllThreads(true, true);
/* 1980 */     Arrays.sort(threadInfos, Comparator.comparing(ThreadInfo::getThreadName));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1988 */     Writer writer = Files.newBufferedWriter(path, new java.nio.file.OpenOption[0]);
/*      */ 
/*      */     
/*      */     try {
/*      */       for (ThreadInfo threadInfo : threadInfos) {
/*      */         writer.write(threadInfo.toString());
/*      */ 
/*      */         
/*      */         writer.write(10);
/*      */       } 
/*      */ 
/*      */       
/* 2000 */       if (writer != null) writer.close();
/*      */     
/*      */     } catch (Throwable throwable) {
/*      */       if (writer != null) {
/*      */         try {
/*      */           writer.close();
/*      */         } catch (Throwable throwable1) {
/*      */           throwable.addSuppressed(throwable1);
/*      */         } 
/*      */       }
/*      */       throw throwable;
/*      */     }  }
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
/*      */   private void dumpNativeModules(Path path) throws IOException
/*      */   {
/* 2032 */     Writer writer = Files.newBufferedWriter(path, new java.nio.file.OpenOption[0]);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     try { List<WinNativeModuleUtil.NativeModule> list;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       try { list = Lists.newArrayList(WinNativeModuleUtil.collectNativeModules()); }
/*      */       catch (Throwable throwable)
/*      */       { LOGGER.warn("Failed to list native modules", throwable);
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 2051 */         if (writer != null) writer.close();  return; }  list.sort(Comparator.comparing(module -> module.path)); for (WinNativeModuleUtil.NativeModule nativeModule : list) { writer.write(nativeModule.toString()); writer.write(10); }  if (writer != null) writer.close();  }
/*      */     catch (Throwable list) { if (writer != null)
/*      */         try { writer.close(); }
/*      */         catch (Throwable throwable)
/*      */         { list.addSuppressed(throwable); }
/*      */           throw list; }
/* 2057 */      } private Profiler startTickMetrics() { if (this.needsRecorderSetup) {
/* 2058 */       this.recorder = (Recorder)DebugRecorder.of((SamplerSource)new ServerSamplerSource((LongSupplier)Util.nanoTimeSupplier, 
/* 2059 */             isDedicated()), (LongSupplier)Util.nanoTimeSupplier, 
/*      */           
/* 2061 */           (Executor)Util.getIoWorkerExecutor(), new RecordDumper("server"), this.recorderResultConsumer, path -> {
/*      */             submitAndJoin(());
/*      */ 
/*      */             
/*      */             this.recorderDumpConsumer.accept(path);
/*      */           });
/*      */ 
/*      */       
/* 2069 */       this.needsRecorderSetup = false;
/*      */     } 
/*      */     
/* 2072 */     this.recorder.startTick();
/* 2073 */     return TickDurationMonitor.tickProfiler(this.recorder.getProfiler(), TickDurationMonitor.create("Server")); }
/*      */ 
/*      */   
/*      */   public void endTickMetrics() {
/* 2077 */     this.recorder.endTick();
/*      */   }
/*      */   
/*      */   public boolean isRecorderActive() {
/* 2081 */     return this.recorder.isActive();
/*      */   }
/*      */   
/*      */   public void setupRecorder(Consumer<ProfileResult> resultConsumer, Consumer<Path> dumpConsumer) {
/* 2085 */     this.recorderResultConsumer = (result -> {
/*      */         resetRecorder();
/*      */         consumer.accept(result);
/*      */       });
/* 2089 */     this.recorderDumpConsumer = dumpConsumer;
/* 2090 */     this.needsRecorderSetup = true;
/*      */   }
/*      */   
/*      */   public void resetRecorder() {
/* 2094 */     this.recorder = DummyRecorder.INSTANCE;
/*      */   }
/*      */   
/*      */   public void stopRecorder() {
/* 2098 */     this.recorder.stop();
/*      */   }
/*      */   
/*      */   public void forceStopRecorder() {
/* 2102 */     this.recorder.forceStop();
/*      */   }
/*      */   
/*      */   public Path getSavePath(WorldSavePath worldSavePath) {
/* 2106 */     return this.session.getDirectory(worldSavePath);
/*      */   }
/*      */   
/*      */   public boolean syncChunkWrites() {
/* 2110 */     return true;
/*      */   }
/*      */   
/*      */   public StructureTemplateManager getStructureTemplateManager() {
/* 2114 */     return this.structureTemplateManager;
/*      */   }
/*      */   
/*      */   public SaveProperties getSaveProperties() {
/* 2118 */     return this.saveProperties;
/*      */   }
/*      */   
/*      */   public DynamicRegistryManager.Immutable getRegistryManager() {
/* 2122 */     return this.combinedDynamicRegistries.getCombinedRegistryManager();
/*      */   }
/*      */   
/*      */   public CombinedDynamicRegistries<ServerDynamicRegistryType> getCombinedDynamicRegistries() {
/* 2126 */     return this.combinedDynamicRegistries;
/*      */   }
/*      */   
/*      */   public ReloadableRegistries.Lookup getReloadableRegistries() {
/* 2130 */     return this.resourceManagerHolder.dataPackContents.getReloadableRegistries();
/*      */   }
/*      */   
/*      */   public TextStream createFilterer(ServerPlayerEntity player) {
/* 2134 */     return TextStream.UNFILTERED;
/*      */   }
/*      */   
/*      */   public ServerPlayerInteractionManager getPlayerInteractionManager(ServerPlayerEntity player) {
/* 2138 */     return isDemo() ? (ServerPlayerInteractionManager)new DemoServerPlayerInteractionManager(player) : new ServerPlayerInteractionManager(player);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public GameMode getForcedGameMode() {
/* 2146 */     return null;
/*      */   }
/*      */   
/*      */   public ResourceManager getResourceManager() {
/* 2150 */     return (ResourceManager)this.resourceManagerHolder.resourceManager;
/*      */   }
/*      */   
/*      */   public boolean isSaving() {
/* 2154 */     return this.saving;
/*      */   }
/*      */   
/*      */   public boolean isDebugRunning() {
/* 2158 */     return (this.needsDebugSetup || this.debugStart != null);
/*      */   }
/*      */   
/*      */   public void startDebug() {
/* 2162 */     this.needsDebugSetup = true;
/*      */   }
/*      */   
/*      */   public ProfileResult stopDebug() {
/* 2166 */     if (this.debugStart == null) {
/* 2167 */       return (ProfileResult)EmptyProfileResult.INSTANCE;
/*      */     }
/* 2169 */     ProfileResult profileResult = this.debugStart.end(Util.getMeasuringTimeNano(), this.ticks);
/* 2170 */     this.debugStart = null;
/* 2171 */     return profileResult;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getMaxChainedNeighborUpdates() {
/* 2176 */     return 1000000;
/*      */   }
/*      */   
/*      */   public void logChatMessage(Text message, MessageType.Parameters params, @Nullable String prefix) {
/* 2180 */     String string = params.applyChatDecoration(message).getString();
/* 2181 */     if (prefix != null) {
/* 2182 */       LOGGER.info("[{}] {}", prefix, string);
/*      */     } else {
/* 2184 */       LOGGER.info("{}", string);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public MessageDecorator getMessageDecorator() {
/* 2194 */     return MessageDecorator.NOOP;
/*      */   }
/*      */   
/*      */   public boolean shouldLogIps() {
/* 2198 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public void subscribeToDebugSample(ServerPlayerEntity player, DebugSampleType type) {}
/*      */   
/*      */   public void handleCustomClickAction(Identifier id, Optional<NbtElement> payload) {
/* 2205 */     LOGGER.debug("Received custom click action {} with payload {}", id, payload.orElse(null));
/*      */   }
/*      */   
/*      */   public boolean acceptsTransfers() {
/* 2209 */     return false;
/*      */   }
/*      */   
/*      */   private void writeChunkIoReport(CrashReport report, ChunkPos pos, StorageKey key) {
/* 2213 */     Util.getIoWorkerExecutor().execute(() -> {
/*      */           try {
/*      */             Path path = getPath("debug"); PathUtil.createDirectories(path); String string = PathUtil.replaceInvalidChars(storageKey.level());
/*      */             Path path2 = path.resolve("chunk-" + string + "-" + Util.getFormattedCurrentTime() + "-server.txt");
/*      */             FileStore fileStore = Files.getFileStore(path);
/*      */             long l = fileStore.getUsableSpace();
/*      */             if (l < 8192L) {
/*      */               LOGGER.warn("Not storing chunk IO report due to low space on drive {}", fileStore.name());
/*      */               return;
/*      */             } 
/*      */             CrashReportSection crashReportSection = crashReport.addElement("Chunk Info");
/*      */             Objects.requireNonNull(storageKey);
/*      */             crashReportSection.add("Level", storageKey::level);
/*      */             crashReportSection.add("Dimension", ());
/*      */             Objects.requireNonNull(storageKey);
/*      */             crashReportSection.add("Storage", storageKey::type);
/*      */             Objects.requireNonNull(chunkPos);
/*      */             crashReportSection.add("Position", chunkPos::toString);
/*      */             crashReport.writeToFile(path2, ReportType.MINECRAFT_CHUNK_IO_ERROR_REPORT);
/*      */             LOGGER.info("Saved details to {}", crashReport.getFile());
/* 2233 */           } catch (Exception exception) {
/*      */             LOGGER.warn("Failed to store chunk IO exception", exception);
/*      */           } 
/*      */         });
/*      */   }
/*      */ 
/*      */   
/*      */   public void onChunkLoadFailure(Throwable exception, StorageKey key, ChunkPos chunkPos) {
/* 2241 */     LOGGER.error("Failed to load chunk {},{}", new Object[] { Integer.valueOf(chunkPos.x), Integer.valueOf(chunkPos.z), exception });
/* 2242 */     this.suppressedExceptionsTracker.onSuppressedException("chunk/load", exception);
/* 2243 */     writeChunkIoReport(CrashReport.create(exception, "Chunk load failure"), chunkPos, key);
/*      */   }
/*      */ 
/*      */   
/*      */   public void onChunkSaveFailure(Throwable exception, StorageKey key, ChunkPos chunkPos) {
/* 2248 */     LOGGER.error("Failed to save chunk {},{}", new Object[] { Integer.valueOf(chunkPos.x), Integer.valueOf(chunkPos.z), exception });
/* 2249 */     this.suppressedExceptionsTracker.onSuppressedException("chunk/save", exception);
/* 2250 */     writeChunkIoReport(CrashReport.create(exception, "Chunk save failure"), chunkPos, key);
/*      */   }
/*      */   
/*      */   public void onPacketException(Throwable exception, PacketType<?> type) {
/* 2254 */     this.suppressedExceptionsTracker.onSuppressedException("packet/" + type.toString(), exception);
/*      */   }
/*      */   
/*      */   public BrewingRecipeRegistry getBrewingRecipeRegistry() {
/* 2258 */     return this.brewingRecipeRegistry;
/*      */   }
/*      */   
/*      */   public FuelRegistry getFuelRegistry() {
/* 2262 */     return this.fuelRegistry;
/*      */   }
/*      */   
/*      */   public ServerLinks getServerLinks() {
/* 2266 */     return ServerLinks.EMPTY;
/*      */   }
/*      */ 
/*      */   
/*      */   private static class DebugStart
/*      */   {
/*      */     final long time;
/*      */     
/*      */     final int tick;
/*      */ 
/*      */     
/*      */     DebugStart(long time, int tick) {
/* 2278 */       this.time = time;
/* 2279 */       this.tick = tick;
/*      */     }
/*      */     
/*      */     ProfileResult end(long endTime, int endTick) {
/* 2283 */       return new ProfileResult(this, endTime, endTick)
/*      */         {
/*      */           public List<ProfilerTiming> getTimings(String parentPath) {
/* 2286 */             return Collections.emptyList();
/*      */           }
/*      */ 
/*      */           
/*      */           public boolean save(Path path) {
/* 2291 */             return false;
/*      */           }
/*      */ 
/*      */           
/*      */           public long getStartTime() {
/* 2296 */             return this.field_39217.time;
/*      */           }
/*      */ 
/*      */           
/*      */           public int getStartTick() {
/* 2301 */             return this.field_39217.tick;
/*      */           }
/*      */ 
/*      */           
/*      */           public long getEndTime() {
/* 2306 */             return this.field_39215;
/*      */           }
/*      */ 
/*      */           
/*      */           public int getEndTick() {
/* 2311 */             return this.field_39216;
/*      */           }
/*      */           
/*      */           public String getRootTimings()
/*      */           {
/* 2316 */             return ""; } }; } } class null implements ProfileResult { null(MinecraftServer.DebugStart debugStart, long l, int i) {} public List<ProfilerTiming> getTimings(String parentPath) { return Collections.emptyList(); } public boolean save(Path path) { return false; } public String getRootTimings() { return ""; }
/*      */     public long getStartTime() { return this.field_39217.time; }
/*      */     public int getStartTick() { return this.field_39217.tick; }
/*      */     public long getEndTime() { return this.field_39215; }
/*      */     public int getEndTick() { return this.field_39216; } }
/*      */   
/*      */   private static final class ResourceManagerHolder extends Record implements AutoCloseable
/*      */   {
/*      */     final LifecycledResourceManager resourceManager; final DataPackContents dataPackContents; ResourceManagerHolder(LifecycledResourceManager lifecycledResourceManager, DataPackContents dataPackContents) { this.resourceManager = lifecycledResourceManager;
/*      */       this.dataPackContents = dataPackContents; } public final String toString() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lnet/minecraft/server/MinecraftServer$ResourceManagerHolder;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/server/MinecraftServer$ResourceManagerHolder; } public final int hashCode() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/MinecraftServer$ResourceManagerHolder;)I
/*      */       //   6: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/server/MinecraftServer$ResourceManagerHolder; } public final boolean equals(Object object) { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lnet/minecraft/server/MinecraftServer$ResourceManagerHolder;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lnet/minecraft/server/MinecraftServer$ResourceManagerHolder;
/* 2325 */       //   0	8	1	object	Ljava/lang/Object; } public void close() { this.resourceManager.close(); } public LifecycledResourceManager resourceManager() { return this.resourceManager; } public DataPackContents dataPackContents() { return this.dataPackContents; }
/* 2326 */   } protected int getPauseWhenEmptySeconds() { return 0; }
/*      */ 
/*      */   
/*      */   protected abstract boolean setupServer() throws IOException;
/*      */   
/*      */   public abstract int getOpPermissionLevel();
/*      */   
/*      */   public abstract int getFunctionPermissionLevel();
/*      */   
/*      */   public abstract boolean shouldBroadcastRconToOps();
/*      */   
/*      */   protected abstract DebugSampleLog getDebugSampleLog();
/*      */   
/*      */   public abstract boolean shouldPushTickTimeLog();
/*      */   
/*      */   public abstract SystemDetails addExtraSystemDetails(SystemDetails paramSystemDetails);
/*      */   
/*      */   public abstract boolean isDedicated();
/*      */   
/*      */   public abstract int getRateLimit();
/*      */   
/*      */   public abstract boolean isUsingNativeTransport();
/*      */   
/*      */   public abstract boolean areCommandBlocksEnabled();
/*      */   
/*      */   public abstract boolean isRemote();
/*      */   
/*      */   public abstract boolean shouldBroadcastConsoleToOps();
/*      */   
/*      */   public abstract boolean isHost(GameProfile paramGameProfile);
/*      */   
/*      */   public static final class ServerResourcePackProperties extends Record {
/*      */     private final UUID id;
/*      */     private final String url;
/*      */     private final String hash;
/*      */     private final boolean isRequired;
/*      */     @Nullable
/*      */     private final Text prompt;
/*      */     
/*      */     public ServerResourcePackProperties(UUID uUID, String string, String string2, boolean bl, @Nullable Text text) {
/*      */       this.id = uUID;
/*      */       this.url = string;
/*      */       this.hash = string2;
/*      */       this.isRequired = bl;
/*      */       this.prompt = text;
/*      */     }
/*      */     
/*      */     public final String toString() {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lnet/minecraft/server/MinecraftServer$ServerResourcePackProperties;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/server/MinecraftServer$ServerResourcePackProperties;
/*      */     }
/*      */     
/*      */     public final int hashCode() {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/MinecraftServer$ServerResourcePackProperties;)I
/*      */       //   6: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/server/MinecraftServer$ServerResourcePackProperties;
/*      */     }
/*      */     
/*      */     public final boolean equals(Object object) {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lnet/minecraft/server/MinecraftServer$ServerResourcePackProperties;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lnet/minecraft/server/MinecraftServer$ServerResourcePackProperties;
/*      */       //   0	8	1	object	Ljava/lang/Object;
/*      */     }
/*      */     
/*      */     public UUID id() {
/*      */       return this.id;
/*      */     }
/*      */     
/*      */     public String url() {
/*      */       return this.url;
/*      */     }
/*      */     
/*      */     public String hash() {
/*      */       return this.hash;
/*      */     }
/*      */     
/*      */     public boolean isRequired() {
/*      */       return this.isRequired;
/*      */     }
/*      */     
/*      */     @Nullable
/*      */     public Text prompt() {
/*      */       return this.prompt;
/*      */     }
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\MinecraftServer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */