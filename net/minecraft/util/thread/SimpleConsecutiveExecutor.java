/*    */ package net.minecraft.util.thread;
/*    */ 
/*    */ import java.util.concurrent.ConcurrentLinkedQueue;
/*    */ import java.util.concurrent.Executor;
/*    */ 
/*    */ public class SimpleConsecutiveExecutor extends ConsecutiveExecutor<Runnable> {
/*    */   public SimpleConsecutiveExecutor(Executor executor, String name) {
/*  8 */     super(new TaskQueue.Simple(new ConcurrentLinkedQueue<>()), executor, name);
/*    */   }
/*    */ 
/*    */   
/*    */   public Runnable createTask(Runnable runnable) {
/* 13 */     return runnable;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\thread\SimpleConsecutiveExecutor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */