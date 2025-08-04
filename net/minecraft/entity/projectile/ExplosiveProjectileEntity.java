/*     */ package net.minecraft.entity.projectile;
/*     */ 
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.hit.HitResult;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.RaycastContext;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class ExplosiveProjectileEntity extends ProjectileEntity {
/*     */   public static final double DEFAULT_ACCELERATION_POWER = 0.1D;
/*     */   public static final double field_51892 = 0.5D;
/*     */   public double accelerationPower;
/*     */   
/*     */   protected ExplosiveProjectileEntity(EntityType<? extends ExplosiveProjectileEntity> entityType, World world) {
/*  25 */     super((EntityType)entityType, world); this.accelerationPower = 0.1D;
/*     */   }
/*     */   
/*     */   protected ExplosiveProjectileEntity(EntityType<? extends ExplosiveProjectileEntity> type, double x, double y, double z, World world) {
/*  29 */     this(type, world);
/*  30 */     setPosition(x, y, z);
/*     */   }
/*     */   
/*     */   public ExplosiveProjectileEntity(EntityType<? extends ExplosiveProjectileEntity> type, double x, double y, double z, Vec3d velocity, World world) {
/*  34 */     this(type, world);
/*  35 */     refreshPositionAndAngles(x, y, z, getYaw(), getPitch());
/*  36 */     refreshPosition();
/*  37 */     setVelocityWithAcceleration(velocity, this.accelerationPower);
/*     */   }
/*     */   
/*     */   public ExplosiveProjectileEntity(EntityType<? extends ExplosiveProjectileEntity> type, LivingEntity owner, Vec3d velocity, World world) {
/*  41 */     this(type, owner.getX(), owner.getY(), owner.getZ(), velocity, world);
/*  42 */     setOwner((Entity)owner);
/*  43 */     setRotation(owner.getYaw(), owner.getPitch());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {}
/*     */ 
/*     */   
/*     */   public boolean shouldRender(double distance) {
/*  52 */     double d = getBoundingBox().getAverageSideLength() * 4.0D;
/*  53 */     if (Double.isNaN(d)) {
/*  54 */       d = 4.0D;
/*     */     }
/*     */     
/*  57 */     d *= 64.0D;
/*  58 */     return (distance < d * d);
/*     */   }
/*     */   
/*     */   protected RaycastContext.ShapeType getRaycastShapeType() {
/*  62 */     return RaycastContext.ShapeType.COLLIDER;
/*     */   }
/*     */   
/*     */   public void tick() {
/*     */     Vec3d vec3d;
/*  67 */     Entity entity = getOwner();
/*  68 */     applyDrag();
/*  69 */     if (!(getWorld()).isClient && ((entity != null && entity.isRemoved()) || !getWorld().isChunkLoaded(getBlockPos()))) {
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
/*  92 */       discard(); return;
/*     */     }  HitResult hitResult = ProjectileUtil.getCollision(this, this::canHit, getRaycastShapeType()); if (hitResult.getType() != HitResult.Type.MISS) { vec3d = hitResult.getPos(); }
/*     */     else { vec3d = getPos().add(getVelocity()); }
/*     */      ProjectileUtil.setRotationFromVelocity(this, 0.2F); setPosition(vec3d); tickBlockCollision(); super.tick(); if (isBurning())
/*     */       setOnFireFor(1.0F);  if (hitResult.getType() != HitResult.Type.MISS && isAlive())
/*  97 */       hitOrDeflect(hitResult);  addParticles(); } private void applyDrag() { float g; Vec3d vec3d = getVelocity();
/*  98 */     Vec3d vec3d2 = getPos();
/*     */     
/* 100 */     if (isTouchingWater()) {
/* 101 */       for (int i = 0; i < 4; i++) {
/* 102 */         float f = 0.25F;
/* 103 */         getWorld().addParticleClient((ParticleEffect)ParticleTypes.BUBBLE, vec3d2.x - vec3d.x * 0.25D, vec3d2.y - vec3d.y * 0.25D, vec3d2.z - vec3d.z * 0.25D, vec3d.x, vec3d.y, vec3d.z);
/*     */       } 
/*     */ 
/*     */       
/* 107 */       g = getDragInWater();
/*     */     } else {
/* 109 */       g = getDrag();
/*     */     } 
/*     */     
/* 112 */     setVelocity(vec3d.add(vec3d.normalize().multiply(this.accelerationPower)).multiply(g)); }
/*     */ 
/*     */   
/*     */   private void addParticles() {
/* 116 */     ParticleEffect particleEffect = getParticleType();
/* 117 */     Vec3d vec3d = getPos();
/* 118 */     if (particleEffect != null) {
/* 119 */       getWorld().addParticleClient(particleEffect, vec3d.x, vec3d.y + 0.5D, vec3d.z, 0.0D, 0.0D, 0.0D);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 125 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canHit(Entity entity) {
/* 130 */     return (super.canHit(entity) && !entity.noClip);
/*     */   }
/*     */   
/*     */   protected boolean isBurning() {
/* 134 */     return true;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   protected ParticleEffect getParticleType() {
/* 139 */     return (ParticleEffect)ParticleTypes.SMOKE;
/*     */   }
/*     */   
/*     */   protected float getDrag() {
/* 143 */     return 0.95F;
/*     */   }
/*     */   
/*     */   protected float getDragInWater() {
/* 147 */     return 0.8F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 152 */     super.writeCustomData(view);
/* 153 */     view.putDouble("acceleration_power", this.accelerationPower);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 158 */     super.readCustomData(view);
/* 159 */     this.accelerationPower = view.getDouble("acceleration_power", 0.1D);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getBrightnessAtEyes() {
/* 164 */     return 1.0F;
/*     */   }
/*     */   
/*     */   private void setVelocityWithAcceleration(Vec3d velocity, double accelerationPower) {
/* 168 */     setVelocity(velocity.normalize().multiply(accelerationPower));
/* 169 */     this.velocityDirty = true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onDeflected(@Nullable Entity deflector, boolean fromAttack) {
/* 174 */     super.onDeflected(deflector, fromAttack);
/* 175 */     if (fromAttack) {
/* 176 */       this.accelerationPower = 0.1D;
/*     */     } else {
/* 178 */       this.accelerationPower *= 0.5D;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\projectile\ExplosiveProjectileEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */