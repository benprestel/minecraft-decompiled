/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import java.util.EnumSet;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*    */ import net.minecraft.entity.ai.pathing.PathNodeType;
/*    */ import net.minecraft.entity.passive.TameableEntity;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class FollowOwnerGoal
/*    */   extends Goal {
/*    */   private final TameableEntity tameable;
/*    */   @Nullable
/*    */   private LivingEntity owner;
/*    */   private final double speed;
/*    */   private final EntityNavigation navigation;
/*    */   private int updateCountdownTicks;
/*    */   private final float maxDistance;
/*    */   private final float minDistance;
/*    */   private float oldWaterPathfindingPenalty;
/*    */   
/*    */   public FollowOwnerGoal(TameableEntity tameable, double speed, float minDistance, float maxDistance) {
/* 24 */     this.tameable = tameable;
/* 25 */     this.speed = speed;
/* 26 */     this.navigation = tameable.getNavigation();
/* 27 */     this.minDistance = minDistance;
/* 28 */     this.maxDistance = maxDistance;
/* 29 */     setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK));
/* 30 */     if (!(tameable.getNavigation() instanceof net.minecraft.entity.ai.pathing.MobNavigation) && !(tameable.getNavigation() instanceof net.minecraft.entity.ai.pathing.BirdNavigation)) {
/* 31 */       throw new IllegalArgumentException("Unsupported mob type for FollowOwnerGoal");
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canStart() {
/* 37 */     LivingEntity livingEntity = this.tameable.getOwner();
/* 38 */     if (livingEntity == null)
/* 39 */       return false; 
/* 40 */     if (this.tameable.cannotFollowOwner())
/* 41 */       return false; 
/* 42 */     if (this.tameable.squaredDistanceTo((Entity)livingEntity) < (this.minDistance * this.minDistance)) {
/* 43 */       return false;
/*    */     }
/* 45 */     this.owner = livingEntity;
/* 46 */     return true;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean shouldContinue() {
/* 52 */     if (this.navigation.isIdle()) {
/* 53 */       return false;
/*    */     }
/* 55 */     return this.tameable.cannotFollowOwner() ? false : (!(this.tameable.squaredDistanceTo((Entity)this.owner) <= (this.maxDistance * this.maxDistance)));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void start() {
/* 61 */     this.updateCountdownTicks = 0;
/* 62 */     this.oldWaterPathfindingPenalty = this.tameable.getPathfindingPenalty(PathNodeType.WATER);
/* 63 */     this.tameable.setPathfindingPenalty(PathNodeType.WATER, 0.0F);
/*    */   }
/*    */ 
/*    */   
/*    */   public void stop() {
/* 68 */     this.owner = null;
/* 69 */     this.navigation.stop();
/* 70 */     this.tameable.setPathfindingPenalty(PathNodeType.WATER, this.oldWaterPathfindingPenalty);
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 75 */     boolean bl = this.tameable.shouldTryTeleportToOwner();
/* 76 */     if (!bl) {
/* 77 */       this.tameable.getLookControl().lookAt((Entity)this.owner, 10.0F, this.tameable.getMaxLookPitchChange());
/*    */     }
/*    */     
/* 80 */     if (--this.updateCountdownTicks > 0)
/* 81 */       return;  this.updateCountdownTicks = getTickCount(10);
/* 82 */     if (bl) {
/* 83 */       this.tameable.tryTeleportToOwner();
/*    */     } else {
/* 85 */       this.navigation.startMovingTo((Entity)this.owner, this.speed);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\FollowOwnerGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */