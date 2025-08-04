/*     */ package net.minecraft.entity.passive;
/*     */ import java.util.List;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityDimensions;
/*     */ import net.minecraft.entity.EntityPose;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.EscapeDangerGoal;
/*     */ import net.minecraft.entity.ai.goal.FollowParentGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.LookAroundGoal;
/*     */ import net.minecraft.entity.ai.goal.LookAtEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.MeleeAttackGoal;
/*     */ import net.minecraft.entity.ai.goal.RevengeGoal;
/*     */ import net.minecraft.entity.ai.goal.SwimGoal;
/*     */ import net.minecraft.entity.ai.goal.UniversalAngerGoal;
/*     */ import net.minecraft.entity.ai.goal.WanderAroundGoal;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.mob.Angerable;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.mob.PathAwareEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.BiomeTags;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.registry.tag.DamageTypeTags;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.TimeHelper;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockRenderView;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class PolarBearEntity extends AnimalEntity implements Angerable {
/*     */   private static final TrackedData<Boolean> WARNING = DataTracker.registerData(PolarBearEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final float field_30352 = 6.0F;
/*     */   private float lastWarningAnimationProgress;
/*     */   private float warningAnimationProgress;
/*     */   
/*     */   public PolarBearEntity(EntityType<? extends PolarBearEntity> entityType, World world) {
/*  64 */     super((EntityType)entityType, world);
/*     */   }
/*     */   private int warningSoundCooldown; private static final UniformIntProvider ANGER_TIME_RANGE = TimeHelper.betweenSeconds(20, 39); private int angerTime; @Nullable
/*     */   private UUID angryAt;
/*     */   @Nullable
/*     */   public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
/*  70 */     return (PassiveEntity)EntityType.POLAR_BEAR.create((World)world, SpawnReason.BREEDING);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isBreedingItem(ItemStack stack) {
/*  75 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initGoals() {
/*  80 */     super.initGoals();
/*  81 */     this.goalSelector.add(0, (Goal)new SwimGoal((MobEntity)this));
/*  82 */     this.goalSelector.add(1, (Goal)new AttackGoal(this));
/*     */     
/*  84 */     this.goalSelector.add(1, (Goal)new EscapeDangerGoal(this, 2.0D, polarBear -> polarBear.isBaby() ? DamageTypeTags.PANIC_CAUSES : DamageTypeTags.PANIC_ENVIRONMENTAL_CAUSES));
/*  85 */     this.goalSelector.add(4, (Goal)new FollowParentGoal(this, 1.25D));
/*  86 */     this.goalSelector.add(5, (Goal)new WanderAroundGoal(this, 1.0D));
/*  87 */     this.goalSelector.add(6, (Goal)new LookAtEntityGoal((MobEntity)this, PlayerEntity.class, 6.0F));
/*  88 */     this.goalSelector.add(7, (Goal)new LookAroundGoal((MobEntity)this));
/*  89 */     this.targetSelector.add(1, (Goal)new PolarBearRevengeGoal(this));
/*  90 */     this.targetSelector.add(2, (Goal)new ProtectBabiesGoal(this));
/*  91 */     this.targetSelector.add(3, (Goal)new ActiveTargetGoal((MobEntity)this, PlayerEntity.class, 10, true, false, this::shouldAngerAt));
/*  92 */     this.targetSelector.add(4, (Goal)new ActiveTargetGoal((MobEntity)this, FoxEntity.class, 10, true, true, null));
/*  93 */     this.targetSelector.add(5, (Goal)new UniversalAngerGoal((MobEntity)this, false));
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createPolarBearAttributes() {
/*  97 */     return AnimalEntity.createAnimalAttributes()
/*  98 */       .add(EntityAttributes.MAX_HEALTH, 30.0D)
/*  99 */       .add(EntityAttributes.FOLLOW_RANGE, 20.0D)
/* 100 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.25D)
/* 101 */       .add(EntityAttributes.ATTACK_DAMAGE, 6.0D);
/*     */   }
/*     */   
/*     */   public static boolean canSpawn(EntityType<PolarBearEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
/* 105 */     RegistryEntry<Biome> registryEntry = world.getBiome(pos);
/* 106 */     if (registryEntry.isIn(BiomeTags.POLAR_BEARS_SPAWN_ON_ALTERNATE_BLOCKS))
/*     */     {
/* 108 */       return (isLightLevelValidForNaturalSpawn((BlockRenderView)world, pos) && world.getBlockState(pos.down()).isIn(BlockTags.POLAR_BEARS_SPAWNABLE_ON_ALTERNATE)); } 
/*     */     return isValidNaturalSpawn((EntityType)type, world, spawnReason, pos, random);
/*     */   }
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 113 */     super.readCustomData(view);
/* 114 */     readAngerFromData(getWorld(), view);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 119 */     super.writeCustomData(view);
/* 120 */     writeAngerToData(view);
/*     */   }
/*     */ 
/*     */   
/*     */   public void chooseRandomAngerTime() {
/* 125 */     setAngerTime(ANGER_TIME_RANGE.get(this.random));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAngerTime(int angerTime) {
/* 130 */     this.angerTime = angerTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getAngerTime() {
/* 135 */     return this.angerTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAngryAt(@Nullable UUID angryAt) {
/* 140 */     this.angryAt = angryAt;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public UUID getAngryAt() {
/* 146 */     return this.angryAt;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/* 151 */     return isBaby() ? SoundEvents.ENTITY_POLAR_BEAR_AMBIENT_BABY : SoundEvents.ENTITY_POLAR_BEAR_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/* 156 */     return SoundEvents.ENTITY_POLAR_BEAR_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/* 161 */     return SoundEvents.ENTITY_POLAR_BEAR_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playStepSound(BlockPos pos, BlockState state) {
/* 166 */     playSound(SoundEvents.ENTITY_POLAR_BEAR_STEP, 0.15F, 1.0F);
/*     */   }
/*     */   
/*     */   protected void playWarningSound() {
/* 170 */     if (this.warningSoundCooldown <= 0) {
/* 171 */       playSound(SoundEvents.ENTITY_POLAR_BEAR_WARNING);
/* 172 */       this.warningSoundCooldown = 40;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 178 */     super.initDataTracker(builder);
/* 179 */     builder.add(WARNING, Boolean.valueOf(false));
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 184 */     super.tick();
/* 185 */     if ((getWorld()).isClient) {
/* 186 */       if (this.warningAnimationProgress != this.lastWarningAnimationProgress) {
/* 187 */         calculateDimensions();
/*     */       }
/*     */       
/* 190 */       this.lastWarningAnimationProgress = this.warningAnimationProgress;
/* 191 */       if (isWarning()) {
/* 192 */         this.warningAnimationProgress = MathHelper.clamp(this.warningAnimationProgress + 1.0F, 0.0F, 6.0F);
/*     */       } else {
/* 194 */         this.warningAnimationProgress = MathHelper.clamp(this.warningAnimationProgress - 1.0F, 0.0F, 6.0F);
/*     */       } 
/*     */     } 
/*     */     
/* 198 */     if (this.warningSoundCooldown > 0) {
/* 199 */       this.warningSoundCooldown--;
/*     */     }
/*     */     
/* 202 */     if (!(getWorld()).isClient) {
/* 203 */       tickAngerLogic((ServerWorld)getWorld(), true);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions getBaseDimensions(EntityPose pose) {
/* 209 */     if (this.warningAnimationProgress > 0.0F) {
/* 210 */       float f = this.warningAnimationProgress / 6.0F;
/* 211 */       float g = 1.0F + f;
/* 212 */       return super.getBaseDimensions(pose).scaled(1.0F, g);
/*     */     } 
/* 214 */     return super.getBaseDimensions(pose);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isWarning() {
/* 219 */     return ((Boolean)this.dataTracker.get(WARNING)).booleanValue();
/*     */   }
/*     */   
/*     */   public void setWarning(boolean warning) {
/* 223 */     this.dataTracker.set(WARNING, Boolean.valueOf(warning));
/*     */   }
/*     */   
/*     */   public float getWarningAnimationProgress(float tickProgress) {
/* 227 */     return MathHelper.lerp(tickProgress, this.lastWarningAnimationProgress, this.warningAnimationProgress) / 6.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected float getBaseWaterMovementSpeedMultiplier() {
/* 232 */     return 0.98F;
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 237 */     if (entityData == null) {
/* 238 */       entityData = new PassiveEntity.PassiveData(1.0F);
/*     */     }
/*     */     
/* 241 */     return super.initialize(world, difficulty, spawnReason, entityData);
/*     */   }
/*     */   
/*     */   private class AttackGoal extends MeleeAttackGoal {
/*     */     public AttackGoal(PolarBearEntity polarBearEntity) {
/* 246 */       super(polarBearEntity, 1.25D, true);
/*     */     }
/*     */ 
/*     */     
/*     */     protected void attack(LivingEntity target) {
/* 251 */       if (canAttack(target)) {
/* 252 */         resetCooldown();
/* 253 */         this.mob.tryAttack(getServerWorld((Entity)this.mob), (Entity)target);
/* 254 */         this.field_6844.setWarning(false);
/* 255 */       } else if (this.mob.squaredDistanceTo((Entity)target) < ((target.getWidth() + 3.0F) * (target.getWidth() + 3.0F))) {
/* 256 */         if (isCooledDown()) {
/* 257 */           this.field_6844.setWarning(false);
/* 258 */           resetCooldown();
/*     */         } 
/*     */         
/* 261 */         if (getCooldown() <= 10) {
/* 262 */           this.field_6844.setWarning(true);
/* 263 */           this.field_6844.playWarningSound();
/*     */         } 
/*     */       } else {
/* 266 */         resetCooldown();
/* 267 */         this.field_6844.setWarning(false);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public void stop() {
/* 273 */       this.field_6844.setWarning(false);
/* 274 */       super.stop();
/*     */     }
/*     */   }
/*     */   
/*     */   private class PolarBearRevengeGoal extends RevengeGoal {
/*     */     public PolarBearRevengeGoal(PolarBearEntity polarBearEntity) {
/* 280 */       super(polarBearEntity, new Class[0]);
/*     */     }
/*     */ 
/*     */     
/*     */     public void start() {
/* 285 */       super.start();
/* 286 */       if (this.field_6843.isBaby()) {
/* 287 */         callSameTypeForRevenge();
/* 288 */         stop();
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     protected void setMobEntityTarget(MobEntity mob, LivingEntity target) {
/* 294 */       if (mob instanceof PolarBearEntity && !mob.isBaby()) {
/* 295 */         super.setMobEntityTarget(mob, target);
/*     */       }
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private class ProtectBabiesGoal
/*     */     extends ActiveTargetGoal<PlayerEntity>
/*     */   {
/*     */     public ProtectBabiesGoal(PolarBearEntity polarBearEntity) {
/* 305 */       super((MobEntity)polarBearEntity, PlayerEntity.class, 20, true, true, null);
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 310 */       if (this.field_6841.isBaby()) {
/* 311 */         return false;
/*     */       }
/* 313 */       if (super.canStart()) {
/*     */         
/* 315 */         List<PolarBearEntity> list = this.field_6841.getWorld().getNonSpectatingEntities(PolarBearEntity.class, this.field_6841.getBoundingBox().expand(8.0D, 4.0D, 8.0D)); for (PolarBearEntity polarBearEntity : list) {
/* 316 */           if (polarBearEntity.isBaby()) {
/* 317 */             return true;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 322 */       return false;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     protected double getFollowRange() {
/* 328 */       return super.getFollowRange() * 0.5D;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\PolarBearEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */