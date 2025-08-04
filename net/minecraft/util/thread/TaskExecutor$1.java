/*    */ package net.minecraft.util.thread;
/*    */ 
/*    */ import java.util.concurrent.Executor;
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
/*    */ class null
/*    */   implements TaskExecutor<Runnable>
/*    */ {
/*    */   null(String string, Executor executor) {}
/*    */   
/*    */   public String getName() {
/* 27 */     return this.field_54078;
/*    */   }
/*    */ 
/*    */   
/*    */   public void send(Runnable runnable) {
/* 32 */     this.field_54079.execute(runnable);
/*    */   }
/*    */ 
/*    */   
/*    */   public Runnable createTask(Runnable runnable) {
/* 37 */     return runnable;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 41 */     return this.field_54078;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\thread\TaskExecutor$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */