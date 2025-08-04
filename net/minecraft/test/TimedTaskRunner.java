/*     */ package net.minecraft.test;
/*     */ import com.google.common.collect.Lists;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.text.Text;
/*     */ 
/*     */ public class TimedTaskRunner {
/*     */   final GameTestState test;
/*     */   private final List<TimedTask> tasks;
/*     */   private int tick;
/*     */   
/*     */   TimedTaskRunner(GameTestState gameTest) {
/*  15 */     this.tasks = Lists.newArrayList(); this.test = gameTest;
/*  16 */     this.tick = gameTest.getTick();
/*     */   }
/*     */   
/*     */   public TimedTaskRunner createAndAdd(Runnable task) {
/*  20 */     this.tasks.add(TimedTask.create(task));
/*  21 */     return this;
/*     */   }
/*     */   
/*     */   public TimedTaskRunner createAndAdd(long duration, Runnable task) {
/*  25 */     this.tasks.add(TimedTask.create(duration, task));
/*  26 */     return this;
/*     */   }
/*     */   
/*     */   public TimedTaskRunner expectMinDuration(int minDuration) {
/*  30 */     return expectMinDurationAndRun(minDuration, () -> {
/*     */         
/*     */         });
/*     */   } public TimedTaskRunner createAndAddReported(Runnable task) {
/*  34 */     this.tasks.add(TimedTask.create(() -> tryRun(runnable)));
/*  35 */     return this;
/*     */   }
/*     */   
/*     */   public TimedTaskRunner expectMinDurationAndRun(int minDuration, Runnable task) {
/*  39 */     this.tasks.add(TimedTask.create(() -> {
/*     */             if (this.test.getTick() < this.tick + i) {
/*     */               throw new GameTestException(Text.translatable("test.error.sequence.not_completed"), this.test.getTick());
/*     */             }
/*     */             
/*     */             tryRun(runnable);
/*     */           }));
/*  46 */     return this;
/*     */   }
/*     */   
/*     */   public TimedTaskRunner expectMinDurationOrRun(int minDuration, Runnable task) {
/*  50 */     this.tasks.add(TimedTask.create(() -> {
/*     */             if (this.test.getTick() < this.tick + i) {
/*     */               tryRun(runnable);
/*     */               throw new GameTestException(Text.translatable("test.error.sequence.not_completed"), this.test.getTick());
/*     */             } 
/*     */           }));
/*  56 */     return this;
/*     */   }
/*     */   
/*     */   public void completeIfSuccessful() {
/*  60 */     Objects.requireNonNull(this.test); this.tasks.add(TimedTask.create(this.test::completeIfSuccessful));
/*     */   }
/*     */   
/*     */   public void fail(Supplier<TestException> exceptionSupplier) {
/*  64 */     this.tasks.add(TimedTask.create(() -> this.test.fail(supplier.get())));
/*     */   }
/*     */   
/*     */   public Trigger createAndAddTrigger() {
/*  68 */     Trigger trigger = new Trigger(this);
/*  69 */     this.tasks.add(TimedTask.create(() -> trigger.trigger(this.test.getTick())));
/*  70 */     return trigger;
/*     */   }
/*     */   
/*     */   public void runSilently(int tick) {
/*     */     try {
/*  75 */       runTasks(tick);
/*  76 */     } catch (GameTestException gameTestException) {}
/*     */   }
/*     */ 
/*     */   
/*     */   public void runReported(int tick) {
/*     */     try {
/*  82 */       runTasks(tick);
/*  83 */     } catch (GameTestException gameTestException) {
/*  84 */       this.test.fail(gameTestException);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void tryRun(Runnable task) {
/*     */     try {
/*  90 */       task.run();
/*  91 */     } catch (GameTestException gameTestException) {
/*  92 */       this.test.fail(gameTestException);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void runTasks(int tick) {
/*  97 */     Iterator<TimedTask> iterator = this.tasks.iterator();
/*     */     
/*  99 */     while (iterator.hasNext()) {
/* 100 */       TimedTask timedTask = iterator.next();
/* 101 */       timedTask.task.run();
/* 102 */       iterator.remove();
/* 103 */       int i = tick - this.tick;
/* 104 */       int j = this.tick;
/* 105 */       this.tick = tick;
/* 106 */       if (timedTask.duration != null && timedTask.duration.longValue() != i) {
/* 107 */         this.test.fail(new GameTestException((Text)Text.translatable("test.error.sequence.invalid_tick", new Object[] { Long.valueOf(j + timedTask.duration.longValue()) }), tick));
/*     */         break;
/*     */       } 
/*     */     } 
/*     */   }
/*     */   public class Trigger { private static final int UNTRIGGERED_TICK = -1;
/*     */     private int triggeredTick = -1;
/*     */     
/*     */     public Trigger(TimedTaskRunner timedTaskRunner) {}
/*     */     
/*     */     void trigger(int tick) {
/* 118 */       if (this.triggeredTick != -1) {
/* 119 */         throw new IllegalStateException("Condition already triggered at " + this.triggeredTick);
/*     */       }
/* 121 */       this.triggeredTick = tick;
/*     */     }
/*     */ 
/*     */     
/*     */     public void checkTrigger() {
/* 126 */       int i = this.field_33153.test.getTick();
/* 127 */       if (this.triggeredTick != i) {
/* 128 */         if (this.triggeredTick == -1) {
/* 129 */           throw new GameTestException(Text.translatable("test.error.sequence.condition_not_triggered"), i);
/*     */         }
/* 131 */         throw new GameTestException(Text.translatable("test.error.sequence.condition_already_triggered", new Object[] { Integer.valueOf(this.triggeredTick) }), i);
/*     */       } 
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\test\TimedTaskRunner.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */