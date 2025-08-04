/*      */ package net.minecraft.entity;
/*      */ 
/*      */ import com.google.common.annotations.VisibleForTesting;
/*      */ import com.google.common.base.Objects;
/*      */ import com.google.common.collect.ImmutableList;
/*      */ import com.google.common.collect.Lists;
/*      */ import com.google.common.collect.Maps;
/*      */ import com.mojang.datafixers.util.Pair;
/*      */ import com.mojang.logging.LogUtils;
/*      */ import com.mojang.serialization.Codec;
/*      */ import com.mojang.serialization.DataResult;
/*      */ import com.mojang.serialization.Dynamic;
/*      */ import com.mojang.serialization.DynamicOps;
/*      */ import com.mojang.serialization.JavaOps;
/*      */ import it.unimi.dsi.fastutil.doubles.DoubleDoubleImmutablePair;
/*      */ import it.unimi.dsi.fastutil.objects.ObjectArrayList;
/*      */ import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
/*      */ import it.unimi.dsi.fastutil.objects.Reference2ObjectMap;
/*      */ import java.util.Collection;
/*      */ import java.util.ConcurrentModificationException;
/*      */ import java.util.EnumMap;
/*      */ import java.util.Iterator;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.Objects;
/*      */ import java.util.Optional;
/*      */ import java.util.Set;
/*      */ import java.util.UUID;
/*      */ import java.util.function.BiConsumer;
/*      */ import java.util.function.Function;
/*      */ import java.util.function.Predicate;
/*      */ import java.util.function.Supplier;
/*      */ import net.minecraft.advancement.criterion.Criteria;
/*      */ import net.minecraft.block.BedBlock;
/*      */ import net.minecraft.block.BlockState;
/*      */ import net.minecraft.block.Blocks;
/*      */ import net.minecraft.block.HoneyBlock;
/*      */ import net.minecraft.block.LadderBlock;
/*      */ import net.minecraft.block.PowderSnowBlock;
/*      */ import net.minecraft.block.TrapdoorBlock;
/*      */ import net.minecraft.command.argument.EntityAnchorArgumentType;
/*      */ import net.minecraft.component.DataComponentTypes;
/*      */ import net.minecraft.component.type.AttributeModifierSlot;
/*      */ import net.minecraft.component.type.BlocksAttacksComponent;
/*      */ import net.minecraft.component.type.DeathProtectionComponent;
/*      */ import net.minecraft.component.type.EquippableComponent;
/*      */ import net.minecraft.component.type.WeaponComponent;
/*      */ import net.minecraft.enchantment.Enchantment;
/*      */ import net.minecraft.enchantment.EnchantmentHelper;
/*      */ import net.minecraft.enchantment.effect.EnchantmentLocationBasedEffect;
/*      */ import net.minecraft.entity.ai.brain.Brain;
/*      */ import net.minecraft.entity.attribute.AttributeContainer;
/*      */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*      */ import net.minecraft.entity.attribute.DefaultAttributeRegistry;
/*      */ import net.minecraft.entity.attribute.EntityAttribute;
/*      */ import net.minecraft.entity.attribute.EntityAttributeInstance;
/*      */ import net.minecraft.entity.attribute.EntityAttributeModifier;
/*      */ import net.minecraft.entity.attribute.EntityAttributes;
/*      */ import net.minecraft.entity.damage.DamageSource;
/*      */ import net.minecraft.entity.damage.DamageTracker;
/*      */ import net.minecraft.entity.damage.DamageTypes;
/*      */ import net.minecraft.entity.data.DataTracker;
/*      */ import net.minecraft.entity.data.TrackedData;
/*      */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*      */ import net.minecraft.entity.effect.StatusEffect;
/*      */ import net.minecraft.entity.effect.StatusEffectInstance;
/*      */ import net.minecraft.entity.effect.StatusEffectUtil;
/*      */ import net.minecraft.entity.effect.StatusEffects;
/*      */ import net.minecraft.entity.mob.ElytraFlightController;
/*      */ import net.minecraft.entity.mob.PathAwareEntity;
/*      */ import net.minecraft.entity.passive.WolfEntity;
/*      */ import net.minecraft.entity.player.PlayerEntity;
/*      */ import net.minecraft.entity.projectile.PersistentProjectileEntity;
/*      */ import net.minecraft.entity.projectile.ProjectileEntity;
/*      */ import net.minecraft.fluid.Fluid;
/*      */ import net.minecraft.fluid.FluidState;
/*      */ import net.minecraft.inventory.StackReference;
/*      */ import net.minecraft.item.Item;
/*      */ import net.minecraft.item.ItemConvertible;
/*      */ import net.minecraft.item.ItemStack;
/*      */ import net.minecraft.item.Items;
/*      */ import net.minecraft.loot.LootTable;
/*      */ import net.minecraft.loot.context.LootContextParameters;
/*      */ import net.minecraft.loot.context.LootContextTypes;
/*      */ import net.minecraft.loot.context.LootWorldContext;
/*      */ import net.minecraft.nbt.NbtElement;
/*      */ import net.minecraft.nbt.NbtOps;
/*      */ import net.minecraft.network.packet.Packet;
/*      */ import net.minecraft.network.packet.s2c.play.EntityAnimationS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.EntityEquipmentUpdateS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.EntityStatusEffectS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.ItemPickupAnimationS2CPacket;
/*      */ import net.minecraft.network.packet.s2c.play.RemoveEntityStatusEffectS2CPacket;
/*      */ import net.minecraft.particle.BlockStateParticleEffect;
/*      */ import net.minecraft.particle.ItemStackParticleEffect;
/*      */ import net.minecraft.particle.ParticleEffect;
/*      */ import net.minecraft.particle.ParticleTypes;
/*      */ import net.minecraft.registry.RegistryKey;
/*      */ import net.minecraft.registry.entry.RegistryEntry;
/*      */ import net.minecraft.registry.tag.BlockTags;
/*      */ import net.minecraft.registry.tag.DamageTypeTags;
/*      */ import net.minecraft.registry.tag.EntityTypeTags;
/*      */ import net.minecraft.registry.tag.FluidTags;
/*      */ import net.minecraft.registry.tag.ItemTags;
/*      */ import net.minecraft.registry.tag.TagKey;
/*      */ import net.minecraft.scoreboard.Scoreboard;
/*      */ import net.minecraft.scoreboard.Team;
/*      */ import net.minecraft.server.network.ServerPlayerEntity;
/*      */ import net.minecraft.server.network.ServerWaypointHandler;
/*      */ import net.minecraft.server.world.ServerChunkManager;
/*      */ import net.minecraft.server.world.ServerWorld;
/*      */ import net.minecraft.sound.BlockSoundGroup;
/*      */ import net.minecraft.sound.SoundCategory;
/*      */ import net.minecraft.sound.SoundEvent;
/*      */ import net.minecraft.sound.SoundEvents;
/*      */ import net.minecraft.stat.Stats;
/*      */ import net.minecraft.state.property.Property;
/*      */ import net.minecraft.storage.ReadView;
/*      */ import net.minecraft.storage.WriteView;
/*      */ import net.minecraft.util.Arm;
/*      */ import net.minecraft.util.Hand;
/*      */ import net.minecraft.util.Identifier;
/*      */ import net.minecraft.util.Util;
/*      */ import net.minecraft.util.hit.HitResult;
/*      */ import net.minecraft.util.math.BlockPos;
/*      */ import net.minecraft.util.math.Box;
/*      */ import net.minecraft.util.math.Direction;
/*      */ import net.minecraft.util.math.MathHelper;
/*      */ import net.minecraft.util.math.Vec3d;
/*      */ import net.minecraft.util.math.Vec3i;
/*      */ import net.minecraft.util.profiler.Profiler;
/*      */ import net.minecraft.util.profiler.Profilers;
/*      */ import net.minecraft.util.shape.VoxelShape;
/*      */ import net.minecraft.util.shape.VoxelShapes;
/*      */ import net.minecraft.world.BlockLocating;
/*      */ import net.minecraft.world.BlockView;
/*      */ import net.minecraft.world.CollisionView;
/*      */ import net.minecraft.world.Difficulty;
/*      */ import net.minecraft.world.GameRules;
/*      */ import net.minecraft.world.RaycastContext;
/*      */ import net.minecraft.world.World;
/*      */ import net.minecraft.world.WorldView;
/*      */ import net.minecraft.world.entity.EntityQueriable;
/*      */ import net.minecraft.world.event.GameEvent;
/*      */ import net.minecraft.world.waypoint.ServerWaypoint;
/*      */ import net.minecraft.world.waypoint.Waypoint;
/*      */ import org.jetbrains.annotations.Contract;
/*      */ import org.jetbrains.annotations.NotNull;
/*      */ import org.jetbrains.annotations.Nullable;
/*      */ import org.slf4j.Logger;
/*      */ 
/*      */ 
/*      */ public abstract class LivingEntity
/*      */   extends Entity
/*      */   implements Attackable, ServerWaypoint
/*      */ {
/*      */   private static final Logger LOGGER = LogUtils.getLogger();
/*      */   private static final String ACTIVE_EFFECTS_KEY = "active_effects";
/*      */   public static final String ATTRIBUTES_KEY = "attributes";
/*      */   public static final String SLEEPING_POS_KEY = "sleeping_pos";
/*      */   public static final String EQUIPMENT_KEY = "equipment";
/*      */   public static final String BRAIN_KEY = "Brain";
/*      */   public static final String FALL_FLYING_KEY = "FallFlying";
/*      */   public static final String HURT_TIME_KEY = "HurtTime";
/*      */   public static final String DEATH_TIME_KEY = "DeathTime";
/*      */   public static final String HURT_BY_TIMESTAMP_KEY = "HurtByTimestamp";
/*      */   public static final String HEALTH_KEY = "Health";
/*      */   private static final Identifier POWDER_SNOW_SPEED_MODIFIER_ID = Identifier.ofVanilla("powder_snow");
/*      */   private static final Identifier SPRINTING_SPEED_MODIFIER_ID = Identifier.ofVanilla("sprinting");
/*      */   private static final EntityAttributeModifier SPRINTING_SPEED_BOOST = new EntityAttributeModifier(SPRINTING_SPEED_MODIFIER_ID, 0.30000001192092896D, EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
/*      */   public static final int EQUIPMENT_SLOT_ID = 98;
/*      */   public static final int field_30072 = 100;
/*      */   public static final int field_48827 = 105;
/*      */   public static final int field_55952 = 106;
/*      */   public static final int GLOWING_FLAG = 6;
/*      */   public static final int field_30074 = 100;
/*      */   private static final int field_30078 = 40;
/*      */   public static final double field_30075 = 0.003D;
/*      */   public static final double GRAVITY = 0.08D;
/*      */   public static final int DEATH_TICKS = 20;
/*      */   protected static final float field_56256 = 0.98F;
/*      */   private static final int field_30080 = 10;
/*      */   private static final int field_30081 = 2;
/*      */   public static final float field_44874 = 0.42F;
/*      */   private static final double MAX_ENTITY_VIEWING_DISTANCE = 128.0D;
/*      */   protected static final int USING_ITEM_FLAG = 1;
/*      */   protected static final int OFF_HAND_ACTIVE_FLAG = 2;
/*      */   protected static final int USING_RIPTIDE_FLAG = 4;
/*      */   protected static final TrackedData<Byte> LIVING_FLAGS = DataTracker.registerData(LivingEntity.class, TrackedDataHandlerRegistry.BYTE);
/*      */   private static final TrackedData<Float> HEALTH = DataTracker.registerData(LivingEntity.class, TrackedDataHandlerRegistry.FLOAT);
/*      */   private static final TrackedData<List<ParticleEffect>> POTION_SWIRLS = DataTracker.registerData(LivingEntity.class, TrackedDataHandlerRegistry.PARTICLE_LIST);
/*      */   private static final TrackedData<Boolean> POTION_SWIRLS_AMBIENT = DataTracker.registerData(LivingEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*      */   private static final TrackedData<Integer> STUCK_ARROW_COUNT = DataTracker.registerData(LivingEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*      */   private static final TrackedData<Integer> STINGER_COUNT = DataTracker.registerData(LivingEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*      */   private static final TrackedData<Optional<BlockPos>> SLEEPING_POSITION = DataTracker.registerData(LivingEntity.class, TrackedDataHandlerRegistry.OPTIONAL_BLOCK_POS);
/*      */   private static final int field_49793 = 15;
/*      */   protected static final EntityDimensions SLEEPING_DIMENSIONS = EntityDimensions.fixed(0.2F, 0.2F).withEyeHeight(0.2F);
/*      */   public static final float BABY_SCALE_FACTOR = 0.5F;
/*      */   public static final float field_47756 = 0.5F;
/*      */   public static final Predicate<LivingEntity> NOT_WEARING_GAZE_DISGUISE_PREDICATE;
/*      */   private static final Dynamic<?> BRAIN = new Dynamic((DynamicOps)JavaOps.INSTANCE, Map.of("memories", Map.of()));
/*      */   private final AttributeContainer attributes;
/*      */   private final DamageTracker damageTracker;
/*      */   private final Map<RegistryEntry<StatusEffect>, StatusEffectInstance> activeStatusEffects;
/*  207 */   private final Map<EquipmentSlot, ItemStack> lastEquipmentStacks = Util.mapEnum(EquipmentSlot.class, slot -> ItemStack.EMPTY); public boolean handSwinging; private boolean noDrag = false; public Hand preferredHand; public int handSwingTicks; public int stuckArrowTimer; public int stuckStingerTimer; public int hurtTime; public int maxHurtTime; public int deathTime; public float lastHandSwingProgress; public float handSwingProgress; protected int lastAttackedTicks; public final LimbAnimator limbAnimator = new LimbAnimator(); public final int defaultMaxHealth = 20; public float bodyYaw; public float lastBodyYaw; public float headYaw; public float lastHeadYaw; public final ElytraFlightController elytraFlightController = new ElytraFlightController(this); @Nullable protected LazyEntityReference<PlayerEntity> attackingPlayer; protected int playerHitTimer; protected boolean dead; protected int despawnCounter; protected float lastDamageTaken; protected boolean jumping; public float sidewaysSpeed; public float upwardSpeed; public float forwardSpeed; protected PositionInterpolator interpolator = new PositionInterpolator(this); protected double serverHeadYaw; protected int headTrackingIncrements; private boolean effectsChanged = true; @Nullable private LazyEntityReference<LivingEntity> attackerReference; private int lastAttackedTime; @Nullable private LivingEntity attacking; private int lastAttackTime; private float movementSpeed; private int jumpingCooldown; private float absorptionAmount; protected ItemStack activeItemStack = ItemStack.EMPTY; protected int itemUseTimeLeft; protected int glidingTicks; private BlockPos lastBlockPos; private Optional<BlockPos> climbingPos = Optional.empty(); @Nullable private DamageSource lastDamageSource; private long lastDamageTime; protected int riptideTicks; protected float riptideAttackDamage; @Nullable protected ItemStack riptideStack; private float leaningPitch; private float lastLeaningPitch; protected Brain<?> brain; private boolean experienceDroppingDisabled; private final EnumMap<EquipmentSlot, Reference2ObjectMap<Enchantment, Set<EnchantmentLocationBasedEffect>>> locationBasedEnchantmentEffects = new EnumMap<>(EquipmentSlot.class); protected final EntityEquipment equipment; private Waypoint.Config waypointConfig = new Waypoint.Config();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected LivingEntity(EntityType<? extends LivingEntity> entityType, World world) {
/*  273 */     super(entityType, world); this.locationBasedEnchantmentEffects = new EnumMap<>(EquipmentSlot.class); this.waypointConfig = new Waypoint.Config();
/*  274 */     this.attributes = new AttributeContainer(DefaultAttributeRegistry.get(entityType));
/*  275 */     setHealth(getMaxHealth());
/*  276 */     this.equipment = createEquipment();
/*  277 */     this.intersectionChecked = true;
/*  278 */     refreshPosition();
/*  279 */     setYaw((float)(Math.random() * 6.2831854820251465D));
/*  280 */     this.headYaw = getYaw();
/*  281 */     this.brain = deserializeBrain(BRAIN);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Contract(pure = true)
/*      */   protected EntityEquipment createEquipment() {
/*  288 */     return new EntityEquipment();
/*      */   }
/*      */   
/*      */   public Brain<?> getBrain() {
/*  292 */     return this.brain;
/*      */   }
/*      */   
/*      */   protected Brain.Profile<?> createBrainProfile() {
/*  296 */     return Brain.createProfile((Collection)ImmutableList.of(), (Collection)ImmutableList.of());
/*      */   }
/*      */   
/*      */   protected Brain<?> deserializeBrain(Dynamic<?> dynamic) {
/*  300 */     return createBrainProfile().deserialize(dynamic);
/*      */   }
/*      */ 
/*      */   
/*      */   public void kill(ServerWorld world) {
/*  305 */     damage(world, getDamageSources().genericKill(), Float.MAX_VALUE);
/*      */   }
/*      */   
/*      */   public boolean canTarget(EntityType<?> type) {
/*  309 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void initDataTracker(DataTracker.Builder builder) {
/*  314 */     builder.add(LIVING_FLAGS, Byte.valueOf((byte)0));
/*  315 */     builder.add(POTION_SWIRLS, List.of());
/*  316 */     builder.add(POTION_SWIRLS_AMBIENT, Boolean.valueOf(false));
/*  317 */     builder.add(STUCK_ARROW_COUNT, Integer.valueOf(0));
/*  318 */     builder.add(STINGER_COUNT, Integer.valueOf(0));
/*  319 */     builder.add(HEALTH, Float.valueOf(1.0F));
/*  320 */     builder.add(SLEEPING_POSITION, Optional.empty());
/*      */   }
/*      */   
/*      */   public static DefaultAttributeContainer.Builder createLivingAttributes() {
/*  324 */     return DefaultAttributeContainer.builder()
/*  325 */       .add(EntityAttributes.MAX_HEALTH)
/*  326 */       .add(EntityAttributes.KNOCKBACK_RESISTANCE)
/*  327 */       .add(EntityAttributes.MOVEMENT_SPEED)
/*  328 */       .add(EntityAttributes.ARMOR)
/*  329 */       .add(EntityAttributes.ARMOR_TOUGHNESS)
/*  330 */       .add(EntityAttributes.MAX_ABSORPTION)
/*  331 */       .add(EntityAttributes.STEP_HEIGHT)
/*  332 */       .add(EntityAttributes.SCALE)
/*  333 */       .add(EntityAttributes.GRAVITY)
/*  334 */       .add(EntityAttributes.SAFE_FALL_DISTANCE)
/*  335 */       .add(EntityAttributes.FALL_DAMAGE_MULTIPLIER)
/*  336 */       .add(EntityAttributes.JUMP_STRENGTH)
/*  337 */       .add(EntityAttributes.OXYGEN_BONUS)
/*  338 */       .add(EntityAttributes.BURNING_TIME)
/*  339 */       .add(EntityAttributes.EXPLOSION_KNOCKBACK_RESISTANCE)
/*  340 */       .add(EntityAttributes.WATER_MOVEMENT_EFFICIENCY)
/*  341 */       .add(EntityAttributes.MOVEMENT_EFFICIENCY)
/*  342 */       .add(EntityAttributes.ATTACK_KNOCKBACK)
/*  343 */       .add(EntityAttributes.CAMERA_DISTANCE)
/*  344 */       .add(EntityAttributes.WAYPOINT_TRANSMIT_RANGE);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void fall(double heightDifference, boolean onGround, BlockState state, BlockPos landedPosition) {
/*  349 */     if (!isTouchingWater()) {
/*  350 */       checkWaterState();
/*      */     }
/*      */     
/*  353 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (onGround && this.fallDistance > 0.0D) {
/*  354 */         applyMovementEffects(serverWorld, landedPosition);
/*  355 */         double d = Math.max(0, MathHelper.floor(getUnsafeFallDistance(this.fallDistance)));
/*  356 */         if (d > 0.0D && !state.isAir()) {
/*  357 */           double e = getX();
/*  358 */           double f = getY();
/*  359 */           double g = getZ();
/*  360 */           BlockPos blockPos = getBlockPos();
/*  361 */           if (landedPosition.getX() != blockPos.getX() || landedPosition.getZ() != blockPos.getZ()) {
/*  362 */             double d1 = e - landedPosition.getX() - 0.5D;
/*  363 */             double i = g - landedPosition.getZ() - 0.5D;
/*  364 */             double j = Math.max(Math.abs(d1), Math.abs(i));
/*  365 */             e = landedPosition.getX() + 0.5D + d1 / j * 0.5D;
/*  366 */             g = landedPosition.getZ() + 0.5D + i / j * 0.5D;
/*      */           } 
/*      */           
/*  369 */           double h = Math.min(0.20000000298023224D + d / 15.0D, 2.5D);
/*  370 */           int k = (int)(150.0D * h);
/*  371 */           serverWorld.spawnParticles((ParticleEffect)new BlockStateParticleEffect(ParticleTypes.BLOCK, state), e, f, g, k, 0.0D, 0.0D, 0.0D, 0.15000000596046448D);
/*      */         } 
/*      */       }  }
/*      */     
/*  375 */     super.fall(heightDifference, onGround, state, landedPosition);
/*  376 */     if (onGround) {
/*  377 */       this.climbingPos = Optional.empty();
/*      */     }
/*      */   }
/*      */   
/*      */   public boolean canBreatheInWater() {
/*  382 */     return getType().isIn(EntityTypeTags.CAN_BREATHE_UNDER_WATER);
/*      */   }
/*      */   
/*      */   public float getLeaningPitch(float tickProgress) {
/*  386 */     return MathHelper.lerp(tickProgress, this.lastLeaningPitch, this.leaningPitch);
/*      */   }
/*      */   
/*      */   public boolean hasLandedInFluid() {
/*  390 */     return (getVelocity().getY() < 9.999999747378752E-6D && isInFluid());
/*      */   }
/*      */ 
/*      */   
/*      */   public void baseTick() {
/*  395 */     this.lastHandSwingProgress = this.handSwingProgress;
/*  396 */     if (this.firstUpdate) {
/*  397 */       getSleepingPosition().ifPresent(this::setPositionInBed);
/*      */     }
/*      */     
/*  400 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/*  401 */       EnchantmentHelper.onTick(serverWorld, this); }
/*      */ 
/*      */     
/*  404 */     super.baseTick();
/*  405 */     Profiler profiler = Profilers.get();
/*  406 */     profiler.push("livingEntityBaseTick");
/*  407 */     if (isFireImmune() || (getWorld()).isClient) {
/*  408 */       extinguish();
/*      */     }
/*      */     
/*  411 */     if (isAlive()) { World world1 = getWorld(); if (world1 instanceof ServerWorld) { ServerWorld serverWorld2 = (ServerWorld)world1;
/*  412 */         boolean bl = this instanceof PlayerEntity;
/*  413 */         if (isInsideWall()) {
/*  414 */           damage(serverWorld2, getDamageSources().inWall(), 1.0F);
/*  415 */         } else if (bl && !serverWorld2.getWorldBorder().contains(getBoundingBox())) {
/*  416 */           double d = serverWorld2.getWorldBorder().getDistanceInsideBorder(this) + serverWorld2.getWorldBorder().getSafeZone();
/*  417 */           if (d < 0.0D) {
/*  418 */             double e = serverWorld2.getWorldBorder().getDamagePerBlock();
/*  419 */             if (e > 0.0D) {
/*  420 */               damage(serverWorld2, getDamageSources().outsideBorder(), Math.max(1, MathHelper.floor(-d * e)));
/*      */             }
/*      */           } 
/*      */         } 
/*      */         
/*  425 */         if (isSubmergedIn(FluidTags.WATER) && !serverWorld2.getBlockState(BlockPos.ofFloored(getX(), getEyeY(), getZ())).isOf(Blocks.BUBBLE_COLUMN)) {
/*      */           
/*  427 */           boolean bl2 = (!canBreatheInWater() && !StatusEffectUtil.hasWaterBreathing(this) && (!bl || !(((PlayerEntity)this).getAbilities()).invulnerable));
/*  428 */           if (bl2) {
/*  429 */             setAir(getNextAirUnderwater(getAir()));
/*  430 */             if (getAir() == -20) {
/*  431 */               setAir(0);
/*  432 */               serverWorld2.sendEntityStatus(this, (byte)67);
/*  433 */               damage(serverWorld2, getDamageSources().drown(), 2.0F);
/*      */             } 
/*  435 */           } else if (getAir() < getMaxAir()) {
/*  436 */             setAir(getNextAirOnLand(getAir()));
/*      */           } 
/*      */           
/*  439 */           if (hasVehicle() && getVehicle() != null && getVehicle().shouldDismountUnderwater()) {
/*  440 */             stopRiding();
/*      */           }
/*  442 */         } else if (getAir() < getMaxAir()) {
/*  443 */           setAir(getNextAirOnLand(getAir()));
/*      */         } 
/*      */         
/*  446 */         BlockPos blockPos = getBlockPos();
/*  447 */         if (!Objects.equal(this.lastBlockPos, blockPos)) {
/*  448 */           this.lastBlockPos = blockPos;
/*  449 */           applyMovementEffects(serverWorld2, blockPos);
/*      */         }  }
/*      */        }
/*      */     
/*  453 */     if (this.hurtTime > 0) {
/*  454 */       this.hurtTime--;
/*      */     }
/*      */     
/*  457 */     if (this.timeUntilRegen > 0 && !(this instanceof ServerPlayerEntity)) {
/*  458 */       this.timeUntilRegen--;
/*      */     }
/*      */     
/*  461 */     if (isDead() && getWorld().shouldUpdatePostDeath(this)) {
/*  462 */       updatePostDeath();
/*      */     }
/*      */     
/*  465 */     if (this.playerHitTimer > 0) {
/*  466 */       this.playerHitTimer--;
/*      */     } else {
/*  468 */       this.attackingPlayer = null;
/*      */     } 
/*      */     
/*  471 */     if (this.attacking != null && !this.attacking.isAlive()) {
/*  472 */       this.attacking = null;
/*      */     }
/*      */     
/*  475 */     LivingEntity livingEntity = getAttacker();
/*  476 */     if (livingEntity != null) {
/*  477 */       if (!livingEntity.isAlive()) {
/*  478 */         setAttacker((LivingEntity)null);
/*  479 */       } else if (this.age - this.lastAttackedTime > 100) {
/*  480 */         setAttacker((LivingEntity)null);
/*      */       } 
/*      */     }
/*      */     
/*  484 */     tickStatusEffects();
/*  485 */     this.lastHeadYaw = this.headYaw;
/*  486 */     this.lastBodyYaw = this.bodyYaw;
/*  487 */     this.lastYaw = getYaw();
/*  488 */     this.lastPitch = getPitch();
/*  489 */     profiler.pop();
/*      */   }
/*      */ 
/*      */   
/*      */   protected float getVelocityMultiplier() {
/*  494 */     return MathHelper.lerp((float)getAttributeValue(EntityAttributes.MOVEMENT_EFFICIENCY), super.getVelocityMultiplier(), 1.0F);
/*      */   }
/*      */   
/*      */   public float getLuck() {
/*  498 */     return 0.0F;
/*      */   }
/*      */   
/*      */   protected void removePowderSnowSlow() {
/*  502 */     EntityAttributeInstance entityAttributeInstance = getAttributeInstance(EntityAttributes.MOVEMENT_SPEED);
/*  503 */     if (entityAttributeInstance == null)
/*  504 */       return;  if (entityAttributeInstance.getModifier(POWDER_SNOW_SPEED_MODIFIER_ID) != null) {
/*  505 */       entityAttributeInstance.removeModifier(POWDER_SNOW_SPEED_MODIFIER_ID);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   protected void addPowderSnowSlowIfNeeded() {
/*  511 */     if (!getLandingBlockState().isAir()) {
/*  512 */       int i = getFrozenTicks();
/*  513 */       if (i > 0) {
/*  514 */         EntityAttributeInstance entityAttributeInstance = getAttributeInstance(EntityAttributes.MOVEMENT_SPEED);
/*  515 */         if (entityAttributeInstance == null) {
/*      */           return;
/*      */         }
/*      */         
/*  519 */         float f = -0.05F * getFreezingScale();
/*  520 */         entityAttributeInstance.addTemporaryModifier(new EntityAttributeModifier(POWDER_SNOW_SPEED_MODIFIER_ID, f, EntityAttributeModifier.Operation.ADD_VALUE));
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   protected void applyMovementEffects(ServerWorld world, BlockPos pos) {
/*  526 */     EnchantmentHelper.applyLocationBasedEffects(world, this);
/*      */   }
/*      */   
/*      */   public boolean isBaby() {
/*  530 */     return false;
/*      */   }
/*      */   
/*      */   public float getScaleFactor() {
/*  534 */     return isBaby() ? 0.5F : 1.0F;
/*      */   }
/*      */   
/*      */   public final float getScale() {
/*  538 */     AttributeContainer attributeContainer = getAttributes();
/*  539 */     return (attributeContainer == null) ? 1.0F : clampScale((float)attributeContainer.getValue(EntityAttributes.SCALE));
/*      */   }
/*      */   
/*      */   protected float clampScale(float scale) {
/*  543 */     return scale;
/*      */   }
/*      */   
/*      */   public boolean shouldSwimInFluids() {
/*  547 */     return true;
/*      */   }
/*      */   
/*      */   protected void updatePostDeath() {
/*  551 */     this.deathTime++;
/*  552 */     if (this.deathTime >= 20 && !getWorld().isClient() && !isRemoved()) {
/*  553 */       getWorld().sendEntityStatus(this, (byte)60);
/*  554 */       remove(Entity.RemovalReason.KILLED);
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
/*      */   
/*      */   public boolean shouldDropExperience() {
/*  571 */     return !isBaby();
/*      */   }
/*      */   
/*      */   protected boolean shouldDropLoot() {
/*  575 */     return !isBaby();
/*      */   }
/*      */   protected int getNextAirUnderwater(int air) {
/*      */     double d;
/*  579 */     EntityAttributeInstance entityAttributeInstance = getAttributeInstance(EntityAttributes.OXYGEN_BONUS);
/*      */     
/*  581 */     if (entityAttributeInstance != null) {
/*  582 */       d = entityAttributeInstance.getValue();
/*      */     } else {
/*  584 */       d = 0.0D;
/*      */     } 
/*      */     
/*  587 */     return (d > 0.0D && this.random.nextDouble() >= 1.0D / (d + 1.0D)) ? air : (air - 1);
/*      */   }
/*      */   
/*      */   protected int getNextAirOnLand(int air) {
/*  591 */     return Math.min(air + 4, getMaxAir());
/*      */   }
/*      */   
/*      */   public final int getExperienceToDrop(ServerWorld world, @Nullable Entity attacker) {
/*  595 */     return EnchantmentHelper.getMobExperience(world, attacker, this, getExperienceToDrop(world));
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
/*      */   protected int getExperienceToDrop(ServerWorld world) {
/*  607 */     return 0;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean shouldAlwaysDropExperience() {
/*  618 */     return false;
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public LivingEntity getAttacker() {
/*  623 */     return LazyEntityReference.<LivingEntity>resolve(this.attackerReference, (EntityQueriable<? super LivingEntity>)getWorld(), LivingEntity.class);
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public PlayerEntity getAttackingPlayer() {
/*  628 */     return LazyEntityReference.<PlayerEntity>resolve(this.attackingPlayer, (EntityQueriable<? super PlayerEntity>)getWorld(), PlayerEntity.class);
/*      */   }
/*      */ 
/*      */   
/*      */   public LivingEntity getLastAttacker() {
/*  633 */     return getAttacker();
/*      */   }
/*      */   
/*      */   public int getLastAttackedTime() {
/*  637 */     return this.lastAttackedTime;
/*      */   }
/*      */   
/*      */   public void setAttacking(PlayerEntity attackingPlayer, int playerHitTimer) {
/*  641 */     setAttacking(new LazyEntityReference<>(attackingPlayer), playerHitTimer);
/*      */   }
/*      */   
/*      */   public void setAttacking(UUID attackingPlayer, int playerHitTimer) {
/*  645 */     setAttacking(new LazyEntityReference<>(attackingPlayer), playerHitTimer);
/*      */   }
/*      */   
/*      */   private void setAttacking(LazyEntityReference<PlayerEntity> attackingPlayer, int playerHitTimer) {
/*  649 */     this.attackingPlayer = attackingPlayer;
/*  650 */     this.playerHitTimer = playerHitTimer;
/*      */   }
/*      */   
/*      */   public void setAttacker(@Nullable LivingEntity attacker) {
/*  654 */     this.attackerReference = (attacker != null) ? new LazyEntityReference<>(attacker) : null;
/*  655 */     this.lastAttackedTime = this.age;
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public LivingEntity getAttacking() {
/*  660 */     return this.attacking;
/*      */   }
/*      */   
/*      */   public int getLastAttackTime() {
/*  664 */     return this.lastAttackTime;
/*      */   }
/*      */   
/*      */   public void onAttacking(Entity target) {
/*  668 */     if (target instanceof LivingEntity) {
/*  669 */       this.attacking = (LivingEntity)target;
/*      */     } else {
/*  671 */       this.attacking = null;
/*      */     } 
/*      */     
/*  674 */     this.lastAttackTime = this.age;
/*      */   }
/*      */   
/*      */   public int getDespawnCounter() {
/*  678 */     return this.despawnCounter;
/*      */   }
/*      */   
/*      */   public void setDespawnCounter(int despawnCounter) {
/*  682 */     this.despawnCounter = despawnCounter;
/*      */   }
/*      */   
/*      */   public boolean hasNoDrag() {
/*  686 */     return this.noDrag;
/*      */   }
/*      */   
/*      */   public void setNoDrag(boolean noDrag) {
/*  690 */     this.noDrag = noDrag;
/*      */   }
/*      */   
/*      */   protected boolean isArmorSlot(EquipmentSlot slot) {
/*  694 */     return true;
/*      */   }
/*      */   
/*      */   public void onEquipStack(EquipmentSlot slot, ItemStack oldStack, ItemStack newStack) {
/*  698 */     if (getWorld().isClient() || isSpectator())
/*  699 */       return;  if (ItemStack.areItemsAndComponentsEqual(oldStack, newStack) || this.firstUpdate)
/*  700 */       return;  EquippableComponent equippableComponent = (EquippableComponent)newStack.get(DataComponentTypes.EQUIPPABLE);
/*  701 */     if (!isSilent() && equippableComponent != null && slot == equippableComponent.slot()) {
/*  702 */       getWorld().playSound(null, getX(), getY(), getZ(), getEquipSound(slot, newStack, equippableComponent), getSoundCategory(), 1.0F, 1.0F, this.random.nextLong());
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
/*      */ 
/*      */     
/*  716 */     if (isArmorSlot(slot)) {
/*  717 */       emitGameEvent((equippableComponent != null) ? (RegistryEntry<GameEvent>)GameEvent.EQUIP : (RegistryEntry<GameEvent>)GameEvent.UNEQUIP);
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected RegistryEntry<SoundEvent> getEquipSound(EquipmentSlot slot, ItemStack stack, EquippableComponent equippableComponent) {
/*  724 */     return equippableComponent.equipSound();
/*      */   }
/*      */ 
/*      */   
/*      */   public void remove(Entity.RemovalReason reason) {
/*  729 */     if (reason == Entity.RemovalReason.KILLED || reason == Entity.RemovalReason.DISCARDED) { World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/*  730 */         onRemoval(serverWorld, reason); }
/*      */        }
/*      */     
/*  733 */     super.remove(reason);
/*  734 */     this.brain.forgetAll();
/*      */   }
/*      */ 
/*      */   
/*      */   public void onRemove(Entity.RemovalReason reason) {
/*  739 */     super.onRemove(reason);
/*  740 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/*  741 */       serverWorld.getWaypointHandler().onUntrack(this); }
/*      */   
/*      */   }
/*      */   
/*      */   protected void onRemoval(ServerWorld world, Entity.RemovalReason reason) {
/*  746 */     for (StatusEffectInstance statusEffectInstance : getStatusEffects()) {
/*  747 */       statusEffectInstance.onEntityRemoval(world, this, reason);
/*      */     }
/*      */     
/*  750 */     this.activeStatusEffects.clear();
/*      */   }
/*      */ 
/*      */   
/*      */   protected void writeCustomData(WriteView view) {
/*  755 */     view.putFloat("Health", getHealth());
/*  756 */     view.putShort("HurtTime", (short)this.hurtTime);
/*  757 */     view.putInt("HurtByTimestamp", this.lastAttackedTime);
/*  758 */     view.putShort("DeathTime", (short)this.deathTime);
/*  759 */     view.putFloat("AbsorptionAmount", getAbsorptionAmount());
/*  760 */     view.put("attributes", EntityAttributeInstance.Packed.LIST_CODEC, getAttributes().pack());
/*  761 */     if (!this.activeStatusEffects.isEmpty()) {
/*  762 */       view.put("active_effects", StatusEffectInstance.CODEC.listOf(), List.copyOf(this.activeStatusEffects.values()));
/*      */     }
/*      */     
/*  765 */     view.putBoolean("FallFlying", isGliding());
/*  766 */     getSleepingPosition().ifPresent(pos -> writeView.put("sleeping_pos", BlockPos.CODEC, pos));
/*  767 */     DataResult<Dynamic<?>> dataResult = this.brain.encode((DynamicOps)NbtOps.INSTANCE).map(nbtElement -> new Dynamic((DynamicOps)NbtOps.INSTANCE, nbtElement));
/*  768 */     Objects.requireNonNull(LOGGER); dataResult.resultOrPartial(LOGGER::error).ifPresent(brain -> writeView.put("Brain", Codec.PASSTHROUGH, brain));
/*  769 */     if (this.attackingPlayer != null) {
/*  770 */       this.attackingPlayer.writeData(view, "last_hurt_by_player");
/*  771 */       view.putInt("last_hurt_by_player_memory_time", this.playerHitTimer);
/*      */     } 
/*      */     
/*  774 */     if (this.attackerReference != null) {
/*  775 */       this.attackerReference.writeData(view, "last_hurt_by_mob");
/*  776 */       view.putInt("ticks_since_last_hurt_by_mob", this.age - this.lastAttackedTime);
/*      */     } 
/*      */     
/*  779 */     if (!this.equipment.isEmpty()) {
/*  780 */       view.put("equipment", EntityEquipment.CODEC, this.equipment);
/*      */     }
/*      */     
/*  783 */     if (this.waypointConfig.hasCustomStyle()) {
/*  784 */       view.put("locator_bar_icon", Waypoint.Config.CODEC, this.waypointConfig);
/*      */     }
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public ItemEntity dropItem(ItemStack stack, boolean dropAtSelf, boolean retainOwnership) {
/*  790 */     if (stack.isEmpty())
/*  791 */       return null; 
/*  792 */     if ((getWorld()).isClient) {
/*  793 */       swingHand(Hand.MAIN_HAND);
/*  794 */       return null;
/*      */     } 
/*  796 */     ItemEntity itemEntity = createItemEntity(stack, dropAtSelf, retainOwnership);
/*  797 */     if (itemEntity != null) {
/*  798 */       getWorld().spawnEntity(itemEntity);
/*      */     }
/*      */     
/*  801 */     return itemEntity;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected void readCustomData(ReadView view) {
/*  807 */     setAbsorptionAmountUnclamped(view.getFloat("AbsorptionAmount", 0.0F));
/*  808 */     if (getWorld() != null && !(getWorld()).isClient) {
/*  809 */       Objects.requireNonNull(getAttributes()); view.read("attributes", EntityAttributeInstance.Packed.LIST_CODEC).ifPresent(getAttributes()::unpack);
/*      */     } 
/*      */     
/*  812 */     List<StatusEffectInstance> list = view.read("active_effects", StatusEffectInstance.CODEC.listOf()).orElse(List.of());
/*  813 */     this.activeStatusEffects.clear();
/*      */     
/*  815 */     for (StatusEffectInstance statusEffectInstance : list) {
/*  816 */       this.activeStatusEffects.put(statusEffectInstance.getEffectType(), statusEffectInstance);
/*      */     }
/*      */     
/*  819 */     setHealth(view.getFloat("Health", getMaxHealth()));
/*  820 */     this.hurtTime = view.getShort("HurtTime", (short)0);
/*  821 */     this.deathTime = view.getShort("DeathTime", (short)0);
/*  822 */     this.lastAttackedTime = view.getInt("HurtByTimestamp", 0);
/*  823 */     view.getOptionalString("Team").ifPresent(team -> {
/*      */           Scoreboard scoreboard = getWorld().getScoreboard();
/*      */           Team team2 = scoreboard.getTeam(team);
/*  826 */           boolean bl = (team2 != null && scoreboard.addScoreHolderToTeam(getUuidAsString(), team2));
/*      */           if (!bl) {
/*      */             LOGGER.warn("Unable to add mob to team \"{}\" (that team probably doesn't exist)", team);
/*      */           }
/*      */         });
/*  831 */     setFlag(7, view.getBoolean("FallFlying", false));
/*  832 */     view.read("sleeping_pos", BlockPos.CODEC).ifPresentOrElse(pos -> { setSleepingPosition(pos); this.dataTracker.set(POSE, EntityPose.SLEEPING); if (!this.firstUpdate) setPositionInBed(pos);  }this::clearSleepingPosition);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  839 */     view.read("Brain", Codec.PASSTHROUGH).ifPresent(brain -> this.brain = deserializeBrain(brain));
/*  840 */     this.attackingPlayer = LazyEntityReference.fromData(view, "last_hurt_by_player");
/*  841 */     this.playerHitTimer = view.getInt("last_hurt_by_player_memory_time", 0);
/*  842 */     this.attackerReference = LazyEntityReference.fromData(view, "last_hurt_by_mob");
/*  843 */     this.lastAttackedTime = view.getInt("ticks_since_last_hurt_by_mob", 0) + this.age;
/*  844 */     this.equipment.copyFrom(view.read("equipment", EntityEquipment.CODEC).orElseGet(EntityEquipment::new));
/*  845 */     this.waypointConfig = view.read("locator_bar_icon", Waypoint.Config.CODEC).orElseGet(net.minecraft.world.waypoint.Waypoint.Config::new);
/*      */   }
/*      */   
/*      */   protected void tickStatusEffects() {
/*  849 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/*  850 */       Iterator<RegistryEntry<StatusEffect>> iterator = this.activeStatusEffects.keySet().iterator();
/*      */       
/*      */       try {
/*  853 */         while (iterator.hasNext()) {
/*  854 */           RegistryEntry<StatusEffect> registryEntry = iterator.next();
/*  855 */           StatusEffectInstance statusEffectInstance = this.activeStatusEffects.get(registryEntry);
/*  856 */           if (!statusEffectInstance.update(serverWorld, this, () -> onStatusEffectUpgraded(statusEffectInstance, true, (Entity)null))) {
/*  857 */             iterator.remove();
/*  858 */             onStatusEffectsRemoved(List.of(statusEffectInstance)); continue;
/*  859 */           }  if (statusEffectInstance.getDuration() % 600 == 0) {
/*  860 */             onStatusEffectUpgraded(statusEffectInstance, false, (Entity)null);
/*      */           }
/*      */         } 
/*  863 */       } catch (ConcurrentModificationException concurrentModificationException) {}
/*      */ 
/*      */       
/*  866 */       if (this.effectsChanged) {
/*  867 */         updatePotionVisibility();
/*  868 */         updateGlowing();
/*  869 */         this.effectsChanged = false;
/*      */       }  }
/*      */     else
/*  872 */     { for (StatusEffectInstance statusEffectInstance2 : this.activeStatusEffects.values()) {
/*  873 */         statusEffectInstance2.tickClient();
/*      */       }
/*      */       
/*  876 */       List<ParticleEffect> list = (List<ParticleEffect>)this.dataTracker.get(POTION_SWIRLS);
/*  877 */       if (!list.isEmpty()) {
/*  878 */         boolean bl = ((Boolean)this.dataTracker.get(POTION_SWIRLS_AMBIENT)).booleanValue();
/*  879 */         int i = isInvisible() ? 15 : 4;
/*  880 */         int j = bl ? 5 : 1;
/*  881 */         if (this.random.nextInt(i * j) == 0) {
/*  882 */           getWorld().addParticleClient((ParticleEffect)Util.getRandom(list, this.random), getParticleX(0.5D), getRandomBodyY(), getParticleZ(0.5D), 1.0D, 1.0D, 1.0D);
/*      */         }
/*      */       }  }
/*      */   
/*      */   }
/*      */   
/*      */   protected void updatePotionVisibility() {
/*  889 */     if (this.activeStatusEffects.isEmpty()) {
/*  890 */       clearPotionSwirls();
/*  891 */       setInvisible(false); return;
/*      */     } 
/*  893 */     setInvisible(hasStatusEffect(StatusEffects.INVISIBILITY));
/*  894 */     updatePotionSwirls();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void updatePotionSwirls() {
/*  904 */     List<ParticleEffect> list = this.activeStatusEffects.values().stream().filter(StatusEffectInstance::shouldShowParticles).map(StatusEffectInstance::createParticle).toList();
/*  905 */     this.dataTracker.set(POTION_SWIRLS, list);
/*  906 */     this.dataTracker.set(POTION_SWIRLS_AMBIENT, Boolean.valueOf(containsOnlyAmbientEffects(this.activeStatusEffects.values())));
/*      */   }
/*      */   
/*      */   private void updateGlowing() {
/*  910 */     boolean bl = isGlowing();
/*  911 */     if (getFlag(6) != bl) {
/*  912 */       setFlag(6, bl);
/*      */     }
/*      */   }
/*      */   
/*      */   public double getAttackDistanceScalingFactor(@Nullable Entity entity) {
/*  917 */     double d = 1.0D;
/*  918 */     if (isSneaky()) {
/*  919 */       d *= 0.8D;
/*      */     }
/*      */     
/*  922 */     if (isInvisible()) {
/*  923 */       float f = getArmorVisibility();
/*  924 */       if (f < 0.1F) {
/*  925 */         f = 0.1F;
/*      */       }
/*      */       
/*  928 */       d *= 0.7D * f;
/*      */     } 
/*      */     
/*  931 */     if (entity != null) {
/*  932 */       ItemStack itemStack = getEquippedStack(EquipmentSlot.HEAD);
/*  933 */       EntityType<?> entityType = entity.getType();
/*  934 */       if ((entityType == EntityType.SKELETON && itemStack.isOf(Items.SKELETON_SKULL)) || (entityType == EntityType.ZOMBIE && itemStack
/*  935 */         .isOf(Items.ZOMBIE_HEAD)) || (entityType == EntityType.PIGLIN && itemStack
/*  936 */         .isOf(Items.PIGLIN_HEAD)) || (entityType == EntityType.PIGLIN_BRUTE && itemStack
/*  937 */         .isOf(Items.PIGLIN_HEAD)) || (entityType == EntityType.CREEPER && itemStack
/*  938 */         .isOf(Items.CREEPER_HEAD))) {
/*  939 */         d *= 0.5D;
/*      */       }
/*      */     } 
/*      */     
/*  943 */     return d;
/*      */   }
/*      */   
/*      */   public boolean canTarget(LivingEntity target) {
/*  947 */     return (target instanceof PlayerEntity && getWorld().getDifficulty() == Difficulty.PEACEFUL) ? false : target.canTakeDamage();
/*      */   }
/*      */   
/*      */   public boolean canTakeDamage() {
/*  951 */     return (!isInvulnerable() && isPartOfGame());
/*      */   }
/*      */   
/*      */   public boolean isPartOfGame() {
/*  955 */     return (!isSpectator() && isAlive());
/*      */   }
/*      */   
/*      */   public static boolean containsOnlyAmbientEffects(Collection<StatusEffectInstance> effects) {
/*  959 */     for (StatusEffectInstance statusEffectInstance : effects) {
/*  960 */       if (statusEffectInstance.shouldShowParticles() && !statusEffectInstance.isAmbient()) {
/*  961 */         return false;
/*      */       }
/*      */     } 
/*      */     
/*  965 */     return true;
/*      */   }
/*      */   
/*      */   protected void clearPotionSwirls() {
/*  969 */     this.dataTracker.set(POTION_SWIRLS, List.of());
/*      */   }
/*      */   
/*      */   public boolean clearStatusEffects() {
/*  973 */     if ((getWorld()).isClient)
/*  974 */       return false; 
/*  975 */     if (this.activeStatusEffects.isEmpty()) {
/*  976 */       return false;
/*      */     }
/*  978 */     Map<RegistryEntry<StatusEffect>, StatusEffectInstance> map = Maps.newHashMap(this.activeStatusEffects);
/*  979 */     this.activeStatusEffects.clear();
/*  980 */     onStatusEffectsRemoved(map.values());
/*  981 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public Collection<StatusEffectInstance> getStatusEffects() {
/*  986 */     return this.activeStatusEffects.values();
/*      */   }
/*      */   
/*      */   public Map<RegistryEntry<StatusEffect>, StatusEffectInstance> getActiveStatusEffects() {
/*  990 */     return this.activeStatusEffects;
/*      */   }
/*      */   
/*      */   public boolean hasStatusEffect(RegistryEntry<StatusEffect> effect) {
/*  994 */     return this.activeStatusEffects.containsKey(effect);
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public StatusEffectInstance getStatusEffect(RegistryEntry<StatusEffect> effect) {
/*  999 */     return this.activeStatusEffects.get(effect);
/*      */   }
/*      */   
/*      */   public float getEffectFadeFactor(RegistryEntry<StatusEffect> effect, float tickProgress) {
/* 1003 */     StatusEffectInstance statusEffectInstance = getStatusEffect(effect);
/* 1004 */     return (statusEffectInstance != null) ? statusEffectInstance.getFadeFactor(this, tickProgress) : 0.0F;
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
/*      */   public final boolean addStatusEffect(StatusEffectInstance effect) {
/* 1019 */     return addStatusEffect(effect, (Entity)null);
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
/*      */   public boolean addStatusEffect(StatusEffectInstance effect, @Nullable Entity source) {
/* 1034 */     if (!canHaveStatusEffect(effect)) {
/* 1035 */       return false;
/*      */     }
/* 1037 */     StatusEffectInstance statusEffectInstance = this.activeStatusEffects.get(effect.getEffectType());
/* 1038 */     boolean bl = false;
/* 1039 */     if (statusEffectInstance == null) {
/* 1040 */       this.activeStatusEffects.put(effect.getEffectType(), effect);
/* 1041 */       onStatusEffectApplied(effect, source);
/* 1042 */       bl = true;
/* 1043 */       effect.playApplySound(this);
/* 1044 */     } else if (statusEffectInstance.upgrade(effect)) {
/* 1045 */       onStatusEffectUpgraded(statusEffectInstance, true, source);
/* 1046 */       bl = true;
/*      */     } 
/*      */     
/* 1049 */     effect.onApplied(this);
/* 1050 */     return bl;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean canHaveStatusEffect(StatusEffectInstance effect) {
/* 1055 */     if (getType().isIn(EntityTypeTags.IMMUNE_TO_INFESTED))
/* 1056 */       return !effect.equals(StatusEffects.INFESTED); 
/* 1057 */     if (getType().isIn(EntityTypeTags.IMMUNE_TO_OOZING)) {
/* 1058 */       return !effect.equals(StatusEffects.OOZING);
/*      */     }
/* 1060 */     if (getType().isIn(EntityTypeTags.IGNORES_POISON_AND_REGEN))
/*      */     {
/* 1062 */       return (!effect.equals(StatusEffects.REGENERATION) && !effect.equals(StatusEffects.POISON));
/*      */     }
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setStatusEffect(StatusEffectInstance effect, @Nullable Entity source) {
/* 1082 */     if (!canHaveStatusEffect(effect))
/* 1083 */       return;  StatusEffectInstance statusEffectInstance = this.activeStatusEffects.put(effect.getEffectType(), effect);
/* 1084 */     if (statusEffectInstance == null) {
/* 1085 */       onStatusEffectApplied(effect, source);
/*      */     } else {
/* 1087 */       effect.copyFadingFrom(statusEffectInstance);
/* 1088 */       onStatusEffectUpgraded(effect, true, source);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean hasInvertedHealingAndHarm() {
/* 1094 */     return getType().isIn(EntityTypeTags.INVERTED_HEALING_AND_HARM);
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
/*      */   @Nullable
/*      */   public final StatusEffectInstance removeStatusEffectInternal(RegistryEntry<StatusEffect> effect) {
/* 1107 */     return this.activeStatusEffects.remove(effect);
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
/*      */   public boolean removeStatusEffect(RegistryEntry<StatusEffect> effect) {
/* 1120 */     StatusEffectInstance statusEffectInstance = removeStatusEffectInternal(effect);
/* 1121 */     if (statusEffectInstance != null) {
/* 1122 */       onStatusEffectsRemoved(List.of(statusEffectInstance));
/* 1123 */       return true;
/*      */     } 
/* 1125 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void onStatusEffectApplied(StatusEffectInstance effect, @Nullable Entity source) {
/* 1130 */     if (!(getWorld()).isClient) {
/* 1131 */       this.effectsChanged = true;
/* 1132 */       ((StatusEffect)effect.getEffectType().value()).onApplied(getAttributes(), effect.getAmplifier());
/* 1133 */       sendEffectToControllingPlayer(effect);
/*      */     } 
/*      */   }
/*      */   
/*      */   public void sendEffectToControllingPlayer(StatusEffectInstance effect) {
/* 1138 */     for (Entity entity : getPassengerList()) {
/* 1139 */       if (entity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity;
/* 1140 */         serverPlayerEntity.networkHandler.sendPacket((Packet)new EntityStatusEffectS2CPacket(getId(), effect, false)); }
/*      */     
/*      */     } 
/*      */   }
/*      */   
/*      */   protected void onStatusEffectUpgraded(StatusEffectInstance effect, boolean reapplyEffect, @Nullable Entity source) {
/* 1146 */     if ((getWorld()).isClient)
/* 1147 */       return;  this.effectsChanged = true;
/* 1148 */     if (reapplyEffect) {
/* 1149 */       StatusEffect statusEffect = (StatusEffect)effect.getEffectType().value();
/* 1150 */       statusEffect.onRemoved(getAttributes());
/* 1151 */       statusEffect.onApplied(getAttributes(), effect.getAmplifier());
/* 1152 */       updateAttributes();
/*      */     } 
/*      */     
/* 1155 */     sendEffectToControllingPlayer(effect);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void onStatusEffectsRemoved(Collection<StatusEffectInstance> effects) {
/* 1160 */     if ((getWorld()).isClient)
/* 1161 */       return;  this.effectsChanged = true;
/*      */     
/* 1163 */     for (StatusEffectInstance statusEffectInstance : effects) {
/* 1164 */       ((StatusEffect)statusEffectInstance.getEffectType().value()).onRemoved(getAttributes());
/*      */       
/* 1166 */       for (Entity entity : getPassengerList()) {
/* 1167 */         if (entity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity;
/* 1168 */           serverPlayerEntity.networkHandler.sendPacket((Packet)new RemoveEntityStatusEffectS2CPacket(getId(), statusEffectInstance.getEffectType())); }
/*      */       
/*      */       } 
/*      */     } 
/*      */     
/* 1173 */     updateAttributes();
/*      */   }
/*      */ 
/*      */   
/*      */   private void updateAttributes() {
/* 1178 */     Set<EntityAttributeInstance> set = getAttributes().getPendingUpdate();
/*      */     
/* 1180 */     for (EntityAttributeInstance entityAttributeInstance : set) {
/* 1181 */       updateAttribute(entityAttributeInstance.getAttribute());
/*      */     }
/*      */     
/* 1184 */     set.clear();
/*      */   }
/*      */   
/*      */   protected void updateAttribute(RegistryEntry<EntityAttribute> attribute) {
/* 1188 */     if (attribute.matches(EntityAttributes.MAX_HEALTH))
/* 1189 */     { float f = getMaxHealth();
/* 1190 */       if (getHealth() > f) {
/* 1191 */         setHealth(f);
/*      */       } }
/* 1193 */     else if (attribute.matches(EntityAttributes.MAX_ABSORPTION))
/* 1194 */     { float f = getMaxAbsorption();
/* 1195 */       if (getAbsorptionAmount() > f) {
/* 1196 */         setAbsorptionAmount(f);
/*      */       } }
/* 1198 */     else if (attribute.matches(EntityAttributes.SCALE))
/* 1199 */     { calculateDimensions(); }
/* 1200 */     else if (attribute.matches(EntityAttributes.WAYPOINT_TRANSMIT_RANGE)) { World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 1201 */         ServerWaypointHandler serverWaypointHandler = serverWorld.getWaypointHandler();
/* 1202 */         if (this.attributes.getValue(attribute) > 0.0D) {
/* 1203 */           serverWaypointHandler.onTrack(this);
/*      */         } else {
/* 1205 */           serverWaypointHandler.onUntrack(this);
/*      */         }  }
/*      */        }
/*      */   
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void heal(float amount) {
/* 1218 */     float f = getHealth();
/* 1219 */     if (f > 0.0F) {
/* 1220 */       setHealth(f + amount);
/*      */     }
/*      */   }
/*      */   
/*      */   public float getHealth() {
/* 1225 */     return ((Float)this.dataTracker.get(HEALTH)).floatValue();
/*      */   }
/*      */   
/*      */   public void setHealth(float health) {
/* 1229 */     this.dataTracker.set(HEALTH, Float.valueOf(MathHelper.clamp(health, 0.0F, getMaxHealth())));
/*      */   }
/*      */   
/*      */   public boolean isDead() {
/* 1233 */     return (getHealth() <= 0.0F);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 1238 */     if (isInvulnerableTo(world, source))
/* 1239 */       return false; 
/* 1240 */     if (isDead())
/* 1241 */       return false; 
/* 1242 */     if (source.isIn(DamageTypeTags.IS_FIRE) && hasStatusEffect(StatusEffects.FIRE_RESISTANCE)) {
/* 1243 */       return false;
/*      */     }
/* 1245 */     if (isSleeping()) {
/* 1246 */       wakeUp();
/*      */     }
/*      */     
/* 1249 */     this.despawnCounter = 0;
/* 1250 */     if (amount < 0.0F) {
/* 1251 */       amount = 0.0F;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1345 */     float f = amount; float g = getDamageBlockedAmount(world, source, amount); amount -= g; boolean bl = (g > 0.0F); if (source.isIn(DamageTypeTags.IS_FREEZING) && getType().isIn(EntityTypeTags.FREEZE_HURTS_EXTRA_TYPES)) amount *= 5.0F;  if (source.isIn(DamageTypeTags.DAMAGES_HELMET) && !getEquippedStack(EquipmentSlot.HEAD).isEmpty()) { damageHelmet(source, amount); amount *= 0.75F; }  if (Float.isNaN(amount) || Float.isInfinite(amount)) amount = Float.MAX_VALUE;  boolean bl2 = true; if (this.timeUntilRegen > 10.0F && !source.isIn(DamageTypeTags.BYPASSES_COOLDOWN)) { if (amount <= this.lastDamageTaken) return false;  applyDamage(world, source, amount - this.lastDamageTaken); this.lastDamageTaken = amount; bl2 = false; } else { this.lastDamageTaken = amount; this.timeUntilRegen = 20; applyDamage(world, source, amount); this.maxHurtTime = 10; this.hurtTime = this.maxHurtTime; }  becomeAngry(source); setAttackingPlayer(source); if (bl2) { BlocksAttacksComponent blocksAttacksComponent = (BlocksAttacksComponent)getActiveItem().get(DataComponentTypes.BLOCKS_ATTACKS); if (bl && blocksAttacksComponent != null) { blocksAttacksComponent.playBlockSound(world, this); } else { world.sendEntityDamage(this, source); }  if (!source.isIn(DamageTypeTags.NO_IMPACT) && (!bl || amount > 0.0F)) scheduleVelocityUpdate();  if (!source.isIn(DamageTypeTags.NO_KNOCKBACK)) { double d = 0.0D; double e = 0.0D; Entity entity1 = source.getSource(); if (entity1 instanceof ProjectileEntity) { ProjectileEntity projectileEntity = (ProjectileEntity)entity1; DoubleDoubleImmutablePair doubleDoubleImmutablePair = projectileEntity.getKnockback(this, source); d = -doubleDoubleImmutablePair.leftDouble(); e = -doubleDoubleImmutablePair.rightDouble(); } else if (source.getPosition() != null) { d = source.getPosition().getX() - getX(); e = source.getPosition().getZ() - getZ(); }  takeKnockback(0.4000000059604645D, d, e); if (!bl) tiltScreen(d, e);  }  }  if (isDead()) { if (!tryUseDeathProtector(source)) { if (bl2) { playSound(getDeathSound()); playThornsSound(source); }  onDeath(source); }  } else if (bl2) { playHurtSound(source); playThornsSound(source); }  boolean bl3 = (!bl || amount > 0.0F); if (bl3) { this.lastDamageSource = source; this.lastDamageTime = getWorld().getTime(); for (StatusEffectInstance statusEffectInstance : getStatusEffects()) statusEffectInstance.onEntityDamage(world, this, source, amount);  }  LivingEntity livingEntity = this; if (livingEntity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)livingEntity; Criteria.ENTITY_HURT_PLAYER.trigger(serverPlayerEntity, source, f, amount, bl);
/* 1346 */       if (g > 0.0F && g < 3.4028235E37F) {
/* 1347 */         serverPlayerEntity.increaseStat(Stats.DAMAGE_BLOCKED_BY_SHIELD, Math.round(g * 10.0F));
/*      */       } }
/*      */ 
/*      */     
/* 1351 */     Entity entity = source.getAttacker(); if (entity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity;
/* 1352 */       Criteria.PLAYER_HURT_ENTITY.trigger(serverPlayerEntity, this, source, f, amount, bl); }
/*      */ 
/*      */     
/* 1355 */     return bl3;
/*      */   }
/*      */   
/*      */   public float getDamageBlockedAmount(ServerWorld world, DamageSource source, float amount) {
/*      */     double d;
/* 1360 */     if (amount <= 0.0F) {
/* 1361 */       return 0.0F;
/*      */     }
/* 1363 */     ItemStack itemStack = getBlockingItem();
/* 1364 */     if (itemStack == null) {
/* 1365 */       return 0.0F;
/*      */     }
/* 1367 */     BlocksAttacksComponent blocksAttacksComponent = (BlocksAttacksComponent)itemStack.get(DataComponentTypes.BLOCKS_ATTACKS);
/* 1368 */     Objects.requireNonNull(source); if (blocksAttacksComponent == null || ((Boolean)blocksAttacksComponent.bypassedBy().map(source::isIn).orElse(Boolean.valueOf(false))).booleanValue())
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1392 */       return 0.0F; }  Entity entity = source.getSource(); if (entity instanceof PersistentProjectileEntity) { PersistentProjectileEntity persistentProjectileEntity = (PersistentProjectileEntity)entity; if (persistentProjectileEntity.getPierceLevel() > 0)
/*      */         return 0.0F;  }
/*      */      Vec3d vec3d = source.getPosition(); if (vec3d != null) { Vec3d vec3d2 = getRotationVector(0.0F, getHeadYaw()); Vec3d vec3d3 = vec3d.subtract(getPos()); vec3d3 = (new Vec3d(vec3d3.x, 0.0D, vec3d3.z)).normalize(); d = Math.acos(vec3d3.dotProduct(vec3d2)); }
/*      */     else { d = 3.1415927410125732D; }
/*      */      float f = blocksAttacksComponent.getDamageReductionAmount(source, amount, d); blocksAttacksComponent.onShieldHit(getWorld(), itemStack, this, getActiveHand(), f); if (!source.isIn(DamageTypeTags.IS_PROJECTILE)) { Entity entity1 = source.getSource(); if (entity1 instanceof LivingEntity) {
/*      */         LivingEntity livingEntity = (LivingEntity)entity1; takeShieldHit(world, livingEntity);
/*      */       }  }
/* 1399 */      return f; } private void playThornsSound(DamageSource damageSource) { if (damageSource.isOf(DamageTypes.THORNS)) {
/* 1400 */       SoundCategory soundCategory = (this instanceof PlayerEntity) ? SoundCategory.PLAYERS : SoundCategory.HOSTILE;
/* 1401 */       getWorld().playSound(null, (getPos()).x, (getPos()).y, (getPos()).z, SoundEvents.ENCHANT_THORNS_HIT, soundCategory);
/*      */     }  }
/*      */ 
/*      */   
/*      */   protected void becomeAngry(DamageSource damageSource) {
/* 1406 */     Entity entity = damageSource.getAttacker(); if (entity instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entity; if (!damageSource.isIn(DamageTypeTags.NO_ANGER) && (
/*      */         
/* 1408 */         !damageSource.isOf(DamageTypes.WIND_CHARGE) || !getType().isIn(EntityTypeTags.NO_ANGER_FROM_WIND_CHARGE)))
/* 1409 */         setAttacker(livingEntity);  }
/*      */   
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   protected PlayerEntity setAttackingPlayer(DamageSource damageSource) {
/* 1415 */     Entity entity = damageSource.getAttacker();
/* 1416 */     if (entity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)entity;
/* 1417 */       setAttacking(playerEntity, 100); }
/* 1418 */     else if (entity instanceof WolfEntity) { WolfEntity wolfEntity = (WolfEntity)entity; if (wolfEntity.isTamed()) {
/* 1419 */         if (wolfEntity.getOwnerReference() != null) {
/* 1420 */           setAttacking(wolfEntity.getOwnerReference().getUuid(), 100);
/*      */         } else {
/* 1422 */           this.attackingPlayer = null;
/* 1423 */           this.playerHitTimer = 0;
/*      */         } 
/*      */       } }
/*      */     
/* 1427 */     return LazyEntityReference.<PlayerEntity>resolve(this.attackingPlayer, (EntityQueriable<? super PlayerEntity>)getWorld(), PlayerEntity.class);
/*      */   }
/*      */   
/*      */   protected void takeShieldHit(ServerWorld world, LivingEntity attacker) {
/* 1431 */     attacker.knockback(this);
/*      */   }
/*      */   
/*      */   protected void knockback(LivingEntity target) {
/* 1435 */     target.takeKnockback(0.5D, target.getX() - getX(), target.getZ() - getZ());
/*      */   }
/*      */   
/*      */   private boolean tryUseDeathProtector(DamageSource source) {
/* 1439 */     if (source.isIn(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
/* 1440 */       return false;
/*      */     }
/* 1442 */     ItemStack itemStack = null;
/* 1443 */     DeathProtectionComponent deathProtectionComponent = null;
/*      */     
/* 1445 */     for (Hand hand : Hand.values()) {
/* 1446 */       ItemStack itemStack2 = getStackInHand(hand);
/* 1447 */       deathProtectionComponent = (DeathProtectionComponent)itemStack2.get(DataComponentTypes.DEATH_PROTECTION);
/* 1448 */       if (deathProtectionComponent != null) {
/* 1449 */         itemStack = itemStack2.copy();
/* 1450 */         itemStack2.decrement(1);
/*      */         
/*      */         break;
/*      */       } 
/*      */     } 
/* 1455 */     if (itemStack != null) {
/* 1456 */       LivingEntity livingEntity = this; if (livingEntity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)livingEntity;
/* 1457 */         serverPlayerEntity.incrementStat(Stats.USED.getOrCreateStat(itemStack.getItem()));
/* 1458 */         Criteria.USED_TOTEM.trigger(serverPlayerEntity, itemStack);
/* 1459 */         emitGameEvent((RegistryEntry<GameEvent>)GameEvent.ITEM_INTERACT_FINISH); }
/*      */ 
/*      */       
/* 1462 */       setHealth(1.0F);
/* 1463 */       deathProtectionComponent.applyDeathEffects(itemStack, this);
/* 1464 */       getWorld().sendEntityStatus(this, (byte)35);
/*      */     } 
/*      */     
/* 1467 */     return (deathProtectionComponent != null);
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public DamageSource getRecentDamageSource() {
/* 1473 */     if (getWorld().getTime() - this.lastDamageTime > 40L) {
/* 1474 */       this.lastDamageSource = null;
/*      */     }
/*      */     
/* 1477 */     return this.lastDamageSource;
/*      */   }
/*      */   
/*      */   protected void playHurtSound(DamageSource damageSource) {
/* 1481 */     playSound(getHurtSound(damageSource));
/*      */   }
/*      */   
/*      */   public void playSound(@Nullable SoundEvent sound) {
/* 1485 */     if (sound != null) {
/* 1486 */       playSound(sound, getSoundVolume(), getSoundPitch());
/*      */     }
/*      */   }
/*      */   
/*      */   private void playEquipmentBreakEffects(ItemStack stack) {
/* 1491 */     if (!stack.isEmpty()) {
/* 1492 */       RegistryEntry<SoundEvent> registryEntry = (RegistryEntry<SoundEvent>)stack.get(DataComponentTypes.BREAK_SOUND);
/* 1493 */       if (registryEntry != null && !isSilent()) {
/* 1494 */         getWorld().playSoundClient(getX(), getY(), getZ(), (SoundEvent)registryEntry.value(), getSoundCategory(), 0.8F, 0.8F + (getWorld()).random.nextFloat() * 0.4F, false);
/*      */       }
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1500 */       spawnItemParticles(stack, 5);
/*      */     } 
/*      */   }
/*      */   
/*      */   public void onDeath(DamageSource damageSource) {
/* 1505 */     if (isRemoved() || this.dead)
/* 1506 */       return;  Entity entity = damageSource.getAttacker();
/* 1507 */     LivingEntity livingEntity = getPrimeAdversary();
/* 1508 */     if (livingEntity != null) {
/* 1509 */       livingEntity.updateKilledAdvancementCriterion(this, damageSource);
/*      */     }
/*      */     
/* 1512 */     if (isSleeping()) {
/* 1513 */       wakeUp();
/*      */     }
/*      */     
/* 1516 */     if (!(getWorld()).isClient && hasCustomName()) {
/* 1517 */       LOGGER.info("Named entity {} died: {}", this, getDamageTracker().getDeathMessage().getString());
/*      */     }
/*      */     
/* 1520 */     this.dead = true;
/* 1521 */     getDamageTracker().update();
/* 1522 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 1523 */       if (entity == null || entity.onKilledOther(serverWorld, this)) {
/* 1524 */         emitGameEvent((RegistryEntry<GameEvent>)GameEvent.ENTITY_DIE);
/* 1525 */         drop(serverWorld, damageSource);
/* 1526 */         onKilledBy(livingEntity);
/*      */       } 
/*      */       
/* 1529 */       getWorld().sendEntityStatus(this, (byte)3); }
/*      */ 
/*      */     
/* 1532 */     setPose(EntityPose.DYING);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void onKilledBy(@Nullable LivingEntity adversary) {
/*      */     ServerWorld serverWorld;
/* 1544 */     World world = getWorld(); if (world instanceof ServerWorld) { serverWorld = (ServerWorld)world; } else { return; }
/* 1545 */      boolean bl = false;
/* 1546 */     if (adversary instanceof net.minecraft.entity.boss.WitherEntity) {
/* 1547 */       if (serverWorld.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING)) {
/* 1548 */         BlockPos blockPos = getBlockPos();
/* 1549 */         BlockState blockState = Blocks.WITHER_ROSE.getDefaultState();
/* 1550 */         if (getWorld().getBlockState(blockPos).isAir() && blockState.canPlaceAt((WorldView)getWorld(), blockPos)) {
/* 1551 */           getWorld().setBlockState(blockPos, blockState, 3);
/* 1552 */           bl = true;
/*      */         } 
/*      */       } 
/*      */       
/* 1556 */       if (!bl) {
/* 1557 */         ItemEntity itemEntity = new ItemEntity(getWorld(), getX(), getY(), getZ(), new ItemStack((ItemConvertible)Items.WITHER_ROSE));
/* 1558 */         getWorld().spawnEntity(itemEntity);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   protected void drop(ServerWorld world, DamageSource damageSource) {
/* 1565 */     boolean bl = (this.playerHitTimer > 0);
/* 1566 */     if (shouldDropLoot() && world.getGameRules().getBoolean(GameRules.DO_MOB_LOOT)) {
/* 1567 */       dropLoot(world, damageSource, bl);
/* 1568 */       dropEquipment(world, damageSource, bl);
/*      */     } 
/*      */     
/* 1571 */     dropInventory(world);
/* 1572 */     dropExperience(world, damageSource.getAttacker());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void dropInventory(ServerWorld world) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void dropExperience(ServerWorld world, @Nullable Entity attacker) {
/* 1586 */     if (!isExperienceDroppingDisabled() && (shouldAlwaysDropExperience() || (this.playerHitTimer > 0 && shouldDropExperience() && world.getGameRules().getBoolean(GameRules.DO_MOB_LOOT))))
/*      */     {
/* 1588 */       ExperienceOrbEntity.spawn(world, getPos(), getExperienceToDrop(world, attacker));
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   protected void dropEquipment(ServerWorld world, DamageSource source, boolean causedByPlayer) {}
/*      */   
/*      */   public long getLootTableSeed() {
/* 1596 */     return 0L;
/*      */   }
/*      */   
/*      */   protected float getAttackKnockbackAgainst(Entity target, DamageSource damageSource) {
/* 1600 */     float f = (float)getAttributeValue(EntityAttributes.ATTACK_KNOCKBACK);
/* 1601 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 1602 */       return EnchantmentHelper.modifyKnockback(serverWorld, getWeaponStack(), target, damageSource, f); }
/* 1603 */      return f;
/*      */   }
/*      */   
/*      */   protected void dropLoot(ServerWorld world, DamageSource damageSource, boolean causedByPlayer) {
/* 1607 */     Optional<RegistryKey<LootTable>> optional = getLootTableKey();
/* 1608 */     if (optional.isEmpty())
/* 1609 */       return;  LootTable lootTable = world.getServer().getReloadableRegistries().getLootTable(optional.get());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1615 */     LootWorldContext.Builder builder = (new LootWorldContext.Builder(world)).add(LootContextParameters.THIS_ENTITY, this).add(LootContextParameters.ORIGIN, getPos()).add(LootContextParameters.DAMAGE_SOURCE, damageSource).addOptional(LootContextParameters.ATTACKING_ENTITY, damageSource.getAttacker()).addOptional(LootContextParameters.DIRECT_ATTACKING_ENTITY, damageSource.getSource());
/* 1616 */     PlayerEntity playerEntity = getAttackingPlayer();
/* 1617 */     if (causedByPlayer && playerEntity != null) {
/* 1618 */       builder = builder.add(LootContextParameters.LAST_DAMAGE_PLAYER, playerEntity).luck(playerEntity.getLuck());
/*      */     }
/*      */     
/* 1621 */     LootWorldContext lootWorldContext = builder.build(LootContextTypes.ENTITY);
/* 1622 */     lootTable.generateLoot(lootWorldContext, getLootTableSeed(), stack -> dropStack(serverWorld, stack));
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean forEachGiftedItem(ServerWorld world, RegistryKey<LootTable> lootTableKey, BiConsumer<ServerWorld, ItemStack> lootConsumer) {
/* 1627 */     return forEachGeneratedItem(world, lootTableKey, parameterSetBuilder -> parameterSetBuilder.add(LootContextParameters.ORIGIN, getPos()).add(LootContextParameters.THIS_ENTITY, this).build(LootContextTypes.GIFT), lootConsumer);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void forEachShearedItem(ServerWorld world, RegistryKey<LootTable> lootTableKey, ItemStack tool, BiConsumer<ServerWorld, ItemStack> lootConsumer) {
/* 1638 */     forEachGeneratedItem(world, lootTableKey, parameterSetBuilder -> parameterSetBuilder.add(LootContextParameters.ORIGIN, getPos()).add(LootContextParameters.THIS_ENTITY, this).add(LootContextParameters.TOOL, itemStack).build(LootContextTypes.SHEARING), lootConsumer);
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
/*      */   protected boolean forEachGeneratedItem(ServerWorld world, RegistryKey<LootTable> lootTableKey, Function<LootWorldContext.Builder, LootWorldContext> lootContextParametersFactory, BiConsumer<ServerWorld, ItemStack> lootConsumer) {
/* 1655 */     LootTable lootTable = world.getServer().getReloadableRegistries().getLootTable(lootTableKey);
/* 1656 */     LootWorldContext lootWorldContext = lootContextParametersFactory.apply(new LootWorldContext.Builder(world));
/* 1657 */     ObjectArrayList objectArrayList = lootTable.generateLoot(lootWorldContext);
/* 1658 */     if (!objectArrayList.isEmpty()) {
/* 1659 */       objectArrayList.forEach(stack -> biConsumer.accept(serverWorld, stack));
/* 1660 */       return true;
/*      */     } 
/* 1662 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public void takeKnockback(double strength, double x, double z) {
/* 1667 */     strength *= 1.0D - getAttributeValue(EntityAttributes.KNOCKBACK_RESISTANCE);
/* 1668 */     if (strength <= 0.0D)
/* 1669 */       return;  this.velocityDirty = true;
/* 1670 */     Vec3d vec3d = getVelocity();
/*      */     
/* 1672 */     while (x * x + z * z < 9.999999747378752E-6D) {
/* 1673 */       x = (Math.random() - Math.random()) * 0.01D;
/* 1674 */       z = (Math.random() - Math.random()) * 0.01D;
/*      */     } 
/*      */     
/* 1677 */     Vec3d vec3d2 = (new Vec3d(x, 0.0D, z)).normalize().multiply(strength);
/* 1678 */     setVelocity(vec3d.x / 2.0D - vec3d2.x, isOnGround() ? Math.min(0.4D, vec3d.y / 2.0D + strength) : vec3d.y, vec3d.z / 2.0D - vec3d2.z);
/*      */   }
/*      */ 
/*      */   
/*      */   public void tiltScreen(double deltaX, double deltaZ) {}
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   protected SoundEvent getHurtSound(DamageSource source) {
/* 1687 */     return SoundEvents.ENTITY_GENERIC_HURT;
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   protected SoundEvent getDeathSound() {
/* 1692 */     return SoundEvents.ENTITY_GENERIC_DEATH;
/*      */   }
/*      */   
/*      */   private SoundEvent getFallSound(int distance) {
/* 1696 */     return (distance > 4) ? getFallSounds().big() : getFallSounds().small();
/*      */   }
/*      */   
/*      */   public void disableExperienceDropping() {
/* 1700 */     this.experienceDroppingDisabled = true;
/*      */   }
/*      */   
/*      */   public boolean isExperienceDroppingDisabled() {
/* 1704 */     return this.experienceDroppingDisabled;
/*      */   }
/*      */   
/*      */   public float getDamageTiltYaw() {
/* 1708 */     return 0.0F;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected Box getHitbox() {
/* 1717 */     Box box = getBoundingBox();
/* 1718 */     Entity entity = getVehicle();
/* 1719 */     if (entity != null) {
/* 1720 */       Vec3d vec3d = entity.getPassengerRidingPos(this);
/* 1721 */       return box.withMinY(Math.max(vec3d.y, box.minY));
/*      */     } 
/* 1723 */     return box;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Map<Enchantment, Set<EnchantmentLocationBasedEffect>> getLocationBasedEnchantmentEffects(EquipmentSlot slot) {
/* 1729 */     return (Map<Enchantment, Set<EnchantmentLocationBasedEffect>>)this.locationBasedEnchantmentEffects.computeIfAbsent(slot, equipmentSlot -> new Reference2ObjectArrayMap());
/*      */   }
/*      */   
/*      */   public FallSounds getFallSounds() {
/* 1733 */     return new FallSounds(SoundEvents.ENTITY_GENERIC_SMALL_FALL, SoundEvents.ENTITY_GENERIC_BIG_FALL);
/*      */   }
/*      */   
/*      */   public Optional<BlockPos> getClimbingPos() {
/* 1737 */     return this.climbingPos;
/*      */   }
/*      */   
/*      */   public boolean isClimbing() {
/* 1741 */     if (isSpectator()) {
/* 1742 */       return false;
/*      */     }
/* 1744 */     BlockPos blockPos = getBlockPos();
/* 1745 */     BlockState blockState = getBlockStateAtPos();
/* 1746 */     if (blockState.isIn(BlockTags.CLIMBABLE)) {
/* 1747 */       this.climbingPos = Optional.of(blockPos);
/* 1748 */       return true;
/* 1749 */     }  if (blockState.getBlock() instanceof TrapdoorBlock && canEnterTrapdoor(blockPos, blockState)) {
/* 1750 */       this.climbingPos = Optional.of(blockPos);
/* 1751 */       return true;
/*      */     } 
/* 1753 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean canEnterTrapdoor(BlockPos pos, BlockState state) {
/* 1759 */     if (((Boolean)state.get((Property)TrapdoorBlock.OPEN)).booleanValue()) {
/*      */ 
/*      */       
/* 1762 */       BlockState blockState = getWorld().getBlockState(pos.down());
/* 1763 */       return (blockState.isOf(Blocks.LADDER) && blockState.get((Property)LadderBlock.FACING) == state.get((Property)TrapdoorBlock.FACING));
/*      */     } 
/*      */     return false;
/*      */   }
/*      */   
/*      */   public boolean isAlive() {
/* 1769 */     return (!isRemoved() && getHealth() > 0.0F);
/*      */   }
/*      */   
/*      */   public boolean isEntityLookingAtMe(LivingEntity entity, double d, boolean bl, boolean visualShape, double... checkedYs) {
/* 1773 */     Vec3d vec3d = entity.getRotationVec(1.0F).normalize();
/*      */     
/* 1775 */     for (double e : checkedYs) {
/* 1776 */       Vec3d vec3d2 = new Vec3d(getX() - entity.getX(), e - entity.getEyeY(), getZ() - entity.getZ());
/* 1777 */       double f = vec3d2.length();
/* 1778 */       vec3d2 = vec3d2.normalize();
/* 1779 */       double g = vec3d.dotProduct(vec3d2);
/* 1780 */       if (g > 1.0D - d / (bl ? f : 1.0D) && 
/* 1781 */         entity.canSee(this, visualShape ? RaycastContext.ShapeType.VISUAL : RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, e)) {
/* 1782 */         return true;
/*      */       }
/*      */     } 
/*      */     
/* 1786 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getSafeFallDistance() {
/* 1791 */     return getSafeFallDistance(0.0F);
/*      */   }
/*      */   
/*      */   protected final int getSafeFallDistance(float health) {
/* 1795 */     return MathHelper.floor(health + 3.0F);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean handleFallDamage(double fallDistance, float damagePerDistance, DamageSource damageSource) {
/* 1800 */     boolean bl = super.handleFallDamage(fallDistance, damagePerDistance, damageSource);
/* 1801 */     int i = computeFallDamage(fallDistance, damagePerDistance);
/* 1802 */     if (i > 0) {
/* 1803 */       playSound(getFallSound(i), 1.0F, 1.0F);
/* 1804 */       playBlockFallSound();
/* 1805 */       serverDamage(damageSource, i);
/* 1806 */       return true;
/*      */     } 
/* 1808 */     return bl;
/*      */   }
/*      */ 
/*      */   
/*      */   protected int computeFallDamage(double fallDistance, float damagePerDistance) {
/* 1813 */     if (getType().isIn(EntityTypeTags.FALL_DAMAGE_IMMUNE)) {
/* 1814 */       return 0;
/*      */     }
/* 1816 */     double d = getUnsafeFallDistance(fallDistance);
/* 1817 */     return MathHelper.floor(d * damagePerDistance * getAttributeValue(EntityAttributes.FALL_DAMAGE_MULTIPLIER));
/*      */   }
/*      */ 
/*      */   
/*      */   private double getUnsafeFallDistance(double fallDistance) {
/* 1822 */     return fallDistance + 1.0E-6D - getAttributeValue(EntityAttributes.SAFE_FALL_DISTANCE);
/*      */   }
/*      */   
/*      */   protected void playBlockFallSound() {
/* 1826 */     if (isSilent())
/* 1827 */       return;  int i = MathHelper.floor(getX());
/* 1828 */     int j = MathHelper.floor(getY() - 0.20000000298023224D);
/* 1829 */     int k = MathHelper.floor(getZ());
/* 1830 */     BlockState blockState = getWorld().getBlockState(new BlockPos(i, j, k));
/* 1831 */     if (!blockState.isAir()) {
/* 1832 */       BlockSoundGroup blockSoundGroup = blockState.getSoundGroup();
/* 1833 */       playSound(blockSoundGroup.getFallSound(), blockSoundGroup.getVolume() * 0.5F, blockSoundGroup.getPitch() * 0.75F);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void animateDamage(float yaw) {
/* 1840 */     this.maxHurtTime = 10;
/* 1841 */     this.hurtTime = this.maxHurtTime;
/*      */   }
/*      */   
/*      */   public int getArmor() {
/* 1845 */     return MathHelper.floor(getAttributeValue(EntityAttributes.ARMOR));
/*      */   }
/*      */ 
/*      */   
/*      */   public void damageArmor(DamageSource source, float amount) {}
/*      */ 
/*      */   
/*      */   public void damageHelmet(DamageSource source, float amount) {}
/*      */   
/*      */   protected void damageEquipment(DamageSource source, float amount, EquipmentSlot... slots) {
/* 1855 */     if (amount <= 0.0F)
/* 1856 */       return;  int i = (int)Math.max(1.0F, amount / 4.0F);
/*      */     
/* 1858 */     for (EquipmentSlot equipmentSlot : slots) {
/* 1859 */       ItemStack itemStack = getEquippedStack(equipmentSlot);
/* 1860 */       EquippableComponent equippableComponent = (EquippableComponent)itemStack.get(DataComponentTypes.EQUIPPABLE);
/* 1861 */       if (equippableComponent != null && equippableComponent.damageOnHurt() && itemStack.isDamageable() && itemStack.takesDamageFrom(source)) {
/* 1862 */         itemStack.damage(i, this, equipmentSlot);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   protected float applyArmorToDamage(DamageSource source, float amount) {
/* 1869 */     if (!source.isIn(DamageTypeTags.BYPASSES_ARMOR)) {
/* 1870 */       damageArmor(source, amount);
/* 1871 */       amount = DamageUtil.getDamageLeft(this, amount, source, getArmor(), (float)getAttributeValue(EntityAttributes.ARMOR_TOUGHNESS));
/*      */     } 
/*      */     
/* 1874 */     return amount;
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
/*      */   protected float modifyAppliedDamage(DamageSource source, float amount) {
/*      */     float k;
/* 1887 */     if (source.isIn(DamageTypeTags.BYPASSES_EFFECTS)) {
/* 1888 */       return amount;
/*      */     }
/* 1890 */     if (hasStatusEffect(StatusEffects.RESISTANCE) && !source.isIn(DamageTypeTags.BYPASSES_RESISTANCE)) {
/* 1891 */       int i = (getStatusEffect(StatusEffects.RESISTANCE).getAmplifier() + 1) * 5;
/* 1892 */       int j = 25 - i;
/* 1893 */       float f = amount * j;
/* 1894 */       float g = amount;
/* 1895 */       amount = Math.max(f / 25.0F, 0.0F);
/* 1896 */       float h = g - amount;
/* 1897 */       if (h > 0.0F && h < 3.4028235E37F) {
/* 1898 */         if (this instanceof ServerPlayerEntity) {
/* 1899 */           ((ServerPlayerEntity)this).increaseStat(Stats.DAMAGE_RESISTED, Math.round(h * 10.0F));
/* 1900 */         } else if (source.getAttacker() instanceof ServerPlayerEntity) {
/* 1901 */           ((ServerPlayerEntity)source.getAttacker()).increaseStat(Stats.DAMAGE_DEALT_RESISTED, Math.round(h * 10.0F));
/*      */         } 
/*      */       }
/*      */     } 
/*      */     
/* 1906 */     if (amount <= 0.0F)
/* 1907 */       return 0.0F; 
/* 1908 */     if (source.isIn(DamageTypeTags.BYPASSES_ENCHANTMENTS)) {
/* 1909 */       return amount;
/*      */     }
/*      */     
/* 1912 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 1913 */       k = EnchantmentHelper.getProtectionAmount(serverWorld, this, source); }
/*      */     else
/* 1915 */     { k = 0.0F; }
/*      */ 
/*      */     
/* 1918 */     if (k > 0.0F) {
/* 1919 */       amount = DamageUtil.getInflictedDamage(amount, k);
/*      */     }
/*      */     
/* 1922 */     return amount;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected void applyDamage(ServerWorld world, DamageSource source, float amount) {
/* 1928 */     if (isInvulnerableTo(world, source))
/* 1929 */       return;  amount = applyArmorToDamage(source, amount);
/* 1930 */     amount = modifyAppliedDamage(source, amount);
/*      */     
/* 1932 */     float f = amount; amount = Math.max(amount - getAbsorptionAmount(), 0.0F); setAbsorptionAmount(getAbsorptionAmount() - f - amount);
/* 1933 */     float g = f - amount;
/* 1934 */     if (g > 0.0F && g < 3.4028235E37F) { Entity entity = source.getAttacker(); if (entity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity;
/* 1935 */         serverPlayerEntity.increaseStat(Stats.DAMAGE_DEALT_ABSORBED, Math.round(g * 10.0F)); }
/*      */        }
/*      */     
/* 1938 */     if (amount == 0.0F)
/* 1939 */       return;  getDamageTracker().onDamage(source, amount);
/* 1940 */     setHealth(getHealth() - amount);
/* 1941 */     setAbsorptionAmount(getAbsorptionAmount() - amount);
/* 1942 */     emitGameEvent((RegistryEntry<GameEvent>)GameEvent.ENTITY_DAMAGE);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public DamageTracker getDamageTracker() {
/* 1948 */     return this.damageTracker;
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public LivingEntity getPrimeAdversary() {
/* 1953 */     if (this.attackingPlayer != null) {
/* 1954 */       return (LivingEntity)this.attackingPlayer.resolve((EntityQueriable<?>)getWorld(), PlayerEntity.class);
/*      */     }
/* 1956 */     return (this.attackerReference != null) ? this.attackerReference.resolve((EntityQueriable<? super LivingEntity>)getWorld(), LivingEntity.class) : null;
/*      */   }
/*      */ 
/*      */   
/*      */   public final float getMaxHealth() {
/* 1961 */     return (float)getAttributeValue(EntityAttributes.MAX_HEALTH);
/*      */   }
/*      */   
/*      */   public final float getMaxAbsorption() {
/* 1965 */     return (float)getAttributeValue(EntityAttributes.MAX_ABSORPTION);
/*      */   }
/*      */   
/*      */   public final int getStuckArrowCount() {
/* 1969 */     return ((Integer)this.dataTracker.get(STUCK_ARROW_COUNT)).intValue();
/*      */   }
/*      */   
/*      */   public final void setStuckArrowCount(int stuckArrowCount) {
/* 1973 */     this.dataTracker.set(STUCK_ARROW_COUNT, Integer.valueOf(stuckArrowCount));
/*      */   }
/*      */   
/*      */   public final int getStingerCount() {
/* 1977 */     return ((Integer)this.dataTracker.get(STINGER_COUNT)).intValue();
/*      */   }
/*      */   
/*      */   public final void setStingerCount(int stingerCount) {
/* 1981 */     this.dataTracker.set(STINGER_COUNT, Integer.valueOf(stingerCount));
/*      */   }
/*      */   
/*      */   private int getHandSwingDuration() {
/* 1985 */     if (StatusEffectUtil.hasHaste(this)) {
/* 1986 */       return 6 - 1 + StatusEffectUtil.getHasteAmplifier(this);
/*      */     }
/* 1988 */     return hasStatusEffect(StatusEffects.MINING_FATIGUE) ? (6 + (1 + getStatusEffect(StatusEffects.MINING_FATIGUE).getAmplifier()) * 2) : 6;
/*      */   }
/*      */ 
/*      */   
/*      */   public void swingHand(Hand hand) {
/* 1993 */     swingHand(hand, false);
/*      */   }
/*      */   
/*      */   public void swingHand(Hand hand, boolean fromServerPlayer) {
/* 1997 */     if (!this.handSwinging || this.handSwingTicks >= getHandSwingDuration() / 2 || this.handSwingTicks < 0) {
/* 1998 */       this.handSwingTicks = -1;
/* 1999 */       this.handSwinging = true;
/* 2000 */       this.preferredHand = hand;
/* 2001 */       if (getWorld() instanceof ServerWorld) {
/*      */         
/* 2003 */         EntityAnimationS2CPacket entityAnimationS2CPacket = new EntityAnimationS2CPacket(this, (hand == Hand.MAIN_HAND) ? 0 : 3);
/*      */         
/* 2005 */         ServerChunkManager serverChunkManager = ((ServerWorld)getWorld()).getChunkManager();
/* 2006 */         if (fromServerPlayer) {
/* 2007 */           serverChunkManager.sendToNearbyPlayers(this, (Packet)entityAnimationS2CPacket);
/*      */         } else {
/* 2009 */           serverChunkManager.sendToOtherNearbyPlayers(this, (Packet)entityAnimationS2CPacket);
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void onDamaged(DamageSource damageSource) {
/* 2017 */     this.limbAnimator.setSpeed(1.5F);
/* 2018 */     this.timeUntilRegen = 20;
/* 2019 */     this.maxHurtTime = 10;
/* 2020 */     this.hurtTime = this.maxHurtTime;
/* 2021 */     SoundEvent soundEvent = getHurtSound(damageSource);
/* 2022 */     if (soundEvent != null) {
/* 2023 */       playSound(soundEvent, getSoundVolume(), (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
/*      */     }
/*      */     
/* 2026 */     this.lastDamageSource = damageSource;
/* 2027 */     this.lastDamageTime = getWorld().getTime();
/*      */   }
/*      */   public void handleStatus(byte status) {
/*      */     SoundEvent soundEvent;
/*      */     int i, j;
/* 2032 */     switch (status)
/*      */     { case 3:
/* 2034 */         soundEvent = getDeathSound();
/* 2035 */         if (soundEvent != null) {
/* 2036 */           playSound(soundEvent, getSoundVolume(), (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
/*      */         }
/*      */         
/* 2039 */         if (!(this instanceof PlayerEntity)) {
/* 2040 */           setHealth(0.0F);
/* 2041 */           onDeath(getDamageSources().generic());
/*      */         } 
/*      */         return;
/*      */       case 46:
/* 2045 */         i = 128;
/*      */         
/* 2047 */         for (j = 0; j < 128; j++) {
/* 2048 */           double d = j / 127.0D;
/* 2049 */           float f = (this.random.nextFloat() - 0.5F) * 0.2F;
/* 2050 */           float g = (this.random.nextFloat() - 0.5F) * 0.2F;
/* 2051 */           float h = (this.random.nextFloat() - 0.5F) * 0.2F;
/* 2052 */           double e = MathHelper.lerp(d, this.lastX, getX()) + (this.random.nextDouble() - 0.5D) * getWidth() * 2.0D;
/* 2053 */           double k = MathHelper.lerp(d, this.lastY, getY()) + this.random.nextDouble() * getHeight();
/* 2054 */           double l = MathHelper.lerp(d, this.lastZ, getZ()) + (this.random.nextDouble() - 0.5D) * getWidth() * 2.0D;
/* 2055 */           getWorld().addParticleClient((ParticleEffect)ParticleTypes.PORTAL, e, k, l, f, g, h);
/*      */         } 
/*      */         return;
/*      */       case 47:
/* 2059 */         playEquipmentBreakEffects(getEquippedStack(EquipmentSlot.MAINHAND));
/*      */         return;
/*      */       case 48:
/* 2062 */         playEquipmentBreakEffects(getEquippedStack(EquipmentSlot.OFFHAND));
/*      */         return;
/*      */       case 49:
/* 2065 */         playEquipmentBreakEffects(getEquippedStack(EquipmentSlot.HEAD));
/*      */         return;
/*      */       case 50:
/* 2068 */         playEquipmentBreakEffects(getEquippedStack(EquipmentSlot.CHEST));
/*      */         return;
/*      */       case 51:
/* 2071 */         playEquipmentBreakEffects(getEquippedStack(EquipmentSlot.LEGS));
/*      */         return;
/*      */       case 52:
/* 2074 */         playEquipmentBreakEffects(getEquippedStack(EquipmentSlot.FEET));
/*      */         return;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       case 65:
/* 2086 */         playEquipmentBreakEffects(getEquippedStack(EquipmentSlot.BODY));
/*      */         return;
/*      */ 
/*      */ 
/*      */       
/*      */       case 68:
/* 2092 */         playEquipmentBreakEffects(getEquippedStack(EquipmentSlot.SADDLE)); return;case 54: HoneyBlock.addRichParticles(this); return;
/*      */       case 55: swapHandStacks(); return;
/*      */       case 60: addDeathParticles(); return;
/* 2095 */       case 67: addBubbleParticles(); return; }  super.handleStatus(status);
/*      */   }
/*      */ 
/*      */   
/*      */   public void addDeathParticles() {
/* 2100 */     for (int i = 0; i < 20; i++) {
/* 2101 */       double d = this.random.nextGaussian() * 0.02D;
/* 2102 */       double e = this.random.nextGaussian() * 0.02D;
/* 2103 */       double f = this.random.nextGaussian() * 0.02D;
/* 2104 */       double g = 10.0D;
/* 2105 */       getWorld().addParticleClient((ParticleEffect)ParticleTypes.POOF, getParticleX(1.0D) - d * 10.0D, getRandomBodyY() - e * 10.0D, getParticleZ(1.0D) - f * 10.0D, d, e, f);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void addBubbleParticles() {
/* 2111 */     Vec3d vec3d = getVelocity();
/*      */     
/* 2113 */     for (int i = 0; i < 8; i++) {
/* 2114 */       double d = this.random.nextTriangular(0.0D, 1.0D);
/* 2115 */       double e = this.random.nextTriangular(0.0D, 1.0D);
/* 2116 */       double f = this.random.nextTriangular(0.0D, 1.0D);
/* 2117 */       getWorld().addParticleClient((ParticleEffect)ParticleTypes.BUBBLE, getX() + d, getY() + e, getZ() + f, vec3d.x, vec3d.y, vec3d.z);
/*      */     } 
/*      */   }
/*      */   
/*      */   private void swapHandStacks() {
/* 2122 */     ItemStack itemStack = getEquippedStack(EquipmentSlot.OFFHAND);
/* 2123 */     equipStack(EquipmentSlot.OFFHAND, getEquippedStack(EquipmentSlot.MAINHAND));
/* 2124 */     equipStack(EquipmentSlot.MAINHAND, itemStack);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void tickInVoid() {
/* 2129 */     serverDamage(getDamageSources().outOfWorld(), 4.0F);
/*      */   }
/*      */   
/*      */   protected void tickHandSwing() {
/* 2133 */     int i = getHandSwingDuration();
/* 2134 */     if (this.handSwinging) {
/* 2135 */       this.handSwingTicks++;
/* 2136 */       if (this.handSwingTicks >= i) {
/* 2137 */         this.handSwingTicks = 0;
/* 2138 */         this.handSwinging = false;
/*      */       } 
/*      */     } else {
/* 2141 */       this.handSwingTicks = 0;
/*      */     } 
/*      */     
/* 2144 */     this.handSwingProgress = this.handSwingTicks / i;
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public EntityAttributeInstance getAttributeInstance(RegistryEntry<EntityAttribute> attribute) {
/* 2149 */     return getAttributes().getCustomInstance(attribute);
/*      */   }
/*      */   
/*      */   public double getAttributeValue(RegistryEntry<EntityAttribute> attribute) {
/* 2153 */     return getAttributes().getValue(attribute);
/*      */   }
/*      */   
/*      */   public double getAttributeBaseValue(RegistryEntry<EntityAttribute> attribute) {
/* 2157 */     return getAttributes().getBaseValue(attribute);
/*      */   }
/*      */   
/*      */   public AttributeContainer getAttributes() {
/* 2161 */     return this.attributes;
/*      */   }
/*      */   
/*      */   public ItemStack getMainHandStack() {
/* 2165 */     return getEquippedStack(EquipmentSlot.MAINHAND);
/*      */   }
/*      */   
/*      */   public ItemStack getOffHandStack() {
/* 2169 */     return getEquippedStack(EquipmentSlot.OFFHAND);
/*      */   }
/*      */   
/*      */   public ItemStack getStackInArm(Arm arm) {
/* 2173 */     return (getMainArm() == arm) ? getMainHandStack() : getOffHandStack();
/*      */   }
/*      */ 
/*      */   
/*      */   @NotNull
/*      */   public ItemStack getWeaponStack() {
/* 2179 */     return getMainHandStack();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isHolding(Item item) {
/* 2188 */     return isHolding(stack -> stack.isOf(item));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isHolding(Predicate<ItemStack> predicate) {
/* 2197 */     return (predicate.test(getMainHandStack()) || predicate.test(getOffHandStack()));
/*      */   }
/*      */   
/*      */   public ItemStack getStackInHand(Hand hand) {
/* 2201 */     if (hand == Hand.MAIN_HAND)
/* 2202 */       return getEquippedStack(EquipmentSlot.MAINHAND); 
/* 2203 */     if (hand == Hand.OFF_HAND) {
/* 2204 */       return getEquippedStack(EquipmentSlot.OFFHAND);
/*      */     }
/* 2206 */     throw new IllegalArgumentException("Invalid hand " + String.valueOf(hand));
/*      */   }
/*      */ 
/*      */   
/*      */   public void setStackInHand(Hand hand, ItemStack stack) {
/* 2211 */     if (hand == Hand.MAIN_HAND) {
/* 2212 */       equipStack(EquipmentSlot.MAINHAND, stack);
/*      */     }
/* 2214 */     else if (hand == Hand.OFF_HAND) {
/*      */ 
/*      */ 
/*      */       
/* 2218 */       equipStack(EquipmentSlot.OFFHAND, stack);
/*      */     } else {
/*      */       throw new IllegalArgumentException("Invalid hand " + String.valueOf(hand));
/*      */     } 
/*      */   } public boolean hasStackEquipped(EquipmentSlot slot) {
/* 2223 */     return !getEquippedStack(slot).isEmpty();
/*      */   }
/*      */   
/*      */   public boolean canUseSlot(EquipmentSlot slot) {
/* 2227 */     return true;
/*      */   }
/*      */   
/*      */   public ItemStack getEquippedStack(EquipmentSlot slot) {
/* 2231 */     return this.equipment.get(slot);
/*      */   }
/*      */   
/*      */   public void equipStack(EquipmentSlot slot, ItemStack stack) {
/* 2235 */     onEquipStack(slot, this.equipment.put(slot, stack), stack);
/*      */   }
/*      */   
/*      */   public float getArmorVisibility() {
/* 2239 */     int i = 0;
/* 2240 */     int j = 0;
/*      */     
/* 2242 */     for (EquipmentSlot equipmentSlot : AttributeModifierSlot.ARMOR) {
/* 2243 */       if (equipmentSlot.getType() != EquipmentSlot.Type.HUMANOID_ARMOR)
/* 2244 */         continue;  ItemStack itemStack = getEquippedStack(equipmentSlot);
/* 2245 */       if (!itemStack.isEmpty()) {
/* 2246 */         j++;
/*      */       }
/*      */       
/* 2249 */       i++;
/*      */     } 
/*      */ 
/*      */     
/* 2253 */     return (i > 0) ? (j / i) : 0.0F;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setSprinting(boolean sprinting) {
/* 2258 */     super.setSprinting(sprinting);
/* 2259 */     EntityAttributeInstance entityAttributeInstance = getAttributeInstance(EntityAttributes.MOVEMENT_SPEED);
/* 2260 */     entityAttributeInstance.removeModifier(SPRINTING_SPEED_BOOST.id());
/* 2261 */     if (sprinting) {
/* 2262 */       entityAttributeInstance.addTemporaryModifier(SPRINTING_SPEED_BOOST);
/*      */     }
/*      */   }
/*      */   
/*      */   protected float getSoundVolume() {
/* 2267 */     return 1.0F;
/*      */   }
/*      */   
/*      */   public float getSoundPitch() {
/* 2271 */     return isBaby() ? ((this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.5F) : ((this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
/*      */   }
/*      */   
/*      */   protected boolean isImmobile() {
/* 2275 */     return isDead();
/*      */   }
/*      */ 
/*      */   
/*      */   public void pushAwayFrom(Entity entity) {
/* 2280 */     if (!isSleeping()) {
/* 2281 */       super.pushAwayFrom(entity);
/*      */     }
/*      */   }
/*      */   
/*      */   private void onDismounted(Entity vehicle) {
/*      */     Vec3d vec3d;
/* 2287 */     if (isRemoved()) {
/* 2288 */       vec3d = getPos();
/* 2289 */     } else if (vehicle.isRemoved() || getWorld().getBlockState(vehicle.getBlockPos()).isIn(BlockTags.PORTALS)) {
/*      */ 
/*      */       
/* 2292 */       double d = Math.max(getY(), vehicle.getY());
/* 2293 */       vec3d = new Vec3d(getX(), d, getZ());
/* 2294 */       boolean bl = (getWidth() <= 4.0F && getHeight() <= 4.0F);
/* 2295 */       if (bl) {
/* 2296 */         double e = getHeight() / 2.0D;
/* 2297 */         Vec3d vec3d2 = vec3d.add(0.0D, e, 0.0D);
/* 2298 */         VoxelShape voxelShape = VoxelShapes.cuboid(Box.of(vec3d2, getWidth(), getHeight(), getWidth()));
/*      */ 
/*      */ 
/*      */         
/* 2302 */         vec3d = getWorld().findClosestCollision(this, voxelShape, vec3d2, getWidth(), getHeight(), getWidth()).map(pos -> pos.add(0.0D, -d, 0.0D)).orElse(vec3d);
/*      */       } 
/*      */     } else {
/*      */       vec3d = vehicle.updatePassengerForDismount(this);
/* 2306 */     }  requestTeleportAndDismount(vec3d.x, vec3d.y, vec3d.z);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean shouldRenderName() {
/* 2311 */     return isCustomNameVisible();
/*      */   }
/*      */   
/*      */   protected float getJumpVelocity() {
/* 2315 */     return getJumpVelocity(1.0F);
/*      */   }
/*      */   
/*      */   protected float getJumpVelocity(float strength) {
/* 2319 */     return (float)getAttributeValue(EntityAttributes.JUMP_STRENGTH) * strength * getJumpVelocityMultiplier() + getJumpBoostVelocityModifier();
/*      */   }
/*      */   
/*      */   public float getJumpBoostVelocityModifier() {
/* 2323 */     return hasStatusEffect(StatusEffects.JUMP_BOOST) ? (0.1F * (getStatusEffect(StatusEffects.JUMP_BOOST).getAmplifier() + 1.0F)) : 0.0F;
/*      */   }
/*      */   
/*      */   @VisibleForTesting
/*      */   public void jump() {
/* 2328 */     float f = getJumpVelocity();
/* 2329 */     if (f <= 1.0E-5F)
/* 2330 */       return;  Vec3d vec3d = getVelocity();
/* 2331 */     setVelocity(vec3d.x, Math.max(f, vec3d.y), vec3d.z);
/* 2332 */     if (isSprinting()) {
/* 2333 */       float g = getYaw() * 0.017453292F;
/* 2334 */       addVelocityInternal(new Vec3d(-MathHelper.sin(g) * 0.2D, 0.0D, MathHelper.cos(g) * 0.2D));
/*      */     } 
/*      */     
/* 2337 */     this.velocityDirty = true;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void knockDownwards() {
/* 2342 */     setVelocity(getVelocity().add(0.0D, -0.03999999910593033D, 0.0D));
/*      */   }
/*      */   
/*      */   protected void swimUpward(TagKey<Fluid> fluid) {
/* 2346 */     setVelocity(getVelocity().add(0.0D, 0.03999999910593033D, 0.0D));
/*      */   }
/*      */   
/*      */   protected float getBaseWaterMovementSpeedMultiplier() {
/* 2350 */     return 0.8F;
/*      */   }
/*      */   
/*      */   public boolean canWalkOnFluid(FluidState state) {
/* 2354 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   protected double getGravity() {
/* 2359 */     return getAttributeValue(EntityAttributes.GRAVITY);
/*      */   }
/*      */   
/*      */   protected double getEffectiveGravity() {
/* 2363 */     boolean bl = ((getVelocity()).y <= 0.0D);
/* 2364 */     return (bl && hasStatusEffect(StatusEffects.SLOW_FALLING)) ? Math.min(getFinalGravity(), 0.01D) : getFinalGravity();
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
/*      */   public void travel(Vec3d movementInput) {
/* 2377 */     FluidState fluidState = getWorld().getFluidState(getBlockPos());
/* 2378 */     if ((isTouchingWater() || isInLava()) && shouldSwimInFluids() && !canWalkOnFluid(fluidState)) {
/* 2379 */       travelInFluid(movementInput);
/* 2380 */     } else if (isGliding()) {
/* 2381 */       travelGliding(movementInput);
/*      */     } else {
/* 2383 */       travelMidAir(movementInput);
/*      */     } 
/*      */   }
/*      */   
/*      */   protected void travelFlying(Vec3d movementInput, float speed) {
/* 2388 */     travelFlying(movementInput, 0.02F, 0.02F, speed);
/*      */   }
/*      */   
/*      */   protected void travelFlying(Vec3d movementInput, float inWaterSpeed, float inLavaSpeed, float regularSpeed) {
/* 2392 */     if (isTouchingWater()) {
/* 2393 */       updateVelocity(inWaterSpeed, movementInput);
/* 2394 */       move(MovementType.SELF, getVelocity());
/* 2395 */       setVelocity(getVelocity().multiply(0.800000011920929D));
/* 2396 */     } else if (isInLava()) {
/* 2397 */       updateVelocity(inLavaSpeed, movementInput);
/* 2398 */       move(MovementType.SELF, getVelocity());
/* 2399 */       setVelocity(getVelocity().multiply(0.5D));
/*      */     } else {
/* 2401 */       updateVelocity(regularSpeed, movementInput);
/* 2402 */       move(MovementType.SELF, getVelocity());
/* 2403 */       setVelocity(getVelocity().multiply(0.9100000262260437D));
/*      */     } 
/*      */   }
/*      */   
/*      */   private void travelMidAir(Vec3d movementInput) {
/* 2408 */     BlockPos blockPos = getVelocityAffectingPos();
/* 2409 */     float f = isOnGround() ? getWorld().getBlockState(blockPos).getBlock().getSlipperiness() : 1.0F;
/* 2410 */     float g = f * 0.91F;
/* 2411 */     Vec3d vec3d = applyMovementInput(movementInput, f);
/* 2412 */     double d = vec3d.y;
/* 2413 */     StatusEffectInstance statusEffectInstance = getStatusEffect(StatusEffects.LEVITATION);
/* 2414 */     if (statusEffectInstance != null) {
/* 2415 */       d += (0.05D * (statusEffectInstance.getAmplifier() + 1) - vec3d.y) * 0.2D;
/* 2416 */     } else if (!(getWorld()).isClient || getWorld().isChunkLoaded(blockPos)) {
/* 2417 */       d -= getEffectiveGravity();
/* 2418 */     } else if (getY() > getWorld().getBottomY()) {
/* 2419 */       d = -0.1D;
/*      */     } else {
/* 2421 */       d = 0.0D;
/*      */     } 
/*      */     
/* 2424 */     if (hasNoDrag()) {
/* 2425 */       setVelocity(vec3d.x, d, vec3d.z);
/*      */     } else {
/* 2427 */       float h = (this instanceof Flutterer) ? g : 0.98F;
/* 2428 */       setVelocity(vec3d.x * g, d * h, vec3d.z * g);
/*      */     } 
/*      */   }
/*      */   
/*      */   private void travelInFluid(Vec3d movementInput) {
/* 2433 */     boolean bl = ((getVelocity()).y <= 0.0D);
/* 2434 */     double d = getY();
/* 2435 */     double e = getEffectiveGravity();
/* 2436 */     if (isTouchingWater()) {
/* 2437 */       float f = isSprinting() ? 0.9F : getBaseWaterMovementSpeedMultiplier();
/* 2438 */       float g = 0.02F;
/* 2439 */       float h = (float)getAttributeValue(EntityAttributes.WATER_MOVEMENT_EFFICIENCY);
/* 2440 */       if (!isOnGround()) {
/* 2441 */         h *= 0.5F;
/*      */       }
/*      */       
/* 2444 */       if (h > 0.0F) {
/* 2445 */         f += (0.54600006F - f) * h;
/* 2446 */         g += (getMovementSpeed() - g) * h;
/*      */       } 
/*      */       
/* 2449 */       if (hasStatusEffect(StatusEffects.DOLPHINS_GRACE)) {
/* 2450 */         f = 0.96F;
/*      */       }
/*      */       
/* 2453 */       updateVelocity(g, movementInput);
/* 2454 */       move(MovementType.SELF, getVelocity());
/* 2455 */       Vec3d vec3d = getVelocity();
/* 2456 */       if (this.horizontalCollision && isClimbing()) {
/* 2457 */         vec3d = new Vec3d(vec3d.x, 0.2D, vec3d.z);
/*      */       }
/*      */       
/* 2460 */       vec3d = vec3d.multiply(f, 0.800000011920929D, f);
/* 2461 */       setVelocity(applyFluidMovingSpeed(e, bl, vec3d));
/*      */     } else {
/* 2463 */       updateVelocity(0.02F, movementInput);
/* 2464 */       move(MovementType.SELF, getVelocity());
/* 2465 */       if (getFluidHeight(FluidTags.LAVA) <= getSwimHeight()) {
/* 2466 */         setVelocity(getVelocity().multiply(0.5D, 0.800000011920929D, 0.5D));
/* 2467 */         Vec3d vec3d = applyFluidMovingSpeed(e, bl, getVelocity());
/* 2468 */         setVelocity(vec3d);
/*      */       } else {
/* 2470 */         setVelocity(getVelocity().multiply(0.5D));
/*      */       } 
/*      */       
/* 2473 */       if (e != 0.0D) {
/* 2474 */         setVelocity(getVelocity().add(0.0D, -e / 4.0D, 0.0D));
/*      */       }
/*      */     } 
/*      */     
/* 2478 */     Vec3d vec3d2 = getVelocity();
/* 2479 */     if (this.horizontalCollision && doesNotCollide(vec3d2.x, vec3d2.y + 0.6000000238418579D - getY() + d, vec3d2.z)) {
/* 2480 */       setVelocity(vec3d2.x, 0.30000001192092896D, vec3d2.z);
/*      */     }
/*      */   }
/*      */   
/*      */   private void travelGliding(Vec3d movementInput) {
/* 2485 */     if (isClimbing()) {
/* 2486 */       travelMidAir(movementInput);
/* 2487 */       stopGliding(); return;
/*      */     } 
/* 2489 */     Vec3d vec3d = getVelocity();
/* 2490 */     double d = vec3d.horizontalLength();
/* 2491 */     setVelocity(calcGlidingVelocity(vec3d));
/* 2492 */     move(MovementType.SELF, getVelocity());
/* 2493 */     if (!(getWorld()).isClient) {
/* 2494 */       double e = getVelocity().horizontalLength();
/* 2495 */       checkGlidingCollision(d, e);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void stopGliding() {
/* 2501 */     setFlag(7, true);
/* 2502 */     setFlag(7, false);
/*      */   }
/*      */   
/*      */   private Vec3d calcGlidingVelocity(Vec3d oldVelocity) {
/* 2506 */     Vec3d vec3d = getRotationVector();
/* 2507 */     float f = getPitch() * 0.017453292F;
/* 2508 */     double d = Math.sqrt(vec3d.x * vec3d.x + vec3d.z * vec3d.z);
/* 2509 */     double e = oldVelocity.horizontalLength();
/* 2510 */     double g = getEffectiveGravity();
/* 2511 */     double h = MathHelper.square(Math.cos(f));
/* 2512 */     oldVelocity = oldVelocity.add(0.0D, g * (-1.0D + h * 0.75D), 0.0D);
/* 2513 */     if (oldVelocity.y < 0.0D && d > 0.0D) {
/* 2514 */       double i = oldVelocity.y * -0.1D * h;
/* 2515 */       oldVelocity = oldVelocity.add(vec3d.x * i / d, i, vec3d.z * i / d);
/*      */     } 
/*      */     
/* 2518 */     if (f < 0.0F && d > 0.0D) {
/* 2519 */       double i = e * -MathHelper.sin(f) * 0.04D;
/* 2520 */       oldVelocity = oldVelocity.add(-vec3d.x * i / d, i * 3.2D, -vec3d.z * i / d);
/*      */     } 
/*      */     
/* 2523 */     if (d > 0.0D) {
/* 2524 */       oldVelocity = oldVelocity.add((vec3d.x / d * e - oldVelocity.x) * 0.1D, 0.0D, (vec3d.z / d * e - oldVelocity.z) * 0.1D);
/*      */     }
/*      */     
/* 2527 */     return oldVelocity.multiply(0.9900000095367432D, 0.9800000190734863D, 0.9900000095367432D);
/*      */   }
/*      */   
/*      */   private void checkGlidingCollision(double oldSpeed, double newSpeed) {
/* 2531 */     if (this.horizontalCollision) {
/* 2532 */       double d = oldSpeed - newSpeed;
/* 2533 */       float f = (float)(d * 10.0D - 3.0D);
/* 2534 */       if (f > 0.0F) {
/* 2535 */         playSound(getFallSound((int)f), 1.0F, 1.0F);
/* 2536 */         serverDamage(getDamageSources().flyIntoWall(), f);
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   private void travelControlled(PlayerEntity controllingPlayer, Vec3d movementInput) {
/* 2542 */     Vec3d vec3d = getControlledMovementInput(controllingPlayer, movementInput);
/* 2543 */     tickControlled(controllingPlayer, vec3d);
/* 2544 */     if (canMoveVoluntarily()) {
/* 2545 */       setMovementSpeed(getSaddledSpeed(controllingPlayer));
/* 2546 */       travel(vec3d);
/*      */     } else {
/* 2548 */       setVelocity(Vec3d.ZERO);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   protected void tickControlled(PlayerEntity controllingPlayer, Vec3d movementInput) {}
/*      */   
/*      */   protected Vec3d getControlledMovementInput(PlayerEntity controllingPlayer, Vec3d movementInput) {
/* 2556 */     return movementInput;
/*      */   }
/*      */   
/*      */   protected float getSaddledSpeed(PlayerEntity controllingPlayer) {
/* 2560 */     return getMovementSpeed();
/*      */   }
/*      */   
/*      */   public void updateLimbs(boolean flutter) {
/* 2564 */     float f = (float)MathHelper.magnitude(getX() - this.lastX, flutter ? (getY() - this.lastY) : 0.0D, getZ() - this.lastZ);
/* 2565 */     if (hasVehicle() || !isAlive()) {
/*      */ 
/*      */       
/* 2568 */       this.limbAnimator.reset();
/*      */     } else {
/*      */       updateLimbs(f);
/*      */     } 
/*      */   } protected void updateLimbs(float posDelta) {
/* 2573 */     float f = Math.min(posDelta * 4.0F, 1.0F);
/* 2574 */     this.limbAnimator.updateLimbs(f, 0.4F, isBaby() ? 3.0F : 1.0F);
/*      */   }
/*      */   
/*      */   private Vec3d applyMovementInput(Vec3d movementInput, float slipperiness) {
/* 2578 */     updateVelocity(getMovementSpeed(slipperiness), movementInput);
/* 2579 */     setVelocity(applyClimbingSpeed(getVelocity()));
/* 2580 */     move(MovementType.SELF, getVelocity());
/* 2581 */     Vec3d vec3d = getVelocity();
/* 2582 */     if ((this.horizontalCollision || this.jumping) && (isClimbing() || (this.wasInPowderSnow && PowderSnowBlock.canWalkOnPowderSnow(this)))) {
/* 2583 */       vec3d = new Vec3d(vec3d.x, 0.2D, vec3d.z);
/*      */     }
/*      */     
/* 2586 */     return vec3d;
/*      */   }
/*      */   
/*      */   public Vec3d applyFluidMovingSpeed(double gravity, boolean falling, Vec3d motion) {
/* 2590 */     if (gravity != 0.0D && !isSprinting()) {
/*      */       double d;
/* 2592 */       if (falling && Math.abs(motion.y - 0.005D) >= 0.003D && Math.abs(motion.y - gravity / 16.0D) < 0.003D) {
/* 2593 */         d = -0.003D;
/*      */       } else {
/* 2595 */         d = motion.y - gravity / 16.0D;
/*      */       } 
/*      */       
/* 2598 */       return new Vec3d(motion.x, d, motion.z);
/*      */     } 
/* 2600 */     return motion;
/*      */   }
/*      */ 
/*      */   
/*      */   private Vec3d applyClimbingSpeed(Vec3d motion) {
/* 2605 */     if (isClimbing()) {
/* 2606 */       onLanding();
/* 2607 */       float f = 0.15F;
/* 2608 */       double d = MathHelper.clamp(motion.x, -0.15000000596046448D, 0.15000000596046448D);
/* 2609 */       double e = MathHelper.clamp(motion.z, -0.15000000596046448D, 0.15000000596046448D);
/* 2610 */       double g = Math.max(motion.y, -0.15000000596046448D);
/* 2611 */       if (g < 0.0D && !getBlockStateAtPos().isOf(Blocks.SCAFFOLDING) && isHoldingOntoLadder() && this instanceof PlayerEntity) {
/* 2612 */         g = 0.0D;
/*      */       }
/*      */       
/* 2615 */       motion = new Vec3d(d, g, e);
/*      */     } 
/*      */     
/* 2618 */     return motion;
/*      */   }
/*      */   
/*      */   private float getMovementSpeed(float slipperiness) {
/* 2622 */     return isOnGround() ? (getMovementSpeed() * 0.21600002F / slipperiness * slipperiness * slipperiness) : getOffGroundSpeed();
/*      */   }
/*      */   
/*      */   protected float getOffGroundSpeed() {
/* 2626 */     return (getControllingPassenger() instanceof PlayerEntity) ? (getMovementSpeed() * 0.1F) : 0.02F;
/*      */   }
/*      */   
/*      */   public float getMovementSpeed() {
/* 2630 */     return this.movementSpeed;
/*      */   }
/*      */   
/*      */   public void setMovementSpeed(float movementSpeed) {
/* 2634 */     this.movementSpeed = movementSpeed;
/*      */   }
/*      */   
/*      */   public boolean tryAttack(ServerWorld world, Entity target) {
/* 2638 */     onAttacking(target);
/* 2639 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public void tick() {
/* 2644 */     super.tick();
/* 2645 */     tickActiveItemStack();
/* 2646 */     updateLeaningPitch();
/* 2647 */     if (!(getWorld()).isClient) {
/* 2648 */       int i = getStuckArrowCount();
/* 2649 */       if (i > 0) {
/* 2650 */         if (this.stuckArrowTimer <= 0) {
/* 2651 */           this.stuckArrowTimer = 20 * (30 - i);
/*      */         }
/*      */         
/* 2654 */         this.stuckArrowTimer--;
/* 2655 */         if (this.stuckArrowTimer <= 0) {
/* 2656 */           setStuckArrowCount(i - 1);
/*      */         }
/*      */       } 
/*      */       
/* 2660 */       int j = getStingerCount();
/* 2661 */       if (j > 0) {
/* 2662 */         if (this.stuckStingerTimer <= 0) {
/* 2663 */           this.stuckStingerTimer = 20 * (30 - j);
/*      */         }
/*      */         
/* 2666 */         this.stuckStingerTimer--;
/* 2667 */         if (this.stuckStingerTimer <= 0) {
/* 2668 */           setStingerCount(j - 1);
/*      */         }
/*      */       } 
/*      */       
/* 2672 */       sendEquipmentChanges();
/* 2673 */       if (this.age % 20 == 0) {
/* 2674 */         getDamageTracker().update();
/*      */       }
/*      */       
/* 2677 */       if (isSleeping() && !isSleepingInBed()) {
/* 2678 */         wakeUp();
/*      */       }
/*      */     } 
/*      */     
/* 2682 */     if (!isRemoved()) {
/* 2683 */       tickMovement();
/*      */     }
/*      */     
/* 2686 */     double d = getX() - this.lastX;
/* 2687 */     double e = getZ() - this.lastZ;
/* 2688 */     float f = (float)(d * d + e * e);
/* 2689 */     float g = this.bodyYaw;
/* 2690 */     if (f > 0.0025000002F) {
/* 2691 */       float h = (float)MathHelper.atan2(e, d) * 57.295776F - 90.0F;
/* 2692 */       float k = MathHelper.abs(MathHelper.wrapDegrees(getYaw()) - h);
/* 2693 */       if (95.0F < k && k < 265.0F) {
/* 2694 */         g = h - 180.0F;
/*      */       } else {
/* 2696 */         g = h;
/*      */       } 
/*      */     } 
/*      */     
/* 2700 */     if (this.handSwingProgress > 0.0F) {
/* 2701 */       g = getYaw();
/*      */     }
/*      */     
/* 2704 */     Profiler profiler = Profilers.get();
/* 2705 */     profiler.push("headTurn");
/* 2706 */     turnHead(g);
/* 2707 */     profiler.pop();
/* 2708 */     profiler.push("rangeChecks");
/*      */     
/* 2710 */     while (getYaw() - this.lastYaw < -180.0F) {
/* 2711 */       this.lastYaw -= 360.0F;
/*      */     }
/*      */     
/* 2714 */     while (getYaw() - this.lastYaw >= 180.0F) {
/* 2715 */       this.lastYaw += 360.0F;
/*      */     }
/*      */     
/* 2718 */     while (this.bodyYaw - this.lastBodyYaw < -180.0F) {
/* 2719 */       this.lastBodyYaw -= 360.0F;
/*      */     }
/*      */     
/* 2722 */     while (this.bodyYaw - this.lastBodyYaw >= 180.0F) {
/* 2723 */       this.lastBodyYaw += 360.0F;
/*      */     }
/*      */     
/* 2726 */     while (getPitch() - this.lastPitch < -180.0F) {
/* 2727 */       this.lastPitch -= 360.0F;
/*      */     }
/*      */     
/* 2730 */     while (getPitch() - this.lastPitch >= 180.0F) {
/* 2731 */       this.lastPitch += 360.0F;
/*      */     }
/*      */     
/* 2734 */     while (this.headYaw - this.lastHeadYaw < -180.0F) {
/* 2735 */       this.lastHeadYaw -= 360.0F;
/*      */     }
/*      */     
/* 2738 */     while (this.headYaw - this.lastHeadYaw >= 180.0F) {
/* 2739 */       this.lastHeadYaw += 360.0F;
/*      */     }
/*      */     
/* 2742 */     profiler.pop();
/* 2743 */     if (isGliding()) {
/* 2744 */       this.glidingTicks++;
/*      */     } else {
/* 2746 */       this.glidingTicks = 0;
/*      */     } 
/*      */     
/* 2749 */     if (isSleeping()) {
/* 2750 */       setPitch(0.0F);
/*      */     }
/*      */     
/* 2753 */     updateAttributes();
/* 2754 */     this.elytraFlightController.update();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void sendEquipmentChanges() {
/* 2761 */     Map<EquipmentSlot, ItemStack> map = getEquipmentChanges();
/* 2762 */     if (map != null) {
/* 2763 */       checkHandStackSwap(map);
/* 2764 */       if (!map.isEmpty()) {
/* 2765 */         sendEquipmentChanges(map);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   private Map<EquipmentSlot, ItemStack> getEquipmentChanges() {
/* 2776 */     Map<EquipmentSlot, ItemStack> map = null;
/*      */     
/* 2778 */     for (EquipmentSlot equipmentSlot : EquipmentSlot.VALUES) {
/* 2779 */       ItemStack itemStack = this.lastEquipmentStacks.get(equipmentSlot);
/* 2780 */       ItemStack itemStack2 = getEquippedStack(equipmentSlot);
/* 2781 */       if (areItemsDifferent(itemStack, itemStack2)) {
/* 2782 */         if (map == null) {
/* 2783 */           map = Maps.newEnumMap(EquipmentSlot.class);
/*      */         }
/*      */         
/* 2786 */         map.put(equipmentSlot, itemStack2);
/* 2787 */         AttributeContainer attributeContainer = getAttributes();
/* 2788 */         if (!itemStack.isEmpty()) {
/* 2789 */           onEquipmentRemoved(itemStack, equipmentSlot, attributeContainer);
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/* 2794 */     if (map != null) {
/* 2795 */       for (Iterator<Map.Entry<EquipmentSlot, ItemStack>> iterator = map.entrySet().iterator(); iterator.hasNext(); ) { Map.Entry<EquipmentSlot, ItemStack> entry = iterator.next();
/* 2796 */         EquipmentSlot equipmentSlot2 = entry.getKey();
/* 2797 */         ItemStack itemStack2 = entry.getValue();
/* 2798 */         if (!itemStack2.isEmpty() && !itemStack2.shouldBreak()) {
/* 2799 */           itemStack2.applyAttributeModifiers(equipmentSlot2, (attribute, modifier) -> {
/*      */                 EntityAttributeInstance entityAttributeInstance = this.attributes.getCustomInstance(attribute);
/*      */                 if (entityAttributeInstance != null) {
/*      */                   entityAttributeInstance.removeModifier(modifier.id());
/*      */                   entityAttributeInstance.addTemporaryModifier(modifier);
/*      */                 } 
/*      */               });
/* 2806 */           World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 2807 */             EnchantmentHelper.applyLocationBasedEffects(serverWorld, itemStack2, this, equipmentSlot2); }
/*      */         
/*      */         }  }
/*      */     
/*      */     }
/*      */     
/* 2813 */     return map;
/*      */   }
/*      */   
/*      */   public boolean areItemsDifferent(ItemStack stack, ItemStack stack2) {
/* 2817 */     return !ItemStack.areEqual(stack2, stack);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void checkHandStackSwap(Map<EquipmentSlot, ItemStack> equipmentChanges) {
/* 2824 */     ItemStack itemStack = equipmentChanges.get(EquipmentSlot.MAINHAND);
/* 2825 */     ItemStack itemStack2 = equipmentChanges.get(EquipmentSlot.OFFHAND);
/* 2826 */     if (itemStack != null && itemStack2 != null && 
/*      */       
/* 2828 */       ItemStack.areEqual(itemStack, this.lastEquipmentStacks.get(EquipmentSlot.OFFHAND)) && 
/* 2829 */       ItemStack.areEqual(itemStack2, this.lastEquipmentStacks.get(EquipmentSlot.MAINHAND))) {
/* 2830 */       ((ServerWorld)getWorld()).getChunkManager().sendToOtherNearbyPlayers(this, (Packet)new EntityStatusS2CPacket(this, (byte)55));
/* 2831 */       equipmentChanges.remove(EquipmentSlot.MAINHAND);
/* 2832 */       equipmentChanges.remove(EquipmentSlot.OFFHAND);
/* 2833 */       this.lastEquipmentStacks.put(EquipmentSlot.MAINHAND, itemStack.copy());
/* 2834 */       this.lastEquipmentStacks.put(EquipmentSlot.OFFHAND, itemStack2.copy());
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private void sendEquipmentChanges(Map<EquipmentSlot, ItemStack> equipmentChanges) {
/* 2844 */     List<Pair<EquipmentSlot, ItemStack>> list = Lists.newArrayListWithCapacity(equipmentChanges.size());
/* 2845 */     equipmentChanges.forEach((slot, stack) -> {
/*      */           ItemStack itemStack = stack.copy();
/*      */           list.add(Pair.of(slot, itemStack));
/*      */           this.lastEquipmentStacks.put(slot, itemStack);
/*      */         });
/* 2850 */     ((ServerWorld)getWorld()).getChunkManager().sendToOtherNearbyPlayers(this, (Packet)new EntityEquipmentUpdateS2CPacket(getId(), list));
/*      */   }
/*      */   
/*      */   protected void turnHead(float bodyRotation) {
/* 2854 */     float f = MathHelper.wrapDegrees(bodyRotation - this.bodyYaw);
/* 2855 */     this.bodyYaw += f * 0.3F;
/* 2856 */     float g = MathHelper.wrapDegrees(getYaw() - this.bodyYaw);
/* 2857 */     float h = getMaxRelativeHeadRotation();
/* 2858 */     if (Math.abs(g) > h) {
/* 2859 */       this.bodyYaw += g - MathHelper.sign(g) * h;
/*      */     }
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected float getMaxRelativeHeadRotation() {
/* 2867 */     return 50.0F;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void tickMovement() {
/*      */     // Byte code:
/*      */     //   0: aload_0
/*      */     //   1: getfield jumpingCooldown : I
/*      */     //   4: ifle -> 17
/*      */     //   7: aload_0
/*      */     //   8: dup
/*      */     //   9: getfield jumpingCooldown : I
/*      */     //   12: iconst_1
/*      */     //   13: isub
/*      */     //   14: putfield jumpingCooldown : I
/*      */     //   17: aload_0
/*      */     //   18: invokevirtual isInterpolating : ()Z
/*      */     //   21: ifeq -> 34
/*      */     //   24: aload_0
/*      */     //   25: invokevirtual getInterpolator : ()Lnet/minecraft/entity/PositionInterpolator;
/*      */     //   28: invokevirtual tick : ()V
/*      */     //   31: goto -> 55
/*      */     //   34: aload_0
/*      */     //   35: invokevirtual canMoveVoluntarily : ()Z
/*      */     //   38: ifne -> 55
/*      */     //   41: aload_0
/*      */     //   42: aload_0
/*      */     //   43: invokevirtual getVelocity : ()Lnet/minecraft/util/math/Vec3d;
/*      */     //   46: ldc2_w 0.98
/*      */     //   49: invokevirtual multiply : (D)Lnet/minecraft/util/math/Vec3d;
/*      */     //   52: invokevirtual setVelocity : (Lnet/minecraft/util/math/Vec3d;)V
/*      */     //   55: aload_0
/*      */     //   56: getfield headTrackingIncrements : I
/*      */     //   59: ifle -> 84
/*      */     //   62: aload_0
/*      */     //   63: aload_0
/*      */     //   64: getfield headTrackingIncrements : I
/*      */     //   67: aload_0
/*      */     //   68: getfield serverHeadYaw : D
/*      */     //   71: invokevirtual lerpHeadYaw : (ID)V
/*      */     //   74: aload_0
/*      */     //   75: dup
/*      */     //   76: getfield headTrackingIncrements : I
/*      */     //   79: iconst_1
/*      */     //   80: isub
/*      */     //   81: putfield headTrackingIncrements : I
/*      */     //   84: aload_0
/*      */     //   85: getfield equipment : Lnet/minecraft/entity/EntityEquipment;
/*      */     //   88: aload_0
/*      */     //   89: invokevirtual tick : (Lnet/minecraft/entity/Entity;)V
/*      */     //   92: aload_0
/*      */     //   93: invokevirtual getVelocity : ()Lnet/minecraft/util/math/Vec3d;
/*      */     //   96: astore_1
/*      */     //   97: aload_1
/*      */     //   98: getfield x : D
/*      */     //   101: dstore_2
/*      */     //   102: aload_1
/*      */     //   103: getfield y : D
/*      */     //   106: dstore #4
/*      */     //   108: aload_1
/*      */     //   109: getfield z : D
/*      */     //   112: dstore #6
/*      */     //   114: aload_0
/*      */     //   115: invokevirtual getType : ()Lnet/minecraft/entity/EntityType;
/*      */     //   118: getstatic net/minecraft/entity/EntityType.PLAYER : Lnet/minecraft/entity/EntityType;
/*      */     //   121: invokevirtual equals : (Ljava/lang/Object;)Z
/*      */     //   124: ifeq -> 146
/*      */     //   127: aload_1
/*      */     //   128: invokevirtual horizontalLengthSquared : ()D
/*      */     //   131: ldc2_w 9.0E-6
/*      */     //   134: dcmpg
/*      */     //   135: ifge -> 179
/*      */     //   138: dconst_0
/*      */     //   139: dstore_2
/*      */     //   140: dconst_0
/*      */     //   141: dstore #6
/*      */     //   143: goto -> 179
/*      */     //   146: aload_1
/*      */     //   147: getfield x : D
/*      */     //   150: invokestatic abs : (D)D
/*      */     //   153: ldc2_w 0.003
/*      */     //   156: dcmpg
/*      */     //   157: ifge -> 162
/*      */     //   160: dconst_0
/*      */     //   161: dstore_2
/*      */     //   162: aload_1
/*      */     //   163: getfield z : D
/*      */     //   166: invokestatic abs : (D)D
/*      */     //   169: ldc2_w 0.003
/*      */     //   172: dcmpg
/*      */     //   173: ifge -> 179
/*      */     //   176: dconst_0
/*      */     //   177: dstore #6
/*      */     //   179: aload_1
/*      */     //   180: getfield y : D
/*      */     //   183: invokestatic abs : (D)D
/*      */     //   186: ldc2_w 0.003
/*      */     //   189: dcmpg
/*      */     //   190: ifge -> 196
/*      */     //   193: dconst_0
/*      */     //   194: dstore #4
/*      */     //   196: aload_0
/*      */     //   197: dload_2
/*      */     //   198: dload #4
/*      */     //   200: dload #6
/*      */     //   202: invokevirtual setVelocity : (DDD)V
/*      */     //   205: invokestatic get : ()Lnet/minecraft/util/profiler/Profiler;
/*      */     //   208: astore #8
/*      */     //   210: aload #8
/*      */     //   212: ldc_w 'ai'
/*      */     //   215: invokeinterface push : (Ljava/lang/String;)V
/*      */     //   220: aload_0
/*      */     //   221: invokevirtual tickMovementInput : ()V
/*      */     //   224: aload_0
/*      */     //   225: invokevirtual isImmobile : ()Z
/*      */     //   228: ifeq -> 249
/*      */     //   231: aload_0
/*      */     //   232: iconst_0
/*      */     //   233: putfield jumping : Z
/*      */     //   236: aload_0
/*      */     //   237: fconst_0
/*      */     //   238: putfield sidewaysSpeed : F
/*      */     //   241: aload_0
/*      */     //   242: fconst_0
/*      */     //   243: putfield forwardSpeed : F
/*      */     //   246: goto -> 287
/*      */     //   249: aload_0
/*      */     //   250: invokevirtual canActVoluntarily : ()Z
/*      */     //   253: ifeq -> 287
/*      */     //   256: aload_0
/*      */     //   257: invokevirtual getWorld : ()Lnet/minecraft/world/World;
/*      */     //   260: getfield isClient : Z
/*      */     //   263: ifne -> 287
/*      */     //   266: aload #8
/*      */     //   268: ldc_w 'newAi'
/*      */     //   271: invokeinterface push : (Ljava/lang/String;)V
/*      */     //   276: aload_0
/*      */     //   277: invokevirtual tickNewAi : ()V
/*      */     //   280: aload #8
/*      */     //   282: invokeinterface pop : ()V
/*      */     //   287: aload #8
/*      */     //   289: invokeinterface pop : ()V
/*      */     //   294: aload #8
/*      */     //   296: ldc_w 'jump'
/*      */     //   299: invokeinterface push : (Ljava/lang/String;)V
/*      */     //   304: aload_0
/*      */     //   305: getfield jumping : Z
/*      */     //   308: ifeq -> 475
/*      */     //   311: aload_0
/*      */     //   312: invokevirtual shouldSwimInFluids : ()Z
/*      */     //   315: ifeq -> 475
/*      */     //   318: aload_0
/*      */     //   319: invokevirtual isInLava : ()Z
/*      */     //   322: ifeq -> 337
/*      */     //   325: aload_0
/*      */     //   326: getstatic net/minecraft/registry/tag/FluidTags.LAVA : Lnet/minecraft/registry/tag/TagKey;
/*      */     //   329: invokevirtual getFluidHeight : (Lnet/minecraft/registry/tag/TagKey;)D
/*      */     //   332: dstore #9
/*      */     //   334: goto -> 346
/*      */     //   337: aload_0
/*      */     //   338: getstatic net/minecraft/registry/tag/FluidTags.WATER : Lnet/minecraft/registry/tag/TagKey;
/*      */     //   341: invokevirtual getFluidHeight : (Lnet/minecraft/registry/tag/TagKey;)D
/*      */     //   344: dstore #9
/*      */     //   346: aload_0
/*      */     //   347: invokevirtual isTouchingWater : ()Z
/*      */     //   350: ifeq -> 364
/*      */     //   353: dload #9
/*      */     //   355: dconst_0
/*      */     //   356: dcmpl
/*      */     //   357: ifle -> 364
/*      */     //   360: iconst_1
/*      */     //   361: goto -> 365
/*      */     //   364: iconst_0
/*      */     //   365: istore #11
/*      */     //   367: aload_0
/*      */     //   368: invokevirtual getSwimHeight : ()D
/*      */     //   371: dstore #12
/*      */     //   373: iload #11
/*      */     //   375: ifeq -> 403
/*      */     //   378: aload_0
/*      */     //   379: invokevirtual isOnGround : ()Z
/*      */     //   382: ifeq -> 393
/*      */     //   385: dload #9
/*      */     //   387: dload #12
/*      */     //   389: dcmpl
/*      */     //   390: ifle -> 403
/*      */     //   393: aload_0
/*      */     //   394: getstatic net/minecraft/registry/tag/FluidTags.WATER : Lnet/minecraft/registry/tag/TagKey;
/*      */     //   397: invokevirtual swimUpward : (Lnet/minecraft/registry/tag/TagKey;)V
/*      */     //   400: goto -> 472
/*      */     //   403: aload_0
/*      */     //   404: invokevirtual isInLava : ()Z
/*      */     //   407: ifeq -> 435
/*      */     //   410: aload_0
/*      */     //   411: invokevirtual isOnGround : ()Z
/*      */     //   414: ifeq -> 425
/*      */     //   417: dload #9
/*      */     //   419: dload #12
/*      */     //   421: dcmpl
/*      */     //   422: ifle -> 435
/*      */     //   425: aload_0
/*      */     //   426: getstatic net/minecraft/registry/tag/FluidTags.LAVA : Lnet/minecraft/registry/tag/TagKey;
/*      */     //   429: invokevirtual swimUpward : (Lnet/minecraft/registry/tag/TagKey;)V
/*      */     //   432: goto -> 472
/*      */     //   435: aload_0
/*      */     //   436: invokevirtual isOnGround : ()Z
/*      */     //   439: ifne -> 455
/*      */     //   442: iload #11
/*      */     //   444: ifeq -> 472
/*      */     //   447: dload #9
/*      */     //   449: dload #12
/*      */     //   451: dcmpg
/*      */     //   452: ifgt -> 472
/*      */     //   455: aload_0
/*      */     //   456: getfield jumpingCooldown : I
/*      */     //   459: ifne -> 472
/*      */     //   462: aload_0
/*      */     //   463: invokevirtual jump : ()V
/*      */     //   466: aload_0
/*      */     //   467: bipush #10
/*      */     //   469: putfield jumpingCooldown : I
/*      */     //   472: goto -> 480
/*      */     //   475: aload_0
/*      */     //   476: iconst_0
/*      */     //   477: putfield jumpingCooldown : I
/*      */     //   480: aload #8
/*      */     //   482: invokeinterface pop : ()V
/*      */     //   487: aload #8
/*      */     //   489: ldc_w 'travel'
/*      */     //   492: invokeinterface push : (Ljava/lang/String;)V
/*      */     //   497: aload_0
/*      */     //   498: invokevirtual isGliding : ()Z
/*      */     //   501: ifeq -> 508
/*      */     //   504: aload_0
/*      */     //   505: invokevirtual tickGliding : ()V
/*      */     //   508: aload_0
/*      */     //   509: invokevirtual getBoundingBox : ()Lnet/minecraft/util/math/Box;
/*      */     //   512: astore #9
/*      */     //   514: new net/minecraft/util/math/Vec3d
/*      */     //   517: dup
/*      */     //   518: aload_0
/*      */     //   519: getfield sidewaysSpeed : F
/*      */     //   522: f2d
/*      */     //   523: aload_0
/*      */     //   524: getfield upwardSpeed : F
/*      */     //   527: f2d
/*      */     //   528: aload_0
/*      */     //   529: getfield forwardSpeed : F
/*      */     //   532: f2d
/*      */     //   533: invokespecial <init> : (DDD)V
/*      */     //   536: astore #10
/*      */     //   538: aload_0
/*      */     //   539: getstatic net/minecraft/entity/effect/StatusEffects.SLOW_FALLING : Lnet/minecraft/registry/entry/RegistryEntry;
/*      */     //   542: invokevirtual hasStatusEffect : (Lnet/minecraft/registry/entry/RegistryEntry;)Z
/*      */     //   545: ifne -> 558
/*      */     //   548: aload_0
/*      */     //   549: getstatic net/minecraft/entity/effect/StatusEffects.LEVITATION : Lnet/minecraft/registry/entry/RegistryEntry;
/*      */     //   552: invokevirtual hasStatusEffect : (Lnet/minecraft/registry/entry/RegistryEntry;)Z
/*      */     //   555: ifeq -> 562
/*      */     //   558: aload_0
/*      */     //   559: invokevirtual onLanding : ()V
/*      */     //   562: aload_0
/*      */     //   563: invokevirtual getControllingPassenger : ()Lnet/minecraft/entity/LivingEntity;
/*      */     //   566: astore #12
/*      */     //   568: aload #12
/*      */     //   570: instanceof net/minecraft/entity/player/PlayerEntity
/*      */     //   573: ifeq -> 601
/*      */     //   576: aload #12
/*      */     //   578: checkcast net/minecraft/entity/player/PlayerEntity
/*      */     //   581: astore #11
/*      */     //   583: aload_0
/*      */     //   584: invokevirtual isAlive : ()Z
/*      */     //   587: ifeq -> 601
/*      */     //   590: aload_0
/*      */     //   591: aload #11
/*      */     //   593: aload #10
/*      */     //   595: invokevirtual travelControlled : (Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/util/math/Vec3d;)V
/*      */     //   598: goto -> 621
/*      */     //   601: aload_0
/*      */     //   602: invokevirtual canMoveVoluntarily : ()Z
/*      */     //   605: ifeq -> 621
/*      */     //   608: aload_0
/*      */     //   609: invokevirtual canActVoluntarily : ()Z
/*      */     //   612: ifeq -> 621
/*      */     //   615: aload_0
/*      */     //   616: aload #10
/*      */     //   618: invokevirtual travel : (Lnet/minecraft/util/math/Vec3d;)V
/*      */     //   621: aload_0
/*      */     //   622: invokevirtual getWorld : ()Lnet/minecraft/world/World;
/*      */     //   625: invokevirtual isClient : ()Z
/*      */     //   628: ifeq -> 638
/*      */     //   631: aload_0
/*      */     //   632: invokevirtual isLogicalSideForUpdatingMovement : ()Z
/*      */     //   635: ifeq -> 642
/*      */     //   638: aload_0
/*      */     //   639: invokevirtual tickBlockCollision : ()V
/*      */     //   642: aload_0
/*      */     //   643: invokevirtual getWorld : ()Lnet/minecraft/world/World;
/*      */     //   646: invokevirtual isClient : ()Z
/*      */     //   649: ifeq -> 660
/*      */     //   652: aload_0
/*      */     //   653: aload_0
/*      */     //   654: instanceof net/minecraft/entity/Flutterer
/*      */     //   657: invokevirtual updateLimbs : (Z)V
/*      */     //   660: aload #8
/*      */     //   662: invokeinterface pop : ()V
/*      */     //   667: aload_0
/*      */     //   668: invokevirtual getWorld : ()Lnet/minecraft/world/World;
/*      */     //   671: astore #12
/*      */     //   673: aload #12
/*      */     //   675: instanceof net/minecraft/server/world/ServerWorld
/*      */     //   678: ifeq -> 780
/*      */     //   681: aload #12
/*      */     //   683: checkcast net/minecraft/server/world/ServerWorld
/*      */     //   686: astore #11
/*      */     //   688: aload #8
/*      */     //   690: ldc_w 'freezing'
/*      */     //   693: invokeinterface push : (Ljava/lang/String;)V
/*      */     //   698: aload_0
/*      */     //   699: getfield inPowderSnow : Z
/*      */     //   702: ifeq -> 712
/*      */     //   705: aload_0
/*      */     //   706: invokevirtual canFreeze : ()Z
/*      */     //   709: ifne -> 726
/*      */     //   712: aload_0
/*      */     //   713: iconst_0
/*      */     //   714: aload_0
/*      */     //   715: invokevirtual getFrozenTicks : ()I
/*      */     //   718: iconst_2
/*      */     //   719: isub
/*      */     //   720: invokestatic max : (II)I
/*      */     //   723: invokevirtual setFrozenTicks : (I)V
/*      */     //   726: aload_0
/*      */     //   727: invokevirtual removePowderSnowSlow : ()V
/*      */     //   730: aload_0
/*      */     //   731: invokevirtual addPowderSnowSlowIfNeeded : ()V
/*      */     //   734: aload_0
/*      */     //   735: getfield age : I
/*      */     //   738: bipush #40
/*      */     //   740: irem
/*      */     //   741: ifne -> 773
/*      */     //   744: aload_0
/*      */     //   745: invokevirtual isFrozen : ()Z
/*      */     //   748: ifeq -> 773
/*      */     //   751: aload_0
/*      */     //   752: invokevirtual canFreeze : ()Z
/*      */     //   755: ifeq -> 773
/*      */     //   758: aload_0
/*      */     //   759: aload #11
/*      */     //   761: aload_0
/*      */     //   762: invokevirtual getDamageSources : ()Lnet/minecraft/entity/damage/DamageSources;
/*      */     //   765: invokevirtual freeze : ()Lnet/minecraft/entity/damage/DamageSource;
/*      */     //   768: fconst_1
/*      */     //   769: invokevirtual damage : (Lnet/minecraft/server/world/ServerWorld;Lnet/minecraft/entity/damage/DamageSource;F)Z
/*      */     //   772: pop
/*      */     //   773: aload #8
/*      */     //   775: invokeinterface pop : ()V
/*      */     //   780: aload #8
/*      */     //   782: ldc_w 'push'
/*      */     //   785: invokeinterface push : (Ljava/lang/String;)V
/*      */     //   790: aload_0
/*      */     //   791: getfield riptideTicks : I
/*      */     //   794: ifle -> 817
/*      */     //   797: aload_0
/*      */     //   798: dup
/*      */     //   799: getfield riptideTicks : I
/*      */     //   802: iconst_1
/*      */     //   803: isub
/*      */     //   804: putfield riptideTicks : I
/*      */     //   807: aload_0
/*      */     //   808: aload #9
/*      */     //   810: aload_0
/*      */     //   811: invokevirtual getBoundingBox : ()Lnet/minecraft/util/math/Box;
/*      */     //   814: invokevirtual tickRiptide : (Lnet/minecraft/util/math/Box;Lnet/minecraft/util/math/Box;)V
/*      */     //   817: aload_0
/*      */     //   818: invokevirtual tickCramming : ()V
/*      */     //   821: aload #8
/*      */     //   823: invokeinterface pop : ()V
/*      */     //   828: aload_0
/*      */     //   829: invokevirtual getWorld : ()Lnet/minecraft/world/World;
/*      */     //   832: astore #12
/*      */     //   834: aload #12
/*      */     //   836: instanceof net/minecraft/server/world/ServerWorld
/*      */     //   839: ifeq -> 878
/*      */     //   842: aload #12
/*      */     //   844: checkcast net/minecraft/server/world/ServerWorld
/*      */     //   847: astore #11
/*      */     //   849: aload_0
/*      */     //   850: invokevirtual hurtByWater : ()Z
/*      */     //   853: ifeq -> 878
/*      */     //   856: aload_0
/*      */     //   857: invokevirtual isTouchingWaterOrRain : ()Z
/*      */     //   860: ifeq -> 878
/*      */     //   863: aload_0
/*      */     //   864: aload #11
/*      */     //   866: aload_0
/*      */     //   867: invokevirtual getDamageSources : ()Lnet/minecraft/entity/damage/DamageSources;
/*      */     //   870: invokevirtual drown : ()Lnet/minecraft/entity/damage/DamageSource;
/*      */     //   873: fconst_1
/*      */     //   874: invokevirtual damage : (Lnet/minecraft/server/world/ServerWorld;Lnet/minecraft/entity/damage/DamageSource;F)Z
/*      */     //   877: pop
/*      */     //   878: return
/*      */     // Line number table:
/*      */     //   Java source line number -> byte code offset
/*      */     //   #2871	-> 0
/*      */     //   #2872	-> 7
/*      */     //   #2875	-> 17
/*      */     //   #2876	-> 24
/*      */     //   #2877	-> 34
/*      */     //   #2878	-> 41
/*      */     //   #2881	-> 55
/*      */     //   #2882	-> 62
/*      */     //   #2883	-> 74
/*      */     //   #2886	-> 84
/*      */     //   #2887	-> 92
/*      */     //   #2888	-> 97
/*      */     //   #2889	-> 102
/*      */     //   #2890	-> 108
/*      */     //   #2891	-> 114
/*      */     //   #2892	-> 127
/*      */     //   #2893	-> 138
/*      */     //   #2894	-> 140
/*      */     //   #2897	-> 146
/*      */     //   #2898	-> 160
/*      */     //   #2901	-> 162
/*      */     //   #2902	-> 176
/*      */     //   #2906	-> 179
/*      */     //   #2907	-> 193
/*      */     //   #2910	-> 196
/*      */     //   #2911	-> 205
/*      */     //   #2912	-> 210
/*      */     //   #2913	-> 220
/*      */     //   #2914	-> 224
/*      */     //   #2915	-> 231
/*      */     //   #2916	-> 236
/*      */     //   #2917	-> 241
/*      */     //   #2918	-> 249
/*      */     //   #2919	-> 266
/*      */     //   #2920	-> 276
/*      */     //   #2921	-> 280
/*      */     //   #2924	-> 287
/*      */     //   #2925	-> 294
/*      */     //   #2926	-> 304
/*      */     //   #2928	-> 318
/*      */     //   #2929	-> 325
/*      */     //   #2931	-> 337
/*      */     //   #2934	-> 346
/*      */     //   #2935	-> 367
/*      */     //   #2936	-> 373
/*      */     //   #2946	-> 393
/*      */     //   #2937	-> 403
/*      */     //   #2943	-> 425
/*      */     //   #2938	-> 435
/*      */     //   #2938	-> 455
/*      */     //   #2939	-> 462
/*      */     //   #2940	-> 466
/*      */     //   #2949	-> 475
/*      */     //   #2952	-> 480
/*      */     //   #2953	-> 487
/*      */     //   #2954	-> 497
/*      */     //   #2955	-> 504
/*      */     //   #2958	-> 508
/*      */     //   #2959	-> 514
/*      */     //   #2960	-> 538
/*      */     //   #2961	-> 558
/*      */     //   #2964	-> 562
/*      */     //   #2965	-> 590
/*      */     //   #2966	-> 601
/*      */     //   #2967	-> 615
/*      */     //   #2970	-> 621
/*      */     //   #2971	-> 638
/*      */     //   #2974	-> 642
/*      */     //   #2975	-> 652
/*      */     //   #2978	-> 660
/*      */     //   #2979	-> 667
/*      */     //   #2980	-> 688
/*      */     //   #2981	-> 698
/*      */     //   #2982	-> 712
/*      */     //   #2985	-> 726
/*      */     //   #2986	-> 730
/*      */     //   #2987	-> 734
/*      */     //   #2988	-> 758
/*      */     //   #2991	-> 773
/*      */     //   #2994	-> 780
/*      */     //   #2995	-> 790
/*      */     //   #2996	-> 797
/*      */     //   #2997	-> 807
/*      */     //   #3000	-> 817
/*      */     //   #3001	-> 821
/*      */     //   #3002	-> 828
/*      */     //   #3003	-> 863
/*      */     //   #3005	-> 878
/*      */     // Local variable table:
/*      */     //   start	length	slot	name	descriptor
/*      */     //   0	879	0	this	Lnet/minecraft/entity/LivingEntity;
/*      */     //   97	782	1	vec3d	Lnet/minecraft/util/math/Vec3d;
/*      */     //   102	777	2	d	D
/*      */     //   108	771	4	e	D
/*      */     //   114	765	6	f	D
/*      */     //   210	669	8	profiler	Lnet/minecraft/util/profiler/Profiler;
/*      */     //   334	3	9	g	D
/*      */     //   346	126	9	g	D
/*      */     //   367	105	11	bl	Z
/*      */     //   373	99	12	h	D
/*      */     //   514	365	9	box	Lnet/minecraft/util/math/Box;
/*      */     //   538	341	10	vec3d2	Lnet/minecraft/util/math/Vec3d;
/*      */     //   583	18	11	playerEntity	Lnet/minecraft/entity/player/PlayerEntity;
/*      */     //   688	92	11	serverWorld	Lnet/minecraft/server/world/ServerWorld;
/*      */     //   849	29	11	serverWorld	Lnet/minecraft/server/world/ServerWorld;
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void tickMovementInput() {
/* 3008 */     this.sidewaysSpeed *= 0.98F;
/* 3009 */     this.forwardSpeed *= 0.98F;
/*      */   }
/*      */   
/*      */   public boolean hurtByWater() {
/* 3013 */     return false;
/*      */   }
/*      */   
/*      */   public boolean isJumping() {
/* 3017 */     return this.jumping;
/*      */   }
/*      */   
/*      */   protected void tickGliding() {
/* 3021 */     limitFallDistance();
/* 3022 */     if (!(getWorld()).isClient) {
/* 3023 */       if (!canGlide()) {
/* 3024 */         setFlag(7, false);
/*      */         
/*      */         return;
/*      */       } 
/* 3028 */       int i = this.glidingTicks + 1;
/* 3029 */       if (i % 10 == 0) {
/* 3030 */         int j = i / 10;
/* 3031 */         if (j % 2 == 0) {
/* 3032 */           List<EquipmentSlot> list = EquipmentSlot.VALUES.stream().filter(slot -> canGlideWith(getEquippedStack(slot), slot)).toList();
/* 3033 */           EquipmentSlot equipmentSlot = (EquipmentSlot)Util.getRandom(list, this.random);
/* 3034 */           getEquippedStack(equipmentSlot).damage(1, this, equipmentSlot);
/*      */         } 
/*      */         
/* 3037 */         emitGameEvent((RegistryEntry<GameEvent>)GameEvent.ELYTRA_GLIDE);
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   protected boolean canGlide() {
/* 3043 */     if (isOnGround() || hasVehicle() || hasStatusEffect(StatusEffects.LEVITATION))
/*      */     {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 3052 */       return false; } 
/*      */     for (EquipmentSlot equipmentSlot : EquipmentSlot.VALUES) {
/*      */       if (canGlideWith(getEquippedStack(equipmentSlot), equipmentSlot))
/*      */         return true; 
/*      */     } 
/*      */     return false;
/*      */   } protected void tickNewAi() {}
/*      */   protected void tickCramming() {
/* 3060 */     List<Entity> list = getWorld().getCrammedEntities(this, getBoundingBox());
/* 3061 */     if (list.isEmpty())
/* 3062 */       return;  World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 3063 */       int i = serverWorld.getGameRules().getInt(GameRules.MAX_ENTITY_CRAMMING);
/* 3064 */       if (i > 0 && list.size() > i - 1 && this.random.nextInt(4) == 0) {
/* 3065 */         int j = 0;
/*      */         
/* 3067 */         for (Entity entity : list) {
/* 3068 */           if (!entity.hasVehicle()) {
/* 3069 */             j++;
/*      */           }
/*      */         } 
/*      */         
/* 3073 */         if (j > i - 1) {
/* 3074 */           damage(serverWorld, getDamageSources().cramming(), 6.0F);
/*      */         }
/*      */       }  }
/*      */ 
/*      */     
/* 3079 */     for (Entity entity2 : list) {
/* 3080 */       pushAway(entity2);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   protected void tickRiptide(Box a, Box b) {
/* 3086 */     Box box = a.union(b);
/* 3087 */     List<Entity> list = getWorld().getOtherEntities(this, box);
/* 3088 */     if (!list.isEmpty()) {
/* 3089 */       for (Entity entity : list) {
/* 3090 */         if (entity instanceof LivingEntity) {
/* 3091 */           attackLivingEntity((LivingEntity)entity);
/* 3092 */           this.riptideTicks = 0;
/* 3093 */           setVelocity(getVelocity().multiply(-0.2D));
/*      */           break;
/*      */         } 
/*      */       } 
/* 3097 */     } else if (this.horizontalCollision) {
/* 3098 */       this.riptideTicks = 0;
/*      */     } 
/*      */     
/* 3101 */     if (!(getWorld()).isClient && this.riptideTicks <= 0) {
/* 3102 */       setLivingFlag(4, false);
/* 3103 */       this.riptideAttackDamage = 0.0F;
/* 3104 */       this.riptideStack = null;
/*      */     } 
/*      */   }
/*      */   
/*      */   protected void pushAway(Entity entity) {
/* 3109 */     entity.pushAwayFrom(this);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void attackLivingEntity(LivingEntity target) {}
/*      */   
/*      */   public boolean isUsingRiptide() {
/* 3116 */     return ((((Byte)this.dataTracker.get(LIVING_FLAGS)).byteValue() & 0x4) != 0);
/*      */   }
/*      */ 
/*      */   
/*      */   public void stopRiding() {
/* 3121 */     Entity entity = getVehicle();
/* 3122 */     super.stopRiding();
/* 3123 */     if (entity != null && entity != getVehicle() && !(getWorld()).isClient) {
/* 3124 */       onDismounted(entity);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void tickRiding() {
/* 3130 */     super.tickRiding();
/* 3131 */     onLanding();
/*      */   }
/*      */ 
/*      */   
/*      */   public PositionInterpolator getInterpolator() {
/* 3136 */     return this.interpolator;
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateTrackedHeadRotation(float yaw, int interpolationSteps) {
/* 3141 */     this.serverHeadYaw = yaw;
/* 3142 */     this.headTrackingIncrements = interpolationSteps;
/*      */   }
/*      */   
/*      */   public void setJumping(boolean jumping) {
/* 3146 */     this.jumping = jumping;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void triggerItemPickedUpByEntityCriteria(ItemEntity item) {
/* 3154 */     Entity entity = item.getOwner();
/* 3155 */     if (entity instanceof ServerPlayerEntity) {
/* 3156 */       Criteria.THROWN_ITEM_PICKED_UP_BY_ENTITY.trigger((ServerPlayerEntity)entity, item.getStack(), this);
/*      */     }
/*      */   }
/*      */   
/*      */   public void sendPickup(Entity item, int count) {
/* 3161 */     if (!item.isRemoved() && !(getWorld()).isClient)
/*      */     {
/* 3163 */       if (item instanceof ItemEntity || item instanceof PersistentProjectileEntity || item instanceof ExperienceOrbEntity)
/* 3164 */         ((ServerWorld)getWorld()).getChunkManager().sendToOtherNearbyPlayers(item, (Packet)new ItemPickupAnimationS2CPacket(item.getId(), getId(), count)); 
/*      */     }
/*      */   }
/*      */   
/*      */   public boolean canSee(Entity entity) {
/* 3169 */     return canSee(entity, RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, entity.getEyeY());
/*      */   }
/*      */   
/*      */   public boolean canSee(Entity entity, RaycastContext.ShapeType shapeType, RaycastContext.FluidHandling fluidHandling, double entityY) {
/* 3173 */     if (entity.getWorld() != getWorld()) {
/* 3174 */       return false;
/*      */     }
/* 3176 */     Vec3d vec3d = new Vec3d(getX(), getEyeY(), getZ());
/* 3177 */     Vec3d vec3d2 = new Vec3d(entity.getX(), entityY, entity.getZ());
/* 3178 */     if (vec3d2.distanceTo(vec3d) > 128.0D)
/* 3179 */       return false; 
/* 3180 */     return (getWorld().raycast(new RaycastContext(vec3d, vec3d2, shapeType, fluidHandling, this)).getType() == HitResult.Type.MISS);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public float getYaw(float tickProgress) {
/* 3186 */     return (tickProgress == 1.0F) ? this.headYaw : MathHelper.lerpAngleDegrees(tickProgress, this.lastHeadYaw, this.headYaw);
/*      */   }
/*      */   
/*      */   public float getHandSwingProgress(float tickProgress) {
/* 3190 */     float f = this.handSwingProgress - this.lastHandSwingProgress;
/* 3191 */     if (f < 0.0F) {
/* 3192 */       f++;
/*      */     }
/*      */     
/* 3195 */     return this.lastHandSwingProgress + f * tickProgress;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean canHit() {
/* 3200 */     return !isRemoved();
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isPushable() {
/* 3205 */     return (isAlive() && !isSpectator() && !isClimbing());
/*      */   }
/*      */ 
/*      */   
/*      */   public float getHeadYaw() {
/* 3210 */     return this.headYaw;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setHeadYaw(float headYaw) {
/* 3215 */     this.headYaw = headYaw;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setBodyYaw(float bodyYaw) {
/* 3220 */     this.bodyYaw = bodyYaw;
/*      */   }
/*      */ 
/*      */   
/*      */   public Vec3d positionInPortal(Direction.Axis portalAxis, BlockLocating.Rectangle portalRect) {
/* 3225 */     return positionInPortal(super.positionInPortal(portalAxis, portalRect));
/*      */   }
/*      */   
/*      */   public static Vec3d positionInPortal(Vec3d pos) {
/* 3229 */     return new Vec3d(pos.x, pos.y, 0.0D);
/*      */   }
/*      */   
/*      */   public float getAbsorptionAmount() {
/* 3233 */     return this.absorptionAmount;
/*      */   }
/*      */   
/*      */   public final void setAbsorptionAmount(float absorptionAmount) {
/* 3237 */     setAbsorptionAmountUnclamped(MathHelper.clamp(absorptionAmount, 0.0F, getMaxAbsorption()));
/*      */   }
/*      */   
/*      */   protected void setAbsorptionAmountUnclamped(float absorptionAmount) {
/* 3241 */     this.absorptionAmount = absorptionAmount;
/*      */   }
/*      */ 
/*      */   
/*      */   public void enterCombat() {}
/*      */ 
/*      */   
/*      */   public void endCombat() {}
/*      */   
/*      */   protected void markEffectsDirty() {
/* 3251 */     this.effectsChanged = true;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isUsingItem() {
/* 3257 */     return ((((Byte)this.dataTracker.get(LIVING_FLAGS)).byteValue() & 0x1) > 0);
/*      */   }
/*      */   
/*      */   public Hand getActiveHand() {
/* 3261 */     return ((((Byte)this.dataTracker.get(LIVING_FLAGS)).byteValue() & 0x2) > 0) ? Hand.OFF_HAND : Hand.MAIN_HAND;
/*      */   }
/*      */   
/*      */   private void tickActiveItemStack() {
/* 3265 */     if (isUsingItem()) {
/* 3266 */       if (ItemStack.areItemsEqual(getStackInHand(getActiveHand()), this.activeItemStack)) {
/* 3267 */         this.activeItemStack = getStackInHand(getActiveHand());
/* 3268 */         tickItemStackUsage(this.activeItemStack);
/*      */       } else {
/* 3270 */         clearActiveItem();
/*      */       } 
/*      */     }
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   private ItemEntity createItemEntity(ItemStack stack, boolean atSelf, boolean retainOwnership) {
/* 3277 */     if (stack.isEmpty()) {
/* 3278 */       return null;
/*      */     }
/* 3280 */     double d = getEyeY() - 0.30000001192092896D;
/* 3281 */     ItemEntity itemEntity = new ItemEntity(getWorld(), getX(), d, getZ(), stack);
/* 3282 */     itemEntity.setPickupDelay(40);
/* 3283 */     if (retainOwnership) {
/* 3284 */       itemEntity.setThrower(this);
/*      */     }
/*      */     
/* 3287 */     if (atSelf) {
/* 3288 */       float f = this.random.nextFloat() * 0.5F;
/* 3289 */       float g = this.random.nextFloat() * 6.2831855F;
/* 3290 */       itemEntity.setVelocity((-MathHelper.sin(g) * f), 0.20000000298023224D, (MathHelper.cos(g) * f));
/*      */     } else {
/* 3292 */       float f = 0.3F;
/* 3293 */       float g = MathHelper.sin(getPitch() * 0.017453292F);
/* 3294 */       float h = MathHelper.cos(getPitch() * 0.017453292F);
/* 3295 */       float i = MathHelper.sin(getYaw() * 0.017453292F);
/* 3296 */       float j = MathHelper.cos(getYaw() * 0.017453292F);
/* 3297 */       float k = this.random.nextFloat() * 6.2831855F;
/* 3298 */       float l = 0.02F * this.random.nextFloat();
/* 3299 */       itemEntity.setVelocity((-i * h * 0.3F) + 
/* 3300 */           Math.cos(k) * l, (-g * 0.3F + 0.1F + (this.random.nextFloat() - this.random.nextFloat()) * 0.1F), (j * h * 0.3F) + Math.sin(k) * l);
/*      */     } 
/*      */ 
/*      */     
/* 3304 */     return itemEntity;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void tickItemStackUsage(ItemStack stack) {
/* 3309 */     stack.usageTick(getWorld(), this, getItemUseTimeLeft());
/* 3310 */     if (--this.itemUseTimeLeft == 0 && !(getWorld()).isClient && !stack.isUsedOnRelease()) {
/* 3311 */       consumeItem();
/*      */     }
/*      */   }
/*      */   
/*      */   private void updateLeaningPitch() {
/* 3316 */     this.lastLeaningPitch = this.leaningPitch;
/* 3317 */     if (isInSwimmingPose()) {
/* 3318 */       this.leaningPitch = Math.min(1.0F, this.leaningPitch + 0.09F);
/*      */     } else {
/* 3320 */       this.leaningPitch = Math.max(0.0F, this.leaningPitch - 0.09F);
/*      */     } 
/*      */   }
/*      */   
/*      */   protected void setLivingFlag(int mask, boolean value) {
/* 3325 */     int i = ((Byte)this.dataTracker.get(LIVING_FLAGS)).byteValue();
/* 3326 */     if (value) {
/* 3327 */       i |= mask;
/*      */     } else {
/* 3329 */       i &= mask ^ 0xFFFFFFFF;
/*      */     } 
/*      */     
/* 3332 */     this.dataTracker.set(LIVING_FLAGS, Byte.valueOf((byte)i));
/*      */   }
/*      */   
/*      */   public void setCurrentHand(Hand hand) {
/* 3336 */     ItemStack itemStack = getStackInHand(hand);
/* 3337 */     if (itemStack.isEmpty() || isUsingItem())
/* 3338 */       return;  this.activeItemStack = itemStack;
/* 3339 */     this.itemUseTimeLeft = itemStack.getMaxUseTime(this);
/* 3340 */     if (!(getWorld()).isClient) {
/* 3341 */       setLivingFlag(1, true);
/* 3342 */       setLivingFlag(2, (hand == Hand.OFF_HAND));
/* 3343 */       emitGameEvent((RegistryEntry<GameEvent>)GameEvent.ITEM_INTERACT_START);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void onTrackedDataSet(TrackedData<?> data) {
/* 3350 */     super.onTrackedDataSet(data);
/* 3351 */     if (SLEEPING_POSITION.equals(data)) {
/* 3352 */       if ((getWorld()).isClient) {
/* 3353 */         getSleepingPosition().ifPresent(this::setPositionInBed);
/*      */       }
/* 3355 */     } else if (LIVING_FLAGS.equals(data) && (getWorld()).isClient) {
/* 3356 */       if (isUsingItem() && this.activeItemStack.isEmpty()) {
/* 3357 */         this.activeItemStack = getStackInHand(getActiveHand());
/* 3358 */         if (!this.activeItemStack.isEmpty()) {
/* 3359 */           this.itemUseTimeLeft = this.activeItemStack.getMaxUseTime(this);
/*      */         }
/* 3361 */       } else if (!isUsingItem() && !this.activeItemStack.isEmpty()) {
/* 3362 */         this.activeItemStack = ItemStack.EMPTY;
/* 3363 */         this.itemUseTimeLeft = 0;
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void lookAt(EntityAnchorArgumentType.EntityAnchor anchorPoint, Vec3d target) {
/* 3370 */     super.lookAt(anchorPoint, target);
/* 3371 */     this.lastHeadYaw = this.headYaw;
/* 3372 */     this.bodyYaw = this.headYaw;
/* 3373 */     this.lastBodyYaw = this.bodyYaw;
/*      */   }
/*      */ 
/*      */   
/*      */   public float lerpYaw(float tickProgress) {
/* 3378 */     return MathHelper.lerp(tickProgress, this.lastBodyYaw, this.bodyYaw);
/*      */   }
/*      */   
/*      */   public void spawnItemParticles(ItemStack stack, int count) {
/* 3382 */     for (int i = 0; i < count; i++) {
/* 3383 */       Vec3d vec3d = new Vec3d((this.random.nextFloat() - 0.5D) * 0.1D, Math.random() * 0.1D + 0.1D, 0.0D);
/* 3384 */       vec3d = vec3d.rotateX(-getPitch() * 0.017453292F);
/* 3385 */       vec3d = vec3d.rotateY(-getYaw() * 0.017453292F);
/* 3386 */       double d = -this.random.nextFloat() * 0.6D - 0.3D;
/* 3387 */       Vec3d vec3d2 = new Vec3d((this.random.nextFloat() - 0.5D) * 0.3D, d, 0.6D);
/* 3388 */       vec3d2 = vec3d2.rotateX(-getPitch() * 0.017453292F);
/* 3389 */       vec3d2 = vec3d2.rotateY(-getYaw() * 0.017453292F);
/* 3390 */       vec3d2 = vec3d2.add(getX(), getEyeY(), getZ());
/* 3391 */       getWorld().addParticleClient((ParticleEffect)new ItemStackParticleEffect(ParticleTypes.ITEM, stack), vec3d2.x, vec3d2.y, vec3d2.z, vec3d.x, vec3d.y + 0.05D, vec3d.z);
/*      */     } 
/*      */   }
/*      */   
/*      */   protected void consumeItem() {
/* 3396 */     if ((getWorld()).isClient && !isUsingItem())
/* 3397 */       return;  Hand hand = getActiveHand();
/* 3398 */     if (!this.activeItemStack.equals(getStackInHand(hand))) {
/* 3399 */       stopUsingItem(); return;
/*      */     } 
/* 3401 */     if (!this.activeItemStack.isEmpty() && isUsingItem()) {
/* 3402 */       ItemStack itemStack = this.activeItemStack.finishUsing(getWorld(), this);
/* 3403 */       if (itemStack != this.activeItemStack) {
/* 3404 */         setStackInHand(hand, itemStack);
/*      */       }
/*      */       
/* 3407 */       clearActiveItem();
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void giveOrDropStack(ItemStack stack) {}
/*      */ 
/*      */   
/*      */   public ItemStack getActiveItem() {
/* 3417 */     return this.activeItemStack;
/*      */   }
/*      */   
/*      */   public int getItemUseTimeLeft() {
/* 3421 */     return this.itemUseTimeLeft;
/*      */   }
/*      */   
/*      */   public int getItemUseTime() {
/* 3425 */     return isUsingItem() ? (this.activeItemStack.getMaxUseTime(this) - getItemUseTimeLeft()) : 0;
/*      */   }
/*      */   
/*      */   public void stopUsingItem() {
/* 3429 */     ItemStack itemStack = getStackInHand(getActiveHand());
/* 3430 */     if (!this.activeItemStack.isEmpty() && ItemStack.areItemsEqual(itemStack, this.activeItemStack)) {
/* 3431 */       this.activeItemStack = itemStack;
/* 3432 */       this.activeItemStack.onStoppedUsing(getWorld(), this, getItemUseTimeLeft());
/* 3433 */       if (this.activeItemStack.isUsedOnRelease()) {
/* 3434 */         tickActiveItemStack();
/*      */       }
/*      */     } 
/*      */     
/* 3438 */     clearActiveItem();
/*      */   }
/*      */   
/*      */   public void clearActiveItem() {
/* 3442 */     if (!(getWorld()).isClient) {
/* 3443 */       boolean bl = isUsingItem();
/* 3444 */       setLivingFlag(1, false);
/* 3445 */       if (bl) {
/* 3446 */         emitGameEvent((RegistryEntry<GameEvent>)GameEvent.ITEM_INTERACT_FINISH);
/*      */       }
/*      */     } 
/*      */     
/* 3450 */     this.activeItemStack = ItemStack.EMPTY;
/* 3451 */     this.itemUseTimeLeft = 0;
/*      */   }
/*      */   
/*      */   public boolean isBlocking() {
/* 3455 */     return (getBlockingItem() != null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public ItemStack getBlockingItem() {
/* 3463 */     if (!isUsingItem()) {
/* 3464 */       return null;
/*      */     }
/* 3466 */     BlocksAttacksComponent blocksAttacksComponent = (BlocksAttacksComponent)this.activeItemStack.get(DataComponentTypes.BLOCKS_ATTACKS);
/* 3467 */     if (blocksAttacksComponent != null) {
/* 3468 */       int i = this.activeItemStack.getItem().getMaxUseTime(this.activeItemStack, this) - this.itemUseTimeLeft;
/* 3469 */       if (i >= blocksAttacksComponent.getBlockDelayTicks()) {
/* 3470 */         return this.activeItemStack;
/*      */       }
/*      */     } 
/*      */     
/* 3474 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isHoldingOntoLadder() {
/* 3483 */     return isSneaking();
/*      */   }
/*      */   
/*      */   public boolean isGliding() {
/* 3487 */     return getFlag(7);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isInSwimmingPose() {
/* 3492 */     return (super.isInSwimmingPose() || (!isGliding() && isInPose(EntityPose.GLIDING)));
/*      */   }
/*      */   
/*      */   public int getGlidingTicks() {
/* 3496 */     return this.glidingTicks;
/*      */   }
/*      */   
/*      */   public boolean teleport(double x, double y, double z, boolean particleEffects) {
/* 3500 */     double d = getX();
/* 3501 */     double e = getY();
/* 3502 */     double f = getZ();
/* 3503 */     double g = y;
/* 3504 */     boolean bl = false;
/* 3505 */     BlockPos blockPos = BlockPos.ofFloored(x, g, z);
/* 3506 */     World world = getWorld();
/* 3507 */     if (world.isChunkLoaded(blockPos)) {
/* 3508 */       boolean bl2 = false;
/*      */       
/* 3510 */       while (!bl2 && blockPos.getY() > world.getBottomY()) {
/* 3511 */         BlockPos blockPos2 = blockPos.down();
/* 3512 */         BlockState blockState = world.getBlockState(blockPos2);
/* 3513 */         if (blockState.blocksMovement()) {
/* 3514 */           bl2 = true; continue;
/*      */         } 
/* 3516 */         g--;
/* 3517 */         blockPos = blockPos2;
/*      */       } 
/*      */ 
/*      */       
/* 3521 */       if (bl2) {
/* 3522 */         requestTeleport(x, g, z);
/* 3523 */         if (world.isSpaceEmpty(this) && !world.containsFluid(getBoundingBox())) {
/* 3524 */           bl = true;
/*      */         }
/*      */       } 
/*      */     } 
/*      */     
/* 3529 */     if (!bl) {
/* 3530 */       requestTeleport(d, e, f);
/* 3531 */       return false;
/*      */     } 
/* 3533 */     if (particleEffects) {
/* 3534 */       world.sendEntityStatus(this, (byte)46);
/*      */     }
/*      */     
/* 3537 */     LivingEntity livingEntity = this; if (livingEntity instanceof PathAwareEntity) { PathAwareEntity pathAwareEntity = (PathAwareEntity)livingEntity;
/* 3538 */       pathAwareEntity.getNavigation().stop(); }
/*      */ 
/*      */     
/* 3541 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isAffectedBySplashPotions() {
/* 3546 */     return !isDead();
/*      */   }
/*      */   
/*      */   public boolean isMobOrPlayer() {
/* 3550 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setNearbySongPlaying(BlockPos songPosition, boolean playing) {}
/*      */   
/*      */   public boolean canPickUpLoot() {
/* 3557 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public final EntityDimensions getDimensions(EntityPose pose) {
/* 3562 */     return (pose == EntityPose.SLEEPING) ? SLEEPING_DIMENSIONS : getBaseDimensions(pose).scaled(getScale());
/*      */   }
/*      */   
/*      */   protected EntityDimensions getBaseDimensions(EntityPose pose) {
/* 3566 */     return getType().getDimensions().scaled(getScaleFactor());
/*      */   }
/*      */   
/*      */   public ImmutableList<EntityPose> getPoses() {
/* 3570 */     return ImmutableList.of(EntityPose.STANDING);
/*      */   }
/*      */   
/*      */   public Box getBoundingBox(EntityPose pose) {
/* 3574 */     EntityDimensions entityDimensions = getDimensions(pose);
/* 3575 */     return new Box((
/* 3576 */         -entityDimensions.width() / 2.0F), 0.0D, (-entityDimensions.width() / 2.0F), (entityDimensions
/*      */ 
/*      */         
/* 3579 */         .width() / 2.0F), entityDimensions.height(), (entityDimensions.width() / 2.0F));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean wouldNotSuffocateInPose(EntityPose pose) {
/* 3586 */     Box box = getDimensions(pose).getBoxAt(getPos());
/* 3587 */     return getWorld().isBlockSpaceEmpty(this, box);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean canUsePortals(boolean allowVehicles) {
/* 3592 */     return (super.canUsePortals(allowVehicles) && !isSleeping());
/*      */   }
/*      */   
/*      */   public Optional<BlockPos> getSleepingPosition() {
/* 3596 */     return (Optional<BlockPos>)this.dataTracker.get(SLEEPING_POSITION);
/*      */   }
/*      */   
/*      */   public void setSleepingPosition(BlockPos pos) {
/* 3600 */     this.dataTracker.set(SLEEPING_POSITION, Optional.of(pos));
/*      */   }
/*      */   
/*      */   public void clearSleepingPosition() {
/* 3604 */     this.dataTracker.set(SLEEPING_POSITION, Optional.empty());
/*      */   }
/*      */   
/*      */   public boolean isSleeping() {
/* 3608 */     return getSleepingPosition().isPresent();
/*      */   }
/*      */   
/*      */   public void sleep(BlockPos pos) {
/* 3612 */     if (hasVehicle()) {
/* 3613 */       stopRiding();
/*      */     }
/*      */     
/* 3616 */     BlockState blockState = getWorld().getBlockState(pos);
/* 3617 */     if (blockState.getBlock() instanceof BedBlock) {
/* 3618 */       getWorld().setBlockState(pos, (BlockState)blockState.with((Property)BedBlock.OCCUPIED, Boolean.valueOf(true)), 3);
/*      */     }
/*      */     
/* 3621 */     setPose(EntityPose.SLEEPING);
/* 3622 */     setPositionInBed(pos);
/* 3623 */     setSleepingPosition(pos);
/* 3624 */     setVelocity(Vec3d.ZERO);
/* 3625 */     this.velocityDirty = true;
/*      */   }
/*      */   
/*      */   private void setPositionInBed(BlockPos pos) {
/* 3629 */     setPosition(pos.getX() + 0.5D, pos.getY() + 0.6875D, pos.getZ() + 0.5D);
/*      */   }
/*      */   
/*      */   private boolean isSleepingInBed() {
/* 3633 */     return ((Boolean)getSleepingPosition().<Boolean>map(pos -> Boolean.valueOf(getWorld().getBlockState(pos).getBlock() instanceof BedBlock)).orElse(Boolean.valueOf(false))).booleanValue();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void wakeUp() {
/* 3642 */     Objects.requireNonNull(getWorld()); getSleepingPosition().filter(getWorld()::isChunkLoaded).ifPresent(pos -> {
/*      */           BlockState blockState = getWorld().getBlockState(pos);
/*      */           
/*      */           if (blockState.getBlock() instanceof BedBlock) {
/*      */             Direction direction = (Direction)blockState.get((Property)BedBlock.FACING);
/*      */             
/*      */             getWorld().setBlockState(pos, (BlockState)blockState.with((Property)BedBlock.OCCUPIED, Boolean.valueOf(false)), 3);
/*      */             
/*      */             Vec3d vec3d = BedBlock.findWakeUpPosition(getType(), (CollisionView)getWorld(), pos, direction, getYaw()).orElseGet(());
/*      */             Vec3d vec3d2 = Vec3d.ofBottomCenter((Vec3i)pos).subtract(vec3d).normalize();
/*      */             float f = (float)MathHelper.wrapDegrees(MathHelper.atan2(vec3d2.z, vec3d2.x) * 57.2957763671875D - 90.0D);
/*      */             setPosition(vec3d.x, vec3d.y, vec3d.z);
/*      */             setYaw(f);
/*      */             setPitch(0.0F);
/*      */           } 
/*      */         });
/* 3658 */     Vec3d vec3d = getPos();
/* 3659 */     setPose(EntityPose.STANDING);
/* 3660 */     setPosition(vec3d.x, vec3d.y, vec3d.z);
/* 3661 */     clearSleepingPosition();
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public Direction getSleepingDirection() {
/* 3666 */     BlockPos blockPos = getSleepingPosition().orElse(null);
/* 3667 */     return (blockPos != null) ? BedBlock.getDirection((BlockView)getWorld(), blockPos) : null;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isInsideWall() {
/* 3672 */     return (!isSleeping() && super.isInsideWall());
/*      */   }
/*      */   
/*      */   public ItemStack getProjectileType(ItemStack stack) {
/* 3676 */     return ItemStack.EMPTY;
/*      */   }
/*      */   
/*      */   private static byte getEquipmentBreakStatus(EquipmentSlot slot) {
/* 3680 */     switch (null.field_19169[slot.ordinal()]) { default: throw new MatchException(null, null);case 1: case 2: case 3: case 4: case 5: case 6: case 7: case 8: break; }  return 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 3688 */       68;
/*      */   }
/*      */   public static final class FallSounds extends Record {
/*      */     private final SoundEvent small;
/*      */     private final SoundEvent big;
/*      */     public FallSounds(SoundEvent soundEvent, SoundEvent soundEvent2) { this.small = soundEvent; this.big = soundEvent2; } public final String toString() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> toString : (Lnet/minecraft/entity/LivingEntity$FallSounds;)Ljava/lang/String;
/*      */       //   6: areturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/entity/LivingEntity$FallSounds; } public final int hashCode() { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/entity/LivingEntity$FallSounds;)I
/*      */       //   6: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	7	0	this	Lnet/minecraft/entity/LivingEntity$FallSounds; } public final boolean equals(Object object) { // Byte code:
/*      */       //   0: aload_0
/*      */       //   1: aload_1
/*      */       //   2: <illegal opcode> equals : (Lnet/minecraft/entity/LivingEntity$FallSounds;Ljava/lang/Object;)Z
/*      */       //   7: ireturn
/*      */       // Local variable table:
/*      */       //   start	length	slot	name	descriptor
/*      */       //   0	8	0	this	Lnet/minecraft/entity/LivingEntity$FallSounds;
/* 3693 */       //   0	8	1	object	Ljava/lang/Object; } public SoundEvent small() { return this.small; } public SoundEvent big() { return this.big; } } public void sendEquipmentBreakStatus(Item item, EquipmentSlot slot) { getWorld().sendEntityStatus(this, getEquipmentBreakStatus(slot));
/* 3694 */     onEquipmentRemoved(getEquippedStack(slot), slot, this.attributes); }
/*      */ 
/*      */   
/*      */   private void onEquipmentRemoved(ItemStack removedEquipment, EquipmentSlot slot, AttributeContainer container) {
/* 3698 */     removedEquipment.applyAttributeModifiers(slot, (attribute, modifier) -> {
/*      */           EntityAttributeInstance entityAttributeInstance = attributeContainer.getCustomInstance(attribute);
/*      */           if (entityAttributeInstance != null) {
/*      */             entityAttributeInstance.removeModifier(modifier);
/*      */           }
/*      */         });
/* 3704 */     EnchantmentHelper.removeLocationBasedEffects(removedEquipment, this, slot);
/*      */   }
/*      */   
/*      */   public static EquipmentSlot getSlotForHand(Hand hand) {
/* 3708 */     return (hand == Hand.MAIN_HAND) ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND;
/*      */   }
/*      */   
/*      */   public final boolean canEquipFromDispenser(ItemStack stack) {
/* 3712 */     if (!isAlive() || isSpectator())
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
/* 3723 */       return false; }  EquippableComponent equippableComponent = (EquippableComponent)stack.get(DataComponentTypes.EQUIPPABLE); if (equippableComponent == null || !equippableComponent.dispensable())
/*      */       return false; 
/*      */     EquipmentSlot equipmentSlot = equippableComponent.slot();
/*      */     if (!canUseSlot(equipmentSlot) || !equippableComponent.allows(getType()))
/*      */       return false; 
/* 3728 */     return (getEquippedStack(equipmentSlot).isEmpty() && canDispenserEquipSlot(equipmentSlot)); } protected boolean canDispenserEquipSlot(EquipmentSlot slot) { return true; }
/*      */ 
/*      */   
/*      */   public final EquipmentSlot getPreferredEquipmentSlot(ItemStack stack) {
/* 3732 */     EquippableComponent equippableComponent = (EquippableComponent)stack.get(DataComponentTypes.EQUIPPABLE);
/* 3733 */     return (equippableComponent != null && canUseSlot(equippableComponent.slot())) ? equippableComponent.slot() : EquipmentSlot.MAINHAND;
/*      */   }
/*      */   
/*      */   public final boolean canEquip(ItemStack stack, EquipmentSlot slot) {
/* 3737 */     EquippableComponent equippableComponent = (EquippableComponent)stack.get(DataComponentTypes.EQUIPPABLE);
/* 3738 */     if (equippableComponent == null)
/* 3739 */       return (slot == EquipmentSlot.MAINHAND && canUseSlot(EquipmentSlot.MAINHAND)); 
/* 3740 */     return (slot == equippableComponent.slot() && canUseSlot(equippableComponent.slot()) && equippableComponent.allows(getType()));
/*      */   }
/*      */   
/*      */   private static StackReference getStackReference(LivingEntity entity, EquipmentSlot slot) {
/* 3744 */     if (slot == EquipmentSlot.HEAD || slot == EquipmentSlot.MAINHAND || slot == EquipmentSlot.OFFHAND)
/*      */     {
/* 3746 */       return StackReference.of(entity, slot); } 
/*      */     return StackReference.of(entity, slot, stack -> (stack.isEmpty() || livingEntity.getPreferredEquipmentSlot(stack) == equipmentSlot));
/*      */   }
/*      */   @Nullable
/*      */   private static EquipmentSlot getEquipmentSlot(int slotId) {
/* 3751 */     if (slotId == 100 + EquipmentSlot.HEAD.getEntitySlotId())
/* 3752 */       return EquipmentSlot.HEAD; 
/* 3753 */     if (slotId == 100 + EquipmentSlot.CHEST.getEntitySlotId())
/* 3754 */       return EquipmentSlot.CHEST; 
/* 3755 */     if (slotId == 100 + EquipmentSlot.LEGS.getEntitySlotId())
/* 3756 */       return EquipmentSlot.LEGS; 
/* 3757 */     if (slotId == 100 + EquipmentSlot.FEET.getEntitySlotId())
/* 3758 */       return EquipmentSlot.FEET; 
/* 3759 */     if (slotId == 98)
/* 3760 */       return EquipmentSlot.MAINHAND; 
/* 3761 */     if (slotId == 99)
/* 3762 */       return EquipmentSlot.OFFHAND; 
/* 3763 */     if (slotId == 105) {
/* 3764 */       return EquipmentSlot.BODY;
/*      */     }
/* 3766 */     return (slotId == 106) ? EquipmentSlot.SADDLE : null;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public StackReference getStackReference(int mappedIndex) {
/* 3772 */     EquipmentSlot equipmentSlot = getEquipmentSlot(mappedIndex);
/* 3773 */     return (equipmentSlot != null) ? getStackReference(this, equipmentSlot) : super.getStackReference(mappedIndex);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean canFreeze() {
/* 3778 */     if (isSpectator()) {
/* 3779 */       return false;
/*      */     }
/* 3781 */     for (EquipmentSlot equipmentSlot : AttributeModifierSlot.ARMOR) {
/* 3782 */       if (getEquippedStack(equipmentSlot).isIn(ItemTags.FREEZE_IMMUNE_WEARABLES)) {
/* 3783 */         return false;
/*      */       }
/*      */     } 
/*      */     
/* 3787 */     return super.canFreeze();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isGlowing() {
/* 3793 */     return ((!getWorld().isClient() && hasStatusEffect(StatusEffects.GLOWING)) || super.isGlowing());
/*      */   }
/*      */ 
/*      */   
/*      */   public float getBodyYaw() {
/* 3798 */     return this.bodyYaw;
/*      */   }
/*      */ 
/*      */   
/*      */   public void onSpawnPacket(EntitySpawnS2CPacket packet) {
/* 3803 */     double d = packet.getX();
/* 3804 */     double e = packet.getY();
/* 3805 */     double f = packet.getZ();
/* 3806 */     float g = packet.getYaw();
/* 3807 */     float h = packet.getPitch();
/* 3808 */     updateTrackedPosition(d, e, f);
/* 3809 */     this.bodyYaw = packet.getHeadYaw();
/* 3810 */     this.headYaw = packet.getHeadYaw();
/* 3811 */     this.lastBodyYaw = this.bodyYaw;
/* 3812 */     this.lastHeadYaw = this.headYaw;
/* 3813 */     setId(packet.getEntityId());
/* 3814 */     setUuid(packet.getUuid());
/* 3815 */     updatePositionAndAngles(d, e, f, g, h);
/* 3816 */     setVelocity(packet.getVelocityX(), packet.getVelocityY(), packet.getVelocityZ());
/*      */   }
/*      */   
/*      */   public float getWeaponDisableBlockingForSeconds() {
/* 3820 */     WeaponComponent weaponComponent = (WeaponComponent)getWeaponStack().get(DataComponentTypes.WEAPON);
/* 3821 */     return (weaponComponent != null) ? weaponComponent.disableBlockingForSeconds() : 0.0F;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getStepHeight() {
/* 3826 */     float f = (float)getAttributeValue(EntityAttributes.STEP_HEIGHT);
/* 3827 */     return (getControllingPassenger() instanceof PlayerEntity) ? Math.max(f, 1.0F) : f;
/*      */   }
/*      */ 
/*      */   
/*      */   public Vec3d getPassengerRidingPos(Entity passenger) {
/* 3832 */     return getPos().add(getPassengerAttachmentPos(passenger, getDimensions(getPose()), getScale() * getScaleFactor()));
/*      */   }
/*      */   
/*      */   protected void lerpHeadYaw(int headTrackingIncrements, double serverHeadYaw) {
/* 3836 */     this.headYaw = (float)MathHelper.lerpAngleDegrees(1.0D / headTrackingIncrements, this.headYaw, serverHeadYaw);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setOnFireForTicks(int ticks) {
/* 3841 */     super.setOnFireForTicks(MathHelper.ceil(ticks * getAttributeValue(EntityAttributes.BURNING_TIME)));
/*      */   }
/*      */   
/*      */   public boolean isInCreativeMode() {
/* 3845 */     return false;
/*      */   }
/*      */   
/*      */   public boolean isInvulnerableTo(ServerWorld world, DamageSource source) {
/* 3849 */     return (isAlwaysInvulnerableTo(source) || EnchantmentHelper.isInvulnerableTo(world, this, source));
/*      */   }
/*      */   
/*      */   public static boolean canGlideWith(ItemStack stack, EquipmentSlot slot) {
/* 3853 */     if (!stack.contains(DataComponentTypes.GLIDER)) {
/* 3854 */       return false;
/*      */     }
/* 3856 */     EquippableComponent equippableComponent = (EquippableComponent)stack.get(DataComponentTypes.EQUIPPABLE);
/* 3857 */     return (equippableComponent != null && slot == equippableComponent.slot() && !stack.willBreakNextUse());
/*      */   }
/*      */ 
/*      */   
/*      */   @VisibleForTesting
/*      */   public int getPlayerHitTimer() {
/* 3863 */     return this.playerHitTimer;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean hasWaypoint() {
/* 3868 */     return (getAttributeValue(EntityAttributes.WAYPOINT_TRANSMIT_RANGE) > 0.0D);
/*      */   }
/*      */ 
/*      */   
/*      */   public Optional<ServerWaypoint.WaypointTracker> createTracker(ServerPlayerEntity receiver) {
/* 3873 */     if (this.firstUpdate || receiver == this)
/* 3874 */       return Optional.empty(); 
/* 3875 */     if (ServerWaypoint.cannotReceive(this, receiver)) {
/* 3876 */       return Optional.empty();
/*      */     }
/* 3878 */     Waypoint.Config config = this.waypointConfig.withTeamColorOf(this);
/* 3879 */     if (ServerWaypoint.shouldUseAzimuth(this, receiver)) {
/* 3880 */       return (Optional)Optional.of(new ServerWaypoint.AzimuthWaypointTracker(this, config, receiver));
/*      */     }
/* 3882 */     if (!ServerWaypoint.canReceive(getChunkPos(), receiver))
/* 3883 */       return (Optional)Optional.of(new ServerWaypoint.ChunkWaypointTracker(this, config, receiver)); 
/* 3884 */     return (Optional)Optional.of(new ServerWaypoint.PositionalWaypointTracker(this, config, receiver));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Waypoint.Config getWaypointConfig() {
/* 3891 */     return this.waypointConfig;
/*      */   }
/*      */   
/*      */   public abstract Arm getMainArm();
/*      */   
/*      */   static {
/*      */     NOT_WEARING_GAZE_DISGUISE_PREDICATE = (entity -> {
/*      */         PlayerEntity playerEntity;
/*      */         if (entity instanceof PlayerEntity) {
/*      */           playerEntity = (PlayerEntity)entity;
/*      */         } else {
/*      */           return true;
/*      */         } 
/*      */         ItemStack itemStack = playerEntity.getEquippedStack(EquipmentSlot.HEAD);
/*      */         return !itemStack.isIn(ItemTags.GAZE_DISGUISE_EQUIPMENT);
/*      */       });
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\LivingEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */