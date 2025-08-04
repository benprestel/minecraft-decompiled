/*    */ package net.minecraft.entity.ai.pathing;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.server.network.DebugInfoSender;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class BirdNavigation extends EntityNavigation {
/*    */   public BirdNavigation(MobEntity mobEntity, World world) {
/* 13 */     super(mobEntity, world);
/*    */   }
/*    */ 
/*    */   
/*    */   protected PathNodeNavigator createPathNodeNavigator(int range) {
/* 18 */     this.nodeMaker = new BirdPathNodeMaker();
/* 19 */     return new PathNodeNavigator(this.nodeMaker, range);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPathDirectlyThrough(Vec3d origin, Vec3d target) {
/* 24 */     return doesNotCollide(this.entity, origin, target, true);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean isAtValidPosition() {
/* 29 */     return ((canSwim() && this.entity.isInFluid()) || !this.entity.hasVehicle());
/*    */   }
/*    */ 
/*    */   
/*    */   protected Vec3d getPos() {
/* 34 */     return this.entity.getPos();
/*    */   }
/*    */ 
/*    */   
/*    */   public Path findPathTo(Entity entity, int distance) {
/* 39 */     return findPathTo(entity.getBlockPos(), distance);
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 44 */     this.tickCount++;
/* 45 */     if (this.inRecalculationCooldown) {
/* 46 */       recalculatePath();
/*    */     }
/*    */     
/* 49 */     if (isIdle())
/* 50 */       return;  if (isAtValidPosition()) {
/* 51 */       continueFollowingPath();
/* 52 */     } else if (this.currentPath != null && !this.currentPath.isFinished()) {
/* 53 */       Vec3d vec3d1 = this.currentPath.getNodePosition((Entity)this.entity);
/* 54 */       if (this.entity.getBlockX() == MathHelper.floor(vec3d1.x) && this.entity.getBlockY() == MathHelper.floor(vec3d1.y) && this.entity.getBlockZ() == MathHelper.floor(vec3d1.z))
/*    */       {
/*    */         
/* 57 */         this.currentPath.next();
/*    */       }
/*    */     } 
/*    */     
/* 61 */     DebugInfoSender.sendPathfindingData(this.world, this.entity, this.currentPath, this.nodeReachProximity);
/* 62 */     if (isIdle())
/* 63 */       return;  Vec3d vec3d = this.currentPath.getNodePosition((Entity)this.entity);
/* 64 */     this.entity.getMoveControl().moveTo(vec3d.x, vec3d.y, vec3d.z, this.speed);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean isValidPosition(BlockPos pos) {
/* 71 */     return this.world.getBlockState(pos).hasSolidTopSurface((BlockView)this.world, pos, (Entity)this.entity);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canControlOpeningDoors() {
/* 76 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\pathing\BirdNavigation.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */