/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import java.util.EnumSet;
/*    */ import net.minecraft.entity.mob.PathAwareEntity;
/*    */ import net.minecraft.entity.passive.CatEntity;
/*    */ import net.minecraft.registry.tag.BlockTags;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.WorldView;
/*    */ 
/*    */ 
/*    */ public class GoToBedAndSleepGoal
/*    */   extends MoveToTargetPosGoal
/*    */ {
/*    */   private final CatEntity cat;
/*    */   
/*    */   public GoToBedAndSleepGoal(CatEntity cat, double speed, int range) {
/* 17 */     super((PathAwareEntity)cat, speed, range, 6);
/* 18 */     this.cat = cat;
/* 19 */     this.lowestY = -2;
/* 20 */     setControls(EnumSet.of(Goal.Control.JUMP, Goal.Control.MOVE));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canStart() {
/* 25 */     return (this.cat.isTamed() && !this.cat.isSitting() && !this.cat.isInSleepingPose() && super.canStart());
/*    */   }
/*    */ 
/*    */   
/*    */   public void start() {
/* 30 */     super.start();
/* 31 */     this.cat.setInSittingPose(false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getInterval(PathAwareEntity mob) {
/* 36 */     return 40;
/*    */   }
/*    */ 
/*    */   
/*    */   public void stop() {
/* 41 */     super.stop();
/* 42 */     this.cat.setInSleepingPose(false);
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 47 */     super.tick();
/* 48 */     this.cat.setInSittingPose(false);
/* 49 */     if (!hasReached()) {
/* 50 */       this.cat.setInSleepingPose(false);
/* 51 */     } else if (!this.cat.isInSleepingPose()) {
/* 52 */       this.cat.setInSleepingPose(true);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean isTargetPos(WorldView world, BlockPos pos) {
/* 58 */     return (world.isAir(pos.up()) && world.getBlockState(pos).isIn(BlockTags.BEDS));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\GoToBedAndSleepGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */