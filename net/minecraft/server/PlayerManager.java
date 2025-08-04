/*     */ package net.minecraft.server;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.google.common.collect.Sets;
/*     */ import com.mojang.authlib.GameProfile;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.File;
/*     */ import java.net.SocketAddress;
/*     */ import java.nio.file.Path;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.time.Instant;
/*     */ import java.util.Collection;
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.UUID;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.advancement.PlayerAdvancementTracker;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.network.ClientConnection;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.listener.PacketListener;
/*     */ import net.minecraft.network.message.MessageType;
/*     */ import net.minecraft.network.message.SentMessage;
/*     */ import net.minecraft.network.message.SignedMessage;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.common.SynchronizeTagsS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.ChunkLoadDistanceS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.DifficultyS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.ExperienceBarUpdateS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.GameStateChangeS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.PlayerAbilitiesS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.PlayerRemoveS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.PlayerRespawnS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.PlayerSpawnPositionS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.SimulationDistanceS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.SynchronizeRecipesS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.TeamS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.UpdateSelectedSlotS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.WorldBorderCenterChangedS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.WorldBorderInitializeS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.WorldBorderInterpolateSizeS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.WorldBorderSizeChangedS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.WorldBorderWarningBlocksChangedS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.WorldBorderWarningTimeChangedS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket;
/*     */ import net.minecraft.network.state.PlayStateFactories;
/*     */ import net.minecraft.recipe.ServerRecipeManager;
/*     */ import net.minecraft.registry.CombinedDynamicRegistries;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.ServerDynamicRegistryType;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.TagPacketSerializer;
/*     */ import net.minecraft.scoreboard.ScoreboardDisplaySlot;
/*     */ import net.minecraft.scoreboard.ScoreboardObjective;
/*     */ import net.minecraft.scoreboard.ServerScoreboard;
/*     */ import net.minecraft.scoreboard.Team;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.server.network.ConnectedClientData;
/*     */ import net.minecraft.server.network.ServerPlayNetworkHandler;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.stat.ServerStatHandler;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.storage.NbtReadView;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.text.MutableText;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.ErrorReporter;
/*     */ import net.minecraft.util.Formatting;
/*     */ import net.minecraft.util.UserCache;
/*     */ import net.minecraft.util.WorldSavePath;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.path.PathUtil;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.PlayerSaveHandler;
/*     */ import net.minecraft.world.TeleportTarget;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldProperties;
/*     */ import net.minecraft.world.border.WorldBorder;
/*     */ import net.minecraft.world.border.WorldBorderListener;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public abstract class PlayerManager {
/*     */   public static final File BANNED_PLAYERS_FILE = new File("banned-players.json");
/*     */   public static final File BANNED_IPS_FILE = new File("banned-ips.json");
/*     */   public static final File OPERATORS_FILE = new File("ops.json");
/*     */   public static final File WHITELIST_FILE = new File("whitelist.json");
/*     */   public static final Text FILTERED_FULL_TEXT = (Text)Text.translatable("chat.filtered_full");
/*     */   public static final Text DUPLICATE_LOGIN_TEXT = (Text)Text.translatable("multiplayer.disconnect.duplicate_login");
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final int LATENCY_UPDATE_INTERVAL = 600;
/*     */   private static final SimpleDateFormat DATE_FORMATTER = new SimpleDateFormat("yyyy-MM-dd 'at' HH:mm:ss z");
/*     */   private final MinecraftServer server;
/*     */   private final List<ServerPlayerEntity> players;
/*     */   private final Map<UUID, ServerPlayerEntity> playerMap;
/*     */   private final BannedPlayerList bannedProfiles;
/*     */   private final BannedIpList bannedIps;
/*     */   private final OperatorList ops;
/*     */   private final Whitelist whitelist;
/*     */   private final Map<UUID, ServerStatHandler> statisticsMap;
/*     */   private final Map<UUID, PlayerAdvancementTracker> advancementTrackers;
/*     */   private final PlayerSaveHandler saveHandler;
/*     */   private boolean whitelistEnabled;
/*     */   private final CombinedDynamicRegistries<ServerDynamicRegistryType> registryManager;
/*     */   protected final int maxPlayers;
/*     */   private int viewDistance;
/*     */   private int simulationDistance;
/*     */   private boolean cheatsAllowed;
/*     */   private static final boolean field_29791 = false;
/*     */   private int latencyUpdateTimer;
/*     */   
/*     */   public PlayerManager(MinecraftServer server, CombinedDynamicRegistries<ServerDynamicRegistryType> registryManager, PlayerSaveHandler saveHandler, int maxPlayers) {
/* 135 */     this.players = Lists.newArrayList(); this.playerMap = Maps.newHashMap(); this.bannedProfiles = new BannedPlayerList(BANNED_PLAYERS_FILE); this.bannedIps = new BannedIpList(BANNED_IPS_FILE); this.ops = new OperatorList(OPERATORS_FILE); this.whitelist = new Whitelist(WHITELIST_FILE); this.statisticsMap = Maps.newHashMap(); this.advancementTrackers = Maps.newHashMap(); this.server = server;
/* 136 */     this.registryManager = registryManager;
/* 137 */     this.maxPlayers = maxPlayers;
/* 138 */     this.saveHandler = saveHandler;
/*     */   }
/*     */   
/*     */   public void onPlayerConnect(ClientConnection connection, ServerPlayerEntity player, ConnectedClientData clientData) { String string;
/* 142 */     GameProfile gameProfile = player.getGameProfile();
/* 143 */     UserCache userCache = this.server.getUserCache();
/*     */     
/* 145 */     if (userCache != null) {
/* 146 */       Optional<GameProfile> optional = userCache.getByUuid(gameProfile.getId());
/* 147 */       string = optional.<String>map(GameProfile::getName).orElse(gameProfile.getName());
/* 148 */       userCache.add(gameProfile);
/*     */     } else {
/* 150 */       string = gameProfile.getName();
/*     */     } 
/*     */     
/* 153 */     ErrorReporter.Logging logging = new ErrorReporter.Logging(player.getErrorReporterContext(), LOGGER); 
/* 154 */     try { ServerWorld serverWorld2; MutableText mutableText; Optional<ReadView> optional2 = loadPlayerData(player, (ErrorReporter)logging);
/* 155 */       RegistryKey<World> registryKey = optional2.<RegistryKey<World>>flatMap(view -> view.read("Dimension", World.CODEC)).orElse(World.OVERWORLD);
/* 156 */       ServerWorld serverWorld = this.server.getWorld(registryKey);
/*     */       
/* 158 */       if (serverWorld == null) {
/* 159 */         LOGGER.warn("Unknown respawn dimension {}, defaulting to overworld", registryKey);
/* 160 */         serverWorld2 = this.server.getOverworld();
/*     */       } else {
/* 162 */         serverWorld2 = serverWorld;
/*     */       } 
/*     */       
/* 165 */       player.setServerWorld(serverWorld2);
/* 166 */       if (optional2.isEmpty()) {
/* 167 */         player.refreshPositionAndAngles(player.getWorldSpawnPos(serverWorld2, serverWorld2.getSpawnPos()).toBottomCenterPos(), serverWorld2.getSpawnAngle(), 0.0F);
/*     */       }
/*     */       
/* 170 */       serverWorld2.method_72079(player.getChunkPos(), 1);
/* 171 */       String string2 = connection.getAddressAsString(this.server.shouldLogIps());
/* 172 */       LOGGER.info("{}[{}] logged in with entity id {} at ({}, {}, {})", new Object[] { player.getName().getString(), string2, Integer.valueOf(player.getId()), Double.valueOf(player.getX()), Double.valueOf(player.getY()), Double.valueOf(player.getZ()) });
/*     */ 
/*     */       
/* 175 */       WorldProperties worldProperties = serverWorld2.getLevelProperties();
/* 176 */       player.readGameModeData(optional2.orElse(null));
/* 177 */       ServerPlayNetworkHandler serverPlayNetworkHandler = new ServerPlayNetworkHandler(this.server, connection, player, clientData);
/* 178 */       connection.transitionInbound(PlayStateFactories.C2S.bind(RegistryByteBuf.makeFactory((DynamicRegistryManager)this.server.getRegistryManager()), serverPlayNetworkHandler), (PacketListener)serverPlayNetworkHandler);
/*     */ 
/*     */       
/* 181 */       GameRules gameRules = serverWorld2.getGameRules();
/* 182 */       boolean bl = gameRules.getBoolean(GameRules.DO_IMMEDIATE_RESPAWN);
/* 183 */       boolean bl2 = gameRules.getBoolean(GameRules.REDUCED_DEBUG_INFO);
/* 184 */       boolean bl3 = gameRules.getBoolean(GameRules.DO_LIMITED_CRAFTING);
/* 185 */       serverPlayNetworkHandler.sendPacket((Packet)new GameJoinS2CPacket(player
/*     */             
/* 187 */             .getId(), worldProperties
/* 188 */             .isHardcore(), this.server
/* 189 */             .getWorldRegistryKeys(), 
/* 190 */             getMaxPlayerCount(), this.viewDistance, this.simulationDistance, bl2, !bl, bl3, player
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 196 */             .createCommonPlayerSpawnInfo(serverWorld2), this.server
/* 197 */             .shouldEnforceSecureProfile()));
/*     */ 
/*     */       
/* 200 */       serverPlayNetworkHandler.sendPacket((Packet)new DifficultyS2CPacket(worldProperties.getDifficulty(), worldProperties.isDifficultyLocked()));
/* 201 */       serverPlayNetworkHandler.sendPacket((Packet)new PlayerAbilitiesS2CPacket(player.getAbilities()));
/* 202 */       serverPlayNetworkHandler.sendPacket((Packet)new UpdateSelectedSlotS2CPacket(player.getInventory().getSelectedSlot()));
/* 203 */       ServerRecipeManager serverRecipeManager = this.server.getRecipeManager();
/* 204 */       serverPlayNetworkHandler.sendPacket((Packet)new SynchronizeRecipesS2CPacket(serverRecipeManager
/* 205 */             .getPropertySets(), serverRecipeManager.getStonecutterRecipeForSync()));
/*     */       
/* 207 */       sendCommandTree(player);
/* 208 */       player.getStatHandler().updateStatSet();
/* 209 */       player.getRecipeBook().sendInitRecipesPacket(player);
/* 210 */       sendScoreboard(serverWorld2.getScoreboard(), player);
/* 211 */       this.server.forcePlayerSampleUpdate();
/*     */       
/* 213 */       if (player.getGameProfile().getName().equalsIgnoreCase(string)) {
/* 214 */         mutableText = Text.translatable("multiplayer.player.joined", new Object[] { player.getDisplayName() });
/*     */       } else {
/* 216 */         mutableText = Text.translatable("multiplayer.player.joined.renamed", new Object[] { player.getDisplayName(), string });
/*     */       } 
/*     */       
/* 219 */       broadcast((Text)mutableText.formatted(Formatting.YELLOW), false);
/* 220 */       serverPlayNetworkHandler.requestTeleport(player.getX(), player.getY(), player.getZ(), player.getYaw(), player.getPitch());
/* 221 */       ServerMetadata serverMetadata = this.server.getServerMetadata();
/* 222 */       if (serverMetadata != null && !clientData.transferred()) {
/* 223 */         player.sendServerMetadata(serverMetadata);
/*     */       }
/*     */       
/* 226 */       player.networkHandler.sendPacket((Packet)PlayerListS2CPacket.entryFromPlayer(this.players));
/* 227 */       this.players.add(player);
/* 228 */       this.playerMap.put(player.getUuid(), player);
/* 229 */       sendToAll((Packet<?>)PlayerListS2CPacket.entryFromPlayer(List.of(player)));
/* 230 */       sendWorldInfo(player, serverWorld2);
/* 231 */       serverWorld2.onPlayerConnected(player);
/* 232 */       this.server.getBossBarManager().onPlayerConnect(player);
/* 233 */       sendStatusEffects(player);
/* 234 */       optional2.ifPresent(view -> {
/*     */             serverPlayerEntity.readEnderPearls(view);
/*     */             serverPlayerEntity.readRootVehicle(view);
/*     */           });
/* 238 */       player.onSpawn();
/*     */       
/* 240 */       logging.close(); } catch (Throwable throwable) { try { logging.close(); }
/*     */       catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */        throw throwable; }
/* 243 */      } protected void sendScoreboard(ServerScoreboard scoreboard, ServerPlayerEntity player) { Set<ScoreboardObjective> set = Sets.newHashSet();
/*     */     
/* 245 */     for (Team team : scoreboard.getTeams()) {
/* 246 */       player.networkHandler.sendPacket((Packet)TeamS2CPacket.updateTeam(team, true));
/*     */     }
/*     */     
/* 249 */     for (ScoreboardDisplaySlot scoreboardDisplaySlot : ScoreboardDisplaySlot.values()) {
/* 250 */       ScoreboardObjective scoreboardObjective = scoreboard.getObjectiveForSlot(scoreboardDisplaySlot);
/* 251 */       if (scoreboardObjective != null && !set.contains(scoreboardObjective)) {
/* 252 */         List<Packet<?>> list = scoreboard.createChangePackets(scoreboardObjective); for (Packet<?> packet : list) {
/* 253 */           player.networkHandler.sendPacket(packet);
/*     */         }
/*     */         
/* 256 */         set.add(scoreboardObjective);
/*     */       } 
/*     */     }  }
/*     */ 
/*     */   
/*     */   public void setMainWorld(ServerWorld world) {
/* 262 */     world.getWorldBorder().addListener(new WorldBorderListener(this)
/*     */         {
/*     */           public void onSizeChange(WorldBorder border, double size) {
/* 265 */             this.field_14365.sendToAll((Packet<?>)new WorldBorderSizeChangedS2CPacket(border));
/*     */           }
/*     */ 
/*     */           
/*     */           public void onInterpolateSize(WorldBorder border, double fromSize, double toSize, long time) {
/* 270 */             this.field_14365.sendToAll((Packet<?>)new WorldBorderInterpolateSizeS2CPacket(border));
/*     */           }
/*     */ 
/*     */           
/*     */           public void onCenterChanged(WorldBorder border, double centerX, double centerZ) {
/* 275 */             this.field_14365.sendToAll((Packet<?>)new WorldBorderCenterChangedS2CPacket(border));
/*     */           }
/*     */ 
/*     */           
/*     */           public void onWarningTimeChanged(WorldBorder border, int warningTime) {
/* 280 */             this.field_14365.sendToAll((Packet<?>)new WorldBorderWarningTimeChangedS2CPacket(border));
/*     */           }
/*     */ 
/*     */           
/*     */           public void onWarningBlocksChanged(WorldBorder border, int warningBlockDistance) {
/* 285 */             this.field_14365.sendToAll((Packet<?>)new WorldBorderWarningBlocksChangedS2CPacket(border));
/*     */           }
/*     */ 
/*     */           
/*     */           public void onDamagePerBlockChanged(WorldBorder border, double damagePerBlock) {}
/*     */ 
/*     */           
/*     */           public void onSafeZoneChanged(WorldBorder border, double safeZoneRadius) {}
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<ReadView> loadPlayerData(ServerPlayerEntity player, ErrorReporter errorReporter) {
/*     */     Optional<ReadView> optional;
/* 299 */     NbtCompound nbtCompound = this.server.getSaveProperties().getPlayerData();
/*     */     
/* 301 */     if (this.server.isHost(player.getGameProfile()) && nbtCompound != null) {
/* 302 */       ReadView readView = NbtReadView.create(errorReporter, (RegistryWrapper.WrapperLookup)player.getRegistryManager(), nbtCompound);
/* 303 */       optional = Optional.of(readView);
/* 304 */       player.readData(readView);
/* 305 */       LOGGER.debug("loading single player");
/*     */     } else {
/* 307 */       optional = this.saveHandler.loadPlayerData((PlayerEntity)player, errorReporter);
/*     */     } 
/*     */     
/* 310 */     return optional;
/*     */   }
/*     */   
/*     */   protected void savePlayerData(ServerPlayerEntity player) {
/* 314 */     this.saveHandler.savePlayerData((PlayerEntity)player);
/* 315 */     ServerStatHandler serverStatHandler = this.statisticsMap.get(player.getUuid());
/* 316 */     if (serverStatHandler != null) {
/* 317 */       serverStatHandler.save();
/*     */     }
/*     */     
/* 320 */     PlayerAdvancementTracker playerAdvancementTracker = this.advancementTrackers.get(player.getUuid());
/* 321 */     if (playerAdvancementTracker != null) {
/* 322 */       playerAdvancementTracker.save();
/*     */     }
/*     */   }
/*     */   
/*     */   public void remove(ServerPlayerEntity player) {
/* 327 */     ServerWorld serverWorld = player.getWorld();
/* 328 */     player.incrementStat(Stats.LEAVE_GAME);
/* 329 */     savePlayerData(player);
/* 330 */     if (player.hasVehicle()) {
/* 331 */       Entity entity = player.getRootVehicle();
/* 332 */       if (entity.hasPlayerRider()) {
/* 333 */         LOGGER.debug("Removing player mount");
/* 334 */         player.stopRiding();
/* 335 */         entity.streamPassengersAndSelf().forEach(entity -> entity.setRemoved(Entity.RemovalReason.UNLOADED_WITH_PLAYER));
/*     */       } 
/*     */     } 
/*     */     
/* 339 */     player.detach();
/*     */     
/* 341 */     for (EnderPearlEntity enderPearlEntity : player.getEnderPearls()) {
/* 342 */       enderPearlEntity.setRemoved(Entity.RemovalReason.UNLOADED_WITH_PLAYER);
/*     */     }
/*     */     
/* 345 */     serverWorld.removePlayer(player, Entity.RemovalReason.UNLOADED_WITH_PLAYER);
/* 346 */     player.getAdvancementTracker().clearCriteria();
/* 347 */     this.players.remove(player);
/* 348 */     this.server.getBossBarManager().onPlayerDisconnect(player);
/* 349 */     UUID uUID = player.getUuid();
/* 350 */     ServerPlayerEntity serverPlayerEntity = this.playerMap.get(uUID);
/* 351 */     if (serverPlayerEntity == player) {
/* 352 */       this.playerMap.remove(uUID);
/* 353 */       this.statisticsMap.remove(uUID);
/* 354 */       this.advancementTrackers.remove(uUID);
/*     */     } 
/*     */     
/* 357 */     sendToAll((Packet<?>)new PlayerRemoveS2CPacket(List.of(player.getUuid())));
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Text checkCanJoin(SocketAddress address, GameProfile profile) {
/* 362 */     if (this.bannedProfiles.contains(profile)) {
/* 363 */       BannedPlayerEntry bannedPlayerEntry = this.bannedProfiles.get(profile);
/* 364 */       MutableText mutableText = Text.translatable("multiplayer.disconnect.banned.reason", new Object[] { bannedPlayerEntry.getReason() });
/* 365 */       if (bannedPlayerEntry.getExpiryDate() != null) {
/* 366 */         mutableText.append((Text)Text.translatable("multiplayer.disconnect.banned.expiration", new Object[] { DATE_FORMATTER.format(bannedPlayerEntry.getExpiryDate()) }));
/*     */       }
/*     */       
/* 369 */       return (Text)mutableText;
/* 370 */     }  if (!isWhitelisted(profile))
/* 371 */       return (Text)Text.translatable("multiplayer.disconnect.not_whitelisted"); 
/* 372 */     if (this.bannedIps.isBanned(address)) {
/* 373 */       BannedIpEntry bannedIpEntry = this.bannedIps.get(address);
/* 374 */       MutableText mutableText = Text.translatable("multiplayer.disconnect.banned_ip.reason", new Object[] { bannedIpEntry.getReason() });
/* 375 */       if (bannedIpEntry.getExpiryDate() != null) {
/* 376 */         mutableText.append((Text)Text.translatable("multiplayer.disconnect.banned_ip.expiration", new Object[] { DATE_FORMATTER.format(bannedIpEntry.getExpiryDate()) }));
/*     */       }
/*     */       
/* 379 */       return (Text)mutableText;
/*     */     } 
/* 381 */     return (Text)((this.players.size() >= this.maxPlayers && !canBypassPlayerLimit(profile)) ? Text.translatable("multiplayer.disconnect.server_full") : null);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean disconnectDuplicateLogins(GameProfile profile) {
/* 386 */     UUID uUID = profile.getId();
/* 387 */     Set<ServerPlayerEntity> set = Sets.newIdentityHashSet();
/*     */     
/* 389 */     for (ServerPlayerEntity serverPlayerEntity : this.players) {
/* 390 */       if (serverPlayerEntity.getUuid().equals(uUID)) {
/* 391 */         set.add(serverPlayerEntity);
/*     */       }
/*     */     } 
/*     */     
/* 395 */     ServerPlayerEntity serverPlayerEntity2 = this.playerMap.get(profile.getId());
/* 396 */     if (serverPlayerEntity2 != null) {
/* 397 */       set.add(serverPlayerEntity2);
/*     */     }
/*     */     
/* 400 */     for (ServerPlayerEntity serverPlayerEntity3 : set) {
/* 401 */       serverPlayerEntity3.networkHandler.disconnect(DUPLICATE_LOGIN_TEXT);
/*     */     }
/*     */     
/* 404 */     return !set.isEmpty();
/*     */   }
/*     */   
/*     */   public ServerPlayerEntity respawnPlayer(ServerPlayerEntity player, boolean alive, Entity.RemovalReason removalReason) {
/* 408 */     this.players.remove(player);
/* 409 */     player.getWorld().removePlayer(player, removalReason);
/* 410 */     TeleportTarget teleportTarget = player.getRespawnTarget(!alive, TeleportTarget.NO_OP);
/* 411 */     ServerWorld serverWorld = teleportTarget.world();
/* 412 */     ServerPlayerEntity serverPlayerEntity = new ServerPlayerEntity(this.server, serverWorld, player.getGameProfile(), player.getClientOptions());
/* 413 */     serverPlayerEntity.networkHandler = player.networkHandler;
/* 414 */     serverPlayerEntity.copyFrom(player, alive);
/* 415 */     serverPlayerEntity.setId(player.getId());
/* 416 */     serverPlayerEntity.setMainArm(player.getMainArm());
/* 417 */     if (!teleportTarget.missingRespawnBlock()) {
/* 418 */       serverPlayerEntity.setSpawnPointFrom(player);
/*     */     }
/*     */     
/* 421 */     for (String string : player.getCommandTags()) {
/* 422 */       serverPlayerEntity.addCommandTag(string);
/*     */     }
/*     */     
/* 425 */     Vec3d vec3d = teleportTarget.position();
/* 426 */     serverPlayerEntity.refreshPositionAndAngles(vec3d.x, vec3d.y, vec3d.z, teleportTarget.yaw(), teleportTarget.pitch());
/* 427 */     if (teleportTarget.missingRespawnBlock()) {
/* 428 */       serverPlayerEntity.networkHandler.sendPacket((Packet)new GameStateChangeS2CPacket(GameStateChangeS2CPacket.NO_RESPAWN_BLOCK, 0.0F));
/*     */     }
/*     */ 
/*     */     
/* 432 */     byte b = alive ? 1 : 0;
/* 433 */     ServerWorld serverWorld2 = serverPlayerEntity.getWorld();
/* 434 */     WorldProperties worldProperties = serverWorld2.getLevelProperties();
/* 435 */     serverPlayerEntity.networkHandler.sendPacket((Packet)new PlayerRespawnS2CPacket(serverPlayerEntity.createCommonPlayerSpawnInfo(serverWorld2), b));
/* 436 */     serverPlayerEntity.networkHandler.requestTeleport(serverPlayerEntity.getX(), serverPlayerEntity.getY(), serverPlayerEntity.getZ(), serverPlayerEntity.getYaw(), serverPlayerEntity.getPitch());
/*     */     
/* 438 */     serverPlayerEntity.networkHandler.sendPacket((Packet)new PlayerSpawnPositionS2CPacket(serverWorld.getSpawnPos(), serverWorld.getSpawnAngle()));
/* 439 */     serverPlayerEntity.networkHandler.sendPacket((Packet)new DifficultyS2CPacket(worldProperties.getDifficulty(), worldProperties.isDifficultyLocked()));
/* 440 */     serverPlayerEntity.networkHandler.sendPacket((Packet)new ExperienceBarUpdateS2CPacket(serverPlayerEntity.experienceProgress, serverPlayerEntity.totalExperience, serverPlayerEntity.experienceLevel));
/*     */     
/* 442 */     sendStatusEffects(serverPlayerEntity);
/* 443 */     sendWorldInfo(serverPlayerEntity, serverWorld);
/* 444 */     sendCommandTree(serverPlayerEntity);
/* 445 */     serverWorld.onPlayerRespawned(serverPlayerEntity);
/* 446 */     this.players.add(serverPlayerEntity);
/* 447 */     this.playerMap.put(serverPlayerEntity.getUuid(), serverPlayerEntity);
/* 448 */     serverPlayerEntity.onSpawn();
/* 449 */     serverPlayerEntity.setHealth(serverPlayerEntity.getHealth());
/* 450 */     ServerPlayerEntity.Respawn respawn = serverPlayerEntity.getRespawn();
/* 451 */     if (!alive && respawn != null) {
/* 452 */       ServerWorld serverWorld3 = this.server.getWorld(respawn.dimension());
/* 453 */       if (serverWorld3 != null) {
/* 454 */         BlockPos blockPos = respawn.pos();
/* 455 */         BlockState blockState = serverWorld3.getBlockState(blockPos);
/* 456 */         if (blockState.isOf(Blocks.RESPAWN_ANCHOR)) {
/* 457 */           serverPlayerEntity.networkHandler.sendPacket((Packet)new PlaySoundS2CPacket((RegistryEntry)SoundEvents.BLOCK_RESPAWN_ANCHOR_DEPLETE, SoundCategory.BLOCKS, blockPos.getX(), blockPos.getY(), blockPos.getZ(), 1.0F, 1.0F, serverWorld.getRandom().nextLong()));
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 474 */     return serverPlayerEntity;
/*     */   }
/*     */   
/*     */   public void sendStatusEffects(ServerPlayerEntity player) {
/* 478 */     sendStatusEffects((LivingEntity)player, player.networkHandler);
/*     */   }
/*     */   
/*     */   public void sendStatusEffects(LivingEntity entity, ServerPlayNetworkHandler networkHandler) {
/* 482 */     for (StatusEffectInstance statusEffectInstance : entity.getStatusEffects()) {
/* 483 */       networkHandler.sendPacket((Packet)new EntityStatusEffectS2CPacket(entity.getId(), statusEffectInstance, false));
/*     */     }
/*     */   }
/*     */   
/*     */   public void sendCommandTree(ServerPlayerEntity player) {
/* 488 */     GameProfile gameProfile = player.getGameProfile();
/* 489 */     int i = this.server.getPermissionLevel(gameProfile);
/* 490 */     sendCommandTree(player, i);
/*     */   }
/*     */   
/*     */   public void updatePlayerLatency() {
/* 494 */     if (++this.latencyUpdateTimer > 600) {
/* 495 */       sendToAll((Packet<?>)new PlayerListS2CPacket(EnumSet.of(PlayerListS2CPacket.Action.UPDATE_LATENCY), this.players));
/* 496 */       this.latencyUpdateTimer = 0;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void sendToAll(Packet<?> packet) {
/* 501 */     for (ServerPlayerEntity serverPlayerEntity : this.players) {
/* 502 */       serverPlayerEntity.networkHandler.sendPacket(packet);
/*     */     }
/*     */   }
/*     */   
/*     */   public void sendToDimension(Packet<?> packet, RegistryKey<World> dimension) {
/* 507 */     for (ServerPlayerEntity serverPlayerEntity : this.players) {
/* 508 */       if (serverPlayerEntity.getWorld().getRegistryKey() == dimension) {
/* 509 */         serverPlayerEntity.networkHandler.sendPacket(packet);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void sendToTeam(PlayerEntity source, Text message) {
/* 515 */     Team team = source.getScoreboardTeam();
/* 516 */     if (team == null)
/* 517 */       return;  Collection<String> collection = team.getPlayerList(); for (String string : collection) {
/* 518 */       ServerPlayerEntity serverPlayerEntity = getPlayer(string);
/* 519 */       if (serverPlayerEntity == null || serverPlayerEntity == source)
/* 520 */         continue;  serverPlayerEntity.sendMessage(message);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void sendToOtherTeams(PlayerEntity source, Text message) {
/* 527 */     Team team = source.getScoreboardTeam();
/* 528 */     if (team == null) {
/* 529 */       broadcast(message, false); return;
/*     */     } 
/* 531 */     for (int i = 0; i < this.players.size(); i++) {
/* 532 */       ServerPlayerEntity serverPlayerEntity = this.players.get(i);
/* 533 */       if (serverPlayerEntity.getScoreboardTeam() != team) {
/* 534 */         serverPlayerEntity.sendMessage(message);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public String[] getPlayerNames() {
/* 541 */     String[] strings = new String[this.players.size()];
/*     */     
/* 543 */     for (int i = 0; i < this.players.size(); i++) {
/* 544 */       strings[i] = ((ServerPlayerEntity)this.players.get(i)).getGameProfile().getName();
/*     */     }
/*     */     
/* 547 */     return strings;
/*     */   }
/*     */   
/*     */   public BannedPlayerList getUserBanList() {
/* 551 */     return this.bannedProfiles;
/*     */   }
/*     */   
/*     */   public BannedIpList getIpBanList() {
/* 555 */     return this.bannedIps;
/*     */   }
/*     */   
/*     */   public void addToOperators(GameProfile profile) {
/* 559 */     this.ops.add(new OperatorEntry(profile, this.server.getOpPermissionLevel(), this.ops.canBypassPlayerLimit(profile)));
/* 560 */     ServerPlayerEntity serverPlayerEntity = getPlayer(profile.getId());
/* 561 */     if (serverPlayerEntity != null) {
/* 562 */       sendCommandTree(serverPlayerEntity);
/*     */     }
/*     */   }
/*     */   
/*     */   public void removeFromOperators(GameProfile profile) {
/* 567 */     this.ops.remove(profile);
/* 568 */     ServerPlayerEntity serverPlayerEntity = getPlayer(profile.getId());
/* 569 */     if (serverPlayerEntity != null) {
/* 570 */       sendCommandTree(serverPlayerEntity);
/*     */     }
/*     */   }
/*     */   
/*     */   private void sendCommandTree(ServerPlayerEntity player, int permissionLevel) {
/* 575 */     if (player.networkHandler != null) {
/*     */       byte b;
/* 577 */       if (permissionLevel <= 0) {
/* 578 */         b = 24;
/* 579 */       } else if (permissionLevel >= 4) {
/* 580 */         b = 28;
/*     */       } else {
/* 582 */         b = (byte)(24 + permissionLevel);
/*     */       } 
/*     */       
/* 585 */       player.networkHandler.sendPacket((Packet)new EntityStatusS2CPacket((Entity)player, b));
/*     */     } 
/*     */     
/* 588 */     this.server.getCommandManager().sendCommandTree(player);
/*     */   }
/*     */   
/*     */   public boolean isWhitelisted(GameProfile profile) {
/* 592 */     return (!this.whitelistEnabled || this.ops.contains(profile) || this.whitelist.contains(profile));
/*     */   }
/*     */   
/*     */   public boolean isOperator(GameProfile profile) {
/* 596 */     return (this.ops.contains(profile) || (this.server.isHost(profile) && this.server.getSaveProperties().areCommandsAllowed()) || this.cheatsAllowed);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public ServerPlayerEntity getPlayer(String name) {
/* 601 */     int i = this.players.size();
/*     */     
/* 603 */     for (int j = 0; j < i; j++) {
/* 604 */       ServerPlayerEntity serverPlayerEntity = this.players.get(j);
/* 605 */       if (serverPlayerEntity.getGameProfile().getName().equalsIgnoreCase(name)) {
/* 606 */         return serverPlayerEntity;
/*     */       }
/*     */     } 
/*     */     
/* 610 */     return null;
/*     */   }
/*     */   
/*     */   public void sendToAround(@Nullable PlayerEntity player, double x, double y, double z, double distance, RegistryKey<World> worldKey, Packet<?> packet) {
/* 614 */     for (int i = 0; i < this.players.size(); i++) {
/* 615 */       ServerPlayerEntity serverPlayerEntity = this.players.get(i);
/* 616 */       if (serverPlayerEntity != player && serverPlayerEntity.getWorld().getRegistryKey() == worldKey) {
/* 617 */         double d = x - serverPlayerEntity.getX();
/* 618 */         double e = y - serverPlayerEntity.getY();
/* 619 */         double f = z - serverPlayerEntity.getZ();
/* 620 */         if (d * d + e * e + f * f < distance * distance) {
/* 621 */           serverPlayerEntity.networkHandler.sendPacket(packet);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void saveAllPlayerData() {
/* 628 */     for (int i = 0; i < this.players.size(); i++) {
/* 629 */       savePlayerData(this.players.get(i));
/*     */     }
/*     */   }
/*     */   
/*     */   public Whitelist getWhitelist() {
/* 634 */     return this.whitelist;
/*     */   }
/*     */   
/*     */   public String[] getWhitelistedNames() {
/* 638 */     return this.whitelist.getNames();
/*     */   }
/*     */   
/*     */   public OperatorList getOpList() {
/* 642 */     return this.ops;
/*     */   }
/*     */   
/*     */   public String[] getOpNames() {
/* 646 */     return this.ops.getNames();
/*     */   }
/*     */ 
/*     */   
/*     */   public void reloadWhitelist() {}
/*     */   
/*     */   public void sendWorldInfo(ServerPlayerEntity player, ServerWorld world) {
/* 653 */     WorldBorder worldBorder = this.server.getOverworld().getWorldBorder();
/* 654 */     player.networkHandler.sendPacket((Packet)new WorldBorderInitializeS2CPacket(worldBorder));
/* 655 */     player.networkHandler.sendPacket((Packet)new WorldTimeUpdateS2CPacket(world.getTime(), world.getTimeOfDay(), world.getGameRules().getBoolean(GameRules.DO_DAYLIGHT_CYCLE)));
/*     */     
/* 657 */     player.networkHandler.sendPacket((Packet)new PlayerSpawnPositionS2CPacket(world.getSpawnPos(), world.getSpawnAngle()));
/* 658 */     if (world.isRaining()) {
/* 659 */       player.networkHandler.sendPacket((Packet)new GameStateChangeS2CPacket(GameStateChangeS2CPacket.RAIN_STARTED, 0.0F));
/* 660 */       player.networkHandler.sendPacket((Packet)new GameStateChangeS2CPacket(GameStateChangeS2CPacket.RAIN_GRADIENT_CHANGED, world.getRainGradient(1.0F)));
/* 661 */       player.networkHandler.sendPacket((Packet)new GameStateChangeS2CPacket(GameStateChangeS2CPacket.THUNDER_GRADIENT_CHANGED, world.getThunderGradient(1.0F)));
/*     */     } 
/*     */     
/* 664 */     player.networkHandler.sendPacket((Packet)new GameStateChangeS2CPacket(GameStateChangeS2CPacket.INITIAL_CHUNKS_COMING, 0.0F));
/* 665 */     this.server.getTickManager().sendPackets(player);
/*     */   }
/*     */   
/*     */   public void sendPlayerStatus(ServerPlayerEntity player) {
/* 669 */     player.playerScreenHandler.syncState();
/* 670 */     player.markHealthDirty();
/* 671 */     player.networkHandler.sendPacket((Packet)new UpdateSelectedSlotS2CPacket(player.getInventory().getSelectedSlot()));
/*     */   }
/*     */   
/*     */   public int getCurrentPlayerCount() {
/* 675 */     return this.players.size();
/*     */   }
/*     */   
/*     */   public int getMaxPlayerCount() {
/* 679 */     return this.maxPlayers;
/*     */   }
/*     */   
/*     */   public boolean isWhitelistEnabled() {
/* 683 */     return this.whitelistEnabled;
/*     */   }
/*     */   
/*     */   public void setWhitelistEnabled(boolean whitelistEnabled) {
/* 687 */     this.whitelistEnabled = whitelistEnabled;
/*     */   }
/*     */   
/*     */   public List<ServerPlayerEntity> getPlayersByIp(String ip) {
/* 691 */     List<ServerPlayerEntity> list = Lists.newArrayList();
/*     */     
/* 693 */     for (ServerPlayerEntity serverPlayerEntity : this.players) {
/* 694 */       if (serverPlayerEntity.getIp().equals(ip)) {
/* 695 */         list.add(serverPlayerEntity);
/*     */       }
/*     */     } 
/*     */     
/* 699 */     return list;
/*     */   }
/*     */   
/*     */   public int getViewDistance() {
/* 703 */     return this.viewDistance;
/*     */   }
/*     */   
/*     */   public int getSimulationDistance() {
/* 707 */     return this.simulationDistance;
/*     */   }
/*     */   
/*     */   public MinecraftServer getServer() {
/* 711 */     return this.server;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public NbtCompound getUserData() {
/* 721 */     return null;
/*     */   }
/*     */   
/*     */   public void setCheatsAllowed(boolean cheatsAllowed) {
/* 725 */     this.cheatsAllowed = cheatsAllowed;
/*     */   }
/*     */   
/*     */   public void disconnectAllPlayers() {
/* 729 */     for (int i = 0; i < this.players.size(); i++) {
/* 730 */       ((ServerPlayerEntity)this.players.get(i)).networkHandler.disconnect((Text)Text.translatable("multiplayer.disconnect.server_shutdown"));
/*     */     }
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
/*     */   public void broadcast(Text message, boolean overlay) {
/* 745 */     broadcast(message, player -> text, overlay);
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
/*     */   public void broadcast(Text message, Function<ServerPlayerEntity, Text> playerMessageFactory, boolean overlay) {
/* 761 */     this.server.sendMessage(message);
/*     */     
/* 763 */     for (ServerPlayerEntity serverPlayerEntity : this.players) {
/* 764 */       Text text = playerMessageFactory.apply(serverPlayerEntity);
/* 765 */       if (text != null) {
/* 766 */         serverPlayerEntity.sendMessageToClient(text, overlay);
/*     */       }
/*     */     } 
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
/*     */   public void broadcast(SignedMessage message, ServerCommandSource source, MessageType.Parameters params) {
/* 783 */     Objects.requireNonNull(source); broadcast(message, source::shouldFilterText, source.getPlayer(), params);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void broadcast(SignedMessage message, ServerPlayerEntity sender, MessageType.Parameters params) {
/* 805 */     Objects.requireNonNull(sender); broadcast(message, sender::shouldFilterMessagesSentTo, sender, params);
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void broadcast(SignedMessage message, Predicate<ServerPlayerEntity> shouldSendFiltered, @Nullable ServerPlayerEntity sender, MessageType.Parameters params) {
/*     */     int i;
/* 827 */     boolean bl = verify(message);
/* 828 */     this.server.logChatMessage(message.getContent(), params, bl ? null : "Not Secure");
/* 829 */     SentMessage sentMessage = SentMessage.of(message);
/* 830 */     boolean bl2 = false;
/*     */     
/* 832 */     for (ServerPlayerEntity serverPlayerEntity : this.players) {
/* 833 */       boolean bl3 = shouldSendFiltered.test(serverPlayerEntity);
/* 834 */       serverPlayerEntity.sendChatMessage(sentMessage, bl3, params);
/* 835 */       i = bl2 | ((bl3 && message.isFullyFiltered()) ? 1 : 0);
/*     */     } 
/*     */     
/* 838 */     if (i != 0 && sender != null) {
/* 839 */       sender.sendMessage(FILTERED_FULL_TEXT);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean verify(SignedMessage message) {
/* 850 */     return (message.hasSignature() && !message.isExpiredOnServer(Instant.now()));
/*     */   }
/*     */   
/*     */   public ServerStatHandler createStatHandler(PlayerEntity player) {
/* 854 */     UUID uUID = player.getUuid();
/* 855 */     ServerStatHandler serverStatHandler = this.statisticsMap.get(uUID);
/* 856 */     if (serverStatHandler == null) {
/* 857 */       File file = this.server.getSavePath(WorldSavePath.STATS).toFile();
/* 858 */       File file2 = new File(file, String.valueOf(uUID) + ".json");
/* 859 */       if (!file2.exists()) {
/* 860 */         File file3 = new File(file, player.getName().getString() + ".json");
/* 861 */         Path path = file3.toPath();
/* 862 */         if (PathUtil.isNormal(path) && PathUtil.isAllowedName(path) && path.startsWith(file.getPath()) && file3.isFile()) {
/* 863 */           file3.renameTo(file2);
/*     */         }
/*     */       } 
/*     */       
/* 867 */       serverStatHandler = new ServerStatHandler(this.server, file2);
/* 868 */       this.statisticsMap.put(uUID, serverStatHandler);
/*     */     } 
/*     */     
/* 871 */     return serverStatHandler;
/*     */   }
/*     */   
/*     */   public PlayerAdvancementTracker getAdvancementTracker(ServerPlayerEntity player) {
/* 875 */     UUID uUID = player.getUuid();
/* 876 */     PlayerAdvancementTracker playerAdvancementTracker = this.advancementTrackers.get(uUID);
/* 877 */     if (playerAdvancementTracker == null) {
/* 878 */       Path path = this.server.getSavePath(WorldSavePath.ADVANCEMENTS).resolve(String.valueOf(uUID) + ".json");
/* 879 */       playerAdvancementTracker = new PlayerAdvancementTracker(this.server.getDataFixer(), this, this.server.getAdvancementLoader(), path, player);
/* 880 */       this.advancementTrackers.put(uUID, playerAdvancementTracker);
/*     */     } 
/*     */     
/* 883 */     playerAdvancementTracker.setOwner(player);
/* 884 */     return playerAdvancementTracker;
/*     */   }
/*     */   
/*     */   public void setViewDistance(int viewDistance) {
/* 888 */     this.viewDistance = viewDistance;
/* 889 */     sendToAll((Packet<?>)new ChunkLoadDistanceS2CPacket(viewDistance));
/*     */     
/* 891 */     for (ServerWorld serverWorld : this.server.getWorlds()) {
/* 892 */       if (serverWorld != null) {
/* 893 */         serverWorld.getChunkManager().applyViewDistance(viewDistance);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public void setSimulationDistance(int simulationDistance) {
/* 899 */     this.simulationDistance = simulationDistance;
/* 900 */     sendToAll((Packet<?>)new SimulationDistanceS2CPacket(simulationDistance));
/*     */     
/* 902 */     for (ServerWorld serverWorld : this.server.getWorlds()) {
/* 903 */       if (serverWorld != null) {
/* 904 */         serverWorld.getChunkManager().applySimulationDistance(simulationDistance);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<ServerPlayerEntity> getPlayerList() {
/* 914 */     return this.players;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public ServerPlayerEntity getPlayer(UUID uuid) {
/* 919 */     return this.playerMap.get(uuid);
/*     */   }
/*     */   
/*     */   public boolean canBypassPlayerLimit(GameProfile profile) {
/* 923 */     return false;
/*     */   }
/*     */   
/*     */   public void onDataPacksReloaded() {
/* 927 */     for (PlayerAdvancementTracker playerAdvancementTracker : this.advancementTrackers.values()) {
/* 928 */       playerAdvancementTracker.reload(this.server.getAdvancementLoader());
/*     */     }
/*     */     
/* 931 */     sendToAll((Packet<?>)new SynchronizeTagsS2CPacket(TagPacketSerializer.serializeTags(this.registryManager)));
/* 932 */     ServerRecipeManager serverRecipeManager = this.server.getRecipeManager();
/*     */     
/* 934 */     SynchronizeRecipesS2CPacket synchronizeRecipesS2CPacket = new SynchronizeRecipesS2CPacket(serverRecipeManager.getPropertySets(), serverRecipeManager.getStonecutterRecipeForSync());
/*     */ 
/*     */     
/* 937 */     for (ServerPlayerEntity serverPlayerEntity : this.players) {
/* 938 */       serverPlayerEntity.networkHandler.sendPacket((Packet)synchronizeRecipesS2CPacket);
/* 939 */       serverPlayerEntity.getRecipeBook().sendInitRecipesPacket(serverPlayerEntity);
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean areCheatsAllowed() {
/* 944 */     return this.cheatsAllowed;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\PlayerManager.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */