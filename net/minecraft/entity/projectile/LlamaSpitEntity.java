/*    */ package net.minecraft.entity.projectile;
/*    */ import net.minecraft.block.AbstractBlock;
/*    */ import net.minecraft.enchantment.EnchantmentHelper;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.damage.DamageSource;
/*    */ import net.minecraft.entity.data.DataTracker;
/*    */ import net.minecraft.entity.passive.LlamaEntity;
/*    */ import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.particle.ParticleTypes;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.hit.BlockHitResult;
/*    */ import net.minecraft.util.hit.EntityHitResult;
/*    */ import net.minecraft.util.hit.HitResult;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class LlamaSpitEntity extends ProjectileEntity {
/*    */   public LlamaSpitEntity(EntityType<? extends LlamaSpitEntity> entityType, World world) {
/* 23 */     super((EntityType)entityType, world);
/*    */   }
/*    */   
/*    */   public LlamaSpitEntity(World world, LlamaEntity owner) {
/* 27 */     this(EntityType.LLAMA_SPIT, world);
/* 28 */     setOwner((Entity)owner);
/* 29 */     setPosition(owner.getX() - (owner.getWidth() + 1.0F) * 0.5D * MathHelper.sin(owner.bodyYaw * 0.017453292F), owner.getEyeY() - 0.10000000149011612D, owner.getZ() + (owner.getWidth() + 1.0F) * 0.5D * MathHelper.cos(owner.bodyYaw * 0.017453292F));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected double getGravity() {
/* 38 */     return 0.06D;
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 43 */     super.tick();
/* 44 */     Vec3d vec3d = getVelocity();
/* 45 */     HitResult hitResult = ProjectileUtil.getCollision(this, this::canHit);
/* 46 */     hitOrDeflect(hitResult);
/* 47 */     double d = getX() + vec3d.x;
/* 48 */     double e = getY() + vec3d.y;
/* 49 */     double f = getZ() + vec3d.z;
/* 50 */     updateRotation();
/* 51 */     float g = 0.99F;
/* 52 */     if (getWorld().getStatesInBox(getBoundingBox()).noneMatch(AbstractBlock.AbstractBlockState::isAir)) {
/* 53 */       discard(); return;
/* 54 */     }  if (isTouchingWater()) {
/* 55 */       discard(); return;
/*    */     } 
/* 57 */     setVelocity(vec3d.multiply(0.9900000095367432D));
/* 58 */     applyGravity();
/* 59 */     setPosition(d, e, f);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void onEntityHit(EntityHitResult entityHitResult) {
/* 65 */     super.onEntityHit(entityHitResult);
/* 66 */     Entity entity = getOwner(); if (entity instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entity;
/* 67 */       Entity entity1 = entityHitResult.getEntity();
/* 68 */       DamageSource damageSource = getDamageSources().spit(this, livingEntity);
/* 69 */       World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world; if (entity1.damage(serverWorld, damageSource, 1.0F)) {
/* 70 */           EnchantmentHelper.onTargetDamaged(serverWorld, entity1, damageSource);
/*    */         } }
/*    */        }
/*    */   
/*    */   }
/*    */   
/*    */   protected void onBlockHit(BlockHitResult blockHitResult) {
/* 77 */     super.onBlockHit(blockHitResult);
/* 78 */     if (!(getWorld()).isClient) {
/* 79 */       discard();
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void initDataTracker(DataTracker.Builder builder) {}
/*    */ 
/*    */   
/*    */   public void onSpawnPacket(EntitySpawnS2CPacket packet) {
/* 89 */     super.onSpawnPacket(packet);
/* 90 */     double d = packet.getVelocityX();
/* 91 */     double e = packet.getVelocityY();
/* 92 */     double f = packet.getVelocityZ();
/*    */     
/* 94 */     for (int i = 0; i < 7; i++) {
/* 95 */       double g = 0.4D + 0.1D * i;
/* 96 */       getWorld().addParticleClient((ParticleEffect)ParticleTypes.SPIT, getX(), getY(), getZ(), d * g, e, f * g);
/*    */     } 
/*    */     
/* 99 */     setVelocity(d, e, f);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\projectile\LlamaSpitEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */