/*     */ package net.minecraft.entity.ai.goal;
/*     */ 
/*     */ import java.util.EnumSet;
/*     */ import net.minecraft.entity.mob.PathAwareEntity;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.WorldView;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class MoveToTargetPosGoal
/*     */   extends Goal
/*     */ {
/*     */   private static final int MIN_WAITING_TIME = 1200;
/*     */   private static final int MAX_TRYING_TIME = 1200;
/*     */   private static final int MIN_INTERVAL = 200;
/*     */   protected final PathAwareEntity mob;
/*     */   public final double speed;
/*     */   protected int cooldown;
/*     */   
/*     */   public MoveToTargetPosGoal(PathAwareEntity mob, double speed, int range) {
/*  24 */     this(mob, speed, range, 1);
/*     */   }
/*     */   protected int tryingTime; private int safeWaitingTime; protected BlockPos targetPos; private boolean reached; private final int range; private final int maxYDifference; protected int lowestY;
/*     */   public MoveToTargetPosGoal(PathAwareEntity mob, double speed, int range, int maxYDifference) {
/*  28 */     this.targetPos = BlockPos.ORIGIN; this.mob = mob;
/*  29 */     this.speed = speed;
/*  30 */     this.range = range;
/*  31 */     this.lowestY = 0;
/*  32 */     this.maxYDifference = maxYDifference;
/*  33 */     setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.JUMP));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canStart() {
/*  38 */     if (this.cooldown > 0) {
/*  39 */       this.cooldown--;
/*  40 */       return false;
/*     */     } 
/*  42 */     this.cooldown = getInterval(this.mob);
/*  43 */     return findTargetPos();
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getInterval(PathAwareEntity mob) {
/*  48 */     return toGoalTicks(200 + mob.getRandom().nextInt(200));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldContinue() {
/*  53 */     return (this.tryingTime >= -this.safeWaitingTime && this.tryingTime <= 1200 && isTargetPos((WorldView)this.mob.getWorld(), this.targetPos));
/*     */   }
/*     */ 
/*     */   
/*     */   public void start() {
/*  58 */     startMovingToTarget();
/*  59 */     this.tryingTime = 0;
/*  60 */     this.safeWaitingTime = this.mob.getRandom().nextInt(this.mob.getRandom().nextInt(1200) + 1200) + 1200;
/*     */   }
/*     */   
/*     */   protected void startMovingToTarget() {
/*  64 */     this.mob.getNavigation().startMovingTo(this.targetPos.getX() + 0.5D, (this.targetPos.getY() + 1), this.targetPos.getZ() + 0.5D, this.speed);
/*     */   }
/*     */   
/*     */   public double getDesiredDistanceToTarget() {
/*  68 */     return 1.0D;
/*     */   }
/*     */   
/*     */   protected BlockPos getTargetPos() {
/*  72 */     return this.targetPos.up();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldRunEveryTick() {
/*  77 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/*  82 */     BlockPos blockPos = getTargetPos();
/*  83 */     if (!blockPos.isWithinDistance((Position)this.mob.getPos(), getDesiredDistanceToTarget())) {
/*  84 */       this.reached = false;
/*  85 */       this.tryingTime++;
/*  86 */       if (shouldResetPath()) {
/*  87 */         this.mob.getNavigation().startMovingTo(blockPos.getX() + 0.5D, blockPos.getY(), blockPos.getZ() + 0.5D, this.speed);
/*     */       }
/*     */     } else {
/*  90 */       this.reached = true;
/*  91 */       this.tryingTime--;
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean shouldResetPath() {
/*  96 */     return (this.tryingTime % 40 == 0);
/*     */   }
/*     */   
/*     */   protected boolean hasReached() {
/* 100 */     return this.reached;
/*     */   }
/*     */   
/*     */   protected boolean findTargetPos() {
/* 104 */     int i = this.range;
/* 105 */     int j = this.maxYDifference;
/* 106 */     BlockPos blockPos = this.mob.getBlockPos();
/* 107 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */     int k;
/* 109 */     for (k = this.lowestY; k <= j; k = (k > 0) ? -k : (1 - k)) {
/* 110 */       for (int l = 0; l < i; l++) {
/* 111 */         int m; for (m = 0; m <= l; m = (m > 0) ? -m : (1 - m)) {
/* 112 */           int n; for (n = (m < l && m > -l) ? l : 0; n <= l; n = (n > 0) ? -n : (1 - n)) {
/* 113 */             mutable.set((Vec3i)blockPos, m, k - 1, n);
/* 114 */             if (this.mob.isInPositionTargetRange((BlockPos)mutable) && isTargetPos((WorldView)this.mob.getWorld(), (BlockPos)mutable)) {
/* 115 */               this.targetPos = (BlockPos)mutable;
/* 116 */               return true;
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 123 */     return false;
/*     */   }
/*     */   
/*     */   protected abstract boolean isTargetPos(WorldView paramWorldView, BlockPos paramBlockPos);
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\MoveToTargetPosGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */