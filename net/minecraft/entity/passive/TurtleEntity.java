/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import net.minecraft.advancement.criterion.Criteria;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.block.TurtleEggBlock;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityAttachmentType;
/*     */ import net.minecraft.entity.EntityAttachments;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityDimensions;
/*     */ import net.minecraft.entity.EntityPose;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.ExperienceOrbEntity;
/*     */ import net.minecraft.entity.LightningEntity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.MovementType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.NoPenaltyTargeting;
/*     */ import net.minecraft.entity.ai.TargetPredicate;
/*     */ import net.minecraft.entity.ai.control.MoveControl;
/*     */ import net.minecraft.entity.ai.goal.AnimalMateGoal;
/*     */ import net.minecraft.entity.ai.goal.EscapeDangerGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.LookAtEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.MoveToTargetPosGoal;
/*     */ import net.minecraft.entity.ai.goal.TemptGoal;
/*     */ import net.minecraft.entity.ai.goal.WanderAroundGoal;
/*     */ import net.minecraft.entity.ai.pathing.AmphibiousSwimNavigation;
/*     */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeType;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockRenderView;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class TurtleEntity extends AnimalEntity {
/*  74 */   private static final TrackedData<Boolean> HAS_EGG = DataTracker.registerData(TurtleEntity.class, TrackedDataHandlerRegistry.BOOLEAN); private static final TrackedData<Boolean> DIGGING_SAND = DataTracker.registerData(TurtleEntity.class, TrackedDataHandlerRegistry.BOOLEAN); private static final float BABY_SCALE = 0.3F; private static final EntityDimensions BABY_BASE_DIMENSIONS = EntityType.TURTLE.getDimensions().withAttachments(EntityAttachments.builder().add(EntityAttachmentType.PASSENGER, 0.0F, EntityType.TURTLE.getHeight(), -0.25F)).scaled(0.3F); private static final boolean DEFAULT_HAS_EGG = false; int sandDiggingCounter; public static final TargetPredicate.EntityPredicate BABY_TURTLE_ON_LAND_FILTER; BlockPos homePos; @Nullable BlockPos travelPos; boolean landBound; static { BABY_TURTLE_ON_LAND_FILTER = ((entity, world) -> (entity.isBaby() && !entity.isTouchingWater())); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TurtleEntity(EntityType<? extends TurtleEntity> entityType, World world) {
/*  81 */     super((EntityType)entityType, world); this.homePos = BlockPos.ORIGIN;
/*  82 */     setPathfindingPenalty(PathNodeType.WATER, 0.0F);
/*  83 */     setPathfindingPenalty(PathNodeType.DOOR_IRON_CLOSED, -1.0F);
/*  84 */     setPathfindingPenalty(PathNodeType.DOOR_WOOD_CLOSED, -1.0F);
/*  85 */     setPathfindingPenalty(PathNodeType.DOOR_OPEN, -1.0F);
/*  86 */     this.moveControl = new TurtleMoveControl(this);
/*     */   }
/*     */   
/*     */   public void setHomePos(BlockPos pos) {
/*  90 */     this.homePos = pos;
/*     */   }
/*     */   
/*     */   public boolean hasEgg() {
/*  94 */     return ((Boolean)this.dataTracker.get(HAS_EGG)).booleanValue();
/*     */   }
/*     */   
/*     */   void setHasEgg(boolean hasEgg) {
/*  98 */     this.dataTracker.set(HAS_EGG, Boolean.valueOf(hasEgg));
/*     */   }
/*     */   
/*     */   public boolean isDiggingSand() {
/* 102 */     return ((Boolean)this.dataTracker.get(DIGGING_SAND)).booleanValue();
/*     */   }
/*     */   
/*     */   void setDiggingSand(boolean diggingSand) {
/* 106 */     this.sandDiggingCounter = diggingSand ? 1 : 0;
/* 107 */     this.dataTracker.set(DIGGING_SAND, Boolean.valueOf(diggingSand));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 112 */     super.initDataTracker(builder);
/* 113 */     builder.add(HAS_EGG, Boolean.valueOf(false));
/* 114 */     builder.add(DIGGING_SAND, Boolean.valueOf(false));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 119 */     super.writeCustomData(view);
/* 120 */     view.put("home_pos", BlockPos.CODEC, this.homePos);
/* 121 */     view.putBoolean("has_egg", hasEgg());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 126 */     setHomePos(view.read("home_pos", BlockPos.CODEC).orElse(getBlockPos()));
/* 127 */     super.readCustomData(view);
/* 128 */     setHasEgg(view.getBoolean("has_egg", false));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 134 */     setHomePos(getBlockPos());
/* 135 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */   
/*     */   public static boolean canSpawn(EntityType<TurtleEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
/* 139 */     return (pos.getY() < world.getSeaLevel() + 4 && TurtleEggBlock.isSandBelow((BlockView)world, pos) && isLightLevelValidForNaturalSpawn((BlockRenderView)world, pos));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initGoals() {
/* 144 */     this.goalSelector.add(0, (Goal)new TurtleEscapeDangerGoal(this, 1.2D));
/* 145 */     this.goalSelector.add(1, (Goal)new MateGoal(this, 1.0D));
/* 146 */     this.goalSelector.add(1, (Goal)new LayEggGoal(this, 1.0D));
/* 147 */     this.goalSelector.add(2, (Goal)new TemptGoal(this, 1.1D, stack -> stack.isIn(ItemTags.TURTLE_FOOD), false));
/* 148 */     this.goalSelector.add(3, (Goal)new WanderInWaterGoal(this, 1.0D));
/* 149 */     this.goalSelector.add(4, new GoHomeGoal(this, 1.0D));
/* 150 */     this.goalSelector.add(7, new TravelGoal(this, 1.0D));
/* 151 */     this.goalSelector.add(8, (Goal)new LookAtEntityGoal((MobEntity)this, PlayerEntity.class, 8.0F));
/* 152 */     this.goalSelector.add(9, (Goal)new WanderOnLandGoal(this, 1.0D, 100));
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createTurtleAttributes() {
/* 156 */     return AnimalEntity.createAnimalAttributes()
/* 157 */       .add(EntityAttributes.MAX_HEALTH, 30.0D)
/* 158 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.25D)
/* 159 */       .add(EntityAttributes.STEP_HEIGHT, 1.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isPushedByFluids() {
/* 164 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMinAmbientSoundDelay() {
/* 169 */     return 200;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected SoundEvent getAmbientSound() {
/* 175 */     return (!isTouchingWater() && isOnGround() && !isBaby()) ? SoundEvents.ENTITY_TURTLE_AMBIENT_LAND : super.getAmbientSound();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playSwimSound(float volume) {
/* 180 */     super.playSwimSound(volume * 1.5F);
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getSwimSound() {
/* 185 */     return SoundEvents.ENTITY_TURTLE_SWIM;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 191 */     return isBaby() ? SoundEvents.ENTITY_TURTLE_HURT_BABY : SoundEvents.ENTITY_TURTLE_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected SoundEvent getDeathSound() {
/* 197 */     return isBaby() ? SoundEvents.ENTITY_TURTLE_DEATH_BABY : SoundEvents.ENTITY_TURTLE_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playStepSound(BlockPos pos, BlockState state) {
/* 202 */     SoundEvent soundEvent = isBaby() ? SoundEvents.ENTITY_TURTLE_SHAMBLE_BABY : SoundEvents.ENTITY_TURTLE_SHAMBLE;
/* 203 */     playSound(soundEvent, 0.15F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canEat() {
/* 208 */     return (super.canEat() && !hasEgg());
/*     */   }
/*     */ 
/*     */   
/*     */   protected float calculateNextStepSoundDistance() {
/* 213 */     return this.distanceTraveled + 0.15F;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getScaleFactor() {
/* 218 */     return isBaby() ? 0.3F : 1.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected EntityNavigation createNavigation(World world) {
/* 223 */     return (EntityNavigation)new TurtleSwimNavigation(this, world);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
/* 229 */     return (PassiveEntity)EntityType.TURTLE.create((World)world, SpawnReason.BREEDING);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isBreedingItem(ItemStack stack) {
/* 234 */     return stack.isIn(ItemTags.TURTLE_FOOD);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getPathfindingFavor(BlockPos pos, WorldView world) {
/* 239 */     if (!this.landBound && world.getFluidState(pos).isIn(FluidTags.WATER)) {
/* 240 */       return 10.0F;
/*     */     }
/* 242 */     return TurtleEggBlock.isSandBelow((BlockView)world, pos) ? 10.0F : world.getPhototaxisFavor(pos);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/* 248 */     super.tickMovement();
/* 249 */     if (isAlive() && isDiggingSand() && this.sandDiggingCounter >= 1 && this.sandDiggingCounter % 5 == 0) {
/* 250 */       BlockPos blockPos = getBlockPos();
/* 251 */       if (TurtleEggBlock.isSandBelow((BlockView)getWorld(), blockPos)) {
/* 252 */         getWorld().syncWorldEvent(2001, blockPos, Block.getRawIdFromState(getWorld().getBlockState(blockPos.down())));
/* 253 */         emitGameEvent((RegistryEntry)GameEvent.ENTITY_ACTION);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onGrowUp() {
/* 260 */     super.onGrowUp();
/* 261 */     if (!isBaby()) { World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (serverWorld.getGameRules().getBoolean(GameRules.DO_MOB_LOOT))
/* 262 */           dropItem(serverWorld, (ItemConvertible)Items.TURTLE_SCUTE, 1);  }
/*     */        }
/*     */   
/*     */   }
/*     */   
/*     */   public void travel(Vec3d movementInput) {
/* 268 */     if (isTouchingWater()) {
/* 269 */       updateVelocity(0.1F, movementInput);
/* 270 */       move(MovementType.SELF, getVelocity());
/* 271 */       setVelocity(getVelocity().multiply(0.9D));
/* 272 */       if (getTarget() == null && (!this.landBound || !this.homePos.isWithinDistance((Position)getPos(), 20.0D))) {
/* 273 */         setVelocity(getVelocity().add(0.0D, -0.005D, 0.0D));
/*     */       }
/*     */     } else {
/* 276 */       super.travel(movementInput);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canBeLeashed() {
/* 282 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onStruckByLightning(ServerWorld world, LightningEntity lightning) {
/* 287 */     damage(world, getDamageSources().lightningBolt(), Float.MAX_VALUE);
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions getBaseDimensions(EntityPose pose) {
/* 292 */     return isBaby() ? BABY_BASE_DIMENSIONS : super.getBaseDimensions(pose);
/*     */   }
/*     */   
/*     */   private static class GoHomeGoal extends Goal {
/*     */     private final TurtleEntity turtle;
/*     */     private final double speed;
/*     */     private boolean noPath;
/*     */     private int homeReachingTryTicks;
/*     */     private static final int MAX_TRY_TICKS = 600;
/*     */     
/*     */     GoHomeGoal(TurtleEntity turtle, double speed) {
/* 303 */       this.turtle = turtle;
/* 304 */       this.speed = speed;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 309 */       if (this.turtle.isBaby())
/* 310 */         return false; 
/* 311 */       if (this.turtle.hasEgg()) {
/* 312 */         return true;
/*     */       }
/* 314 */       return (this.turtle.getRandom().nextInt(toGoalTicks(700)) != 0) ? false : (!this.turtle.homePos.isWithinDistance((Position)this.turtle.getPos(), 64.0D));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void start() {
/* 320 */       this.turtle.landBound = true;
/* 321 */       this.noPath = false;
/* 322 */       this.homeReachingTryTicks = 0;
/*     */     }
/*     */ 
/*     */     
/*     */     public void stop() {
/* 327 */       this.turtle.landBound = false;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldContinue() {
/* 332 */       return (!this.turtle.homePos.isWithinDistance((Position)this.turtle.getPos(), 7.0D) && !this.noPath && this.homeReachingTryTicks <= getTickCount(600));
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 337 */       BlockPos blockPos = this.turtle.homePos;
/* 338 */       boolean bl = blockPos.isWithinDistance((Position)this.turtle.getPos(), 16.0D);
/* 339 */       if (bl) {
/* 340 */         this.homeReachingTryTicks++;
/*     */       }
/*     */       
/* 343 */       if (this.turtle.getNavigation().isIdle()) {
/* 344 */         Vec3d vec3d = Vec3d.ofBottomCenter((Vec3i)blockPos);
/* 345 */         Vec3d vec3d2 = NoPenaltyTargeting.findTo(this.turtle, 16, 3, vec3d, 0.3141592741012573D);
/* 346 */         if (vec3d2 == null) {
/* 347 */           vec3d2 = NoPenaltyTargeting.findTo(this.turtle, 8, 7, vec3d, 1.5707963705062866D);
/*     */         }
/*     */         
/* 350 */         if (vec3d2 != null && !bl && !this.turtle.getWorld().getBlockState(BlockPos.ofFloored((Position)vec3d2)).isOf(Blocks.WATER)) {
/* 351 */           vec3d2 = NoPenaltyTargeting.findTo(this.turtle, 16, 5, vec3d, 1.5707963705062866D);
/*     */         }
/*     */         
/* 354 */         if (vec3d2 == null) {
/* 355 */           this.noPath = true;
/*     */           
/*     */           return;
/*     */         } 
/* 359 */         this.turtle.getNavigation().startMovingTo(vec3d2.x, vec3d2.y, vec3d2.z, this.speed);
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private static class LayEggGoal extends MoveToTargetPosGoal {
/*     */     private final TurtleEntity turtle;
/*     */     
/*     */     LayEggGoal(TurtleEntity turtle, double speed) {
/* 368 */       super(turtle, speed, 16);
/* 369 */       this.turtle = turtle;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 374 */       return (this.turtle.hasEgg() && this.turtle.homePos.isWithinDistance((Position)this.turtle.getPos(), 9.0D)) ? super.canStart() : false;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldContinue() {
/* 379 */       return (super.shouldContinue() && this.turtle.hasEgg() && this.turtle.homePos.isWithinDistance((Position)this.turtle.getPos(), 9.0D));
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 384 */       super.tick();
/* 385 */       BlockPos blockPos = this.turtle.getBlockPos();
/* 386 */       if (!this.turtle.isTouchingWater() && hasReached()) {
/* 387 */         if (this.turtle.sandDiggingCounter < 1) {
/* 388 */           this.turtle.setDiggingSand(true);
/* 389 */         } else if (this.turtle.sandDiggingCounter > getTickCount(200)) {
/* 390 */           World world = this.turtle.getWorld();
/* 391 */           world.playSound(null, blockPos, SoundEvents.ENTITY_TURTLE_LAY_EGG, SoundCategory.BLOCKS, 0.3F, 0.9F + world.random.nextFloat() * 0.2F);
/* 392 */           BlockPos blockPos2 = this.targetPos.up();
/* 393 */           BlockState blockState = (BlockState)Blocks.TURTLE_EGG.getDefaultState().with((Property)TurtleEggBlock.EGGS, Integer.valueOf(TurtleEntity.method_6677(this.turtle).nextInt(4) + 1));
/* 394 */           world.setBlockState(blockPos2, blockState, 3);
/* 395 */           world.emitGameEvent((RegistryEntry)GameEvent.BLOCK_PLACE, blockPos2, GameEvent.Emitter.of((Entity)this.turtle, blockState));
/* 396 */           this.turtle.setHasEgg(false);
/* 397 */           this.turtle.setDiggingSand(false);
/* 398 */           this.turtle.setLoveTicks(600);
/*     */         } 
/*     */         
/* 401 */         if (this.turtle.isDiggingSand()) {
/* 402 */           this.turtle.sandDiggingCounter++;
/*     */         }
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     protected boolean isTargetPos(WorldView world, BlockPos pos) {
/* 409 */       return !world.isAir(pos.up()) ? false : TurtleEggBlock.isSand((BlockView)world, pos);
/*     */     }
/*     */   }
/*     */   
/*     */   private static class MateGoal extends AnimalMateGoal {
/*     */     private final TurtleEntity turtle;
/*     */     
/*     */     MateGoal(TurtleEntity turtle, double speed) {
/* 417 */       super(turtle, speed);
/* 418 */       this.turtle = turtle;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 423 */       return (super.canStart() && !this.turtle.hasEgg());
/*     */     }
/*     */ 
/*     */     
/*     */     protected void breed() {
/* 428 */       ServerPlayerEntity serverPlayerEntity = this.animal.getLovingPlayer();
/* 429 */       if (serverPlayerEntity == null && this.mate.getLovingPlayer() != null) {
/* 430 */         serverPlayerEntity = this.mate.getLovingPlayer();
/*     */       }
/*     */       
/* 433 */       if (serverPlayerEntity != null) {
/* 434 */         serverPlayerEntity.incrementStat(Stats.ANIMALS_BRED);
/* 435 */         Criteria.BRED_ANIMALS.trigger(serverPlayerEntity, this.animal, this.mate, null);
/*     */       } 
/*     */       
/* 438 */       this.turtle.setHasEgg(true);
/* 439 */       this.animal.setBreedingAge(6000);
/* 440 */       this.mate.setBreedingAge(6000);
/* 441 */       this.animal.resetLoveTicks();
/* 442 */       this.mate.resetLoveTicks();
/* 443 */       Random random = this.animal.getRandom();
/* 444 */       if (castToServerWorld((World)this.world).getGameRules().getBoolean(GameRules.DO_MOB_LOOT))
/* 445 */         this.world.spawnEntity((Entity)new ExperienceOrbEntity((World)this.world, this.animal.getX(), this.animal.getY(), this.animal.getZ(), random.nextInt(7) + 1)); 
/*     */     }
/*     */   }
/*     */   
/*     */   private static class TravelGoal
/*     */     extends Goal {
/*     */     private final TurtleEntity turtle;
/*     */     private final double speed;
/*     */     private boolean noPath;
/*     */     
/*     */     TravelGoal(TurtleEntity turtle, double speed) {
/* 456 */       this.turtle = turtle;
/* 457 */       this.speed = speed;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 462 */       return (!this.turtle.landBound && !this.turtle.hasEgg() && this.turtle.isTouchingWater());
/*     */     }
/*     */ 
/*     */     
/*     */     public void start() {
/* 467 */       int i = 512;
/* 468 */       int j = 4;
/* 469 */       Random random = TurtleEntity.method_6685(this.turtle);
/* 470 */       int k = random.nextInt(1025) - 512;
/* 471 */       int l = random.nextInt(9) - 4;
/* 472 */       int m = random.nextInt(1025) - 512;
/* 473 */       if (l + this.turtle.getY() > (this.turtle.getWorld().getSeaLevel() - 1)) {
/* 474 */         l = 0;
/*     */       }
/*     */       
/* 477 */       this.turtle.travelPos = BlockPos.ofFloored(k + this.turtle.getX(), l + this.turtle.getY(), m + this.turtle.getZ());
/* 478 */       this.noPath = false;
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 483 */       if (this.turtle.travelPos == null) {
/* 484 */         this.noPath = true; return;
/*     */       } 
/* 486 */       if (this.turtle.getNavigation().isIdle()) {
/* 487 */         Vec3d vec3d = Vec3d.ofBottomCenter((Vec3i)this.turtle.travelPos);
/* 488 */         Vec3d vec3d2 = NoPenaltyTargeting.findTo(this.turtle, 16, 3, vec3d, 0.3141592741012573D);
/* 489 */         if (vec3d2 == null) {
/* 490 */           vec3d2 = NoPenaltyTargeting.findTo(this.turtle, 8, 7, vec3d, 1.5707963705062866D);
/*     */         }
/*     */         
/* 493 */         if (vec3d2 != null) {
/* 494 */           int i = MathHelper.floor(vec3d2.x);
/* 495 */           int j = MathHelper.floor(vec3d2.z);
/* 496 */           int k = 34;
/* 497 */           if (!this.turtle.getWorld().isRegionLoaded(i - 34, j - 34, i + 34, j + 34)) {
/* 498 */             vec3d2 = null;
/*     */           }
/*     */         } 
/*     */         
/* 502 */         if (vec3d2 == null) {
/* 503 */           this.noPath = true;
/*     */           
/*     */           return;
/*     */         } 
/* 507 */         this.turtle.getNavigation().startMovingTo(vec3d2.x, vec3d2.y, vec3d2.z, this.speed);
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public boolean shouldContinue() {
/* 514 */       return (!this.turtle.getNavigation().isIdle() && !this.noPath && !this.turtle.landBound && !this.turtle.isInLove() && !this.turtle.hasEgg());
/*     */     }
/*     */ 
/*     */     
/*     */     public void stop() {
/* 519 */       this.turtle.travelPos = null;
/* 520 */       super.stop();
/*     */     }
/*     */   }
/*     */   
/*     */   private static class TurtleEscapeDangerGoal extends EscapeDangerGoal {
/*     */     TurtleEscapeDangerGoal(TurtleEntity turtle, double speed) {
/* 526 */       super(turtle, speed);
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 531 */       if (!isInDanger()) {
/* 532 */         return false;
/*     */       }
/* 534 */       BlockPos blockPos = locateClosestWater((BlockView)this.mob.getWorld(), (Entity)this.mob, 7);
/* 535 */       if (blockPos != null) {
/* 536 */         this.targetX = blockPos.getX();
/* 537 */         this.targetY = blockPos.getY();
/* 538 */         this.targetZ = blockPos.getZ();
/* 539 */         return true;
/*     */       } 
/* 541 */       return findTarget();
/*     */     }
/*     */   }
/*     */   
/*     */   private static class TurtleMoveControl
/*     */     extends MoveControl
/*     */   {
/*     */     private final TurtleEntity turtle;
/*     */     
/*     */     TurtleMoveControl(TurtleEntity turtle) {
/* 551 */       super((MobEntity)turtle);
/* 552 */       this.turtle = turtle;
/*     */     }
/*     */     
/*     */     private void updateVelocity() {
/* 556 */       if (this.turtle.isTouchingWater()) {
/* 557 */         this.turtle.setVelocity(this.turtle.getVelocity().add(0.0D, 0.005D, 0.0D));
/* 558 */         if (!this.turtle.homePos.isWithinDistance((Position)this.turtle.getPos(), 16.0D)) {
/* 559 */           this.turtle.setMovementSpeed(Math.max(this.turtle.getMovementSpeed() / 2.0F, 0.08F));
/*     */         }
/*     */         
/* 562 */         if (this.turtle.isBaby()) {
/* 563 */           this.turtle.setMovementSpeed(Math.max(this.turtle.getMovementSpeed() / 3.0F, 0.06F));
/*     */         }
/* 565 */       } else if (this.turtle.isOnGround()) {
/* 566 */         this.turtle.setMovementSpeed(Math.max(this.turtle.getMovementSpeed() / 2.0F, 0.06F));
/*     */       } 
/*     */     }
/*     */     
/*     */     public void tick()
/*     */     {
/* 572 */       updateVelocity();
/* 573 */       if (this.state != MoveControl.State.MOVE_TO || this.turtle.getNavigation().isIdle()) {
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
/* 590 */         this.turtle.setMovementSpeed(0.0F); return;
/*     */       }  double d = this.targetX - this.turtle.getX(); double e = this.targetY - this.turtle.getY(); double f = this.targetZ - this.turtle.getZ(); double g = Math.sqrt(d * d + e * e + f * f); if (g < 9.999999747378752E-6D) {
/*     */         this.entity.setMovementSpeed(0.0F); return;
/*     */       }  e /= g; float h = (float)(MathHelper.atan2(f, d) * 57.2957763671875D) - 90.0F; this.turtle.setYaw(wrapDegrees(this.turtle.getYaw(), h, 90.0F));
/*     */       this.turtle.bodyYaw = this.turtle.getYaw();
/*     */       float i = (float)(this.speed * this.turtle.getAttributeValue(EntityAttributes.MOVEMENT_SPEED));
/*     */       this.turtle.setMovementSpeed(MathHelper.lerp(0.125F, this.turtle.getMovementSpeed(), i));
/* 597 */       this.turtle.setVelocity(this.turtle.getVelocity().add(0.0D, this.turtle.getMovementSpeed() * e * 0.1D, 0.0D)); } } private static class TurtleSwimNavigation extends AmphibiousSwimNavigation { TurtleSwimNavigation(TurtleEntity owner, World world) { super((MobEntity)owner, world); }
/*     */ 
/*     */     
/*     */     public boolean isValidPosition(BlockPos pos)
/*     */     {
/* 602 */       MobEntity mobEntity = this.entity; if (mobEntity instanceof TurtleEntity) { TurtleEntity turtleEntity = (TurtleEntity)mobEntity; if (turtleEntity.travelPos != null) {
/* 603 */           return this.world.getBlockState(pos).isOf(Blocks.WATER);
/*     */         } }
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
/* 653 */       return !this.world.getBlockState(pos.down()).isAir(); } } private static class WanderInWaterGoal extends MoveToTargetPosGoal { private static final int field_30385 = 1200; private final TurtleEntity turtle; WanderInWaterGoal(TurtleEntity turtle, double speed) { super(turtle, turtle.isBaby() ? 2.0D : speed, 24); this.turtle = turtle; this.lowestY = -1; } public boolean shouldContinue() { return (!this.turtle.isTouchingWater() && this.tryingTime <= 1200 && isTargetPos((WorldView)this.turtle.getWorld(), this.targetPos)); } public boolean canStart() { if (this.turtle.isBaby() && !this.turtle.isTouchingWater()) return super.canStart();  return (!this.turtle.landBound && !this.turtle.isTouchingWater() && !this.turtle.hasEgg()) ? super.canStart() : false; } public boolean shouldResetPath() { return (this.tryingTime % 160 == 0); } protected boolean isTargetPos(WorldView world, BlockPos pos) { return world.getBlockState(pos).isOf(Blocks.WATER); } } private static class WanderOnLandGoal extends WanderAroundGoal { public boolean canStart() { return (!this.mob.isTouchingWater() && !this.turtle.landBound && !this.turtle.hasEgg()) ? super.canStart() : false; }
/*     */ 
/*     */     
/*     */     private final TurtleEntity turtle;
/*     */     
/*     */     WanderOnLandGoal(TurtleEntity turtle, double speed, int chance) {
/*     */       super(turtle, speed, chance);
/*     */       this.turtle = turtle;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\TurtleEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */