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
/*    */ public class AboveGroundTargeting
/*    */ {
/*    */   @Nullable
/*    */   public static Vec3d find(PathAwareEntity entity, int horizontalRange, int verticalRange, double x, double z, float angle, int maxAboveSolid, int minAboveSolid) {
/* 15 */     boolean bl = NavigationConditions.isPositionTargetInRange(entity, horizontalRange);
/*    */     
/* 17 */     return FuzzyPositions.guessBestPathTarget(entity, () -> {
/*    */           BlockPos blockPos = FuzzyPositions.localFuzz(pathAwareEntity.getRandom(), i, j, 0, d, e, f);
/*    */ 
/*    */           
/*    */           if (blockPos == null) {
/*    */             return null;
/*    */           }
/*    */           
/*    */           BlockPos blockPos2 = FuzzyTargeting.towardTarget(pathAwareEntity, i, bl, blockPos);
/*    */           
/*    */           if (blockPos2 == null) {
/*    */             return null;
/*    */           }
/*    */           
/*    */           blockPos2 = FuzzyPositions.upWhile(blockPos2, pathAwareEntity.getRandom().nextInt(k - l + 1) + l, pathAwareEntity.getWorld().getTopYInclusive(), ());
/*    */           
/* 33 */           return (NavigationConditions.isWaterAt(pathAwareEntity, blockPos2) || NavigationConditions.hasPathfindingPenalty(pathAwareEntity, blockPos2)) ? null : blockPos2;
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\AboveGroundTargeting.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */