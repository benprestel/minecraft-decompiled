/*      */ package net.minecraft.server.network;
/*      */ 
/*      */ import com.google.common.cache.CacheBuilder;
/*      */ import com.google.common.cache.CacheLoader;
/*      */ import com.google.common.cache.LoadingCache;
/*      */ import com.google.common.hash.HashCode;
/*      */ import com.google.common.net.InetAddresses;
/*      */ import com.mojang.authlib.GameProfile;
/*      */ import com.mojang.datafixers.kinds.App;
/*      */ import com.mojang.datafixers.kinds.Applicative;
/*      */ import com.mojang.datafixers.util.Either;
/*      */ import com.mojang.datafixers.util.Function4;
/*      */ import com.mojang.logging.LogUtils;
/*      */ import com.mojang.serialization.Codec;
/*      */ import com.mojang.serialization.DynamicOps;
/*      */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*      */ import java.net.InetSocketAddress;
/*      */ import java.net.SocketAddress;
/*      */ import java.util.Collection;
/*      */ import java.util.HashSet;
/*      */ import java.util.List;
/*      */ import java.util.Objects;
/*      */ import java.util.Optional;
/*      */ import java.util.OptionalInt;
/*      */ import java.util.Set;
/*      */ import java.util.UUID;
/*      */ import java.util.function.Consumer;
/*      */ import java.util.function.Supplier;
/*      */ import java.util.stream.Collectors;
/*      */ import java.util.stream.Stream;
/*      */ import net.minecraft.advancement.PlayerAdvancementTracker;
/*      */ import net.minecraft.advancement.criterion.Criteria;
/*      */ import net.minecraft.block.BedBlock;
/*      */ import net.minecraft.block.Block;
/*      */ import net.minecraft.block.BlockState;
/*      */ import net.minecraft.block.HorizontalFacingBlock;
/*      */ import net.minecraft.block.RespawnAnchorBlock;
/*      */ import net.minecraft.block.entity.BlockEntity;
/*      */ import net.minecraft.block.entity.CommandBlockBlockEntity;
/*      */ import net.minecraft.block.entity.SculkShriekerWarningManager;
/*      */ import net.minecraft.block.entity.SignBlockEntity;
/*      */ import net.minecraft.command.argument.EntityAnchorArgumentType;
/*      */ import net.minecraft.component.Component;
/*      */ import net.minecraft.component.DataComponentTypes;
/*      */ import net.minecraft.component.type.MapIdComponent;
/*      */ import net.minecraft.component.type.WrittenBookContentComponent;
/*      */ import net.minecraft.dialog.type.Dialog;
/*      */ import net.minecraft.enchantment.EnchantmentHelper;
/*      */ import net.minecraft.entity.Entity;
/*      */ import net.minecraft.entity.EntityPose;
/*      */ import net.minecraft.entity.EntityType;
/*      */ import net.minecraft.entity.EquipmentSlot;
/*      */ import net.minecraft.entity.ItemEntity;
/*      */ import net.minecraft.entity.LivingEntity;
/*      */ import net.minecraft.entity.SpawnReason;
/*      */ import net.minecraft.entity.attribute.EntityAttribute;
/*      */ import net.minecraft.entity.attribute.EntityAttributeInstance;
/*      */ import net.minecraft.entity.attribute.EntityAttributeModifier;
/*      */ import net.minecraft.entity.attribute.EntityAttributes;
/*      */ import net.minecraft.entity.damage.DamageSource;
/*      */ import net.minecraft.entity.damage.DamageTypes;
/*      */ import net.minecraft.entity.effect.StatusEffectInstance;
/*      */ import net.minecraft.entity.effect.StatusEffects;
/*      */ import net.minecraft.entity.mob.Angerable;
/*      */ import net.minecraft.entity.mob.HostileEntity;
/*      */ import net.minecraft.entity.mob.MobEntity;
/*      */ import net.minecraft.entity.passive.AbstractHorseEntity;
/*      */ import net.minecraft.entity.player.ItemCooldownManager;
/*      */ import net.minecraft.entity.player.PlayerEntity;
/*      */ import net.minecraft.entity.player.PlayerInventory;
/*      */ import net.minecraft.entity.player.PlayerPosition;
/*      */ import net.minecraft.entity.projectile.PersistentProjectileEntity;
/*      */ import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
/*      */ import net.minecraft.inventory.Inventory;
/*      */ import net.minecraft.item.FilledMapItem;
/*      */ import net.minecraft.item.Item;
/*      */ import net.minecraft.item.ItemStack;
/*      */ import net.minecraft.item.map.MapState;
/*      */ import net.minecraft.network.PacketCallbacks;
/*      */ import net.minecraft.network.encryption.PublicPlayerSession;
/*      */ import net.minecraft.network.message.ChatVisibility;
/*      */ import net.minecraft.network.message.MessageType;
/*      */ import net.minecraft.network.message.SentMessage;
/*      */ import net.minecraft.network.packet.Packet;
/*      */ import net.minecraft.network.packet.c2s.common.SyncedClientOptions;
/*      */ import net.minecraft.network.packet.s2c.common.ShowDialogS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.CloseScreenS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.CommonPlayerSpawnInfo;
/*      */ import net.minecraft.network.packet.s2c.play.DamageTiltS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.DeathMessageS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.DifficultyS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.EndCombatS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.EnterCombatS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.EntityAnimationS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.EntityPassengersSetS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.EntityStatusEffectS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.ExperienceBarUpdateS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.GameStateChangeS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.HealthUpdateS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.LookAtS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.OpenHorseScreenS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.OpenScreenS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.OpenWrittenBookS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.PlayerAbilitiesS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.PlayerRespawnS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.PlayerRotationS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.PositionFlag;
/*      */ import net.minecraft.network.packet.s2c.play.RemoveEntityStatusEffectS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.ScreenHandlerPropertyUpdateS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.ServerMetadataS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.SetCameraEntityS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.SetCursorItemS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.SetTradeOffersS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.SignEditorOpenS2CPacket;
/*      */ import net.minecraft.particle.BlockStateParticleEffect;
/*      */ import net.minecraft.particle.ParticleEffect;
/*      */ import net.minecraft.particle.ParticleTypes;
/*      */ import net.minecraft.particle.ParticlesMode;
/*      */ import net.minecraft.predicate.entity.EntityPredicates;
/*      */ import net.minecraft.recipe.Recipe;
/*      */ import net.minecraft.recipe.RecipeEntry;
/*      */ import net.minecraft.registry.Registries;
/*      */ import net.minecraft.registry.RegistryKey;
/*      */ import net.minecraft.registry.entry.RegistryEntry;
/*      */ import net.minecraft.registry.tag.FluidTags;
/*      */ import net.minecraft.scoreboard.AbstractTeam;
/*      */ import net.minecraft.scoreboard.ScoreAccess;
/*      */ import net.minecraft.scoreboard.ScoreHolder;
/*      */ import net.minecraft.scoreboard.ScoreboardCriterion;
/*      */ import net.minecraft.scoreboard.Team;
/*      */ import net.minecraft.screen.HorseScreenHandler;
/*      */ import net.minecraft.screen.NamedScreenHandlerFactory;
/*      */ import net.minecraft.screen.ScreenHandler;
/*      */ import net.minecraft.screen.ScreenHandlerListener;
/*      */ import net.minecraft.screen.ScreenHandlerSyncHandler;
/*      */ import net.minecraft.screen.ScreenTexts;
/*      */ import net.minecraft.screen.slot.Slot;
/*      */ import net.minecraft.screen.sync.TrackedSlot;
/*      */ import net.minecraft.server.MinecraftServer;
/*      */ import net.minecraft.server.PlayerManager;
/*      */ import net.minecraft.server.ServerMetadata;
/*      */ import net.minecraft.server.command.CommandOutput;
/*      */ import net.minecraft.server.command.ServerCommandSource;
/*      */ import net.minecraft.server.filter.TextStream;
/*      */ import net.minecraft.server.world.ChunkTicketType;
/*      */ import net.minecraft.server.world.ServerWorld;
/*      */ import net.minecraft.sound.SoundCategory;
/*      */ import net.minecraft.sound.SoundEvent;
/*      */ import net.minecraft.stat.ServerStatHandler;
/*      */ import net.minecraft.stat.Stat;
/*      */ import net.minecraft.stat.Stats;
/*      */ import net.minecraft.state.property.Property;
/*      */ import net.minecraft.storage.ReadView;
/*      */ import net.minecraft.storage.WriteView;
/*      */ import net.minecraft.text.HoverEvent;
/*      */ import net.minecraft.text.MutableText;
/*      */ import net.minecraft.text.Style;
/*      */ import net.minecraft.text.Text;
/*      */ import net.minecraft.util.Arm;
/*      */ import net.minecraft.util.Formatting;
/*      */ import net.minecraft.util.Hand;
/*      */ import net.minecraft.util.Identifier;
/*      */ import net.minecraft.util.PlayerInput;
/*      */ import net.minecraft.util.Unit;
/*      */ import net.minecraft.util.Util;
/*      */ import net.minecraft.util.Uuids;
/*      */ import net.minecraft.util.crash.CrashException;
/*      */ import net.minecraft.util.crash.CrashReport;
/*      */ import net.minecraft.util.crash.CrashReportSection;
/*      */ import net.minecraft.util.dynamic.HashCodeOps;
/*      */ import net.minecraft.util.math.BlockPos;
/*      */ import net.minecraft.util.math.Box;
/*      */ import net.minecraft.util.math.ChunkPos;
/*      */ import net.minecraft.util.math.ChunkSectionPos;
/*      */ import net.minecraft.util.math.Direction;
/*      */ import net.minecraft.util.math.GlobalPos;
/*      */ import net.minecraft.util.math.MathHelper;
/*      */ import net.minecraft.util.math.Vec3d;
/*      */ import net.minecraft.util.math.Vec3i;
/*      */ import net.minecraft.util.math.random.Random;
/*      */ import net.minecraft.util.profiler.Profiler;
/*      */ import net.minecraft.util.profiler.Profilers;
/*      */ import net.minecraft.village.TradeOfferList;
/*      */ import net.minecraft.world.BlockView;
/*      */ import net.minecraft.world.CollisionView;
/*      */ import net.minecraft.world.Difficulty;
/*      */ import net.minecraft.world.GameMode;
/*      */ import net.minecraft.world.GameRules;
/*      */ import net.minecraft.world.TeleportTarget;
/*      */ import net.minecraft.world.World;
/*      */ import net.minecraft.world.WorldProperties;
/*      */ import net.minecraft.world.biome.source.BiomeAccess;
/*      */ import net.minecraft.world.event.GameEvent;
/*      */ import org.jetbrains.annotations.NotNull;
/*      */ import org.jetbrains.annotations.Nullable;
/*      */ import org.slf4j.Logger;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class ServerPlayerEntity
/*      */   extends PlayerEntity
/*      */ {
/*      */   private static final Logger LOGGER = LogUtils.getLogger();
/*      */   private static final int field_29769 = 32;
/*      */   private static final int field_29770 = 10;
/*      */   private static final int field_46928 = 25;
/*      */   public static final double field_54046 = 1.0D;
/*      */   public static final double field_54047 = 3.0D;
/*      */   public static final int field_54207 = 2;
/*      */   public static final String ENDER_PEARLS_KEY = "ender_pearls";
/*      */   public static final String ENDER_PEARLS_DIMENSION_KEY = "ender_pearl_dimension";
/*      */   public static final String DIMENSION_KEY = "Dimension";
/*      */   private static final EntityAttributeModifier CREATIVE_BLOCK_INTERACTION_RANGE_MODIFIER = new EntityAttributeModifier(Identifier.ofVanilla("creative_mode_block_range"), 0.5D, EntityAttributeModifier.Operation.ADD_VALUE);
/*      */   private static final EntityAttributeModifier CREATIVE_ENTITY_INTERACTION_RANGE_MODIFIER = new EntityAttributeModifier(Identifier.ofVanilla("creative_mode_entity_range"), 2.0D, EntityAttributeModifier.Operation.ADD_VALUE);
/*      */   private static final Text SET_SPAWN_TEXT = (Text)Text.translatable("block.minecraft.set_spawn");
/*      */   private static final EntityAttributeModifier WAYPOINT_TRANSMIT_RANGE_CROUCH_MODIFIER = new EntityAttributeModifier(Identifier.ofVanilla("waypoint_transmit_range_crouch"), -1.0D, EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
/*      */   private static final boolean DEFAULT_SEEN_CREDITS = false;
/*      */   private static final boolean DEFAULT_SPAWN_EXTRA_PARTICLES_ON_FALL = false;
/*      */   public ServerPlayNetworkHandler networkHandler;
/*      */   private final MinecraftServer server;
/*      */   public final ServerPlayerInteractionManager interactionManager;
/*      */   private final PlayerAdvancementTracker advancementTracker;
/*      */   private final ServerStatHandler statHandler;
/*      */   private float lastHealthScore;
/*      */   private int lastFoodScore;
/*      */   private int lastAirScore;
/*      */   private int lastArmorScore;
/*      */   private int lastLevelScore;
/*      */   private int lastExperienceScore;
/*      */   private float syncedHealth;
/*      */   private int syncedFoodLevel;
/*      */   private boolean syncedSaturationIsZero;
/*      */   private int syncedExperience;
/*      */   private ChatVisibility clientChatVisibility;
/*      */   private ParticlesMode particlesMode;
/*      */   private boolean clientChatColorsEnabled;
/*      */   private long lastActionTime;
/*      */   @Nullable
/*      */   private Entity cameraEntity;
/*      */   private boolean inTeleportationState;
/*      */   public boolean seenCredits;
/*      */   private final ServerRecipeBook recipeBook;
/*      */   @Nullable
/*      */   private Vec3d levitationStartPos;
/*      */   private int levitationStartTick;
/*      */   private boolean disconnected;
/*      */   private int viewDistance;
/*      */   private String language;
/*      */   @Nullable
/*      */   private Vec3d fallStartPos;
/*      */   @Nullable
/*      */   private Vec3d enteredNetherPos;
/*      */   @Nullable
/*      */   private Vec3d vehicleInLavaRidingPos;
/*      */   private ChunkSectionPos watchedSection;
/*      */   private ChunkFilter chunkFilter;
/*      */   @Nullable
/*      */   private Respawn respawn;
/*      */   private final TextStream textStream;
/*      */   private boolean filterText;
/*      */   private boolean allowServerListing;
/*      */   private boolean spawnExtraParticlesOnFall;
/*      */   private SculkShriekerWarningManager sculkShriekerWarningManager;
/*      */   @Nullable
/*      */   private BlockPos startRaidPos;
/*      */   private Vec3d movement;
/*      */   private PlayerInput playerInput;
/*      */   private final Set<EnderPearlEntity> enderPearls;
/*      */   private final ScreenHandlerSyncHandler screenHandlerSyncHandler;
/*      */   private final ScreenHandlerListener screenHandlerListener;
/*      */   @Nullable
/*      */   private PublicPlayerSession session;
/*      */   @Nullable
/*      */   public final Object field_49777;
/*      */   private final CommandOutput commandOutput;
/*      */   private int screenHandlerSyncId;
/*      */   public boolean notInAnyWorld;
/*      */   
/*      */   public ServerPlayerEntity(MinecraftServer server, ServerWorld world, GameProfile profile, SyncedClientOptions clientOptions) {
/*  367 */     super((World)world, profile); this.lastHealthScore = Float.MIN_VALUE; this.lastFoodScore = Integer.MIN_VALUE; this.lastAirScore = Integer.MIN_VALUE; this.lastArmorScore = Integer.MIN_VALUE; this.lastLevelScore = Integer.MIN_VALUE; this.lastExperienceScore = Integer.MIN_VALUE; this.syncedHealth = -1.0E8F; this.syncedFoodLevel = -99999999; this.syncedSaturationIsZero = true; this.syncedExperience = -99999999; this.clientChatVisibility = ChatVisibility.FULL; this.particlesMode = ParticlesMode.ALL; this.clientChatColorsEnabled = true; this.lastActionTime = Util.getMeasuringTimeMs(); this.seenCredits = false; this.viewDistance = 2; this.language = "en_us"; this.watchedSection = ChunkSectionPos.from(0, 0, 0); this.chunkFilter = ChunkFilter.IGNORE_ALL; this.spawnExtraParticlesOnFall = false; this.sculkShriekerWarningManager = new SculkShriekerWarningManager(); this.movement = Vec3d.ZERO; this.playerInput = PlayerInput.DEFAULT; this.enderPearls = new HashSet<>(); this.screenHandlerSyncHandler = new ScreenHandlerSyncHandler(this) { private final LoadingCache<Component<?>, Integer> componentHashCache = CacheBuilder.newBuilder().maximumSize(256L).build(new CacheLoader<Component<?>, Integer>(this) { private final DynamicOps<HashCode> hashOps = (DynamicOps<HashCode>)this.field_58077.field_58075.getRegistryManager().getOps((DynamicOps)HashCodeOps.INSTANCE); public Integer load(Component<?> component) { return Integer.valueOf(((HashCode)component.encode(this.hashOps).getOrThrow(error -> new IllegalArgumentException("Failed to hash " + String.valueOf(component) + ": " + error))).asInt()); } }); public void updateState(ScreenHandler handler, List<ItemStack> stacks, ItemStack cursorStack, int[] properties) { this.field_58075.networkHandler.sendPacket((Packet<?>)new InventoryS2CPacket(handler.syncId, handler.nextRevision(), stacks, cursorStack)); for (int i = 0; i < properties.length; i++) sendPropertyUpdate(handler, i, properties[i]);  } public void updateSlot(ScreenHandler handler, int slot, ItemStack stack) { this.field_58075.networkHandler.sendPacket((Packet<?>)new ScreenHandlerSlotUpdateS2CPacket(handler.syncId, handler.nextRevision(), slot, stack)); } public void updateCursorStack(ScreenHandler handler, ItemStack stack) { this.field_58075.networkHandler.sendPacket((Packet<?>)new SetCursorItemS2CPacket(stack)); } public void updateProperty(ScreenHandler handler, int property, int value) { sendPropertyUpdate(handler, property, value); } private void sendPropertyUpdate(ScreenHandler handler, int property, int value) { this.field_58075.networkHandler.sendPacket((Packet<?>)new ScreenHandlerPropertyUpdateS2CPacket(handler.syncId, property, value)); } public TrackedSlot createTrackedSlot() { Objects.requireNonNull(this.componentHashCache); return (TrackedSlot)new TrackedSlot.Impl(this.componentHashCache::getUnchecked); } }; this.screenHandlerListener = new ScreenHandlerListener(this) { public void onSlotUpdate(ScreenHandler handler, int slotId, ItemStack stack) { Slot slot = handler.getSlot(slotId); if (slot instanceof net.minecraft.screen.slot.CraftingResultSlot) return;  if (slot.inventory == this.field_29183.getInventory()) Criteria.INVENTORY_CHANGED.trigger(this.field_29183, this.field_29183.getInventory(), stack);  } public void onPropertyUpdate(ScreenHandler handler, int property, int value) {} }; this.commandOutput = new CommandOutput(this) { public boolean shouldReceiveFeedback() { return this.field_54403.getWorld().getGameRules().getBoolean(GameRules.SEND_COMMAND_FEEDBACK); } public boolean shouldTrackOutput() { return true; } public boolean shouldBroadcastConsoleToOps() { return true; } public void sendMessage(Text message) { this.field_54403.sendMessage(message); } }
/*  368 */       ; this.textStream = server.createFilterer(this);
/*  369 */     this.interactionManager = server.getPlayerInteractionManager(this);
/*  370 */     this.recipeBook = new ServerRecipeBook((key, adder) -> minecraftServer.getRecipeManager().forEachRecipeDisplay(key, adder));
/*  371 */     this.server = server;
/*  372 */     this.statHandler = server.getPlayerManager().createStatHandler(this);
/*  373 */     this.advancementTracker = server.getPlayerManager().getAdvancementTracker(this);
/*  374 */     setClientOptions(clientOptions);
/*  375 */     this.field_49777 = null;
/*      */   }
/*      */ 
/*      */   
/*      */   public BlockPos getWorldSpawnPos(ServerWorld world, BlockPos basePos) {
/*  380 */     Box box = getDimensions(EntityPose.STANDING).getBoxAt(Vec3d.ZERO);
/*  381 */     BlockPos blockPos = basePos;
/*  382 */     if (world.getDimension().hasSkyLight() && world.getServer().getSaveProperties().getGameMode() != GameMode.ADVENTURE) {
/*  383 */       int i = Math.max(0, this.server.getSpawnRadius(world));
/*  384 */       int j = MathHelper.floor(world.getWorldBorder().getDistanceInsideBorder(basePos.getX(), basePos.getZ()));
/*  385 */       if (j < i) {
/*  386 */         i = j;
/*      */       }
/*      */       
/*  389 */       if (j <= 1) {
/*  390 */         i = 1;
/*      */       }
/*      */       
/*  393 */       long l = (i * 2 + 1);
/*  394 */       long m = l * l;
/*  395 */       int k = (m > 2147483647L) ? Integer.MAX_VALUE : (int)m;
/*  396 */       int n = calculateSpawnOffsetMultiplier(k);
/*  397 */       int o = Random.create().nextInt(k);
/*      */       
/*  399 */       for (int p = 0; p < k; p++) {
/*  400 */         int q = (o + n * p) % k;
/*  401 */         int r = q % (i * 2 + 1);
/*  402 */         int s = q / (i * 2 + 1);
/*  403 */         int t = basePos.getX() + r - i;
/*  404 */         int u = basePos.getZ() + s - i;
/*      */         
/*      */         try {
/*  407 */           blockPos = SpawnLocating.findOverworldSpawn(world, t, u);
/*  408 */           if (blockPos != null && canSpawnIn(world, box.offset(blockPos.toBottomCenterPos()))) {
/*  409 */             return blockPos;
/*      */           }
/*  411 */         } catch (Exception exception) {
/*  412 */           int v = p;
/*  413 */           int w = i;
/*  414 */           CrashReport crashReport = CrashReport.create(exception, "Searching for spawn");
/*  415 */           CrashReportSection crashReportSection = crashReport.addElement("Spawn Lookup");
/*  416 */           Objects.requireNonNull(basePos); crashReportSection.add("Origin", basePos::toString);
/*  417 */           crashReportSection.add("Radius", () -> Integer.toString(i));
/*  418 */           crashReportSection.add("Candidate", () -> "[" + i + "," + j + "]");
/*  419 */           crashReportSection.add("Progress", () -> "" + i + " out of " + i);
/*  420 */           throw new CrashException(crashReport);
/*      */         } 
/*      */       } 
/*      */       
/*  424 */       blockPos = basePos;
/*      */     } 
/*      */     
/*  427 */     while (!canSpawnIn(world, box.offset(blockPos.toBottomCenterPos())) && blockPos.getY() < world.getTopYInclusive()) {
/*  428 */       blockPos = blockPos.up();
/*      */     }
/*      */     
/*  431 */     while (canSpawnIn(world, box.offset(blockPos.down().toBottomCenterPos())) && blockPos.getY() > world.getBottomY() + 1) {
/*  432 */       blockPos = blockPos.down();
/*      */     }
/*      */     
/*  435 */     return blockPos;
/*      */   }
/*      */   
/*      */   private boolean canSpawnIn(ServerWorld world, Box box) {
/*  439 */     return world.isSpaceEmpty((Entity)this, box, true);
/*      */   }
/*      */   
/*      */   private int calculateSpawnOffsetMultiplier(int horizontalSpawnArea) {
/*  443 */     return (horizontalSpawnArea <= 16) ? (horizontalSpawnArea - 1) : 17;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void readCustomData(ReadView view) {
/*  448 */     super.readCustomData(view);
/*  449 */     this.sculkShriekerWarningManager = view.read("warden_spawn_tracker", SculkShriekerWarningManager.CODEC).orElseGet(SculkShriekerWarningManager::new);
/*      */     
/*  451 */     this.enteredNetherPos = view.read("entered_nether_pos", Vec3d.CODEC).orElse(null);
/*  452 */     this.seenCredits = view.getBoolean("seenCredits", false);
/*  453 */     view.read("recipeBook", ServerRecipeBook.Packed.CODEC)
/*  454 */       .ifPresent(packed -> this.recipeBook.unpack(packed, ()));
/*  455 */     if (isSleeping()) {
/*  456 */       wakeUp();
/*      */     }
/*      */     
/*  459 */     this.respawn = view.read("respawn", Respawn.CODEC).orElse(null);
/*  460 */     this.spawnExtraParticlesOnFall = view.getBoolean("spawn_extra_particles_on_fall", false);
/*  461 */     this.startRaidPos = view.read("raid_omen_position", BlockPos.CODEC).orElse(null);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void writeCustomData(WriteView view) {
/*  466 */     super.writeCustomData(view);
/*  467 */     view.put("warden_spawn_tracker", SculkShriekerWarningManager.CODEC, this.sculkShriekerWarningManager);
/*  468 */     writeGameModeData(view);
/*  469 */     view.putBoolean("seenCredits", this.seenCredits);
/*  470 */     view.putNullable("entered_nether_pos", Vec3d.CODEC, this.enteredNetherPos);
/*  471 */     writeRootVehicle(view);
/*  472 */     view.put("recipeBook", ServerRecipeBook.Packed.CODEC, this.recipeBook.pack());
/*  473 */     view.putString("Dimension", getWorld().getRegistryKey().getValue().toString());
/*  474 */     view.putNullable("respawn", Respawn.CODEC, this.respawn);
/*  475 */     view.putBoolean("spawn_extra_particles_on_fall", this.spawnExtraParticlesOnFall);
/*  476 */     view.putNullable("raid_omen_position", BlockPos.CODEC, this.startRaidPos);
/*  477 */     writeEnderPearls(view);
/*      */   }
/*      */   
/*      */   private void writeRootVehicle(WriteView view) {
/*  481 */     Entity entity = getRootVehicle();
/*  482 */     Entity entity2 = getVehicle();
/*  483 */     if (entity2 != null && entity != this && entity.hasPlayerRider()) {
/*  484 */       WriteView writeView = view.get("RootVehicle");
/*  485 */       writeView.put("Attach", Uuids.INT_STREAM_CODEC, entity2.getUuid());
/*  486 */       entity.saveData(writeView.get("Entity"));
/*      */     } 
/*      */   }
/*      */   
/*      */   public void readRootVehicle(ReadView view) {
/*  491 */     Optional<ReadView> optional = view.getOptionalReadView("RootVehicle");
/*  492 */     if (optional.isEmpty())
/*  493 */       return;  ServerWorld serverWorld = getWorld();
/*      */     
/*  495 */     Entity entity = EntityType.loadEntityWithPassengers(((ReadView)optional.get()).getReadView("Entity"), (World)serverWorld, SpawnReason.LOAD, entity -> !serverWorld.tryLoadEntity(entity) ? null : entity);
/*      */     
/*  497 */     if (entity == null)
/*  498 */       return;  UUID uUID = ((ReadView)optional.get()).read("Attach", Uuids.INT_STREAM_CODEC).orElse(null);
/*  499 */     if (entity.getUuid().equals(uUID)) {
/*  500 */       startRiding(entity, true);
/*      */     } else {
/*  502 */       for (Entity entity2 : entity.getPassengersDeep()) {
/*  503 */         if (entity2.getUuid().equals(uUID)) {
/*  504 */           startRiding(entity2, true);
/*      */           
/*      */           break;
/*      */         } 
/*      */       } 
/*      */     } 
/*  510 */     if (!hasVehicle()) {
/*  511 */       LOGGER.warn("Couldn't reattach entity to player");
/*  512 */       entity.discard();
/*      */       
/*  514 */       for (Entity entity2 : entity.getPassengersDeep()) {
/*  515 */         entity2.discard();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void writeEnderPearls(WriteView view) {
/*  523 */     if (!this.enderPearls.isEmpty()) {
/*  524 */       WriteView.ListView listView = view.getList("ender_pearls");
/*      */       
/*  526 */       for (EnderPearlEntity enderPearlEntity : this.enderPearls) {
/*  527 */         if (enderPearlEntity.isRemoved()) {
/*  528 */           LOGGER.warn("Trying to save removed ender pearl, skipping"); continue;
/*      */         } 
/*  530 */         WriteView writeView = listView.add();
/*  531 */         enderPearlEntity.saveData(writeView);
/*  532 */         writeView.put("ender_pearl_dimension", World.CODEC, enderPearlEntity.getWorld().getRegistryKey());
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void readEnderPearls(ReadView view) {
/*  539 */     view.getListReadView("ender_pearls").forEach(this::readEnderPearl);
/*      */   }
/*      */   
/*      */   private void readEnderPearl(ReadView view) {
/*  543 */     Optional<RegistryKey<World>> optional = view.read("ender_pearl_dimension", World.CODEC);
/*  544 */     if (optional.isEmpty())
/*  545 */       return;  ServerWorld serverWorld = getWorld().getServer().getWorld(optional.get());
/*  546 */     if (serverWorld != null) {
/*      */       
/*  548 */       Entity entity = EntityType.loadEntityWithPassengers(view, (World)serverWorld, SpawnReason.LOAD, enderPearl -> !serverWorld.tryLoadEntity(enderPearl) ? null : enderPearl);
/*      */       
/*  550 */       if (entity != null) {
/*  551 */         addEnderPearlTicket(serverWorld, entity.getChunkPos());
/*      */       } else {
/*  553 */         LOGGER.warn("Failed to spawn player ender pearl in level ({}), skipping", optional.get());
/*      */       } 
/*      */     } else {
/*  556 */       LOGGER.warn("Trying to load ender pearl without level ({}) being loaded, skipping", optional.get());
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void setExperiencePoints(int points) {
/*  562 */     float f = getNextLevelExperience();
/*  563 */     float g = (f - 1.0F) / f;
/*  564 */     this.experienceProgress = MathHelper.clamp(points / f, 0.0F, g);
/*  565 */     this.syncedExperience = -1;
/*      */   }
/*      */   
/*      */   public void setExperienceLevel(int level) {
/*  569 */     this.experienceLevel = level;
/*  570 */     this.syncedExperience = -1;
/*      */   }
/*      */ 
/*      */   
/*      */   public void addExperienceLevels(int levels) {
/*  575 */     super.addExperienceLevels(levels);
/*  576 */     this.syncedExperience = -1;
/*      */   }
/*      */ 
/*      */   
/*      */   public void applyEnchantmentCosts(ItemStack enchantedItem, int experienceLevels) {
/*  581 */     super.applyEnchantmentCosts(enchantedItem, experienceLevels);
/*  582 */     this.syncedExperience = -1;
/*      */   }
/*      */   
/*      */   private void onScreenHandlerOpened(ScreenHandler screenHandler) {
/*  586 */     screenHandler.addListener(this.screenHandlerListener);
/*  587 */     screenHandler.updateSyncHandler(this.screenHandlerSyncHandler);
/*      */   }
/*      */   
/*      */   public void onSpawn() {
/*  591 */     onScreenHandlerOpened((ScreenHandler)this.playerScreenHandler);
/*      */   }
/*      */ 
/*      */   
/*      */   public void enterCombat() {
/*  596 */     super.enterCombat();
/*  597 */     this.networkHandler.sendPacket((Packet<?>)EnterCombatS2CPacket.INSTANCE);
/*      */   }
/*      */ 
/*      */   
/*      */   public void endCombat() {
/*  602 */     super.endCombat();
/*  603 */     this.networkHandler.sendPacket((Packet<?>)new EndCombatS2CPacket(getDamageTracker()));
/*      */   }
/*      */ 
/*      */   
/*      */   public void onBlockCollision(BlockState state) {
/*  608 */     Criteria.ENTER_BLOCK.trigger(this, state);
/*      */   }
/*      */ 
/*      */   
/*      */   protected ItemCooldownManager createCooldownManager() {
/*  613 */     return new ServerItemCooldownManager(this);
/*      */   }
/*      */ 
/*      */   
/*      */   public void tick() {
/*  618 */     tickLoaded();
/*  619 */     this.interactionManager.update();
/*  620 */     this.sculkShriekerWarningManager.tick();
/*  621 */     if (this.timeUntilRegen > 0) {
/*  622 */       this.timeUntilRegen--;
/*      */     }
/*      */     
/*  625 */     this.currentScreenHandler.sendContentUpdates();
/*  626 */     if (!this.currentScreenHandler.canUse(this)) {
/*  627 */       closeHandledScreen();
/*  628 */       this.currentScreenHandler = (ScreenHandler)this.playerScreenHandler;
/*      */     } 
/*      */     
/*  631 */     Entity entity = getCameraEntity();
/*  632 */     if (entity != this) {
/*  633 */       if (entity.isAlive()) {
/*  634 */         updatePositionAndAngles(entity.getX(), entity.getY(), entity.getZ(), entity.getYaw(), entity.getPitch());
/*  635 */         getWorld().getChunkManager().updatePosition(this);
/*  636 */         if (shouldDismount()) {
/*  637 */           setCameraEntity((Entity)this);
/*      */         }
/*      */       } else {
/*  640 */         setCameraEntity((Entity)this);
/*      */       } 
/*      */     }
/*      */     
/*  644 */     Criteria.TICK.trigger(this);
/*  645 */     if (this.levitationStartPos != null) {
/*  646 */       Criteria.LEVITATION.trigger(this, this.levitationStartPos, this.age - this.levitationStartTick);
/*      */     }
/*      */     
/*  649 */     tickFallStartPos();
/*  650 */     tickVehicleInLavaRiding();
/*  651 */     updateCreativeInteractionRangeModifiers();
/*  652 */     this.advancementTracker.sendUpdate(this, true);
/*      */   }
/*      */   
/*      */   private void updateCreativeInteractionRangeModifiers() {
/*  656 */     EntityAttributeInstance entityAttributeInstance = getAttributeInstance(EntityAttributes.BLOCK_INTERACTION_RANGE);
/*  657 */     if (entityAttributeInstance != null) {
/*  658 */       if (isCreative()) {
/*  659 */         entityAttributeInstance.updateModifier(CREATIVE_BLOCK_INTERACTION_RANGE_MODIFIER);
/*      */       } else {
/*  661 */         entityAttributeInstance.removeModifier(CREATIVE_BLOCK_INTERACTION_RANGE_MODIFIER);
/*      */       } 
/*      */     }
/*      */     
/*  665 */     EntityAttributeInstance entityAttributeInstance2 = getAttributeInstance(EntityAttributes.ENTITY_INTERACTION_RANGE);
/*  666 */     if (entityAttributeInstance2 != null) {
/*  667 */       if (isCreative()) {
/*  668 */         entityAttributeInstance2.updateModifier(CREATIVE_ENTITY_INTERACTION_RANGE_MODIFIER);
/*      */       } else {
/*  670 */         entityAttributeInstance2.removeModifier(CREATIVE_ENTITY_INTERACTION_RANGE_MODIFIER);
/*      */       } 
/*      */     }
/*      */     
/*  674 */     EntityAttributeInstance entityAttributeInstance3 = getAttributeInstance(EntityAttributes.WAYPOINT_TRANSMIT_RANGE);
/*  675 */     if (entityAttributeInstance3 != null) {
/*  676 */       if (isInSneakingPose()) {
/*  677 */         entityAttributeInstance3.updateModifier(WAYPOINT_TRANSMIT_RANGE_CROUCH_MODIFIER);
/*      */       } else {
/*  679 */         entityAttributeInstance3.removeModifier(WAYPOINT_TRANSMIT_RANGE_CROUCH_MODIFIER);
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   public void playerTick() {
/*      */     try {
/*  686 */       if (!isSpectator() || !isRegionUnloaded()) {
/*  687 */         super.tick();
/*      */       }
/*      */       
/*  690 */       for (int i = 0; i < getInventory().size(); i++) {
/*  691 */         ItemStack itemStack = getInventory().getStack(i);
/*  692 */         if (!itemStack.isEmpty()) {
/*  693 */           sendMapPacket(itemStack);
/*      */         }
/*      */       } 
/*      */       
/*  697 */       if (getHealth() != this.syncedHealth || this.syncedFoodLevel != this.hungerManager.getFoodLevel() || ((this.hungerManager.getSaturationLevel() == 0.0F)) != this.syncedSaturationIsZero) {
/*      */ 
/*      */         
/*  700 */         this.networkHandler.sendPacket((Packet<?>)new HealthUpdateS2CPacket(getHealth(), this.hungerManager.getFoodLevel(), this.hungerManager.getSaturationLevel()));
/*  701 */         this.syncedHealth = getHealth();
/*  702 */         this.syncedFoodLevel = this.hungerManager.getFoodLevel();
/*  703 */         this.syncedSaturationIsZero = (this.hungerManager.getSaturationLevel() == 0.0F);
/*      */       } 
/*      */       
/*  706 */       if (getHealth() + getAbsorptionAmount() != this.lastHealthScore) {
/*  707 */         this.lastHealthScore = getHealth() + getAbsorptionAmount();
/*  708 */         updateScores(ScoreboardCriterion.HEALTH, MathHelper.ceil(this.lastHealthScore));
/*      */       } 
/*      */       
/*  711 */       if (this.hungerManager.getFoodLevel() != this.lastFoodScore) {
/*  712 */         this.lastFoodScore = this.hungerManager.getFoodLevel();
/*  713 */         updateScores(ScoreboardCriterion.FOOD, MathHelper.ceil(this.lastFoodScore));
/*      */       } 
/*      */       
/*  716 */       if (getAir() != this.lastAirScore) {
/*  717 */         this.lastAirScore = getAir();
/*  718 */         updateScores(ScoreboardCriterion.AIR, MathHelper.ceil(this.lastAirScore));
/*      */       } 
/*      */       
/*  721 */       if (getArmor() != this.lastArmorScore) {
/*  722 */         this.lastArmorScore = getArmor();
/*  723 */         updateScores(ScoreboardCriterion.ARMOR, MathHelper.ceil(this.lastArmorScore));
/*      */       } 
/*      */       
/*  726 */       if (this.totalExperience != this.lastExperienceScore) {
/*  727 */         this.lastExperienceScore = this.totalExperience;
/*  728 */         updateScores(ScoreboardCriterion.XP, MathHelper.ceil(this.lastExperienceScore));
/*      */       } 
/*      */       
/*  731 */       if (this.experienceLevel != this.lastLevelScore) {
/*  732 */         this.lastLevelScore = this.experienceLevel;
/*  733 */         updateScores(ScoreboardCriterion.LEVEL, MathHelper.ceil(this.lastLevelScore));
/*      */       } 
/*      */       
/*  736 */       if (this.totalExperience != this.syncedExperience) {
/*  737 */         this.syncedExperience = this.totalExperience;
/*  738 */         this.networkHandler.sendPacket((Packet<?>)new ExperienceBarUpdateS2CPacket(this.experienceProgress, this.totalExperience, this.experienceLevel));
/*      */       } 
/*      */       
/*  741 */       if (this.age % 20 == 0) {
/*  742 */         Criteria.LOCATION.trigger(this);
/*      */       }
/*  744 */     } catch (Throwable throwable) {
/*  745 */       CrashReport crashReport = CrashReport.create(throwable, "Ticking player");
/*  746 */       CrashReportSection crashReportSection = crashReport.addElement("Player being ticked");
/*  747 */       populateCrashReport(crashReportSection);
/*  748 */       throw new CrashException(crashReport);
/*      */     } 
/*      */   }
/*      */   
/*      */   private void sendMapPacket(ItemStack stack) {
/*  753 */     MapIdComponent mapIdComponent = (MapIdComponent)stack.get(DataComponentTypes.MAP_ID);
/*  754 */     MapState mapState = FilledMapItem.getMapState(mapIdComponent, (World)getWorld());
/*  755 */     if (mapState != null) {
/*  756 */       Packet<?> packet = mapState.getPlayerMarkerPacket(mapIdComponent, this);
/*  757 */       if (packet != null) {
/*  758 */         this.networkHandler.sendPacket(packet);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   protected void tickHunger() {
/*  765 */     if (getWorld().getDifficulty() == Difficulty.PEACEFUL && getWorld().getGameRules().getBoolean(GameRules.NATURAL_REGENERATION)) {
/*  766 */       if (this.age % 20 == 0) {
/*  767 */         if (getHealth() < getMaxHealth()) {
/*  768 */           heal(1.0F);
/*      */         }
/*      */         
/*  771 */         float f = this.hungerManager.getSaturationLevel();
/*  772 */         if (f < 20.0F) {
/*  773 */           this.hungerManager.setSaturationLevel(f + 1.0F);
/*      */         }
/*      */       } 
/*      */       
/*  777 */       if (this.age % 10 == 0 && this.hungerManager.isNotFull()) {
/*  778 */         this.hungerManager.setFoodLevel(this.hungerManager.getFoodLevel() + 1);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void onLanding() {
/*  785 */     if (getHealth() > 0.0F && this.fallStartPos != null) {
/*  786 */       Criteria.FALL_FROM_HEIGHT.trigger(this, this.fallStartPos);
/*      */     }
/*      */     
/*  789 */     this.fallStartPos = null;
/*  790 */     super.onLanding();
/*      */   }
/*      */   
/*      */   public void tickFallStartPos() {
/*  794 */     if (this.fallDistance > 0.0D && this.fallStartPos == null) {
/*  795 */       this.fallStartPos = getPos();
/*  796 */       if (this.currentExplosionImpactPos != null && this.currentExplosionImpactPos.y <= this.fallStartPos.y) {
/*  797 */         Criteria.FALL_AFTER_EXPLOSION.trigger(this, this.currentExplosionImpactPos, this.explodedBy);
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public void tickVehicleInLavaRiding() {
/*  803 */     if (getVehicle() != null && getVehicle().isInLava()) {
/*  804 */       if (this.vehicleInLavaRidingPos == null) {
/*  805 */         this.vehicleInLavaRidingPos = getPos();
/*      */       } else {
/*  807 */         Criteria.RIDE_ENTITY_IN_LAVA.trigger(this, this.vehicleInLavaRidingPos);
/*      */       } 
/*      */     }
/*      */     
/*  811 */     if (this.vehicleInLavaRidingPos != null && (getVehicle() == null || !getVehicle().isInLava())) {
/*  812 */       this.vehicleInLavaRidingPos = null;
/*      */     }
/*      */   }
/*      */   
/*      */   private void updateScores(ScoreboardCriterion criterion, int score) {
/*  817 */     getScoreboard().forEachScore(criterion, (ScoreHolder)this, innerScore -> innerScore.setScore(i));
/*      */   }
/*      */ 
/*      */   
/*      */   public void onDeath(DamageSource damageSource) {
/*  822 */     emitGameEvent((RegistryEntry)GameEvent.ENTITY_DIE);
/*  823 */     boolean bl = getWorld().getGameRules().getBoolean(GameRules.SHOW_DEATH_MESSAGES);
/*  824 */     if (bl) {
/*  825 */       Text text = getDamageTracker().getDeathMessage();
/*  826 */       this.networkHandler.send((Packet<?>)new DeathMessageS2CPacket(getId(), text), PacketCallbacks.of(() -> {
/*      */               int i = 256;
/*      */               String string = text.asTruncatedString(256);
/*      */               MutableText mutableText1 = Text.translatable("death.attack.message_too_long", new Object[] { Text.literal(string).formatted(Formatting.YELLOW) });
/*      */               MutableText mutableText2 = Text.translatable("death.attack.even_more_magic", new Object[] { getDisplayName() }).styled(());
/*      */               return (Packet)new DeathMessageS2CPacket(getId(), (Text)mutableText2);
/*      */             }));
/*  833 */       Team team = getScoreboardTeam();
/*  834 */       if (team == null || team.getDeathMessageVisibilityRule() == AbstractTeam.VisibilityRule.ALWAYS) {
/*  835 */         this.server.getPlayerManager().broadcast(text, false);
/*  836 */       } else if (team.getDeathMessageVisibilityRule() == AbstractTeam.VisibilityRule.HIDE_FOR_OTHER_TEAMS) {
/*  837 */         this.server.getPlayerManager().sendToTeam(this, text);
/*  838 */       } else if (team.getDeathMessageVisibilityRule() == AbstractTeam.VisibilityRule.HIDE_FOR_OWN_TEAM) {
/*  839 */         this.server.getPlayerManager().sendToOtherTeams(this, text);
/*      */       } 
/*      */     } else {
/*  842 */       this.networkHandler.sendPacket((Packet<?>)new DeathMessageS2CPacket(getId(), ScreenTexts.EMPTY));
/*      */     } 
/*      */     
/*  845 */     dropShoulderEntities();
/*  846 */     if (getWorld().getGameRules().getBoolean(GameRules.FORGIVE_DEAD_PLAYERS)) {
/*  847 */       forgiveMobAnger();
/*      */     }
/*      */     
/*  850 */     if (!isSpectator()) {
/*  851 */       drop(getWorld(), damageSource);
/*      */     }
/*      */     
/*  854 */     getScoreboard().forEachScore(ScoreboardCriterion.DEATH_COUNT, (ScoreHolder)this, ScoreAccess::incrementScore);
/*  855 */     LivingEntity livingEntity = getPrimeAdversary();
/*  856 */     if (livingEntity != null) {
/*  857 */       incrementStat(Stats.KILLED_BY.getOrCreateStat(livingEntity.getType()));
/*  858 */       livingEntity.updateKilledAdvancementCriterion((Entity)this, damageSource);
/*  859 */       onKilledBy(livingEntity);
/*      */     } 
/*      */     
/*  862 */     getWorld().sendEntityStatus((Entity)this, (byte)3);
/*  863 */     incrementStat(Stats.DEATHS);
/*  864 */     resetStat(Stats.CUSTOM.getOrCreateStat(Stats.TIME_SINCE_DEATH));
/*  865 */     resetStat(Stats.CUSTOM.getOrCreateStat(Stats.TIME_SINCE_REST));
/*  866 */     extinguish();
/*  867 */     setFrozenTicks(0);
/*  868 */     setOnFire(false);
/*  869 */     getDamageTracker().update();
/*  870 */     setLastDeathPos(Optional.of(GlobalPos.create(getWorld().getRegistryKey(), getBlockPos())));
/*  871 */     setLoaded(false);
/*      */   }
/*      */   
/*      */   private void forgiveMobAnger() {
/*  875 */     Box box = (new Box(getBlockPos())).expand(32.0D, 10.0D, 32.0D);
/*  876 */     getWorld().getEntitiesByClass(MobEntity.class, box, EntityPredicates.EXCEPT_SPECTATOR).stream()
/*      */ 
/*      */       
/*  879 */       .filter(entity -> entity instanceof Angerable)
/*  880 */       .forEach(entity -> ((Angerable)entity).forgive(getWorld(), this));
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateKilledAdvancementCriterion(Entity entityKilled, DamageSource damageSource) {
/*  885 */     if (entityKilled == this)
/*  886 */       return;  super.updateKilledAdvancementCriterion(entityKilled, damageSource);
/*  887 */     getScoreboard().forEachScore(ScoreboardCriterion.TOTAL_KILL_COUNT, (ScoreHolder)this, ScoreAccess::incrementScore);
/*  888 */     if (entityKilled instanceof PlayerEntity) {
/*  889 */       incrementStat(Stats.PLAYER_KILLS);
/*  890 */       getScoreboard().forEachScore(ScoreboardCriterion.PLAYER_KILL_COUNT, (ScoreHolder)this, ScoreAccess::incrementScore);
/*      */     } else {
/*  892 */       incrementStat(Stats.MOB_KILLS);
/*      */     } 
/*      */     
/*  895 */     updateScoreboardScore((ScoreHolder)this, (ScoreHolder)entityKilled, ScoreboardCriterion.TEAM_KILLS);
/*  896 */     updateScoreboardScore((ScoreHolder)entityKilled, (ScoreHolder)this, ScoreboardCriterion.KILLED_BY_TEAMS);
/*  897 */     Criteria.PLAYER_KILLED_ENTITY.trigger(this, entityKilled, damageSource);
/*      */   }
/*      */ 
/*      */   
/*      */   private void updateScoreboardScore(ScoreHolder targetScoreHolder, ScoreHolder aboutScoreHolder, ScoreboardCriterion[] criterions) {
/*  902 */     Team team = getScoreboard().getScoreHolderTeam(aboutScoreHolder.getNameForScoreboard());
/*  903 */     if (team != null) {
/*  904 */       int i = team.getColor().getColorIndex();
/*  905 */       if (i >= 0 && i < criterions.length) {
/*  906 */         getScoreboard().forEachScore(criterions[i], targetScoreHolder, ScoreAccess::incrementScore);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/*  913 */     if (isInvulnerableTo(world, source)) {
/*  914 */       return false;
/*      */     }
/*  916 */     Entity entity = source.getAttacker();
/*  917 */     if (entity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)entity; if (!shouldDamagePlayer(playerEntity))
/*  918 */         return false;  }
/*      */     
/*  920 */     if (entity instanceof PersistentProjectileEntity) { PersistentProjectileEntity persistentProjectileEntity = (PersistentProjectileEntity)entity;
/*  921 */       Entity entity2 = persistentProjectileEntity.getOwner(); if (entity2 instanceof PlayerEntity) { PlayerEntity playerEntity2 = (PlayerEntity)entity2; if (!shouldDamagePlayer(playerEntity2))
/*      */         {
/*  923 */           return false; }  }  }
/*  924 */      return super.damage(world, source, amount);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean shouldDamagePlayer(PlayerEntity player) {
/*  931 */     return !isPvpEnabled() ? false : super.shouldDamagePlayer(player);
/*      */   }
/*      */   
/*      */   private boolean isPvpEnabled() {
/*  935 */     return this.server.isPvpEnabled();
/*      */   }
/*      */   
/*      */   public TeleportTarget getRespawnTarget(boolean alive, TeleportTarget.PostDimensionTransition postDimensionTransition) {
/*  939 */     Respawn respawn = getRespawn();
/*  940 */     ServerWorld serverWorld = this.server.getWorld(Respawn.getDimension(respawn));
/*  941 */     if (serverWorld != null && respawn != null) {
/*  942 */       Optional<RespawnPos> optional = findRespawnPosition(serverWorld, respawn, alive);
/*  943 */       if (optional.isPresent()) {
/*  944 */         RespawnPos respawnPos = optional.get();
/*  945 */         return new TeleportTarget(serverWorld, respawnPos.pos(), Vec3d.ZERO, respawnPos.yaw(), 0.0F, postDimensionTransition);
/*      */       } 
/*  947 */       return TeleportTarget.missingSpawnBlock(this.server.getOverworld(), (Entity)this, postDimensionTransition);
/*      */     } 
/*      */     
/*  950 */     return new TeleportTarget(this.server.getOverworld(), (Entity)this, postDimensionTransition);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean canReceiveWaypoints() {
/*  955 */     return (getAttributeValue(EntityAttributes.WAYPOINT_RECEIVE_RANGE) > 0.0D);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void updateAttribute(RegistryEntry<EntityAttribute> attribute) {
/*  960 */     if (attribute.matches(EntityAttributes.WAYPOINT_RECEIVE_RANGE)) {
/*  961 */       ServerWaypointHandler serverWaypointHandler = getWorld().getWaypointHandler();
/*  962 */       if (getAttributes().getValue(attribute) > 0.0D) {
/*  963 */         serverWaypointHandler.addPlayer(this);
/*      */       } else {
/*  965 */         serverWaypointHandler.removePlayer(this);
/*      */       } 
/*      */     } 
/*      */     
/*  969 */     super.updateAttribute(attribute);
/*      */   }
/*      */   
/*      */   private static Optional<RespawnPos> findRespawnPosition(ServerWorld world, Respawn respawn, boolean bl) {
/*  973 */     BlockPos blockPos = respawn.pos;
/*  974 */     float f = respawn.angle;
/*  975 */     boolean bl2 = respawn.forced;
/*  976 */     BlockState blockState = world.getBlockState(blockPos);
/*  977 */     Block block = blockState.getBlock();
/*  978 */     if (block instanceof RespawnAnchorBlock && (bl2 || ((Integer)blockState.get((Property)RespawnAnchorBlock.CHARGES)).intValue() > 0) && RespawnAnchorBlock.isNether((World)world)) {
/*  979 */       Optional<Vec3d> optional = RespawnAnchorBlock.findRespawnPosition(EntityType.PLAYER, (CollisionView)world, blockPos);
/*  980 */       if (!bl2 && bl && optional.isPresent()) {
/*  981 */         world.setBlockState(blockPos, (BlockState)blockState.with((Property)RespawnAnchorBlock.CHARGES, Integer.valueOf(((Integer)blockState.get((Property)RespawnAnchorBlock.CHARGES)).intValue() - 1)), 3);
/*      */       }
/*      */       
/*  984 */       return optional.map(respawnPos -> RespawnPos.fromCurrentPos(respawnPos, blockPos));
/*  985 */     }  if (block instanceof BedBlock && BedBlock.isBedWorking((World)world))
/*  986 */       return BedBlock.findWakeUpPosition(EntityType.PLAYER, (CollisionView)world, blockPos, (Direction)blockState.get((Property)BedBlock.FACING), f)
/*  987 */         .map(respawnPos -> RespawnPos.fromCurrentPos(respawnPos, blockPos)); 
/*  988 */     if (!bl2) {
/*  989 */       return Optional.empty();
/*      */     }
/*  991 */     boolean bl3 = block.canMobSpawnInside(blockState);
/*  992 */     BlockState blockState2 = world.getBlockState(blockPos.up());
/*  993 */     boolean bl4 = blockState2.getBlock().canMobSpawnInside(blockState2);
/*  994 */     if (bl3 && bl4)
/*  995 */       return Optional.of(new RespawnPos(new Vec3d(blockPos.getX() + 0.5D, blockPos.getY() + 0.1D, blockPos.getZ() + 0.5D), f)); 
/*  996 */     return Optional.empty();
/*      */   }
/*      */ 
/*      */   
/*      */   public void detachForDimensionChange() {
/* 1001 */     detach();
/* 1002 */     getWorld().removePlayer(this, Entity.RemovalReason.CHANGED_DIMENSION);
/* 1003 */     if (!this.notInAnyWorld) {
/* 1004 */       this.notInAnyWorld = true;
/* 1005 */       this.networkHandler.sendPacket((Packet<?>)new GameStateChangeS2CPacket(GameStateChangeS2CPacket.GAME_WON, 0.0F));
/* 1006 */       this.seenCredits = true;
/*      */     } 
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public ServerPlayerEntity teleportTo(TeleportTarget teleportTarget) {
/* 1012 */     if (isRemoved()) {
/* 1013 */       return null;
/*      */     }
/* 1015 */     if (teleportTarget.missingRespawnBlock()) {
/* 1016 */       this.networkHandler.sendPacket((Packet<?>)new GameStateChangeS2CPacket(GameStateChangeS2CPacket.NO_RESPAWN_BLOCK, 0.0F));
/*      */     }
/*      */     
/* 1019 */     ServerWorld serverWorld = teleportTarget.world();
/* 1020 */     ServerWorld serverWorld2 = getWorld();
/* 1021 */     RegistryKey<World> registryKey = serverWorld2.getRegistryKey();
/* 1022 */     if (!teleportTarget.asPassenger()) {
/* 1023 */       dismountVehicle();
/*      */     }
/*      */     
/* 1026 */     if (serverWorld.getRegistryKey() == registryKey) {
/* 1027 */       this.networkHandler.requestTeleport(PlayerPosition.fromTeleportTarget(teleportTarget), teleportTarget.relatives());
/* 1028 */       this.networkHandler.syncWithPlayerPosition();
/* 1029 */       teleportTarget.postTeleportTransition().onTransition((Entity)this);
/* 1030 */       return this;
/*      */     } 
/* 1032 */     this.inTeleportationState = true;
/* 1033 */     WorldProperties worldProperties = serverWorld.getLevelProperties();
/* 1034 */     this.networkHandler.sendPacket((Packet<?>)new PlayerRespawnS2CPacket(createCommonPlayerSpawnInfo(serverWorld), (byte)3));
/* 1035 */     this.networkHandler.sendPacket((Packet<?>)new DifficultyS2CPacket(worldProperties.getDifficulty(), worldProperties.isDifficultyLocked()));
/* 1036 */     PlayerManager playerManager = this.server.getPlayerManager();
/* 1037 */     playerManager.sendCommandTree(this);
/* 1038 */     serverWorld2.removePlayer(this, Entity.RemovalReason.CHANGED_DIMENSION);
/* 1039 */     unsetRemoved();
/* 1040 */     Profiler profiler = Profilers.get();
/* 1041 */     profiler.push("moving");
/* 1042 */     if (registryKey == World.OVERWORLD && serverWorld.getRegistryKey() == World.NETHER) {
/* 1043 */       this.enteredNetherPos = getPos();
/*      */     }
/*      */     
/* 1046 */     profiler.pop();
/* 1047 */     profiler.push("placing");
/* 1048 */     setServerWorld(serverWorld);
/* 1049 */     this.networkHandler.requestTeleport(PlayerPosition.fromTeleportTarget(teleportTarget), teleportTarget.relatives());
/* 1050 */     this.networkHandler.syncWithPlayerPosition();
/* 1051 */     serverWorld.onDimensionChanged((Entity)this);
/* 1052 */     profiler.pop();
/* 1053 */     worldChanged(serverWorld2);
/* 1054 */     clearActiveItem();
/* 1055 */     this.networkHandler.sendPacket((Packet<?>)new PlayerAbilitiesS2CPacket(getAbilities()));
/* 1056 */     playerManager.sendWorldInfo(this, serverWorld);
/* 1057 */     playerManager.sendPlayerStatus(this);
/* 1058 */     playerManager.sendStatusEffects(this);
/* 1059 */     teleportTarget.postTeleportTransition().onTransition((Entity)this);
/* 1060 */     this.syncedExperience = -1;
/* 1061 */     this.syncedHealth = -1.0F;
/* 1062 */     this.syncedFoodLevel = -1;
/* 1063 */     teleportSpectatingPlayers(teleportTarget, serverWorld2);
/* 1064 */     return this;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void rotate(float yaw, float pitch) {
/* 1071 */     this.networkHandler.sendPacket((Packet<?>)new PlayerRotationS2CPacket(yaw, pitch));
/*      */   }
/*      */   
/*      */   private void worldChanged(ServerWorld origin) {
/* 1075 */     RegistryKey<World> registryKey = origin.getRegistryKey();
/* 1076 */     RegistryKey<World> registryKey2 = getWorld().getRegistryKey();
/* 1077 */     Criteria.CHANGED_DIMENSION.trigger(this, registryKey, registryKey2);
/* 1078 */     if (registryKey == World.NETHER && registryKey2 == World.OVERWORLD && this.enteredNetherPos != null) {
/* 1079 */       Criteria.NETHER_TRAVEL.trigger(this, this.enteredNetherPos);
/*      */     }
/*      */     
/* 1082 */     if (registryKey2 != World.NETHER) {
/* 1083 */       this.enteredNetherPos = null;
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean canBeSpectated(ServerPlayerEntity spectator) {
/* 1089 */     if (spectator.isSpectator()) {
/* 1090 */       return (getCameraEntity() == this);
/*      */     }
/* 1092 */     return isSpectator() ? false : super.canBeSpectated(spectator);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void sendPickup(Entity item, int count) {
/* 1098 */     super.sendPickup(item, count);
/* 1099 */     this.currentScreenHandler.sendContentUpdates();
/*      */   }
/*      */ 
/*      */   
/*      */   public Either<PlayerEntity.SleepFailureReason, Unit> trySleep(BlockPos pos) {
/* 1104 */     Direction direction = (Direction)getWorld().getBlockState(pos).get((Property)HorizontalFacingBlock.FACING);
/* 1105 */     if (isSleeping() || !isAlive())
/* 1106 */       return Either.left(PlayerEntity.SleepFailureReason.OTHER_PROBLEM); 
/* 1107 */     if (!getWorld().getDimension().natural())
/* 1108 */       return Either.left(PlayerEntity.SleepFailureReason.NOT_POSSIBLE_HERE); 
/* 1109 */     if (!isBedWithinRange(pos, direction))
/* 1110 */       return Either.left(PlayerEntity.SleepFailureReason.TOO_FAR_AWAY); 
/* 1111 */     if (isBedObstructed(pos, direction)) {
/* 1112 */       return Either.left(PlayerEntity.SleepFailureReason.OBSTRUCTED);
/*      */     }
/* 1114 */     setSpawnPoint(new Respawn(getWorld().getRegistryKey(), pos, getYaw(), false), true);
/* 1115 */     if (getWorld().isDay()) {
/* 1116 */       return Either.left(PlayerEntity.SleepFailureReason.NOT_POSSIBLE_NOW);
/*      */     }
/* 1118 */     if (!isCreative()) {
/* 1119 */       double d = 8.0D;
/* 1120 */       double e = 5.0D;
/* 1121 */       Vec3d vec3d = Vec3d.ofBottomCenter((Vec3i)pos);
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1126 */       List<HostileEntity> list = getWorld().getEntitiesByClass(HostileEntity.class, new Box(vec3d.getX() - 8.0D, vec3d.getY() - 5.0D, vec3d.getZ() - 8.0D, vec3d.getX() + 8.0D, vec3d.getY() + 5.0D, vec3d.getZ() + 8.0D), entity -> entity.isAngryAt(getWorld(), this));
/*      */       
/* 1128 */       if (!list.isEmpty()) {
/* 1129 */         return Either.left(PlayerEntity.SleepFailureReason.NOT_SAFE);
/*      */       }
/*      */     } 
/*      */     
/* 1133 */     Either<PlayerEntity.SleepFailureReason, Unit> either = super.trySleep(pos).ifRight(unit -> {
/*      */           incrementStat(Stats.SLEEP_IN_BED);
/*      */           Criteria.SLEPT_IN_BED.trigger(this);
/*      */         });
/* 1137 */     if (!getWorld().isSleepingEnabled()) {
/* 1138 */       sendMessage((Text)Text.translatable("sleep.not_possible"), true);
/*      */     }
/*      */     
/* 1141 */     getWorld().updateSleepingPlayers();
/* 1142 */     return either;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void sleep(BlockPos pos) {
/* 1149 */     resetStat(Stats.CUSTOM.getOrCreateStat(Stats.TIME_SINCE_REST));
/* 1150 */     super.sleep(pos);
/*      */   }
/*      */   
/*      */   private boolean isBedWithinRange(BlockPos pos, Direction direction) {
/* 1154 */     return (isBedWithinRange(pos) || isBedWithinRange(pos.offset(direction.getOpposite())));
/*      */   }
/*      */   
/*      */   private boolean isBedWithinRange(BlockPos pos) {
/* 1158 */     Vec3d vec3d = Vec3d.ofBottomCenter((Vec3i)pos);
/* 1159 */     return (Math.abs(getX() - vec3d.getX()) <= 3.0D && Math.abs(getY() - vec3d.getY()) <= 2.0D && Math.abs(getZ() - vec3d.getZ()) <= 3.0D);
/*      */   }
/*      */   
/*      */   private boolean isBedObstructed(BlockPos pos, Direction direction) {
/* 1163 */     BlockPos blockPos = pos.up();
/* 1164 */     return (!doesNotSuffocate(blockPos) || !doesNotSuffocate(blockPos.offset(direction.getOpposite())));
/*      */   }
/*      */ 
/*      */   
/*      */   public void wakeUp(boolean skipSleepTimer, boolean updateSleepingPlayers) {
/* 1169 */     if (isSleeping()) {
/* 1170 */       getWorld().getChunkManager().sendToNearbyPlayers((Entity)this, (Packet)new EntityAnimationS2CPacket((Entity)this, 2));
/*      */     }
/*      */     
/* 1173 */     super.wakeUp(skipSleepTimer, updateSleepingPlayers);
/* 1174 */     if (this.networkHandler != null) {
/* 1175 */       this.networkHandler.requestTeleport(getX(), getY(), getZ(), getYaw(), getPitch());
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isInvulnerableTo(ServerWorld world, DamageSource source) {
/* 1181 */     return (super.isInvulnerableTo(world, source) || (isInTeleportationState() && !source.isOf(DamageTypes.ENDER_PEARL)) || !isLoaded());
/*      */   }
/*      */ 
/*      */   
/*      */   protected void applyMovementEffects(ServerWorld world, BlockPos pos) {
/* 1186 */     if (!isSpectator()) {
/* 1187 */       super.applyMovementEffects(world, pos);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   protected void fall(double heightDifference, boolean onGround, BlockState state, BlockPos landedPosition) {
/* 1193 */     if (this.spawnExtraParticlesOnFall && onGround && this.fallDistance > 0.0D) {
/* 1194 */       Vec3d vec3d = landedPosition.toCenterPos().add(0.0D, 0.5D, 0.0D);
/* 1195 */       int i = (int)MathHelper.clamp(50.0D * this.fallDistance, 0.0D, 200.0D);
/* 1196 */       getWorld().spawnParticles((ParticleEffect)new BlockStateParticleEffect(ParticleTypes.BLOCK, state), vec3d.x, vec3d.y, vec3d.z, i, 0.30000001192092896D, 0.30000001192092896D, 0.30000001192092896D, 0.15000000596046448D);
/* 1197 */       this.spawnExtraParticlesOnFall = false;
/*      */     } 
/*      */     
/* 1200 */     super.fall(heightDifference, onGround, state, landedPosition);
/*      */   }
/*      */ 
/*      */   
/*      */   public void onExplodedBy(@Nullable Entity entity) {
/* 1205 */     super.onExplodedBy(entity);
/* 1206 */     this.currentExplosionImpactPos = getPos();
/* 1207 */     this.explodedBy = entity;
/* 1208 */     setIgnoreFallDamageFromCurrentExplosion((entity != null && entity.getType() == EntityType.WIND_CHARGE));
/*      */   }
/*      */ 
/*      */   
/*      */   protected void tickCramming() {
/* 1213 */     if (getWorld().getTickManager().shouldTick()) {
/* 1214 */       super.tickCramming();
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void openEditSignScreen(SignBlockEntity sign, boolean front) {
/* 1220 */     this.networkHandler.sendPacket((Packet<?>)new BlockUpdateS2CPacket((BlockView)getWorld(), sign.getPos()));
/* 1221 */     this.networkHandler.sendPacket((Packet<?>)new SignEditorOpenS2CPacket(sign.getPos(), front));
/*      */   }
/*      */ 
/*      */   
/*      */   public void openDialog(RegistryEntry<Dialog> dialog) {
/* 1226 */     this.networkHandler.sendPacket((Packet<?>)new ShowDialogS2CPacket(dialog));
/*      */   }
/*      */   
/*      */   private void incrementScreenHandlerSyncId() {
/* 1230 */     this.screenHandlerSyncId = this.screenHandlerSyncId % 100 + 1;
/*      */   }
/*      */ 
/*      */   
/*      */   public OptionalInt openHandledScreen(@Nullable NamedScreenHandlerFactory factory) {
/* 1235 */     if (factory == null) {
/* 1236 */       return OptionalInt.empty();
/*      */     }
/* 1238 */     if (this.currentScreenHandler != this.playerScreenHandler) {
/* 1239 */       closeHandledScreen();
/*      */     }
/*      */     
/* 1242 */     incrementScreenHandlerSyncId();
/* 1243 */     ScreenHandler screenHandler = factory.createMenu(this.screenHandlerSyncId, getInventory(), this);
/* 1244 */     if (screenHandler == null) {
/* 1245 */       if (isSpectator()) {
/* 1246 */         sendMessage((Text)Text.translatable("container.spectatorCantOpen").formatted(Formatting.RED), true);
/*      */       }
/*      */       
/* 1249 */       return OptionalInt.empty();
/*      */     } 
/* 1251 */     this.networkHandler.sendPacket((Packet<?>)new OpenScreenS2CPacket(screenHandler.syncId, screenHandler.getType(), factory.getDisplayName()));
/* 1252 */     onScreenHandlerOpened(screenHandler);
/* 1253 */     this.currentScreenHandler = screenHandler;
/* 1254 */     return OptionalInt.of(this.screenHandlerSyncId);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void sendTradeOffers(int syncId, TradeOfferList offers, int levelProgress, int experience, boolean leveled, boolean refreshable) {
/* 1261 */     this.networkHandler.sendPacket((Packet<?>)new SetTradeOffersS2CPacket(syncId, offers, levelProgress, experience, leveled, refreshable));
/*      */   }
/*      */ 
/*      */   
/*      */   public void openHorseInventory(AbstractHorseEntity horse, Inventory inventory) {
/* 1266 */     if (this.currentScreenHandler != this.playerScreenHandler) {
/* 1267 */       closeHandledScreen();
/*      */     }
/*      */     
/* 1270 */     incrementScreenHandlerSyncId();
/* 1271 */     int i = horse.getInventoryColumns();
/* 1272 */     this.networkHandler.sendPacket((Packet<?>)new OpenHorseScreenS2CPacket(this.screenHandlerSyncId, i, horse.getId()));
/* 1273 */     this.currentScreenHandler = (ScreenHandler)new HorseScreenHandler(this.screenHandlerSyncId, getInventory(), inventory, horse, i);
/* 1274 */     onScreenHandlerOpened(this.currentScreenHandler);
/*      */   }
/*      */ 
/*      */   
/*      */   public void useBook(ItemStack book, Hand hand) {
/* 1279 */     if (book.contains(DataComponentTypes.WRITTEN_BOOK_CONTENT)) {
/* 1280 */       if (WrittenBookContentComponent.resolveInStack(book, getCommandSource(), this)) {
/* 1281 */         this.currentScreenHandler.sendContentUpdates();
/*      */       }
/*      */       
/* 1284 */       this.networkHandler.sendPacket((Packet<?>)new OpenWrittenBookS2CPacket(hand));
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void openCommandBlockScreen(CommandBlockBlockEntity commandBlock) {
/* 1290 */     this.networkHandler.sendPacket((Packet<?>)BlockEntityUpdateS2CPacket.create((BlockEntity)commandBlock, BlockEntity::createComponentlessNbt));
/*      */   }
/*      */ 
/*      */   
/*      */   public void closeHandledScreen() {
/* 1295 */     this.networkHandler.sendPacket((Packet<?>)new CloseScreenS2CPacket(this.currentScreenHandler.syncId));
/* 1296 */     onHandledScreenClosed();
/*      */   }
/*      */ 
/*      */   
/*      */   public void onHandledScreenClosed() {
/* 1301 */     this.currentScreenHandler.onClosed(this);
/* 1302 */     this.playerScreenHandler.copySharedSlots(this.currentScreenHandler);
/* 1303 */     this.currentScreenHandler = (ScreenHandler)this.playerScreenHandler;
/*      */   }
/*      */ 
/*      */   
/*      */   public void tickRiding() {
/* 1308 */     double d = getX();
/* 1309 */     double e = getY();
/* 1310 */     double f = getZ();
/* 1311 */     super.tickRiding();
/* 1312 */     increaseRidingMotionStats(getX() - d, getY() - e, getZ() - f);
/*      */   }
/*      */   
/*      */   public void increaseTravelMotionStats(double deltaX, double deltaY, double deltaZ) {
/* 1316 */     if (hasVehicle() || isZero(deltaX, deltaY, deltaZ))
/* 1317 */       return;  if (isSwimming()) {
/* 1318 */       int i = Math.round((float)Math.sqrt(deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ) * 100.0F);
/* 1319 */       if (i > 0) {
/* 1320 */         increaseStat(Stats.SWIM_ONE_CM, i);
/* 1321 */         addExhaustion(0.01F * i * 0.01F);
/*      */       } 
/* 1323 */     } else if (isSubmergedIn(FluidTags.WATER)) {
/* 1324 */       int i = Math.round((float)Math.sqrt(deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ) * 100.0F);
/* 1325 */       if (i > 0) {
/* 1326 */         increaseStat(Stats.WALK_UNDER_WATER_ONE_CM, i);
/* 1327 */         addExhaustion(0.01F * i * 0.01F);
/*      */       } 
/* 1329 */     } else if (isTouchingWater()) {
/* 1330 */       int i = Math.round((float)Math.sqrt(deltaX * deltaX + deltaZ * deltaZ) * 100.0F);
/* 1331 */       if (i > 0) {
/* 1332 */         increaseStat(Stats.WALK_ON_WATER_ONE_CM, i);
/* 1333 */         addExhaustion(0.01F * i * 0.01F);
/*      */       } 
/* 1335 */     } else if (isClimbing()) {
/* 1336 */       if (deltaY > 0.0D) {
/* 1337 */         increaseStat(Stats.CLIMB_ONE_CM, (int)Math.round(deltaY * 100.0D));
/*      */       }
/* 1339 */     } else if (isOnGround()) {
/* 1340 */       int i = Math.round((float)Math.sqrt(deltaX * deltaX + deltaZ * deltaZ) * 100.0F);
/* 1341 */       if (i > 0) {
/* 1342 */         if (isSprinting()) {
/* 1343 */           increaseStat(Stats.SPRINT_ONE_CM, i);
/* 1344 */           addExhaustion(0.1F * i * 0.01F);
/* 1345 */         } else if (isInSneakingPose()) {
/* 1346 */           increaseStat(Stats.CROUCH_ONE_CM, i);
/* 1347 */           addExhaustion(0.0F * i * 0.01F);
/*      */         } else {
/* 1349 */           increaseStat(Stats.WALK_ONE_CM, i);
/* 1350 */           addExhaustion(0.0F * i * 0.01F);
/*      */         } 
/*      */       }
/* 1353 */     } else if (isGliding()) {
/* 1354 */       int i = Math.round((float)Math.sqrt(deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ) * 100.0F);
/* 1355 */       increaseStat(Stats.AVIATE_ONE_CM, i);
/*      */     } else {
/* 1357 */       int i = Math.round((float)Math.sqrt(deltaX * deltaX + deltaZ * deltaZ) * 100.0F);
/* 1358 */       if (i > 25) {
/* 1359 */         increaseStat(Stats.FLY_ONE_CM, i);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void increaseRidingMotionStats(double deltaX, double deltaY, double deltaZ) {
/* 1366 */     if (!hasVehicle() || isZero(deltaX, deltaY, deltaZ))
/* 1367 */       return;  int i = Math.round((float)Math.sqrt(deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ) * 100.0F);
/* 1368 */     Entity entity = getVehicle();
/* 1369 */     if (entity instanceof net.minecraft.entity.vehicle.AbstractMinecartEntity) {
/* 1370 */       increaseStat(Stats.MINECART_ONE_CM, i);
/* 1371 */     } else if (entity instanceof net.minecraft.entity.vehicle.AbstractBoatEntity) {
/* 1372 */       increaseStat(Stats.BOAT_ONE_CM, i);
/* 1373 */     } else if (entity instanceof net.minecraft.entity.passive.PigEntity) {
/* 1374 */       increaseStat(Stats.PIG_ONE_CM, i);
/* 1375 */     } else if (entity instanceof AbstractHorseEntity) {
/* 1376 */       increaseStat(Stats.HORSE_ONE_CM, i);
/* 1377 */     } else if (entity instanceof net.minecraft.entity.passive.StriderEntity) {
/* 1378 */       increaseStat(Stats.STRIDER_ONE_CM, i);
/* 1379 */     } else if (entity instanceof net.minecraft.entity.passive.HappyGhastEntity) {
/* 1380 */       increaseStat(Stats.HAPPY_GHAST_ONE_CM, i);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private static boolean isZero(double deltaX, double deltaY, double deltaZ) {
/* 1386 */     return (deltaX == 0.0D && deltaY == 0.0D && deltaZ == 0.0D);
/*      */   }
/*      */ 
/*      */   
/*      */   public void increaseStat(Stat<?> stat, int amount) {
/* 1391 */     this.statHandler.increaseStat(this, stat, amount);
/* 1392 */     getScoreboard().forEachScore((ScoreboardCriterion)stat, (ScoreHolder)this, score -> score.incrementScore(i));
/*      */   }
/*      */ 
/*      */   
/*      */   public void resetStat(Stat<?> stat) {
/* 1397 */     this.statHandler.setStat(this, stat, 0);
/* 1398 */     getScoreboard().forEachScore((ScoreboardCriterion)stat, (ScoreHolder)this, ScoreAccess::resetScore);
/*      */   }
/*      */ 
/*      */   
/*      */   public int unlockRecipes(Collection<RecipeEntry<?>> recipes) {
/* 1403 */     return this.recipeBook.unlockRecipes(recipes, this);
/*      */   }
/*      */ 
/*      */   
/*      */   public void onRecipeCrafted(RecipeEntry<?> recipe, List<ItemStack> ingredients) {
/* 1408 */     Criteria.RECIPE_CRAFTED.trigger(this, recipe.id(), ingredients);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void unlockRecipes(List<RegistryKey<Recipe<?>>> recipes) {
/* 1415 */     List<RecipeEntry<?>> list = (List<RecipeEntry<?>>)recipes.stream().flatMap(recipeKey -> this.server.getRecipeManager().get(recipeKey).stream()).collect(Collectors.toList());
/* 1416 */     unlockRecipes(list);
/*      */   }
/*      */ 
/*      */   
/*      */   public int lockRecipes(Collection<RecipeEntry<?>> recipes) {
/* 1421 */     return this.recipeBook.lockRecipes(recipes, this);
/*      */   }
/*      */ 
/*      */   
/*      */   public void jump() {
/* 1426 */     super.jump();
/* 1427 */     incrementStat(Stats.JUMP);
/* 1428 */     if (isSprinting()) {
/* 1429 */       addExhaustion(0.2F);
/*      */     } else {
/* 1431 */       addExhaustion(0.05F);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void addExperience(int experience) {
/* 1437 */     super.addExperience(experience);
/* 1438 */     this.syncedExperience = -1;
/*      */   }
/*      */   
/*      */   public void onDisconnect() {
/* 1442 */     this.disconnected = true;
/* 1443 */     removeAllPassengers();
/* 1444 */     if (isSleeping()) {
/* 1445 */       wakeUp(true, false);
/*      */     }
/*      */   }
/*      */   
/*      */   public boolean isDisconnected() {
/* 1450 */     return this.disconnected;
/*      */   }
/*      */   
/*      */   public void markHealthDirty() {
/* 1454 */     this.syncedHealth = -1.0E8F;
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendMessage(Text message, boolean overlay) {
/* 1459 */     sendMessageToClient(message, overlay);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void consumeItem() {
/* 1464 */     if (!this.activeItemStack.isEmpty() && isUsingItem()) {
/* 1465 */       this.networkHandler.sendPacket((Packet<?>)new EntityStatusS2CPacket((Entity)this, (byte)9));
/* 1466 */       super.consumeItem();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void lookAt(EntityAnchorArgumentType.EntityAnchor anchorPoint, Vec3d target) {
/* 1472 */     super.lookAt(anchorPoint, target);
/* 1473 */     this.networkHandler.sendPacket((Packet<?>)new LookAtS2CPacket(anchorPoint, target.x, target.y, target.z));
/*      */   }
/*      */   
/*      */   public void lookAtEntity(EntityAnchorArgumentType.EntityAnchor anchorPoint, Entity targetEntity, EntityAnchorArgumentType.EntityAnchor targetAnchor) {
/* 1477 */     Vec3d vec3d = targetAnchor.positionAt(targetEntity);
/* 1478 */     super.lookAt(anchorPoint, vec3d);
/* 1479 */     this.networkHandler.sendPacket((Packet<?>)new LookAtS2CPacket(anchorPoint, targetEntity, targetAnchor));
/*      */   }
/*      */   
/*      */   public void copyFrom(ServerPlayerEntity oldPlayer, boolean alive) {
/* 1483 */     this.sculkShriekerWarningManager = oldPlayer.sculkShriekerWarningManager;
/* 1484 */     this.session = oldPlayer.session;
/* 1485 */     this.interactionManager.setGameMode(oldPlayer.interactionManager.getGameMode(), oldPlayer.interactionManager.getPreviousGameMode());
/* 1486 */     sendAbilitiesUpdate();
/* 1487 */     if (alive) {
/* 1488 */       getAttributes().setBaseFrom(oldPlayer.getAttributes());
/* 1489 */       getAttributes().addPersistentModifiersFrom(oldPlayer.getAttributes());
/* 1490 */       setHealth(oldPlayer.getHealth());
/* 1491 */       this.hungerManager = oldPlayer.hungerManager;
/*      */       
/* 1493 */       for (StatusEffectInstance statusEffectInstance : oldPlayer.getStatusEffects()) {
/* 1494 */         addStatusEffect(new StatusEffectInstance(statusEffectInstance));
/*      */       }
/*      */       
/* 1497 */       getInventory().clone(oldPlayer.getInventory());
/* 1498 */       this.experienceLevel = oldPlayer.experienceLevel;
/* 1499 */       this.totalExperience = oldPlayer.totalExperience;
/* 1500 */       this.experienceProgress = oldPlayer.experienceProgress;
/* 1501 */       setScore(oldPlayer.getScore());
/* 1502 */       this.portalManager = oldPlayer.portalManager;
/*      */     } else {
/* 1504 */       getAttributes().setBaseFrom(oldPlayer.getAttributes());
/* 1505 */       setHealth(getMaxHealth());
/* 1506 */       if (getWorld().getGameRules().getBoolean(GameRules.KEEP_INVENTORY) || oldPlayer.isSpectator()) {
/* 1507 */         getInventory().clone(oldPlayer.getInventory());
/* 1508 */         this.experienceLevel = oldPlayer.experienceLevel;
/* 1509 */         this.totalExperience = oldPlayer.totalExperience;
/* 1510 */         this.experienceProgress = oldPlayer.experienceProgress;
/* 1511 */         setScore(oldPlayer.getScore());
/*      */       } 
/*      */     } 
/*      */     
/* 1515 */     this.enchantingTableSeed = oldPlayer.enchantingTableSeed;
/* 1516 */     this.enderChestInventory = oldPlayer.enderChestInventory;
/* 1517 */     getDataTracker().set(PLAYER_MODEL_PARTS, oldPlayer.getDataTracker().get(PLAYER_MODEL_PARTS));
/* 1518 */     this.syncedExperience = -1;
/* 1519 */     this.syncedHealth = -1.0F;
/* 1520 */     this.syncedFoodLevel = -1;
/* 1521 */     this.recipeBook.copyFrom(oldPlayer.recipeBook);
/* 1522 */     this.seenCredits = oldPlayer.seenCredits;
/* 1523 */     this.enteredNetherPos = oldPlayer.enteredNetherPos;
/* 1524 */     this.chunkFilter = oldPlayer.chunkFilter;
/* 1525 */     setShoulderEntityLeft(oldPlayer.getShoulderEntityLeft());
/* 1526 */     setShoulderEntityRight(oldPlayer.getShoulderEntityRight());
/* 1527 */     setLastDeathPos(oldPlayer.getLastDeathPos());
/*      */   }
/*      */ 
/*      */   
/*      */   protected void onStatusEffectApplied(StatusEffectInstance effect, @Nullable Entity source) {
/* 1532 */     super.onStatusEffectApplied(effect, source);
/* 1533 */     this.networkHandler.sendPacket((Packet<?>)new EntityStatusEffectS2CPacket(getId(), effect, true));
/* 1534 */     if (effect.equals(StatusEffects.LEVITATION)) {
/* 1535 */       this.levitationStartTick = this.age;
/* 1536 */       this.levitationStartPos = getPos();
/*      */     } 
/*      */     
/* 1539 */     Criteria.EFFECTS_CHANGED.trigger(this, source);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void onStatusEffectUpgraded(StatusEffectInstance effect, boolean reapplyEffect, @Nullable Entity source) {
/* 1544 */     super.onStatusEffectUpgraded(effect, reapplyEffect, source);
/* 1545 */     this.networkHandler.sendPacket((Packet<?>)new EntityStatusEffectS2CPacket(getId(), effect, false));
/* 1546 */     Criteria.EFFECTS_CHANGED.trigger(this, source);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void onStatusEffectsRemoved(Collection<StatusEffectInstance> effects) {
/* 1551 */     super.onStatusEffectsRemoved(effects);
/*      */     
/* 1553 */     for (StatusEffectInstance statusEffectInstance : effects) {
/* 1554 */       this.networkHandler.sendPacket((Packet<?>)new RemoveEntityStatusEffectS2CPacket(getId(), statusEffectInstance.getEffectType()));
/* 1555 */       if (statusEffectInstance.equals(StatusEffects.LEVITATION)) {
/* 1556 */         this.levitationStartPos = null;
/*      */       }
/*      */     } 
/*      */     
/* 1560 */     Criteria.EFFECTS_CHANGED.trigger(this, null);
/*      */   }
/*      */ 
/*      */   
/*      */   public void requestTeleport(double destX, double destY, double destZ) {
/* 1565 */     this.networkHandler.requestTeleport(new PlayerPosition(new Vec3d(destX, destY, destZ), Vec3d.ZERO, 0.0F, 0.0F), PositionFlag.combine(new Set[] { PositionFlag.DELTA, PositionFlag.ROT }));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void requestTeleportOffset(double offsetX, double offsetY, double offsetZ) {
/* 1571 */     this.networkHandler.requestTeleport(new PlayerPosition(new Vec3d(offsetX, offsetY, offsetZ), Vec3d.ZERO, 0.0F, 0.0F), PositionFlag.VALUES);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean teleport(ServerWorld world, double destX, double destY, double destZ, Set<PositionFlag> flags, float yaw, float pitch, boolean resetCamera) {
/* 1576 */     if (isSleeping()) {
/* 1577 */       wakeUp(true, true);
/*      */     }
/*      */     
/* 1580 */     if (resetCamera) {
/* 1581 */       setCameraEntity((Entity)this);
/*      */     }
/*      */     
/* 1584 */     boolean bl = super.teleport(world, destX, destY, destZ, flags, yaw, pitch, resetCamera);
/* 1585 */     if (bl) {
/* 1586 */       setHeadYaw(flags.contains(PositionFlag.Y_ROT) ? (getHeadYaw() + yaw) : yaw);
/*      */     }
/*      */     
/* 1589 */     return bl;
/*      */   }
/*      */ 
/*      */   
/*      */   public void refreshPositionAfterTeleport(double x, double y, double z) {
/* 1594 */     super.refreshPositionAfterTeleport(x, y, z);
/* 1595 */     this.networkHandler.syncWithPlayerPosition();
/*      */   }
/*      */ 
/*      */   
/*      */   public void addCritParticles(Entity target) {
/* 1600 */     getWorld().getChunkManager().sendToNearbyPlayers((Entity)this, (Packet)new EntityAnimationS2CPacket(target, 4));
/*      */   }
/*      */ 
/*      */   
/*      */   public void addEnchantedHitParticles(Entity target) {
/* 1605 */     getWorld().getChunkManager().sendToNearbyPlayers((Entity)this, (Packet)new EntityAnimationS2CPacket(target, 5));
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendAbilitiesUpdate() {
/* 1610 */     if (this.networkHandler == null)
/* 1611 */       return;  this.networkHandler.sendPacket((Packet<?>)new PlayerAbilitiesS2CPacket(getAbilities()));
/* 1612 */     updatePotionVisibility();
/*      */   }
/*      */ 
/*      */   
/*      */   public ServerWorld getWorld() {
/* 1617 */     return (ServerWorld)super.getWorld();
/*      */   }
/*      */   
/*      */   public boolean changeGameMode(GameMode gameMode) {
/* 1621 */     boolean bl = isSpectator();
/* 1622 */     if (!this.interactionManager.changeGameMode(gameMode)) {
/* 1623 */       return false;
/*      */     }
/* 1625 */     this.networkHandler.sendPacket((Packet<?>)new GameStateChangeS2CPacket(GameStateChangeS2CPacket.GAME_MODE_CHANGED, gameMode.getIndex()));
/* 1626 */     if (gameMode == GameMode.SPECTATOR) {
/* 1627 */       dropShoulderEntities();
/* 1628 */       stopRiding();
/* 1629 */       EnchantmentHelper.removeLocationBasedEffects((LivingEntity)this);
/*      */     } else {
/* 1631 */       setCameraEntity((Entity)this);
/* 1632 */       if (bl) {
/* 1633 */         EnchantmentHelper.applyLocationBasedEffects(getWorld(), (LivingEntity)this);
/*      */       }
/*      */     } 
/*      */     
/* 1637 */     sendAbilitiesUpdate();
/* 1638 */     markEffectsDirty();
/* 1639 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @NotNull
/*      */   public GameMode getGameMode() {
/* 1646 */     return this.interactionManager.getGameMode();
/*      */   }
/*      */   
/*      */   public CommandOutput getCommandOutput() {
/* 1650 */     return this.commandOutput;
/*      */   }
/*      */ 
/*      */   
/*      */   public ServerCommandSource getCommandSource() {
/* 1655 */     return new ServerCommandSource(getCommandOutput(), getPos(), getRotationClient(), getWorld(), getPermissionLevel(), getName().getString(), getDisplayName(), this.server, (Entity)this);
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
/*      */   public void sendMessage(Text message) {
/* 1668 */     sendMessageToClient(message, false);
/*      */   }
/*      */   
/*      */   public void sendMessageToClient(Text message, boolean overlay) {
/* 1672 */     if (!acceptsMessage(overlay))
/* 1673 */       return;  this.networkHandler.send((Packet<?>)new GameMessageS2CPacket(message, overlay), PacketCallbacks.of(() -> {
/*      */             if (acceptsMessage(false)) {
/*      */               int i = 256;
/*      */               String string = text.asTruncatedString(256);
/*      */               MutableText mutableText = Text.literal(string).formatted(Formatting.YELLOW);
/*      */               return (Packet)new GameMessageS2CPacket((Text)Text.translatable("multiplayer.message_not_delivered", new Object[] { mutableText }).formatted(Formatting.RED), false);
/*      */             } 
/*      */             return null;
/*      */           }));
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
/*      */   public void sendChatMessage(SentMessage message, boolean filterMaskEnabled, MessageType.Parameters params) {
/* 1699 */     if (acceptsChatMessage()) {
/* 1700 */       message.send(this, filterMaskEnabled, params);
/*      */     }
/*      */   }
/*      */   
/*      */   public String getIp() {
/* 1705 */     SocketAddress socketAddress = this.networkHandler.getConnectionAddress(); if (socketAddress instanceof InetSocketAddress) { InetSocketAddress inetSocketAddress = (InetSocketAddress)socketAddress;
/* 1706 */       return InetAddresses.toAddrString(inetSocketAddress.getAddress()); }
/* 1707 */      return "<unknown>";
/*      */   }
/*      */   
/*      */   public void setClientOptions(SyncedClientOptions clientOptions) {
/* 1711 */     this.language = clientOptions.language();
/* 1712 */     this.viewDistance = clientOptions.viewDistance();
/* 1713 */     this.clientChatVisibility = clientOptions.chatVisibility();
/* 1714 */     this.clientChatColorsEnabled = clientOptions.chatColorsEnabled();
/* 1715 */     this.filterText = clientOptions.filtersText();
/* 1716 */     this.allowServerListing = clientOptions.allowsServerListing();
/* 1717 */     this.particlesMode = clientOptions.particleStatus();
/* 1718 */     getDataTracker().set(PLAYER_MODEL_PARTS, Byte.valueOf((byte)clientOptions.playerModelParts()));
/* 1719 */     getDataTracker().set(MAIN_ARM, Byte.valueOf((byte)clientOptions.mainArm().getId()));
/*      */   }
/*      */   
/*      */   public SyncedClientOptions getClientOptions() {
/* 1723 */     int i = ((Byte)getDataTracker().get(PLAYER_MODEL_PARTS)).byteValue();
/* 1724 */     Arm arm = Arm.BY_ID.apply(((Byte)getDataTracker().get(MAIN_ARM)).byteValue());
/*      */     
/* 1726 */     return new SyncedClientOptions(this.language, this.viewDistance, this.clientChatVisibility, this.clientChatColorsEnabled, i, arm, this.filterText, this.allowServerListing, this.particlesMode);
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
/*      */   public boolean areClientChatColorsEnabled() {
/* 1739 */     return this.clientChatColorsEnabled;
/*      */   }
/*      */   
/*      */   public ChatVisibility getClientChatVisibility() {
/* 1743 */     return this.clientChatVisibility;
/*      */   }
/*      */   
/*      */   private boolean acceptsMessage(boolean overlay) {
/* 1747 */     return (this.clientChatVisibility == ChatVisibility.HIDDEN) ? overlay : true;
/*      */   }
/*      */   
/*      */   private boolean acceptsChatMessage() {
/* 1751 */     return (this.clientChatVisibility == ChatVisibility.FULL);
/*      */   }
/*      */   
/*      */   public int getViewDistance() {
/* 1755 */     return this.viewDistance;
/*      */   }
/*      */   
/*      */   public void sendServerMetadata(ServerMetadata metadata) {
/* 1759 */     this.networkHandler.sendPacket((Packet<?>)new ServerMetadataS2CPacket(metadata.description(), metadata.favicon().map(ServerMetadata.Favicon::iconBytes)));
/*      */   }
/*      */ 
/*      */   
/*      */   public int getPermissionLevel() {
/* 1764 */     return this.server.getPermissionLevel(getGameProfile());
/*      */   }
/*      */   
/*      */   public void updateLastActionTime() {
/* 1768 */     this.lastActionTime = Util.getMeasuringTimeMs();
/*      */   }
/*      */   
/*      */   public ServerStatHandler getStatHandler() {
/* 1772 */     return this.statHandler;
/*      */   }
/*      */   
/*      */   public ServerRecipeBook getRecipeBook() {
/* 1776 */     return this.recipeBook;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void updatePotionVisibility() {
/* 1781 */     if (isSpectator()) {
/* 1782 */       clearPotionSwirls();
/* 1783 */       setInvisible(true);
/*      */     } else {
/* 1785 */       super.updatePotionVisibility();
/*      */     } 
/*      */   }
/*      */   
/*      */   public Entity getCameraEntity() {
/* 1790 */     return (this.cameraEntity == null) ? (Entity)this : this.cameraEntity;
/*      */   }
/*      */   
/*      */   public void setCameraEntity(@Nullable Entity entity) {
/* 1794 */     Entity entity2 = getCameraEntity();
/* 1795 */     this.cameraEntity = (entity == null) ? (Entity)this : entity;
/* 1796 */     if (entity2 != this.cameraEntity) {
/* 1797 */       World world = this.cameraEntity.getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 1798 */         teleport(serverWorld, this.cameraEntity.getX(), this.cameraEntity.getY(), this.cameraEntity.getZ(), Set.of(), getYaw(), getPitch(), false); }
/*      */ 
/*      */       
/* 1801 */       if (entity != null) {
/* 1802 */         getWorld().getChunkManager().updatePosition(this);
/*      */       }
/*      */       
/* 1805 */       this.networkHandler.sendPacket((Packet<?>)new SetCameraEntityS2CPacket(this.cameraEntity));
/* 1806 */       this.networkHandler.syncWithPlayerPosition();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   protected void tickPortalCooldown() {
/* 1812 */     if (!this.inTeleportationState) {
/* 1813 */       super.tickPortalCooldown();
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void attack(Entity target) {
/* 1819 */     if (isSpectator()) {
/* 1820 */       setCameraEntity(target);
/*      */     } else {
/* 1822 */       super.attack(target);
/*      */     } 
/*      */   }
/*      */   
/*      */   public long getLastActionTime() {
/* 1827 */     return this.lastActionTime;
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public Text getPlayerListName() {
/* 1832 */     return null;
/*      */   }
/*      */   
/*      */   public int getPlayerListOrder() {
/* 1836 */     return 0;
/*      */   }
/*      */ 
/*      */   
/*      */   public void swingHand(Hand hand) {
/* 1841 */     super.swingHand(hand);
/* 1842 */     resetLastAttackedTicks();
/*      */   }
/*      */   
/*      */   public boolean isInTeleportationState() {
/* 1846 */     return this.inTeleportationState;
/*      */   }
/*      */   
/*      */   public void onTeleportationDone() {
/* 1850 */     this.inTeleportationState = false;
/*      */   }
/*      */   
/*      */   public PlayerAdvancementTracker getAdvancementTracker() {
/* 1854 */     return this.advancementTracker;
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public Respawn getRespawn() {
/* 1859 */     return this.respawn;
/*      */   }
/*      */   
/*      */   public void setSpawnPointFrom(ServerPlayerEntity player) {
/* 1863 */     setSpawnPoint(player.respawn, false);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setSpawnPoint(@Nullable Respawn respawn, boolean sendMessage) {
/* 1870 */     if (sendMessage && respawn != null && !respawn.posEquals(this.respawn)) {
/* 1871 */       sendMessage(SET_SPAWN_TEXT);
/*      */     }
/*      */     
/* 1874 */     this.respawn = respawn;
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
/*      */   public ChunkSectionPos getWatchedSection() {
/* 1888 */     return this.watchedSection;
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
/*      */   public void setWatchedSection(ChunkSectionPos section) {
/* 1901 */     this.watchedSection = section;
/*      */   }
/*      */   
/*      */   public ChunkFilter getChunkFilter() {
/* 1905 */     return this.chunkFilter;
/*      */   }
/*      */   
/*      */   public void setChunkFilter(ChunkFilter chunkFilter) {
/* 1909 */     this.chunkFilter = chunkFilter;
/*      */   }
/*      */ 
/*      */   
/*      */   public void playSoundToPlayer(SoundEvent sound, SoundCategory category, float volume, float pitch) {
/* 1914 */     this.networkHandler.sendPacket((Packet<?>)new PlaySoundS2CPacket(Registries.SOUND_EVENT.getEntry(sound), category, getX(), getY(), getZ(), volume, pitch, this.random.nextLong()));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ItemEntity dropItem(ItemStack stack, boolean dropAtSelf, boolean retainOwnership) {
/* 1922 */     ItemEntity itemEntity = super.dropItem(stack, dropAtSelf, retainOwnership);
/* 1923 */     if (retainOwnership) {
/* 1924 */       ItemStack itemStack = (itemEntity != null) ? itemEntity.getStack() : ItemStack.EMPTY;
/* 1925 */       if (!itemStack.isEmpty()) {
/* 1926 */         increaseStat(Stats.DROPPED.getOrCreateStat(itemStack.getItem()), stack.getCount());
/* 1927 */         incrementStat(Stats.DROP);
/*      */       } 
/*      */     } 
/*      */     
/* 1931 */     return itemEntity;
/*      */   }
/*      */   
/*      */   public TextStream getTextStream() {
/* 1935 */     return this.textStream;
/*      */   }
/*      */   
/*      */   public void setServerWorld(ServerWorld world) {
/* 1939 */     setWorld((World)world);
/* 1940 */     this.interactionManager.setWorld(world);
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   private static GameMode gameModeFromData(@Nullable ReadView view, String key) {
/* 1945 */     return (view != null) ? view.read(key, GameMode.INDEX_CODEC).orElse(null) : null;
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
/*      */   private GameMode getServerGameMode(@Nullable GameMode backupGameMode) {
/* 1957 */     GameMode gameMode = this.server.getForcedGameMode();
/* 1958 */     if (gameMode != null) {
/* 1959 */       return gameMode;
/*      */     }
/* 1961 */     return (backupGameMode != null) ? backupGameMode : this.server.getDefaultGameMode();
/*      */   }
/*      */ 
/*      */   
/*      */   public void readGameModeData(@Nullable ReadView view) {
/* 1966 */     this.interactionManager.setGameMode(getServerGameMode(gameModeFromData(view, "playerGameType")), gameModeFromData(view, "previousPlayerGameType"));
/*      */   }
/*      */   
/*      */   private void writeGameModeData(WriteView view) {
/* 1970 */     view.put("playerGameType", GameMode.INDEX_CODEC, this.interactionManager.getGameMode());
/* 1971 */     GameMode gameMode = this.interactionManager.getPreviousGameMode();
/* 1972 */     view.putNullable("previousPlayerGameType", GameMode.INDEX_CODEC, gameMode);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean shouldFilterText() {
/* 1977 */     return this.filterText;
/*      */   }
/*      */   
/*      */   public boolean shouldFilterMessagesSentTo(ServerPlayerEntity player) {
/* 1981 */     return (player == this) ? false : ((this.filterText || player.filterText));
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean canModifyAt(ServerWorld world, BlockPos pos) {
/* 1986 */     return (super.canModifyAt(world, pos) && world.canEntityModifyAt((Entity)this, pos));
/*      */   }
/*      */ 
/*      */   
/*      */   protected void tickItemStackUsage(ItemStack stack) {
/* 1991 */     Criteria.USING_ITEM.trigger(this, stack);
/* 1992 */     super.tickItemStackUsage(stack);
/*      */   }
/*      */   
/*      */   public boolean dropSelectedItem(boolean entireStack) {
/* 1996 */     PlayerInventory playerInventory = getInventory();
/* 1997 */     ItemStack itemStack = playerInventory.dropSelectedItem(entireStack);
/* 1998 */     this.currentScreenHandler.getSlotIndex((Inventory)playerInventory, playerInventory.getSelectedSlot()).ifPresent(index -> this.currentScreenHandler.setReceivedStack(index, playerInventory.getSelectedStack()));
/*      */ 
/*      */     
/* 2001 */     return (dropItem(itemStack, false, true) != null);
/*      */   }
/*      */ 
/*      */   
/*      */   public void giveOrDropStack(ItemStack stack) {
/* 2006 */     if (!getInventory().insertStack(stack)) {
/* 2007 */       dropItem(stack, false);
/*      */     }
/*      */   }
/*      */   
/*      */   public boolean allowsServerListing() {
/* 2012 */     return this.allowServerListing;
/*      */   }
/*      */ 
/*      */   
/*      */   public Optional<SculkShriekerWarningManager> getSculkShriekerWarningManager() {
/* 2017 */     return Optional.of(this.sculkShriekerWarningManager);
/*      */   }
/*      */   
/*      */   public void setSpawnExtraParticlesOnFall(boolean spawnExtraParticlesOnFall) {
/* 2021 */     this.spawnExtraParticlesOnFall = spawnExtraParticlesOnFall;
/*      */   }
/*      */ 
/*      */   
/*      */   public void triggerItemPickedUpByEntityCriteria(ItemEntity item) {
/* 2026 */     super.triggerItemPickedUpByEntityCriteria(item);
/* 2027 */     Entity entity = item.getOwner();
/* 2028 */     if (entity != null) {
/* 2029 */       Criteria.THROWN_ITEM_PICKED_UP_BY_PLAYER.trigger(this, item.getStack(), entity);
/*      */     }
/*      */   }
/*      */   
/*      */   public void setSession(PublicPlayerSession session) {
/* 2034 */     this.session = session;
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public PublicPlayerSession getSession() {
/* 2039 */     return (this.session != null && this.session.isKeyExpired()) ? null : this.session;
/*      */   }
/*      */ 
/*      */   
/*      */   public void tiltScreen(double deltaX, double deltaZ) {
/* 2044 */     this.damageTiltYaw = (float)(MathHelper.atan2(deltaZ, deltaX) * 57.2957763671875D - getYaw());
/* 2045 */     this.networkHandler.sendPacket((Packet<?>)new DamageTiltS2CPacket((LivingEntity)this));
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean startRiding(Entity entity, boolean force) {
/* 2050 */     if (super.startRiding(entity, force)) {
/* 2051 */       entity.updatePassengerPosition((Entity)this);
/* 2052 */       this.networkHandler.requestTeleport(new PlayerPosition(getPos(), Vec3d.ZERO, 0.0F, 0.0F), PositionFlag.ROT);
/* 2053 */       if (entity instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entity;
/* 2054 */         this.server.getPlayerManager().sendStatusEffects(livingEntity, this.networkHandler); }
/*      */ 
/*      */       
/* 2057 */       this.networkHandler.sendPacket((Packet<?>)new EntityPassengersSetS2CPacket(entity));
/* 2058 */       return true;
/*      */     } 
/* 2060 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void dismountVehicle() {
/* 2066 */     Entity entity = getVehicle();
/* 2067 */     super.dismountVehicle();
/* 2068 */     if (entity instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entity;
/* 2069 */       for (StatusEffectInstance statusEffectInstance : livingEntity.getStatusEffects()) {
/* 2070 */         this.networkHandler.sendPacket((Packet<?>)new RemoveEntityStatusEffectS2CPacket(entity.getId(), statusEffectInstance.getEffectType()));
/*      */       } }
/*      */ 
/*      */     
/* 2074 */     if (entity != null) {
/* 2075 */       this.networkHandler.sendPacket((Packet<?>)new EntityPassengersSetS2CPacket(entity));
/*      */     }
/*      */   }
/*      */   
/*      */   public CommonPlayerSpawnInfo createCommonPlayerSpawnInfo(ServerWorld world) {
/* 2080 */     return new CommonPlayerSpawnInfo(world
/* 2081 */         .getDimensionEntry(), world
/* 2082 */         .getRegistryKey(), 
/* 2083 */         BiomeAccess.hashSeed(world.getSeed()), this.interactionManager
/* 2084 */         .getGameMode(), this.interactionManager
/* 2085 */         .getPreviousGameMode(), world
/* 2086 */         .isDebugWorld(), world
/* 2087 */         .isFlat(), 
/* 2088 */         getLastDeathPos(), 
/* 2089 */         getPortalCooldown(), world
/* 2090 */         .getSeaLevel());
/*      */   }
/*      */ 
/*      */   
/*      */   public void setStartRaidPos(BlockPos startRaidPos) {
/* 2095 */     this.startRaidPos = startRaidPos;
/*      */   }
/*      */   
/*      */   public void clearStartRaidPos() {
/* 2099 */     this.startRaidPos = null;
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public BlockPos getStartRaidPos() {
/* 2104 */     return this.startRaidPos;
/*      */   }
/*      */ 
/*      */   
/*      */   public Vec3d getMovement() {
/* 2109 */     Entity entity = getVehicle();
/* 2110 */     return (entity != null && entity.getControllingPassenger() != this) ? entity.getMovement() : this.movement;
/*      */   }
/*      */   
/*      */   public void setMovement(Vec3d movement) {
/* 2114 */     this.movement = movement;
/*      */   }
/*      */ 
/*      */   
/*      */   protected float getDamageAgainst(Entity target, float baseDamage, DamageSource damageSource) {
/* 2119 */     return EnchantmentHelper.getDamage(getWorld(), getWeaponStack(), target, damageSource, baseDamage);
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendEquipmentBreakStatus(Item item, EquipmentSlot slot) {
/* 2124 */     super.sendEquipmentBreakStatus(item, slot);
/* 2125 */     incrementStat(Stats.BROKEN.getOrCreateStat(item));
/*      */   }
/*      */   
/*      */   public PlayerInput getPlayerInput() {
/* 2129 */     return this.playerInput;
/*      */   }
/*      */   
/*      */   public void setPlayerInput(PlayerInput playerInput) {
/* 2133 */     this.playerInput = playerInput;
/*      */   }
/*      */   
/*      */   public Vec3d getInputVelocityForMinecart() {
/* 2137 */     float f = (this.playerInput.left() == this.playerInput.right()) ? 0.0F : (this.playerInput.left() ? 1.0F : -1.0F);
/* 2138 */     float g = (this.playerInput.forward() == this.playerInput.backward()) ? 0.0F : (this.playerInput.forward() ? 1.0F : -1.0F);
/* 2139 */     return movementInputToVelocity(new Vec3d(f, 0.0D, g), 1.0F, getYaw());
/*      */   }
/*      */   
/*      */   public void addEnderPearl(EnderPearlEntity enderPearl) {
/* 2143 */     this.enderPearls.add(enderPearl);
/*      */   }
/*      */   
/*      */   public void removeEnderPearl(EnderPearlEntity enderPearl) {
/* 2147 */     this.enderPearls.remove(enderPearl);
/*      */   }
/*      */   
/*      */   public Set<EnderPearlEntity> getEnderPearls() {
/* 2151 */     return this.enderPearls;
/*      */   }
/*      */   
/*      */   public long handleThrownEnderPearl(EnderPearlEntity enderPearl) {
/* 2155 */     World world = enderPearl.getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 2156 */       ChunkPos chunkPos = enderPearl.getChunkPos();
/* 2157 */       addEnderPearl(enderPearl);
/* 2158 */       serverWorld.resetIdleTimeout();
/* 2159 */       return addEnderPearlTicket(serverWorld, chunkPos) - 1L; }
/*      */     
/* 2161 */     return 0L;
/*      */   }
/*      */ 
/*      */   
/*      */   public static long addEnderPearlTicket(ServerWorld world, ChunkPos chunkPos) {
/* 2166 */     world.getChunkManager().addTicket(ChunkTicketType.ENDER_PEARL, chunkPos, 2);
/* 2167 */     return ChunkTicketType.ENDER_PEARL.expiryTicks();
/*      */   }
/*      */   public static final class Respawn extends Record { private final RegistryKey<World> dimension; final BlockPos pos; final float angle; final boolean forced; public static final Codec<Respawn> CODEC;
/*      */     
/*      */     static {
/* 2172 */       CODEC = RecordCodecBuilder.create(instance -> instance.group((App)World.CODEC.optionalFieldOf("dimension", World.OVERWORLD).forGetter(Respawn::dimension), (App)BlockPos.CODEC.fieldOf("pos").forGetter(Respawn::pos), (App)Codec.FLOAT.optionalFieldOf("angle", Float.valueOf(0.0F)).forGetter(Respawn::angle), (App)Codec.BOOL.optionalFieldOf("forced", Boolean.valueOf(false)).forGetter(Respawn::forced)).apply((Applicative)instance, Respawn::new));
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     static RegistryKey<World> getDimension(@Nullable Respawn respawn) {
/* 2182 */       return (respawn != null) ? respawn.dimension() : World.OVERWORLD;
/*      */     }
/*      */     public Respawn(RegistryKey<World> registryKey, BlockPos blockPos, float f, boolean bl) {
/*      */       this.dimension = registryKey;
/*      */       this.pos = blockPos;
/*      */       this.angle = f;
/*      */       this.forced = bl;
/*      */     } public final String toString() {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lnet/minecraft/server/network/ServerPlayerEntity$Respawn;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/server/network/ServerPlayerEntity$Respawn;
/*      */     } public final int hashCode() {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/network/ServerPlayerEntity$Respawn;)I
/*      */       //   6: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/server/network/ServerPlayerEntity$Respawn;
/*      */     }
/*      */     public final boolean equals(Object object) {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lnet/minecraft/server/network/ServerPlayerEntity$Respawn;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lnet/minecraft/server/network/ServerPlayerEntity$Respawn;
/*      */       //   0	8	1	object	Ljava/lang/Object;
/*      */     }
/* 2197 */     public boolean posEquals(@Nullable Respawn respawn) { return (respawn != null && this.dimension == respawn.dimension && this.pos.equals(respawn.pos)); } public RegistryKey<World> dimension() { return this.dimension; } public BlockPos pos() { return this.pos; } public float angle() { return this.angle; } public boolean forced() { return this.forced; } } private static final class RespawnPos extends Record { private static float getYaw(Vec3d respawnPos, BlockPos currentPos) { Vec3d vec3d = Vec3d.ofBottomCenter((Vec3i)currentPos).subtract(respawnPos).normalize(); return (float)MathHelper.wrapDegrees(MathHelper.atan2(vec3d.z, vec3d.x) * 57.2957763671875D - 90.0D); }
/*      */ 
/*      */     
/*      */     private final Vec3d pos;
/*      */     private final float yaw;
/*      */     
/*      */     RespawnPos(Vec3d vec3d, float f) {
/*      */       this.pos = vec3d;
/*      */       this.yaw = f;
/*      */     }
/*      */     
/*      */     public static RespawnPos fromCurrentPos(Vec3d respawnPos, BlockPos currentPos) {
/*      */       return new RespawnPos(respawnPos, getYaw(respawnPos, currentPos));
/*      */     }
/*      */     
/*      */     public final String toString() {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lnet/minecraft/server/network/ServerPlayerEntity$RespawnPos;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/server/network/ServerPlayerEntity$RespawnPos;
/*      */     }
/*      */     
/*      */     public final int hashCode() {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/server/network/ServerPlayerEntity$RespawnPos;)I
/*      */       //   6: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/server/network/ServerPlayerEntity$RespawnPos;
/*      */     }
/*      */     
/*      */     public final boolean equals(Object object) {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lnet/minecraft/server/network/ServerPlayerEntity$RespawnPos;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lnet/minecraft/server/network/ServerPlayerEntity$RespawnPos;
/*      */       //   0	8	1	object	Ljava/lang/Object;
/*      */     }
/*      */     
/*      */     public Vec3d pos() {
/*      */       return this.pos;
/*      */     }
/*      */     
/*      */     public float yaw() {
/*      */       return this.yaw;
/*      */     } }
/*      */ 
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\network\ServerPlayerEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */