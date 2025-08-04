/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import net.minecraft.entity.ai.NoPenaltyTargeting;
/*    */ import net.minecraft.entity.ai.brain.task.TargetUtil;
/*    */ import net.minecraft.entity.mob.PathAwareEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.ChunkSectionPos;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class WanderAroundPointOfInterestGoal extends WanderAroundGoal {
/*    */   private static final int HORIZONTAL_RANGE = 10;
/*    */   
/*    */   public WanderAroundPointOfInterestGoal(PathAwareEntity entity, double speed, boolean canDespawn) {
/* 17 */     super(entity, speed, 10, canDespawn);
/*    */   }
/*    */   private static final int VERTICAL_RANGE = 7;
/*    */   
/*    */   public boolean canStart() {
/* 22 */     ServerWorld serverWorld = (ServerWorld)this.mob.getWorld();
/* 23 */     BlockPos blockPos = this.mob.getBlockPos();
/* 24 */     return serverWorld.isNearOccupiedPointOfInterest(blockPos) ? false : super.canStart();
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   protected Vec3d getWanderTarget() {
/* 30 */     ServerWorld serverWorld = (ServerWorld)this.mob.getWorld();
/* 31 */     BlockPos blockPos = this.mob.getBlockPos();
/* 32 */     ChunkSectionPos chunkSectionPos = ChunkSectionPos.from(blockPos);
/* 33 */     ChunkSectionPos chunkSectionPos2 = TargetUtil.getPosClosestToOccupiedPointOfInterest(serverWorld, chunkSectionPos, 2);
/* 34 */     if (chunkSectionPos2 != chunkSectionPos)
/* 35 */       return NoPenaltyTargeting.findTo(this.mob, 10, 7, Vec3d.ofBottomCenter((Vec3i)chunkSectionPos2.getCenterPos()), 1.5707963705062866D); 
/* 36 */     return null;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\WanderAroundPointOfInterestGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */