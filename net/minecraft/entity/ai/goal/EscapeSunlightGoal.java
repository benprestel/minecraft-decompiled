/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import java.util.EnumSet;
/*    */ import net.minecraft.entity.EquipmentSlot;
/*    */ import net.minecraft.entity.mob.PathAwareEntity;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.World;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class EscapeSunlightGoal
/*    */   extends Goal
/*    */ {
/*    */   protected final PathAwareEntity mob;
/*    */   private double targetX;
/*    */   private double targetY;
/*    */   
/*    */   public EscapeSunlightGoal(PathAwareEntity mob, double speed) {
/* 21 */     this.mob = mob;
/* 22 */     this.speed = speed;
/* 23 */     this.world = mob.getWorld();
/* 24 */     setControls(EnumSet.of(Goal.Control.MOVE));
/*    */   }
/*    */   private double targetZ; private final double speed; private final World world;
/*    */   
/*    */   public boolean canStart() {
/* 29 */     if (this.mob.getTarget() != null)
/* 30 */       return false; 
/* 31 */     if (!this.world.isDay())
/* 32 */       return false; 
/* 33 */     if (!this.mob.isOnFire())
/* 34 */       return false; 
/* 35 */     if (!this.world.isSkyVisible(this.mob.getBlockPos())) {
/* 36 */       return false;
/*    */     }
/* 38 */     return !this.mob.getEquippedStack(EquipmentSlot.HEAD).isEmpty() ? false : targetShadedPos();
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean targetShadedPos() {
/* 43 */     Vec3d vec3d = locateShadedPos();
/* 44 */     if (vec3d == null) {
/* 45 */       return false;
/*    */     }
/* 47 */     this.targetX = vec3d.x;
/* 48 */     this.targetY = vec3d.y;
/* 49 */     this.targetZ = vec3d.z;
/* 50 */     return true;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean shouldContinue() {
/* 56 */     return !this.mob.getNavigation().isIdle();
/*    */   }
/*    */ 
/*    */   
/*    */   public void start() {
/* 61 */     this.mob.getNavigation().startMovingTo(this.targetX, this.targetY, this.targetZ, this.speed);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   protected Vec3d locateShadedPos() {
/* 66 */     Random random = this.mob.getRandom();
/* 67 */     BlockPos blockPos = this.mob.getBlockPos();
/*    */     
/* 69 */     for (int i = 0; i < 10; i++) {
/* 70 */       BlockPos blockPos2 = blockPos.add(random.nextInt(20) - 10, random.nextInt(6) - 3, random.nextInt(20) - 10);
/* 71 */       if (!this.world.isSkyVisible(blockPos2) && this.mob.getPathfindingFavor(blockPos2) < 0.0F) {
/* 72 */         return Vec3d.ofBottomCenter((Vec3i)blockPos2);
/*    */       }
/*    */     } 
/*    */     
/* 76 */     return null;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\EscapeSunlightGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */