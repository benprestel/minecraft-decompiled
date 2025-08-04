/*    */ package net.minecraft.entity.mob;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityData;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.SpawnReason;
/*    */ import net.minecraft.entity.attribute.DefaultAttributeContainer;
/*    */ import net.minecraft.entity.attribute.EntityAttributes;
/*    */ import net.minecraft.entity.effect.StatusEffectInstance;
/*    */ import net.minecraft.entity.effect.StatusEffects;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.Difficulty;
/*    */ import net.minecraft.world.LocalDifficulty;
/*    */ import net.minecraft.world.ServerWorldAccess;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class CaveSpiderEntity extends SpiderEntity {
/*    */   public CaveSpiderEntity(EntityType<? extends CaveSpiderEntity> entityType, World world) {
/* 22 */     super((EntityType)entityType, world);
/*    */   }
/*    */   
/*    */   public static DefaultAttributeContainer.Builder createCaveSpiderAttributes() {
/* 26 */     return SpiderEntity.createSpiderAttributes().add(EntityAttributes.MAX_HEALTH, 12.0D);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean tryAttack(ServerWorld world, Entity target) {
/* 31 */     if (super.tryAttack(world, target)) {
/* 32 */       if (target instanceof LivingEntity) {
/* 33 */         int i = 0;
/* 34 */         if (getWorld().getDifficulty() == Difficulty.NORMAL) {
/* 35 */           i = 7;
/* 36 */         } else if (getWorld().getDifficulty() == Difficulty.HARD) {
/* 37 */           i = 15;
/*    */         } 
/*    */         
/* 40 */         if (i > 0) {
/* 41 */           ((LivingEntity)target).addStatusEffect(new StatusEffectInstance(StatusEffects.POISON, i * 20, 0), (Entity)this);
/*    */         }
/*    */       } 
/*    */       
/* 45 */       return true;
/*    */     } 
/* 47 */     return false;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, @Nullable EntityData entityData) {
/* 54 */     return entityData;
/*    */   }
/*    */ 
/*    */   
/*    */   public Vec3d getVehicleAttachmentPos(Entity vehicle) {
/* 59 */     return (vehicle.getWidth() <= getWidth()) ? new Vec3d(0.0D, 0.21875D * getScale(), 0.0D) : super.getVehicleAttachmentPos(vehicle);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\CaveSpiderEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */