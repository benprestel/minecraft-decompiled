/*    */ package net.minecraft.server.rcon;
/*    */ 
/*    */ import com.mojang.logging.LogUtils;
/*    */ import java.util.concurrent.atomic.AtomicInteger;
/*    */ import net.minecraft.util.logging.UncaughtExceptionHandler;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public abstract class RconBase implements Runnable {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   private static final AtomicInteger THREAD_COUNTER = new AtomicInteger(0);
/*    */   private static final int field_29794 = 5;
/*    */   protected volatile boolean running;
/*    */   protected final String description;
/*    */   @Nullable
/*    */   protected Thread thread;
/*    */   
/*    */   protected RconBase(String description) {
/* 19 */     this.description = description;
/*    */   }
/*    */   
/*    */   public synchronized boolean start() {
/* 23 */     if (this.running) {
/* 24 */       return true;
/*    */     }
/* 26 */     this.running = true;
/* 27 */     this.thread = new Thread(this, this.description + " #" + this.description);
/* 28 */     this.thread.setUncaughtExceptionHandler((Thread.UncaughtExceptionHandler)new UncaughtExceptionHandler(LOGGER));
/* 29 */     this.thread.start();
/* 30 */     LOGGER.info("Thread {} started", this.description);
/* 31 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public synchronized void stop() {
/* 36 */     this.running = false;
/* 37 */     if (null == this.thread)
/* 38 */       return;  int i = 0;
/*    */     
/* 40 */     while (this.thread.isAlive()) {
/*    */       try {
/* 42 */         this.thread.join(1000L);
/* 43 */         if (++i >= 5) {
/* 44 */           LOGGER.warn("Waited {} seconds attempting force stop!", Integer.valueOf(i)); continue;
/* 45 */         }  if (this.thread.isAlive()) {
/* 46 */           LOGGER.warn("Thread {} ({}) failed to exit after {} second(s)", new Object[] { this, this.thread.getState(), Integer.valueOf(i), new Exception("Stack:") });
/* 47 */           this.thread.interrupt();
/*    */         } 
/* 49 */       } catch (InterruptedException interruptedException) {}
/*    */     } 
/*    */ 
/*    */     
/* 53 */     LOGGER.info("Thread {} stopped", this.description);
/* 54 */     this.thread = null;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isRunning() {
/* 59 */     return this.running;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\rcon\RconBase.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */