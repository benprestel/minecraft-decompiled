/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.util.math.Position;
/*    */ import net.minecraft.world.Difficulty;
/*    */ import net.minecraft.world.GameRules;
/*    */ 
/*    */ public class BreakDoorGoal
/*    */   extends DoorInteractGoal
/*    */ {
/*    */   private static final int MIN_MAX_PROGRESS = 240;
/*    */   private final Predicate<Difficulty> difficultySufficientPredicate;
/*    */   
/*    */   public BreakDoorGoal(MobEntity mob, Predicate<Difficulty> difficultySufficientPredicate) {
/* 18 */     super(mob); this.lastBreakProgress = -1; this.maxProgress = -1;
/* 19 */     this.difficultySufficientPredicate = difficultySufficientPredicate;
/*    */   }
/*    */   protected int breakProgress; protected int lastBreakProgress; protected int maxProgress;
/*    */   public BreakDoorGoal(MobEntity mob, int maxProgress, Predicate<Difficulty> difficultySufficientPredicate) {
/* 23 */     this(mob, difficultySufficientPredicate);
/* 24 */     this.maxProgress = maxProgress;
/*    */   }
/*    */   
/*    */   protected int getMaxProgress() {
/* 28 */     return Math.max(240, this.maxProgress);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canStart() {
/* 33 */     if (!super.canStart()) {
/* 34 */       return false;
/*    */     }
/* 36 */     if (!getServerWorld((Entity)this.mob).getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING))
/* 37 */       return false; 
/* 38 */     return (isDifficultySufficient(this.mob.getWorld().getDifficulty()) && !isDoorOpen());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void start() {
/* 44 */     super.start();
/* 45 */     this.breakProgress = 0;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean shouldContinue() {
/* 50 */     return (this.breakProgress <= getMaxProgress() && !isDoorOpen() && this.doorPos.isWithinDistance((Position)this.mob.getPos(), 2.0D) && isDifficultySufficient(this.mob.getWorld().getDifficulty()));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void stop() {
/* 58 */     super.stop();
/* 59 */     this.mob.getWorld().setBlockBreakingInfo(this.mob.getId(), this.doorPos, -1);
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 64 */     super.tick();
/* 65 */     if (this.mob.getRandom().nextInt(20) == 0) {
/* 66 */       this.mob.getWorld().syncWorldEvent(1019, this.doorPos, 0);
/* 67 */       if (!this.mob.handSwinging) {
/* 68 */         this.mob.swingHand(this.mob.getActiveHand());
/*    */       }
/*    */     } 
/*    */     
/* 72 */     this.breakProgress++;
/* 73 */     int i = (int)(this.breakProgress / getMaxProgress() * 10.0F);
/* 74 */     if (i != this.lastBreakProgress) {
/* 75 */       this.mob.getWorld().setBlockBreakingInfo(this.mob.getId(), this.doorPos, i);
/* 76 */       this.lastBreakProgress = i;
/*    */     } 
/*    */     
/* 79 */     if (this.breakProgress == getMaxProgress() && isDifficultySufficient(this.mob.getWorld().getDifficulty())) {
/* 80 */       this.mob.getWorld().removeBlock(this.doorPos, false);
/* 81 */       this.mob.getWorld().syncWorldEvent(1021, this.doorPos, 0);
/* 82 */       this.mob.getWorld().syncWorldEvent(2001, this.doorPos, Block.getRawIdFromState(this.mob.getWorld().getBlockState(this.doorPos)));
/*    */     } 
/*    */   }
/*    */   
/*    */   private boolean isDifficultySufficient(Difficulty difficulty) {
/* 87 */     return this.difficultySufficientPredicate.test(difficulty);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\BreakDoorGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */