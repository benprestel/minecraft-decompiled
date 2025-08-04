/*    */ package net.minecraft.test;
/*    */ 
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ class TimedTask {
/*    */   @Nullable
/*    */   public final Long duration;
/*    */   public final Runnable task;
/*    */   
/*    */   private TimedTask(@Nullable Long duration, Runnable task) {
/* 11 */     this.duration = duration;
/* 12 */     this.task = task;
/*    */   }
/*    */   
/*    */   static TimedTask create(Runnable task) {
/* 16 */     return new TimedTask(null, task);
/*    */   }
/*    */   
/*    */   static TimedTask create(long duration, Runnable task) {
/* 20 */     return new TimedTask(Long.valueOf(duration), task);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\TimedTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */