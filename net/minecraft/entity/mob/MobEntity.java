/*      */ package net.minecraft.entity.mob;
/*      */ 
/*      */ import com.google.common.annotations.VisibleForTesting;
/*      */ import com.google.common.collect.Maps;
/*      */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*      */ import java.util.HashSet;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.Objects;
/*      */ import java.util.Optional;
/*      */ import java.util.Set;
/*      */ import java.util.function.Predicate;
/*      */ import net.minecraft.component.DataComponentTypes;
/*      */ import net.minecraft.component.EnchantmentEffectComponentTypes;
/*      */ import net.minecraft.component.type.AttributeModifiersComponent;
/*      */ import net.minecraft.component.type.ItemEnchantmentsComponent;
/*      */ import net.minecraft.enchantment.Enchantment;
/*      */ import net.minecraft.enchantment.EnchantmentHelper;
/*      */ import net.minecraft.enchantment.provider.EnchantmentProviders;
/*      */ import net.minecraft.entity.Entity;
/*      */ import net.minecraft.entity.EntityData;
/*      */ import net.minecraft.entity.EntityType;
/*      */ import net.minecraft.entity.EquipmentDropChances;
/*      */ import net.minecraft.entity.EquipmentHolder;
/*      */ import net.minecraft.entity.EquipmentSlot;
/*      */ import net.minecraft.entity.EquipmentTable;
/*      */ import net.minecraft.entity.ItemEntity;
/*      */ import net.minecraft.entity.Leashable;
/*      */ import net.minecraft.entity.LivingEntity;
/*      */ import net.minecraft.entity.SpawnReason;
/*      */ import net.minecraft.entity.Targeter;
/*      */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*      */ import net.minecraft.entity.ai.control.BodyControl;
/*      */ import net.minecraft.entity.ai.control.JumpControl;
/*      */ import net.minecraft.entity.ai.control.LookControl;
/*      */ import net.minecraft.entity.ai.control.MoveControl;
/*      */ import net.minecraft.entity.ai.goal.Goal;
/*      */ import net.minecraft.entity.ai.goal.GoalSelector;
/*      */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*      */ import net.minecraft.entity.ai.pathing.MobNavigation;
/*      */ import net.minecraft.entity.ai.pathing.PathNodeType;
/*      */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*      */ import net.minecraft.entity.attribute.EntityAttribute;
/*      */ import net.minecraft.entity.attribute.EntityAttributeInstance;
/*      */ import net.minecraft.entity.attribute.EntityAttributeModifier;
/*      */ import net.minecraft.entity.attribute.EntityAttributes;
/*      */ import net.minecraft.entity.conversion.EntityConversionContext;
/*      */ import net.minecraft.entity.damage.DamageSource;
/*      */ import net.minecraft.entity.data.DataTracker;
/*      */ import net.minecraft.entity.data.TrackedData;
/*      */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*      */ import net.minecraft.entity.player.PlayerEntity;
/*      */ import net.minecraft.fluid.Fluid;
/*      */ import net.minecraft.inventory.Inventory;
/*      */ import net.minecraft.inventory.SingleStackInventory;
/*      */ import net.minecraft.item.Item;
/*      */ import net.minecraft.item.ItemConvertible;
/*      */ import net.minecraft.item.ItemStack;
/*      */ import net.minecraft.item.Items;
/*      */ import net.minecraft.item.RangedWeaponItem;
/*      */ import net.minecraft.item.SpawnEggItem;
/*      */ import net.minecraft.loot.LootTable;
/*      */ import net.minecraft.loot.context.LootContextParameters;
/*      */ import net.minecraft.loot.context.LootContextTypes;
/*      */ import net.minecraft.loot.context.LootWorldContext;
/*      */ import net.minecraft.registry.RegistryKey;
/*      */ import net.minecraft.registry.entry.RegistryEntry;
/*      */ import net.minecraft.registry.tag.TagKey;
/*      */ import net.minecraft.server.network.DebugInfoSender;
/*      */ import net.minecraft.server.world.ServerWorld;
/*      */ import net.minecraft.sound.SoundEvent;
/*      */ import net.minecraft.storage.ReadView;
/*      */ import net.minecraft.storage.WriteView;
/*      */ import net.minecraft.util.ActionResult;
/*      */ import net.minecraft.util.Arm;
/*      */ import net.minecraft.util.Hand;
/*      */ import net.minecraft.util.Identifier;
/*      */ import net.minecraft.util.math.BlockPos;
/*      */ import net.minecraft.util.math.Box;
/*      */ import net.minecraft.util.math.MathHelper;
/*      */ import net.minecraft.util.math.Position;
/*      */ import net.minecraft.util.math.Vec3d;
/*      */ import net.minecraft.util.math.Vec3i;
/*      */ import net.minecraft.util.math.random.Random;
/*      */ import net.minecraft.util.profiler.Profiler;
/*      */ import net.minecraft.util.profiler.Profilers;
/*      */ import net.minecraft.world.BlockView;
/*      */ import net.minecraft.world.Difficulty;
/*      */ import net.minecraft.world.GameRules;
/*      */ import net.minecraft.world.LocalDifficulty;
/*      */ import net.minecraft.world.ServerWorldAccess;
/*      */ import net.minecraft.world.World;
/*      */ import net.minecraft.world.WorldAccess;
/*      */ import net.minecraft.world.WorldView;
/*      */ import net.minecraft.world.event.GameEvent;
/*      */ import org.jetbrains.annotations.Nullable;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public abstract class MobEntity
/*      */   extends LivingEntity
/*      */   implements EquipmentHolder, Leashable, Targeter
/*      */ {
/*      */   private static final TrackedData<Byte> MOB_FLAGS = DataTracker.registerData(MobEntity.class, TrackedDataHandlerRegistry.BYTE);
/*      */   private static final int AI_DISABLED_FLAG = 1;
/*      */   private static final int LEFT_HANDED_FLAG = 2;
/*      */   private static final int ATTACKING_FLAG = 4;
/*      */   protected static final int MINIMUM_DROPPED_EXPERIENCE_PER_EQUIPMENT = 1;
/*      */   private static final Vec3i ITEM_PICK_UP_RANGE_EXPANDER = new Vec3i(1, 0, 1);
/*      */   private static final List<EquipmentSlot> EQUIPMENT_INIT_ORDER = List.of(EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET);
/*      */   public static final float BASE_SPAWN_EQUIPMENT_CHANCE = 0.15F;
/*      */   public static final float DEFAULT_CAN_PICKUP_LOOT_CHANCE = 0.55F;
/*      */   public static final float BASE_ENCHANTED_ARMOR_CHANCE = 0.5F;
/*      */   public static final float BASE_ENCHANTED_MAIN_HAND_EQUIPMENT_CHANCE = 0.25F;
/*      */   public static final int field_35039 = 2;
/*      */   private static final double ATTACK_RANGE = Math.sqrt(2.0399999618530273D) - 0.6000000238418579D;
/*      */   private static final boolean DEFAULT_CAN_PICK_UP_LOOT = false;
/*      */   private static final boolean DEFAULT_PERSISTENCE_REQUIRED = false;
/*      */   private static final boolean DEFAULT_LEFT_HANDED = false;
/*      */   private static final boolean DEFAULT_NO_AI = false;
/*      */   protected static final Identifier RANDOM_SPAWN_BONUS_MODIFIER_ID = Identifier.ofVanilla("random_spawn_bonus");
/*      */   public static final String DROP_CHANCES_KEY = "drop_chances";
/*      */   public static final String LEFT_HANDED_KEY = "LeftHanded";
/*      */   public static final String CAN_PICK_UP_LOOT_KEY = "CanPickUpLoot";
/*      */   public static final String NO_AI_KEY = "NoAI";
/*      */   public int ambientSoundChance;
/*      */   protected int experiencePoints;
/*      */   protected LookControl lookControl;
/*      */   protected MoveControl moveControl;
/*      */   protected JumpControl jumpControl;
/*      */   private final BodyControl bodyControl;
/*      */   protected EntityNavigation navigation;
/*      */   protected final GoalSelector goalSelector;
/*      */   protected final GoalSelector targetSelector;
/*      */   @Nullable
/*      */   private LivingEntity target;
/*      */   private final MobVisibilityCache visibilityCache;
/*      */   private EquipmentDropChances equipmentDropChances;
/*      */   private boolean canPickUpLoot;
/*      */   private boolean persistent;
/*      */   private final Map<PathNodeType, Float> pathfindingPenalties;
/*      */   private Optional<RegistryKey<LootTable>> lootTable;
/*      */   private long lootTableSeed;
/*      */   @Nullable
/*      */   private Leashable.LeashData leashData;
/*      */   private BlockPos positionTarget;
/*      */   private int positionTargetRange;
/*      */   
/*      */   protected MobEntity(EntityType<? extends MobEntity> entityType, World world) {
/*  178 */     super(entityType, world); this.equipmentDropChances = EquipmentDropChances.DEFAULT; this.canPickUpLoot = false; this.persistent = false; this.pathfindingPenalties = Maps.newEnumMap(PathNodeType.class); this.lootTable = Optional.empty(); this.positionTarget = BlockPos.ORIGIN; this.positionTargetRange = -1;
/*  179 */     this.goalSelector = new GoalSelector();
/*  180 */     this.targetSelector = new GoalSelector();
/*  181 */     this.lookControl = new LookControl(this);
/*  182 */     this.moveControl = new MoveControl(this);
/*  183 */     this.jumpControl = new JumpControl(this);
/*  184 */     this.bodyControl = createBodyControl();
/*  185 */     this.navigation = createNavigation(world);
/*  186 */     this.visibilityCache = new MobVisibilityCache(this);
/*  187 */     if (world instanceof ServerWorld) {
/*  188 */       initGoals();
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   protected void initGoals() {}
/*      */   
/*      */   public static DefaultAttributeContainer.Builder createMobAttributes() {
/*  196 */     return LivingEntity.createLivingAttributes().add(EntityAttributes.FOLLOW_RANGE, 16.0D);
/*      */   }
/*      */   
/*      */   protected EntityNavigation createNavigation(World world) {
/*  200 */     return (EntityNavigation)new MobNavigation(this, world);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean movesIndependently() {
/*  207 */     return false;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public float getPathfindingPenalty(PathNodeType nodeType) {
/*      */     // Byte code:
/*      */     //   0: aload_0
/*      */     //   1: invokevirtual getControllingVehicle : ()Lnet/minecraft/entity/Entity;
/*      */     //   4: astore #4
/*      */     //   6: aload #4
/*      */     //   8: instanceof net/minecraft/entity/mob/MobEntity
/*      */     //   11: ifeq -> 32
/*      */     //   14: aload #4
/*      */     //   16: checkcast net/minecraft/entity/mob/MobEntity
/*      */     //   19: astore_3
/*      */     //   20: aload_3
/*      */     //   21: invokevirtual movesIndependently : ()Z
/*      */     //   24: ifeq -> 32
/*      */     //   27: aload_3
/*      */     //   28: astore_2
/*      */     //   29: goto -> 34
/*      */     //   32: aload_0
/*      */     //   33: astore_2
/*      */     //   34: aload_2
/*      */     //   35: getfield pathfindingPenalties : Ljava/util/Map;
/*      */     //   38: aload_1
/*      */     //   39: invokeinterface get : (Ljava/lang/Object;)Ljava/lang/Object;
/*      */     //   44: checkcast java/lang/Float
/*      */     //   47: astore_3
/*      */     //   48: aload_3
/*      */     //   49: ifnonnull -> 59
/*      */     //   52: aload_1
/*      */     //   53: invokevirtual getDefaultPenalty : ()F
/*      */     //   56: goto -> 63
/*      */     //   59: aload_3
/*      */     //   60: invokevirtual floatValue : ()F
/*      */     //   63: freturn
/*      */     // Line number table:
/*      */     //   Java source line number -> byte code offset
/*      */     //   #212	-> 0
/*      */     //   #213	-> 27
/*      */     //   #215	-> 32
/*      */     //   #218	-> 34
/*      */     //   #219	-> 48
/*      */     // Local variable table:
/*      */     //   start	length	slot	name	descriptor
/*      */     //   0	64	0	this	Lnet/minecraft/entity/mob/MobEntity;
/*      */     //   0	64	1	nodeType	Lnet/minecraft/entity/ai/pathing/PathNodeType;
/*      */     //   20	12	3	mobEntity	Lnet/minecraft/entity/mob/MobEntity;
/*      */     //   29	3	2	mobEntity2	Lnet/minecraft/entity/mob/MobEntity;
/*      */     //   34	30	2	mobEntity2	Lnet/minecraft/entity/mob/MobEntity;
/*      */     //   48	16	3	float_	Ljava/lang/Float;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setPathfindingPenalty(PathNodeType nodeType, float penalty) {
/*  223 */     this.pathfindingPenalties.put(nodeType, Float.valueOf(penalty));
/*      */   }
/*      */ 
/*      */   
/*      */   public void onStartPathfinding() {}
/*      */ 
/*      */   
/*      */   public void onFinishPathfinding() {}
/*      */   
/*      */   protected BodyControl createBodyControl() {
/*  233 */     return new BodyControl(this);
/*      */   }
/*      */   
/*      */   public LookControl getLookControl() {
/*  237 */     return this.lookControl;
/*      */   }
/*      */   
/*      */   public MoveControl getMoveControl() {
/*  241 */     Entity entity = getControllingVehicle(); if (entity instanceof MobEntity) { MobEntity mobEntity = (MobEntity)entity; return mobEntity.getMoveControl(); }  return this.moveControl;
/*      */   }
/*      */   
/*      */   public JumpControl getJumpControl() {
/*  245 */     return this.jumpControl;
/*      */   }
/*      */   
/*      */   public EntityNavigation getNavigation() {
/*  249 */     Entity entity = getControllingVehicle(); if (entity instanceof MobEntity) { MobEntity mobEntity = (MobEntity)entity; return mobEntity.getNavigation(); }  return this.navigation;
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public LivingEntity getControllingPassenger() {
/*  255 */     Entity entity = getFirstPassenger();
/*  256 */     if (!isAiDisabled() && entity instanceof MobEntity) { MobEntity mobEntity = (MobEntity)entity; if (entity.shouldControlVehicles()); }  return null;
/*      */   }
/*      */   
/*      */   public MobVisibilityCache getVisibilityCache() {
/*  260 */     return this.visibilityCache;
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public LivingEntity getTarget() {
/*  266 */     return this.target;
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   protected final LivingEntity getTargetInBrain() {
/*  271 */     return getBrain().getOptionalRegisteredMemory(MemoryModuleType.ATTACK_TARGET).orElse(null);
/*      */   }
/*      */   
/*      */   public void setTarget(@Nullable LivingEntity target) {
/*  275 */     this.target = target;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean canTarget(EntityType<?> type) {
/*  280 */     return (type != EntityType.GHAST);
/*      */   }
/*      */   
/*      */   public boolean canUseRangedWeapon(RangedWeaponItem weapon) {
/*  284 */     return false;
/*      */   }
/*      */   
/*      */   public void onEatingGrass() {
/*  288 */     emitGameEvent((RegistryEntry)GameEvent.EAT);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void initDataTracker(DataTracker.Builder builder) {
/*  293 */     super.initDataTracker(builder);
/*  294 */     builder.add(MOB_FLAGS, Byte.valueOf((byte)0));
/*      */   }
/*      */   
/*      */   public int getMinAmbientSoundDelay() {
/*  298 */     return 80;
/*      */   }
/*      */   
/*      */   public void playAmbientSound() {
/*  302 */     playSound(getAmbientSound());
/*      */   }
/*      */ 
/*      */   
/*      */   public void baseTick() {
/*  307 */     super.baseTick();
/*  308 */     Profiler profiler = Profilers.get();
/*  309 */     profiler.push("mobBaseTick");
/*  310 */     if (isAlive() && this.random.nextInt(1000) < this.ambientSoundChance++) {
/*  311 */       resetSoundDelay();
/*  312 */       playAmbientSound();
/*      */     } 
/*      */     
/*  315 */     profiler.pop();
/*      */   }
/*      */ 
/*      */   
/*      */   protected void playHurtSound(DamageSource damageSource) {
/*  320 */     resetSoundDelay();
/*  321 */     super.playHurtSound(damageSource);
/*      */   }
/*      */   
/*      */   private void resetSoundDelay() {
/*  325 */     this.ambientSoundChance = -getMinAmbientSoundDelay();
/*      */   }
/*      */ 
/*      */   
/*      */   protected int getExperienceToDrop(ServerWorld world) {
/*  330 */     if (this.experiencePoints > 0) {
/*  331 */       int i = this.experiencePoints;
/*      */       
/*  333 */       for (EquipmentSlot equipmentSlot : EquipmentSlot.VALUES) {
/*  334 */         if (!equipmentSlot.increasesDroppedExperience())
/*  335 */           continue;  ItemStack itemStack = getEquippedStack(equipmentSlot);
/*  336 */         if (!itemStack.isEmpty() && this.equipmentDropChances.get(equipmentSlot) <= 1.0F) {
/*  337 */           i += 1 + this.random.nextInt(3);
/*      */         }
/*      */       } 
/*      */ 
/*      */       
/*  342 */       return i;
/*      */     } 
/*  344 */     return this.experiencePoints;
/*      */   }
/*      */ 
/*      */   
/*      */   public void playSpawnEffects() {
/*  349 */     if ((getWorld()).isClient) {
/*  350 */       addDeathParticles();
/*      */     } else {
/*  352 */       getWorld().sendEntityStatus((Entity)this, (byte)20);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void handleStatus(byte status) {
/*  358 */     if (status == 20) {
/*  359 */       playSpawnEffects();
/*      */     } else {
/*  361 */       super.handleStatus(status);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void tick() {
/*  367 */     super.tick();
/*  368 */     if (!(getWorld()).isClient && this.age % 5 == 0) {
/*  369 */       updateGoalControls();
/*      */     }
/*      */   }
/*      */   
/*      */   protected void updateGoalControls() {
/*  374 */     boolean bl = !(getControllingPassenger() instanceof MobEntity);
/*  375 */     boolean bl2 = !(getVehicle() instanceof net.minecraft.entity.vehicle.AbstractBoatEntity);
/*  376 */     this.goalSelector.setControlEnabled(Goal.Control.MOVE, bl);
/*  377 */     this.goalSelector.setControlEnabled(Goal.Control.JUMP, (bl && bl2));
/*  378 */     this.goalSelector.setControlEnabled(Goal.Control.LOOK, bl);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void turnHead(float bodyRotation) {
/*  383 */     this.bodyControl.tick();
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   protected SoundEvent getAmbientSound() {
/*  388 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void writeCustomData(WriteView view) {
/*  393 */     super.writeCustomData(view);
/*  394 */     view.putBoolean("CanPickUpLoot", canPickUpLoot());
/*  395 */     view.putBoolean("PersistenceRequired", this.persistent);
/*  396 */     if (!this.equipmentDropChances.equals(EquipmentDropChances.DEFAULT)) {
/*  397 */       view.put("drop_chances", EquipmentDropChances.CODEC, this.equipmentDropChances);
/*      */     }
/*      */     
/*  400 */     writeLeashData(view, this.leashData);
/*  401 */     if (hasPositionTarget()) {
/*  402 */       view.putInt("home_radius", this.positionTargetRange);
/*  403 */       view.put("home_pos", BlockPos.CODEC, this.positionTarget);
/*      */     } 
/*      */     
/*  406 */     view.putBoolean("LeftHanded", isLeftHanded());
/*  407 */     this.lootTable.ifPresent(registryKey -> writeView.put("DeathLootTable", LootTable.TABLE_KEY, registryKey));
/*  408 */     if (this.lootTableSeed != 0L) {
/*  409 */       view.putLong("DeathLootTableSeed", this.lootTableSeed);
/*      */     }
/*      */     
/*  412 */     if (isAiDisabled()) {
/*  413 */       view.putBoolean("NoAI", isAiDisabled());
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   protected void readCustomData(ReadView view) {
/*  419 */     super.readCustomData(view);
/*  420 */     setCanPickUpLoot(view.getBoolean("CanPickUpLoot", false));
/*  421 */     this.persistent = view.getBoolean("PersistenceRequired", false);
/*  422 */     this.equipmentDropChances = view.read("drop_chances", EquipmentDropChances.CODEC).orElse(EquipmentDropChances.DEFAULT);
/*  423 */     readLeashData(view);
/*  424 */     this.positionTargetRange = view.getInt("home_radius", -1);
/*  425 */     if (this.positionTargetRange >= 0) {
/*  426 */       this.positionTarget = view.read("home_pos", BlockPos.CODEC).orElse(BlockPos.ORIGIN);
/*      */     }
/*      */     
/*  429 */     setLeftHanded(view.getBoolean("LeftHanded", false));
/*  430 */     this.lootTable = view.read("DeathLootTable", LootTable.TABLE_KEY);
/*  431 */     this.lootTableSeed = view.getLong("DeathLootTableSeed", 0L);
/*  432 */     setAiDisabled(view.getBoolean("NoAI", false));
/*      */   }
/*      */ 
/*      */   
/*      */   protected void dropLoot(ServerWorld world, DamageSource damageSource, boolean causedByPlayer) {
/*  437 */     super.dropLoot(world, damageSource, causedByPlayer);
/*  438 */     this.lootTable = Optional.empty();
/*      */   }
/*      */ 
/*      */   
/*      */   public final Optional<RegistryKey<LootTable>> getLootTableKey() {
/*  443 */     return this.lootTable.isPresent() ? this.lootTable : super.getLootTableKey();
/*      */   }
/*      */ 
/*      */   
/*      */   public long getLootTableSeed() {
/*  448 */     return this.lootTableSeed;
/*      */   }
/*      */   
/*      */   public void setForwardSpeed(float forwardSpeed) {
/*  452 */     this.forwardSpeed = forwardSpeed;
/*      */   }
/*      */   
/*      */   public void setUpwardSpeed(float upwardSpeed) {
/*  456 */     this.upwardSpeed = upwardSpeed;
/*      */   }
/*      */   
/*      */   public void setSidewaysSpeed(float sidewaysSpeed) {
/*  460 */     this.sidewaysSpeed = sidewaysSpeed;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setMovementSpeed(float movementSpeed) {
/*  465 */     super.setMovementSpeed(movementSpeed);
/*  466 */     setForwardSpeed(movementSpeed);
/*      */   }
/*      */   
/*      */   public void stopMovement() {
/*  470 */     getNavigation().stop();
/*  471 */     setSidewaysSpeed(0.0F);
/*  472 */     setUpwardSpeed(0.0F);
/*  473 */     setMovementSpeed(0.0F);
/*  474 */     setVelocity(0.0D, 0.0D, 0.0D);
/*  475 */     resetLeashMomentum();
/*      */   }
/*      */ 
/*      */   
/*      */   public void tickMovement() {
/*  480 */     super.tickMovement();
/*  481 */     Profiler profiler = Profilers.get();
/*  482 */     profiler.push("looting");
/*  483 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (canPickUpLoot() && isAlive() && !this.dead && serverWorld.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING)) {
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  488 */         Vec3i vec3i = getItemPickUpRangeExpander();
/*      */         
/*  490 */         List<ItemEntity> list = getWorld().getNonSpectatingEntities(ItemEntity.class, getBoundingBox().expand(vec3i.getX(), vec3i.getY(), vec3i.getZ()));
/*  491 */         for (ItemEntity itemEntity : list) {
/*  492 */           if (!itemEntity.isRemoved() && !itemEntity.getStack().isEmpty() && !itemEntity.cannotPickup() && canGather(serverWorld, itemEntity.getStack())) {
/*  493 */             loot(serverWorld, itemEntity);
/*      */           }
/*      */         } 
/*      */       }  }
/*      */     
/*  498 */     profiler.pop();
/*      */   }
/*      */   
/*      */   protected Vec3i getItemPickUpRangeExpander() {
/*  502 */     return ITEM_PICK_UP_RANGE_EXPANDER;
/*      */   }
/*      */   
/*      */   protected void loot(ServerWorld world, ItemEntity itemEntity) {
/*  506 */     ItemStack itemStack = itemEntity.getStack();
/*  507 */     ItemStack itemStack2 = tryEquip(world, itemStack.copy());
/*  508 */     if (!itemStack2.isEmpty()) {
/*  509 */       triggerItemPickedUpByEntityCriteria(itemEntity);
/*  510 */       sendPickup((Entity)itemEntity, itemStack2.getCount());
/*  511 */       itemStack.decrement(itemStack2.getCount());
/*  512 */       if (itemStack.isEmpty()) {
/*  513 */         itemEntity.discard();
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public ItemStack tryEquip(ServerWorld world, ItemStack stack) {
/*  519 */     EquipmentSlot equipmentSlot = getPreferredEquipmentSlot(stack);
/*  520 */     if (!canEquip(stack, equipmentSlot)) {
/*  521 */       return ItemStack.EMPTY;
/*      */     }
/*  523 */     ItemStack itemStack = getEquippedStack(equipmentSlot);
/*  524 */     boolean bl = prefersNewEquipment(stack, itemStack, equipmentSlot);
/*  525 */     if (equipmentSlot.isArmorSlot() && !bl) {
/*  526 */       equipmentSlot = EquipmentSlot.MAINHAND;
/*  527 */       itemStack = getEquippedStack(equipmentSlot);
/*  528 */       bl = itemStack.isEmpty();
/*      */     } 
/*      */     
/*  531 */     if (bl && canPickupItem(stack)) {
/*  532 */       double d = this.equipmentDropChances.get(equipmentSlot);
/*  533 */       if (!itemStack.isEmpty() && Math.max(this.random.nextFloat() - 0.1F, 0.0F) < d) {
/*  534 */         dropStack(world, itemStack);
/*      */       }
/*      */       
/*  537 */       ItemStack itemStack2 = equipmentSlot.split(stack);
/*  538 */       equipLootStack(equipmentSlot, itemStack2);
/*  539 */       return itemStack2;
/*      */     } 
/*  541 */     return ItemStack.EMPTY;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected void equipLootStack(EquipmentSlot slot, ItemStack stack) {
/*  547 */     equipStack(slot, stack);
/*  548 */     setDropGuaranteed(slot);
/*  549 */     this.persistent = true;
/*      */   }
/*      */   
/*      */   protected boolean canRemoveSaddle(PlayerEntity player) {
/*  553 */     return !hasPassengers();
/*      */   }
/*      */   
/*      */   public void setDropGuaranteed(EquipmentSlot slot) {
/*  557 */     this.equipmentDropChances = this.equipmentDropChances.withGuaranteed(slot);
/*      */   }
/*      */   
/*      */   protected boolean prefersNewEquipment(ItemStack newStack, ItemStack currentStack, EquipmentSlot slot) {
/*  561 */     if (currentStack.isEmpty())
/*  562 */       return true; 
/*  563 */     if (slot.isArmorSlot()) {
/*  564 */       return prefersNewArmor(newStack, currentStack, slot);
/*      */     }
/*  566 */     return (slot == EquipmentSlot.MAINHAND) ? prefersNewWeapon(newStack, currentStack, slot) : false;
/*      */   }
/*      */ 
/*      */   
/*      */   private boolean prefersNewArmor(ItemStack newStack, ItemStack currentStack, EquipmentSlot slot) {
/*  571 */     if (EnchantmentHelper.hasAnyEnchantmentsWith(currentStack, EnchantmentEffectComponentTypes.PREVENT_ARMOR_CHANGE)) {
/*  572 */       return false;
/*      */     }
/*  574 */     double d = getAttributeValueWithStack(newStack, EntityAttributes.ARMOR, slot);
/*  575 */     double e = getAttributeValueWithStack(currentStack, EntityAttributes.ARMOR, slot);
/*  576 */     double f = getAttributeValueWithStack(newStack, EntityAttributes.ARMOR_TOUGHNESS, slot);
/*  577 */     double g = getAttributeValueWithStack(currentStack, EntityAttributes.ARMOR_TOUGHNESS, slot);
/*  578 */     if (d != e) {
/*  579 */       return (d > e);
/*      */     }
/*  581 */     return (f != g) ? ((f > g)) : prefersNewDamageableItem(newStack, currentStack);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   private boolean prefersNewWeapon(ItemStack newStack, ItemStack currentStack, EquipmentSlot slot) {
/*  587 */     TagKey<Item> tagKey = getPreferredWeapons();
/*  588 */     if (tagKey != null) {
/*  589 */       if (currentStack.isIn(tagKey) && !newStack.isIn(tagKey)) {
/*  590 */         return false;
/*      */       }
/*      */       
/*  593 */       if (!currentStack.isIn(tagKey) && newStack.isIn(tagKey)) {
/*  594 */         return true;
/*      */       }
/*      */     } 
/*      */     
/*  598 */     double d = getAttributeValueWithStack(newStack, EntityAttributes.ATTACK_DAMAGE, slot);
/*  599 */     double e = getAttributeValueWithStack(currentStack, EntityAttributes.ATTACK_DAMAGE, slot);
/*  600 */     return (d != e) ? ((d > e)) : prefersNewDamageableItem(newStack, currentStack);
/*      */   }
/*      */   
/*      */   private double getAttributeValueWithStack(ItemStack stack, RegistryEntry<EntityAttribute> attribute, EquipmentSlot slot) {
/*  604 */     double d = getAttributes().hasAttribute(attribute) ? getAttributeBaseValue(attribute) : 0.0D;
/*  605 */     AttributeModifiersComponent attributeModifiersComponent = (AttributeModifiersComponent)stack.getOrDefault(DataComponentTypes.ATTRIBUTE_MODIFIERS, AttributeModifiersComponent.DEFAULT);
/*  606 */     return attributeModifiersComponent.applyOperations(d, slot);
/*      */   }
/*      */   
/*      */   public boolean prefersNewDamageableItem(ItemStack newStack, ItemStack oldStack) {
/*  610 */     Set<Object2IntMap.Entry<RegistryEntry<Enchantment>>> set = ((ItemEnchantmentsComponent)oldStack.getOrDefault(DataComponentTypes.ENCHANTMENTS, ItemEnchantmentsComponent.DEFAULT)).getEnchantmentEntries();
/*      */     
/*  612 */     Set<Object2IntMap.Entry<RegistryEntry<Enchantment>>> set2 = ((ItemEnchantmentsComponent)newStack.getOrDefault(DataComponentTypes.ENCHANTMENTS, ItemEnchantmentsComponent.DEFAULT)).getEnchantmentEntries();
/*      */     
/*  614 */     if (set2.size() != set.size()) {
/*  615 */       return (set2.size() > set.size());
/*      */     }
/*  617 */     int i = newStack.getDamage();
/*  618 */     int j = oldStack.getDamage();
/*  619 */     return (i != j) ? ((i < j)) : ((newStack.contains(DataComponentTypes.CUSTOM_NAME) && !oldStack.contains(DataComponentTypes.CUSTOM_NAME)));
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean canPickupItem(ItemStack stack) {
/*  624 */     return true;
/*      */   }
/*      */   
/*      */   public boolean canGather(ServerWorld world, ItemStack stack) {
/*  628 */     return canPickupItem(stack);
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public TagKey<Item> getPreferredWeapons() {
/*  633 */     return null;
/*      */   }
/*      */   
/*      */   public boolean canImmediatelyDespawn(double distanceSquared) {
/*  637 */     return true;
/*      */   }
/*      */   
/*      */   public boolean cannotDespawn() {
/*  641 */     return hasVehicle();
/*      */   }
/*      */   
/*      */   protected boolean isDisallowedInPeaceful() {
/*  645 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public void checkDespawn() {
/*  650 */     if (getWorld().getDifficulty() == Difficulty.PEACEFUL && isDisallowedInPeaceful()) {
/*  651 */       discard(); return;
/*  652 */     }  if (isPersistent() || cannotDespawn()) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  671 */       this.despawnCounter = 0; return;
/*      */     }  PlayerEntity playerEntity = getWorld().getClosestPlayer((Entity)this, -1.0D); if (playerEntity != null) { double d = playerEntity.squaredDistanceTo((Entity)this); int i = getType().getSpawnGroup().getImmediateDespawnRange(); int j = i * i; if (d > j && canImmediatelyDespawn(d))
/*      */         discard();  int k = getType().getSpawnGroup().getDespawnStartRange(); int l = k * k; if (this.despawnCounter > 600 && this.random.nextInt(800) == 0 && d > l && canImmediatelyDespawn(d)) { discard(); }
/*      */       else if (d < l)
/*      */       { this.despawnCounter = 0; }
/*      */        }
/*  677 */      } protected final void tickNewAi() { this.despawnCounter++;
/*  678 */     Profiler profiler = Profilers.get();
/*  679 */     profiler.push("sensing");
/*  680 */     this.visibilityCache.clear();
/*  681 */     profiler.pop();
/*  682 */     int i = this.age + getId();
/*  683 */     if (i % 2 == 0 || this.age <= 1) {
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  691 */       profiler.push("targetSelector");
/*  692 */       this.targetSelector.tick();
/*  693 */       profiler.pop();
/*  694 */       profiler.push("goalSelector");
/*  695 */       this.goalSelector.tick();
/*  696 */       profiler.pop();
/*      */     } else {
/*      */       profiler.push("targetSelector"); this.targetSelector.tickGoals(false); profiler.pop(); profiler.push("goalSelector"); this.goalSelector.tickGoals(false); profiler.pop();
/*  699 */     }  profiler.push("navigation");
/*  700 */     this.navigation.tick();
/*  701 */     profiler.pop();
/*  702 */     profiler.push("mob tick");
/*  703 */     mobTick((ServerWorld)getWorld());
/*  704 */     profiler.pop();
/*  705 */     profiler.push("controls");
/*  706 */     profiler.push("move");
/*  707 */     this.moveControl.tick();
/*  708 */     profiler.swap("look");
/*  709 */     this.lookControl.tick();
/*  710 */     profiler.swap("jump");
/*  711 */     this.jumpControl.tick();
/*  712 */     profiler.pop();
/*  713 */     profiler.pop();
/*  714 */     sendAiDebugData(); }
/*      */ 
/*      */   
/*      */   protected void sendAiDebugData() {
/*  718 */     DebugInfoSender.sendGoalSelector(getWorld(), this, this.goalSelector);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void mobTick(ServerWorld world) {}
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getMaxLookPitchChange() {
/*  734 */     return 40;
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
/*      */   public int getMaxHeadRotation() {
/*  747 */     return 75;
/*      */   }
/*      */   
/*      */   protected void clampHeadYaw() {
/*  751 */     float f = getMaxHeadRotation();
/*  752 */     float g = getHeadYaw();
/*  753 */     float h = MathHelper.wrapDegrees(this.bodyYaw - g);
/*  754 */     float i = MathHelper.clamp(MathHelper.wrapDegrees(this.bodyYaw - g), -f, f);
/*  755 */     float j = g + h - i;
/*  756 */     setHeadYaw(j);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public int getMaxLookYawChange() {
/*  767 */     return 10;
/*      */   }
/*      */   
/*      */   public void lookAtEntity(Entity targetEntity, float maxYawChange, float maxPitchChange) {
/*  771 */     double f, d = targetEntity.getX() - getX();
/*  772 */     double e = targetEntity.getZ() - getZ();
/*      */     
/*  774 */     if (targetEntity instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)targetEntity;
/*  775 */       f = livingEntity.getEyeY() - getEyeY(); }
/*      */     else
/*  777 */     { f = ((targetEntity.getBoundingBox()).minY + (targetEntity.getBoundingBox()).maxY) / 2.0D - getEyeY(); }
/*      */ 
/*      */     
/*  780 */     double g = Math.sqrt(d * d + e * e);
/*  781 */     float h = (float)(MathHelper.atan2(e, d) * 57.2957763671875D) - 90.0F;
/*  782 */     float i = (float)-(MathHelper.atan2(f, g) * 57.2957763671875D);
/*  783 */     setPitch(changeAngle(getPitch(), i, maxPitchChange));
/*  784 */     setYaw(changeAngle(getYaw(), h, maxYawChange));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private float changeAngle(float from, float to, float max) {
/*  794 */     float f = MathHelper.wrapDegrees(to - from);
/*  795 */     if (f > max) {
/*  796 */       f = max;
/*      */     }
/*      */     
/*  799 */     if (f < -max) {
/*  800 */       f = -max;
/*      */     }
/*      */     
/*  803 */     return from + f;
/*      */   }
/*      */   
/*      */   public static boolean canMobSpawn(EntityType<? extends MobEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
/*  807 */     BlockPos blockPos = pos.down();
/*  808 */     return (SpawnReason.isAnySpawner(spawnReason) || world.getBlockState(blockPos).allowsSpawning((BlockView)world, blockPos, type));
/*      */   }
/*      */   
/*      */   public boolean canSpawn(WorldAccess world, SpawnReason spawnReason) {
/*  812 */     return true;
/*      */   }
/*      */   
/*      */   public boolean canSpawn(WorldView world) {
/*  816 */     return (!world.containsFluid(getBoundingBox()) && world.doesNotIntersectEntities((Entity)this));
/*      */   }
/*      */   
/*      */   public int getLimitPerChunk() {
/*  820 */     return 4;
/*      */   }
/*      */   
/*      */   public boolean spawnsTooManyForEachTry(int count) {
/*  824 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getSafeFallDistance() {
/*  829 */     if (getTarget() == null) {
/*  830 */       return getSafeFallDistance(0.0F);
/*      */     }
/*  832 */     int i = (int)(getHealth() - getMaxHealth() * 0.33F);
/*  833 */     i -= (3 - getWorld().getDifficulty().getId()) * 4;
/*  834 */     if (i < 0) {
/*  835 */       i = 0;
/*      */     }
/*      */     
/*  838 */     return getSafeFallDistance(i);
/*      */   }
/*      */ 
/*      */   
/*      */   public ItemStack getBodyArmor() {
/*  843 */     return getEquippedStack(EquipmentSlot.BODY);
/*      */   }
/*      */   
/*      */   public boolean hasSaddleEquipped() {
/*  847 */     return isWearing(EquipmentSlot.SADDLE);
/*      */   }
/*      */   
/*      */   public boolean isWearingBodyArmor() {
/*  851 */     return isWearing(EquipmentSlot.BODY);
/*      */   }
/*      */   
/*      */   private boolean isWearing(EquipmentSlot slot) {
/*  855 */     return (hasStackEquipped(slot) && canEquip(getEquippedStack(slot), slot));
/*      */   }
/*      */   
/*      */   public void equipBodyArmor(ItemStack stack) {
/*  859 */     equipLootStack(EquipmentSlot.BODY, stack);
/*      */   }
/*      */   
/*      */   public Inventory createEquipmentInventory(EquipmentSlot slot) {
/*  863 */     return (Inventory)new SingleStackInventory(this, slot)
/*      */       {
/*      */         public ItemStack getStack() {
/*  866 */           return this.field_55955.getEquippedStack(this.field_55954);
/*      */         }
/*      */ 
/*      */         
/*      */         public void setStack(ItemStack stack) {
/*  871 */           this.field_55955.equipStack(this.field_55954, stack);
/*  872 */           if (!stack.isEmpty()) {
/*  873 */             this.field_55955.setDropGuaranteed(this.field_55954);
/*  874 */             this.field_55955.setPersistent();
/*      */           } 
/*      */         }
/*      */ 
/*      */ 
/*      */         
/*      */         public void markDirty() {}
/*      */ 
/*      */         
/*      */         public boolean canPlayerUse(PlayerEntity player) {
/*  884 */           return (player.getVehicle() == this.field_55955 || player.canInteractWithEntity((Entity)this.field_55955, 4.0D));
/*      */         }
/*      */       };
/*      */   }
/*      */ 
/*      */   
/*      */   protected void dropEquipment(ServerWorld world, DamageSource source, boolean causedByPlayer) {
/*  891 */     super.dropEquipment(world, source, causedByPlayer);
/*      */     
/*  893 */     for (EquipmentSlot equipmentSlot : EquipmentSlot.VALUES) {
/*  894 */       ItemStack itemStack = getEquippedStack(equipmentSlot);
/*  895 */       float f = this.equipmentDropChances.get(equipmentSlot);
/*  896 */       if (f == 0.0F)
/*  897 */         continue;  boolean bl = this.equipmentDropChances.dropsExactly(equipmentSlot);
/*  898 */       Entity entity = source.getAttacker(); if (entity instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entity; World world1 = getWorld(); if (world1 instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world1;
/*  899 */           f = EnchantmentHelper.getEquipmentDropChance(serverWorld, livingEntity, source, f); }
/*      */          }
/*      */       
/*  902 */       if (!itemStack.isEmpty() && 
/*  903 */         !EnchantmentHelper.hasAnyEnchantmentsWith(itemStack, EnchantmentEffectComponentTypes.PREVENT_EQUIPMENT_DROP) && (causedByPlayer || bl) && this.random
/*      */         
/*  905 */         .nextFloat() < f) {
/*  906 */         if (!bl && itemStack.isDamageable()) {
/*  907 */           itemStack.setDamage(itemStack.getMaxDamage() - this.random.nextInt(1 + this.random.nextInt(Math.max(itemStack.getMaxDamage() - 3, 1))));
/*      */         }
/*      */         
/*  910 */         dropStack(world, itemStack);
/*  911 */         equipStack(equipmentSlot, ItemStack.EMPTY);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public EquipmentDropChances getEquipmentDropChances() {
/*  918 */     return this.equipmentDropChances;
/*      */   }
/*      */   
/*      */   public void dropAllForeignEquipment(ServerWorld world) {
/*  922 */     dropForeignEquipment(world, stack -> true);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Set<EquipmentSlot> dropForeignEquipment(ServerWorld world, Predicate<ItemStack> dropPredicate) {
/*  931 */     Set<EquipmentSlot> set = new HashSet<>();
/*      */     
/*  933 */     for (EquipmentSlot equipmentSlot : EquipmentSlot.VALUES) {
/*  934 */       ItemStack itemStack = getEquippedStack(equipmentSlot);
/*  935 */       if (itemStack.isEmpty())
/*  936 */         continue;  if (!dropPredicate.test(itemStack)) {
/*  937 */         set.add(equipmentSlot); continue;
/*  938 */       }  if (this.equipmentDropChances.dropsExactly(equipmentSlot)) {
/*  939 */         equipStack(equipmentSlot, ItemStack.EMPTY);
/*  940 */         dropStack(world, itemStack);
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  945 */     return set;
/*      */   }
/*      */   
/*      */   private LootWorldContext createEquipmentLootParameters(ServerWorld world) {
/*  949 */     return (new LootWorldContext.Builder(world))
/*  950 */       .add(LootContextParameters.ORIGIN, getPos())
/*  951 */       .add(LootContextParameters.THIS_ENTITY, this)
/*  952 */       .build(LootContextTypes.EQUIPMENT);
/*      */   }
/*      */   
/*      */   public void setEquipmentFromTable(EquipmentTable equipmentTable) {
/*  956 */     setEquipmentFromTable(equipmentTable.lootTable(), equipmentTable.slotDropChances());
/*      */   }
/*      */   
/*      */   public void setEquipmentFromTable(RegistryKey<LootTable> lootTable, Map<EquipmentSlot, Float> slotDropChances) {
/*  960 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/*  961 */       setEquipmentFromTable(lootTable, createEquipmentLootParameters(serverWorld), slotDropChances); }
/*      */   
/*      */   }
/*      */   
/*      */   protected void initEquipment(Random random, LocalDifficulty localDifficulty) {
/*  966 */     if (random.nextFloat() < 0.15F * localDifficulty.getClampedLocalDifficulty()) {
/*  967 */       int i = random.nextInt(2);
/*  968 */       float f = (getWorld().getDifficulty() == Difficulty.HARD) ? 0.1F : 0.25F;
/*  969 */       if (random.nextFloat() < 0.095F) {
/*  970 */         i++;
/*      */       }
/*      */       
/*  973 */       if (random.nextFloat() < 0.095F) {
/*  974 */         i++;
/*      */       }
/*      */       
/*  977 */       if (random.nextFloat() < 0.095F) {
/*  978 */         i++;
/*      */       }
/*      */       
/*  981 */       boolean bl = true;
/*      */       
/*  983 */       for (EquipmentSlot equipmentSlot : EQUIPMENT_INIT_ORDER) {
/*  984 */         ItemStack itemStack = getEquippedStack(equipmentSlot);
/*  985 */         if (!bl && random.nextFloat() < f) {
/*      */           break;
/*      */         }
/*      */         
/*  989 */         bl = false;
/*  990 */         if (itemStack.isEmpty()) {
/*  991 */           Item item = getEquipmentForSlot(equipmentSlot, i);
/*  992 */           if (item != null) {
/*  993 */             equipStack(equipmentSlot, new ItemStack((ItemConvertible)item));
/*      */           }
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public static Item getEquipmentForSlot(EquipmentSlot equipmentSlot, int equipmentLevel) {
/* 1002 */     switch (null.field_55956[equipmentSlot.ordinal()]) {
/*      */       case 1:
/* 1004 */         if (equipmentLevel == 0)
/* 1005 */           return Items.LEATHER_HELMET; 
/* 1006 */         if (equipmentLevel == 1)
/* 1007 */           return Items.GOLDEN_HELMET; 
/* 1008 */         if (equipmentLevel == 2)
/* 1009 */           return Items.CHAINMAIL_HELMET; 
/* 1010 */         if (equipmentLevel == 3)
/* 1011 */           return Items.IRON_HELMET; 
/* 1012 */         if (equipmentLevel == 4) {
/* 1013 */           return Items.DIAMOND_HELMET;
/*      */         }
/*      */       case 2:
/* 1016 */         if (equipmentLevel == 0)
/* 1017 */           return Items.LEATHER_CHESTPLATE; 
/* 1018 */         if (equipmentLevel == 1)
/* 1019 */           return Items.GOLDEN_CHESTPLATE; 
/* 1020 */         if (equipmentLevel == 2)
/* 1021 */           return Items.CHAINMAIL_CHESTPLATE; 
/* 1022 */         if (equipmentLevel == 3)
/* 1023 */           return Items.IRON_CHESTPLATE; 
/* 1024 */         if (equipmentLevel == 4) {
/* 1025 */           return Items.DIAMOND_CHESTPLATE;
/*      */         }
/*      */       case 3:
/* 1028 */         if (equipmentLevel == 0)
/* 1029 */           return Items.LEATHER_LEGGINGS; 
/* 1030 */         if (equipmentLevel == 1)
/* 1031 */           return Items.GOLDEN_LEGGINGS; 
/* 1032 */         if (equipmentLevel == 2)
/* 1033 */           return Items.CHAINMAIL_LEGGINGS; 
/* 1034 */         if (equipmentLevel == 3)
/* 1035 */           return Items.IRON_LEGGINGS; 
/* 1036 */         if (equipmentLevel == 4) {
/* 1037 */           return Items.DIAMOND_LEGGINGS;
/*      */         }
/*      */       case 4:
/* 1040 */         if (equipmentLevel == 0)
/* 1041 */           return Items.LEATHER_BOOTS; 
/* 1042 */         if (equipmentLevel == 1)
/* 1043 */           return Items.GOLDEN_BOOTS; 
/* 1044 */         if (equipmentLevel == 2)
/* 1045 */           return Items.CHAINMAIL_BOOTS; 
/* 1046 */         if (equipmentLevel == 3)
/* 1047 */           return Items.IRON_BOOTS; 
/* 1048 */         if (equipmentLevel == 4)
/* 1049 */           return Items.DIAMOND_BOOTS; 
/*      */         break;
/*      */     } 
/* 1052 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void updateEnchantments(ServerWorldAccess world, Random random, LocalDifficulty localDifficulty) {
/* 1057 */     enchantMainHandItem(world, random, localDifficulty);
/*      */     
/* 1059 */     for (EquipmentSlot equipmentSlot : EquipmentSlot.VALUES) {
/* 1060 */       if (equipmentSlot.getType() != EquipmentSlot.Type.HUMANOID_ARMOR)
/* 1061 */         continue;  enchantEquipment(world, random, equipmentSlot, localDifficulty);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   protected void enchantMainHandItem(ServerWorldAccess world, Random random, LocalDifficulty localDifficulty) {
/* 1067 */     enchantEquipment(world, EquipmentSlot.MAINHAND, random, 0.25F, localDifficulty);
/*      */   }
/*      */   
/*      */   protected void enchantEquipment(ServerWorldAccess world, Random random, EquipmentSlot slot, LocalDifficulty localDifficulty) {
/* 1071 */     enchantEquipment(world, slot, random, 0.5F, localDifficulty);
/*      */   }
/*      */   
/*      */   private void enchantEquipment(ServerWorldAccess world, EquipmentSlot slot, Random random, float power, LocalDifficulty localDifficulty) {
/* 1075 */     ItemStack itemStack = getEquippedStack(slot);
/* 1076 */     if (!itemStack.isEmpty() && random.nextFloat() < power * localDifficulty.getClampedLocalDifficulty()) {
/* 1077 */       EnchantmentHelper.applyEnchantmentProvider(itemStack, world.getRegistryManager(), EnchantmentProviders.MOB_SPAWN_EQUIPMENT, localDifficulty, random);
/* 1078 */       equipStack(slot, itemStack);
/*      */     } 
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 1084 */     Random random = world.getRandom();
/* 1085 */     EntityAttributeInstance entityAttributeInstance = Objects.<EntityAttributeInstance>requireNonNull(getAttributeInstance(EntityAttributes.FOLLOW_RANGE));
/* 1086 */     if (!entityAttributeInstance.hasModifier(RANDOM_SPAWN_BONUS_MODIFIER_ID)) {
/* 1087 */       entityAttributeInstance.addPersistentModifier(new EntityAttributeModifier(RANDOM_SPAWN_BONUS_MODIFIER_ID, random.nextTriangular(0.0D, 0.11485000000000001D), EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE));
/*      */     }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1094 */     setLeftHanded((random.nextFloat() < 0.05F));
/* 1095 */     return entityData;
/*      */   }
/*      */   
/*      */   public void setPersistent() {
/* 1099 */     this.persistent = true;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setEquipmentDropChance(EquipmentSlot slot, float dropChance) {
/* 1104 */     this.equipmentDropChances = this.equipmentDropChances.withChance(slot, dropChance);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean canPickUpLoot() {
/* 1109 */     return this.canPickUpLoot;
/*      */   }
/*      */   
/*      */   public void setCanPickUpLoot(boolean canPickUpLoot) {
/* 1113 */     this.canPickUpLoot = canPickUpLoot;
/*      */   }
/*      */ 
/*      */   
/*      */   protected boolean canDispenserEquipSlot(EquipmentSlot slot) {
/* 1118 */     return canPickUpLoot();
/*      */   }
/*      */   
/*      */   public boolean isPersistent() {
/* 1122 */     return this.persistent;
/*      */   }
/*      */ 
/*      */   
/*      */   public final ActionResult interact(PlayerEntity player, Hand hand) {
/* 1127 */     if (!isAlive()) {
/* 1128 */       return (ActionResult)ActionResult.PASS;
/*      */     }
/* 1130 */     ActionResult actionResult = interactWithItem(player, hand);
/* 1131 */     if (actionResult.isAccepted()) {
/* 1132 */       emitGameEvent((RegistryEntry)GameEvent.ENTITY_INTERACT, (Entity)player);
/* 1133 */       return actionResult;
/*      */     } 
/* 1135 */     ActionResult actionResult2 = super.interact(player, hand);
/* 1136 */     if (actionResult2 != ActionResult.PASS) {
/* 1137 */       return actionResult2;
/*      */     }
/* 1139 */     actionResult = interactMob(player, hand);
/* 1140 */     if (actionResult.isAccepted()) {
/* 1141 */       emitGameEvent((RegistryEntry)GameEvent.ENTITY_INTERACT, (Entity)player);
/* 1142 */       return actionResult;
/*      */     } 
/* 1144 */     return (ActionResult)ActionResult.PASS;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private ActionResult interactWithItem(PlayerEntity player, Hand hand) {
/* 1152 */     ItemStack itemStack = player.getStackInHand(hand);
/* 1153 */     if (itemStack.isOf(Items.NAME_TAG)) {
/* 1154 */       ActionResult actionResult = itemStack.useOnEntity(player, this, hand);
/* 1155 */       if (actionResult.isAccepted()) {
/* 1156 */         return actionResult;
/*      */       }
/*      */     } 
/*      */     
/* 1160 */     if (itemStack.getItem() instanceof SpawnEggItem) {
/* 1161 */       if (getWorld() instanceof ServerWorld) {
/* 1162 */         SpawnEggItem spawnEggItem = (SpawnEggItem)itemStack.getItem();
/* 1163 */         Optional<MobEntity> optional = spawnEggItem.spawnBaby(player, this, getType(), (ServerWorld)getWorld(), getPos(), itemStack);
/*      */ 
/*      */         
/* 1166 */         optional.ifPresent(entity -> onPlayerSpawnedChild(playerEntity, entity));
/* 1167 */         if (optional.isEmpty()) {
/* 1168 */           return (ActionResult)ActionResult.PASS;
/*      */         }
/*      */       } 
/*      */       
/* 1172 */       return (ActionResult)ActionResult.SUCCESS_SERVER;
/*      */     } 
/* 1174 */     return (ActionResult)ActionResult.PASS;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void onPlayerSpawnedChild(PlayerEntity player, MobEntity child) {}
/*      */ 
/*      */   
/*      */   protected ActionResult interactMob(PlayerEntity player, Hand hand) {
/* 1182 */     return (ActionResult)ActionResult.PASS;
/*      */   }
/*      */   
/*      */   public boolean isInPositionTargetRange() {
/* 1186 */     return isInPositionTargetRange(getBlockPos());
/*      */   }
/*      */   
/*      */   public boolean isInPositionTargetRange(BlockPos pos) {
/* 1190 */     return (this.positionTargetRange == -1) ? true : ((this.positionTarget.getSquaredDistance((Vec3i)pos) < (this.positionTargetRange * this.positionTargetRange)));
/*      */   }
/*      */   
/*      */   public boolean isInPositionTargetRange(Vec3d pos) {
/* 1194 */     return (this.positionTargetRange == -1) ? true : ((this.positionTarget.getSquaredDistance((Position)pos) < (this.positionTargetRange * this.positionTargetRange)));
/*      */   }
/*      */   
/*      */   public void setPositionTarget(BlockPos target, int range) {
/* 1198 */     this.positionTarget = target;
/* 1199 */     this.positionTargetRange = range;
/*      */   }
/*      */   
/*      */   public BlockPos getPositionTarget() {
/* 1203 */     return this.positionTarget;
/*      */   }
/*      */   
/*      */   public int getPositionTargetRange() {
/* 1207 */     return this.positionTargetRange;
/*      */   }
/*      */   
/*      */   public void clearPositionTarget() {
/* 1211 */     this.positionTargetRange = -1;
/*      */   }
/*      */   
/*      */   public boolean hasPositionTarget() {
/* 1215 */     return (this.positionTargetRange != -1);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public <T extends MobEntity> T convertTo(EntityType<T> entityType, EntityConversionContext context, SpawnReason reason, EntityConversionContext.Finalizer<T> finalizer) {
/* 1222 */     if (isRemoved()) {
/* 1223 */       return null;
/*      */     }
/* 1225 */     MobEntity mobEntity = (MobEntity)entityType.create(getWorld(), reason);
/* 1226 */     if (mobEntity == null) {
/* 1227 */       return null;
/*      */     }
/* 1229 */     context.type().setUpNewEntity(this, mobEntity, context);
/* 1230 */     finalizer.finalizeConversion(mobEntity);
/* 1231 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 1232 */       serverWorld.spawnEntity((Entity)mobEntity); }
/*      */ 
/*      */     
/* 1235 */     if (context.type().shouldDiscardOldEntity()) {
/* 1236 */       discard();
/*      */     }
/*      */     
/* 1239 */     return (T)mobEntity;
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
/*      */   public <T extends MobEntity> T convertTo(EntityType<T> entityType, EntityConversionContext context, EntityConversionContext.Finalizer<T> finalizer) {
/* 1254 */     return convertTo(entityType, context, SpawnReason.CONVERSION, finalizer);
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public Leashable.LeashData getLeashData() {
/* 1260 */     return this.leashData;
/*      */   }
/*      */   
/*      */   private void resetLeashMomentum() {
/* 1264 */     if (this.leashData != null) {
/* 1265 */       this.leashData.momentum = 0.0D;
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void setLeashData(@Nullable Leashable.LeashData leashData) {
/* 1271 */     this.leashData = leashData;
/*      */   }
/*      */ 
/*      */   
/*      */   public void onLeashRemoved() {
/* 1276 */     if (getLeashData() == null) {
/* 1277 */       clearPositionTarget();
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public void snapLongLeash() {
/* 1283 */     super.snapLongLeash();
/* 1284 */     this.goalSelector.disableControl(Goal.Control.MOVE);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean canBeLeashed() {
/* 1289 */     return !(this instanceof Monster);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean startRiding(Entity entity, boolean force) {
/* 1294 */     boolean bl = super.startRiding(entity, force);
/* 1295 */     if (bl && isLeashed()) {
/* 1296 */       detachLeash();
/*      */     }
/*      */     
/* 1299 */     return bl;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean canActVoluntarily() {
/* 1304 */     return (super.canActVoluntarily() && !isAiDisabled());
/*      */   }
/*      */   
/*      */   public void setAiDisabled(boolean aiDisabled) {
/* 1308 */     byte b = ((Byte)this.dataTracker.get(MOB_FLAGS)).byteValue();
/* 1309 */     this.dataTracker.set(MOB_FLAGS, Byte.valueOf(aiDisabled ? (byte)(b | 0x1) : (byte)(b & 0xFFFFFFFE)));
/*      */   }
/*      */   
/*      */   public void setLeftHanded(boolean leftHanded) {
/* 1313 */     byte b = ((Byte)this.dataTracker.get(MOB_FLAGS)).byteValue();
/* 1314 */     this.dataTracker.set(MOB_FLAGS, Byte.valueOf(leftHanded ? (byte)(b | 0x2) : (byte)(b & 0xFFFFFFFD)));
/*      */   }
/*      */   
/*      */   public void setAttacking(boolean attacking) {
/* 1318 */     byte b = ((Byte)this.dataTracker.get(MOB_FLAGS)).byteValue();
/* 1319 */     this.dataTracker.set(MOB_FLAGS, Byte.valueOf(attacking ? (byte)(b | 0x4) : (byte)(b & 0xFFFFFFFB)));
/*      */   }
/*      */   
/*      */   public boolean isAiDisabled() {
/* 1323 */     return ((((Byte)this.dataTracker.get(MOB_FLAGS)).byteValue() & 0x1) != 0);
/*      */   }
/*      */   
/*      */   public boolean isLeftHanded() {
/* 1327 */     return ((((Byte)this.dataTracker.get(MOB_FLAGS)).byteValue() & 0x2) != 0);
/*      */   }
/*      */   
/*      */   public boolean isAttacking() {
/* 1331 */     return ((((Byte)this.dataTracker.get(MOB_FLAGS)).byteValue() & 0x4) != 0);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setBaby(boolean baby) {}
/*      */ 
/*      */   
/*      */   public Arm getMainArm() {
/* 1339 */     return isLeftHanded() ? Arm.LEFT : Arm.RIGHT;
/*      */   }
/*      */   
/*      */   public boolean isInAttackRange(LivingEntity entity) {
/* 1343 */     return getAttackBox().intersects(entity.getHitbox());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected Box getAttackBox() {
/*      */     Box box3;
/* 1352 */     Entity entity = getVehicle();
/*      */     
/* 1354 */     if (entity != null) {
/* 1355 */       Box box = entity.getBoundingBox();
/* 1356 */       Box box2 = getBoundingBox();
/*      */       
/* 1358 */       box3 = new Box(Math.min(box2.minX, box.minX), box2.minY, Math.min(box2.minZ, box.minZ), Math.max(box2.maxX, box.maxX), box2.maxY, Math.max(box2.maxZ, box.maxZ));
/*      */     } else {
/*      */       
/* 1361 */       box3 = getBoundingBox();
/*      */     } 
/*      */     
/* 1364 */     return box3.expand(ATTACK_RANGE, 0.0D, ATTACK_RANGE);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean tryAttack(ServerWorld world, Entity target) {
/* 1369 */     float f = (float)getAttributeValue(EntityAttributes.ATTACK_DAMAGE);
/* 1370 */     ItemStack itemStack = getWeaponStack();
/* 1371 */     DamageSource damageSource = Optional.<DamageSource>ofNullable(itemStack.getItem().getDamageSource(this)).orElse(getDamageSources().mobAttack(this));
/* 1372 */     f = EnchantmentHelper.getDamage(world, itemStack, target, damageSource, f);
/* 1373 */     f += itemStack.getItem().getBonusAttackDamage(target, f, damageSource);
/* 1374 */     boolean bl = target.damage(world, damageSource, f);
/* 1375 */     if (bl) {
/* 1376 */       float g = getAttackKnockbackAgainst(target, damageSource);
/* 1377 */       if (g > 0.0F && target instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)target;
/* 1378 */         livingEntity.takeKnockback((g * 0.5F), MathHelper.sin(getYaw() * 0.017453292F), -MathHelper.cos(getYaw() * 0.017453292F));
/* 1379 */         setVelocity(getVelocity().multiply(0.6D, 1.0D, 0.6D)); }
/*      */ 
/*      */       
/* 1382 */       if (target instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)target;
/* 1383 */         itemStack.postHit(livingEntity, this); }
/*      */ 
/*      */       
/* 1386 */       EnchantmentHelper.onTargetDamaged(world, target, damageSource);
/* 1387 */       onAttacking(target);
/* 1388 */       playAttackSound();
/*      */     } 
/*      */     
/* 1391 */     return bl;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void playAttackSound() {}
/*      */   
/*      */   protected boolean isAffectedByDaylight() {
/* 1398 */     if (getWorld().isDay() && !(getWorld()).isClient) {
/* 1399 */       float f = getBrightnessAtEyes();
/* 1400 */       BlockPos blockPos = BlockPos.ofFloored(getX(), getEyeY(), getZ());
/* 1401 */       boolean bl = (isTouchingWaterOrRain() || this.inPowderSnow || this.wasInPowderSnow);
/* 1402 */       if (f > 0.5F && this.random.nextFloat() * 30.0F < (f - 0.4F) * 2.0F && !bl && getWorld().isSkyVisible(blockPos)) {
/* 1403 */         return true;
/*      */       }
/*      */     } 
/*      */     
/* 1407 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void swimUpward(TagKey<Fluid> fluid) {
/* 1412 */     if (getNavigation().canSwim()) {
/* 1413 */       super.swimUpward(fluid);
/*      */     } else {
/* 1415 */       setVelocity(getVelocity().add(0.0D, 0.3D, 0.0D));
/*      */     } 
/*      */   }
/*      */   
/*      */   @VisibleForTesting
/*      */   public void clearGoalsAndTasks() {
/* 1421 */     clearGoals(goal -> true);
/* 1422 */     getBrain().clear();
/*      */   }
/*      */   
/*      */   public void clearGoals(Predicate<Goal> predicate) {
/* 1426 */     this.goalSelector.clear(predicate);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void removeFromDimension() {
/* 1431 */     super.removeFromDimension();
/*      */     
/* 1433 */     for (EquipmentSlot equipmentSlot : EquipmentSlot.VALUES) {
/* 1434 */       ItemStack itemStack = getEquippedStack(equipmentSlot);
/* 1435 */       if (!itemStack.isEmpty()) {
/* 1436 */         itemStack.setCount(0);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public ItemStack getPickBlockStack() {
/* 1444 */     SpawnEggItem spawnEggItem = SpawnEggItem.forEntity(getType());
/* 1445 */     return (spawnEggItem == null) ? null : new ItemStack((ItemConvertible)spawnEggItem);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void updateAttribute(RegistryEntry<EntityAttribute> attribute) {
/* 1450 */     super.updateAttribute(attribute);
/* 1451 */     if (attribute.matches(EntityAttributes.FOLLOW_RANGE) || attribute.matches(EntityAttributes.TEMPT_RANGE))
/* 1452 */       getNavigation().updateRange(); 
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\MobEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */