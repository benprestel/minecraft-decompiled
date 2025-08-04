/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import java.util.EnumSet;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.passive.TameableEntity;
/*    */ 
/*    */ public class SitGoal
/*    */   extends Goal {
/*    */   public SitGoal(TameableEntity tameable) {
/* 11 */     this.tameable = tameable;
/* 12 */     setControls(EnumSet.of(Goal.Control.JUMP, Goal.Control.MOVE));
/*    */   }
/*    */   private final TameableEntity tameable;
/*    */   
/*    */   public boolean shouldContinue() {
/* 17 */     return this.tameable.isSitting();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canStart() {
/* 22 */     boolean bl = this.tameable.isSitting();
/* 23 */     if (!bl && !this.tameable.isTamed())
/* 24 */       return false; 
/* 25 */     if (this.tameable.isTouchingWater())
/* 26 */       return false; 
/* 27 */     if (!this.tameable.isOnGround()) {
/* 28 */       return false;
/*    */     }
/* 30 */     LivingEntity livingEntity = this.tameable.getOwner();
/* 31 */     if (livingEntity == null || livingEntity.getWorld() != this.tameable.getWorld()) {
/* 32 */       return true;
/*    */     }
/* 34 */     return (this.tameable.squaredDistanceTo((Entity)livingEntity) < 144.0D && livingEntity.getAttacker() != null) ? false : bl;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void start() {
/* 41 */     this.tameable.getNavigation().stop();
/* 42 */     this.tameable.setInSittingPose(true);
/*    */   }
/*    */ 
/*    */   
/*    */   public void stop() {
/* 47 */     this.tameable.setInSittingPose(false);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\SitGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */