/*     */ package net.minecraft.entity.ai.goal;
/*     */ import java.util.EnumSet;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.RangedAttackMob;
/*     */ import net.minecraft.entity.mob.HostileEntity;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.entity.projectile.ProjectileUtil;
/*     */ import net.minecraft.item.BowItem;
/*     */ import net.minecraft.item.Items;
/*     */ 
/*     */ public class BowAttackGoal<T extends HostileEntity & RangedAttackMob> extends Goal {
/*     */   private final T actor;
/*     */   private final double speed;
/*     */   private int attackInterval;
/*     */   private final float squaredRange;
/*     */   private int cooldown;
/*     */   private int targetSeeingTicker;
/*     */   private boolean movingToLeft;
/*     */   private boolean backward;
/*     */   private int combatTicks;
/*     */   
/*     */   public BowAttackGoal(T actor, double speed, int attackInterval, float range) {
/*  24 */     this.cooldown = -1; this.combatTicks = -1; this.actor = actor;
/*  25 */     this.speed = speed;
/*  26 */     this.attackInterval = attackInterval;
/*  27 */     this.squaredRange = range * range;
/*  28 */     setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK));
/*     */   }
/*     */   
/*     */   public void setAttackInterval(int attackInterval) {
/*  32 */     this.attackInterval = attackInterval;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canStart() {
/*  37 */     return (this.actor.getTarget() == null) ? false : isHoldingBow();
/*     */   }
/*     */   
/*     */   protected boolean isHoldingBow() {
/*  41 */     return this.actor.isHolding(Items.BOW);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldContinue() {
/*  46 */     return ((canStart() || !this.actor.getNavigation().isIdle()) && isHoldingBow());
/*     */   }
/*     */ 
/*     */   
/*     */   public void start() {
/*  51 */     super.start();
/*  52 */     this.actor.setAttacking(true);
/*     */   }
/*     */ 
/*     */   
/*     */   public void stop() {
/*  57 */     super.stop();
/*  58 */     this.actor.setAttacking(false);
/*  59 */     this.targetSeeingTicker = 0;
/*  60 */     this.cooldown = -1;
/*  61 */     this.actor.clearActiveItem();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldRunEveryTick() {
/*  66 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/*  71 */     LivingEntity livingEntity = this.actor.getTarget();
/*  72 */     if (livingEntity == null)
/*  73 */       return;  double d = this.actor.squaredDistanceTo(livingEntity.getX(), livingEntity.getY(), livingEntity.getZ());
/*  74 */     boolean bl = this.actor.getVisibilityCache().canSee((Entity)livingEntity);
/*  75 */     boolean bl2 = (this.targetSeeingTicker > 0);
/*  76 */     if (bl != bl2) {
/*  77 */       this.targetSeeingTicker = 0;
/*     */     }
/*     */     
/*  80 */     if (bl) {
/*  81 */       this.targetSeeingTicker++;
/*     */     } else {
/*  83 */       this.targetSeeingTicker--;
/*     */     } 
/*     */     
/*  86 */     if (d > this.squaredRange || this.targetSeeingTicker < 20) {
/*     */ 
/*     */ 
/*     */       
/*  90 */       this.actor.getNavigation().startMovingTo((Entity)livingEntity, this.speed);
/*  91 */       this.combatTicks = -1;
/*     */     } else {
/*     */       this.actor.getNavigation().stop(); this.combatTicks++;
/*  94 */     }  if (this.combatTicks >= 20) {
/*  95 */       if (this.actor.getRandom().nextFloat() < 0.3D) {
/*  96 */         this.movingToLeft = !this.movingToLeft;
/*     */       }
/*     */       
/*  99 */       if (this.actor.getRandom().nextFloat() < 0.3D) {
/* 100 */         this.backward = !this.backward;
/*     */       }
/*     */       
/* 103 */       this.combatTicks = 0;
/*     */     } 
/*     */     
/* 106 */     if (this.combatTicks > -1) {
/* 107 */       if (d > (this.squaredRange * 0.75F)) {
/* 108 */         this.backward = false;
/* 109 */       } else if (d < (this.squaredRange * 0.25F)) {
/* 110 */         this.backward = true;
/*     */       } 
/*     */       
/* 113 */       this.actor.getMoveControl().strafeTo(this.backward ? -0.5F : 0.5F, this.movingToLeft ? 0.5F : -0.5F);
/* 114 */       Entity entity = this.actor.getControllingVehicle(); if (entity instanceof MobEntity) { MobEntity mobEntity = (MobEntity)entity;
/* 115 */         mobEntity.lookAtEntity((Entity)livingEntity, 30.0F, 30.0F); }
/*     */ 
/*     */       
/* 118 */       this.actor.lookAtEntity((Entity)livingEntity, 30.0F, 30.0F);
/*     */     } else {
/* 120 */       this.actor.getLookControl().lookAt((Entity)livingEntity, 30.0F, 30.0F);
/*     */     } 
/*     */     
/* 123 */     if (this.actor.isUsingItem()) {
/* 124 */       if (!bl && this.targetSeeingTicker < -60) {
/* 125 */         this.actor.clearActiveItem();
/* 126 */       } else if (bl) {
/* 127 */         int i = this.actor.getItemUseTime();
/* 128 */         if (i >= 20) {
/* 129 */           this.actor.clearActiveItem();
/* 130 */           ((RangedAttackMob)this.actor).shootAt(livingEntity, BowItem.getPullProgress(i));
/* 131 */           this.cooldown = this.attackInterval;
/*     */         } 
/*     */       } 
/* 134 */     } else if (--this.cooldown <= 0 && this.targetSeeingTicker >= -60) {
/* 135 */       this.actor.setCurrentHand(ProjectileUtil.getHandPossiblyHolding((LivingEntity)this.actor, Items.BOW));
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\BowAttackGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */