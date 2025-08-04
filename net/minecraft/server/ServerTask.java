/*    */ package net.minecraft.server;
/*    */ 
/*    */ public class ServerTask implements Runnable {
/*    */   private final int creationTicks;
/*    */   private final Runnable runnable;
/*    */   
/*    */   public ServerTask(int creationTicks, Runnable runnable) {
/*  8 */     this.creationTicks = creationTicks;
/*  9 */     this.runnable = runnable;
/*    */   }
/*    */   
/*    */   public int getCreationTicks() {
/* 13 */     return this.creationTicks;
/*    */   }
/*    */   
/*    */   public void run() {
/* 17 */     this.runnable.run();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\ServerTask.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */