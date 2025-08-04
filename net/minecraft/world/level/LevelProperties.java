/*     */ package net.minecraft.world.level;
/*     */ 
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.google.common.collect.Sets;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Decoder;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import com.mojang.serialization.DynamicLike;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.Lifecycle;
/*     */ import java.util.HashSet;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.UUID;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.SharedConstants;
/*     */ import net.minecraft.entity.boss.dragon.EnderDragonFight;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtHelper;
/*     */ import net.minecraft.nbt.NbtList;
/*     */ import net.minecraft.nbt.NbtOps;
/*     */ import net.minecraft.nbt.NbtString;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.registry.RegistryOps;
/*     */ import net.minecraft.resource.DataConfiguration;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.Uuids;
/*     */ import net.minecraft.util.crash.CrashReportSection;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.world.Difficulty;
/*     */ import net.minecraft.world.GameMode;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.HeightLimitView;
/*     */ import net.minecraft.world.SaveProperties;
/*     */ import net.minecraft.world.border.WorldBorder;
/*     */ import net.minecraft.world.gen.GeneratorOptions;
/*     */ import net.minecraft.world.level.storage.SaveVersionInfo;
/*     */ import net.minecraft.world.timer.Timer;
/*     */ import net.minecraft.world.timer.TimerCallbackSerializer;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class LevelProperties
/*     */   implements ServerWorldProperties, SaveProperties
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   public static final String LEVEL_NAME_KEY = "LevelName";
/*     */   protected static final String PLAYER_KEY = "Player";
/*     */   protected static final String WORLD_GEN_SETTINGS_KEY = "WorldGenSettings";
/*     */   private LevelInfo levelInfo;
/*     */   private final GeneratorOptions generatorOptions;
/*     */   private final SpecialProperty specialProperty;
/*     */   private final Lifecycle lifecycle;
/*     */   private BlockPos spawnPos;
/*     */   private float spawnAngle;
/*     */   private long time;
/*     */   private long timeOfDay;
/*     */   @Nullable
/*     */   private final NbtCompound playerData;
/*     */   private final int version;
/*     */   private int clearWeatherTime;
/*     */   private boolean raining;
/*     */   private int rainTime;
/*     */   private boolean thundering;
/*     */   private int thunderTime;
/*     */   private boolean initialized;
/*     */   private boolean difficultyLocked;
/*     */   private WorldBorder.Properties worldBorder;
/*     */   private EnderDragonFight.Data dragonFight;
/*     */   @Nullable
/*     */   private NbtCompound customBossEvents;
/*     */   private int wanderingTraderSpawnDelay;
/*     */   private int wanderingTraderSpawnChance;
/*     */   @Nullable
/*     */   private UUID wanderingTraderId;
/*     */   private final Set<String> serverBrands;
/*     */   private boolean modded;
/*     */   private final Set<String> removedFeatures;
/*     */   private final Timer<MinecraftServer> scheduledEvents;
/*     */   
/*     */   private LevelProperties(@Nullable NbtCompound playerData, boolean modded, BlockPos spawnPos, float spawnAngle, long time, long timeOfDay, int version, int clearWeatherTime, int rainTime, boolean raining, int thunderTime, boolean thundering, boolean initialized, boolean difficultyLocked, WorldBorder.Properties worldBorder, int wanderingTraderSpawnDelay, int wanderingTraderSpawnChance, @Nullable UUID wanderingTraderId, Set<String> serverBrands, Set<String> removedFeatures, Timer<MinecraftServer> scheduledEvents, @Nullable NbtCompound customBossEvents, EnderDragonFight.Data dragonFight, LevelInfo levelInfo, GeneratorOptions generatorOptions, SpecialProperty specialProperty, Lifecycle lifecycle) {
/* 106 */     this.modded = modded;
/* 107 */     this.spawnPos = spawnPos;
/* 108 */     this.spawnAngle = spawnAngle;
/* 109 */     this.time = time;
/* 110 */     this.timeOfDay = timeOfDay;
/* 111 */     this.version = version;
/* 112 */     this.clearWeatherTime = clearWeatherTime;
/* 113 */     this.rainTime = rainTime;
/* 114 */     this.raining = raining;
/* 115 */     this.thunderTime = thunderTime;
/* 116 */     this.thundering = thundering;
/* 117 */     this.initialized = initialized;
/* 118 */     this.difficultyLocked = difficultyLocked;
/* 119 */     this.worldBorder = worldBorder;
/* 120 */     this.wanderingTraderSpawnDelay = wanderingTraderSpawnDelay;
/* 121 */     this.wanderingTraderSpawnChance = wanderingTraderSpawnChance;
/* 122 */     this.wanderingTraderId = wanderingTraderId;
/* 123 */     this.serverBrands = serverBrands;
/* 124 */     this.removedFeatures = removedFeatures;
/* 125 */     this.playerData = playerData;
/* 126 */     this.scheduledEvents = scheduledEvents;
/* 127 */     this.customBossEvents = customBossEvents;
/* 128 */     this.dragonFight = dragonFight;
/* 129 */     this.levelInfo = levelInfo;
/* 130 */     this.generatorOptions = generatorOptions;
/* 131 */     this.specialProperty = specialProperty;
/* 132 */     this.lifecycle = lifecycle;
/*     */   }
/*     */   
/*     */   public LevelProperties(LevelInfo levelInfo, GeneratorOptions generatorOptions, SpecialProperty specialProperty, Lifecycle lifecycle) {
/* 136 */     this(null, false, BlockPos.ORIGIN, 0.0F, 0L, 0L, 19133, 0, 0, false, 0, false, false, false, WorldBorder.DEFAULT_BORDER, 0, 0, null, 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 155 */         Sets.newLinkedHashSet(), new HashSet<>(), new Timer(TimerCallbackSerializer.INSTANCE), null, EnderDragonFight.Data.DEFAULT, levelInfo
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 160 */         .withCopiedGameRules(), generatorOptions, specialProperty, lifecycle);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> LevelProperties readProperties(Dynamic<T> dynamic, LevelInfo info, SpecialProperty specialProperty, GeneratorOptions generatorOptions, Lifecycle lifecycle) {
/* 170 */     long l = dynamic.get("Time").asLong(0L);
/*     */     
/* 172 */     Objects.requireNonNull(NbtCompound.CODEC);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 197 */     Objects.requireNonNull(LOGGER); return new LevelProperties(dynamic.get("Player").flatMap(NbtCompound.CODEC::parse).result().orElse(null), dynamic.get("WasModded").asBoolean(false), new BlockPos(dynamic.get("SpawnX").asInt(0), dynamic.get("SpawnY").asInt(0), dynamic.get("SpawnZ").asInt(0)), dynamic.get("SpawnAngle").asFloat(0.0F), l, dynamic.get("DayTime").asLong(l), SaveVersionInfo.fromDynamic(dynamic).getLevelFormatVersion(), dynamic.get("clearWeatherTime").asInt(0), dynamic.get("rainTime").asInt(0), dynamic.get("raining").asBoolean(false), dynamic.get("thunderTime").asInt(0), dynamic.get("thundering").asBoolean(false), dynamic.get("initialized").asBoolean(true), dynamic.get("DifficultyLocked").asBoolean(false), WorldBorder.Properties.fromDynamic((DynamicLike)dynamic, WorldBorder.DEFAULT_BORDER), dynamic.get("WanderingTraderSpawnDelay").asInt(0), dynamic.get("WanderingTraderSpawnChance").asInt(0), dynamic.get("WanderingTraderId").read((Decoder)Uuids.INT_STREAM_CODEC).result().orElse(null), (Set<String>)dynamic.get("ServerBrands").asStream().flatMap(dynamic -> dynamic.asString().result().stream()).collect(Collectors.toCollection(Sets::newLinkedHashSet)), (Set<String>)dynamic.get("removed_features").asStream().flatMap(dynamic -> dynamic.asString().result().stream()).collect(Collectors.toSet()), new Timer(TimerCallbackSerializer.INSTANCE, dynamic.get("ScheduledEvents").asStream()), (NbtCompound)dynamic.get("CustomBossEvents").orElseEmptyMap().getValue(), dynamic.get("DragonFight").read((Decoder)EnderDragonFight.Data.CODEC).resultOrPartial(LOGGER::error).orElse(EnderDragonFight.Data.DEFAULT), info, generatorOptions, specialProperty, lifecycle);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NbtCompound cloneWorldNbt(DynamicRegistryManager registryManager, @Nullable NbtCompound playerNbt) {
/* 207 */     if (playerNbt == null) {
/* 208 */       playerNbt = this.playerData;
/*     */     }
/*     */     
/* 211 */     NbtCompound nbtCompound = new NbtCompound();
/* 212 */     updateProperties(registryManager, nbtCompound, playerNbt);
/* 213 */     return nbtCompound;
/*     */   }
/*     */   
/*     */   private void updateProperties(DynamicRegistryManager registryManager, NbtCompound levelNbt, @Nullable NbtCompound playerNbt) {
/* 217 */     levelNbt.put("ServerBrands", (NbtElement)createStringList(this.serverBrands));
/* 218 */     levelNbt.putBoolean("WasModded", this.modded);
/* 219 */     if (!this.removedFeatures.isEmpty()) {
/* 220 */       levelNbt.put("removed_features", (NbtElement)createStringList(this.removedFeatures));
/*     */     }
/*     */     
/* 223 */     NbtCompound nbtCompound = new NbtCompound();
/* 224 */     nbtCompound.putString("Name", SharedConstants.getGameVersion().name());
/* 225 */     nbtCompound.putInt("Id", SharedConstants.getGameVersion().dataVersion().id());
/* 226 */     nbtCompound.putBoolean("Snapshot", !SharedConstants.getGameVersion().stable());
/* 227 */     nbtCompound.putString("Series", SharedConstants.getGameVersion().dataVersion().series());
/* 228 */     levelNbt.put("Version", (NbtElement)nbtCompound);
/* 229 */     NbtHelper.putDataVersion(levelNbt);
/* 230 */     RegistryOps registryOps = registryManager.getOps((DynamicOps)NbtOps.INSTANCE);
/*     */     
/* 232 */     Objects.requireNonNull(LOGGER); WorldGenSettings.<T>encode((DynamicOps<T>)registryOps, this.generatorOptions, registryManager).resultOrPartial(Util.addPrefix("WorldGenSettings: ", LOGGER::error))
/* 233 */       .ifPresent(nbtElement -> nbtCompound.put("WorldGenSettings", nbtElement));
/* 234 */     levelNbt.putInt("GameType", this.levelInfo.getGameMode().getIndex());
/* 235 */     levelNbt.putInt("SpawnX", this.spawnPos.getX());
/* 236 */     levelNbt.putInt("SpawnY", this.spawnPos.getY());
/* 237 */     levelNbt.putInt("SpawnZ", this.spawnPos.getZ());
/* 238 */     levelNbt.putFloat("SpawnAngle", this.spawnAngle);
/* 239 */     levelNbt.putLong("Time", this.time);
/* 240 */     levelNbt.putLong("DayTime", this.timeOfDay);
/* 241 */     levelNbt.putLong("LastPlayed", Util.getEpochTimeMs());
/* 242 */     levelNbt.putString("LevelName", this.levelInfo.getLevelName());
/* 243 */     levelNbt.putInt("version", 19133);
/* 244 */     levelNbt.putInt("clearWeatherTime", this.clearWeatherTime);
/* 245 */     levelNbt.putInt("rainTime", this.rainTime);
/* 246 */     levelNbt.putBoolean("raining", this.raining);
/* 247 */     levelNbt.putInt("thunderTime", this.thunderTime);
/* 248 */     levelNbt.putBoolean("thundering", this.thundering);
/* 249 */     levelNbt.putBoolean("hardcore", this.levelInfo.isHardcore());
/* 250 */     levelNbt.putBoolean("allowCommands", this.levelInfo.areCommandsAllowed());
/* 251 */     levelNbt.putBoolean("initialized", this.initialized);
/* 252 */     this.worldBorder.writeNbt(levelNbt);
/* 253 */     levelNbt.putByte("Difficulty", (byte)this.levelInfo.getDifficulty().getId());
/* 254 */     levelNbt.putBoolean("DifficultyLocked", this.difficultyLocked);
/* 255 */     levelNbt.put("GameRules", (NbtElement)this.levelInfo.getGameRules().toNbt());
/* 256 */     levelNbt.put("DragonFight", EnderDragonFight.Data.CODEC, this.dragonFight);
/* 257 */     if (playerNbt != null) {
/* 258 */       levelNbt.put("Player", (NbtElement)playerNbt);
/*     */     }
/*     */     
/* 261 */     levelNbt.copyFromCodec(DataConfiguration.MAP_CODEC, this.levelInfo.getDataConfiguration());
/* 262 */     if (this.customBossEvents != null) {
/* 263 */       levelNbt.put("CustomBossEvents", (NbtElement)this.customBossEvents);
/*     */     }
/*     */     
/* 266 */     levelNbt.put("ScheduledEvents", (NbtElement)this.scheduledEvents.toNbt());
/* 267 */     levelNbt.putInt("WanderingTraderSpawnDelay", this.wanderingTraderSpawnDelay);
/* 268 */     levelNbt.putInt("WanderingTraderSpawnChance", this.wanderingTraderSpawnChance);
/* 269 */     levelNbt.putNullable("WanderingTraderId", Uuids.INT_STREAM_CODEC, this.wanderingTraderId);
/*     */   }
/*     */   
/*     */   private static NbtList createStringList(Set<String> strings) {
/* 273 */     NbtList nbtList = new NbtList();
/* 274 */     Objects.requireNonNull(nbtList); strings.stream().map(NbtString::of).forEach(nbtList::add);
/* 275 */     return nbtList;
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockPos getSpawnPos() {
/* 280 */     return this.spawnPos;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getSpawnAngle() {
/* 285 */     return this.spawnAngle;
/*     */   }
/*     */ 
/*     */   
/*     */   public long getTime() {
/* 290 */     return this.time;
/*     */   }
/*     */ 
/*     */   
/*     */   public long getTimeOfDay() {
/* 295 */     return this.timeOfDay;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public NbtCompound getPlayerData() {
/* 301 */     return this.playerData;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTime(long time) {
/* 306 */     this.time = time;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTimeOfDay(long timeOfDay) {
/* 311 */     this.timeOfDay = timeOfDay;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setSpawnPos(BlockPos pos, float angle) {
/* 316 */     this.spawnPos = pos.toImmutable();
/* 317 */     this.spawnAngle = angle;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getLevelName() {
/* 322 */     return this.levelInfo.getLevelName();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getVersion() {
/* 327 */     return this.version;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getClearWeatherTime() {
/* 332 */     return this.clearWeatherTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setClearWeatherTime(int clearWeatherTime) {
/* 337 */     this.clearWeatherTime = clearWeatherTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isThundering() {
/* 342 */     return this.thundering;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setThundering(boolean thundering) {
/* 347 */     this.thundering = thundering;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getThunderTime() {
/* 352 */     return this.thunderTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setThunderTime(int thunderTime) {
/* 357 */     this.thunderTime = thunderTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isRaining() {
/* 362 */     return this.raining;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRaining(boolean raining) {
/* 367 */     this.raining = raining;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getRainTime() {
/* 372 */     return this.rainTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRainTime(int rainTime) {
/* 377 */     this.rainTime = rainTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public GameMode getGameMode() {
/* 382 */     return this.levelInfo.getGameMode();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setGameMode(GameMode gameMode) {
/* 387 */     this.levelInfo = this.levelInfo.withGameMode(gameMode);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isHardcore() {
/* 392 */     return this.levelInfo.isHardcore();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean areCommandsAllowed() {
/* 397 */     return this.levelInfo.areCommandsAllowed();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isInitialized() {
/* 402 */     return this.initialized;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setInitialized(boolean initialized) {
/* 407 */     this.initialized = initialized;
/*     */   }
/*     */ 
/*     */   
/*     */   public GameRules getGameRules() {
/* 412 */     return this.levelInfo.getGameRules();
/*     */   }
/*     */ 
/*     */   
/*     */   public WorldBorder.Properties getWorldBorder() {
/* 417 */     return this.worldBorder;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setWorldBorder(WorldBorder.Properties worldBorder) {
/* 422 */     this.worldBorder = worldBorder;
/*     */   }
/*     */ 
/*     */   
/*     */   public Difficulty getDifficulty() {
/* 427 */     return this.levelInfo.getDifficulty();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setDifficulty(Difficulty difficulty) {
/* 432 */     this.levelInfo = this.levelInfo.withDifficulty(difficulty);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isDifficultyLocked() {
/* 437 */     return this.difficultyLocked;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setDifficultyLocked(boolean difficultyLocked) {
/* 442 */     this.difficultyLocked = difficultyLocked;
/*     */   }
/*     */ 
/*     */   
/*     */   public Timer<MinecraftServer> getScheduledEvents() {
/* 447 */     return this.scheduledEvents;
/*     */   }
/*     */ 
/*     */   
/*     */   public void populateCrashReport(CrashReportSection reportSection, HeightLimitView world) {
/* 452 */     super.populateCrashReport(reportSection, world);
/* 453 */     populateCrashReport(reportSection);
/*     */   }
/*     */ 
/*     */   
/*     */   public GeneratorOptions getGeneratorOptions() {
/* 458 */     return this.generatorOptions;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isFlatWorld() {
/* 463 */     return (this.specialProperty == SpecialProperty.FLAT);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isDebugWorld() {
/* 468 */     return (this.specialProperty == SpecialProperty.DEBUG);
/*     */   }
/*     */ 
/*     */   
/*     */   public Lifecycle getLifecycle() {
/* 473 */     return this.lifecycle;
/*     */   }
/*     */ 
/*     */   
/*     */   public EnderDragonFight.Data getDragonFight() {
/* 478 */     return this.dragonFight;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setDragonFight(EnderDragonFight.Data dragonFight) {
/* 483 */     this.dragonFight = dragonFight;
/*     */   }
/*     */ 
/*     */   
/*     */   public DataConfiguration getDataConfiguration() {
/* 488 */     return this.levelInfo.getDataConfiguration();
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateLevelInfo(DataConfiguration dataConfiguration) {
/* 493 */     this.levelInfo = this.levelInfo.withDataConfiguration(dataConfiguration);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public NbtCompound getCustomBossEvents() {
/* 499 */     return this.customBossEvents;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCustomBossEvents(@Nullable NbtCompound customBossEvents) {
/* 504 */     this.customBossEvents = customBossEvents;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWanderingTraderSpawnDelay() {
/* 509 */     return this.wanderingTraderSpawnDelay;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setWanderingTraderSpawnDelay(int wanderingTraderSpawnDelay) {
/* 514 */     this.wanderingTraderSpawnDelay = wanderingTraderSpawnDelay;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getWanderingTraderSpawnChance() {
/* 519 */     return this.wanderingTraderSpawnChance;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setWanderingTraderSpawnChance(int wanderingTraderSpawnChance) {
/* 524 */     this.wanderingTraderSpawnChance = wanderingTraderSpawnChance;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public UUID getWanderingTraderId() {
/* 530 */     return this.wanderingTraderId;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setWanderingTraderId(UUID wanderingTraderId) {
/* 535 */     this.wanderingTraderId = wanderingTraderId;
/*     */   }
/*     */ 
/*     */   
/*     */   public void addServerBrand(String brand, boolean modded) {
/* 540 */     this.serverBrands.add(brand);
/* 541 */     this.modded |= modded;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isModded() {
/* 546 */     return this.modded;
/*     */   }
/*     */ 
/*     */   
/*     */   public Set<String> getServerBrands() {
/* 551 */     return (Set<String>)ImmutableSet.copyOf(this.serverBrands);
/*     */   }
/*     */ 
/*     */   
/*     */   public Set<String> getRemovedFeatures() {
/* 556 */     return Set.copyOf(this.removedFeatures);
/*     */   }
/*     */ 
/*     */   
/*     */   public ServerWorldProperties getMainWorldProperties() {
/* 561 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public LevelInfo getLevelInfo() {
/* 566 */     return this.levelInfo.withCopiedGameRules();
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public enum SpecialProperty {
/*     */     NONE, FLAT, DEBUG;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\level\LevelProperties.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */