/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import java.util.EnumSet;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ 
/*    */ public class PounceAtTargetGoal
/*    */   extends Goal {
/*    */   private final MobEntity mob;
/*    */   
/*    */   public PounceAtTargetGoal(MobEntity mob, float velocity) {
/* 14 */     this.mob = mob;
/* 15 */     this.velocity = velocity;
/* 16 */     setControls(EnumSet.of(Goal.Control.JUMP, Goal.Control.MOVE));
/*    */   }
/*    */   private LivingEntity target; private final float velocity;
/*    */   
/*    */   public boolean canStart() {
/* 21 */     if (this.mob.hasControllingPassenger()) {
/* 22 */       return false;
/*    */     }
/* 24 */     this.target = this.mob.getTarget();
/* 25 */     if (this.target == null) {
/* 26 */       return false;
/*    */     }
/* 28 */     double d = this.mob.squaredDistanceTo((Entity)this.target);
/* 29 */     if (d < 4.0D || d > 16.0D) {
/* 30 */       return false;
/*    */     }
/* 32 */     return !this.mob.isOnGround() ? false : (!(this.mob.getRandom().nextInt(toGoalTicks(5)) != 0));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean shouldContinue() {
/* 40 */     return !this.mob.isOnGround();
/*    */   }
/*    */ 
/*    */   
/*    */   public void start() {
/* 45 */     Vec3d vec3d = this.mob.getVelocity();
/* 46 */     Vec3d vec3d2 = new Vec3d(this.target.getX() - this.mob.getX(), 0.0D, this.target.getZ() - this.mob.getZ());
/* 47 */     if (vec3d2.lengthSquared() > 1.0E-7D) {
/* 48 */       vec3d2 = vec3d2.normalize().multiply(0.4D).add(vec3d.multiply(0.2D));
/*    */     }
/*    */     
/* 51 */     this.mob.setVelocity(vec3d2.x, this.velocity, vec3d2.z);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\PounceAtTargetGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */