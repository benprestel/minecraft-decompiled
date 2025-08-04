/*     */ package net.minecraft.entity.ai.goal;
/*     */ import java.util.EnumSet;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.pathing.Path;
/*     */ import net.minecraft.entity.mob.PathAwareEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.predicate.entity.EntityPredicates;
/*     */ import net.minecraft.util.Hand;
/*     */ 
/*     */ public class MeleeAttackGoal extends Goal {
/*     */   protected final PathAwareEntity mob;
/*     */   private final double speed;
/*     */   private final boolean pauseWhenMobIdle;
/*     */   private Path path;
/*     */   private double targetX;
/*     */   private double targetY;
/*     */   private double targetZ;
/*     */   private int updateCountdownTicks;
/*     */   private int cooldown;
/*     */   private final int attackIntervalTicks = 20;
/*     */   private long lastUpdateTime;
/*     */   private static final long MAX_ATTACK_TIME = 20L;
/*     */   
/*     */   public MeleeAttackGoal(PathAwareEntity mob, double speed, boolean pauseWhenMobIdle) {
/*  26 */     this.attackIntervalTicks = 20; this.mob = mob;
/*  27 */     this.speed = speed;
/*  28 */     this.pauseWhenMobIdle = pauseWhenMobIdle;
/*  29 */     setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canStart() {
/*  34 */     long l = this.mob.getWorld().getTime();
/*  35 */     if (l - this.lastUpdateTime < 20L) {
/*  36 */       return false;
/*     */     }
/*  38 */     this.lastUpdateTime = l;
/*  39 */     LivingEntity livingEntity = this.mob.getTarget();
/*  40 */     if (livingEntity == null)
/*  41 */       return false; 
/*  42 */     if (!livingEntity.isAlive()) {
/*  43 */       return false;
/*     */     }
/*  45 */     this.path = this.mob.getNavigation().findPathTo((Entity)livingEntity, 0);
/*  46 */     return (this.path != null) ? true : (this.mob.isInAttackRange(livingEntity));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean shouldContinue() {
/*  53 */     LivingEntity livingEntity = this.mob.getTarget();
/*  54 */     if (livingEntity == null)
/*  55 */       return false; 
/*  56 */     if (!livingEntity.isAlive())
/*  57 */       return false; 
/*  58 */     if (!this.pauseWhenMobIdle) {
/*  59 */       return !this.mob.getNavigation().isIdle();
/*     */     }
/*  61 */     if (!this.mob.isInPositionTargetRange(livingEntity.getBlockPos()))
/*  62 */       return false; 
/*  63 */     if (livingEntity instanceof PlayerEntity) { PlayerEntity playerEntity = (PlayerEntity)livingEntity; if (playerEntity.isSpectator() || playerEntity.isCreative()) return false;  }  return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void start() {
/*  69 */     this.mob.getNavigation().startMovingAlong(this.path, this.speed);
/*  70 */     this.mob.setAttacking(true);
/*  71 */     this.updateCountdownTicks = 0;
/*  72 */     this.cooldown = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public void stop() {
/*  77 */     LivingEntity livingEntity = this.mob.getTarget();
/*  78 */     if (!EntityPredicates.EXCEPT_CREATIVE_OR_SPECTATOR.test(livingEntity)) {
/*  79 */       this.mob.setTarget(null);
/*     */     }
/*     */     
/*  82 */     this.mob.setAttacking(false);
/*  83 */     this.mob.getNavigation().stop();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldRunEveryTick() {
/*  88 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/*  93 */     LivingEntity livingEntity = this.mob.getTarget();
/*  94 */     if (livingEntity == null)
/*  95 */       return;  this.mob.getLookControl().lookAt((Entity)livingEntity, 30.0F, 30.0F);
/*  96 */     this.updateCountdownTicks = Math.max(this.updateCountdownTicks - 1, 0);
/*  97 */     if ((this.pauseWhenMobIdle || this.mob.getVisibilityCache().canSee((Entity)livingEntity)) && 
/*  98 */       this.updateCountdownTicks <= 0)
/*     */     {
/* 100 */       if ((this.targetX == 0.0D && this.targetY == 0.0D && this.targetZ == 0.0D) || livingEntity.squaredDistanceTo(this.targetX, this.targetY, this.targetZ) >= 1.0D || this.mob.getRandom().nextFloat() < 0.05F) {
/*     */ 
/*     */ 
/*     */         
/* 104 */         this.targetX = livingEntity.getX();
/* 105 */         this.targetY = livingEntity.getY();
/* 106 */         this.targetZ = livingEntity.getZ();
/* 107 */         this.updateCountdownTicks = 4 + this.mob.getRandom().nextInt(7);
/* 108 */         double d = this.mob.squaredDistanceTo((Entity)livingEntity);
/* 109 */         if (d > 1024.0D) {
/* 110 */           this.updateCountdownTicks += 10;
/* 111 */         } else if (d > 256.0D) {
/* 112 */           this.updateCountdownTicks += 5;
/*     */         } 
/*     */         
/* 115 */         if (!this.mob.getNavigation().startMovingTo((Entity)livingEntity, this.speed)) {
/* 116 */           this.updateCountdownTicks += 15;
/*     */         }
/*     */         
/* 119 */         this.updateCountdownTicks = getTickCount(this.updateCountdownTicks);
/*     */       } 
/*     */     }
/* 122 */     this.cooldown = Math.max(this.cooldown - 1, 0);
/* 123 */     attack(livingEntity);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void attack(LivingEntity target) {
/* 128 */     if (canAttack(target)) {
/* 129 */       resetCooldown();
/* 130 */       this.mob.swingHand(Hand.MAIN_HAND);
/* 131 */       this.mob.tryAttack(getServerWorld((Entity)this.mob), (Entity)target);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void resetCooldown() {
/* 136 */     this.cooldown = getTickCount(20);
/*     */   }
/*     */   
/*     */   protected boolean isCooledDown() {
/* 140 */     return (this.cooldown <= 0);
/*     */   }
/*     */   
/*     */   protected boolean canAttack(LivingEntity target) {
/* 144 */     return (isCooledDown() && this.mob.isInAttackRange(target) && this.mob.getVisibilityCache().canSee((Entity)target));
/*     */   }
/*     */   
/*     */   protected int getCooldown() {
/* 148 */     return this.cooldown;
/*     */   }
/*     */   
/*     */   protected int getMaxCooldown() {
/* 152 */     return getTickCount(20);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\MeleeAttackGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */