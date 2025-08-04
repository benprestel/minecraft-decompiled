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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class NoPenaltyTargeting
/*    */ {
/*    */   @Nullable
/*    */   public static Vec3d find(PathAwareEntity entity, int horizontalRange, int verticalRange) {
/* 24 */     boolean bl = NavigationConditions.isPositionTargetInRange(entity, horizontalRange);
/* 25 */     return FuzzyPositions.guessBestPathTarget(entity, () -> {
/*    */           BlockPos blockPos = FuzzyPositions.localFuzz(pathAwareEntity.getRandom(), i, j);
/*    */           return tryMake(pathAwareEntity, i, bl, blockPos);
/*    */         });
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
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static Vec3d findTo(PathAwareEntity entity, int horizontalRange, int verticalRange, Vec3d end, double angleRange) {
/* 44 */     Vec3d vec3d = end.subtract(entity.getX(), entity.getY(), entity.getZ());
/* 45 */     boolean bl = NavigationConditions.isPositionTargetInRange(entity, horizontalRange);
/* 46 */     return FuzzyPositions.guessBestPathTarget(entity, () -> {
/*    */           BlockPos blockPos = FuzzyPositions.localFuzz(pathAwareEntity.getRandom(), i, j, 0, vec3d.x, vec3d.z, d);
/*    */           return (blockPos == null) ? null : tryMake(pathAwareEntity, i, bl, blockPos);
/*    */         });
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
/*    */   
/*    */   @Nullable
/*    */   public static Vec3d findFrom(PathAwareEntity entity, int horizontalRange, int verticalRange, Vec3d start) {
/* 64 */     Vec3d vec3d = entity.getPos().subtract(start);
/* 65 */     boolean bl = NavigationConditions.isPositionTargetInRange(entity, horizontalRange);
/* 66 */     return FuzzyPositions.guessBestPathTarget(entity, () -> {
/*    */           BlockPos blockPos = FuzzyPositions.localFuzz(pathAwareEntity.getRandom(), i, j, 0, vec3d.x, vec3d.z, 1.5707963705062866D);
/*    */           return (blockPos == null) ? null : tryMake(pathAwareEntity, i, bl, blockPos);
/*    */         });
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   private static BlockPos tryMake(PathAwareEntity entity, int horizontalRange, boolean posTargetInRange, BlockPos fuzz) {
/* 74 */     BlockPos blockPos = FuzzyPositions.towardTarget(entity, horizontalRange, entity.getRandom(), fuzz);
/* 75 */     if (NavigationConditions.isHeightInvalid(blockPos, entity) || NavigationConditions.isPositionTargetOutOfWalkRange(posTargetInRange, entity, blockPos) || NavigationConditions.isInvalidPosition(entity.getNavigation(), blockPos) || NavigationConditions.hasPathfindingPenalty(entity, blockPos))
/*    */     {
/*    */ 
/*    */ 
/*    */       
/* 80 */       return null; }  return blockPos;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\NoPenaltyTargeting.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */