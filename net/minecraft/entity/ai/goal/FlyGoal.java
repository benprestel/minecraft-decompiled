/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import net.minecraft.entity.ai.AboveGroundTargeting;
/*    */ import net.minecraft.entity.ai.NoPenaltySolidTargeting;
/*    */ import net.minecraft.entity.mob.PathAwareEntity;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class FlyGoal extends WanderAroundFarGoal {
/*    */   public FlyGoal(PathAwareEntity pathAwareEntity, double d) {
/* 11 */     super(pathAwareEntity, d);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   protected Vec3d getWanderTarget() {
/* 17 */     Vec3d vec3d = this.mob.getRotationVec(0.0F);
/* 18 */     int i = 8;
/* 19 */     Vec3d vec3d2 = AboveGroundTargeting.find(this.mob, 8, 7, vec3d.x, vec3d.z, 1.5707964F, 3, 1);
/* 20 */     return (vec3d2 != null) ? vec3d2 : NoPenaltySolidTargeting.find(this.mob, 8, 4, -2, vec3d.x, vec3d.z, 1.5707963705062866D);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\FlyGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */