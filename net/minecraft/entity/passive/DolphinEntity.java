/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import java.util.EnumSet;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.ItemEntity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.MovementType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.NoPenaltyTargeting;
/*     */ import net.minecraft.entity.ai.TargetPredicate;
/*     */ import net.minecraft.entity.ai.control.AquaticMoveControl;
/*     */ import net.minecraft.entity.ai.control.LookControl;
/*     */ import net.minecraft.entity.ai.control.MoveControl;
/*     */ import net.minecraft.entity.ai.control.YawAdjustingLookControl;
/*     */ import net.minecraft.entity.ai.goal.BreatheAirGoal;
/*     */ import net.minecraft.entity.ai.goal.ChaseBoatGoal;
/*     */ import net.minecraft.entity.ai.goal.DolphinJumpGoal;
/*     */ import net.minecraft.entity.ai.goal.FleeEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.LookAroundGoal;
/*     */ import net.minecraft.entity.ai.goal.LookAtEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.MeleeAttackGoal;
/*     */ import net.minecraft.entity.ai.goal.MoveIntoWaterGoal;
/*     */ import net.minecraft.entity.ai.goal.RevengeGoal;
/*     */ import net.minecraft.entity.ai.goal.SwimAroundGoal;
/*     */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.entity.ai.pathing.SwimNavigation;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.entity.mob.GuardianEntity;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.registry.tag.StructureTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class DolphinEntity
/*     */   extends WaterAnimalEntity {
/*  72 */   private static final TrackedData<Boolean> HAS_FISH = DataTracker.registerData(DolphinEntity.class, TrackedDataHandlerRegistry.BOOLEAN); private static final TrackedData<Integer> MOISTNESS = DataTracker.registerData(DolphinEntity.class, TrackedDataHandlerRegistry.INTEGER); public static final int MAX_AIR = 4800; private static final int MAX_MOISTNESS = 2400; static final TargetPredicate CLOSE_PLAYER_PREDICATE = TargetPredicate.createNonAttackable().setBaseMaxDistance(10.0D).ignoreVisibility(); public static final Predicate<ItemEntity> CAN_TAKE; static { CAN_TAKE = (item -> (!item.cannotPickup() && item.isAlive() && item.isTouchingWater())); }
/*     */   
/*     */   public static final float BABY_SCALE_FACTOR = 0.65F; private static final boolean DEFAULT_HAS_FISH = false;
/*     */   @Nullable
/*     */   BlockPos treasurePos;
/*     */   
/*     */   public DolphinEntity(EntityType<? extends DolphinEntity> entityType, World world) {
/*  79 */     super((EntityType)entityType, world);
/*  80 */     this.moveControl = (MoveControl)new AquaticMoveControl((MobEntity)this, 85, 10, 0.02F, 0.1F, true);
/*  81 */     this.lookControl = (LookControl)new YawAdjustingLookControl((MobEntity)this, 10);
/*  82 */     setCanPickUpLoot(true);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/*  88 */     setAir(getMaxAir());
/*  89 */     setPitch(0.0F);
/*  90 */     EntityData entityData2 = Objects.<EntityData>requireNonNullElseGet(entityData, () -> new PassiveEntity.PassiveData(0.1F));
/*  91 */     return super.initialize(world, difficulty, spawnReason, entityData2);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public DolphinEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) {
/*  96 */     return (DolphinEntity)EntityType.DOLPHIN.create((World)serverWorld, SpawnReason.BREEDING);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getScaleFactor() {
/* 101 */     return isBaby() ? 0.65F : 1.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void tickBreathing(int air) {}
/*     */ 
/*     */   
/*     */   public boolean hasFish() {
/* 109 */     return ((Boolean)this.dataTracker.get(HAS_FISH)).booleanValue();
/*     */   }
/*     */   
/*     */   public void setHasFish(boolean hasFish) {
/* 113 */     this.dataTracker.set(HAS_FISH, Boolean.valueOf(hasFish));
/*     */   }
/*     */   
/*     */   public int getMoistness() {
/* 117 */     return ((Integer)this.dataTracker.get(MOISTNESS)).intValue();
/*     */   }
/*     */   
/*     */   public void setMoistness(int moistness) {
/* 121 */     this.dataTracker.set(MOISTNESS, Integer.valueOf(moistness));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 126 */     super.initDataTracker(builder);
/* 127 */     builder.add(HAS_FISH, Boolean.valueOf(false));
/* 128 */     builder.add(MOISTNESS, Integer.valueOf(2400));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 133 */     super.writeCustomData(view);
/* 134 */     view.putBoolean("GotFish", hasFish());
/* 135 */     view.putInt("Moistness", getMoistness());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 140 */     super.readCustomData(view);
/* 141 */     setHasFish(view.getBoolean("GotFish", false));
/* 142 */     setMoistness(view.getInt("Moistness", 2400));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initGoals() {
/* 147 */     this.goalSelector.add(0, (Goal)new BreatheAirGoal(this));
/* 148 */     this.goalSelector.add(0, (Goal)new MoveIntoWaterGoal(this));
/* 149 */     this.goalSelector.add(1, new LeadToNearbyTreasureGoal(this));
/* 150 */     this.goalSelector.add(2, new SwimWithPlayerGoal(this, 4.0D));
/* 151 */     this.goalSelector.add(4, (Goal)new SwimAroundGoal(this, 1.0D, 10));
/* 152 */     this.goalSelector.add(4, (Goal)new LookAroundGoal((MobEntity)this));
/* 153 */     this.goalSelector.add(5, (Goal)new LookAtEntityGoal((MobEntity)this, PlayerEntity.class, 6.0F));
/* 154 */     this.goalSelector.add(5, (Goal)new DolphinJumpGoal(this, 10));
/* 155 */     this.goalSelector.add(6, (Goal)new MeleeAttackGoal(this, 1.2000000476837158D, true));
/* 156 */     this.goalSelector.add(8, new PlayWithItemsGoal(this));
/* 157 */     this.goalSelector.add(8, (Goal)new ChaseBoatGoal(this));
/* 158 */     this.goalSelector.add(9, (Goal)new FleeEntityGoal(this, GuardianEntity.class, 8.0F, 1.0D, 1.0D));
/* 159 */     this.targetSelector.add(1, (Goal)(new RevengeGoal(this, new Class[] { GuardianEntity.class })).setGroupRevenge(new Class[0]));
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createDolphinAttributes() {
/* 163 */     return MobEntity.createMobAttributes()
/* 164 */       .add(EntityAttributes.MAX_HEALTH, 10.0D)
/* 165 */       .add(EntityAttributes.MOVEMENT_SPEED, 1.2000000476837158D)
/* 166 */       .add(EntityAttributes.ATTACK_DAMAGE, 3.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected EntityNavigation createNavigation(World world) {
/* 171 */     return (EntityNavigation)new SwimNavigation((MobEntity)this, world);
/*     */   }
/*     */ 
/*     */   
/*     */   public void playAttackSound() {
/* 176 */     playSound(SoundEvents.ENTITY_DOLPHIN_ATTACK, 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canTarget(LivingEntity target) {
/* 181 */     return (!isBaby() && super.canTarget(target));
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxAir() {
/* 186 */     return 4800;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getNextAirOnLand(int air) {
/* 191 */     return getMaxAir();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxLookPitchChange() {
/* 196 */     return 1;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxHeadRotation() {
/* 201 */     return 1;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canStartRiding(Entity entity) {
/* 206 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canDispenserEquipSlot(EquipmentSlot slot) {
/* 211 */     return (slot == EquipmentSlot.MAINHAND && canPickUpLoot());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void loot(ServerWorld world, ItemEntity itemEntity) {
/* 216 */     if (getEquippedStack(EquipmentSlot.MAINHAND).isEmpty()) {
/* 217 */       ItemStack itemStack = itemEntity.getStack();
/* 218 */       if (canPickupItem(itemStack)) {
/* 219 */         triggerItemPickedUpByEntityCriteria(itemEntity);
/* 220 */         equipStack(EquipmentSlot.MAINHAND, itemStack);
/* 221 */         setDropGuaranteed(EquipmentSlot.MAINHAND);
/* 222 */         sendPickup((Entity)itemEntity, itemStack.getCount());
/* 223 */         itemEntity.discard();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 230 */     super.tick();
/* 231 */     if (isAiDisabled()) {
/* 232 */       setAir(getMaxAir()); return;
/*     */     } 
/* 234 */     if (isTouchingWaterOrRain()) {
/* 235 */       setMoistness(2400);
/*     */     } else {
/* 237 */       setMoistness(getMoistness() - 1);
/* 238 */       if (getMoistness() <= 0) {
/* 239 */         serverDamage(getDamageSources().dryOut(), 1.0F);
/*     */       }
/*     */       
/* 242 */       if (isOnGround()) {
/* 243 */         setVelocity(getVelocity().add(((this.random.nextFloat() * 2.0F - 1.0F) * 0.2F), 0.5D, ((this.random.nextFloat() * 2.0F - 1.0F) * 0.2F)));
/* 244 */         setYaw(this.random.nextFloat() * 360.0F);
/* 245 */         setOnGround(false);
/* 246 */         this.velocityDirty = true;
/*     */       } 
/*     */     } 
/*     */     
/* 250 */     if ((getWorld()).isClient && isTouchingWater() && getVelocity().lengthSquared() > 0.03D) {
/* 251 */       Vec3d vec3d = getRotationVec(0.0F);
/* 252 */       float f = MathHelper.cos(getYaw() * 0.017453292F) * 0.3F;
/* 253 */       float g = MathHelper.sin(getYaw() * 0.017453292F) * 0.3F;
/* 254 */       float h = 1.2F - this.random.nextFloat() * 0.7F;
/*     */       
/* 256 */       for (int i = 0; i < 2; i++) {
/* 257 */         getWorld().addParticleClient((ParticleEffect)ParticleTypes.DOLPHIN, getX() - vec3d.x * h + f, getY() - vec3d.y, getZ() - vec3d.z * h + g, 0.0D, 0.0D, 0.0D);
/*     */         
/* 259 */         getWorld().addParticleClient((ParticleEffect)ParticleTypes.DOLPHIN, getX() - vec3d.x * h - f, getY() - vec3d.y, getZ() - vec3d.z * h - g, 0.0D, 0.0D, 0.0D);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void handleStatus(byte status) {
/* 268 */     if (status == 38) {
/* 269 */       spawnParticlesAround((ParticleEffect)ParticleTypes.HAPPY_VILLAGER);
/*     */     } else {
/* 271 */       super.handleStatus(status);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void spawnParticlesAround(ParticleEffect parameters) {
/* 276 */     for (int i = 0; i < 7; i++) {
/* 277 */       double d = this.random.nextGaussian() * 0.01D;
/* 278 */       double e = this.random.nextGaussian() * 0.01D;
/* 279 */       double f = this.random.nextGaussian() * 0.01D;
/* 280 */       getWorld().addParticleClient(parameters, getParticleX(1.0D), getRandomBodyY() + 0.2D, getParticleZ(1.0D), d, e, f);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult interactMob(PlayerEntity player, Hand hand) {
/* 286 */     ItemStack itemStack = player.getStackInHand(hand);
/* 287 */     if (!itemStack.isEmpty() && itemStack.isIn(ItemTags.FISHES)) {
/* 288 */       if (!(getWorld()).isClient) {
/* 289 */         playSound(SoundEvents.ENTITY_DOLPHIN_EAT, 1.0F, 1.0F);
/*     */       }
/*     */       
/* 292 */       if (isBaby()) {
/* 293 */         itemStack.decrementUnlessCreative(1, (LivingEntity)player);
/* 294 */         growUp(toGrowUpAge(-this.breedingAge), true);
/*     */       } else {
/* 296 */         setHasFish(true);
/* 297 */         itemStack.decrementUnlessCreative(1, (LivingEntity)player);
/*     */       } 
/*     */       
/* 300 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/* 302 */     return super.interactMob(player, hand);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 308 */     return SoundEvents.ENTITY_DOLPHIN_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected SoundEvent getDeathSound() {
/* 314 */     return SoundEvents.ENTITY_DOLPHIN_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected SoundEvent getAmbientSound() {
/* 320 */     return isTouchingWater() ? SoundEvents.ENTITY_DOLPHIN_AMBIENT_WATER : SoundEvents.ENTITY_DOLPHIN_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getSplashSound() {
/* 325 */     return SoundEvents.ENTITY_DOLPHIN_SPLASH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getSwimSound() {
/* 330 */     return SoundEvents.ENTITY_DOLPHIN_SWIM;
/*     */   }
/*     */   
/*     */   protected boolean isNearTarget() {
/* 334 */     BlockPos blockPos = getNavigation().getTargetPos();
/* 335 */     return (blockPos != null) ? blockPos.isWithinDistance((Position)getPos(), 12.0D) : false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void travel(Vec3d movementInput) {
/* 340 */     if (isTouchingWater()) {
/* 341 */       updateVelocity(getMovementSpeed(), movementInput);
/* 342 */       move(MovementType.SELF, getVelocity());
/* 343 */       setVelocity(getVelocity().multiply(0.9D));
/* 344 */       if (getTarget() == null) {
/* 345 */         setVelocity(getVelocity().add(0.0D, -0.005D, 0.0D));
/*     */       }
/*     */     } else {
/* 348 */       super.travel(movementInput);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canBeLeashed() {
/* 354 */     return true;
/*     */   }
/*     */   
/*     */   private static class LeadToNearbyTreasureGoal extends Goal {
/*     */     private final DolphinEntity dolphin;
/*     */     private boolean noPathToStructure;
/*     */     
/*     */     LeadToNearbyTreasureGoal(DolphinEntity dolphin) {
/* 362 */       this.dolphin = dolphin;
/* 363 */       setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK));
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStop() {
/* 368 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 373 */       return (this.dolphin.hasFish() && this.dolphin.getAir() >= 100);
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldContinue() {
/* 378 */       BlockPos blockPos = this.dolphin.treasurePos;
/* 379 */       if (blockPos == null)
/* 380 */         return false; 
/* 381 */       return (!BlockPos.ofFloored(blockPos.getX(), this.dolphin.getY(), blockPos.getZ()).isWithinDistance((Position)this.dolphin.getPos(), 4.0D) && !this.noPathToStructure && this.dolphin.getAir() >= 100);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void start() {
/* 388 */       if (!(this.dolphin.getWorld() instanceof ServerWorld))
/* 389 */         return;  ServerWorld serverWorld = (ServerWorld)this.dolphin.getWorld();
/* 390 */       this.noPathToStructure = false;
/* 391 */       this.dolphin.getNavigation().stop();
/* 392 */       BlockPos blockPos = this.dolphin.getBlockPos();
/* 393 */       BlockPos blockPos2 = serverWorld.locateStructure(StructureTags.DOLPHIN_LOCATED, blockPos, 50, false);
/* 394 */       if (blockPos2 != null) {
/* 395 */         this.dolphin.treasurePos = blockPos2;
/*     */       } else {
/*     */         
/* 398 */         this.noPathToStructure = true;
/*     */         return;
/*     */       } 
/*     */       serverWorld.sendEntityStatus((Entity)this.dolphin, (byte)38);
/*     */     }
/*     */     
/*     */     public void stop() {
/* 405 */       BlockPos blockPos = this.dolphin.treasurePos;
/* 406 */       if (blockPos == null || BlockPos.ofFloored(blockPos.getX(), this.dolphin.getY(), blockPos.getZ()).isWithinDistance((Position)this.dolphin.getPos(), 4.0D) || this.noPathToStructure)
/*     */       {
/*     */         
/* 409 */         this.dolphin.setHasFish(false);
/*     */       }
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 415 */       if (this.dolphin.treasurePos == null)
/* 416 */         return;  World world = this.dolphin.getWorld();
/* 417 */       if (this.dolphin.isNearTarget() || this.dolphin.getNavigation().isIdle()) {
/* 418 */         Vec3d vec3d = Vec3d.ofCenter((Vec3i)this.dolphin.treasurePos);
/* 419 */         Vec3d vec3d2 = NoPenaltyTargeting.findTo(this.dolphin, 16, 1, vec3d, 0.39269909262657166D);
/* 420 */         if (vec3d2 == null) {
/* 421 */           vec3d2 = NoPenaltyTargeting.findTo(this.dolphin, 8, 4, vec3d, 1.5707963705062866D);
/*     */         }
/*     */         
/* 424 */         if (vec3d2 != null) {
/* 425 */           BlockPos blockPos = BlockPos.ofFloored((Position)vec3d2);
/* 426 */           if (!world.getFluidState(blockPos).isIn(FluidTags.WATER) || !world.getBlockState(blockPos).canPathfindThrough(NavigationType.WATER)) {
/* 427 */             vec3d2 = NoPenaltyTargeting.findTo(this.dolphin, 8, 5, vec3d, 1.5707963705062866D);
/*     */           }
/*     */         } 
/*     */         
/* 431 */         if (vec3d2 == null) {
/* 432 */           this.noPathToStructure = true;
/*     */           
/*     */           return;
/*     */         } 
/* 436 */         this.dolphin.getLookControl().lookAt(vec3d2.x, vec3d2.y, vec3d2.z, (this.dolphin.getMaxHeadRotation() + 20), this.dolphin.getMaxLookPitchChange());
/* 437 */         this.dolphin.getNavigation().startMovingTo(vec3d2.x, vec3d2.y, vec3d2.z, 1.3D);
/* 438 */         if (world.random.nextInt(getTickCount(80)) == 0)
/* 439 */           world.sendEntityStatus((Entity)this.dolphin, (byte)38); 
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private class PlayWithItemsGoal
/*     */     extends Goal {
/*     */     private int nextPlayingTime;
/*     */     
/*     */     PlayWithItemsGoal(DolphinEntity dolphinEntity) {}
/*     */     
/*     */     public boolean canStart() {
/* 451 */       if (this.nextPlayingTime > this.field_6757.age) {
/* 452 */         return false;
/*     */       }
/* 454 */       List<ItemEntity> list = this.field_6757.getWorld().getEntitiesByClass(ItemEntity.class, this.field_6757.getBoundingBox().expand(8.0D, 8.0D, 8.0D), DolphinEntity.CAN_TAKE);
/*     */       
/* 456 */       return (!list.isEmpty() || !this.field_6757.getEquippedStack(EquipmentSlot.MAINHAND).isEmpty());
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void start() {
/* 462 */       List<ItemEntity> list = this.field_6757.getWorld().getEntitiesByClass(ItemEntity.class, this.field_6757.getBoundingBox().expand(8.0D, 8.0D, 8.0D), DolphinEntity.CAN_TAKE);
/*     */       
/* 464 */       if (!list.isEmpty()) {
/* 465 */         this.field_6757.getNavigation().startMovingTo((Entity)list.get(0), 1.2000000476837158D);
/* 466 */         this.field_6757.playSound(SoundEvents.ENTITY_DOLPHIN_PLAY, 1.0F, 1.0F);
/*     */       } 
/*     */       
/* 469 */       this.nextPlayingTime = 0;
/*     */     }
/*     */ 
/*     */     
/*     */     public void stop() {
/* 474 */       ItemStack itemStack = this.field_6757.getEquippedStack(EquipmentSlot.MAINHAND);
/* 475 */       if (!itemStack.isEmpty()) {
/* 476 */         spitOutItem(itemStack);
/* 477 */         this.field_6757.equipStack(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
/* 478 */         this.nextPlayingTime = this.field_6757.age + DolphinEntity.method_18055(this.field_6757).nextInt(100);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 484 */       List<ItemEntity> list = this.field_6757.getWorld().getEntitiesByClass(ItemEntity.class, this.field_6757.getBoundingBox().expand(8.0D, 8.0D, 8.0D), DolphinEntity.CAN_TAKE);
/*     */       
/* 486 */       ItemStack itemStack = this.field_6757.getEquippedStack(EquipmentSlot.MAINHAND);
/* 487 */       if (!itemStack.isEmpty()) {
/* 488 */         spitOutItem(itemStack);
/* 489 */         this.field_6757.equipStack(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
/* 490 */       } else if (!list.isEmpty()) {
/* 491 */         this.field_6757.getNavigation().startMovingTo((Entity)list.get(0), 1.2000000476837158D);
/*     */       } 
/*     */     }
/*     */     
/*     */     private void spitOutItem(ItemStack stack) {
/* 496 */       if (stack.isEmpty())
/* 497 */         return;  double d = this.field_6757.getEyeY() - 0.30000001192092896D;
/* 498 */       ItemEntity itemEntity = new ItemEntity(this.field_6757.getWorld(), this.field_6757.getX(), d, this.field_6757.getZ(), stack);
/* 499 */       itemEntity.setPickupDelay(40);
/* 500 */       itemEntity.setThrower((Entity)this.field_6757);
/* 501 */       float f = 0.3F;
/* 502 */       float g = DolphinEntity.method_6488(this.field_6757).nextFloat() * 6.2831855F;
/* 503 */       float h = 0.02F * DolphinEntity.method_18054(this.field_6757).nextFloat();
/* 504 */       itemEntity.setVelocity((0.3F * 
/*     */           
/* 506 */           -MathHelper.sin(this.field_6757.getYaw() * 0.017453292F) * MathHelper.cos(this.field_6757.getPitch() * 0.017453292F) + MathHelper.cos(g) * h), (0.3F * 
/*     */ 
/*     */           
/* 509 */           MathHelper.sin(this.field_6757.getPitch() * 0.017453292F) * 1.5F), (0.3F * 
/* 510 */           MathHelper.cos(this.field_6757.getYaw() * 0.017453292F) * MathHelper.cos(this.field_6757.getPitch() * 0.017453292F) + MathHelper.sin(g) * h));
/*     */ 
/*     */       
/* 513 */       this.field_6757.getWorld().spawnEntity((Entity)itemEntity);
/*     */     }
/*     */   }
/*     */   
/*     */   private static class SwimWithPlayerGoal
/*     */     extends Goal {
/*     */     private final DolphinEntity dolphin;
/*     */     private final double speed;
/*     */     @Nullable
/*     */     private PlayerEntity closestPlayer;
/*     */     
/*     */     SwimWithPlayerGoal(DolphinEntity dolphin, double speed) {
/* 525 */       this.dolphin = dolphin;
/* 526 */       this.speed = speed;
/* 527 */       setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK));
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 532 */       this.closestPlayer = getServerWorld((Entity)this.dolphin).getClosestPlayer(DolphinEntity.CLOSE_PLAYER_PREDICATE, (LivingEntity)this.dolphin);
/* 533 */       return (this.closestPlayer == null) ? false : ((this.closestPlayer.isSwimming() && this.dolphin.getTarget() != this.closestPlayer));
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldContinue() {
/* 538 */       return (this.closestPlayer != null && this.closestPlayer.isSwimming() && this.dolphin.squaredDistanceTo((Entity)this.closestPlayer) < 256.0D);
/*     */     }
/*     */ 
/*     */     
/*     */     public void start() {
/* 543 */       this.closestPlayer.addStatusEffect(new StatusEffectInstance(StatusEffects.DOLPHINS_GRACE, 100), (Entity)this.dolphin);
/*     */     }
/*     */ 
/*     */     
/*     */     public void stop() {
/* 548 */       this.closestPlayer = null;
/* 549 */       this.dolphin.getNavigation().stop();
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 554 */       this.dolphin.getLookControl().lookAt((Entity)this.closestPlayer, (this.dolphin.getMaxHeadRotation() + 20), this.dolphin.getMaxLookPitchChange());
/* 555 */       if (this.dolphin.squaredDistanceTo((Entity)this.closestPlayer) < 6.25D) {
/* 556 */         this.dolphin.getNavigation().stop();
/*     */       } else {
/* 558 */         this.dolphin.getNavigation().startMovingTo((Entity)this.closestPlayer, this.speed);
/*     */       } 
/*     */       
/* 561 */       if (this.closestPlayer.isSwimming() && (this.closestPlayer.getWorld()).random.nextInt(6) == 0)
/* 562 */         this.closestPlayer.addStatusEffect(new StatusEffectInstance(StatusEffects.DOLPHINS_GRACE, 100), (Entity)this.dolphin); 
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\DolphinEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */