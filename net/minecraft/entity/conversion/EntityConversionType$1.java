/*    */ package net.minecraft.entity.conversion;
/*    */ 
/*    */ import java.util.Objects;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EquipmentSlot;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ enum null
/*    */ {
/*    */   void setUpNewEntity(MobEntity oldEntity, MobEntity newEntity, EntityConversionContext context) {
/* 22 */     Entity entity = oldEntity.getFirstPassenger();
/* 23 */     newEntity.copyPositionAndRotation((Entity)oldEntity);
/* 24 */     newEntity.setVelocity(oldEntity.getVelocity());
/* 25 */     if (entity != null) {
/* 26 */       entity.stopRiding();
/* 27 */       entity.ridingCooldown = 0;
/*    */       
/* 29 */       for (Entity entity1 : newEntity.getPassengerList()) {
/* 30 */         entity1.stopRiding();
/* 31 */         entity1.remove(Entity.RemovalReason.DISCARDED);
/*    */       } 
/*    */       
/* 34 */       entity.startRiding((Entity)newEntity);
/*    */     } 
/*    */     
/* 37 */     Entity entity3 = oldEntity.getVehicle();
/* 38 */     if (entity3 != null) {
/* 39 */       oldEntity.stopRiding();
/* 40 */       newEntity.startRiding(entity3);
/*    */     } 
/*    */     
/* 43 */     if (context.keepEquipment()) {
/* 44 */       for (EquipmentSlot equipmentSlot : EquipmentSlot.VALUES) {
/* 45 */         ItemStack itemStack = oldEntity.getEquippedStack(equipmentSlot);
/* 46 */         if (!itemStack.isEmpty()) {
/* 47 */           newEntity.equipStack(equipmentSlot, itemStack.copyAndEmpty());
/* 48 */           newEntity.setEquipmentDropChance(equipmentSlot, oldEntity.getEquipmentDropChances().get(equipmentSlot));
/*    */         } 
/*    */       } 
/*    */     }
/*    */     
/* 53 */     newEntity.fallDistance = oldEntity.fallDistance;
/* 54 */     newEntity.setFlag(7, oldEntity.isGliding());
/* 55 */     newEntity.playerHitTimer = oldEntity.playerHitTimer;
/* 56 */     newEntity.hurtTime = oldEntity.hurtTime;
/* 57 */     newEntity.bodyYaw = oldEntity.bodyYaw;
/* 58 */     newEntity.setOnGround(oldEntity.isOnGround());
/* 59 */     Objects.requireNonNull(newEntity); oldEntity.getSleepingPosition().ifPresent(newEntity::setSleepingPosition);
/* 60 */     Entity entity2 = oldEntity.getLeashHolder();
/* 61 */     if (entity2 != null) {
/* 62 */       newEntity.attachLeash(entity2, true);
/*    */     }
/*    */     
/* 65 */     copyData(oldEntity, newEntity, context);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\conversion\EntityConversionType$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */