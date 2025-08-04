/*    */ package net.minecraft.entity.mob;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.SpawnReason;
/*    */ import net.minecraft.entity.ai.brain.MemoryModuleType;
/*    */ import net.minecraft.entity.ai.goal.Goal;
/*    */ import net.minecraft.entity.ai.goal.PrioritizedGoal;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import net.minecraft.world.WorldView;
/*    */ 
/*    */ public abstract class PathAwareEntity
/*    */   extends MobEntity {
/*    */   protected static final float DEFAULT_PATHFINDING_FAVOR = 0.0F;
/*    */   
/*    */   protected PathAwareEntity(EntityType<? extends PathAwareEntity> entityType, World world) {
/* 20 */     super((EntityType)entityType, world);
/*    */   }
/*    */   
/*    */   public float getPathfindingFavor(BlockPos pos) {
/* 24 */     return getPathfindingFavor(pos, (WorldView)getWorld());
/*    */   }
/*    */   
/*    */   public float getPathfindingFavor(BlockPos pos, WorldView world) {
/* 28 */     return 0.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canSpawn(WorldAccess world, SpawnReason spawnReason) {
/* 33 */     return (getPathfindingFavor(getBlockPos(), (WorldView)world) >= 0.0F);
/*    */   }
/*    */   
/*    */   public boolean isNavigating() {
/* 37 */     return !getNavigation().isIdle();
/*    */   }
/*    */   
/*    */   public boolean isPanicking() {
/* 41 */     if (this.brain.hasMemoryModule(MemoryModuleType.IS_PANICKING)) {
/* 42 */       return this.brain.getOptionalRegisteredMemory(MemoryModuleType.IS_PANICKING).isPresent();
/*    */     }
/* 44 */     for (PrioritizedGoal prioritizedGoal : this.goalSelector.getGoals()) {
/* 45 */       if (prioritizedGoal.isRunning() && prioritizedGoal.getGoal() instanceof net.minecraft.entity.ai.goal.EscapeDangerGoal) {
/* 46 */         return true;
/*    */       }
/*    */     } 
/*    */     
/* 50 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean shouldFollowLeash() {
/* 55 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void onShortLeashTick(Entity entity) {
/* 60 */     super.onShortLeashTick(entity);
/* 61 */     if (shouldFollowLeash() && !isPanicking()) {
/* 62 */       this.goalSelector.enableControl(Goal.Control.MOVE);
/* 63 */       float f = 2.0F;
/* 64 */       float g = distanceTo(entity);
/* 65 */       Vec3d vec3d = (new Vec3d(entity.getX() - getX(), entity.getY() - getY(), entity.getZ() - getZ())).normalize().multiply(Math.max(g - 2.0F, 0.0F));
/*    */ 
/*    */       
/* 68 */       getNavigation().startMovingTo(getX() + vec3d.x, getY() + vec3d.y, getZ() + vec3d.z, getFollowLeashSpeed());
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public void beforeLeashTick(Entity leashHolder) {
/* 74 */     setPositionTarget(leashHolder.getBlockPos(), (int)getElasticLeashDistance() - 1);
/* 75 */     super.beforeLeashTick(leashHolder);
/*    */   }
/*    */   
/*    */   protected double getFollowLeashSpeed() {
/* 79 */     return 1.0D;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\PathAwareEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */