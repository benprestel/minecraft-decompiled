/*    */ package net.minecraft.entity.ai.brain;
/*    */ 
/*    */ public class ScheduleRuleEntry {
/*    */   private final int startTime;
/*    */   private final float priority;
/*    */   
/*    */   public ScheduleRuleEntry(int startTime, float priority) {
/*  8 */     this.startTime = startTime;
/*  9 */     this.priority = priority;
/*    */   }
/*    */   
/*    */   public int getStartTime() {
/* 13 */     return this.startTime;
/*    */   }
/*    */   
/*    */   public float getPriority() {
/* 17 */     return this.priority;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\ScheduleRuleEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */