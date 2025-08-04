/*    */ package net.minecraft.entity;
/*    */ 
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LimbAnimator
/*    */ {
/*    */   private float lastSpeed;
/*    */   private float speed;
/*    */   private float animationProgress;
/*    */   private float timeScale = 1.0F;
/*    */   
/*    */   public void setSpeed(float speed) {
/* 25 */     this.speed = speed;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void updateLimbs(float targetSpeed, float speedChangeRate, float timeScale) {
/* 40 */     this.lastSpeed = this.speed;
/* 41 */     this.speed += (targetSpeed - this.speed) * speedChangeRate;
/* 42 */     this.animationProgress += this.speed;
/* 43 */     this.timeScale = timeScale;
/*    */   }
/*    */   
/*    */   public void reset() {
/* 47 */     this.lastSpeed = 0.0F;
/* 48 */     this.speed = 0.0F;
/* 49 */     this.animationProgress = 0.0F;
/*    */   }
/*    */   
/*    */   public float getSpeed() {
/* 53 */     return this.speed;
/*    */   }
/*    */   
/*    */   public float getAmplitude(float tickProgress) {
/* 57 */     return Math.min(MathHelper.lerp(tickProgress, this.lastSpeed, this.speed), 1.0F);
/*    */   }
/*    */   
/*    */   public float getAnimationProgress() {
/* 61 */     return this.animationProgress * this.timeScale;
/*    */   }
/*    */   
/*    */   public float getAnimationProgress(float tickProgress) {
/* 65 */     return (this.animationProgress - this.speed * (1.0F - tickProgress)) * this.timeScale;
/*    */   }
/*    */   
/*    */   public boolean isLimbMoving() {
/* 69 */     return (this.speed > 1.0E-5F);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\LimbAnimator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */