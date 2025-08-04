/*     */ package net.minecraft.entity.projectile;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.enchantment.EnchantmentHelper;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.FlyingItemEntity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.hit.EntityHitResult;
/*     */ import net.minecraft.util.hit.HitResult;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.explosion.AdvancedExplosionBehavior;
/*     */ import net.minecraft.world.explosion.ExplosionBehavior;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class AbstractWindChargeEntity
/*     */   extends ExplosiveProjectileEntity
/*     */   implements FlyingItemEntity {
/*     */   public static final ExplosionBehavior EXPLOSION_BEHAVIOR = (ExplosionBehavior)new AdvancedExplosionBehavior(true, false, Optional.empty(), Registries.BLOCK.getOptional(BlockTags.BLOCKS_WIND_CHARGE_EXPLOSIONS).map(Function.identity()));
/*     */   public static final double field_52224 = 0.25D;
/*     */   
/*     */   public AbstractWindChargeEntity(EntityType<? extends AbstractWindChargeEntity> entityType, World world) {
/*  34 */     super((EntityType)entityType, world);
/*  35 */     this.accelerationPower = 0.0D;
/*     */   }
/*     */   
/*     */   public AbstractWindChargeEntity(EntityType<? extends AbstractWindChargeEntity> type, World world, Entity owner, double x, double y, double z) {
/*  39 */     super((EntityType)type, x, y, z, world);
/*  40 */     setOwner(owner);
/*  41 */     this.accelerationPower = 0.0D;
/*     */   }
/*     */   
/*     */   AbstractWindChargeEntity(EntityType<? extends AbstractWindChargeEntity> entityType, double d, double e, double f, Vec3d vec3d, World world) {
/*  45 */     super((EntityType)entityType, d, e, f, vec3d, world);
/*  46 */     this.accelerationPower = 0.0D;
/*     */   }
/*     */ 
/*     */   
/*     */   protected Box calculateDefaultBoundingBox(Vec3d pos) {
/*  51 */     float f = getType().getDimensions().width() / 2.0F;
/*  52 */     float g = getType().getDimensions().height();
/*  53 */     float h = 0.15F;
/*  54 */     return new Box(pos.x - f, pos.y - 0.15000000596046448D, pos.z - f, pos.x + f, pos.y - 0.15000000596046448D + g, pos.z + f);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean collidesWith(Entity other) {
/*  59 */     return (other instanceof AbstractWindChargeEntity) ? false : super.collidesWith(other);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canHit(Entity entity) {
/*  64 */     if (entity instanceof AbstractWindChargeEntity) {
/*  65 */       return false;
/*     */     }
/*  67 */     return (entity.getType() == EntityType.END_CRYSTAL) ? false : super.canHit(entity);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onEntityHit(EntityHitResult entityHitResult) {
/*     */     ServerWorld serverWorld;
/*  73 */     super.onEntityHit(entityHitResult);
/*  74 */     World world = getWorld(); if (world instanceof ServerWorld) { serverWorld = (ServerWorld)world; } else { return; }
/*  75 */      Entity entity1 = getOwner(); LivingEntity livingEntity = (LivingEntity)entity1, livingEntity2 = (entity1 instanceof LivingEntity) ? livingEntity : null;
/*  76 */     Entity entity = entityHitResult.getEntity();
/*  77 */     if (livingEntity2 != null) {
/*  78 */       livingEntity2.onAttacking(entity);
/*     */     }
/*     */     
/*  81 */     DamageSource damageSource = getDamageSources().windCharge(this, livingEntity2);
/*  82 */     if (entity.damage(serverWorld, damageSource, 1.0F) && entity instanceof LivingEntity) { LivingEntity livingEntity3 = (LivingEntity)entity;
/*  83 */       EnchantmentHelper.onTargetDamaged(serverWorld, (Entity)livingEntity3, damageSource); }
/*     */ 
/*     */     
/*  86 */     createExplosion(getPos());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void addVelocity(double deltaX, double deltaY, double deltaZ) {}
/*     */ 
/*     */   
/*     */   protected abstract void createExplosion(Vec3d paramVec3d);
/*     */ 
/*     */   
/*     */   protected void onBlockHit(BlockHitResult blockHitResult) {
/*  98 */     super.onBlockHit(blockHitResult);
/*  99 */     if (!(getWorld()).isClient) {
/* 100 */       Vec3i vec3i = blockHitResult.getSide().getVector();
/* 101 */       Vec3d vec3d = Vec3d.of(vec3i).multiply(0.25D, 0.25D, 0.25D);
/* 102 */       Vec3d vec3d2 = blockHitResult.getPos().add(vec3d);
/* 103 */       createExplosion(vec3d2);
/* 104 */       discard();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onCollision(HitResult hitResult) {
/* 110 */     super.onCollision(hitResult);
/* 111 */     if (!(getWorld()).isClient) {
/* 112 */       discard();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isBurning() {
/* 118 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public ItemStack getStack() {
/* 123 */     return ItemStack.EMPTY;
/*     */   }
/*     */ 
/*     */   
/*     */   protected float getDrag() {
/* 128 */     return 1.0F;
/*     */   }
/*     */ 
/*     */   
/*     */   protected float getDragInWater() {
/* 133 */     return getDrag();
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   protected ParticleEffect getParticleType() {
/* 139 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 144 */     if (!(getWorld()).isClient && getBlockY() > getWorld().getTopYInclusive() + 30) {
/* 145 */       createExplosion(getPos());
/* 146 */       discard();
/*     */     } else {
/* 148 */       super.tick();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\projectile\AbstractWindChargeEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */