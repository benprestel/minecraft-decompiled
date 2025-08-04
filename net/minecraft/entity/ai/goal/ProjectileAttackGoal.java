/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import java.util.EnumSet;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.RangedAttackMob;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ProjectileAttackGoal
/*    */   extends Goal
/*    */ {
/*    */   private final MobEntity mob;
/*    */   private final RangedAttackMob owner;
/*    */   @Nullable
/*    */   private LivingEntity target;
/*    */   
/*    */   public ProjectileAttackGoal(RangedAttackMob mob, double mobSpeed, int intervalTicks, float maxShootRange) {
/* 24 */     this(mob, mobSpeed, intervalTicks, intervalTicks, maxShootRange);
/*    */   }
/*    */   private final double mobSpeed; private int seenTargetTicks;
/*    */   private final int minIntervalTicks;
/* 28 */   private int updateCountdownTicks = -1; public ProjectileAttackGoal(RangedAttackMob mob, double mobSpeed, int minIntervalTicks, int maxIntervalTicks, float maxShootRange) { if (!(mob instanceof LivingEntity)) {
/* 29 */       throw new IllegalArgumentException("ArrowAttackGoal requires Mob implements RangedAttackMob");
/*    */     }
/* 31 */     this.owner = mob;
/* 32 */     this.mob = (MobEntity)mob;
/* 33 */     this.mobSpeed = mobSpeed;
/* 34 */     this.minIntervalTicks = minIntervalTicks;
/* 35 */     this.maxIntervalTicks = maxIntervalTicks;
/* 36 */     this.maxShootRange = maxShootRange;
/* 37 */     this.squaredMaxShootRange = maxShootRange * maxShootRange;
/* 38 */     setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK)); }
/*    */   
/*    */   private final int maxIntervalTicks; private final float maxShootRange;
/*    */   private final float squaredMaxShootRange;
/*    */   
/*    */   public boolean canStart() {
/* 44 */     LivingEntity livingEntity = this.mob.getTarget();
/* 45 */     if (livingEntity == null || !livingEntity.isAlive())
/*    */     {
/*    */ 
/*    */       
/* 49 */       return false; } 
/*    */     this.target = livingEntity;
/*    */     return true;
/*    */   }
/*    */   
/*    */   public boolean shouldContinue() {
/* 55 */     return (canStart() || (this.target.isAlive() && !this.mob.getNavigation().isIdle()));
/*    */   }
/*    */ 
/*    */   
/*    */   public void stop() {
/* 60 */     this.target = null;
/* 61 */     this.seenTargetTicks = 0;
/* 62 */     this.updateCountdownTicks = -1;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean shouldRunEveryTick() {
/* 67 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 72 */     double d = this.mob.squaredDistanceTo(this.target.getX(), this.target.getY(), this.target.getZ());
/* 73 */     boolean bl = this.mob.getVisibilityCache().canSee((Entity)this.target);
/* 74 */     if (bl) {
/* 75 */       this.seenTargetTicks++;
/*    */     } else {
/* 77 */       this.seenTargetTicks = 0;
/*    */     } 
/*    */     
/* 80 */     if (d > this.squaredMaxShootRange || this.seenTargetTicks < 5) {
/*    */ 
/*    */       
/* 83 */       this.mob.getNavigation().startMovingTo((Entity)this.target, this.mobSpeed);
/*    */     } else {
/*    */       this.mob.getNavigation().stop();
/* 86 */     }  this.mob.getLookControl().lookAt((Entity)this.target, 30.0F, 30.0F);
/* 87 */     if (--this.updateCountdownTicks == 0) {
/* 88 */       if (!bl) {
/*    */         return;
/*    */       }
/*    */       
/* 92 */       float f = (float)Math.sqrt(d) / this.maxShootRange;
/* 93 */       float g = MathHelper.clamp(f, 0.1F, 1.0F);
/* 94 */       this.owner.shootAt(this.target, g);
/* 95 */       this.updateCountdownTicks = MathHelper.floor(f * (this.maxIntervalTicks - this.minIntervalTicks) + this.minIntervalTicks);
/* 96 */     } else if (this.updateCountdownTicks < 0) {
/* 97 */       this.updateCountdownTicks = MathHelper.floor(MathHelper.lerp(Math.sqrt(d) / this.maxShootRange, this.minIntervalTicks, this.maxIntervalTicks));
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\ProjectileAttackGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */