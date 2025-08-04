/*     */ package net.minecraft.entity.mob;
/*     */ 
/*     */ import java.util.EnumSet;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.InfestedBlock;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.ai.goal.Goal;
/*     */ import net.minecraft.entity.ai.goal.WanderAroundGoal;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class WanderAndInfestGoal
/*     */   extends WanderAroundGoal
/*     */ {
/*     */   @Nullable
/*     */   private Direction direction;
/*     */   private boolean canInfest;
/*     */   
/*     */   public WanderAndInfestGoal(SilverfishEntity silverfish) {
/* 184 */     super(silverfish, 1.0D, 10);
/* 185 */     setControls(EnumSet.of(Goal.Control.MOVE));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canStart() {
/* 190 */     if (this.mob.getTarget() != null)
/* 191 */       return false; 
/* 192 */     if (!this.mob.getNavigation().isIdle()) {
/* 193 */       return false;
/*     */     }
/* 195 */     Random random = this.mob.getRandom();
/* 196 */     if (getServerWorld((Entity)this.mob).getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING) && random.nextInt(toGoalTicks(10)) == 0) {
/* 197 */       this.direction = Direction.random(random);
/* 198 */       BlockPos blockPos = BlockPos.ofFloored(this.mob.getX(), this.mob.getY() + 0.5D, this.mob.getZ()).offset(this.direction);
/* 199 */       BlockState blockState = this.mob.getWorld().getBlockState(blockPos);
/* 200 */       if (InfestedBlock.isInfestable(blockState)) {
/* 201 */         this.canInfest = true;
/* 202 */         return true;
/*     */       } 
/*     */     } 
/*     */     
/* 206 */     this.canInfest = false;
/* 207 */     return super.canStart();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean shouldContinue() {
/* 213 */     return this.canInfest ? false : super.shouldContinue();
/*     */   }
/*     */ 
/*     */   
/*     */   public void start() {
/* 218 */     if (!this.canInfest) {
/* 219 */       super.start(); return;
/*     */     } 
/* 221 */     World world = this.mob.getWorld();
/* 222 */     BlockPos blockPos = BlockPos.ofFloored(this.mob.getX(), this.mob.getY() + 0.5D, this.mob.getZ()).offset(this.direction);
/* 223 */     BlockState blockState = world.getBlockState(blockPos);
/* 224 */     if (InfestedBlock.isInfestable(blockState)) {
/* 225 */       world.setBlockState(blockPos, InfestedBlock.fromRegularState(blockState), 3);
/* 226 */       this.mob.playSpawnEffects();
/* 227 */       this.mob.discard();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\SilverfishEntity$WanderAndInfestGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */