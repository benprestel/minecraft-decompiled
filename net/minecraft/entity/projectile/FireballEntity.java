/*    */ package net.minecraft.entity.projectile;
/*    */ 
/*    */ import net.minecraft.enchantment.EnchantmentHelper;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.damage.DamageSource;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.storage.ReadView;
/*    */ import net.minecraft.storage.WriteView;
/*    */ import net.minecraft.util.hit.EntityHitResult;
/*    */ import net.minecraft.util.hit.HitResult;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.GameRules;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class FireballEntity extends AbstractFireballEntity {
/*    */   private static final byte DEFAULT_EXPLOSION_POWER = 1;
/*    */   private int explosionPower;
/*    */   
/*    */   public FireballEntity(EntityType<? extends FireballEntity> entityType, World world) {
/* 22 */     super((EntityType)entityType, world); this.explosionPower = 1;
/*    */   }
/*    */   
/*    */   public FireballEntity(World world, LivingEntity owner, Vec3d velocity, int explosionPower) {
/* 26 */     super(EntityType.FIREBALL, owner, velocity, world); this.explosionPower = 1;
/* 27 */     this.explosionPower = explosionPower;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onCollision(HitResult hitResult) {
/* 32 */     super.onCollision(hitResult);
/* 33 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 34 */       boolean bl = serverWorld.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING);
/* 35 */       getWorld().createExplosion(this, getX(), getY(), getZ(), this.explosionPower, bl, World.ExplosionSourceType.MOB);
/* 36 */       discard(); }
/*    */   
/*    */   }
/*    */   
/*    */   protected void onEntityHit(EntityHitResult entityHitResult) {
/*    */     ServerWorld serverWorld;
/* 42 */     super.onEntityHit(entityHitResult);
/* 43 */     World world = getWorld(); if (world instanceof ServerWorld) { serverWorld = (ServerWorld)world; } else { return; }
/* 44 */      Entity entity = entityHitResult.getEntity();
/* 45 */     Entity entity2 = getOwner();
/* 46 */     DamageSource damageSource = getDamageSources().fireball(this, entity2);
/* 47 */     entity.damage(serverWorld, damageSource, 6.0F);
/* 48 */     EnchantmentHelper.onTargetDamaged(serverWorld, entity, damageSource);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void writeCustomData(WriteView view) {
/* 54 */     super.writeCustomData(view);
/* 55 */     view.putByte("ExplosionPower", (byte)this.explosionPower);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void readCustomData(ReadView view) {
/* 60 */     super.readCustomData(view);
/* 61 */     this.explosionPower = view.getByte("ExplosionPower", (byte)1);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\projectile\FireballEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */