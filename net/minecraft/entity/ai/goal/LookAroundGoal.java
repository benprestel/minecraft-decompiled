/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import java.util.EnumSet;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ 
/*    */ public class LookAroundGoal extends Goal {
/*    */   private final MobEntity mob;
/*    */   private double deltaX;
/*    */   private double deltaZ;
/*    */   private int lookTime;
/*    */   
/*    */   public LookAroundGoal(MobEntity mob) {
/* 13 */     this.mob = mob;
/* 14 */     setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canStart() {
/* 19 */     return (this.mob.getRandom().nextFloat() < 0.02F);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean shouldContinue() {
/* 24 */     return (this.lookTime >= 0);
/*    */   }
/*    */ 
/*    */   
/*    */   public void start() {
/* 29 */     double d = 6.283185307179586D * this.mob.getRandom().nextDouble();
/* 30 */     this.deltaX = Math.cos(d);
/* 31 */     this.deltaZ = Math.sin(d);
/* 32 */     this.lookTime = 20 + this.mob.getRandom().nextInt(20);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean shouldRunEveryTick() {
/* 37 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 42 */     this.lookTime--;
/* 43 */     this.mob.getLookControl().lookAt(this.mob.getX() + this.deltaX, this.mob.getEyeY(), this.mob.getZ() + this.deltaZ);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\LookAroundGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */