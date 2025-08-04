/*     */ package net.minecraft.entity.ai.goal;
/*     */ 
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.TargetPredicate;
/*     */ import net.minecraft.entity.ai.pathing.Path;
/*     */ import net.minecraft.entity.ai.pathing.PathNode;
/*     */ import net.minecraft.entity.attribute.EntityAttributes;
/*     */ import net.minecraft.entity.mob.MobEntity;
/*     */ import net.minecraft.scoreboard.Team;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class TrackTargetGoal
/*     */   extends Goal
/*     */ {
/*     */   private static final int UNSET = 0;
/*     */   private static final int CAN_TRACK = 1;
/*     */   private static final int CANNOT_TRACK = 2;
/*     */   protected final MobEntity mob;
/*     */   protected final boolean checkVisibility;
/*     */   private final boolean checkCanNavigate;
/*     */   private int canNavigateFlag;
/*     */   private int checkCanNavigateCooldown;
/*     */   private int timeWithoutVisibility;
/*     */   @Nullable
/*     */   protected LivingEntity target;
/*     */   protected int maxTimeWithoutVisibility;
/*     */   
/*     */   public TrackTargetGoal(MobEntity mob, boolean checkVisibility) {
/*  37 */     this(mob, checkVisibility, false);
/*     */   }
/*     */   
/*     */   public TrackTargetGoal(MobEntity mob, boolean checkVisibility, boolean checkNavigable) {
/*  41 */     this.maxTimeWithoutVisibility = 60; this.mob = mob;
/*  42 */     this.checkVisibility = checkVisibility;
/*  43 */     this.checkCanNavigate = checkNavigable;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldContinue() {
/*  48 */     LivingEntity livingEntity = this.mob.getTarget();
/*  49 */     if (livingEntity == null) {
/*  50 */       livingEntity = this.target;
/*     */     }
/*     */     
/*  53 */     if (livingEntity == null)
/*  54 */       return false; 
/*  55 */     if (!this.mob.canTarget(livingEntity)) {
/*  56 */       return false;
/*     */     }
/*  58 */     Team team1 = this.mob.getScoreboardTeam();
/*  59 */     Team team2 = livingEntity.getScoreboardTeam();
/*  60 */     if (team1 != null && team2 == team1) {
/*  61 */       return false;
/*     */     }
/*  63 */     double d = getFollowRange();
/*  64 */     if (this.mob.squaredDistanceTo((Entity)livingEntity) > d * d) {
/*  65 */       return false;
/*     */     }
/*  67 */     if (this.checkVisibility) {
/*  68 */       if (this.mob.getVisibilityCache().canSee((Entity)livingEntity)) {
/*  69 */         this.timeWithoutVisibility = 0;
/*  70 */       } else if (++this.timeWithoutVisibility > toGoalTicks(this.maxTimeWithoutVisibility)) {
/*  71 */         return false;
/*     */       } 
/*     */     }
/*     */     
/*  75 */     this.mob.setTarget(livingEntity);
/*  76 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected double getFollowRange() {
/*  83 */     return this.mob.getAttributeValue(EntityAttributes.FOLLOW_RANGE);
/*     */   }
/*     */ 
/*     */   
/*     */   public void start() {
/*  88 */     this.canNavigateFlag = 0;
/*  89 */     this.checkCanNavigateCooldown = 0;
/*  90 */     this.timeWithoutVisibility = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public void stop() {
/*  95 */     this.mob.setTarget(null);
/*  96 */     this.target = null;
/*     */   }
/*     */   
/*     */   protected boolean canTrack(@Nullable LivingEntity target, TargetPredicate targetPredicate) {
/* 100 */     if (target == null)
/* 101 */       return false; 
/* 102 */     if (!targetPredicate.test(getServerWorld((Entity)this.mob), (LivingEntity)this.mob, target))
/* 103 */       return false; 
/* 104 */     if (!this.mob.isInPositionTargetRange(target.getBlockPos())) {
/* 105 */       return false;
/*     */     }
/* 107 */     if (this.checkCanNavigate) {
/* 108 */       if (--this.checkCanNavigateCooldown <= 0) {
/* 109 */         this.canNavigateFlag = 0;
/*     */       }
/*     */       
/* 112 */       if (this.canNavigateFlag == 0) {
/* 113 */         this.canNavigateFlag = canNavigateToEntity(target) ? 1 : 2;
/*     */       }
/*     */       
/* 116 */       if (this.canNavigateFlag == 2) {
/* 117 */         return false;
/*     */       }
/*     */     } 
/*     */     
/* 121 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean canNavigateToEntity(LivingEntity entity) {
/* 126 */     this.checkCanNavigateCooldown = toGoalTicks(10 + this.mob.getRandom().nextInt(5));
/* 127 */     Path path = this.mob.getNavigation().findPathTo((Entity)entity, 0);
/* 128 */     if (path == null) {
/* 129 */       return false;
/*     */     }
/* 131 */     PathNode pathNode = path.getEnd();
/* 132 */     if (pathNode == null) {
/* 133 */       return false;
/*     */     }
/* 135 */     int i = pathNode.x - entity.getBlockX();
/* 136 */     int j = pathNode.z - entity.getBlockZ();
/* 137 */     return ((i * i + j * j) <= 2.25D);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public TrackTargetGoal setMaxTimeWithoutVisibility(int time) {
/* 143 */     this.maxTimeWithoutVisibility = time;
/* 144 */     return this;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\TrackTargetGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */