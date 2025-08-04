/*     */ package net.minecraft.entity.passive;
/*     */ 
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.entity.ai.NoPenaltyTargeting;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Position;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class GoHomeGoal
/*     */   extends Goal
/*     */ {
/*     */   private final TurtleEntity turtle;
/*     */   private final double speed;
/*     */   private boolean noPath;
/*     */   private int homeReachingTryTicks;
/*     */   private static final int MAX_TRY_TICKS = 600;
/*     */   
/*     */   GoHomeGoal(TurtleEntity turtle, double speed) {
/* 303 */     this.turtle = turtle;
/* 304 */     this.speed = speed;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canStart() {
/* 309 */     if (this.turtle.isBaby())
/* 310 */       return false; 
/* 311 */     if (this.turtle.hasEgg()) {
/* 312 */       return true;
/*     */     }
/* 314 */     return (this.turtle.getRandom().nextInt(toGoalTicks(700)) != 0) ? false : (!this.turtle.homePos.isWithinDistance((Position)this.turtle.getPos(), 64.0D));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void start() {
/* 320 */     this.turtle.landBound = true;
/* 321 */     this.noPath = false;
/* 322 */     this.homeReachingTryTicks = 0;
/*     */   }
/*     */ 
/*     */   
/*     */   public void stop() {
/* 327 */     this.turtle.landBound = false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldContinue() {
/* 332 */     return (!this.turtle.homePos.isWithinDistance((Position)this.turtle.getPos(), 7.0D) && !this.noPath && this.homeReachingTryTicks <= getTickCount(600));
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 337 */     BlockPos blockPos = this.turtle.homePos;
/* 338 */     boolean bl = blockPos.isWithinDistance((Position)this.turtle.getPos(), 16.0D);
/* 339 */     if (bl) {
/* 340 */       this.homeReachingTryTicks++;
/*     */     }
/*     */     
/* 343 */     if (this.turtle.getNavigation().isIdle()) {
/* 344 */       Vec3d vec3d = Vec3d.ofBottomCenter((Vec3i)blockPos);
/* 345 */       Vec3d vec3d2 = NoPenaltyTargeting.findTo(this.turtle, 16, 3, vec3d, 0.3141592741012573D);
/* 346 */       if (vec3d2 == null) {
/* 347 */         vec3d2 = NoPenaltyTargeting.findTo(this.turtle, 8, 7, vec3d, 1.5707963705062866D);
/*     */       }
/*     */       
/* 350 */       if (vec3d2 != null && !bl && !this.turtle.getWorld().getBlockState(BlockPos.ofFloored((Position)vec3d2)).isOf(Blocks.WATER)) {
/* 351 */         vec3d2 = NoPenaltyTargeting.findTo(this.turtle, 16, 5, vec3d, 1.5707963705062866D);
/*     */       }
/*     */       
/* 354 */       if (vec3d2 == null) {
/* 355 */         this.noPath = true;
/*     */         
/*     */         return;
/*     */       } 
/* 359 */       this.turtle.getNavigation().startMovingTo(vec3d2.x, vec3d2.y, vec3d2.z, this.speed);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\passive\TurtleEntity$GoHomeGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */