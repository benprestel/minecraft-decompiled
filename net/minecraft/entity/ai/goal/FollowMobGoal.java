/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import java.util.EnumSet;
/*    */ import java.util.List;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.ai.control.LookControl;
/*    */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*    */ import net.minecraft.entity.ai.pathing.PathNodeType;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class FollowMobGoal
/*    */   extends Goal {
/*    */   private final MobEntity mob;
/*    */   private final Predicate<MobEntity> targetPredicate;
/*    */   @Nullable
/*    */   private MobEntity target;
/*    */   private final double speed;
/*    */   private final EntityNavigation navigation;
/*    */   private int updateCountdownTicks;
/*    */   private final float minDistance;
/*    */   private float oldWaterPathFindingPenalty;
/*    */   private final float maxDistance;
/*    */   
/*    */   public FollowMobGoal(MobEntity mob, double speed, float minDistance, float maxDistance) {
/* 27 */     this.mob = mob;
/* 28 */     this.targetPredicate = (target -> (target != null && mobEntity.getClass() != target.getClass()));
/* 29 */     this.speed = speed;
/* 30 */     this.navigation = mob.getNavigation();
/* 31 */     this.minDistance = minDistance;
/* 32 */     this.maxDistance = maxDistance;
/* 33 */     setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK));
/* 34 */     if (!(mob.getNavigation() instanceof net.minecraft.entity.ai.pathing.MobNavigation) && !(mob.getNavigation() instanceof net.minecraft.entity.ai.pathing.BirdNavigation)) {
/* 35 */       throw new IllegalArgumentException("Unsupported mob type for FollowMobGoal");
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canStart() {
/* 41 */     List<MobEntity> list = this.mob.getWorld().getEntitiesByClass(MobEntity.class, this.mob.getBoundingBox().expand(this.maxDistance), this.targetPredicate);
/* 42 */     if (!list.isEmpty()) {
/* 43 */       for (MobEntity mobEntity : list) {
/* 44 */         if (mobEntity.isInvisible())
/* 45 */           continue;  this.target = mobEntity;
/* 46 */         return true;
/*    */       } 
/*    */     }
/*    */ 
/*    */     
/* 51 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean shouldContinue() {
/* 56 */     return (this.target != null && !this.navigation.isIdle() && this.mob.squaredDistanceTo((Entity)this.target) > (this.minDistance * this.minDistance));
/*    */   }
/*    */ 
/*    */   
/*    */   public void start() {
/* 61 */     this.updateCountdownTicks = 0;
/* 62 */     this.oldWaterPathFindingPenalty = this.mob.getPathfindingPenalty(PathNodeType.WATER);
/* 63 */     this.mob.setPathfindingPenalty(PathNodeType.WATER, 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public void stop() {
/* 68 */     this.target = null;
/* 69 */     this.navigation.stop();
/* 70 */     this.mob.setPathfindingPenalty(PathNodeType.WATER, this.oldWaterPathFindingPenalty);
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 75 */     if (this.target == null || this.mob.isLeashed())
/* 76 */       return;  this.mob.getLookControl().lookAt((Entity)this.target, 10.0F, this.mob.getMaxLookPitchChange());
/* 77 */     if (--this.updateCountdownTicks > 0)
/* 78 */       return;  this.updateCountdownTicks = getTickCount(10);
/* 79 */     double d = this.mob.getX() - this.target.getX();
/* 80 */     double e = this.mob.getY() - this.target.getY();
/* 81 */     double f = this.mob.getZ() - this.target.getZ();
/* 82 */     double g = d * d + e * e + f * f;
/* 83 */     if (g <= (this.minDistance * this.minDistance)) {
/*    */ 
/*    */       
/* 86 */       this.navigation.stop();
/* 87 */       LookControl lookControl = this.target.getLookControl();
/* 88 */       if (g <= this.minDistance || (lookControl.getLookX() == this.mob.getX() && lookControl.getLookY() == this.mob.getY() && lookControl.getLookZ() == this.mob.getZ())) {
/*    */         
/* 90 */         double h = this.target.getX() - this.mob.getX();
/* 91 */         double i = this.target.getZ() - this.mob.getZ();
/* 92 */         this.navigation.startMovingTo(this.mob.getX() - h, this.mob.getY(), this.mob.getZ() - i, this.speed);
/*    */       } 
/*    */       return;
/*    */     } 
/*    */     this.navigation.startMovingTo((Entity)this.target, this.speed);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\FollowMobGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */