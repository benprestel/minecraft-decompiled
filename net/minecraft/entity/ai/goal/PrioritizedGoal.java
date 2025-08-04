/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import java.util.EnumSet;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class PrioritizedGoal extends Goal {
/*    */   private final Goal goal;
/*    */   private final int priority;
/*    */   private boolean running;
/*    */   
/*    */   public PrioritizedGoal(int priority, Goal goal) {
/* 12 */     this.priority = priority;
/* 13 */     this.goal = goal;
/*    */   }
/*    */   
/*    */   public boolean canBeReplacedBy(PrioritizedGoal goal) {
/* 17 */     return (canStop() && goal.getPriority() < getPriority());
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canStart() {
/* 22 */     return this.goal.canStart();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean shouldContinue() {
/* 27 */     return this.goal.shouldContinue();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canStop() {
/* 32 */     return this.goal.canStop();
/*    */   }
/*    */ 
/*    */   
/*    */   public void start() {
/* 37 */     if (this.running)
/* 38 */       return;  this.running = true;
/* 39 */     this.goal.start();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void stop() {
/* 45 */     if (!this.running)
/* 46 */       return;  this.running = false;
/* 47 */     this.goal.stop();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean shouldRunEveryTick() {
/* 53 */     return this.goal.shouldRunEveryTick();
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getTickCount(int ticks) {
/* 58 */     return this.goal.getTickCount(ticks);
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 63 */     this.goal.tick();
/*    */   }
/*    */ 
/*    */   
/*    */   public void setControls(EnumSet<Goal.Control> controls) {
/* 68 */     this.goal.setControls(controls);
/*    */   }
/*    */ 
/*    */   
/*    */   public EnumSet<Goal.Control> getControls() {
/* 73 */     return this.goal.getControls();
/*    */   }
/*    */   
/*    */   public boolean isRunning() {
/* 77 */     return this.running;
/*    */   }
/*    */   
/*    */   public int getPriority() {
/* 81 */     return this.priority;
/*    */   }
/*    */   
/*    */   public Goal getGoal() {
/* 85 */     return this.goal;
/*    */   }
/*    */   
/*    */   public boolean equals(@Nullable Object o) {
/* 89 */     if (this == o) {
/* 90 */       return true;
/*    */     }
/* 92 */     return (o == null || getClass() != o.getClass()) ? false : this.goal.equals(((PrioritizedGoal)o).goal);
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 97 */     return this.goal.hashCode();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\PrioritizedGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */