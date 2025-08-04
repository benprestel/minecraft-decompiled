/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import java.util.EnumSet;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ 
/*    */ public class AttackGoal
/*    */   extends Goal
/*    */ {
/*    */   private final MobEntity mob;
/*    */   private LivingEntity target;
/*    */   private int cooldown;
/*    */   
/*    */   public AttackGoal(MobEntity mob) {
/* 16 */     this.mob = mob;
/* 17 */     setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canStart() {
/* 22 */     LivingEntity livingEntity = this.mob.getTarget();
/* 23 */     if (livingEntity == null) {
/* 24 */       return false;
/*    */     }
/* 26 */     this.target = livingEntity;
/* 27 */     return true;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean shouldContinue() {
/* 33 */     if (!this.target.isAlive()) {
/* 34 */       return false;
/*    */     }
/* 36 */     return (this.mob.squaredDistanceTo((Entity)this.target) > 225.0D) ? false : ((!this.mob.getNavigation().isIdle() || canStart()));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void stop() {
/* 42 */     this.target = null;
/* 43 */     this.mob.getNavigation().stop();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean shouldRunEveryTick() {
/* 48 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 53 */     this.mob.getLookControl().lookAt((Entity)this.target, 30.0F, 30.0F);
/* 54 */     double d = (this.mob.getWidth() * 2.0F * this.mob.getWidth() * 2.0F);
/* 55 */     double e = this.mob.squaredDistanceTo(this.target.getX(), this.target.getY(), this.target.getZ());
/* 56 */     double f = 0.8D;
/* 57 */     if (e > d && e < 16.0D) {
/* 58 */       f = 1.33D;
/* 59 */     } else if (e < 225.0D) {
/* 60 */       f = 0.6D;
/*    */     } 
/*    */     
/* 63 */     this.mob.getNavigation().startMovingTo((Entity)this.target, f);
/* 64 */     this.cooldown = Math.max(this.cooldown - 1, 0);
/* 65 */     if (e > d)
/* 66 */       return;  if (this.cooldown > 0)
/* 67 */       return;  this.cooldown = 20;
/* 68 */     this.mob.tryAttack(getServerWorld((Entity)this.mob), (Entity)this.target);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\AttackGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */