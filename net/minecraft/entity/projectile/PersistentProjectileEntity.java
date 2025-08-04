/*     */ package net.minecraft.entity.projectile;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.serialization.Codec;
/*     */ import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.advancement.criterion.Criteria;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.enchantment.EnchantmentHelper;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.MovementType;
/*     */ import net.minecraft.entity.ProjectileDeflection;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.inventory.StackReference;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.GameStateChangeS2CPacket;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.tag.EntityTypeTags;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.Unit;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.hit.EntityHitResult;
/*     */ import net.minecraft.util.hit.HitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.RaycastContext;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class PersistentProjectileEntity extends ProjectileEntity {
/*     */   private static final double field_30657 = 2.0D;
/*     */   private static final int field_54968 = 7;
/*     */   private static final float field_55017 = 0.6F;
/*     */   private static final float DEFAULT_DRAG = 0.99F;
/*     */   private static final short DEFAULT_LIFE = 0;
/*     */   private static final byte DEFAULT_SHAKE = 0;
/*     */   private static final boolean DEFAULT_IN_GROUND = false;
/*     */   private static final boolean DEFAULT_CRITICAL = false;
/*     */   private static final byte DEFAULT_PIERCE_LEVEL = 0;
/*     */   private static final TrackedData<Byte> PROJECTILE_FLAGS = DataTracker.registerData(PersistentProjectileEntity.class, TrackedDataHandlerRegistry.BYTE);
/*     */   private static final TrackedData<Byte> PIERCE_LEVEL = DataTracker.registerData(PersistentProjectileEntity.class, TrackedDataHandlerRegistry.BYTE);
/*     */   private static final TrackedData<Boolean> IN_GROUND = DataTracker.registerData(PersistentProjectileEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final int CRITICAL_FLAG = 1;
/*     */   private static final int NO_CLIP_FLAG = 2;
/*     */   @Nullable
/*     */   private BlockState inBlockState;
/*     */   protected int inGroundTime;
/*     */   public PickupPermission pickupType;
/*     */   public int shake;
/*     */   private int life;
/*     */   private double damage;
/*     */   private SoundEvent sound;
/*     */   @Nullable
/*     */   private IntOpenHashSet piercedEntities;
/*     */   @Nullable
/*     */   private List<Entity> piercingKilledEntities;
/*     */   private ItemStack stack;
/*     */   @Nullable
/*     */   private ItemStack weapon;
/*     */   
/*     */   protected PersistentProjectileEntity(EntityType<? extends PersistentProjectileEntity> entityType, World world) {
/*  82 */     super((EntityType)entityType, world); this.pickupType = PickupPermission.DISALLOWED; this.shake = 0; this.life = 0; this.damage = 2.0D; this.sound = getHitSound(); this.stack = getDefaultItemStack(); this.weapon = null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected PersistentProjectileEntity(EntityType<? extends PersistentProjectileEntity> type, double x, double y, double z, World world, ItemStack stack, @Nullable ItemStack weapon) {
/*  88 */     this(type, world);
/*  89 */     this.stack = stack.copy();
/*  90 */     copyComponentsFrom(stack);
/*  91 */     Unit unit = (Unit)stack.remove(DataComponentTypes.INTANGIBLE_PROJECTILE);
/*  92 */     if (unit != null) {
/*  93 */       this.pickupType = PickupPermission.CREATIVE_ONLY;
/*     */     }
/*     */     
/*  96 */     setPosition(x, y, z);
/*  97 */     if (weapon != null && world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/*  98 */       if (weapon.isEmpty()) {
/*  99 */         throw new IllegalArgumentException("Invalid weapon firing an arrow");
/*     */       }
/*     */       
/* 102 */       this.weapon = weapon.copy();
/* 103 */       int i = EnchantmentHelper.getProjectilePiercing(serverWorld, weapon, this.stack);
/* 104 */       if (i > 0) {
/* 105 */         setPierceLevel((byte)i);
/*     */       } }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected PersistentProjectileEntity(EntityType<? extends PersistentProjectileEntity> type, LivingEntity owner, World world, ItemStack stack, @Nullable ItemStack shotFrom) {
/* 113 */     this(type, owner.getX(), owner.getEyeY() - 0.10000000149011612D, owner.getZ(), world, stack, shotFrom);
/* 114 */     setOwner((Entity)owner);
/*     */   }
/*     */   
/*     */   public void setSound(SoundEvent sound) {
/* 118 */     this.sound = sound;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldRender(double distance) {
/* 123 */     double d = getBoundingBox().getAverageSideLength() * 10.0D;
/* 124 */     if (Double.isNaN(d)) {
/* 125 */       d = 1.0D;
/*     */     }
/*     */     
/* 128 */     d *= 64.0D * getRenderDistanceMultiplier();
/* 129 */     return (distance < d * d);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 134 */     builder.add(PROJECTILE_FLAGS, Byte.valueOf((byte)0));
/* 135 */     builder.add(PIERCE_LEVEL, Byte.valueOf((byte)0));
/* 136 */     builder.add(IN_GROUND, Boolean.valueOf(false));
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVelocity(double x, double y, double z, float power, float uncertainty) {
/* 141 */     super.setVelocity(x, y, z, power, uncertainty);
/* 142 */     this.life = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setVelocityClient(double x, double y, double z) {
/* 147 */     super.setVelocityClient(x, y, z);
/* 148 */     this.life = 0;
/* 149 */     if (isInGround() && MathHelper.squaredMagnitude(x, y, z) > 0.0D) {
/* 150 */       setInGround(false);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void onTrackedDataSet(TrackedData<?> data) {
/* 156 */     super.onTrackedDataSet(data);
/* 157 */     if (!this.firstUpdate && this.shake <= 0 && data.equals(IN_GROUND) && isInGround()) {
/* 158 */       this.shake = 7;
/*     */     }
/*     */   }
/*     */   
/*     */   public void tick() {
/*     */     float f;
/* 164 */     boolean bl = !isNoClip();
/* 165 */     Vec3d vec3d = getVelocity();
/* 166 */     BlockPos blockPos = getBlockPos();
/* 167 */     BlockState blockState = getWorld().getBlockState(blockPos);
/* 168 */     if (!blockState.isAir() && bl) {
/* 169 */       VoxelShape voxelShape = blockState.getCollisionShape((BlockView)getWorld(), blockPos);
/* 170 */       if (!voxelShape.isEmpty()) {
/* 171 */         Vec3d vec3d2 = getPos();
/*     */         
/* 173 */         for (Box box : voxelShape.getBoundingBoxes()) {
/* 174 */           if (box.offset(blockPos).contains(vec3d2)) {
/* 175 */             setVelocity(Vec3d.ZERO);
/* 176 */             setInGround(true);
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 183 */     if (this.shake > 0) {
/* 184 */       this.shake--;
/*     */     }
/*     */     
/* 187 */     if (isTouchingWaterOrRain()) {
/* 188 */       extinguish();
/*     */     }
/*     */     
/* 191 */     if (isInGround() && bl) {
/* 192 */       if (!getWorld().isClient()) {
/* 193 */         if (this.inBlockState != blockState && shouldFall()) {
/* 194 */           fall();
/*     */         } else {
/* 196 */           age();
/*     */         } 
/*     */       }
/*     */       
/* 200 */       this.inGroundTime++;
/* 201 */       if (isAlive()) {
/* 202 */         tickBlockCollision();
/*     */       }
/*     */       
/* 205 */       if (!(getWorld()).isClient)
/* 206 */         setOnFire((getFireTicks() > 0)); 
/*     */       return;
/*     */     } 
/* 209 */     this.inGroundTime = 0;
/* 210 */     Vec3d vec3d3 = getPos();
/* 211 */     if (isTouchingWater()) {
/* 212 */       applyDrag(getDragInWater());
/* 213 */       spawnBubbleParticles(vec3d3);
/*     */     } 
/*     */     
/* 216 */     if (isCritical()) {
/* 217 */       for (int i = 0; i < 4; i++) {
/* 218 */         getWorld().addParticleClient((ParticleEffect)ParticleTypes.CRIT, vec3d3.x + vec3d.x * i / 4.0D, vec3d3.y + vec3d.y * i / 4.0D, vec3d3.z + vec3d.z * i / 4.0D, -vec3d.x, -vec3d.y + 0.2D, -vec3d.z);
/*     */       }
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 226 */     if (!bl) {
/* 227 */       f = (float)(MathHelper.atan2(-vec3d.x, -vec3d.z) * 57.2957763671875D);
/*     */     } else {
/* 229 */       f = (float)(MathHelper.atan2(vec3d.x, vec3d.z) * 57.2957763671875D);
/*     */     } 
/*     */     
/* 232 */     float g = (float)(MathHelper.atan2(vec3d.y, vec3d.horizontalLength()) * 57.2957763671875D);
/* 233 */     setPitch(updateRotation(getPitch(), g));
/* 234 */     setYaw(updateRotation(getYaw(), f));
/* 235 */     if (bl) {
/* 236 */       BlockHitResult blockHitResult = getWorld().getCollisionsIncludingWorldBorder(new RaycastContext(vec3d3, vec3d3.add(vec3d), RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, this));
/*     */ 
/*     */ 
/*     */       
/* 240 */       applyCollision(blockHitResult);
/*     */     } else {
/* 242 */       setPosition(vec3d3.add(vec3d));
/* 243 */       tickBlockCollision();
/*     */     } 
/*     */     
/* 246 */     if (!isTouchingWater()) {
/* 247 */       applyDrag(0.99F);
/*     */     }
/*     */     
/* 250 */     if (bl && !isInGround()) {
/* 251 */       applyGravity();
/*     */     }
/*     */     
/* 254 */     super.tick();
/*     */   }
/*     */ 
/*     */   
/*     */   private void applyCollision(BlockHitResult blockHitResult) {
/* 259 */     while (isAlive()) {
/* 260 */       Vec3d vec3d = getPos();
/* 261 */       EntityHitResult entityHitResult = getEntityCollision(vec3d, blockHitResult.getPos());
/* 262 */       Vec3d vec3d2 = ((HitResult)Objects.requireNonNullElse(entityHitResult, blockHitResult)).getPos();
/* 263 */       setPosition(vec3d2);
/* 264 */       tickBlockCollision(vec3d, vec3d2);
/* 265 */       if (this.portalManager != null && this.portalManager.isInPortal()) {
/* 266 */         tickPortalTeleportation();
/*     */       }
/*     */       
/* 269 */       if (entityHitResult == null) {
/* 270 */         if (isAlive() && blockHitResult.getType() != HitResult.Type.MISS) {
/* 271 */           hitOrDeflect((HitResult)blockHitResult);
/* 272 */           this.velocityDirty = true;
/*     */         }  break;
/*     */       } 
/* 275 */       if (isAlive() && !this.noClip) {
/* 276 */         ProjectileDeflection projectileDeflection = hitOrDeflect((HitResult)entityHitResult);
/* 277 */         this.velocityDirty = true;
/* 278 */         if (getPierceLevel() <= 0 || projectileDeflection != ProjectileDeflection.NONE) {
/*     */           break;
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void applyDrag(float drag) {
/* 287 */     Vec3d vec3d = getVelocity();
/* 288 */     setVelocity(vec3d.multiply(drag));
/*     */   }
/*     */   
/*     */   private void spawnBubbleParticles(Vec3d pos) {
/* 292 */     Vec3d vec3d = getVelocity();
/*     */     
/* 294 */     for (int i = 0; i < 4; i++) {
/* 295 */       float f = 0.25F;
/* 296 */       getWorld().addParticleClient((ParticleEffect)ParticleTypes.BUBBLE, pos.x - vec3d.x * 0.25D, pos.y - vec3d.y * 0.25D, pos.z - vec3d.z * 0.25D, vec3d.x, vec3d.y, vec3d.z);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected double getGravity() {
/* 302 */     return 0.05D;
/*     */   }
/*     */   
/*     */   private boolean shouldFall() {
/* 306 */     return (isInGround() && getWorld().isSpaceEmpty((new Box(getPos(), getPos())).expand(0.06D)));
/*     */   }
/*     */   
/*     */   private void fall() {
/* 310 */     setInGround(false);
/* 311 */     Vec3d vec3d = getVelocity();
/* 312 */     setVelocity(vec3d.multiply((this.random.nextFloat() * 0.2F), (this.random.nextFloat() * 0.2F), (this.random.nextFloat() * 0.2F)));
/* 313 */     this.life = 0;
/*     */   }
/*     */   
/*     */   protected boolean isInGround() {
/* 317 */     return ((Boolean)this.dataTracker.get(IN_GROUND)).booleanValue();
/*     */   }
/*     */   
/*     */   protected void setInGround(boolean inGround) {
/* 321 */     this.dataTracker.set(IN_GROUND, Boolean.valueOf(inGround));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isPushedByFluids() {
/* 326 */     return !isInGround();
/*     */   }
/*     */ 
/*     */   
/*     */   public void move(MovementType type, Vec3d movement) {
/* 331 */     super.move(type, movement);
/* 332 */     if (type != MovementType.SELF && shouldFall()) {
/* 333 */       fall();
/*     */     }
/*     */   }
/*     */   
/*     */   protected void age() {
/* 338 */     this.life++;
/* 339 */     if (this.life >= 1200) {
/* 340 */       discard();
/*     */     }
/*     */   }
/*     */   
/*     */   private void clearPiercingStatus() {
/* 345 */     if (this.piercingKilledEntities != null) {
/* 346 */       this.piercingKilledEntities.clear();
/*     */     }
/*     */     
/* 349 */     if (this.piercedEntities != null) {
/* 350 */       this.piercedEntities.clear();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onBroken(Item item) {
/* 356 */     this.weapon = null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onBubbleColumnSurfaceCollision(boolean drag, BlockPos pos) {
/* 361 */     if (isInGround())
/* 362 */       return;  super.onBubbleColumnSurfaceCollision(drag, pos);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void onBubbleColumnCollision(boolean drag) {
/* 368 */     if (isInGround())
/* 369 */       return;  super.onBubbleColumnCollision(drag);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addVelocity(double deltaX, double deltaY, double deltaZ) {
/* 375 */     if (isInGround())
/* 376 */       return;  super.addVelocity(deltaX, deltaY, deltaZ);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void onEntityHit(EntityHitResult entityHitResult) {
/* 382 */     super.onEntityHit(entityHitResult);
/* 383 */     Entity entity = entityHitResult.getEntity();
/* 384 */     float f = (float)getVelocity().length();
/* 385 */     double d = this.damage;
/* 386 */     Entity entity2 = getOwner();
/* 387 */     DamageSource damageSource = getDamageSources().arrow(this, (entity2 != null) ? entity2 : this);
/* 388 */     if (getWeaponStack() != null) { World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 389 */         d = EnchantmentHelper.getDamage(serverWorld, getWeaponStack(), entity, damageSource, (float)d); }
/*     */        }
/*     */     
/* 392 */     int i = MathHelper.ceil(MathHelper.clamp(f * d, 0.0D, 2.147483647E9D));
/* 393 */     if (getPierceLevel() > 0) {
/* 394 */       if (this.piercedEntities == null) {
/* 395 */         this.piercedEntities = new IntOpenHashSet(5);
/*     */       }
/*     */       
/* 398 */       if (this.piercingKilledEntities == null) {
/* 399 */         this.piercingKilledEntities = Lists.newArrayListWithCapacity(5);
/*     */       }
/*     */       
/* 402 */       if (this.piercedEntities.size() < getPierceLevel() + 1)
/*     */       
/*     */       { 
/*     */ 
/*     */         
/* 407 */         this.piercedEntities.add(entity.getId()); }
/*     */       else { discard(); return; }
/*     */     
/* 410 */     }  if (isCritical()) {
/* 411 */       long l = this.random.nextInt(i / 2 + 2);
/* 412 */       i = (int)Math.min(l + i, 2147483647L);
/*     */     } 
/*     */     
/* 415 */     if (entity2 instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entity2;
/* 416 */       livingEntity.onAttacking(entity); }
/*     */ 
/*     */     
/* 419 */     boolean bl = (entity.getType() == EntityType.ENDERMAN);
/* 420 */     int j = entity.getFireTicks();
/* 421 */     if (isOnFire() && !bl) {
/* 422 */       entity.setOnFireFor(5.0F);
/*     */     }
/*     */     
/* 425 */     if (entity.sidedDamage(damageSource, i)) {
/* 426 */       if (bl) {
/*     */         return;
/*     */       }
/*     */       
/* 430 */       if (entity instanceof LivingEntity) { LivingEntity livingEntity2 = (LivingEntity)entity;
/* 431 */         if (!(getWorld()).isClient && getPierceLevel() <= 0) {
/* 432 */           livingEntity2.setStuckArrowCount(livingEntity2.getStuckArrowCount() + 1);
/*     */         }
/*     */         
/* 435 */         knockback(livingEntity2, damageSource);
/* 436 */         World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld2 = (ServerWorld)world;
/* 437 */           EnchantmentHelper.onTargetDamaged(serverWorld2, (Entity)livingEntity2, damageSource, getWeaponStack()); }
/*     */ 
/*     */         
/* 440 */         onHit(livingEntity2);
/* 441 */         if (livingEntity2 instanceof PlayerEntity && entity2 instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity2; if (!isSilent() && livingEntity2 != serverPlayerEntity)
/*     */           {
/*     */ 
/*     */             
/* 445 */             serverPlayerEntity.networkHandler.sendPacket((Packet)new GameStateChangeS2CPacket(GameStateChangeS2CPacket.PROJECTILE_HIT_PLAYER, 0.0F));
/*     */           } }
/*     */ 
/*     */         
/* 449 */         if (!entity.isAlive() && this.piercingKilledEntities != null) {
/* 450 */           this.piercingKilledEntities.add(livingEntity2);
/*     */         }
/*     */         
/* 453 */         if (!(getWorld()).isClient && entity2 instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)entity2;
/* 454 */           if (this.piercingKilledEntities != null) {
/* 455 */             Criteria.KILLED_BY_ARROW.trigger(serverPlayerEntity, this.piercingKilledEntities, this.weapon);
/* 456 */           } else if (!entity.isAlive()) {
/* 457 */             Criteria.KILLED_BY_ARROW.trigger(serverPlayerEntity, List.of(entity), this.weapon);
/*     */           }  }
/*     */          }
/*     */ 
/*     */       
/* 462 */       playSound(this.sound, 1.0F, 1.2F / (this.random.nextFloat() * 0.2F + 0.9F));
/* 463 */       if (getPierceLevel() <= 0) {
/* 464 */         discard();
/*     */       }
/*     */     } else {
/* 467 */       entity.setFireTicks(j);
/* 468 */       deflect(ProjectileDeflection.SIMPLE, entity, getOwner(), false);
/* 469 */       setVelocity(getVelocity().multiply(0.2D));
/* 470 */       World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld3 = (ServerWorld)world; if (getVelocity().lengthSquared() < 1.0E-7D) {
/* 471 */           if (this.pickupType == PickupPermission.ALLOWED) {
/* 472 */             dropStack(serverWorld3, asItemStack(), 0.1F);
/*     */           }
/*     */           
/* 475 */           discard();
/*     */         }  }
/*     */     
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void knockback(LivingEntity target, DamageSource source) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: getfield weapon : Lnet/minecraft/item/ItemStack;
/*     */     //   4: ifnull -> 43
/*     */     //   7: aload_0
/*     */     //   8: invokevirtual getWorld : ()Lnet/minecraft/world/World;
/*     */     //   11: astore #6
/*     */     //   13: aload #6
/*     */     //   15: instanceof net/minecraft/server/world/ServerWorld
/*     */     //   18: ifeq -> 43
/*     */     //   21: aload #6
/*     */     //   23: checkcast net/minecraft/server/world/ServerWorld
/*     */     //   26: astore #5
/*     */     //   28: aload #5
/*     */     //   30: aload_0
/*     */     //   31: getfield weapon : Lnet/minecraft/item/ItemStack;
/*     */     //   34: aload_1
/*     */     //   35: aload_2
/*     */     //   36: fconst_0
/*     */     //   37: invokestatic modifyKnockback : (Lnet/minecraft/server/world/ServerWorld;Lnet/minecraft/item/ItemStack;Lnet/minecraft/entity/Entity;Lnet/minecraft/entity/damage/DamageSource;F)F
/*     */     //   40: goto -> 44
/*     */     //   43: fconst_0
/*     */     //   44: f2d
/*     */     //   45: dstore_3
/*     */     //   46: dload_3
/*     */     //   47: dconst_0
/*     */     //   48: dcmpl
/*     */     //   49: ifle -> 120
/*     */     //   52: dconst_0
/*     */     //   53: dconst_1
/*     */     //   54: aload_1
/*     */     //   55: getstatic net/minecraft/entity/attribute/EntityAttributes.KNOCKBACK_RESISTANCE : Lnet/minecraft/registry/entry/RegistryEntry;
/*     */     //   58: invokevirtual getAttributeValue : (Lnet/minecraft/registry/entry/RegistryEntry;)D
/*     */     //   61: dsub
/*     */     //   62: invokestatic max : (DD)D
/*     */     //   65: dstore #5
/*     */     //   67: aload_0
/*     */     //   68: invokevirtual getVelocity : ()Lnet/minecraft/util/math/Vec3d;
/*     */     //   71: dconst_1
/*     */     //   72: dconst_0
/*     */     //   73: dconst_1
/*     */     //   74: invokevirtual multiply : (DDD)Lnet/minecraft/util/math/Vec3d;
/*     */     //   77: invokevirtual normalize : ()Lnet/minecraft/util/math/Vec3d;
/*     */     //   80: dload_3
/*     */     //   81: ldc2_w 0.6
/*     */     //   84: dmul
/*     */     //   85: dload #5
/*     */     //   87: dmul
/*     */     //   88: invokevirtual multiply : (D)Lnet/minecraft/util/math/Vec3d;
/*     */     //   91: astore #7
/*     */     //   93: aload #7
/*     */     //   95: invokevirtual lengthSquared : ()D
/*     */     //   98: dconst_0
/*     */     //   99: dcmpl
/*     */     //   100: ifle -> 120
/*     */     //   103: aload_1
/*     */     //   104: aload #7
/*     */     //   106: getfield x : D
/*     */     //   109: ldc2_w 0.1
/*     */     //   112: aload #7
/*     */     //   114: getfield z : D
/*     */     //   117: invokevirtual addVelocity : (DDD)V
/*     */     //   120: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #481	-> 0
/*     */     //   #484	-> 46
/*     */     //   #485	-> 52
/*     */     //   #486	-> 67
/*     */     //   #487	-> 93
/*     */     //   #488	-> 103
/*     */     //   #491	-> 120
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	121	0	this	Lnet/minecraft/entity/projectile/PersistentProjectileEntity;
/*     */     //   0	121	1	target	Lnet/minecraft/entity/LivingEntity;
/*     */     //   0	121	2	source	Lnet/minecraft/entity/damage/DamageSource;
/*     */     //   28	15	5	serverWorld	Lnet/minecraft/server/world/ServerWorld;
/*     */     //   46	75	3	d	D
/*     */     //   67	53	5	e	D
/*     */     //   93	27	7	vec3d	Lnet/minecraft/util/math/Vec3d;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void onBlockHit(BlockHitResult blockHitResult) {
/* 495 */     this.inBlockState = getWorld().getBlockState(blockHitResult.getBlockPos());
/* 496 */     super.onBlockHit(blockHitResult);
/* 497 */     ItemStack itemStack = getWeaponStack();
/* 498 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (itemStack != null) {
/* 499 */         onBlockHitEnchantmentEffects(serverWorld, blockHitResult, itemStack);
/*     */       } }
/*     */     
/* 502 */     Vec3d vec3d = getVelocity();
/* 503 */     Vec3d vec3d2 = new Vec3d(Math.signum(vec3d.x), Math.signum(vec3d.y), Math.signum(vec3d.z));
/* 504 */     Vec3d vec3d3 = vec3d2.multiply(0.05000000074505806D);
/* 505 */     setPosition(getPos().subtract(vec3d3));
/* 506 */     setVelocity(Vec3d.ZERO);
/* 507 */     playSound(getSound(), 1.0F, 1.2F / (this.random.nextFloat() * 0.2F + 0.9F));
/* 508 */     setInGround(true);
/* 509 */     this.shake = 7;
/* 510 */     setCritical(false);
/* 511 */     setPierceLevel((byte)0);
/* 512 */     setSound(SoundEvents.ENTITY_ARROW_HIT);
/* 513 */     clearPiercingStatus();
/*     */   }
/*     */   
/*     */   protected void onBlockHitEnchantmentEffects(ServerWorld world, BlockHitResult blockHitResult, ItemStack weaponStack) {
/* 517 */     Vec3d vec3d = blockHitResult.getBlockPos().clampToWithin(blockHitResult.getPos());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 526 */     Entity entity = getOwner(); LivingEntity livingEntity = (LivingEntity)entity; EnchantmentHelper.onHitBlock(world, weaponStack, (entity instanceof LivingEntity) ? livingEntity : null, this, null, vec3d, world.getBlockState(blockHitResult.getBlockPos()), item -> this.weapon = null);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ItemStack getWeaponStack() {
/* 532 */     return this.weapon;
/*     */   }
/*     */   
/*     */   protected SoundEvent getHitSound() {
/* 536 */     return SoundEvents.ENTITY_ARROW_HIT;
/*     */   }
/*     */   
/*     */   protected final SoundEvent getSound() {
/* 540 */     return this.sound;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onHit(LivingEntity target) {}
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected EntityHitResult getEntityCollision(Vec3d currentPosition, Vec3d nextPosition) {
/* 549 */     return ProjectileUtil.getEntityCollision(getWorld(), this, currentPosition, nextPosition, getBoundingBox().stretch(getVelocity()).expand(1.0D), this::canHit);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean canHit(Entity entity) {
/* 555 */     if (entity instanceof PlayerEntity) { Entity entity1 = getOwner(); if (entity1 instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)entity1; if (!playerEntity.shouldDamagePlayer((PlayerEntity)entity))
/* 556 */           return false;  }  }
/* 557 */      return (super.canHit(entity) && (this.piercedEntities == null || !this.piercedEntities.contains(entity.getId())));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 562 */     super.writeCustomData(view);
/* 563 */     view.putShort("life", (short)this.life);
/* 564 */     view.putNullable("inBlockState", BlockState.CODEC, this.inBlockState);
/* 565 */     view.putByte("shake", (byte)this.shake);
/* 566 */     view.putBoolean("inGround", isInGround());
/* 567 */     view.put("pickup", PickupPermission.CODEC, this.pickupType);
/* 568 */     view.putDouble("damage", this.damage);
/* 569 */     view.putBoolean("crit", isCritical());
/* 570 */     view.putByte("PierceLevel", getPierceLevel());
/* 571 */     view.put("SoundEvent", Registries.SOUND_EVENT.getCodec(), this.sound);
/* 572 */     view.put("item", ItemStack.CODEC, this.stack);
/* 573 */     view.putNullable("weapon", ItemStack.CODEC, this.weapon);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 578 */     super.readCustomData(view);
/* 579 */     this.life = view.getShort("life", (short)0);
/* 580 */     this.inBlockState = view.read("inBlockState", BlockState.CODEC).orElse(null);
/* 581 */     this.shake = view.getByte("shake", (byte)0) & 0xFF;
/* 582 */     setInGround(view.getBoolean("inGround", false));
/* 583 */     this.damage = view.getDouble("damage", 2.0D);
/* 584 */     this.pickupType = view.read("pickup", PickupPermission.CODEC).orElse(PickupPermission.DISALLOWED);
/*     */     
/* 586 */     setCritical(view.getBoolean("crit", false));
/* 587 */     setPierceLevel(view.getByte("PierceLevel", (byte)0));
/* 588 */     this.sound = view.read("SoundEvent", Registries.SOUND_EVENT.getCodec()).orElse(getHitSound());
/* 589 */     setStack(view.read("item", ItemStack.CODEC).orElse(getDefaultItemStack()));
/* 590 */     this.weapon = view.read("weapon", ItemStack.CODEC).orElse(null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setOwner(@Nullable Entity owner) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: invokespecial setOwner : (Lnet/minecraft/entity/Entity;)V
/*     */     //   5: aload_0
/*     */     //   6: aload_1
/*     */     //   7: astore_2
/*     */     //   8: iconst_0
/*     */     //   9: istore_3
/*     */     //   10: aload_2
/*     */     //   11: iload_3
/*     */     //   12: <illegal opcode> typeSwitch : (Ljava/lang/Object;I)I
/*     */     //   17: tableswitch default -> 83, -1 -> 83, 0 -> 44, 1 -> 71
/*     */     //   44: aload_2
/*     */     //   45: checkcast net/minecraft/entity/player/PlayerEntity
/*     */     //   48: astore #4
/*     */     //   50: aload_0
/*     */     //   51: getfield pickupType : Lnet/minecraft/entity/projectile/PersistentProjectileEntity$PickupPermission;
/*     */     //   54: getstatic net/minecraft/entity/projectile/PersistentProjectileEntity$PickupPermission.DISALLOWED : Lnet/minecraft/entity/projectile/PersistentProjectileEntity$PickupPermission;
/*     */     //   57: if_acmpeq -> 65
/*     */     //   60: iconst_1
/*     */     //   61: istore_3
/*     */     //   62: goto -> 10
/*     */     //   65: getstatic net/minecraft/entity/projectile/PersistentProjectileEntity$PickupPermission.ALLOWED : Lnet/minecraft/entity/projectile/PersistentProjectileEntity$PickupPermission;
/*     */     //   68: goto -> 90
/*     */     //   71: aload_2
/*     */     //   72: checkcast net/minecraft/entity/OminousItemSpawnerEntity
/*     */     //   75: astore #5
/*     */     //   77: getstatic net/minecraft/entity/projectile/PersistentProjectileEntity$PickupPermission.DISALLOWED : Lnet/minecraft/entity/projectile/PersistentProjectileEntity$PickupPermission;
/*     */     //   80: goto -> 90
/*     */     //   83: aload_0
/*     */     //   84: getfield pickupType : Lnet/minecraft/entity/projectile/PersistentProjectileEntity$PickupPermission;
/*     */     //   87: goto -> 90
/*     */     //   90: putfield pickupType : Lnet/minecraft/entity/projectile/PersistentProjectileEntity$PickupPermission;
/*     */     //   93: return
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #595	-> 0
/*     */     //   #597	-> 5
/*     */     //   #598	-> 44
/*     */     //   #599	-> 71
/*     */     //   #600	-> 83
/*     */     //   #602	-> 93
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	94	0	this	Lnet/minecraft/entity/projectile/PersistentProjectileEntity;
/*     */     //   0	94	1	owner	Lnet/minecraft/entity/Entity;
/*     */     //   50	21	4	playerEntity	Lnet/minecraft/entity/player/PlayerEntity;
/*     */     //   77	6	5	ominousItemSpawnerEntity	Lnet/minecraft/entity/OminousItemSpawnerEntity;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void onPlayerCollision(PlayerEntity player) {
/* 606 */     if ((getWorld()).isClient || (!isInGround() && !isNoClip()) || this.shake > 0)
/* 607 */       return;  if (tryPickup(player)) {
/* 608 */       player.sendPickup(this, 1);
/* 609 */       discard();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean tryPickup(PlayerEntity player) {
/* 615 */     switch (this.pickupType.ordinal()) { default: throw new MatchException(null, null);case 0: case 1: case 2: break; }  return 
/*     */ 
/*     */       
/* 618 */       player.isInCreativeMode();
/*     */   }
/*     */ 
/*     */   
/*     */   protected ItemStack asItemStack() {
/* 623 */     return this.stack.copy();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected Entity.MoveEffect getMoveEffect() {
/* 630 */     return Entity.MoveEffect.NONE;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ItemStack getItemStack() {
/* 641 */     return this.stack;
/*     */   }
/*     */   
/*     */   public void setDamage(double damage) {
/* 645 */     this.damage = damage;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isAttackable() {
/* 650 */     return getType().isIn(EntityTypeTags.REDIRECTABLE_PROJECTILE);
/*     */   }
/*     */   
/*     */   public void setCritical(boolean critical) {
/* 654 */     setProjectileFlag(1, critical);
/*     */   }
/*     */   
/*     */   private void setPierceLevel(byte level) {
/* 658 */     this.dataTracker.set(PIERCE_LEVEL, Byte.valueOf(level));
/*     */   }
/*     */   
/*     */   private void setProjectileFlag(int index, boolean flag) {
/* 662 */     byte b = ((Byte)this.dataTracker.get(PROJECTILE_FLAGS)).byteValue();
/* 663 */     if (flag) {
/* 664 */       this.dataTracker.set(PROJECTILE_FLAGS, Byte.valueOf((byte)(b | index)));
/*     */     } else {
/* 666 */       this.dataTracker.set(PROJECTILE_FLAGS, Byte.valueOf((byte)(b & (index ^ 0xFFFFFFFF))));
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void setStack(ItemStack stack) {
/* 671 */     if (!stack.isEmpty()) {
/* 672 */       this.stack = stack;
/*     */     } else {
/* 674 */       this.stack = getDefaultItemStack();
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean isCritical() {
/* 679 */     byte b = ((Byte)this.dataTracker.get(PROJECTILE_FLAGS)).byteValue();
/* 680 */     return ((b & 0x1) != 0);
/*     */   }
/*     */   
/*     */   public byte getPierceLevel() {
/* 684 */     return ((Byte)this.dataTracker.get(PIERCE_LEVEL)).byteValue();
/*     */   }
/*     */   
/*     */   public void applyDamageModifier(float damageModifier) {
/* 688 */     setDamage((damageModifier * 2.0F) + this.random.nextTriangular(getWorld().getDifficulty().getId() * 0.11D, 0.57425D));
/*     */   }
/*     */   
/*     */   protected float getDragInWater() {
/* 692 */     return 0.6F;
/*     */   }
/*     */   
/*     */   public void setNoClip(boolean noClip) {
/* 696 */     this.noClip = noClip;
/* 697 */     setProjectileFlag(2, noClip);
/*     */   }
/*     */   
/*     */   public boolean isNoClip() {
/* 701 */     return !(getWorld()).isClient ? this.noClip : (((((Byte)this.dataTracker.get(PROJECTILE_FLAGS)).byteValue() & 0x2) != 0));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canHit() {
/* 706 */     return (super.canHit() && !isInGround());
/*     */   }
/*     */ 
/*     */   
/*     */   public StackReference getStackReference(int mappedIndex) {
/* 711 */     return (mappedIndex == 0) ? StackReference.of(this::getItemStack, this::setStack) : super.getStackReference(mappedIndex);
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
/*     */   public enum PickupPermission
/*     */   {
/* 725 */     DISALLOWED, ALLOWED, CREATIVE_ONLY; public static final Codec<PickupPermission> CODEC; static { CODEC = Codec.BYTE.xmap(PickupPermission::fromOrdinal, pickupPermission -> Byte.valueOf((byte)pickupPermission.ordinal())); }
/*     */ 
/*     */     
/* 728 */     public static PickupPermission fromOrdinal(int ordinal) { if (ordinal < 0 || ordinal > (values()).length) {
/* 729 */         ordinal = 0;
/*     */       }
/*     */       
/* 732 */       return values()[ordinal]; } } protected boolean deflectsAgainstWorldBorder() { return true; }
/*     */ 
/*     */   
/*     */   protected abstract ItemStack getDefaultItemStack();
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\projectile\PersistentProjectileEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */