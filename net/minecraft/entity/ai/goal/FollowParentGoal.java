/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.passive.AnimalEntity;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FollowParentGoal
/*    */   extends Goal
/*    */ {
/*    */   public static final int HORIZONTAL_CHECK_RANGE = 8;
/*    */   public static final int VERTICAL_CHECK_RANGE = 4;
/*    */   public static final int MIN_DISTANCE = 3;
/*    */   
/*    */   public FollowParentGoal(AnimalEntity animal, double speed) {
/* 18 */     this.animal = animal;
/* 19 */     this.speed = speed;
/*    */   }
/*    */   private final AnimalEntity animal; @Nullable
/*    */   private AnimalEntity parent; private final double speed; private int delay;
/*    */   public boolean canStart() {
/* 24 */     if (this.animal.getBreedingAge() >= 0) {
/* 25 */       return false;
/*    */     }
/* 27 */     List<? extends AnimalEntity> list = this.animal.getWorld().getNonSpectatingEntities(this.animal.getClass(), this.animal.getBoundingBox().expand(8.0D, 4.0D, 8.0D));
/*    */ 
/*    */     
/* 30 */     AnimalEntity animalEntity = null;
/* 31 */     double d = Double.MAX_VALUE;
/*    */     
/* 33 */     for (AnimalEntity animalEntity2 : list) {
/* 34 */       if (animalEntity2.getBreedingAge() < 0)
/* 35 */         continue;  double e = this.animal.squaredDistanceTo((Entity)animalEntity2);
/* 36 */       if (e > d)
/* 37 */         continue;  d = e;
/* 38 */       animalEntity = animalEntity2;
/*    */     } 
/*    */ 
/*    */ 
/*    */     
/* 43 */     if (animalEntity == null)
/* 44 */       return false; 
/* 45 */     if (d < 9.0D) {
/* 46 */       return false;
/*    */     }
/* 48 */     this.parent = animalEntity;
/* 49 */     return true;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean shouldContinue() {
/* 56 */     if (this.animal.getBreedingAge() >= 0)
/* 57 */       return false; 
/* 58 */     if (!this.parent.isAlive()) {
/* 59 */       return false;
/*    */     }
/* 61 */     double d = this.animal.squaredDistanceTo((Entity)this.parent);
/* 62 */     return !(d < 9.0D || d > 256.0D);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void start() {
/* 68 */     this.delay = 0;
/*    */   }
/*    */ 
/*    */   
/*    */   public void stop() {
/* 73 */     this.parent = null;
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 78 */     if (--this.delay > 0)
/* 79 */       return;  this.delay = getTickCount(10);
/* 80 */     this.animal.getNavigation().startMovingTo((Entity)this.parent, this.speed);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\FollowParentGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */