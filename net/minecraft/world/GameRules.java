/*     */ package net.minecraft.world;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.arguments.BoolArgumentType;
/*     */ import com.mojang.brigadier.arguments.IntegerArgumentType;
/*     */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.DynamicLike;
/*     */ import java.util.Comparator;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.GameStateChangeS2CPacket;
/*     */ import net.minecraft.resource.featuretoggle.FeatureFlags;
/*     */ import net.minecraft.resource.featuretoggle.FeatureSet;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.server.command.CommandManager;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.network.ServerWaypointHandler;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class GameRules {
/*     */   public static final int DEFAULT_RANDOM_TICK_SPEED = 3;
/*  41 */   static final Logger LOGGER = LogUtils.getLogger(); private static final Map<Key<?>, Type<?>> RULE_TYPES; public static final Key<BooleanRule> DO_FIRE_TICK = register("doFireTick", Category.UPDATES, BooleanRule.create(true)); public static final Key<BooleanRule> ALLOW_FIRE_TICKS_AWAY_FROM_PLAYER = register("allowFireTicksAwayFromPlayer", Category.UPDATES, BooleanRule.create(false)); public static final Key<BooleanRule> DO_MOB_GRIEFING = register("mobGriefing", Category.MOBS, BooleanRule.create(true)); public static final Key<BooleanRule> KEEP_INVENTORY = register("keepInventory", Category.PLAYER, BooleanRule.create(false)); public static final Key<BooleanRule> DO_MOB_SPAWNING = register("doMobSpawning", Category.SPAWNING, BooleanRule.create(true)); public static final Key<BooleanRule> DO_MOB_LOOT = register("doMobLoot", Category.DROPS, BooleanRule.create(true)); public static final Key<BooleanRule> PROJECTILES_CAN_BREAK_BLOCKS = register("projectilesCanBreakBlocks", Category.DROPS, BooleanRule.create(true)); public static final Key<BooleanRule> DO_TILE_DROPS = register("doTileDrops", Category.DROPS, BooleanRule.create(true)); public static final Key<BooleanRule> DO_ENTITY_DROPS = register("doEntityDrops", Category.DROPS, BooleanRule.create(true)); public static final Key<BooleanRule> COMMAND_BLOCK_OUTPUT = register("commandBlockOutput", Category.CHAT, BooleanRule.create(true)); public static final Key<BooleanRule> NATURAL_REGENERATION = register("naturalRegeneration", Category.PLAYER, BooleanRule.create(true)); public static final Key<BooleanRule> DO_DAYLIGHT_CYCLE = register("doDaylightCycle", Category.UPDATES, BooleanRule.create(true)); public static final Key<BooleanRule> LOG_ADMIN_COMMANDS = register("logAdminCommands", Category.CHAT, BooleanRule.create(true)); public static final Key<BooleanRule> SHOW_DEATH_MESSAGES = register("showDeathMessages", Category.CHAT, BooleanRule.create(true)); public static final Key<IntRule> RANDOM_TICK_SPEED = register("randomTickSpeed", Category.UPDATES, IntRule.create(3)); public static final Key<BooleanRule> SEND_COMMAND_FEEDBACK = register("sendCommandFeedback", Category.CHAT, BooleanRule.create(true)); public static final Key<BooleanRule> REDUCED_DEBUG_INFO; public static final Key<BooleanRule> SPECTATORS_GENERATE_CHUNKS = register("spectatorsGenerateChunks", Category.PLAYER, BooleanRule.create(true)); public static final Key<IntRule> SPAWN_RADIUS = register("spawnRadius", Category.PLAYER, IntRule.create(10)); public static final Key<BooleanRule> DISABLE_PLAYER_MOVEMENT_CHECK = register("disablePlayerMovementCheck", Category.PLAYER, BooleanRule.create(false)); public static final Key<BooleanRule> DISABLE_ELYTRA_MOVEMENT_CHECK = register("disableElytraMovementCheck", Category.PLAYER, BooleanRule.create(false)); public static final Key<IntRule> MAX_ENTITY_CRAMMING = register("maxEntityCramming", Category.MOBS, IntRule.create(24)); public static final Key<BooleanRule> DO_WEATHER_CYCLE = register("doWeatherCycle", Category.UPDATES, BooleanRule.create(true)); public static final Key<BooleanRule> DO_LIMITED_CRAFTING; public static final Key<IntRule> MAX_COMMAND_CHAIN_LENGTH = register("maxCommandChainLength", Category.MISC, IntRule.create(65536)); public static final Key<IntRule> MAX_COMMAND_FORK_COUNT = register("maxCommandForkCount", Category.MISC, IntRule.create(65536)); public static final Key<IntRule> COMMAND_MODIFICATION_BLOCK_LIMIT = register("commandModificationBlockLimit", Category.MISC, IntRule.create(32768)); public static final Key<BooleanRule> ANNOUNCE_ADVANCEMENTS = register("announceAdvancements", Category.CHAT, BooleanRule.create(true)); public static final Key<BooleanRule> DISABLE_RAIDS = register("disableRaids", Category.MOBS, BooleanRule.create(false)); public static final Key<BooleanRule> DO_INSOMNIA = register("doInsomnia", Category.SPAWNING, BooleanRule.create(true)); public static final Key<BooleanRule> DO_IMMEDIATE_RESPAWN; public static final Key<IntRule> PLAYERS_NETHER_PORTAL_DEFAULT_DELAY = register("playersNetherPortalDefaultDelay", Category.PLAYER, IntRule.create(80)); public static final Key<IntRule> PLAYERS_NETHER_PORTAL_CREATIVE_DELAY = register("playersNetherPortalCreativeDelay", Category.PLAYER, IntRule.create(0)); public static final Key<BooleanRule> DROWNING_DAMAGE = register("drowningDamage", Category.PLAYER, BooleanRule.create(true)); public static final Key<BooleanRule> FALL_DAMAGE = register("fallDamage", Category.PLAYER, BooleanRule.create(true)); public static final Key<BooleanRule> FIRE_DAMAGE = register("fireDamage", Category.PLAYER, BooleanRule.create(true)); public static final Key<BooleanRule> FREEZE_DAMAGE = register("freezeDamage", Category.PLAYER, BooleanRule.create(true)); public static final Key<BooleanRule> DO_PATROL_SPAWNING = register("doPatrolSpawning", Category.SPAWNING, BooleanRule.create(true)); public static final Key<BooleanRule> DO_TRADER_SPAWNING = register("doTraderSpawning", Category.SPAWNING, BooleanRule.create(true)); public static final Key<BooleanRule> DO_WARDEN_SPAWNING = register("doWardenSpawning", Category.SPAWNING, BooleanRule.create(true)); public static final Key<BooleanRule> FORGIVE_DEAD_PLAYERS = register("forgiveDeadPlayers", Category.MOBS, BooleanRule.create(true)); public static final Key<BooleanRule> UNIVERSAL_ANGER = register("universalAnger", Category.MOBS, BooleanRule.create(false)); public static final Key<IntRule> PLAYERS_SLEEPING_PERCENTAGE = register("playersSleepingPercentage", Category.PLAYER, IntRule.create(100)); public static final Key<BooleanRule> BLOCK_EXPLOSION_DROP_DECAY = register("blockExplosionDropDecay", Category.DROPS, BooleanRule.create(true)); public static final Key<BooleanRule> MOB_EXPLOSION_DROP_DECAY = register("mobExplosionDropDecay", Category.DROPS, BooleanRule.create(true)); public static final Key<BooleanRule> TNT_EXPLOSION_DROP_DECAY = register("tntExplosionDropDecay", Category.DROPS, BooleanRule.create(false)); public static final Key<IntRule> SNOW_ACCUMULATION_HEIGHT = register("snowAccumulationHeight", Category.UPDATES, IntRule.create(1)); public static final Key<BooleanRule> WATER_SOURCE_CONVERSION = register("waterSourceConversion", Category.UPDATES, BooleanRule.create(true)); public static final Key<BooleanRule> LAVA_SOURCE_CONVERSION = register("lavaSourceConversion", Category.UPDATES, BooleanRule.create(false)); public static final Key<BooleanRule> GLOBAL_SOUND_EVENTS = register("globalSoundEvents", Category.MISC, BooleanRule.create(true)); public static final Key<BooleanRule> DO_VINES_SPREAD = register("doVinesSpread", Category.UPDATES, BooleanRule.create(true)); public static final Key<BooleanRule> ENDER_PEARLS_VANISH_ON_DEATH = register("enderPearlsVanishOnDeath", Category.PLAYER, BooleanRule.create(true)); public static final Key<IntRule> MINECART_MAX_SPEED = register("minecartMaxSpeed", Category.MISC, IntRule.create(8, 1, 1000, FeatureSet.of(FeatureFlags.MINECART_IMPROVEMENTS), (server, value) -> {  })); public static final Key<IntRule> SPAWN_CHUNK_RADIUS; public static final Key<BooleanRule> TNT_EXPLODES = register("tntExplodes", Category.MISC, BooleanRule.create(true)); public static final Key<BooleanRule> LOCATOR_BAR; private final Map<Key<?>, Rule<?>> rules; private final FeatureSet enabledFeatures; static { RULE_TYPES = Maps.newTreeMap(Comparator.comparing(key -> key.name)); } static { REDUCED_DEBUG_INFO = register("reducedDebugInfo", Category.MISC, BooleanRule.create(false, (server, rule) -> { byte b = rule.get() ? 22 : 23; for (ServerPlayerEntity serverPlayerEntity : server.getPlayerManager().getPlayerList()) serverPlayerEntity.networkHandler.sendPacket((Packet)new EntityStatusS2CPacket((Entity)serverPlayerEntity, b));  })); } static { DO_LIMITED_CRAFTING = register("doLimitedCrafting", Category.PLAYER, BooleanRule.create(false, (server, rule) -> { for (ServerPlayerEntity serverPlayerEntity : server.getPlayerManager().getPlayerList()) serverPlayerEntity.networkHandler.sendPacket((Packet)new GameStateChangeS2CPacket(GameStateChangeS2CPacket.LIMITED_CRAFTING_TOGGLED, rule.get() ? 1.0F : 0.0F));  })); } static { DO_IMMEDIATE_RESPAWN = register("doImmediateRespawn", Category.PLAYER, BooleanRule.create(false, (server, rule) -> { for (ServerPlayerEntity serverPlayerEntity : server.getPlayerManager().getPlayerList()) serverPlayerEntity.networkHandler.sendPacket((Packet)new GameStateChangeS2CPacket(GameStateChangeS2CPacket.IMMEDIATE_RESPAWN, rule.get() ? 1.0F : 0.0F));  })); } static { SPAWN_CHUNK_RADIUS = register("spawnChunkRadius", Category.MISC, IntRule.create(2, 0, 32, FeatureSet.empty(), (server, value) -> {
/*     */             ServerWorld serverWorld = server.getOverworld();
/*     */             serverWorld.setSpawnPos(serverWorld.getSpawnPos(), serverWorld.getSpawnAngle());
/*     */           })); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static {
/* 259 */     LOCATOR_BAR = register("locatorBar", Category.PLAYER, BooleanRule.create(true, (server, rule) -> server.getWorlds().forEach(())));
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
/*     */   
/*     */   public static <T extends Rule<T>> Type<T> getRuleType(Key<T> key) {
/* 272 */     return (Type<T>)RULE_TYPES.get(key);
/*     */   }
/*     */   
/*     */   public static <T extends Rule<T>> Codec<Key<T>> createKeyCodec(Class<T> ruleClass) {
/* 276 */     return Codec.STRING.comapFlatMap(string -> (DataResult)RULE_TYPES.entrySet().stream().filter(()).map(Map.Entry::getKey).filter(()).map(()).findFirst().map(DataResult::success).orElseGet(()), Key::getName);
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static <T extends Rule<T>> Key<T> register(String name, Category category, Type<T> type) {
/* 292 */     Key<T> key = new Key<>(name, category);
/* 293 */     Type<?> type2 = RULE_TYPES.put(key, type);
/* 294 */     if (type2 != null) {
/* 295 */       throw new IllegalStateException("Duplicate game rule registration for " + name);
/*     */     }
/* 297 */     return key;
/*     */   }
/*     */ 
/*     */   
/*     */   public GameRules(FeatureSet enabledFeatures, DynamicLike<?> values) {
/* 302 */     this(enabledFeatures);
/* 303 */     load(values);
/*     */   }
/*     */   
/*     */   public GameRules(FeatureSet enabledFeatures) {
/* 307 */     this(
/*     */         
/* 309 */         streamAllRules(enabledFeatures).collect(ImmutableMap.toImmutableMap(Map.Entry::getKey, entry -> ((Type<Rule>)entry.getValue()).createRule())), enabledFeatures);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static Stream<Map.Entry<Key<?>, Type<?>>> streamAllRules(FeatureSet enabledFeatures) {
/* 315 */     return RULE_TYPES.entrySet().stream().filter(entry -> ((Type)entry.getValue()).requiredFeatures.isSubsetOf(featureSet));
/*     */   }
/*     */   
/*     */   private GameRules(Map<Key<?>, Rule<?>> rules, FeatureSet enabledFeatures) {
/* 319 */     this.rules = rules;
/* 320 */     this.enabledFeatures = enabledFeatures;
/*     */   }
/*     */   
/*     */   public <T extends Rule<T>> T get(Key<T> key) {
/* 324 */     Rule rule = this.rules.get(key);
/* 325 */     if (rule == null) {
/* 326 */       throw new IllegalArgumentException("Tried to access invalid game rule");
/*     */     }
/* 328 */     return (T)rule;
/*     */   }
/*     */ 
/*     */   
/*     */   public NbtCompound toNbt() {
/* 333 */     NbtCompound nbtCompound = new NbtCompound();
/* 334 */     this.rules.forEach((key, rule) -> nbtCompound.putString(key.name, rule.serialize()));
/* 335 */     return nbtCompound;
/*     */   }
/*     */   
/*     */   private void load(DynamicLike<?> values) {
/* 339 */     this.rules.forEach((key, rule) -> {
/*     */           Objects.requireNonNull(rule);
/*     */           dynamicLike.get(key.name).asString().ifSuccess(rule::deserialize);
/*     */         }); } public GameRules copy(FeatureSet enabledFeatures) {
/* 343 */     return new GameRules(
/* 344 */         streamAllRules(enabledFeatures)
/*     */         
/* 346 */         .collect(ImmutableMap.toImmutableMap(Map.Entry::getKey, entry -> this.rules.containsKey(entry.getKey()) ? ((Rule<Rule>)this.rules.get(entry.getKey())).copy() : ((Type<Rule>)entry.getValue()).createRule())), enabledFeatures);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void accept(Visitor visitor) {
/* 363 */     RULE_TYPES.forEach((key, type) -> accept(visitor, key, type));
/*     */   }
/*     */ 
/*     */   
/*     */   private <T extends Rule<T>> void accept(Visitor visitor, Key<?> key, Type<?> type) {
/* 368 */     Key<T> key2 = (Key)key; Type<T> type2 = (Type)type; if (type2.requiredFeatures.isSubsetOf(this.enabledFeatures)) { visitor.visit(key2, type2);
/* 369 */       type2.accept(visitor, key2); }
/*     */   
/*     */   }
/*     */   
/*     */   public void setAllValues(GameRules rules, @Nullable MinecraftServer server) {
/* 374 */     rules.rules.keySet().forEach(key -> setValue(key, gameRules, minecraftServer));
/*     */   }
/*     */   
/*     */   private <T extends Rule<T>> void setValue(Key<T> key, GameRules rules, @Nullable MinecraftServer server) {
/* 378 */     T rule = rules.get(key);
/* 379 */     get(key).setValue(rule, server);
/*     */   }
/*     */   
/*     */   public boolean getBoolean(Key<BooleanRule> rule) {
/* 383 */     return ((BooleanRule)get(rule)).get();
/*     */   }
/*     */   
/*     */   public int getInt(Key<IntRule> rule) {
/* 387 */     return ((IntRule)get(rule)).get();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class BooleanRule
/*     */     extends Rule<BooleanRule>
/*     */   {
/*     */     private boolean value;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private static GameRules.Type<BooleanRule> create(boolean initialValue, BiConsumer<MinecraftServer, BooleanRule> changeCallback, FeatureSet requiredFeatures) {
/* 405 */       return new GameRules.Type<>(BoolArgumentType::bool, type -> new BooleanRule(type, bl), changeCallback, GameRules.Visitor::visitBoolean, BooleanRule.class, requiredFeatures);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     static GameRules.Type<BooleanRule> create(boolean initialValue, BiConsumer<MinecraftServer, BooleanRule> changeCallback) {
/* 411 */       return new GameRules.Type<>(BoolArgumentType::bool, type -> new BooleanRule(type, bl), changeCallback, GameRules.Visitor::visitBoolean, BooleanRule.class, 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 417 */           FeatureSet.empty());
/*     */     }
/*     */ 
/*     */     
/*     */     static GameRules.Type<BooleanRule> create(boolean initialValue) {
/* 422 */       return create(initialValue, (server, rule) -> {
/*     */           
/*     */           });
/*     */     } public BooleanRule(GameRules.Type<BooleanRule> type, boolean initialValue) {
/* 426 */       super(type);
/* 427 */       this.value = initialValue;
/*     */     }
/*     */ 
/*     */     
/*     */     protected void setFromArgument(CommandContext<ServerCommandSource> context, String name) {
/* 432 */       this.value = BoolArgumentType.getBool(context, name);
/*     */     }
/*     */     
/*     */     public boolean get() {
/* 436 */       return this.value;
/*     */     }
/*     */     
/*     */     public void set(boolean value, @Nullable MinecraftServer server) {
/* 440 */       this.value = value;
/* 441 */       changed(server);
/*     */     }
/*     */ 
/*     */     
/*     */     public String serialize() {
/* 446 */       return Boolean.toString(this.value);
/*     */     }
/*     */ 
/*     */     
/*     */     protected void deserialize(String value) {
/* 451 */       this.value = Boolean.parseBoolean(value);
/*     */     }
/*     */ 
/*     */     
/*     */     public int getCommandResult() {
/* 456 */       return this.value ? 1 : 0;
/*     */     }
/*     */     
/*     */     protected BooleanRule getThis() {
/* 460 */       return this;
/*     */     }
/*     */     
/*     */     protected BooleanRule copy() {
/* 464 */       return new BooleanRule(this.type, this.value);
/*     */     }
/*     */     
/*     */     public void setValue(BooleanRule booleanRule, @Nullable MinecraftServer minecraftServer) {
/* 468 */       this.value = booleanRule.value;
/* 469 */       changed(minecraftServer);
/*     */     }
/*     */   }
/*     */   
/*     */   public enum Category
/*     */   {
/*     */     PLAYER("gamerule.category.player"),
/*     */     MOBS("gamerule.category.mobs"),
/*     */     SPAWNING("gamerule.category.spawning"),
/*     */     DROPS("gamerule.category.drops"),
/*     */     UPDATES("gamerule.category.updates"),
/*     */     CHAT("gamerule.category.chat"),
/*     */     MISC("gamerule.category.misc");
/*     */     private final String category;
/*     */     
/*     */     Category(String category) {
/* 485 */       this.category = category;
/*     */     }
/*     */     
/*     */     public String getCategory() {
/* 489 */       return this.category;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class IntRule extends Rule<IntRule> {
/*     */     private int value;
/*     */     
/*     */     private static GameRules.Type<IntRule> create(int initialValue, BiConsumer<MinecraftServer, IntRule> changeCallback) {
/* 497 */       return new GameRules.Type<>(IntegerArgumentType::integer, type -> new IntRule(type, i), changeCallback, GameRules.Visitor::visitInt, IntRule.class, 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 503 */           FeatureSet.empty());
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     static GameRules.Type<IntRule> create(int initialValue, int min, int max, FeatureSet requiredFeatures, BiConsumer<MinecraftServer, IntRule> changeCallback) {
/* 513 */       return new GameRules.Type<>(() -> IntegerArgumentType.integer(i, j), type -> new IntRule(type, i), changeCallback, GameRules.Visitor::visitInt, IntRule.class, requiredFeatures);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     static GameRules.Type<IntRule> create(int initialValue) {
/* 521 */       return create(initialValue, (server, rule) -> {
/*     */           
/*     */           });
/*     */     } public IntRule(GameRules.Type<IntRule> rule, int initialValue) {
/* 525 */       super(rule);
/* 526 */       this.value = initialValue;
/*     */     }
/*     */ 
/*     */     
/*     */     protected void setFromArgument(CommandContext<ServerCommandSource> context, String name) {
/* 531 */       this.value = IntegerArgumentType.getInteger(context, name);
/*     */     }
/*     */     
/*     */     public int get() {
/* 535 */       return this.value;
/*     */     }
/*     */     
/*     */     public void set(int value, @Nullable MinecraftServer server) {
/* 539 */       this.value = value;
/* 540 */       changed(server);
/*     */     }
/*     */ 
/*     */     
/*     */     public String serialize() {
/* 545 */       return Integer.toString(this.value);
/*     */     }
/*     */ 
/*     */     
/*     */     protected void deserialize(String value) {
/* 550 */       this.value = parseInt(value);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean validateAndSet(String input) {
/*     */       try {
/* 560 */         StringReader stringReader = new StringReader(input);
/* 561 */         this.value = ((Integer)((ArgumentType)this.type.argumentType.get()).parse(stringReader)).intValue();
/* 562 */         return !stringReader.canRead();
/* 563 */       } catch (CommandSyntaxException commandSyntaxException) {
/* 564 */         return false;
/*     */       } 
/*     */     }
/*     */     
/*     */     private static int parseInt(String input) {
/* 569 */       if (!input.isEmpty()) {
/*     */         try {
/* 571 */           return Integer.parseInt(input);
/* 572 */         } catch (NumberFormatException numberFormatException) {
/* 573 */           GameRules.LOGGER.warn("Failed to parse integer {}", input);
/*     */         } 
/*     */       }
/*     */       
/* 577 */       return 0;
/*     */     }
/*     */ 
/*     */     
/*     */     public int getCommandResult() {
/* 582 */       return this.value;
/*     */     }
/*     */     
/*     */     protected IntRule getThis() {
/* 586 */       return this;
/*     */     }
/*     */     
/*     */     protected IntRule copy() {
/* 590 */       return new IntRule(this.type, this.value);
/*     */     }
/*     */     
/*     */     public void setValue(IntRule intRule, @Nullable MinecraftServer minecraftServer) {
/* 594 */       this.value = intRule.value;
/* 595 */       changed(minecraftServer);
/*     */     }
/*     */   }
/*     */   
/*     */   public static final class Key<T extends Rule<T>> {
/*     */     final String name;
/*     */     private final GameRules.Category category;
/*     */     
/*     */     public Key(String name, GameRules.Category category) {
/* 604 */       this.name = name;
/* 605 */       this.category = category;
/*     */     }
/*     */     
/*     */     public String toString() {
/* 609 */       return this.name;
/*     */     }
/*     */     
/*     */     public boolean equals(Object o) {
/* 613 */       return (this == o) ? true : ((o instanceof Key && ((Key)o).name.equals(this.name)));
/*     */     }
/*     */     
/*     */     public int hashCode() {
/* 617 */       return this.name.hashCode();
/*     */     }
/*     */     
/*     */     public String getName() {
/* 621 */       return this.name;
/*     */     }
/*     */     
/*     */     public String getTranslationKey() {
/* 625 */       return "gamerule." + this.name;
/*     */     }
/*     */     
/*     */     public GameRules.Category getCategory() {
/* 629 */       return this.category;
/*     */     }
/*     */   }
/*     */   
/*     */   public static abstract class Rule<T extends Rule<T>> {
/*     */     protected final GameRules.Type<T> type;
/*     */     
/*     */     public Rule(GameRules.Type<T> type) {
/* 637 */       this.type = type;
/*     */     }
/*     */     
/*     */     protected abstract void setFromArgument(CommandContext<ServerCommandSource> param1CommandContext, String param1String);
/*     */     
/*     */     public void set(CommandContext<ServerCommandSource> context, String name) {
/* 643 */       setFromArgument(context, name);
/* 644 */       changed(((ServerCommandSource)context.getSource()).getServer());
/*     */     }
/*     */     
/*     */     protected void changed(@Nullable MinecraftServer server) {
/* 648 */       if (server != null) {
/* 649 */         this.type.changeCallback.accept(server, getThis());
/*     */       }
/*     */     }
/*     */     
/*     */     protected abstract void deserialize(String param1String);
/*     */     
/*     */     public abstract String serialize();
/*     */     
/*     */     public String toString() {
/* 658 */       return serialize();
/*     */     }
/*     */ 
/*     */     
/*     */     public abstract int getCommandResult();
/*     */ 
/*     */     
/*     */     protected abstract T getThis();
/*     */ 
/*     */     
/*     */     protected abstract T copy();
/*     */ 
/*     */     
/*     */     public abstract void setValue(T param1T, @Nullable MinecraftServer param1MinecraftServer);
/*     */   }
/*     */ 
/*     */   
/*     */   public static class Type<T extends Rule<T>>
/*     */   {
/*     */     final Supplier<ArgumentType<?>> argumentType;
/*     */     
/*     */     private final Function<Type<T>, T> ruleFactory;
/*     */     final BiConsumer<MinecraftServer, T> changeCallback;
/*     */     private final GameRules.Acceptor<T> ruleAcceptor;
/*     */     final Class<T> ruleClass;
/*     */     final FeatureSet requiredFeatures;
/*     */     
/*     */     Type(Supplier<ArgumentType<?>> argumentType, Function<Type<T>, T> ruleFactory, BiConsumer<MinecraftServer, T> changeCallback, GameRules.Acceptor<T> ruleAcceptor, Class<T> ruleClass, FeatureSet requiredFeatures) {
/* 686 */       this.argumentType = argumentType;
/* 687 */       this.ruleFactory = ruleFactory;
/* 688 */       this.changeCallback = changeCallback;
/* 689 */       this.ruleAcceptor = ruleAcceptor;
/* 690 */       this.ruleClass = ruleClass;
/* 691 */       this.requiredFeatures = requiredFeatures;
/*     */     }
/*     */     
/*     */     public RequiredArgumentBuilder<ServerCommandSource, ?> argument(String name) {
/* 695 */       return CommandManager.argument(name, this.argumentType.get());
/*     */     }
/*     */     
/*     */     public T createRule() {
/* 699 */       return this.ruleFactory.apply(this);
/*     */     }
/*     */     
/*     */     public void accept(GameRules.Visitor consumer, GameRules.Key<T> key) {
/* 703 */       this.ruleAcceptor.call(consumer, key, this);
/*     */     }
/*     */     
/*     */     public FeatureSet getRequiredFeatures() {
/* 707 */       return this.requiredFeatures;
/*     */     }
/*     */   }
/*     */   
/*     */   public static interface Visitor {
/*     */     default <T extends GameRules.Rule<T>> void visit(GameRules.Key<T> key, GameRules.Type<T> type) {}
/*     */     
/*     */     default void visitBoolean(GameRules.Key<GameRules.BooleanRule> key, GameRules.Type<GameRules.BooleanRule> type) {}
/*     */     
/*     */     default void visitInt(GameRules.Key<GameRules.IntRule> key, GameRules.Type<GameRules.IntRule> type) {}
/*     */   }
/*     */   
/*     */   private static interface Acceptor<T extends Rule<T>> {
/*     */     void call(GameRules.Visitor param1Visitor, GameRules.Key<T> param1Key, GameRules.Type<T> param1Type);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\GameRules.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */