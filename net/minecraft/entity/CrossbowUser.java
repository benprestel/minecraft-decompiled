/*    */ package net.minecraft.entity;
/*    */ 
/*    */ import net.minecraft.entity.ai.RangedAttackMob;
/*    */ import net.minecraft.entity.projectile.ProjectileUtil;
/*    */ import net.minecraft.item.CrossbowItem;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.util.Hand;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface CrossbowUser
/*    */   extends RangedAttackMob
/*    */ {
/*    */   void setCharging(boolean paramBoolean);
/*    */   
/*    */   default void shoot(LivingEntity entity, float speed) {
/* 20 */     Hand hand = ProjectileUtil.getHandPossiblyHolding(entity, Items.CROSSBOW);
/* 21 */     ItemStack itemStack = entity.getStackInHand(hand);
/* 22 */     Item item = itemStack.getItem(); if (item instanceof CrossbowItem) { CrossbowItem crossbowItem = (CrossbowItem)item;
/* 23 */       crossbowItem.shootAll(entity.getWorld(), entity, hand, itemStack, speed, (14 - entity.getWorld().getDifficulty().getId() * 4), getTarget()); }
/*    */ 
/*    */     
/* 26 */     postShoot();
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   LivingEntity getTarget();
/*    */   
/*    */   void postShoot();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\CrossbowUser.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */