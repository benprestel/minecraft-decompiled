/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import java.util.EnumSet;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.goal.ActiveTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.GoToWalkTargetGoal;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.LookAroundGoal;
/*     */ import net.minecraft.entity.ai.goal.LookAtEntityGoal;
/*     */ import net.minecraft.entity.ai.goal.RevengeGoal;
/*     */ import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
/*     */ import net.minecraft.entity.ai.pathing.PathNodeType;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.entity.projectile.SmallFireballEntity;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.World;
/*     */ 
/*     */ 
/*     */ public class BlazeEntity
/*     */   extends HostileEntity
/*     */ {
/*     */   private float eyeOffset;
/*     */   private int eyeOffsetCooldown;
/*     */   private static final TrackedData<Byte> BLAZE_FLAGS = DataTracker.registerData(BlazeEntity.class, TrackedDataHandlerRegistry.BYTE);
/*     */   
/*     */   public BlazeEntity(EntityType<? extends BlazeEntity> entityType, World world) {
/*  40 */     super((EntityType)entityType, world); this.eyeOffset = 0.5F;
/*  41 */     setPathfindingPenalty(PathNodeType.WATER, -1.0F);
/*  42 */     setPathfindingPenalty(PathNodeType.LAVA, 8.0F);
/*  43 */     setPathfindingPenalty(PathNodeType.DANGER_FIRE, 0.0F);
/*  44 */     setPathfindingPenalty(PathNodeType.DAMAGE_FIRE, 0.0F);
/*  45 */     this.experiencePoints = 10;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initGoals() {
/*  50 */     this.goalSelector.add(4, new ShootFireballGoal(this));
/*  51 */     this.goalSelector.add(5, (Goal)new GoToWalkTargetGoal(this, 1.0D));
/*  52 */     this.goalSelector.add(7, (Goal)new WanderAroundFarGoal(this, 1.0D, 0.0F));
/*  53 */     this.goalSelector.add(8, (Goal)new LookAtEntityGoal(this, PlayerEntity.class, 8.0F));
/*  54 */     this.goalSelector.add(8, (Goal)new LookAroundGoal(this));
/*  55 */     this.targetSelector.add(1, (Goal)(new RevengeGoal(this, new Class[0])).setGroupRevenge(new Class[0]));
/*  56 */     this.targetSelector.add(2, (Goal)new ActiveTargetGoal(this, PlayerEntity.class, true));
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createBlazeAttributes() {
/*  60 */     return HostileEntity.createHostileAttributes()
/*  61 */       .add(EntityAttributes.ATTACK_DAMAGE, 6.0D)
/*  62 */       .add(EntityAttributes.MOVEMENT_SPEED, 0.23000000417232513D)
/*  63 */       .add(EntityAttributes.FOLLOW_RANGE, 48.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/*  68 */     super.initDataTracker(builder);
/*  69 */     builder.add(BLAZE_FLAGS, Byte.valueOf((byte)0));
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/*  74 */     return SoundEvents.ENTITY_BLAZE_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/*  79 */     return SoundEvents.ENTITY_BLAZE_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/*  84 */     return SoundEvents.ENTITY_BLAZE_DEATH;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getBrightnessAtEyes() {
/*  89 */     return 1.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/*  94 */     if (!isOnGround() && (getVelocity()).y < 0.0D) {
/*  95 */       setVelocity(getVelocity().multiply(1.0D, 0.6D, 1.0D));
/*     */     }
/*     */     
/*  98 */     if ((getWorld()).isClient) {
/*  99 */       if (this.random.nextInt(24) == 0 && !isSilent()) {
/* 100 */         getWorld().playSoundClient(getX() + 0.5D, getY() + 0.5D, getZ() + 0.5D, SoundEvents.ENTITY_BLAZE_BURN, getSoundCategory(), 1.0F + this.random.nextFloat(), this.random.nextFloat() * 0.7F + 0.3F, false);
/*     */       }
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
/* 113 */       for (int i = 0; i < 2; i++) {
/* 114 */         getWorld().addParticleClient((ParticleEffect)ParticleTypes.LARGE_SMOKE, getParticleX(0.5D), getRandomBodyY(), getParticleZ(0.5D), 0.0D, 0.0D, 0.0D);
/*     */       }
/*     */     } 
/*     */     
/* 118 */     super.tickMovement();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hurtByWater() {
/* 123 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void mobTick(ServerWorld world) {
/* 128 */     this.eyeOffsetCooldown--;
/* 129 */     if (this.eyeOffsetCooldown <= 0) {
/* 130 */       this.eyeOffsetCooldown = 100;
/* 131 */       this.eyeOffset = (float)this.random.nextTriangular(0.5D, 6.891D);
/*     */     } 
/*     */     
/* 134 */     LivingEntity livingEntity = getTarget();
/* 135 */     if (livingEntity != null && livingEntity.getEyeY() > getEyeY() + this.eyeOffset && canTarget(livingEntity)) {
/* 136 */       Vec3d vec3d = getVelocity();
/* 137 */       setVelocity(getVelocity().add(0.0D, (0.30000001192092896D - vec3d.y) * 0.30000001192092896D, 0.0D));
/* 138 */       this.velocityDirty = true;
/*     */     } 
/*     */     
/* 141 */     super.mobTick(world);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isOnFire() {
/* 146 */     return isFireActive();
/*     */   }
/*     */   
/*     */   private boolean isFireActive() {
/* 150 */     return ((((Byte)this.dataTracker.get(BLAZE_FLAGS)).byteValue() & 0x1) != 0);
/*     */   }
/*     */   
/*     */   void setFireActive(boolean fireActive) {
/* 154 */     byte b = ((Byte)this.dataTracker.get(BLAZE_FLAGS)).byteValue();
/* 155 */     if (fireActive) {
/* 156 */       b = (byte)(b | 0x1);
/*     */     } else {
/* 158 */       b = (byte)(b & 0xFFFFFFFE);
/*     */     } 
/*     */     
/* 161 */     this.dataTracker.set(BLAZE_FLAGS, Byte.valueOf(b));
/*     */   }
/*     */   
/*     */   private static class ShootFireballGoal extends Goal {
/*     */     private final BlazeEntity blaze;
/*     */     private int fireballsFired;
/*     */     private int fireballCooldown;
/*     */     private int targetNotVisibleTicks;
/*     */     
/*     */     public ShootFireballGoal(BlazeEntity blaze) {
/* 171 */       this.blaze = blaze;
/* 172 */       setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK));
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 177 */       LivingEntity livingEntity = this.blaze.getTarget();
/* 178 */       return (livingEntity != null && livingEntity.isAlive() && this.blaze.canTarget(livingEntity));
/*     */     }
/*     */ 
/*     */     
/*     */     public void start() {
/* 183 */       this.fireballsFired = 0;
/*     */     }
/*     */ 
/*     */     
/*     */     public void stop() {
/* 188 */       this.blaze.setFireActive(false);
/* 189 */       this.targetNotVisibleTicks = 0;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldRunEveryTick() {
/* 194 */       return true;
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 199 */       this.fireballCooldown--;
/* 200 */       LivingEntity livingEntity = this.blaze.getTarget();
/* 201 */       if (livingEntity == null)
/* 202 */         return;  boolean bl = this.blaze.getVisibilityCache().canSee((Entity)livingEntity);
/* 203 */       if (bl) {
/* 204 */         this.targetNotVisibleTicks = 0;
/*     */       } else {
/* 206 */         this.targetNotVisibleTicks++;
/*     */       } 
/*     */       
/* 209 */       double d = this.blaze.squaredDistanceTo((Entity)livingEntity);
/* 210 */       if (d < 4.0D) {
/* 211 */         if (!bl) {
/*     */           return;
/*     */         }
/*     */         
/* 215 */         if (this.fireballCooldown <= 0) {
/* 216 */           this.fireballCooldown = 20;
/* 217 */           this.blaze.tryAttack(getServerWorld((Entity)this.blaze), (Entity)livingEntity);
/*     */         } 
/*     */         
/* 220 */         this.blaze.getMoveControl().moveTo(livingEntity.getX(), livingEntity.getY(), livingEntity.getZ(), 1.0D);
/* 221 */       } else if (d < getFollowRange() * getFollowRange() && bl) {
/* 222 */         double e = livingEntity.getX() - this.blaze.getX();
/* 223 */         double f = livingEntity.getBodyY(0.5D) - this.blaze.getBodyY(0.5D);
/* 224 */         double g = livingEntity.getZ() - this.blaze.getZ();
/* 225 */         if (this.fireballCooldown <= 0) {
/* 226 */           this.fireballsFired++;
/* 227 */           if (this.fireballsFired == 1) {
/* 228 */             this.fireballCooldown = 60;
/* 229 */             this.blaze.setFireActive(true);
/* 230 */           } else if (this.fireballsFired <= 4) {
/* 231 */             this.fireballCooldown = 6;
/*     */           } else {
/* 233 */             this.fireballCooldown = 100;
/* 234 */             this.fireballsFired = 0;
/* 235 */             this.blaze.setFireActive(false);
/*     */           } 
/*     */           
/* 238 */           if (this.fireballsFired > 1) {
/* 239 */             double h = Math.sqrt(Math.sqrt(d)) * 0.5D;
/* 240 */             if (!this.blaze.isSilent()) {
/* 241 */               this.blaze.getWorld().syncWorldEvent(null, 1018, this.blaze.getBlockPos(), 0);
/*     */             }
/*     */             
/* 244 */             for (int i = 0; i < 1; i++) {
/* 245 */               Vec3d vec3d = new Vec3d(this.blaze.getRandom().nextTriangular(e, 2.297D * h), f, this.blaze.getRandom().nextTriangular(g, 2.297D * h));
/* 246 */               SmallFireballEntity smallFireballEntity = new SmallFireballEntity(this.blaze.getWorld(), this.blaze, vec3d.normalize());
/* 247 */               smallFireballEntity.setPosition(smallFireballEntity.getX(), this.blaze.getBodyY(0.5D) + 0.5D, smallFireballEntity.getZ());
/* 248 */               this.blaze.getWorld().spawnEntity((Entity)smallFireballEntity);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */         
/* 253 */         this.blaze.getLookControl().lookAt((Entity)livingEntity, 10.0F, 10.0F);
/* 254 */       } else if (this.targetNotVisibleTicks < 5) {
/* 255 */         this.blaze.getMoveControl().moveTo(livingEntity.getX(), livingEntity.getY(), livingEntity.getZ(), 1.0D);
/*     */       } 
/*     */       
/* 258 */       super.tick();
/*     */     }
/*     */ 
/*     */     
/*     */     private double getFollowRange() {
/* 263 */       return this.blaze.getAttributeValue(EntityAttributes.FOLLOW_RANGE);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\BlazeEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */