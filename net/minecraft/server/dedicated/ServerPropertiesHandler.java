/*     */ package net.minecraft.server.dedicated;
/*     */ 
/*     */ import com.google.common.base.Splitter;
/*     */ import com.google.common.base.Strings;
/*     */ import com.google.gson.JsonElement;
/*     */ import com.google.gson.JsonObject;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.JsonOps;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.nio.file.Path;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Properties;
/*     */ import java.util.UUID;
/*     */ import java.util.concurrent.TimeUnit;
/*     */ import java.util.regex.Pattern;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryOps;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.resource.DataConfiguration;
/*     */ import net.minecraft.resource.DataPackSettings;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.TextCodecs;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.JsonHelper;
/*     */ import net.minecraft.util.StrictJsonParser;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.Difficulty;
/*     */ import net.minecraft.world.GameMode;
/*     */ import net.minecraft.world.dimension.DimensionOptionsRegistryHolder;
/*     */ import net.minecraft.world.gen.GeneratorOptions;
/*     */ import net.minecraft.world.gen.WorldPreset;
/*     */ import net.minecraft.world.gen.WorldPresets;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ import net.minecraft.world.gen.chunk.FlatChunkGenerator;
/*     */ import net.minecraft.world.gen.chunk.FlatChunkGeneratorConfig;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ServerPropertiesHandler
/*     */   extends AbstractPropertiesHandler<ServerPropertiesHandler>
/*     */ {
/*     */   static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final Pattern SHA1_PATTERN = Pattern.compile("^[a-fA-F0-9]{40}$");
/*     */   private static final Splitter COMMA_SPLITTER = Splitter.on(',').trimResults();
/* 110 */   public final boolean onlineMode = parseBoolean("online-mode", true); public final boolean preventProxyConnections = parseBoolean("prevent-proxy-connections", false); public final String serverIp = getString("server-ip", ""); public final boolean pvp = parseBoolean("pvp", true); public final boolean allowFlight = parseBoolean("allow-flight", false); public final String motd = getString("motd", "A Minecraft Server"); public final String bugReportLink = getString("bug-report-link", ""); public final boolean forceGameMode = parseBoolean("force-gamemode", false); public final boolean enforceWhitelist = parseBoolean("enforce-whitelist", false); public final Difficulty difficulty = (Difficulty)get("difficulty", combineParser(Difficulty::byId, Difficulty::byName), Difficulty::getName, Difficulty.EASY); public final GameMode gameMode = (GameMode)get("gamemode", combineParser(GameMode::byIndex, GameMode::byId), GameMode::getId, GameMode.SURVIVAL); public final String levelName = getString("level-name", "world"); public final int serverPort = getInt("server-port", 25565); @Nullable public final Boolean announcePlayerAchievements = getDeprecatedBoolean("announce-player-achievements"); public final boolean enableQuery = parseBoolean("enable-query", false); public final int queryPort = getInt("query.port", 25565); public final boolean enableRcon = parseBoolean("enable-rcon", false); public final int rconPort = getInt("rcon.port", 25575); public final String rconPassword = getString("rcon.password", ""); public final boolean hardcore = parseBoolean("hardcore", false); public final boolean allowNether = parseBoolean("allow-nether", true); public final boolean spawnMonsters = parseBoolean("spawn-monsters", true); public final boolean useNativeTransport = parseBoolean("use-native-transport", true); public final boolean enableCommandBlock = parseBoolean("enable-command-block", false); public final int spawnProtection = getInt("spawn-protection", 16); public final int opPermissionLevel = getInt("op-permission-level", 4); public final int functionPermissionLevel = getInt("function-permission-level", 2); public final long maxTickTime = parseLong("max-tick-time", TimeUnit.MINUTES.toMillis(1L)); public final int maxChainedNeighborUpdates = getInt("max-chained-neighbor-updates", 1000000); public final int rateLimit = getInt("rate-limit", 0); public final int viewDistance = getInt("view-distance", 10); public final int simulationDistance = getInt("simulation-distance", 10); public final int maxPlayers = getInt("max-players", 20); public final int networkCompressionThreshold = getInt("network-compression-threshold", 256); public final boolean broadcastRconToOps = parseBoolean("broadcast-rcon-to-ops", true); public final boolean broadcastConsoleToOps = parseBoolean("broadcast-console-to-ops", true); public final int maxWorldSize; public final boolean syncChunkWrites; public final String regionFileCompression; public final boolean enableJmxMonitoring; public final boolean enableStatus; public final boolean hideOnlinePlayers; public final int entityBroadcastRangePercentage; public final String textFilteringConfig; public final int textFilteringVersion; public ServerPropertiesHandler(Properties properties) { super(properties); this.maxWorldSize = transformedParseInt("max-world-size", maxWorldSize -> Integer.valueOf(MathHelper.clamp(maxWorldSize.intValue(), 1, 29999984)), 29999984); this.syncChunkWrites = parseBoolean("sync-chunk-writes", true); this.regionFileCompression = getString("region-file-compression", "deflate"); this.enableJmxMonitoring = parseBoolean("enable-jmx-monitoring", false); this.enableStatus = parseBoolean("enable-status", true); this.hideOnlinePlayers = parseBoolean("hide-online-players", false); this.entityBroadcastRangePercentage = transformedParseInt("entity-broadcast-range-percentage", percentage -> Integer.valueOf(MathHelper.clamp(percentage.intValue(), 10, 1000)), 100); this.textFilteringConfig = getString("text-filtering-config", ""); this.textFilteringVersion = getInt("text-filtering-version", 0); this.playerIdleTimeout = intAccessor("player-idle-timeout", 0); this.whiteList = booleanAccessor("white-list", false); this.enforceSecureProfile = parseBoolean("enforce-secure-profile", true); this.logIps = parseBoolean("log-ips", true); this.pauseWhenEmptySeconds = getInt("pause-when-empty-seconds", 60); this.acceptsTransfers = parseBoolean("accepts-transfers", false);
/* 111 */     String string = getString("level-seed", "");
/* 112 */     boolean bl = parseBoolean("generate-structures", true);
/* 113 */     long l = GeneratorOptions.parseSeed(string).orElse(GeneratorOptions.getRandomSeed());
/* 114 */     this.generatorOptions = new GeneratorOptions(l, bl, false);
/* 115 */     this
/*     */       
/* 117 */       .worldGenProperties = new WorldGenProperties((JsonObject)get("generator-settings", generatorSettings -> JsonHelper.deserialize(!generatorSettings.isEmpty() ? generatorSettings : "{}"), new JsonObject()), (String)get("level-type", type -> type.toLowerCase(Locale.ROOT), WorldPresets.DEFAULT.getValue().toString()));
/*     */     
/* 119 */     this.serverResourcePackProperties = getServerResourcePackProperties(
/* 120 */         getString("resource-pack-id", ""), 
/* 121 */         getString("resource-pack", ""), 
/* 122 */         getString("resource-pack-sha1", ""), 
/* 123 */         getDeprecatedString("resource-pack-hash"), 
/* 124 */         parseBoolean("require-resource-pack", false), 
/* 125 */         getString("resource-pack-prompt", ""));
/*     */     
/* 127 */     this.dataPackSettings = parseDataPackSettings(
/* 128 */         getString("initial-enabled-packs", String.join(",", DataConfiguration.SAFE_MODE.dataPacks().getEnabled())), 
/* 129 */         getString("initial-disabled-packs", String.join(",", DataConfiguration.SAFE_MODE.dataPacks().getDisabled()))); }
/*     */   
/*     */   public final Optional<MinecraftServer.ServerResourcePackProperties> serverResourcePackProperties; public final DataPackSettings dataPackSettings; public final AbstractPropertiesHandler<ServerPropertiesHandler>.PropertyAccessor<Integer> playerIdleTimeout; public final AbstractPropertiesHandler<ServerPropertiesHandler>.PropertyAccessor<Boolean> whiteList; public final boolean enforceSecureProfile; public final boolean logIps; public final int pauseWhenEmptySeconds; private final WorldGenProperties worldGenProperties; public final GeneratorOptions generatorOptions; public boolean acceptsTransfers;
/*     */   
/*     */   public static ServerPropertiesHandler load(Path path) {
/* 134 */     return new ServerPropertiesHandler(loadProperties(path));
/*     */   }
/*     */   
/*     */   protected ServerPropertiesHandler create(DynamicRegistryManager dynamicRegistryManager, Properties properties) {
/* 138 */     return new ServerPropertiesHandler(properties);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static Text parseResourcePackPrompt(String prompt) {
/* 143 */     if (!Strings.isNullOrEmpty(prompt)) {
/*     */       try {
/* 145 */         JsonElement jsonElement = StrictJsonParser.parse(prompt);
/* 146 */         return TextCodecs.CODEC.parse((DynamicOps)DynamicRegistryManager.EMPTY.getOps((DynamicOps)JsonOps.INSTANCE), jsonElement)
/*     */           
/* 148 */           .resultOrPartial(string2 -> LOGGER.warn("Failed to parse resource pack prompt '{}': {}", string, string2)).orElse(null);
/*     */       }
/* 150 */       catch (Exception exception) {
/* 151 */         LOGGER.warn("Failed to parse resource pack prompt '{}'", prompt, exception);
/*     */       } 
/*     */     }
/*     */     
/* 155 */     return null;
/*     */   }
/*     */   
/*     */   private static Optional<MinecraftServer.ServerResourcePackProperties> getServerResourcePackProperties(String id, String url, String sha1, @Nullable String hash, boolean required, String prompt) {
/*     */     String string;
/*     */     UUID uUID;
/* 161 */     if (url.isEmpty()) {
/* 162 */       return Optional.empty();
/*     */     }
/*     */     
/* 165 */     if (!sha1.isEmpty()) {
/* 166 */       string = sha1;
/* 167 */       if (!Strings.isNullOrEmpty(hash)) {
/* 168 */         LOGGER.warn("resource-pack-hash is deprecated and found along side resource-pack-sha1. resource-pack-hash will be ignored.");
/*     */       }
/* 170 */     } else if (!Strings.isNullOrEmpty(hash)) {
/* 171 */       LOGGER.warn("resource-pack-hash is deprecated. Please use resource-pack-sha1 instead.");
/* 172 */       string = hash;
/*     */     } else {
/* 174 */       string = "";
/*     */     } 
/*     */     
/* 177 */     if (string.isEmpty()) {
/* 178 */       LOGGER.warn("You specified a resource pack without providing a sha1 hash. Pack will be updated on the client only if you change the name of the pack.");
/* 179 */     } else if (!SHA1_PATTERN.matcher(string).matches()) {
/* 180 */       LOGGER.warn("Invalid sha1 for resource-pack-sha1");
/*     */     } 
/*     */     
/* 183 */     Text text = parseResourcePackPrompt(prompt);
/*     */     
/* 185 */     if (id.isEmpty()) {
/* 186 */       uUID = UUID.nameUUIDFromBytes(url.getBytes(StandardCharsets.UTF_8));
/* 187 */       LOGGER.warn("resource-pack-id missing, using default of {}", uUID);
/*     */     } else {
/*     */       try {
/* 190 */         uUID = UUID.fromString(id);
/* 191 */       } catch (IllegalArgumentException illegalArgumentException) {
/* 192 */         LOGGER.warn("Failed to parse '{}' into UUID", id);
/* 193 */         return Optional.empty();
/*     */       } 
/*     */     } 
/*     */     
/* 197 */     return Optional.of(new MinecraftServer.ServerResourcePackProperties(uUID, url, string, required, text));
/*     */   }
/*     */ 
/*     */   
/*     */   private static DataPackSettings parseDataPackSettings(String enabled, String disabled) {
/* 202 */     List<String> list = COMMA_SPLITTER.splitToList(enabled);
/* 203 */     List<String> list2 = COMMA_SPLITTER.splitToList(disabled);
/* 204 */     return new DataPackSettings(list, list2);
/*     */   }
/*     */   
/*     */   public DimensionOptionsRegistryHolder createDimensionsRegistryHolder(RegistryWrapper.WrapperLookup registries) {
/* 208 */     return this.worldGenProperties.createDimensionsRegistryHolder(registries);
/*     */   }
/*     */   
/*     */   private static final class WorldGenProperties extends Record {
/*     */     private final JsonObject generatorSettings;
/*     */     private final String levelType;
/*     */     private static final Map<String, RegistryKey<WorldPreset>> LEVEL_TYPE_TO_PRESET_KEY = Map.of("default", WorldPresets.DEFAULT, "largebiomes", WorldPresets.LARGE_BIOMES);
/*     */     
/*     */     public DimensionOptionsRegistryHolder createDimensionsRegistryHolder(RegistryWrapper.WrapperLookup registries) {
/* 217 */       RegistryWrapper.Impl impl = registries.getOrThrow(RegistryKeys.WORLD_PRESET);
/*     */ 
/*     */       
/* 220 */       RegistryEntry.Reference<WorldPreset> reference = (RegistryEntry.Reference<WorldPreset>)impl.getOptional(WorldPresets.DEFAULT).or(() -> registryWrapper.streamEntries().findAny()).orElseThrow(() -> new IllegalStateException("Invalid datapack contents: can't find default preset"));
/*     */ 
/*     */ 
/*     */       
/* 224 */       Objects.requireNonNull(impl);
/* 225 */       RegistryEntry<WorldPreset> registryEntry = Optional.<Identifier>ofNullable(Identifier.tryParse(this.levelType)).map(levelTypeId -> RegistryKey.of(RegistryKeys.WORLD_PRESET, levelTypeId)).or(() -> Optional.ofNullable(LEVEL_TYPE_TO_PRESET_KEY.get(this.levelType))).flatMap(impl::getOptional).orElseGet(() -> {
/*     */             ServerPropertiesHandler.LOGGER.warn("Failed to parse level-type {}, defaulting to {}", this.levelType, reference.registryKey().getValue());
/*     */             return reference;
/*     */           });
/* 229 */       DimensionOptionsRegistryHolder dimensionOptionsRegistryHolder = ((WorldPreset)registryEntry.value()).createDimensionsRegistryHolder();
/* 230 */       if (registryEntry.matchesKey(WorldPresets.FLAT)) {
/* 231 */         RegistryOps<JsonElement> registryOps = registries.getOps((DynamicOps)JsonOps.INSTANCE);
/* 232 */         Objects.requireNonNull(ServerPropertiesHandler.LOGGER); Optional<FlatChunkGeneratorConfig> optional = FlatChunkGeneratorConfig.CODEC.parse(new Dynamic((DynamicOps)registryOps, generatorSettings())).resultOrPartial(ServerPropertiesHandler.LOGGER::error);
/*     */ 
/*     */         
/* 235 */         if (optional.isPresent()) {
/* 236 */           return dimensionOptionsRegistryHolder.with(registries, (ChunkGenerator)new FlatChunkGenerator(optional.get()));
/*     */         }
/*     */       } 
/*     */       
/* 240 */       return dimensionOptionsRegistryHolder;
/*     */     }
/*     */     
/*     */     WorldGenProperties(JsonObject jsonObject, String string) {
/*     */       this.generatorSettings = jsonObject;
/*     */       this.levelType = string;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/server/dedicated/ServerPropertiesHandler$WorldGenProperties;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/server/dedicated/ServerPropertiesHandler$WorldGenProperties;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/dedicated/ServerPropertiesHandler$WorldGenProperties;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/server/dedicated/ServerPropertiesHandler$WorldGenProperties;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/server/dedicated/ServerPropertiesHandler$WorldGenProperties;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/server/dedicated/ServerPropertiesHandler$WorldGenProperties;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public JsonObject generatorSettings() {
/*     */       return this.generatorSettings;
/*     */     }
/*     */     
/*     */     public String levelType() {
/*     */       return this.levelType;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\dedicated\ServerPropertiesHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */