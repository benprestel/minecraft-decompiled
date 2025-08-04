/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.TargetPredicate;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.entity.raid.RaiderEntity;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class RaidGoal<T extends LivingEntity> extends ActiveTargetGoal<T> {
/*    */   private static final int MAX_COOLDOWN = 200;
/*    */   
/*    */   public RaidGoal(RaiderEntity raider, Class<T> targetEntityClass, boolean checkVisibility, @Nullable TargetPredicate.EntityPredicate targetPredicate) {
/* 13 */     super((MobEntity)raider, targetEntityClass, 500, checkVisibility, false, targetPredicate); this.cooldown = 0;
/*    */   }
/*    */   private int cooldown;
/*    */   public int getCooldown() {
/* 17 */     return this.cooldown;
/*    */   }
/*    */   
/*    */   public void decreaseCooldown() {
/* 21 */     this.cooldown--;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canStart() {
/* 26 */     if (this.cooldown > 0 || !this.mob.getRandom().nextBoolean())
/* 27 */       return false; 
/* 28 */     if (!((RaiderEntity)this.mob).hasActiveRaid()) {
/* 29 */       return false;
/*    */     }
/* 31 */     findClosestTarget();
/* 32 */     return (this.targetEntity != null);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void start() {
/* 38 */     this.cooldown = toGoalTicks(200);
/* 39 */     super.start();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\RaidGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */