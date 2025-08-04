/*    */ package net.minecraft.entity.ai.pathing;
/*    */ 
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class AmphibiousSwimNavigation extends EntityNavigation {
/*    */   public AmphibiousSwimNavigation(MobEntity mobEntity, World world) {
/* 10 */     super(mobEntity, world);
/*    */   }
/*    */ 
/*    */   
/*    */   protected PathNodeNavigator createPathNodeNavigator(int range) {
/* 15 */     this.nodeMaker = new AmphibiousPathNodeMaker(false);
/* 16 */     return new PathNodeNavigator(this.nodeMaker, range);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean isAtValidPosition() {
/* 21 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   protected Vec3d getPos() {
/* 26 */     return new Vec3d(this.entity.getX(), this.entity.getBodyY(0.5D), this.entity.getZ());
/*    */   }
/*    */ 
/*    */   
/*    */   protected double adjustTargetY(Vec3d pos) {
/* 31 */     return pos.y;
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPathDirectlyThrough(Vec3d origin, Vec3d target) {
/* 36 */     return this.entity.isInFluid() ? doesNotCollide(this.entity, origin, target, false) : false;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isValidPosition(BlockPos pos) {
/* 41 */     return !this.world.getBlockState(pos.down()).isAir();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setCanSwim(boolean canSwim) {}
/*    */ 
/*    */   
/*    */   public boolean canControlOpeningDoors() {
/* 50 */     return true;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\pathing\AmphibiousSwimNavigation.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */