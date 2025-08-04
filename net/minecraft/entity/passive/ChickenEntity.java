/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.component.ComponentsAccess;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityDimensions;
/*     */ import net.minecraft.entity.EntityPose;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.Variants;
/*     */ import net.minecraft.entity.ai.goal.AnimalMateGoal;
/*     */ import net.minecraft.entity.ai.goal.EscapeDangerGoal;
/*     */ import net.minecraft.entity.ai.goal.FollowParentGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.LookAroundGoal;
/*     */ import net.minecraft.entity.ai.goal.LookAtEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.SwimGoal;
/*     */ import net.minecraft.entity.ai.goal.TemptGoal;
/*     */ import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeType;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.spawn.SpawnContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.LootTables;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.LazyRegistryEntryReference;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.ItemTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ChickenEntity
/*     */   extends AnimalEntity
/*     */ {
/*     */   private static final EntityDimensions BABY_BASE_DIMENSIONS = EntityType.CHICKEN.getDimensions().scaled(0.5F).withEyeHeight(0.2975F);
/*     */   private static final TrackedData<RegistryEntry<ChickenVariant>> VARIANT = DataTracker.registerData(ChickenEntity.class, TrackedDataHandlerRegistry.CHICKEN_VARIANT);
/*     */   private static final boolean DEFAULT_HAS_JOCKEY = false;
/*     */   public float flapProgress;
/*     */   public float maxWingDeviation;
/*     */   
/*     */   public ChickenEntity(EntityType<? extends ChickenEntity> entityType, World world) {
/*  69 */     super((EntityType)entityType, world); this.flapSpeed = 1.0F; this.field_28639 = 1.0F; this.hasJockey = false;
/*  70 */     this.eggLayTime = this.random.nextInt(6000) + 6000;
/*  71 */     setPathfindingPenalty(PathNodeType.WATER, 0.0F);
/*     */   }
/*     */   public float lastMaxWingDeviation; public float lastFlapProgress; public float flapSpeed; private float field_28639; public int eggLayTime; public boolean hasJockey;
/*     */   
/*     */   protected void initGoals() {
/*  76 */     this.goalSelector.add(0, (Goal)new SwimGoal((MobEntity)this));
/*  77 */     this.goalSelector.add(1, (Goal)new EscapeDangerGoal(this, 1.4D));
/*  78 */     this.goalSelector.add(2, (Goal)new AnimalMateGoal(this, 1.0D));
/*  79 */     this.goalSelector.add(3, (Goal)new TemptGoal(this, 1.0D, stack -> stack.isIn(ItemTags.CHICKEN_FOOD), false));
/*  80 */     this.goalSelector.add(4, (Goal)new FollowParentGoal(this, 1.1D));
/*  81 */     this.goalSelector.add(5, (Goal)new WanderAroundFarGoal(this, 1.0D));
/*  82 */     this.goalSelector.add(6, (Goal)new LookAtEntityGoal((MobEntity)this, PlayerEntity.class, 6.0F));
/*  83 */     this.goalSelector.add(7, (Goal)new LookAroundGoal((MobEntity)this));
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions getBaseDimensions(EntityPose pose) {
/*  88 */     return isBaby() ? BABY_BASE_DIMENSIONS : super.getBaseDimensions(pose);
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createChickenAttributes() {
/*  92 */     return AnimalEntity.createAnimalAttributes().add(EntityAttributes.MAX_HEALTH, 4.0D).add(EntityAttributes.MOVEMENT_SPEED, 0.25D);
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/*  97 */     super.tickMovement();
/*  98 */     this.lastFlapProgress = this.flapProgress;
/*  99 */     this.lastMaxWingDeviation = this.maxWingDeviation;
/* 100 */     this.maxWingDeviation += (isOnGround() ? -1.0F : 4.0F) * 0.3F;
/* 101 */     this.maxWingDeviation = MathHelper.clamp(this.maxWingDeviation, 0.0F, 1.0F);
/* 102 */     if (!isOnGround() && this.flapSpeed < 1.0F) {
/* 103 */       this.flapSpeed = 1.0F;
/*     */     }
/*     */     
/* 106 */     this.flapSpeed *= 0.9F;
/* 107 */     Vec3d vec3d = getVelocity();
/* 108 */     if (!isOnGround() && vec3d.y < 0.0D) {
/* 109 */       setVelocity(vec3d.multiply(1.0D, 0.6D, 1.0D));
/*     */     }
/*     */     
/* 112 */     this.flapProgress += this.flapSpeed * 2.0F;
/* 113 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (isAlive() && !isBaby() && !hasJockey() && --this.eggLayTime <= 0) {
/* 114 */         if (forEachGiftedItem(serverWorld, LootTables.CHICKEN_LAY_GAMEPLAY, this::dropStack)) {
/* 115 */           playSound(SoundEvents.ENTITY_CHICKEN_EGG, 1.0F, (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
/* 116 */           emitGameEvent((RegistryEntry)GameEvent.ENTITY_PLACE);
/*     */         } 
/*     */         
/* 119 */         this.eggLayTime = this.random.nextInt(6000) + 6000;
/*     */       }  }
/*     */   
/*     */   }
/*     */   
/*     */   protected boolean isFlappingWings() {
/* 125 */     return (this.speed > this.field_28639);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void addFlapEffects() {
/* 130 */     this.field_28639 = this.speed + this.maxWingDeviation / 2.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 135 */     return SoundEvents.ENTITY_CHICKEN_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 140 */     return SoundEvents.ENTITY_CHICKEN_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 145 */     return SoundEvents.ENTITY_CHICKEN_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playStepSound(BlockPos pos, BlockState state) {
/* 150 */     playSound(SoundEvents.ENTITY_CHICKEN_STEP, 0.15F, 1.0F);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public ChickenEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) {
/* 155 */     ChickenEntity chickenEntity = (ChickenEntity)EntityType.CHICKEN.create((World)serverWorld, SpawnReason.BREEDING);
/* 156 */     if (chickenEntity != null && passiveEntity instanceof ChickenEntity) { ChickenEntity chickenEntity2 = (ChickenEntity)passiveEntity;
/* 157 */       chickenEntity.setVariant(this.random.nextBoolean() ? getVariant() : chickenEntity2.getVariant()); }
/*     */ 
/*     */     
/* 160 */     return chickenEntity;
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 165 */     Variants.select(SpawnContext.of(world, getBlockPos()), RegistryKeys.CHICKEN_VARIANT).ifPresent(this::setVariant);
/* 166 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isBreedingItem(ItemStack stack) {
/* 171 */     return stack.isIn(ItemTags.CHICKEN_FOOD);
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getExperienceToDrop(ServerWorld world) {
/* 176 */     return hasJockey() ? 10 : super.getExperienceToDrop(world);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 181 */     super.initDataTracker(builder);
/* 182 */     builder.add(VARIANT, Variants.getOrDefaultOrThrow(getRegistryManager(), ChickenVariants.TEMPERATE));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 187 */     super.readCustomData(view);
/* 188 */     this.hasJockey = view.getBoolean("IsChickenJockey", false);
/* 189 */     view.getOptionalInt("EggLayTime").ifPresent(eggLayTime -> this.eggLayTime = eggLayTime.intValue());
/* 190 */     Variants.readVariantFromNbt(view, RegistryKeys.CHICKEN_VARIANT).ifPresent(this::setVariant);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 195 */     super.writeCustomData(view);
/* 196 */     view.putBoolean("IsChickenJockey", this.hasJockey);
/* 197 */     view.putInt("EggLayTime", this.eggLayTime);
/* 198 */     Variants.writeVariantToNbt(view, getVariant());
/*     */   }
/*     */   
/*     */   public void setVariant(RegistryEntry<ChickenVariant> variant) {
/* 202 */     this.dataTracker.set(VARIANT, variant);
/*     */   }
/*     */   
/*     */   public RegistryEntry<ChickenVariant> getVariant() {
/* 206 */     return (RegistryEntry<ChickenVariant>)this.dataTracker.get(VARIANT);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T> T get(ComponentType<? extends T> type) {
/* 212 */     if (type == DataComponentTypes.CHICKEN_VARIANT)
/* 213 */       return (T)castComponentValue(type, new LazyRegistryEntryReference(getVariant())); 
/* 214 */     return (T)super.get(type);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void copyComponentsFrom(ComponentsAccess from) {
/* 219 */     copyComponentFrom(from, DataComponentTypes.CHICKEN_VARIANT);
/* 220 */     super.copyComponentsFrom(from);
/*     */   }
/*     */ 
/*     */   
/*     */   protected <T> boolean setApplicableComponent(ComponentType<T> type, T value) {
/* 225 */     if (type == DataComponentTypes.CHICKEN_VARIANT) {
/* 226 */       Optional<RegistryEntry<ChickenVariant>> optional = ((LazyRegistryEntryReference)castComponentValue(DataComponentTypes.CHICKEN_VARIANT, value)).resolveEntry((RegistryWrapper.WrapperLookup)getRegistryManager());
/* 227 */       if (optional.isPresent()) {
/* 228 */         setVariant(optional.get());
/* 229 */         return true;
/*     */       } 
/* 231 */       return false;
/*     */     } 
/*     */     
/* 234 */     return super.setApplicableComponent(type, value);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canImmediatelyDespawn(double distanceSquared) {
/* 240 */     return hasJockey();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void updatePassengerPosition(Entity passenger, Entity.PositionUpdater positionUpdater) {
/* 245 */     super.updatePassengerPosition(passenger, positionUpdater);
/* 246 */     if (passenger instanceof LivingEntity) {
/* 247 */       ((LivingEntity)passenger).bodyYaw = this.bodyYaw;
/*     */     }
/*     */   }
/*     */   
/*     */   public boolean hasJockey() {
/* 252 */     return this.hasJockey;
/*     */   }
/*     */   
/*     */   public void setHasJockey(boolean hasJockey) {
/* 256 */     this.hasJockey = hasJockey;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\ChickenEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */