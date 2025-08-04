/*    */ package net.minecraft.entity.ai.goal;
/*    */ import java.util.EnumSet;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.TargetPredicate;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.entity.passive.TameableEntity;
/*    */ 
/*    */ public class TrackOwnerAttackerGoal extends TrackTargetGoal {
/*    */   private final TameableEntity tameable;
/*    */   private LivingEntity attacker;
/*    */   private int lastAttackedTime;
/*    */   
/*    */   public TrackOwnerAttackerGoal(TameableEntity tameable) {
/* 14 */     super((MobEntity)tameable, false);
/* 15 */     this.tameable = tameable;
/* 16 */     setControls(EnumSet.of(Goal.Control.TARGET));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canStart() {
/* 21 */     if (!this.tameable.isTamed() || this.tameable.isSitting())
/*    */     {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 31 */       return false; } 
/*    */     LivingEntity livingEntity = this.tameable.getOwner();
/*    */     if (livingEntity == null)
/*    */       return false; 
/*    */     this.attacker = livingEntity.getAttacker();
/*    */     int i = livingEntity.getLastAttackedTime();
/* 37 */     return (i != this.lastAttackedTime && canTrack(this.attacker, TargetPredicate.DEFAULT) && this.tameable.canAttackWithOwner(this.attacker, livingEntity)); } public void start() { this.mob.setTarget(this.attacker);
/* 38 */     LivingEntity livingEntity = this.tameable.getOwner();
/* 39 */     if (livingEntity != null) {
/* 40 */       this.lastAttackedTime = livingEntity.getLastAttackedTime();
/*    */     }
/*    */     
/* 43 */     super.start(); }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\TrackOwnerAttackerGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */