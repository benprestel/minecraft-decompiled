/*    */ package net.minecraft.entity.projectile.thrown;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.particle.ItemStackParticleEffect;
/*    */ import net.minecraft.particle.ParticleEffect;
/*    */ import net.minecraft.particle.ParticleTypes;
/*    */ import net.minecraft.util.hit.EntityHitResult;
/*    */ import net.minecraft.util.hit.HitResult;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class SnowballEntity
/*    */   extends ThrownItemEntity
/*    */ {
/*    */   public SnowballEntity(EntityType<? extends SnowballEntity> entityType, World world) {
/* 20 */     super((EntityType)entityType, world);
/*    */   }
/*    */   
/*    */   public SnowballEntity(World world, LivingEntity owner, ItemStack stack) {
/* 24 */     super(EntityType.SNOWBALL, owner, world, stack);
/*    */   }
/*    */   
/*    */   public SnowballEntity(World world, double x, double y, double z, ItemStack stack) {
/* 28 */     super(EntityType.SNOWBALL, x, y, z, world, stack);
/*    */   }
/*    */ 
/*    */   
/*    */   protected Item getDefaultItem() {
/* 33 */     return Items.SNOWBALL;
/*    */   }
/*    */   
/*    */   private ParticleEffect getParticleParameters() {
/* 37 */     ItemStack itemStack = getStack();
/* 38 */     return itemStack.isEmpty() ? (ParticleEffect)ParticleTypes.ITEM_SNOWBALL : (ParticleEffect)new ItemStackParticleEffect(ParticleTypes.ITEM, itemStack);
/*    */   }
/*    */ 
/*    */   
/*    */   public void handleStatus(byte status) {
/* 43 */     if (status == 3) {
/* 44 */       ParticleEffect particleEffect = getParticleParameters();
/*    */       
/* 46 */       for (int i = 0; i < 8; i++) {
/* 47 */         getWorld().addParticleClient(particleEffect, getX(), getY(), getZ(), 0.0D, 0.0D, 0.0D);
/*    */       }
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onEntityHit(EntityHitResult entityHitResult) {
/* 54 */     super.onEntityHit(entityHitResult);
/* 55 */     Entity entity = entityHitResult.getEntity();
/* 56 */     int i = (entity instanceof net.minecraft.entity.mob.BlazeEntity) ? 3 : 0;
/* 57 */     entity.serverDamage(getDamageSources().thrown((Entity)this, getOwner()), i);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onCollision(HitResult hitResult) {
/* 62 */     super.onCollision(hitResult);
/* 63 */     if (!(getWorld()).isClient) {
/* 64 */       getWorld().sendEntityStatus((Entity)this, (byte)3);
/* 65 */       discard();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\projectile\thrown\SnowballEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */