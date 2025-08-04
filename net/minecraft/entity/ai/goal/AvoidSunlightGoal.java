/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import net.minecraft.entity.EquipmentSlot;
/*    */ import net.minecraft.entity.ai.NavigationConditions;
/*    */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*    */ import net.minecraft.entity.ai.pathing.MobNavigation;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.entity.mob.PathAwareEntity;
/*    */ 
/*    */ public class AvoidSunlightGoal extends Goal {
/*    */   public AvoidSunlightGoal(PathAwareEntity mob) {
/* 12 */     this.mob = mob;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canStart() {
/* 17 */     return (this.mob.getWorld().isDay() && this.mob.getEquippedStack(EquipmentSlot.HEAD).isEmpty() && NavigationConditions.hasMobNavigation((MobEntity)this.mob));
/*    */   }
/*    */   private final PathAwareEntity mob;
/*    */   
/*    */   public void start() {
/* 22 */     EntityNavigation entityNavigation = this.mob.getNavigation(); if (entityNavigation instanceof MobNavigation) { MobNavigation mobNavigation = (MobNavigation)entityNavigation;
/* 23 */       mobNavigation.setAvoidSunlight(true); }
/*    */   
/*    */   }
/*    */ 
/*    */   
/*    */   public void stop() {
/* 29 */     if (NavigationConditions.hasMobNavigation((MobEntity)this.mob)) { EntityNavigation entityNavigation = this.mob.getNavigation(); if (entityNavigation instanceof MobNavigation) { MobNavigation mobNavigation = (MobNavigation)entityNavigation;
/* 30 */         mobNavigation.setAvoidSunlight(false); }
/*    */        }
/*    */   
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\AvoidSunlightGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */