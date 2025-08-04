/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import java.util.EnumSet;
/*    */ import net.minecraft.entity.ai.NoPenaltyTargeting;
/*    */ import net.minecraft.entity.mob.PathAwareEntity;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ 
/*    */ public class GoToWalkTargetGoal
/*    */   extends Goal
/*    */ {
/*    */   private final PathAwareEntity mob;
/*    */   private double x;
/*    */   
/*    */   public GoToWalkTargetGoal(PathAwareEntity mob, double speed) {
/* 16 */     this.mob = mob;
/* 17 */     this.speed = speed;
/* 18 */     setControls(EnumSet.of(Goal.Control.MOVE));
/*    */   }
/*    */   private double y; private double z; private final double speed;
/*    */   
/*    */   public boolean canStart() {
/* 23 */     if (this.mob.isInPositionTargetRange()) {
/* 24 */       return false;
/*    */     }
/* 26 */     Vec3d vec3d = NoPenaltyTargeting.findTo(this.mob, 16, 7, Vec3d.ofBottomCenter((Vec3i)this.mob.getPositionTarget()), 1.5707963705062866D);
/* 27 */     if (vec3d == null) {
/* 28 */       return false;
/*    */     }
/* 30 */     this.x = vec3d.x;
/* 31 */     this.y = vec3d.y;
/* 32 */     this.z = vec3d.z;
/* 33 */     return true;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean shouldContinue() {
/* 40 */     return !this.mob.getNavigation().isIdle();
/*    */   }
/*    */ 
/*    */   
/*    */   public void start() {
/* 45 */     this.mob.getNavigation().startMovingTo(this.x, this.y, this.z, this.speed);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\GoToWalkTargetGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */