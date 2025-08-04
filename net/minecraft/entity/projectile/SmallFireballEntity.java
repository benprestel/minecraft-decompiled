/*    */ package net.minecraft.entity.projectile;
/*    */ 
/*    */ import net.minecraft.block.AbstractFireBlock;
/*    */ import net.minecraft.enchantment.EnchantmentHelper;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.damage.DamageSource;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.hit.BlockHitResult;
/*    */ import net.minecraft.util.hit.EntityHitResult;
/*    */ import net.minecraft.util.hit.HitResult;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.GameRules;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class SmallFireballEntity extends AbstractFireballEntity {
/*    */   public SmallFireballEntity(EntityType<? extends SmallFireballEntity> entityType, World world) {
/* 21 */     super((EntityType)entityType, world);
/*    */   }
/*    */   
/*    */   public SmallFireballEntity(World world, LivingEntity owner, Vec3d velocity) {
/* 25 */     super(EntityType.SMALL_FIREBALL, owner, velocity, world);
/*    */   }
/*    */   
/*    */   public SmallFireballEntity(World world, double x, double y, double z, Vec3d velocity) {
/* 29 */     super(EntityType.SMALL_FIREBALL, x, y, z, velocity, world);
/*    */   }
/*    */   
/*    */   protected void onEntityHit(EntityHitResult entityHitResult) {
/*    */     ServerWorld serverWorld;
/* 34 */     super.onEntityHit(entityHitResult);
/* 35 */     World world = getWorld(); if (world instanceof ServerWorld) { serverWorld = (ServerWorld)world; } else { return; }
/* 36 */      Entity entity = entityHitResult.getEntity();
/* 37 */     Entity entity2 = getOwner();
/* 38 */     int i = entity.getFireTicks();
/* 39 */     entity.setOnFireFor(5.0F);
/* 40 */     DamageSource damageSource = getDamageSources().fireball(this, entity2);
/* 41 */     if (!entity.damage(serverWorld, damageSource, 5.0F)) {
/* 42 */       entity.setFireTicks(i);
/*    */     } else {
/* 44 */       EnchantmentHelper.onTargetDamaged(serverWorld, entity, damageSource);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onBlockHit(BlockHitResult blockHitResult) {
/*    */     ServerWorld serverWorld;
/* 51 */     super.onBlockHit(blockHitResult);
/* 52 */     World world = getWorld(); if (world instanceof ServerWorld) { serverWorld = (ServerWorld)world; } else { return; }
/* 53 */      Entity entity = getOwner();
/* 54 */     if (!(entity instanceof net.minecraft.entity.mob.MobEntity) || serverWorld.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING)) {
/* 55 */       BlockPos blockPos = blockHitResult.getBlockPos().offset(blockHitResult.getSide());
/* 56 */       if (getWorld().isAir(blockPos)) {
/* 57 */         getWorld().setBlockState(blockPos, AbstractFireBlock.getState((BlockView)getWorld(), blockPos));
/*    */       }
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void onCollision(HitResult hitResult) {
/* 65 */     super.onCollision(hitResult);
/* 66 */     if (!(getWorld()).isClient)
/* 67 */       discard(); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\projectile\SmallFireballEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */