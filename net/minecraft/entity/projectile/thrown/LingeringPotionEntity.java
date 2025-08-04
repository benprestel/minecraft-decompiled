/*    */ package net.minecraft.entity.projectile.thrown;
/*    */ import net.minecraft.entity.AreaEffectCloudEntity;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.hit.HitResult;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class LingeringPotionEntity extends PotionEntity {
/*    */   public LingeringPotionEntity(EntityType<? extends LingeringPotionEntity> entityType, World world) {
/* 15 */     super((EntityType)entityType, world);
/*    */   }
/*    */   
/*    */   public LingeringPotionEntity(World world, LivingEntity owner, ItemStack stack) {
/* 19 */     super(EntityType.LINGERING_POTION, world, owner, stack);
/*    */   }
/*    */   
/*    */   public LingeringPotionEntity(World world, double x, double y, double z, ItemStack stack) {
/* 23 */     super(EntityType.LINGERING_POTION, world, x, y, z, stack);
/*    */   }
/*    */ 
/*    */   
/*    */   protected Item getDefaultItem() {
/* 28 */     return Items.LINGERING_POTION;
/*    */   }
/*    */ 
/*    */   
/*    */   public void spawnAreaEffectCloud(ServerWorld world, ItemStack stack, HitResult hitResult) {
/* 33 */     AreaEffectCloudEntity areaEffectCloudEntity = new AreaEffectCloudEntity(getWorld(), getX(), getY(), getZ());
/* 34 */     Entity entity = getOwner(); if (entity instanceof LivingEntity) { LivingEntity livingEntity = (LivingEntity)entity;
/* 35 */       areaEffectCloudEntity.setOwner(livingEntity); }
/*    */ 
/*    */     
/* 38 */     areaEffectCloudEntity.setRadius(3.0F);
/* 39 */     areaEffectCloudEntity.setRadiusOnUse(-0.5F);
/* 40 */     areaEffectCloudEntity.setDuration(600);
/* 41 */     areaEffectCloudEntity.setWaitTime(10);
/* 42 */     areaEffectCloudEntity.setRadiusGrowth(-areaEffectCloudEntity.getRadius() / areaEffectCloudEntity.getDuration());
/* 43 */     areaEffectCloudEntity.copyComponentsFrom(stack);
/* 44 */     world.spawnEntity((Entity)areaEffectCloudEntity);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\projectile\thrown\LingeringPotionEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */