/*      */ package net.minecraft.entity.passive;
/*      */ import com.google.common.collect.UnmodifiableIterator;
/*      */ import java.util.function.DoubleSupplier;
/*      */ import java.util.function.IntUnaryOperator;
/*      */ import net.minecraft.advancement.criterion.Criteria;
/*      */ import net.minecraft.block.BlockState;
/*      */ import net.minecraft.block.Blocks;
/*      */ import net.minecraft.component.EnchantmentEffectComponentTypes;
/*      */ import net.minecraft.component.type.EquippableComponent;
/*      */ import net.minecraft.enchantment.EnchantmentHelper;
/*      */ import net.minecraft.entity.Dismounting;
/*      */ import net.minecraft.entity.Entity;
/*      */ import net.minecraft.entity.EntityData;
/*      */ import net.minecraft.entity.EntityDimensions;
/*      */ import net.minecraft.entity.EntityPose;
/*      */ import net.minecraft.entity.EntityType;
/*      */ import net.minecraft.entity.EquipmentSlot;
/*      */ import net.minecraft.entity.JumpingMount;
/*      */ import net.minecraft.entity.LazyEntityReference;
/*      */ import net.minecraft.entity.LivingEntity;
/*      */ import net.minecraft.entity.RideableInventory;
/*      */ import net.minecraft.entity.SpawnReason;
/*      */ import net.minecraft.entity.Tameable;
/*      */ import net.minecraft.entity.ai.TargetPredicate;
/*      */ import net.minecraft.entity.ai.goal.AmbientStandGoal;
/*      */ import net.minecraft.entity.ai.goal.AnimalMateGoal;
/*      */ import net.minecraft.entity.ai.goal.EscapeDangerGoal;
/*      */ import net.minecraft.entity.ai.goal.FollowParentGoal;
/*      */ import net.minecraft.entity.ai.goal.Goal;
/*      */ import net.minecraft.entity.ai.goal.LookAroundGoal;
/*      */ import net.minecraft.entity.ai.goal.SwimGoal;
/*      */ import net.minecraft.entity.ai.goal.TemptGoal;
/*      */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*      */ import net.minecraft.entity.attribute.EntityAttribute;
/*      */ import net.minecraft.entity.attribute.EntityAttributes;
/*      */ import net.minecraft.entity.damage.DamageSource;
/*      */ import net.minecraft.entity.data.DataTracker;
/*      */ import net.minecraft.entity.data.TrackedData;
/*      */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*      */ import net.minecraft.entity.mob.MobEntity;
/*      */ import net.minecraft.entity.player.PlayerEntity;
/*      */ import net.minecraft.inventory.Inventory;
/*      */ import net.minecraft.inventory.SimpleInventory;
/*      */ import net.minecraft.inventory.StackReference;
/*      */ import net.minecraft.item.ItemStack;
/*      */ import net.minecraft.item.Items;
/*      */ import net.minecraft.particle.ParticleEffect;
/*      */ import net.minecraft.particle.ParticleTypes;
/*      */ import net.minecraft.particle.SimpleParticleType;
/*      */ import net.minecraft.registry.entry.RegistryEntry;
/*      */ import net.minecraft.registry.tag.ItemTags;
/*      */ import net.minecraft.server.network.ServerPlayerEntity;
/*      */ import net.minecraft.server.world.ServerWorld;
/*      */ import net.minecraft.sound.BlockSoundGroup;
/*      */ import net.minecraft.sound.SoundEvent;
/*      */ import net.minecraft.sound.SoundEvents;
/*      */ import net.minecraft.storage.ReadView;
/*      */ import net.minecraft.storage.WriteView;
/*      */ import net.minecraft.util.ActionResult;
/*      */ import net.minecraft.util.Arm;
/*      */ import net.minecraft.util.Hand;
/*      */ import net.minecraft.util.math.BlockPos;
/*      */ import net.minecraft.util.math.Box;
/*      */ import net.minecraft.util.math.Direction;
/*      */ import net.minecraft.util.math.MathHelper;
/*      */ import net.minecraft.util.math.Vec2f;
/*      */ import net.minecraft.util.math.Vec3d;
/*      */ import net.minecraft.util.math.random.Random;
/*      */ import net.minecraft.world.CollisionView;
/*      */ import net.minecraft.world.LocalDifficulty;
/*      */ import net.minecraft.world.ServerWorldAccess;
/*      */ import net.minecraft.world.World;
/*      */ import net.minecraft.world.entity.UniquelyIdentifiable;
/*      */ import net.minecraft.world.event.GameEvent;
/*      */ import org.jetbrains.annotations.Nullable;
/*      */ 
/*      */ public abstract class AbstractHorseEntity extends AnimalEntity implements RideableInventory, Tameable, JumpingMount {
/*      */   public static final int field_30414 = 499;
/*      */   public static final int field_30415 = 500;
/*      */   public static final double field_42647 = 0.15D;
/*   81 */   private static final float MIN_MOVEMENT_SPEED_BONUS = (float)getChildMovementSpeedBonus(() -> 0.0D);
/*   82 */   private static final float MAX_MOVEMENT_SPEED_BONUS = (float)getChildMovementSpeedBonus(() -> 1.0D);
/*   83 */   private static final float MIN_JUMP_STRENGTH_BONUS = (float)getChildJumpStrengthBonus(() -> 0.0D);
/*   84 */   private static final float MAX_JUMP_STRENGTH_BONUS = (float)getChildJumpStrengthBonus(() -> 1.0D);
/*   85 */   private static final float MIN_HEALTH_BONUS = getChildHealthBonus(max -> 0);
/*   86 */   private static final float MAX_HEALTH_BONUS; private static final float field_42979 = 0.25F; private static final float field_42980 = 0.5F; private static final TargetPredicate.EntityPredicate IS_BRED_HORSE; static { MAX_HEALTH_BONUS = getChildHealthBonus(max -> max - 1);
/*      */ 
/*      */     
/*   89 */     IS_BRED_HORSE = ((entity, world) -> { if (entity instanceof AbstractHorseEntity) { AbstractHorseEntity abstractHorseEntity = (AbstractHorseEntity)entity; if (abstractHorseEntity.isBred()); }  return false; }); } private static final TargetPredicate PARENT_HORSE_PREDICATE = TargetPredicate.createNonAttackable().setBaseMaxDistance(16.0D).ignoreVisibility().setPredicate(IS_BRED_HORSE); private static final TrackedData<Byte> HORSE_FLAGS = DataTracker.registerData(AbstractHorseEntity.class, TrackedDataHandlerRegistry.BYTE);
/*      */   
/*      */   private static final int TAMED_FLAG = 2;
/*      */   
/*      */   private static final int BRED_FLAG = 8;
/*      */   
/*      */   private static final int EATING_GRASS_FLAG = 16;
/*      */   
/*      */   private static final int ANGRY_FLAG = 32;
/*      */   
/*      */   private static final int EATING_FLAG = 64;
/*      */   
/*      */   public static final int field_52488 = 3;
/*      */   private static final int DEFAULT_TEMPER = 0;
/*      */   private static final boolean DEFAULT_EATING_GRASS = false;
/*      */   private static final boolean DEFAULT_BRED = false;
/*      */   private static final boolean DEFAULT_TAME = false;
/*      */   private int eatingGrassTicks;
/*      */   private int eatingTicks;
/*      */   private int angryTicks;
/*      */   public int tailWagTicks;
/*      */   public int field_6958;
/*      */   protected SimpleInventory items;
/*      */   protected int temper;
/*      */   protected float jumpStrength;
/*      */   protected boolean jumping;
/*      */   private float eatingGrassAnimationProgress;
/*      */   private float lastEatingGrassAnimationProgress;
/*      */   private float angryAnimationProgress;
/*      */   private float lastAngryAnimationProgress;
/*      */   private float eatingAnimationProgress;
/*      */   private float lastEatingAnimationProgress;
/*      */   protected boolean playExtraHorseSounds;
/*      */   protected int soundTicks;
/*      */   @Nullable
/*      */   private LazyEntityReference<LivingEntity> ownerReference;
/*      */   
/*      */   protected AbstractHorseEntity(EntityType<? extends AbstractHorseEntity> entityType, World world) {
/*  127 */     super((EntityType)entityType, world); this.temper = 0; this.playExtraHorseSounds = true;
/*  128 */     onChestedStatusChanged();
/*      */   }
/*      */ 
/*      */   
/*      */   protected void initGoals() {
/*  133 */     this.goalSelector.add(1, (Goal)new EscapeDangerGoal(this, 1.2D));
/*  134 */     this.goalSelector.add(1, (Goal)new HorseBondWithPlayerGoal(this, 1.2D));
/*  135 */     this.goalSelector.add(2, (Goal)new AnimalMateGoal(this, 1.0D, AbstractHorseEntity.class));
/*  136 */     this.goalSelector.add(4, (Goal)new FollowParentGoal(this, 1.0D));
/*  137 */     this.goalSelector.add(6, (Goal)new WanderAroundFarGoal(this, 0.7D));
/*  138 */     this.goalSelector.add(7, (Goal)new LookAtEntityGoal((MobEntity)this, PlayerEntity.class, 6.0F));
/*  139 */     this.goalSelector.add(8, (Goal)new LookAroundGoal((MobEntity)this));
/*  140 */     if (shouldAmbientStand()) {
/*  141 */       this.goalSelector.add(9, (Goal)new AmbientStandGoal(this));
/*      */     }
/*      */     
/*  144 */     initCustomGoals();
/*      */   }
/*      */   
/*      */   protected void initCustomGoals() {
/*  148 */     this.goalSelector.add(0, (Goal)new SwimGoal((MobEntity)this));
/*  149 */     this.goalSelector.add(3, (Goal)new TemptGoal(this, 1.25D, stack -> stack.isIn(ItemTags.HORSE_TEMPT_ITEMS), false));
/*      */   }
/*      */ 
/*      */   
/*      */   protected void initDataTracker(DataTracker.Builder builder) {
/*  154 */     super.initDataTracker(builder);
/*  155 */     builder.add(HORSE_FLAGS, Byte.valueOf((byte)0));
/*      */   }
/*      */   
/*      */   protected boolean getHorseFlag(int bitmask) {
/*  159 */     return ((((Byte)this.dataTracker.get(HORSE_FLAGS)).byteValue() & bitmask) != 0);
/*      */   }
/*      */   
/*      */   protected void setHorseFlag(int bitmask, boolean flag) {
/*  163 */     byte b = ((Byte)this.dataTracker.get(HORSE_FLAGS)).byteValue();
/*  164 */     if (flag) {
/*  165 */       this.dataTracker.set(HORSE_FLAGS, Byte.valueOf((byte)(b | bitmask)));
/*      */     } else {
/*  167 */       this.dataTracker.set(HORSE_FLAGS, Byte.valueOf((byte)(b & (bitmask ^ 0xFFFFFFFF))));
/*      */     } 
/*      */   }
/*      */   
/*      */   public boolean isTame() {
/*  172 */     return getHorseFlag(2);
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public LazyEntityReference<LivingEntity> getOwnerReference() {
/*  178 */     return this.ownerReference;
/*      */   }
/*      */   
/*      */   public void setOwner(@Nullable LivingEntity entity) {
/*  182 */     this.ownerReference = (entity != null) ? new LazyEntityReference((UniquelyIdentifiable)entity) : null;
/*      */   }
/*      */   
/*      */   public void setTame(boolean tame) {
/*  186 */     setHorseFlag(2, tame);
/*      */   }
/*      */ 
/*      */   
/*      */   public void onLongLeashTick() {
/*  191 */     super.onLongLeashTick();
/*  192 */     if (isEatingGrass()) {
/*  193 */       setEatingGrass(false);
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean canUseQuadLeashAttachmentPoint() {
/*  199 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public Vec3d[] getQuadLeashOffsets() {
/*  204 */     return Leashable.createQuadLeashOffsets((Entity)this, 0.04D, 0.52D, 0.23D, 0.87D);
/*      */   }
/*      */   
/*      */   public boolean isEatingGrass() {
/*  208 */     return getHorseFlag(16);
/*      */   }
/*      */   
/*      */   public boolean isAngry() {
/*  212 */     return getHorseFlag(32);
/*      */   }
/*      */   
/*      */   public boolean isBred() {
/*  216 */     return getHorseFlag(8);
/*      */   }
/*      */   
/*      */   public void setBred(boolean bred) {
/*  220 */     setHorseFlag(8, bred);
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean canUseSlot(EquipmentSlot slot) {
/*  225 */     return (slot == EquipmentSlot.SADDLE) ? ((isAlive() && !isBaby() && isTame())) : super.canUseSlot(slot);
/*      */   }
/*      */   
/*      */   public void equipHorseArmor(PlayerEntity player, ItemStack stack) {
/*  229 */     if (canEquip(stack, EquipmentSlot.BODY)) {
/*  230 */       equipBodyArmor(stack.splitUnlessCreative(1, (LivingEntity)player));
/*      */     }
/*      */   }
/*      */ 
/*      */   
/*      */   protected boolean canDispenserEquipSlot(EquipmentSlot slot) {
/*  236 */     return (((slot == EquipmentSlot.BODY || slot == EquipmentSlot.SADDLE) && isTame()) || super.canDispenserEquipSlot(slot));
/*      */   }
/*      */   
/*      */   public int getTemper() {
/*  240 */     return this.temper;
/*      */   }
/*      */   
/*      */   public void setTemper(int temper) {
/*  244 */     this.temper = temper;
/*      */   }
/*      */   
/*      */   public int addTemper(int difference) {
/*  248 */     int i = MathHelper.clamp(getTemper() + difference, 0, getMaxTemper());
/*  249 */     setTemper(i);
/*  250 */     return i;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isPushable() {
/*  255 */     return !hasPassengers();
/*      */   }
/*      */   
/*      */   private void playEatingAnimation() {
/*  259 */     setEating();
/*  260 */     if (!isSilent()) {
/*  261 */       SoundEvent soundEvent = getEatSound();
/*  262 */       if (soundEvent != null) {
/*  263 */         getWorld().playSound(null, getX(), getY(), getZ(), soundEvent, getSoundCategory(), 1.0F, 1.0F + (this.random.nextFloat() - this.random.nextFloat()) * 0.2F);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean handleFallDamage(double fallDistance, float damagePerDistance, DamageSource damageSource) {
/*  273 */     if (fallDistance > 1.0D) {
/*  274 */       playSound(SoundEvents.ENTITY_HORSE_LAND, 0.4F, 1.0F);
/*      */     }
/*      */     
/*  277 */     int i = computeFallDamage(fallDistance, damagePerDistance);
/*  278 */     if (i <= 0) {
/*  279 */       return false;
/*      */     }
/*  281 */     serverDamage(damageSource, i);
/*  282 */     handleFallDamageForPassengers(fallDistance, damagePerDistance, damageSource);
/*  283 */     playBlockFallSound();
/*  284 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public final int getInventorySize() {
/*  289 */     return getInventorySize(getInventoryColumns());
/*      */   }
/*      */   
/*      */   public static int getInventorySize(int columns) {
/*  293 */     return columns * 3;
/*      */   }
/*      */   
/*      */   protected void onChestedStatusChanged() {
/*  297 */     SimpleInventory simpleInventory = this.items;
/*  298 */     this.items = new SimpleInventory(getInventorySize());
/*  299 */     if (simpleInventory != null) {
/*  300 */       int i = Math.min(simpleInventory.size(), this.items.size());
/*      */       
/*  302 */       for (int j = 0; j < i; j++) {
/*  303 */         ItemStack itemStack = simpleInventory.getStack(j);
/*  304 */         if (!itemStack.isEmpty()) {
/*  305 */           this.items.setStack(j, itemStack.copy());
/*      */         }
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   protected RegistryEntry<SoundEvent> getEquipSound(EquipmentSlot slot, ItemStack stack, EquippableComponent equippableComponent) {
/*  313 */     return (RegistryEntry<SoundEvent>)((slot == EquipmentSlot.SADDLE) ? SoundEvents.ENTITY_HORSE_SADDLE : super.getEquipSound(slot, stack, equippableComponent));
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/*  318 */     boolean bl = super.damage(world, source, amount);
/*  319 */     if (bl && this.random.nextInt(3) == 0) {
/*  320 */       updateAnger();
/*      */     }
/*      */     
/*  323 */     return bl;
/*      */   }
/*      */   
/*      */   protected boolean shouldAmbientStand() {
/*  327 */     return true;
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   protected SoundEvent getEatSound() {
/*  332 */     return null;
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   protected SoundEvent getAngrySound() {
/*  337 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void playStepSound(BlockPos pos, BlockState state) {
/*  342 */     if (state.isLiquid())
/*  343 */       return;  BlockState blockState = getWorld().getBlockState(pos.up());
/*  344 */     BlockSoundGroup blockSoundGroup = state.getSoundGroup();
/*  345 */     if (blockState.isOf(Blocks.SNOW)) {
/*  346 */       blockSoundGroup = blockState.getSoundGroup();
/*      */     }
/*      */     
/*  349 */     if (hasPassengers() && this.playExtraHorseSounds) {
/*  350 */       this.soundTicks++;
/*  351 */       if (this.soundTicks > 5 && this.soundTicks % 3 == 0) {
/*  352 */         playWalkSound(blockSoundGroup);
/*  353 */       } else if (this.soundTicks <= 5) {
/*  354 */         playSound(SoundEvents.ENTITY_HORSE_STEP_WOOD, blockSoundGroup.getVolume() * 0.15F, blockSoundGroup.getPitch());
/*      */       } 
/*  356 */     } else if (isWooden(blockSoundGroup)) {
/*  357 */       playSound(SoundEvents.ENTITY_HORSE_STEP_WOOD, blockSoundGroup.getVolume() * 0.15F, blockSoundGroup.getPitch());
/*      */     } else {
/*  359 */       playSound(SoundEvents.ENTITY_HORSE_STEP, blockSoundGroup.getVolume() * 0.15F, blockSoundGroup.getPitch());
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private boolean isWooden(BlockSoundGroup soundGroup) {
/*  365 */     return (soundGroup == BlockSoundGroup.WOOD || soundGroup == BlockSoundGroup.NETHER_WOOD || soundGroup == BlockSoundGroup.NETHER_STEM || soundGroup == BlockSoundGroup.CHERRY_WOOD || soundGroup == BlockSoundGroup.BAMBOO_WOOD);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected void playWalkSound(BlockSoundGroup group) {
/*  373 */     playSound(SoundEvents.ENTITY_HORSE_GALLOP, group.getVolume() * 0.15F, group.getPitch());
/*      */   }
/*      */   
/*      */   public static DefaultAttributeContainer.Builder createBaseHorseAttributes() {
/*  377 */     return AnimalEntity.createAnimalAttributes()
/*  378 */       .add(EntityAttributes.JUMP_STRENGTH, 0.7D)
/*  379 */       .add(EntityAttributes.MAX_HEALTH, 53.0D)
/*  380 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.22499999403953552D)
/*  381 */       .add(EntityAttributes.STEP_HEIGHT, 1.0D)
/*  382 */       .add(EntityAttributes.SAFE_FALL_DISTANCE, 6.0D)
/*  383 */       .add(EntityAttributes.FALL_DAMAGE_MULTIPLIER, 0.5D);
/*      */   }
/*      */ 
/*      */   
/*      */   public int getLimitPerChunk() {
/*  388 */     return 6;
/*      */   }
/*      */   
/*      */   public int getMaxTemper() {
/*  392 */     return 100;
/*      */   }
/*      */ 
/*      */   
/*      */   protected float getSoundVolume() {
/*  397 */     return 0.8F;
/*      */   }
/*      */ 
/*      */   
/*      */   public int getMinAmbientSoundDelay() {
/*  402 */     return 400;
/*      */   }
/*      */ 
/*      */   
/*      */   public void openInventory(PlayerEntity player) {
/*  407 */     if (!(getWorld()).isClient && (!hasPassengers() || hasPassenger((Entity)player)) && isTame()) {
/*  408 */       player.openHorseInventory(this, (Inventory)this.items);
/*      */     }
/*      */   }
/*      */   
/*      */   public ActionResult interactHorse(PlayerEntity player, ItemStack stack) {
/*  413 */     boolean bl = receiveFood(player, stack);
/*  414 */     if (bl) {
/*  415 */       stack.decrementUnlessCreative(1, (LivingEntity)player);
/*      */     }
/*      */     
/*  418 */     return (bl || (getWorld()).isClient) ? (ActionResult)ActionResult.SUCCESS_SERVER : (ActionResult)ActionResult.PASS;
/*      */   }
/*      */   
/*      */   protected boolean receiveFood(PlayerEntity player, ItemStack item) {
/*  422 */     boolean bl = false;
/*  423 */     float f = 0.0F;
/*  424 */     int i = 0;
/*  425 */     int j = 0;
/*  426 */     if (item.isOf(Items.WHEAT)) {
/*  427 */       f = 2.0F;
/*  428 */       i = 20;
/*  429 */       j = 3;
/*  430 */     } else if (item.isOf(Items.SUGAR)) {
/*  431 */       f = 1.0F;
/*  432 */       i = 30;
/*  433 */       j = 3;
/*  434 */     } else if (item.isOf(Blocks.HAY_BLOCK.asItem())) {
/*  435 */       f = 20.0F;
/*  436 */       i = 180;
/*  437 */     } else if (item.isOf(Items.APPLE)) {
/*  438 */       f = 3.0F;
/*  439 */       i = 60;
/*  440 */       j = 3;
/*  441 */     } else if (item.isOf(Items.CARROT)) {
/*  442 */       f = 3.0F;
/*  443 */       i = 60;
/*  444 */       j = 3;
/*  445 */     } else if (item.isOf(Items.GOLDEN_CARROT)) {
/*  446 */       f = 4.0F;
/*  447 */       i = 60;
/*  448 */       j = 5;
/*  449 */       if (!(getWorld()).isClient && isTame() && getBreedingAge() == 0 && !isInLove()) {
/*  450 */         bl = true;
/*  451 */         lovePlayer(player);
/*      */       } 
/*  453 */     } else if (item.isOf(Items.GOLDEN_APPLE) || item.isOf(Items.ENCHANTED_GOLDEN_APPLE)) {
/*  454 */       f = 10.0F;
/*  455 */       i = 240;
/*  456 */       j = 10;
/*  457 */       if (!(getWorld()).isClient && isTame() && getBreedingAge() == 0 && !isInLove()) {
/*  458 */         bl = true;
/*  459 */         lovePlayer(player);
/*      */       } 
/*      */     } 
/*      */     
/*  463 */     if (getHealth() < getMaxHealth() && f > 0.0F) {
/*  464 */       heal(f);
/*  465 */       bl = true;
/*      */     } 
/*      */     
/*  468 */     if (isBaby() && i > 0) {
/*  469 */       getWorld().addParticleClient((ParticleEffect)ParticleTypes.HAPPY_VILLAGER, getParticleX(1.0D), getRandomBodyY() + 0.5D, getParticleZ(1.0D), 0.0D, 0.0D, 0.0D);
/*  470 */       if (!(getWorld()).isClient) {
/*  471 */         growUp(i);
/*  472 */         bl = true;
/*      */       } 
/*      */     } 
/*      */     
/*  476 */     if (j > 0 && (bl || !isTame()) && getTemper() < getMaxTemper() && !(getWorld()).isClient) {
/*  477 */       addTemper(j);
/*  478 */       bl = true;
/*      */     } 
/*      */     
/*  481 */     if (bl) {
/*  482 */       playEatingAnimation();
/*  483 */       emitGameEvent((RegistryEntry)GameEvent.EAT);
/*      */     } 
/*      */     
/*  486 */     return bl;
/*      */   }
/*      */   
/*      */   protected void putPlayerOnBack(PlayerEntity player) {
/*  490 */     setEatingGrass(false);
/*  491 */     setNotAngry();
/*  492 */     if (!(getWorld()).isClient) {
/*  493 */       player.setYaw(getYaw());
/*  494 */       player.setPitch(getPitch());
/*  495 */       player.startRiding((Entity)this);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isImmobile() {
/*  501 */     return ((super.isImmobile() && hasPassengers() && hasSaddleEquipped()) || isEatingGrass() || isAngry());
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isBreedingItem(ItemStack stack) {
/*  506 */     return stack.isIn(ItemTags.HORSE_FOOD);
/*      */   }
/*      */   
/*      */   private void wagTail() {
/*  510 */     this.tailWagTicks = 1;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void dropInventory(ServerWorld world) {
/*  515 */     super.dropInventory(world);
/*  516 */     if (this.items == null)
/*  517 */       return;  for (int i = 0; i < this.items.size(); i++) {
/*  518 */       ItemStack itemStack = this.items.getStack(i);
/*  519 */       if (!itemStack.isEmpty() && !EnchantmentHelper.hasAnyEnchantmentsWith(itemStack, EnchantmentEffectComponentTypes.PREVENT_EQUIPMENT_DROP)) {
/*  520 */         dropStack(world, itemStack);
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void tickMovement() {
/*  528 */     if (this.random.nextInt(200) == 0) {
/*  529 */       wagTail();
/*      */     }
/*      */     
/*  532 */     super.tickMovement();
/*  533 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (isAlive()) {
/*  534 */         if (this.random.nextInt(900) == 0 && this.deathTime == 0) {
/*  535 */           heal(1.0F);
/*      */         }
/*      */         
/*  538 */         if (eatsGrass()) {
/*  539 */           if (!isEatingGrass() && !hasPassengers() && this.random.nextInt(300) == 0)
/*      */           {
/*      */             
/*  542 */             if (serverWorld.getBlockState(getBlockPos().down()).isOf(Blocks.GRASS_BLOCK)) {
/*  543 */               setEatingGrass(true);
/*      */             }
/*      */           }
/*  546 */           if (isEatingGrass() && ++this.eatingGrassTicks > 50) {
/*  547 */             this.eatingGrassTicks = 0;
/*  548 */             setEatingGrass(false);
/*      */           } 
/*      */         } 
/*      */         
/*  552 */         walkToParent(serverWorld);
/*      */         return;
/*      */       }  }
/*      */   
/*      */   } protected void walkToParent(ServerWorld world) {
/*  557 */     if (isBred() && isBaby() && !isEatingGrass()) {
/*  558 */       LivingEntity livingEntity = world.getClosestEntity(AbstractHorseEntity.class, PARENT_HORSE_PREDICATE, (LivingEntity)this, getX(), getY(), getZ(), getBoundingBox().expand(16.0D));
/*      */ 
/*      */       
/*  561 */       if (livingEntity != null && squaredDistanceTo((Entity)livingEntity) > 4.0D) {
/*  562 */         this.navigation.findPathTo((Entity)livingEntity, 0);
/*      */       }
/*      */     } 
/*      */   }
/*      */   
/*      */   public boolean eatsGrass() {
/*  568 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   public void tick() {
/*  573 */     super.tick();
/*  574 */     if (this.eatingTicks > 0 && ++this.eatingTicks > 30) {
/*  575 */       this.eatingTicks = 0;
/*  576 */       setHorseFlag(64, false);
/*      */     } 
/*      */     
/*  579 */     if (this.angryTicks > 0 && --this.angryTicks <= 0) {
/*  580 */       setNotAngry();
/*      */     }
/*      */     
/*  583 */     if (this.tailWagTicks > 0 && ++this.tailWagTicks > 8) {
/*  584 */       this.tailWagTicks = 0;
/*      */     }
/*      */     
/*  587 */     if (this.field_6958 > 0) {
/*  588 */       this.field_6958++;
/*  589 */       if (this.field_6958 > 300) {
/*  590 */         this.field_6958 = 0;
/*      */       }
/*      */     } 
/*      */     
/*  594 */     this.lastEatingGrassAnimationProgress = this.eatingGrassAnimationProgress;
/*  595 */     if (isEatingGrass()) {
/*  596 */       this.eatingGrassAnimationProgress += (1.0F - this.eatingGrassAnimationProgress) * 0.4F + 0.05F;
/*  597 */       if (this.eatingGrassAnimationProgress > 1.0F) {
/*  598 */         this.eatingGrassAnimationProgress = 1.0F;
/*      */       }
/*      */     } else {
/*  601 */       this.eatingGrassAnimationProgress += (0.0F - this.eatingGrassAnimationProgress) * 0.4F - 0.05F;
/*  602 */       if (this.eatingGrassAnimationProgress < 0.0F) {
/*  603 */         this.eatingGrassAnimationProgress = 0.0F;
/*      */       }
/*      */     } 
/*      */     
/*  607 */     this.lastAngryAnimationProgress = this.angryAnimationProgress;
/*  608 */     if (isAngry()) {
/*  609 */       this.eatingGrassAnimationProgress = 0.0F;
/*  610 */       this.lastEatingGrassAnimationProgress = this.eatingGrassAnimationProgress;
/*  611 */       this.angryAnimationProgress += (1.0F - this.angryAnimationProgress) * 0.4F + 0.05F;
/*  612 */       if (this.angryAnimationProgress > 1.0F) {
/*  613 */         this.angryAnimationProgress = 1.0F;
/*      */       }
/*      */     } else {
/*  616 */       this.jumping = false;
/*  617 */       this.angryAnimationProgress += (0.8F * this.angryAnimationProgress * this.angryAnimationProgress * this.angryAnimationProgress - this.angryAnimationProgress) * 0.6F - 0.05F;
/*      */       
/*  619 */       if (this.angryAnimationProgress < 0.0F) {
/*  620 */         this.angryAnimationProgress = 0.0F;
/*      */       }
/*      */     } 
/*      */     
/*  624 */     this.lastEatingAnimationProgress = this.eatingAnimationProgress;
/*  625 */     if (getHorseFlag(64)) {
/*  626 */       this.eatingAnimationProgress += (1.0F - this.eatingAnimationProgress) * 0.7F + 0.05F;
/*  627 */       if (this.eatingAnimationProgress > 1.0F) {
/*  628 */         this.eatingAnimationProgress = 1.0F;
/*      */       }
/*      */     } else {
/*  631 */       this.eatingAnimationProgress += (0.0F - this.eatingAnimationProgress) * 0.7F - 0.05F;
/*  632 */       if (this.eatingAnimationProgress < 0.0F) {
/*  633 */         this.eatingAnimationProgress = 0.0F;
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public ActionResult interactMob(PlayerEntity player, Hand hand) {
/*  640 */     if (hasPassengers() || isBaby())
/*  641 */       return super.interactMob(player, hand); 
/*  642 */     if (isTame() && player.shouldCancelInteraction()) {
/*  643 */       openInventory(player);
/*  644 */       return (ActionResult)ActionResult.SUCCESS;
/*      */     } 
/*  646 */     ItemStack itemStack = player.getStackInHand(hand);
/*  647 */     if (!itemStack.isEmpty()) {
/*  648 */       ActionResult actionResult = itemStack.useOnEntity(player, (LivingEntity)this, hand);
/*  649 */       if (actionResult.isAccepted()) {
/*  650 */         return actionResult;
/*      */       }
/*      */       
/*  653 */       if (canEquip(itemStack, EquipmentSlot.BODY) && !isWearingBodyArmor()) {
/*  654 */         equipHorseArmor(player, itemStack);
/*  655 */         return (ActionResult)ActionResult.SUCCESS;
/*      */       } 
/*      */     } 
/*      */     
/*  659 */     putPlayerOnBack(player);
/*  660 */     return (ActionResult)ActionResult.SUCCESS;
/*      */   }
/*      */ 
/*      */   
/*      */   private void setEating() {
/*  665 */     if (!(getWorld()).isClient) {
/*  666 */       this.eatingTicks = 1;
/*  667 */       setHorseFlag(64, true);
/*      */     } 
/*      */   }
/*      */   
/*      */   public void setEatingGrass(boolean eatingGrass) {
/*  672 */     setHorseFlag(16, eatingGrass);
/*      */   }
/*      */   
/*      */   public void setAngry(int ticks) {
/*  676 */     setEatingGrass(false);
/*  677 */     setHorseFlag(32, true);
/*  678 */     this.angryTicks = ticks;
/*      */   }
/*      */   
/*      */   public void setNotAngry() {
/*  682 */     setHorseFlag(32, false);
/*  683 */     this.angryTicks = 0;
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   public SoundEvent getAmbientStandSound() {
/*  688 */     return getAmbientSound();
/*      */   }
/*      */   
/*      */   public void updateAnger() {
/*  692 */     if (shouldAmbientStand() && (canActVoluntarily() || !(getWorld()).isClient)) {
/*  693 */       setAngry(20);
/*      */     }
/*      */   }
/*      */   
/*      */   public void playAngrySound() {
/*  698 */     if (!isAngry() && !(getWorld()).isClient) {
/*  699 */       updateAnger();
/*  700 */       playSound(getAngrySound());
/*      */     } 
/*      */   }
/*      */   
/*      */   public boolean bondWithPlayer(PlayerEntity player) {
/*  705 */     setOwner((LivingEntity)player);
/*  706 */     setTame(true);
/*  707 */     if (player instanceof ServerPlayerEntity) {
/*  708 */       Criteria.TAME_ANIMAL.trigger((ServerPlayerEntity)player, this);
/*      */     }
/*      */     
/*  711 */     getWorld().sendEntityStatus((Entity)this, (byte)7);
/*  712 */     return true;
/*      */   }
/*      */ 
/*      */   
/*      */   protected void tickControlled(PlayerEntity controllingPlayer, Vec3d movementInput) {
/*  717 */     super.tickControlled(controllingPlayer, movementInput);
/*  718 */     Vec2f vec2f = getControlledRotation((LivingEntity)controllingPlayer);
/*  719 */     setRotation(vec2f.y, vec2f.x);
/*  720 */     this.lastYaw = this.bodyYaw = this.headYaw = getYaw();
/*  721 */     if (isLogicalSideForUpdatingMovement()) {
/*  722 */       if (movementInput.z <= 0.0D) {
/*  723 */         this.soundTicks = 0;
/*      */       }
/*      */       
/*  726 */       if (isOnGround()) {
/*  727 */         if (this.jumpStrength > 0.0F && !isJumping()) {
/*  728 */           jump(this.jumpStrength, movementInput);
/*      */         }
/*      */         
/*  731 */         this.jumpStrength = 0.0F;
/*      */       } 
/*      */     } 
/*      */   }
/*      */   
/*      */   protected Vec2f getControlledRotation(LivingEntity controllingPassenger) {
/*  737 */     return new Vec2f(controllingPassenger.getPitch() * 0.5F, controllingPassenger.getYaw());
/*      */   }
/*      */ 
/*      */   
/*      */   protected Vec3d getControlledMovementInput(PlayerEntity controllingPlayer, Vec3d movementInput) {
/*  742 */     if (isOnGround() && this.jumpStrength == 0.0F && isAngry() && !this.jumping) {
/*  743 */       return Vec3d.ZERO;
/*      */     }
/*  745 */     float f = controllingPlayer.sidewaysSpeed * 0.5F;
/*  746 */     float g = controllingPlayer.forwardSpeed;
/*  747 */     if (g <= 0.0F) {
/*  748 */       g *= 0.25F;
/*      */     }
/*      */     
/*  751 */     return new Vec3d(f, 0.0D, g);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected float getSaddledSpeed(PlayerEntity controllingPlayer) {
/*  757 */     return (float)getAttributeValue(EntityAttributes.MOVEMENT_SPEED);
/*      */   }
/*      */   
/*      */   protected void jump(float strength, Vec3d movementInput) {
/*  761 */     double d = getJumpVelocity(strength);
/*  762 */     Vec3d vec3d = getVelocity();
/*  763 */     setVelocity(vec3d.x, d, vec3d.z);
/*  764 */     this.velocityDirty = true;
/*  765 */     if (movementInput.z > 0.0D) {
/*  766 */       float f = MathHelper.sin(getYaw() * 0.017453292F);
/*  767 */       float g = MathHelper.cos(getYaw() * 0.017453292F);
/*  768 */       setVelocity(getVelocity().add((-0.4F * f * strength), 0.0D, (0.4F * g * strength)));
/*      */     } 
/*      */   }
/*      */   
/*      */   protected void playJumpSound() {
/*  773 */     playSound(SoundEvents.ENTITY_HORSE_JUMP, 0.4F, 1.0F);
/*      */   }
/*      */ 
/*      */   
/*      */   protected void writeCustomData(WriteView view) {
/*  778 */     super.writeCustomData(view);
/*  779 */     view.putBoolean("EatingHaystack", isEatingGrass());
/*  780 */     view.putBoolean("Bred", isBred());
/*  781 */     view.putInt("Temper", getTemper());
/*  782 */     view.putBoolean("Tame", isTame());
/*  783 */     LazyEntityReference.writeData(this.ownerReference, view, "Owner");
/*      */   }
/*      */ 
/*      */   
/*      */   protected void readCustomData(ReadView view) {
/*  788 */     super.readCustomData(view);
/*  789 */     setEatingGrass(view.getBoolean("EatingHaystack", false));
/*  790 */     setBred(view.getBoolean("Bred", false));
/*  791 */     setTemper(view.getInt("Temper", 0));
/*  792 */     setTame(view.getBoolean("Tame", false));
/*  793 */     this.ownerReference = LazyEntityReference.fromDataOrPlayerName(view, "Owner", getWorld());
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean canBreedWith(AnimalEntity other) {
/*  798 */     return false;
/*      */   }
/*      */   
/*      */   protected boolean canBreed() {
/*  802 */     return (!hasPassengers() && !hasVehicle() && isTame() && !isBaby() && getHealth() >= getMaxHealth() && isInLove());
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
/*  808 */     return null;
/*      */   }
/*      */   
/*      */   protected void setChildAttributes(PassiveEntity other, AbstractHorseEntity child) {
/*  812 */     setChildAttribute(other, child, EntityAttributes.MAX_HEALTH, MIN_HEALTH_BONUS, MAX_HEALTH_BONUS);
/*  813 */     setChildAttribute(other, child, EntityAttributes.JUMP_STRENGTH, MIN_JUMP_STRENGTH_BONUS, MAX_JUMP_STRENGTH_BONUS);
/*  814 */     setChildAttribute(other, child, EntityAttributes.MOVEMENT_SPEED, MIN_MOVEMENT_SPEED_BONUS, MAX_MOVEMENT_SPEED_BONUS);
/*      */   }
/*      */   
/*      */   private void setChildAttribute(PassiveEntity other, AbstractHorseEntity child, RegistryEntry<EntityAttribute> attribute, double min, double max) {
/*  818 */     double d = calculateAttributeBaseValue(getAttributeBaseValue(attribute), other.getAttributeBaseValue(attribute), min, max, this.random);
/*  819 */     child.getAttributeInstance(attribute).setBaseValue(d);
/*      */   }
/*      */   
/*      */   static double calculateAttributeBaseValue(double parentBase, double otherParentBase, double min, double max, Random random) {
/*  823 */     if (max <= min) {
/*  824 */       throw new IllegalArgumentException("Incorrect range for an attribute");
/*      */     }
/*  826 */     parentBase = MathHelper.clamp(parentBase, min, max);
/*  827 */     otherParentBase = MathHelper.clamp(otherParentBase, min, max);
/*  828 */     double d = 0.15D * (max - min);
/*  829 */     double e = Math.abs(parentBase - otherParentBase) + d * 2.0D;
/*  830 */     double f = (parentBase + otherParentBase) / 2.0D;
/*  831 */     double g = (random.nextDouble() + random.nextDouble() + random.nextDouble()) / 3.0D - 0.5D;
/*  832 */     double h = f + e * g;
/*  833 */     if (h > max) {
/*  834 */       double i = h - max;
/*  835 */       return max - i;
/*  836 */     }  if (h < min) {
/*  837 */       double i = min - h;
/*  838 */       return min + i;
/*      */     } 
/*  840 */     return h;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public float getEatingGrassAnimationProgress(float tickProgress) {
/*  846 */     return MathHelper.lerp(tickProgress, this.lastEatingGrassAnimationProgress, this.eatingGrassAnimationProgress);
/*      */   }
/*      */   
/*      */   public float getAngryAnimationProgress(float tickProgress) {
/*  850 */     return MathHelper.lerp(tickProgress, this.lastAngryAnimationProgress, this.angryAnimationProgress);
/*      */   }
/*      */   
/*      */   public float getEatingAnimationProgress(float tickProgress) {
/*  854 */     return MathHelper.lerp(tickProgress, this.lastEatingAnimationProgress, this.eatingAnimationProgress);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setJumpStrength(int strength) {
/*  859 */     if (!hasSaddleEquipped())
/*  860 */       return;  if (strength < 0) {
/*  861 */       strength = 0;
/*      */     } else {
/*  863 */       this.jumping = true;
/*  864 */       updateAnger();
/*      */     } 
/*      */     
/*  867 */     if (strength >= 90) {
/*  868 */       this.jumpStrength = 1.0F;
/*      */     } else {
/*  870 */       this.jumpStrength = 0.4F + 0.4F * strength / 90.0F;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public boolean canJump() {
/*  877 */     return hasSaddleEquipped();
/*      */   }
/*      */ 
/*      */   
/*      */   public void startJumping(int height) {
/*  882 */     this.jumping = true;
/*  883 */     updateAnger();
/*  884 */     playJumpSound();
/*      */   }
/*      */ 
/*      */   
/*      */   public void stopJumping() {}
/*      */ 
/*      */   
/*      */   protected void spawnPlayerReactionParticles(boolean positive) {
/*  892 */     SimpleParticleType simpleParticleType = positive ? ParticleTypes.HEART : ParticleTypes.SMOKE;
/*      */     
/*  894 */     for (int i = 0; i < 7; i++) {
/*  895 */       double d = this.random.nextGaussian() * 0.02D;
/*  896 */       double e = this.random.nextGaussian() * 0.02D;
/*  897 */       double f = this.random.nextGaussian() * 0.02D;
/*  898 */       getWorld().addParticleClient((ParticleEffect)simpleParticleType, getParticleX(1.0D), getRandomBodyY() + 0.5D, getParticleZ(1.0D), d, e, f);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void handleStatus(byte status) {
/*  904 */     if (status == 7) {
/*  905 */       spawnPlayerReactionParticles(true);
/*  906 */     } else if (status == 6) {
/*  907 */       spawnPlayerReactionParticles(false);
/*      */     } else {
/*  909 */       super.handleStatus(status);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   protected void updatePassengerPosition(Entity passenger, Entity.PositionUpdater positionUpdater) {
/*  915 */     super.updatePassengerPosition(passenger, positionUpdater);
/*  916 */     if (passenger instanceof LivingEntity) {
/*  917 */       ((LivingEntity)passenger).bodyYaw = this.bodyYaw;
/*      */     }
/*      */   }
/*      */   
/*      */   protected static float getChildHealthBonus(IntUnaryOperator randomIntGetter) {
/*  922 */     return 15.0F + randomIntGetter.applyAsInt(8) + randomIntGetter.applyAsInt(9);
/*      */   }
/*      */   
/*      */   protected static double getChildJumpStrengthBonus(DoubleSupplier randomDoubleGetter) {
/*  926 */     return 0.4000000059604645D + randomDoubleGetter.getAsDouble() * 0.2D + randomDoubleGetter.getAsDouble() * 0.2D + randomDoubleGetter.getAsDouble() * 0.2D;
/*      */   }
/*      */   
/*      */   protected static double getChildMovementSpeedBonus(DoubleSupplier randomDoubleGetter) {
/*  930 */     return (0.44999998807907104D + randomDoubleGetter.getAsDouble() * 0.3D + randomDoubleGetter.getAsDouble() * 0.3D + randomDoubleGetter.getAsDouble() * 0.3D) * 0.25D;
/*      */   }
/*      */ 
/*      */   
/*      */   public boolean isClimbing() {
/*  935 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   public StackReference getStackReference(int mappedIndex) {
/*  940 */     int i = mappedIndex - 500;
/*  941 */     return (i >= 0 && i < this.items.size()) ? StackReference.of((Inventory)this.items, i) : super.getStackReference(mappedIndex);
/*      */   }
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public LivingEntity getControllingPassenger() {
/*  947 */     if (hasSaddleEquipped()) { Entity entity = getFirstPassenger(); if (entity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)entity;
/*  948 */         return (LivingEntity)playerEntity; }  }
/*  949 */      return super.getControllingPassenger();
/*      */   }
/*      */   
/*      */   @Nullable
/*      */   private Vec3d locateSafeDismountingPos(Vec3d offset, LivingEntity passenger) {
/*  954 */     double d = getX() + offset.x;
/*  955 */     double e = (getBoundingBox()).minY;
/*  956 */     double f = getZ() + offset.z;
/*  957 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*      */     UnmodifiableIterator<EntityPose> unmodifiableIterator;
/*  959 */     label18: for (unmodifiableIterator = passenger.getPoses().iterator(); unmodifiableIterator.hasNext(); ) { EntityPose entityPose = unmodifiableIterator.next();
/*  960 */       mutable.set(d, e, f);
/*  961 */       double g = (getBoundingBox()).maxY + 0.75D;
/*      */       
/*      */       while (true) {
/*  964 */         double h = getWorld().getDismountHeight((BlockPos)mutable);
/*  965 */         if (mutable.getY() + h > g) {
/*      */           continue label18;
/*      */         }
/*      */         
/*  969 */         if (Dismounting.canDismountInBlock(h)) {
/*  970 */           Box box = passenger.getBoundingBox(entityPose);
/*  971 */           Vec3d vec3d = new Vec3d(d, mutable.getY() + h, f);
/*  972 */           if (Dismounting.canPlaceEntityAt((CollisionView)getWorld(), passenger, box.offset(vec3d))) {
/*  973 */             passenger.setPose(entityPose);
/*  974 */             return vec3d;
/*      */           } 
/*      */         } 
/*      */         
/*  978 */         mutable.move(Direction.UP);
/*  979 */         if (mutable.getY() >= g)
/*      */           continue label18; 
/*      */       }  }
/*  982 */      return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public Vec3d updatePassengerForDismount(LivingEntity passenger) {
/*  987 */     Vec3d vec3d = getPassengerDismountOffset(getWidth(), passenger.getWidth(), getYaw() + ((passenger.getMainArm() == Arm.RIGHT) ? 90.0F : -90.0F));
/*  988 */     Vec3d vec3d2 = locateSafeDismountingPos(vec3d, passenger);
/*  989 */     if (vec3d2 != null) {
/*  990 */       return vec3d2;
/*      */     }
/*  992 */     Vec3d vec3d3 = getPassengerDismountOffset(getWidth(), passenger.getWidth(), getYaw() + ((passenger.getMainArm() == Arm.LEFT) ? 90.0F : -90.0F));
/*  993 */     Vec3d vec3d4 = locateSafeDismountingPos(vec3d3, passenger);
/*  994 */     return (vec3d4 != null) ? vec3d4 : getPos();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected void initAttributes(Random random) {}
/*      */ 
/*      */   
/*      */   @Nullable
/*      */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 1004 */     if (entityData == null) {
/* 1005 */       entityData = new PassiveEntity.PassiveData(0.2F);
/*      */     }
/*      */     
/* 1008 */     initAttributes(world.getRandom());
/* 1009 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*      */   }
/*      */   
/*      */   public boolean areInventoriesDifferent(Inventory inventory) {
/* 1013 */     return (this.items != inventory);
/*      */   }
/*      */   
/*      */   public int getMinAmbientStandDelay() {
/* 1017 */     return getMinAmbientSoundDelay();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   protected Vec3d getPassengerAttachmentPos(Entity passenger, EntityDimensions dimensions, float scaleFactor) {
/* 1023 */     return super.getPassengerAttachmentPos(passenger, dimensions, scaleFactor).add((new Vec3d(0.0D, 0.15D * this.lastAngryAnimationProgress * scaleFactor, -0.7D * this.lastAngryAnimationProgress * scaleFactor))
/*      */         
/* 1025 */         .rotateY(-getYaw() * 0.017453292F));
/*      */   }
/*      */ 
/*      */   
/*      */   public int getInventoryColumns() {
/* 1030 */     return 0;
/*      */   }
/*      */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\AbstractHorseEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */