/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import com.google.common.annotations.VisibleForTesting;
/*     */ import java.time.LocalDate;
/*     */ import java.time.temporal.ChronoField;
/*     */ import java.util.List;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityDimensions;
/*     */ import net.minecraft.entity.EntityPose;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.SpawnRestriction;
/*     */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.BreakDoorGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.LookAroundGoal;
/*     */ import net.minecraft.entity.ai.goal.LookAtEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.MoveThroughVillageGoal;
/*     */ import net.minecraft.entity.ai.goal.RevengeGoal;
/*     */ import net.minecraft.entity.ai.goal.StepAndDestroyBlockGoal;
/*     */ import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
/*     */ import net.minecraft.entity.ai.goal.ZombieAttackGoal;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributeInstance;
/*     */ import net.minecraft.entity.attribute.EntityAttributeModifier;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.conversion.EntityConversionContext;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.passive.ChickenEntity;
/*     */ import net.minecraft.entity.passive.IronGolemEntity;
/*     */ import net.minecraft.entity.passive.MerchantEntity;
/*     */ import net.minecraft.entity.passive.TurtleEntity;
/*     */ import net.minecraft.entity.passive.VillagerEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.predicate.entity.EntityPredicates;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.Difficulty;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ZombieEntity
/*     */   extends HostileEntity
/*     */ {
/*  92 */   private static final Identifier BABY_SPEED_MODIFIER_ID = Identifier.ofVanilla("baby"); private static final EntityAttributeModifier BABY_SPEED_BONUS = new EntityAttributeModifier(BABY_SPEED_MODIFIER_ID, 0.5D, EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE); private static final Identifier REINFORCEMENT_CALLER_CHARGE_MODIFIER_ID = Identifier.ofVanilla("reinforcement_caller_charge"); private static final EntityAttributeModifier REINFORCEMENT_CALLEE_CHARGE_REINFORCEMENT_BONUS = new EntityAttributeModifier(Identifier.ofVanilla("reinforcement_callee_charge"), -0.05000000074505806D, EntityAttributeModifier.Operation.ADD_VALUE); private static final Identifier LEADER_ZOMBIE_BONUS_MODIFIER_ID = Identifier.ofVanilla("leader_zombie_bonus"); private static final Identifier ZOMBIE_RANDOM_SPAWN_BONUS_MODIFIER_ID = Identifier.ofVanilla("zombie_random_spawn_bonus"); private static final TrackedData<Boolean> BABY = DataTracker.registerData(ZombieEntity.class, TrackedDataHandlerRegistry.BOOLEAN); private static final TrackedData<Integer> ZOMBIE_TYPE = DataTracker.registerData(ZombieEntity.class, TrackedDataHandlerRegistry.INTEGER); private static final TrackedData<Boolean> CONVERTING_IN_WATER = DataTracker.registerData(ZombieEntity.class, TrackedDataHandlerRegistry.BOOLEAN); public static final float field_30519 = 0.05F; public static final int field_30515 = 50; public static final int field_30516 = 40; public static final int field_30517 = 7; private static final int field_57696 = -1; private static final EntityDimensions BABY_BASE_DIMENSIONS = EntityType.ZOMBIE.getDimensions().scaled(0.5F).withEyeHeight(0.93F); private static final float field_30518 = 0.1F; private static final Predicate<Difficulty> DOOR_BREAK_DIFFICULTY_CHECKER; static { DOOR_BREAK_DIFFICULTY_CHECKER = (difficulty -> (difficulty == Difficulty.HARD)); }
/*     */   
/*     */   private static final boolean DEFAULT_IS_BABY = false; private static final boolean DEFAULT_CAN_BREAK_DOORS = false;
/*     */   private static final int DEFAULT_IN_WATER_TIME = 0;
/*     */   private final BreakDoorGoal breakDoorsGoal;
/*     */   private boolean canBreakDoors;
/*     */   private int inWaterTime;
/*     */   private int ticksUntilWaterConversion;
/*     */   
/*     */   public ZombieEntity(EntityType<? extends ZombieEntity> entityType, World world) {
/* 102 */     super((EntityType)entityType, world); this.breakDoorsGoal = new BreakDoorGoal(this, DOOR_BREAK_DIFFICULTY_CHECKER); this.canBreakDoors = false; this.inWaterTime = 0;
/*     */   }
/*     */   
/*     */   public ZombieEntity(World world) {
/* 106 */     this(EntityType.ZOMBIE, world);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initGoals() {
/* 111 */     this.goalSelector.add(4, (Goal)new DestroyEggGoal(this, this, 1.0D, 3));
/* 112 */     this.goalSelector.add(8, (Goal)new LookAtEntityGoal(this, PlayerEntity.class, 8.0F));
/* 113 */     this.goalSelector.add(8, (Goal)new LookAroundGoal(this));
/* 114 */     initCustomGoals();
/*     */   }
/*     */   
/*     */   protected void initCustomGoals() {
/* 118 */     this.goalSelector.add(2, (Goal)new ZombieAttackGoal(this, 1.0D, false));
/* 119 */     this.goalSelector.add(6, (Goal)new MoveThroughVillageGoal(this, 1.0D, true, 4, this::canBreakDoors));
/* 120 */     this.goalSelector.add(7, (Goal)new WanderAroundFarGoal(this, 1.0D));
/* 121 */     this.targetSelector.add(1, (Goal)(new RevengeGoal(this, new Class[0])).setGroupRevenge(new Class[] { ZombifiedPiglinEntity.class }));
/* 122 */     this.targetSelector.add(2, (Goal)new ActiveTargetGoal(this, PlayerEntity.class, true));
/* 123 */     this.targetSelector.add(3, (Goal)new ActiveTargetGoal(this, MerchantEntity.class, false));
/* 124 */     this.targetSelector.add(3, (Goal)new ActiveTargetGoal(this, IronGolemEntity.class, true));
/* 125 */     this.targetSelector.add(5, (Goal)new ActiveTargetGoal(this, TurtleEntity.class, 10, true, false, TurtleEntity.BABY_TURTLE_ON_LAND_FILTER));
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createZombieAttributes() {
/* 129 */     return HostileEntity.createHostileAttributes()
/* 130 */       .add(EntityAttributes.FOLLOW_RANGE, 35.0D)
/* 131 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.23000000417232513D)
/* 132 */       .add(EntityAttributes.ATTACK_DAMAGE, 3.0D)
/* 133 */       .add(EntityAttributes.ARMOR, 2.0D)
/* 134 */       .add(EntityAttributes.SPAWN_REINFORCEMENTS);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 139 */     super.initDataTracker(builder);
/* 140 */     builder.add(BABY, Boolean.valueOf(false));
/* 141 */     builder.add(ZOMBIE_TYPE, Integer.valueOf(0));
/* 142 */     builder.add(CONVERTING_IN_WATER, Boolean.valueOf(false));
/*     */   }
/*     */   
/*     */   public boolean isConvertingInWater() {
/* 146 */     return ((Boolean)getDataTracker().get(CONVERTING_IN_WATER)).booleanValue();
/*     */   }
/*     */   
/*     */   public boolean canBreakDoors() {
/* 150 */     return this.canBreakDoors;
/*     */   }
/*     */   
/*     */   public void setCanBreakDoors(boolean canBreakDoors) {
/* 154 */     if (this.navigation.canControlOpeningDoors()) {
/* 155 */       if (this.canBreakDoors != canBreakDoors) {
/* 156 */         this.canBreakDoors = canBreakDoors;
/* 157 */         this.navigation.setCanOpenDoors(canBreakDoors);
/* 158 */         if (canBreakDoors) {
/* 159 */           this.goalSelector.add(1, (Goal)this.breakDoorsGoal);
/*     */         } else {
/* 161 */           this.goalSelector.remove((Goal)this.breakDoorsGoal);
/*     */         } 
/*     */       } 
/* 164 */     } else if (this.canBreakDoors) {
/* 165 */       this.goalSelector.remove((Goal)this.breakDoorsGoal);
/* 166 */       this.canBreakDoors = false;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isBaby() {
/* 172 */     return ((Boolean)getDataTracker().get(BABY)).booleanValue();
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getExperienceToDrop(ServerWorld world) {
/* 177 */     if (isBaby()) {
/* 178 */       this.experiencePoints = (int)(this.experiencePoints * 2.5D);
/*     */     }
/*     */     
/* 181 */     return super.getExperienceToDrop(world);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBaby(boolean baby) {
/* 186 */     getDataTracker().set(BABY, Boolean.valueOf(baby));
/* 187 */     if (getWorld() != null && !(getWorld()).isClient) {
/* 188 */       EntityAttributeInstance entityAttributeInstance = getAttributeInstance(EntityAttributes.MOVEMENT_SPEED);
/* 189 */       entityAttributeInstance.removeModifier(BABY_SPEED_MODIFIER_ID);
/* 190 */       if (baby) {
/* 191 */         entityAttributeInstance.addTemporaryModifier(BABY_SPEED_BONUS);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTrackedDataSet(TrackedData<?> data) {
/* 198 */     if (BABY.equals(data)) {
/* 199 */       calculateDimensions();
/*     */     }
/*     */     
/* 202 */     super.onTrackedDataSet(data);
/*     */   }
/*     */   
/*     */   protected boolean canConvertInWater() {
/* 206 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 211 */     if (!(getWorld()).isClient && isAlive() && !isAiDisabled()) {
/* 212 */       if (isConvertingInWater()) {
/* 213 */         this.ticksUntilWaterConversion--;
/* 214 */         if (this.ticksUntilWaterConversion < 0) {
/* 215 */           convertInWater();
/*     */         }
/* 217 */       } else if (canConvertInWater()) {
/* 218 */         if (isSubmergedIn(FluidTags.WATER)) {
/* 219 */           this.inWaterTime++;
/* 220 */           if (this.inWaterTime >= 600) {
/* 221 */             setTicksUntilWaterConversion(300);
/*     */           }
/*     */         } else {
/* 224 */           this.inWaterTime = -1;
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/* 229 */     super.tick();
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/* 234 */     if (isAlive()) {
/* 235 */       boolean bl = (burnsInDaylight() && isAffectedByDaylight());
/* 236 */       if (bl) {
/* 237 */         ItemStack itemStack = getEquippedStack(EquipmentSlot.HEAD);
/* 238 */         if (!itemStack.isEmpty()) {
/* 239 */           if (itemStack.isDamageable()) {
/* 240 */             Item item = itemStack.getItem();
/* 241 */             itemStack.setDamage(itemStack.getDamage() + this.random.nextInt(2));
/* 242 */             if (itemStack.getDamage() >= itemStack.getMaxDamage()) {
/* 243 */               sendEquipmentBreakStatus(item, EquipmentSlot.HEAD);
/* 244 */               equipStack(EquipmentSlot.HEAD, ItemStack.EMPTY);
/*     */             } 
/*     */           } 
/*     */           
/* 248 */           bl = false;
/*     */         } 
/*     */         
/* 251 */         if (bl) {
/* 252 */           setOnFireFor(8.0F);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 257 */     super.tickMovement();
/*     */   }
/*     */   
/*     */   private void setTicksUntilWaterConversion(int ticksUntilWaterConversion) {
/* 261 */     this.ticksUntilWaterConversion = ticksUntilWaterConversion;
/* 262 */     getDataTracker().set(CONVERTING_IN_WATER, Boolean.valueOf(true));
/*     */   }
/*     */   
/*     */   protected void convertInWater() {
/* 266 */     convertTo(EntityType.DROWNED);
/* 267 */     if (!isSilent()) {
/* 268 */       getWorld().syncWorldEvent(null, 1040, getBlockPos(), 0);
/*     */     }
/*     */   }
/*     */   
/*     */   protected void convertTo(EntityType<? extends ZombieEntity> entityType) {
/* 273 */     convertTo(entityType, EntityConversionContext.create(this, true, true), newZombie -> newZombie.applyAttributeModifiers(newZombie.getWorld().getLocalDifficulty(newZombie.getBlockPos()).getClampedLocalDifficulty()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @VisibleForTesting
/*     */   public boolean infectVillager(ServerWorld world, VillagerEntity villager) {
/* 282 */     ZombieVillagerEntity zombieVillagerEntity = (ZombieVillagerEntity)villager.convertTo(EntityType.ZOMBIE_VILLAGER, EntityConversionContext.create((MobEntity)villager, true, true), zombieVillager -> {
/*     */           zombieVillager.initialize((ServerWorldAccess)serverWorld, serverWorld.getLocalDifficulty(zombieVillager.getBlockPos()), SpawnReason.CONVERSION, new ZombieData(false, true));
/*     */           
/*     */           zombieVillager.setVillagerData(villagerEntity.getVillagerData());
/*     */           
/*     */           zombieVillager.setGossip(villagerEntity.getGossip().copy());
/*     */           zombieVillager.setOfferData(villagerEntity.getOffers().copy());
/*     */           zombieVillager.setExperience(villagerEntity.getExperience());
/*     */           if (!isSilent()) {
/*     */             serverWorld.syncWorldEvent(null, 1026, getBlockPos(), 0);
/*     */           }
/*     */         });
/* 294 */     return (zombieVillagerEntity != null);
/*     */   }
/*     */   
/*     */   protected boolean burnsInDaylight() {
/* 298 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 303 */     if (!super.damage(world, source, amount)) {
/* 304 */       return false;
/*     */     }
/* 306 */     LivingEntity livingEntity = getTarget();
/* 307 */     if (livingEntity == null && source.getAttacker() instanceof LivingEntity) {
/* 308 */       livingEntity = (LivingEntity)source.getAttacker();
/*     */     }
/*     */     
/* 311 */     if (livingEntity != null && world.getDifficulty() == Difficulty.HARD && this.random.nextFloat() < getAttributeValue(EntityAttributes.SPAWN_REINFORCEMENTS) && world.getGameRules().getBoolean(GameRules.DO_MOB_SPAWNING)) {
/*     */ 
/*     */ 
/*     */       
/* 315 */       int i = MathHelper.floor(getX());
/* 316 */       int j = MathHelper.floor(getY());
/* 317 */       int k = MathHelper.floor(getZ());
/* 318 */       EntityType<? extends ZombieEntity> entityType = getType();
/* 319 */       ZombieEntity zombieEntity = (ZombieEntity)entityType.create((World)world, SpawnReason.REINFORCEMENT);
/* 320 */       if (zombieEntity == null) {
/* 321 */         return true;
/*     */       }
/*     */       
/* 324 */       for (int l = 0; l < 50; l++) {
/* 325 */         int m = i + MathHelper.nextInt(this.random, 7, 40) * MathHelper.nextInt(this.random, -1, 1);
/* 326 */         int n = j + MathHelper.nextInt(this.random, 7, 40) * MathHelper.nextInt(this.random, -1, 1);
/* 327 */         int o = k + MathHelper.nextInt(this.random, 7, 40) * MathHelper.nextInt(this.random, -1, 1);
/* 328 */         BlockPos blockPos = new BlockPos(m, n, o);
/* 329 */         if (SpawnRestriction.isSpawnPosAllowed(entityType, (WorldView)world, blockPos) && 
/* 330 */           SpawnRestriction.canSpawn(entityType, (ServerWorldAccess)world, SpawnReason.REINFORCEMENT, blockPos, world.random)) {
/* 331 */           zombieEntity.setPosition(m, n, o);
/* 332 */           if (!world.isPlayerInRange(m, n, o, 7.0D) && world.doesNotIntersectEntities((Entity)zombieEntity) && world.isSpaceEmpty((Entity)zombieEntity) && (zombieEntity.canSpawnAsReinforcementInFluid() || !world.containsFluid(zombieEntity.getBoundingBox()))) {
/*     */ 
/*     */ 
/*     */             
/* 336 */             zombieEntity.setTarget(livingEntity);
/* 337 */             zombieEntity.initialize((ServerWorldAccess)world, world.getLocalDifficulty(zombieEntity.getBlockPos()), SpawnReason.REINFORCEMENT, (EntityData)null);
/* 338 */             world.spawnEntityAndPassengers((Entity)zombieEntity);
/* 339 */             EntityAttributeInstance entityAttributeInstance = getAttributeInstance(EntityAttributes.SPAWN_REINFORCEMENTS);
/* 340 */             EntityAttributeModifier entityAttributeModifier = entityAttributeInstance.getModifier(REINFORCEMENT_CALLER_CHARGE_MODIFIER_ID);
/* 341 */             double d = (entityAttributeModifier != null) ? entityAttributeModifier.value() : 0.0D;
/* 342 */             entityAttributeInstance.removeModifier(REINFORCEMENT_CALLER_CHARGE_MODIFIER_ID);
/* 343 */             entityAttributeInstance.addPersistentModifier(new EntityAttributeModifier(REINFORCEMENT_CALLER_CHARGE_MODIFIER_ID, d - 0.05D, EntityAttributeModifier.Operation.ADD_VALUE));
/*     */ 
/*     */             
/* 346 */             zombieEntity.getAttributeInstance(EntityAttributes.SPAWN_REINFORCEMENTS).addPersistentModifier(REINFORCEMENT_CALLEE_CHARGE_REINFORCEMENT_BONUS);
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 353 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean tryAttack(ServerWorld world, Entity target) {
/* 359 */     boolean bl = super.tryAttack(world, target);
/* 360 */     if (bl) {
/* 361 */       float f = getWorld().getLocalDifficulty(getBlockPos()).getLocalDifficulty();
/* 362 */       if (getMainHandStack().isEmpty() && isOnFire() && this.random.nextFloat() < f * 0.3F) {
/* 363 */         target.setOnFireFor((2 * (int)f));
/*     */       }
/*     */     } 
/*     */     
/* 367 */     return bl;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 372 */     return SoundEvents.ENTITY_ZOMBIE_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 377 */     return SoundEvents.ENTITY_ZOMBIE_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 382 */     return SoundEvents.ENTITY_ZOMBIE_DEATH;
/*     */   }
/*     */   
/*     */   protected SoundEvent getStepSound() {
/* 386 */     return SoundEvents.ENTITY_ZOMBIE_STEP;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playStepSound(BlockPos pos, BlockState state) {
/* 391 */     playSound(getStepSound(), 0.15F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityType<? extends ZombieEntity> getType() {
/* 396 */     return super.getType();
/*     */   }
/*     */   
/*     */   protected boolean canSpawnAsReinforcementInFluid() {
/* 400 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initEquipment(Random random, LocalDifficulty localDifficulty) {
/* 405 */     super.initEquipment(random, localDifficulty);
/* 406 */     if (random.nextFloat() < ((getWorld().getDifficulty() == Difficulty.HARD) ? 0.05F : 0.01F)) {
/* 407 */       int i = random.nextInt(3);
/* 408 */       if (i == 0) {
/* 409 */         equipStack(EquipmentSlot.MAINHAND, new ItemStack((ItemConvertible)Items.IRON_SWORD));
/*     */       } else {
/* 411 */         equipStack(EquipmentSlot.MAINHAND, new ItemStack((ItemConvertible)Items.IRON_SHOVEL));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 418 */     super.writeCustomData(view);
/* 419 */     view.putBoolean("IsBaby", isBaby());
/* 420 */     view.putBoolean("CanBreakDoors", canBreakDoors());
/* 421 */     view.putInt("InWaterTime", isTouchingWater() ? this.inWaterTime : -1);
/* 422 */     view.putInt("DrownedConversionTime", isConvertingInWater() ? this.ticksUntilWaterConversion : -1);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 427 */     super.readCustomData(view);
/* 428 */     setBaby(view.getBoolean("IsBaby", false));
/* 429 */     setCanBreakDoors(view.getBoolean("CanBreakDoors", false));
/* 430 */     this.inWaterTime = view.getInt("InWaterTime", 0);
/* 431 */     int i = view.getInt("DrownedConversionTime", -1);
/* 432 */     if (i != -1) {
/* 433 */       setTicksUntilWaterConversion(i);
/*     */     } else {
/* 435 */       getDataTracker().set(CONVERTING_IN_WATER, Boolean.valueOf(false));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean onKilledOther(ServerWorld world, LivingEntity other) {
/* 441 */     boolean bl = super.onKilledOther(world, other);
/* 442 */     if ((world.getDifficulty() == Difficulty.NORMAL || world.getDifficulty() == Difficulty.HARD) && other instanceof VillagerEntity) { VillagerEntity villagerEntity = (VillagerEntity)other;
/* 443 */       if (world.getDifficulty() != Difficulty.HARD && this.random.nextBoolean()) {
/* 444 */         return bl;
/*     */       }
/*     */       
/* 447 */       if (infectVillager(world, villagerEntity)) {
/* 448 */         bl = false;
/*     */       } }
/*     */ 
/*     */     
/* 452 */     return bl;
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions getBaseDimensions(EntityPose pose) {
/* 457 */     return isBaby() ? BABY_BASE_DIMENSIONS : super.getBaseDimensions(pose);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canPickupItem(ItemStack stack) {
/* 462 */     return (stack.isIn(ItemTags.EGGS) && isBaby() && hasVehicle()) ? false : super.canPickupItem(stack);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canGather(ServerWorld world, ItemStack stack) {
/* 467 */     return stack.isOf(Items.GLOW_INK_SAC) ? false : super.canGather(world, stack);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 473 */     Random random = world.getRandom();
/* 474 */     entityData = super.initialize(world, difficulty, spawnReason, entityData);
/* 475 */     float f = difficulty.getClampedLocalDifficulty();
/* 476 */     if (spawnReason != SpawnReason.CONVERSION) {
/* 477 */       setCanPickUpLoot((random.nextFloat() < 0.55F * f));
/*     */     }
/*     */     
/* 480 */     if (entityData == null) {
/* 481 */       entityData = new ZombieData(shouldBeBaby(random), true);
/*     */     }
/*     */     
/* 484 */     if (entityData instanceof ZombieData) { ZombieData zombieData = (ZombieData)entityData;
/* 485 */       if (zombieData.baby) {
/* 486 */         setBaby(true);
/* 487 */         if (zombieData.tryChickenJockey) {
/* 488 */           if (random.nextFloat() < 0.05D) {
/* 489 */             List<ChickenEntity> list = world.getEntitiesByClass(ChickenEntity.class, getBoundingBox().expand(5.0D, 3.0D, 5.0D), EntityPredicates.NOT_MOUNTED);
/* 490 */             if (!list.isEmpty()) {
/* 491 */               ChickenEntity chickenEntity = list.get(0);
/* 492 */               chickenEntity.setHasJockey(true);
/* 493 */               startRiding((Entity)chickenEntity);
/*     */             } 
/* 495 */           } else if (random.nextFloat() < 0.05D) {
/* 496 */             ChickenEntity chickenEntity2 = (ChickenEntity)EntityType.CHICKEN.create(getWorld(), SpawnReason.JOCKEY);
/* 497 */             if (chickenEntity2 != null) {
/* 498 */               chickenEntity2.refreshPositionAndAngles(getX(), getY(), getZ(), getYaw(), 0.0F);
/* 499 */               chickenEntity2.initialize(world, difficulty, SpawnReason.JOCKEY, null);
/* 500 */               chickenEntity2.setHasJockey(true);
/* 501 */               startRiding((Entity)chickenEntity2);
/* 502 */               world.spawnEntity((Entity)chickenEntity2);
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } 
/*     */       
/* 508 */       setCanBreakDoors((random.nextFloat() < f * 0.1F));
/* 509 */       if (spawnReason != SpawnReason.CONVERSION) {
/* 510 */         initEquipment(random, difficulty);
/* 511 */         updateEnchantments(world, random, difficulty);
/*     */       }  }
/*     */ 
/*     */     
/* 515 */     if (getEquippedStack(EquipmentSlot.HEAD).isEmpty()) {
/* 516 */       LocalDate localDate = LocalDate.now();
/* 517 */       int i = localDate.get(ChronoField.DAY_OF_MONTH);
/* 518 */       int j = localDate.get(ChronoField.MONTH_OF_YEAR);
/* 519 */       if (j == 10 && i == 31 && random.nextFloat() < 0.25F) {
/* 520 */         equipStack(EquipmentSlot.HEAD, new ItemStack((random.nextFloat() < 0.1F) ? (ItemConvertible)Blocks.JACK_O_LANTERN : (ItemConvertible)Blocks.CARVED_PUMPKIN));
/* 521 */         setEquipmentDropChance(EquipmentSlot.HEAD, 0.0F);
/*     */       } 
/*     */     } 
/*     */     
/* 525 */     applyAttributeModifiers(f);
/* 526 */     return entityData;
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public void setInWaterTime(int inWaterTime) {
/* 531 */     this.inWaterTime = inWaterTime;
/*     */   }
/*     */   
/*     */   @VisibleForTesting
/*     */   public void setTicksUntilWaterConversionDirect(int ticksUntilWaterConversion) {
/* 536 */     this.ticksUntilWaterConversion = ticksUntilWaterConversion;
/*     */   }
/*     */   
/*     */   public static boolean shouldBeBaby(Random random) {
/* 540 */     return (random.nextFloat() < 0.05F);
/*     */   }
/*     */   
/*     */   protected void applyAttributeModifiers(float chanceMultiplier) {
/* 544 */     initAttributes();
/* 545 */     getAttributeInstance(EntityAttributes.KNOCKBACK_RESISTANCE).overwritePersistentModifier(new EntityAttributeModifier(RANDOM_SPAWN_BONUS_MODIFIER_ID, this.random.nextDouble() * 0.05000000074505806D, EntityAttributeModifier.Operation.ADD_VALUE));
/*     */ 
/*     */ 
/*     */     
/* 549 */     double d = this.random.nextDouble() * 1.5D * chanceMultiplier;
/* 550 */     if (d > 1.0D) {
/* 551 */       getAttributeInstance(EntityAttributes.FOLLOW_RANGE).overwritePersistentModifier(new EntityAttributeModifier(ZOMBIE_RANDOM_SPAWN_BONUS_MODIFIER_ID, d, EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
/*     */     }
/*     */ 
/*     */     
/* 555 */     if (this.random.nextFloat() < chanceMultiplier * 0.05F) {
/* 556 */       getAttributeInstance(EntityAttributes.SPAWN_REINFORCEMENTS).overwritePersistentModifier(new EntityAttributeModifier(LEADER_ZOMBIE_BONUS_MODIFIER_ID, this.random.nextDouble() * 0.25D + 0.5D, EntityAttributeModifier.Operation.ADD_VALUE));
/*     */ 
/*     */ 
/*     */       
/* 560 */       getAttributeInstance(EntityAttributes.MAX_HEALTH).overwritePersistentModifier(new EntityAttributeModifier(LEADER_ZOMBIE_BONUS_MODIFIER_ID, this.random.nextDouble() * 3.0D + 1.0D, EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
/*     */ 
/*     */ 
/*     */       
/* 564 */       setCanBreakDoors(true);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void initAttributes() {
/* 569 */     getAttributeInstance(EntityAttributes.SPAWN_REINFORCEMENTS).setBaseValue(this.random.nextDouble() * 0.10000000149011612D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void dropEquipment(ServerWorld world, DamageSource source, boolean causedByPlayer) {
/* 574 */     super.dropEquipment(world, source, causedByPlayer);
/* 575 */     Entity entity = source.getAttacker(); if (entity instanceof CreeperEntity) { CreeperEntity creeperEntity = (CreeperEntity)entity; if (creeperEntity.shouldDropHead()) {
/* 576 */         ItemStack itemStack = getSkull();
/* 577 */         if (!itemStack.isEmpty()) {
/* 578 */           creeperEntity.onHeadDropped();
/* 579 */           dropStack(world, itemStack);
/*     */         } 
/*     */       }  }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected ItemStack getSkull() {
/* 588 */     return new ItemStack((ItemConvertible)Items.ZOMBIE_HEAD);
/*     */   }
/*     */   
/*     */   private class DestroyEggGoal extends StepAndDestroyBlockGoal {
/*     */     DestroyEggGoal(ZombieEntity zombieEntity, PathAwareEntity mob, double speed, int maxYDifference) {
/* 593 */       super(Blocks.TURTLE_EGG, mob, speed, maxYDifference);
/*     */     }
/*     */ 
/*     */     
/*     */     public void tickStepping(WorldAccess world, BlockPos pos) {
/* 598 */       world.playSound(null, pos, SoundEvents.ENTITY_ZOMBIE_DESTROY_EGG, SoundCategory.HOSTILE, 0.5F, 0.9F + ZombieEntity.method_7210(this.field_7437).nextFloat() * 0.2F);
/*     */     }
/*     */ 
/*     */     
/*     */     public void onDestroyBlock(World world, BlockPos pos) {
/* 603 */       world.playSound(null, pos, SoundEvents.ENTITY_TURTLE_EGG_BREAK, SoundCategory.BLOCKS, 0.7F, 0.9F + world.random.nextFloat() * 0.2F);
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
/*     */     public double getDesiredDistanceToTarget() {
/* 619 */       return 1.14D;
/*     */     }
/*     */   }
/*     */   
/*     */   public static class ZombieData implements EntityData {
/*     */     public final boolean baby;
/*     */     public final boolean tryChickenJockey;
/*     */     
/*     */     public ZombieData(boolean baby, boolean tryChickenJockey) {
/*     */       this.baby = baby;
/*     */       this.tryChickenJockey = tryChickenJockey;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\ZombieEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */