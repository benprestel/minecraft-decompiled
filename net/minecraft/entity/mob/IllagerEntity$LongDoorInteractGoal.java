/*    */ package net.minecraft.entity.mob;
/*    */ 
/*    */ import net.minecraft.entity.ai.goal.LongDoorInteractGoal;
/*    */ import net.minecraft.entity.raid.RaiderEntity;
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
/*    */ 
/*    */ 
/*    */ public class LongDoorInteractGoal
/*    */   extends LongDoorInteractGoal
/*    */ {
/*    */   public LongDoorInteractGoal(IllagerEntity illagerEntity, RaiderEntity raider) {
/* 41 */     super((MobEntity)raider, false);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canStart() {
/* 46 */     return (super.canStart() && this.field_19013.hasActiveRaid());
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\mob\IllagerEntity$LongDoorInteractGoal.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */