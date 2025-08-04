/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import net.minecraft.entity.ai.brain.task.TargetUtil;
/*    */ import net.minecraft.entity.mob.PathAwareEntity;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class SwimAroundGoal extends WanderAroundGoal {
/*    */   public SwimAroundGoal(PathAwareEntity pathAwareEntity, double d, int i) {
/* 10 */     super(pathAwareEntity, d, i);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   protected Vec3d getWanderTarget() {
/* 16 */     return TargetUtil.find(this.mob, 10, 7);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\SwimAroundGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */