/*    */ package net.minecraft.entity.ai.goal;
/*    */ import java.util.EnumSet;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.mob.CreeperEntity;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class CreeperIgniteGoal extends Goal {
/*    */   private final CreeperEntity creeper;
/*    */   @Nullable
/*    */   private LivingEntity target;
/*    */   
/*    */   public CreeperIgniteGoal(CreeperEntity creeper) {
/* 14 */     this.creeper = creeper;
/* 15 */     setControls(EnumSet.of(Goal.Control.MOVE));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canStart() {
/* 20 */     LivingEntity livingEntity = this.creeper.getTarget();
/* 21 */     return (this.creeper.getFuseSpeed() > 0 || (livingEntity != null && this.creeper.squaredDistanceTo((Entity)livingEntity) < 9.0D));
/*    */   }
/*    */ 
/*    */   
/*    */   public void start() {
/* 26 */     this.creeper.getNavigation().stop();
/* 27 */     this.target = this.creeper.getTarget();
/*    */   }
/*    */ 
/*    */   
/*    */   public void stop() {
/* 32 */     this.target = null;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean shouldRunEveryTick() {
/* 37 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 42 */     if (this.target == null) {
/* 43 */       this.creeper.setFuseSpeed(-1); return;
/* 44 */     }  if (this.creeper.squaredDistanceTo((Entity)this.target) > 49.0D) {
/* 45 */       this.creeper.setFuseSpeed(-1); return;
/* 46 */     }  if (!this.creeper.getVisibilityCache().canSee((Entity)this.target)) {
/* 47 */       this.creeper.setFuseSpeed(-1); return;
/*    */     } 
/* 49 */     this.creeper.setFuseSpeed(1);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\CreeperIgniteGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */