/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import java.util.EnumSet;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.passive.MerchantEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ 
/*    */ public class StopFollowingCustomerGoal
/*    */   extends Goal {
/*    */   public StopFollowingCustomerGoal(MerchantEntity merchant) {
/* 11 */     this.merchant = merchant;
/* 12 */     setControls(EnumSet.of(Goal.Control.JUMP, Goal.Control.MOVE));
/*    */   }
/*    */   private final MerchantEntity merchant;
/*    */   
/*    */   public boolean canStart() {
/* 17 */     if (!this.merchant.isAlive())
/* 18 */       return false; 
/* 19 */     if (this.merchant.isTouchingWater())
/* 20 */       return false; 
/* 21 */     if (!this.merchant.isOnGround())
/* 22 */       return false; 
/* 23 */     if (this.merchant.velocityModified) {
/* 24 */       return false;
/*    */     }
/* 26 */     PlayerEntity playerEntity = this.merchant.getCustomer();
/* 27 */     if (playerEntity == null) {
/* 28 */       return false;
/*    */     }
/* 30 */     return (this.merchant.squaredDistanceTo((Entity)playerEntity) > 16.0D) ? false : ((playerEntity.currentScreenHandler != null));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void start() {
/* 37 */     this.merchant.getNavigation().stop();
/*    */   }
/*    */ 
/*    */   
/*    */   public void stop() {
/* 42 */     this.merchant.setCustomer(null);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\StopFollowingCustomerGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */