/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import java.util.Objects;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityData;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.MovementType;
/*     */ import net.minecraft.entity.SpawnReason;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.tag.FluidTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.LocalDifficulty;
/*     */ import net.minecraft.world.ServerWorldAccess;
/*     */ import net.minecraft.world.World;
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
/*     */ public class SquidEntity
/*     */   extends WaterAnimalEntity
/*     */ {
/*     */   public float tiltAngle;
/*     */   public float lastTiltAngle;
/*     */   public float rollAngle;
/*     */   public float lastRollAngle;
/*     */   public float thrustTimer;
/*     */   public float lastThrustTimer;
/*     */   public float tentacleAngle;
/*     */   public float lastTentacleAngle;
/*     */   private float swimVelocityScale;
/*     */   private float thrustTimerSpeed;
/*     */   private float turningSpeed;
/*     */   Vec3d swimVec;
/*     */   
/*     */   public SquidEntity(EntityType<? extends SquidEntity> entityType, World world) {
/*  59 */     super((EntityType)entityType, world); this.swimVec = Vec3d.ZERO;
/*  60 */     this.random.setSeed(getId());
/*  61 */     this.thrustTimerSpeed = 1.0F / (this.random.nextFloat() + 1.0F) * 0.2F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initGoals() {
/*  66 */     this.goalSelector.add(0, new SwimGoal(this));
/*  67 */     this.goalSelector.add(1, new EscapeAttackerGoal(this));
/*     */   }
/*     */   
/*     */   public static DefaultAttributeContainer.Builder createSquidAttributes() {
/*  71 */     return MobEntity.createMobAttributes().add(EntityAttributes.MAX_HEALTH, 10.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getAmbientSound() {
/*  76 */     return SoundEvents.ENTITY_SQUID_AMBIENT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getHurtSound(DamageSource source) {
/*  81 */     return SoundEvents.ENTITY_SQUID_HURT;
/*     */   }
/*     */ 
/*     */   
/*     */   protected SoundEvent getDeathSound() {
/*  86 */     return SoundEvents.ENTITY_SQUID_DEATH;
/*     */   }
/*     */   
/*     */   protected SoundEvent getSquirtSound() {
/*  90 */     return SoundEvents.ENTITY_SQUID_SQUIRT;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canBeLeashed() {
/*  95 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected float getSoundVolume() {
/* 100 */     return 0.4F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Entity.MoveEffect getMoveEffect() {
/* 105 */     return Entity.MoveEffect.EVENTS;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
/* 111 */     return (PassiveEntity)EntityType.SQUID.create((World)world, SpawnReason.BREEDING);
/*     */   }
/*     */ 
/*     */   
/*     */   protected double getGravity() {
/* 116 */     return 0.08D;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tickMovement() {
/* 121 */     super.tickMovement();
/* 122 */     this.lastTiltAngle = this.tiltAngle;
/* 123 */     this.lastRollAngle = this.rollAngle;
/* 124 */     this.lastThrustTimer = this.thrustTimer;
/* 125 */     this.lastTentacleAngle = this.tentacleAngle;
/* 126 */     this.thrustTimer += this.thrustTimerSpeed;
/* 127 */     if (this.thrustTimer > 6.283185307179586D) {
/* 128 */       if ((getWorld()).isClient) {
/* 129 */         this.thrustTimer = 6.2831855F;
/*     */       } else {
/* 131 */         this.thrustTimer -= 6.2831855F;
/* 132 */         if (this.random.nextInt(10) == 0) {
/* 133 */           this.thrustTimerSpeed = 1.0F / (this.random.nextFloat() + 1.0F) * 0.2F;
/*     */         }
/*     */         
/* 136 */         getWorld().sendEntityStatus((Entity)this, (byte)19);
/*     */       } 
/*     */     }
/*     */     
/* 140 */     if (isTouchingWater()) {
/* 141 */       if (this.thrustTimer < 3.1415927F) {
/* 142 */         float f = this.thrustTimer / 3.1415927F;
/* 143 */         this.tentacleAngle = MathHelper.sin(f * f * 3.1415927F) * 3.1415927F * 0.25F;
/* 144 */         if (f > 0.75D) {
/* 145 */           if (isLogicalSideForUpdatingMovement()) {
/* 146 */             setVelocity(this.swimVec);
/*     */           }
/*     */           
/* 149 */           this.turningSpeed = 1.0F;
/*     */         } else {
/* 151 */           this.turningSpeed *= 0.8F;
/*     */         } 
/*     */       } else {
/* 154 */         this.tentacleAngle = 0.0F;
/* 155 */         if (isLogicalSideForUpdatingMovement()) {
/* 156 */           setVelocity(getVelocity().multiply(0.9D));
/*     */         }
/*     */         
/* 159 */         this.turningSpeed *= 0.99F;
/*     */       } 
/*     */       
/* 162 */       Vec3d vec3d = getVelocity();
/* 163 */       double d = vec3d.horizontalLength();
/* 164 */       this.bodyYaw += (-((float)MathHelper.atan2(vec3d.x, vec3d.z)) * 57.295776F - this.bodyYaw) * 0.1F;
/* 165 */       setYaw(this.bodyYaw);
/* 166 */       this.rollAngle += 3.1415927F * this.turningSpeed * 1.5F;
/* 167 */       this.tiltAngle += (-((float)MathHelper.atan2(d, vec3d.y)) * 57.295776F - this.tiltAngle) * 0.1F;
/*     */     } else {
/* 169 */       this.tentacleAngle = MathHelper.abs(MathHelper.sin(this.thrustTimer)) * 3.1415927F * 0.25F;
/* 170 */       if (!(getWorld()).isClient) {
/* 171 */         double e = (getVelocity()).y;
/* 172 */         if (hasStatusEffect(StatusEffects.LEVITATION)) {
/* 173 */           e = 0.05D * (getStatusEffect(StatusEffects.LEVITATION).getAmplifier() + 1);
/*     */         } else {
/* 175 */           e -= getFinalGravity();
/*     */         } 
/*     */         
/* 178 */         setVelocity(0.0D, e * 0.9800000190734863D, 0.0D);
/*     */       } 
/*     */       
/* 181 */       this.tiltAngle += (-90.0F - this.tiltAngle) * 0.02F;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 187 */     if (super.damage(world, source, amount) && getAttacker() != null) {
/* 188 */       squirt();
/* 189 */       return true;
/*     */     } 
/* 191 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private Vec3d applyBodyRotations(Vec3d shootVector) {
/* 196 */     vec3d = shootVector.rotateX(this.lastTiltAngle * 0.017453292F);
/* 197 */     return vec3d.rotateY(-this.lastBodyYaw * 0.017453292F);
/*     */   }
/*     */   
/*     */   private void squirt() {
/* 201 */     playSound(getSquirtSound());
/* 202 */     Vec3d vec3d = applyBodyRotations(new Vec3d(0.0D, -1.0D, 0.0D)).add(getX(), getY(), getZ());
/*     */     
/* 204 */     for (int i = 0; i < 30; i++) {
/* 205 */       Vec3d vec3d2 = applyBodyRotations(new Vec3d(this.random.nextFloat() * 0.6D - 0.3D, -1.0D, this.random.nextFloat() * 0.6D - 0.3D));
/* 206 */       float f = isBaby() ? 0.1F : 0.3F;
/* 207 */       Vec3d vec3d3 = vec3d2.multiply((f + this.random.nextFloat() * 2.0F));
/* 208 */       ((ServerWorld)getWorld()).spawnParticles(getInkParticle(), vec3d.x, vec3d.y + 0.5D, vec3d.z, 0, vec3d3.x, vec3d3.y, vec3d3.z, 0.10000000149011612D);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected ParticleEffect getInkParticle() {
/* 213 */     return (ParticleEffect)ParticleTypes.SQUID_INK;
/*     */   }
/*     */ 
/*     */   
/*     */   public void travel(Vec3d movementInput) {
/* 218 */     move(MovementType.SELF, getVelocity());
/*     */   }
/*     */ 
/*     */   
/*     */   public void handleStatus(byte status) {
/* 223 */     if (status == 19) {
/* 224 */       this.thrustTimer = 0.0F;
/*     */     } else {
/* 226 */       super.handleStatus(status);
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean hasSwimmingVector() {
/* 231 */     return (this.swimVec.lengthSquared() > 9.999999747378752E-6D);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 237 */     EntityData entityData2 = Objects.<EntityData>requireNonNullElseGet(entityData, () -> new PassiveEntity.PassiveData(0.05F));
/* 238 */     return super.initialize(world, difficulty, spawnReason, entityData2);
/*     */   }
/*     */   
/*     */   private class EscapeAttackerGoal extends Goal { private static final float field_30375 = 3.0F;
/*     */     private static final float field_30376 = 5.0F;
/*     */     private static final float field_30377 = 10.0F;
/*     */     private int timer;
/*     */     
/*     */     EscapeAttackerGoal(SquidEntity squidEntity) {}
/*     */     
/*     */     public boolean canStart() {
/* 249 */       LivingEntity livingEntity = this.field_6914.getAttacker();
/* 250 */       return (this.field_6914.isTouchingWater() && livingEntity != null) ? ((this.field_6914.squaredDistanceTo((Entity)livingEntity) < 100.0D)) : false;
/*     */     }
/*     */ 
/*     */     
/*     */     public void start() {
/* 255 */       this.timer = 0;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean shouldRunEveryTick() {
/* 260 */       return true;
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 265 */       this.timer++;
/* 266 */       LivingEntity livingEntity = this.field_6914.getAttacker();
/* 267 */       if (livingEntity == null)
/*     */         return; 
/* 269 */       Vec3d vec3d = new Vec3d(this.field_6914.getX() - livingEntity.getX(), this.field_6914.getY() - livingEntity.getY(), this.field_6914.getZ() - livingEntity.getZ());
/*     */       
/* 271 */       BlockState blockState = this.field_6914.getWorld().getBlockState(BlockPos.ofFloored(this.field_6914.getX() + vec3d.x, this.field_6914.getY() + vec3d.y, this.field_6914.getZ() + vec3d.z));
/*     */       
/* 273 */       FluidState fluidState = this.field_6914.getWorld().getFluidState(BlockPos.ofFloored(this.field_6914.getX() + vec3d.x, this.field_6914.getY() + vec3d.y, this.field_6914.getZ() + vec3d.z));
/*     */       
/* 275 */       if (fluidState.isIn(FluidTags.WATER) || blockState.isAir()) {
/* 276 */         double d = vec3d.length();
/* 277 */         if (d > 0.0D) {
/* 278 */           vec3d.normalize();
/* 279 */           double e = 3.0D;
/* 280 */           if (d > 5.0D) {
/* 281 */             e -= (d - 5.0D) / 5.0D;
/*     */           }
/*     */           
/* 284 */           if (e > 0.0D) {
/* 285 */             vec3d = vec3d.multiply(e);
/*     */           }
/*     */         } 
/*     */         
/* 289 */         if (blockState.isAir()) {
/* 290 */           vec3d = vec3d.subtract(0.0D, vec3d.y, 0.0D);
/*     */         }
/*     */         
/* 293 */         this.field_6914.swimVec = new Vec3d(vec3d.x / 20.0D, vec3d.y / 20.0D, vec3d.z / 20.0D);
/*     */       } 
/*     */       
/* 296 */       if (this.timer % 10 == 5) {
/* 297 */         this.field_6914.getWorld().addParticleClient((ParticleEffect)ParticleTypes.BUBBLE, this.field_6914.getX(), this.field_6914.getY(), this.field_6914.getZ(), 0.0D, 0.0D, 0.0D);
/*     */       }
/*     */     } }
/*     */ 
/*     */   
/*     */   private static class SwimGoal
/*     */     extends Goal
/*     */   {
/*     */     private final SquidEntity squid;
/*     */     
/*     */     public SwimGoal(SquidEntity squid) {
/* 308 */       this.squid = squid;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean canStart() {
/* 313 */       return true;
/*     */     }
/*     */ 
/*     */     
/*     */     public void tick() {
/* 318 */       int i = this.squid.getDespawnCounter();
/* 319 */       if (i > 100) {
/* 320 */         this.squid.swimVec = Vec3d.ZERO;
/* 321 */       } else if (this.squid.getRandom().nextInt(toGoalTicks(50)) == 0 || !SquidEntity.method_6668(this.squid) || !this.squid.hasSwimmingVector()) {
/* 322 */         float f = this.squid.getRandom().nextFloat() * 6.2831855F;
/* 323 */         this.squid.swimVec = new Vec3d((MathHelper.cos(f) * 0.2F), (-0.1F + this.squid.getRandom().nextFloat() * 0.2F), (MathHelper.sin(f) * 0.2F));
/*     */       } 
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\SquidEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */