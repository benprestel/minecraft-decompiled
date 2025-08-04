/*    */ package net.minecraft.entity.ai;
/*    */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*    */ import net.minecraft.entity.ai.pathing.LandPathNodeMaker;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.entity.mob.PathAwareEntity;
/*    */ import net.minecraft.registry.tag.FluidTags;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Position;
/*    */ 
/*    */ public class NavigationConditions {
/*    */   public static boolean hasMobNavigation(MobEntity entity) {
/* 12 */     return entity.getNavigation().canControlOpeningDoors();
/*    */   }
/*    */   
/*    */   public static boolean isPositionTargetInRange(PathAwareEntity entity, int extraDistance) {
/* 16 */     return (entity.hasPositionTarget() && entity.getPositionTarget().isWithinDistance((Position)entity.getPos(), (entity.getPositionTargetRange() + extraDistance + 1)));
/*    */   }
/*    */   
/*    */   public static boolean isHeightInvalid(BlockPos pos, PathAwareEntity entity) {
/* 20 */     return entity.getWorld().isOutOfHeightLimit(pos.getY());
/*    */   }
/*    */   
/*    */   public static boolean isPositionTargetOutOfWalkRange(boolean posTargetInRange, PathAwareEntity entity, BlockPos pos) {
/* 24 */     return (posTargetInRange && !entity.isInPositionTargetRange(pos));
/*    */   }
/*    */   
/*    */   public static boolean isInvalidPosition(EntityNavigation navigation, BlockPos pos) {
/* 28 */     return !navigation.isValidPosition(pos);
/*    */   }
/*    */   
/*    */   public static boolean isWaterAt(PathAwareEntity entity, BlockPos pos) {
/* 32 */     return entity.getWorld().getFluidState(pos).isIn(FluidTags.WATER);
/*    */   }
/*    */   
/*    */   public static boolean hasPathfindingPenalty(PathAwareEntity entity, BlockPos pos) {
/* 36 */     return (entity.getPathfindingPenalty(LandPathNodeMaker.getLandNodeType((MobEntity)entity, pos)) != 0.0F);
/*    */   }
/*    */   
/*    */   public static boolean isSolidAt(PathAwareEntity entity, BlockPos pos) {
/* 40 */     return entity.getWorld().getBlockState(pos).isSolid();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\NavigationConditions.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */