/*    */ package net.minecraft.util;
/*    */ 
/*    */ import com.mojang.logging.LogUtils;
/*    */ import java.io.File;
/*    */ import java.util.function.LongSupplier;
/*    */ import net.minecraft.util.profiler.DummyProfiler;
/*    */ import net.minecraft.util.profiler.ProfileResult;
/*    */ import net.minecraft.util.profiler.Profiler;
/*    */ import net.minecraft.util.profiler.ProfilerSystem;
/*    */ import net.minecraft.util.profiler.ReadableProfiler;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class TickDurationMonitor {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   private final LongSupplier timeGetter;
/*    */   private final long overtime;
/*    */   private int tickCount;
/*    */   private final File tickResultsDirectory;
/*    */   private ReadableProfiler profiler;
/*    */   
/*    */   public TickDurationMonitor(LongSupplier timeGetter, String filename, long overtime) {
/* 23 */     this.profiler = (ReadableProfiler)DummyProfiler.INSTANCE; this.timeGetter = timeGetter;
/* 24 */     this.tickResultsDirectory = new File("debug", filename);
/* 25 */     this.overtime = overtime;
/*    */   }
/*    */   
/*    */   public Profiler nextProfiler() {
/* 29 */     this.profiler = (ReadableProfiler)new ProfilerSystem(this.timeGetter, () -> this.tickCount, () -> true);
/* 30 */     this.tickCount++;
/* 31 */     return (Profiler)this.profiler;
/*    */   }
/*    */   
/*    */   public void endTick() {
/* 35 */     if (this.profiler == DummyProfiler.INSTANCE)
/* 36 */       return;  ProfileResult profileResult = this.profiler.getResult();
/* 37 */     this.profiler = (ReadableProfiler)DummyProfiler.INSTANCE;
/* 38 */     if (profileResult.getTimeSpan() >= this.overtime) {
/* 39 */       File file = new File(this.tickResultsDirectory, "tick-results-" + Util.getFormattedCurrentTime() + ".txt");
/* 40 */       profileResult.save(file.toPath());
/* 41 */       LOGGER.info("Recorded long tick -- wrote info to: {}", file.getAbsolutePath());
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public static TickDurationMonitor create(String name) {
/* 48 */     return null;
/*    */   }
/*    */   
/*    */   public static Profiler tickProfiler(Profiler profiler, @Nullable TickDurationMonitor monitor) {
/* 52 */     return (monitor != null) ? Profiler.union(monitor.nextProfiler(), profiler) : profiler;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\TickDurationMonitor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */