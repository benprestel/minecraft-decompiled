/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import java.util.EnumSet;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.world.Difficulty;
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
/*     */ class FireBeamGoal
/*     */   extends Goal
/*     */ {
/*     */   private final GuardianEntity guardian;
/*     */   private int beamTicks;
/*     */   private final boolean elder;
/*     */   
/*     */   public FireBeamGoal(GuardianEntity guardian) {
/* 354 */     this.guardian = guardian;
/* 355 */     this.elder = guardian instanceof ElderGuardianEntity;
/* 356 */     setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canStart() {
/* 361 */     LivingEntity livingEntity = this.guardian.getTarget();
/* 362 */     return (livingEntity != null && livingEntity.isAlive());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldContinue() {
/* 367 */     return (super.shouldContinue() && (this.elder || (this.guardian.getTarget() != null && this.guardian.squaredDistanceTo((Entity)this.guardian.getTarget()) > 9.0D)));
/*     */   }
/*     */ 
/*     */   
/*     */   public void start() {
/* 372 */     this.beamTicks = -10;
/* 373 */     this.guardian.getNavigation().stop();
/* 374 */     LivingEntity livingEntity = this.guardian.getTarget();
/* 375 */     if (livingEntity != null) {
/* 376 */       this.guardian.getLookControl().lookAt((Entity)livingEntity, 90.0F, 90.0F);
/*     */     }
/*     */     
/* 379 */     this.guardian.velocityDirty = true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void stop() {
/* 384 */     this.guardian.setBeamTarget(0);
/* 385 */     this.guardian.setTarget((LivingEntity)null);
/* 386 */     this.guardian.wanderGoal.ignoreChanceOnce();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldRunEveryTick() {
/* 391 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 396 */     LivingEntity livingEntity = this.guardian.getTarget();
/* 397 */     if (livingEntity == null)
/* 398 */       return;  this.guardian.getNavigation().stop();
/* 399 */     this.guardian.getLookControl().lookAt((Entity)livingEntity, 90.0F, 90.0F);
/* 400 */     if (!this.guardian.canSee((Entity)livingEntity)) {
/* 401 */       this.guardian.setTarget((LivingEntity)null); return;
/*     */     } 
/* 403 */     this.beamTicks++;
/* 404 */     if (this.beamTicks == 0) {
/* 405 */       this.guardian.setBeamTarget(livingEntity.getId());
/* 406 */       if (!this.guardian.isSilent()) {
/* 407 */         this.guardian.getWorld().sendEntityStatus((Entity)this.guardian, (byte)21);
/*     */       }
/* 409 */     } else if (this.beamTicks >= this.guardian.getWarmupTime()) {
/* 410 */       float f = 1.0F;
/* 411 */       if (this.guardian.getWorld().getDifficulty() == Difficulty.HARD) {
/* 412 */         f += 2.0F;
/*     */       }
/*     */       
/* 415 */       if (this.elder) {
/* 416 */         f += 2.0F;
/*     */       }
/*     */       
/* 419 */       ServerWorld serverWorld = getServerWorld((Entity)this.guardian);
/* 420 */       livingEntity.damage(serverWorld, this.guardian.getDamageSources().indirectMagic((Entity)this.guardian, (Entity)this.guardian), f);
/* 421 */       this.guardian.tryAttack(serverWorld, (Entity)livingEntity);
/* 422 */       this.guardian.setTarget((LivingEntity)null);
/*     */     } 
/*     */     
/* 425 */     super.tick();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\GuardianEntity$FireBeamGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */