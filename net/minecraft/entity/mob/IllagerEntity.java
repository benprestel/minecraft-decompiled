/*    */ package net.minecraft.entity.mob;
/*    */ 
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.entity.raid.RaiderEntity;
/*    */ import net.minecraft.registry.tag.EntityTypeTags;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public abstract class IllagerEntity
/*    */   extends RaiderEntity {
/*    */   protected IllagerEntity(EntityType<? extends IllagerEntity> entityType, World world) {
/* 13 */     super(entityType, world);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void initGoals() {
/* 18 */     super.initGoals();
/*    */   }
/*    */   
/*    */   public State getState() {
/* 22 */     return State.CROSSED;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canTarget(LivingEntity target) {
/* 27 */     return (target instanceof net.minecraft.entity.passive.MerchantEntity && target.isBaby()) ? false : super.canTarget(target);
/*    */   }
/*    */   
/*    */   public enum State {
/*    */     CROSSED, ATTACKING, SPELLCASTING, BOW_AND_ARROW, CROSSBOW_HOLD, CROSSBOW_CHARGE, CELEBRATING, NEUTRAL; }
/* 32 */   protected boolean isInSameTeam(Entity other) { if (super.isInSameTeam(other)) {
/* 33 */       return true;
/*    */     }
/* 35 */     if (other.getType().isIn(EntityTypeTags.ILLAGER_FRIENDS)) return (getScoreboardTeam() == null && other.getScoreboardTeam() == null);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 46 */     return false; } protected class LongDoorInteractGoal extends net.minecraft.entity.ai.goal.LongDoorInteractGoal { public boolean canStart() { return (super.canStart() && this.field_19013.hasActiveRaid()); }
/*    */ 
/*    */     
/*    */     public LongDoorInteractGoal(IllagerEntity illagerEntity, RaiderEntity raider) {
/*    */       super((MobEntity)raider, false);
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\IllagerEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */