/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import java.util.EnumSet;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.TargetPredicate;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.Box;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ActiveTargetGoal<T extends LivingEntity>
/*    */   extends TrackTargetGoal
/*    */ {
/*    */   private static final int DEFAULT_RECIPROCAL_CHANCE = 10;
/*    */   protected final Class<T> targetClass;
/*    */   protected final int reciprocalChance;
/*    */   @Nullable
/*    */   protected LivingEntity targetEntity;
/*    */   protected TargetPredicate targetPredicate;
/*    */   
/*    */   public ActiveTargetGoal(MobEntity mob, Class<T> targetClass, boolean checkVisibility) {
/* 30 */     this(mob, targetClass, 10, checkVisibility, false, (TargetPredicate.EntityPredicate)null);
/*    */   }
/*    */   
/*    */   public ActiveTargetGoal(MobEntity mob, Class<T> targetClass, boolean checkVisibility, TargetPredicate.EntityPredicate predicate) {
/* 34 */     this(mob, targetClass, 10, checkVisibility, false, predicate);
/*    */   }
/*    */   
/*    */   public ActiveTargetGoal(MobEntity mob, Class<T> targetClass, boolean checkVisibility, boolean checkCanNavigate) {
/* 38 */     this(mob, targetClass, 10, checkVisibility, checkCanNavigate, (TargetPredicate.EntityPredicate)null);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ActiveTargetGoal(MobEntity mob, Class<T> targetClass, int reciprocalChance, boolean checkVisibility, boolean checkCanNavigate, @Nullable TargetPredicate.EntityPredicate targetPredicate) {
/* 49 */     super(mob, checkVisibility, checkCanNavigate);
/* 50 */     this.targetClass = targetClass;
/* 51 */     this.reciprocalChance = toGoalTicks(reciprocalChance);
/* 52 */     setControls(EnumSet.of(Goal.Control.TARGET));
/* 53 */     this.targetPredicate = TargetPredicate.createAttackable().setBaseMaxDistance(getFollowRange()).setPredicate(targetPredicate);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canStart() {
/* 58 */     if (this.reciprocalChance > 0 && this.mob.getRandom().nextInt(this.reciprocalChance) != 0) {
/* 59 */       return false;
/*    */     }
/* 61 */     findClosestTarget();
/* 62 */     return (this.targetEntity != null);
/*    */   }
/*    */ 
/*    */   
/*    */   protected Box getSearchBox(double distance) {
/* 67 */     return this.mob.getBoundingBox().expand(distance, distance, distance);
/*    */   }
/*    */   
/*    */   protected void findClosestTarget() {
/* 71 */     ServerWorld serverWorld = getServerWorld((Entity)this.mob);
/* 72 */     if (this.targetClass == PlayerEntity.class || this.targetClass == ServerPlayerEntity.class) {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 82 */       this.targetEntity = (LivingEntity)serverWorld.getClosestPlayer(getAndUpdateTargetPredicate(), (LivingEntity)this.mob, this.mob.getX(), this.mob.getEyeY(), this.mob.getZ());
/*    */     } else {
/*    */       this.targetEntity = serverWorld.getClosestEntity(this.mob.getWorld().getEntitiesByClass(this.targetClass, getSearchBox(getFollowRange()), livingEntity -> true), getAndUpdateTargetPredicate(), (LivingEntity)this.mob, this.mob.getX(), this.mob.getEyeY(), this.mob.getZ());
/*    */     } 
/*    */   }
/*    */   public void start() {
/* 88 */     this.mob.setTarget(this.targetEntity);
/* 89 */     super.start();
/*    */   }
/*    */   
/*    */   public void setTargetEntity(@Nullable LivingEntity targetEntity) {
/* 93 */     this.targetEntity = targetEntity;
/*    */   }
/*    */   
/*    */   private TargetPredicate getAndUpdateTargetPredicate() {
/* 97 */     return this.targetPredicate.setBaseMaxDistance(getFollowRange());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\ActiveTargetGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */