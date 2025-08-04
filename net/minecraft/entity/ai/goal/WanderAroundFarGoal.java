/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import net.minecraft.entity.ai.FuzzyTargeting;
/*    */ import net.minecraft.entity.mob.PathAwareEntity;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class WanderAroundFarGoal extends WanderAroundGoal {
/*    */   public static final float CHANCE = 0.001F;
/*    */   protected final float probability;
/*    */   
/*    */   public WanderAroundFarGoal(PathAwareEntity pathAwareEntity, double d) {
/* 13 */     this(pathAwareEntity, d, 0.001F);
/*    */   }
/*    */   
/*    */   public WanderAroundFarGoal(PathAwareEntity mob, double speed, float probability) {
/* 17 */     super(mob, speed);
/* 18 */     this.probability = probability;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   protected Vec3d getWanderTarget() {
/* 24 */     if (this.mob.isTouchingWater()) {
/* 25 */       Vec3d vec3d = FuzzyTargeting.find(this.mob, 15, 7);
/* 26 */       return (vec3d == null) ? super.getWanderTarget() : vec3d;
/*    */     } 
/* 28 */     return (this.mob.getRandom().nextFloat() >= this.probability) ? FuzzyTargeting.find(this.mob, 10, 7) : super.getWanderTarget();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\WanderAroundFarGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */