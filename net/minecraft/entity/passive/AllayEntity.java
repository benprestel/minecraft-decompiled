/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import java.util.Collection;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.UUID;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.EnchantmentEffectComponentTypes;
/*     */ import net.minecraft.component.type.PotionContentsComponent;
/*     */ import net.minecraft.enchantment.EnchantmentHelper;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.InventoryOwner;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleState;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.sensor.Sensor;
/*     */ import net.minecraft.entity.ai.brain.sensor.SensorType;
/*     */ import net.minecraft.entity.ai.brain.task.TargetUtil;
/*     */ import net.minecraft.entity.ai.control.FlightMoveControl;
/*     */ import net.minecraft.entity.ai.control.MoveControl;
/*     */ import net.minecraft.entity.ai.pathing.BirdNavigation;
/*     */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.mob.PathAwareEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.inventory.SimpleInventory;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.GameEventTags;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.server.network.DebugInfoSender;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.GlobalPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.profiler.Profiler;
/*     */ import net.minecraft.util.profiler.Profilers;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.EntityPositionSource;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import net.minecraft.world.event.PositionSource;
/*     */ import net.minecraft.world.event.Vibrations;
/*     */ import net.minecraft.world.event.listener.EntityGameEventHandler;
/*     */ import net.minecraft.world.event.listener.GameEventListener;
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
/*     */ public class AllayEntity
/*     */   extends PathAwareEntity
/*     */   implements InventoryOwner, Vibrations
/*     */ {
/*     */   private static final Vec3i ITEM_PICKUP_RANGE_EXPANDER = new Vec3i(1, 1, 1);
/*     */   private static final int field_39461 = 5;
/*     */   private static final float field_39462 = 55.0F;
/*     */   private static final float field_39463 = 15.0F;
/*     */   private static final int DEFAULT_DUPLICATION_COOLDOWN = 0;
/*     */   private static final int DUPLICATION_COOLDOWN = 6000;
/*     */   private static final int field_39679 = 3;
/*     */   public static final int field_54974 = 1024;
/*     */   private static final TrackedData<Boolean> DANCING = DataTracker.registerData(AllayEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final TrackedData<Boolean> CAN_DUPLICATE = DataTracker.registerData(AllayEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   protected static final ImmutableList<SensorType<? extends Sensor<? super AllayEntity>>> SENSORS = ImmutableList.of(SensorType.NEAREST_LIVING_ENTITIES, SensorType.NEAREST_PLAYERS, SensorType.HURT_BY, SensorType.NEAREST_ITEMS);
/*     */   protected static final ImmutableList<MemoryModuleType<?>> MEMORY_MODULES = ImmutableList.of(MemoryModuleType.PATH, MemoryModuleType.LOOK_TARGET, MemoryModuleType.VISIBLE_MOBS, MemoryModuleType.WALK_TARGET, MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE, MemoryModuleType.HURT_BY, MemoryModuleType.NEAREST_VISIBLE_WANTED_ITEM, MemoryModuleType.LIKED_PLAYER, MemoryModuleType.LIKED_NOTEBLOCK, MemoryModuleType.LIKED_NOTEBLOCK_COOLDOWN_TICKS, MemoryModuleType.ITEM_PICKUP_COOLDOWN_TICKS, MemoryModuleType.IS_PANICKING, (Object[])new MemoryModuleType[0]);
/*     */   public static final ImmutableList<Float> THROW_SOUND_PITCHES = ImmutableList.of(Float.valueOf(0.5625F), Float.valueOf(0.625F), Float.valueOf(0.75F), Float.valueOf(0.9375F), Float.valueOf(1.0F), Float.valueOf(1.0F), Float.valueOf(1.125F), Float.valueOf(1.25F), Float.valueOf(1.5F), Float.valueOf(1.875F), Float.valueOf(2.0F), Float.valueOf(2.25F), (Object[])new Float[] { Float.valueOf(2.5F), Float.valueOf(3.0F), Float.valueOf(3.75F), Float.valueOf(4.0F) });
/*     */   private final EntityGameEventHandler<Vibrations.VibrationListener> gameEventHandler;
/*     */   private Vibrations.ListenerData vibrationListenerData;
/*     */   private final Vibrations.Callback vibrationCallback;
/*     */   private final EntityGameEventHandler<JukeboxEventListener> jukeboxEventHandler;
/*     */   private final SimpleInventory inventory;
/*     */   @Nullable
/*     */   private BlockPos jukeboxPos;
/*     */   private long duplicationCooldown;
/*     */   private float itemHoldAnimationTicks;
/*     */   private float lastItemHoldAnimationTicks;
/*     */   private float danceTicks;
/*     */   private float spinningAnimationTicks;
/*     */   private float lastSpinningAnimationTicks;
/*     */   
/*     */   public AllayEntity(EntityType<? extends AllayEntity> entityType, World world) {
/* 119 */     super(entityType, world); this.inventory = new SimpleInventory(1); this.duplicationCooldown = 0L;
/* 120 */     this.moveControl = (MoveControl)new FlightMoveControl((MobEntity)this, 20, true);
/* 121 */     setCanPickUpLoot(canPickUpLoot());
/* 122 */     this.vibrationCallback = new VibrationCallback(this);
/* 123 */     this.vibrationListenerData = new Vibrations.ListenerData();
/* 124 */     this.gameEventHandler = new EntityGameEventHandler((GameEventListener)new Vibrations.VibrationListener(this));
/* 125 */     this.jukeboxEventHandler = new EntityGameEventHandler(new JukeboxEventListener(this, this.vibrationCallback.getPositionSource(), ((GameEvent)GameEvent.JUKEBOX_PLAY.value()).notificationRadius()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected Brain.Profile<AllayEntity> createBrainProfile() {
/* 132 */     return Brain.createProfile((Collection)MEMORY_MODULES, (Collection)SENSORS);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Brain<?> deserializeBrain(Dynamic<?> dynamic) {
/* 137 */     return AllayBrain.create(createBrainProfile().deserialize(dynamic));
/*     */   }
/*     */ 
/*     */   
/*     */   public Brain<AllayEntity> getBrain() {
/* 142 */     return super.getBrain();
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createAllayAttributes() {
/* 146 */     return MobEntity.createMobAttributes()
/* 147 */       .add(EntityAttributes.MAX_HEALTH, 20.0D)
/* 148 */       .add(EntityAttributes.FLYING_SPEED, 0.10000000149011612D)
/* 149 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.10000000149011612D)
/* 150 */       .add(EntityAttributes.ATTACK_DAMAGE, 2.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected EntityNavigation createNavigation(World world) {
/* 155 */     BirdNavigation birdNavigation = new BirdNavigation((MobEntity)this, world);
/* 156 */     birdNavigation.setCanOpenDoors(false);
/* 157 */     birdNavigation.setCanSwim(true);
/* 158 */     birdNavigation.setMaxFollowRange(48.0F);
/* 159 */     return (EntityNavigation)birdNavigation;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 164 */     super.initDataTracker(builder);
/* 165 */     builder.add(DANCING, Boolean.valueOf(false));
/* 166 */     builder.add(CAN_DUPLICATE, Boolean.valueOf(true));
/*     */   }
/*     */ 
/*     */   
/*     */   public void travel(Vec3d movementInput) {
/* 171 */     travelFlying(movementInput, getMovementSpeed());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 176 */     return isLikedBy(source.getAttacker()) ? false : super.damage(world, source, amount);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isInSameTeam(Entity other) {
/* 181 */     return (isLikedBy(other) || super.isInSameTeam(other));
/*     */   }
/*     */   
/*     */   private boolean isLikedBy(@Nullable Entity player) {
/* 185 */     if (player instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)player;
/*     */ 
/*     */       
/* 188 */       Optional<UUID> optional = getBrain().getOptionalRegisteredMemory(MemoryModuleType.LIKED_PLAYER);
/* 189 */       return (optional.isPresent() && playerEntity.getUuid().equals(optional.get())); }
/*     */     
/*     */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void playStepSound(BlockPos pos, BlockState state) {}
/*     */ 
/*     */   
/*     */   protected void fall(double heightDifference, boolean onGround, BlockState state, BlockPos landedPosition) {}
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 203 */     return hasStackEquipped(EquipmentSlot.MAINHAND) ? SoundEvents.ENTITY_ALLAY_AMBIENT_WITH_ITEM : SoundEvents.ENTITY_ALLAY_AMBIENT_WITHOUT_ITEM;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 208 */     return SoundEvents.ENTITY_ALLAY_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 213 */     return SoundEvents.ENTITY_ALLAY_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected float getSoundVolume() {
/* 218 */     return 0.4F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void mobTick(ServerWorld world) {
/* 223 */     Profiler profiler = Profilers.get();
/* 224 */     profiler.push("allayBrain");
/* 225 */     getBrain().tick(world, (LivingEntity)this);
/* 226 */     profiler.pop();
/* 227 */     profiler.push("allayActivityUpdate");
/* 228 */     AllayBrain.updateActivities(this);
/* 229 */     profiler.pop();
/* 230 */     super.mobTick(world);
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/* 235 */     super.tickMovement();
/* 236 */     if (!(getWorld()).isClient && isAlive() && this.age % 10 == 0) {
/* 237 */       heal(1.0F);
/*     */     }
/*     */     
/* 240 */     if (isDancing() && shouldStopDancing() && this.age % 20 == 0) {
/* 241 */       setDancing(false);
/* 242 */       this.jukeboxPos = null;
/*     */     } 
/*     */     
/* 245 */     tickDuplicationCooldown();
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 250 */     super.tick();
/* 251 */     if ((getWorld()).isClient) {
/* 252 */       this.lastItemHoldAnimationTicks = this.itemHoldAnimationTicks;
/* 253 */       if (isHoldingItem()) {
/* 254 */         this.itemHoldAnimationTicks = MathHelper.clamp(this.itemHoldAnimationTicks + 1.0F, 0.0F, 5.0F);
/*     */       } else {
/* 256 */         this.itemHoldAnimationTicks = MathHelper.clamp(this.itemHoldAnimationTicks - 1.0F, 0.0F, 5.0F);
/*     */       } 
/*     */       
/* 259 */       if (isDancing()) {
/* 260 */         this.danceTicks++;
/* 261 */         this.lastSpinningAnimationTicks = this.spinningAnimationTicks;
/* 262 */         if (isSpinning()) {
/* 263 */           this.spinningAnimationTicks++;
/*     */         } else {
/* 265 */           this.spinningAnimationTicks--;
/*     */         } 
/*     */         
/* 268 */         this.spinningAnimationTicks = MathHelper.clamp(this.spinningAnimationTicks, 0.0F, 15.0F);
/*     */       } else {
/* 270 */         this.danceTicks = 0.0F;
/* 271 */         this.spinningAnimationTicks = 0.0F;
/* 272 */         this.lastSpinningAnimationTicks = 0.0F;
/*     */       } 
/*     */     } else {
/* 275 */       Vibrations.Ticker.tick(getWorld(), this.vibrationListenerData, this.vibrationCallback);
/* 276 */       if (isPanicking()) {
/* 277 */         setDancing(false);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canPickUpLoot() {
/* 284 */     return (!isItemPickupCoolingDown() && isHoldingItem());
/*     */   }
/*     */   
/*     */   public boolean isHoldingItem() {
/* 288 */     return !getStackInHand(Hand.MAIN_HAND).isEmpty();
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canDispenserEquipSlot(EquipmentSlot slot) {
/* 293 */     return false;
/*     */   }
/*     */   
/*     */   private boolean isItemPickupCoolingDown() {
/* 297 */     return getBrain().isMemoryInState(MemoryModuleType.ITEM_PICKUP_COOLDOWN_TICKS, MemoryModuleState.VALUE_PRESENT);
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult interactMob(PlayerEntity player, Hand hand) {
/* 302 */     ItemStack itemStack = player.getStackInHand(hand);
/* 303 */     ItemStack itemStack2 = getStackInHand(Hand.MAIN_HAND);
/* 304 */     if (isDancing() && itemStack.isIn(ItemTags.DUPLICATES_ALLAYS) && canDuplicate()) {
/* 305 */       duplicate();
/* 306 */       getWorld().sendEntityStatus((Entity)this, (byte)18);
/* 307 */       getWorld().playSoundFromEntity((Entity)player, (Entity)this, SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME, SoundCategory.NEUTRAL, 2.0F, 1.0F);
/* 308 */       decrementStackUnlessInCreative(player, itemStack);
/* 309 */       return (ActionResult)ActionResult.SUCCESS;
/* 310 */     }  if (itemStack2.isEmpty() && !itemStack.isEmpty()) {
/* 311 */       ItemStack itemStack3 = itemStack.copyWithCount(1);
/* 312 */       setStackInHand(Hand.MAIN_HAND, itemStack3);
/* 313 */       decrementStackUnlessInCreative(player, itemStack);
/* 314 */       getWorld().playSoundFromEntity((Entity)player, (Entity)this, SoundEvents.ENTITY_ALLAY_ITEM_GIVEN, SoundCategory.NEUTRAL, 2.0F, 1.0F);
/* 315 */       getBrain().remember(MemoryModuleType.LIKED_PLAYER, player.getUuid());
/* 316 */       return (ActionResult)ActionResult.SUCCESS;
/* 317 */     }  if (!itemStack2.isEmpty() && hand == Hand.MAIN_HAND && itemStack.isEmpty()) {
/* 318 */       equipStack(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
/* 319 */       getWorld().playSoundFromEntity((Entity)player, (Entity)this, SoundEvents.ENTITY_ALLAY_ITEM_TAKEN, SoundCategory.NEUTRAL, 2.0F, 1.0F);
/* 320 */       swingHand(Hand.MAIN_HAND);
/*     */       
/* 322 */       for (ItemStack itemStack4 : getInventory().clearToList()) {
/* 323 */         TargetUtil.give((LivingEntity)this, itemStack4, getPos());
/*     */       }
/*     */       
/* 326 */       getBrain().forget(MemoryModuleType.LIKED_PLAYER);
/* 327 */       player.giveItemStack(itemStack2);
/* 328 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/* 330 */     return super.interactMob(player, hand);
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateJukeboxPos(BlockPos jukeboxPos, boolean playing) {
/* 335 */     if (playing) {
/* 336 */       if (!isDancing()) {
/* 337 */         this.jukeboxPos = jukeboxPos;
/* 338 */         setDancing(true);
/*     */       } 
/* 340 */     } else if (jukeboxPos.equals(this.jukeboxPos) || this.jukeboxPos == null) {
/* 341 */       this.jukeboxPos = null;
/* 342 */       setDancing(false);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public SimpleInventory getInventory() {
/* 348 */     return this.inventory;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Vec3i getItemPickUpRangeExpander() {
/* 353 */     return ITEM_PICKUP_RANGE_EXPANDER;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canGather(ServerWorld world, ItemStack stack) {
/* 358 */     ItemStack itemStack = getStackInHand(Hand.MAIN_HAND);
/* 359 */     return (!itemStack.isEmpty() && world
/* 360 */       .getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING) && this.inventory
/* 361 */       .canInsert(stack) && 
/* 362 */       areItemsEqual(itemStack, stack));
/*     */   }
/*     */   
/*     */   private boolean areItemsEqual(ItemStack stack, ItemStack stack2) {
/* 366 */     return (ItemStack.areItemsEqual(stack, stack2) && !areDifferentPotions(stack, stack2));
/*     */   }
/*     */   
/*     */   private boolean areDifferentPotions(ItemStack stack, ItemStack stack2) {
/* 370 */     PotionContentsComponent potionContentsComponent = (PotionContentsComponent)stack.get(DataComponentTypes.POTION_CONTENTS);
/* 371 */     PotionContentsComponent potionContentsComponent2 = (PotionContentsComponent)stack2.get(DataComponentTypes.POTION_CONTENTS);
/* 372 */     return !Objects.equals(potionContentsComponent, potionContentsComponent2);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void loot(ServerWorld world, ItemEntity itemEntity) {
/* 377 */     InventoryOwner.pickUpItem(world, (MobEntity)this, this, itemEntity);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void sendAiDebugData() {
/* 382 */     super.sendAiDebugData();
/* 383 */     DebugInfoSender.sendBrainDebugData((LivingEntity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isFlappingWings() {
/* 388 */     return !isOnGround();
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateEventHandler(BiConsumer<EntityGameEventHandler<?>, ServerWorld> callback) {
/* 393 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 394 */       callback.accept(this.gameEventHandler, serverWorld);
/* 395 */       callback.accept(this.jukeboxEventHandler, serverWorld); }
/*     */   
/*     */   }
/*     */   
/*     */   public boolean isDancing() {
/* 400 */     return ((Boolean)this.dataTracker.get(DANCING)).booleanValue();
/*     */   }
/*     */   
/*     */   public void setDancing(boolean dancing) {
/* 404 */     if ((getWorld()).isClient || !canActVoluntarily() || (dancing && isPanicking()))
/* 405 */       return;  this.dataTracker.set(DANCING, Boolean.valueOf(dancing));
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean shouldStopDancing() {
/* 410 */     return (this.jukeboxPos == null || 
/* 411 */       !this.jukeboxPos.isWithinDistance((Position)getPos(), ((GameEvent)GameEvent.JUKEBOX_PLAY.value()).notificationRadius()) || 
/* 412 */       !getWorld().getBlockState(this.jukeboxPos).isOf(Blocks.JUKEBOX));
/*     */   }
/*     */   
/*     */   public float getItemHoldAnimationTicks(float tickProgress) {
/* 416 */     return MathHelper.lerp(tickProgress, this.lastItemHoldAnimationTicks, this.itemHoldAnimationTicks) / 5.0F;
/*     */   }
/*     */   
/*     */   public boolean isSpinning() {
/* 420 */     float f = this.danceTicks % 55.0F;
/* 421 */     return (f < 15.0F);
/*     */   }
/*     */   
/*     */   public float getSpinningAnimationTicks(float tickProgress) {
/* 425 */     return MathHelper.lerp(tickProgress, this.lastSpinningAnimationTicks, this.spinningAnimationTicks) / 15.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean areItemsDifferent(ItemStack stack, ItemStack stack2) {
/* 430 */     return !areItemsEqual(stack, stack2);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void dropInventory(ServerWorld world) {
/* 435 */     super.dropInventory(world);
/* 436 */     this.inventory.clearToList().forEach(stack -> dropStack(serverWorld, stack));
/* 437 */     ItemStack itemStack = getEquippedStack(EquipmentSlot.MAINHAND);
/* 438 */     if (!itemStack.isEmpty() && !EnchantmentHelper.hasAnyEnchantmentsWith(itemStack, EnchantmentEffectComponentTypes.PREVENT_EQUIPMENT_DROP)) {
/* 439 */       dropStack(world, itemStack);
/* 440 */       equipStack(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canImmediatelyDespawn(double distanceSquared) {
/* 446 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 451 */     super.writeCustomData(view);
/* 452 */     writeInventory(view);
/* 453 */     view.put("listener", Vibrations.ListenerData.CODEC, this.vibrationListenerData);
/* 454 */     view.putLong("DuplicationCooldown", this.duplicationCooldown);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 459 */     super.readCustomData(view);
/* 460 */     readInventory(view);
/* 461 */     this.vibrationListenerData = view.read("listener", Vibrations.ListenerData.CODEC).orElseGet(net.minecraft.world.event.Vibrations.ListenerData::new);
/* 462 */     setDuplicationCooldown(view.getInt("DuplicationCooldown", 0));
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean shouldFollowLeash() {
/* 467 */     return false;
/*     */   }
/*     */   
/*     */   private void tickDuplicationCooldown() {
/* 471 */     if (!getWorld().isClient() && this.duplicationCooldown > 0L) {
/* 472 */       setDuplicationCooldown(this.duplicationCooldown - 1L);
/*     */     }
/*     */   }
/*     */   
/*     */   private void setDuplicationCooldown(long duplicationCooldown) {
/* 477 */     this.duplicationCooldown = duplicationCooldown;
/* 478 */     this.dataTracker.set(CAN_DUPLICATE, Boolean.valueOf((duplicationCooldown == 0L)));
/*     */   }
/*     */   
/*     */   private void duplicate() {
/* 482 */     AllayEntity allayEntity = (AllayEntity)EntityType.ALLAY.create(getWorld(), SpawnReason.BREEDING);
/* 483 */     if (allayEntity != null) {
/* 484 */       allayEntity.refreshPositionAfterTeleport(getPos());
/* 485 */       allayEntity.setPersistent();
/* 486 */       allayEntity.startDuplicationCooldown();
/* 487 */       startDuplicationCooldown();
/* 488 */       getWorld().spawnEntity((Entity)allayEntity);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void startDuplicationCooldown() {
/* 493 */     setDuplicationCooldown(6000L);
/*     */   }
/*     */   
/*     */   private boolean canDuplicate() {
/* 497 */     return ((Boolean)this.dataTracker.get(CAN_DUPLICATE)).booleanValue();
/*     */   }
/*     */   
/*     */   private void decrementStackUnlessInCreative(PlayerEntity player, ItemStack stack) {
/* 501 */     stack.decrementUnlessCreative(1, (LivingEntity)player);
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec3d getLeashOffset() {
/* 506 */     return new Vec3d(0.0D, getStandingEyeHeight() * 0.6D, getWidth() * 0.1D);
/*     */   }
/*     */ 
/*     */   
/*     */   public void handleStatus(byte status) {
/* 511 */     if (status == 18) {
/* 512 */       for (int i = 0; i < 3; i++) {
/* 513 */         addHeartParticle();
/*     */       }
/*     */     } else {
/* 516 */       super.handleStatus(status);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void addHeartParticle() {
/* 521 */     double d = this.random.nextGaussian() * 0.02D;
/* 522 */     double e = this.random.nextGaussian() * 0.02D;
/* 523 */     double f = this.random.nextGaussian() * 0.02D;
/* 524 */     getWorld().addParticleClient((ParticleEffect)ParticleTypes.HEART, getParticleX(1.0D), getRandomBodyY() + 0.5D, getParticleZ(1.0D), d, e, f);
/*     */   }
/*     */ 
/*     */   
/*     */   public Vibrations.ListenerData getVibrationListenerData() {
/* 529 */     return this.vibrationListenerData;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vibrations.Callback getVibrationCallback() {
/* 534 */     return this.vibrationCallback;
/*     */   }
/*     */   
/*     */   private class JukeboxEventListener implements GameEventListener {
/*     */     private final PositionSource positionSource;
/*     */     private final int range;
/*     */     
/*     */     public JukeboxEventListener(AllayEntity allayEntity, PositionSource positionSource, int range) {
/* 542 */       this.positionSource = positionSource;
/* 543 */       this.range = range;
/*     */     }
/*     */ 
/*     */     
/*     */     public PositionSource getPositionSource() {
/* 548 */       return this.positionSource;
/*     */     }
/*     */ 
/*     */     
/*     */     public int getRange() {
/* 553 */       return this.range;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean listen(ServerWorld world, RegistryEntry<GameEvent> event, GameEvent.Emitter emitter, Vec3d emitterPos) {
/* 558 */       if (event.matches((RegistryEntry)GameEvent.JUKEBOX_PLAY)) {
/* 559 */         this.field_39477.updateJukeboxPos(BlockPos.ofFloored((Position)emitterPos), true);
/* 560 */         return true;
/* 561 */       }  if (event.matches((RegistryEntry)GameEvent.JUKEBOX_STOP_PLAY)) {
/* 562 */         this.field_39477.updateJukeboxPos(BlockPos.ofFloored((Position)emitterPos), false);
/* 563 */         return true;
/*     */       } 
/* 565 */       return false;
/*     */     }
/*     */   }
/*     */   
/*     */   private class VibrationCallback implements Vibrations.Callback {
/*     */     private static final int RANGE = 16;
/*     */     private final PositionSource positionSource = (PositionSource)new EntityPositionSource((Entity)this.field_39476, this.field_39476.getStandingEyeHeight());
/*     */     
/*     */     VibrationCallback(AllayEntity allayEntity) {}
/*     */     
/*     */     public int getRange() {
/* 576 */       return 16;
/*     */     }
/*     */ 
/*     */     
/*     */     public PositionSource getPositionSource() {
/* 581 */       return this.positionSource;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean accepts(ServerWorld world, BlockPos pos, RegistryEntry<GameEvent> event, GameEvent.Emitter emitter) {
/* 586 */       if (this.field_39476.isAiDisabled()) {
/* 587 */         return false;
/*     */       }
/* 589 */       Optional<GlobalPos> optional = this.field_39476.getBrain().getOptionalRegisteredMemory(MemoryModuleType.LIKED_NOTEBLOCK);
/* 590 */       if (optional.isEmpty()) {
/* 591 */         return true;
/*     */       }
/* 593 */       GlobalPos globalPos = optional.get();
/* 594 */       return (globalPos.isWithinRange(world.getRegistryKey(), this.field_39476.getBlockPos(), 1024) && globalPos.pos().equals(pos));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void accept(ServerWorld world, BlockPos pos, RegistryEntry<GameEvent> event, @Nullable Entity sourceEntity, @Nullable Entity entity, float distance) {
/* 601 */       if (event.matches((RegistryEntry)GameEvent.NOTE_BLOCK_PLAY)) {
/* 602 */         AllayBrain.rememberNoteBlock((LivingEntity)this.field_39476, new BlockPos((Vec3i)pos));
/*     */       }
/*     */     }
/*     */ 
/*     */     
/*     */     public TagKey<GameEvent> getTag() {
/* 608 */       return GameEventTags.ALLAY_CAN_LISTEN;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\AllayEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */