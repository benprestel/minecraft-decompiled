/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import java.util.EnumSet;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ 
/*    */ public class StopAndLookAtEntityGoal extends LookAtEntityGoal {
/*    */   public StopAndLookAtEntityGoal(MobEntity mobEntity, Class<? extends LivingEntity> class_, float f) {
/*  9 */     super(mobEntity, class_, f);
/* 10 */     setControls(EnumSet.of(Goal.Control.LOOK, Goal.Control.MOVE));
/*    */   }
/*    */   
/*    */   public StopAndLookAtEntityGoal(MobEntity mobEntity, Class<? extends LivingEntity> class_, float f, float g) {
/* 14 */     super(mobEntity, class_, f, g);
/* 15 */     setControls(EnumSet.of(Goal.Control.LOOK, Goal.Control.MOVE));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\StopAndLookAtEntityGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */