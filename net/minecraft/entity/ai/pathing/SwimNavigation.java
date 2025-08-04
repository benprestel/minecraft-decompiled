/*    */ package net.minecraft.entity.ai.pathing;
/*    */ 
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class SwimNavigation extends EntityNavigation {
/*    */   private boolean canJumpOutOfWater;
/*    */   
/*    */   public SwimNavigation(MobEntity mobEntity, World world) {
/* 13 */     super(mobEntity, world);
/*    */   }
/*    */ 
/*    */   
/*    */   protected PathNodeNavigator createPathNodeNavigator(int range) {
/* 18 */     this.canJumpOutOfWater = (this.entity.getType() == EntityType.DOLPHIN);
/* 19 */     this.nodeMaker = new WaterPathNodeMaker(this.canJumpOutOfWater);
/* 20 */     this.nodeMaker.setCanEnterOpenDoors(false);
/* 21 */     return new PathNodeNavigator(this.nodeMaker, range);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean isAtValidPosition() {
/* 26 */     return (this.canJumpOutOfWater || this.entity.isInFluid());
/*    */   }
/*    */ 
/*    */   
/*    */   protected Vec3d getPos() {
/* 31 */     return new Vec3d(this.entity.getX(), this.entity.getBodyY(0.5D), this.entity.getZ());
/*    */   }
/*    */ 
/*    */   
/*    */   protected double adjustTargetY(Vec3d pos) {
/* 36 */     return pos.y;
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPathDirectlyThrough(Vec3d origin, Vec3d target) {
/* 41 */     return doesNotCollide(this.entity, origin, target, false);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isValidPosition(BlockPos pos) {
/* 46 */     return !this.world.getBlockState(pos).isOpaqueFullCube();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setCanSwim(boolean canSwim) {}
/*    */ 
/*    */   
/*    */   public boolean canControlOpeningDoors() {
/* 55 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\pathing\SwimNavigation.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */