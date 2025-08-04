/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.TargetPredicate;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.entity.passive.TameableEntity;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class UntamedActiveTargetGoal<T extends LivingEntity>
/*    */   extends ActiveTargetGoal<T>
/*    */ {
/*    */   private final TameableEntity tameable;
/*    */   
/*    */   public UntamedActiveTargetGoal(TameableEntity tameable, Class<T> targetClass, boolean checkVisibility, @Nullable TargetPredicate.EntityPredicate targetPredicate) {
/* 19 */     super((MobEntity)tameable, targetClass, 10, checkVisibility, false, targetPredicate);
/* 20 */     this.tameable = tameable;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canStart() {
/* 25 */     return (!this.tameable.isTamed() && super.canStart());
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean shouldContinue() {
/* 30 */     return (this.targetPredicate != null) ? this.targetPredicate.test(getServerWorld((Entity)this.mob), (LivingEntity)this.mob, this.targetEntity) : super.shouldContinue();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\UntamedActiveTargetGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */