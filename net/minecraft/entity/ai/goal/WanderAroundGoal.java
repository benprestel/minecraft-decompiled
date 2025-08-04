/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import java.util.EnumSet;
/*    */ import net.minecraft.entity.ai.NoPenaltyTargeting;
/*    */ import net.minecraft.entity.mob.PathAwareEntity;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class WanderAroundGoal extends Goal {
/*    */   public static final int DEFAULT_CHANCE = 120;
/*    */   protected final PathAwareEntity mob;
/*    */   protected double targetX;
/*    */   protected double targetY;
/*    */   protected double targetZ;
/*    */   protected final double speed;
/*    */   protected int chance;
/*    */   protected boolean ignoringChance;
/*    */   private final boolean canDespawn;
/*    */   
/*    */   public WanderAroundGoal(PathAwareEntity mob, double speed) {
/* 21 */     this(mob, speed, 120);
/*    */   }
/*    */   
/*    */   public WanderAroundGoal(PathAwareEntity mob, double speed, int chance) {
/* 25 */     this(mob, speed, chance, true);
/*    */   }
/*    */   
/*    */   public WanderAroundGoal(PathAwareEntity entity, double speed, int chance, boolean canDespawn) {
/* 29 */     this.mob = entity;
/* 30 */     this.speed = speed;
/* 31 */     this.chance = chance;
/* 32 */     this.canDespawn = canDespawn;
/* 33 */     setControls(EnumSet.of(Goal.Control.MOVE));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canStart() {
/* 38 */     if (this.mob.hasControllingPassenger()) {
/* 39 */       return false;
/*    */     }
/* 41 */     if (!this.ignoringChance) {
/* 42 */       if (this.canDespawn && this.mob.getDespawnCounter() >= 100) {
/* 43 */         return false;
/*    */       }
/*    */       
/* 46 */       if (this.mob.getRandom().nextInt(toGoalTicks(this.chance)) != 0) {
/* 47 */         return false;
/*    */       }
/*    */     } 
/*    */     
/* 51 */     Vec3d vec3d = getWanderTarget();
/* 52 */     if (vec3d == null) {
/* 53 */       return false;
/*    */     }
/* 55 */     this.targetX = vec3d.x;
/* 56 */     this.targetY = vec3d.y;
/* 57 */     this.targetZ = vec3d.z;
/* 58 */     this.ignoringChance = false;
/* 59 */     return true;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   protected Vec3d getWanderTarget() {
/* 66 */     return NoPenaltyTargeting.find(this.mob, 10, 7);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean shouldContinue() {
/* 71 */     return (!this.mob.getNavigation().isIdle() && !this.mob.hasControllingPassenger());
/*    */   }
/*    */ 
/*    */   
/*    */   public void start() {
/* 76 */     this.mob.getNavigation().startMovingTo(this.targetX, this.targetY, this.targetZ, this.speed);
/*    */   }
/*    */ 
/*    */   
/*    */   public void stop() {
/* 81 */     this.mob.getNavigation().stop();
/* 82 */     super.stop();
/*    */   }
/*    */   
/*    */   public void ignoreChanceOnce() {
/* 86 */     this.ignoringChance = true;
/*    */   }
/*    */   
/*    */   public void setChance(int chance) {
/* 90 */     this.chance = chance;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\WanderAroundGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */