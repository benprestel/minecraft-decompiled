/*     */ package net.minecraft.entity.ai.goal;
/*     */ 
/*     */ import java.util.EnumSet;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.ai.NoPenaltyTargeting;
/*     */ import net.minecraft.entity.ai.TargetPredicate;
/*     */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*     */ import net.minecraft.entity.ai.pathing.Path;
/*     */ import net.minecraft.entity.mob.PathAwareEntity;
/*     */ import net.minecraft.predicate.entity.EntityPredicates;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FleeEntityGoal<T extends LivingEntity>
/*     */   extends Goal
/*     */ {
/*     */   protected final PathAwareEntity mob;
/*     */   private final double slowSpeed;
/*     */   private final double fastSpeed;
/*     */   @Nullable
/*     */   protected T targetEntity;
/*     */   protected final float fleeDistance;
/*     */   
/*     */   public FleeEntityGoal(PathAwareEntity mob, Class<T> fleeFromType, float distance, double slowSpeed, double fastSpeed) {
/*  31 */     this(mob, fleeFromType, entity -> true, distance, slowSpeed, fastSpeed, EntityPredicates.EXCEPT_CREATIVE_OR_SPECTATOR::test);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   protected Path fleePath;
/*     */   protected final EntityNavigation fleeingEntityNavigation;
/*     */   protected final Class<T> classToFleeFrom;
/*     */   protected final Predicate<LivingEntity> extraInclusionSelector;
/*     */   protected final Predicate<LivingEntity> inclusionSelector;
/*     */   private final TargetPredicate withinRangePredicate;
/*     */   
/*     */   public FleeEntityGoal(PathAwareEntity mob, Class<T> fleeFromType, Predicate<LivingEntity> extraInclusionSelector, float distance, double slowSpeed, double fastSpeed, Predicate<LivingEntity> inclusionSelector) {
/*  43 */     this.mob = mob;
/*  44 */     this.classToFleeFrom = fleeFromType;
/*  45 */     this.extraInclusionSelector = extraInclusionSelector;
/*  46 */     this.fleeDistance = distance;
/*  47 */     this.slowSpeed = slowSpeed;
/*  48 */     this.fastSpeed = fastSpeed;
/*  49 */     this.inclusionSelector = inclusionSelector;
/*  50 */     this.fleeingEntityNavigation = mob.getNavigation();
/*  51 */     setControls(EnumSet.of(Goal.Control.MOVE));
/*     */ 
/*     */     
/*  54 */     this.withinRangePredicate = TargetPredicate.createAttackable().setBaseMaxDistance(distance).setPredicate((entity, world) -> (predicate.test(entity) && predicate2.test(entity)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FleeEntityGoal(PathAwareEntity fleeingEntity, Class<T> classToFleeFrom, float fleeDistance, double fleeSlowSpeed, double fleeFastSpeed, Predicate<LivingEntity> inclusionSelector) {
/*  65 */     this(fleeingEntity, classToFleeFrom, entity -> true, fleeDistance, fleeSlowSpeed, fleeFastSpeed, inclusionSelector);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canStart() {
/*  74 */     this.targetEntity = (T)getServerWorld((Entity)this.mob).getClosestEntity(this.mob.getWorld().getEntitiesByClass(this.classToFleeFrom, this.mob.getBoundingBox().expand(this.fleeDistance, 3.0D, this.fleeDistance), livingEntity -> true), this.withinRangePredicate, (LivingEntity)this.mob, this.mob.getX(), this.mob.getY(), this.mob.getZ());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  81 */     if (this.targetEntity == null) {
/*  82 */       return false;
/*     */     }
/*  84 */     Vec3d vec3d = NoPenaltyTargeting.findFrom(this.mob, 16, 7, this.targetEntity.getPos());
/*  85 */     if (vec3d == null)
/*  86 */       return false; 
/*  87 */     if (this.targetEntity.squaredDistanceTo(vec3d.x, vec3d.y, vec3d.z) < this.targetEntity.squaredDistanceTo((Entity)this.mob)) {
/*  88 */       return false;
/*     */     }
/*  90 */     this.fleePath = this.fleeingEntityNavigation.findPathTo(vec3d.x, vec3d.y, vec3d.z, 0);
/*  91 */     return (this.fleePath != null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean shouldContinue() {
/*  98 */     return !this.fleeingEntityNavigation.isIdle();
/*     */   }
/*     */ 
/*     */   
/*     */   public void start() {
/* 103 */     this.fleeingEntityNavigation.startMovingAlong(this.fleePath, this.slowSpeed);
/*     */   }
/*     */ 
/*     */   
/*     */   public void stop() {
/* 108 */     this.targetEntity = null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void tick() {
/* 113 */     if (this.mob.squaredDistanceTo((Entity)this.targetEntity) < 49.0D) {
/* 114 */       this.mob.getNavigation().setSpeed(this.fastSpeed);
/*     */     } else {
/* 116 */       this.mob.getNavigation().setSpeed(this.slowSpeed);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\FleeEntityGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */