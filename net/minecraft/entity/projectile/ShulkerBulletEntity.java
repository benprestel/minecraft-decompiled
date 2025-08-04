/*     */ package net.minecraft.entity.projectile;
/*     */ 
/*     */ import com.google.common.base.MoreObjects;
/*     */ import com.google.common.collect.Lists;
/*     */ import java.util.List;
/*     */ import net.minecraft.enchantment.EnchantmentHelper;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LazyEntityReference;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundCategory;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.Uuids;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.hit.EntityHitResult;
/*     */ import net.minecraft.util.hit.HitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.Difficulty;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.entity.EntityQueriable;
/*     */ import net.minecraft.world.entity.UniquelyIdentifiable;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class ShulkerBulletEntity extends ProjectileEntity {
/*     */   private static final double field_30666 = 0.15D;
/*     */   @Nullable
/*     */   private LazyEntityReference<Entity> target;
/*     */   @Nullable
/*     */   private Direction direction;
/*     */   
/*     */   public ShulkerBulletEntity(EntityType<? extends ShulkerBulletEntity> entityType, World world) {
/*  48 */     super((EntityType)entityType, world);
/*  49 */     this.noClip = true;
/*     */   }
/*     */   private int stepCount; private double targetX; private double targetY; private double targetZ;
/*     */   public ShulkerBulletEntity(World world, LivingEntity owner, Entity target, Direction.Axis axis) {
/*  53 */     this(EntityType.SHULKER_BULLET, world);
/*  54 */     setOwner((Entity)owner);
/*  55 */     Vec3d vec3d = owner.getBoundingBox().getCenter();
/*  56 */     refreshPositionAndAngles(vec3d.x, vec3d.y, vec3d.z, getYaw(), getPitch());
/*  57 */     this.target = new LazyEntityReference((UniquelyIdentifiable)target);
/*  58 */     this.direction = Direction.UP;
/*  59 */     changeTargetDirection(axis, target);
/*     */   }
/*     */ 
/*     */   
/*     */   public SoundCategory getSoundCategory() {
/*  64 */     return SoundCategory.HOSTILE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/*  69 */     super.writeCustomData(view);
/*  70 */     if (this.target != null) {
/*  71 */       view.put("Target", Uuids.INT_STREAM_CODEC, this.target.getUuid());
/*     */     }
/*     */     
/*  74 */     view.putNullable("Dir", Direction.INDEX_CODEC, this.direction);
/*  75 */     view.putInt("Steps", this.stepCount);
/*  76 */     view.putDouble("TXD", this.targetX);
/*  77 */     view.putDouble("TYD", this.targetY);
/*  78 */     view.putDouble("TZD", this.targetZ);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/*  83 */     super.readCustomData(view);
/*  84 */     this.stepCount = view.getInt("Steps", 0);
/*  85 */     this.targetX = view.getDouble("TXD", 0.0D);
/*  86 */     this.targetY = view.getDouble("TYD", 0.0D);
/*  87 */     this.targetZ = view.getDouble("TZD", 0.0D);
/*  88 */     this.direction = view.read("Dir", Direction.INDEX_CODEC).orElse(null);
/*  89 */     this.target = LazyEntityReference.fromData(view, "Target");
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {}
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   private Direction getDirection() {
/*  98 */     return this.direction;
/*     */   }
/*     */   
/*     */   private void setDirection(@Nullable Direction direction) {
/* 102 */     this.direction = direction;
/*     */   }
/*     */   private void changeTargetDirection(@Nullable Direction.Axis axis, @Nullable Entity target) {
/*     */     BlockPos blockPos;
/* 106 */     double d = 0.5D;
/*     */     
/* 108 */     if (target == null) {
/* 109 */       blockPos = getBlockPos().down();
/*     */     } else {
/* 111 */       d = target.getHeight() * 0.5D;
/* 112 */       blockPos = BlockPos.ofFloored(target.getX(), target.getY() + d, target.getZ());
/*     */     } 
/*     */     
/* 115 */     double e = blockPos.getX() + 0.5D;
/* 116 */     double f = blockPos.getY() + d;
/* 117 */     double g = blockPos.getZ() + 0.5D;
/* 118 */     Direction direction = null;
/* 119 */     if (!blockPos.isWithinDistance((Position)getPos(), 2.0D)) {
/* 120 */       BlockPos blockPos2 = getBlockPos();
/* 121 */       List<Direction> list = Lists.newArrayList();
/* 122 */       if (axis != Direction.Axis.X) {
/* 123 */         if (blockPos2.getX() < blockPos.getX() && getWorld().isAir(blockPos2.east())) {
/* 124 */           list.add(Direction.EAST);
/* 125 */         } else if (blockPos2.getX() > blockPos.getX() && getWorld().isAir(blockPos2.west())) {
/* 126 */           list.add(Direction.WEST);
/*     */         } 
/*     */       }
/*     */       
/* 130 */       if (axis != Direction.Axis.Y) {
/* 131 */         if (blockPos2.getY() < blockPos.getY() && getWorld().isAir(blockPos2.up())) {
/* 132 */           list.add(Direction.UP);
/* 133 */         } else if (blockPos2.getY() > blockPos.getY() && getWorld().isAir(blockPos2.down())) {
/* 134 */           list.add(Direction.DOWN);
/*     */         } 
/*     */       }
/*     */       
/* 138 */       if (axis != Direction.Axis.Z) {
/* 139 */         if (blockPos2.getZ() < blockPos.getZ() && getWorld().isAir(blockPos2.south())) {
/* 140 */           list.add(Direction.SOUTH);
/* 141 */         } else if (blockPos2.getZ() > blockPos.getZ() && getWorld().isAir(blockPos2.north())) {
/* 142 */           list.add(Direction.NORTH);
/*     */         } 
/*     */       }
/*     */       
/* 146 */       direction = Direction.random(this.random);
/* 147 */       if (list.isEmpty()) {
/* 148 */         for (int i = 5; !getWorld().isAir(blockPos2.offset(direction)) && i > 0; i--) {
/* 149 */           direction = Direction.random(this.random);
/*     */         }
/*     */       } else {
/* 152 */         direction = list.get(this.random.nextInt(list.size()));
/*     */       } 
/*     */       
/* 155 */       e = getX() + direction.getOffsetX();
/* 156 */       f = getY() + direction.getOffsetY();
/* 157 */       g = getZ() + direction.getOffsetZ();
/*     */     } 
/*     */     
/* 160 */     setDirection(direction);
/* 161 */     double h = e - getX();
/* 162 */     double j = f - getY();
/* 163 */     double k = g - getZ();
/* 164 */     double l = Math.sqrt(h * h + j * j + k * k);
/* 165 */     if (l == 0.0D) {
/* 166 */       this.targetX = 0.0D;
/* 167 */       this.targetY = 0.0D;
/* 168 */       this.targetZ = 0.0D;
/*     */     } else {
/* 170 */       this.targetX = h / l * 0.15D;
/* 171 */       this.targetY = j / l * 0.15D;
/* 172 */       this.targetZ = k / l * 0.15D;
/*     */     } 
/*     */     
/* 175 */     this.velocityDirty = true;
/* 176 */     this.stepCount = 10 + this.random.nextInt(5) * 10;
/*     */   }
/*     */ 
/*     */   
/*     */   public void checkDespawn() {
/* 181 */     if (getWorld().getDifficulty() == Difficulty.PEACEFUL) {
/* 182 */       discard();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected double getGravity() {
/* 188 */     return 0.04D;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 193 */     super.tick();
/* 194 */     Entity entity = !getWorld().isClient() ? (Entity)LazyEntityReference.resolve(this.target, (EntityQueriable)getWorld(), Entity.class) : null;
/* 195 */     HitResult hitResult = null;
/* 196 */     if (!(getWorld()).isClient) {
/* 197 */       if (entity == null) {
/* 198 */         this.target = null;
/*     */       }
/*     */       
/* 201 */       if (entity != null && entity.isAlive() && (!(entity instanceof net.minecraft.entity.player.PlayerEntity) || !entity.isSpectator())) {
/*     */ 
/*     */         
/* 204 */         this.targetX = MathHelper.clamp(this.targetX * 1.025D, -1.0D, 1.0D);
/* 205 */         this.targetY = MathHelper.clamp(this.targetY * 1.025D, -1.0D, 1.0D);
/* 206 */         this.targetZ = MathHelper.clamp(this.targetZ * 1.025D, -1.0D, 1.0D);
/* 207 */         Vec3d vec3d1 = getVelocity();
/* 208 */         setVelocity(vec3d1.add((this.targetX - vec3d1.x) * 0.2D, (this.targetY - vec3d1.y) * 0.2D, (this.targetZ - vec3d1.z) * 0.2D));
/*     */       } else {
/*     */         applyGravity();
/* 211 */       }  hitResult = ProjectileUtil.getCollision(this, this::canHit);
/*     */     } 
/*     */     
/* 214 */     Vec3d vec3d = getVelocity();
/* 215 */     setPosition(getPos().add(vec3d));
/* 216 */     tickBlockCollision();
/* 217 */     if (this.portalManager != null && this.portalManager.isInPortal()) {
/* 218 */       tickPortalTeleportation();
/*     */     }
/*     */     
/* 221 */     if (hitResult != null && isAlive() && hitResult.getType() != HitResult.Type.MISS) {
/* 222 */       hitOrDeflect(hitResult);
/*     */     }
/*     */     
/* 225 */     ProjectileUtil.setRotationFromVelocity(this, 0.5F);
/* 226 */     if ((getWorld()).isClient) {
/* 227 */       getWorld().addParticleClient((ParticleEffect)ParticleTypes.END_ROD, getX() - vec3d.x, getY() - vec3d.y + 0.15D, getZ() - vec3d.z, 0.0D, 0.0D, 0.0D);
/* 228 */     } else if (entity != null) {
/* 229 */       if (this.stepCount > 0) {
/* 230 */         this.stepCount--;
/* 231 */         if (this.stepCount == 0) {
/* 232 */           changeTargetDirection((this.direction == null) ? null : this.direction.getAxis(), entity);
/*     */         }
/*     */       } 
/*     */       
/* 236 */       if (this.direction != null) {
/* 237 */         BlockPos blockPos = getBlockPos();
/* 238 */         Direction.Axis axis = this.direction.getAxis();
/* 239 */         if (getWorld().isTopSolid(blockPos.offset(this.direction), this)) {
/* 240 */           changeTargetDirection(axis, entity);
/*     */         } else {
/* 242 */           BlockPos blockPos2 = entity.getBlockPos();
/* 243 */           if ((axis == Direction.Axis.X && blockPos.getX() == blockPos2.getX()) || (axis == Direction.Axis.Z && blockPos
/* 244 */             .getZ() == blockPos2.getZ()) || (axis == Direction.Axis.Y && blockPos
/* 245 */             .getY() == blockPos2.getY())) {
/* 246 */             changeTargetDirection(axis, entity);
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean shouldTickBlockCollision() {
/* 255 */     return !isRemoved();
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canHit(Entity entity) {
/* 260 */     return (super.canHit(entity) && !entity.noClip);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isOnFire() {
/* 265 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldRender(double distance) {
/* 270 */     return (distance < 16384.0D);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getBrightnessAtEyes() {
/* 275 */     return 1.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onEntityHit(EntityHitResult entityHitResult) {
/* 280 */     super.onEntityHit(entityHitResult);
/* 281 */     Entity entity = entityHitResult.getEntity();
/* 282 */     Entity entity2 = getOwner();
/* 283 */     LivingEntity livingEntity = (entity2 instanceof LivingEntity) ? (LivingEntity)entity2 : null;
/* 284 */     DamageSource damageSource = getDamageSources().mobProjectile(this, livingEntity);
/* 285 */     boolean bl = entity.sidedDamage(damageSource, 4.0F);
/* 286 */     if (bl) {
/* 287 */       World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 288 */         EnchantmentHelper.onTargetDamaged(serverWorld, entity, damageSource); }
/*     */ 
/*     */       
/* 291 */       if (entity instanceof LivingEntity) { LivingEntity livingEntity2 = (LivingEntity)entity;
/* 292 */         livingEntity2.addStatusEffect(new StatusEffectInstance(StatusEffects.LEVITATION, 200), (Entity)MoreObjects.firstNonNull(entity2, this)); }
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onBlockHit(BlockHitResult blockHitResult) {
/* 299 */     super.onBlockHit(blockHitResult);
/* 300 */     ((ServerWorld)getWorld()).spawnParticles((ParticleEffect)ParticleTypes.EXPLOSION, getX(), getY(), getZ(), 2, 0.2D, 0.2D, 0.2D, 0.0D);
/* 301 */     playSound(SoundEvents.ENTITY_SHULKER_BULLET_HIT, 1.0F, 1.0F);
/*     */   }
/*     */   
/*     */   private void destroy() {
/* 305 */     discard();
/* 306 */     getWorld().emitGameEvent((RegistryEntry)GameEvent.ENTITY_DAMAGE, getPos(), GameEvent.Emitter.of(this));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onCollision(HitResult hitResult) {
/* 311 */     super.onCollision(hitResult);
/* 312 */     destroy();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canHit() {
/* 317 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean clientDamage(DamageSource source) {
/* 322 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 327 */     playSound(SoundEvents.ENTITY_SHULKER_BULLET_HURT, 1.0F, 1.0F);
/* 328 */     world.spawnParticles((ParticleEffect)ParticleTypes.CRIT, getX(), getY(), getZ(), 15, 0.2D, 0.2D, 0.2D, 0.0D);
/* 329 */     destroy();
/* 330 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onSpawnPacket(EntitySpawnS2CPacket packet) {
/* 335 */     super.onSpawnPacket(packet);
/* 336 */     double d = packet.getVelocityX();
/* 337 */     double e = packet.getVelocityY();
/* 338 */     double f = packet.getVelocityZ();
/* 339 */     setVelocity(d, e, f);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\projectile\ShulkerBulletEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */