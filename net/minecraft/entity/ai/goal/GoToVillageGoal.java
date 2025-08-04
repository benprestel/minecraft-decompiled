/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import java.util.EnumSet;
/*    */ import net.minecraft.entity.ai.FuzzyTargeting;
/*    */ import net.minecraft.entity.ai.pathing.EntityNavigation;
/*    */ import net.minecraft.entity.mob.PathAwareEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.ChunkSectionPos;
/*    */ import net.minecraft.util.math.Position;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.Heightmap;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class GoToVillageGoal
/*    */   extends Goal {
/*    */   private static final int field_30228 = 10;
/*    */   private final PathAwareEntity mob;
/*    */   
/*    */   public GoToVillageGoal(PathAwareEntity mob, int searchRange) {
/* 23 */     this.mob = mob;
/* 24 */     this.searchRange = toGoalTicks(searchRange);
/* 25 */     setControls(EnumSet.of(Goal.Control.MOVE));
/*    */   }
/*    */   private final int searchRange; @Nullable
/*    */   private BlockPos targetPosition;
/*    */   public boolean canStart() {
/* 30 */     if (this.mob.hasControllingPassenger())
/* 31 */       return false; 
/* 32 */     if (this.mob.getWorld().isDay())
/* 33 */       return false; 
/* 34 */     if (this.mob.getRandom().nextInt(this.searchRange) != 0) {
/* 35 */       return false;
/*    */     }
/* 37 */     ServerWorld serverWorld = (ServerWorld)this.mob.getWorld();
/* 38 */     BlockPos blockPos = this.mob.getBlockPos();
/* 39 */     if (!serverWorld.isNearOccupiedPointOfInterest(blockPos, 6)) {
/* 40 */       return false;
/*    */     }
/* 42 */     Vec3d vec3d = FuzzyTargeting.find(this.mob, 15, 7, blockPos -> -serverWorld.getOccupiedPointOfInterestDistance(ChunkSectionPos.from(blockPos)));
/* 43 */     this.targetPosition = (vec3d == null) ? null : BlockPos.ofFloored((Position)vec3d);
/* 44 */     return (this.targetPosition != null);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean shouldContinue() {
/* 51 */     return (this.targetPosition != null && !this.mob.getNavigation().isIdle() && this.mob.getNavigation().getTargetPos().equals(this.targetPosition));
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 56 */     if (this.targetPosition == null)
/* 57 */       return;  EntityNavigation entityNavigation = this.mob.getNavigation();
/* 58 */     if (entityNavigation.isIdle() && !this.targetPosition.isWithinDistance((Position)this.mob.getPos(), 10.0D)) {
/* 59 */       Vec3d vec3d = Vec3d.ofBottomCenter((Vec3i)this.targetPosition);
/* 60 */       Vec3d vec3d2 = this.mob.getPos();
/* 61 */       Vec3d vec3d3 = vec3d2.subtract(vec3d);
/* 62 */       vec3d = vec3d3.multiply(0.4D).add(vec3d);
/* 63 */       Vec3d vec3d4 = vec3d.subtract(vec3d2).normalize().multiply(10.0D).add(vec3d2);
/* 64 */       BlockPos blockPos = BlockPos.ofFloored((Position)vec3d4);
/* 65 */       blockPos = this.mob.getWorld().getTopPosition(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, blockPos);
/* 66 */       if (!entityNavigation.startMovingTo(blockPos.getX(), blockPos.getY(), blockPos.getZ(), 1.0D)) {
/* 67 */         findOtherWaypoint();
/*    */       }
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   private void findOtherWaypoint() {
/* 74 */     Random random = this.mob.getRandom();
/* 75 */     BlockPos blockPos = this.mob.getWorld().getTopPosition(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, this.mob.getBlockPos().add(-8 + random.nextInt(16), 0, -8 + random.nextInt(16)));
/*    */ 
/*    */     
/* 78 */     this.mob.getNavigation().startMovingTo(blockPos.getX(), blockPos.getY(), blockPos.getZ(), 1.0D);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\GoToVillageGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */