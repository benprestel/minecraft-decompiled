/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.entity.passive.MerchantEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ 
/*    */ public class LookAtCustomerGoal extends LookAtEntityGoal {
/*    */   public LookAtCustomerGoal(MerchantEntity merchant) {
/* 10 */     super((MobEntity)merchant, (Class)PlayerEntity.class, 8.0F);
/* 11 */     this.merchant = merchant;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canStart() {
/* 16 */     if (this.merchant.hasCustomer()) {
/* 17 */       this.target = (Entity)this.merchant.getCustomer();
/* 18 */       return true;
/*    */     } 
/* 20 */     return false;
/*    */   }
/*    */   
/*    */   private final MerchantEntity merchant;
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\LookAtCustomerGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */