/*    */ package net.minecraft.util.thread;
/*    */ 
/*    */ public abstract class ReentrantThreadExecutor<R extends Runnable> extends ThreadExecutor<R> {
/*    */   private int runningTasks;
/*    */   
/*    */   public ReentrantThreadExecutor(String string) {
/*  7 */     super(string);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean shouldExecuteAsync() {
/* 12 */     return (hasRunningTasks() || super.shouldExecuteAsync());
/*    */   }
/*    */   
/*    */   protected boolean hasRunningTasks() {
/* 16 */     return (this.runningTasks != 0);
/*    */   }
/*    */ 
/*    */   
/*    */   public void executeTask(R task) {
/* 21 */     this.runningTasks++;
/*    */     
/*    */     try {
/* 24 */       super.executeTask(task);
/*    */     } finally {
/* 26 */       this.runningTasks--;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\thread\ReentrantThreadExecutor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */