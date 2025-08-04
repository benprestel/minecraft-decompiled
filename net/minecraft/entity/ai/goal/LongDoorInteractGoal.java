/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ 
/*    */ public class LongDoorInteractGoal extends DoorInteractGoal {
/*    */   private final boolean delayedClose;
/*    */   private int ticksLeft;
/*    */   
/*    */   public LongDoorInteractGoal(MobEntity mob, boolean delayedClose) {
/* 10 */     super(mob);
/* 11 */     this.mob = mob;
/* 12 */     this.delayedClose = delayedClose;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean shouldContinue() {
/* 17 */     return (this.delayedClose && this.ticksLeft > 0 && super.shouldContinue());
/*    */   }
/*    */ 
/*    */   
/*    */   public void start() {
/* 22 */     this.ticksLeft = 20;
/* 23 */     setDoorOpen(true);
/*    */   }
/*    */ 
/*    */   
/*    */   public void stop() {
/* 28 */     setDoorOpen(false);
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 33 */     this.ticksLeft--;
/* 34 */     super.tick();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\LongDoorInteractGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */