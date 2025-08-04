/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.TargetPredicate;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.entity.raid.RaiderEntity;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DisableableFollowTargetGoal<T extends LivingEntity>
/*    */   extends ActiveTargetGoal<T>
/*    */ {
/*    */   private boolean enabled;
/*    */   
/*    */   public DisableableFollowTargetGoal(RaiderEntity actor, Class<T> targetEntityClass, int reciprocalChance, boolean checkVisibility, boolean checkCanNavigate, @Nullable TargetPredicate.EntityPredicate targetPredicate) {
/* 22 */     super((MobEntity)actor, targetEntityClass, reciprocalChance, checkVisibility, checkCanNavigate, targetPredicate); this.enabled = true;
/*    */   }
/*    */   
/*    */   public void setEnabled(boolean enabled) {
/* 26 */     this.enabled = enabled;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canStart() {
/* 31 */     return (this.enabled && super.canStart());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\DisableableFollowTargetGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */