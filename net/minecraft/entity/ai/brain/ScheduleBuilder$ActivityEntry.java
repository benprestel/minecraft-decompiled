/*    */ package net.minecraft.entity.ai.brain;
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
/*    */ class ActivityEntry
/*    */ {
/*    */   private final int startTime;
/*    */   private final Activity activity;
/*    */   
/*    */   public ActivityEntry(int startTime, Activity activity) {
/* 36 */     this.startTime = startTime;
/* 37 */     this.activity = activity;
/*    */   }
/*    */   
/*    */   public int getStartTime() {
/* 41 */     return this.startTime;
/*    */   }
/*    */   
/*    */   public Activity getActivity() {
/* 45 */     return this.activity;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\entity\ai\brain\ScheduleBuilder$ActivityEntry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */