/*     */ package net.minecraft.util.thread;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.Queues;
/*     */ import com.mojang.jtracy.TracyClient;
/*     */ import com.mojang.jtracy.Zone;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.util.List;
/*     */ import java.util.Queue;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.concurrent.locks.LockSupport;
/*     */ import java.util.function.BooleanSupplier;
/*     */ import java.util.function.Supplier;
/*     */ import javax.annotation.CheckReturnValue;
/*     */ import net.minecraft.SharedConstants;
/*     */ import net.minecraft.util.crash.CrashException;
/*     */ import net.minecraft.util.profiler.SampleType;
/*     */ import net.minecraft.util.profiler.Sampler;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public abstract class ThreadExecutor<R extends Runnable> implements SampleableExecutor, TaskExecutor<R>, Executor {
/*     */   public static final long field_52421 = 100000L;
/*     */   private final String name;
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private final Queue<R> tasks;
/*     */   private int executionsInProgress;
/*     */   
/*     */   protected ThreadExecutor(String name) {
/*  30 */     this.tasks = Queues.newConcurrentLinkedQueue(); this.name = name;
/*  31 */     ExecutorSampling.INSTANCE.add(this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isOnThread() {
/*  37 */     return (Thread.currentThread() == getThread());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean shouldExecuteAsync() {
/*  43 */     return !isOnThread();
/*     */   }
/*     */   
/*     */   public int getTaskCount() {
/*  47 */     return this.tasks.size();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/*  52 */     return this.name;
/*     */   }
/*     */   
/*     */   public <V> CompletableFuture<V> submit(Supplier<V> task) {
/*  56 */     return shouldExecuteAsync() ? CompletableFuture.supplyAsync(task, this) : CompletableFuture.completedFuture(task.get());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private CompletableFuture<Void> submitAsync(Runnable runnable) {
/*  63 */     return CompletableFuture.supplyAsync(() -> { runnable.run(); return null; }this);
/*     */   }
/*     */   
/*     */   @CheckReturnValue
/*     */   public CompletableFuture<Void> submit(Runnable task) {
/*  68 */     if (shouldExecuteAsync()) {
/*  69 */       return submitAsync(task);
/*     */     }
/*  71 */     task.run();
/*  72 */     return CompletableFuture.completedFuture(null);
/*     */   }
/*     */ 
/*     */   
/*     */   public void submitAndJoin(Runnable runnable) {
/*  77 */     if (!isOnThread()) {
/*  78 */       submitAsync(runnable).join();
/*     */     } else {
/*  80 */       runnable.run();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void send(R runnable) {
/*  86 */     this.tasks.add(runnable);
/*  87 */     LockSupport.unpark(getThread());
/*     */   }
/*     */   
/*     */   public void execute(Runnable runnable) {
/*  91 */     if (shouldExecuteAsync()) {
/*  92 */       send(createTask(runnable));
/*     */     } else {
/*  94 */       runnable.run();
/*     */     } 
/*     */   }
/*     */   
/*     */   public void executeSync(Runnable runnable) {
/*  99 */     execute(runnable);
/*     */   }
/*     */   
/*     */   protected void cancelTasks() {
/* 103 */     this.tasks.clear();
/*     */   }
/*     */   
/*     */   protected void runTasks() {
/* 107 */     while (runTask());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean runTask() {
/* 112 */     Runnable runnable = (Runnable)this.tasks.peek();
/* 113 */     if (runnable == null)
/* 114 */       return false; 
/* 115 */     if (this.executionsInProgress == 0 && !canExecute((R)runnable)) {
/* 116 */       return false;
/*     */     }
/* 118 */     executeTask(this.tasks.remove());
/* 119 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void runTasks(BooleanSupplier stopCondition) {
/* 124 */     this.executionsInProgress++;
/*     */     
/*     */     try {
/* 127 */       while (!stopCondition.getAsBoolean()) {
/* 128 */         if (!runTask()) {
/* 129 */           waitForTasks();
/*     */         }
/*     */       } 
/*     */     } finally {
/* 133 */       this.executionsInProgress--;
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void waitForTasks() {
/* 138 */     Thread.yield();
/* 139 */     LockSupport.parkNanos("waiting for tasks", 100000L);
/*     */   }
/*     */   protected void executeTask(R task) {
/*     */     
/* 143 */     try { Zone zone = TracyClient.beginZone("Task", SharedConstants.isDevelopment); 
/* 144 */       try { task.run();
/* 145 */         if (zone != null) zone.close();  } catch (Throwable throwable) { if (zone != null) try { zone.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (Exception exception)
/* 146 */     { LOGGER.error(LogUtils.FATAL_MARKER, "Error executing task on {}", getName(), exception);
/* 147 */       if (isMemoryError(exception)) {
/* 148 */         throw exception;
/*     */       } }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Sampler> createSamplers() {
/* 155 */     return (List<Sampler>)ImmutableList.of(Sampler.create(this.name + "-pending-tasks", SampleType.EVENT_LOOPS, this::getTaskCount));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isMemoryError(Throwable exception) {
/* 163 */     if (exception instanceof CrashException) { CrashException crashException = (CrashException)exception;
/* 164 */       return isMemoryError(crashException.getCause()); }
/* 165 */      return (exception instanceof OutOfMemoryError || exception instanceof StackOverflowError);
/*     */   }
/*     */   
/*     */   protected abstract boolean canExecute(R paramR);
/*     */   
/*     */   protected abstract Thread getThread();
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\thread\ThreadExecutor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */