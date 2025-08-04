/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import java.util.List;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.block.BedBlock;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.FoodComponent;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityPose;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.Variants;
/*     */ import net.minecraft.entity.ai.goal.AnimalMateGoal;
/*     */ import net.minecraft.entity.ai.goal.AttackGoal;
/*     */ import net.minecraft.entity.ai.goal.CatSitOnBlockGoal;
/*     */ import net.minecraft.entity.ai.goal.FleeEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.FollowOwnerGoal;
/*     */ import net.minecraft.entity.ai.goal.GoToBedAndSleepGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.LookAtEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.PounceAtTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.SitGoal;
/*     */ import net.minecraft.entity.ai.goal.SwimGoal;
/*     */ import net.minecraft.entity.ai.goal.UntamedActiveTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.spawn.SpawnContext;
/*     */ import net.minecraft.item.DyeItem;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.predicate.entity.EntityPredicates;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.DyeColor;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CatEntity
/*     */   extends TameableEntity
/*     */ {
/*     */   public static final double CROUCHING_SPEED = 0.6D;
/*     */   public static final double NORMAL_SPEED = 0.8D;
/*     */   public static final double SPRINTING_SPEED = 1.33D;
/*     */   private static final TrackedData<RegistryEntry<CatVariant>> CAT_VARIANT = DataTracker.registerData(CatEntity.class, TrackedDataHandlerRegistry.CAT_VARIANT);
/*     */   private static final TrackedData<Boolean> IN_SLEEPING_POSE = DataTracker.registerData(CatEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final TrackedData<Boolean> HEAD_DOWN = DataTracker.registerData(CatEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final TrackedData<Integer> COLLAR_COLOR = DataTracker.registerData(CatEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   private static final RegistryKey<CatVariant> DEFAULT_VARIANT = CatVariants.BLACK;
/*     */   private static final DyeColor DEFAULT_COLLAR_COLOR = DyeColor.RED;
/*     */   
/*     */   public CatEntity(EntityType<? extends CatEntity> entityType, World world) {
/*  92 */     super((EntityType)entityType, world);
/*  93 */     onTamedChanged();
/*     */   } @Nullable
/*     */   private CatFleeGoal<PlayerEntity> fleeGoal; @Nullable
/*     */   private net.minecraft.entity.ai.goal.TemptGoal temptGoal; private float sleepAnimation; private float lastSleepAnimation; private float tailCurlAnimation; private float lastTailCurlAnimation; private boolean nearSleepingPlayer; private float headDownAnimation; private float lastHeadDownAnimation;
/*     */   protected void initGoals() {
/*  98 */     this.temptGoal = new TemptGoal(this, 0.6D, stack -> stack.isIn(ItemTags.CAT_FOOD), true);
/*  99 */     this.goalSelector.add(1, (Goal)new SwimGoal((MobEntity)this));
/* 100 */     this.goalSelector.add(1, (Goal)new TameableEntity.TameableEscapeDangerGoal(this, 1.5D));
/* 101 */     this.goalSelector.add(2, (Goal)new SitGoal(this));
/* 102 */     this.goalSelector.add(3, new SleepWithOwnerGoal(this));
/* 103 */     this.goalSelector.add(4, (Goal)this.temptGoal);
/* 104 */     this.goalSelector.add(5, (Goal)new GoToBedAndSleepGoal(this, 1.1D, 8));
/* 105 */     this.goalSelector.add(6, (Goal)new FollowOwnerGoal(this, 1.0D, 10.0F, 5.0F));
/* 106 */     this.goalSelector.add(7, (Goal)new CatSitOnBlockGoal(this, 0.8D));
/* 107 */     this.goalSelector.add(8, (Goal)new PounceAtTargetGoal((MobEntity)this, 0.3F));
/* 108 */     this.goalSelector.add(9, (Goal)new AttackGoal((MobEntity)this));
/* 109 */     this.goalSelector.add(10, (Goal)new AnimalMateGoal(this, 0.8D));
/* 110 */     this.goalSelector.add(11, (Goal)new WanderAroundFarGoal(this, 0.8D, 1.0000001E-5F));
/* 111 */     this.goalSelector.add(12, (Goal)new LookAtEntityGoal((MobEntity)this, PlayerEntity.class, 10.0F));
/* 112 */     this.targetSelector.add(1, (Goal)new UntamedActiveTargetGoal(this, RabbitEntity.class, false, null));
/* 113 */     this.targetSelector.add(1, (Goal)new UntamedActiveTargetGoal(this, TurtleEntity.class, false, TurtleEntity.BABY_TURTLE_ON_LAND_FILTER));
/*     */   }
/*     */   
/*     */   public RegistryEntry<CatVariant> getVariant() {
/* 117 */     return (RegistryEntry<CatVariant>)this.dataTracker.get(CAT_VARIANT);
/*     */   }
/*     */   
/*     */   private void setVariant(RegistryEntry<CatVariant> variant) {
/* 121 */     this.dataTracker.set(CAT_VARIANT, variant);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T> T get(ComponentType<? extends T> type) {
/* 127 */     if (type == DataComponentTypes.CAT_VARIANT) {
/* 128 */       return (T)castComponentValue(type, getVariant());
/*     */     }
/* 130 */     return (T)((type == DataComponentTypes.CAT_COLLAR) ? castComponentValue(type, getCollarColor()) : super.get(type));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void copyComponentsFrom(ComponentsAccess from) {
/* 136 */     copyComponentFrom(from, DataComponentTypes.CAT_VARIANT);
/* 137 */     copyComponentFrom(from, DataComponentTypes.CAT_COLLAR);
/* 138 */     super.copyComponentsFrom(from);
/*     */   }
/*     */ 
/*     */   
/*     */   protected <T> boolean setApplicableComponent(ComponentType<T> type, T value) {
/* 143 */     if (type == DataComponentTypes.CAT_VARIANT) {
/* 144 */       setVariant((RegistryEntry<CatVariant>)castComponentValue(DataComponentTypes.CAT_VARIANT, value));
/* 145 */       return true;
/* 146 */     }  if (type == DataComponentTypes.CAT_COLLAR) {
/* 147 */       setCollarColor((DyeColor)castComponentValue(DataComponentTypes.CAT_COLLAR, value));
/* 148 */       return true;
/*     */     } 
/* 150 */     return super.setApplicableComponent(type, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setInSleepingPose(boolean sleeping) {
/* 160 */     this.dataTracker.set(IN_SLEEPING_POSE, Boolean.valueOf(sleeping));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isInSleepingPose() {
/* 167 */     return ((Boolean)this.dataTracker.get(IN_SLEEPING_POSE)).booleanValue();
/*     */   }
/*     */   
/*     */   void setHeadDown(boolean headDown) {
/* 171 */     this.dataTracker.set(HEAD_DOWN, Boolean.valueOf(headDown));
/*     */   }
/*     */   
/*     */   boolean isHeadDown() {
/* 175 */     return ((Boolean)this.dataTracker.get(HEAD_DOWN)).booleanValue();
/*     */   }
/*     */   
/*     */   public DyeColor getCollarColor() {
/* 179 */     return DyeColor.byIndex(((Integer)this.dataTracker.get(COLLAR_COLOR)).intValue());
/*     */   }
/*     */   
/*     */   private void setCollarColor(DyeColor color) {
/* 183 */     this.dataTracker.set(COLLAR_COLOR, Integer.valueOf(color.getIndex()));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 188 */     super.initDataTracker(builder);
/* 189 */     builder.add(CAT_VARIANT, Variants.getOrDefaultOrThrow(getRegistryManager(), DEFAULT_VARIANT));
/* 190 */     builder.add(IN_SLEEPING_POSE, Boolean.valueOf(false));
/* 191 */     builder.add(HEAD_DOWN, Boolean.valueOf(false));
/* 192 */     builder.add(COLLAR_COLOR, Integer.valueOf(DEFAULT_COLLAR_COLOR.getIndex()));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 197 */     super.writeCustomData(view);
/* 198 */     Variants.writeVariantToNbt(view, getVariant());
/* 199 */     view.put("CollarColor", DyeColor.INDEX_CODEC, getCollarColor());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 204 */     super.readCustomData(view);
/* 205 */     Variants.readVariantFromNbt(view, RegistryKeys.CAT_VARIANT).ifPresent(this::setVariant);
/* 206 */     setCollarColor(view.read("CollarColor", DyeColor.INDEX_CODEC).orElse(DEFAULT_COLLAR_COLOR));
/*     */   }
/*     */ 
/*     */   
/*     */   public void mobTick(ServerWorld world) {
/* 211 */     if (getMoveControl().isMoving()) {
/* 212 */       double d = getMoveControl().getSpeed();
/* 213 */       if (d == 0.6D) {
/* 214 */         setPose(EntityPose.CROUCHING);
/* 215 */         setSprinting(false);
/* 216 */       } else if (d == 1.33D) {
/* 217 */         setPose(EntityPose.STANDING);
/* 218 */         setSprinting(true);
/*     */       } else {
/* 220 */         setPose(EntityPose.STANDING);
/* 221 */         setSprinting(false);
/*     */       } 
/*     */     } else {
/* 224 */       setPose(EntityPose.STANDING);
/* 225 */       setSprinting(false);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected SoundEvent getAmbientSound() {
/* 232 */     if (isTamed()) {
/* 233 */       if (isInLove()) {
/* 234 */         return SoundEvents.ENTITY_CAT_PURR;
/*     */       }
/* 236 */       return (this.random.nextInt(4) == 0) ? SoundEvents.ENTITY_CAT_PURREOW : SoundEvents.ENTITY_CAT_AMBIENT;
/*     */     } 
/*     */     
/* 239 */     return SoundEvents.ENTITY_CAT_STRAY_AMBIENT;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int getMinAmbientSoundDelay() {
/* 245 */     return 120;
/*     */   }
/*     */   
/*     */   public void hiss() {
/* 249 */     playSound(SoundEvents.ENTITY_CAT_HISS);
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 254 */     return SoundEvents.ENTITY_CAT_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 259 */     return SoundEvents.ENTITY_CAT_DEATH;
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createCatAttributes() {
/* 263 */     return AnimalEntity.createAnimalAttributes()
/* 264 */       .add(EntityAttributes.MAX_HEALTH, 10.0D)
/* 265 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.30000001192092896D)
/* 266 */       .add(EntityAttributes.ATTACK_DAMAGE, 3.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playEatSound() {
/* 271 */     playSound(SoundEvents.ENTITY_CAT_EAT, 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 276 */     super.tick();
/* 277 */     if (this.temptGoal != null && this.temptGoal.isActive() && !isTamed() && this.age % 100 == 0) {
/* 278 */       playSound(SoundEvents.ENTITY_CAT_BEG_FOR_FOOD, 1.0F, 1.0F);
/*     */     }
/*     */     
/* 281 */     updateAnimations();
/*     */   }
/*     */   
/*     */   private void updateAnimations() {
/* 285 */     if ((isInSleepingPose() || isHeadDown()) && this.age % 5 == 0) {
/* 286 */       playSound(SoundEvents.ENTITY_CAT_PURR, 0.6F + 0.4F * (this.random.nextFloat() - this.random.nextFloat()), 1.0F);
/*     */     }
/*     */     
/* 289 */     updateSleepAnimation();
/* 290 */     updateHeadDownAnimation();
/* 291 */     this.nearSleepingPlayer = false;
/* 292 */     if (isInSleepingPose()) {
/* 293 */       BlockPos blockPos = getBlockPos();
/*     */       
/* 295 */       List<PlayerEntity> list = getWorld().getNonSpectatingEntities(PlayerEntity.class, (new Box(blockPos)).expand(2.0D, 2.0D, 2.0D)); for (PlayerEntity playerEntity : list) {
/* 296 */         if (playerEntity.isSleeping()) {
/* 297 */           this.nearSleepingPlayer = true;
/*     */           break;
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean isNearSleepingPlayer() {
/* 305 */     return this.nearSleepingPlayer;
/*     */   }
/*     */   
/*     */   private void updateSleepAnimation() {
/* 309 */     this.lastSleepAnimation = this.sleepAnimation;
/* 310 */     this.lastTailCurlAnimation = this.tailCurlAnimation;
/* 311 */     if (isInSleepingPose()) {
/* 312 */       this.sleepAnimation = Math.min(1.0F, this.sleepAnimation + 0.15F);
/* 313 */       this.tailCurlAnimation = Math.min(1.0F, this.tailCurlAnimation + 0.08F);
/*     */     } else {
/* 315 */       this.sleepAnimation = Math.max(0.0F, this.sleepAnimation - 0.22F);
/* 316 */       this.tailCurlAnimation = Math.max(0.0F, this.tailCurlAnimation - 0.13F);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void updateHeadDownAnimation() {
/* 321 */     this.lastHeadDownAnimation = this.headDownAnimation;
/* 322 */     if (isHeadDown()) {
/* 323 */       this.headDownAnimation = Math.min(1.0F, this.headDownAnimation + 0.1F);
/*     */     } else {
/* 325 */       this.headDownAnimation = Math.max(0.0F, this.headDownAnimation - 0.13F);
/*     */     } 
/*     */   }
/*     */   
/*     */   public float getSleepAnimationProgress(float tickProgress) {
/* 330 */     return MathHelper.lerp(tickProgress, this.lastSleepAnimation, this.sleepAnimation);
/*     */   }
/*     */   
/*     */   public float getTailCurlAnimationProgress(float tickProgress) {
/* 334 */     return MathHelper.lerp(tickProgress, this.lastTailCurlAnimation, this.tailCurlAnimation);
/*     */   }
/*     */   
/*     */   public float getHeadDownAnimationProgress(float tickProgress) {
/* 338 */     return MathHelper.lerp(tickProgress, this.lastHeadDownAnimation, this.headDownAnimation);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public CatEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) {
/* 343 */     CatEntity catEntity = (CatEntity)EntityType.CAT.create((World)serverWorld, SpawnReason.BREEDING);
/* 344 */     if (catEntity != null && passiveEntity instanceof CatEntity) { CatEntity catEntity2 = (CatEntity)passiveEntity;
/* 345 */       if (this.random.nextBoolean()) {
/* 346 */         catEntity.setVariant(getVariant());
/*     */       } else {
/* 348 */         catEntity.setVariant(catEntity2.getVariant());
/*     */       } 
/*     */       
/* 351 */       if (isTamed()) {
/* 352 */         catEntity.setOwner(getOwnerReference());
/* 353 */         catEntity.setTamed(true, true);
/* 354 */         DyeColor dyeColor = getCollarColor();
/* 355 */         DyeColor dyeColor2 = catEntity2.getCollarColor();
/* 356 */         catEntity.setCollarColor(DyeColor.mixColors(serverWorld, dyeColor, dyeColor2));
/*     */       }  }
/*     */ 
/*     */     
/* 360 */     return catEntity;
/*     */   }
/*     */   
/*     */   public boolean canBreedWith(AnimalEntity other) {
/*     */     CatEntity catEntity;
/* 365 */     if (!isTamed()) {
/* 366 */       return false;
/*     */     }
/* 368 */     if (other instanceof CatEntity) { catEntity = (CatEntity)other; } else { return false; }  return (catEntity.isTamed() && super.canBreedWith(other));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 375 */     entityData = super.initialize(world, difficulty, spawnReason, entityData);
/* 376 */     Variants.select(SpawnContext.of(world, getBlockPos()), RegistryKeys.CAT_VARIANT).ifPresent(this::setVariant);
/* 377 */     return entityData;
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult interactMob(PlayerEntity player, Hand hand) {
/* 382 */     ItemStack itemStack = player.getStackInHand(hand);
/* 383 */     Item item = itemStack.getItem();
/* 384 */     if (isTamed()) {
/* 385 */       if (isOwner((LivingEntity)player)) {
/* 386 */         if (item instanceof DyeItem) { DyeItem dyeItem = (DyeItem)item;
/* 387 */           DyeColor dyeColor = dyeItem.getColor();
/* 388 */           if (dyeColor != getCollarColor()) {
/* 389 */             if (!getWorld().isClient()) {
/* 390 */               setCollarColor(dyeColor);
/* 391 */               itemStack.decrementUnlessCreative(1, (LivingEntity)player);
/* 392 */               setPersistent();
/*     */             } 
/*     */             
/* 395 */             return (ActionResult)ActionResult.SUCCESS;
/*     */           }  }
/* 397 */         else if (isBreedingItem(itemStack) && getHealth() < getMaxHealth())
/* 398 */         { if (!getWorld().isClient()) {
/* 399 */             eat(player, hand, itemStack);
/* 400 */             FoodComponent foodComponent = (FoodComponent)itemStack.get(DataComponentTypes.FOOD);
/* 401 */             heal((foodComponent != null) ? foodComponent.nutrition() : 1.0F);
/* 402 */             playEatSound();
/*     */           } 
/*     */           
/* 405 */           return (ActionResult)ActionResult.SUCCESS; }
/*     */ 
/*     */         
/* 408 */         ActionResult actionResult1 = super.interactMob(player, hand);
/* 409 */         if (!actionResult1.isAccepted()) {
/* 410 */           setSitting(!isSitting());
/* 411 */           return (ActionResult)ActionResult.SUCCESS;
/*     */         } 
/*     */         
/* 414 */         return actionResult1;
/*     */       } 
/* 416 */     } else if (isBreedingItem(itemStack)) {
/* 417 */       if (!getWorld().isClient()) {
/* 418 */         eat(player, hand, itemStack);
/* 419 */         tryTame(player);
/* 420 */         setPersistent();
/* 421 */         playEatSound();
/*     */       } 
/*     */       
/* 424 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/*     */     
/* 427 */     ActionResult actionResult = super.interactMob(player, hand);
/* 428 */     if (actionResult.isAccepted()) {
/* 429 */       setPersistent();
/*     */     }
/*     */     
/* 432 */     return actionResult;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isBreedingItem(ItemStack stack) {
/* 437 */     return stack.isIn(ItemTags.CAT_FOOD);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canImmediatelyDespawn(double distanceSquared) {
/* 442 */     return (!isTamed() && this.age > 2400);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTamed(boolean tamed, boolean updateAttributes) {
/* 447 */     super.setTamed(tamed, updateAttributes);
/* 448 */     onTamedChanged();
/*     */   }
/*     */   
/*     */   protected void onTamedChanged() {
/* 452 */     if (this.fleeGoal == null) {
/* 453 */       this.fleeGoal = new CatFleeGoal<>(this, PlayerEntity.class, 16.0F, 0.8D, 1.33D);
/*     */     }
/*     */     
/* 456 */     this.goalSelector.remove((Goal)this.fleeGoal);
/* 457 */     if (!isTamed()) {
/* 458 */       this.goalSelector.add(4, (Goal)this.fleeGoal);
/*     */     }
/*     */   }
/*     */   
/*     */   private void tryTame(PlayerEntity player) {
/* 463 */     if (this.random.nextInt(3) == 0) {
/* 464 */       setTamedBy(player);
/* 465 */       setSitting(true);
/* 466 */       getWorld().sendEntityStatus((Entity)this, (byte)7);
/*     */     } else {
/* 468 */       getWorld().sendEntityStatus((Entity)this, (byte)6);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean bypassesSteppingEffects() {
/* 474 */     return (isInSneakingPose() || super.bypassesSteppingEffects());
/*     */   }
/*     */   
/*     */   private static class CatFleeGoal<T extends LivingEntity> extends FleeEntityGoal<T> {
/*     */     private final CatEntity cat;
/*     */     
/*     */     public CatFleeGoal(CatEntity cat, Class<T> fleeFromType, float distance, double slowSpeed, double fastSpeed) {
/* 481 */       super(cat, fleeFromType, distance, slowSpeed, fastSpeed, EntityPredicates.EXCEPT_CREATIVE_OR_SPECTATOR::test);
/* 482 */       this.cat = cat;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 487 */       return (!this.cat.isTamed() && super.canStart());
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldContinue() {
/* 492 */       return (!this.cat.isTamed() && super.shouldContinue());
/*     */     }
/*     */   }
/*     */   
/*     */   private static class SleepWithOwnerGoal extends Goal {
/*     */     private final CatEntity cat;
/*     */     @Nullable
/*     */     private PlayerEntity owner;
/*     */     @Nullable
/*     */     private BlockPos bedPos;
/*     */     private int ticksOnBed;
/*     */     
/*     */     public SleepWithOwnerGoal(CatEntity cat) {
/* 505 */       this.cat = cat;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 510 */       if (!this.cat.isTamed())
/* 511 */         return false; 
/* 512 */       if (this.cat.isSitting()) {
/* 513 */         return false;
/*     */       }
/* 515 */       LivingEntity livingEntity = this.cat.getOwner();
/* 516 */       if (livingEntity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)livingEntity;
/* 517 */         this.owner = playerEntity;
/* 518 */         if (!livingEntity.isSleeping()) {
/* 519 */           return false;
/*     */         }
/*     */         
/* 522 */         if (this.cat.squaredDistanceTo((Entity)this.owner) > 100.0D) {
/* 523 */           return false;
/*     */         }
/*     */         
/* 526 */         BlockPos blockPos = this.owner.getBlockPos();
/* 527 */         BlockState blockState = this.cat.getWorld().getBlockState(blockPos);
/* 528 */         if (blockState.isIn(BlockTags.BEDS)) {
/*     */ 
/*     */           
/* 531 */           this.bedPos = blockState.getOrEmpty((Property)BedBlock.FACING).map(direction -> blockPos.offset(direction.getOpposite())).orElseGet(() -> new BlockPos((Vec3i)blockPos));
/* 532 */           return !cannotSleep();
/*     */         }  }
/*     */ 
/*     */       
/* 536 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     private boolean cannotSleep() {
/* 541 */       List<CatEntity> list = this.cat.getWorld().getNonSpectatingEntities(CatEntity.class, (new Box(this.bedPos)).expand(2.0D)); for (CatEntity catEntity : list) {
/* 542 */         if (catEntity != this.cat && (catEntity.isInSleepingPose() || catEntity.isHeadDown())) {
/* 543 */           return true;
/*     */         }
/*     */       } 
/*     */       
/* 547 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldContinue() {
/* 552 */       return (this.cat.isTamed() && !this.cat.isSitting() && this.owner != null && this.owner.isSleeping() && this.bedPos != null && !cannotSleep());
/*     */     }
/*     */ 
/*     */     
/*     */     public void start() {
/* 557 */       if (this.bedPos != null) {
/* 558 */         this.cat.setInSittingPose(false);
/* 559 */         this.cat.getNavigation().startMovingTo(this.bedPos.getX(), this.bedPos.getY(), this.bedPos.getZ(), 1.100000023841858D);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public void stop() {
/* 565 */       this.cat.setInSleepingPose(false);
/* 566 */       float f = this.cat.getWorld().getSkyAngle(1.0F);
/* 567 */       if (this.owner.getSleepTimer() >= 100 && f > 0.77D && f < 0.8D && this.cat.getWorld().getRandom().nextFloat() < 0.7D) {
/* 568 */         dropMorningGifts();
/*     */       }
/*     */       
/* 571 */       this.ticksOnBed = 0;
/* 572 */       this.cat.setHeadDown(false);
/* 573 */       this.cat.getNavigation().stop();
/*     */     }
/*     */     
/*     */     private void dropMorningGifts() {
/* 577 */       Random random = this.cat.getRandom();
/* 578 */       BlockPos.Mutable mutable = new BlockPos.Mutable();
/* 579 */       mutable.set(this.cat.isLeashed() ? (Vec3i)this.cat.getLeashHolder().getBlockPos() : (Vec3i)this.cat.getBlockPos());
/* 580 */       this.cat.teleport((mutable.getX() + random.nextInt(11) - 5), (mutable.getY() + random.nextInt(5) - 2), (mutable.getZ() + random.nextInt(11) - 5), false);
/* 581 */       mutable.set((Vec3i)this.cat.getBlockPos());
/* 582 */       this.cat.forEachGiftedItem(getServerWorld((Entity)this.cat), LootTables.CAT_MORNING_GIFT_GAMEPLAY, (world, stack) -> world.spawnEntity((Entity)new ItemEntity((World)world, mutable.getX() - MathHelper.sin(this.cat.bodyYaw * 0.017453292F), mutable.getY(), mutable.getZ() + MathHelper.cos(this.cat.bodyYaw * 0.017453292F), stack)));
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
/*     */ 
/*     */     
/*     */     public void tick() {
/* 600 */       if (this.owner != null && this.bedPos != null) {
/* 601 */         this.cat.setInSittingPose(false);
/* 602 */         this.cat.getNavigation().startMovingTo(this.bedPos.getX(), this.bedPos.getY(), this.bedPos.getZ(), 1.100000023841858D);
/* 603 */         if (this.cat.squaredDistanceTo((Entity)this.owner) < 2.5D) {
/* 604 */           this.ticksOnBed++;
/* 605 */           if (this.ticksOnBed > getTickCount(16)) {
/* 606 */             this.cat.setInSleepingPose(true);
/* 607 */             this.cat.setHeadDown(false);
/*     */           } else {
/* 609 */             this.cat.lookAtEntity((Entity)this.owner, 45.0F, 45.0F);
/* 610 */             this.cat.setHeadDown(true);
/*     */           } 
/*     */         } else {
/* 613 */           this.cat.setInSleepingPose(false);
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private static class TemptGoal extends net.minecraft.entity.ai.goal.TemptGoal {
/*     */     @Nullable
/*     */     private PlayerEntity player;
/*     */     private final CatEntity cat;
/*     */     
/*     */     public TemptGoal(CatEntity cat, double speed, Predicate<ItemStack> foodPredicate, boolean canBeScared) {
/* 625 */       super(cat, speed, foodPredicate, canBeScared);
/* 626 */       this.cat = cat;
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 631 */       super.tick();
/* 632 */       if (this.player == null && this.mob.getRandom().nextInt(getTickCount(600)) == 0) {
/* 633 */         this.player = this.closestPlayer;
/* 634 */       } else if (this.mob.getRandom().nextInt(getTickCount(500)) == 0) {
/* 635 */         this.player = null;
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     protected boolean canBeScared() {
/* 641 */       return (this.player != null && this.player.equals(this.closestPlayer)) ? false : super.canBeScared();
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 646 */       return (super.canStart() && !this.cat.isTamed());
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\CatEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */