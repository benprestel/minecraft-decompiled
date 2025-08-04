/*     */ package net.minecraft.util.thread;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.concurrent.RejectedExecutionException;
/*     */ import java.util.concurrent.atomic.AtomicReference;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.profiler.SampleType;
/*     */ import net.minecraft.util.profiler.Sampler;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public abstract class ConsecutiveExecutor<T extends Runnable> implements SampleableExecutor, TaskExecutor<T>, Runnable {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private final AtomicReference<Status> status;
/*     */   private final TaskQueue<T> queue;
/*     */   private final Executor executor;
/*     */   private final String name;
/*     */   
/*     */   public ConsecutiveExecutor(TaskQueue<T> queue, Executor executor, String name) {
/*  22 */     this.status = new AtomicReference<>(Status.SLEEPING); this.executor = executor;
/*  23 */     this.queue = queue;
/*  24 */     this.name = name;
/*  25 */     ExecutorSampling.INSTANCE.add(this);
/*     */   }
/*     */   
/*     */   private boolean canRun() {
/*  29 */     return (!isClosed() && !this.queue.isEmpty());
/*     */   }
/*     */ 
/*     */   
/*     */   public void close() {
/*  34 */     this.status.set(Status.CLOSED);
/*     */   }
/*     */   
/*     */   private boolean runOnce() {
/*  38 */     if (!isRunning()) {
/*  39 */       return false;
/*     */     }
/*  41 */     Runnable runnable = this.queue.poll();
/*  42 */     if (runnable == null) {
/*  43 */       return false;
/*     */     }
/*  45 */     Util.runInNamedZone(runnable, this.name);
/*  46 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void run() {
/*     */     try {
/*  53 */       runOnce();
/*     */     } finally {
/*  55 */       sleep();
/*  56 */       scheduleSelf();
/*     */     } 
/*     */   }
/*     */   
/*     */   public void runAll() {
/*     */     try {
/*  62 */       while (runOnce());
/*     */     } finally {
/*     */       
/*  65 */       sleep();
/*  66 */       scheduleSelf();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void send(T runnable) {
/*  72 */     this.queue.add(runnable);
/*  73 */     scheduleSelf();
/*     */   }
/*     */   
/*     */   private void scheduleSelf() {
/*  77 */     if (canRun() && wakeUp()) {
/*     */       
/*  79 */       try { this.executor.execute(this); } catch (RejectedExecutionException rejectedExecutionException)
/*     */       
/*     */       { try {
/*  82 */           this.executor.execute(this);
/*  83 */         } catch (RejectedExecutionException rejectedExecutionException2) {
/*  84 */           LOGGER.error("Could not schedule ConsecutiveExecutor", rejectedExecutionException2);
/*     */         }  }
/*     */     
/*     */     }
/*     */   }
/*     */   
/*     */   public int queueSize() {
/*  91 */     return this.queue.getSize();
/*     */   }
/*     */   
/*     */   public boolean hasQueuedTasks() {
/*  95 */     return (isRunning() && !this.queue.isEmpty());
/*     */   }
/*     */   
/*     */   public String toString() {
/*  99 */     return this.name + " " + this.name + " " + String.valueOf(this.status.get());
/*     */   }
/*     */ 
/*     */   
/*     */   public String getName() {
/* 104 */     return this.name;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Sampler> createSamplers() {
/* 109 */     return (List<Sampler>)ImmutableList.of(Sampler.create(this.name + "-queue-size", SampleType.CONSECUTIVE_EXECUTORS, this::queueSize));
/*     */   }
/*     */   
/*     */   private boolean wakeUp() {
/* 113 */     return this.status.compareAndSet(Status.SLEEPING, Status.RUNNING);
/*     */   }
/*     */   
/*     */   private void sleep() {
/* 117 */     this.status.compareAndSet(Status.RUNNING, Status.SLEEPING);
/*     */   }
/*     */   
/*     */   private boolean isRunning() {
/* 121 */     return (this.status.get() == Status.RUNNING);
/*     */   }
/*     */   
/*     */   private boolean isClosed() {
/* 125 */     return (this.status.get() == Status.CLOSED);
/*     */   }
/*     */   
/*     */   private enum Status {
/*     */     SLEEPING, RUNNING, CLOSED;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\thread\ConsecutiveExecutor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */