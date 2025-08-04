/*    */ package net.minecraft.util.logging;
/*    */ 
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class UncaughtExceptionHandler implements Thread.UncaughtExceptionHandler {
/*    */   private final Logger logger;
/*    */   
/*    */   public UncaughtExceptionHandler(Logger logger) {
/*  9 */     this.logger = logger;
/*    */   }
/*    */   
/*    */   public void uncaughtException(Thread thread, Throwable throwable) {
/* 13 */     this.logger.error("Caught previously unhandled exception :");
/* 14 */     this.logger.error(thread.getName(), throwable);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\logging\UncaughtExceptionHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */