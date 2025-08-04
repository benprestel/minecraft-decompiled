/*     */ package net.minecraft.test;
/*     */ 
/*     */ import com.google.common.base.Stopwatch;
/*     */ import com.mojang.authlib.GameProfile;
/*     */ import com.mojang.authlib.yggdrasil.ServicesKeySet;
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Lifecycle;
/*     */ import java.net.Proxy;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.concurrent.TimeUnit;
/*     */ import java.util.function.BooleanSupplier;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.command.argument.RegistrySelectorArgumentType;
/*     */ import net.minecraft.datafixer.Schemas;
/*     */ import net.minecraft.registry.CombinedDynamicRegistries;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.ServerDynamicRegistryType;
/*     */ import net.minecraft.registry.SimpleRegistry;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.resource.DataConfiguration;
/*     */ import net.minecraft.resource.DataPackSettings;
/*     */ import net.minecraft.resource.ResourcePackManager;
/*     */ import net.minecraft.resource.featuretoggle.FeatureFlag;
/*     */ import net.minecraft.resource.featuretoggle.FeatureFlags;
/*     */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.server.PlayerManager;
/*     */ import net.minecraft.server.SaveLoader;
/*     */ import net.minecraft.server.SaveLoading;
/*     */ import net.minecraft.server.WorldGenerationProgressLogger;
/*     */ import net.minecraft.server.command.CommandManager;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.ApiServices;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.SystemDetails;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.crash.CrashReport;
/*     */ import net.minecraft.util.crash.ReportType;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.profiler.MultiValueDebugSampleLogImpl;
/*     */ import net.minecraft.util.profiler.log.DebugSampleLog;
/*     */ import net.minecraft.world.Difficulty;
/*     */ import net.minecraft.world.GameMode;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.PlayerSaveHandler;
/*     */ import net.minecraft.world.dimension.DimensionOptions;
/*     */ import net.minecraft.world.dimension.DimensionOptionsRegistryHolder;
/*     */ import net.minecraft.world.gen.GeneratorOptions;
/*     */ import net.minecraft.world.gen.WorldPreset;
/*     */ import net.minecraft.world.gen.WorldPresets;
/*     */ import net.minecraft.world.level.LevelInfo;
/*     */ import net.minecraft.world.level.LevelProperties;
/*     */ import net.minecraft.world.level.storage.LevelStorage;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TestServer
/*     */   extends MinecraftServer
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final int RESULT_STRING_LOG_INTERVAL = 20;
/*     */   private static final int TEST_POS_XZ_RANGE = 14999992;
/*     */   private static final ApiServices NONE_API_SERVICES = new ApiServices(null, ServicesKeySet.EMPTY, null, null);
/*     */   private static final FeatureSet ENABLED_FEATURES = FeatureFlags.FEATURE_MANAGER.getFeatureSet().subtract(FeatureSet.of(FeatureFlags.REDSTONE_EXPERIMENTS, new FeatureFlag[] { FeatureFlags.MINECART_IMPROVEMENTS }));
/*     */   private final MultiValueDebugSampleLogImpl debugSampleLog;
/*     */   
/*     */   public static TestServer create(Thread thread, LevelStorage.Session session, ResourcePackManager resourcePackManager, Optional<String> tests, boolean verify) {
/*  79 */     resourcePackManager.scanPacks();
/*  80 */     ArrayList<String> arrayList = new ArrayList<>(resourcePackManager.getIds());
/*  81 */     arrayList.remove("vanilla");
/*  82 */     arrayList.addFirst("vanilla");
/*  83 */     DataConfiguration dataConfiguration = new DataConfiguration(new DataPackSettings(arrayList, List.of()), ENABLED_FEATURES);
/*  84 */     LevelInfo levelInfo = new LevelInfo("Test Level", GameMode.CREATIVE, false, Difficulty.NORMAL, true, new GameRules(ENABLED_FEATURES), dataConfiguration);
/*  85 */     SaveLoading.DataPacks dataPacks = new SaveLoading.DataPacks(resourcePackManager, dataConfiguration, false, true);
/*  86 */     SaveLoading.ServerConfig serverConfig = new SaveLoading.ServerConfig(dataPacks, CommandManager.RegistrationEnvironment.DEDICATED, 4);
/*     */     
/*     */     try {
/*  89 */       LOGGER.debug("Starting resource loading");
/*  90 */       Stopwatch stopwatch = Stopwatch.createStarted();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 112 */       SaveLoader saveLoader = Util.waitAndApply(executor -> SaveLoading.load(serverConfig, (), SaveLoader::new, (Executor)Util.getMainWorkerExecutor(), executor)).get();
/* 113 */       stopwatch.stop();
/* 114 */       LOGGER.debug("Finished resource loading after {} ms", Long.valueOf(stopwatch.elapsed(TimeUnit.MILLISECONDS)));
/* 115 */       return new TestServer(thread, session, resourcePackManager, saveLoader, tests, verify);
/* 116 */     } catch (Exception exception) {
/* 117 */       LOGGER.warn("Failed to load vanilla datapack, bit oops", exception);
/* 118 */       System.exit(-1);
/* 119 */       throw new IllegalStateException();
/*     */     } 
/*     */   }
/*     */   private final Optional<String> tests; private final boolean verify; private List<GameTestBatch> batches; private final Stopwatch stopwatch; private static final GeneratorOptions TEST_LEVEL = new GeneratorOptions(0L, false, false); @Nullable
/*     */   private TestSet testSet;
/*     */   
/*     */   private TestServer(Thread serverThread, LevelStorage.Session session, ResourcePackManager dataPackManager, SaveLoader saveLoader, Optional<String> tests, boolean verify) {
/* 126 */     super(serverThread, session, dataPackManager, saveLoader, Proxy.NO_PROXY, Schemas.getFixer(), NONE_API_SERVICES, WorldGenerationProgressLogger::create); this.debugSampleLog = new MultiValueDebugSampleLogImpl(4); this.batches = new ArrayList<>(); this.stopwatch = Stopwatch.createUnstarted();
/* 127 */     this.tests = tests;
/* 128 */     this.verify = verify;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean setupServer() {
/* 133 */     setPlayerManager(new PlayerManager(this, this, getCombinedDynamicRegistries(), this.saveHandler, 1) {  });
/* 134 */     loadWorld();
/* 135 */     ServerWorld serverWorld = getOverworld();
/* 136 */     this.batches = batch(serverWorld);
/* 137 */     LOGGER.info("Started game test server");
/* 138 */     return true;
/*     */   } private List<GameTestBatch> batch(ServerWorld world) {
/*     */     Collection<RegistryEntry.Reference<TestInstance>> collection;
/*     */     Batches.Decorator decorator;
/* 142 */     Registry<TestInstance> registry = world.getRegistryManager().getOrThrow(RegistryKeys.TEST_INSTANCE);
/*     */ 
/*     */     
/* 145 */     if (this.tests.isPresent()) {
/*     */       
/* 147 */       collection = selectInstances(world.getRegistryManager(), this.tests.get()).filter(instance -> !((TestInstance)instance.value()).isManualOnly()).toList();
/*     */       
/* 149 */       if (this.verify) {
/* 150 */         decorator = TestServer::makeVerificationBatches;
/* 151 */         LOGGER.info("Verify requested. Will run each test that matches {} {} times", this.tests.get(), Integer.valueOf(100 * (BlockRotation.values()).length));
/*     */       } else {
/* 153 */         decorator = Batches.DEFAULT_DECORATOR;
/* 154 */         LOGGER.info("Will run tests matching {} ({} tests)", this.tests.get(), Integer.valueOf(collection.size()));
/*     */       } 
/*     */     } else {
/* 157 */       collection = registry.streamEntries().filter(instance -> !((TestInstance)instance.value()).isManualOnly()).toList();
/* 158 */       decorator = Batches.DEFAULT_DECORATOR;
/*     */     } 
/*     */     
/* 161 */     return Batches.batch(collection, decorator, world);
/*     */   }
/*     */   
/*     */   private static Stream<GameTestState> makeVerificationBatches(RegistryEntry.Reference<TestInstance> instance, ServerWorld world) {
/* 165 */     Stream.Builder<GameTestState> builder = Stream.builder();
/*     */     
/* 167 */     for (BlockRotation blockRotation : BlockRotation.values()) {
/* 168 */       for (int i = 0; i < 100; i++) {
/* 169 */         builder.add(new GameTestState(instance, blockRotation, world, TestAttemptConfig.once()));
/*     */       }
/*     */     } 
/*     */     
/* 173 */     return builder.build();
/*     */   }
/*     */   
/*     */   public static Stream<RegistryEntry.Reference<TestInstance>> selectInstances(DynamicRegistryManager registryManager, String selector) {
/* 177 */     return RegistrySelectorArgumentType.select(new StringReader(selector), (RegistryWrapper)registryManager.getOrThrow(RegistryKeys.TEST_INSTANCE)).stream();
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick(BooleanSupplier shouldKeepTicking) {
/* 182 */     super.tick(shouldKeepTicking);
/* 183 */     ServerWorld serverWorld = getOverworld();
/* 184 */     if (!isTesting()) {
/* 185 */       runTestBatches(serverWorld);
/*     */     }
/*     */     
/* 188 */     if (serverWorld.getTime() % 20L == 0L) {
/* 189 */       LOGGER.info(this.testSet.getResultString());
/*     */     }
/*     */     
/* 192 */     if (this.testSet.isDone()) {
/* 193 */       stop(false);
/* 194 */       LOGGER.info(this.testSet.getResultString());
/* 195 */       TestFailureLogger.stop();
/* 196 */       LOGGER.info("========= {} GAME TESTS COMPLETE IN {} ======================", Integer.valueOf(this.testSet.getTestCount()), this.stopwatch.stop());
/* 197 */       if (this.testSet.failed()) {
/* 198 */         LOGGER.info("{} required tests failed :(", Integer.valueOf(this.testSet.getFailedRequiredTestCount()));
/* 199 */         this.testSet.getRequiredTests().forEach(TestServer::logFailure);
/*     */       } else {
/* 201 */         LOGGER.info("All {} required tests passed :)", Integer.valueOf(this.testSet.getTestCount()));
/*     */       } 
/*     */       
/* 204 */       if (this.testSet.hasFailedOptionalTests()) {
/* 205 */         LOGGER.info("{} optional tests failed", Integer.valueOf(this.testSet.getFailedOptionalTestCount()));
/* 206 */         this.testSet.getOptionalTests().forEach(TestServer::logFailure);
/*     */       } 
/*     */       
/* 209 */       LOGGER.info("====================================================");
/*     */     } 
/*     */   }
/*     */   
/*     */   private static void logFailure(GameTestState state) {
/* 214 */     if (state.getRotation() != BlockRotation.NONE) {
/* 215 */       LOGGER.info("   - {} with rotation {}: {}", new Object[] { state.getId(), state.getRotation().asString(), state.getThrowable().getText().getString() });
/*     */     } else {
/* 217 */       LOGGER.info("   - {}: {}", state.getId(), state.getThrowable().getText().getString());
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public DebugSampleLog getDebugSampleLog() {
/* 223 */     return (DebugSampleLog)this.debugSampleLog;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldPushTickTimeLog() {
/* 228 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void runTasksTillTickEnd() {
/* 233 */     runTasks();
/*     */   }
/*     */ 
/*     */   
/*     */   public SystemDetails addExtraSystemDetails(SystemDetails details) {
/* 238 */     details.addSection("Type", "Game test server");
/* 239 */     return details;
/*     */   }
/*     */ 
/*     */   
/*     */   public void exit() {
/* 244 */     super.exit();
/* 245 */     LOGGER.info("Game test server shutting down");
/* 246 */     System.exit((this.testSet != null) ? this.testSet.getFailedRequiredTestCount() : -1);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCrashReport(CrashReport report) {
/* 251 */     super.setCrashReport(report);
/* 252 */     LOGGER.error("Game test server crashed\n{}", report.asString(ReportType.MINECRAFT_CRASH_REPORT));
/* 253 */     System.exit(1);
/*     */   }
/*     */   
/*     */   private void runTestBatches(ServerWorld world) {
/* 257 */     BlockPos blockPos = new BlockPos(world.random.nextBetween(-14999992, 14999992), -59, world.random.nextBetween(-14999992, 14999992));
/* 258 */     world.setSpawnPos(blockPos, 0.0F);
/* 259 */     TestRunContext testRunContext = TestRunContext.Builder.of(this.batches, world).initialSpawner(new TestStructurePlacer(blockPos, 8, false)).build();
/* 260 */     Collection<GameTestState> collection = testRunContext.getStates();
/* 261 */     this.testSet = new TestSet(collection);
/* 262 */     LOGGER.info("{} tests are now running at position {}!", Integer.valueOf(this.testSet.getTestCount()), blockPos.toShortString());
/* 263 */     this.stopwatch.reset();
/* 264 */     this.stopwatch.start();
/* 265 */     testRunContext.start();
/*     */   }
/*     */   
/*     */   private boolean isTesting() {
/* 269 */     return (this.testSet != null);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isHardcore() {
/* 274 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getOpPermissionLevel() {
/* 279 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getFunctionPermissionLevel() {
/* 284 */     return 4;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldBroadcastRconToOps() {
/* 289 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isDedicated() {
/* 294 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getRateLimit() {
/* 299 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isUsingNativeTransport() {
/* 304 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean areCommandBlocksEnabled() {
/* 309 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isRemote() {
/* 314 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldBroadcastConsoleToOps() {
/* 319 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isHost(GameProfile profile) {
/* 324 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\TestServer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */