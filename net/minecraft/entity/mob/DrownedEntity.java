/*     */ package net.minecraft.entity.mob;
/*     */ import java.util.EnumSet;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.EquipmentSlot;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.MovementType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.NoPenaltyTargeting;
/*     */ import net.minecraft.entity.ai.RangedAttackMob;
/*     */ import net.minecraft.entity.ai.control.MoveControl;
/*     */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.RevengeGoal;
/*     */ import net.minecraft.entity.ai.goal.WanderAroundGoal;
/*     */ import net.minecraft.entity.ai.goal.ZombieAttackGoal;
/*     */ import net.minecraft.entity.ai.pathing.AmphibiousSwimNavigation;
/*     */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*     */ import net.minecraft.entity.ai.pathing.Path;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeType;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.passive.AxolotlEntity;
/*     */ import net.minecraft.entity.passive.IronGolemEntity;
/*     */ import net.minecraft.entity.passive.MerchantEntity;
/*     */ import net.minecraft.entity.passive.TurtleEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.projectile.ProjectileEntity;
/*     */ import net.minecraft.entity.projectile.TridentEntity;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BiomeTags;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.Difficulty;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class DrownedEntity extends ZombieEntity implements RangedAttackMob {
/*     */   public static final float field_30460 = 0.03F;
/*     */   
/*     */   public DrownedEntity(EntityType<? extends DrownedEntity> entityType, World world) {
/*  65 */     super((EntityType)entityType, world);
/*  66 */     this.moveControl = new DrownedMoveControl(this);
/*  67 */     setPathfindingPenalty(PathNodeType.WATER, 0.0F);
/*     */   }
/*     */   boolean targetingUnderwater;
/*     */   public static DefaultAttributeContainer.Builder createDrownedAttributes() {
/*  71 */     return ZombieEntity.createZombieAttributes().add(EntityAttributes.STEP_HEIGHT, 1.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected EntityNavigation createNavigation(World world) {
/*  76 */     return (EntityNavigation)new AmphibiousSwimNavigation(this, world);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initCustomGoals() {
/*  81 */     this.goalSelector.add(1, new WanderAroundOnSurfaceGoal(this, 1.0D));
/*  82 */     this.goalSelector.add(2, (Goal)new TridentAttackGoal(this, 1.0D, 40, 10.0F));
/*  83 */     this.goalSelector.add(2, (Goal)new DrownedAttackGoal(this, 1.0D, false));
/*  84 */     this.goalSelector.add(5, (Goal)new LeaveWaterGoal(this, 1.0D));
/*  85 */     this.goalSelector.add(6, new TargetAboveWaterGoal(this, 1.0D, getWorld().getSeaLevel()));
/*  86 */     this.goalSelector.add(7, (Goal)new WanderAroundGoal(this, 1.0D));
/*  87 */     this.targetSelector.add(1, (Goal)(new RevengeGoal(this, new Class[] { DrownedEntity.class })).setGroupRevenge(new Class[] { ZombifiedPiglinEntity.class }));
/*  88 */     this.targetSelector.add(2, (Goal)new ActiveTargetGoal(this, PlayerEntity.class, 10, true, false, (target, world) -> canDrownedAttackTarget(target)));
/*  89 */     this.targetSelector.add(3, (Goal)new ActiveTargetGoal(this, MerchantEntity.class, false));
/*  90 */     this.targetSelector.add(3, (Goal)new ActiveTargetGoal(this, IronGolemEntity.class, true));
/*  91 */     this.targetSelector.add(3, (Goal)new ActiveTargetGoal(this, AxolotlEntity.class, true, false));
/*  92 */     this.targetSelector.add(5, (Goal)new ActiveTargetGoal(this, TurtleEntity.class, 10, true, false, TurtleEntity.BABY_TURTLE_ON_LAND_FILTER));
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/*  97 */     entityData = super.initialize(world, difficulty, spawnReason, entityData);
/*  98 */     if (getEquippedStack(EquipmentSlot.OFFHAND).isEmpty() && world.getRandom().nextFloat() < 0.03F) {
/*  99 */       equipStack(EquipmentSlot.OFFHAND, new ItemStack((ItemConvertible)Items.NAUTILUS_SHELL));
/* 100 */       setDropGuaranteed(EquipmentSlot.OFFHAND);
/*     */     } 
/*     */     
/* 103 */     return entityData;
/*     */   }
/*     */   
/*     */   public static boolean canSpawn(EntityType<DrownedEntity> type, ServerWorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
/* 107 */     if (!world.getFluidState(pos.down()).isIn(FluidTags.WATER) && !SpawnReason.isAnySpawner(spawnReason)) {
/* 108 */       return false;
/*     */     }
/* 110 */     RegistryEntry<Biome> registryEntry = world.getBiome(pos);
/*     */ 
/*     */     
/* 113 */     boolean bl = (world.getDifficulty() != Difficulty.PEACEFUL && (SpawnReason.isTrialSpawner(spawnReason) || isSpawnDark(world, pos, random)) && (SpawnReason.isAnySpawner(spawnReason) || world.getFluidState(pos).isIn(FluidTags.WATER)));
/* 114 */     if (bl && (SpawnReason.isAnySpawner(spawnReason) || spawnReason == SpawnReason.REINFORCEMENT))
/*     */     {
/*     */ 
/*     */ 
/*     */       
/* 119 */       return true; } 
/*     */     if (registryEntry.isIn(BiomeTags.MORE_FREQUENT_DROWNED_SPAWNS))
/*     */       return (random.nextInt(15) == 0 && bl); 
/*     */     return (random.nextInt(40) == 0 && isValidSpawnDepth((WorldAccess)world, pos) && bl);
/*     */   }
/*     */   private static boolean isValidSpawnDepth(WorldAccess world, BlockPos pos) {
/* 125 */     return (pos.getY() < world.getSeaLevel() - 5);
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 130 */     return isTouchingWater() ? SoundEvents.ENTITY_DROWNED_AMBIENT_WATER : SoundEvents.ENTITY_DROWNED_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 135 */     return isTouchingWater() ? SoundEvents.ENTITY_DROWNED_HURT_WATER : SoundEvents.ENTITY_DROWNED_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 140 */     return isTouchingWater() ? SoundEvents.ENTITY_DROWNED_DEATH_WATER : SoundEvents.ENTITY_DROWNED_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getStepSound() {
/* 145 */     return SoundEvents.ENTITY_DROWNED_STEP;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getSwimSound() {
/* 150 */     return SoundEvents.ENTITY_DROWNED_SWIM;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canSpawnAsReinforcementInFluid() {
/* 155 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected ItemStack getSkull() {
/* 160 */     return ItemStack.EMPTY;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initEquipment(Random random, LocalDifficulty localDifficulty) {
/* 165 */     if (random.nextFloat() > 0.9D) {
/* 166 */       int i = random.nextInt(16);
/* 167 */       if (i < 10) {
/* 168 */         equipStack(EquipmentSlot.MAINHAND, new ItemStack((ItemConvertible)Items.TRIDENT));
/*     */       } else {
/* 170 */         equipStack(EquipmentSlot.MAINHAND, new ItemStack((ItemConvertible)Items.FISHING_ROD));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean prefersNewEquipment(ItemStack newStack, ItemStack currentStack, EquipmentSlot slot) {
/* 177 */     return currentStack.isOf(Items.NAUTILUS_SHELL) ? false : super.prefersNewEquipment(newStack, currentStack, slot);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canConvertInWater() {
/* 182 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canSpawn(WorldView world) {
/* 187 */     return world.doesNotIntersectEntities((Entity)this);
/*     */   }
/*     */   
/*     */   public boolean canDrownedAttackTarget(@Nullable LivingEntity target) {
/* 191 */     return (target != null) ? (!(getWorld().isDay() && !target.isTouchingWater())) : false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isPushedByFluids() {
/* 196 */     return !isSwimming();
/*     */   }
/*     */   
/*     */   boolean isTargetingUnderwater() {
/* 200 */     if (this.targetingUnderwater) {
/* 201 */       return true;
/*     */     }
/* 203 */     LivingEntity livingEntity = getTarget();
/* 204 */     return (livingEntity != null && livingEntity.isTouchingWater());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void travel(Vec3d movementInput) {
/* 210 */     if (isSubmergedInWater() && isTargetingUnderwater()) {
/* 211 */       updateVelocity(0.01F, movementInput);
/* 212 */       move(MovementType.SELF, getVelocity());
/* 213 */       setVelocity(getVelocity().multiply(0.9D));
/*     */     } else {
/* 215 */       super.travel(movementInput);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void updateSwimming() {
/* 221 */     if (!(getWorld()).isClient) {
/* 222 */       setSwimming((canActVoluntarily() && isSubmergedInWater() && isTargetingUnderwater()));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isInSwimmingPose() {
/* 228 */     return isSwimming();
/*     */   }
/*     */   
/*     */   protected boolean hasFinishedCurrentPath() {
/* 232 */     Path path = getNavigation().getCurrentPath();
/* 233 */     if (path != null) {
/* 234 */       BlockPos blockPos = path.getTarget();
/* 235 */       if (blockPos != null) {
/* 236 */         double d = squaredDistanceTo(blockPos.getX(), blockPos.getY(), blockPos.getZ());
/* 237 */         if (d < 4.0D) {
/* 238 */           return true;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 243 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void shootAt(LivingEntity target, float pullProgress) {
/* 248 */     ItemStack itemStack = getMainHandStack();
/* 249 */     ItemStack itemStack2 = itemStack.isOf(Items.TRIDENT) ? itemStack : new ItemStack((ItemConvertible)Items.TRIDENT);
/* 250 */     TridentEntity tridentEntity = new TridentEntity(getWorld(), this, itemStack2);
/* 251 */     double d = target.getX() - getX();
/* 252 */     double e = target.getBodyY(0.3333333333333333D) - tridentEntity.getY();
/* 253 */     double f = target.getZ() - getZ();
/* 254 */     double g = Math.sqrt(d * d + f * f);
/* 255 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 256 */       ProjectileEntity.spawnWithVelocity((ProjectileEntity)tridentEntity, serverWorld, itemStack2, d, e + g * 0.20000000298023224D, f, 1.6F, (14 - getWorld().getDifficulty().getId() * 4)); }
/*     */ 
/*     */     
/* 259 */     playSound(SoundEvents.ENTITY_DROWNED_SHOOT, 1.0F, 1.0F / (getRandom().nextFloat() * 0.4F + 0.8F));
/*     */   }
/*     */ 
/*     */   
/*     */   public TagKey<Item> getPreferredWeapons() {
/* 264 */     return ItemTags.DROWNED_PREFERRED_WEAPONS;
/*     */   }
/*     */   
/*     */   public void setTargetingUnderwater(boolean targetingUnderwater) {
/* 268 */     this.targetingUnderwater = targetingUnderwater;
/*     */   }
/*     */   
/*     */   private static class DrownedAttackGoal extends ZombieAttackGoal {
/*     */     private final DrownedEntity drowned;
/*     */     
/*     */     public DrownedAttackGoal(DrownedEntity drowned, double speed, boolean pauseWhenMobIdle) {
/* 275 */       super(drowned, speed, pauseWhenMobIdle);
/* 276 */       this.drowned = drowned;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 281 */       return (super.canStart() && this.drowned.canDrownedAttackTarget(this.drowned.getTarget()));
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldContinue() {
/* 286 */       return (super.shouldContinue() && this.drowned.canDrownedAttackTarget(this.drowned.getTarget()));
/*     */     }
/*     */   }
/*     */   
/*     */   private static class DrownedMoveControl extends MoveControl {
/*     */     private final DrownedEntity drowned;
/*     */     
/*     */     public DrownedMoveControl(DrownedEntity drowned) {
/* 294 */       super(drowned);
/* 295 */       this.drowned = drowned;
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 300 */       LivingEntity livingEntity = this.drowned.getTarget();
/* 301 */       if (this.drowned.isTargetingUnderwater() && this.drowned.isTouchingWater()) {
/* 302 */         if ((livingEntity != null && livingEntity.getY() > this.drowned.getY()) || this.drowned.targetingUnderwater) {
/* 303 */           this.drowned.setVelocity(this.drowned.getVelocity().add(0.0D, 0.002D, 0.0D));
/*     */         }
/*     */         
/* 306 */         if (this.state != MoveControl.State.MOVE_TO || this.drowned.getNavigation().isIdle()) {
/* 307 */           this.drowned.setMovementSpeed(0.0F);
/*     */           
/*     */           return;
/*     */         } 
/* 311 */         double d = this.targetX - this.drowned.getX();
/* 312 */         double e = this.targetY - this.drowned.getY();
/* 313 */         double f = this.targetZ - this.drowned.getZ();
/* 314 */         double g = Math.sqrt(d * d + e * e + f * f);
/* 315 */         e /= g;
/* 316 */         float h = (float)(MathHelper.atan2(f, d) * 57.2957763671875D) - 90.0F;
/* 317 */         this.drowned.setYaw(wrapDegrees(this.drowned.getYaw(), h, 90.0F));
/* 318 */         this.drowned.bodyYaw = this.drowned.getYaw();
/* 319 */         float i = (float)(this.speed * this.drowned.getAttributeValue(EntityAttributes.MOVEMENT_SPEED));
/* 320 */         float j = MathHelper.lerp(0.125F, this.drowned.getMovementSpeed(), i);
/* 321 */         this.drowned.setMovementSpeed(j);
/* 322 */         this.drowned.setVelocity(this.drowned.getVelocity().add(j * d * 0.005D, j * e * 0.1D, j * f * 0.005D));
/*     */       } else {
/* 324 */         if (!this.drowned.isOnGround()) {
/* 325 */           this.drowned.setVelocity(this.drowned.getVelocity().add(0.0D, -0.008D, 0.0D));
/*     */         }
/*     */         
/* 328 */         super.tick();
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private static class LeaveWaterGoal extends MoveToTargetPosGoal {
/*     */     private final DrownedEntity drowned;
/*     */     
/*     */     public LeaveWaterGoal(DrownedEntity drowned, double speed) {
/* 337 */       super(drowned, speed, 8, 2);
/* 338 */       this.drowned = drowned;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 343 */       return (super.canStart() && !this.drowned.getWorld().isDay() && this.drowned.isTouchingWater() && this.drowned.getY() >= (this.drowned.getWorld().getSeaLevel() - 3));
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean shouldContinue() {
/* 351 */       return super.shouldContinue();
/*     */     }
/*     */ 
/*     */     
/*     */     protected boolean isTargetPos(WorldView world, BlockPos pos) {
/* 356 */       BlockPos blockPos = pos.up();
/* 357 */       return (!world.isAir(blockPos) || !world.isAir(blockPos.up())) ? false : world.getBlockState(pos).hasSolidTopSurface((BlockView)world, pos, (Entity)this.drowned);
/*     */     }
/*     */ 
/*     */     
/*     */     public void start() {
/* 362 */       this.drowned.setTargetingUnderwater(false);
/* 363 */       super.start();
/*     */     }
/*     */ 
/*     */     
/*     */     public void stop() {
/* 368 */       super.stop();
/*     */     }
/*     */   }
/*     */   
/*     */   private static class TargetAboveWaterGoal extends Goal {
/*     */     private final DrownedEntity drowned;
/*     */     private final double speed;
/*     */     private final int minY;
/*     */     private boolean foundTarget;
/*     */     
/*     */     public TargetAboveWaterGoal(DrownedEntity drowned, double speed, int minY) {
/* 379 */       this.drowned = drowned;
/* 380 */       this.speed = speed;
/* 381 */       this.minY = minY;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 386 */       return (!this.drowned.getWorld().isDay() && this.drowned.isTouchingWater() && this.drowned.getY() < (this.minY - 2));
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldContinue() {
/* 391 */       return (canStart() && !this.foundTarget);
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 396 */       if (this.drowned.getY() < (this.minY - 1) && (this.drowned.getNavigation().isIdle() || this.drowned.hasFinishedCurrentPath())) {
/* 397 */         Vec3d vec3d = NoPenaltyTargeting.findTo(this.drowned, 4, 8, new Vec3d(this.drowned.getX(), (this.minY - 1), this.drowned.getZ()), 1.5707963705062866D);
/* 398 */         if (vec3d == null) {
/* 399 */           this.foundTarget = true;
/*     */           
/*     */           return;
/*     */         } 
/* 403 */         this.drowned.getNavigation().startMovingTo(vec3d.x, vec3d.y, vec3d.z, this.speed);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public void start() {
/* 409 */       this.drowned.setTargetingUnderwater(true);
/* 410 */       this.foundTarget = false;
/*     */     }
/*     */ 
/*     */     
/*     */     public void stop() {
/* 415 */       this.drowned.setTargetingUnderwater(false);
/*     */     }
/*     */   }
/*     */   
/*     */   private static class TridentAttackGoal extends ProjectileAttackGoal {
/*     */     private final DrownedEntity drowned;
/*     */     
/*     */     public TridentAttackGoal(RangedAttackMob rangedAttackMob, double d, int i, float f) {
/* 423 */       super(rangedAttackMob, d, i, f);
/* 424 */       this.drowned = (DrownedEntity)rangedAttackMob;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 429 */       return (super.canStart() && this.drowned.getMainHandStack().isOf(Items.TRIDENT));
/*     */     }
/*     */ 
/*     */     
/*     */     public void start() {
/* 434 */       super.start();
/* 435 */       this.drowned.setAttacking(true);
/* 436 */       this.drowned.setCurrentHand(Hand.MAIN_HAND);
/*     */     }
/*     */ 
/*     */     
/*     */     public void stop() {
/* 441 */       super.stop();
/* 442 */       this.drowned.clearActiveItem();
/* 443 */       this.drowned.setAttacking(false);
/*     */     }
/*     */   }
/*     */   
/*     */   private static class WanderAroundOnSurfaceGoal extends Goal {
/*     */     private final PathAwareEntity mob;
/*     */     private double x;
/*     */     private double y;
/*     */     private double z;
/*     */     private final double speed;
/*     */     private final World world;
/*     */     
/*     */     public WanderAroundOnSurfaceGoal(PathAwareEntity mob, double speed) {
/* 456 */       this.mob = mob;
/* 457 */       this.speed = speed;
/* 458 */       this.world = mob.getWorld();
/* 459 */       setControls(EnumSet.of(Goal.Control.MOVE));
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 464 */       if (!this.world.isDay())
/* 465 */         return false; 
/* 466 */       if (this.mob.isTouchingWater()) {
/* 467 */         return false;
/*     */       }
/* 469 */       Vec3d vec3d = getWanderTarget();
/* 470 */       if (vec3d == null) {
/* 471 */         return false;
/*     */       }
/* 473 */       this.x = vec3d.x;
/* 474 */       this.y = vec3d.y;
/* 475 */       this.z = vec3d.z;
/* 476 */       return true;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean shouldContinue() {
/* 483 */       return !this.mob.getNavigation().isIdle();
/*     */     }
/*     */ 
/*     */     
/*     */     public void start() {
/* 488 */       this.mob.getNavigation().startMovingTo(this.x, this.y, this.z, this.speed);
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     private Vec3d getWanderTarget() {
/* 493 */       Random random = this.mob.getRandom();
/* 494 */       BlockPos blockPos = this.mob.getBlockPos();
/*     */       
/* 496 */       for (int i = 0; i < 10; i++) {
/* 497 */         BlockPos blockPos2 = blockPos.add(random.nextInt(20) - 10, 2 - random.nextInt(8), random.nextInt(20) - 10);
/* 498 */         if (this.world.getBlockState(blockPos2).isOf(Blocks.WATER)) {
/* 499 */           return Vec3d.ofBottomCenter((Vec3i)blockPos2);
/*     */         }
/*     */       } 
/*     */       
/* 503 */       return null;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\DrownedEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */