/*    */ package net.minecraft.entity.ai;
/*    */ 
/*    */ import net.minecraft.entity.mob.PathAwareEntity;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class NoPenaltySolidTargeting
/*    */ {
/*    */   @Nullable
/*    */   public static Vec3d find(PathAwareEntity entity, int horizontalRange, int verticalRange, int startHeight, double directionX, double directionZ, double rangeAngle) {
/* 17 */     boolean bl = NavigationConditions.isPositionTargetInRange(entity, horizontalRange);
/* 18 */     return FuzzyPositions.guessBestPathTarget(entity, () -> tryMake(pathAwareEntity, i, j, k, d, e, f, bl));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static BlockPos tryMake(PathAwareEntity entity, int horizontalRange, int verticalRange, int startHeight, double directionX, double directionZ, double rangeAngle, boolean posTargetInRange) {
/* 32 */     BlockPos blockPos = FuzzyPositions.localFuzz(entity.getRandom(), horizontalRange, verticalRange, startHeight, directionX, directionZ, rangeAngle);
/* 33 */     if (blockPos == null) {
/* 34 */       return null;
/*    */     }
/* 36 */     BlockPos blockPos2 = FuzzyPositions.towardTarget(entity, horizontalRange, entity.getRandom(), blockPos);
/* 37 */     if (NavigationConditions.isHeightInvalid(blockPos2, entity) || NavigationConditions.isPositionTargetOutOfWalkRange(posTargetInRange, entity, blockPos2))
/*    */     {
/*    */ 
/*    */       
/* 41 */       return null; }  blockPos2 = FuzzyPositions.upWhile(blockPos2, entity.getWorld().getTopYInclusive(), pos -> NavigationConditions.isSolidAt(pathAwareEntity, pos)); if (NavigationConditions.hasPathfindingPenalty(entity, blockPos2)) return null;  return blockPos2;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\NoPenaltySolidTargeting.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */