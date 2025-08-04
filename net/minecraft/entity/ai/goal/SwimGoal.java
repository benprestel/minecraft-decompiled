/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import java.util.EnumSet;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.registry.tag.FluidTags;
/*    */ 
/*    */ public class SwimGoal extends Goal {
/*    */   private final MobEntity mob;
/*    */   
/*    */   public SwimGoal(MobEntity mob) {
/* 11 */     this.mob = mob;
/* 12 */     setControls(EnumSet.of(Goal.Control.JUMP));
/* 13 */     mob.getNavigation().setCanSwim(true);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canStart() {
/* 18 */     return ((this.mob.isTouchingWater() && this.mob.getFluidHeight(FluidTags.WATER) > this.mob.getSwimHeight()) || this.mob.isInLava());
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean shouldRunEveryTick() {
/* 23 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 28 */     if (this.mob.getRandom().nextFloat() < 0.8F)
/* 29 */       this.mob.getJumpControl().setActive(); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\SwimGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */