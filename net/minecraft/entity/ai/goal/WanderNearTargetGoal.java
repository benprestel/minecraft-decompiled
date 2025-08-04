/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import java.util.EnumSet;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.NoPenaltyTargeting;
/*    */ import net.minecraft.entity.mob.PathAwareEntity;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ public class WanderNearTargetGoal
/*    */   extends Goal
/*    */ {
/*    */   private final PathAwareEntity mob;
/*    */   @Nullable
/*    */   private LivingEntity target;
/*    */   private double x;
/*    */   
/*    */   public WanderNearTargetGoal(PathAwareEntity mob, double speed, float maxDistance) {
/* 21 */     this.mob = mob;
/* 22 */     this.speed = speed;
/* 23 */     this.maxDistance = maxDistance;
/* 24 */     setControls(EnumSet.of(Goal.Control.MOVE));
/*    */   }
/*    */   private double y; private double z; private final double speed; private final float maxDistance;
/*    */   
/*    */   public boolean canStart() {
/* 29 */     this.target = this.mob.getTarget();
/* 30 */     if (this.target == null)
/* 31 */       return false; 
/* 32 */     if (this.target.squaredDistanceTo((Entity)this.mob) > (this.maxDistance * this.maxDistance)) {
/* 33 */       return false;
/*    */     }
/* 35 */     Vec3d vec3d = NoPenaltyTargeting.findTo(this.mob, 16, 7, this.target.getPos(), 1.5707963705062866D);
/* 36 */     if (vec3d == null) {
/* 37 */       return false;
/*    */     }
/* 39 */     this.x = vec3d.x;
/* 40 */     this.y = vec3d.y;
/* 41 */     this.z = vec3d.z;
/* 42 */     return true;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean shouldContinue() {
/* 49 */     return (!this.mob.getNavigation().isIdle() && this.target.isAlive() && this.target.squaredDistanceTo((Entity)this.mob) < (this.maxDistance * this.maxDistance));
/*    */   }
/*    */ 
/*    */   
/*    */   public void stop() {
/* 54 */     this.target = null;
/*    */   }
/*    */ 
/*    */   
/*    */   public void start() {
/* 59 */     this.mob.getNavigation().startMovingTo(this.x, this.y, this.z, this.speed);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\WanderNearTargetGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */