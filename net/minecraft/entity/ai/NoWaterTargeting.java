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
/*    */ public class NoWaterTargeting
/*    */ {
/*    */   @Nullable
/*    */   public static Vec3d find(PathAwareEntity entity, int horizontalRange, int verticalRange, int startHeight, Vec3d direction, double angleRange) {
/* 15 */     Vec3d vec3d = direction.subtract(entity.getX(), entity.getY(), entity.getZ());
/* 16 */     boolean bl = NavigationConditions.isPositionTargetInRange(entity, horizontalRange);
/* 17 */     return FuzzyPositions.guessBestPathTarget(entity, () -> {
/*    */           BlockPos blockPos = NoPenaltySolidTargeting.tryMake(pathAwareEntity, i, j, k, vec3d.x, vec3d.z, d, bl);
/* 19 */           return (blockPos == null || NavigationConditions.isWaterAt(pathAwareEntity, blockPos)) ? null : blockPos;
/*    */         });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\NoWaterTargeting.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */