/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.passive.TameableShoulderEntity;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ 
/*    */ public class SitOnOwnerShoulderGoal extends Goal {
/*    */   private final TameableShoulderEntity tameable;
/*    */   
/*    */   public SitOnOwnerShoulderGoal(TameableShoulderEntity tameable) {
/* 11 */     this.tameable = tameable;
/*    */   }
/*    */   private boolean mounted;
/*    */   
/*    */   public boolean canStart() {
/* 16 */     LivingEntity livingEntity = this.tameable.getOwner(); if (livingEntity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)livingEntity;
/*    */ 
/*    */       
/* 19 */       boolean bl = (!serverPlayerEntity.isSpectator() && !(serverPlayerEntity.getAbilities()).flying && !serverPlayerEntity.isTouchingWater() && !serverPlayerEntity.inPowderSnow);
/*    */ 
/*    */ 
/*    */       
/* 23 */       return (!this.tameable.isSitting() && bl && this.tameable.isReadyToSitOnPlayer()); }
/*    */     
/*    */     return false;
/*    */   }
/*    */   
/*    */   public boolean canStop() {
/* 29 */     return !this.mounted;
/*    */   }
/*    */ 
/*    */   
/*    */   public void start() {
/* 34 */     this.mounted = false;
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 39 */     if (this.mounted || this.tameable.isInSittingPose() || this.tameable.isLeashed())
/* 40 */       return;  LivingEntity livingEntity = this.tameable.getOwner(); if (livingEntity instanceof ServerPlayerEntity) { ServerPlayerEntity serverPlayerEntity = (ServerPlayerEntity)livingEntity;
/* 41 */       if (this.tameable.getBoundingBox().intersects(serverPlayerEntity.getBoundingBox()))
/* 42 */         this.mounted = this.tameable.mountOnto(serverPlayerEntity);  }
/*    */   
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\SitOnOwnerShoulderGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */