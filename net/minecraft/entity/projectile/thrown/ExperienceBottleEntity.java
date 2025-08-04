/*    */ package net.minecraft.entity.projectile.thrown;
/*    */ 
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.ExperienceOrbEntity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.hit.BlockHitResult;
/*    */ import net.minecraft.util.hit.HitResult;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class ExperienceBottleEntity
/*    */   extends ThrownItemEntity {
/*    */   public ExperienceBottleEntity(EntityType<? extends ExperienceBottleEntity> entityType, World world) {
/* 18 */     super((EntityType)entityType, world);
/*    */   }
/*    */   
/*    */   public ExperienceBottleEntity(World world, LivingEntity owner, ItemStack stack) {
/* 22 */     super(EntityType.EXPERIENCE_BOTTLE, owner, world, stack);
/*    */   }
/*    */   
/*    */   public ExperienceBottleEntity(World world, double x, double y, double z, ItemStack stack) {
/* 26 */     super(EntityType.EXPERIENCE_BOTTLE, x, y, z, world, stack);
/*    */   }
/*    */ 
/*    */   
/*    */   protected Item getDefaultItem() {
/* 31 */     return Items.EXPERIENCE_BOTTLE;
/*    */   }
/*    */ 
/*    */   
/*    */   protected double getGravity() {
/* 36 */     return 0.07D;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onCollision(HitResult hitResult) {
/* 41 */     super.onCollision(hitResult);
/* 42 */     World world = getWorld(); if (world instanceof ServerWorld) { ServerWorld serverWorld = (ServerWorld)world;
/* 43 */       serverWorld.syncWorldEvent(2002, getBlockPos(), -13083194);
/* 44 */       int i = 3 + serverWorld.random.nextInt(5) + serverWorld.random.nextInt(5);
/* 45 */       if (hitResult instanceof BlockHitResult) { BlockHitResult blockHitResult = (BlockHitResult)hitResult;
/* 46 */         Vec3d vec3d = blockHitResult.getSide().getDoubleVector();
/* 47 */         ExperienceOrbEntity.spawn(serverWorld, hitResult.getPos(), vec3d, i); }
/*    */       else
/* 49 */       { ExperienceOrbEntity.spawn(serverWorld, hitResult.getPos(), getVelocity().multiply(-1.0D), i); }
/*    */ 
/*    */       
/* 52 */       discard(); }
/*    */   
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\projectile\thrown\ExperienceBottleEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */