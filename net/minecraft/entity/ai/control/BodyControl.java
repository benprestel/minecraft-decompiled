/*    */ package net.minecraft.entity.ai.control;
/*    */ 
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ 
/*    */ 
/*    */ public class BodyControl
/*    */   implements Control
/*    */ {
/*    */   private final MobEntity entity;
/*    */   private static final int BODY_KEEP_UP_THRESHOLD = 15;
/*    */   private static final int ROTATE_BODY_START_TICK = 10;
/*    */   private static final int ROTATION_INCREMENTS = 10;
/*    */   private int bodyAdjustTicks;
/*    */   private float lastHeadYaw;
/*    */   
/*    */   public BodyControl(MobEntity entity) {
/* 18 */     this.entity = entity;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void tick() {
/* 29 */     if (isMoving()) {
/* 30 */       this.entity.bodyYaw = this.entity.getYaw();
/* 31 */       keepUpHead();
/* 32 */       this.lastHeadYaw = this.entity.headYaw;
/* 33 */       this.bodyAdjustTicks = 0; return;
/*    */     } 
/* 35 */     if (isIndependent()) {
/* 36 */       if (Math.abs(this.entity.headYaw - this.lastHeadYaw) > 15.0F) {
/* 37 */         this.bodyAdjustTicks = 0;
/* 38 */         this.lastHeadYaw = this.entity.headYaw;
/* 39 */         keepUpBody();
/*    */       } else {
/* 41 */         this.bodyAdjustTicks++;
/* 42 */         if (this.bodyAdjustTicks > 10) {
/* 43 */           slowlyAdjustBody();
/*    */         }
/*    */       } 
/*    */     }
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private void keepUpBody() {
/* 55 */     this.entity.bodyYaw = MathHelper.clampAngle(this.entity.bodyYaw, this.entity.headYaw, this.entity.getMaxHeadRotation());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private void keepUpHead() {
/* 63 */     this.entity.headYaw = MathHelper.clampAngle(this.entity.headYaw, this.entity.bodyYaw, this.entity.getMaxHeadRotation());
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private void slowlyAdjustBody() {
/* 71 */     int i = this.bodyAdjustTicks - 10;
/* 72 */     float f = MathHelper.clamp(i / 10.0F, 0.0F, 1.0F);
/* 73 */     float g = this.entity.getMaxHeadRotation() * (1.0F - f);
/* 74 */     this.entity.bodyYaw = MathHelper.clampAngle(this.entity.bodyYaw, this.entity.headYaw, g);
/*    */   }
/*    */   
/*    */   private boolean isIndependent() {
/* 78 */     return !(this.entity.getFirstPassenger() instanceof MobEntity);
/*    */   }
/*    */   
/*    */   private boolean isMoving() {
/* 82 */     double d = this.entity.getX() - this.entity.lastX;
/* 83 */     double e = this.entity.getZ() - this.entity.lastZ;
/* 84 */     return (d * d + e * e > 2.500000277905201E-7D);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\control\BodyControl.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */