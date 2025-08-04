/*      */ package net.minecraft.entity;
/*      */ 
/*      */ import com.google.common.collect.ImmutableList;
/*      */ import com.google.common.collect.Lists;
/*      */ import com.google.common.collect.Sets;
/*      */ import com.google.common.collect.UnmodifiableIterator;
/*      */ import com.mojang.logging.LogUtils;
/*      */ import com.mojang.serialization.Codec;
/*      */ import it.unimi.dsi.fastutil.doubles.DoubleList;
/*      */ import it.unimi.dsi.fastutil.doubles.DoubleListIterator;
/*      */ import it.unimi.dsi.fastutil.floats.FloatArraySet;
/*      */ import it.unimi.dsi.fastutil.floats.FloatArrays;
/*      */ import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
/*      */ import it.unimi.dsi.fastutil.longs.LongSet;
/*      */ import it.unimi.dsi.fastutil.objects.Object2DoubleArrayMap;
/*      */ import it.unimi.dsi.fastutil.objects.Object2DoubleMap;
/*      */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*      */ import java.util.ArrayDeque;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Arrays;
/*      */ import java.util.HashSet;
/*      */ import java.util.Iterator;
/*      */ import java.util.List;
/*      */ import java.util.Locale;
/*      */ import java.util.Objects;
/*      */ import java.util.Optional;
/*      */ import java.util.Set;
/*      */ import java.util.UUID;
/*      */ import java.util.concurrent.atomic.AtomicInteger;
/*      */ import java.util.function.BiConsumer;
/*      */ import java.util.function.Predicate;
/*      */ import java.util.stream.Stream;
/*      */ import net.fabricmc.fabric.api.attachment.v1.AttachmentTarget;
/*      */ import net.minecraft.advancement.criterion.Criteria;
/*      */ import net.minecraft.block.Block;
/*      */ import net.minecraft.block.BlockRenderType;
/*      */ import net.minecraft.block.BlockState;
/*      */ import net.minecraft.block.Blocks;
/*      */ import net.minecraft.block.HoneyBlock;
/*      */ import net.minecraft.block.Portal;
/*      */ import net.minecraft.block.ShapeContext;
/*      */ import net.minecraft.block.piston.PistonBehavior;
/*      */ import net.minecraft.command.argument.EntityAnchorArgumentType;
/*      */ import net.minecraft.component.ComponentType;
/*      */ import net.minecraft.component.ComponentsAccess;
/*      */ import net.minecraft.component.DataComponentTypes;
/*      */ import net.minecraft.component.EnchantmentEffectComponentTypes;
/*      */ import net.minecraft.component.type.EquippableComponent;
/*      */ import net.minecraft.component.type.NbtComponent;
/*      */ import net.minecraft.enchantment.EnchantmentHelper;
/*      */ import net.minecraft.entity.damage.DamageSource;
/*      */ import net.minecraft.entity.damage.DamageSources;
/*      */ import net.minecraft.entity.data.DataTracked;
/*      */ import net.minecraft.entity.data.DataTracker;
/*      */ import net.minecraft.entity.data.TrackedData;
/*      */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*      */ import net.minecraft.entity.mob.MobEntity;
/*      */ import net.minecraft.entity.player.PlayerEntity;
/*      */ import net.minecraft.entity.player.PlayerPosition;
/*      */ import net.minecraft.entity.projectile.ProjectileEntity;
/*      */ import net.minecraft.entity.vehicle.AbstractBoatEntity;
/*      */ import net.minecraft.fluid.Fluid;
/*      */ import net.minecraft.fluid.FluidState;
/*      */ import net.minecraft.inventory.StackReference;
/*      */ import net.minecraft.item.Item;
/*      */ import net.minecraft.item.ItemConvertible;
/*      */ import net.minecraft.item.ItemStack;
/*      */ import net.minecraft.loot.LootTable;
/*      */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*      */ import net.minecraft.network.packet.Packet;
/*      */ import net.minecraft.network.packet.s2c.play.EntityPositionS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.PositionFlag;
/*      */ import net.minecraft.particle.BlockStateParticleEffect;
/*      */ import net.minecraft.particle.ParticleEffect;
/*      */ import net.minecraft.particle.ParticleTypes;
/*      */ import net.minecraft.registry.DynamicRegistryManager;
/*      */ import net.minecraft.registry.RegistryKey;
/*      */ import net.minecraft.registry.RegistryWrapper;
/*      */ import net.minecraft.registry.entry.RegistryEntry;
/*      */ import net.minecraft.registry.tag.BlockTags;
/*      */ import net.minecraft.registry.tag.DamageTypeTags;
/*      */ import net.minecraft.registry.tag.EntityTypeTags;
/*      */ import net.minecraft.registry.tag.FluidTags;
/*      */ import net.minecraft.registry.tag.TagKey;
/*      */ import net.minecraft.scoreboard.AbstractTeam;
/*      */ import net.minecraft.scoreboard.ScoreHolder;
/*      */ import net.minecraft.scoreboard.Team;
/*      */ import net.minecraft.server.MinecraftServer;
/*      */ import net.minecraft.server.command.CommandOutput;
/*      */ import net.minecraft.server.command.ServerCommandSource;
/*      */ import net.minecraft.server.network.EntityTrackerEntry;
/*      */ import net.minecraft.server.network.ServerPlayerEntity;
/*      */ import net.minecraft.server.world.ChunkTicketType;
/*      */ import net.minecraft.server.world.ServerWorld;
/*      */ import net.minecraft.sound.BlockSoundGroup;
/*      */ import net.minecraft.sound.SoundCategory;
/*      */ import net.minecraft.sound.SoundEvent;
/*      */ import net.minecraft.sound.SoundEvents;
/*      */ import net.minecraft.storage.NbtReadView;
/*      */ import net.minecraft.storage.NbtWriteView;
/*      */ import net.minecraft.storage.ReadView;
/*      */ import net.minecraft.storage.WriteView;
/*      */ import net.minecraft.text.HoverEvent;
/*      */ import net.minecraft.text.MutableText;
/*      */ import net.minecraft.text.Style;
/*      */ import net.minecraft.text.Text;
/*      */ import net.minecraft.text.TextCodecs;
/*      */ import net.minecraft.util.ActionResult;
/*      */ import net.minecraft.util.Arm;
/*      */ import net.minecraft.util.BlockMirror;
/*      */ import net.minecraft.util.BlockRotation;
/*      */ import net.minecraft.util.ErrorReporter;
/*      */ import net.minecraft.util.Hand;
/*      */ import net.minecraft.util.Identifier;
/*      */ import net.minecraft.util.Nameable;
/*      */ import net.minecraft.util.Util;
/*      */ import net.minecraft.util.Uuids;
/*      */ import net.minecraft.util.crash.CrashException;
/*      */ import net.minecraft.util.crash.CrashReport;
/*      */ import net.minecraft.util.crash.CrashReportSection;
/*      */ import net.minecraft.util.function.BooleanBiFunction;
/*      */ import net.minecraft.util.hit.BlockHitResult;
/*      */ import net.minecraft.util.hit.HitResult;
/*      */ import net.minecraft.util.math.BlockPos;
/*      */ import net.minecraft.util.math.Box;
/*      */ import net.minecraft.util.math.ChunkPos;
/*      */ import net.minecraft.util.math.ChunkSectionPos;
/*      */ import net.minecraft.util.math.Direction;
/*      */ import net.minecraft.util.math.MathHelper;
/*      */ import net.minecraft.util.math.Position;
/*      */ import net.minecraft.util.math.Vec2f;
/*      */ import net.minecraft.util.math.Vec3d;
/*      */ import net.minecraft.util.math.Vec3i;
/*      */ import net.minecraft.util.math.random.Random;
/*      */ import net.minecraft.util.profiler.Profiler;
/*      */ import net.minecraft.util.profiler.Profilers;
/*      */ import net.minecraft.util.shape.VoxelShape;
/*      */ import net.minecraft.util.shape.VoxelShapes;
/*      */ import net.minecraft.world.BlockLocating;
/*      */ import net.minecraft.world.BlockView;
/*      */ import net.minecraft.world.HeightLimitView;
/*      */ import net.minecraft.world.Heightmap;
/*      */ import net.minecraft.world.RaycastContext;
/*      */ import net.minecraft.world.TeleportTarget;
/*      */ import net.minecraft.world.World;
/*      */ import net.minecraft.world.border.WorldBorder;
/*      */ import net.minecraft.world.dimension.NetherPortal;
/*      */ import net.minecraft.world.dimension.PortalManager;
/*      */ import net.minecraft.world.entity.EntityChangeListener;
/*      */ import net.minecraft.world.entity.EntityLike;
/*      */ import net.minecraft.world.event.GameEvent;
/*      */ import net.minecraft.world.event.listener.EntityGameEventHandler;
/*      */ import net.minecraft.world.explosion.Explosion;
/*      */ import net.minecraft.world.waypoint.ServerWaypoint;
/*      */ import org.jetbrains.annotations.Contract;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public abstract class Entity
/*      */   implements DataTracked, Nameable, EntityLike, ScoreHolder, ComponentsAccess, AttachmentTarget
/*      */ {
/*      */   private static final Logger LOGGER = LogUtils.getLogger();
/*      */   public static final String ID_KEY = "id";
/*      */   public static final String UUID_KEY = "UUID";
/*      */   public static final String PASSENGERS_KEY = "Passengers";
/*      */   public static final String CUSTOM_DATA_KEY = "data";
/*      */   public static final String POS_KEY = "Pos";
/*      */   public static final String MOTION_KEY = "Motion";
/*      */   public static final String ROTATION_KEY = "Rotation";
/*      */   public static final String PORTAL_COOLDOWN_KEY = "PortalCooldown";
/*      */   public static final String NO_GRAVITY_KEY = "NoGravity";
/*      */   public static final String AIR_KEY = "Air";
/*      */   public static final String ON_GROUND_KEY = "OnGround";
/*      */   public static final String FALL_DISTANCE_KEY = "fall_distance";
/*      */   public static final String FIRE_KEY = "Fire";
/*      */   public static final String SILENT_KEY = "Silent";
/*      */   public static final String GLOWING_KEY = "Glowing";
/*      */   public static final String INVULNERABLE_KEY = "Invulnerable";
/*      */   private static final AtomicInteger CURRENT_ID = new AtomicInteger();
/*      */   public static final int field_49791 = 0;
/*      */   public static final int MAX_RIDING_COOLDOWN = 60;
/*      */   public static final int DEFAULT_PORTAL_COOLDOWN = 300;
/*      */   public static final int MAX_COMMAND_TAGS = 1024;
/*      */   private static final Codec<List<String>> TAG_LIST_CODEC = Codec.STRING.sizeLimitedListOf(1024);
/*      */   public static final float field_44870 = 0.2F;
/*      */   public static final double field_44871 = 0.500001D;
/*      */   public static final double field_44872 = 0.999999D;
/*      */   public static final int DEFAULT_MIN_FREEZE_DAMAGE_TICKS = 140;
/*      */   public static final int FREEZING_DAMAGE_INTERVAL = 40;
/*      */   public static final int field_49073 = 3;
/*      */   private static final ImmutableList<Direction.Axis> X_THEN_Z = ImmutableList.of(Direction.Axis.Y, Direction.Axis.X, Direction.Axis.Z);
/*      */   private static final ImmutableList<Direction.Axis> Z_THEN_X = ImmutableList.of(Direction.Axis.Y, Direction.Axis.Z, Direction.Axis.X);
/*      */   private static final Box NULL_BOX = new Box(0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D);
/*      */   private static final double SPEED_IN_WATER = 0.014D;
/*      */   private static final double SPEED_IN_LAVA_IN_NETHER = 0.007D;
/*      */   private static final double SPEED_IN_LAVA = 0.0023333333333333335D;
/*      */   private static double renderDistanceMultiplier = 1.0D;
/*      */   private final EntityType<?> type;
/*      */   private boolean alwaysSyncAbsolute;
/*      */   private int id;
/*      */   public boolean intersectionChecked;
/*      */   private ImmutableList<Entity> passengerList;
/*      */   protected int ridingCooldown;
/*      */   @Nullable
/*      */   private Entity vehicle;
/*      */   private World world;
/*      */   public double lastX;
/*      */   public double lastY;
/*      */   public double lastZ;
/*      */   private Vec3d pos;
/*      */   private BlockPos blockPos;
/*      */   private ChunkPos chunkPos;
/*      */   private Vec3d velocity;
/*      */   private float yaw;
/*      */   private float pitch;
/*      */   public float lastYaw;
/*      */   public float lastPitch;
/*      */   private Box boundingBox;
/*      */   private boolean onGround;
/*      */   public boolean horizontalCollision;
/*      */   public boolean verticalCollision;
/*      */   public boolean groundCollision;
/*      */   public boolean collidedSoftly;
/*      */   public boolean velocityModified;
/*      */   protected Vec3d movementMultiplier;
/*      */   @Nullable
/*      */   private RemovalReason removalReason;
/*      */   public static final float DEFAULT_FRICTION = 0.6F;
/*      */   public static final float MIN_RISING_BUBBLE_COLUMN_SPEED = 1.8F;
/*      */   public float distanceTraveled;
/*      */   public float speed;
/*      */   public double fallDistance;
/*      */   private float nextStepSoundDistance;
/*      */   public double lastRenderX;
/*      */   public double lastRenderY;
/*      */   public double lastRenderZ;
/*      */   public boolean noClip;
/*      */   protected final Random random;
/*      */   public int age;
/*      */   private int fireTicks;
/*      */   protected boolean touchingWater;
/*      */   protected Object2DoubleMap<TagKey<Fluid>> fluidHeight;
/*      */   protected boolean submergedInWater;
/*      */   private final Set<TagKey<Fluid>> submergedFluidTag;
/*      */   public int timeUntilRegen;
/*      */   protected boolean firstUpdate;
/*      */   protected final DataTracker dataTracker;
/*      */   protected static final TrackedData<Byte> FLAGS = DataTracker.registerData(Entity.class, TrackedDataHandlerRegistry.BYTE);
/*      */   protected static final int ON_FIRE_FLAG_INDEX = 0;
/*      */   private static final int SNEAKING_FLAG_INDEX = 1;
/*      */   private static final int SPRINTING_FLAG_INDEX = 3;
/*      */   private static final int SWIMMING_FLAG_INDEX = 4;
/*      */   private static final int INVISIBLE_FLAG_INDEX = 5;
/*      */   protected static final int GLOWING_FLAG_INDEX = 6;
/*      */   protected static final int GLIDING_FLAG_INDEX = 7;
/*      */   private static final TrackedData<Integer> AIR = DataTracker.registerData(Entity.class, TrackedDataHandlerRegistry.INTEGER);
/*      */   private static final TrackedData<Optional<Text>> CUSTOM_NAME = DataTracker.registerData(Entity.class, TrackedDataHandlerRegistry.OPTIONAL_TEXT_COMPONENT);
/*      */   private static final TrackedData<Boolean> NAME_VISIBLE = DataTracker.registerData(Entity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*      */   private static final TrackedData<Boolean> SILENT = DataTracker.registerData(Entity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*      */   private static final TrackedData<Boolean> NO_GRAVITY = DataTracker.registerData(Entity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*      */   protected static final TrackedData<EntityPose> POSE = DataTracker.registerData(Entity.class, TrackedDataHandlerRegistry.ENTITY_POSE);
/*      */   private static final TrackedData<Integer> FROZEN_TICKS = DataTracker.registerData(Entity.class, TrackedDataHandlerRegistry.INTEGER);
/*      */   private EntityChangeListener changeListener;
/*      */   private final TrackedPosition trackedPosition;
/*      */   public boolean velocityDirty;
/*      */   @Nullable
/*      */   public PortalManager portalManager;
/*      */   private int portalCooldown;
/*      */   private boolean invulnerable;
/*      */   protected UUID uuid;
/*      */   protected String uuidString;
/*      */   private boolean glowing;
/*      */   private final Set<String> commandTags;
/*      */   private final double[] pistonMovementDelta;
/*      */   private long pistonMovementTick;
/*      */   private EntityDimensions dimensions;
/*      */   private float standingEyeHeight;
/*      */   public boolean inPowderSnow;
/*      */   public boolean wasInPowderSnow;
/*      */   public Optional<BlockPos> supportingBlockPos;
/*      */   private boolean forceUpdateSupportingBlockPos;
/*      */   private float lastChimeIntensity;
/*      */   private int lastChimeAge;
/*      */   private boolean hasVisualFire;
/*      */   @Nullable
/*      */   private BlockState stateAtPos;
/*      */   public static final int MAX_QUEUED_COLLISION_CHECKS = 100;
/*      */   private final ArrayDeque<QueuedCollisionCheck> queuedCollisionChecks;
/*      */   private final List<QueuedCollisionCheck> currentlyCheckedCollisions;
/*      */   private final LongSet collidedBlockPositions;
/*      */   private final EntityCollisionHandler.Impl collisionHandler;
/*      */   private NbtComponent customData;
/*      */   
/*      */   public Entity(EntityType<?> type, World world) {
/*  421 */     this.id = CURRENT_ID.incrementAndGet(); this.passengerList = ImmutableList.of(); this.velocity = Vec3d.ZERO; this.boundingBox = NULL_BOX; this.movementMultiplier = Vec3d.ZERO; this.nextStepSoundDistance = 1.0F; this.random = Random.create(); this.fluidHeight = (Object2DoubleMap<TagKey<Fluid>>)new Object2DoubleArrayMap(2); this.submergedFluidTag = new HashSet<>(); this.firstUpdate = true; this.changeListener = EntityChangeListener.NONE; this.trackedPosition = new TrackedPosition(); this.uuid = MathHelper.randomUuid(this.random); this.uuidString = this.uuid.toString(); this.commandTags = Sets.newHashSet(); this.pistonMovementDelta = new double[] { 0.0D, 0.0D, 0.0D }; this.supportingBlockPos = Optional.empty(); this.forceUpdateSupportingBlockPos = false; this.stateAtPos = null; this.queuedCollisionChecks = new ArrayDeque<>(100); this.currentlyCheckedCollisions = (List<QueuedCollisionCheck>)new ObjectArrayList(); this.collidedBlockPositions = (LongSet)new LongOpenHashSet(); this.collisionHandler = new EntityCollisionHandler.Impl(); this.customData = NbtComponent.DEFAULT; this.type = type;
/*  422 */     this.world = world;
/*  423 */     this.dimensions = type.getDimensions();
/*  424 */     this.pos = Vec3d.ZERO;
/*  425 */     this.blockPos = BlockPos.ORIGIN;
/*  426 */     this.chunkPos = ChunkPos.ORIGIN;
/*  427 */     DataTracker.Builder builder = new DataTracker.Builder(this);
/*  428 */     builder.add(FLAGS, Byte.valueOf((byte)0));
/*  429 */     builder.add(AIR, Integer.valueOf(getMaxAir()));
/*  430 */     builder.add(NAME_VISIBLE, Boolean.valueOf(false));
/*  431 */     builder.add(CUSTOM_NAME, Optional.empty());
/*  432 */     builder.add(SILENT, Boolean.valueOf(false));
/*  433 */     builder.add(NO_GRAVITY, Boolean.valueOf(false));
/*  434 */     builder.add(POSE, EntityPose.STANDING);
/*  435 */     builder.add(FROZEN_TICKS, Integer.valueOf(0));
/*  436 */     initDataTracker(builder);
/*  437 */     this.dataTracker = builder.build();
/*  438 */     setPosition(0.0D, 0.0D, 0.0D);
/*  439 */     this.standingEyeHeight = this.dimensions.eyeHeight();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean collidesWithStateAtPos(BlockPos pos, BlockState state) {
/*  446 */     VoxelShape voxelShape = state.getCollisionShape((BlockView)getWorld(), pos, ShapeContext.of(this)).offset((Vec3i)pos);
/*  447 */     return VoxelShapes.matchesAnywhere(voxelShape, VoxelShapes.cuboid(getBoundingBox()), BooleanBiFunction.AND);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getTeamColorValue() {
/*  455 */     Team team = getScoreboardTeam();
/*  456 */     return (team != null && team.getColor().getColorValue() != null) ? team.getColor().getColorValue().intValue() : 16777215;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isSpectator() {
/*  465 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void detach() {
/*  472 */     if (hasPassengers()) {
/*  473 */       removeAllPassengers();
/*      */     }
/*      */     
/*  476 */     if (hasVehicle()) {
/*  477 */       stopRiding();
/*      */     }
/*      */   }
/*      */   
/*      */   public void updateTrackedPosition(double x, double y, double z) {
/*  482 */     this.trackedPosition.setPos(new Vec3d(x, y, z));
/*      */   }
/*      */   
/*      */   public TrackedPosition getTrackedPosition() {
/*  486 */     return this.trackedPosition;
/*      */   }
/*      */   
/*      */   public EntityType<?> getType() {
/*  490 */     return this.type;
/*      */   }
/*      */   
/*      */   public boolean shouldAlwaysSyncAbsolute() {
/*  494 */     return this.alwaysSyncAbsolute;
/*      */   }
/*      */   
/*      */   public void setAlwaysSyncAbsolute(boolean alwaysSyncAbsolute) {
/*  498 */     this.alwaysSyncAbsolute = alwaysSyncAbsolute;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getId() {
/*  503 */     return this.id;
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
/*      */   public void setId(int id) {
/*  516 */     this.id = id;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Set<String> getCommandTags() {
/*  526 */     return this.commandTags;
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
/*      */   public boolean addCommandTag(String tag) {
/*  539 */     return (this.commandTags.size() >= 1024) ? false : this.commandTags.add(tag);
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
/*      */   public boolean removeCommandTag(String tag) {
/*  551 */     return this.commandTags.remove(tag);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void kill(ServerWorld world) {
/*  561 */     remove(RemovalReason.KILLED);
/*  562 */     emitGameEvent((RegistryEntry<GameEvent>)GameEvent.ENTITY_DIE);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void discard() {
/*  571 */     remove(RemovalReason.DISCARDED);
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
/*      */   public DataTracker getDataTracker() {
/*  583 */     return this.dataTracker;
/*      */   }
/*      */   
/*      */   public boolean equals(Object o) {
/*  587 */     return (o instanceof Entity) ? ((((Entity)o).id == this.id)) : false;
/*      */   }
/*      */   
/*      */   public int hashCode() {
/*  591 */     return this.id;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void remove(RemovalReason reason) {
/*  601 */     setRemoved(reason);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void onRemoved() {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void onRemove(RemovalReason reason) {}
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setPose(EntityPose pose) {
/*  620 */     this.dataTracker.set(POSE, pose);
/*      */   }
/*      */   
/*      */   public EntityPose getPose() {
/*  624 */     return (EntityPose)this.dataTracker.get(POSE);
/*      */   }
/*      */   
/*      */   public boolean isInPose(EntityPose pose) {
/*  628 */     return (getPose() == pose);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isInRange(Entity entity, double radius) {
/*  636 */     return getPos().isInRange((Position)entity.getPos(), radius);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isInRange(Entity entity, double horizontalRadius, double verticalRadius) {
/*  644 */     double d = entity.getX() - getX();
/*  645 */     double e = entity.getY() - getY();
/*  646 */     double f = entity.getZ() - getZ();
/*  647 */     return (MathHelper.squaredHypot(d, f) < MathHelper.square(horizontalRadius) && MathHelper.square(e) < MathHelper.square(verticalRadius));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void setRotation(float yaw, float pitch) {
/*  654 */     setYaw(yaw % 360.0F);
/*  655 */     setPitch(pitch % 360.0F);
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
/*      */   public final void setPosition(Vec3d pos) {
/*  668 */     setPosition(pos.getX(), pos.getY(), pos.getZ());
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
/*      */   public void setPosition(double x, double y, double z) {
/*  681 */     setPos(x, y, z);
/*  682 */     setBoundingBox(calculateBoundingBox());
/*      */   }
/*      */   
/*      */   protected final Box calculateBoundingBox() {
/*  686 */     return calculateDefaultBoundingBox(this.pos);
/*      */   }
/*      */   
/*      */   protected Box calculateDefaultBoundingBox(Vec3d pos) {
/*  690 */     return this.dimensions.getBoxAt(pos);
/*      */   }
/*      */   
/*      */   protected void refreshPosition() {
/*  694 */     setPosition(this.pos.x, this.pos.y, this.pos.z);
/*      */   }
/*      */   
/*      */   public void changeLookDirection(double cursorDeltaX, double cursorDeltaY) {
/*  698 */     float f = (float)cursorDeltaY * 0.15F;
/*  699 */     float g = (float)cursorDeltaX * 0.15F;
/*  700 */     setPitch(getPitch() + f);
/*  701 */     setYaw(getYaw() + g);
/*  702 */     setPitch(MathHelper.clamp(getPitch(), -90.0F, 90.0F));
/*  703 */     this.lastPitch += f;
/*  704 */     this.lastYaw += g;
/*  705 */     this.lastPitch = MathHelper.clamp(this.lastPitch, -90.0F, 90.0F);
/*  706 */     if (this.vehicle != null) {
/*  707 */       this.vehicle.onPassengerLookAround(this);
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
/*      */   public void tick() {
/*  723 */     baseTick();
/*      */   }
/*      */   
/*      */   public void baseTick() {
/*  727 */     Profiler profiler = Profilers.get();
/*  728 */     profiler.push("entityBaseTick");
/*  729 */     this.stateAtPos = null;
/*  730 */     if (hasVehicle() && getVehicle().isRemoved()) {
/*  731 */       stopRiding();
/*      */     }
/*      */     
/*  734 */     if (this.ridingCooldown > 0) {
/*  735 */       this.ridingCooldown--;
/*      */     }
/*      */     
/*  738 */     tickPortalTeleportation();
/*  739 */     if (shouldSpawnSprintingParticles()) {
/*  740 */       spawnSprintingParticles();
/*      */     }
/*      */     
/*  743 */     this.wasInPowderSnow = this.inPowderSnow;
/*  744 */     this.inPowderSnow = false;
/*  745 */     updateWaterState();
/*  746 */     updateSubmergedInWaterState();
/*  747 */     updateSwimming();
/*  748 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/*  749 */       if (this.fireTicks > 0) {
/*  750 */         if (isFireImmune()) {
/*  751 */           setFireTicks(this.fireTicks - 4);
/*      */         } else {
/*  753 */           if (this.fireTicks % 20 == 0 && !isInLava()) {
/*  754 */             damage(serverWorld, getDamageSources().onFire(), 1.0F);
/*      */           }
/*      */           
/*  757 */           setFireTicks(this.fireTicks - 1);
/*      */         } 
/*      */       } }
/*      */     else
/*  761 */     { extinguish(); }
/*      */ 
/*      */     
/*  764 */     if (isInLava()) {
/*  765 */       this.fallDistance *= 0.5D;
/*      */     }
/*      */     
/*  768 */     attemptTickInVoid();
/*  769 */     if (!(getWorld()).isClient) {
/*  770 */       setOnFire((this.fireTicks > 0));
/*      */     }
/*      */     
/*  773 */     this.firstUpdate = false;
/*  774 */     world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (this instanceof Leashable) {
/*  775 */         Leashable.tickLeash(serverWorld, this);
/*      */       } }
/*      */     
/*  778 */     profiler.pop();
/*      */   }
/*      */   
/*      */   public void setOnFire(boolean onFire) {
/*  782 */     setFlag(0, (onFire || this.hasVisualFire));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void attemptTickInVoid() {
/*  789 */     if (getY() < (getWorld().getBottomY() - 64)) {
/*  790 */       tickInVoid();
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void resetPortalCooldown() {
/*  800 */     this.portalCooldown = getDefaultPortalCooldown();
/*      */   }
/*      */   
/*      */   public void setPortalCooldown(int portalCooldown) {
/*  804 */     this.portalCooldown = portalCooldown;
/*      */   }
/*      */   
/*      */   public int getPortalCooldown() {
/*  808 */     return this.portalCooldown;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean hasPortalCooldown() {
/*  815 */     return (this.portalCooldown > 0);
/*      */   }
/*      */   
/*      */   protected void tickPortalCooldown() {
/*  819 */     if (hasPortalCooldown()) {
/*  820 */       this.portalCooldown--;
/*      */     }
/*      */   }
/*      */   
/*      */   public void igniteByLava() {
/*  825 */     if (isFireImmune())
/*  826 */       return;  setOnFireFor(15.0F);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setOnFireFromLava() {
/*  836 */     if (isFireImmune())
/*  837 */       return;  World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/*  838 */       if (damage(serverWorld, getDamageSources().lava(), 4.0F) && 
/*  839 */         shouldPlayBurnSoundInLava() && !isSilent())
/*      */       {
/*  841 */         serverWorld.playSound(null, getX(), getY(), getZ(), SoundEvents.ENTITY_GENERIC_BURN, getSoundCategory(), 0.4F, 2.0F + this.random.nextFloat() * 0.4F);
/*      */       } }
/*      */   
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean shouldPlayBurnSoundInLava() {
/*  849 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setOnFireFor(float seconds) {
/*  856 */     setOnFireForTicks(MathHelper.floor(seconds * 20.0F));
/*      */   }
/*      */   
/*      */   public void setOnFireForTicks(int ticks) {
/*  860 */     if (this.fireTicks < ticks) {
/*  861 */       setFireTicks(ticks);
/*      */     }
/*      */     
/*  864 */     defrost();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setFireTicks(int fireTicks) {
/*  873 */     this.fireTicks = fireTicks;
/*      */   }
/*      */   
/*      */   public int getFireTicks() {
/*  877 */     return this.fireTicks;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void extinguish() {
/*  887 */     setFireTicks(0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void tickInVoid() {
/*  896 */     discard();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean doesNotCollide(double offsetX, double offsetY, double offsetZ) {
/*  904 */     return doesNotCollide(getBoundingBox().offset(offsetX, offsetY, offsetZ));
/*      */   }
/*      */   
/*      */   private boolean doesNotCollide(Box box) {
/*  908 */     return (getWorld().isSpaceEmpty(this, box) && !getWorld().containsFluid(box));
/*      */   }
/*      */   
/*      */   public void setOnGround(boolean onGround) {
/*  912 */     this.onGround = onGround;
/*  913 */     updateSupportingBlockPos(onGround, null);
/*      */   }
/*      */   
/*      */   public void setMovement(boolean onGround, Vec3d movement) {
/*  917 */     setMovement(onGround, this.horizontalCollision, movement);
/*      */   }
/*      */   
/*      */   public void setMovement(boolean onGround, boolean horizontalCollision, Vec3d movement) {
/*  921 */     this.onGround = onGround;
/*  922 */     this.horizontalCollision = horizontalCollision;
/*  923 */     updateSupportingBlockPos(onGround, movement);
/*      */   }
/*      */   
/*      */   public boolean isSupportedBy(BlockPos pos) {
/*  927 */     return (this.supportingBlockPos.isPresent() && ((BlockPos)this.supportingBlockPos.get()).equals(pos));
/*      */   }
/*      */   
/*      */   protected void updateSupportingBlockPos(boolean onGround, @Nullable Vec3d movement) {
/*  931 */     if (onGround) {
/*  932 */       Box box = getBoundingBox();
/*  933 */       Box box2 = new Box(box.minX, box.minY - 1.0E-6D, box.minZ, box.maxX, box.minY, box.maxZ);
/*  934 */       Optional<BlockPos> optional = this.world.findSupportingBlockPos(this, box2);
/*  935 */       if (optional.isPresent() || this.forceUpdateSupportingBlockPos) {
/*  936 */         this.supportingBlockPos = optional;
/*  937 */       } else if (movement != null) {
/*  938 */         Box box3 = box2.offset(-movement.x, 0.0D, -movement.z);
/*  939 */         optional = this.world.findSupportingBlockPos(this, box3);
/*  940 */         this.supportingBlockPos = optional;
/*      */       } 
/*      */       
/*  943 */       this.forceUpdateSupportingBlockPos = optional.isEmpty();
/*      */     } else {
/*  945 */       this.forceUpdateSupportingBlockPos = false;
/*  946 */       if (this.supportingBlockPos.isPresent()) {
/*  947 */         this.supportingBlockPos = Optional.empty();
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isOnGround() {
/*  956 */     return this.onGround;
/*      */   }
/*      */   
/*      */   public void move(MovementType type, Vec3d movement) {
/*  960 */     if (this.noClip) {
/*  961 */       setPosition(getX() + movement.x, getY() + movement.y, getZ() + movement.z); return;
/*      */     } 
/*  963 */     if (type == MovementType.PISTON) {
/*  964 */       movement = adjustMovementForPiston(movement);
/*  965 */       if (movement.equals(Vec3d.ZERO)) {
/*      */         return;
/*      */       }
/*      */     } 
/*      */     
/*  970 */     Profiler profiler = Profilers.get();
/*  971 */     profiler.push("move");
/*  972 */     if (this.movementMultiplier.lengthSquared() > 1.0E-7D) {
/*  973 */       movement = movement.multiply(this.movementMultiplier);
/*  974 */       this.movementMultiplier = Vec3d.ZERO;
/*  975 */       setVelocity(Vec3d.ZERO);
/*      */     } 
/*      */     
/*  978 */     movement = adjustMovementForSneaking(movement, type);
/*  979 */     Vec3d vec3d = adjustMovementForCollisions(movement);
/*  980 */     double d = vec3d.lengthSquared();
/*  981 */     if (d > 1.0E-7D || movement.lengthSquared() - d < 1.0E-7D) {
/*  982 */       if (this.fallDistance != 0.0D && d >= 1.0D) {
/*  983 */         BlockHitResult blockHitResult = getWorld().raycast(new RaycastContext(getPos(), getPos().add(vec3d), RaycastContext.ShapeType.FALLDAMAGE_RESETTING, RaycastContext.FluidHandling.WATER, this));
/*      */ 
/*      */ 
/*      */         
/*  987 */         if (blockHitResult.getType() != HitResult.Type.MISS) {
/*  988 */           onLanding();
/*      */         }
/*      */       } 
/*      */       
/*  992 */       Vec3d vec3d2 = getPos();
/*  993 */       Vec3d vec3d3 = vec3d2.add(vec3d);
/*  994 */       addQueuedCollisionChecks(new QueuedCollisionCheck(vec3d2, vec3d3, true));
/*  995 */       setPosition(vec3d3);
/*      */     } 
/*      */     
/*  998 */     profiler.pop();
/*  999 */     profiler.push("rest");
/* 1000 */     boolean bl = !MathHelper.approximatelyEquals(movement.x, vec3d.x);
/* 1001 */     boolean bl2 = !MathHelper.approximatelyEquals(movement.z, vec3d.z);
/* 1002 */     this.horizontalCollision = (bl || bl2);
/* 1003 */     if (Math.abs(movement.y) > 0.0D || isLogicalSideForUpdatingMovement()) {
/* 1004 */       this.verticalCollision = (movement.y != vec3d.y);
/* 1005 */       this.groundCollision = (this.verticalCollision && movement.y < 0.0D);
/* 1006 */       setMovement(this.groundCollision, this.horizontalCollision, vec3d);
/*      */     } 
/*      */     
/* 1009 */     if (this.horizontalCollision) {
/* 1010 */       this.collidedSoftly = hasCollidedSoftly(vec3d);
/*      */     } else {
/* 1012 */       this.collidedSoftly = false;
/*      */     } 
/*      */     
/* 1015 */     BlockPos blockPos = getLandingPos();
/* 1016 */     BlockState blockState = getWorld().getBlockState(blockPos);
/* 1017 */     if (isLogicalSideForUpdatingMovement()) {
/* 1018 */       fall(vec3d.y, isOnGround(), blockState, blockPos);
/*      */     }
/*      */     
/* 1021 */     if (isRemoved()) {
/* 1022 */       profiler.pop(); return;
/*      */     } 
/* 1024 */     if (this.horizontalCollision) {
/* 1025 */       Vec3d vec3d4 = getVelocity();
/* 1026 */       setVelocity(bl ? 0.0D : vec3d4.x, vec3d4.y, bl2 ? 0.0D : vec3d4.z);
/*      */     } 
/*      */     
/* 1029 */     if (canMoveVoluntarily()) {
/* 1030 */       Block block = blockState.getBlock();
/* 1031 */       if (movement.y != vec3d.y) {
/* 1032 */         block.onEntityLand((BlockView)getWorld(), this);
/*      */       }
/*      */     } 
/*      */     
/* 1036 */     if (!getWorld().isClient() || isLogicalSideForUpdatingMovement()) {
/* 1037 */       MoveEffect moveEffect = getMoveEffect();
/* 1038 */       if (moveEffect.hasAny() && !hasVehicle()) {
/* 1039 */         applyMoveEffect(moveEffect, vec3d, blockPos, blockState);
/*      */       }
/*      */     } 
/*      */     
/* 1043 */     float f = getVelocityMultiplier();
/* 1044 */     setVelocity(getVelocity().multiply(f, 1.0D, f));
/* 1045 */     profiler.pop();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private void applyMoveEffect(MoveEffect moveEffect, Vec3d movement, BlockPos landingPos, BlockState landingState) {
/* 1051 */     float f = 0.6F;
/* 1052 */     float g = (float)(movement.length() * 0.6000000238418579D);
/* 1053 */     float h = (float)(movement.horizontalLength() * 0.6000000238418579D);
/* 1054 */     BlockPos blockPos = getSteppingPos();
/* 1055 */     BlockState blockState = getWorld().getBlockState(blockPos);
/* 1056 */     boolean bl = canClimb(blockState);
/* 1057 */     this.distanceTraveled += bl ? g : h;
/* 1058 */     this.speed += g;
/* 1059 */     if (this.distanceTraveled > this.nextStepSoundDistance && !blockState.isAir()) {
/* 1060 */       boolean bl2 = blockPos.equals(landingPos);
/* 1061 */       boolean bl3 = stepOnBlock(landingPos, landingState, moveEffect.playsSounds(), bl2, movement);
/* 1062 */       if (!bl2) {
/* 1063 */         bl3 |= stepOnBlock(blockPos, blockState, false, moveEffect.emitsGameEvents(), movement);
/*      */       }
/*      */       
/* 1066 */       if (bl3) {
/* 1067 */         this.nextStepSoundDistance = calculateNextStepSoundDistance();
/* 1068 */       } else if (isTouchingWater()) {
/* 1069 */         this.nextStepSoundDistance = calculateNextStepSoundDistance();
/* 1070 */         if (moveEffect.playsSounds()) {
/* 1071 */           playSwimSound();
/*      */         }
/*      */         
/* 1074 */         if (moveEffect.emitsGameEvents()) {
/* 1075 */           emitGameEvent((RegistryEntry<GameEvent>)GameEvent.SWIM);
/*      */         }
/*      */       } 
/* 1078 */     } else if (blockState.isAir()) {
/* 1079 */       addAirTravelEffects();
/*      */     } 
/*      */   }
/*      */   
/*      */   protected void tickBlockCollision() {
/* 1084 */     this.currentlyCheckedCollisions.clear();
/* 1085 */     this.currentlyCheckedCollisions.addAll(this.queuedCollisionChecks);
/* 1086 */     this.queuedCollisionChecks.clear();
/* 1087 */     if (this.currentlyCheckedCollisions.isEmpty()) {
/* 1088 */       this.currentlyCheckedCollisions.add(new QueuedCollisionCheck(getLastRenderPos(), getPos(), false));
/* 1089 */     } else if (((QueuedCollisionCheck)this.currentlyCheckedCollisions.getLast()).to.squaredDistanceTo(getPos()) > 9.999999439624929E-11D) {
/* 1090 */       this.currentlyCheckedCollisions.add(new QueuedCollisionCheck(((QueuedCollisionCheck)this.currentlyCheckedCollisions.getLast()).to, getPos(), false));
/*      */     } 
/*      */ 
/*      */     
/* 1094 */     tickBlockCollisions(this.currentlyCheckedCollisions);
/*      */   }
/*      */   
/*      */   private void addQueuedCollisionChecks(QueuedCollisionCheck queuedCollisionCheck) {
/* 1098 */     if (this.queuedCollisionChecks.size() >= 100) {
/* 1099 */       QueuedCollisionCheck queuedCollisionCheck2 = this.queuedCollisionChecks.removeFirst();
/* 1100 */       QueuedCollisionCheck queuedCollisionCheck3 = this.queuedCollisionChecks.removeFirst();
/* 1101 */       QueuedCollisionCheck queuedCollisionCheck4 = new QueuedCollisionCheck(queuedCollisionCheck2.from(), queuedCollisionCheck3.to(), false);
/* 1102 */       this.queuedCollisionChecks.addFirst(queuedCollisionCheck4);
/*      */     } 
/*      */     
/* 1105 */     this.queuedCollisionChecks.add(queuedCollisionCheck);
/*      */   }
/*      */   
/*      */   public void popQueuedCollisionCheck() {
/* 1109 */     if (!this.queuedCollisionChecks.isEmpty()) {
/* 1110 */       this.queuedCollisionChecks.removeLast();
/*      */     }
/*      */   }
/*      */   
/*      */   protected void clearQueuedCollisionChecks() {
/* 1115 */     this.queuedCollisionChecks.clear();
/*      */   }
/*      */   
/*      */   public void tickBlockCollision(Vec3d lastRenderPos, Vec3d pos) {
/* 1119 */     tickBlockCollisions(List.of(new QueuedCollisionCheck(lastRenderPos, pos, false)));
/*      */   }
/*      */   
/*      */   private void tickBlockCollisions(List<QueuedCollisionCheck> checks) {
/* 1123 */     if (!shouldTickBlockCollision())
/* 1124 */       return;  if (isOnGround()) {
/* 1125 */       BlockPos blockPos = getLandingPos();
/* 1126 */       BlockState blockState = getWorld().getBlockState(blockPos);
/* 1127 */       blockState.getBlock().onSteppedOn(getWorld(), blockPos, blockState, this);
/*      */     } 
/*      */     
/* 1130 */     boolean bl = isOnFire();
/* 1131 */     boolean bl2 = shouldEscapePowderSnow();
/* 1132 */     int i = getFireTicks();
/* 1133 */     checkBlockCollisions(checks, this.collisionHandler);
/* 1134 */     this.collisionHandler.runCallbacks(this);
/* 1135 */     if (isBeingRainedOn()) {
/* 1136 */       extinguish();
/*      */     }
/*      */     
/* 1139 */     if ((bl && !isOnFire()) || (bl2 && !shouldEscapePowderSnow())) {
/* 1140 */       playExtinguishSound();
/*      */     }
/*      */     
/* 1143 */     boolean bl3 = (getFireTicks() > i);
/* 1144 */     if (!this.world.isClient && !isOnFire() && !bl3) {
/* 1145 */       setFireTicks(-getBurningDuration());
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   protected boolean shouldTickBlockCollision() {
/* 1151 */     return (!isRemoved() && !this.noClip);
/*      */   }
/*      */   
/*      */   private boolean canClimb(BlockState state) {
/* 1155 */     return (state.isIn(BlockTags.CLIMBABLE) || state.isOf(Blocks.POWDER_SNOW));
/*      */   }
/*      */   
/*      */   private boolean stepOnBlock(BlockPos pos, BlockState state, boolean playSound, boolean emitEvent, Vec3d movement) {
/* 1159 */     if (state.isAir()) {
/* 1160 */       return false;
/*      */     }
/* 1162 */     boolean bl = canClimb(state);
/* 1163 */     if ((isOnGround() || bl || (isInSneakingPose() && movement.y == 0.0D) || isOnRail()) && !isSwimming()) {
/* 1164 */       if (playSound) {
/* 1165 */         playStepSounds(pos, state);
/*      */       }
/*      */       
/* 1168 */       if (emitEvent) {
/* 1169 */         getWorld().emitGameEvent((RegistryEntry)GameEvent.STEP, getPos(), GameEvent.Emitter.of(this, state));
/*      */       }
/*      */       
/* 1172 */       return true;
/*      */     } 
/* 1174 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean hasCollidedSoftly(Vec3d adjustedMovement) {
/* 1180 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void playExtinguishSound() {
/* 1188 */     if (!this.world.isClient()) {
/* 1189 */       getWorld().playSound(null, getX(), getY(), getZ(), SoundEvents.ENTITY_GENERIC_EXTINGUISH_FIRE, getSoundCategory(), 0.7F, 1.6F + (this.random.nextFloat() - this.random.nextFloat()) * 0.4F);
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
/*      */   public void extinguishWithSound() {
/* 1204 */     if (isOnFire()) {
/* 1205 */       playExtinguishSound();
/*      */     }
/*      */     
/* 1208 */     extinguish();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void addAirTravelEffects() {
/* 1219 */     if (isFlappingWings()) {
/* 1220 */       addFlapEffects();
/* 1221 */       if (getMoveEffect().emitsGameEvents()) {
/* 1222 */         emitGameEvent((RegistryEntry<GameEvent>)GameEvent.FLAP);
/*      */       }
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
/*      */   @Deprecated
/*      */   public BlockPos getLandingPos() {
/* 1239 */     return getPosWithYOffset(0.2F);
/*      */   }
/*      */   
/*      */   public BlockPos getVelocityAffectingPos() {
/* 1243 */     return getPosWithYOffset(0.500001F);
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
/*      */   public BlockPos getSteppingPos() {
/* 1257 */     return getPosWithYOffset(1.0E-5F);
/*      */   }
/*      */   
/*      */   protected BlockPos getPosWithYOffset(float offset) {
/* 1261 */     if (this.supportingBlockPos.isPresent()) {
/* 1262 */       BlockPos blockPos = this.supportingBlockPos.get();
/* 1263 */       if (offset > 1.0E-5F) {
/*      */ 
/*      */         
/* 1266 */         BlockState blockState = getWorld().getBlockState(blockPos);
/* 1267 */         if ((offset <= 0.5D && blockState.isIn(BlockTags.FENCES)) || blockState.isIn(BlockTags.WALLS) || blockState.getBlock() instanceof net.minecraft.block.FenceGateBlock)
/*      */         {
/* 1269 */           return blockPos; }  return blockPos.withY(MathHelper.floor(this.pos.y - offset));
/*      */       }  return blockPos;
/*      */     } 
/* 1272 */     int i = MathHelper.floor(this.pos.x);
/* 1273 */     int j = MathHelper.floor(this.pos.y - offset);
/* 1274 */     int k = MathHelper.floor(this.pos.z);
/* 1275 */     return new BlockPos(i, j, k);
/*      */   }
/*      */ 
/*      */   
/*      */   protected float getJumpVelocityMultiplier() {
/* 1280 */     float f = getWorld().getBlockState(getBlockPos()).getBlock().getJumpVelocityMultiplier();
/* 1281 */     float g = getWorld().getBlockState(getVelocityAffectingPos()).getBlock().getJumpVelocityMultiplier();
/* 1282 */     return (f == 1.0D) ? g : f;
/*      */   }
/*      */   
/*      */   protected float getVelocityMultiplier() {
/* 1286 */     BlockState blockState = getWorld().getBlockState(getBlockPos());
/* 1287 */     float f = blockState.getBlock().getVelocityMultiplier();
/* 1288 */     if (blockState.isOf(Blocks.WATER) || blockState.isOf(Blocks.BUBBLE_COLUMN))
/*      */     {
/*      */       
/* 1291 */       return f; } 
/*      */     return (f == 1.0D) ? getWorld().getBlockState(getVelocityAffectingPos()).getBlock().getVelocityMultiplier() : f;
/*      */   }
/*      */   
/*      */   protected Vec3d adjustMovementForSneaking(Vec3d movement, MovementType type) {
/* 1296 */     return movement;
/*      */   }
/*      */   
/*      */   protected Vec3d adjustMovementForPiston(Vec3d movement) {
/* 1300 */     if (movement.lengthSquared() <= 1.0E-7D) {
/* 1301 */       return movement;
/*      */     }
/* 1303 */     long l = getWorld().getTime();
/* 1304 */     if (l != this.pistonMovementTick) {
/* 1305 */       Arrays.fill(this.pistonMovementDelta, 0.0D);
/* 1306 */       this.pistonMovementTick = l;
/*      */     } 
/*      */     
/* 1309 */     if (movement.x != 0.0D) {
/* 1310 */       double d = calculatePistonMovementFactor(Direction.Axis.X, movement.x);
/* 1311 */       return (Math.abs(d) <= 9.999999747378752E-6D) ? Vec3d.ZERO : new Vec3d(d, 0.0D, 0.0D);
/* 1312 */     }  if (movement.y != 0.0D) {
/* 1313 */       double d = calculatePistonMovementFactor(Direction.Axis.Y, movement.y);
/* 1314 */       return (Math.abs(d) <= 9.999999747378752E-6D) ? Vec3d.ZERO : new Vec3d(0.0D, d, 0.0D);
/* 1315 */     }  if (movement.z != 0.0D) {
/* 1316 */       double d = calculatePistonMovementFactor(Direction.Axis.Z, movement.z);
/* 1317 */       return (Math.abs(d) <= 9.999999747378752E-6D) ? Vec3d.ZERO : new Vec3d(0.0D, 0.0D, d);
/*      */     } 
/* 1319 */     return Vec3d.ZERO;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private double calculatePistonMovementFactor(Direction.Axis axis, double offsetFactor) {
/* 1325 */     int i = axis.ordinal();
/* 1326 */     double d = MathHelper.clamp(offsetFactor + this.pistonMovementDelta[i], -0.51D, 0.51D);
/* 1327 */     offsetFactor = d - this.pistonMovementDelta[i];
/* 1328 */     this.pistonMovementDelta[i] = d;
/* 1329 */     return offsetFactor;
/*      */   }
/*      */   
/*      */   private Vec3d adjustMovementForCollisions(Vec3d movement) {
/* 1333 */     Box box = getBoundingBox();
/* 1334 */     List<VoxelShape> list = getWorld().getEntityCollisions(this, box.stretch(movement));
/* 1335 */     Vec3d vec3d = (movement.lengthSquared() == 0.0D) ? movement : adjustMovementForCollisions(this, movement, box, getWorld(), list);
/* 1336 */     boolean bl = (movement.x != vec3d.x);
/* 1337 */     boolean bl2 = (movement.y != vec3d.y);
/* 1338 */     boolean bl3 = (movement.z != vec3d.z);
/* 1339 */     boolean bl4 = (bl2 && movement.y < 0.0D);
/* 1340 */     if (getStepHeight() > 0.0F && (bl4 || isOnGround()) && (bl || bl3)) {
/* 1341 */       Box box2 = bl4 ? box.offset(0.0D, vec3d.y, 0.0D) : box;
/* 1342 */       Box box3 = box2.stretch(movement.x, getStepHeight(), movement.z);
/* 1343 */       if (!bl4) {
/* 1344 */         box3 = box3.stretch(0.0D, -9.999999747378752E-6D, 0.0D);
/*      */       }
/*      */       
/* 1347 */       List<VoxelShape> list2 = findCollisionsForMovement(this, this.world, list, box3);
/* 1348 */       float f = (float)vec3d.y;
/* 1349 */       float[] fs = collectStepHeights(box2, list2, getStepHeight(), f);
/*      */       
/* 1351 */       for (float g : fs) {
/* 1352 */         Vec3d vec3d2 = adjustMovementForCollisions(new Vec3d(movement.x, g, movement.z), box2, list2);
/* 1353 */         if (vec3d2.horizontalLengthSquared() > vec3d.horizontalLengthSquared()) {
/* 1354 */           double d = box.minY - box2.minY;
/* 1355 */           return vec3d2.subtract(0.0D, d, 0.0D);
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/* 1360 */     return vec3d;
/*      */   }
/*      */   
/*      */   private static float[] collectStepHeights(Box collisionBox, List<VoxelShape> collisions, float f, float stepHeight) {
/* 1364 */     FloatArraySet floatArraySet = new FloatArraySet(4);
/*      */     
/* 1366 */     for (VoxelShape voxelShape : collisions) {
/* 1367 */       DoubleList doubleList; DoubleListIterator<Double> doubleListIterator; for (doubleList = voxelShape.getPointPositions(Direction.Axis.Y), doubleListIterator = doubleList.iterator(); doubleListIterator.hasNext(); ) { double d = ((Double)doubleListIterator.next()).doubleValue();
/* 1368 */         float g = (float)(d - collisionBox.minY);
/* 1369 */         if (g < 0.0F || g == stepHeight)
/* 1370 */           continue;  if (g > f) {
/*      */           break;
/*      */         }
/*      */         
/* 1374 */         floatArraySet.add(g); }
/*      */     
/*      */     } 
/*      */ 
/*      */     
/* 1379 */     float[] fs = floatArraySet.toFloatArray();
/* 1380 */     FloatArrays.unstableSort(fs);
/* 1381 */     return fs;
/*      */   }
/*      */   
/*      */   public static Vec3d adjustMovementForCollisions(@Nullable Entity entity, Vec3d movement, Box entityBoundingBox, World world, List<VoxelShape> collisions) {
/* 1385 */     List<VoxelShape> list = findCollisionsForMovement(entity, world, collisions, entityBoundingBox.stretch(movement));
/* 1386 */     return adjustMovementForCollisions(movement, entityBoundingBox, list);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private static List<VoxelShape> findCollisionsForMovement(@Nullable Entity entity, World world, List<VoxelShape> regularCollisions, Box movingEntityBoundingBox) {
/* 1392 */     ImmutableList.Builder<VoxelShape> builder = ImmutableList.builderWithExpectedSize(regularCollisions.size() + 1);
/* 1393 */     if (!regularCollisions.isEmpty()) {
/* 1394 */       builder.addAll(regularCollisions);
/*      */     }
/*      */     
/* 1397 */     WorldBorder worldBorder = world.getWorldBorder();
/* 1398 */     boolean bl = (entity != null && worldBorder.canCollide(entity, movingEntityBoundingBox));
/* 1399 */     if (bl) {
/* 1400 */       builder.add(worldBorder.asVoxelShape());
/*      */     }
/*      */     
/* 1403 */     builder.addAll(world.getBlockCollisions(entity, movingEntityBoundingBox));
/* 1404 */     return (List<VoxelShape>)builder.build();
/*      */   }
/*      */   
/*      */   private static Vec3d adjustMovementForCollisions(Vec3d movement, Box entityBoundingBox, List<VoxelShape> collisions) {
/* 1408 */     if (collisions.isEmpty()) {
/* 1409 */       return movement;
/*      */     }
/* 1411 */     Vec3d vec3d = Vec3d.ZERO;
/*      */     
/* 1413 */     for (Direction.Axis axis : getAxisCheckOrder(movement)) {
/* 1414 */       double d = movement.getComponentAlongAxis(axis);
/* 1415 */       if (d == 0.0D)
/* 1416 */         continue;  double e = VoxelShapes.calculateMaxOffset(axis, entityBoundingBox.offset(vec3d), collisions, d);
/* 1417 */       vec3d = vec3d.withAxis(axis, e);
/*      */     } 
/*      */ 
/*      */     
/* 1421 */     return vec3d;
/*      */   }
/*      */ 
/*      */   
/*      */   private static Iterable<Direction.Axis> getAxisCheckOrder(Vec3d movement) {
/* 1426 */     return (Iterable<Direction.Axis>)((Math.abs(movement.x) < Math.abs(movement.z)) ? Z_THEN_X : X_THEN_Z);
/*      */   }
/*      */   
/*      */   protected float calculateNextStepSoundDistance() {
/* 1430 */     return ((int)this.distanceTraveled + 1);
/*      */   }
/*      */   
/*      */   protected SoundEvent getSwimSound() {
/* 1434 */     return SoundEvents.ENTITY_GENERIC_SWIM;
/*      */   }
/*      */   
/*      */   protected SoundEvent getSplashSound() {
/* 1438 */     return SoundEvents.ENTITY_GENERIC_SPLASH;
/*      */   }
/*      */   
/*      */   protected SoundEvent getHighSpeedSplashSound() {
/* 1442 */     return SoundEvents.ENTITY_GENERIC_SPLASH;
/*      */   }
/*      */   
/*      */   private void checkBlockCollisions(List<QueuedCollisionCheck> queuedCollisionChecks, EntityCollisionHandler.Impl collisionHandler) {
/* 1446 */     if (!shouldTickBlockCollision())
/* 1447 */       return;  LongSet longSet = this.collidedBlockPositions;
/*      */     
/* 1449 */     for (QueuedCollisionCheck queuedCollisionCheck : queuedCollisionChecks) {
/* 1450 */       Vec3d vec3d = queuedCollisionCheck.from;
/* 1451 */       Vec3d vec3d2 = queuedCollisionCheck.to().subtract(queuedCollisionCheck.from());
/* 1452 */       if (queuedCollisionCheck.axisIndependant && vec3d2.lengthSquared() > 0.0D) {
/* 1453 */         for (Direction.Axis axis : getAxisCheckOrder(vec3d2)) {
/* 1454 */           double d = vec3d2.getComponentAlongAxis(axis);
/* 1455 */           if (d != 0.0D) {
/* 1456 */             Vec3d vec3d3 = vec3d.offset(axis.getPositiveDirection(), d);
/* 1457 */             checkBlockCollision(vec3d, vec3d3, collisionHandler, longSet);
/* 1458 */             vec3d = vec3d3;
/*      */           } 
/*      */         }  continue;
/*      */       } 
/* 1462 */       checkBlockCollision(queuedCollisionCheck.from(), queuedCollisionCheck.to(), collisionHandler, longSet);
/*      */     } 
/*      */ 
/*      */     
/* 1466 */     longSet.clear();
/*      */   }
/*      */ 
/*      */   
/*      */   private void checkBlockCollision(Vec3d from, Vec3d to, EntityCollisionHandler.Impl collisionHandler, LongSet collidedBlockPositions) {
/* 1471 */     Box box = calculateDefaultBoundingBox(to).contract(9.999999747378752E-6D);
/* 1472 */     BlockView.collectCollisionsBetween(from, to, box, (pos, version) -> {
/*      */           if (!isAlive()) {
/*      */             return false;
/*      */           }
/*      */           BlockState blockState = getWorld().getBlockState(pos);
/*      */           if (blockState.isAir()) {
/*      */             afterCollisionCheck(pos, false, false);
/*      */             return true;
/*      */           } 
/*      */           if (!longSet.add(pos.asLong()))
/*      */             return true; 
/*      */           VoxelShape voxelShape = blockState.getInsideCollisionShape((BlockView)getWorld(), pos, this);
/* 1484 */           boolean bl = (voxelShape == VoxelShapes.fullCube() || collides(vec3d, vec3d2, voxelShape.offset(new Vec3d((Vec3i)pos)).getBoundingBoxes()));
/*      */           if (bl) {
/*      */             try {
/*      */               impl.updateIfNecessary(version);
/*      */               blockState.onEntityCollision(getWorld(), pos, this, impl);
/*      */               onBlockCollision(blockState);
/* 1490 */             } catch (Throwable throwable) {
/*      */               CrashReport crashReport = CrashReport.create(throwable, "Colliding entity with block");
/*      */               CrashReportSection crashReportSection = crashReport.addElement("Block being collided with");
/*      */               CrashReportSection.addBlockInfo(crashReportSection, (HeightLimitView)getWorld(), pos, blockState);
/*      */               CrashReportSection crashReportSection2 = crashReport.addElement("Entity being checked for collision");
/*      */               populateCrashReport(crashReportSection2);
/*      */               throw new CrashException(crashReport);
/*      */             } 
/*      */           }
/*      */           boolean bl2 = collidesWithFluid(blockState.getFluidState(), pos, vec3d, vec3d2);
/*      */           if (bl2) {
/*      */             impl.updateIfNecessary(version);
/*      */             blockState.getFluidState().onEntityCollision(getWorld(), pos, this, impl);
/*      */           } 
/*      */           afterCollisionCheck(pos, bl, bl2);
/*      */           return true;
/*      */         });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void afterCollisionCheck(BlockPos pos, boolean blockCollision, boolean fluidCollision) {}
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean collidesWithFluid(FluidState state, BlockPos fluidPos, Vec3d oldPos, Vec3d newPos) {
/* 1517 */     Box box = state.getCollisionBox((BlockView)getWorld(), fluidPos);
/* 1518 */     return (box != null && collides(oldPos, newPos, List.of(box)));
/*      */   }
/*      */   
/*      */   public boolean collides(Vec3d oldPos, Vec3d newPos, List<Box> boxes) {
/* 1522 */     Box box = calculateDefaultBoundingBox(oldPos);
/* 1523 */     Vec3d vec3d = newPos.subtract(oldPos);
/* 1524 */     return box.collides(vec3d, boxes);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void onBlockCollision(BlockState state) {}
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public BlockPos getWorldSpawnPos(ServerWorld world, BlockPos basePos) {
/* 1536 */     BlockPos blockPos = world.getSpawnPos();
/* 1537 */     Vec3d vec3d = blockPos.toCenterPos();
/* 1538 */     int i = world.getWorldChunk(blockPos).sampleHeightmap(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, blockPos.getX(), blockPos.getZ()) + 1;
/* 1539 */     return BlockPos.ofFloored(vec3d.x, i, vec3d.z);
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
/*      */   public void emitGameEvent(RegistryEntry<GameEvent> event, @Nullable Entity entity) {
/* 1553 */     getWorld().emitGameEvent(entity, event, this.pos);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void emitGameEvent(RegistryEntry<GameEvent> event) {
/* 1562 */     emitGameEvent(event, this);
/*      */   }
/*      */   
/*      */   private void playStepSounds(BlockPos pos, BlockState state) {
/* 1566 */     playStepSound(pos, state);
/* 1567 */     if (shouldPlayAmethystChimeSound(state)) {
/* 1568 */       playAmethystChimeSound();
/*      */     }
/*      */   }
/*      */   
/*      */   protected void playSwimSound() {
/* 1573 */     Entity entity = Objects.<Entity>requireNonNullElse(getControllingPassenger(), this);
/* 1574 */     float f = (entity == this) ? 0.35F : 0.4F;
/* 1575 */     Vec3d vec3d = entity.getVelocity();
/* 1576 */     float g = Math.min(1.0F, (float)Math.sqrt(vec3d.x * vec3d.x * 0.20000000298023224D + vec3d.y * vec3d.y + vec3d.z * vec3d.z * 0.20000000298023224D) * f);
/* 1577 */     playSwimSound(g);
/*      */   }
/*      */   
/*      */   protected BlockPos getStepSoundPos(BlockPos pos) {
/* 1581 */     BlockPos blockPos = pos.up();
/* 1582 */     BlockState blockState = getWorld().getBlockState(blockPos);
/* 1583 */     return (blockState.isIn(BlockTags.INSIDE_STEP_SOUND_BLOCKS) || blockState.isIn(BlockTags.COMBINATION_STEP_SOUND_BLOCKS)) ? blockPos : pos;
/*      */   }
/*      */   
/*      */   protected void playCombinationStepSounds(BlockState primaryState, BlockState secondaryState) {
/* 1587 */     BlockSoundGroup blockSoundGroup = primaryState.getSoundGroup();
/* 1588 */     playSound(blockSoundGroup.getStepSound(), blockSoundGroup.getVolume() * 0.15F, blockSoundGroup.getPitch());
/* 1589 */     playSecondaryStepSound(secondaryState);
/*      */   }
/*      */   
/*      */   protected void playSecondaryStepSound(BlockState state) {
/* 1593 */     BlockSoundGroup blockSoundGroup = state.getSoundGroup();
/* 1594 */     playSound(blockSoundGroup.getStepSound(), blockSoundGroup.getVolume() * 0.05F, blockSoundGroup.getPitch() * 0.8F);
/*      */   }
/*      */   
/*      */   protected void playStepSound(BlockPos pos, BlockState state) {
/* 1598 */     BlockSoundGroup blockSoundGroup = state.getSoundGroup();
/* 1599 */     playSound(blockSoundGroup.getStepSound(), blockSoundGroup.getVolume() * 0.15F, blockSoundGroup.getPitch());
/*      */   }
/*      */   
/*      */   private boolean shouldPlayAmethystChimeSound(BlockState state) {
/* 1603 */     return (state.isIn(BlockTags.CRYSTAL_SOUND_BLOCKS) && this.age >= this.lastChimeAge + 20);
/*      */   }
/*      */   
/*      */   private void playAmethystChimeSound() {
/* 1607 */     this.lastChimeIntensity *= (float)Math.pow(0.997D, (this.age - this.lastChimeAge));
/* 1608 */     this.lastChimeIntensity = Math.min(1.0F, this.lastChimeIntensity + 0.07F);
/* 1609 */     float f = 0.5F + this.lastChimeIntensity * this.random.nextFloat() * 1.2F;
/* 1610 */     float g = 0.1F + this.lastChimeIntensity * 1.2F;
/* 1611 */     playSound(SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME, g, f);
/* 1612 */     this.lastChimeAge = this.age;
/*      */   }
/*      */   
/*      */   protected void playSwimSound(float volume) {
/* 1616 */     playSound(getSwimSound(), volume, 1.0F + (this.random.nextFloat() - this.random.nextFloat()) * 0.4F);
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
/*      */   protected void addFlapEffects() {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean isFlappingWings() {
/* 1639 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void playSound(SoundEvent sound, float volume, float pitch) {
/* 1647 */     if (!isSilent()) {
/* 1648 */       getWorld().playSound(null, getX(), getY(), getZ(), sound, getSoundCategory(), volume, pitch);
/*      */     }
/*      */   }
/*      */   
/*      */   public void playSoundIfNotSilent(SoundEvent event) {
/* 1653 */     if (!isSilent()) {
/* 1654 */       playSound(event, 1.0F, 1.0F);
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
/*      */   public boolean isSilent() {
/* 1667 */     return ((Boolean)this.dataTracker.get(SILENT)).booleanValue();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setSilent(boolean silent) {
/* 1676 */     this.dataTracker.set(SILENT, Boolean.valueOf(silent));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean hasNoGravity() {
/* 1686 */     return ((Boolean)this.dataTracker.get(NO_GRAVITY)).booleanValue();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setNoGravity(boolean noGravity) {
/* 1696 */     this.dataTracker.set(NO_GRAVITY, Boolean.valueOf(noGravity));
/*      */   }
/*      */   
/*      */   protected double getGravity() {
/* 1700 */     return 0.0D;
/*      */   }
/*      */   
/*      */   public final double getFinalGravity() {
/* 1704 */     return hasNoGravity() ? 0.0D : getGravity();
/*      */   }
/*      */   
/*      */   protected void applyGravity() {
/* 1708 */     double d = getFinalGravity();
/* 1709 */     if (d != 0.0D) {
/* 1710 */       setVelocity(getVelocity().add(0.0D, -d, 0.0D));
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
/*      */   protected MoveEffect getMoveEffect() {
/* 1723 */     return MoveEffect.ALL;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean occludeVibrationSignals() {
/* 1733 */     return false;
/*      */   }
/*      */   
/*      */   public final void handleFall(double xDifference, double yDifference, double zDifference, boolean onGround) {
/* 1737 */     if (isRegionUnloaded())
/* 1738 */       return;  updateSupportingBlockPos(onGround, new Vec3d(xDifference, yDifference, zDifference));
/* 1739 */     BlockPos blockPos = getLandingPos();
/* 1740 */     BlockState blockState = getWorld().getBlockState(blockPos);
/* 1741 */     fall(yDifference, onGround, blockState, blockPos);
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
/*      */   protected void fall(double heightDifference, boolean onGround, BlockState state, BlockPos landedPosition) {
/* 1754 */     if (!isTouchingWater() && heightDifference < 0.0D) {
/* 1755 */       this.fallDistance -= (float)heightDifference;
/*      */     }
/*      */     
/* 1758 */     if (onGround) {
/* 1759 */       if (this.fallDistance > 0.0D) {
/* 1760 */         state.getBlock().onLandedUpon(getWorld(), state, landedPosition, this, this.fallDistance);
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 1765 */         getWorld().emitGameEvent((RegistryEntry)GameEvent.HIT_GROUND, this.pos, GameEvent.Emitter.of(this, this.supportingBlockPos.<BlockState>map(pos -> getWorld().getBlockState(pos)).orElse(state)));
/*      */       } 
/*      */ 
/*      */       
/* 1769 */       onLanding();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isFireImmune() {
/* 1780 */     return getType().isFireImmune();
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
/*      */   public boolean handleFallDamage(double fallDistance, float damagePerDistance, DamageSource damageSource) {
/* 1795 */     if (this.type.isIn(EntityTypeTags.FALL_DAMAGE_IMMUNE)) {
/* 1796 */       return false;
/*      */     }
/* 1798 */     handleFallDamageForPassengers(fallDistance, damagePerDistance, damageSource);
/* 1799 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void handleFallDamageForPassengers(double fallDistance, float damagePerDistance, DamageSource damageSource) {
/* 1804 */     if (hasPassengers()) {
/* 1805 */       for (Entity entity : getPassengerList()) {
/* 1806 */         entity.handleFallDamage(fallDistance, damagePerDistance, damageSource);
/*      */       }
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isTouchingWater() {
/* 1815 */     return this.touchingWater;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   boolean isBeingRainedOn() {
/* 1822 */     BlockPos blockPos = getBlockPos();
/* 1823 */     return (getWorld().hasRain(blockPos) || getWorld().hasRain(BlockPos.ofFloored(blockPos.getX(), (getBoundingBox()).maxY, blockPos.getZ())));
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
/*      */   public boolean isTouchingWaterOrRain() {
/* 1835 */     return (isTouchingWater() || isBeingRainedOn());
/*      */   }
/*      */   
/*      */   public boolean isInFluid() {
/* 1839 */     return (isTouchingWater() || isInLava());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isSubmergedInWater() {
/* 1846 */     return (this.submergedInWater && isTouchingWater());
/*      */   }
/*      */   
/*      */   public boolean isAtCloudHeight() {
/* 1850 */     Optional<Integer> optional = this.world.getDimension().cloudHeight();
/* 1851 */     if (optional.isEmpty()) {
/* 1852 */       return false;
/*      */     }
/* 1854 */     int i = ((Integer)optional.get()).intValue();
/* 1855 */     if (getY() + getHeight() < i) {
/* 1856 */       return false;
/*      */     }
/* 1858 */     int j = i + 4;
/* 1859 */     return (getY() <= j);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateSwimming() {
/* 1865 */     if (isSwimming()) {
/* 1866 */       setSwimming((isSprinting() && isTouchingWater() && !hasVehicle()));
/*      */     } else {
/* 1868 */       setSwimming((isSprinting() && isSubmergedInWater() && !hasVehicle() && getWorld().getFluidState(this.blockPos).isIn(FluidTags.WATER)));
/*      */     } 
/*      */   }
/*      */   
/*      */   protected boolean updateWaterState() {
/* 1873 */     this.fluidHeight.clear();
/* 1874 */     checkWaterState();
/* 1875 */     double d = getWorld().getDimension().ultrawarm() ? 0.007D : 0.0023333333333333335D;
/* 1876 */     boolean bl = updateMovementInFluid(FluidTags.LAVA, d);
/* 1877 */     return (isTouchingWater() || bl);
/*      */   }
/*      */   
/*      */   void checkWaterState() {
/* 1881 */     Entity entity = getVehicle(); if (entity instanceof AbstractBoatEntity) { AbstractBoatEntity abstractBoatEntity = (AbstractBoatEntity)entity; if (!abstractBoatEntity.isSubmergedInWater())
/* 1882 */       { this.touchingWater = false; return; }  }
/* 1883 */      if (updateMovementInFluid(FluidTags.WATER, 0.014D)) {
/* 1884 */       if (!this.touchingWater && !this.firstUpdate) {
/* 1885 */         onSwimmingStart();
/*      */       }
/*      */       
/* 1888 */       onLanding();
/* 1889 */       this.touchingWater = true;
/*      */     } else {
/* 1891 */       this.touchingWater = false;
/*      */     } 
/*      */   }
/*      */   
/*      */   private void updateSubmergedInWaterState() {
/* 1896 */     this.submergedInWater = isSubmergedIn(FluidTags.WATER);
/* 1897 */     this.submergedFluidTag.clear();
/* 1898 */     double d = getEyeY();
/*      */     
/* 1900 */     Entity entity = getVehicle(); if (entity instanceof AbstractBoatEntity) { AbstractBoatEntity abstractBoatEntity = (AbstractBoatEntity)entity;
/* 1901 */       if (!abstractBoatEntity.isSubmergedInWater() && (abstractBoatEntity.getBoundingBox()).maxY >= d && (abstractBoatEntity.getBoundingBox()).minY <= d) {
/*      */         return;
/*      */       } }
/*      */     
/* 1905 */     BlockPos blockPos = BlockPos.ofFloored(getX(), d, getZ());
/* 1906 */     FluidState fluidState = getWorld().getFluidState(blockPos);
/* 1907 */     double e = (blockPos.getY() + fluidState.getHeight((BlockView)getWorld(), blockPos));
/* 1908 */     if (e > d) {
/* 1909 */       Objects.requireNonNull(this.submergedFluidTag); fluidState.streamTags().forEach(this.submergedFluidTag::add);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   protected void onSwimmingStart() {
/* 1915 */     Entity entity = Objects.<Entity>requireNonNullElse(getControllingPassenger(), this);
/* 1916 */     float f = (entity == this) ? 0.2F : 0.9F;
/* 1917 */     Vec3d vec3d = entity.getVelocity();
/* 1918 */     float g = Math.min(1.0F, (float)Math.sqrt(vec3d.x * vec3d.x * 0.20000000298023224D + vec3d.y * vec3d.y + vec3d.z * vec3d.z * 0.20000000298023224D) * f);
/* 1919 */     if (g < 0.25F) {
/* 1920 */       playSound(getSplashSound(), g, 1.0F + (this.random.nextFloat() - this.random.nextFloat()) * 0.4F);
/*      */     } else {
/* 1922 */       playSound(getHighSpeedSplashSound(), g, 1.0F + (this.random.nextFloat() - this.random.nextFloat()) * 0.4F);
/*      */     } 
/*      */     
/* 1925 */     float h = MathHelper.floor(getY());
/*      */     int i;
/* 1927 */     for (i = 0; i < 1.0F + this.dimensions.width() * 20.0F; i++) {
/* 1928 */       double d = (this.random.nextDouble() * 2.0D - 1.0D) * this.dimensions.width();
/* 1929 */       double e = (this.random.nextDouble() * 2.0D - 1.0D) * this.dimensions.width();
/* 1930 */       getWorld().addParticleClient((ParticleEffect)ParticleTypes.BUBBLE, getX() + d, (h + 1.0F), getZ() + e, vec3d.x, vec3d.y - this.random.nextDouble() * 0.20000000298023224D, vec3d.z);
/*      */     } 
/*      */ 
/*      */     
/* 1934 */     for (i = 0; i < 1.0F + this.dimensions.width() * 20.0F; i++) {
/* 1935 */       double d = (this.random.nextDouble() * 2.0D - 1.0D) * this.dimensions.width();
/* 1936 */       double e = (this.random.nextDouble() * 2.0D - 1.0D) * this.dimensions.width();
/* 1937 */       getWorld().addParticleClient((ParticleEffect)ParticleTypes.SPLASH, getX() + d, (h + 1.0F), getZ() + e, vec3d.x, vec3d.y, vec3d.z);
/*      */     } 
/*      */     
/* 1940 */     emitGameEvent((RegistryEntry<GameEvent>)GameEvent.SPLASH);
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
/*      */   @Deprecated
/*      */   protected BlockState getLandingBlockState() {
/* 1954 */     return getWorld().getBlockState(getLandingPos());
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
/*      */   public BlockState getSteppingBlockState() {
/* 1967 */     return getWorld().getBlockState(getSteppingPos());
/*      */   }
/*      */   
/*      */   public boolean shouldSpawnSprintingParticles() {
/* 1971 */     return (isSprinting() && !isTouchingWater() && !isSpectator() && !isInSneakingPose() && !isInLava() && isAlive());
/*      */   }
/*      */   
/*      */   protected void spawnSprintingParticles() {
/* 1975 */     BlockPos blockPos = getLandingPos();
/* 1976 */     BlockState blockState = getWorld().getBlockState(blockPos);
/* 1977 */     if (blockState.getRenderType() != BlockRenderType.INVISIBLE) {
/* 1978 */       Vec3d vec3d = getVelocity();
/* 1979 */       BlockPos blockPos2 = getBlockPos();
/* 1980 */       double d = getX() + (this.random.nextDouble() - 0.5D) * this.dimensions.width();
/* 1981 */       double e = getZ() + (this.random.nextDouble() - 0.5D) * this.dimensions.width();
/* 1982 */       if (blockPos2.getX() != blockPos.getX()) {
/* 1983 */         d = MathHelper.clamp(d, blockPos.getX(), blockPos.getX() + 1.0D);
/*      */       }
/*      */       
/* 1986 */       if (blockPos2.getZ() != blockPos.getZ()) {
/* 1987 */         e = MathHelper.clamp(e, blockPos.getZ(), blockPos.getZ() + 1.0D);
/*      */       }
/*      */       
/* 1990 */       getWorld().addParticleClient((ParticleEffect)new BlockStateParticleEffect(ParticleTypes.BLOCK, blockState), d, getY() + 0.1D, e, vec3d.x * -4.0D, 1.5D, vec3d.z * -4.0D);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isSubmergedIn(TagKey<Fluid> fluidTag) {
/* 1999 */     return this.submergedFluidTag.contains(fluidTag);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isInLava() {
/* 2006 */     return (!this.firstUpdate && this.fluidHeight.getDouble(FluidTags.LAVA) > 0.0D);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void updateVelocity(float speed, Vec3d movementInput) {
/* 2017 */     Vec3d vec3d = movementInputToVelocity(movementInput, speed, getYaw());
/* 2018 */     setVelocity(getVelocity().add(vec3d));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected static Vec3d movementInputToVelocity(Vec3d movementInput, float speed, float yaw) {
/* 2026 */     double d = movementInput.lengthSquared();
/* 2027 */     if (d < 1.0E-7D) {
/* 2028 */       return Vec3d.ZERO;
/*      */     }
/* 2030 */     Vec3d vec3d = ((d > 1.0D) ? movementInput.normalize() : movementInput).multiply(speed);
/* 2031 */     float f = MathHelper.sin(yaw * 0.017453292F);
/* 2032 */     float g = MathHelper.cos(yaw * 0.017453292F);
/* 2033 */     return new Vec3d(vec3d.x * g - vec3d.z * f, vec3d.y, vec3d.z * g + vec3d.x * f);
/*      */   }
/*      */ 
/*      */   
/*      */   @Deprecated
/*      */   public float getBrightnessAtEyes() {
/* 2039 */     if (getWorld().isPosLoaded(getBlockX(), getBlockZ()))
/* 2040 */       return getWorld().getBrightness(BlockPos.ofFloored(getX(), getEyeY(), getZ())); 
/* 2041 */     return 0.0F;
/*      */   }
/*      */   
/*      */   public void updatePositionAndAngles(double x, double y, double z, float yaw, float pitch) {
/* 2045 */     updatePosition(x, y, z);
/* 2046 */     setAngles(yaw, pitch);
/*      */   }
/*      */   
/*      */   public void setAngles(float yaw, float pitch) {
/* 2050 */     setYaw(yaw % 360.0F);
/* 2051 */     setPitch(MathHelper.clamp(pitch, -90.0F, 90.0F) % 360.0F);
/* 2052 */     this.lastYaw = getYaw();
/* 2053 */     this.lastPitch = getPitch();
/*      */   }
/*      */   
/*      */   public void updatePosition(double x, double y, double z) {
/* 2057 */     double d = MathHelper.clamp(x, -3.0E7D, 3.0E7D);
/* 2058 */     double e = MathHelper.clamp(z, -3.0E7D, 3.0E7D);
/* 2059 */     this.lastX = d;
/* 2060 */     this.lastY = y;
/* 2061 */     this.lastZ = e;
/* 2062 */     setPosition(d, y, e);
/*      */   }
/*      */   
/*      */   public void refreshPositionAfterTeleport(Vec3d pos) {
/* 2066 */     refreshPositionAfterTeleport(pos.x, pos.y, pos.z);
/*      */   }
/*      */   
/*      */   public void refreshPositionAfterTeleport(double x, double y, double z) {
/* 2070 */     refreshPositionAndAngles(x, y, z, getYaw(), getPitch());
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
/*      */   public void refreshPositionAndAngles(BlockPos pos, float yaw, float pitch) {
/* 2082 */     refreshPositionAndAngles(pos.toBottomCenterPos(), yaw, pitch);
/*      */   }
/*      */   
/*      */   public void refreshPositionAndAngles(Vec3d pos, float yaw, float pitch) {
/* 2086 */     refreshPositionAndAngles(pos.x, pos.y, pos.z, yaw, pitch);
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
/*      */   public void refreshPositionAndAngles(double x, double y, double z, float yaw, float pitch) {
/* 2098 */     setPos(x, y, z);
/* 2099 */     setYaw(yaw);
/* 2100 */     setPitch(pitch);
/* 2101 */     resetPosition();
/* 2102 */     refreshPosition();
/*      */   }
/*      */   
/*      */   public final void resetPosition() {
/* 2106 */     updateLastPosition();
/* 2107 */     updateLastAngles();
/*      */   }
/*      */   
/*      */   public final void setLastPositionAndAngles(Vec3d pos, float yaw, float pitch) {
/* 2111 */     setLastPosition(pos);
/* 2112 */     setLastAngles(yaw, pitch);
/*      */   }
/*      */   
/*      */   protected void updateLastPosition() {
/* 2116 */     setLastPosition(this.pos);
/*      */   }
/*      */   
/*      */   public void updateLastAngles() {
/* 2120 */     setLastAngles(getYaw(), getPitch());
/*      */   }
/*      */   
/*      */   private void setLastPosition(Vec3d pos) {
/* 2124 */     this.lastX = this.lastRenderX = pos.x;
/* 2125 */     this.lastY = this.lastRenderY = pos.y;
/* 2126 */     this.lastZ = this.lastRenderZ = pos.z;
/*      */   }
/*      */   
/*      */   private void setLastAngles(float lastYaw, float lastPitch) {
/* 2130 */     this.lastYaw = lastYaw;
/* 2131 */     this.lastPitch = lastPitch;
/*      */   }
/*      */   
/*      */   public final Vec3d getLastRenderPos() {
/* 2135 */     return new Vec3d(this.lastRenderX, this.lastRenderY, this.lastRenderZ);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float distanceTo(Entity entity) {
/* 2142 */     float f = (float)(getX() - entity.getX());
/* 2143 */     float g = (float)(getY() - entity.getY());
/* 2144 */     float h = (float)(getZ() - entity.getZ());
/* 2145 */     return MathHelper.sqrt(f * f + g * g + h * h);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public double squaredDistanceTo(double x, double y, double z) {
/* 2152 */     double d = getX() - x;
/* 2153 */     double e = getY() - y;
/* 2154 */     double f = getZ() - z;
/* 2155 */     return d * d + e * e + f * f;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public double squaredDistanceTo(Entity entity) {
/* 2162 */     return squaredDistanceTo(entity.getPos());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public double squaredDistanceTo(Vec3d vector) {
/* 2169 */     double d = getX() - vector.x;
/* 2170 */     double e = getY() - vector.y;
/* 2171 */     double f = getZ() - vector.z;
/* 2172 */     return d * d + e * e + f * f;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void onPlayerCollision(PlayerEntity player) {}
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void pushAwayFrom(Entity entity) {
/* 2185 */     if (isConnectedThroughVehicle(entity))
/* 2186 */       return;  if (entity.noClip || this.noClip)
/* 2187 */       return;  double d = entity.getX() - getX();
/* 2188 */     double e = entity.getZ() - getZ();
/* 2189 */     double f = MathHelper.absMax(d, e);
/* 2190 */     if (f >= 0.009999999776482582D) {
/* 2191 */       f = Math.sqrt(f);
/* 2192 */       d /= f;
/* 2193 */       e /= f;
/* 2194 */       double g = 1.0D / f;
/* 2195 */       if (g > 1.0D) {
/* 2196 */         g = 1.0D;
/*      */       }
/*      */       
/* 2199 */       d *= g;
/* 2200 */       e *= g;
/* 2201 */       d *= 0.05000000074505806D;
/* 2202 */       e *= 0.05000000074505806D;
/* 2203 */       if (!hasPassengers() && isPushable()) {
/* 2204 */         addVelocity(-d, 0.0D, -e);
/*      */       }
/*      */       
/* 2207 */       if (!entity.hasPassengers() && entity.isPushable()) {
/* 2208 */         entity.addVelocity(d, 0.0D, e);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void addVelocity(Vec3d velocity) {
/* 2216 */     addVelocity(velocity.x, velocity.y, velocity.z);
/*      */   }
/*      */   
/*      */   public void addVelocity(double deltaX, double deltaY, double deltaZ) {
/* 2220 */     setVelocity(getVelocity().add(deltaX, deltaY, deltaZ));
/* 2221 */     this.velocityDirty = true;
/*      */   }
/*      */   
/*      */   protected void scheduleVelocityUpdate() {
/* 2225 */     this.velocityModified = true;
/*      */   }
/*      */   
/*      */   @Deprecated
/*      */   public final void serverDamage(DamageSource source, float amount) {
/* 2230 */     World world = this.world; if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 2231 */       damage(serverWorld, source, amount); }
/*      */   
/*      */   }
/*      */   
/*      */   @Deprecated
/*      */   public final boolean sidedDamage(DamageSource source, float amount) {
/* 2237 */     World world = this.world; if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; return damage(serverWorld, source, amount); }  return clientDamage(source);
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
/*      */   public boolean clientDamage(DamageSource source) {
/* 2264 */     return false;
/*      */   }
/*      */   
/*      */   public final Vec3d getRotationVec(float tickProgress) {
/* 2268 */     return getRotationVector(getPitch(tickProgress), getYaw(tickProgress));
/*      */   }
/*      */   
/*      */   public Direction getFacing() {
/* 2272 */     return Direction.getFacing(getRotationVec(1.0F));
/*      */   }
/*      */   
/*      */   public float getPitch(float tickProgress) {
/* 2276 */     return getLerpedPitch(tickProgress);
/*      */   }
/*      */   
/*      */   public float getYaw(float tickProgress) {
/* 2280 */     return getLerpedYaw(tickProgress);
/*      */   }
/*      */   
/*      */   public float getLerpedPitch(float tickProgress) {
/* 2284 */     return (tickProgress == 1.0F) ? getPitch() : MathHelper.lerp(tickProgress, this.lastPitch, getPitch());
/*      */   }
/*      */   
/*      */   public float getLerpedYaw(float tickProgress) {
/* 2288 */     return (tickProgress == 1.0F) ? getYaw() : MathHelper.lerpAngleDegrees(tickProgress, this.lastYaw, getYaw());
/*      */   }
/*      */   
/*      */   public final Vec3d getRotationVector(float pitch, float yaw) {
/* 2292 */     float f = pitch * 0.017453292F;
/* 2293 */     float g = -yaw * 0.017453292F;
/* 2294 */     float h = MathHelper.cos(g);
/* 2295 */     float i = MathHelper.sin(g);
/* 2296 */     float j = MathHelper.cos(f);
/* 2297 */     float k = MathHelper.sin(f);
/* 2298 */     return new Vec3d((i * j), -k, (h * j));
/*      */   }
/*      */   
/*      */   public final Vec3d getOppositeRotationVector(float tickProgress) {
/* 2302 */     return getOppositeRotationVector(getPitch(tickProgress), getYaw(tickProgress));
/*      */   }
/*      */   
/*      */   protected final Vec3d getOppositeRotationVector(float pitch, float yaw) {
/* 2306 */     return getRotationVector(pitch - 90.0F, yaw);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final Vec3d getEyePos() {
/* 2315 */     return new Vec3d(getX(), getEyeY(), getZ());
/*      */   }
/*      */   
/*      */   public final Vec3d getCameraPosVec(float tickProgress) {
/* 2319 */     double d = MathHelper.lerp(tickProgress, this.lastX, getX());
/* 2320 */     double e = MathHelper.lerp(tickProgress, this.lastY, getY()) + getStandingEyeHeight();
/* 2321 */     double f = MathHelper.lerp(tickProgress, this.lastZ, getZ());
/* 2322 */     return new Vec3d(d, e, f);
/*      */   }
/*      */   
/*      */   public Vec3d getClientCameraPosVec(float tickProgress) {
/* 2326 */     return getCameraPosVec(tickProgress);
/*      */   }
/*      */   
/*      */   public final Vec3d getLerpedPos(float deltaTicks) {
/* 2330 */     double d = MathHelper.lerp(deltaTicks, this.lastX, getX());
/* 2331 */     double e = MathHelper.lerp(deltaTicks, this.lastY, getY());
/* 2332 */     double f = MathHelper.lerp(deltaTicks, this.lastZ, getZ());
/* 2333 */     return new Vec3d(d, e, f);
/*      */   }
/*      */   
/*      */   public HitResult raycast(double maxDistance, float tickProgress, boolean includeFluids) {
/* 2337 */     Vec3d vec3d = getCameraPosVec(tickProgress);
/* 2338 */     Vec3d vec3d2 = getRotationVec(tickProgress);
/* 2339 */     Vec3d vec3d3 = vec3d.add(vec3d2.x * maxDistance, vec3d2.y * maxDistance, vec3d2.z * maxDistance);
/* 2340 */     return (HitResult)getWorld().raycast(new RaycastContext(vec3d, vec3d3, RaycastContext.ShapeType.OUTLINE, includeFluids ? RaycastContext.FluidHandling.ANY : RaycastContext.FluidHandling.NONE, this));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean canBeHitByProjectile() {
/* 2349 */     return (isAlive() && canHit());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean canHit() {
/* 2357 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isPushable() {
/* 2364 */     return false;
/*      */   }
/*      */   
/*      */   public void updateKilledAdvancementCriterion(Entity entityKilled, DamageSource damageSource) {
/* 2368 */     if (entityKilled instanceof ServerPlayerEntity) {
/* 2369 */       Criteria.ENTITY_KILLED_PLAYER.trigger((ServerPlayerEntity)entityKilled, this, damageSource);
/*      */     }
/*      */   }
/*      */   
/*      */   public boolean shouldRender(double cameraX, double cameraY, double cameraZ) {
/* 2374 */     double d = getX() - cameraX;
/* 2375 */     double e = getY() - cameraY;
/* 2376 */     double f = getZ() - cameraZ;
/* 2377 */     double g = d * d + e * e + f * f;
/* 2378 */     return shouldRender(g);
/*      */   }
/*      */   
/*      */   public boolean shouldRender(double distance) {
/* 2382 */     double d = getBoundingBox().getAverageSideLength();
/* 2383 */     if (Double.isNaN(d)) {
/* 2384 */       d = 1.0D;
/*      */     }
/*      */     
/* 2387 */     d *= 64.0D * renderDistanceMultiplier;
/* 2388 */     return (distance < d * d);
/*      */   }
/*      */   
/*      */   public boolean saveSelfData(WriteView view) {
/* 2392 */     if (this.removalReason != null && !this.removalReason.shouldSave()) {
/* 2393 */       return false;
/*      */     }
/* 2395 */     String string = getSavedEntityId();
/* 2396 */     if (string == null) {
/* 2397 */       return false;
/*      */     }
/* 2399 */     view.putString("id", string);
/* 2400 */     writeData(view);
/* 2401 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean saveData(WriteView view) {
/* 2407 */     return hasVehicle() ? false : saveSelfData(view);
/*      */   }
/*      */   
/*      */   public void writeData(WriteView view) {
/*      */     try {
/* 2412 */       if (this.vehicle != null) {
/* 2413 */         view.put("Pos", Vec3d.CODEC, new Vec3d(this.vehicle.getX(), getY(), this.vehicle.getZ()));
/*      */       } else {
/* 2415 */         view.put("Pos", Vec3d.CODEC, getPos());
/*      */       } 
/*      */       
/* 2418 */       view.put("Motion", Vec3d.CODEC, getVelocity());
/* 2419 */       view.put("Rotation", Vec2f.CODEC, new Vec2f(getYaw(), getPitch()));
/* 2420 */       view.putDouble("fall_distance", this.fallDistance);
/* 2421 */       view.putShort("Fire", (short)this.fireTicks);
/* 2422 */       view.putShort("Air", (short)getAir());
/* 2423 */       view.putBoolean("OnGround", isOnGround());
/* 2424 */       view.putBoolean("Invulnerable", this.invulnerable);
/* 2425 */       view.putInt("PortalCooldown", this.portalCooldown);
/* 2426 */       view.put("UUID", Uuids.INT_STREAM_CODEC, getUuid());
/* 2427 */       view.putNullable("CustomName", TextCodecs.CODEC, getCustomName());
/* 2428 */       if (isCustomNameVisible()) {
/* 2429 */         view.putBoolean("CustomNameVisible", isCustomNameVisible());
/*      */       }
/*      */       
/* 2432 */       if (isSilent()) {
/* 2433 */         view.putBoolean("Silent", isSilent());
/*      */       }
/*      */       
/* 2436 */       if (hasNoGravity()) {
/* 2437 */         view.putBoolean("NoGravity", hasNoGravity());
/*      */       }
/*      */       
/* 2440 */       if (this.glowing) {
/* 2441 */         view.putBoolean("Glowing", true);
/*      */       }
/*      */       
/* 2444 */       int i = getFrozenTicks();
/* 2445 */       if (i > 0) {
/* 2446 */         view.putInt("TicksFrozen", getFrozenTicks());
/*      */       }
/*      */       
/* 2449 */       if (this.hasVisualFire) {
/* 2450 */         view.putBoolean("HasVisualFire", this.hasVisualFire);
/*      */       }
/*      */       
/* 2453 */       if (!this.commandTags.isEmpty()) {
/* 2454 */         view.put("Tags", TAG_LIST_CODEC, List.copyOf(this.commandTags));
/*      */       }
/*      */       
/* 2457 */       if (!this.customData.isEmpty()) {
/* 2458 */         view.put("data", NbtComponent.CODEC, this.customData);
/*      */       }
/*      */       
/* 2461 */       writeCustomData(view);
/* 2462 */       if (hasPassengers()) {
/* 2463 */         WriteView.ListView listView = view.getList("Passengers");
/*      */         
/* 2465 */         for (Entity entity : getPassengerList()) {
/* 2466 */           WriteView writeView = listView.add();
/* 2467 */           if (!entity.saveSelfData(writeView)) {
/* 2468 */             listView.removeLast();
/*      */           }
/*      */         } 
/*      */         
/* 2472 */         if (listView.isEmpty()) {
/* 2473 */           view.remove("Passengers");
/*      */         }
/*      */       } 
/* 2476 */     } catch (Throwable throwable) {
/* 2477 */       CrashReport crashReport = CrashReport.create(throwable, "Saving entity NBT");
/* 2478 */       CrashReportSection crashReportSection = crashReport.addElement("Entity being saved");
/* 2479 */       populateCrashReport(crashReportSection);
/* 2480 */       throw new CrashException(crashReport);
/*      */     } 
/*      */   }
/*      */   
/*      */   public void readData(ReadView view) {
/*      */     try {
/* 2486 */       Vec3d vec3d = view.read("Pos", Vec3d.CODEC).orElse(Vec3d.ZERO);
/* 2487 */       Vec3d vec3d2 = view.read("Motion", Vec3d.CODEC).orElse(Vec3d.ZERO);
/* 2488 */       Vec2f vec2f = view.read("Rotation", Vec2f.CODEC).orElse(Vec2f.ZERO);
/* 2489 */       setVelocity((Math.abs(vec3d2.x) > 10.0D) ? 0.0D : vec3d2.x, (Math.abs(vec3d2.y) > 10.0D) ? 0.0D : vec3d2.y, (Math.abs(vec3d2.z) > 10.0D) ? 0.0D : vec3d2.z);
/* 2490 */       this.velocityDirty = true;
/* 2491 */       double d = 3.0000512E7D;
/* 2492 */       setPos(
/* 2493 */           MathHelper.clamp(vec3d.x, -3.0000512E7D, 3.0000512E7D), MathHelper.clamp(vec3d.y, -2.0E7D, 2.0E7D), MathHelper.clamp(vec3d.z, -3.0000512E7D, 3.0000512E7D));
/*      */       
/* 2495 */       setYaw(vec2f.x);
/* 2496 */       setPitch(vec2f.y);
/* 2497 */       resetPosition();
/* 2498 */       setHeadYaw(getYaw());
/* 2499 */       setBodyYaw(getYaw());
/* 2500 */       this.fallDistance = view.getDouble("fall_distance", 0.0D);
/* 2501 */       this.fireTicks = view.getShort("Fire", (short)0);
/* 2502 */       setAir(view.getInt("Air", getMaxAir()));
/* 2503 */       this.onGround = view.getBoolean("OnGround", false);
/* 2504 */       this.invulnerable = view.getBoolean("Invulnerable", false);
/* 2505 */       this.portalCooldown = view.getInt("PortalCooldown", 0);
/* 2506 */       view.read("UUID", Uuids.INT_STREAM_CODEC).ifPresent(uuid -> {
/*      */             this.uuid = uuid;
/*      */             this.uuidString = this.uuid.toString();
/*      */           });
/* 2510 */       if (!Double.isFinite(getX()) || !Double.isFinite(getY()) || !Double.isFinite(getZ()))
/* 2511 */         throw new IllegalStateException("Entity has invalid position"); 
/* 2512 */       if (!Double.isFinite(getYaw()) || !Double.isFinite(getPitch()))
/*      */       {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/* 2530 */         throw new IllegalStateException("Entity has invalid rotation"); }  refreshPosition(); setRotation(getYaw(), getPitch()); setCustomName(view.read("CustomName", TextCodecs.CODEC).orElse(null)); setCustomNameVisible(view.getBoolean("CustomNameVisible", false)); setSilent(view.getBoolean("Silent", false)); setNoGravity(view.getBoolean("NoGravity", false)); setGlowing(view.getBoolean("Glowing", false)); setFrozenTicks(view.getInt("TicksFrozen", 0)); this.hasVisualFire = view.getBoolean("HasVisualFire", false); this.customData = view.read("data", NbtComponent.CODEC).orElse(NbtComponent.DEFAULT); this.commandTags.clear(); Objects.requireNonNull(this.commandTags); view.read("Tags", TAG_LIST_CODEC).ifPresent(this.commandTags::addAll); readCustomData(view); if (shouldSetPositionOnLoad())
/*      */         refreshPosition(); 
/* 2532 */     } catch (Throwable throwable) {
/* 2533 */       CrashReport crashReport = CrashReport.create(throwable, "Loading entity NBT");
/* 2534 */       CrashReportSection crashReportSection = crashReport.addElement("Entity being loaded");
/* 2535 */       populateCrashReport(crashReportSection);
/* 2536 */       throw new CrashException(crashReport);
/*      */     } 
/*      */   }
/*      */   
/*      */   protected boolean shouldSetPositionOnLoad() {
/* 2541 */     return true;
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   protected final String getSavedEntityId() {
/* 2546 */     EntityType<?> entityType = getType();
/* 2547 */     Identifier identifier = EntityType.getId(entityType);
/* 2548 */     return (!entityType.isSaveable() || identifier == null) ? null : identifier.toString();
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
/*      */   @Nullable
/*      */   public ItemEntity dropItem(ServerWorld world, ItemConvertible item) {
/* 2566 */     return dropItem(world, item, 0);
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
/*      */   @Nullable
/*      */   public ItemEntity dropItem(ServerWorld world, ItemConvertible item, int offsetY) {
/* 2580 */     return dropStack(world, new ItemStack(item), offsetY);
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
/*      */   @Nullable
/*      */   public ItemEntity dropStack(ServerWorld world, ItemStack stack) {
/* 2595 */     return dropStack(world, stack, 0.0F);
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public ItemEntity dropStack(ServerWorld world, ItemStack stack, Vec3d offset) {
/* 2600 */     if (stack.isEmpty()) {
/* 2601 */       return null;
/*      */     }
/* 2603 */     ItemEntity itemEntity = new ItemEntity((World)world, getX() + offset.x, getY() + offset.y, getZ() + offset.z, stack);
/* 2604 */     itemEntity.setToDefaultPickupDelay();
/* 2605 */     world.spawnEntity(itemEntity);
/* 2606 */     return itemEntity;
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
/*      */   @Nullable
/*      */   public ItemEntity dropStack(ServerWorld world, ItemStack stack, float yOffset) {
/* 2622 */     return dropStack(world, stack, new Vec3d(0.0D, yOffset, 0.0D));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isAlive() {
/* 2632 */     return !isRemoved();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isInsideWall() {
/* 2643 */     if (this.noClip) {
/* 2644 */       return false;
/*      */     }
/* 2646 */     float f = this.dimensions.width() * 0.8F;
/* 2647 */     Box box = Box.of(getEyePos(), f, 1.0E-6D, f);
/* 2648 */     return BlockPos.stream(box)
/* 2649 */       .anyMatch(pos -> {
/*      */           BlockState blockState = getWorld().getBlockState(pos);
/*      */           
/* 2652 */           return (!blockState.isAir() && blockState.shouldSuffocate((BlockView)getWorld(), pos) && VoxelShapes.matchesAnywhere(blockState.getCollisionShape((BlockView)getWorld(), pos).offset((Vec3i)pos), VoxelShapes.cuboid(box), BooleanBiFunction.AND));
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ActionResult interact(PlayerEntity player, Hand hand) {
/*      */     // Byte code:
/*      */     //   0: aload_0
/*      */     //   1: invokevirtual getWorld : ()Lnet/minecraft/world/World;
/*      */     //   4: getfield isClient : Z
/*      */     //   7: ifne -> 195
/*      */     //   10: aload_1
/*      */     //   11: invokevirtual shouldCancelInteraction : ()Z
/*      */     //   14: ifeq -> 195
/*      */     //   17: aload_0
/*      */     //   18: astore #4
/*      */     //   20: aload #4
/*      */     //   22: instanceof net/minecraft/entity/Leashable
/*      */     //   25: ifeq -> 195
/*      */     //   28: aload #4
/*      */     //   30: checkcast net/minecraft/entity/Leashable
/*      */     //   33: astore_3
/*      */     //   34: aload_3
/*      */     //   35: invokeinterface canBeLeashed : ()Z
/*      */     //   40: ifeq -> 195
/*      */     //   43: aload_0
/*      */     //   44: invokevirtual isAlive : ()Z
/*      */     //   47: ifeq -> 195
/*      */     //   50: aload_0
/*      */     //   51: astore #5
/*      */     //   53: aload #5
/*      */     //   55: instanceof net/minecraft/entity/LivingEntity
/*      */     //   58: ifeq -> 76
/*      */     //   61: aload #5
/*      */     //   63: checkcast net/minecraft/entity/LivingEntity
/*      */     //   66: astore #4
/*      */     //   68: aload #4
/*      */     //   70: invokevirtual isBaby : ()Z
/*      */     //   73: ifne -> 195
/*      */     //   76: aload_0
/*      */     //   77: aload_1
/*      */     //   78: <illegal opcode> test : (Lnet/minecraft/entity/player/PlayerEntity;)Ljava/util/function/Predicate;
/*      */     //   83: invokestatic collectLeashablesAround : (Lnet/minecraft/entity/Entity;Ljava/util/function/Predicate;)Ljava/util/List;
/*      */     //   86: astore #5
/*      */     //   88: aload #5
/*      */     //   90: invokeinterface isEmpty : ()Z
/*      */     //   95: ifne -> 195
/*      */     //   98: iconst_0
/*      */     //   99: istore #6
/*      */     //   101: aload #5
/*      */     //   103: invokeinterface iterator : ()Ljava/util/Iterator;
/*      */     //   108: astore #7
/*      */     //   110: aload #7
/*      */     //   112: invokeinterface hasNext : ()Z
/*      */     //   117: ifeq -> 158
/*      */     //   120: aload #7
/*      */     //   122: invokeinterface next : ()Ljava/lang/Object;
/*      */     //   127: checkcast net/minecraft/entity/Leashable
/*      */     //   130: astore #8
/*      */     //   132: aload #8
/*      */     //   134: aload_0
/*      */     //   135: invokeinterface canBeLeashedTo : (Lnet/minecraft/entity/Entity;)Z
/*      */     //   140: ifeq -> 155
/*      */     //   143: aload #8
/*      */     //   145: aload_0
/*      */     //   146: iconst_1
/*      */     //   147: invokeinterface attachLeash : (Lnet/minecraft/entity/Entity;Z)V
/*      */     //   152: iconst_1
/*      */     //   153: istore #6
/*      */     //   155: goto -> 110
/*      */     //   158: iload #6
/*      */     //   160: ifeq -> 195
/*      */     //   163: aload_0
/*      */     //   164: invokevirtual getWorld : ()Lnet/minecraft/world/World;
/*      */     //   167: getstatic net/minecraft/world/event/GameEvent.ENTITY_ACTION : Lnet/minecraft/registry/entry/RegistryEntry$Reference;
/*      */     //   170: aload_0
/*      */     //   171: invokevirtual getBlockPos : ()Lnet/minecraft/util/math/BlockPos;
/*      */     //   174: aload_1
/*      */     //   175: invokestatic of : (Lnet/minecraft/entity/Entity;)Lnet/minecraft/world/event/GameEvent$Emitter;
/*      */     //   178: invokevirtual emitGameEvent : (Lnet/minecraft/registry/entry/RegistryEntry;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/world/event/GameEvent$Emitter;)V
/*      */     //   181: aload_0
/*      */     //   182: getstatic net/minecraft/sound/SoundEvents.ITEM_LEAD_TIED : Lnet/minecraft/sound/SoundEvent;
/*      */     //   185: invokevirtual playSoundIfNotSilent : (Lnet/minecraft/sound/SoundEvent;)V
/*      */     //   188: getstatic net/minecraft/util/ActionResult.SUCCESS_SERVER : Lnet/minecraft/util/ActionResult$Success;
/*      */     //   191: invokevirtual noIncrementStat : ()Lnet/minecraft/util/ActionResult$Success;
/*      */     //   194: areturn
/*      */     //   195: aload_1
/*      */     //   196: aload_2
/*      */     //   197: invokevirtual getStackInHand : (Lnet/minecraft/util/Hand;)Lnet/minecraft/item/ItemStack;
/*      */     //   200: astore_3
/*      */     //   201: aload_3
/*      */     //   202: getstatic net/minecraft/item/Items.SHEARS : Lnet/minecraft/item/Item;
/*      */     //   205: invokevirtual isOf : (Lnet/minecraft/item/Item;)Z
/*      */     //   208: ifeq -> 230
/*      */     //   211: aload_0
/*      */     //   212: aload_1
/*      */     //   213: invokevirtual snipAllHeldLeashes : (Lnet/minecraft/entity/player/PlayerEntity;)Z
/*      */     //   216: ifeq -> 230
/*      */     //   219: aload_3
/*      */     //   220: iconst_1
/*      */     //   221: aload_1
/*      */     //   222: aload_2
/*      */     //   223: invokevirtual damage : (ILnet/minecraft/entity/LivingEntity;Lnet/minecraft/util/Hand;)V
/*      */     //   226: getstatic net/minecraft/util/ActionResult.SUCCESS : Lnet/minecraft/util/ActionResult$Success;
/*      */     //   229: areturn
/*      */     //   230: aload_0
/*      */     //   231: astore #5
/*      */     //   233: aload #5
/*      */     //   235: instanceof net/minecraft/entity/mob/MobEntity
/*      */     //   238: ifeq -> 290
/*      */     //   241: aload #5
/*      */     //   243: checkcast net/minecraft/entity/mob/MobEntity
/*      */     //   246: astore #4
/*      */     //   248: aload_3
/*      */     //   249: getstatic net/minecraft/item/Items.SHEARS : Lnet/minecraft/item/Item;
/*      */     //   252: invokevirtual isOf : (Lnet/minecraft/item/Item;)Z
/*      */     //   255: ifeq -> 290
/*      */     //   258: aload #4
/*      */     //   260: aload_1
/*      */     //   261: invokevirtual canRemoveSaddle : (Lnet/minecraft/entity/player/PlayerEntity;)Z
/*      */     //   264: ifeq -> 290
/*      */     //   267: aload_1
/*      */     //   268: invokevirtual shouldCancelInteraction : ()Z
/*      */     //   271: ifne -> 290
/*      */     //   274: aload_0
/*      */     //   275: aload_1
/*      */     //   276: aload_2
/*      */     //   277: aload_3
/*      */     //   278: aload #4
/*      */     //   280: invokevirtual shearEquipment : (Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/util/Hand;Lnet/minecraft/item/ItemStack;Lnet/minecraft/entity/mob/MobEntity;)Z
/*      */     //   283: ifeq -> 290
/*      */     //   286: getstatic net/minecraft/util/ActionResult.SUCCESS : Lnet/minecraft/util/ActionResult$Success;
/*      */     //   289: areturn
/*      */     //   290: aload_0
/*      */     //   291: invokevirtual isAlive : ()Z
/*      */     //   294: ifeq -> 477
/*      */     //   297: aload_0
/*      */     //   298: astore #5
/*      */     //   300: aload #5
/*      */     //   302: instanceof net/minecraft/entity/Leashable
/*      */     //   305: ifeq -> 477
/*      */     //   308: aload #5
/*      */     //   310: checkcast net/minecraft/entity/Leashable
/*      */     //   313: astore #4
/*      */     //   315: aload #4
/*      */     //   317: invokeinterface getLeashHolder : ()Lnet/minecraft/entity/Entity;
/*      */     //   322: aload_1
/*      */     //   323: if_acmpne -> 382
/*      */     //   326: aload_0
/*      */     //   327: invokevirtual getWorld : ()Lnet/minecraft/world/World;
/*      */     //   330: invokevirtual isClient : ()Z
/*      */     //   333: ifne -> 375
/*      */     //   336: aload_1
/*      */     //   337: invokevirtual isInCreativeMode : ()Z
/*      */     //   340: ifeq -> 353
/*      */     //   343: aload #4
/*      */     //   345: invokeinterface detachLeashWithoutDrop : ()V
/*      */     //   350: goto -> 360
/*      */     //   353: aload #4
/*      */     //   355: invokeinterface detachLeash : ()V
/*      */     //   360: aload_0
/*      */     //   361: getstatic net/minecraft/world/event/GameEvent.ENTITY_INTERACT : Lnet/minecraft/registry/entry/RegistryEntry$Reference;
/*      */     //   364: aload_1
/*      */     //   365: invokevirtual emitGameEvent : (Lnet/minecraft/registry/entry/RegistryEntry;Lnet/minecraft/entity/Entity;)V
/*      */     //   368: aload_0
/*      */     //   369: getstatic net/minecraft/sound/SoundEvents.ITEM_LEAD_UNTIED : Lnet/minecraft/sound/SoundEvent;
/*      */     //   372: invokevirtual playSoundIfNotSilent : (Lnet/minecraft/sound/SoundEvent;)V
/*      */     //   375: getstatic net/minecraft/util/ActionResult.SUCCESS : Lnet/minecraft/util/ActionResult$Success;
/*      */     //   378: invokevirtual noIncrementStat : ()Lnet/minecraft/util/ActionResult$Success;
/*      */     //   381: areturn
/*      */     //   382: aload_1
/*      */     //   383: aload_2
/*      */     //   384: invokevirtual getStackInHand : (Lnet/minecraft/util/Hand;)Lnet/minecraft/item/ItemStack;
/*      */     //   387: astore #5
/*      */     //   389: aload #5
/*      */     //   391: getstatic net/minecraft/item/Items.LEAD : Lnet/minecraft/item/Item;
/*      */     //   394: invokevirtual isOf : (Lnet/minecraft/item/Item;)Z
/*      */     //   397: ifeq -> 477
/*      */     //   400: aload #4
/*      */     //   402: invokeinterface getLeashHolder : ()Lnet/minecraft/entity/Entity;
/*      */     //   407: instanceof net/minecraft/entity/player/PlayerEntity
/*      */     //   410: ifne -> 477
/*      */     //   413: aload_0
/*      */     //   414: invokevirtual getWorld : ()Lnet/minecraft/world/World;
/*      */     //   417: invokevirtual isClient : ()Z
/*      */     //   420: ifne -> 473
/*      */     //   423: aload #4
/*      */     //   425: aload_1
/*      */     //   426: invokeinterface canBeLeashedTo : (Lnet/minecraft/entity/Entity;)Z
/*      */     //   431: ifeq -> 473
/*      */     //   434: aload #4
/*      */     //   436: invokeinterface isLeashed : ()Z
/*      */     //   441: ifeq -> 451
/*      */     //   444: aload #4
/*      */     //   446: invokeinterface detachLeash : ()V
/*      */     //   451: aload #4
/*      */     //   453: aload_1
/*      */     //   454: iconst_1
/*      */     //   455: invokeinterface attachLeash : (Lnet/minecraft/entity/Entity;Z)V
/*      */     //   460: aload_0
/*      */     //   461: getstatic net/minecraft/sound/SoundEvents.ITEM_LEAD_TIED : Lnet/minecraft/sound/SoundEvent;
/*      */     //   464: invokevirtual playSoundIfNotSilent : (Lnet/minecraft/sound/SoundEvent;)V
/*      */     //   467: aload #5
/*      */     //   469: iconst_1
/*      */     //   470: invokevirtual decrement : (I)V
/*      */     //   473: getstatic net/minecraft/util/ActionResult.SUCCESS : Lnet/minecraft/util/ActionResult$Success;
/*      */     //   476: areturn
/*      */     //   477: getstatic net/minecraft/util/ActionResult.PASS : Lnet/minecraft/util/ActionResult$Pass;
/*      */     //   480: areturn
/*      */     // Line number table:
/*      */     //   Java source line number -> byte code offset
/*      */     //   #2667	-> 0
/*      */     //   #2672	-> 50
/*      */     //   #2673	-> 76
/*      */     //   #2674	-> 88
/*      */     //   #2675	-> 98
/*      */     //   #2677	-> 101
/*      */     //   #2678	-> 132
/*      */     //   #2679	-> 143
/*      */     //   #2680	-> 152
/*      */     //   #2684	-> 158
/*      */     //   #2685	-> 163
/*      */     //   #2686	-> 181
/*      */     //   #2687	-> 188
/*      */     //   #2692	-> 195
/*      */     //   #2693	-> 201
/*      */     //   #2694	-> 219
/*      */     //   #2695	-> 226
/*      */     //   #2696	-> 230
/*      */     //   #2700	-> 274
/*      */     //   #2701	-> 286
/*      */     //   #2703	-> 290
/*      */     //   #2704	-> 315
/*      */     //   #2705	-> 326
/*      */     //   #2706	-> 336
/*      */     //   #2707	-> 343
/*      */     //   #2709	-> 353
/*      */     //   #2712	-> 360
/*      */     //   #2713	-> 368
/*      */     //   #2716	-> 375
/*      */     //   #2719	-> 382
/*      */     //   #2720	-> 389
/*      */     //   #2721	-> 413
/*      */     //   #2722	-> 434
/*      */     //   #2723	-> 444
/*      */     //   #2726	-> 451
/*      */     //   #2727	-> 460
/*      */     //   #2728	-> 467
/*      */     //   #2731	-> 473
/*      */     //   #2735	-> 477
/*      */     // Local variable table:
/*      */     //   start	length	slot	name	descriptor
/*      */     //   0	481	0	this	Lnet/minecraft/entity/Entity;
/*      */     //   0	481	1	player	Lnet/minecraft/entity/player/PlayerEntity;
/*      */     //   0	481	2	hand	Lnet/minecraft/util/Hand;
/*      */     //   34	161	3	leashable	Lnet/minecraft/entity/Leashable;
/*      */     //   68	8	4	livingEntity	Lnet/minecraft/entity/LivingEntity;
/*      */     //   88	107	5	list	Ljava/util/List;
/*      */     //   101	94	6	bl	Z
/*      */     //   132	23	8	leashable2	Lnet/minecraft/entity/Leashable;
/*      */     //   201	280	3	itemStack	Lnet/minecraft/item/ItemStack;
/*      */     //   248	42	4	mobEntity	Lnet/minecraft/entity/mob/MobEntity;
/*      */     //   315	162	4	leashable3	Lnet/minecraft/entity/Leashable;
/*      */     //   389	88	5	itemStack2	Lnet/minecraft/item/ItemStack;
/*      */     // Local variable type table:
/*      */     //   start	length	slot	name	signature
/*      */     //   88	107	5	list	Ljava/util/List<Lnet/minecraft/entity/Leashable;>;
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
/*      */ 
/*      */   
/*      */   public boolean snipAllHeldLeashes(@Nullable PlayerEntity player) {
/* 2740 */     boolean bl = detachAllHeldLeashes(player);
/* 2741 */     if (bl) { World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 2742 */         serverWorld.playSound(null, getBlockPos(), SoundEvents.ITEM_SHEARS_SNIP, (player != null) ? player.getSoundCategory() : getSoundCategory()); }
/*      */        }
/*      */     
/* 2745 */     return bl;
/*      */   }
/*      */   
/*      */   public boolean detachAllHeldLeashes(@Nullable PlayerEntity player) {
/* 2749 */     List<Leashable> list = Leashable.collectLeashablesHeldBy(this);
/* 2750 */     boolean bl = !list.isEmpty();
/* 2751 */     Entity entity = this; if (entity instanceof Leashable) { Leashable leashable = (Leashable)entity; if (leashable.isLeashed()) {
/* 2752 */         leashable.detachLeash();
/* 2753 */         bl = true;
/*      */       }  }
/*      */     
/* 2756 */     for (Leashable leashable2 : list) {
/* 2757 */       leashable2.detachLeash();
/*      */     }
/*      */     
/* 2760 */     if (bl) {
/* 2761 */       emitGameEvent((RegistryEntry<GameEvent>)GameEvent.SHEAR, (Entity)player);
/* 2762 */       return true;
/*      */     } 
/* 2764 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   private boolean shearEquipment(PlayerEntity player, Hand hand, ItemStack shears, MobEntity entity) {
/* 2769 */     for (EquipmentSlot equipmentSlot : EquipmentSlot.VALUES) {
/* 2770 */       ItemStack itemStack = entity.getEquippedStack(equipmentSlot);
/* 2771 */       EquippableComponent equippableComponent = (EquippableComponent)itemStack.get(DataComponentTypes.EQUIPPABLE);
/* 2772 */       if (equippableComponent != null && equippableComponent.canBeSheared() && (!EnchantmentHelper.hasAnyEnchantmentsWith(itemStack, EnchantmentEffectComponentTypes.PREVENT_ARMOR_CHANGE) || player.isCreative())) {
/*      */ 
/*      */         
/* 2775 */         shears.damage(1, (LivingEntity)player, LivingEntity.getSlotForHand(hand));
/* 2776 */         Vec3d vec3d = this.dimensions.attachments().getPointOrDefault(EntityAttachmentType.PASSENGER);
/* 2777 */         entity.equipLootStack(equipmentSlot, ItemStack.EMPTY);
/* 2778 */         emitGameEvent((RegistryEntry<GameEvent>)GameEvent.SHEAR, (Entity)player);
/* 2779 */         playSoundIfNotSilent((SoundEvent)equippableComponent.shearingSound().value());
/* 2780 */         World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 2781 */           dropStack(serverWorld, itemStack, vec3d);
/* 2782 */           Criteria.PLAYER_SHEARED_EQUIPMENT.trigger((ServerPlayerEntity)player, itemStack, (Entity)entity); }
/*      */ 
/*      */         
/* 2785 */         return true;
/*      */       } 
/*      */     } 
/*      */     
/* 2789 */     return false;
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
/*      */   public boolean collidesWith(Entity other) {
/* 2801 */     return (other.isCollidable(this) && !isConnectedThroughVehicle(other));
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
/*      */   public boolean isCollidable(@Nullable Entity entity) {
/* 2814 */     return false;
/*      */   }
/*      */   
/*      */   public void tickRiding() {
/* 2818 */     setVelocity(Vec3d.ZERO);
/* 2819 */     tick();
/* 2820 */     if (!hasVehicle())
/* 2821 */       return;  getVehicle().updatePassengerPosition(this);
/*      */   }
/*      */ 
/*      */   
/*      */   public final void updatePassengerPosition(Entity passenger) {
/* 2826 */     if (!hasPassenger(passenger))
/* 2827 */       return;  updatePassengerPosition(passenger, Entity::setPosition);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void updatePassengerPosition(Entity passenger, PositionUpdater positionUpdater) {
/* 2832 */     Vec3d vec3d = getPassengerRidingPos(passenger);
/* 2833 */     Vec3d vec3d2 = passenger.getVehicleAttachmentPos(this);
/* 2834 */     positionUpdater.accept(passenger, vec3d.x - vec3d2.x, vec3d.y - vec3d2.y, vec3d.z - vec3d2.z);
/*      */   }
/*      */ 
/*      */   
/*      */   public void onPassengerLookAround(Entity passenger) {}
/*      */   
/*      */   public Vec3d getVehicleAttachmentPos(Entity vehicle) {
/* 2841 */     return getAttachments().getPoint(EntityAttachmentType.VEHICLE, 0, this.yaw);
/*      */   }
/*      */   
/*      */   public Vec3d getPassengerRidingPos(Entity passenger) {
/* 2845 */     return getPos().add(getPassengerAttachmentPos(passenger, this.dimensions, 1.0F));
/*      */   }
/*      */   
/*      */   protected Vec3d getPassengerAttachmentPos(Entity passenger, EntityDimensions dimensions, float scaleFactor) {
/* 2849 */     return getPassengerAttachmentPos(this, passenger, dimensions.attachments());
/*      */   }
/*      */   
/*      */   protected static Vec3d getPassengerAttachmentPos(Entity vehicle, Entity passenger, EntityAttachments attachments) {
/* 2853 */     int i = vehicle.getPassengerList().indexOf(passenger);
/* 2854 */     return attachments.getPointOrDefault(EntityAttachmentType.PASSENGER, i, vehicle.yaw);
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
/*      */   public boolean startRiding(Entity entity) {
/* 2878 */     return startRiding(entity, false);
/*      */   }
/*      */   
/*      */   public boolean isLiving() {
/* 2882 */     return this instanceof LivingEntity;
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
/*      */   public boolean startRiding(Entity entity, boolean force) {
/* 2908 */     if (entity == this.vehicle)
/* 2909 */       return false; 
/* 2910 */     if (!entity.couldAcceptPassenger())
/* 2911 */       return false; 
/* 2912 */     if (!getWorld().isClient() && !entity.type.isSaveable()) {
/* 2913 */       return false;
/*      */     }
/* 2915 */     for (Entity entity2 = entity; entity2.vehicle != null; entity2 = entity2.vehicle) {
/* 2916 */       if (entity2.vehicle == this) {
/* 2917 */         return false;
/*      */       }
/*      */     } 
/*      */     
/* 2921 */     if (!force && (!canStartRiding(entity) || !entity.canAddPassenger(this)))
/*      */     {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 2934 */       return false;
/*      */     }
/*      */     if (hasVehicle()) {
/*      */       stopRiding();
/*      */     }
/*      */     setPose(EntityPose.STANDING);
/*      */     this.vehicle = entity;
/*      */     this.vehicle.addPassenger(this);
/*      */     entity.streamIntoPassengers().filter(passenger -> passenger instanceof ServerPlayerEntity).forEach(player -> Criteria.STARTED_RIDING.trigger((ServerPlayerEntity)player));
/*      */     return true;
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
/*      */   protected boolean canStartRiding(Entity entity) {
/* 2956 */     return (!isSneaking() && this.ridingCooldown <= 0);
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
/*      */   public void removeAllPassengers() {
/* 2968 */     for (int i = this.passengerList.size() - 1; i >= 0; i--) {
/* 2969 */       ((Entity)this.passengerList.get(i)).stopRiding();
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
/*      */   public void dismountVehicle() {
/* 2981 */     if (this.vehicle != null) {
/* 2982 */       Entity entity = this.vehicle;
/* 2983 */       this.vehicle = null;
/* 2984 */       entity.removePassenger(this);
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
/*      */   public void stopRiding() {
/* 2997 */     dismountVehicle();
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
/*      */   protected void addPassenger(Entity passenger) {
/* 3010 */     if (passenger.getVehicle() != this) {
/* 3011 */       throw new IllegalStateException("Use x.startRiding(y), not y.addPassenger(x)");
/*      */     }
/* 3013 */     if (this.passengerList.isEmpty()) {
/* 3014 */       this.passengerList = ImmutableList.of(passenger);
/*      */     } else {
/* 3016 */       List<Entity> list = Lists.newArrayList((Iterable)this.passengerList);
/* 3017 */       if (!(getWorld()).isClient && passenger instanceof PlayerEntity && !(getFirstPassenger() instanceof PlayerEntity)) {
/* 3018 */         list.add(0, passenger);
/*      */       } else {
/* 3020 */         list.add(passenger);
/*      */       } 
/*      */       
/* 3023 */       this.passengerList = ImmutableList.copyOf(list);
/*      */     } 
/*      */     
/* 3026 */     emitGameEvent((RegistryEntry<GameEvent>)GameEvent.ENTITY_MOUNT, passenger);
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
/*      */   protected void removePassenger(Entity passenger) {
/* 3039 */     if (passenger.getVehicle() == this) {
/* 3040 */       throw new IllegalStateException("Use x.stopRiding(y), not y.removePassenger(x)");
/*      */     }
/* 3042 */     if (this.passengerList.size() == 1 && this.passengerList.get(0) == passenger) {
/* 3043 */       this.passengerList = ImmutableList.of();
/*      */     } else {
/* 3045 */       this.passengerList = (ImmutableList<Entity>)this.passengerList.stream().filter(entity -> (entity != entity2)).collect(ImmutableList.toImmutableList());
/*      */     } 
/*      */     
/* 3048 */     passenger.ridingCooldown = 60;
/* 3049 */     emitGameEvent((RegistryEntry<GameEvent>)GameEvent.ENTITY_DISMOUNT, passenger);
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
/*      */   protected boolean canAddPassenger(Entity passenger) {
/* 3069 */     return this.passengerList.isEmpty();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean couldAcceptPassenger() {
/* 3076 */     return true;
/*      */   }
/*      */   
/*      */   public final boolean isInterpolating() {
/* 3080 */     return (getInterpolator() != null && getInterpolator().isInterpolating());
/*      */   }
/*      */   
/*      */   public final void updateTrackedPositionAndAngles(Vec3d pos, float yaw, float pitch) {
/* 3084 */     PositionInterpolator positionInterpolator = getInterpolator();
/* 3085 */     if (positionInterpolator != null) {
/* 3086 */       positionInterpolator.refreshPositionAndAngles(pos, yaw, pitch);
/*      */     } else {
/* 3088 */       setPosition(pos);
/* 3089 */       setRotation(yaw, pitch);
/*      */     } 
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public PositionInterpolator getInterpolator() {
/* 3095 */     return null;
/*      */   }
/*      */   
/*      */   public void updateTrackedHeadRotation(float yaw, int interpolationSteps) {
/* 3099 */     setHeadYaw(yaw);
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
/*      */   public float getTargetingMargin() {
/* 3111 */     return 0.0F;
/*      */   }
/*      */   
/*      */   public Vec3d getRotationVector() {
/* 3115 */     return getRotationVector(getPitch(), getYaw());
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
/*      */   public Vec3d getHandPosOffset(Item item) {
/* 3127 */     Entity entity = this; if (entity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)entity;
/*      */ 
/*      */       
/* 3130 */       boolean bl = (playerEntity.getOffHandStack().isOf(item) && !playerEntity.getMainHandStack().isOf(item));
/* 3131 */       Arm arm = bl ? playerEntity.getMainArm().getOpposite() : playerEntity.getMainArm();
/* 3132 */       return getRotationVector(0.0F, getYaw() + ((arm == Arm.RIGHT) ? 80 : -80)).multiply(0.5D); }
/*      */     
/*      */     return Vec3d.ZERO;
/*      */   }
/*      */   public Vec2f getRotationClient() {
/* 3137 */     return new Vec2f(getPitch(), getYaw());
/*      */   }
/*      */   
/*      */   public Vec3d getRotationVecClient() {
/* 3141 */     return Vec3d.fromPolar(getRotationClient());
/*      */   }
/*      */   
/*      */   public void tryUsePortal(Portal portal, BlockPos pos) {
/* 3145 */     if (hasPortalCooldown()) {
/* 3146 */       resetPortalCooldown(); return;
/*      */     } 
/* 3148 */     if (this.portalManager == null || !this.portalManager.portalMatches(portal)) {
/* 3149 */       this.portalManager = new PortalManager(portal, pos.toImmutable());
/* 3150 */     } else if (!this.portalManager.isInPortal()) {
/* 3151 */       this.portalManager.setPortalPos(pos.toImmutable());
/* 3152 */       this.portalManager.setInPortal(true);
/*      */     } 
/*      */   }
/*      */   
/*      */   protected void tickPortalTeleportation() {
/*      */     ServerWorld serverWorld;
/* 3158 */     World world = getWorld(); if (world instanceof ServerWorld) { serverWorld = (ServerWorld)world; } else { return; }
/* 3159 */      tickPortalCooldown();
/* 3160 */     if (this.portalManager == null)
/* 3161 */       return;  if (this.portalManager.tick(serverWorld, this, canUsePortals(false))) {
/* 3162 */       Profiler profiler = Profilers.get();
/* 3163 */       profiler.push("portal");
/* 3164 */       resetPortalCooldown();
/* 3165 */       TeleportTarget teleportTarget = this.portalManager.createTeleportTarget(serverWorld, this);
/* 3166 */       if (teleportTarget != null) {
/* 3167 */         ServerWorld serverWorld2 = teleportTarget.world();
/* 3168 */         if (serverWorld.getServer().isWorldAllowed((World)serverWorld2) && (
/* 3169 */           serverWorld2.getRegistryKey() == serverWorld.getRegistryKey() || canTeleportBetween((World)serverWorld, (World)serverWorld2))) {
/* 3170 */           teleportTo(teleportTarget);
/*      */         }
/*      */       } 
/*      */       
/* 3174 */       profiler.pop();
/* 3175 */     } else if (this.portalManager.hasExpired()) {
/* 3176 */       this.portalManager = null;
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
/*      */   public int getDefaultPortalCooldown() {
/* 3190 */     Entity entity = getFirstPassenger();
/* 3191 */     return (entity instanceof ServerPlayerEntity) ? entity.getDefaultPortalCooldown() : 300;
/*      */   }
/*      */   
/*      */   public void setVelocityClient(double x, double y, double z) {
/* 3195 */     setVelocity(x, y, z);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void onDamaged(DamageSource damageSource) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void handleStatus(byte status) {
/* 3211 */     switch (status) {
/*      */       case 53:
/* 3213 */         HoneyBlock.addRegularParticles(this);
/*      */         break;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void animateDamage(float yaw) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isOnFire() {
/* 3229 */     boolean bl = (getWorld() != null && (getWorld()).isClient);
/* 3230 */     return (!isFireImmune() && (this.fireTicks > 0 || (bl && getFlag(0))));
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
/*      */   public boolean hasVehicle() {
/* 3244 */     return (getVehicle() != null);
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
/*      */   public boolean hasPassengers() {
/* 3258 */     return !this.passengerList.isEmpty();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean shouldDismountUnderwater() {
/* 3265 */     return getType().isIn(EntityTypeTags.DISMOUNTS_UNDERWATER);
/*      */   }
/*      */   
/*      */   public boolean shouldControlVehicles() {
/* 3269 */     return !getType().isIn(EntityTypeTags.NON_CONTROLLING_RIDER);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setSneaking(boolean sneaking) {
/* 3279 */     setFlag(1, sneaking);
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
/*      */   public boolean isSneaking() {
/* 3292 */     return getFlag(1);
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
/*      */   public boolean bypassesSteppingEffects() {
/* 3306 */     return isSneaking();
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
/*      */   public boolean bypassesLandingEffects() {
/* 3320 */     return isSneaking();
/*      */   }
/*      */   
/*      */   public boolean isSneaky() {
/* 3324 */     return isSneaking();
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
/*      */   public boolean isDescending() {
/* 3336 */     return isSneaking();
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
/*      */   public boolean isInSneakingPose() {
/* 3352 */     return isInPose(EntityPose.CROUCHING);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isSprinting() {
/* 3363 */     return getFlag(3);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setSprinting(boolean sprinting) {
/* 3372 */     setFlag(3, sprinting);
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
/*      */   public boolean isSwimming() {
/* 3385 */     return getFlag(4);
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
/*      */   public boolean isInSwimmingPose() {
/* 3398 */     return isInPose(EntityPose.SWIMMING);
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
/*      */   public boolean isCrawling() {
/* 3411 */     return (isInSwimmingPose() && !isTouchingWater());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setSwimming(boolean swimming) {
/* 3420 */     setFlag(4, swimming);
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
/*      */   public final boolean isGlowingLocal() {
/* 3432 */     return this.glowing;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final void setGlowing(boolean glowing) {
/* 3443 */     this.glowing = glowing;
/* 3444 */     setFlag(6, isGlowing());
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
/*      */   public boolean isGlowing() {
/* 3456 */     return getWorld().isClient() ? getFlag(6) : this.glowing;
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
/*      */   public boolean isInvisible() {
/* 3470 */     return getFlag(5);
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
/*      */   public boolean isInvisibleTo(PlayerEntity player) {
/* 3484 */     if (player.isSpectator()) {
/* 3485 */       return false;
/*      */     }
/* 3487 */     Team team = getScoreboardTeam();
/* 3488 */     if (team != null && player != null && player.getScoreboardTeam() == team && team.shouldShowFriendlyInvisibles())
/* 3489 */       return false; 
/* 3490 */     return isInvisible();
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isOnRail() {
/* 3495 */     return false;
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
/*      */   public void updateEventHandler(BiConsumer<EntityGameEventHandler<?>, ServerWorld> callback) {}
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
/*      */   public Team getScoreboardTeam() {
/* 3519 */     return getWorld().getScoreboard().getScoreHolderTeam(getNameForScoreboard());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final boolean isTeammate(@Nullable Entity other) {
/* 3528 */     return (other == null) ? false : ((this == other || isInSameTeam(other) || other.isInSameTeam(this)));
/*      */   }
/*      */   
/*      */   protected boolean isInSameTeam(Entity other) {
/* 3532 */     return isTeamPlayer((AbstractTeam)other.getScoreboardTeam());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isTeamPlayer(@Nullable AbstractTeam team) {
/* 3541 */     return (getScoreboardTeam() != null) ? getScoreboardTeam().isEqual(team) : false;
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
/*      */   public void setInvisible(boolean invisible) {
/* 3555 */     setFlag(5, invisible);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean getFlag(int index) {
/* 3565 */     return ((((Byte)this.dataTracker.get(FLAGS)).byteValue() & 1 << index) != 0);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void setFlag(int index, boolean value) {
/* 3575 */     byte b = ((Byte)this.dataTracker.get(FLAGS)).byteValue();
/* 3576 */     if (value) {
/* 3577 */       this.dataTracker.set(FLAGS, Byte.valueOf((byte)(b | 1 << index)));
/*      */     } else {
/* 3579 */       this.dataTracker.set(FLAGS, Byte.valueOf((byte)(b & (1 << index ^ 0xFFFFFFFF))));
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
/*      */   public int getMaxAir() {
/* 3595 */     return 300;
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
/*      */   public int getAir() {
/* 3615 */     return ((Integer)this.dataTracker.get(AIR)).intValue();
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
/*      */   public void setAir(int air) {
/* 3635 */     this.dataTracker.set(AIR, Integer.valueOf(air));
/*      */   }
/*      */   
/*      */   public void defrost() {
/* 3639 */     setFrozenTicks(0);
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
/*      */   public int getFrozenTicks() {
/* 3654 */     return ((Integer)this.dataTracker.get(FROZEN_TICKS)).intValue();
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
/*      */   public void setFrozenTicks(int frozenTicks) {
/* 3669 */     this.dataTracker.set(FROZEN_TICKS, Integer.valueOf(frozenTicks));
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
/*      */   public float getFreezingScale() {
/* 3684 */     int i = getMinFreezeDamageTicks();
/* 3685 */     return Math.min(getFrozenTicks(), i) / i;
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
/*      */   public boolean isFrozen() {
/* 3700 */     return (getFrozenTicks() >= getMinFreezeDamageTicks());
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
/*      */   public int getMinFreezeDamageTicks() {
/* 3713 */     return 140;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void onStruckByLightning(ServerWorld world, LightningEntity lightning) {
/* 3722 */     setFireTicks(this.fireTicks + 1);
/* 3723 */     if (this.fireTicks == 0) {
/* 3724 */       setOnFireFor(8.0F);
/*      */     }
/*      */     
/* 3727 */     damage(world, getDamageSources().lightningBolt(), 5.0F);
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
/*      */   public void onBubbleColumnSurfaceCollision(boolean drag, BlockPos pos) {
/* 3739 */     applyBubbleColumnSurfaceEffects(this, drag, pos);
/*      */   }
/*      */   protected static void applyBubbleColumnSurfaceEffects(Entity entity, boolean drag, BlockPos pos) {
/*      */     double d;
/* 3743 */     Vec3d vec3d = entity.getVelocity();
/*      */     
/* 3745 */     if (drag) {
/* 3746 */       d = Math.max(-0.9D, vec3d.y - 0.03D);
/*      */     } else {
/* 3748 */       d = Math.min(1.8D, vec3d.y + 0.1D);
/*      */     } 
/*      */     
/* 3751 */     entity.setVelocity(vec3d.x, d, vec3d.z);
/* 3752 */     spawnBubbleColumnParticles(entity.world, pos);
/*      */   }
/*      */   
/*      */   protected static void spawnBubbleColumnParticles(World world, BlockPos pos) {
/* 3756 */     if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 3757 */       for (int i = 0; i < 2; i++) {
/* 3758 */         serverWorld.spawnParticles((ParticleEffect)ParticleTypes.SPLASH, pos.getX() + world.random.nextDouble(), (pos.getY() + 1), pos.getZ() + world.random.nextDouble(), 1, 0.0D, 0.0D, 0.0D, 1.0D);
/*      */ 
/*      */         
/* 3761 */         serverWorld.spawnParticles((ParticleEffect)ParticleTypes.BUBBLE, pos.getX() + world.random.nextDouble(), (pos.getY() + 1), pos.getZ() + world.random.nextDouble(), 1, 0.0D, 0.01D, 0.0D, 0.2D);
/*      */       }  }
/*      */   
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
/*      */   public void onBubbleColumnCollision(boolean drag) {
/* 3776 */     applyBubbleColumnEffects(this, drag);
/*      */   }
/*      */   protected static void applyBubbleColumnEffects(Entity entity, boolean drag) {
/*      */     double d;
/* 3780 */     Vec3d vec3d = entity.getVelocity();
/*      */     
/* 3782 */     if (drag) {
/* 3783 */       d = Math.max(-0.3D, vec3d.y - 0.03D);
/*      */     } else {
/* 3785 */       d = Math.min(0.7D, vec3d.y + 0.06D);
/*      */     } 
/*      */     
/* 3788 */     entity.setVelocity(vec3d.x, d, vec3d.z);
/* 3789 */     entity.onLanding();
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
/*      */   public boolean onKilledOther(ServerWorld world, LivingEntity other) {
/* 3801 */     return true;
/*      */   }
/*      */   
/*      */   public void limitFallDistance() {
/* 3805 */     if (getVelocity().getY() > -0.5D && this.fallDistance > 1.0D) {
/* 3806 */       this.fallDistance = 1.0D;
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void onLanding() {
/* 3814 */     this.fallDistance = 0.0D;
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
/*      */   protected void pushOutOfBlocks(double x, double y, double z) {
/* 3827 */     BlockPos blockPos = BlockPos.ofFloored(x, y, z);
/* 3828 */     Vec3d vec3d = new Vec3d(x - blockPos.getX(), y - blockPos.getY(), z - blockPos.getZ());
/* 3829 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/* 3830 */     Direction direction = Direction.UP;
/* 3831 */     double d = Double.MAX_VALUE;
/*      */     
/* 3833 */     for (Direction direction2 : new Direction[] { Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST, Direction.UP }) {
/* 3834 */       mutable.set((Vec3i)blockPos, direction2);
/* 3835 */       if (!getWorld().getBlockState((BlockPos)mutable).isFullCube((BlockView)getWorld(), (BlockPos)mutable)) {
/* 3836 */         double e = vec3d.getComponentAlongAxis(direction2.getAxis());
/* 3837 */         double f = (direction2.getDirection() == Direction.AxisDirection.POSITIVE) ? (1.0D - e) : e;
/* 3838 */         if (f < d) {
/* 3839 */           d = f;
/* 3840 */           direction = direction2;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/* 3845 */     float g = this.random.nextFloat() * 0.2F + 0.1F;
/* 3846 */     float h = direction.getDirection().offset();
/* 3847 */     Vec3d vec3d2 = getVelocity().multiply(0.75D);
/* 3848 */     if (direction.getAxis() == Direction.Axis.X) {
/* 3849 */       setVelocity((h * g), vec3d2.y, vec3d2.z);
/* 3850 */     } else if (direction.getAxis() == Direction.Axis.Y) {
/* 3851 */       setVelocity(vec3d2.x, (h * g), vec3d2.z);
/* 3852 */     } else if (direction.getAxis() == Direction.Axis.Z) {
/* 3853 */       setVelocity(vec3d2.x, vec3d2.y, (h * g));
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
/*      */   public void slowMovement(BlockState state, Vec3d multiplier) {
/* 3867 */     onLanding();
/* 3868 */     this.movementMultiplier = multiplier;
/*      */   }
/*      */   
/*      */   private static Text removeClickEvents(Text textComponent) {
/* 3872 */     MutableText mutableText = textComponent.copyContentOnly().setStyle(textComponent.getStyle().withClickEvent(null));
/*      */     
/* 3874 */     for (Text text : textComponent.getSiblings()) {
/* 3875 */       mutableText.append(removeClickEvents(text));
/*      */     }
/*      */     
/* 3878 */     return (Text)mutableText;
/*      */   }
/*      */ 
/*      */   
/*      */   public Text getName() {
/* 3883 */     Text text = getCustomName();
/* 3884 */     return (text != null) ? removeClickEvents(text) : getDefaultName();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected Text getDefaultName() {
/* 3893 */     return this.type.getName();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isPartOf(Entity entity) {
/* 3904 */     return (this == entity);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float getHeadYaw() {
/* 3913 */     return 0.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setHeadYaw(float headYaw) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setBodyYaw(float bodyYaw) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isAttackable() {
/* 3942 */     return true;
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
/*      */   public boolean handleAttack(Entity attacker) {
/* 3958 */     return false;
/*      */   }
/*      */   
/*      */   public String toString() {
/* 3962 */     String string = (getWorld() == null) ? "~NULL~" : getWorld().toString();
/* 3963 */     if (this.removalReason != null)
/*      */     {
/* 3965 */       return String.format(Locale.ROOT, "%s['%s'/%d, l='%s', x=%.2f, y=%.2f, z=%.2f, removed=%s]", new Object[] { getClass().getSimpleName(), getName().getString(), Integer.valueOf(this.id), string, Double.valueOf(getX()), Double.valueOf(getY()), Double.valueOf(getZ()), this.removalReason });
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 3977 */     return String.format(Locale.ROOT, "%s['%s'/%d, l='%s', x=%.2f, y=%.2f, z=%.2f]", new Object[] { getClass().getSimpleName(), getName().getString(), Integer.valueOf(this.id), string, Double.valueOf(getX()), Double.valueOf(getY()), Double.valueOf(getZ()) });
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
/*      */   protected final boolean isAlwaysInvulnerableTo(DamageSource damageSource) {
/* 3990 */     return (isRemoved() || (this.invulnerable && 
/* 3991 */       !damageSource.isIn(DamageTypeTags.BYPASSES_INVULNERABILITY) && !damageSource.isSourceCreativePlayer()) || (damageSource
/* 3992 */       .isIn(DamageTypeTags.IS_FIRE) && isFireImmune()) || (damageSource
/* 3993 */       .isIn(DamageTypeTags.IS_FALL) && getType().isIn(EntityTypeTags.FALL_DAMAGE_IMMUNE)));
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
/*      */   public boolean isInvulnerable() {
/* 4009 */     return this.invulnerable;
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
/*      */   public void setInvulnerable(boolean invulnerable) {
/* 4025 */     this.invulnerable = invulnerable;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void copyPositionAndRotation(Entity entity) {
/* 4034 */     refreshPositionAndAngles(entity.getX(), entity.getY(), entity.getZ(), entity.getYaw(), entity.getPitch());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void copyFrom(Entity original) {
/* 4044 */     ErrorReporter.Logging logging = new ErrorReporter.Logging(getErrorReporterContext(), LOGGER); 
/* 4045 */     try { NbtWriteView nbtWriteView = NbtWriteView.create((ErrorReporter)logging, (RegistryWrapper.WrapperLookup)original.getRegistryManager());
/* 4046 */       original.writeData((WriteView)nbtWriteView);
/* 4047 */       readData(NbtReadView.create((ErrorReporter)logging, (RegistryWrapper.WrapperLookup)getRegistryManager(), nbtWriteView.getNbt()));
/*      */ 
/*      */       
/* 4050 */       logging.close(); } catch (Throwable throwable) { try { logging.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  this.portalCooldown = original.portalCooldown;
/* 4051 */     this.portalManager = original.portalManager;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public Entity teleportTo(TeleportTarget teleportTarget) {
/* 4063 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (!isRemoved()) {
/* 4064 */         ServerWorld serverWorld2 = teleportTarget.world();
/* 4065 */         boolean bl = (serverWorld2.getRegistryKey() != serverWorld.getRegistryKey());
/* 4066 */         if (!teleportTarget.asPassenger()) {
/* 4067 */           stopRiding();
/*      */         }
/*      */         
/* 4070 */         return bl ? teleportCrossDimension(serverWorld, serverWorld2, teleportTarget) : teleportSameDimension(serverWorld, teleportTarget);
/*      */       }  }
/* 4072 */      return null;
/*      */   }
/*      */ 
/*      */   
/*      */   private Entity teleportSameDimension(ServerWorld world, TeleportTarget teleportTarget) {
/* 4077 */     for (Entity entity : getPassengerList()) {
/* 4078 */       entity.teleportTo(getPassengerTeleportTarget(teleportTarget, entity));
/*      */     }
/*      */     
/* 4081 */     Profiler profiler = Profilers.get();
/* 4082 */     profiler.push("teleportSameDimension");
/* 4083 */     setPosition(PlayerPosition.fromTeleportTarget(teleportTarget), teleportTarget.relatives());
/* 4084 */     if (!teleportTarget.asPassenger()) {
/* 4085 */       sendTeleportPacket(teleportTarget);
/*      */     }
/*      */     
/* 4088 */     teleportTarget.postTeleportTransition().onTransition(this);
/* 4089 */     profiler.pop();
/* 4090 */     return this;
/*      */   }
/*      */   
/*      */   private Entity teleportCrossDimension(ServerWorld from, ServerWorld to, TeleportTarget teleportTarget) {
/* 4094 */     List<Entity> list = getPassengerList();
/* 4095 */     List<Entity> list2 = new ArrayList<>(list.size());
/* 4096 */     removeAllPassengers();
/*      */     
/* 4098 */     for (Entity entity1 : list) {
/* 4099 */       Entity entity2 = entity1.teleportTo(getPassengerTeleportTarget(teleportTarget, entity1));
/* 4100 */       if (entity2 != null) {
/* 4101 */         list2.add(entity2);
/*      */       }
/*      */     } 
/*      */     
/* 4105 */     Profiler profiler = Profilers.get();
/* 4106 */     profiler.push("teleportCrossDimension");
/* 4107 */     Entity entity = (Entity)getType().create((World)to, SpawnReason.DIMENSION_TRAVEL);
/* 4108 */     if (entity == null) {
/* 4109 */       profiler.pop();
/* 4110 */       return null;
/*      */     } 
/* 4112 */     entity.copyFrom(this);
/* 4113 */     removeFromDimension();
/* 4114 */     entity.setPosition(PlayerPosition.fromTeleportTarget(teleportTarget), teleportTarget.relatives());
/* 4115 */     to.onDimensionChanged(entity);
/*      */     
/* 4117 */     for (Entity entity3 : list2) {
/* 4118 */       entity3.startRiding(entity, true);
/*      */     }
/*      */     
/* 4121 */     to.resetIdleTimeout();
/* 4122 */     teleportTarget.postTeleportTransition().onTransition(entity);
/* 4123 */     teleportSpectatingPlayers(teleportTarget, from);
/* 4124 */     profiler.pop();
/* 4125 */     return entity;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void teleportSpectatingPlayers(TeleportTarget teleportTarget, ServerWorld from) {
/* 4130 */     List<ServerPlayerEntity> list = List.copyOf(from.getPlayers()); for (ServerPlayerEntity serverPlayerEntity : list) {
/* 4131 */       if (serverPlayerEntity.getCameraEntity() == this) {
/* 4132 */         serverPlayerEntity.teleportTo(teleportTarget);
/* 4133 */         serverPlayerEntity.setCameraEntity(null);
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   private TeleportTarget getPassengerTeleportTarget(TeleportTarget teleportTarget, Entity passenger) {
/* 4139 */     float f = teleportTarget.yaw() + (teleportTarget.relatives().contains(PositionFlag.Y_ROT) ? 0.0F : (passenger.getYaw() - getYaw()));
/* 4140 */     float g = teleportTarget.pitch() + (teleportTarget.relatives().contains(PositionFlag.X_ROT) ? 0.0F : (passenger.getPitch() - getPitch()));
/* 4141 */     Vec3d vec3d = passenger.getPos().subtract(getPos());
/*      */     
/* 4143 */     Vec3d vec3d2 = teleportTarget.position().add(
/* 4144 */         teleportTarget.relatives().contains(PositionFlag.X) ? 0.0D : vec3d.getX(), 
/* 4145 */         teleportTarget.relatives().contains(PositionFlag.Y) ? 0.0D : vec3d.getY(), 
/* 4146 */         teleportTarget.relatives().contains(PositionFlag.Z) ? 0.0D : vec3d.getZ());
/*      */     
/* 4148 */     return teleportTarget.withPosition(vec3d2).withRotation(f, g).asPassenger();
/*      */   }
/*      */   
/*      */   private void sendTeleportPacket(TeleportTarget teleportTarget) {
/* 4152 */     Entity entity = getControllingPassenger();
/*      */     
/* 4154 */     for (Entity entity2 : getPassengersDeep()) {
/* 4155 */       if (entity2 instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity2;
/* 4156 */         if (entity != null && serverPlayerEntity.getId() == entity.getId()) {
/* 4157 */           serverPlayerEntity.networkHandler.sendPacket((Packet)EntityPositionS2CPacket.create(getId(), PlayerPosition.fromTeleportTarget(teleportTarget), teleportTarget.relatives(), this.onGround));
/*      */           continue;
/*      */         } 
/* 4160 */         serverPlayerEntity.networkHandler.sendPacket((Packet)EntityPositionS2CPacket.create(getId(), PlayerPosition.fromEntity(this), Set.of(), this.onGround)); }
/*      */     
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void setPosition(PlayerPosition pos, Set<PositionFlag> flags) {
/* 4167 */     PlayerPosition playerPosition = PlayerPosition.fromEntity(this);
/* 4168 */     PlayerPosition playerPosition2 = PlayerPosition.apply(playerPosition, pos, flags);
/* 4169 */     setPos((playerPosition2.position()).x, (playerPosition2.position()).y, (playerPosition2.position()).z);
/* 4170 */     setYaw(playerPosition2.yaw());
/* 4171 */     setHeadYaw(playerPosition2.yaw());
/* 4172 */     setPitch(playerPosition2.pitch());
/* 4173 */     refreshPosition();
/* 4174 */     resetPosition();
/* 4175 */     setVelocity(playerPosition2.deltaMovement());
/* 4176 */     clearQueuedCollisionChecks();
/*      */   }
/*      */   
/*      */   public void rotate(float yaw, float pitch) {
/* 4180 */     setYaw(yaw);
/* 4181 */     setHeadYaw(yaw);
/* 4182 */     setPitch(pitch);
/* 4183 */     updateLastAngles();
/*      */   }
/*      */   
/*      */   public void addPortalChunkTicketAt(BlockPos pos) {
/* 4187 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 4188 */       serverWorld.getChunkManager().addTicket(ChunkTicketType.PORTAL, new ChunkPos(pos), 3); }
/*      */   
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
/*      */   protected void removeFromDimension() {
/* 4202 */     setRemoved(RemovalReason.CHANGED_DIMENSION);
/* 4203 */     Entity entity1 = this; if (entity1 instanceof Leashable) { Leashable leashable = (Leashable)entity1;
/* 4204 */       leashable.detachLeashWithoutDrop(); }
/*      */ 
/*      */     
/* 4207 */     Entity entity2 = this; if (entity2 instanceof ServerWaypoint) { ServerWaypoint serverWaypoint = (ServerWaypoint)entity2; World world = this.world; if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 4208 */         serverWorld.getWaypointHandler().onUntrack(serverWaypoint); }
/*      */        }
/*      */   
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Vec3d positionInPortal(Direction.Axis portalAxis, BlockLocating.Rectangle portalRect) {
/* 4218 */     return NetherPortal.entityPosInPortal(portalRect, portalAxis, getPos(), getDimensions(getPose()));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean canUsePortals(boolean allowVehicles) {
/* 4229 */     return ((allowVehicles || !hasVehicle()) && isAlive());
/*      */   }
/*      */   
/*      */   public boolean canTeleportBetween(World from, World to) {
/* 4233 */     if (from.getRegistryKey() == World.END && to.getRegistryKey() == World.OVERWORLD) {
/* 4234 */       for (Entity entity : getPassengerList()) {
/* 4235 */         if (entity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity; if (!serverPlayerEntity.seenCredits) {
/* 4236 */             return false;
/*      */           } }
/*      */       
/*      */       } 
/*      */     }
/* 4241 */     return true;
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
/*      */   public float getEffectiveExplosionResistance(Explosion explosion, BlockView world, BlockPos pos, BlockState blockState, FluidState fluidState, float max) {
/* 4254 */     return max;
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
/*      */   public boolean canExplosionDestroyBlock(Explosion explosion, BlockView world, BlockPos pos, BlockState state, float explosionPower) {
/* 4267 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getSafeFallDistance() {
/* 4274 */     return 3;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean canAvoidTraps() {
/* 4284 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void populateCrashReport(CrashReportSection section) {
/* 4291 */     section.add("Entity Type", () -> String.valueOf(EntityType.getId(getType())) + " (" + String.valueOf(EntityType.getId(getType())) + ")");
/* 4292 */     section.add("Entity ID", Integer.valueOf(this.id));
/* 4293 */     section.add("Entity Name", () -> getName().getString());
/* 4294 */     section.add("Entity's Exact location", String.format(Locale.ROOT, "%.2f, %.2f, %.2f", new Object[] { Double.valueOf(getX()), Double.valueOf(getY()), Double.valueOf(getZ()) }));
/* 4295 */     section.add("Entity's Block location", CrashReportSection.createPositionString((HeightLimitView)getWorld(), MathHelper.floor(getX()), MathHelper.floor(getY()), MathHelper.floor(getZ())));
/*      */ 
/*      */ 
/*      */     
/* 4299 */     Vec3d vec3d = getVelocity();
/* 4300 */     section.add("Entity's Momentum", String.format(Locale.ROOT, "%.2f, %.2f, %.2f", new Object[] { Double.valueOf(vec3d.x), Double.valueOf(vec3d.y), Double.valueOf(vec3d.z) }));
/* 4301 */     section.add("Entity's Passengers", () -> getPassengerList().toString());
/* 4302 */     section.add("Entity's Vehicle", () -> String.valueOf(getVehicle()));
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
/*      */   public boolean doesRenderOnFire() {
/* 4314 */     return (isOnFire() && !isSpectator());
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
/*      */   public void setUuid(UUID uuid) {
/* 4326 */     this.uuid = uuid;
/* 4327 */     this.uuidString = this.uuid.toString();
/*      */   }
/*      */ 
/*      */   
/*      */   public UUID getUuid() {
/* 4332 */     return this.uuid;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public String getUuidAsString() {
/* 4343 */     return this.uuidString;
/*      */   }
/*      */ 
/*      */   
/*      */   public String getNameForScoreboard() {
/* 4348 */     return this.uuidString;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isPushedByFluids() {
/* 4358 */     return true;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static double getRenderDistanceMultiplier() {
/* 4367 */     return renderDistanceMultiplier;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void setRenderDistanceMultiplier(double value) {
/* 4376 */     renderDistanceMultiplier = value;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Text getDisplayName() {
/* 4382 */     return (Text)Team.decorateName((AbstractTeam)getScoreboardTeam(), getName()).styled(style -> style.withHoverEvent(getHoverEvent()).withInsertion(getUuidAsString()));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setCustomName(@Nullable Text name) {
/* 4390 */     this.dataTracker.set(CUSTOM_NAME, Optional.ofNullable(name));
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public Text getCustomName() {
/* 4396 */     return ((Optional<Text>)this.dataTracker.get(CUSTOM_NAME)).orElse(null);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean hasCustomName() {
/* 4401 */     return ((Optional)this.dataTracker.get(CUSTOM_NAME)).isPresent();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setCustomNameVisible(boolean visible) {
/* 4412 */     this.dataTracker.set(NAME_VISIBLE, Boolean.valueOf(visible));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isCustomNameVisible() {
/* 4423 */     return ((Boolean)this.dataTracker.get(NAME_VISIBLE)).booleanValue();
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
/*      */   public boolean teleport(ServerWorld world, double destX, double destY, double destZ, Set<PositionFlag> flags, float yaw, float pitch, boolean resetCamera) {
/* 4436 */     Entity entity = teleportTo(new TeleportTarget(world, new Vec3d(destX, destY, destZ), Vec3d.ZERO, yaw, pitch, flags, TeleportTarget.NO_OP));
/* 4437 */     return (entity != null);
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
/*      */   public void requestTeleportAndDismount(double destX, double destY, double destZ) {
/* 4450 */     requestTeleport(destX, destY, destZ);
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
/*      */   public void requestTeleport(double destX, double destY, double destZ) {
/* 4466 */     if (!(getWorld() instanceof ServerWorld))
/* 4467 */       return;  refreshPositionAndAngles(destX, destY, destZ, getYaw(), getPitch());
/* 4468 */     teleportPassengers();
/*      */   }
/*      */ 
/*      */   
/*      */   private void teleportPassengers() {
/* 4473 */     streamSelfAndPassengers().forEach(entity -> {
/*      */           UnmodifiableIterator<Entity> unmodifiableIterator = entity.passengerList.iterator();
/*      */           while (unmodifiableIterator.hasNext()) {
/*      */             Entity entity2 = unmodifiableIterator.next();
/*      */             entity.updatePassengerPosition(entity2, Entity::refreshPositionAfterTeleport);
/*      */           } 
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
/*      */ 
/*      */   
/*      */   public void requestTeleportOffset(double offsetX, double offsetY, double offsetZ) {
/* 4492 */     requestTeleport(getX() + offsetX, getY() + offsetY, getZ() + offsetZ);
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
/*      */   public boolean shouldRenderName() {
/* 4504 */     return isCustomNameVisible();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void onDataTrackerUpdate(List<DataTracker.SerializedEntry<?>> entries) {}
/*      */ 
/*      */   
/*      */   public void onTrackedDataSet(TrackedData<?> data) {
/* 4513 */     if (POSE.equals(data)) {
/* 4514 */       calculateDimensions();
/*      */     }
/*      */   }
/*      */   
/*      */   @Deprecated
/*      */   protected void reinitDimensions() {
/* 4520 */     EntityPose entityPose = getPose();
/* 4521 */     EntityDimensions entityDimensions = getDimensions(entityPose);
/* 4522 */     this.dimensions = entityDimensions;
/* 4523 */     this.standingEyeHeight = entityDimensions.eyeHeight();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void calculateDimensions() {
/* 4531 */     EntityDimensions entityDimensions = this.dimensions;
/* 4532 */     EntityPose entityPose = getPose();
/* 4533 */     EntityDimensions entityDimensions2 = getDimensions(entityPose);
/* 4534 */     this.dimensions = entityDimensions2;
/* 4535 */     this.standingEyeHeight = entityDimensions2.eyeHeight();
/* 4536 */     refreshPosition();
/* 4537 */     boolean bl = (entityDimensions2.width() <= 4.0F && entityDimensions2.height() <= 4.0F);
/* 4538 */     if (!this.world.isClient && !this.firstUpdate && !this.noClip && bl && (entityDimensions2.width() > entityDimensions.width() || entityDimensions2.height() > entityDimensions.height()) && !(this instanceof PlayerEntity))
/*      */     {
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 4544 */       recalculateDimensions(entityDimensions);
/*      */     }
/*      */   }
/*      */   
/*      */   public boolean recalculateDimensions(EntityDimensions previous) {
/* 4549 */     EntityDimensions entityDimensions = getDimensions(getPose());
/* 4550 */     Vec3d vec3d = getPos().add(0.0D, previous.height() / 2.0D, 0.0D);
/* 4551 */     double d = Math.max(0.0F, entityDimensions.width() - previous.width()) + 1.0E-6D;
/* 4552 */     double e = Math.max(0.0F, entityDimensions.height() - previous.height()) + 1.0E-6D;
/* 4553 */     VoxelShape voxelShape = VoxelShapes.cuboid(Box.of(vec3d, d, e, d));
/* 4554 */     Optional<Vec3d> optional = this.world.findClosestCollision(this, voxelShape, vec3d, entityDimensions.width(), entityDimensions.height(), entityDimensions.width());
/*      */     
/* 4556 */     if (optional.isPresent()) {
/* 4557 */       setPosition(((Vec3d)optional.get()).add(0.0D, -entityDimensions.height() / 2.0D, 0.0D));
/* 4558 */       return true;
/*      */     } 
/* 4560 */     if (entityDimensions.width() > previous.width() && entityDimensions.height() > previous.height()) {
/* 4561 */       VoxelShape voxelShape2 = VoxelShapes.cuboid(Box.of(vec3d, d, 1.0E-6D, d));
/* 4562 */       Optional<Vec3d> optional2 = this.world.findClosestCollision(this, voxelShape2, vec3d, entityDimensions.width(), previous.height(), entityDimensions.width());
/*      */       
/* 4564 */       if (optional2.isPresent()) {
/* 4565 */         setPosition(((Vec3d)optional2.get()).add(0.0D, -previous.height() / 2.0D + 1.0E-6D, 0.0D));
/* 4566 */         return true;
/*      */       } 
/*      */     } 
/*      */     
/* 4570 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public Direction getHorizontalFacing() {
/* 4575 */     return Direction.fromHorizontalDegrees(getYaw());
/*      */   }
/*      */   
/*      */   public Direction getMovementDirection() {
/* 4579 */     return getHorizontalFacing();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected HoverEvent getHoverEvent() {
/* 4586 */     return (HoverEvent)new HoverEvent.ShowEntity(new HoverEvent.EntityContent(getType(), getUuid(), getName()));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean canBeSpectated(ServerPlayerEntity spectator) {
/* 4595 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public final Box getBoundingBox() {
/* 4600 */     return this.boundingBox;
/*      */   }
/*      */   
/*      */   public final void setBoundingBox(Box boundingBox) {
/* 4604 */     this.boundingBox = boundingBox;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final float getEyeHeight(EntityPose pose) {
/* 4611 */     return getDimensions(pose).eyeHeight();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final float getStandingEyeHeight() {
/* 4622 */     return this.standingEyeHeight;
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
/*      */   public StackReference getStackReference(int mappedIndex) {
/* 4634 */     return StackReference.EMPTY;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public MinecraftServer getServer() {
/* 4642 */     return getWorld().getServer();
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
/*      */   public ActionResult interactAt(PlayerEntity player, Vec3d hitPos, Hand hand) {
/* 4655 */     return (ActionResult)ActionResult.PASS;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isImmuneToExplosion(Explosion explosion) {
/* 4666 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void onStartedTrackingBy(ServerPlayerEntity player) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void onStoppedTrackingBy(ServerPlayerEntity player) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float applyRotation(BlockRotation rotation) {
/* 4691 */     float f = MathHelper.wrapDegrees(getYaw());
/* 4692 */     switch (null.field_6041[rotation.ordinal()]) {
/*      */       case 1:
/* 4694 */         return f + 180.0F;
/*      */       case 2:
/* 4696 */         return f + 270.0F;
/*      */       case 3:
/* 4698 */         return f + 90.0F;
/*      */     } 
/* 4700 */     return f;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float applyMirror(BlockMirror mirror) {
/* 4708 */     float f = MathHelper.wrapDegrees(getYaw());
/* 4709 */     switch (null.field_6040[mirror.ordinal()]) {
/*      */       case 1:
/* 4711 */         return -f;
/*      */       case 2:
/* 4713 */         return 180.0F - f;
/*      */     } 
/* 4715 */     return f;
/*      */   }
/*      */ 
/*      */   
/*      */   public ProjectileDeflection getProjectileDeflection(ProjectileEntity projectile) {
/* 4720 */     return getType().isIn(EntityTypeTags.DEFLECTS_PROJECTILES) ? ProjectileDeflection.SIMPLE : ProjectileDeflection.NONE;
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
/*      */   @Nullable
/*      */   public LivingEntity getControllingPassenger() {
/* 4735 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final boolean hasControllingPassenger() {
/* 4746 */     return (getControllingPassenger() != null);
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
/*      */   public final List<Entity> getPassengerList() {
/* 4760 */     return (List<Entity>)this.passengerList;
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
/*      */   @Nullable
/*      */   public Entity getFirstPassenger() {
/* 4776 */     return this.passengerList.isEmpty() ? null : (Entity)this.passengerList.get(0);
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
/*      */   public boolean hasPassenger(Entity passenger) {
/* 4790 */     return this.passengerList.contains(passenger);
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
/*      */   public boolean hasPassenger(Predicate<Entity> predicate) {
/* 4804 */     for (UnmodifiableIterator<Entity> unmodifiableIterator = this.passengerList.iterator(); unmodifiableIterator.hasNext(); ) { Entity entity = unmodifiableIterator.next();
/* 4805 */       if (predicate.test(entity)) {
/* 4806 */         return true;
/*      */       } }
/*      */ 
/*      */     
/* 4810 */     return false;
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
/*      */   private Stream<Entity> streamIntoPassengers() {
/* 4827 */     return this.passengerList.stream().flatMap(Entity::streamSelfAndPassengers);
/*      */   }
/*      */ 
/*      */   
/*      */   public Stream<Entity> streamSelfAndPassengers() {
/* 4832 */     return Stream.concat(Stream.of(this), streamIntoPassengers());
/*      */   }
/*      */ 
/*      */   
/*      */   public Stream<Entity> streamPassengersAndSelf() {
/* 4837 */     return Stream.concat(this.passengerList.stream().flatMap(Entity::streamPassengersAndSelf), Stream.of(this));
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
/*      */   public Iterable<Entity> getPassengersDeep() {
/* 4854 */     return () -> streamIntoPassengers().iterator();
/*      */   }
/*      */   
/*      */   public int getPlayerPassengers() {
/* 4858 */     return (int)streamIntoPassengers().filter(passenger -> passenger instanceof PlayerEntity).count();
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
/*      */   public boolean hasPlayerRider() {
/* 4874 */     return (getPlayerPassengers() == 1);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Entity getRootVehicle() {
/* 4883 */     Entity entity = this;
/*      */     
/* 4885 */     while (entity.hasVehicle()) {
/* 4886 */       entity = entity.getVehicle();
/*      */     }
/*      */     
/* 4889 */     return entity;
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
/*      */   public boolean isConnectedThroughVehicle(Entity entity) {
/* 4901 */     return (getRootVehicle() == entity.getRootVehicle());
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
/*      */   public boolean hasPassengerDeep(Entity passenger) {
/* 4915 */     if (!passenger.hasVehicle()) {
/* 4916 */       return false;
/*      */     }
/* 4918 */     Entity entity = passenger.getVehicle();
/* 4919 */     return (entity == this) ? true : hasPassengerDeep(entity);
/*      */   }
/*      */ 
/*      */   
/*      */   public final boolean isLogicalSideForUpdatingMovement() {
/* 4924 */     return this.world.isClient() ? isControlledByMainPlayer() : (!isControlledByPlayer());
/*      */   }
/*      */   
/*      */   protected boolean isControlledByMainPlayer() {
/* 4928 */     LivingEntity livingEntity = getControllingPassenger();
/* 4929 */     return (livingEntity != null && livingEntity.isControlledByMainPlayer());
/*      */   }
/*      */   
/*      */   public boolean isControlledByPlayer() {
/* 4933 */     LivingEntity livingEntity = getControllingPassenger();
/* 4934 */     return (livingEntity != null && livingEntity.isControlledByPlayer());
/*      */   }
/*      */   
/*      */   public boolean canMoveVoluntarily() {
/* 4938 */     return isLogicalSideForUpdatingMovement();
/*      */   }
/*      */   
/*      */   public boolean canActVoluntarily() {
/* 4942 */     return isLogicalSideForUpdatingMovement();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected static Vec3d getPassengerDismountOffset(double vehicleWidth, double passengerWidth, float passengerYaw) {
/* 4949 */     double d = (vehicleWidth + passengerWidth + 9.999999747378752E-6D) / 2.0D;
/* 4950 */     float f = -MathHelper.sin(passengerYaw * 0.017453292F);
/* 4951 */     float g = MathHelper.cos(passengerYaw * 0.017453292F);
/* 4952 */     float h = Math.max(Math.abs(f), Math.abs(g));
/* 4953 */     return new Vec3d(f * d / h, 0.0D, g * d / h);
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
/*      */   public Vec3d updatePassengerForDismount(LivingEntity passenger) {
/* 4966 */     return new Vec3d(getX(), (getBoundingBox()).maxY, getZ());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public Entity getVehicle() {
/* 4977 */     return this.vehicle;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public Entity getControllingVehicle() {
/* 4988 */     return (this.vehicle != null && this.vehicle.getControllingPassenger() == this) ? this.vehicle : null;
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
/*      */   public PistonBehavior getPistonBehavior() {
/* 5001 */     return PistonBehavior.NORMAL;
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
/*      */   public SoundCategory getSoundCategory() {
/* 5014 */     return SoundCategory.NEUTRAL;
/*      */   }
/*      */   
/*      */   protected int getBurningDuration() {
/* 5018 */     return 0;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ServerCommandSource getCommandSource(ServerWorld world) {
/* 5026 */     return new ServerCommandSource(CommandOutput.DUMMY, getPos(), getRotationClient(), world, 0, getName().getString(), getDisplayName(), world.getServer(), this);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void lookAt(EntityAnchorArgumentType.EntityAnchor anchorPoint, Vec3d target) {
/* 5034 */     Vec3d vec3d = anchorPoint.positionAt(this);
/* 5035 */     double d = target.x - vec3d.x;
/* 5036 */     double e = target.y - vec3d.y;
/* 5037 */     double f = target.z - vec3d.z;
/* 5038 */     double g = Math.sqrt(d * d + f * f);
/* 5039 */     setPitch(MathHelper.wrapDegrees((float)-(MathHelper.atan2(e, g) * 57.2957763671875D)));
/* 5040 */     setYaw(MathHelper.wrapDegrees((float)(MathHelper.atan2(f, d) * 57.2957763671875D) - 90.0F));
/* 5041 */     setHeadYaw(getYaw());
/* 5042 */     this.lastPitch = getPitch();
/* 5043 */     this.lastYaw = getYaw();
/*      */   }
/*      */   
/*      */   public float lerpYaw(float tickProgress) {
/* 5047 */     return MathHelper.lerp(tickProgress, this.lastYaw, this.yaw);
/*      */   }
/*      */   
/*      */   public boolean updateMovementInFluid(TagKey<Fluid> tag, double speed) {
/* 5051 */     if (isRegionUnloaded()) {
/* 5052 */       return false;
/*      */     }
/* 5054 */     Box box = getBoundingBox().contract(0.001D);
/* 5055 */     int i = MathHelper.floor(box.minX);
/* 5056 */     int j = MathHelper.ceil(box.maxX);
/* 5057 */     int k = MathHelper.floor(box.minY);
/* 5058 */     int l = MathHelper.ceil(box.maxY);
/* 5059 */     int m = MathHelper.floor(box.minZ);
/* 5060 */     int n = MathHelper.ceil(box.maxZ);
/* 5061 */     double d = 0.0D;
/* 5062 */     boolean bl = isPushedByFluids();
/* 5063 */     boolean bl2 = false;
/* 5064 */     Vec3d vec3d = Vec3d.ZERO;
/* 5065 */     int o = 0;
/* 5066 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*      */     
/* 5068 */     for (int p = i; p < j; p++) {
/* 5069 */       for (int q = k; q < l; q++) {
/* 5070 */         for (int r = m; r < n; r++) {
/* 5071 */           mutable.set(p, q, r);
/* 5072 */           FluidState fluidState = getWorld().getFluidState((BlockPos)mutable);
/* 5073 */           if (fluidState.isIn(tag)) {
/* 5074 */             double e = (q + fluidState.getHeight((BlockView)getWorld(), (BlockPos)mutable));
/* 5075 */             if (e >= box.minY) {
/* 5076 */               bl2 = true;
/* 5077 */               d = Math.max(e - box.minY, d);
/* 5078 */               if (bl) {
/* 5079 */                 Vec3d vec3d2 = fluidState.getVelocity((BlockView)getWorld(), (BlockPos)mutable);
/* 5080 */                 if (d < 0.4D) {
/* 5081 */                   vec3d2 = vec3d2.multiply(d);
/*      */                 }
/*      */                 
/* 5084 */                 vec3d = vec3d.add(vec3d2);
/* 5085 */                 o++;
/*      */               } 
/*      */             } 
/*      */           } 
/*      */         } 
/*      */       } 
/*      */     } 
/*      */     
/* 5093 */     if (vec3d.length() > 0.0D) {
/* 5094 */       if (o > 0) {
/* 5095 */         vec3d = vec3d.multiply(1.0D / o);
/*      */       }
/*      */       
/* 5098 */       if (!(this instanceof PlayerEntity)) {
/* 5099 */         vec3d = vec3d.normalize();
/*      */       }
/*      */       
/* 5102 */       Vec3d vec3d3 = getVelocity();
/* 5103 */       vec3d = vec3d.multiply(speed);
/* 5104 */       double f = 0.003D;
/* 5105 */       if (Math.abs(vec3d3.x) < 0.003D && Math.abs(vec3d3.z) < 0.003D && vec3d.length() < 0.0045000000000000005D) {
/* 5106 */         vec3d = vec3d.normalize().multiply(0.0045000000000000005D);
/*      */       }
/*      */       
/* 5109 */       setVelocity(getVelocity().add(vec3d));
/*      */     } 
/*      */     
/* 5112 */     this.fluidHeight.put(tag, d);
/* 5113 */     return bl2;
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
/*      */   public boolean isRegionUnloaded() {
/* 5126 */     Box box = getBoundingBox().expand(1.0D);
/* 5127 */     int i = MathHelper.floor(box.minX);
/* 5128 */     int j = MathHelper.ceil(box.maxX);
/* 5129 */     int k = MathHelper.floor(box.minZ);
/* 5130 */     int l = MathHelper.ceil(box.maxZ);
/* 5131 */     return !getWorld().isRegionLoaded(i, k, j, l);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public double getFluidHeight(TagKey<Fluid> fluid) {
/* 5138 */     return this.fluidHeight.getDouble(fluid);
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
/*      */   public double getSwimHeight() {
/* 5155 */     return (getStandingEyeHeight() < 0.4D) ? 0.0D : 0.4D;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final float getWidth() {
/* 5162 */     return this.dimensions.width();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public final float getHeight() {
/* 5169 */     return this.dimensions.height();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Packet<ClientPlayPacketListener> createSpawnPacket(EntityTrackerEntry entityTrackerEntry) {
/* 5179 */     return (Packet<ClientPlayPacketListener>)new EntitySpawnS2CPacket(this, entityTrackerEntry);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public EntityDimensions getDimensions(EntityPose pose) {
/* 5189 */     return this.type.getDimensions();
/*      */   }
/*      */   
/*      */   public final EntityAttachments getAttachments() {
/* 5193 */     return this.dimensions.attachments();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Vec3d getPos() {
/* 5204 */     return this.pos;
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
/*      */   public Vec3d getSyncedPos() {
/* 5218 */     return getPos();
/*      */   }
/*      */ 
/*      */   
/*      */   public BlockPos getBlockPos() {
/* 5223 */     return this.blockPos;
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
/*      */   public BlockState getBlockStateAtPos() {
/* 5236 */     if (this.stateAtPos == null) {
/* 5237 */       this.stateAtPos = getWorld().getBlockState(getBlockPos());
/*      */     }
/*      */     
/* 5240 */     return this.stateAtPos;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ChunkPos getChunkPos() {
/* 5247 */     return this.chunkPos;
/*      */   }
/*      */   
/*      */   public Vec3d getVelocity() {
/* 5251 */     return this.velocity;
/*      */   }
/*      */   
/*      */   public void setVelocity(Vec3d velocity) {
/* 5255 */     this.velocity = velocity;
/*      */   }
/*      */   
/*      */   public void addVelocityInternal(Vec3d velocity) {
/* 5259 */     setVelocity(getVelocity().add(velocity));
/*      */   }
/*      */   
/*      */   public void setVelocity(double x, double y, double z) {
/* 5263 */     setVelocity(new Vec3d(x, y, z));
/*      */   }
/*      */   
/*      */   public final int getBlockX() {
/* 5267 */     return this.blockPos.getX();
/*      */   }
/*      */   
/*      */   public final double getX() {
/* 5271 */     return this.pos.x;
/*      */   }
/*      */   
/*      */   public double getBodyX(double widthScale) {
/* 5275 */     return this.pos.x + getWidth() * widthScale;
/*      */   }
/*      */   
/*      */   public double getParticleX(double widthScale) {
/* 5279 */     return getBodyX((2.0D * this.random.nextDouble() - 1.0D) * widthScale);
/*      */   }
/*      */   
/*      */   public final int getBlockY() {
/* 5283 */     return this.blockPos.getY();
/*      */   }
/*      */   
/*      */   public final double getY() {
/* 5287 */     return this.pos.y;
/*      */   }
/*      */   
/*      */   public double getBodyY(double heightScale) {
/* 5291 */     return this.pos.y + getHeight() * heightScale;
/*      */   }
/*      */   
/*      */   public double getRandomBodyY() {
/* 5295 */     return getBodyY(this.random.nextDouble());
/*      */   }
/*      */   
/*      */   public double getEyeY() {
/* 5299 */     return this.pos.y + this.standingEyeHeight;
/*      */   }
/*      */   
/*      */   public final int getBlockZ() {
/* 5303 */     return this.blockPos.getZ();
/*      */   }
/*      */   
/*      */   public final double getZ() {
/* 5307 */     return this.pos.z;
/*      */   }
/*      */   
/*      */   public double getBodyZ(double widthScale) {
/* 5311 */     return this.pos.z + getWidth() * widthScale;
/*      */   }
/*      */   
/*      */   public double getParticleZ(double widthScale) {
/* 5315 */     return getBodyZ((2.0D * this.random.nextDouble() - 1.0D) * widthScale);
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
/*      */   public final void setPos(double x, double y, double z) {
/* 5329 */     if (this.pos.x != x || this.pos.y != y || this.pos.z != z) {
/* 5330 */       this.pos = new Vec3d(x, y, z);
/* 5331 */       int i = MathHelper.floor(x);
/* 5332 */       int j = MathHelper.floor(y);
/* 5333 */       int k = MathHelper.floor(z);
/* 5334 */       if (i != this.blockPos.getX() || j != this.blockPos.getY() || k != this.blockPos.getZ()) {
/* 5335 */         this.blockPos = new BlockPos(i, j, k);
/* 5336 */         this.stateAtPos = null;
/* 5337 */         if (ChunkSectionPos.getSectionCoord(i) != this.chunkPos.x || ChunkSectionPos.getSectionCoord(k) != this.chunkPos.z) {
/* 5338 */           this.chunkPos = new ChunkPos(this.blockPos);
/*      */         }
/*      */       } 
/*      */       
/* 5342 */       this.changeListener.updateEntityPosition();
/* 5343 */       if (!this.firstUpdate) { World world = this.world; if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (!isRemoved()) {
/* 5344 */             Entity entity = this; if (entity instanceof ServerWaypoint) { ServerWaypoint serverWaypoint = (ServerWaypoint)entity; if (serverWaypoint.hasWaypoint()) {
/* 5345 */                 serverWorld.getWaypointHandler().onUpdate(serverWaypoint);
/*      */               } }
/*      */             
/* 5348 */             entity = this; if (entity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity; if (serverPlayerEntity.canReceiveWaypoints() && serverPlayerEntity.networkHandler != null) {
/* 5349 */                 serverWorld.getWaypointHandler().updatePlayerPos(serverPlayerEntity);
/*      */               } }
/*      */           
/*      */           }  }
/*      */          }
/*      */     
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void checkDespawn() {}
/*      */ 
/*      */ 
/*      */   
/*      */   public Vec3d[] getHeldQuadLeashOffsets() {
/* 5366 */     return Leashable.createQuadLeashOffsets(this, 0.0D, 0.5D, 0.5D, 0.0D);
/*      */   }
/*      */   
/*      */   public boolean hasQuadLeashAttachmentPoints() {
/* 5370 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void tickHeldLeash(Leashable leashedEntity) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void onHeldLeashUpdate(Leashable heldLeashable) {}
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Vec3d getLeashPos(float tickProgress) {
/* 5389 */     return getLerpedPos(tickProgress).add(0.0D, this.standingEyeHeight * 0.7D, 0.0D);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void onSpawnPacket(EntitySpawnS2CPacket packet) {
/* 5399 */     int i = packet.getEntityId();
/* 5400 */     double d = packet.getX();
/* 5401 */     double e = packet.getY();
/* 5402 */     double f = packet.getZ();
/* 5403 */     updateTrackedPosition(d, e, f);
/* 5404 */     refreshPositionAndAngles(d, e, f, packet.getYaw(), packet.getPitch());
/* 5405 */     setId(i);
/* 5406 */     setUuid(packet.getUuid());
/* 5407 */     Vec3d vec3d = new Vec3d(packet.getVelocityX(), packet.getVelocityY(), packet.getVelocityZ());
/* 5408 */     setVelocity(vec3d);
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
/*      */   @Nullable
/*      */   public ItemStack getPickBlockStack() {
/* 5423 */     return null;
/*      */   }
/*      */   
/*      */   public void setInPowderSnow(boolean inPowderSnow) {
/* 5427 */     this.inPowderSnow = inPowderSnow;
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
/*      */   public boolean canFreeze() {
/* 5439 */     return !getType().isIn(EntityTypeTags.FREEZE_IMMUNE_ENTITY_TYPES);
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
/*      */   public boolean shouldEscapePowderSnow() {
/* 5452 */     return (getFrozenTicks() > 0);
/*      */   }
/*      */   
/*      */   public float getYaw() {
/* 5456 */     return this.yaw;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float getBodyYaw() {
/* 5465 */     return getYaw();
/*      */   }
/*      */   
/*      */   public void setYaw(float yaw) {
/* 5469 */     if (!Float.isFinite(yaw)) {
/* 5470 */       Util.logErrorOrPause("Invalid entity rotation: " + yaw + ", discarding."); return;
/*      */     } 
/* 5472 */     this.yaw = yaw;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getPitch() {
/* 5477 */     return this.pitch;
/*      */   }
/*      */   
/*      */   public void setPitch(float pitch) {
/* 5481 */     if (!Float.isFinite(pitch)) {
/* 5482 */       Util.logErrorOrPause("Invalid entity rotation: " + pitch + ", discarding."); return;
/*      */     } 
/* 5484 */     this.pitch = Math.clamp(pitch % 360.0F, -90.0F, 90.0F);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean canSprintAsVehicle() {
/* 5489 */     return false;
/*      */   }
/*      */   
/*      */   public float getStepHeight() {
/* 5493 */     return 0.0F;
/*      */   }
/*      */ 
/*      */   
/*      */   public void onExplodedBy(@Nullable Entity entity) {}
/*      */ 
/*      */   
/*      */   public final boolean isRemoved() {
/* 5501 */     return (this.removalReason != null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public RemovalReason getRemovalReason() {
/* 5509 */     return this.removalReason;
/*      */   }
/*      */ 
/*      */   
/*      */   public final void setRemoved(RemovalReason reason) {
/* 5514 */     if (this.removalReason == null) {
/* 5515 */       this.removalReason = reason;
/*      */     }
/*      */     
/* 5518 */     if (this.removalReason.shouldDestroy()) {
/* 5519 */       stopRiding();
/*      */     }
/*      */     
/* 5522 */     getPassengerList().forEach(Entity::stopRiding);
/* 5523 */     this.changeListener.remove(reason);
/* 5524 */     onRemove(reason);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void unsetRemoved() {
/* 5533 */     this.removalReason = null;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setChangeListener(EntityChangeListener changeListener) {
/* 5538 */     this.changeListener = changeListener;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean shouldSave() {
/* 5543 */     if (this.removalReason != null && !this.removalReason.shouldSave()) {
/* 5544 */       return false;
/*      */     }
/* 5546 */     return hasVehicle() ? false : ((!hasPassengers() || !hasPlayerRider()));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isPlayer() {
/* 5552 */     return false;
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
/*      */   public boolean canModifyAt(ServerWorld world, BlockPos pos) {
/* 5569 */     return true;
/*      */   }
/*      */   
/*      */   public boolean isFlyingVehicle() {
/* 5573 */     return false;
/*      */   }
/*      */   
/*      */   public World getWorld() {
/* 5577 */     return this.world;
/*      */   }
/*      */   
/*      */   protected void setWorld(World world) {
/* 5581 */     this.world = world;
/*      */   }
/*      */   
/*      */   public DamageSources getDamageSources() {
/* 5585 */     return getWorld().getDamageSources();
/*      */   }
/*      */   
/*      */   public DynamicRegistryManager getRegistryManager() {
/* 5589 */     return getWorld().getRegistryManager();
/*      */   }
/*      */   
/*      */   protected void lerpPosAndRotation(int step, double x, double y, double z, double yaw, double pitch) {
/* 5593 */     double d = 1.0D / step;
/* 5594 */     double e = MathHelper.lerp(d, getX(), x);
/* 5595 */     double f = MathHelper.lerp(d, getY(), y);
/* 5596 */     double g = MathHelper.lerp(d, getZ(), z);
/* 5597 */     float h = (float)MathHelper.lerpAngleDegrees(d, getYaw(), yaw);
/* 5598 */     float i = (float)MathHelper.lerp(d, getPitch(), pitch);
/* 5599 */     setPosition(e, f, g);
/* 5600 */     setRotation(h, i);
/*      */   }
/*      */   
/*      */   public Random getRandom() {
/* 5604 */     return this.random;
/*      */   }
/*      */   
/*      */   public Vec3d getMovement() {
/* 5608 */     LivingEntity livingEntity = getControllingPassenger(); if (livingEntity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)livingEntity; if (isAlive()) return playerEntity.getMovement();  }  return getVelocity();
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public ItemStack getWeaponStack() {
/* 5613 */     return null;
/*      */   }
/*      */   
/*      */   public Optional<RegistryKey<LootTable>> getLootTableKey() {
/* 5617 */     return this.type.getLootTableKey();
/*      */   }
/*      */   
/*      */   protected void copyComponentsFrom(ComponentsAccess from) {
/* 5621 */     copyComponentFrom(from, DataComponentTypes.CUSTOM_NAME);
/* 5622 */     copyComponentFrom(from, DataComponentTypes.CUSTOM_DATA);
/*      */   }
/*      */   
/*      */   public final void copyComponentsFrom(ItemStack stack) {
/* 5626 */     copyComponentsFrom((ComponentsAccess)stack.getComponents());
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public <T> T get(ComponentType<? extends T> type) {
/* 5632 */     if (type == DataComponentTypes.CUSTOM_NAME) {
/* 5633 */       return castComponentValue((ComponentType)type, getCustomName());
/*      */     }
/* 5635 */     return (type == DataComponentTypes.CUSTOM_DATA) ? castComponentValue((ComponentType)type, this.customData) : null;
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   @Contract("_,!null->!null;_,_->_")
/*      */   protected static <T> T castComponentValue(ComponentType<T> type, @Nullable Object value) {
/* 5642 */     return (T)value;
/*      */   }
/*      */   
/*      */   public <T> void setComponent(ComponentType<T> type, T value) {
/* 5646 */     setApplicableComponent(type, value);
/*      */   }
/*      */   
/*      */   protected <T> boolean setApplicableComponent(ComponentType<T> type, T value) {
/* 5650 */     if (type == DataComponentTypes.CUSTOM_NAME) {
/* 5651 */       setCustomName(castComponentValue(DataComponentTypes.CUSTOM_NAME, value));
/* 5652 */       return true;
/* 5653 */     }  if (type == DataComponentTypes.CUSTOM_DATA) {
/* 5654 */       this.customData = castComponentValue(DataComponentTypes.CUSTOM_DATA, value);
/* 5655 */       return true;
/*      */     } 
/* 5657 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   protected <T> boolean copyComponentFrom(ComponentsAccess from, ComponentType<T> type) {
/* 5662 */     T object = (T)from.get(type);
/* 5663 */     return (object != null) ? setApplicableComponent(type, object) : false;
/*      */   }
/*      */   
/*      */   private static final class ErrorReporterContext extends Record implements ErrorReporter.Context { private final Entity entity;
/*      */     
/*      */     ErrorReporterContext(Entity entity) {
/*      */       this.entity = entity;
/*      */     }
/*      */     
/*      */     public String getName() {
/* 5673 */       return this.entity.toString();
/*      */     }
/*      */     public final String toString() {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/Entity$ErrorReporterContext;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/entity/Entity$ErrorReporterContext;
/*      */     }
/*      */     public final int hashCode() {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/Entity$ErrorReporterContext;)I
/*      */       //   6: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/entity/Entity$ErrorReporterContext;
/*      */     }
/*      */     public final boolean equals(Object object) {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/Entity$ErrorReporterContext;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lnet/minecraft/entity/Entity$ErrorReporterContext;
/*      */       //   0	8	1	object	Ljava/lang/Object;
/*      */     }
/*      */     public Entity entity() {
/*      */       return this.entity;
/*      */     } }
/*      */   public enum MoveEffect { NONE(false, false),
/*      */     SOUNDS(true, false),
/*      */     EVENTS(false, true),
/*      */     ALL(true, true); final boolean sounds; final boolean events;
/*      */     
/*      */     MoveEffect(boolean sounds, boolean events) {
/* 5693 */       this.sounds = sounds;
/* 5694 */       this.events = events;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public boolean hasAny() {
/* 5702 */       return (this.events || this.sounds);
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public boolean emitsGameEvents() {
/* 5709 */       return this.events;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public boolean playsSounds() {
/* 5716 */       return this.sounds;
/*      */     } }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public enum RemovalReason
/*      */   {
/*      */     KILLED(true, false),
/*      */     DISCARDED(true, false),
/*      */     UNLOADED_TO_CHUNK(false, true),
/*      */     UNLOADED_WITH_PLAYER(false, false),
/*      */     CHANGED_DIMENSION(false, false);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     private final boolean destroy;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     private final boolean save;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     RemovalReason(boolean destroy, boolean save) {
/* 5762 */       this.destroy = destroy;
/* 5763 */       this.save = save;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public boolean shouldDestroy() {
/* 5772 */       return this.destroy;
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*      */     public boolean shouldSave() {
/* 5779 */       return this.save; } } public ErrorReporter.Context getErrorReporterContext() { return new ErrorReporterContext(this); }
/*      */ 
/*      */   
/*      */   protected abstract void initDataTracker(DataTracker.Builder paramBuilder);
/*      */   
/*      */   public abstract boolean damage(ServerWorld paramServerWorld, DamageSource paramDamageSource, float paramFloat);
/*      */   
/*      */   protected abstract void readCustomData(ReadView paramReadView);
/*      */   
/*      */   protected abstract void writeCustomData(WriteView paramWriteView);
/*      */   
/*      */   private static final class QueuedCollisionCheck extends Record {
/*      */     final Vec3d from;
/*      */     final Vec3d to;
/*      */     final boolean axisIndependant;
/*      */     
/*      */     QueuedCollisionCheck(Vec3d vec3d, Vec3d vec3d2, boolean bl) {
/*      */       this.from = vec3d;
/*      */       this.to = vec3d2;
/*      */       this.axisIndependant = bl;
/*      */     }
/*      */     
/*      */     public final String toString() {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/Entity$QueuedCollisionCheck;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/entity/Entity$QueuedCollisionCheck;
/*      */     }
/*      */     
/*      */     public final int hashCode() {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/Entity$QueuedCollisionCheck;)I
/*      */       //   6: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/entity/Entity$QueuedCollisionCheck;
/*      */     }
/*      */     
/*      */     public final boolean equals(Object object) {
/*      */       // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/Entity$QueuedCollisionCheck;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lnet/minecraft/entity/Entity$QueuedCollisionCheck;
/*      */       //   0	8	1	object	Ljava/lang/Object;
/*      */     }
/*      */     
/*      */     public Vec3d from() {
/*      */       return this.from;
/*      */     }
/*      */     
/*      */     public Vec3d to() {
/*      */       return this.to;
/*      */     }
/*      */     
/*      */     public boolean axisIndependant() {
/*      */       return this.axisIndependant;
/*      */     }
/*      */   }
/*      */   
/*      */   @FunctionalInterface
/*      */   public static interface PositionUpdater {
/*      */     void accept(Entity param1Entity, double param1Double1, double param1Double2, double param1Double3);
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\Entity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */