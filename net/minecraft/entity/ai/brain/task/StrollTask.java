/*    */ package net.minecraft.entity.ai.brain.task;
/*    */ import com.mojang.datafixers.kinds.App;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.entity.ai.FuzzyTargeting;
/*    */ import net.minecraft.entity.ai.NoPenaltySolidTargeting;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.ai.brain.MemoryQueryResult;
/*    */ import net.minecraft.entity.ai.brain.WalkTarget;
/*    */ import net.minecraft.entity.mob.PathAwareEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Position;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class StrollTask {
/*    */   private static final int DEFAULT_HORIZONTAL_RADIUS = 10;
/*    */   
/*    */   public static SingleTickTask<PathAwareEntity> create(float speed) {
/* 22 */     return create(speed, true);
/*    */   }
/*    */   private static final int DEFAULT_VERTICAL_RADIUS = 7; private static final int[][] RADII = new int[][] { { 1, 1 }, { 3, 3 }, { 5, 5 }, { 6, 5 }, { 7, 7 }, { 10, 7 } };
/*    */   public static SingleTickTask<PathAwareEntity> create(float speed, boolean strollInsideWater) {
/* 26 */     return create(speed, entity -> FuzzyTargeting.find(entity, 10, 7), strollInsideWater ? (entity -> true) : (entity -> !entity.isTouchingWater()));
/*    */   }
/*    */   
/*    */   public static Task<PathAwareEntity> create(float speed, int horizontalRadius, int verticalRadius) {
/* 30 */     return create(speed, entity -> FuzzyTargeting.find(entity, i, j), entity -> true);
/*    */   }
/*    */   
/*    */   public static Task<PathAwareEntity> createSolidTargeting(float speed) {
/* 34 */     return create(speed, entity -> findTargetPos(entity, 10, 7), entity -> true);
/*    */   }
/*    */   
/*    */   public static Task<PathAwareEntity> createDynamicRadius(float speed) {
/* 38 */     return create(speed, StrollTask::findTargetPos, Entity::isTouchingWater);
/*    */   }
/*    */ 
/*    */   
/*    */   private static SingleTickTask<PathAwareEntity> create(float speed, Function<PathAwareEntity, Vec3d> targetGetter, Predicate<PathAwareEntity> shouldRun) {
/* 43 */     return TaskTriggerer.task(context -> context.group(context.queryMemoryAbsent(MemoryModuleType.WALK_TARGET)).apply(context, ()));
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
/*    */   private static Vec3d findTargetPos(PathAwareEntity entity) {
/* 57 */     Vec3d vec3d = null;
/* 58 */     Vec3d vec3d2 = null;
/*    */     
/* 60 */     for (int[] is : RADII) {
/* 61 */       if (vec3d == null) {
/* 62 */         vec3d2 = TargetUtil.find(entity, is[0], is[1]);
/*    */       } else {
/* 64 */         vec3d2 = entity.getPos().add(entity.getPos().relativize(vec3d).normalize().multiply(is[0], is[1], is[0]));
/*    */       } 
/*    */       
/* 67 */       if (vec3d2 == null || entity.getWorld().getFluidState(BlockPos.ofFloored((Position)vec3d2)).isEmpty()) {
/* 68 */         return vec3d;
/*    */       }
/*    */       
/* 71 */       vec3d = vec3d2;
/*    */     } 
/*    */     
/* 74 */     return vec3d2;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   private static Vec3d findTargetPos(PathAwareEntity entity, int horizontalRadius, int verticalRadius) {
/* 79 */     Vec3d vec3d = entity.getRotationVec(0.0F);
/* 80 */     return NoPenaltySolidTargeting.find(entity, horizontalRadius, verticalRadius, -2, vec3d.x, vec3d.z, 1.5707963705062866D);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\task\StrollTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */