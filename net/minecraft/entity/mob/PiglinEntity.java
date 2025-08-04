/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.component.EnchantmentEffectComponentTypes;
/*     */ import net.minecraft.enchantment.EnchantmentHelper;
/*     */ import net.minecraft.entity.CrossbowUser;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityDimensions;
/*     */ import net.minecraft.entity.EntityPose;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.InventoryOwner;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.sensor.Sensor;
/*     */ import net.minecraft.entity.ai.brain.sensor.SensorType;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributeInstance;
/*     */ import net.minecraft.entity.attribute.EntityAttributeModifier;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.inventory.SimpleInventory;
/*     */ import net.minecraft.item.CrossbowItem;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.item.RangedWeaponItem;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.annotation.Debug;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.profiler.Profiler;
/*     */ import net.minecraft.util.profiler.Profilers;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PiglinEntity
/*     */   extends AbstractPiglinEntity
/*     */   implements CrossbowUser, InventoryOwner
/*     */ {
/*     */   private static final TrackedData<Boolean> BABY = DataTracker.registerData(PiglinEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final TrackedData<Boolean> CHARGING = DataTracker.registerData(PiglinEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final TrackedData<Boolean> DANCING = DataTracker.registerData(PiglinEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final Identifier BABY_SPEED_BOOST_ID = Identifier.ofVanilla("baby");
/*     */   private static final EntityAttributeModifier BABY_SPEED_BOOST = new EntityAttributeModifier(BABY_SPEED_BOOST_ID, 0.20000000298023224D, EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE);
/*     */   private static final int field_30548 = 16;
/*     */   private static final float field_30549 = 0.35F;
/*     */   private static final int field_30550 = 5;
/*     */   private static final float field_30552 = 0.1F;
/*     */   private static final int field_30553 = 3;
/*     */   private static final float field_30554 = 0.2F;
/*     */   private static final EntityDimensions BABY_BASE_DIMENSIONS = EntityType.PIGLIN.getDimensions().scaled(0.5F).withEyeHeight(0.97F);
/*     */   private static final double field_30556 = 0.5D;
/*     */   private static final boolean DEFAULT_IS_BABY = false;
/*     */   private static final boolean DEFAULT_CANNOT_HUNT = false;
/*     */   private final SimpleInventory inventory;
/*     */   private boolean cannotHunt;
/*     */   protected static final ImmutableList<SensorType<? extends Sensor<? super PiglinEntity>>> SENSOR_TYPES = ImmutableList.of(SensorType.NEAREST_LIVING_ENTITIES, SensorType.NEAREST_PLAYERS, SensorType.NEAREST_ITEMS, SensorType.HURT_BY, SensorType.PIGLIN_SPECIFIC_SENSOR);
/*     */   protected static final ImmutableList<MemoryModuleType<?>> MEMORY_MODULE_TYPES = ImmutableList.of(MemoryModuleType.LOOK_TARGET, MemoryModuleType.DOORS_TO_CLOSE, MemoryModuleType.MOBS, MemoryModuleType.VISIBLE_MOBS, MemoryModuleType.NEAREST_VISIBLE_PLAYER, MemoryModuleType.NEAREST_VISIBLE_TARGETABLE_PLAYER, MemoryModuleType.NEAREST_VISIBLE_ADULT_PIGLINS, MemoryModuleType.NEARBY_ADULT_PIGLINS, MemoryModuleType.NEAREST_VISIBLE_WANTED_ITEM, MemoryModuleType.ITEM_PICKUP_COOLDOWN_TICKS, MemoryModuleType.HURT_BY, MemoryModuleType.HURT_BY_ENTITY, (Object[])new MemoryModuleType[] { 
/*     */         MemoryModuleType.WALK_TARGET, MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE, MemoryModuleType.ATTACK_TARGET, MemoryModuleType.ATTACK_COOLING_DOWN, MemoryModuleType.INTERACTION_TARGET, MemoryModuleType.PATH, MemoryModuleType.ANGRY_AT, MemoryModuleType.UNIVERSAL_ANGER, MemoryModuleType.AVOID_TARGET, MemoryModuleType.ADMIRING_ITEM, 
/*     */         MemoryModuleType.TIME_TRYING_TO_REACH_ADMIRE_ITEM, MemoryModuleType.ADMIRING_DISABLED, MemoryModuleType.DISABLE_WALK_TO_ADMIRE_ITEM, MemoryModuleType.CELEBRATE_LOCATION, MemoryModuleType.DANCING, MemoryModuleType.HUNTED_RECENTLY, MemoryModuleType.NEAREST_VISIBLE_BABY_HOGLIN, MemoryModuleType.NEAREST_VISIBLE_NEMESIS, MemoryModuleType.NEAREST_VISIBLE_ZOMBIFIED, MemoryModuleType.RIDE_TARGET, 
/*     */         MemoryModuleType.VISIBLE_ADULT_PIGLIN_COUNT, MemoryModuleType.VISIBLE_ADULT_HOGLIN_COUNT, MemoryModuleType.NEAREST_VISIBLE_HUNTABLE_HOGLIN, MemoryModuleType.NEAREST_TARGETABLE_PLAYER_NOT_WEARING_GOLD, MemoryModuleType.NEAREST_PLAYER_HOLDING_WANTED_ITEM, MemoryModuleType.ATE_RECENTLY, MemoryModuleType.NEAREST_REPELLENT });
/*     */   
/*     */   public PiglinEntity(EntityType<? extends AbstractPiglinEntity> entityType, World world) {
/* 128 */     super(entityType, world); this.inventory = new SimpleInventory(8); this.cannotHunt = false;
/* 129 */     this.experiencePoints = 5;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 134 */     super.writeCustomData(view);
/* 135 */     view.putBoolean("IsBaby", isBaby());
/* 136 */     view.putBoolean("CannotHunt", this.cannotHunt);
/* 137 */     writeInventory(view);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 142 */     super.readCustomData(view);
/* 143 */     setBaby(view.getBoolean("IsBaby", false));
/* 144 */     setCannotHunt(view.getBoolean("CannotHunt", false));
/* 145 */     readInventory(view);
/*     */   }
/*     */ 
/*     */   
/*     */   @Debug
/*     */   public SimpleInventory getInventory() {
/* 151 */     return this.inventory;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void dropEquipment(ServerWorld world, DamageSource source, boolean causedByPlayer) {
/* 156 */     super.dropEquipment(world, source, causedByPlayer);
/* 157 */     Entity entity = source.getAttacker(); if (entity instanceof CreeperEntity) { CreeperEntity creeperEntity = (CreeperEntity)entity; if (creeperEntity.shouldDropHead()) {
/* 158 */         ItemStack itemStack = new ItemStack((ItemConvertible)Items.PIGLIN_HEAD);
/* 159 */         creeperEntity.onHeadDropped();
/* 160 */         dropStack(world, itemStack);
/*     */       }  }
/*     */     
/* 163 */     this.inventory.clearToList().forEach(stack -> dropStack(serverWorld, stack));
/*     */   }
/*     */   
/*     */   protected ItemStack addItem(ItemStack stack) {
/* 167 */     return this.inventory.addStack(stack);
/*     */   }
/*     */   
/*     */   protected boolean canInsertIntoInventory(ItemStack stack) {
/* 171 */     return this.inventory.canInsert(stack);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 176 */     super.initDataTracker(builder);
/* 177 */     builder.add(BABY, Boolean.valueOf(false));
/* 178 */     builder.add(CHARGING, Boolean.valueOf(false));
/* 179 */     builder.add(DANCING, Boolean.valueOf(false));
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTrackedDataSet(TrackedData<?> data) {
/* 184 */     super.onTrackedDataSet(data);
/* 185 */     if (BABY.equals(data)) {
/* 186 */       calculateDimensions();
/*     */     }
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createPiglinAttributes() {
/* 191 */     return HostileEntity.createHostileAttributes()
/* 192 */       .add(EntityAttributes.MAX_HEALTH, 16.0D)
/* 193 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.3499999940395355D)
/* 194 */       .add(EntityAttributes.ATTACK_DAMAGE, 5.0D);
/*     */   }
/*     */   
/*     */   public static boolean canSpawn(EntityType<PiglinEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
/* 198 */     return !world.getBlockState(pos.down()).isOf(Blocks.NETHER_WART_BLOCK);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 204 */     Random random = world.getRandom();
/* 205 */     if (spawnReason != SpawnReason.STRUCTURE) {
/* 206 */       if (random.nextFloat() < 0.2F) {
/* 207 */         setBaby(true);
/* 208 */       } else if (isAdult()) {
/* 209 */         equipStack(EquipmentSlot.MAINHAND, makeInitialWeapon());
/*     */       } 
/*     */     }
/*     */     
/* 213 */     PiglinBrain.setHuntedRecently(this, world.getRandom());
/* 214 */     initEquipment(random, difficulty);
/* 215 */     updateEnchantments(world, random, difficulty);
/* 216 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isDisallowedInPeaceful() {
/* 221 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canImmediatelyDespawn(double distanceSquared) {
/* 226 */     return !isPersistent();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initEquipment(Random random, LocalDifficulty localDifficulty) {
/* 231 */     if (isAdult()) {
/* 232 */       equipAtChance(EquipmentSlot.HEAD, new ItemStack((ItemConvertible)Items.GOLDEN_HELMET), random);
/* 233 */       equipAtChance(EquipmentSlot.CHEST, new ItemStack((ItemConvertible)Items.GOLDEN_CHESTPLATE), random);
/* 234 */       equipAtChance(EquipmentSlot.LEGS, new ItemStack((ItemConvertible)Items.GOLDEN_LEGGINGS), random);
/* 235 */       equipAtChance(EquipmentSlot.FEET, new ItemStack((ItemConvertible)Items.GOLDEN_BOOTS), random);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void equipAtChance(EquipmentSlot slot, ItemStack stack, Random random) {
/* 240 */     if (random.nextFloat() < 0.1F) {
/* 241 */       equipStack(slot, stack);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected Brain.Profile<PiglinEntity> createBrainProfile() {
/* 247 */     return Brain.createProfile((Collection)MEMORY_MODULE_TYPES, (Collection)SENSOR_TYPES);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Brain<?> deserializeBrain(Dynamic<?> dynamic) {
/* 252 */     return PiglinBrain.create(this, createBrainProfile().deserialize(dynamic));
/*     */   }
/*     */ 
/*     */   
/*     */   public Brain<PiglinEntity> getBrain() {
/* 257 */     return super.getBrain();
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult interactMob(PlayerEntity player, Hand hand) {
/* 262 */     ActionResult actionResult = super.interactMob(player, hand);
/* 263 */     if (actionResult.isAccepted())
/* 264 */       return actionResult; 
/* 265 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 266 */       return PiglinBrain.playerInteract(serverWorld, this, player, hand); }
/*     */     
/* 268 */     boolean bl = (PiglinBrain.isWillingToTrade(this, player.getStackInHand(hand)) && getActivity() != PiglinActivity.ADMIRING_ITEM);
/* 269 */     return bl ? (ActionResult)ActionResult.SUCCESS : (ActionResult)ActionResult.PASS;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public EntityDimensions getBaseDimensions(EntityPose pose) {
/* 275 */     return isBaby() ? BABY_BASE_DIMENSIONS : super.getBaseDimensions(pose);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBaby(boolean baby) {
/* 280 */     getDataTracker().set(BABY, Boolean.valueOf(baby));
/* 281 */     if (!(getWorld()).isClient) {
/* 282 */       EntityAttributeInstance entityAttributeInstance = getAttributeInstance(EntityAttributes.MOVEMENT_SPEED);
/* 283 */       entityAttributeInstance.removeModifier(BABY_SPEED_BOOST.id());
/* 284 */       if (baby) {
/* 285 */         entityAttributeInstance.addTemporaryModifier(BABY_SPEED_BOOST);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isBaby() {
/* 292 */     return ((Boolean)getDataTracker().get(BABY)).booleanValue();
/*     */   }
/*     */   
/*     */   private void setCannotHunt(boolean cannotHunt) {
/* 296 */     this.cannotHunt = cannotHunt;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canHunt() {
/* 301 */     return !this.cannotHunt;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void mobTick(ServerWorld world) {
/* 306 */     Profiler profiler = Profilers.get();
/* 307 */     profiler.push("piglinBrain");
/* 308 */     getBrain().tick(world, this);
/* 309 */     profiler.pop();
/* 310 */     PiglinBrain.tickActivities(this);
/* 311 */     super.mobTick(world);
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getExperienceToDrop(ServerWorld world) {
/* 316 */     return this.experiencePoints;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void zombify(ServerWorld world) {
/* 321 */     PiglinBrain.pickupItemWithOffHand(world, this);
/* 322 */     this.inventory.clearToList().forEach(stack -> dropStack(serverWorld, stack));
/* 323 */     super.zombify(world);
/*     */   }
/*     */   
/*     */   private ItemStack makeInitialWeapon() {
/* 327 */     return (this.random.nextFloat() < 0.5D) ? new ItemStack((ItemConvertible)Items.CROSSBOW) : new ItemStack((ItemConvertible)Items.GOLDEN_SWORD);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public TagKey<Item> getPreferredWeapons() {
/* 333 */     return isBaby() ? null : ItemTags.PIGLIN_PREFERRED_WEAPONS;
/*     */   }
/*     */   
/*     */   private boolean isCharging() {
/* 337 */     return ((Boolean)this.dataTracker.get(CHARGING)).booleanValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCharging(boolean charging) {
/* 342 */     this.dataTracker.set(CHARGING, Boolean.valueOf(charging));
/*     */   }
/*     */ 
/*     */   
/*     */   public void postShoot() {
/* 347 */     this.despawnCounter = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public PiglinActivity getActivity() {
/* 352 */     if (isDancing())
/* 353 */       return PiglinActivity.DANCING; 
/* 354 */     if (PiglinBrain.isGoldenItem(getOffHandStack()))
/* 355 */       return PiglinActivity.ADMIRING_ITEM; 
/* 356 */     if (isAttacking() && isHoldingTool())
/* 357 */       return PiglinActivity.ATTACKING_WITH_MELEE_WEAPON; 
/* 358 */     if (isCharging()) {
/* 359 */       return PiglinActivity.CROSSBOW_CHARGE;
/*     */     }
/* 361 */     return (isHolding(Items.CROSSBOW) && CrossbowItem.isCharged(getWeaponStack())) ? PiglinActivity.CROSSBOW_HOLD : PiglinActivity.DEFAULT;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isDancing() {
/* 366 */     return ((Boolean)this.dataTracker.get(DANCING)).booleanValue();
/*     */   }
/*     */   
/*     */   public void setDancing(boolean dancing) {
/* 370 */     this.dataTracker.set(DANCING, Boolean.valueOf(dancing));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 375 */     boolean bl = super.damage(world, source, amount);
/* 376 */     if (bl) { Entity entity = source.getAttacker(); if (entity instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entity;
/* 377 */         PiglinBrain.onAttacked(world, this, livingEntity); }
/*     */        }
/*     */     
/* 380 */     return bl;
/*     */   }
/*     */ 
/*     */   
/*     */   public void shootAt(LivingEntity target, float pullProgress) {
/* 385 */     shoot(this, 1.6F);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canUseRangedWeapon(RangedWeaponItem weapon) {
/* 390 */     return (weapon == Items.CROSSBOW);
/*     */   }
/*     */   
/*     */   protected void equipToMainHand(ItemStack stack) {
/* 394 */     equipLootStack(EquipmentSlot.MAINHAND, stack);
/*     */   }
/*     */   
/*     */   protected void equipToOffHand(ItemStack stack) {
/* 398 */     if (stack.isOf(PiglinBrain.BARTERING_ITEM)) {
/* 399 */       equipStack(EquipmentSlot.OFFHAND, stack);
/* 400 */       setDropGuaranteed(EquipmentSlot.OFFHAND);
/*     */     } else {
/* 402 */       equipLootStack(EquipmentSlot.OFFHAND, stack);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canGather(ServerWorld world, ItemStack stack) {
/* 408 */     return (world.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING) && canPickUpLoot() && PiglinBrain.canGather(this, stack));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean canEquipStack(ItemStack stack) {
/* 415 */     EquipmentSlot equipmentSlot = getPreferredEquipmentSlot(stack);
/* 416 */     ItemStack itemStack = getEquippedStack(equipmentSlot);
/* 417 */     return prefersNewEquipment(stack, itemStack, equipmentSlot);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean prefersNewEquipment(ItemStack newStack, ItemStack currentStack, EquipmentSlot slot) {
/* 422 */     if (EnchantmentHelper.hasAnyEnchantmentsWith(currentStack, EnchantmentEffectComponentTypes.PREVENT_ARMOR_CHANGE)) {
/* 423 */       return false;
/*     */     }
/* 425 */     TagKey<Item> tagKey = getPreferredWeapons();
/* 426 */     boolean bl = (PiglinBrain.isGoldenItem(newStack) || (tagKey != null && newStack.isIn(tagKey)));
/* 427 */     boolean bl2 = (PiglinBrain.isGoldenItem(currentStack) || (tagKey != null && currentStack.isIn(tagKey)));
/* 428 */     if (bl && !bl2) {
/* 429 */       return true;
/*     */     }
/* 431 */     return (!bl && bl2) ? false : super.prefersNewEquipment(newStack, currentStack, slot);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void loot(ServerWorld world, ItemEntity itemEntity) {
/* 438 */     triggerItemPickedUpByEntityCriteria(itemEntity);
/* 439 */     PiglinBrain.loot(world, this, itemEntity);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean startRiding(Entity entity, boolean force) {
/* 444 */     if (isBaby() && entity.getType() == EntityType.HOGLIN) {
/* 445 */       entity = getTopMostPassenger(entity, 3);
/*     */     }
/*     */     
/* 448 */     return super.startRiding(entity, force);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Entity getTopMostPassenger(Entity entity, int maxLevel) {
/* 459 */     List<Entity> list = entity.getPassengerList();
/* 460 */     return (maxLevel == 1 || list.isEmpty()) ? entity : getTopMostPassenger((Entity)list.getFirst(), maxLevel - 1);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected SoundEvent getAmbientSound() {
/* 466 */     return (getWorld()).isClient ? null : PiglinBrain.getCurrentActivitySound(this).orElse(null);
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 471 */     return SoundEvents.ENTITY_PIGLIN_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 476 */     return SoundEvents.ENTITY_PIGLIN_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playStepSound(BlockPos pos, BlockState state) {
/* 481 */     playSound(SoundEvents.ENTITY_PIGLIN_STEP, 0.15F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playZombificationSound() {
/* 486 */     playSound(SoundEvents.ENTITY_PIGLIN_CONVERTED_TO_ZOMBIFIED);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\PiglinEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */