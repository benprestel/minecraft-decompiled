/*    */ package net.minecraft.entity.ai.control;
/*    */ 
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class YawAdjustingLookControl
/*    */   extends LookControl
/*    */ {
/*    */   private final int yawAdjustThreshold;
/*    */   private static final int ADDED_PITCH = 10;
/*    */   private static final int ADDED_YAW = 20;
/*    */   
/*    */   public YawAdjustingLookControl(MobEntity entity, int yawAdjustThreshold) {
/* 17 */     super(entity);
/* 18 */     this.yawAdjustThreshold = yawAdjustThreshold;
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 23 */     if (this.lookAtTimer > 0) {
/* 24 */       this.lookAtTimer--;
/* 25 */       getTargetYaw().ifPresent(yaw -> this.entity.headYaw = changeAngle(this.entity.headYaw, yaw.floatValue() + 20.0F, this.maxYawChange));
/* 26 */       getTargetPitch().ifPresent(pitch -> this.entity.setPitch(changeAngle(this.entity.getPitch(), pitch.floatValue() + 10.0F, this.maxPitchChange)));
/*    */     } else {
/* 28 */       if (this.entity.getNavigation().isIdle()) {
/* 29 */         this.entity.setPitch(changeAngle(this.entity.getPitch(), 0.0F, 5.0F));
/*    */       }
/*    */       
/* 32 */       this.entity.headYaw = changeAngle(this.entity.headYaw, this.entity.bodyYaw, this.maxYawChange);
/*    */     } 
/*    */     
/* 35 */     float f = MathHelper.wrapDegrees(this.entity.headYaw - this.entity.bodyYaw);
/* 36 */     if (f < -this.yawAdjustThreshold) {
/* 37 */       this.entity.bodyYaw -= 4.0F;
/* 38 */     } else if (f > this.yawAdjustThreshold) {
/* 39 */       this.entity.bodyYaw += 4.0F;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\control\YawAdjustingLookControl.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */