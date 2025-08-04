/*     */ package net.minecraft.entity.ai;
/*     */ 
/*     */ import java.util.Objects;
/*     */ import java.util.function.ToDoubleFunction;
/*     */ import net.minecraft.entity.mob.PathAwareEntity;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FuzzyTargeting
/*     */ {
/*     */   @Nullable
/*     */   public static Vec3d find(PathAwareEntity entity, int horizontalRange, int verticalRange) {
/*  29 */     Objects.requireNonNull(entity); return find(entity, horizontalRange, verticalRange, entity::getPathfindingFavor);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Vec3d find(PathAwareEntity entity, int horizontalRange, int verticalRange, ToDoubleFunction<BlockPos> scorer) {
/*  44 */     boolean bl = NavigationConditions.isPositionTargetInRange(entity, horizontalRange);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  49 */     return FuzzyPositions.guessBest(() -> { BlockPos blockPos = FuzzyPositions.localFuzz(pathAwareEntity.getRandom(), i, j); BlockPos blockPos2 = towardTarget(pathAwareEntity, i, bl, blockPos); return (blockPos2 == null) ? null : validate(pathAwareEntity, blockPos2); }scorer);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Vec3d findTo(PathAwareEntity entity, int horizontalRange, int verticalRange, Vec3d end) {
/*  63 */     Vec3d vec3d = end.subtract(entity.getX(), entity.getY(), entity.getZ());
/*  64 */     boolean bl = NavigationConditions.isPositionTargetInRange(entity, horizontalRange);
/*  65 */     return findValid(entity, horizontalRange, verticalRange, vec3d, bl);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Vec3d findFrom(PathAwareEntity entity, int horizontalRange, int verticalRange, Vec3d start) {
/*  80 */     Vec3d vec3d = entity.getPos().subtract(start);
/*  81 */     boolean bl = NavigationConditions.isPositionTargetInRange(entity, horizontalRange);
/*  82 */     return findValid(entity, horizontalRange, verticalRange, vec3d, bl);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static Vec3d findValid(PathAwareEntity entity, int horizontalRange, int verticalRange, Vec3d direction, boolean posTargetInRange) {
/*  87 */     return FuzzyPositions.guessBestPathTarget(entity, () -> {
/*     */           BlockPos blockPos = FuzzyPositions.localFuzz(pathAwareEntity.getRandom(), i, j, 0, vec3d.x, vec3d.z, 1.5707963705062866D);
/*     */           if (blockPos == null) {
/*     */             return null;
/*     */           }
/*     */           BlockPos blockPos2 = towardTarget(pathAwareEntity, i, bl, blockPos);
/*     */           return (blockPos2 == null) ? null : validate(pathAwareEntity, blockPos2);
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static BlockPos validate(PathAwareEntity entity, BlockPos pos) {
/* 108 */     pos = FuzzyPositions.upWhile(pos, entity.getWorld().getTopYInclusive(), currentPos -> NavigationConditions.isSolidAt(pathAwareEntity, currentPos));
/* 109 */     return (NavigationConditions.isWaterAt(entity, pos) || NavigationConditions.hasPathfindingPenalty(entity, pos)) ? null : pos;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static BlockPos towardTarget(PathAwareEntity entity, int horizontalRange, boolean posTargetInRange, BlockPos relativeInRangePos) {
/* 122 */     BlockPos blockPos = FuzzyPositions.towardTarget(entity, horizontalRange, entity.getRandom(), relativeInRangePos);
/* 123 */     if (NavigationConditions.isHeightInvalid(blockPos, entity) || NavigationConditions.isPositionTargetOutOfWalkRange(posTargetInRange, entity, blockPos) || NavigationConditions.isInvalidPosition(entity.getNavigation(), blockPos))
/*     */     {
/*     */ 
/*     */       
/* 127 */       return null; }  return blockPos;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\FuzzyTargeting.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */