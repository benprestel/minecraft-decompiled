/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import java.util.EnumSet;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.entity.MovementType;
/*    */ import net.minecraft.entity.ai.pathing.NavigationType;
/*    */ import net.minecraft.entity.mob.PathAwareEntity;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.MathHelper;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.world.WorldView;
/*    */ 
/*    */ public class BreatheAirGoal extends Goal {
/*    */   private final PathAwareEntity mob;
/*    */   
/*    */   public BreatheAirGoal(PathAwareEntity mob) {
/* 18 */     this.mob = mob;
/* 19 */     setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canStart() {
/* 24 */     return (this.mob.getAir() < 140);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean shouldContinue() {
/* 29 */     return canStart();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canStop() {
/* 34 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public void start() {
/* 39 */     moveToAir();
/*    */   }
/*    */   
/*    */   private void moveToAir() {
/* 43 */     Iterable<BlockPos> iterable = BlockPos.iterate(
/* 44 */         MathHelper.floor(this.mob.getX() - 1.0D), this.mob
/* 45 */         .getBlockY(), 
/* 46 */         MathHelper.floor(this.mob.getZ() - 1.0D), 
/* 47 */         MathHelper.floor(this.mob.getX() + 1.0D), 
/* 48 */         MathHelper.floor(this.mob.getY() + 8.0D), 
/* 49 */         MathHelper.floor(this.mob.getZ() + 1.0D));
/*    */     
/* 51 */     BlockPos blockPos = null;
/*    */     
/* 53 */     for (BlockPos blockPos2 : iterable) {
/* 54 */       if (isAirPos((WorldView)this.mob.getWorld(), blockPos2)) {
/* 55 */         blockPos = blockPos2;
/*    */         
/*    */         break;
/*    */       } 
/*    */     } 
/* 60 */     if (blockPos == null) {
/* 61 */       blockPos = BlockPos.ofFloored(this.mob.getX(), this.mob.getY() + 8.0D, this.mob.getZ());
/*    */     }
/*    */     
/* 64 */     this.mob.getNavigation().startMovingTo(blockPos.getX(), (blockPos.getY() + 1), blockPos.getZ(), 1.0D);
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 69 */     moveToAir();
/* 70 */     this.mob.updateVelocity(0.02F, new Vec3d(this.mob.sidewaysSpeed, this.mob.upwardSpeed, this.mob.forwardSpeed));
/* 71 */     this.mob.move(MovementType.SELF, this.mob.getVelocity());
/*    */   }
/*    */   
/*    */   private boolean isAirPos(WorldView world, BlockPos pos) {
/* 75 */     BlockState blockState = world.getBlockState(pos);
/* 76 */     return ((world.getFluidState(pos).isEmpty() || blockState.isOf(Blocks.BUBBLE_COLUMN)) && blockState.canPathfindThrough(NavigationType.LAND));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\BreatheAirGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */