/*      */ package net.minecraft.entity.player;
/*      */ 
/*      */ import com.google.common.base.MoreObjects;
/*      */ import com.google.common.collect.ImmutableList;
/*      */ import com.google.common.collect.ImmutableMap;
/*      */ import com.google.common.collect.Lists;
/*      */ import com.google.common.math.IntMath;
/*      */ import com.mojang.authlib.GameProfile;
/*      */ import com.mojang.datafixers.util.Either;
/*      */ import com.mojang.logging.LogUtils;
/*      */ import java.util.Collection;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.Objects;
/*      */ import java.util.Optional;
/*      */ import java.util.OptionalInt;
/*      */ import java.util.function.Predicate;
/*      */ import java.util.function.Supplier;
/*      */ import net.minecraft.block.BlockState;
/*      */ import net.minecraft.block.entity.CommandBlockBlockEntity;
/*      */ import net.minecraft.block.entity.JigsawBlockEntity;
/*      */ import net.minecraft.block.entity.SculkShriekerWarningManager;
/*      */ import net.minecraft.block.entity.SignBlockEntity;
/*      */ import net.minecraft.block.entity.StructureBlockBlockEntity;
/*      */ import net.minecraft.block.entity.TestBlockEntity;
/*      */ import net.minecraft.block.entity.TestInstanceBlockEntity;
/*      */ import net.minecraft.block.pattern.CachedBlockPosition;
/*      */ import net.minecraft.component.DataComponentTypes;
/*      */ import net.minecraft.component.EnchantmentEffectComponentTypes;
/*      */ import net.minecraft.component.type.BlocksAttacksComponent;
/*      */ import net.minecraft.component.type.EquippableComponent;
/*      */ import net.minecraft.dialog.type.Dialog;
/*      */ import net.minecraft.enchantment.EnchantmentHelper;
/*      */ import net.minecraft.entity.Entity;
/*      */ import net.minecraft.entity.EntityAttachmentType;
/*      */ import net.minecraft.entity.EntityAttachments;
/*      */ import net.minecraft.entity.EntityDimensions;
/*      */ import net.minecraft.entity.EntityEquipment;
/*      */ import net.minecraft.entity.EntityPose;
/*      */ import net.minecraft.entity.EntityType;
/*      */ import net.minecraft.entity.EquipmentSlot;
/*      */ import net.minecraft.entity.ItemEntity;
/*      */ import net.minecraft.entity.LivingEntity;
/*      */ import net.minecraft.entity.MovementType;
/*      */ import net.minecraft.entity.ProjectileDeflection;
/*      */ import net.minecraft.entity.SpawnReason;
/*      */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*      */ import net.minecraft.entity.attribute.EntityAttributes;
/*      */ import net.minecraft.entity.boss.dragon.EnderDragonEntity;
/*      */ import net.minecraft.entity.boss.dragon.EnderDragonPart;
/*      */ import net.minecraft.entity.damage.DamageSource;
/*      */ import net.minecraft.entity.data.DataTracker;
/*      */ import net.minecraft.entity.data.TrackedData;
/*      */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*      */ import net.minecraft.entity.decoration.ArmorStandEntity;
/*      */ import net.minecraft.entity.effect.StatusEffectInstance;
/*      */ import net.minecraft.entity.effect.StatusEffectUtil;
/*      */ import net.minecraft.entity.effect.StatusEffects;
/*      */ import net.minecraft.entity.passive.AbstractHorseEntity;
/*      */ import net.minecraft.entity.passive.ParrotEntity;
/*      */ import net.minecraft.entity.passive.TameableEntity;
/*      */ import net.minecraft.entity.projectile.FishingBobberEntity;
/*      */ import net.minecraft.entity.projectile.ProjectileEntity;
/*      */ import net.minecraft.inventory.EnderChestInventory;
/*      */ import net.minecraft.inventory.Inventory;
/*      */ import net.minecraft.inventory.StackReference;
/*      */ import net.minecraft.inventory.StackWithSlot;
/*      */ import net.minecraft.item.Item;
/*      */ import net.minecraft.item.ItemConvertible;
/*      */ import net.minecraft.item.ItemStack;
/*      */ import net.minecraft.item.Items;
/*      */ import net.minecraft.item.RangedWeaponItem;
/*      */ import net.minecraft.nbt.NbtCompound;
/*      */ import net.minecraft.nbt.NbtHelper;
/*      */ import net.minecraft.network.packet.Packet;
/*      */ import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
/*      */ import net.minecraft.particle.ParticleEffect;
/*      */ import net.minecraft.particle.ParticleTypes;
/*      */ import net.minecraft.recipe.Recipe;
/*      */ import net.minecraft.recipe.RecipeEntry;
/*      */ import net.minecraft.registry.RegistryKey;
/*      */ import net.minecraft.registry.RegistryWrapper;
/*      */ import net.minecraft.registry.entry.RegistryEntry;
/*      */ import net.minecraft.registry.tag.BlockTags;
/*      */ import net.minecraft.registry.tag.DamageTypeTags;
/*      */ import net.minecraft.registry.tag.EntityTypeTags;
/*      */ import net.minecraft.registry.tag.FluidTags;
/*      */ import net.minecraft.registry.tag.ItemTags;
/*      */ import net.minecraft.scoreboard.AbstractTeam;
/*      */ import net.minecraft.scoreboard.Scoreboard;
/*      */ import net.minecraft.scoreboard.Team;
/*      */ import net.minecraft.screen.NamedScreenHandlerFactory;
/*      */ import net.minecraft.screen.PlayerScreenHandler;
/*      */ import net.minecraft.screen.ScreenHandler;
/*      */ import net.minecraft.server.network.ServerPlayerEntity;
/*      */ import net.minecraft.server.world.ServerWorld;
/*      */ import net.minecraft.sound.SoundCategory;
/*      */ import net.minecraft.sound.SoundEvent;
/*      */ import net.minecraft.sound.SoundEvents;
/*      */ import net.minecraft.stat.Stat;
/*      */ import net.minecraft.stat.Stats;
/*      */ import net.minecraft.storage.NbtReadView;
/*      */ import net.minecraft.storage.ReadView;
/*      */ import net.minecraft.storage.WriteView;
/*      */ import net.minecraft.text.ClickEvent;
/*      */ import net.minecraft.text.MutableText;
/*      */ import net.minecraft.text.Style;
/*      */ import net.minecraft.text.Text;
/*      */ import net.minecraft.util.ActionResult;
/*      */ import net.minecraft.util.Arm;
/*      */ import net.minecraft.util.ClickType;
/*      */ import net.minecraft.util.ErrorReporter;
/*      */ import net.minecraft.util.Hand;
/*      */ import net.minecraft.util.Identifier;
/*      */ import net.minecraft.util.Unit;
/*      */ import net.minecraft.util.Util;
/*      */ import net.minecraft.util.math.BlockPos;
/*      */ import net.minecraft.util.math.Box;
/*      */ import net.minecraft.util.math.Direction;
/*      */ import net.minecraft.util.math.GlobalPos;
/*      */ import net.minecraft.util.math.MathHelper;
/*      */ import net.minecraft.util.math.Vec3d;
/*      */ import net.minecraft.village.TradeOfferList;
/*      */ import net.minecraft.world.BlockView;
/*      */ import net.minecraft.world.CommandBlockExecutor;
/*      */ import net.minecraft.world.Difficulty;
/*      */ import net.minecraft.world.GameMode;
/*      */ import net.minecraft.world.GameRules;
/*      */ import net.minecraft.world.World;
/*      */ import net.minecraft.world.WorldView;
/*      */ import net.minecraft.world.event.GameEvent;
/*      */ import org.jetbrains.annotations.NotNull;
/*      */ import org.jetbrains.annotations.Nullable;
/*      */ import org.slf4j.Logger;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public abstract class PlayerEntity
/*      */   extends LivingEntity
/*      */ {
/*      */   private static final Logger LOGGER = LogUtils.getLogger();
/*      */   public static final Arm DEFAULT_MAIN_ARM = Arm.RIGHT;
/*      */   public static final int field_46175 = 0;
/*      */   public static final int field_30644 = 20;
/*      */   public static final int field_30645 = 100;
/*      */   public static final int field_30646 = 10;
/*      */   public static final int field_30647 = 200;
/*      */   public static final int field_49734 = 499;
/*      */   public static final int field_49735 = 500;
/*      */   public static final float field_47819 = 4.5F;
/*      */   public static final float field_47820 = 3.0F;
/*      */   public static final float field_30648 = 1.5F;
/*      */   public static final float field_30649 = 0.6F;
/*      */   public static final float field_30650 = 0.6F;
/*      */   public static final float DEFAULT_EYE_HEIGHT = 1.62F;
/*      */   private static final int field_52222 = 40;
/*      */   public static final Vec3d VEHICLE_ATTACHMENT_POS = new Vec3d(0.0D, 0.6D, 0.0D);
/*      */   public static final EntityDimensions STANDING_DIMENSIONS = EntityDimensions.changing(0.6F, 1.8F).withEyeHeight(1.62F).withAttachments(EntityAttachments.builder().add(EntityAttachmentType.VEHICLE, VEHICLE_ATTACHMENT_POS));
/*      */   private static final Map<EntityPose, EntityDimensions> POSE_DIMENSIONS = (Map<EntityPose, EntityDimensions>)ImmutableMap.builder().put(EntityPose.STANDING, STANDING_DIMENSIONS).put(EntityPose.SLEEPING, SLEEPING_DIMENSIONS).put(EntityPose.GLIDING, EntityDimensions.changing(0.6F, 0.6F).withEyeHeight(0.4F)).put(EntityPose.SWIMMING, EntityDimensions.changing(0.6F, 0.6F).withEyeHeight(0.4F)).put(EntityPose.SPIN_ATTACK, EntityDimensions.changing(0.6F, 0.6F).withEyeHeight(0.4F)).put(EntityPose.CROUCHING, EntityDimensions.changing(0.6F, 1.5F).withEyeHeight(1.27F).withAttachments(EntityAttachments.builder().add(EntityAttachmentType.VEHICLE, VEHICLE_ATTACHMENT_POS))).put(EntityPose.DYING, EntityDimensions.fixed(0.2F, 0.2F).withEyeHeight(1.62F)).build();
/*      */   private static final TrackedData<Float> ABSORPTION_AMOUNT = DataTracker.registerData(PlayerEntity.class, TrackedDataHandlerRegistry.FLOAT);
/*      */   private static final TrackedData<Integer> SCORE = DataTracker.registerData(PlayerEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*      */   protected static final TrackedData<Byte> PLAYER_MODEL_PARTS = DataTracker.registerData(PlayerEntity.class, TrackedDataHandlerRegistry.BYTE);
/*      */   protected static final TrackedData<Byte> MAIN_ARM = DataTracker.registerData(PlayerEntity.class, TrackedDataHandlerRegistry.BYTE);
/*      */   protected static final TrackedData<NbtCompound> LEFT_SHOULDER_ENTITY = DataTracker.registerData(PlayerEntity.class, TrackedDataHandlerRegistry.NBT_COMPOUND);
/*      */   protected static final TrackedData<NbtCompound> RIGHT_SHOULDER_ENTITY = DataTracker.registerData(PlayerEntity.class, TrackedDataHandlerRegistry.NBT_COMPOUND);
/*      */   public static final int field_55202 = 60;
/*      */   private static final short field_57725 = 0;
/*      */   private static final float field_57726 = 0.0F;
/*      */   private static final int field_57727 = 0;
/*      */   private static final int field_57728 = 0;
/*      */   private static final int field_57729 = 0;
/*      */   private static final int field_57730 = 0;
/*      */   private static final int field_57731 = 0;
/*      */   private static final boolean field_57723 = false;
/*      */   private static final int field_57724 = 0;
/*      */   private long shoulderEntityAddedTime;
/*      */   final PlayerInventory inventory;
/*      */   protected EnderChestInventory enderChestInventory;
/*      */   public final PlayerScreenHandler playerScreenHandler;
/*      */   public ScreenHandler currentScreenHandler;
/*      */   protected HungerManager hungerManager;
/*      */   protected int abilityResyncCountdown;
/*      */   private boolean loaded;
/*      */   protected int remainingLoadTicks;
/*      */   public float lastStrideDistance;
/*      */   public float strideDistance;
/*      */   public int experiencePickUpDelay;
/*      */   public double lastCapeX;
/*      */   public double lastCapeY;
/*      */   public double lastCapeZ;
/*      */   public double capeX;
/*      */   public double capeY;
/*      */   public double capeZ;
/*      */   private int sleepTimer;
/*      */   protected boolean isSubmergedInWater;
/*      */   private final PlayerAbilities abilities;
/*      */   public int experienceLevel;
/*      */   public int totalExperience;
/*      */   public float experienceProgress;
/*      */   protected int enchantingTableSeed;
/*      */   protected final float field_7509 = 0.02F;
/*      */   private int lastPlayedLevelUpSoundTime;
/*      */   private final GameProfile gameProfile;
/*      */   private boolean reducedDebugInfo;
/*      */   private ItemStack selectedItem;
/*      */   private final ItemCooldownManager itemCooldownManager;
/*      */   private Optional<GlobalPos> lastDeathPos;
/*      */   @Nullable
/*      */   public FishingBobberEntity fishHook;
/*      */   protected float damageTiltYaw;
/*      */   @Nullable
/*      */   public Vec3d currentExplosionImpactPos;
/*      */   @Nullable
/*      */   public Entity explodedBy;
/*      */   private boolean ignoreFallDamageFromCurrentExplosion;
/*      */   private int currentExplosionResetGraceTime;
/*      */   
/*      */   public PlayerEntity(World world, GameProfile profile) {
/*  221 */     super(EntityType.PLAYER, world); this.enderChestInventory = new EnderChestInventory(); this.hungerManager = new HungerManager(); this.loaded = false; this.remainingLoadTicks = 60; this.sleepTimer = 0; this.abilities = new PlayerAbilities(); this.experienceLevel = 0; this.totalExperience = 0; this.experienceProgress = 0.0F; this.enchantingTableSeed = 0; this.field_7509 = 0.02F; this.selectedItem = ItemStack.EMPTY; this.itemCooldownManager = createCooldownManager(); this.lastDeathPos = Optional.empty(); this.ignoreFallDamageFromCurrentExplosion = false; this.currentExplosionResetGraceTime = 0;
/*  222 */     setUuid(profile.getId());
/*  223 */     this.gameProfile = profile;
/*  224 */     this.inventory = new PlayerInventory(this, this.equipment);
/*  225 */     this.playerScreenHandler = new PlayerScreenHandler(this.inventory, !world.isClient, this);
/*  226 */     this.currentScreenHandler = (ScreenHandler)this.playerScreenHandler;
/*      */   }
/*      */ 
/*      */   
/*      */   protected EntityEquipment createEquipment() {
/*  231 */     return new PlayerEquipment(this);
/*      */   }
/*      */   
/*      */   public boolean isBlockBreakingRestricted(World world, BlockPos pos, GameMode gameMode) {
/*  235 */     if (!gameMode.isBlockBreakingRestricted())
/*  236 */       return false; 
/*  237 */     if (gameMode == GameMode.SPECTATOR)
/*  238 */       return true; 
/*  239 */     if (canModifyBlocks()) {
/*  240 */       return false;
/*      */     }
/*  242 */     ItemStack itemStack = getMainHandStack();
/*  243 */     return (itemStack.isEmpty() || !itemStack.canBreak(new CachedBlockPosition((WorldView)world, pos, false)));
/*      */   }
/*      */ 
/*      */   
/*      */   public static DefaultAttributeContainer.Builder createPlayerAttributes() {
/*  248 */     return LivingEntity.createLivingAttributes()
/*  249 */       .add(EntityAttributes.ATTACK_DAMAGE, 1.0D)
/*  250 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.10000000149011612D)
/*  251 */       .add(EntityAttributes.ATTACK_SPEED)
/*  252 */       .add(EntityAttributes.LUCK)
/*  253 */       .add(EntityAttributes.BLOCK_INTERACTION_RANGE, 4.5D)
/*  254 */       .add(EntityAttributes.ENTITY_INTERACTION_RANGE, 3.0D)
/*  255 */       .add(EntityAttributes.BLOCK_BREAK_SPEED)
/*  256 */       .add(EntityAttributes.SUBMERGED_MINING_SPEED)
/*  257 */       .add(EntityAttributes.SNEAKING_SPEED)
/*  258 */       .add(EntityAttributes.MINING_EFFICIENCY)
/*  259 */       .add(EntityAttributes.SWEEPING_DAMAGE_RATIO)
/*  260 */       .add(EntityAttributes.WAYPOINT_TRANSMIT_RANGE, 6.0E7D)
/*  261 */       .add(EntityAttributes.WAYPOINT_RECEIVE_RANGE, 6.0E7D);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void initDataTracker(DataTracker.Builder builder) {
/*  266 */     super.initDataTracker(builder);
/*  267 */     builder.add(ABSORPTION_AMOUNT, Float.valueOf(0.0F));
/*  268 */     builder.add(SCORE, Integer.valueOf(0));
/*  269 */     builder.add(PLAYER_MODEL_PARTS, Byte.valueOf((byte)0));
/*  270 */     builder.add(MAIN_ARM, Byte.valueOf((byte)DEFAULT_MAIN_ARM.getId()));
/*  271 */     builder.add(LEFT_SHOULDER_ENTITY, new NbtCompound());
/*  272 */     builder.add(RIGHT_SHOULDER_ENTITY, new NbtCompound());
/*      */   }
/*      */ 
/*      */   
/*      */   public void tick() {
/*  277 */     this.noClip = isSpectator();
/*  278 */     if (isSpectator() || hasVehicle()) {
/*  279 */       setOnGround(false);
/*      */     }
/*      */     
/*  282 */     if (this.experiencePickUpDelay > 0) {
/*  283 */       this.experiencePickUpDelay--;
/*      */     }
/*      */     
/*  286 */     if (isSleeping()) {
/*  287 */       this.sleepTimer++;
/*  288 */       if (this.sleepTimer > 100) {
/*  289 */         this.sleepTimer = 100;
/*      */       }
/*      */       
/*  292 */       if (!(getWorld()).isClient && getWorld().isDay()) {
/*  293 */         wakeUp(false, true);
/*      */       }
/*  295 */     } else if (this.sleepTimer > 0) {
/*  296 */       this.sleepTimer++;
/*  297 */       if (this.sleepTimer >= 110) {
/*  298 */         this.sleepTimer = 0;
/*      */       }
/*      */     } 
/*      */     
/*  302 */     updateWaterSubmersionState();
/*  303 */     super.tick();
/*  304 */     if (!(getWorld()).isClient && this.currentScreenHandler != null && !this.currentScreenHandler.canUse(this)) {
/*  305 */       closeHandledScreen();
/*  306 */       this.currentScreenHandler = (ScreenHandler)this.playerScreenHandler;
/*      */     } 
/*      */     
/*  309 */     updateCapeAngles();
/*  310 */     PlayerEntity playerEntity = this; if (playerEntity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)playerEntity;
/*  311 */       this.hungerManager.update(serverPlayerEntity);
/*  312 */       incrementStat(Stats.PLAY_TIME);
/*  313 */       incrementStat(Stats.TOTAL_WORLD_TIME);
/*  314 */       if (isAlive()) {
/*  315 */         incrementStat(Stats.TIME_SINCE_DEATH);
/*      */       }
/*      */       
/*  318 */       if (isSneaky()) {
/*  319 */         incrementStat(Stats.SNEAK_TIME);
/*      */       }
/*      */       
/*  322 */       if (!isSleeping()) {
/*  323 */         incrementStat(Stats.TIME_SINCE_REST);
/*      */       } }
/*      */ 
/*      */     
/*  327 */     int i = 29999999;
/*  328 */     double d = MathHelper.clamp(getX(), -2.9999999E7D, 2.9999999E7D);
/*  329 */     double e = MathHelper.clamp(getZ(), -2.9999999E7D, 2.9999999E7D);
/*  330 */     if (d != getX() || e != getZ()) {
/*  331 */       setPosition(d, getY(), e);
/*      */     }
/*      */     
/*  334 */     this.lastAttackedTicks++;
/*  335 */     ItemStack itemStack = getMainHandStack();
/*  336 */     if (!ItemStack.areEqual(this.selectedItem, itemStack)) {
/*  337 */       if (!ItemStack.areItemsEqual(this.selectedItem, itemStack)) {
/*  338 */         resetLastAttackedTicks();
/*      */       }
/*      */       
/*  341 */       this.selectedItem = itemStack.copy();
/*      */     } 
/*      */     
/*  344 */     if (!isSubmergedIn(FluidTags.WATER) && isEquipped(Items.TURTLE_HELMET)) {
/*  345 */       updateTurtleHelmet();
/*      */     }
/*      */     
/*  348 */     this.itemCooldownManager.update();
/*  349 */     updatePose();
/*  350 */     if (this.currentExplosionResetGraceTime > 0) {
/*  351 */       this.currentExplosionResetGraceTime--;
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   protected float getMaxRelativeHeadRotation() {
/*  357 */     return isBlocking() ? 15.0F : super.getMaxRelativeHeadRotation();
/*      */   }
/*      */   
/*      */   public boolean shouldCancelInteraction() {
/*  361 */     return isSneaking();
/*      */   }
/*      */   
/*      */   protected boolean shouldDismount() {
/*  365 */     return isSneaking();
/*      */   }
/*      */   
/*      */   protected boolean clipAtLedge() {
/*  369 */     return isSneaking();
/*      */   }
/*      */   
/*      */   protected boolean updateWaterSubmersionState() {
/*  373 */     this.isSubmergedInWater = isSubmergedIn(FluidTags.WATER);
/*  374 */     return this.isSubmergedInWater;
/*      */   }
/*      */ 
/*      */   
/*      */   public void onBubbleColumnSurfaceCollision(boolean drag, BlockPos pos) {
/*  379 */     if (!(getAbilities()).flying) {
/*  380 */       super.onBubbleColumnSurfaceCollision(drag, pos);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void onBubbleColumnCollision(boolean drag) {
/*  386 */     if (!(getAbilities()).flying) {
/*  387 */       super.onBubbleColumnCollision(drag);
/*      */     }
/*      */   }
/*      */   
/*      */   private void updateTurtleHelmet() {
/*  392 */     addStatusEffect(new StatusEffectInstance(StatusEffects.WATER_BREATHING, 200, 0, false, false, true));
/*      */   }
/*      */   
/*      */   private boolean isEquipped(Item item) {
/*  396 */     for (EquipmentSlot equipmentSlot : EquipmentSlot.VALUES) {
/*  397 */       ItemStack itemStack = getEquippedStack(equipmentSlot);
/*  398 */       EquippableComponent equippableComponent = (EquippableComponent)itemStack.get(DataComponentTypes.EQUIPPABLE);
/*  399 */       if (itemStack.isOf(item) && equippableComponent != null && equippableComponent.slot() == equipmentSlot) {
/*  400 */         return true;
/*      */       }
/*      */     } 
/*      */     
/*  404 */     return false;
/*      */   }
/*      */   
/*      */   protected ItemCooldownManager createCooldownManager() {
/*  408 */     return new ItemCooldownManager();
/*      */   }
/*      */   
/*      */   private void updateCapeAngles() {
/*  412 */     this.lastCapeX = this.capeX;
/*  413 */     this.lastCapeY = this.capeY;
/*  414 */     this.lastCapeZ = this.capeZ;
/*  415 */     double d = getX() - this.capeX;
/*  416 */     double e = getY() - this.capeY;
/*  417 */     double f = getZ() - this.capeZ;
/*  418 */     double g = 10.0D;
/*  419 */     if (d > 10.0D) {
/*  420 */       this.capeX = getX();
/*  421 */       this.lastCapeX = this.capeX;
/*      */     } 
/*      */     
/*  424 */     if (f > 10.0D) {
/*  425 */       this.capeZ = getZ();
/*  426 */       this.lastCapeZ = this.capeZ;
/*      */     } 
/*      */     
/*  429 */     if (e > 10.0D) {
/*  430 */       this.capeY = getY();
/*  431 */       this.lastCapeY = this.capeY;
/*      */     } 
/*      */     
/*  434 */     if (d < -10.0D) {
/*  435 */       this.capeX = getX();
/*  436 */       this.lastCapeX = this.capeX;
/*      */     } 
/*      */     
/*  439 */     if (f < -10.0D) {
/*  440 */       this.capeZ = getZ();
/*  441 */       this.lastCapeZ = this.capeZ;
/*      */     } 
/*      */     
/*  444 */     if (e < -10.0D) {
/*  445 */       this.capeY = getY();
/*  446 */       this.lastCapeY = this.capeY;
/*      */     } 
/*      */     
/*  449 */     this.capeX += d * 0.25D;
/*  450 */     this.capeZ += f * 0.25D;
/*  451 */     this.capeY += e * 0.25D;
/*      */   }
/*      */   protected void updatePose() {
/*      */     EntityPose entityPose2;
/*  455 */     if (!canChangeIntoPose(EntityPose.SWIMMING))
/*  456 */       return;  EntityPose entityPose = getExpectedPose();
/*      */     
/*  458 */     if (isSpectator() || hasVehicle() || canChangeIntoPose(entityPose)) {
/*  459 */       entityPose2 = entityPose;
/*  460 */     } else if (canChangeIntoPose(EntityPose.CROUCHING)) {
/*  461 */       entityPose2 = EntityPose.CROUCHING;
/*      */     } else {
/*  463 */       entityPose2 = EntityPose.SWIMMING;
/*      */     } 
/*      */     
/*  466 */     setPose(entityPose2);
/*      */   }
/*      */ 
/*      */   
/*      */   private EntityPose getExpectedPose() {
/*  471 */     if (isSleeping())
/*  472 */       return EntityPose.SLEEPING; 
/*  473 */     if (isSwimming())
/*  474 */       return EntityPose.SWIMMING; 
/*  475 */     if (isGliding())
/*  476 */       return EntityPose.GLIDING; 
/*  477 */     if (isUsingRiptide()) {
/*  478 */       return EntityPose.SPIN_ATTACK;
/*      */     }
/*  480 */     return (isSneaking() && !this.abilities.flying) ? EntityPose.CROUCHING : EntityPose.STANDING;
/*      */   }
/*      */ 
/*      */   
/*      */   protected boolean canChangeIntoPose(EntityPose pose) {
/*  485 */     return getWorld().isSpaceEmpty((Entity)this, getDimensions(pose).getBoxAt(getPos()).contract(1.0E-7D));
/*      */   }
/*      */ 
/*      */   
/*      */   protected SoundEvent getSwimSound() {
/*  490 */     return SoundEvents.ENTITY_PLAYER_SWIM;
/*      */   }
/*      */ 
/*      */   
/*      */   protected SoundEvent getSplashSound() {
/*  495 */     return SoundEvents.ENTITY_PLAYER_SPLASH;
/*      */   }
/*      */ 
/*      */   
/*      */   protected SoundEvent getHighSpeedSplashSound() {
/*  500 */     return SoundEvents.ENTITY_PLAYER_SPLASH_HIGH_SPEED;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getDefaultPortalCooldown() {
/*  505 */     return 10;
/*      */   }
/*      */ 
/*      */   
/*      */   public void playSound(SoundEvent sound, float volume, float pitch) {
/*  510 */     getWorld().playSound((Entity)this, getX(), getY(), getZ(), sound, getSoundCategory(), volume, pitch);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void playSoundToPlayer(SoundEvent sound, SoundCategory category, float volume, float pitch) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public SoundCategory getSoundCategory() {
/*  525 */     return SoundCategory.PLAYERS;
/*      */   }
/*      */ 
/*      */   
/*      */   protected int getBurningDuration() {
/*  530 */     return 20;
/*      */   }
/*      */ 
/*      */   
/*      */   public void handleStatus(byte status) {
/*  535 */     if (status == 9) {
/*  536 */       consumeItem();
/*  537 */     } else if (status == 23) {
/*  538 */       this.reducedDebugInfo = false;
/*  539 */     } else if (status == 22) {
/*  540 */       this.reducedDebugInfo = true;
/*      */     } else {
/*  542 */       super.handleStatus(status);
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
/*      */   protected void closeHandledScreen() {
/*  554 */     this.currentScreenHandler = (ScreenHandler)this.playerScreenHandler;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void onHandledScreenClosed() {}
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void tickRiding() {
/*  566 */     if (!(getWorld()).isClient && shouldDismount() && hasVehicle()) {
/*  567 */       stopRiding();
/*  568 */       setSneaking(false); return;
/*      */     } 
/*  570 */     super.tickRiding();
/*  571 */     this.lastStrideDistance = this.strideDistance;
/*  572 */     this.strideDistance = 0.0F;
/*      */   }
/*      */ 
/*      */   
/*      */   public void tickMovement() {
/*      */     float f;
/*  578 */     if (this.abilityResyncCountdown > 0) {
/*  579 */       this.abilityResyncCountdown--;
/*      */     }
/*      */     
/*  582 */     tickHunger();
/*  583 */     this.inventory.updateItems();
/*  584 */     this.lastStrideDistance = this.strideDistance;
/*  585 */     if (this.abilities.flying && !hasVehicle()) {
/*  586 */       onLanding();
/*      */     }
/*      */     
/*  589 */     super.tickMovement();
/*  590 */     tickHandSwing();
/*  591 */     this.headYaw = getYaw();
/*  592 */     setMovementSpeed((float)getAttributeValue(EntityAttributes.MOVEMENT_SPEED));
/*      */     
/*  594 */     if (!isOnGround() || isDead() || isSwimming()) {
/*      */ 
/*      */       
/*  597 */       f = 0.0F;
/*      */     } else {
/*      */       f = Math.min(0.1F, (float)getVelocity().horizontalLength());
/*  600 */     }  this.strideDistance += (f - this.strideDistance) * 0.4F;
/*  601 */     if (getHealth() > 0.0F && !isSpectator()) {
/*      */       Box box;
/*  603 */       if (hasVehicle() && !getVehicle().isRemoved()) {
/*  604 */         box = getBoundingBox().union(getVehicle().getBoundingBox()).expand(1.0D, 0.0D, 1.0D);
/*      */       } else {
/*  606 */         box = getBoundingBox().expand(1.0D, 0.5D, 1.0D);
/*      */       } 
/*      */       
/*  609 */       List<Entity> list = getWorld().getOtherEntities((Entity)this, box);
/*  610 */       List<Entity> list2 = Lists.newArrayList();
/*      */       
/*  612 */       for (Entity entity : list) {
/*  613 */         if (entity.getType() == EntityType.EXPERIENCE_ORB) {
/*  614 */           list2.add(entity); continue;
/*  615 */         }  if (!entity.isRemoved()) {
/*  616 */           collideWithEntity(entity);
/*      */         }
/*      */       } 
/*      */       
/*  620 */       if (!list2.isEmpty()) {
/*  621 */         collideWithEntity((Entity)Util.getRandom(list2, this.random));
/*      */       }
/*      */     } 
/*      */     
/*  625 */     updateShoulderEntity(getShoulderEntityLeft());
/*  626 */     updateShoulderEntity(getShoulderEntityRight());
/*  627 */     if ((!(getWorld()).isClient && (this.fallDistance > 0.5D || isTouchingWater())) || this.abilities.flying || isSleeping() || this.inPowderSnow) {
/*  628 */       dropShoulderEntities();
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   protected void tickHunger() {}
/*      */   
/*      */   private void updateShoulderEntity(NbtCompound entityNbt) {
/*  636 */     if (entityNbt.isEmpty() || entityNbt.getBoolean("Silent", false))
/*  637 */       return;  if ((getWorld()).random.nextInt(200) == 0) {
/*  638 */       EntityType<?> entityType = entityNbt.get("id", EntityType.CODEC).orElse(null);
/*  639 */       if (entityType == EntityType.PARROT && !ParrotEntity.imitateNearbyMob(getWorld(), (Entity)this)) {
/*  640 */         getWorld().playSound(null, getX(), getY(), getZ(), ParrotEntity.getRandomSound(getWorld(), (getWorld()).random), getSoundCategory(), 1.0F, ParrotEntity.getSoundPitch((getWorld()).random));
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
/*      */   
/*      */   private void collideWithEntity(Entity entity) {
/*  657 */     entity.onPlayerCollision(this);
/*      */   }
/*      */   
/*      */   public int getScore() {
/*  661 */     return ((Integer)this.dataTracker.get(SCORE)).intValue();
/*      */   }
/*      */   
/*      */   public void setScore(int score) {
/*  665 */     this.dataTracker.set(SCORE, Integer.valueOf(score));
/*      */   }
/*      */   
/*      */   public void addScore(int score) {
/*  669 */     int i = getScore();
/*  670 */     this.dataTracker.set(SCORE, Integer.valueOf(i + score));
/*      */   }
/*      */   
/*      */   public void useRiptide(int riptideTicks, float riptideAttackDamage, ItemStack stack) {
/*  674 */     this.riptideTicks = riptideTicks;
/*  675 */     this.riptideAttackDamage = riptideAttackDamage;
/*  676 */     this.riptideStack = stack;
/*  677 */     if (!(getWorld()).isClient) {
/*  678 */       dropShoulderEntities();
/*  679 */       setLivingFlag(4, true);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   @NotNull
/*      */   public ItemStack getWeaponStack() {
/*  686 */     return (isUsingRiptide() && this.riptideStack != null) ? this.riptideStack : super.getWeaponStack();
/*      */   }
/*      */ 
/*      */   
/*      */   public void onDeath(DamageSource damageSource) {
/*  691 */     super.onDeath(damageSource);
/*  692 */     refreshPosition();
/*  693 */     if (!isSpectator()) { World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/*  694 */         drop(serverWorld, damageSource); }
/*      */        }
/*      */     
/*  697 */     if (damageSource != null) {
/*  698 */       setVelocity((
/*  699 */           -MathHelper.cos((getDamageTiltYaw() + getYaw()) * 0.017453292F) * 0.1F), 0.10000000149011612D, (
/*      */           
/*  701 */           -MathHelper.sin((getDamageTiltYaw() + getYaw()) * 0.017453292F) * 0.1F));
/*      */     } else {
/*      */       
/*  704 */       setVelocity(0.0D, 0.1D, 0.0D);
/*      */     } 
/*      */     
/*  707 */     incrementStat(Stats.DEATHS);
/*  708 */     resetStat(Stats.CUSTOM.getOrCreateStat(Stats.TIME_SINCE_DEATH));
/*  709 */     resetStat(Stats.CUSTOM.getOrCreateStat(Stats.TIME_SINCE_REST));
/*  710 */     extinguish();
/*  711 */     setOnFire(false);
/*  712 */     setLastDeathPos(Optional.of(GlobalPos.create(getWorld().getRegistryKey(), getBlockPos())));
/*      */   }
/*      */ 
/*      */   
/*      */   protected void dropInventory(ServerWorld world) {
/*  717 */     super.dropInventory(world);
/*  718 */     if (!world.getGameRules().getBoolean(GameRules.KEEP_INVENTORY)) {
/*  719 */       vanishCursedItems();
/*  720 */       this.inventory.dropAll();
/*      */     } 
/*      */   }
/*      */   
/*      */   protected void vanishCursedItems() {
/*  725 */     for (int i = 0; i < this.inventory.size(); i++) {
/*  726 */       ItemStack itemStack = this.inventory.getStack(i);
/*  727 */       if (!itemStack.isEmpty() && EnchantmentHelper.hasAnyEnchantmentsWith(itemStack, EnchantmentEffectComponentTypes.PREVENT_EQUIPMENT_DROP)) {
/*  728 */         this.inventory.removeStack(i);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   protected SoundEvent getHurtSound(DamageSource source) {
/*  735 */     return source.getType().effects().getSound();
/*      */   }
/*      */ 
/*      */   
/*      */   protected SoundEvent getDeathSound() {
/*  740 */     return SoundEvents.ENTITY_PLAYER_DEATH;
/*      */   }
/*      */ 
/*      */   
/*      */   public void dropCreativeStack(ItemStack stack) {}
/*      */   
/*      */   @Nullable
/*      */   public ItemEntity dropItem(ItemStack stack, boolean retainOwnership) {
/*  748 */     return dropItem(stack, false, retainOwnership);
/*      */   }
/*      */   
/*      */   public float getBlockBreakingSpeed(BlockState block) {
/*  752 */     float f = this.inventory.getSelectedStack().getMiningSpeedMultiplier(block);
/*  753 */     if (f > 1.0F) {
/*  754 */       f += (float)getAttributeValue(EntityAttributes.MINING_EFFICIENCY);
/*      */     }
/*      */     
/*  757 */     if (StatusEffectUtil.hasHaste(this)) {
/*  758 */       f *= 1.0F + (StatusEffectUtil.getHasteAmplifier(this) + 1) * 0.2F;
/*      */     }
/*      */     
/*  761 */     if (hasStatusEffect(StatusEffects.MINING_FATIGUE)) {
/*  762 */       switch (getStatusEffect(StatusEffects.MINING_FATIGUE).getAmplifier()) { case 0: 
/*      */         case 1: 
/*      */         case 2: 
/*      */         default:
/*  766 */           break; }  float g = 8.1E-4F;
/*      */       
/*  768 */       f *= g;
/*      */     } 
/*      */     
/*  771 */     f *= (float)getAttributeValue(EntityAttributes.BLOCK_BREAK_SPEED);
/*  772 */     if (isSubmergedIn(FluidTags.WATER)) {
/*  773 */       f *= (float)getAttributeInstance(EntityAttributes.SUBMERGED_MINING_SPEED).getValue();
/*      */     }
/*      */     
/*  776 */     if (!isOnGround()) {
/*  777 */       f /= 5.0F;
/*      */     }
/*      */     
/*  780 */     return f;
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
/*      */   public boolean canHarvest(BlockState state) {
/*  792 */     return (!state.isToolRequired() || this.inventory.getSelectedStack().isSuitableFor(state));
/*      */   }
/*      */ 
/*      */   
/*      */   protected void readCustomData(ReadView view) {
/*  797 */     super.readCustomData(view);
/*  798 */     setUuid(this.gameProfile.getId());
/*  799 */     this.inventory.readData(view.getTypedListView("Inventory", StackWithSlot.CODEC));
/*  800 */     this.inventory.setSelectedSlot(view.getInt("SelectedItemSlot", 0));
/*  801 */     this.sleepTimer = view.getShort("SleepTimer", (short)0);
/*  802 */     this.experienceProgress = view.getFloat("XpP", 0.0F);
/*  803 */     this.experienceLevel = view.getInt("XpLevel", 0);
/*  804 */     this.totalExperience = view.getInt("XpTotal", 0);
/*  805 */     this.enchantingTableSeed = view.getInt("XpSeed", 0);
/*  806 */     if (this.enchantingTableSeed == 0) {
/*  807 */       this.enchantingTableSeed = this.random.nextInt();
/*      */     }
/*      */     
/*  810 */     setScore(view.getInt("Score", 0));
/*  811 */     this.hungerManager.readData(view);
/*  812 */     Objects.requireNonNull(this.abilities); view.read("abilities", PlayerAbilities.Packed.CODEC).ifPresent(this.abilities::unpack);
/*  813 */     getAttributeInstance(EntityAttributes.MOVEMENT_SPEED).setBaseValue(this.abilities.getWalkSpeed());
/*  814 */     this.enderChestInventory.readData(view.getTypedListView("EnderItems", StackWithSlot.CODEC));
/*  815 */     setShoulderEntityLeft(view.read("ShoulderEntityLeft", NbtCompound.CODEC).orElseGet(NbtCompound::new));
/*  816 */     setShoulderEntityRight(view.read("ShoulderEntityRight", NbtCompound.CODEC).orElseGet(NbtCompound::new));
/*  817 */     setLastDeathPos(view.read("LastDeathLocation", GlobalPos.CODEC));
/*  818 */     this.currentExplosionImpactPos = view.read("current_explosion_impact_pos", Vec3d.CODEC).orElse(null);
/*  819 */     this.ignoreFallDamageFromCurrentExplosion = view.getBoolean("ignore_fall_damage_from_current_explosion", false);
/*  820 */     this.currentExplosionResetGraceTime = view.getInt("current_impulse_context_reset_grace_time", 0);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void writeCustomData(WriteView view) {
/*  825 */     super.writeCustomData(view);
/*  826 */     NbtHelper.writeDataVersion(view);
/*  827 */     this.inventory.writeData(view.getListAppender("Inventory", StackWithSlot.CODEC));
/*  828 */     view.putInt("SelectedItemSlot", this.inventory.getSelectedSlot());
/*  829 */     view.putShort("SleepTimer", (short)this.sleepTimer);
/*  830 */     view.putFloat("XpP", this.experienceProgress);
/*  831 */     view.putInt("XpLevel", this.experienceLevel);
/*  832 */     view.putInt("XpTotal", this.totalExperience);
/*  833 */     view.putInt("XpSeed", this.enchantingTableSeed);
/*  834 */     view.putInt("Score", getScore());
/*  835 */     this.hungerManager.writeData(view);
/*  836 */     view.put("abilities", PlayerAbilities.Packed.CODEC, this.abilities.pack());
/*  837 */     this.enderChestInventory.writeData(view.getListAppender("EnderItems", StackWithSlot.CODEC));
/*  838 */     if (!getShoulderEntityLeft().isEmpty()) {
/*  839 */       view.put("ShoulderEntityLeft", NbtCompound.CODEC, getShoulderEntityLeft());
/*      */     }
/*      */     
/*  842 */     if (!getShoulderEntityRight().isEmpty()) {
/*  843 */       view.put("ShoulderEntityRight", NbtCompound.CODEC, getShoulderEntityRight());
/*      */     }
/*      */     
/*  846 */     this.lastDeathPos.ifPresent(pos -> writeView.put("LastDeathLocation", GlobalPos.CODEC, pos));
/*  847 */     view.putNullable("current_explosion_impact_pos", Vec3d.CODEC, this.currentExplosionImpactPos);
/*  848 */     view.putBoolean("ignore_fall_damage_from_current_explosion", this.ignoreFallDamageFromCurrentExplosion);
/*  849 */     view.putInt("current_impulse_context_reset_grace_time", this.currentExplosionResetGraceTime);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isInvulnerableTo(ServerWorld world, DamageSource source) {
/*  854 */     if (super.isInvulnerableTo(world, source))
/*  855 */       return true; 
/*  856 */     if (source.isIn(DamageTypeTags.IS_DROWNING))
/*  857 */       return !world.getGameRules().getBoolean(GameRules.DROWNING_DAMAGE); 
/*  858 */     if (source.isIn(DamageTypeTags.IS_FALL))
/*  859 */       return !world.getGameRules().getBoolean(GameRules.FALL_DAMAGE); 
/*  860 */     if (source.isIn(DamageTypeTags.IS_FIRE)) {
/*  861 */       return !world.getGameRules().getBoolean(GameRules.FIRE_DAMAGE);
/*      */     }
/*  863 */     return source.isIn(DamageTypeTags.IS_FREEZING) ? (!world.getGameRules().getBoolean(GameRules.FREEZE_DAMAGE)) : false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/*  869 */     if (isInvulnerableTo(world, source))
/*  870 */       return false; 
/*  871 */     if (this.abilities.invulnerable && !source.isIn(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
/*  872 */       return false;
/*      */     }
/*  874 */     this.despawnCounter = 0;
/*  875 */     if (isDead()) {
/*  876 */       return false;
/*      */     }
/*  878 */     dropShoulderEntities();
/*  879 */     if (source.isScaledWithDifficulty()) {
/*  880 */       if (world.getDifficulty() == Difficulty.PEACEFUL) {
/*  881 */         amount = 0.0F;
/*      */       }
/*      */       
/*  884 */       if (world.getDifficulty() == Difficulty.EASY) {
/*  885 */         amount = Math.min(amount / 2.0F + 1.0F, amount);
/*      */       }
/*      */       
/*  888 */       if (world.getDifficulty() == Difficulty.HARD) {
/*  889 */         amount = amount * 3.0F / 2.0F;
/*      */       }
/*      */     } 
/*      */     
/*  893 */     return (amount == 0.0F) ? false : super.damage(world, source, amount);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void takeShieldHit(ServerWorld world, LivingEntity attacker) {
/*  900 */     super.takeShieldHit(world, attacker);
/*  901 */     ItemStack itemStack = getBlockingItem();
/*  902 */     BlocksAttacksComponent blocksAttacksComponent = (itemStack != null) ? (BlocksAttacksComponent)itemStack.get(DataComponentTypes.BLOCKS_ATTACKS) : null;
/*  903 */     float f = attacker.getWeaponDisableBlockingForSeconds();
/*  904 */     if (f > 0.0F && blocksAttacksComponent != null) {
/*  905 */       blocksAttacksComponent.applyShieldCooldown(world, this, f, itemStack);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean canTakeDamage() {
/*  911 */     return (!(getAbilities()).invulnerable && super.canTakeDamage());
/*      */   }
/*      */   
/*      */   public boolean shouldDamagePlayer(PlayerEntity player) {
/*  915 */     Team team1 = getScoreboardTeam();
/*  916 */     Team team2 = player.getScoreboardTeam();
/*  917 */     if (team1 == null) {
/*  918 */       return true;
/*      */     }
/*  920 */     return !team1.isEqual((AbstractTeam)team2) ? true : team1.isFriendlyFireAllowed();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected void damageArmor(DamageSource source, float amount) {
/*  926 */     damageEquipment(source, amount, new EquipmentSlot[] { EquipmentSlot.FEET, EquipmentSlot.LEGS, EquipmentSlot.CHEST, EquipmentSlot.HEAD });
/*      */   }
/*      */ 
/*      */   
/*      */   protected void damageHelmet(DamageSource source, float amount) {
/*  931 */     damageEquipment(source, amount, new EquipmentSlot[] { EquipmentSlot.HEAD });
/*      */   }
/*      */ 
/*      */   
/*      */   protected void applyDamage(ServerWorld world, DamageSource source, float amount) {
/*  936 */     if (isInvulnerableTo(world, source))
/*  937 */       return;  amount = applyArmorToDamage(source, amount);
/*  938 */     amount = modifyAppliedDamage(source, amount);
/*      */     
/*  940 */     float f = amount; amount = Math.max(amount - getAbsorptionAmount(), 0.0F); setAbsorptionAmount(getAbsorptionAmount() - f - amount);
/*  941 */     float g = f - amount;
/*  942 */     if (g > 0.0F && g < 3.4028235E37F) {
/*  943 */       increaseStat(Stats.DAMAGE_ABSORBED, Math.round(g * 10.0F));
/*      */     }
/*      */     
/*  946 */     if (amount == 0.0F)
/*  947 */       return;  addExhaustion(source.getExhaustion());
/*  948 */     getDamageTracker().onDamage(source, amount);
/*  949 */     setHealth(getHealth() - amount);
/*  950 */     if (amount < 3.4028235E37F) {
/*  951 */       increaseStat(Stats.DAMAGE_TAKEN, Math.round(amount * 10.0F));
/*      */     }
/*      */     
/*  954 */     emitGameEvent((RegistryEntry)GameEvent.ENTITY_DAMAGE);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean shouldFilterText() {
/*  960 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public void openEditSignScreen(SignBlockEntity sign, boolean front) {}
/*      */ 
/*      */   
/*      */   public void openCommandBlockMinecartScreen(CommandBlockExecutor commandBlockExecutor) {}
/*      */ 
/*      */   
/*      */   public void openCommandBlockScreen(CommandBlockBlockEntity commandBlock) {}
/*      */ 
/*      */   
/*      */   public void openStructureBlockScreen(StructureBlockBlockEntity structureBlock) {}
/*      */ 
/*      */   
/*      */   public void openTestBlockScreen(TestBlockEntity testBlock) {}
/*      */ 
/*      */   
/*      */   public void openTestInstanceBlockScreen(TestInstanceBlockEntity testInstanceBlock) {}
/*      */ 
/*      */   
/*      */   public void openJigsawScreen(JigsawBlockEntity jigsaw) {}
/*      */ 
/*      */   
/*      */   public void openHorseInventory(AbstractHorseEntity horse, Inventory inventory) {}
/*      */   
/*      */   public OptionalInt openHandledScreen(@Nullable NamedScreenHandlerFactory factory) {
/*  988 */     return OptionalInt.empty();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void openDialog(RegistryEntry<Dialog> dialog) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void sendTradeOffers(int syncId, TradeOfferList offers, int levelProgress, int experience, boolean leveled, boolean refreshable) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void useBook(ItemStack book, Hand hand) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public ActionResult interact(Entity entity, Hand hand) {
/* 1019 */     if (isSpectator()) {
/* 1020 */       if (entity instanceof NamedScreenHandlerFactory) {
/* 1021 */         openHandledScreen((NamedScreenHandlerFactory)entity);
/*      */       }
/*      */       
/* 1024 */       return (ActionResult)ActionResult.PASS;
/*      */     } 
/* 1026 */     ItemStack itemStack = getStackInHand(hand);
/* 1027 */     ItemStack itemStack2 = itemStack.copy();
/* 1028 */     ActionResult actionResult = entity.interact(this, hand);
/* 1029 */     if (actionResult.isAccepted()) {
/* 1030 */       if (isInCreativeMode() && itemStack == getStackInHand(hand) && itemStack.getCount() < itemStack2.getCount()) {
/* 1031 */         itemStack.setCount(itemStack2.getCount());
/*      */       }
/*      */       
/* 1034 */       return actionResult;
/*      */     } 
/* 1036 */     if (!itemStack.isEmpty() && entity instanceof LivingEntity) {
/* 1037 */       if (isInCreativeMode()) {
/* 1038 */         itemStack = itemStack2;
/*      */       }
/*      */       
/* 1041 */       ActionResult actionResult2 = itemStack.useOnEntity(this, (LivingEntity)entity, hand);
/* 1042 */       if (actionResult2.isAccepted()) {
/* 1043 */         getWorld().emitGameEvent((RegistryEntry)GameEvent.ENTITY_INTERACT, entity.getPos(), GameEvent.Emitter.of((Entity)this));
/* 1044 */         if (itemStack.isEmpty() && !isInCreativeMode()) {
/* 1045 */           setStackInHand(hand, ItemStack.EMPTY);
/*      */         }
/*      */         
/* 1048 */         return actionResult2;
/*      */       } 
/*      */     } 
/*      */     
/* 1052 */     return (ActionResult)ActionResult.PASS;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void dismountVehicle() {
/* 1059 */     super.dismountVehicle();
/* 1060 */     this.ridingCooldown = 0;
/*      */   }
/*      */ 
/*      */   
/*      */   protected boolean isImmobile() {
/* 1065 */     return (super.isImmobile() || isSleeping());
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean shouldSwimInFluids() {
/* 1070 */     return !this.abilities.flying;
/*      */   }
/*      */ 
/*      */   
/*      */   protected Vec3d adjustMovementForSneaking(Vec3d movement, MovementType type) {
/* 1075 */     float f = getStepHeight();
/* 1076 */     if (this.abilities.flying || movement.y > 0.0D || (type != MovementType.SELF && type != MovementType.PLAYER) || !clipAtLedge() || !method_30263(f))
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
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1117 */       return movement; }  double d = movement.x; double e = movement.z; double g = 0.05D; double h = Math.signum(d) * 0.05D; double i; for (i = Math.signum(e) * 0.05D; d != 0.0D && isSpaceAroundPlayerEmpty(d, 0.0D, f); d -= h) { if (Math.abs(d) <= 0.05D) { d = 0.0D; break; }  }  while (e != 0.0D && isSpaceAroundPlayerEmpty(0.0D, e, f)) { if (Math.abs(e) <= 0.05D) { e = 0.0D; break; }  e -= i; }
/*      */      while (d != 0.0D && e != 0.0D && isSpaceAroundPlayerEmpty(d, e, f)) { if (Math.abs(d) <= 0.05D) { d = 0.0D; }
/*      */       else { d -= h; }
/*      */        if (Math.abs(e) <= 0.05D) { e = 0.0D; continue; }
/*      */        e -= i; }
/* 1122 */      return new Vec3d(d, movement.y, e); } private boolean method_30263(float f) { return (isOnGround() || (this.fallDistance < f && !isSpaceAroundPlayerEmpty(0.0D, 0.0D, f - this.fallDistance))); }
/*      */ 
/*      */   
/*      */   private boolean isSpaceAroundPlayerEmpty(double offsetX, double offsetZ, double d) {
/* 1126 */     Box box = getBoundingBox();
/* 1127 */     return getWorld().isSpaceEmpty((Entity)this, new Box(box.minX + 1.0E-7D + offsetX, box.minY - d - 1.0E-7D, box.minZ + 1.0E-7D + offsetZ, box.maxX - 1.0E-7D + offsetX, box.minY, box.maxZ - 1.0E-7D + offsetZ));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void attack(Entity target) {
/* 1135 */     if (!target.isAttackable())
/* 1136 */       return;  if (target.handleAttack((Entity)this))
/* 1137 */       return;  float f = isUsingRiptide() ? this.riptideAttackDamage : (float)getAttributeValue(EntityAttributes.ATTACK_DAMAGE);
/* 1138 */     ItemStack itemStack = getWeaponStack();
/* 1139 */     DamageSource damageSource = Optional.<DamageSource>ofNullable(itemStack.getItem().getDamageSource(this)).orElse(getDamageSources().playerAttack(this));
/* 1140 */     float g = getDamageAgainst(target, f, damageSource) - f;
/* 1141 */     float h = getAttackCooldownProgress(0.5F);
/* 1142 */     f *= 0.2F + h * h * 0.8F;
/* 1143 */     g *= h;
/* 1144 */     resetLastAttackedTicks();
/* 1145 */     if (target.getType().isIn(EntityTypeTags.REDIRECTABLE_PROJECTILE) && target instanceof ProjectileEntity) {
/* 1146 */       ProjectileEntity projectileEntity = (ProjectileEntity)target; if (projectileEntity
/* 1147 */         .deflect(ProjectileDeflection.REDIRECTED, (Entity)this, (Entity)this, true)) {
/* 1148 */         getWorld().playSound(null, getX(), getY(), getZ(), SoundEvents.ENTITY_PLAYER_ATTACK_NODAMAGE, getSoundCategory()); return;
/*      */       } 
/* 1150 */     }  if (f > 0.0F || g > 0.0F) {
/* 1151 */       boolean bl2, bl = (h > 0.9F);
/*      */       
/* 1153 */       if (isSprinting() && bl) {
/* 1154 */         getWorld().playSound(null, getX(), getY(), getZ(), SoundEvents.ENTITY_PLAYER_ATTACK_KNOCKBACK, getSoundCategory(), 1.0F, 1.0F);
/* 1155 */         bl2 = true;
/*      */       } else {
/* 1157 */         bl2 = false;
/*      */       } 
/*      */       
/* 1160 */       f += itemStack.getItem().getBonusAttackDamage(target, f, damageSource);
/* 1161 */       boolean bl3 = (bl && this.fallDistance > 0.0D && !isOnGround() && !isClimbing() && !isTouchingWater() && !hasStatusEffect(StatusEffects.BLINDNESS) && !hasVehicle() && target instanceof LivingEntity && !isSprinting());
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 1170 */       if (bl3) {
/* 1171 */         f *= 1.5F;
/*      */       }
/*      */       
/* 1174 */       float i = f + g;
/* 1175 */       boolean bl4 = false;
/* 1176 */       if (bl && !bl3 && !bl2 && isOnGround()) {
/* 1177 */         double d = getMovement().horizontalLengthSquared();
/* 1178 */         double e = getMovementSpeed() * 2.5D;
/* 1179 */         if (d < MathHelper.square(e) && getStackInHand(Hand.MAIN_HAND).isIn(ItemTags.SWORDS)) {
/* 1180 */           bl4 = true;
/*      */         }
/*      */       } 
/*      */       
/* 1184 */       float j = 0.0F;
/* 1185 */       if (target instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)target;
/* 1186 */         j = livingEntity.getHealth(); }
/*      */ 
/*      */       
/* 1189 */       Vec3d vec3d = target.getVelocity();
/* 1190 */       boolean bl5 = target.sidedDamage(damageSource, i);
/* 1191 */       if (bl5) {
/* 1192 */         EnderDragonEntity enderDragonEntity; float k = getAttackKnockbackAgainst(target, damageSource) + (bl2 ? 1.0F : 0.0F);
/* 1193 */         if (k > 0.0F) {
/* 1194 */           if (target instanceof LivingEntity) { LivingEntity livingEntity2 = (LivingEntity)target;
/* 1195 */             livingEntity2.takeKnockback((k * 0.5F), MathHelper.sin(getYaw() * 0.017453292F), -MathHelper.cos(getYaw() * 0.017453292F)); }
/*      */           
/*      */           else
/*      */           
/* 1199 */           { target.addVelocity((-MathHelper.sin(getYaw() * 0.017453292F) * k * 0.5F), 0.1D, (MathHelper.cos(getYaw() * 0.017453292F) * k * 0.5F)); }
/*      */ 
/*      */ 
/*      */ 
/*      */           
/* 1204 */           setVelocity(getVelocity().multiply(0.6D, 1.0D, 0.6D));
/* 1205 */           setSprinting(false);
/*      */         } 
/*      */         
/* 1208 */         if (bl4) {
/* 1209 */           float l = 1.0F + (float)getAttributeValue(EntityAttributes.SWEEPING_DAMAGE_RATIO) * f;
/*      */           
/* 1211 */           List<LivingEntity> list = getWorld().getNonSpectatingEntities(LivingEntity.class, target.getBoundingBox().expand(1.0D, 0.25D, 1.0D)); for (LivingEntity livingEntity3 : list) {
/* 1212 */             if (livingEntity3 == this || livingEntity3 == target || isTeammate((Entity)livingEntity3)) {
/*      */               continue;
/*      */             }
/* 1215 */             if (livingEntity3 instanceof ArmorStandEntity) { ArmorStandEntity armorStandEntity = (ArmorStandEntity)livingEntity3; if (armorStandEntity.isMarker())
/* 1216 */                 continue;  }  if (squaredDistanceTo((Entity)livingEntity3) < 9.0D) {
/* 1217 */               float m = getDamageAgainst((Entity)livingEntity3, l, damageSource) * h;
/* 1218 */               World world1 = getWorld(); if (world1 instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world1; if (livingEntity3.damage(serverWorld, damageSource, m)) {
/* 1219 */                   livingEntity3.takeKnockback(0.4000000059604645D, MathHelper.sin(getYaw() * 0.017453292F), -MathHelper.cos(getYaw() * 0.017453292F));
/*      */ 
/*      */                   
/* 1222 */                   EnchantmentHelper.onTargetDamaged(serverWorld, (Entity)livingEntity3, damageSource);
/*      */                 }  }
/*      */             
/*      */             } 
/*      */           } 
/* 1227 */           getWorld().playSound(null, getX(), getY(), getZ(), SoundEvents.ENTITY_PLAYER_ATTACK_SWEEP, getSoundCategory(), 1.0F, 1.0F);
/* 1228 */           spawnSweepAttackParticles();
/*      */         } 
/*      */         
/* 1231 */         if (target instanceof ServerPlayerEntity && target.velocityModified) {
/* 1232 */           ((ServerPlayerEntity)target).networkHandler.sendPacket((Packet)new EntityVelocityUpdateS2CPacket(target));
/* 1233 */           target.velocityModified = false;
/* 1234 */           target.setVelocity(vec3d);
/*      */         } 
/*      */         
/* 1237 */         if (bl3) {
/* 1238 */           getWorld().playSound(null, getX(), getY(), getZ(), SoundEvents.ENTITY_PLAYER_ATTACK_CRIT, getSoundCategory(), 1.0F, 1.0F);
/* 1239 */           addCritParticles(target);
/*      */         } 
/*      */         
/* 1242 */         if (!bl3 && !bl4) {
/* 1243 */           if (bl) {
/* 1244 */             getWorld().playSound(null, getX(), getY(), getZ(), SoundEvents.ENTITY_PLAYER_ATTACK_STRONG, getSoundCategory(), 1.0F, 1.0F);
/*      */           } else {
/* 1246 */             getWorld().playSound(null, getX(), getY(), getZ(), SoundEvents.ENTITY_PLAYER_ATTACK_WEAK, getSoundCategory(), 1.0F, 1.0F);
/*      */           } 
/*      */         }
/*      */         
/* 1250 */         if (g > 0.0F) {
/* 1251 */           addEnchantedHitParticles(target);
/*      */         }
/*      */         
/* 1254 */         onAttacking(target);
/* 1255 */         Entity entity = target;
/* 1256 */         if (target instanceof EnderDragonPart) {
/* 1257 */           enderDragonEntity = ((EnderDragonPart)target).owner;
/*      */         }
/*      */         
/* 1260 */         boolean bl6 = false;
/* 1261 */         World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld2 = (ServerWorld)world;
/* 1262 */           if (enderDragonEntity instanceof LivingEntity) { LivingEntity livingEntity3 = (LivingEntity)enderDragonEntity;
/* 1263 */             bl6 = itemStack.postHit(livingEntity3, this); }
/*      */ 
/*      */           
/* 1266 */           EnchantmentHelper.onTargetDamaged(serverWorld2, target, damageSource); }
/*      */ 
/*      */         
/* 1269 */         if (!(getWorld()).isClient && !itemStack.isEmpty() && enderDragonEntity instanceof LivingEntity) {
/* 1270 */           if (bl6) {
/* 1271 */             itemStack.postDamageEntity((LivingEntity)enderDragonEntity, this);
/*      */           }
/*      */           
/* 1274 */           if (itemStack.isEmpty()) {
/* 1275 */             if (itemStack == getMainHandStack()) {
/* 1276 */               setStackInHand(Hand.MAIN_HAND, ItemStack.EMPTY);
/*      */             } else {
/* 1278 */               setStackInHand(Hand.OFF_HAND, ItemStack.EMPTY);
/*      */             } 
/*      */           }
/*      */         } 
/*      */         
/* 1283 */         if (target instanceof LivingEntity) {
/* 1284 */           float n = j - ((LivingEntity)target).getHealth();
/* 1285 */           increaseStat(Stats.DAMAGE_DEALT, Math.round(n * 10.0F));
/* 1286 */           if (getWorld() instanceof ServerWorld && n > 2.0F) {
/* 1287 */             int o = (int)(n * 0.5D);
/* 1288 */             ((ServerWorld)getWorld()).spawnParticles((ParticleEffect)ParticleTypes.DAMAGE_INDICATOR, target.getX(), target.getBodyY(0.5D), target.getZ(), o, 0.1D, 0.0D, 0.1D, 0.2D);
/*      */           } 
/*      */         } 
/*      */ 
/*      */         
/* 1293 */         addExhaustion(0.1F);
/*      */       } else {
/* 1295 */         getWorld().playSound(null, getX(), getY(), getZ(), SoundEvents.ENTITY_PLAYER_ATTACK_NODAMAGE, getSoundCategory(), 1.0F, 1.0F);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected float getDamageAgainst(Entity target, float baseDamage, DamageSource damageSource) {
/* 1304 */     return baseDamage;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void attackLivingEntity(LivingEntity target) {
/* 1309 */     attack((Entity)target);
/*      */   }
/*      */ 
/*      */   
/*      */   public void addCritParticles(Entity target) {}
/*      */ 
/*      */   
/*      */   public void addEnchantedHitParticles(Entity target) {}
/*      */   
/*      */   public void spawnSweepAttackParticles() {
/* 1319 */     double d = -MathHelper.sin(getYaw() * 0.017453292F);
/* 1320 */     double e = MathHelper.cos(getYaw() * 0.017453292F);
/* 1321 */     if (getWorld() instanceof ServerWorld) {
/* 1322 */       ((ServerWorld)getWorld()).spawnParticles((ParticleEffect)ParticleTypes.SWEEP_ATTACK, getX() + d, getBodyY(0.5D), getZ() + e, 0, d, 0.0D, e, 0.0D);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void requestRespawn() {}
/*      */ 
/*      */   
/*      */   public void remove(Entity.RemovalReason reason) {
/* 1331 */     super.remove(reason);
/* 1332 */     this.playerScreenHandler.onClosed(this);
/* 1333 */     if (this.currentScreenHandler != null && shouldCloseHandledScreenOnRespawn()) {
/* 1334 */       onHandledScreenClosed();
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isControlledByPlayer() {
/* 1340 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   protected boolean isControlledByMainPlayer() {
/* 1345 */     return isMainPlayer();
/*      */   }
/*      */   
/*      */   public boolean isMainPlayer() {
/* 1349 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean canMoveVoluntarily() {
/* 1354 */     return (!(getWorld()).isClient || isMainPlayer());
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean canActVoluntarily() {
/* 1359 */     return (!(getWorld()).isClient || isMainPlayer());
/*      */   }
/*      */   
/*      */   public GameProfile getGameProfile() {
/* 1363 */     return this.gameProfile;
/*      */   }
/*      */   
/*      */   public PlayerInventory getInventory() {
/* 1367 */     return this.inventory;
/*      */   }
/*      */   
/*      */   public PlayerAbilities getAbilities() {
/* 1371 */     return this.abilities;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isInCreativeMode() {
/* 1376 */     return this.abilities.creativeMode;
/*      */   }
/*      */   
/*      */   public boolean shouldSkipBlockDrops() {
/* 1380 */     return this.abilities.creativeMode;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void onPickupSlotClick(ItemStack cursorStack, ItemStack slotStack, ClickType clickType) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean shouldCloseHandledScreenOnRespawn() {
/* 1397 */     return (this.currentScreenHandler != this.playerScreenHandler);
/*      */   }
/*      */   
/*      */   public boolean canDropItems() {
/* 1401 */     return true;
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
/*      */   public Either<SleepFailureReason, Unit> trySleep(BlockPos pos) {
/* 1414 */     sleep(pos);
/* 1415 */     this.sleepTimer = 0;
/* 1416 */     return Either.right(Unit.INSTANCE);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void wakeUp(boolean skipSleepTimer, boolean updateSleepingPlayers) {
/* 1426 */     super.wakeUp();
/* 1427 */     if (getWorld() instanceof ServerWorld && updateSleepingPlayers) {
/* 1428 */       ((ServerWorld)getWorld()).updateSleepingPlayers();
/*      */     }
/*      */     
/* 1431 */     this.sleepTimer = skipSleepTimer ? 0 : 100;
/*      */   }
/*      */ 
/*      */   
/*      */   public void wakeUp() {
/* 1436 */     wakeUp(true, true);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean canResetTimeBySleeping() {
/* 1444 */     return (isSleeping() && this.sleepTimer >= 100);
/*      */   }
/*      */   
/*      */   public int getSleepTimer() {
/* 1448 */     return this.sleepTimer;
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
/*      */   public void sendMessage(Text message, boolean overlay) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void incrementStat(Identifier stat) {
/* 1471 */     incrementStat(Stats.CUSTOM.getOrCreateStat(stat));
/*      */   }
/*      */   
/*      */   public void increaseStat(Identifier stat, int amount) {
/* 1475 */     increaseStat(Stats.CUSTOM.getOrCreateStat(stat), amount);
/*      */   }
/*      */   
/*      */   public void incrementStat(Stat<?> stat) {
/* 1479 */     increaseStat(stat, 1);
/*      */   }
/*      */ 
/*      */   
/*      */   public void increaseStat(Stat<?> stat, int amount) {}
/*      */ 
/*      */   
/*      */   public void resetStat(Stat<?> stat) {}
/*      */   
/*      */   public int unlockRecipes(Collection<RecipeEntry<?>> recipes) {
/* 1489 */     return 0;
/*      */   }
/*      */ 
/*      */   
/*      */   public void onRecipeCrafted(RecipeEntry<?> recipe, List<ItemStack> ingredients) {}
/*      */ 
/*      */   
/*      */   public void unlockRecipes(List<RegistryKey<Recipe<?>>> recipes) {}
/*      */   
/*      */   public int lockRecipes(Collection<RecipeEntry<?>> recipes) {
/* 1499 */     return 0;
/*      */   }
/*      */ 
/*      */   
/*      */   public void travel(Vec3d movementInput) {
/* 1504 */     if (hasVehicle()) {
/* 1505 */       super.travel(movementInput); return;
/*      */     } 
/* 1507 */     if (isSwimming()) {
/* 1508 */       double d = (getRotationVector()).y;
/* 1509 */       double e = (d < -0.2D) ? 0.085D : 0.06D;
/* 1510 */       if (d <= 0.0D || this.jumping || !getWorld().getFluidState(BlockPos.ofFloored(getX(), getY() + 1.0D - 0.1D, getZ())).isEmpty()) {
/* 1511 */         Vec3d vec3d = getVelocity();
/* 1512 */         setVelocity(vec3d.add(0.0D, (d - vec3d.y) * e, 0.0D));
/*      */       } 
/*      */     } 
/*      */     
/* 1516 */     if ((getAbilities()).flying) {
/* 1517 */       double d = (getVelocity()).y;
/* 1518 */       super.travel(movementInput);
/* 1519 */       setVelocity(getVelocity().withAxis(Direction.Axis.Y, d * 0.6D));
/*      */     } else {
/* 1521 */       super.travel(movementInput);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean canGlide() {
/* 1528 */     return (!this.abilities.flying && super.canGlide());
/*      */   }
/*      */ 
/*      */   
/*      */   public void updateSwimming() {
/* 1533 */     if (this.abilities.flying) {
/* 1534 */       setSwimming(false);
/*      */     } else {
/* 1536 */       super.updateSwimming();
/*      */     } 
/*      */   }
/*      */   
/*      */   protected boolean doesNotSuffocate(BlockPos pos) {
/* 1541 */     return !getWorld().getBlockState(pos).shouldSuffocate((BlockView)getWorld(), pos);
/*      */   }
/*      */ 
/*      */   
/*      */   public float getMovementSpeed() {
/* 1546 */     return (float)getAttributeValue(EntityAttributes.MOVEMENT_SPEED);
/*      */   }
/*      */   
/*      */   public boolean handleFallDamage(double fallDistance, float damagePerDistance, DamageSource damageSource) {
/*      */     double d;
/* 1551 */     if (this.abilities.allowFlying) {
/* 1552 */       return false;
/*      */     }
/* 1554 */     if (fallDistance >= 2.0D) {
/* 1555 */       increaseStat(Stats.FALL_ONE_CM, (int)Math.round(fallDistance * 100.0D));
/*      */     }
/*      */     
/* 1558 */     boolean bl = (this.currentExplosionImpactPos != null && this.ignoreFallDamageFromCurrentExplosion);
/*      */     
/* 1560 */     if (bl) {
/* 1561 */       d = Math.min(fallDistance, this.currentExplosionImpactPos.y - getY());
/* 1562 */       boolean bl2 = (d <= 0.0D);
/* 1563 */       if (bl2) {
/* 1564 */         clearCurrentExplosion();
/*      */       } else {
/* 1566 */         tryClearCurrentExplosion();
/*      */       } 
/*      */     } else {
/* 1569 */       d = fallDistance;
/*      */     } 
/*      */     
/* 1572 */     if (d > 0.0D && super.handleFallDamage(d, damagePerDistance, damageSource)) {
/* 1573 */       clearCurrentExplosion();
/* 1574 */       return true;
/*      */     } 
/* 1576 */     handleFallDamageForPassengers(fallDistance, damagePerDistance, damageSource);
/* 1577 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean checkGliding() {
/* 1583 */     if (!isGliding() && canGlide() && !isTouchingWater()) {
/* 1584 */       startGliding();
/* 1585 */       return true;
/*      */     } 
/* 1587 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public void startGliding() {
/* 1592 */     setFlag(7, true);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void onSwimmingStart() {
/* 1597 */     if (!isSpectator()) {
/* 1598 */       super.onSwimmingStart();
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   protected void playStepSound(BlockPos pos, BlockState state) {
/* 1604 */     if (isTouchingWater()) {
/* 1605 */       playSwimSound();
/* 1606 */       playSecondaryStepSound(state);
/*      */     } else {
/* 1608 */       BlockPos blockPos = getStepSoundPos(pos);
/* 1609 */       if (!pos.equals(blockPos)) {
/* 1610 */         BlockState blockState = getWorld().getBlockState(blockPos);
/* 1611 */         if (blockState.isIn(BlockTags.COMBINATION_STEP_SOUND_BLOCKS)) {
/* 1612 */           playCombinationStepSounds(blockState, state);
/*      */         } else {
/* 1614 */           super.playStepSound(blockPos, blockState);
/*      */         } 
/*      */       } else {
/* 1617 */         super.playStepSound(pos, state);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public LivingEntity.FallSounds getFallSounds() {
/* 1624 */     return new LivingEntity.FallSounds(SoundEvents.ENTITY_PLAYER_SMALL_FALL, SoundEvents.ENTITY_PLAYER_BIG_FALL);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean onKilledOther(ServerWorld world, LivingEntity other) {
/* 1629 */     incrementStat(Stats.KILLED.getOrCreateStat(other.getType()));
/* 1630 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public void slowMovement(BlockState state, Vec3d multiplier) {
/* 1635 */     if (!this.abilities.flying) {
/* 1636 */       super.slowMovement(state, multiplier);
/*      */     }
/*      */     
/* 1639 */     tryClearCurrentExplosion();
/*      */   }
/*      */   
/*      */   public void addExperience(int experience) {
/* 1643 */     addScore(experience);
/* 1644 */     this.experienceProgress += experience / getNextLevelExperience();
/* 1645 */     this.totalExperience = MathHelper.clamp(this.totalExperience + experience, 0, 2147483647);
/*      */     
/* 1647 */     while (this.experienceProgress < 0.0F) {
/* 1648 */       float f = this.experienceProgress * getNextLevelExperience();
/* 1649 */       if (this.experienceLevel > 0) {
/* 1650 */         addExperienceLevels(-1);
/* 1651 */         this.experienceProgress = 1.0F + f / getNextLevelExperience(); continue;
/*      */       } 
/* 1653 */       addExperienceLevels(-1);
/* 1654 */       this.experienceProgress = 0.0F;
/*      */     } 
/*      */ 
/*      */     
/* 1658 */     while (this.experienceProgress >= 1.0F) {
/* 1659 */       this.experienceProgress = (this.experienceProgress - 1.0F) * getNextLevelExperience();
/* 1660 */       addExperienceLevels(1);
/* 1661 */       this.experienceProgress /= getNextLevelExperience();
/*      */     } 
/*      */   }
/*      */   
/*      */   public int getEnchantingTableSeed() {
/* 1666 */     return this.enchantingTableSeed;
/*      */   }
/*      */   
/*      */   public void applyEnchantmentCosts(ItemStack enchantedItem, int experienceLevels) {
/* 1670 */     this.experienceLevel -= experienceLevels;
/* 1671 */     if (this.experienceLevel < 0) {
/* 1672 */       this.experienceLevel = 0;
/* 1673 */       this.experienceProgress = 0.0F;
/* 1674 */       this.totalExperience = 0;
/*      */     } 
/*      */     
/* 1677 */     this.enchantingTableSeed = this.random.nextInt();
/*      */   }
/*      */   
/*      */   public void addExperienceLevels(int levels) {
/* 1681 */     this.experienceLevel = IntMath.saturatedAdd(this.experienceLevel, levels);
/* 1682 */     if (this.experienceLevel < 0) {
/* 1683 */       this.experienceLevel = 0;
/* 1684 */       this.experienceProgress = 0.0F;
/* 1685 */       this.totalExperience = 0;
/*      */     } 
/*      */     
/* 1688 */     if (levels > 0 && this.experienceLevel % 5 == 0 && this.lastPlayedLevelUpSoundTime < this.age - 100.0F) {
/* 1689 */       float f = (this.experienceLevel > 30) ? 1.0F : (this.experienceLevel / 30.0F);
/* 1690 */       getWorld().playSound(null, getX(), getY(), getZ(), SoundEvents.ENTITY_PLAYER_LEVELUP, getSoundCategory(), f * 0.75F, 1.0F);
/* 1691 */       this.lastPlayedLevelUpSoundTime = this.age;
/*      */     } 
/*      */   }
/*      */   
/*      */   public int getNextLevelExperience() {
/* 1696 */     if (this.experienceLevel >= 30) {
/* 1697 */       return 112 + (this.experienceLevel - 30) * 9;
/*      */     }
/* 1699 */     return (this.experienceLevel >= 15) ? (37 + (this.experienceLevel - 15) * 5) : (7 + this.experienceLevel * 2);
/*      */   }
/*      */ 
/*      */   
/*      */   public void addExhaustion(float exhaustion) {
/* 1704 */     if (this.abilities.invulnerable)
/* 1705 */       return;  if (!(getWorld()).isClient) {
/* 1706 */       this.hungerManager.addExhaustion(exhaustion);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public Optional<SculkShriekerWarningManager> getSculkShriekerWarningManager() {
/* 1712 */     return Optional.empty();
/*      */   }
/*      */   
/*      */   public HungerManager getHungerManager() {
/* 1716 */     return this.hungerManager;
/*      */   }
/*      */   
/*      */   public boolean canConsume(boolean ignoreHunger) {
/* 1720 */     return (this.abilities.invulnerable || ignoreHunger || this.hungerManager.isNotFull());
/*      */   }
/*      */   
/*      */   public boolean canFoodHeal() {
/* 1724 */     return (getHealth() > 0.0F && getHealth() < getMaxHealth());
/*      */   }
/*      */   
/*      */   public boolean canModifyBlocks() {
/* 1728 */     return this.abilities.allowModifyWorld;
/*      */   }
/*      */   
/*      */   public boolean canPlaceOn(BlockPos pos, Direction facing, ItemStack stack) {
/* 1732 */     if (this.abilities.allowModifyWorld) {
/* 1733 */       return true;
/*      */     }
/* 1735 */     BlockPos blockPos = pos.offset(facing.getOpposite());
/* 1736 */     CachedBlockPosition cachedBlockPosition = new CachedBlockPosition((WorldView)getWorld(), blockPos, false);
/* 1737 */     return stack.canPlaceOn(cachedBlockPosition);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected int getExperienceToDrop(ServerWorld world) {
/* 1743 */     return (world.getGameRules().getBoolean(GameRules.KEEP_INVENTORY) || isSpectator()) ? 0 : Math.min(this.experienceLevel * 7, 100);
/*      */   }
/*      */ 
/*      */   
/*      */   protected boolean shouldAlwaysDropExperience() {
/* 1748 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean shouldRenderName() {
/* 1753 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   protected Entity.MoveEffect getMoveEffect() {
/* 1758 */     return (!this.abilities.flying && (!isOnGround() || !isSneaky())) ? Entity.MoveEffect.ALL : Entity.MoveEffect.NONE;
/*      */   }
/*      */ 
/*      */   
/*      */   public void sendAbilitiesUpdate() {}
/*      */ 
/*      */   
/*      */   public Text getName() {
/* 1766 */     return (Text)Text.literal(this.gameProfile.getName());
/*      */   }
/*      */   
/*      */   public EnderChestInventory getEnderChestInventory() {
/* 1770 */     return this.enderChestInventory;
/*      */   }
/*      */ 
/*      */   
/*      */   protected boolean isArmorSlot(EquipmentSlot slot) {
/* 1775 */     return (slot.getType() == EquipmentSlot.Type.HUMANOID_ARMOR);
/*      */   }
/*      */   
/*      */   public boolean giveItemStack(ItemStack stack) {
/* 1779 */     return this.inventory.insertStack(stack);
/*      */   }
/*      */   
/*      */   public boolean addShoulderEntity(NbtCompound entityNbt) {
/* 1783 */     if (hasVehicle() || !isOnGround() || isTouchingWater() || this.inPowderSnow)
/* 1784 */       return false; 
/* 1785 */     if (getShoulderEntityLeft().isEmpty()) {
/* 1786 */       setShoulderEntityLeft(entityNbt);
/* 1787 */       this.shoulderEntityAddedTime = getWorld().getTime();
/* 1788 */       return true;
/* 1789 */     }  if (getShoulderEntityRight().isEmpty()) {
/* 1790 */       setShoulderEntityRight(entityNbt);
/* 1791 */       this.shoulderEntityAddedTime = getWorld().getTime();
/* 1792 */       return true;
/*      */     } 
/* 1794 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void dropShoulderEntities() {
/* 1799 */     if (this.shoulderEntityAddedTime + 20L < getWorld().getTime()) {
/* 1800 */       dropShoulderEntity(getShoulderEntityLeft());
/* 1801 */       setShoulderEntityLeft(new NbtCompound());
/* 1802 */       dropShoulderEntity(getShoulderEntityRight());
/* 1803 */       setShoulderEntityRight(new NbtCompound());
/*      */     } 
/*      */   }
/*      */   
/*      */   private void dropShoulderEntity(NbtCompound entityNbt) {
/* 1808 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (!entityNbt.isEmpty()) {
/* 1809 */         ErrorReporter.Logging logging = new ErrorReporter.Logging(getErrorReporterContext(), LOGGER);
/*      */         try {
/* 1811 */           EntityType.getEntityFromData(NbtReadView.create(logging.makeChild(() -> ".shoulder"), (RegistryWrapper.WrapperLookup)serverWorld.getRegistryManager(), entityNbt), (World)serverWorld, SpawnReason.LOAD)
/*      */             
/* 1813 */             .ifPresent(entity -> { if (entity instanceof TameableEntity) { TameableEntity tameableEntity = (TameableEntity)entity; tameableEntity.setOwner(this); }  entity.setPosition(getX(), getY() + 0.699999988079071D, getZ()); serverWorld.tryLoadEntity(entity); }); logging.close();
/*      */         } catch (Throwable throwable) {
/*      */           try {
/*      */             logging.close();
/*      */           } catch (Throwable throwable1) {
/*      */             throwable.addSuppressed(throwable1);
/*      */           } 
/*      */           throw throwable;
/*      */         } 
/*      */       }  }
/*      */   
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isSpectator() {
/* 1830 */     return (getGameMode() == GameMode.SPECTATOR);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean canBeHitByProjectile() {
/* 1835 */     return (!isSpectator() && super.canBeHitByProjectile());
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isSwimming() {
/* 1840 */     return (!this.abilities.flying && !isSpectator() && super.isSwimming());
/*      */   }
/*      */   
/*      */   public boolean isCreative() {
/* 1844 */     return (getGameMode() == GameMode.CREATIVE);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isPushedByFluids() {
/* 1849 */     return !this.abilities.flying;
/*      */   }
/*      */   
/*      */   public Scoreboard getScoreboard() {
/* 1853 */     return getWorld().getScoreboard();
/*      */   }
/*      */ 
/*      */   
/*      */   public Text getDisplayName() {
/* 1858 */     MutableText mutableText = Team.decorateName((AbstractTeam)getScoreboardTeam(), getName());
/* 1859 */     return (Text)addTellClickEvent(mutableText);
/*      */   }
/*      */   
/*      */   private MutableText addTellClickEvent(MutableText component) {
/* 1863 */     String string = getGameProfile().getName();
/*      */     
/* 1865 */     return component.styled(style -> style.withClickEvent((ClickEvent)new ClickEvent.SuggestCommand("/tell " + string + " ")).withHoverEvent(getHoverEvent()).withInsertion(string));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String getNameForScoreboard() {
/* 1871 */     return getGameProfile().getName();
/*      */   }
/*      */ 
/*      */   
/*      */   protected void setAbsorptionAmountUnclamped(float absorptionAmount) {
/* 1876 */     getDataTracker().set(ABSORPTION_AMOUNT, Float.valueOf(absorptionAmount));
/*      */   }
/*      */ 
/*      */   
/*      */   public float getAbsorptionAmount() {
/* 1881 */     return ((Float)getDataTracker().get(ABSORPTION_AMOUNT)).floatValue();
/*      */   }
/*      */   
/*      */   public boolean isPartVisible(PlayerModelPart modelPart) {
/* 1885 */     return ((((Byte)getDataTracker().get(PLAYER_MODEL_PARTS)).byteValue() & modelPart.getBitFlag()) == modelPart.getBitFlag());
/*      */   }
/*      */ 
/*      */   
/*      */   public StackReference getStackReference(int mappedIndex) {
/* 1890 */     if (mappedIndex == 499) {
/* 1891 */       return new StackReference(this)
/*      */         {
/*      */           public ItemStack get() {
/* 1894 */             return this.field_49736.currentScreenHandler.getCursorStack();
/*      */           }
/*      */ 
/*      */           
/*      */           public boolean set(ItemStack stack) {
/* 1899 */             this.field_49736.currentScreenHandler.setCursorStack(stack);
/* 1900 */             return true;
/*      */           }
/*      */         };
/*      */     }
/* 1904 */     int i = mappedIndex - 500;
/* 1905 */     if (i >= 0 && i < 4)
/* 1906 */       return new StackReference(this, i)
/*      */         {
/*      */           public ItemStack get() {
/* 1909 */             return this.field_49738.playerScreenHandler.getCraftingInput().getStack(this.field_49737);
/*      */           }
/*      */ 
/*      */           
/*      */           public boolean set(ItemStack stack) {
/* 1914 */             this.field_49738.playerScreenHandler.getCraftingInput().setStack(this.field_49737, stack);
/* 1915 */             this.field_49738.playerScreenHandler.onContentChanged(this.field_49738.inventory);
/* 1916 */             return true;
/*      */           }
/*      */         }; 
/* 1919 */     if (mappedIndex >= 0 && mappedIndex < this.inventory.getMainStacks().size()) {
/* 1920 */       return StackReference.of(this.inventory, mappedIndex);
/*      */     }
/* 1922 */     int j = mappedIndex - 200;
/* 1923 */     return (j >= 0 && j < this.enderChestInventory.size()) ? StackReference.of((Inventory)this.enderChestInventory, j) : super.getStackReference(mappedIndex);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean hasReducedDebugInfo() {
/* 1929 */     return this.reducedDebugInfo;
/*      */   }
/*      */   
/*      */   public void setReducedDebugInfo(boolean reducedDebugInfo) {
/* 1933 */     this.reducedDebugInfo = reducedDebugInfo;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setFireTicks(int fireTicks) {
/* 1938 */     super.setFireTicks(this.abilities.invulnerable ? Math.min(fireTicks, 1) : fireTicks);
/*      */   }
/*      */ 
/*      */   
/*      */   public Arm getMainArm() {
/* 1943 */     return (((Byte)this.dataTracker.get(MAIN_ARM)).byteValue() == 0) ? Arm.LEFT : Arm.RIGHT;
/*      */   }
/*      */   
/*      */   public void setMainArm(Arm arm) {
/* 1947 */     this.dataTracker.set(MAIN_ARM, Byte.valueOf((byte)((arm == Arm.LEFT) ? 0 : 1)));
/*      */   }
/*      */   
/*      */   public NbtCompound getShoulderEntityLeft() {
/* 1951 */     return (NbtCompound)this.dataTracker.get(LEFT_SHOULDER_ENTITY);
/*      */   }
/*      */   
/*      */   protected void setShoulderEntityLeft(NbtCompound entityNbt) {
/* 1955 */     this.dataTracker.set(LEFT_SHOULDER_ENTITY, entityNbt);
/*      */   }
/*      */   
/*      */   public NbtCompound getShoulderEntityRight() {
/* 1959 */     return (NbtCompound)this.dataTracker.get(RIGHT_SHOULDER_ENTITY);
/*      */   }
/*      */   
/*      */   protected void setShoulderEntityRight(NbtCompound entityNbt) {
/* 1963 */     this.dataTracker.set(RIGHT_SHOULDER_ENTITY, entityNbt);
/*      */   }
/*      */   
/*      */   public float getAttackCooldownProgressPerTick() {
/* 1967 */     return (float)(1.0D / getAttributeValue(EntityAttributes.ATTACK_SPEED) * 20.0D);
/*      */   }
/*      */   
/*      */   public float getAttackCooldownProgress(float baseTime) {
/* 1971 */     return MathHelper.clamp((this.lastAttackedTicks + baseTime) / getAttackCooldownProgressPerTick(), 0.0F, 1.0F);
/*      */   }
/*      */   
/*      */   public void resetLastAttackedTicks() {
/* 1975 */     this.lastAttackedTicks = 0;
/*      */   }
/*      */   
/*      */   public ItemCooldownManager getItemCooldownManager() {
/* 1979 */     return this.itemCooldownManager;
/*      */   }
/*      */ 
/*      */   
/*      */   protected float getVelocityMultiplier() {
/* 1984 */     return (this.abilities.flying || isGliding()) ? 1.0F : super.getVelocityMultiplier();
/*      */   }
/*      */ 
/*      */   
/*      */   public float getLuck() {
/* 1989 */     return (float)getAttributeValue(EntityAttributes.LUCK);
/*      */   }
/*      */   
/*      */   public boolean isCreativeLevelTwoOp() {
/* 1993 */     return (this.abilities.creativeMode && getPermissionLevel() >= 2);
/*      */   }
/*      */   
/*      */   public int getPermissionLevel() {
/* 1997 */     return 0;
/*      */   }
/*      */   
/*      */   public boolean hasPermissionLevel(int level) {
/* 2001 */     return (getPermissionLevel() >= level);
/*      */   }
/*      */ 
/*      */   
/*      */   public EntityDimensions getBaseDimensions(EntityPose pose) {
/* 2006 */     return POSE_DIMENSIONS.getOrDefault(pose, STANDING_DIMENSIONS);
/*      */   }
/*      */ 
/*      */   
/*      */   public ImmutableList<EntityPose> getPoses() {
/* 2011 */     return ImmutableList.of(EntityPose.STANDING, EntityPose.CROUCHING, EntityPose.SWIMMING);
/*      */   }
/*      */ 
/*      */   
/*      */   public ItemStack getProjectileType(ItemStack stack) {
/* 2016 */     if (!(stack.getItem() instanceof RangedWeaponItem)) {
/* 2017 */       return ItemStack.EMPTY;
/*      */     }
/* 2019 */     Predicate<ItemStack> predicate = ((RangedWeaponItem)stack.getItem()).getHeldProjectiles();
/* 2020 */     ItemStack itemStack = RangedWeaponItem.getHeldProjectile(this, predicate);
/* 2021 */     if (!itemStack.isEmpty()) {
/* 2022 */       return itemStack;
/*      */     }
/* 2024 */     predicate = ((RangedWeaponItem)stack.getItem()).getProjectiles();
/*      */     
/* 2026 */     for (int i = 0; i < this.inventory.size(); i++) {
/* 2027 */       ItemStack itemStack2 = this.inventory.getStack(i);
/* 2028 */       if (predicate.test(itemStack2)) {
/* 2029 */         return itemStack2;
/*      */       }
/*      */     } 
/*      */     
/* 2033 */     return isInCreativeMode() ? new ItemStack((ItemConvertible)Items.ARROW) : ItemStack.EMPTY;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Vec3d getLeashPos(float tickProgress) {
/* 2040 */     double d = 0.22D * ((getMainArm() == Arm.RIGHT) ? -1.0D : 1.0D);
/* 2041 */     float f = MathHelper.lerp(tickProgress * 0.5F, getPitch(), this.lastPitch) * 0.017453292F;
/* 2042 */     float g = MathHelper.lerp(tickProgress, this.lastBodyYaw, this.bodyYaw) * 0.017453292F;
/* 2043 */     if (isGliding() || isUsingRiptide()) {
/* 2044 */       float k; Vec3d vec3d = getRotationVec(tickProgress);
/* 2045 */       Vec3d vec3d2 = getVelocity();
/* 2046 */       double d1 = vec3d2.horizontalLengthSquared();
/* 2047 */       double h = vec3d.horizontalLengthSquared();
/*      */       
/* 2049 */       if (d1 > 0.0D && h > 0.0D) {
/* 2050 */         double i = (vec3d2.x * vec3d.x + vec3d2.z * vec3d.z) / Math.sqrt(d1 * h);
/* 2051 */         double j = vec3d2.x * vec3d.z - vec3d2.z * vec3d.x;
/* 2052 */         k = (float)(Math.signum(j) * Math.acos(i));
/*      */       } else {
/* 2054 */         k = 0.0F;
/*      */       } 
/*      */       
/* 2057 */       return getLerpedPos(tickProgress).add((new Vec3d(d, -0.11D, 0.85D)).rotateZ(-k).rotateX(-f).rotateY(-g));
/* 2058 */     }  if (isInSwimmingPose()) {
/* 2059 */       return getLerpedPos(tickProgress).add((new Vec3d(d, 0.2D, -0.15D)).rotateX(-f).rotateY(-g));
/*      */     }
/* 2061 */     double l = getBoundingBox().getLengthY() - 1.0D;
/* 2062 */     double e = isInSneakingPose() ? -0.2D : 0.07D;
/* 2063 */     return getLerpedPos(tickProgress).add((new Vec3d(d, l, e)).rotateY(-g));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isPlayer() {
/* 2069 */     return true;
/*      */   }
/*      */   
/*      */   public boolean isUsingSpyglass() {
/* 2073 */     return (isUsingItem() && getActiveItem().isOf(Items.SPYGLASS));
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean shouldSave() {
/* 2078 */     return false;
/*      */   }
/*      */   
/*      */   public Optional<GlobalPos> getLastDeathPos() {
/* 2082 */     return this.lastDeathPos;
/*      */   }
/*      */   
/*      */   public void setLastDeathPos(Optional<GlobalPos> lastDeathPos) {
/* 2086 */     this.lastDeathPos = lastDeathPos;
/*      */   }
/*      */ 
/*      */   
/*      */   public float getDamageTiltYaw() {
/* 2091 */     return this.damageTiltYaw;
/*      */   }
/*      */ 
/*      */   
/*      */   public void animateDamage(float yaw) {
/* 2096 */     super.animateDamage(yaw);
/* 2097 */     this.damageTiltYaw = yaw;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean canSprintAsVehicle() {
/* 2102 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   protected float getOffGroundSpeed() {
/* 2107 */     if (this.abilities.flying && !hasVehicle()) {
/* 2108 */       return isSprinting() ? (this.abilities.getFlySpeed() * 2.0F) : this.abilities.getFlySpeed();
/*      */     }
/* 2110 */     return isSprinting() ? 0.025999999F : 0.02F;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean isLoaded() {
/* 2121 */     return (this.loaded || this.remainingLoadTicks <= 0);
/*      */   }
/*      */   
/*      */   public void tickLoaded() {
/* 2125 */     if (!this.loaded) {
/* 2126 */       this.remainingLoadTicks--;
/*      */     }
/*      */   }
/*      */   
/*      */   public void setLoaded(boolean loaded) {
/* 2131 */     this.loaded = loaded;
/* 2132 */     if (!this.loaded) {
/* 2133 */       this.remainingLoadTicks = 60;
/*      */     }
/*      */   }
/*      */   
/*      */   public double getBlockInteractionRange() {
/* 2138 */     return getAttributeValue(EntityAttributes.BLOCK_INTERACTION_RANGE);
/*      */   }
/*      */   
/*      */   public double getEntityInteractionRange() {
/* 2142 */     return getAttributeValue(EntityAttributes.ENTITY_INTERACTION_RANGE);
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
/*      */   public boolean canInteractWithEntity(Entity entity, double additionalRange) {
/* 2154 */     return entity.isRemoved() ? false : canInteractWithEntityIn(entity.getBoundingBox(), additionalRange);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean canInteractWithEntityIn(Box box, double additionalRange) {
/* 2165 */     double d = getEntityInteractionRange() + additionalRange;
/* 2166 */     return (box.squaredMagnitude(getEyePos()) < d * d);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean canInteractWithBlockAt(BlockPos pos, double additionalRange) {
/* 2176 */     double d = getBlockInteractionRange() + additionalRange; return 
/* 2177 */       ((new Box(pos)).squaredMagnitude(getEyePos()) < d * d);
/*      */   }
/*      */   
/*      */   public void setIgnoreFallDamageFromCurrentExplosion(boolean ignoreFallDamageFromCurrentExplosion) {
/* 2181 */     this.ignoreFallDamageFromCurrentExplosion = ignoreFallDamageFromCurrentExplosion;
/* 2182 */     if (ignoreFallDamageFromCurrentExplosion) {
/* 2183 */       this.currentExplosionResetGraceTime = 40;
/*      */     } else {
/* 2185 */       this.currentExplosionResetGraceTime = 0;
/*      */     } 
/*      */   }
/*      */   
/*      */   public boolean shouldIgnoreFallDamageFromCurrentExplosion() {
/* 2190 */     return this.ignoreFallDamageFromCurrentExplosion;
/*      */   }
/*      */   
/*      */   public void tryClearCurrentExplosion() {
/* 2194 */     if (this.currentExplosionResetGraceTime == 0) {
/* 2195 */       clearCurrentExplosion();
/*      */     }
/*      */   }
/*      */   
/*      */   public void clearCurrentExplosion() {
/* 2200 */     this.currentExplosionResetGraceTime = 0;
/* 2201 */     this.explodedBy = null;
/* 2202 */     this.currentExplosionImpactPos = null;
/* 2203 */     this.ignoreFallDamageFromCurrentExplosion = false;
/*      */   }
/*      */   
/*      */   public boolean shouldRotateWithMinecart() {
/* 2207 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isClimbing() {
/* 2212 */     return this.abilities.flying ? false : super.isClimbing();
/*      */   }
/*      */   
/*      */   public String asString() {
/* 2216 */     return MoreObjects.toStringHelper(this)
/* 2217 */       .add("name", getName().getString())
/* 2218 */       .add("id", getId())
/* 2219 */       .add("pos", getPos())
/* 2220 */       .add("mode", getGameMode())
/* 2221 */       .add("permission", getPermissionLevel())
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/* 2255 */       .toString(); } @Nullable public abstract GameMode getGameMode(); public enum SleepFailureReason { NOT_POSSIBLE_HERE, NOT_POSSIBLE_NOW((String)Text.translatable("block.minecraft.bed.no_sleep")), TOO_FAR_AWAY((String)Text.translatable("block.minecraft.bed.too_far_away")), OBSTRUCTED((String)Text.translatable("block.minecraft.bed.obstructed")), OTHER_PROBLEM, NOT_SAFE((String)Text.translatable("block.minecraft.bed.not_safe")); @Nullable private final Text message; SleepFailureReason() { this.message = null; } SleepFailureReason(Text message) { this.message = message; } @Nullable public Text getMessage() { return this.message; }
/*      */      }
/*      */ 
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\player\PlayerEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */