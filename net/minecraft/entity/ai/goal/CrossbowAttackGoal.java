/*     */ package net.minecraft.entity.ai.goal;
/*     */ 
/*     */ import java.util.EnumSet;
/*     */ import net.minecraft.component.DataComponentTypes;
/*     */ import net.minecraft.component.type.ChargedProjectilesComponent;
/*     */ import net.minecraft.entity.CrossbowUser;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.RangedAttackMob;
/*     */ import net.minecraft.entity.mob.HostileEntity;
/*     */ import net.minecraft.entity.projectile.ProjectileUtil;
/*     */ import net.minecraft.item.CrossbowItem;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.util.TimeHelper;
/*     */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*     */ 
/*     */ 
/*     */ public class CrossbowAttackGoal<T extends HostileEntity & RangedAttackMob & CrossbowUser>
/*     */   extends Goal
/*     */ {
/*     */   public static final UniformIntProvider COOLDOWN_RANGE = TimeHelper.betweenSeconds(1, 2);
/*     */   private final T actor;
/*     */   private Stage stage;
/*     */   private final double speed;
/*     */   
/*     */   public CrossbowAttackGoal(T actor, double speed, float range) {
/*  28 */     this.stage = Stage.UNCHARGED; this.actor = actor;
/*  29 */     this.speed = speed;
/*  30 */     this.squaredRange = range * range;
/*  31 */     setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK));
/*     */   }
/*     */   private final float squaredRange; private int seeingTargetTicker; private int chargedTicksLeft; private int cooldown;
/*     */   
/*     */   public boolean canStart() {
/*  36 */     return (hasAliveTarget() && isEntityHoldingCrossbow());
/*     */   }
/*     */   
/*     */   private boolean isEntityHoldingCrossbow() {
/*  40 */     return this.actor.isHolding(Items.CROSSBOW);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldContinue() {
/*  45 */     return (hasAliveTarget() && (canStart() || !this.actor.getNavigation().isIdle()) && isEntityHoldingCrossbow());
/*     */   }
/*     */   
/*     */   private boolean hasAliveTarget() {
/*  49 */     return (this.actor.getTarget() != null && this.actor.getTarget().isAlive());
/*     */   }
/*     */ 
/*     */   
/*     */   public void stop() {
/*  54 */     super.stop();
/*  55 */     this.actor.setAttacking(false);
/*  56 */     this.actor.setTarget(null);
/*  57 */     this.seeingTargetTicker = 0;
/*  58 */     if (this.actor.isUsingItem()) {
/*  59 */       this.actor.clearActiveItem();
/*  60 */       ((CrossbowUser)this.actor).setCharging(false);
/*  61 */       this.actor.getActiveItem().set(DataComponentTypes.CHARGED_PROJECTILES, ChargedProjectilesComponent.DEFAULT);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldRunEveryTick() {
/*  67 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/*  72 */     LivingEntity livingEntity = this.actor.getTarget();
/*  73 */     if (livingEntity == null)
/*  74 */       return;  boolean bl = this.actor.getVisibilityCache().canSee((Entity)livingEntity);
/*  75 */     boolean bl2 = (this.seeingTargetTicker > 0);
/*  76 */     if (bl != bl2) {
/*  77 */       this.seeingTargetTicker = 0;
/*     */     }
/*     */     
/*  80 */     if (bl) {
/*  81 */       this.seeingTargetTicker++;
/*     */     } else {
/*  83 */       this.seeingTargetTicker--;
/*     */     } 
/*     */     
/*  86 */     double d = this.actor.squaredDistanceTo((Entity)livingEntity);
/*  87 */     boolean bl3 = ((d > this.squaredRange || this.seeingTargetTicker < 5) && this.chargedTicksLeft == 0);
/*  88 */     if (bl3) {
/*  89 */       this.cooldown--;
/*  90 */       if (this.cooldown <= 0) {
/*  91 */         this.actor.getNavigation().startMovingTo((Entity)livingEntity, isUncharged() ? this.speed : (this.speed * 0.5D));
/*  92 */         this.cooldown = COOLDOWN_RANGE.get(this.actor.getRandom());
/*     */       } 
/*     */     } else {
/*  95 */       this.cooldown = 0;
/*  96 */       this.actor.getNavigation().stop();
/*     */     } 
/*     */     
/*  99 */     this.actor.getLookControl().lookAt((Entity)livingEntity, 30.0F, 30.0F);
/* 100 */     if (this.stage == Stage.UNCHARGED) {
/* 101 */       if (!bl3) {
/* 102 */         this.actor.setCurrentHand(ProjectileUtil.getHandPossiblyHolding((LivingEntity)this.actor, Items.CROSSBOW));
/* 103 */         this.stage = Stage.CHARGING;
/* 104 */         ((CrossbowUser)this.actor).setCharging(true);
/*     */       } 
/* 106 */     } else if (this.stage == Stage.CHARGING) {
/* 107 */       if (!this.actor.isUsingItem()) {
/* 108 */         this.stage = Stage.UNCHARGED;
/*     */       }
/*     */       
/* 111 */       int i = this.actor.getItemUseTime();
/* 112 */       ItemStack itemStack = this.actor.getActiveItem();
/* 113 */       if (i >= CrossbowItem.getPullTime(itemStack, (LivingEntity)this.actor)) {
/* 114 */         this.actor.stopUsingItem();
/* 115 */         this.stage = Stage.CHARGED;
/* 116 */         this.chargedTicksLeft = 20 + this.actor.getRandom().nextInt(20);
/* 117 */         ((CrossbowUser)this.actor).setCharging(false);
/*     */       } 
/* 119 */     } else if (this.stage == Stage.CHARGED) {
/* 120 */       this.chargedTicksLeft--;
/* 121 */       if (this.chargedTicksLeft == 0) {
/* 122 */         this.stage = Stage.READY_TO_ATTACK;
/*     */       }
/* 124 */     } else if (this.stage == Stage.READY_TO_ATTACK && bl) {
/* 125 */       ((RangedAttackMob)this.actor).shootAt(livingEntity, 1.0F);
/* 126 */       this.stage = Stage.UNCHARGED;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean isUncharged() {
/* 132 */     return (this.stage == Stage.UNCHARGED);
/*     */   }
/*     */   
/*     */   private enum Stage {
/*     */     UNCHARGED, CHARGING, CHARGED, READY_TO_ATTACK;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\CrossbowAttackGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */