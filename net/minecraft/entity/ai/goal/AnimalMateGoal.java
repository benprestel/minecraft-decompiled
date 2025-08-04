/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import java.util.EnumSet;
/*    */ import java.util.List;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.TargetPredicate;
/*    */ import net.minecraft.entity.passive.AnimalEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ public class AnimalMateGoal
/*    */   extends Goal
/*    */ {
/*    */   private static final TargetPredicate VALID_MATE_PREDICATE = TargetPredicate.createNonAttackable().setBaseMaxDistance(8.0D).ignoreVisibility();
/*    */   protected final AnimalEntity animal;
/*    */   private final Class<? extends AnimalEntity> entityClass;
/*    */   
/*    */   public AnimalMateGoal(AnimalEntity animal, double speed) {
/* 21 */     this(animal, speed, (Class)animal.getClass());
/*    */   } protected final ServerWorld world; @Nullable
/*    */   protected AnimalEntity mate; private int timer; private final double speed;
/*    */   public AnimalMateGoal(AnimalEntity animal, double speed, Class<? extends AnimalEntity> entityClass) {
/* 25 */     this.animal = animal;
/* 26 */     this.world = getServerWorld((Entity)animal);
/* 27 */     this.entityClass = entityClass;
/* 28 */     this.speed = speed;
/* 29 */     setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canStart() {
/* 34 */     if (!this.animal.isInLove()) {
/* 35 */       return false;
/*    */     }
/* 37 */     this.mate = findMate();
/* 38 */     return (this.mate != null);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean shouldContinue() {
/* 44 */     return (this.mate.isAlive() && this.mate.isInLove() && this.timer < 60 && !this.mate.isPanicking());
/*    */   }
/*    */ 
/*    */   
/*    */   public void stop() {
/* 49 */     this.mate = null;
/* 50 */     this.timer = 0;
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 55 */     this.animal.getLookControl().lookAt((Entity)this.mate, 10.0F, this.animal.getMaxLookPitchChange());
/* 56 */     this.animal.getNavigation().startMovingTo((Entity)this.mate, this.speed);
/* 57 */     this.timer++;
/* 58 */     if (this.timer >= getTickCount(60) && this.animal.squaredDistanceTo((Entity)this.mate) < 9.0D) {
/* 59 */       breed();
/*    */     }
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   private AnimalEntity findMate() {
/* 65 */     List<? extends AnimalEntity> list = this.world.getTargets(this.entityClass, VALID_MATE_PREDICATE, (LivingEntity)this.animal, this.animal.getBoundingBox().expand(8.0D));
/* 66 */     double d = Double.MAX_VALUE;
/* 67 */     AnimalEntity animalEntity = null;
/*    */     
/* 69 */     for (AnimalEntity animalEntity2 : list) {
/* 70 */       if (this.animal.canBreedWith(animalEntity2) && !animalEntity2.isPanicking() && this.animal.squaredDistanceTo((Entity)animalEntity2) < d) {
/* 71 */         animalEntity = animalEntity2;
/* 72 */         d = this.animal.squaredDistanceTo((Entity)animalEntity2);
/*    */       } 
/*    */     } 
/*    */     
/* 76 */     return animalEntity;
/*    */   }
/*    */   
/*    */   protected void breed() {
/* 80 */     this.animal.breed(this.world, this.mate);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\AnimalMateGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */