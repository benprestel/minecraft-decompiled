/*     */ package net.minecraft.entity.projectile;
/*     */ 
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.enchantment.EnchantmentHelper;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.boss.WitherEntity;
/*     */ import net.minecraft.entity.damage.DamageSource;
/*     */ import net.minecraft.entity.data.DataTracker;
/*     */ import net.minecraft.entity.data.TrackedData;
/*     */ import net.minecraft.entity.data.TrackedDataHandlerRegistry;
/*     */ import net.minecraft.entity.effect.StatusEffectInstance;
/*     */ import net.minecraft.entity.effect.StatusEffects;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.storage.ReadView;
/*     */ import net.minecraft.storage.WriteView;
/*     */ import net.minecraft.util.hit.EntityHitResult;
/*     */ import net.minecraft.util.hit.HitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.Difficulty;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.explosion.Explosion;
/*     */ 
/*     */ public class WitherSkullEntity extends ExplosiveProjectileEntity {
/*     */   private static final TrackedData<Boolean> CHARGED = DataTracker.registerData(WitherSkullEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
/*     */   private static final boolean DEFAULT_DANGEROUS = false;
/*     */   
/*     */   public WitherSkullEntity(EntityType<? extends WitherSkullEntity> entityType, World world) {
/*  33 */     super((EntityType)entityType, world);
/*     */   }
/*     */   
/*     */   public WitherSkullEntity(World world, LivingEntity owner, Vec3d velocity) {
/*  37 */     super(EntityType.WITHER_SKULL, owner, velocity, world);
/*     */   }
/*     */ 
/*     */   
/*     */   protected float getDrag() {
/*  42 */     return isCharged() ? 0.73F : super.getDrag();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isOnFire() {
/*  47 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public float getEffectiveExplosionResistance(Explosion explosion, BlockView world, BlockPos pos, BlockState blockState, FluidState fluidState, float max) {
/*  52 */     return (isCharged() && WitherEntity.canDestroy(blockState)) ? Math.min(0.8F, max) : max;
/*     */   }
/*     */   protected void onEntityHit(EntityHitResult entityHitResult) {
/*     */     ServerWorld serverWorld;
/*     */     boolean bl;
/*  57 */     super.onEntityHit(entityHitResult);
/*  58 */     World world = getWorld(); if (world instanceof ServerWorld) { serverWorld = (ServerWorld)world; } else { return; }
/*  59 */      Entity entity = entityHitResult.getEntity();
/*     */     
/*  61 */     Entity entity2 = getOwner(); if (entity2 instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entity2;
/*  62 */       DamageSource damageSource = getDamageSources().witherSkull(this, (Entity)livingEntity);
/*  63 */       bl = entity.damage(serverWorld, damageSource, 8.0F);
/*  64 */       if (bl) {
/*  65 */         if (entity.isAlive()) {
/*  66 */           EnchantmentHelper.onTargetDamaged(serverWorld, entity, damageSource);
/*     */         } else {
/*  68 */           livingEntity.heal(5.0F);
/*     */         } 
/*     */       } }
/*     */     else
/*  72 */     { bl = entity.damage(serverWorld, getDamageSources().magic(), 5.0F); }
/*     */ 
/*     */     
/*  75 */     if (bl && entity instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entity;
/*  76 */       int i = 0;
/*  77 */       if (getWorld().getDifficulty() == Difficulty.NORMAL) {
/*  78 */         i = 10;
/*  79 */       } else if (getWorld().getDifficulty() == Difficulty.HARD) {
/*  80 */         i = 40;
/*     */       } 
/*     */       
/*  83 */       if (i > 0) {
/*  84 */         livingEntity.addStatusEffect(new StatusEffectInstance(StatusEffects.WITHER, 20 * i, 1), getEffectCause());
/*     */       } }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void onCollision(HitResult hitResult) {
/*  92 */     super.onCollision(hitResult);
/*  93 */     if (!(getWorld()).isClient) {
/*  94 */       getWorld().createExplosion(this, getX(), getY(), getZ(), 1.0F, false, World.ExplosionSourceType.MOB);
/*  95 */       discard();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void initDataTracker(DataTracker.Builder builder) {
/* 101 */     builder.add(CHARGED, Boolean.valueOf(false));
/*     */   }
/*     */   
/*     */   public boolean isCharged() {
/* 105 */     return ((Boolean)this.dataTracker.get(CHARGED)).booleanValue();
/*     */   }
/*     */   
/*     */   public void setCharged(boolean charged) {
/* 109 */     this.dataTracker.set(CHARGED, Boolean.valueOf(charged));
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isBurning() {
/* 114 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void writeCustomData(WriteView view) {
/* 119 */     super.writeCustomData(view);
/* 120 */     view.putBoolean("dangerous", isCharged());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readCustomData(ReadView view) {
/* 125 */     super.readCustomData(view);
/* 126 */     setCharged(view.getBoolean("dangerous", false));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\projectile\WitherSkullEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */