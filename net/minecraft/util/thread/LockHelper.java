/*    */ package net.minecraft.util.thread;
/*    */ 
/*    */ import com.mojang.logging.LogUtils;
/*    */ import java.util.Objects;
/*    */ import java.util.concurrent.Semaphore;
/*    */ import java.util.concurrent.locks.Lock;
/*    */ import java.util.concurrent.locks.ReentrantLock;
/*    */ import java.util.stream.Collectors;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.util.crash.CrashException;
/*    */ import net.minecraft.util.crash.CrashReport;
/*    */ import net.minecraft.util.crash.CrashReportSection;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class LockHelper
/*    */ {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   private final String name;
/*    */   private final Semaphore semaphore;
/*    */   private final Lock lock;
/*    */   @Nullable
/*    */   private volatile Thread thread;
/*    */   @Nullable
/*    */   private volatile CrashException crashException;
/*    */   
/*    */   public LockHelper(String name) {
/* 28 */     this.semaphore = new Semaphore(1); this.lock = new ReentrantLock(); this.name = name;
/*    */   }
/*    */   
/*    */   public void lock() {
/* 32 */     boolean bl = false;
/*    */     
/*    */     try {
/* 35 */       this.lock.lock();
/* 36 */       if (!this.semaphore.tryAcquire()) {
/* 37 */         this.thread = Thread.currentThread();
/* 38 */         bl = true;
/* 39 */         this.lock.unlock();
/*    */         
/*    */         try {
/* 42 */           this.semaphore.acquire();
/* 43 */         } catch (InterruptedException interruptedException) {
/* 44 */           Thread.currentThread().interrupt();
/*    */         } 
/*    */         
/* 47 */         throw this.crashException;
/*    */       } 
/*    */     } finally {
/* 50 */       if (!bl) {
/* 51 */         this.lock.unlock();
/*    */       }
/*    */     } 
/*    */   }
/*    */   
/*    */   public void unlock() {
/*    */     try {
/* 58 */       this.lock.lock();
/* 59 */       Thread thread = this.thread;
/* 60 */       if (thread != null) {
/* 61 */         CrashException crashException = crash(this.name, thread);
/* 62 */         this.crashException = crashException;
/* 63 */         this.semaphore.release();
/* 64 */         throw crashException;
/*    */       } 
/*    */       
/* 67 */       this.semaphore.release();
/*    */     } finally {
/* 69 */       this.lock.unlock();
/*    */     } 
/*    */   }
/*    */   
/*    */   public static CrashException crash(String message, @Nullable Thread thread) {
/* 74 */     String string = Stream.<Thread>of(new Thread[] { Thread.currentThread(), thread }).filter(Objects::nonNull).map(LockHelper::formatStackTraceForThread).collect(Collectors.joining("\n"));
/*    */ 
/*    */ 
/*    */     
/* 78 */     String string2 = "Accessing " + message + " from multiple threads";
/* 79 */     CrashReport crashReport = new CrashReport(string2, new IllegalStateException(string2));
/* 80 */     CrashReportSection crashReportSection = crashReport.addElement("Thread dumps");
/* 81 */     crashReportSection.add("Thread dumps", string);
/* 82 */     LOGGER.error("Thread dumps: \n" + string);
/* 83 */     return new CrashException(crashReport);
/*    */   }
/*    */   
/*    */   private static String formatStackTraceForThread(Thread thread) {
/* 87 */     return thread.getName() + ": \n\tat " + thread.getName();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\thread\LockHelper.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */