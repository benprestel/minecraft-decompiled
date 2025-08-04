/*     */ package net.minecraft.entity.ai.control;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ 
/*     */ 
/*     */ public class LookControl
/*     */   implements Control
/*     */ {
/*     */   protected final MobEntity entity;
/*     */   protected float maxYawChange;
/*     */   protected float maxPitchChange;
/*     */   protected int lookAtTimer;
/*     */   protected double x;
/*     */   protected double y;
/*     */   protected double z;
/*     */   
/*     */   public LookControl(MobEntity entity) {
/*  22 */     this.entity = entity;
/*     */   }
/*     */   
/*     */   public void lookAt(Vec3d direction) {
/*  26 */     lookAt(direction.x, direction.y, direction.z);
/*     */   }
/*     */   
/*     */   public void lookAt(Entity entity) {
/*  30 */     lookAt(entity.getX(), entity.getEyeY(), entity.getZ());
/*     */   }
/*     */   
/*     */   public void lookAt(Entity entity, float maxYawChange, float maxPitchChange) {
/*  34 */     lookAt(entity.getX(), entity.getEyeY(), entity.getZ(), maxYawChange, maxPitchChange);
/*     */   }
/*     */   
/*     */   public void lookAt(double x, double y, double z) {
/*  38 */     lookAt(x, y, z, this.entity.getMaxLookYawChange(), this.entity.getMaxLookPitchChange());
/*     */   }
/*     */   
/*     */   public void lookAt(double x, double y, double z, float maxYawChange, float maxPitchChange) {
/*  42 */     this.x = x;
/*  43 */     this.y = y;
/*  44 */     this.z = z;
/*  45 */     this.maxYawChange = maxYawChange;
/*  46 */     this.maxPitchChange = maxPitchChange;
/*  47 */     this.lookAtTimer = 2;
/*     */   }
/*     */   
/*     */   public void tick() {
/*  51 */     if (shouldStayHorizontal()) {
/*  52 */       this.entity.setPitch(0.0F);
/*     */     }
/*     */     
/*  55 */     if (this.lookAtTimer > 0) {
/*  56 */       this.lookAtTimer--;
/*  57 */       getTargetYaw().ifPresent(yaw -> this.entity.headYaw = changeAngle(this.entity.headYaw, yaw.floatValue(), this.maxYawChange));
/*  58 */       getTargetPitch().ifPresent(pitch -> this.entity.setPitch(changeAngle(this.entity.getPitch(), pitch.floatValue(), this.maxPitchChange)));
/*     */     } else {
/*  60 */       this.entity.headYaw = changeAngle(this.entity.headYaw, this.entity.bodyYaw, 10.0F);
/*     */     } 
/*     */     
/*  63 */     clampHeadYaw();
/*     */   }
/*     */   
/*     */   protected void clampHeadYaw() {
/*  67 */     if (!this.entity.getNavigation().isIdle()) {
/*  68 */       this.entity.headYaw = MathHelper.clampAngle(this.entity.headYaw, this.entity.bodyYaw, this.entity.getMaxHeadRotation());
/*     */     }
/*     */   }
/*     */   
/*     */   protected boolean shouldStayHorizontal() {
/*  73 */     return true;
/*     */   }
/*     */   
/*     */   public boolean isLookingAtSpecificPosition() {
/*  77 */     return (this.lookAtTimer > 0);
/*     */   }
/*     */   
/*     */   public double getLookX() {
/*  81 */     return this.x;
/*     */   }
/*     */   
/*     */   public double getLookY() {
/*  85 */     return this.y;
/*     */   }
/*     */   
/*     */   public double getLookZ() {
/*  89 */     return this.z;
/*     */   }
/*     */   
/*     */   protected Optional<Float> getTargetPitch() {
/*  93 */     double d = this.x - this.entity.getX();
/*  94 */     double e = this.y - this.entity.getEyeY();
/*  95 */     double f = this.z - this.entity.getZ();
/*  96 */     double g = Math.sqrt(d * d + f * f);
/*  97 */     return (Math.abs(e) > 9.999999747378752E-6D || Math.abs(g) > 9.999999747378752E-6D) ? Optional.<Float>of(Float.valueOf((float)-(MathHelper.atan2(e, g) * 57.2957763671875D))) : Optional.<Float>empty();
/*     */   }
/*     */   
/*     */   protected Optional<Float> getTargetYaw() {
/* 101 */     double d = this.x - this.entity.getX();
/* 102 */     double e = this.z - this.entity.getZ();
/* 103 */     return (Math.abs(e) > 9.999999747378752E-6D || Math.abs(d) > 9.999999747378752E-6D) ? Optional.<Float>of(Float.valueOf((float)(MathHelper.atan2(e, d) * 57.2957763671875D) - 90.0F)) : Optional.<Float>empty();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\control\LookControl.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */