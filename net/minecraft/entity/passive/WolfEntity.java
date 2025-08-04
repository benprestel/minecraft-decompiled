/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.FoodComponent;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.Variants;
/*     */ import net.minecraft.entity.ai.TargetPredicate;
/*     */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.AnimalMateGoal;
/*     */ import net.minecraft.entity.ai.goal.AttackWithOwnerGoal;
/*     */ import net.minecraft.entity.ai.goal.FleeEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.FollowOwnerGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.LookAroundGoal;
/*     */ import net.minecraft.entity.ai.goal.LookAtEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.MeleeAttackGoal;
/*     */ import net.minecraft.entity.ai.goal.PounceAtTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.RevengeGoal;
/*     */ import net.minecraft.entity.ai.goal.SitGoal;
/*     */ import net.minecraft.entity.ai.goal.SwimGoal;
/*     */ import net.minecraft.entity.ai.goal.TrackOwnerAttackerGoal;
/*     */ import net.minecraft.entity.ai.goal.UniversalAngerGoal;
/*     */ import net.minecraft.entity.ai.goal.UntamedActiveTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
/*     */ import net.minecraft.entity.ai.goal.WolfBegGoal;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeType;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.mob.AbstractSkeletonEntity;
/*     */ import net.minecraft.entity.mob.Angerable;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.spawn.SpawnContext;
/*     */ import net.minecraft.item.DyeItem;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.particle.ItemStackParticleEffect;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.DamageTypeTags;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.DyeColor;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.TimeHelper;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockRenderView;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class WolfEntity
/*     */   extends TameableEntity
/*     */   implements Angerable
/*     */ {
/*     */   private static final TrackedData<Boolean> BEGGING = DataTracker.registerData(WolfEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final TrackedData<Integer> COLLAR_COLOR = DataTracker.registerData(WolfEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   private static final TrackedData<Integer> ANGER_TIME = DataTracker.registerData(WolfEntity.class, TrackedDataHandlerRegistry.INTEGER);
/*     */   private static final TrackedData<RegistryEntry<WolfVariant>> VARIANT = DataTracker.registerData(WolfEntity.class, TrackedDataHandlerRegistry.WOLF_VARIANT);
/*     */   private static final TrackedData<RegistryEntry<WolfSoundVariant>> SOUND_VARIANT = DataTracker.registerData(WolfEntity.class, TrackedDataHandlerRegistry.WOLF_SOUND_VARIANT);
/*     */   public static final TargetPredicate.EntityPredicate FOLLOW_TAMED_PREDICATE;
/*     */   private static final float WILD_MAX_HEALTH = 8.0F;
/*     */   private static final float TAMED_MAX_HEALTH = 40.0F;
/*     */   private static final float field_49237 = 0.125F;
/*     */   public static final float field_52477 = 0.62831855F;
/*     */   private static final DyeColor DEFAULT_COLLAR_COLOR = DyeColor.RED;
/*     */   private float begAnimationProgress;
/*     */   private float lastBegAnimationProgress;
/*     */   private boolean furWet;
/*     */   private boolean canShakeWaterOff;
/*     */   private float shakeProgress;
/*     */   private float lastShakeProgress;
/*     */   private static final UniformIntProvider ANGER_TIME_RANGE = TimeHelper.betweenSeconds(20, 39);
/*     */   @Nullable
/*     */   private UUID angryAt;
/*     */   
/*     */   public WolfEntity(EntityType<? extends WolfEntity> entityType, World world) {
/* 112 */     super((EntityType)entityType, world);
/* 113 */     setTamed(false, false);
/* 114 */     setPathfindingPenalty(PathNodeType.POWDER_SNOW, -1.0F);
/* 115 */     setPathfindingPenalty(PathNodeType.DANGER_POWDER_SNOW, -1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initGoals() {
/* 120 */     this.goalSelector.add(1, (Goal)new SwimGoal((MobEntity)this));
/* 121 */     this.goalSelector.add(1, (Goal)new TameableEntity.TameableEscapeDangerGoal(this, 1.5D, DamageTypeTags.PANIC_ENVIRONMENTAL_CAUSES));
/* 122 */     this.goalSelector.add(2, (Goal)new SitGoal(this));
/* 123 */     this.goalSelector.add(3, (Goal)new AvoidLlamaGoal<>(this, this, LlamaEntity.class, 24.0F, 1.5D, 1.5D));
/* 124 */     this.goalSelector.add(4, (Goal)new PounceAtTargetGoal((MobEntity)this, 0.4F));
/* 125 */     this.goalSelector.add(5, (Goal)new MeleeAttackGoal(this, 1.0D, true));
/* 126 */     this.goalSelector.add(6, (Goal)new FollowOwnerGoal(this, 1.0D, 10.0F, 2.0F));
/* 127 */     this.goalSelector.add(7, (Goal)new AnimalMateGoal(this, 1.0D));
/* 128 */     this.goalSelector.add(8, (Goal)new WanderAroundFarGoal(this, 1.0D));
/* 129 */     this.goalSelector.add(9, (Goal)new WolfBegGoal(this, 8.0F));
/* 130 */     this.goalSelector.add(10, (Goal)new LookAtEntityGoal((MobEntity)this, PlayerEntity.class, 8.0F));
/* 131 */     this.goalSelector.add(10, (Goal)new LookAroundGoal((MobEntity)this));
/* 132 */     this.targetSelector.add(1, (Goal)new TrackOwnerAttackerGoal(this));
/* 133 */     this.targetSelector.add(2, (Goal)new AttackWithOwnerGoal(this));
/* 134 */     this.targetSelector.add(3, (Goal)(new RevengeGoal(this, new Class[0])).setGroupRevenge(new Class[0]));
/* 135 */     this.targetSelector.add(4, (Goal)new ActiveTargetGoal((MobEntity)this, PlayerEntity.class, 10, true, false, this::shouldAngerAt));
/* 136 */     this.targetSelector.add(5, (Goal)new UntamedActiveTargetGoal(this, AnimalEntity.class, false, FOLLOW_TAMED_PREDICATE));
/* 137 */     this.targetSelector.add(6, (Goal)new UntamedActiveTargetGoal(this, TurtleEntity.class, false, TurtleEntity.BABY_TURTLE_ON_LAND_FILTER));
/* 138 */     this.targetSelector.add(7, (Goal)new ActiveTargetGoal((MobEntity)this, AbstractSkeletonEntity.class, false));
/* 139 */     this.targetSelector.add(8, (Goal)new UniversalAngerGoal((MobEntity)this, true));
/*     */   }
/*     */   
/*     */   public Identifier getTextureId() {
/* 143 */     WolfVariant wolfVariant = (WolfVariant)getVariant().value();
/* 144 */     if (isTamed()) {
/* 145 */       return wolfVariant.assetInfo().tame().texturePath();
/*     */     }
/* 147 */     return hasAngerTime() ? wolfVariant.assetInfo().angry().texturePath() : wolfVariant.assetInfo().wild().texturePath();
/*     */   }
/*     */ 
/*     */   
/*     */   private RegistryEntry<WolfVariant> getVariant() {
/* 152 */     return (RegistryEntry<WolfVariant>)this.dataTracker.get(VARIANT);
/*     */   }
/*     */   
/*     */   private void setVariant(RegistryEntry<WolfVariant> variant) {
/* 156 */     this.dataTracker.set(VARIANT, variant);
/*     */   }
/*     */   
/*     */   private RegistryEntry<WolfSoundVariant> getSoundVariant() {
/* 160 */     return (RegistryEntry<WolfSoundVariant>)this.dataTracker.get(SOUND_VARIANT);
/*     */   }
/*     */   
/*     */   private void setSoundVariant(RegistryEntry<WolfSoundVariant> soundVariant) {
/* 164 */     this.dataTracker.set(SOUND_VARIANT, soundVariant);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T> T get(ComponentType<? extends T> type) {
/* 170 */     if (type == DataComponentTypes.WOLF_VARIANT)
/* 171 */       return (T)castComponentValue(type, getVariant()); 
/* 172 */     if (type == DataComponentTypes.WOLF_SOUND_VARIANT) {
/* 173 */       return (T)castComponentValue(type, getSoundVariant());
/*     */     }
/* 175 */     return (T)((type == DataComponentTypes.WOLF_COLLAR) ? castComponentValue(type, getCollarColor()) : super.get(type));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void copyComponentsFrom(ComponentsAccess from) {
/* 181 */     copyComponentFrom(from, DataComponentTypes.WOLF_VARIANT);
/* 182 */     copyComponentFrom(from, DataComponentTypes.WOLF_SOUND_VARIANT);
/* 183 */     copyComponentFrom(from, DataComponentTypes.WOLF_COLLAR);
/* 184 */     super.copyComponentsFrom(from);
/*     */   }
/*     */ 
/*     */   
/*     */   protected <T> boolean setApplicableComponent(ComponentType<T> type, T value) {
/* 189 */     if (type == DataComponentTypes.WOLF_VARIANT) {
/* 190 */       setVariant((RegistryEntry<WolfVariant>)castComponentValue(DataComponentTypes.WOLF_VARIANT, value));
/* 191 */       return true;
/* 192 */     }  if (type == DataComponentTypes.WOLF_SOUND_VARIANT) {
/* 193 */       setSoundVariant((RegistryEntry<WolfSoundVariant>)castComponentValue(DataComponentTypes.WOLF_SOUND_VARIANT, value));
/* 194 */       return true;
/* 195 */     }  if (type == DataComponentTypes.WOLF_COLLAR) {
/* 196 */       setCollarColor((DyeColor)castComponentValue(DataComponentTypes.WOLF_COLLAR, value));
/* 197 */       return true;
/*     */     } 
/* 199 */     return super.setApplicableComponent(type, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createWolfAttributes() {
/* 204 */     return AnimalEntity.createAnimalAttributes()
/* 205 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.30000001192092896D)
/* 206 */       .add(EntityAttributes.MAX_HEALTH, 8.0D)
/* 207 */       .add(EntityAttributes.ATTACK_DAMAGE, 4.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 212 */     super.initDataTracker(builder);
/* 213 */     Registry<WolfSoundVariant> registry = getRegistryManager().getOrThrow(RegistryKeys.WOLF_SOUND_VARIANT);
/* 214 */     builder.add(VARIANT, Variants.getOrDefaultOrThrow(getRegistryManager(), WolfVariants.DEFAULT));
/* 215 */     Objects.requireNonNull(registry); builder.add(SOUND_VARIANT, registry.getOptional(WolfSoundVariants.CLASSIC).or(registry::getDefaultEntry).orElseThrow());
/* 216 */     builder.add(BEGGING, Boolean.valueOf(false));
/* 217 */     builder.add(COLLAR_COLOR, Integer.valueOf(DEFAULT_COLLAR_COLOR.getIndex()));
/* 218 */     builder.add(ANGER_TIME, Integer.valueOf(0));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playStepSound(BlockPos pos, BlockState state) {
/* 223 */     playSound(SoundEvents.ENTITY_WOLF_STEP, 0.15F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 228 */     super.writeCustomData(view);
/* 229 */     view.put("CollarColor", DyeColor.INDEX_CODEC, getCollarColor());
/* 230 */     Variants.writeVariantToNbt(view, getVariant());
/* 231 */     writeAngerToData(view);
/* 232 */     getSoundVariant().getKey().ifPresent(soundVariant -> writeView.put("sound_variant", RegistryKey.createCodec(RegistryKeys.WOLF_SOUND_VARIANT), soundVariant));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 237 */     super.readCustomData(view);
/* 238 */     Variants.readVariantFromNbt(view, RegistryKeys.WOLF_VARIANT).ifPresent(this::setVariant);
/* 239 */     setCollarColor(view.read("CollarColor", DyeColor.INDEX_CODEC).orElse(DEFAULT_COLLAR_COLOR));
/* 240 */     readAngerFromData(getWorld(), view);
/* 241 */     view.read("sound_variant", RegistryKey.createCodec(RegistryKeys.WOLF_SOUND_VARIANT))
/* 242 */       .flatMap(soundVariantKey -> getRegistryManager().getOrThrow(RegistryKeys.WOLF_SOUND_VARIANT).getOptional(soundVariantKey)).ifPresent(this::setSoundVariant);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 249 */     if (entityData instanceof WolfData) { WolfData wolfData = (WolfData)entityData;
/* 250 */       setVariant(wolfData.variant); }
/*     */     else
/* 252 */     { Optional<? extends RegistryEntry<WolfVariant>> optional = Variants.select(SpawnContext.of(world, getBlockPos()), RegistryKeys.WOLF_VARIANT);
/* 253 */       if (optional.isPresent()) {
/* 254 */         setVariant(optional.get());
/* 255 */         entityData = new WolfData(optional.get());
/*     */       }  }
/*     */ 
/*     */     
/* 259 */     setSoundVariant(WolfSoundVariants.select(getRegistryManager(), world.getRandom()));
/* 260 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 265 */     if (hasAngerTime())
/* 266 */       return (SoundEvent)((WolfSoundVariant)getSoundVariant().value()).growlSound().value(); 
/* 267 */     if (this.random.nextInt(3) == 0) {
/* 268 */       return (isTamed() && getHealth() < 20.0F) ? (SoundEvent)((WolfSoundVariant)getSoundVariant().value()).whineSound().value() : (SoundEvent)((WolfSoundVariant)getSoundVariant().value()).pantSound().value();
/*     */     }
/* 270 */     return (SoundEvent)((WolfSoundVariant)getSoundVariant().value()).ambientSound().value();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 276 */     return shouldArmorAbsorbDamage(source) ? SoundEvents.ITEM_WOLF_ARMOR_DAMAGE : (SoundEvent)((WolfSoundVariant)getSoundVariant().value()).hurtSound().value();
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 281 */     return (SoundEvent)((WolfSoundVariant)getSoundVariant().value()).deathSound().value();
/*     */   }
/*     */ 
/*     */   
/*     */   protected float getSoundVolume() {
/* 286 */     return 0.4F;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/* 291 */     super.tickMovement();
/* 292 */     if (!(getWorld()).isClient && this.furWet && !this.canShakeWaterOff && !isNavigating() && isOnGround()) {
/* 293 */       this.canShakeWaterOff = true;
/* 294 */       this.shakeProgress = 0.0F;
/* 295 */       this.lastShakeProgress = 0.0F;
/* 296 */       getWorld().sendEntityStatus((Entity)this, (byte)8);
/*     */     } 
/*     */     
/* 299 */     if (!(getWorld()).isClient) {
/* 300 */       tickAngerLogic((ServerWorld)getWorld(), true);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 306 */     super.tick();
/* 307 */     if (!isAlive())
/* 308 */       return;  this.lastBegAnimationProgress = this.begAnimationProgress;
/* 309 */     if (isBegging()) {
/* 310 */       this.begAnimationProgress += (1.0F - this.begAnimationProgress) * 0.4F;
/*     */     } else {
/* 312 */       this.begAnimationProgress += (0.0F - this.begAnimationProgress) * 0.4F;
/*     */     } 
/*     */     
/* 315 */     if (isTouchingWaterOrRain()) {
/* 316 */       this.furWet = true;
/* 317 */       if (this.canShakeWaterOff && !(getWorld()).isClient) {
/* 318 */         getWorld().sendEntityStatus((Entity)this, (byte)56);
/* 319 */         resetShake();
/*     */       } 
/* 321 */     } else if ((this.furWet || this.canShakeWaterOff) && this.canShakeWaterOff) {
/* 322 */       if (this.shakeProgress == 0.0F) {
/* 323 */         playSound(SoundEvents.ENTITY_WOLF_SHAKE, getSoundVolume(), (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
/* 324 */         emitGameEvent((RegistryEntry)GameEvent.ENTITY_ACTION);
/*     */       } 
/*     */       
/* 327 */       this.lastShakeProgress = this.shakeProgress;
/* 328 */       this.shakeProgress += 0.05F;
/* 329 */       if (this.lastShakeProgress >= 2.0F) {
/* 330 */         this.furWet = false;
/* 331 */         this.canShakeWaterOff = false;
/* 332 */         this.lastShakeProgress = 0.0F;
/* 333 */         this.shakeProgress = 0.0F;
/*     */       } 
/*     */       
/* 336 */       if (this.shakeProgress > 0.4F) {
/* 337 */         float f = (float)getY();
/* 338 */         int i = (int)(MathHelper.sin((this.shakeProgress - 0.4F) * 3.1415927F) * 7.0F);
/* 339 */         Vec3d vec3d = getVelocity();
/*     */         
/* 341 */         for (int j = 0; j < i; j++) {
/* 342 */           float g = (this.random.nextFloat() * 2.0F - 1.0F) * getWidth() * 0.5F;
/* 343 */           float h = (this.random.nextFloat() * 2.0F - 1.0F) * getWidth() * 0.5F;
/* 344 */           getWorld().addParticleClient((ParticleEffect)ParticleTypes.SPLASH, getX() + g, (f + 0.8F), getZ() + h, vec3d.x, vec3d.y, vec3d.z);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void resetShake() {
/* 352 */     this.canShakeWaterOff = false;
/* 353 */     this.shakeProgress = 0.0F;
/* 354 */     this.lastShakeProgress = 0.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onDeath(DamageSource damageSource) {
/* 359 */     this.furWet = false;
/* 360 */     this.canShakeWaterOff = false;
/* 361 */     this.lastShakeProgress = 0.0F;
/* 362 */     this.shakeProgress = 0.0F;
/* 363 */     super.onDeath(damageSource);
/*     */   }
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
/*     */   public float getFurWetBrightnessMultiplier(float tickProgress) {
/* 377 */     return !this.furWet ? 1.0F : Math.min(0.75F + MathHelper.lerp(tickProgress, this.lastShakeProgress, this.shakeProgress) / 2.0F * 0.25F, 1.0F);
/*     */   }
/*     */   
/*     */   public float getShakeProgress(float tickProgress) {
/* 381 */     return MathHelper.lerp(tickProgress, this.lastShakeProgress, this.shakeProgress);
/*     */   }
/*     */   
/*     */   public float getBegAnimationProgress(float tickProgress) {
/* 385 */     return MathHelper.lerp(tickProgress, this.lastBegAnimationProgress, this.begAnimationProgress) * 0.15F * 3.1415927F;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxLookPitchChange() {
/* 390 */     return isInSittingPose() ? 20 : super.getMaxLookPitchChange();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 395 */     if (isInvulnerableTo(world, source)) {
/* 396 */       return false;
/*     */     }
/* 398 */     setSitting(false);
/* 399 */     return super.damage(world, source, amount);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void applyDamage(ServerWorld world, DamageSource source, float amount) {
/* 405 */     if (!shouldArmorAbsorbDamage(source)) {
/* 406 */       super.applyDamage(world, source, amount); return;
/*     */     } 
/* 408 */     ItemStack itemStack = getBodyArmor();
/* 409 */     int i = itemStack.getDamage();
/* 410 */     int j = itemStack.getMaxDamage();
/* 411 */     itemStack.damage(MathHelper.ceil(amount), (LivingEntity)this, EquipmentSlot.BODY);
/* 412 */     if (Cracks.WOLF_ARMOR.getCrackLevel(i, j) != Cracks.WOLF_ARMOR.getCrackLevel(getBodyArmor())) {
/* 413 */       playSoundIfNotSilent(SoundEvents.ITEM_WOLF_ARMOR_CRACK);
/* 414 */       world.spawnParticles((ParticleEffect)new ItemStackParticleEffect(ParticleTypes.ITEM, Items.ARMADILLO_SCUTE.getDefaultStack()), getX(), getY() + 1.0D, getZ(), 20, 0.2D, 0.1D, 0.2D, 0.1D);
/*     */     } 
/*     */   }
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
/*     */   private boolean shouldArmorAbsorbDamage(DamageSource source) {
/* 430 */     return (getBodyArmor().isOf(Items.WOLF_ARMOR) && !source.isIn(DamageTypeTags.BYPASSES_WOLF_ARMOR));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void updateAttributesForTamed() {
/* 435 */     if (isTamed()) {
/* 436 */       getAttributeInstance(EntityAttributes.MAX_HEALTH).setBaseValue(40.0D);
/* 437 */       setHealth(40.0F);
/*     */     } else {
/* 439 */       getAttributeInstance(EntityAttributes.MAX_HEALTH).setBaseValue(8.0D);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void damageArmor(DamageSource source, float amount) {
/* 445 */     damageEquipment(source, amount, new EquipmentSlot[] { EquipmentSlot.BODY });
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canRemoveSaddle(PlayerEntity player) {
/* 450 */     return isOwner((LivingEntity)player);
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult interactMob(PlayerEntity player, Hand hand) {
/* 455 */     ItemStack itemStack = player.getStackInHand(hand);
/* 456 */     Item item = itemStack.getItem();
/* 457 */     if (isTamed())
/* 458 */     { if (isBreedingItem(itemStack) && getHealth() < getMaxHealth()) {
/* 459 */         eat(player, hand, itemStack);
/* 460 */         FoodComponent foodComponent = (FoodComponent)itemStack.get(DataComponentTypes.FOOD);
/* 461 */         float f = (foodComponent != null) ? foodComponent.nutrition() : 1.0F;
/* 462 */         heal(2.0F * f);
/* 463 */         return (ActionResult)ActionResult.SUCCESS;
/*     */       } 
/*     */       
/* 466 */       if (item instanceof DyeItem) { DyeItem dyeItem = (DyeItem)item; if (isOwner((LivingEntity)player))
/*     */         
/*     */         { 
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
/* 498 */           DyeColor dyeColor = dyeItem.getColor();
/* 499 */           if (dyeColor != getCollarColor()) {
/* 500 */             setCollarColor(dyeColor);
/* 501 */             itemStack.decrementUnlessCreative(1, (LivingEntity)player);
/* 502 */             return (ActionResult)ActionResult.SUCCESS;
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 510 */           return super.interactMob(player, hand); }  }  if (canEquip(itemStack, EquipmentSlot.BODY) && !isWearingBodyArmor() && isOwner((LivingEntity)player) && !isBaby()) { equipBodyArmor(itemStack.copyWithCount(1)); itemStack.decrementUnlessCreative(1, (LivingEntity)player); return (ActionResult)ActionResult.SUCCESS; }  if (isInSittingPose() && isWearingBodyArmor() && isOwner((LivingEntity)player) && getBodyArmor().isDamaged() && getBodyArmor().canRepairWith(itemStack)) { itemStack.decrement(1); playSoundIfNotSilent(SoundEvents.ITEM_WOLF_ARMOR_REPAIR); ItemStack itemStack2 = getBodyArmor(); int i = (int)(itemStack2.getMaxDamage() * 0.125F); itemStack2.setDamage(Math.max(0, itemStack2.getDamage() - i)); return (ActionResult)ActionResult.SUCCESS; }  ActionResult actionResult = super.interactMob(player, hand); if (!actionResult.isAccepted() && isOwner((LivingEntity)player)) { setSitting(!isSitting()); this.jumping = false; this.navigation.stop(); setTarget(null); return (ActionResult)ActionResult.SUCCESS.noIncrementStat(); }  return actionResult; }  if (!(getWorld()).isClient && itemStack.isOf(Items.BONE) && !hasAngerTime()) { itemStack.decrementUnlessCreative(1, (LivingEntity)player); tryTame(player); return (ActionResult)ActionResult.SUCCESS_SERVER; }  return super.interactMob(player, hand);
/*     */   }
/*     */   
/*     */   private void tryTame(PlayerEntity player) {
/* 514 */     if (this.random.nextInt(3) == 0) {
/* 515 */       setTamedBy(player);
/* 516 */       this.navigation.stop();
/* 517 */       setTarget(null);
/* 518 */       setSitting(true);
/* 519 */       getWorld().sendEntityStatus((Entity)this, (byte)7);
/*     */     } else {
/* 521 */       getWorld().sendEntityStatus((Entity)this, (byte)6);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void handleStatus(byte status) {
/* 527 */     if (status == 8) {
/* 528 */       this.canShakeWaterOff = true;
/* 529 */       this.shakeProgress = 0.0F;
/* 530 */       this.lastShakeProgress = 0.0F;
/* 531 */     } else if (status == 56) {
/* 532 */       resetShake();
/*     */     } else {
/* 534 */       super.handleStatus(status);
/*     */     } 
/*     */   }
/*     */   
/*     */   public float getTailAngle() {
/* 539 */     if (hasAngerTime())
/* 540 */       return 1.5393804F; 
/* 541 */     if (isTamed()) {
/* 542 */       float f = getMaxHealth();
/* 543 */       float g = (f - getHealth()) / f;
/* 544 */       return (0.55F - g * 0.4F) * 3.1415927F;
/*     */     } 
/* 546 */     return 0.62831855F;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isBreedingItem(ItemStack stack) {
/* 552 */     return stack.isIn(ItemTags.WOLF_FOOD);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getLimitPerChunk() {
/* 557 */     return 8;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getAngerTime() {
/* 562 */     return ((Integer)this.dataTracker.get(ANGER_TIME)).intValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAngerTime(int angerTime) {
/* 567 */     this.dataTracker.set(ANGER_TIME, Integer.valueOf(angerTime));
/*     */   }
/*     */ 
/*     */   
/*     */   public void chooseRandomAngerTime() {
/* 572 */     setAngerTime(ANGER_TIME_RANGE.get(this.random));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public UUID getAngryAt() {
/* 578 */     return this.angryAt;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAngryAt(@Nullable UUID angryAt) {
/* 583 */     this.angryAt = angryAt;
/*     */   }
/*     */   
/*     */   public DyeColor getCollarColor() {
/* 587 */     return DyeColor.byIndex(((Integer)this.dataTracker.get(COLLAR_COLOR)).intValue());
/*     */   }
/*     */   
/*     */   private void setCollarColor(DyeColor color) {
/* 591 */     this.dataTracker.set(COLLAR_COLOR, Integer.valueOf(color.getIndex()));
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public WolfEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) {
/* 596 */     WolfEntity wolfEntity = (WolfEntity)EntityType.WOLF.create((World)serverWorld, SpawnReason.BREEDING);
/* 597 */     if (wolfEntity != null && passiveEntity instanceof WolfEntity) { WolfEntity wolfEntity2 = (WolfEntity)passiveEntity;
/* 598 */       if (this.random.nextBoolean()) {
/* 599 */         wolfEntity.setVariant(getVariant());
/*     */       } else {
/* 601 */         wolfEntity.setVariant(wolfEntity2.getVariant());
/*     */       } 
/*     */       
/* 604 */       if (isTamed()) {
/* 605 */         wolfEntity.setOwner(getOwnerReference());
/* 606 */         wolfEntity.setTamed(true, true);
/* 607 */         DyeColor dyeColor = getCollarColor();
/* 608 */         DyeColor dyeColor2 = wolfEntity2.getCollarColor();
/* 609 */         wolfEntity.setCollarColor(DyeColor.mixColors(serverWorld, dyeColor, dyeColor2));
/*     */       } 
/*     */       
/* 612 */       wolfEntity.setSoundVariant(WolfSoundVariants.select(getRegistryManager(), this.random)); }
/*     */ 
/*     */     
/* 615 */     return wolfEntity;
/*     */   }
/*     */   
/*     */   public void setBegging(boolean begging) {
/* 619 */     this.dataTracker.set(BEGGING, Boolean.valueOf(begging));
/*     */   }
/*     */   
/*     */   public boolean canBreedWith(AnimalEntity other) {
/*     */     WolfEntity wolfEntity;
/* 624 */     if (other == this)
/* 625 */       return false; 
/* 626 */     if (!isTamed())
/* 627 */       return false; 
/* 628 */     if (other instanceof WolfEntity) { wolfEntity = (WolfEntity)other; }
/* 629 */     else { return false; }
/* 630 */      if (!wolfEntity.isTamed()) {
/* 631 */       return false;
/*     */     }
/* 633 */     return wolfEntity.isInSittingPose() ? false : ((isInLove() && wolfEntity.isInLove()));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isBegging() {
/* 638 */     return ((Boolean)this.dataTracker.get(BEGGING)).booleanValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canAttackWithOwner(LivingEntity target, LivingEntity owner) {
/* 643 */     if (target instanceof net.minecraft.entity.mob.CreeperEntity || target instanceof net.minecraft.entity.mob.GhastEntity || target instanceof net.minecraft.entity.decoration.ArmorStandEntity)
/* 644 */       return false; 
/* 645 */     if (target instanceof WolfEntity) { WolfEntity wolfEntity = (WolfEntity)target;
/* 646 */       return (!wolfEntity.isTamed() || wolfEntity.getOwner() != owner); }
/* 647 */      if (target instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)target; if (owner instanceof PlayerEntity) { PlayerEntity playerEntity2 = (PlayerEntity)owner; if (!playerEntity2.shouldDamagePlayer(playerEntity))
/* 648 */           return false;  }
/*     */        }
/* 650 */      if (target instanceof AbstractHorseEntity) { AbstractHorseEntity abstractHorseEntity = (AbstractHorseEntity)target; if (abstractHorseEntity.isTame())
/* 651 */         return false;  }
/* 652 */      if (target instanceof TameableEntity) { TameableEntity tameableEntity = (TameableEntity)target; if (!tameableEntity.isTamed()); return false; }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canBeLeashed() {
/* 658 */     return !hasAngerTime();
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec3d getLeashOffset() {
/* 663 */     return new Vec3d(0.0D, (0.6F * getStandingEyeHeight()), (getWidth() * 0.4F));
/*     */   }
/*     */   
/*     */   public static boolean canSpawn(EntityType<WolfEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
/* 667 */     return (world.getBlockState(pos.down()).isIn(BlockTags.WOLVES_SPAWNABLE_ON) && isLightLevelValidForNaturalSpawn((BlockRenderView)world, pos));
/*     */   } static {
/*     */     FOLLOW_TAMED_PREDICATE = ((entity, world) -> {
/*     */         EntityType<?> entityType = entity.getType();
/*     */         return (entityType == EntityType.SHEEP || entityType == EntityType.RABBIT || entityType == EntityType.FOX);
/*     */       });
/*     */   } private class AvoidLlamaGoal<T extends LivingEntity> extends FleeEntityGoal<T> { private final WolfEntity wolf; public AvoidLlamaGoal(WolfEntity wolfEntity, WolfEntity wolf, Class<T> fleeFromType, float distance, double slowSpeed, double fastSpeed) {
/* 674 */       super(wolf, fleeFromType, distance, slowSpeed, fastSpeed);
/* 675 */       this.wolf = wolf;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 680 */       return (super.canStart() && this.targetEntity instanceof LlamaEntity) ? ((!this.wolf.isTamed() && isScaredOf((LlamaEntity)this.targetEntity))) : false;
/*     */     }
/*     */     
/*     */     private boolean isScaredOf(LlamaEntity llama) {
/* 684 */       return (llama.getStrength() >= WolfEntity.method_6716(this.field_6953).nextInt(5));
/*     */     }
/*     */ 
/*     */     
/*     */     public void start() {
/* 689 */       this.field_6953.setTarget(null);
/* 690 */       super.start();
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 695 */       this.field_6953.setTarget(null);
/* 696 */       super.tick();
/*     */     } }
/*     */ 
/*     */   
/*     */   public static class WolfData extends PassiveEntity.PassiveData {
/*     */     public final RegistryEntry<WolfVariant> variant;
/*     */     
/*     */     public WolfData(RegistryEntry<WolfVariant> variant) {
/* 704 */       super(false);
/* 705 */       this.variant = variant;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\WolfEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */