/*    */ package net.minecraft.entity.mob;
/*    */ 
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ 
/*    */ public class ElytraFlightController {
/*    */   private static final float field_54084 = 0.2617994F;
/*    */   private static final float field_54085 = -0.2617994F;
/*    */   private float leftWingPitch;
/*    */   private float leftWingYaw;
/*    */   private float leftWingRoll;
/*    */   private float lastLeftWingPitch;
/*    */   private float lastLeftWingYaw;
/*    */   private float lastLeftWingRoll;
/*    */   private final LivingEntity entity;
/*    */   
/*    */   public ElytraFlightController(LivingEntity entity) {
/* 19 */     this.entity = entity;
/*    */   }
/*    */   public void update() {
/*    */     float g, h, i;
/* 23 */     this.lastLeftWingPitch = this.leftWingPitch;
/* 24 */     this.lastLeftWingYaw = this.leftWingYaw;
/* 25 */     this.lastLeftWingRoll = this.leftWingRoll;
/*    */ 
/*    */ 
/*    */     
/* 29 */     if (this.entity.isGliding()) {
/* 30 */       float f = 1.0F;
/* 31 */       Vec3d vec3d = this.entity.getVelocity();
/* 32 */       if (vec3d.y < 0.0D) {
/* 33 */         Vec3d vec3d2 = vec3d.normalize();
/* 34 */         f = 1.0F - (float)Math.pow(-vec3d2.y, 1.5D);
/*    */       } 
/*    */       
/* 37 */       g = MathHelper.lerp(f, 0.2617994F, 0.34906584F);
/* 38 */       h = MathHelper.lerp(f, -0.2617994F, -1.5707964F);
/* 39 */       i = 0.0F;
/* 40 */     } else if (this.entity.isInSneakingPose()) {
/* 41 */       g = 0.6981317F;
/* 42 */       h = -0.7853982F;
/* 43 */       i = 0.08726646F;
/*    */     } else {
/* 45 */       g = 0.2617994F;
/* 46 */       h = -0.2617994F;
/* 47 */       i = 0.0F;
/*    */     } 
/*    */     
/* 50 */     this.leftWingPitch += (g - this.leftWingPitch) * 0.3F;
/* 51 */     this.leftWingYaw += (i - this.leftWingYaw) * 0.3F;
/* 52 */     this.leftWingRoll += (h - this.leftWingRoll) * 0.3F;
/*    */   }
/*    */   
/*    */   public float leftWingPitch(float tickProgress) {
/* 56 */     return MathHelper.lerp(tickProgress, this.lastLeftWingPitch, this.leftWingPitch);
/*    */   }
/*    */   
/*    */   public float leftWingYaw(float tickProgress) {
/* 60 */     return MathHelper.lerp(tickProgress, this.lastLeftWingYaw, this.leftWingYaw);
/*    */   }
/*    */   
/*    */   public float leftWingRoll(float tickProgress) {
/* 64 */     return MathHelper.lerp(tickProgress, this.lastLeftWingRoll, this.leftWingRoll);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\ElytraFlightController.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */