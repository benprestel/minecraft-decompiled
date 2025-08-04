/*    */ package net.minecraft.entity.ai;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.world.Difficulty;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class TargetPredicate
/*    */ {
/*    */   public static final TargetPredicate DEFAULT = createAttackable();
/*    */   private static final double MIN_DISTANCE = 2.0D;
/*    */   private final boolean attackable;
/*    */   
/*    */   private TargetPredicate(boolean attackable) {
/* 20 */     this.baseMaxDistance = -1.0D; this.respectsVisibility = true; this.useDistanceScalingFactor = true; this.attackable = attackable;
/*    */   } private double baseMaxDistance; private boolean respectsVisibility; private boolean useDistanceScalingFactor; @Nullable
/*    */   private EntityPredicate predicate;
/*    */   public static TargetPredicate createAttackable() {
/* 24 */     return new TargetPredicate(true);
/*    */   }
/*    */   
/*    */   public static TargetPredicate createNonAttackable() {
/* 28 */     return new TargetPredicate(false);
/*    */   }
/*    */   
/*    */   public TargetPredicate copy() {
/* 32 */     TargetPredicate targetPredicate = this.attackable ? createAttackable() : createNonAttackable();
/* 33 */     targetPredicate.baseMaxDistance = this.baseMaxDistance;
/* 34 */     targetPredicate.respectsVisibility = this.respectsVisibility;
/* 35 */     targetPredicate.useDistanceScalingFactor = this.useDistanceScalingFactor;
/* 36 */     targetPredicate.predicate = this.predicate;
/* 37 */     return targetPredicate;
/*    */   }
/*    */   
/*    */   public TargetPredicate setBaseMaxDistance(double baseMaxDistance) {
/* 41 */     this.baseMaxDistance = baseMaxDistance;
/* 42 */     return this;
/*    */   }
/*    */   
/*    */   public TargetPredicate ignoreVisibility() {
/* 46 */     this.respectsVisibility = false;
/* 47 */     return this;
/*    */   }
/*    */   
/*    */   public TargetPredicate ignoreDistanceScalingFactor() {
/* 51 */     this.useDistanceScalingFactor = false;
/* 52 */     return this;
/*    */   }
/*    */   
/*    */   public TargetPredicate setPredicate(@Nullable EntityPredicate predicate) {
/* 56 */     this.predicate = predicate;
/* 57 */     return this;
/*    */   }
/*    */   
/*    */   public boolean test(ServerWorld world, @Nullable LivingEntity tester, LivingEntity target) {
/* 61 */     if (tester == target)
/* 62 */       return false; 
/* 63 */     if (!target.isPartOfGame())
/* 64 */       return false; 
/* 65 */     if (this.predicate != null && !this.predicate.test(target, world)) {
/* 66 */       return false;
/*    */     }
/* 68 */     if (tester == null) {
/* 69 */       if (this.attackable && (!target.canTakeDamage() || world.getDifficulty() == Difficulty.PEACEFUL)) {
/* 70 */         return false;
/*    */       }
/*    */     } else {
/* 73 */       if (this.attackable && (!tester.canTarget(target) || !tester.canTarget(target.getType()) || tester.isTeammate((Entity)target))) {
/* 74 */         return false;
/*    */       }
/*    */       
/* 77 */       if (this.baseMaxDistance > 0.0D) {
/* 78 */         double d = this.useDistanceScalingFactor ? target.getAttackDistanceScalingFactor((Entity)tester) : 1.0D;
/* 79 */         double e = Math.max(this.baseMaxDistance * d, 2.0D);
/* 80 */         double f = tester.squaredDistanceTo(target.getX(), target.getY(), target.getZ());
/* 81 */         if (f > e * e) {
/* 82 */           return false;
/*    */         }
/*    */       } 
/*    */       
/* 86 */       if (this.respectsVisibility && tester instanceof MobEntity) { MobEntity mobEntity = (MobEntity)tester; if (!mobEntity.getVisibilityCache().canSee((Entity)target)) {
/* 87 */           return false;
/*    */         } }
/*    */     
/*    */     } 
/* 91 */     return true;
/*    */   }
/*    */   
/*    */   @FunctionalInterface
/*    */   public static interface EntityPredicate {
/*    */     boolean test(LivingEntity param1LivingEntity, ServerWorld param1ServerWorld);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\TargetPredicate.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */