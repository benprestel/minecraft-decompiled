/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import java.util.EnumSet;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class ChargeTargetGoal
/*     */   extends Goal
/*     */ {
/*     */   public ChargeTargetGoal(VexEntity vexEntity) {
/* 217 */     setControls(EnumSet.of(Goal.Control.MOVE));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canStart() {
/* 222 */     LivingEntity livingEntity = this.field_7412.getTarget();
/* 223 */     if (livingEntity != null && livingEntity.isAlive() && !this.field_7412.getMoveControl().isMoving() && VexEntity.method_7183(this.field_7412).nextInt(toGoalTicks(7)) == 0)
/* 224 */       return (this.field_7412.squaredDistanceTo((Entity)livingEntity) > 4.0D); 
/* 225 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldContinue() {
/* 230 */     return (this.field_7412.getMoveControl().isMoving() && this.field_7412.isCharging() && this.field_7412.getTarget() != null && this.field_7412.getTarget().isAlive());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void start() {
/* 238 */     LivingEntity livingEntity = this.field_7412.getTarget();
/* 239 */     if (livingEntity != null) {
/* 240 */       Vec3d vec3d = livingEntity.getEyePos();
/* 241 */       VexEntity.method_7174(this.field_7412).moveTo(vec3d.x, vec3d.y, vec3d.z, 1.0D);
/*     */     } 
/*     */     
/* 244 */     this.field_7412.setCharging(true);
/* 245 */     this.field_7412.playSound(SoundEvents.ENTITY_VEX_CHARGE, 1.0F, 1.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   public void stop() {
/* 250 */     this.field_7412.setCharging(false);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldRunEveryTick() {
/* 255 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 260 */     LivingEntity livingEntity = this.field_7412.getTarget();
/* 261 */     if (livingEntity == null)
/* 262 */       return;  if (this.field_7412.getBoundingBox().intersects(livingEntity.getBoundingBox())) {
/* 263 */       this.field_7412.tryAttack(castToServerWorld(this.field_7412.getWorld()), (Entity)livingEntity);
/* 264 */       this.field_7412.setCharging(false);
/*     */     } else {
/* 266 */       double d = this.field_7412.squaredDistanceTo((Entity)livingEntity);
/* 267 */       if (d < 9.0D) {
/* 268 */         Vec3d vec3d = livingEntity.getEyePos();
/* 269 */         VexEntity.method_7175(this.field_7412).moveTo(vec3d.x, vec3d.y, vec3d.z, 1.0D);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\VexEntity$ChargeTargetGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */