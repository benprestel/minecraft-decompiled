/*     */ package net.minecraft.server;
/*     */ import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
/*     */ import com.mojang.datafixers.DataFixer;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import com.mojang.serialization.Lifecycle;
/*     */ import java.awt.GraphicsEnvironment;
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.io.UncheckedIOException;
/*     */ import java.net.Proxy;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.Paths;
/*     */ import java.util.Optional;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.function.BooleanSupplier;
/*     */ import joptsimple.AbstractOptionSpec;
/*     */ import joptsimple.ArgumentAcceptingOptionSpec;
/*     */ import joptsimple.NonOptionArgumentSpec;
/*     */ import joptsimple.OptionParser;
/*     */ import joptsimple.OptionSet;
/*     */ import joptsimple.OptionSpec;
/*     */ import joptsimple.OptionSpecBuilder;
/*     */ import joptsimple.ValueConverter;
/*     */ import joptsimple.util.PathConverter;
/*     */ import net.minecraft.Bootstrap;
/*     */ import net.minecraft.SharedConstants;
/*     */ import net.minecraft.datafixer.Schemas;
/*     */ import net.minecraft.obfuscate.DontObfuscate;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.resource.DataConfiguration;
/*     */ import net.minecraft.resource.ResourcePackManager;
/*     */ import net.minecraft.resource.VanillaDataPackProvider;
/*     */ import net.minecraft.resource.featuretoggle.FeatureFlags;
/*     */ import net.minecraft.server.command.CommandManager;
/*     */ import net.minecraft.server.dedicated.EulaReader;
/*     */ import net.minecraft.server.dedicated.MinecraftDedicatedServer;
/*     */ import net.minecraft.server.dedicated.ServerPropertiesHandler;
/*     */ import net.minecraft.server.dedicated.ServerPropertiesLoader;
/*     */ import net.minecraft.test.TestManager;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.ApiServices;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.annotation.UsesSystemOut;
/*     */ import net.minecraft.util.crash.CrashReport;
/*     */ import net.minecraft.util.logging.UncaughtExceptionLogger;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.profiling.jfr.FlightProfiler;
/*     */ import net.minecraft.util.profiling.jfr.InstanceType;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.SaveProperties;
/*     */ import net.minecraft.world.dimension.DimensionOptions;
/*     */ import net.minecraft.world.dimension.DimensionOptionsRegistryHolder;
/*     */ import net.minecraft.world.gen.GeneratorOptions;
/*     */ import net.minecraft.world.gen.WorldPresets;
/*     */ import net.minecraft.world.level.LevelInfo;
/*     */ import net.minecraft.world.level.LevelProperties;
/*     */ import net.minecraft.world.level.storage.LevelStorage;
/*     */ import net.minecraft.world.level.storage.LevelSummary;
/*     */ import net.minecraft.world.level.storage.ParsedSaveProperties;
/*     */ import net.minecraft.world.storage.ChunkCompressionFormat;
/*     */ import net.minecraft.world.updater.WorldUpdater;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class Main {
/*     */   @UsesSystemOut(reason = "System.out needed before bootstrap")
/*     */   @DontObfuscate
/*     */   public static void main(String[] args) {
/*  74 */     SharedConstants.createGameVersion();
/*  75 */     OptionParser optionParser = new OptionParser();
/*  76 */     OptionSpecBuilder optionSpecBuilder1 = optionParser.accepts("nogui");
/*  77 */     OptionSpecBuilder optionSpecBuilder2 = optionParser.accepts("initSettings", "Initializes 'server.properties' and 'eula.txt', then quits");
/*  78 */     OptionSpecBuilder optionSpecBuilder3 = optionParser.accepts("demo");
/*  79 */     OptionSpecBuilder optionSpecBuilder4 = optionParser.accepts("bonusChest");
/*  80 */     OptionSpecBuilder optionSpecBuilder5 = optionParser.accepts("forceUpgrade");
/*  81 */     OptionSpecBuilder optionSpecBuilder6 = optionParser.accepts("eraseCache");
/*  82 */     OptionSpecBuilder optionSpecBuilder7 = optionParser.accepts("recreateRegionFiles");
/*  83 */     OptionSpecBuilder optionSpecBuilder8 = optionParser.accepts("safeMode", "Loads level with vanilla datapack only");
/*  84 */     AbstractOptionSpec abstractOptionSpec = optionParser.accepts("help").forHelp();
/*  85 */     ArgumentAcceptingOptionSpec argumentAcceptingOptionSpec1 = optionParser.accepts("universe").withRequiredArg().defaultsTo(".", (Object[])new String[0]);
/*  86 */     ArgumentAcceptingOptionSpec argumentAcceptingOptionSpec2 = optionParser.accepts("world").withRequiredArg();
/*  87 */     ArgumentAcceptingOptionSpec argumentAcceptingOptionSpec3 = optionParser.accepts("port").withRequiredArg().ofType(Integer.class).defaultsTo(Integer.valueOf(-1), (Object[])new Integer[0]);
/*  88 */     ArgumentAcceptingOptionSpec argumentAcceptingOptionSpec4 = optionParser.accepts("serverId").withRequiredArg();
/*  89 */     OptionSpecBuilder optionSpecBuilder9 = optionParser.accepts("jfrProfile");
/*  90 */     ArgumentAcceptingOptionSpec argumentAcceptingOptionSpec5 = optionParser.accepts("pidFile").withRequiredArg().withValuesConvertedBy((ValueConverter)new PathConverter(new joptsimple.util.PathProperties[0]));
/*  91 */     NonOptionArgumentSpec nonOptionArgumentSpec = optionParser.nonOptions(); try {
/*     */       Dynamic<?> dynamic;
/*     */       SaveLoader saveLoader;
/*  94 */       OptionSet optionSet = optionParser.parse(args);
/*  95 */       if (optionSet.has((OptionSpec)abstractOptionSpec)) {
/*  96 */         optionParser.printHelpOn(System.err);
/*     */         
/*     */         return;
/*     */       } 
/* 100 */       Path path = (Path)optionSet.valueOf((OptionSpec)argumentAcceptingOptionSpec5);
/* 101 */       if (path != null) {
/* 102 */         writePidFile(path);
/*     */       }
/*     */       
/* 105 */       CrashReport.initCrashReport();
/* 106 */       if (optionSet.has((OptionSpec)optionSpecBuilder9)) {
/* 107 */         FlightProfiler.INSTANCE.start(InstanceType.SERVER);
/*     */       }
/*     */       
/* 110 */       Bootstrap.initialize();
/* 111 */       Bootstrap.logMissing();
/* 112 */       Util.startTimerHack();
/* 113 */       Path path2 = Paths.get("server.properties", new String[0]);
/* 114 */       ServerPropertiesLoader serverPropertiesLoader = new ServerPropertiesLoader(path2);
/* 115 */       serverPropertiesLoader.store();
/* 116 */       ChunkCompressionFormat.setCurrentFormat((serverPropertiesLoader.getPropertiesHandler()).regionFileCompression);
/* 117 */       Path path3 = Paths.get("eula.txt", new String[0]);
/* 118 */       EulaReader eulaReader = new EulaReader(path3);
/* 119 */       if (optionSet.has((OptionSpec)optionSpecBuilder2)) {
/* 120 */         LOGGER.info("Initialized '{}' and '{}'", path2.toAbsolutePath(), path3.toAbsolutePath());
/*     */         
/*     */         return;
/*     */       } 
/* 124 */       if (!eulaReader.isEulaAgreedTo()) {
/* 125 */         LOGGER.info("You need to agree to the EULA in order to run the server. Go to eula.txt for more info.");
/*     */         
/*     */         return;
/*     */       } 
/* 129 */       File file = new File((String)optionSet.valueOf((OptionSpec)argumentAcceptingOptionSpec1));
/* 130 */       ApiServices apiServices = ApiServices.create(new YggdrasilAuthenticationService(Proxy.NO_PROXY), file);
/* 131 */       String string = Optional.<String>ofNullable((String)optionSet.valueOf((OptionSpec)argumentAcceptingOptionSpec2)).orElse((serverPropertiesLoader.getPropertiesHandler()).levelName);
/* 132 */       LevelStorage levelStorage = LevelStorage.create(file.toPath());
/* 133 */       LevelStorage.Session session = levelStorage.createSession(string);
/*     */       
/* 135 */       if (session.levelDatExists()) {
/*     */         LevelSummary levelSummary;
/*     */         try {
/* 138 */           dynamic = session.readLevelProperties();
/* 139 */           levelSummary = session.getLevelSummary(dynamic);
/* 140 */         } catch (IOException|net.minecraft.nbt.NbtException|net.minecraft.nbt.NbtCrashException exception) {
/* 141 */           LevelStorage.LevelSave levelSave = session.getDirectory();
/* 142 */           LOGGER.warn("Failed to load world data from {}", levelSave.getLevelDatPath(), exception);
/* 143 */           LOGGER.info("Attempting to use fallback");
/*     */           
/*     */           try {
/* 146 */             dynamic = session.readOldLevelProperties();
/* 147 */             levelSummary = session.getLevelSummary(dynamic);
/* 148 */           } catch (IOException|net.minecraft.nbt.NbtException|net.minecraft.nbt.NbtCrashException exception2) {
/* 149 */             LOGGER.error("Failed to load world data from {}", levelSave.getLevelDatOldPath(), exception2);
/* 150 */             LOGGER.error("Failed to load world data from {} and {}. World files may be corrupted. Shutting down.", levelSave.getLevelDatPath(), levelSave.getLevelDatOldPath());
/*     */ 
/*     */             
/*     */             return;
/*     */           } 
/*     */           
/* 156 */           session.tryRestoreBackup();
/*     */         } 
/*     */         
/* 159 */         if (levelSummary.requiresConversion()) {
/* 160 */           LOGGER.info("This world must be opened in an older version (like 1.6.4) to be safely converted");
/*     */           
/*     */           return;
/*     */         } 
/* 164 */         if (!levelSummary.isVersionAvailable()) {
/* 165 */           LOGGER.info("This world was created by an incompatible version.");
/*     */           return;
/*     */         } 
/*     */       } else {
/* 169 */         dynamic = null;
/*     */       } 
/*     */       
/* 172 */       Dynamic<?> dynamic2 = dynamic;
/* 173 */       boolean bl = optionSet.has((OptionSpec)optionSpecBuilder8);
/* 174 */       if (bl) {
/* 175 */         LOGGER.warn("Safe mode active, only vanilla datapack will be loaded");
/*     */       }
/*     */       
/* 178 */       ResourcePackManager resourcePackManager = VanillaDataPackProvider.createManager(session);
/*     */ 
/*     */       
/*     */       try {
/* 182 */         SaveLoading.ServerConfig serverConfig = createServerConfig(serverPropertiesLoader.getPropertiesHandler(), dynamic2, bl, resourcePackManager);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 231 */         saveLoader = Util.waitAndApply(applyExecutor -> SaveLoading.load(serverConfig, (), SaveLoader::new, (Executor)Util.getMainWorkerExecutor(), applyExecutor)).get();
/* 232 */       } catch (Exception exception3) {
/* 233 */         LOGGER.warn("Failed to load datapacks, can't proceed with server load. You can either fix your datapacks or reset to vanilla with --safeMode", exception3);
/*     */ 
/*     */         
/*     */         return;
/*     */       } 
/*     */       
/* 239 */       DynamicRegistryManager.Immutable immutable = saveLoader.combinedDynamicRegistries().getCombinedRegistryManager();
/* 240 */       SaveProperties saveProperties = saveLoader.saveProperties();
/* 241 */       boolean bl2 = optionSet.has((OptionSpec)optionSpecBuilder7);
/* 242 */       if (optionSet.has((OptionSpec)optionSpecBuilder5) || bl2) {
/* 243 */         forceUpgradeWorld(session, saveProperties, Schemas.getFixer(), optionSet.has((OptionSpec)optionSpecBuilder6), () -> true, (DynamicRegistryManager)immutable, bl2);
/*     */       }
/*     */       
/* 246 */       session.backupLevelDataFile((DynamicRegistryManager)immutable, saveProperties);
/* 247 */       MinecraftDedicatedServer minecraftDedicatedServer = MinecraftServer.<MinecraftDedicatedServer>startServer(thread -> {
/*     */             MinecraftDedicatedServer minecraftDedicatedServer = new MinecraftDedicatedServer(thread, session, resourcePackManager, saveLoader, serverPropertiesLoader, Schemas.getFixer(), apiServices, WorldGenerationProgressLogger::create);
/*     */             
/*     */             minecraftDedicatedServer.setServerPort(((Integer)optionSet.valueOf(optionSpec)).intValue());
/*     */             
/*     */             minecraftDedicatedServer.setDemo(optionSet.has(optionSpec2));
/*     */             
/*     */             minecraftDedicatedServer.setServerId((String)optionSet.valueOf(optionSpec3));
/* 255 */             boolean bl = (!optionSet.has(optionSpec4) && !optionSet.valuesOf(optionSpec5).contains("nogui"));
/*     */             
/*     */             if (bl && !GraphicsEnvironment.isHeadless()) {
/*     */               minecraftDedicatedServer.createGui();
/*     */             }
/*     */             
/*     */             TestManager.INSTANCE.startTicking();
/*     */             return minecraftDedicatedServer;
/*     */           });
/* 264 */       Thread thread = new Thread("Server Shutdown Thread", minecraftDedicatedServer) {
/*     */           public void run() {
/* 266 */             this.field_4611.stop(true);
/*     */           }
/*     */         };
/* 269 */       thread.setUncaughtExceptionHandler((Thread.UncaughtExceptionHandler)new UncaughtExceptionLogger(LOGGER));
/* 270 */       Runtime.getRuntime().addShutdownHook(thread);
/* 271 */     } catch (Exception exception4) {
/* 272 */       LOGGER.error(LogUtils.FATAL_MARKER, "Failed to start the minecraft server", exception4);
/*     */     } 
/*     */   }
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static void writePidFile(Path path) {
/*     */     try {
/* 278 */       long l = ProcessHandle.current().pid();
/* 279 */       Files.writeString(path, Long.toString(l), new java.nio.file.OpenOption[0]);
/* 280 */     } catch (IOException iOException) {
/* 281 */       throw new UncheckedIOException(iOException);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static SaveLoading.ServerConfig createServerConfig(ServerPropertiesHandler serverPropertiesHandler, @Nullable Dynamic<?> dynamic, boolean safeMode, ResourcePackManager dataPackManager) {
/*     */     boolean bl;
/*     */     DataConfiguration dataConfiguration2;
/* 290 */     if (dynamic != null) {
/* 291 */       DataConfiguration dataConfiguration = LevelStorage.parseDataPackSettings(dynamic);
/* 292 */       bl = false;
/* 293 */       dataConfiguration2 = dataConfiguration;
/*     */     } else {
/* 295 */       bl = true;
/* 296 */       dataConfiguration2 = new DataConfiguration(serverPropertiesHandler.dataPackSettings, FeatureFlags.DEFAULT_ENABLED_FEATURES);
/*     */     } 
/*     */     
/* 299 */     SaveLoading.DataPacks dataPacks = new SaveLoading.DataPacks(dataPackManager, dataConfiguration2, safeMode, bl);
/* 300 */     return new SaveLoading.ServerConfig(dataPacks, CommandManager.RegistrationEnvironment.DEDICATED, serverPropertiesHandler.functionPermissionLevel);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static void forceUpgradeWorld(LevelStorage.Session session, SaveProperties saveProperties, DataFixer dataFixer, boolean eraseCache, BooleanSupplier continueCheck, DynamicRegistryManager registries, boolean recreateRegionFiles) {
/* 312 */     LOGGER.info("Forcing world upgrade!");
/*     */     
/* 314 */     WorldUpdater worldUpdater = new WorldUpdater(session, dataFixer, saveProperties, registries, eraseCache, recreateRegionFiles); try {
/* 315 */       Text text = null;
/*     */       
/* 317 */       while (!worldUpdater.isDone()) {
/* 318 */         Text text2 = worldUpdater.getStatus();
/* 319 */         if (text != text2) {
/* 320 */           text = text2;
/* 321 */           LOGGER.info(worldUpdater.getStatus().getString());
/*     */         } 
/*     */         
/* 324 */         int i = worldUpdater.getTotalChunkCount();
/* 325 */         if (i > 0) {
/* 326 */           int j = worldUpdater.getUpgradedChunkCount() + worldUpdater.getSkippedChunkCount();
/* 327 */           LOGGER.info("{}% completed ({} / {} chunks)...", new Object[] { Integer.valueOf(MathHelper.floor(j / i * 100.0F)), Integer.valueOf(j), Integer.valueOf(i) });
/*     */         } 
/*     */         
/* 330 */         if (!continueCheck.getAsBoolean()) {
/* 331 */           worldUpdater.cancel(); continue;
/*     */         } 
/*     */         try {
/* 334 */           Thread.sleep(1000L);
/* 335 */         } catch (InterruptedException interruptedException) {}
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 340 */       worldUpdater.close();
/*     */     } catch (Throwable throwable) {
/*     */       try {
/*     */         worldUpdater.close();
/*     */       } catch (Throwable throwable1) {
/*     */         throwable.addSuppressed(throwable1);
/*     */       } 
/*     */       throw throwable;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\Main.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */