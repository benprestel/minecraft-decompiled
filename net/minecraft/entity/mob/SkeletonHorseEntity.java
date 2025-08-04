/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import java.util.Objects;
/*     */ import net.minecraft.entity.EntityAttachmentType;
/*     */ import net.minecraft.entity.EntityAttachments;
/*     */ import net.minecraft.entity.EntityDimensions;
/*     */ import net.minecraft.entity.EntityPose;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.SkeletonHorseTrapTriggerGoal;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.passive.AbstractHorseEntity;
/*     */ import net.minecraft.entity.passive.AnimalEntity;
/*     */ import net.minecraft.entity.passive.PassiveEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockRenderView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class SkeletonHorseEntity extends AbstractHorseEntity {
/*     */   private final SkeletonHorseTrapTriggerGoal trapTriggerGoal;
/*     */   private static final int DESPAWN_AGE = 18000;
/*     */   private static final boolean DEFAULT_TRAPPED = false;
/*     */   private static final int DEFAULT_TRAP_TIME = 0;
/*     */   private static final EntityDimensions BABY_BASE_DIMENSIONS = EntityType.SKELETON_HORSE.getDimensions().withAttachments(EntityAttachments.builder().add(EntityAttachmentType.PASSENGER, 0.0F, EntityType.SKELETON_HORSE.getHeight() - 0.03125F, 0.0F)).scaled(0.5F);
/*     */   private boolean trapped;
/*     */   private int trapTime;
/*     */   
/*     */   public SkeletonHorseEntity(EntityType<? extends SkeletonHorseEntity> entityType, World world) {
/*  44 */     super(entityType, world); this.trapTriggerGoal = new SkeletonHorseTrapTriggerGoal(this); this.trapped = false; this.trapTime = 0;
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createSkeletonHorseAttributes() {
/*  48 */     return createBaseHorseAttributes().add(EntityAttributes.MAX_HEALTH, 15.0D).add(EntityAttributes.MOVEMENT_SPEED, 0.20000000298023224D);
/*     */   }
/*     */   
/*     */   public static boolean canSpawn(EntityType<? extends AnimalEntity> type, WorldAccess world, SpawnReason reason, BlockPos pos, Random random) {
/*  52 */     if (SpawnReason.isAnySpawner(reason))
/*     */     {
/*  54 */       return (SpawnReason.isTrialSpawner(reason) || isLightLevelValidForNaturalSpawn((BlockRenderView)world, pos)); } 
/*     */     return AnimalEntity.isValidNaturalSpawn(type, world, reason, pos, random);
/*     */   }
/*     */   
/*     */   protected void initAttributes(Random random) {
/*  59 */     Objects.requireNonNull(random); getAttributeInstance(EntityAttributes.JUMP_STRENGTH).setBaseValue(getChildJumpStrengthBonus(random::nextDouble));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void initCustomGoals() {}
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/*  68 */     return isSubmergedIn(FluidTags.WATER) ? SoundEvents.ENTITY_SKELETON_HORSE_AMBIENT_WATER : SoundEvents.ENTITY_SKELETON_HORSE_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/*  73 */     return SoundEvents.ENTITY_SKELETON_HORSE_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/*  78 */     return SoundEvents.ENTITY_SKELETON_HORSE_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getSwimSound() {
/*  83 */     if (isOnGround())
/*  84 */       if (hasPassengers()) {
/*     */ 
/*     */ 
/*     */         
/*  88 */         this.soundTicks++;
/*  89 */         if (this.soundTicks > 5 && this.soundTicks % 3 == 0) {
/*  90 */           return SoundEvents.ENTITY_SKELETON_HORSE_GALLOP_WATER;
/*     */         }
/*     */         
/*  93 */         if (this.soundTicks <= 5)
/*  94 */           return SoundEvents.ENTITY_SKELETON_HORSE_STEP_WATER; 
/*     */       } else {
/*     */         return SoundEvents.ENTITY_SKELETON_HORSE_STEP_WATER;
/*     */       }  
/*  98 */     return SoundEvents.ENTITY_SKELETON_HORSE_SWIM;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playSwimSound(float volume) {
/* 103 */     if (isOnGround()) {
/* 104 */       super.playSwimSound(0.3F);
/*     */     } else {
/* 106 */       super.playSwimSound(Math.min(0.1F, volume * 25.0F));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playJumpSound() {
/* 112 */     if (isTouchingWater()) {
/* 113 */       playSound(SoundEvents.ENTITY_SKELETON_HORSE_JUMP_WATER, 0.4F, 1.0F);
/*     */     } else {
/* 115 */       super.playJumpSound();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public EntityDimensions getBaseDimensions(EntityPose pose) {
/* 121 */     return isBaby() ? BABY_BASE_DIMENSIONS : super.getBaseDimensions(pose);
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/* 126 */     super.tickMovement();
/* 127 */     if (isTrapped() && this.trapTime++ >= 18000) {
/* 128 */       discard();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 134 */     super.writeCustomData(view);
/* 135 */     view.putBoolean("SkeletonTrap", isTrapped());
/* 136 */     view.putInt("SkeletonTrapTime", this.trapTime);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 141 */     super.readCustomData(view);
/* 142 */     setTrapped(view.getBoolean("SkeletonTrap", false));
/* 143 */     this.trapTime = view.getInt("SkeletonTrapTime", 0);
/*     */   }
/*     */ 
/*     */   
/*     */   protected float getBaseWaterMovementSpeedMultiplier() {
/* 148 */     return 0.96F;
/*     */   }
/*     */   
/*     */   public boolean isTrapped() {
/* 152 */     return this.trapped;
/*     */   }
/*     */   
/*     */   public void setTrapped(boolean trapped) {
/* 156 */     if (trapped == this.trapped)
/* 157 */       return;  this.trapped = trapped;
/* 158 */     if (trapped) {
/* 159 */       this.goalSelector.add(1, (Goal)this.trapTriggerGoal);
/*     */     } else {
/* 161 */       this.goalSelector.remove((Goal)this.trapTriggerGoal);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
/* 169 */     return (PassiveEntity)EntityType.SKELETON_HORSE.create((World)world, SpawnReason.BREEDING);
/*     */   }
/*     */ 
/*     */   
/*     */   public ActionResult interactMob(PlayerEntity player, Hand hand) {
/* 174 */     return (ActionResult)(!isTame() ? ActionResult.PASS : super.interactMob(player, hand));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\SkeletonHorseEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */