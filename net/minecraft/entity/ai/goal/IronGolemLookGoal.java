/*    */ package net.minecraft.entity.ai.goal;
/*    */ 
/*    */ import java.util.EnumSet;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.ai.TargetPredicate;
/*    */ import net.minecraft.entity.passive.IronGolemEntity;
/*    */ import net.minecraft.entity.passive.VillagerEntity;
/*    */ 
/*    */ public class IronGolemLookGoal
/*    */   extends Goal {
/*    */   private static final TargetPredicate CLOSE_VILLAGER_PREDICATE = TargetPredicate.createNonAttackable().setBaseMaxDistance(6.0D);
/*    */   public static final int MAX_LOOK_COOLDOWN = 400;
/*    */   
/*    */   public IronGolemLookGoal(IronGolemEntity golem) {
/* 16 */     this.golem = golem;
/* 17 */     setControls(EnumSet.of(Goal.Control.MOVE, Goal.Control.LOOK));
/*    */   }
/*    */   private final IronGolemEntity golem; private VillagerEntity targetVillager; private int lookCountdown;
/*    */   
/*    */   public boolean canStart() {
/* 22 */     if (!this.golem.getWorld().isDay())
/* 23 */       return false; 
/* 24 */     if (this.golem.getRandom().nextInt(8000) != 0) {
/* 25 */       return false;
/*    */     }
/* 27 */     this.targetVillager = (VillagerEntity)getServerWorld((Entity)this.golem).getClosestEntity(VillagerEntity.class, CLOSE_VILLAGER_PREDICATE, (LivingEntity)this.golem, this.golem.getX(), this.golem.getY(), this.golem.getZ(), this.golem.getBoundingBox().expand(6.0D, 2.0D, 6.0D));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 37 */     return (this.targetVillager != null);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean shouldContinue() {
/* 43 */     return (this.lookCountdown > 0);
/*    */   }
/*    */ 
/*    */   
/*    */   public void start() {
/* 48 */     this.lookCountdown = getTickCount(400);
/* 49 */     this.golem.setLookingAtVillager(true);
/*    */   }
/*    */ 
/*    */   
/*    */   public void stop() {
/* 54 */     this.golem.setLookingAtVillager(false);
/* 55 */     this.targetVillager = null;
/*    */   }
/*    */ 
/*    */   
/*    */   public void tick() {
/* 60 */     this.golem.getLookControl().lookAt((Entity)this.targetVillager, 30.0F, 30.0F);
/* 61 */     this.lookCountdown--;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\goal\IronGolemLookGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */