/*     */ package net.minecraft.server.dedicated;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.authlib.GameProfile;
/*     */ import com.mojang.datafixers.DataFixer;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStreamReader;
/*     */ import java.io.Writer;
/*     */ import java.net.InetAddress;
/*     */ import java.net.Proxy;
/*     */ import java.net.URI;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Optional;
/*     */ import java.util.concurrent.Executor;
/*     */ import net.minecraft.SharedConstants;
/*     */ import net.minecraft.block.entity.SkullBlockEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.resource.ResourcePackManager;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.server.PlayerManager;
/*     */ import net.minecraft.server.SampleSubscriptionTracker;
/*     */ import net.minecraft.server.SaveLoader;
/*     */ import net.minecraft.server.ServerConfigHandler;
/*     */ import net.minecraft.server.ServerLinks;
/*     */ import net.minecraft.server.WorldGenerationProgressListenerFactory;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.server.dedicated.gui.DedicatedServerGui;
/*     */ import net.minecraft.server.filter.AbstractTextFilterer;
/*     */ import net.minecraft.server.filter.TextStream;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.rcon.QueryResponseHandler;
/*     */ import net.minecraft.server.rcon.RconCommandOutput;
/*     */ import net.minecraft.server.rcon.RconListener;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.ApiServices;
/*     */ import net.minecraft.util.SystemDetails;
/*     */ import net.minecraft.util.UserCache;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.logging.UncaughtExceptionHandler;
/*     */ import net.minecraft.util.logging.UncaughtExceptionLogger;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.profiler.ServerTickType;
/*     */ import net.minecraft.util.profiler.log.DebugSampleLog;
/*     */ import net.minecraft.util.profiler.log.DebugSampleType;
/*     */ import net.minecraft.util.profiler.log.SubscribableDebugSampleLog;
/*     */ import net.minecraft.world.GameMode;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.level.storage.LevelStorage;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MinecraftDedicatedServer
/*     */   extends MinecraftServer
/*     */   implements DedicatedServer
/*     */ {
/*     */   static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final int field_29662 = 5000;
/*     */   private static final int field_29663 = 2;
/*     */   private final List<PendingServerCommand> commandQueue;
/*     */   @Nullable
/*     */   private QueryResponseHandler queryResponseHandler;
/*     */   private final RconCommandOutput rconCommandOutput;
/*     */   @Nullable
/*     */   private RconListener rconServer;
/*     */   private final ServerPropertiesLoader propertiesLoader;
/*     */   @Nullable
/*     */   private DedicatedServerGui gui;
/*     */   @Nullable
/*     */   private final AbstractTextFilterer filterer;
/*     */   @Nullable
/*     */   private SubscribableDebugSampleLog debugSampleLog;
/*     */   @Nullable
/*     */   private SampleSubscriptionTracker subscriptionTracker;
/*     */   private final ServerLinks serverLinks;
/*     */   
/*     */   public MinecraftDedicatedServer(Thread serverThread, LevelStorage.Session session, ResourcePackManager dataPackManager, SaveLoader saveLoader, ServerPropertiesLoader propertiesLoader, DataFixer dataFixer, ApiServices apiServices, WorldGenerationProgressListenerFactory worldGenerationProgressListenerFactory) {
/*  91 */     super(serverThread, session, dataPackManager, saveLoader, Proxy.NO_PROXY, dataFixer, apiServices, worldGenerationProgressListenerFactory); this.commandQueue = Collections.synchronizedList(Lists.newArrayList());
/*  92 */     this.propertiesLoader = propertiesLoader;
/*  93 */     this.rconCommandOutput = new RconCommandOutput(this);
/*  94 */     this.filterer = AbstractTextFilterer.createTextFilter(propertiesLoader.getPropertiesHandler());
/*  95 */     this.serverLinks = loadServerLinks(propertiesLoader);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean setupServer() throws IOException {
/* 100 */     Thread thread = new Thread(this, "Server console handler") {
/*     */         public void run() {
/* 102 */           BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
/*     */           
/*     */           try {
/*     */             String string;
/* 106 */             while (!this.field_13822.isStopped() && this.field_13822.isRunning() && (string = bufferedReader.readLine()) != null) {
/* 107 */               this.field_13822.enqueueCommand(string, this.field_13822.getCommandSource());
/*     */             }
/* 109 */           } catch (IOException iOException) {
/* 110 */             MinecraftDedicatedServer.LOGGER.error("Exception handling console input", iOException);
/*     */           } 
/*     */         }
/*     */       };
/* 114 */     thread.setDaemon(true);
/* 115 */     thread.setUncaughtExceptionHandler((Thread.UncaughtExceptionHandler)new UncaughtExceptionLogger(LOGGER));
/* 116 */     thread.start();
/* 117 */     LOGGER.info("Starting minecraft server version {}", SharedConstants.getGameVersion().name());
/* 118 */     if (Runtime.getRuntime().maxMemory() / 1024L / 1024L < 512L) {
/* 119 */       LOGGER.warn("To start the server with more ram, launch it as \"java -Xmx1024M -Xms1024M -jar minecraft_server.jar\"");
/*     */     }
/*     */     
/* 122 */     LOGGER.info("Loading properties");
/* 123 */     ServerPropertiesHandler serverPropertiesHandler = this.propertiesLoader.getPropertiesHandler();
/* 124 */     if (isSingleplayer()) {
/* 125 */       setServerIp("127.0.0.1");
/*     */     } else {
/* 127 */       setOnlineMode(serverPropertiesHandler.onlineMode);
/* 128 */       setPreventProxyConnections(serverPropertiesHandler.preventProxyConnections);
/* 129 */       setServerIp(serverPropertiesHandler.serverIp);
/*     */     } 
/*     */     
/* 132 */     setPvpEnabled(serverPropertiesHandler.pvp);
/* 133 */     setFlightEnabled(serverPropertiesHandler.allowFlight);
/* 134 */     setMotd(serverPropertiesHandler.motd);
/* 135 */     super.setPlayerIdleTimeout(((Integer)serverPropertiesHandler.playerIdleTimeout.get()).intValue());
/* 136 */     setEnforceWhitelist(serverPropertiesHandler.enforceWhitelist);
/* 137 */     this.saveProperties.setGameMode(serverPropertiesHandler.gameMode);
/* 138 */     LOGGER.info("Default game type: {}", serverPropertiesHandler.gameMode);
/* 139 */     InetAddress inetAddress = null;
/* 140 */     if (!getServerIp().isEmpty()) {
/* 141 */       inetAddress = InetAddress.getByName(getServerIp());
/*     */     }
/*     */     
/* 144 */     if (getServerPort() < 0) {
/* 145 */       setServerPort(serverPropertiesHandler.serverPort);
/*     */     }
/*     */     
/* 148 */     generateKeyPair();
/* 149 */     LOGGER.info("Starting Minecraft server on {}:{}", getServerIp().isEmpty() ? "*" : getServerIp(), Integer.valueOf(getServerPort()));
/*     */     
/*     */     try {
/* 152 */       getNetworkIo().bind(inetAddress, getServerPort());
/* 153 */     } catch (IOException iOException) {
/* 154 */       LOGGER.warn("**** FAILED TO BIND TO PORT!");
/* 155 */       LOGGER.warn("The exception was: {}", iOException.toString());
/* 156 */       LOGGER.warn("Perhaps a server is already running on that port?");
/* 157 */       return false;
/*     */     } 
/*     */     
/* 160 */     if (!isOnlineMode()) {
/* 161 */       LOGGER.warn("**** SERVER IS RUNNING IN OFFLINE/INSECURE MODE!");
/* 162 */       LOGGER.warn("The server will make no attempt to authenticate usernames. Beware.");
/* 163 */       LOGGER.warn("While this makes the game possible to play without internet access, it also opens up the ability for hackers to connect with any username they choose.");
/*     */ 
/*     */       
/* 166 */       LOGGER.warn("To change this, set \"online-mode\" to \"true\" in the server.properties file.");
/*     */     } 
/*     */     
/* 169 */     if (convertData()) {
/* 170 */       getUserCache().save();
/*     */     }
/*     */     
/* 173 */     if (!ServerConfigHandler.checkSuccess(this)) {
/* 174 */       return false;
/*     */     }
/* 176 */     setPlayerManager(new DedicatedPlayerManager(this, getCombinedDynamicRegistries(), this.saveHandler));
/* 177 */     this.subscriptionTracker = new SampleSubscriptionTracker(getPlayerManager());
/* 178 */     this.debugSampleLog = new SubscribableDebugSampleLog((ServerTickType.values()).length, this.subscriptionTracker, DebugSampleType.TICK_TIME);
/* 179 */     long l = Util.getMeasuringTimeNano();
/* 180 */     SkullBlockEntity.setServices(this.apiServices, (Executor)this);
/* 181 */     UserCache.setUseRemote(isOnlineMode());
/* 182 */     LOGGER.info("Preparing level \"{}\"", getLevelName());
/* 183 */     loadWorld();
/* 184 */     long m = Util.getMeasuringTimeNano() - l;
/* 185 */     String string = String.format(Locale.ROOT, "%.3fs", new Object[] { Double.valueOf(m / 1.0E9D) });
/* 186 */     LOGGER.info("Done ({})! For help, type \"help\"", string);
/* 187 */     if (serverPropertiesHandler.announcePlayerAchievements != null) {
/* 188 */       ((GameRules.BooleanRule)getGameRules().get(GameRules.ANNOUNCE_ADVANCEMENTS)).set(serverPropertiesHandler.announcePlayerAchievements.booleanValue(), this);
/*     */     }
/*     */     
/* 191 */     if (serverPropertiesHandler.enableQuery) {
/* 192 */       LOGGER.info("Starting GS4 status listener");
/* 193 */       this.queryResponseHandler = QueryResponseHandler.create(this);
/*     */     } 
/*     */     
/* 196 */     if (serverPropertiesHandler.enableRcon) {
/* 197 */       LOGGER.info("Starting remote control listener");
/* 198 */       this.rconServer = RconListener.create(this);
/*     */     } 
/*     */     
/* 201 */     if (getMaxTickTime() > 0L) {
/* 202 */       Thread thread2 = new Thread(new DedicatedServerWatchdog(this));
/* 203 */       thread2.setUncaughtExceptionHandler((Thread.UncaughtExceptionHandler)new UncaughtExceptionHandler(LOGGER));
/* 204 */       thread2.setName("Server Watchdog");
/* 205 */       thread2.setDaemon(true);
/* 206 */       thread2.start();
/*     */     } 
/*     */     
/* 209 */     if (serverPropertiesHandler.enableJmxMonitoring) {
/* 210 */       ServerMBean.register(this);
/* 211 */       LOGGER.info("JMX monitoring enabled");
/*     */     } 
/*     */     
/* 214 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isMonsterSpawningEnabled() {
/* 220 */     return ((this.propertiesLoader.getPropertiesHandler()).spawnMonsters && super.isMonsterSpawningEnabled());
/*     */   }
/*     */ 
/*     */   
/*     */   public ServerPropertiesHandler getProperties() {
/* 225 */     return this.propertiesLoader.getPropertiesHandler();
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateDifficulty() {
/* 230 */     setDifficulty((getProperties()).difficulty, true);
/*     */   }
/*     */ 
/*     */   
/*     */   public SystemDetails addExtraSystemDetails(SystemDetails details) {
/* 235 */     details.addSection("Is Modded", () -> getModStatus().getMessage());
/* 236 */     details.addSection("Type", () -> "Dedicated Server (map_server.txt)");
/* 237 */     return details;
/*     */   }
/*     */ 
/*     */   
/*     */   public void dumpProperties(Path file) throws IOException {
/* 242 */     ServerPropertiesHandler serverPropertiesHandler = getProperties();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 256 */     Writer writer = Files.newBufferedWriter(file, new java.nio.file.OpenOption[0]);
/*     */     
/*     */     try { writer.write(String.format(Locale.ROOT, "sync-chunk-writes=%s%n", new Object[] { Boolean.valueOf(serverPropertiesHandler.syncChunkWrites) }));
/*     */       writer.write(String.format(Locale.ROOT, "gamemode=%s%n", new Object[] { serverPropertiesHandler.gameMode }));
/*     */       writer.write(String.format(Locale.ROOT, "spawn-monsters=%s%n", new Object[] { Boolean.valueOf(serverPropertiesHandler.spawnMonsters) }));
/*     */       writer.write(String.format(Locale.ROOT, "entity-broadcast-range-percentage=%d%n", new Object[] { Integer.valueOf(serverPropertiesHandler.entityBroadcastRangePercentage) }));
/*     */       writer.write(String.format(Locale.ROOT, "max-world-size=%d%n", new Object[] { Integer.valueOf(serverPropertiesHandler.maxWorldSize) }));
/*     */       writer.write(String.format(Locale.ROOT, "view-distance=%d%n", new Object[] { Integer.valueOf(serverPropertiesHandler.viewDistance) }));
/*     */       writer.write(String.format(Locale.ROOT, "simulation-distance=%d%n", new Object[] { Integer.valueOf(serverPropertiesHandler.simulationDistance) }));
/*     */       writer.write(String.format(Locale.ROOT, "generate-structures=%s%n", new Object[] { Boolean.valueOf(serverPropertiesHandler.generatorOptions.shouldGenerateStructures()) }));
/*     */       writer.write(String.format(Locale.ROOT, "use-native=%s%n", new Object[] { Boolean.valueOf(serverPropertiesHandler.useNativeTransport) }));
/*     */       writer.write(String.format(Locale.ROOT, "rate-limit=%d%n", new Object[] { Integer.valueOf(serverPropertiesHandler.rateLimit) }));
/* 268 */       if (writer != null) writer.close();  }
/*     */     catch (Throwable throwable) { if (writer != null)
/*     */         try {
/*     */           writer.close();
/*     */         } catch (Throwable throwable1) {
/*     */           throwable.addSuppressed(throwable1);
/*     */         }   throw throwable; }
/* 275 */      } public void exit() { if (this.filterer != null) {
/* 276 */       this.filterer.close();
/*     */     }
/*     */     
/* 279 */     if (this.gui != null) {
/* 280 */       this.gui.stop();
/*     */     }
/*     */     
/* 283 */     if (this.rconServer != null) {
/* 284 */       this.rconServer.stop();
/*     */     }
/*     */     
/* 287 */     if (this.queryResponseHandler != null) {
/* 288 */       this.queryResponseHandler.stop();
/*     */     } }
/*     */ 
/*     */ 
/*     */   
/*     */   public void tickNetworkIo() {
/* 294 */     super.tickNetworkIo();
/* 295 */     executeQueuedCommands();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isWorldAllowed(World world) {
/* 300 */     return (world.getRegistryKey() == World.NETHER) ? (getProperties()).allowNether : true;
/*     */   }
/*     */   
/*     */   public void enqueueCommand(String command, ServerCommandSource commandSource) {
/* 304 */     this.commandQueue.add(new PendingServerCommand(command, commandSource));
/*     */   }
/*     */   
/*     */   public void executeQueuedCommands() {
/* 308 */     while (!this.commandQueue.isEmpty()) {
/* 309 */       PendingServerCommand pendingServerCommand = this.commandQueue.remove(0);
/* 310 */       getCommandManager().executeWithPrefix(pendingServerCommand.source, pendingServerCommand.command);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isDedicated() {
/* 316 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getRateLimit() {
/* 321 */     return (getProperties()).rateLimit;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isUsingNativeTransport() {
/* 326 */     return (getProperties()).useNativeTransport;
/*     */   }
/*     */   
/*     */   public DedicatedPlayerManager getPlayerManager() {
/* 330 */     return (DedicatedPlayerManager)super.getPlayerManager();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isRemote() {
/* 335 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getHostname() {
/* 340 */     return getServerIp();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPort() {
/* 345 */     return getServerPort();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getMotd() {
/* 350 */     return getServerMotd();
/*     */   }
/*     */   
/*     */   public void createGui() {
/* 354 */     if (this.gui == null) {
/* 355 */       this.gui = DedicatedServerGui.create(this);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasGui() {
/* 361 */     return (this.gui != null);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean areCommandBlocksEnabled() {
/* 366 */     return (getProperties()).enableCommandBlock;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSpawnProtectionRadius() {
/* 371 */     return (getProperties()).spawnProtection;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isSpawnProtected(ServerWorld world, BlockPos pos, PlayerEntity player) {
/* 376 */     if (world.getRegistryKey() != World.OVERWORLD)
/* 377 */       return false; 
/* 378 */     if (getPlayerManager().getOpList().isEmpty())
/* 379 */       return false; 
/* 380 */     if (getPlayerManager().isOperator(player.getGameProfile()))
/* 381 */       return false; 
/* 382 */     if (getSpawnProtectionRadius() <= 0) {
/* 383 */       return false;
/*     */     }
/* 385 */     BlockPos blockPos = world.getSpawnPos();
/* 386 */     int i = MathHelper.abs(pos.getX() - blockPos.getX());
/* 387 */     int j = MathHelper.abs(pos.getZ() - blockPos.getZ());
/* 388 */     int k = Math.max(i, j);
/* 389 */     return (k <= getSpawnProtectionRadius());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean acceptsStatusQuery() {
/* 395 */     return (getProperties()).enableStatus;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hideOnlinePlayers() {
/* 400 */     return (getProperties()).hideOnlinePlayers;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getOpPermissionLevel() {
/* 405 */     return (getProperties()).opPermissionLevel;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getFunctionPermissionLevel() {
/* 410 */     return (getProperties()).functionPermissionLevel;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPlayerIdleTimeout(int playerIdleTimeout) {
/* 415 */     super.setPlayerIdleTimeout(playerIdleTimeout);
/* 416 */     this.propertiesLoader.apply(serverPropertiesHandler -> (ServerPropertiesHandler)serverPropertiesHandler.playerIdleTimeout.set((DynamicRegistryManager)getRegistryManager(), Integer.valueOf(i)));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldBroadcastRconToOps() {
/* 421 */     return (getProperties()).broadcastRconToOps;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldBroadcastConsoleToOps() {
/* 426 */     return (getProperties()).broadcastConsoleToOps;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxWorldBorderRadius() {
/* 431 */     return (getProperties()).maxWorldSize;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getNetworkCompressionThreshold() {
/* 436 */     return (getProperties()).networkCompressionThreshold;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldEnforceSecureProfile() {
/* 441 */     ServerPropertiesHandler serverPropertiesHandler = getProperties();
/* 442 */     return (serverPropertiesHandler.enforceSecureProfile && serverPropertiesHandler.onlineMode && this.apiServices.providesProfileKeys());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldLogIps() {
/* 447 */     return (getProperties()).logIps;
/*     */   }
/*     */   
/*     */   protected boolean convertData() {
/* 451 */     boolean bl = false;
/*     */     int i;
/* 453 */     for (i = 0; !bl && i <= 2; i++) {
/* 454 */       if (i > 0) {
/* 455 */         LOGGER.warn("Encountered a problem while converting the user banlist, retrying in a few seconds");
/* 456 */         sleepFiveSeconds();
/*     */       } 
/*     */       
/* 459 */       bl = ServerConfigHandler.convertBannedPlayers(this);
/*     */     } 
/*     */     
/* 462 */     boolean bl2 = false;
/*     */     
/* 464 */     for (i = 0; !bl2 && i <= 2; i++) {
/* 465 */       if (i > 0) {
/* 466 */         LOGGER.warn("Encountered a problem while converting the ip banlist, retrying in a few seconds");
/* 467 */         sleepFiveSeconds();
/*     */       } 
/*     */       
/* 470 */       bl2 = ServerConfigHandler.convertBannedIps(this);
/*     */     } 
/*     */     
/* 473 */     boolean bl3 = false;
/*     */     
/* 475 */     for (i = 0; !bl3 && i <= 2; i++) {
/* 476 */       if (i > 0) {
/* 477 */         LOGGER.warn("Encountered a problem while converting the op list, retrying in a few seconds");
/* 478 */         sleepFiveSeconds();
/*     */       } 
/*     */       
/* 481 */       bl3 = ServerConfigHandler.convertOperators(this);
/*     */     } 
/*     */     
/* 484 */     boolean bl4 = false;
/*     */     
/* 486 */     for (i = 0; !bl4 && i <= 2; i++) {
/* 487 */       if (i > 0) {
/* 488 */         LOGGER.warn("Encountered a problem while converting the whitelist, retrying in a few seconds");
/* 489 */         sleepFiveSeconds();
/*     */       } 
/*     */       
/* 492 */       bl4 = ServerConfigHandler.convertWhitelist(this);
/*     */     } 
/*     */     
/* 495 */     boolean bl5 = false;
/*     */     
/* 497 */     for (i = 0; !bl5 && i <= 2; i++) {
/* 498 */       if (i > 0) {
/* 499 */         LOGGER.warn("Encountered a problem while converting the player save files, retrying in a few seconds");
/* 500 */         sleepFiveSeconds();
/*     */       } 
/*     */       
/* 503 */       bl5 = ServerConfigHandler.convertPlayerFiles(this);
/*     */     } 
/*     */     
/* 506 */     return (bl || bl2 || bl3 || bl4 || bl5);
/*     */   }
/*     */   
/*     */   private void sleepFiveSeconds() {
/*     */     try {
/* 511 */       Thread.sleep(5000L);
/* 512 */     } catch (InterruptedException interruptedException) {
/*     */       return;
/*     */     } 
/*     */   }
/*     */   public long getMaxTickTime() {
/* 517 */     return (getProperties()).maxTickTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxChainedNeighborUpdates() {
/* 522 */     return (getProperties()).maxChainedNeighborUpdates;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getPlugins() {
/* 527 */     return "";
/*     */   }
/*     */ 
/*     */   
/*     */   public String executeRconCommand(String command) {
/* 532 */     this.rconCommandOutput.clear();
/* 533 */     submitAndJoin(() -> getCommandManager().executeWithPrefix(this.rconCommandOutput.createRconCommandSource(), string));
/* 534 */     return this.rconCommandOutput.asString();
/*     */   }
/*     */   
/*     */   public void setUseWhitelist(boolean useWhitelist) {
/* 538 */     this.propertiesLoader.apply(serverPropertiesHandler -> (ServerPropertiesHandler)serverPropertiesHandler.whiteList.set((DynamicRegistryManager)getRegistryManager(), Boolean.valueOf(bl)));
/*     */   }
/*     */ 
/*     */   
/*     */   public void shutdown() {
/* 543 */     super.shutdown();
/* 544 */     Util.shutdownExecutors();
/* 545 */     SkullBlockEntity.clearServices();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isHost(GameProfile profile) {
/* 550 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public int adjustTrackingDistance(int initialDistance) {
/* 555 */     return (getProperties()).entityBroadcastRangePercentage * initialDistance / 100;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getLevelName() {
/* 560 */     return this.session.getDirectoryName();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean syncChunkWrites() {
/* 565 */     return (this.propertiesLoader.getPropertiesHandler()).syncChunkWrites;
/*     */   }
/*     */ 
/*     */   
/*     */   public TextStream createFilterer(ServerPlayerEntity player) {
/* 570 */     return (this.filterer != null) ? this.filterer.createFilterer(player.getGameProfile()) : TextStream.UNFILTERED;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public GameMode getForcedGameMode() {
/* 576 */     return (this.propertiesLoader.getPropertiesHandler()).forceGameMode ? this.saveProperties.getGameMode() : null;
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<MinecraftServer.ServerResourcePackProperties> getResourcePackProperties() {
/* 581 */     return (this.propertiesLoader.getPropertiesHandler()).serverResourcePackProperties;
/*     */   }
/*     */ 
/*     */   
/*     */   public void endTickMetrics() {
/* 586 */     super.endTickMetrics();
/* 587 */     this.subscriptionTracker.tick(getTicks());
/*     */   }
/*     */ 
/*     */   
/*     */   public DebugSampleLog getDebugSampleLog() {
/* 592 */     return (DebugSampleLog)this.debugSampleLog;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldPushTickTimeLog() {
/* 597 */     return this.subscriptionTracker.shouldPush(DebugSampleType.TICK_TIME);
/*     */   }
/*     */ 
/*     */   
/*     */   public void subscribeToDebugSample(ServerPlayerEntity player, DebugSampleType type) {
/* 602 */     this.subscriptionTracker.addPlayer(player, type);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean acceptsTransfers() {
/* 607 */     return (this.propertiesLoader.getPropertiesHandler()).acceptsTransfers;
/*     */   }
/*     */ 
/*     */   
/*     */   public ServerLinks getServerLinks() {
/* 612 */     return this.serverLinks;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPauseWhenEmptySeconds() {
/* 617 */     return (this.propertiesLoader.getPropertiesHandler()).pauseWhenEmptySeconds;
/*     */   }
/*     */   
/*     */   private static ServerLinks loadServerLinks(ServerPropertiesLoader propertiesLoader) {
/* 621 */     Optional<URI> optional = parseBugReportLink(propertiesLoader.getPropertiesHandler());
/* 622 */     return optional.<ServerLinks>map(uri -> new ServerLinks(List.of(ServerLinks.Known.BUG_REPORT.createEntry(uri)))).orElse(ServerLinks.EMPTY);
/*     */   }
/*     */   
/*     */   private static Optional<URI> parseBugReportLink(ServerPropertiesHandler propertiesHandler) {
/* 626 */     String string = propertiesHandler.bugReportLink;
/* 627 */     if (string.isEmpty()) {
/* 628 */       return Optional.empty();
/*     */     }
/*     */     try {
/* 631 */       return Optional.of(Util.validateUri(string));
/* 632 */     } catch (Exception exception) {
/* 633 */       LOGGER.warn("Failed to parse bug link {}", string, exception);
/* 634 */       return Optional.empty();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\dedicated\MinecraftDedicatedServer.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */