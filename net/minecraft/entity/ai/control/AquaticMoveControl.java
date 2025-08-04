/*    */ package net.minecraft.entity.ai.control;
/*    */ 
/*    */ import net.minecraft.entity.attribute.EntityAttributes;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ 
/*    */ public class AquaticMoveControl extends MoveControl {
/*    */   private static final float field_40123 = 10.0F;
/*    */   private static final float field_40124 = 60.0F;
/*    */   private final int pitchChange;
/*    */   private final int yawChange;
/*    */   private final float speedInWater;
/*    */   private final float speedInAir;
/*    */   private final boolean buoyant;
/*    */   
/*    */   public AquaticMoveControl(MobEntity entity, int pitchChange, int yawChange, float speedInWater, float speedInAir, boolean buoyant) {
/* 17 */     super(entity);
/* 18 */     this.pitchChange = pitchChange;
/* 19 */     this.yawChange = yawChange;
/* 20 */     this.speedInWater = speedInWater;
/* 21 */     this.speedInAir = speedInAir;
/* 22 */     this.buoyant = buoyant;
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 27 */     if (this.buoyant && this.entity.isTouchingWater()) {
/* 28 */       this.entity.setVelocity(this.entity.getVelocity().add(0.0D, 0.005D, 0.0D));
/*    */     }
/*    */     
/* 31 */     if (this.state != MoveControl.State.MOVE_TO || this.entity.getNavigation().isIdle()) {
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 64 */       this.entity.setMovementSpeed(0.0F);
/* 65 */       this.entity.setSidewaysSpeed(0.0F);
/* 66 */       this.entity.setUpwardSpeed(0.0F);
/* 67 */       this.entity.setForwardSpeed(0.0F); return;
/*    */     }  double d = this.targetX - this.entity.getX(); double e = this.targetY - this.entity.getY(); double f = this.targetZ - this.entity.getZ(); double g = d * d + e * e + f * f; if (g < 2.500000277905201E-7D) { this.entity.setForwardSpeed(0.0F); return; }
/*    */      float h = (float)(MathHelper.atan2(f, d) * 57.2957763671875D) - 90.0F; this.entity.setYaw(wrapDegrees(this.entity.getYaw(), h, this.yawChange)); this.entity.bodyYaw = this.entity.getYaw(); this.entity.headYaw = this.entity.getYaw(); float i = (float)(this.speed * this.entity.getAttributeValue(EntityAttributes.MOVEMENT_SPEED)); if (this.entity.isTouchingWater()) { this.entity.setMovementSpeed(i * this.speedInWater); double j = Math.sqrt(d * d + f * f); if (Math.abs(e) > 9.999999747378752E-6D || Math.abs(j) > 9.999999747378752E-6D) { float f1 = -((float)(MathHelper.atan2(e, j) * 57.2957763671875D)); f1 = MathHelper.clamp(MathHelper.wrapDegrees(f1), -this.pitchChange, this.pitchChange); this.entity.setPitch(changeAngle(this.entity.getPitch(), f1, 5.0F)); }
/*    */        float k = MathHelper.cos(this.entity.getPitch() * 0.017453292F); float l = MathHelper.sin(this.entity.getPitch() * 0.017453292F); this.entity.forwardSpeed = k * i; this.entity.upwardSpeed = -l * i; }
/*    */     else { float m = Math.abs(MathHelper.wrapDegrees(this.entity.getYaw() - h)); float n = method_45335(m); this.entity.setMovementSpeed(i * this.speedInAir * n); }
/* 72 */      } private static float method_45335(float f) { return 1.0F - MathHelper.clamp((f - 10.0F) / 50.0F, 0.0F, 1.0F); }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\control\AquaticMoveControl.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */