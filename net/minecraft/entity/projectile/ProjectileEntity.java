/*     */ package net.minecraft.entity.projectile;
/*     */ 
/*     */ import com.google.common.base.MoreObjects;
/*     */ import it.unimi.dsi.fastutil.doubles.DoubleDoubleImmutablePair;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Consumer;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.enchantment.EnchantmentHelper;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LazyEntityReference;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.Ownable;
/*     */ import net.minecraft.entity.ProjectileDeflection;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
/*     */ import net.minecraft.predicate.entity.EntityPredicates;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.tag.EntityTypeTags;
/*     */ import net.minecraft.server.network.EntityTrackerEntry;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.hit.EntityHitResult;
/*     */ import net.minecraft.util.hit.HitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.entity.EntityQueriable;
/*     */ import net.minecraft.world.entity.UniquelyIdentifiable;
/*     */ import net.minecraft.world.event.GameEvent;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class ProjectileEntity
/*     */   extends Entity implements Ownable {
/*     */   private static final boolean DEFAULT_LEFT_OWNER = false;
/*     */   private static final boolean DEFAULT_SHOT = false;
/*     */   @Nullable
/*     */   protected LazyEntityReference<Entity> owner;
/*     */   
/*     */   public ProjectileEntity(EntityType<? extends ProjectileEntity> entityType, World world) {
/*  50 */     super(entityType, world); this.leftOwner = false; this.shot = false;
/*     */   } private boolean leftOwner; private boolean shot; @Nullable
/*     */   private Entity lastDeflectedEntity;
/*     */   protected void setOwner(@Nullable LazyEntityReference<Entity> owner) {
/*  54 */     this.owner = owner;
/*     */   }
/*     */   
/*     */   public void setOwner(@Nullable Entity owner) {
/*  58 */     setOwner((owner != null) ? new LazyEntityReference((UniquelyIdentifiable)owner) : null);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Entity getOwner() {
/*  64 */     return (Entity)LazyEntityReference.resolve(this.owner, (EntityQueriable)getWorld(), Entity.class);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Entity getEffectCause() {
/*  73 */     return (Entity)MoreObjects.firstNonNull(getOwner(), this);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/*  78 */     LazyEntityReference.writeData(this.owner, view, "Owner");
/*  79 */     if (this.leftOwner) {
/*  80 */       view.putBoolean("LeftOwner", true);
/*     */     }
/*     */     
/*  83 */     view.putBoolean("HasBeenShot", this.shot);
/*     */   }
/*     */   
/*     */   protected boolean isOwner(Entity entity) {
/*  87 */     return (this.owner != null && this.owner.uuidEquals((UniquelyIdentifiable)entity));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/*  92 */     setOwner(LazyEntityReference.fromData(view, "Owner"));
/*  93 */     this.leftOwner = view.getBoolean("LeftOwner", false);
/*  94 */     this.shot = view.getBoolean("HasBeenShot", false);
/*     */   }
/*     */ 
/*     */   
/*     */   public void copyFrom(Entity original) {
/*  99 */     super.copyFrom(original);
/* 100 */     if (original instanceof ProjectileEntity) { ProjectileEntity projectileEntity = (ProjectileEntity)original;
/* 101 */       this.owner = projectileEntity.owner; }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 107 */     if (!this.shot) {
/* 108 */       emitGameEvent((RegistryEntry)GameEvent.PROJECTILE_SHOOT, getOwner());
/* 109 */       this.shot = true;
/*     */     } 
/*     */     
/* 112 */     if (!this.leftOwner) {
/* 113 */       this.leftOwner = shouldLeaveOwner();
/*     */     }
/*     */     
/* 116 */     super.tick();
/*     */   }
/*     */   
/*     */   private boolean shouldLeaveOwner() {
/* 120 */     Entity entity = getOwner();
/* 121 */     if (entity != null) {
/* 122 */       Box box = getBoundingBox().stretch(getVelocity()).expand(1.0D);
/* 123 */       return entity.getRootVehicle().streamSelfAndPassengers().filter(EntityPredicates.CAN_HIT).noneMatch(entity -> box.intersects(entity.getBoundingBox()));
/*     */     } 
/* 125 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public Vec3d calculateVelocity(double x, double y, double z, float power, float uncertainty) {
/* 130 */     return (new Vec3d(x, y, z)).normalize().add(this.random
/*     */ 
/*     */         
/* 133 */         .nextTriangular(0.0D, 0.0172275D * uncertainty), this.random
/* 134 */         .nextTriangular(0.0D, 0.0172275D * uncertainty), this.random
/* 135 */         .nextTriangular(0.0D, 0.0172275D * uncertainty))
/*     */       
/* 137 */       .multiply(power);
/*     */   }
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
/*     */   public void setVelocity(double x, double y, double z, float power, float uncertainty) {
/* 158 */     Vec3d vec3d = calculateVelocity(x, y, z, power, uncertainty);
/* 159 */     setVelocity(vec3d);
/* 160 */     this.velocityDirty = true;
/* 161 */     double d = vec3d.horizontalLength();
/* 162 */     setYaw((float)(MathHelper.atan2(vec3d.x, vec3d.z) * 57.2957763671875D));
/* 163 */     setPitch((float)(MathHelper.atan2(vec3d.y, d) * 57.2957763671875D));
/* 164 */     this.lastYaw = getYaw();
/* 165 */     this.lastPitch = getPitch();
/*     */   }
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
/*     */   public void setVelocity(Entity shooter, float pitch, float yaw, float roll, float speed, float divergence) {
/* 182 */     float f = -MathHelper.sin(yaw * 0.017453292F) * MathHelper.cos(pitch * 0.017453292F);
/* 183 */     float g = -MathHelper.sin((pitch + roll) * 0.017453292F);
/* 184 */     float h = MathHelper.cos(yaw * 0.017453292F) * MathHelper.cos(pitch * 0.017453292F);
/* 185 */     setVelocity(f, g, h, speed, divergence);
/* 186 */     Vec3d vec3d = shooter.getMovement();
/* 187 */     setVelocity(getVelocity().add(vec3d.x, shooter.isOnGround() ? 0.0D : vec3d.y, vec3d.z));
/*     */   }
/*     */ 
/*     */   
/*     */   public void onBubbleColumnSurfaceCollision(boolean drag, BlockPos pos) {
/* 192 */     double d = drag ? -0.03D : 0.1D;
/* 193 */     setVelocity(getVelocity().add(0.0D, d, 0.0D));
/* 194 */     spawnBubbleColumnParticles(getWorld(), pos);
/*     */   }
/*     */ 
/*     */   
/*     */   public void onBubbleColumnCollision(boolean drag) {
/* 199 */     double d = drag ? -0.03D : 0.06D;
/* 200 */     setVelocity(getVelocity().add(0.0D, d, 0.0D));
/* 201 */     onLanding();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T extends ProjectileEntity> T spawnWithVelocity(ProjectileCreator<T> creator, ServerWorld world, ItemStack projectileStack, LivingEntity shooter, float roll, float power, float divergence) {
/* 211 */     return spawn(creator.create(world, shooter, projectileStack), world, projectileStack, entity -> entity.setVelocity((Entity)livingEntity, livingEntity.getPitch(), livingEntity.getYaw(), f, g, h));
/*     */   }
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
/*     */   public static <T extends ProjectileEntity> T spawnWithVelocity(ProjectileCreator<T> creator, ServerWorld world, ItemStack projectileStack, LivingEntity shooter, double velocityX, double velocityY, double velocityZ, float power, float divergence) {
/* 227 */     return spawn(creator.create(world, shooter, projectileStack), world, projectileStack, entity -> entity.setVelocity(d, e, f, g, h));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T extends ProjectileEntity> T spawnWithVelocity(T projectile, ServerWorld world, ItemStack projectileStack, double velocityX, double velocityY, double velocityZ, float power, float divergence) {
/* 234 */     return spawn(projectile, world, projectileStack, entity -> projectileEntity.setVelocity(d, e, f, g, h));
/*     */   }
/*     */   
/*     */   public static <T extends ProjectileEntity> T spawn(T projectile, ServerWorld world, ItemStack projectileStack) {
/* 238 */     return spawn(projectile, world, projectileStack, entity -> {
/*     */         
/*     */         });
/*     */   } public static <T extends ProjectileEntity> T spawn(T projectile, ServerWorld world, ItemStack projectileStack, Consumer<T> beforeSpawn) {
/* 242 */     beforeSpawn.accept(projectile);
/* 243 */     world.spawnEntity((Entity)projectile);
/* 244 */     projectile.triggerProjectileSpawned(world, projectileStack);
/* 245 */     return projectile;
/*     */   }
/*     */   
/*     */   public void triggerProjectileSpawned(ServerWorld world, ItemStack projectileStack) {
/* 249 */     EnchantmentHelper.onProjectileSpawned(world, projectileStack, this, item -> { 
/* 250 */         }); ProjectileEntity projectileEntity = this; if (projectileEntity instanceof PersistentProjectileEntity) { PersistentProjectileEntity persistentProjectileEntity = (PersistentProjectileEntity)projectileEntity;
/* 251 */       ItemStack itemStack = persistentProjectileEntity.getWeaponStack();
/* 252 */       if (itemStack != null && !itemStack.isEmpty() && !projectileStack.getItem().equals(itemStack.getItem())) {
/* 253 */         Objects.requireNonNull(persistentProjectileEntity); EnchantmentHelper.onProjectileSpawned(world, itemStack, this, persistentProjectileEntity::onBroken);
/*     */       }  }
/*     */   
/*     */   }
/*     */   
/*     */   protected ProjectileDeflection hitOrDeflect(HitResult hitResult) {
/* 259 */     if (hitResult.getType() == HitResult.Type.ENTITY)
/* 260 */     { EntityHitResult entityHitResult = (EntityHitResult)hitResult;
/* 261 */       Entity entity = entityHitResult.getEntity();
/* 262 */       ProjectileDeflection projectileDeflection = entity.getProjectileDeflection(this);
/* 263 */       if (projectileDeflection != ProjectileDeflection.NONE) {
/* 264 */         if (entity != this.lastDeflectedEntity && deflect(projectileDeflection, entity, getOwner(), false)) {
/* 265 */           this.lastDeflectedEntity = entity;
/*     */         }
/*     */         
/* 268 */         return projectileDeflection;
/*     */       }  }
/* 270 */     else if (deflectsAgainstWorldBorder() && hitResult instanceof BlockHitResult) { BlockHitResult blockHitResult = (BlockHitResult)hitResult; if (blockHitResult.isAgainstWorldBorder()) {
/* 271 */         ProjectileDeflection projectileDeflection2 = ProjectileDeflection.SIMPLE;
/* 272 */         if (deflect(projectileDeflection2, (Entity)null, getOwner(), false)) {
/* 273 */           setVelocity(getVelocity().multiply(0.2D));
/* 274 */           return projectileDeflection2;
/*     */         } 
/*     */       }  }
/*     */     
/* 278 */     onCollision(hitResult);
/* 279 */     return ProjectileDeflection.NONE;
/*     */   }
/*     */   
/*     */   protected boolean deflectsAgainstWorldBorder() {
/* 283 */     return false;
/*     */   }
/*     */   
/*     */   public boolean deflect(ProjectileDeflection deflection, @Nullable Entity deflector, @Nullable Entity owner, boolean fromAttack) {
/* 287 */     deflection.deflect(this, deflector, this.random);
/* 288 */     if (!(getWorld()).isClient) {
/* 289 */       setOwner(owner);
/* 290 */       onDeflected(deflector, fromAttack);
/*     */     } 
/*     */     
/* 293 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onDeflected(@Nullable Entity deflector, boolean fromAttack) {}
/*     */ 
/*     */   
/*     */   protected void onBroken(Item item) {}
/*     */   
/*     */   protected void onCollision(HitResult hitResult) {
/* 303 */     HitResult.Type type = hitResult.getType();
/* 304 */     if (type == HitResult.Type.ENTITY) {
/* 305 */       EntityHitResult entityHitResult = (EntityHitResult)hitResult;
/* 306 */       Entity entity = entityHitResult.getEntity();
/* 307 */       if (entity.getType().isIn(EntityTypeTags.REDIRECTABLE_PROJECTILE) && entity instanceof ProjectileEntity) { ProjectileEntity projectileEntity = (ProjectileEntity)entity;
/* 308 */         projectileEntity.deflect(ProjectileDeflection.REDIRECTED, getOwner(), getOwner(), true); }
/*     */ 
/*     */       
/* 311 */       onEntityHit(entityHitResult);
/* 312 */       getWorld().emitGameEvent((RegistryEntry)GameEvent.PROJECTILE_LAND, hitResult.getPos(), GameEvent.Emitter.of(this, null));
/* 313 */     } else if (type == HitResult.Type.BLOCK) {
/* 314 */       BlockHitResult blockHitResult = (BlockHitResult)hitResult;
/* 315 */       onBlockHit(blockHitResult);
/* 316 */       BlockPos blockPos = blockHitResult.getBlockPos();
/* 317 */       getWorld().emitGameEvent((RegistryEntry)GameEvent.PROJECTILE_LAND, blockPos, GameEvent.Emitter.of(this, getWorld().getBlockState(blockPos)));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onEntityHit(EntityHitResult entityHitResult) {}
/*     */   
/*     */   protected void onBlockHit(BlockHitResult blockHitResult) {
/* 325 */     BlockState blockState = getWorld().getBlockState(blockHitResult.getBlockPos());
/* 326 */     blockState.onProjectileHit(getWorld(), blockState, blockHitResult, this);
/*     */   }
/*     */   
/*     */   protected boolean canHit(Entity entity) {
/* 330 */     if (!entity.canBeHitByProjectile()) {
/* 331 */       return false;
/*     */     }
/* 333 */     Entity entity2 = getOwner();
/* 334 */     return (entity2 == null || this.leftOwner || !entity2.isConnectedThroughVehicle(entity));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void updateRotation() {
/* 339 */     Vec3d vec3d = getVelocity();
/* 340 */     double d = vec3d.horizontalLength();
/* 341 */     setPitch(updateRotation(this.lastPitch, (float)(MathHelper.atan2(vec3d.y, d) * 57.2957763671875D)));
/* 342 */     setYaw(updateRotation(this.lastYaw, (float)(MathHelper.atan2(vec3d.x, vec3d.z) * 57.2957763671875D)));
/*     */   }
/*     */   
/*     */   protected static float updateRotation(float lastRot, float newRot) {
/* 346 */     while (newRot - lastRot < -180.0F) {
/* 347 */       lastRot -= 360.0F;
/*     */     }
/*     */     
/* 350 */     while (newRot - lastRot >= 180.0F) {
/* 351 */       lastRot += 360.0F;
/*     */     }
/*     */     
/* 354 */     return MathHelper.lerp(0.2F, lastRot, newRot);
/*     */   }
/*     */ 
/*     */   
/*     */   public Packet<ClientPlayPacketListener> createSpawnPacket(EntityTrackerEntry entityTrackerEntry) {
/* 359 */     Entity entity = getOwner();
/* 360 */     return (Packet<ClientPlayPacketListener>)new EntitySpawnS2CPacket(this, entityTrackerEntry, (entity == null) ? 0 : entity.getId());
/*     */   }
/*     */ 
/*     */   
/*     */   public void onSpawnPacket(EntitySpawnS2CPacket packet) {
/* 365 */     super.onSpawnPacket(packet);
/* 366 */     Entity entity = getWorld().getEntityById(packet.getEntityData());
/* 367 */     if (entity != null) {
/* 368 */       setOwner(entity);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canModifyAt(ServerWorld world, BlockPos pos) {
/* 374 */     Entity entity = getOwner();
/* 375 */     return (entity instanceof net.minecraft.entity.player.PlayerEntity) ? entity.canModifyAt(world, pos) : ((entity == null || world.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING)));
/*     */   }
/*     */   
/*     */   public boolean canBreakBlocks(ServerWorld world) {
/* 379 */     return (getType().isIn(EntityTypeTags.IMPACT_PROJECTILES) && world.getGameRules().getBoolean(GameRules.PROJECTILES_CAN_BREAK_BLOCKS));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canHit() {
/* 384 */     return getType().isIn(EntityTypeTags.REDIRECTABLE_PROJECTILE);
/*     */   }
/*     */ 
/*     */   
/*     */   public float getTargetingMargin() {
/* 389 */     return canHit() ? 1.0F : 0.0F;
/*     */   }
/*     */   
/*     */   public DoubleDoubleImmutablePair getKnockback(LivingEntity target, DamageSource source) {
/* 393 */     double d = (getVelocity()).x;
/* 394 */     double e = (getVelocity()).z;
/* 395 */     return DoubleDoubleImmutablePair.of(d, e);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getDefaultPortalCooldown() {
/* 400 */     return 2;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean damage(ServerWorld world, DamageSource source, float amount) {
/* 405 */     if (!isAlwaysInvulnerableTo(source)) {
/* 406 */       scheduleVelocityUpdate();
/*     */     }
/*     */     
/* 409 */     return false;
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface ProjectileCreator<T extends ProjectileEntity> {
/*     */     T create(ServerWorld param1ServerWorld, LivingEntity param1LivingEntity, ItemStack param1ItemStack);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\projectile\ProjectileEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */