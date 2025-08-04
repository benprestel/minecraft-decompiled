/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import java.util.Collection;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.OptionalInt;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.entity.AnimationState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityPose;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.MovementType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.Variants;
/*     */ import net.minecraft.entity.ai.brain.Brain;
/*     */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*     */ import net.minecraft.entity.ai.brain.sensor.Sensor;
/*     */ import net.minecraft.entity.ai.brain.sensor.SensorType;
/*     */ import net.minecraft.entity.ai.control.AquaticMoveControl;
/*     */ import net.minecraft.entity.ai.control.LookControl;
/*     */ import net.minecraft.entity.ai.control.MoveControl;
/*     */ import net.minecraft.entity.ai.pathing.AmphibiousPathNodeMaker;
/*     */ import net.minecraft.entity.ai.pathing.AmphibiousSwimNavigation;
/*     */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*     */ import net.minecraft.entity.ai.pathing.PathContext;
/*     */ import net.minecraft.entity.ai.pathing.PathNode;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeMaker;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeNavigator;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeType;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.mob.SlimeEntity;
/*     */ import net.minecraft.entity.spawn.SpawnContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.EntityTypeTags;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.server.network.DebugInfoSender;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.Unit;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.profiler.Profiler;
/*     */ import net.minecraft.util.profiler.Profilers;
/*     */ import net.minecraft.world.BlockRenderView;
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
/*     */ public class FrogEntity
/*     */   extends AnimalEntity
/*     */ {
/*     */   protected static final ImmutableList<SensorType<? extends Sensor<? super FrogEntity>>> SENSORS = ImmutableList.of(SensorType.NEAREST_LIVING_ENTITIES, SensorType.HURT_BY, SensorType.FROG_ATTACKABLES, SensorType.FROG_TEMPTATIONS, SensorType.IS_IN_WATER);
/*     */   protected static final ImmutableList<MemoryModuleType<?>> MEMORY_MODULES = ImmutableList.of(MemoryModuleType.LOOK_TARGET, MemoryModuleType.MOBS, MemoryModuleType.VISIBLE_MOBS, MemoryModuleType.WALK_TARGET, MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE, MemoryModuleType.PATH, MemoryModuleType.BREED_TARGET, MemoryModuleType.LONG_JUMP_COOLING_DOWN, MemoryModuleType.LONG_JUMP_MID_JUMP, MemoryModuleType.ATTACK_TARGET, MemoryModuleType.TEMPTING_PLAYER, MemoryModuleType.TEMPTATION_COOLDOWN_TICKS, (Object[])new MemoryModuleType[] { MemoryModuleType.IS_TEMPTED, MemoryModuleType.HURT_BY, MemoryModuleType.HURT_BY_ENTITY, MemoryModuleType.NEAREST_ATTACKABLE, MemoryModuleType.IS_IN_WATER, MemoryModuleType.IS_PREGNANT, MemoryModuleType.IS_PANICKING, MemoryModuleType.UNREACHABLE_TONGUE_TARGETS });
/*     */   private static final TrackedData<RegistryEntry<FrogVariant>> VARIANT = DataTracker.registerData(FrogEntity.class, TrackedDataHandlerRegistry.FROG_VARIANT);
/*     */   private static final TrackedData<OptionalInt> TARGET = DataTracker.registerData(FrogEntity.class, TrackedDataHandlerRegistry.OPTIONAL_INT);
/*     */   private static final int field_37459 = 5;
/*     */   private static final RegistryKey<FrogVariant> DEFAULT_VARIANT_KEY = FrogVariants.TEMPERATE;
/*     */   public final AnimationState longJumpingAnimationState;
/*     */   public final AnimationState croakingAnimationState;
/*     */   public final AnimationState usingTongueAnimationState;
/*     */   public final AnimationState idlingInWaterAnimationState;
/*     */   
/*     */   public FrogEntity(EntityType<? extends AnimalEntity> entityType, World world) {
/* 107 */     super(entityType, world); this.longJumpingAnimationState = new AnimationState(); this.croakingAnimationState = new AnimationState(); this.usingTongueAnimationState = new AnimationState(); this.idlingInWaterAnimationState = new AnimationState();
/* 108 */     this.lookControl = new FrogLookControl(this, (MobEntity)this);
/* 109 */     setPathfindingPenalty(PathNodeType.WATER, 4.0F);
/* 110 */     setPathfindingPenalty(PathNodeType.TRAPDOOR, -1.0F);
/* 111 */     this.moveControl = (MoveControl)new AquaticMoveControl((MobEntity)this, 85, 10, 0.02F, 0.1F, true);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Brain.Profile<FrogEntity> createBrainProfile() {
/* 116 */     return Brain.createProfile((Collection)MEMORY_MODULES, (Collection)SENSORS);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Brain<?> deserializeBrain(Dynamic<?> dynamic) {
/* 121 */     return FrogBrain.create(createBrainProfile().deserialize(dynamic));
/*     */   }
/*     */ 
/*     */   
/*     */   public Brain<FrogEntity> getBrain() {
/* 126 */     return super.getBrain();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 131 */     super.initDataTracker(builder);
/* 132 */     Registry<FrogVariant> registry = getRegistryManager().getOrThrow(RegistryKeys.FROG_VARIANT);
/* 133 */     builder.add(VARIANT, Variants.getOrDefaultOrThrow(getRegistryManager(), DEFAULT_VARIANT_KEY));
/* 134 */     builder.add(TARGET, OptionalInt.empty());
/*     */   }
/*     */   
/*     */   public void clearFrogTarget() {
/* 138 */     this.dataTracker.set(TARGET, OptionalInt.empty());
/*     */   }
/*     */   
/*     */   public Optional<Entity> getFrogTarget() {
/* 142 */     Objects.requireNonNull(getWorld()); return ((OptionalInt)this.dataTracker.get(TARGET)).stream().<Entity>mapToObj(getWorld()::getEntityById).filter(Objects::nonNull).findFirst();
/*     */   }
/*     */   
/*     */   public void setFrogTarget(Entity entity) {
/* 146 */     this.dataTracker.set(TARGET, OptionalInt.of(entity.getId()));
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxLookYawChange() {
/* 151 */     return 35;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getMaxHeadRotation() {
/* 156 */     return 5;
/*     */   }
/*     */   
/*     */   public RegistryEntry<FrogVariant> getVariant() {
/* 160 */     return (RegistryEntry<FrogVariant>)this.dataTracker.get(VARIANT);
/*     */   }
/*     */   
/*     */   private void setVariant(RegistryEntry<FrogVariant> variant) {
/* 164 */     this.dataTracker.set(VARIANT, variant);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T> T get(ComponentType<? extends T> type) {
/* 170 */     return (T)((type == DataComponentTypes.FROG_VARIANT) ? castComponentValue(type, getVariant()) : super.get(type));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void copyComponentsFrom(ComponentsAccess from) {
/* 175 */     copyComponentFrom(from, DataComponentTypes.FROG_VARIANT);
/* 176 */     super.copyComponentsFrom(from);
/*     */   }
/*     */ 
/*     */   
/*     */   protected <T> boolean setApplicableComponent(ComponentType<T> type, T value) {
/* 181 */     if (type == DataComponentTypes.FROG_VARIANT) {
/* 182 */       setVariant((RegistryEntry<FrogVariant>)castComponentValue(DataComponentTypes.FROG_VARIANT, value));
/* 183 */       return true;
/*     */     } 
/* 185 */     return super.setApplicableComponent(type, value);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 191 */     super.writeCustomData(view);
/* 192 */     Variants.writeVariantToNbt(view, getVariant());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 197 */     super.readCustomData(view);
/* 198 */     Variants.readVariantFromNbt(view, RegistryKeys.FROG_VARIANT).ifPresent(this::setVariant);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void mobTick(ServerWorld world) {
/* 203 */     Profiler profiler = Profilers.get();
/* 204 */     profiler.push("frogBrain");
/* 205 */     getBrain().tick(world, (LivingEntity)this);
/* 206 */     profiler.pop();
/* 207 */     profiler.push("frogActivityUpdate");
/* 208 */     FrogBrain.updateActivities(this);
/* 209 */     profiler.pop();
/* 210 */     super.mobTick(world);
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 215 */     if (getWorld().isClient()) {
/* 216 */       this.idlingInWaterAnimationState.setRunning((isTouchingWater() && !this.limbAnimator.isLimbMoving()), this.age);
/*     */     }
/*     */     
/* 219 */     super.tick();
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTrackedDataSet(TrackedData<?> data) {
/* 224 */     if (POSE.equals(data)) {
/* 225 */       EntityPose entityPose = getPose();
/* 226 */       if (entityPose == EntityPose.LONG_JUMPING) {
/* 227 */         this.longJumpingAnimationState.start(this.age);
/*     */       } else {
/* 229 */         this.longJumpingAnimationState.stop();
/*     */       } 
/*     */       
/* 232 */       if (entityPose == EntityPose.CROAKING) {
/* 233 */         this.croakingAnimationState.start(this.age);
/*     */       } else {
/* 235 */         this.croakingAnimationState.stop();
/*     */       } 
/*     */       
/* 238 */       if (entityPose == EntityPose.USING_TONGUE) {
/* 239 */         this.usingTongueAnimationState.start(this.age);
/*     */       } else {
/* 241 */         this.usingTongueAnimationState.stop();
/*     */       } 
/*     */     } 
/*     */     
/* 245 */     super.onTrackedDataSet(data);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void updateLimbs(float posDelta) {
/*     */     float f;
/* 251 */     if (this.longJumpingAnimationState.isRunning()) {
/* 252 */       f = 0.0F;
/*     */     } else {
/* 254 */       f = Math.min(posDelta * 25.0F, 1.0F);
/*     */     } 
/*     */     
/* 257 */     this.limbAnimator.updateLimbs(f, 0.4F, isBaby() ? 3.0F : 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public void playEatSound() {
/* 262 */     getWorld().playSoundFromEntity(null, (Entity)this, SoundEvents.ENTITY_FROG_EAT, SoundCategory.NEUTRAL, 2.0F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
/* 268 */     FrogEntity frogEntity = (FrogEntity)EntityType.FROG.create((World)world, SpawnReason.BREEDING);
/* 269 */     if (frogEntity != null) {
/* 270 */       FrogBrain.coolDownLongJump(frogEntity, world.getRandom());
/*     */     }
/*     */     
/* 273 */     return frogEntity;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isBaby() {
/* 278 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setBaby(boolean baby) {}
/*     */ 
/*     */   
/*     */   public void breed(ServerWorld world, AnimalEntity other) {
/* 287 */     breed(world, other, (PassiveEntity)null);
/* 288 */     getBrain().remember(MemoryModuleType.IS_PREGNANT, Unit.INSTANCE);
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 293 */     Variants.select(SpawnContext.of(world, getBlockPos()), RegistryKeys.FROG_VARIANT).ifPresent(this::setVariant);
/* 294 */     FrogBrain.coolDownLongJump(this, world.getRandom());
/* 295 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createFrogAttributes() {
/* 299 */     return AnimalEntity.createAnimalAttributes()
/* 300 */       .add(EntityAttributes.MOVEMENT_SPEED, 1.0D)
/* 301 */       .add(EntityAttributes.MAX_HEALTH, 10.0D)
/* 302 */       .add(EntityAttributes.ATTACK_DAMAGE, 10.0D)
/* 303 */       .add(EntityAttributes.STEP_HEIGHT, 1.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected SoundEvent getAmbientSound() {
/* 309 */     return SoundEvents.ENTITY_FROG_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 315 */     return SoundEvents.ENTITY_FROG_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected SoundEvent getDeathSound() {
/* 321 */     return SoundEvents.ENTITY_FROG_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playStepSound(BlockPos pos, BlockState state) {
/* 326 */     playSound(SoundEvents.ENTITY_FROG_STEP, 0.15F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isPushedByFluids() {
/* 331 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void sendAiDebugData() {
/* 336 */     super.sendAiDebugData();
/* 337 */     DebugInfoSender.sendBrainDebugData((LivingEntity)this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected int computeFallDamage(double fallDistance, float damagePerDistance) {
/* 342 */     return super.computeFallDamage(fallDistance, damagePerDistance) - 5;
/*     */   }
/*     */ 
/*     */   
/*     */   public void travel(Vec3d movementInput) {
/* 347 */     if (isTouchingWater()) {
/* 348 */       updateVelocity(getMovementSpeed(), movementInput);
/* 349 */       move(MovementType.SELF, getVelocity());
/* 350 */       setVelocity(getVelocity().multiply(0.9D));
/*     */     } else {
/* 352 */       super.travel(movementInput);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean isValidFrogFood(LivingEntity entity) {
/* 357 */     if (entity instanceof SlimeEntity) { SlimeEntity slimeEntity = (SlimeEntity)entity; if (slimeEntity.getSize() != 1) return false;  }  return entity.getType().isIn(EntityTypeTags.FROG_FOOD);
/*     */   }
/*     */ 
/*     */   
/*     */   protected EntityNavigation createNavigation(World world) {
/* 362 */     return (EntityNavigation)new FrogSwimNavigation(this, world);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public LivingEntity getTarget()
/*     */   {
/* 368 */     return getTargetInBrain();
/*     */   } private class FrogLookControl extends LookControl {
/*     */     FrogLookControl(FrogEntity frogEntity, MobEntity entity) { super(entity); } protected boolean shouldStayHorizontal() {
/*     */       return this.field_37460.getFrogTarget().isEmpty();
/*     */     } }
/* 373 */   public boolean isBreedingItem(ItemStack stack) { return stack.isIn(ItemTags.FROG_FOOD); }
/*     */ 
/*     */   
/*     */   public static boolean canSpawn(EntityType<? extends AnimalEntity> type, WorldAccess world, SpawnReason reason, BlockPos pos, Random random) {
/* 377 */     return (world.getBlockState(pos.down()).isIn(BlockTags.FROGS_SPAWNABLE_ON) && 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 432 */       isLightLevelValidForNaturalSpawn((BlockRenderView)world, pos)); } private static class FrogSwimNavigation extends AmphibiousSwimNavigation { FrogSwimNavigation(FrogEntity frog, World world) { super((MobEntity)frog, world); } public boolean canJumpToNext(PathNodeType nodeType) { return (nodeType != PathNodeType.WATER_BORDER && super.canJumpToNext(nodeType)); } protected PathNodeNavigator createPathNodeNavigator(int range) { this.nodeMaker = (PathNodeMaker)new FrogEntity.FrogSwimPathNodeMaker(true); return new PathNodeNavigator(this.nodeMaker, range); } } private static class FrogSwimPathNodeMaker extends AmphibiousPathNodeMaker { public PathNodeType getDefaultNodeType(PathContext context, int x, int y, int z) { this.pos.set(x, y - 1, z); BlockState blockState = context.getBlockState((BlockPos)this.pos); return blockState.isIn(BlockTags.FROG_PREFER_JUMP_TO) ? PathNodeType.OPEN : super.getDefaultNodeType(context, x, y, z); }
/*     */ 
/*     */     
/*     */     private final BlockPos.Mutable pos;
/*     */     
/*     */     public FrogSwimPathNodeMaker(boolean bl) {
/*     */       super(bl);
/*     */       this.pos = new BlockPos.Mutable();
/*     */     }
/*     */     
/*     */     public PathNode getStart() {
/*     */       if (!this.entity.isTouchingWater())
/*     */         return super.getStart(); 
/*     */       return getStart(new BlockPos(MathHelper.floor((this.entity.getBoundingBox()).minX), MathHelper.floor((this.entity.getBoundingBox()).minY), MathHelper.floor((this.entity.getBoundingBox()).minZ)));
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\FrogEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */