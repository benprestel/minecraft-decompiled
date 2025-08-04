/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import net.minecraft.entity.mob.PathAwareEntity;
/*    */ import net.minecraft.entity.mob.ZombieEntity;
/*    */ 
/*    */ public class ZombieAttackGoal extends MeleeAttackGoal {
/*    */   private final ZombieEntity zombie;
/*    */   
/*    */   public ZombieAttackGoal(ZombieEntity zombie, double speed, boolean pauseWhenMobIdle) {
/* 10 */     super((PathAwareEntity)zombie, speed, pauseWhenMobIdle);
/* 11 */     this.zombie = zombie;
/*    */   }
/*    */   private int ticks;
/*    */   
/*    */   public void start() {
/* 16 */     super.start();
/* 17 */     this.ticks = 0;
/*    */   }
/*    */ 
/*    */   
/*    */   public void stop() {
/* 22 */     super.stop();
/* 23 */     this.zombie.setAttacking(false);
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 28 */     super.tick();
/* 29 */     this.ticks++;
/* 30 */     if (this.ticks >= 5 && getCooldown() < getMaxCooldown() / 2) {
/* 31 */       this.zombie.setAttacking(true);
/*    */     } else {
/* 33 */       this.zombie.setAttacking(false);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\ZombieAttackGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */