/*    */ package net.minecraft.util.thread;
/*    */ 
/*    */ import com.mojang.logging.LogUtils;
/*    */ import java.util.concurrent.ThreadFactory;
/*    */ import java.util.concurrent.atomic.AtomicInteger;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class GroupAssigningThreadFactory
/*    */   implements ThreadFactory
/*    */ {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   private final ThreadGroup group;
/* 21 */   private final AtomicInteger nextIndex = new AtomicInteger(1); public GroupAssigningThreadFactory(String name) { SecurityManager securityManager = System.getSecurityManager();
/* 22 */     this.group = (securityManager != null) ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
/* 23 */     this.prefix = name + "-"; }
/*    */   
/*    */   private final String prefix;
/*    */   public Thread newThread(Runnable r) {
/* 27 */     Thread thread = new Thread(this.group, r, this.prefix + this.prefix, 0L);
/* 28 */     thread.setUncaughtExceptionHandler((thread, throwable) -> {
/*    */           LOGGER.error("Caught exception in thread {} from {}", thread, runnable);
/*    */           LOGGER.error("", throwable);
/*    */         });
/* 32 */     if (thread.getPriority() != 5) {
/* 33 */       thread.setPriority(5);
/*    */     }
/*    */     
/* 36 */     return thread;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\thread\GroupAssigningThreadFactory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */