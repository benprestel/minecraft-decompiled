/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.LookAroundGoal;
/*     */ import net.minecraft.entity.ai.goal.LookAtEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.MeleeAttackGoal;
/*     */ import net.minecraft.entity.ai.goal.PowderSnowJumpGoal;
/*     */ import net.minecraft.entity.ai.goal.RevengeGoal;
/*     */ import net.minecraft.entity.ai.goal.SwimGoal;
/*     */ import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ 
/*     */ public class EndermiteEntity extends HostileEntity {
/*     */   private static final int DESPAWN_TIME = 2400;
/*     */   
/*     */   public EndermiteEntity(EntityType<? extends EndermiteEntity> entityType, World world) {
/*  35 */     super((EntityType)entityType, world); this.lifeTime = 0;
/*  36 */     this.experiencePoints = 3;
/*     */   }
/*     */   private static final int DEFAULT_LIFETIME = 0; private int lifeTime;
/*     */   
/*     */   protected void initGoals() {
/*  41 */     this.goalSelector.add(1, (Goal)new SwimGoal(this));
/*  42 */     this.goalSelector.add(1, (Goal)new PowderSnowJumpGoal(this, getWorld()));
/*  43 */     this.goalSelector.add(2, (Goal)new MeleeAttackGoal(this, 1.0D, false));
/*  44 */     this.goalSelector.add(3, (Goal)new WanderAroundFarGoal(this, 1.0D));
/*  45 */     this.goalSelector.add(7, (Goal)new LookAtEntityGoal(this, PlayerEntity.class, 8.0F));
/*  46 */     this.goalSelector.add(8, (Goal)new LookAroundGoal(this));
/*  47 */     this.targetSelector.add(1, (Goal)(new RevengeGoal(this, new Class[0])).setGroupRevenge(new Class[0]));
/*  48 */     this.targetSelector.add(2, (Goal)new ActiveTargetGoal(this, PlayerEntity.class, true));
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createEndermiteAttributes() {
/*  52 */     return HostileEntity.createHostileAttributes()
/*  53 */       .add(EntityAttributes.MAX_HEALTH, 8.0D)
/*  54 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.25D)
/*  55 */       .add(EntityAttributes.ATTACK_DAMAGE, 2.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected Entity.MoveEffect getMoveEffect() {
/*  60 */     return Entity.MoveEffect.EVENTS;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/*  65 */     return SoundEvents.ENTITY_ENDERMITE_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/*  70 */     return SoundEvents.ENTITY_ENDERMITE_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/*  75 */     return SoundEvents.ENTITY_ENDERMITE_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void playStepSound(BlockPos pos, BlockState state) {
/*  80 */     playSound(SoundEvents.ENTITY_ENDERMITE_STEP, 0.15F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/*  85 */     super.readCustomData(view);
/*  86 */     this.lifeTime = view.getInt("Lifetime", 0);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/*  91 */     super.writeCustomData(view);
/*  92 */     view.putInt("Lifetime", this.lifeTime);
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/*  97 */     this.bodyYaw = getYaw();
/*  98 */     super.tick();
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBodyYaw(float bodyYaw) {
/* 103 */     setYaw(bodyYaw);
/* 104 */     super.setBodyYaw(bodyYaw);
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/* 109 */     super.tickMovement();
/* 110 */     if ((getWorld()).isClient) {
/* 111 */       for (int i = 0; i < 2; i++) {
/* 112 */         getWorld().addParticleClient((ParticleEffect)ParticleTypes.PORTAL, getParticleX(0.5D), getRandomBodyY(), getParticleZ(0.5D), (this.random.nextDouble() - 0.5D) * 2.0D, -this.random.nextDouble(), (this.random.nextDouble() - 0.5D) * 2.0D);
/*     */ 
/*     */ 
/*     */       
/*     */       }
/*     */ 
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */ 
/*     */       
/* 124 */       if (!isPersistent()) {
/* 125 */         this.lifeTime++;
/*     */       }
/*     */       
/* 128 */       if (this.lifeTime >= 2400) {
/* 129 */         discard();
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean canSpawn(EntityType<EndermiteEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
/* 135 */     if (!canSpawnIgnoreLightLevel((EntityType)type, world, spawnReason, pos, random))
/* 136 */       return false; 
/* 137 */     if (SpawnReason.isAnySpawner(spawnReason)) {
/* 138 */       return true;
/*     */     }
/* 140 */     PlayerEntity playerEntity = world.getClosestPlayer(pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, 5.0D, true);
/* 141 */     return (playerEntity == null);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\EndermiteEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */