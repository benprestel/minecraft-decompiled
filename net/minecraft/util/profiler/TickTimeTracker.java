/*    */ package net.minecraft.util.profiler;
/*    */ 
/*    */ import java.util.function.BooleanSupplier;
/*    */ import java.util.function.IntSupplier;
/*    */ import java.util.function.LongSupplier;
/*    */ 
/*    */ public class TickTimeTracker {
/*    */   private final LongSupplier timeGetter;
/*    */   private final IntSupplier tickGetter;
/*    */   private final BooleanSupplier timeoutDisabled;
/*    */   private ReadableProfiler profiler;
/*    */   
/*    */   public TickTimeTracker(LongSupplier timeGetter, IntSupplier tickGetter, BooleanSupplier timeoutDisabled) {
/* 14 */     this.profiler = DummyProfiler.INSTANCE; this.timeGetter = timeGetter;
/* 15 */     this.tickGetter = tickGetter;
/* 16 */     this.timeoutDisabled = timeoutDisabled;
/*    */   }
/*    */   
/*    */   public boolean isActive() {
/* 20 */     return (this.profiler != DummyProfiler.INSTANCE);
/*    */   }
/*    */   
/*    */   public void disable() {
/* 24 */     this.profiler = DummyProfiler.INSTANCE;
/*    */   }
/*    */   
/*    */   public void enable() {
/* 28 */     this.profiler = new ProfilerSystem(this.timeGetter, this.tickGetter, this.timeoutDisabled);
/*    */   }
/*    */   
/*    */   public Profiler getProfiler() {
/* 32 */     return this.profiler;
/*    */   }
/*    */   
/*    */   public ProfileResult getResult() {
/* 36 */     return this.profiler.getResult();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiler\TickTimeTracker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */