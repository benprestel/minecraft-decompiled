/*    */ package net.minecraft.util.profiler;
/*    */ 
/*    */ import com.google.common.base.Stopwatch;
/*    */ import com.google.common.base.Ticker;
/*    */ import com.google.common.collect.ImmutableSet;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
/*    */ import java.util.Objects;
/*    */ import java.util.Set;
/*    */ import java.util.concurrent.TimeUnit;
/*    */ import java.util.function.LongSupplier;
/*    */ import java.util.function.Supplier;
/*    */ import java.util.function.ToDoubleFunction;
/*    */ import java.util.stream.IntStream;
/*    */ import net.minecraft.util.SystemDetails;
/*    */ import net.minecraft.util.thread.ExecutorSampling;
/*    */ import org.slf4j.Logger;
/*    */ import oshi.SystemInfo;
/*    */ import oshi.hardware.CentralProcessor;
/*    */ 
/*    */ public class ServerSamplerSource implements SamplerSource {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   private final Set<Sampler> samplers;
/*    */   private final SamplerFactory factory;
/*    */   
/*    */   public ServerSamplerSource(LongSupplier nanoTimeSupplier, boolean includeSystem) {
/* 27 */     this.samplers = (Set<Sampler>)new ObjectOpenHashSet(); this.factory = new SamplerFactory(); this.samplers.add(createTickTimeTracker(nanoTimeSupplier));
/* 28 */     if (includeSystem) {
/* 29 */       this.samplers.addAll(createSystemSamplers());
/*    */     }
/*    */   }
/*    */   
/*    */   public static Set<Sampler> createSystemSamplers() {
/* 34 */     ImmutableSet.Builder<Sampler> builder = ImmutableSet.builder();
/*    */     
/*    */     try {
/* 37 */       CpuUsageFetcher cpuUsageFetcher = new CpuUsageFetcher();
/*    */ 
/*    */       
/* 40 */       Objects.requireNonNull(builder); IntStream.range(0, cpuUsageFetcher.logicalProcessorCount).mapToObj(index -> Sampler.create("cpu#" + index, SampleType.CPU, ())).forEach(builder::add);
/* 41 */     } catch (Throwable throwable) {
/* 42 */       LOGGER.warn("Failed to query cpu, no cpu stats will be recorded", throwable);
/*    */     } 
/*    */ 
/*    */     
/* 46 */     builder.add(Sampler.create("heap MiB", SampleType.JVM, () -> SystemDetails.toMebibytes(Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory())));
/*    */     
/* 48 */     builder.addAll(ExecutorSampling.INSTANCE.createSamplers());
/* 49 */     return (Set<Sampler>)builder.build();
/*    */   }
/*    */ 
/*    */   
/*    */   public Set<Sampler> getSamplers(Supplier<ReadableProfiler> profilerSupplier) {
/* 54 */     this.samplers.addAll(this.factory.createSamplers(profilerSupplier));
/* 55 */     return this.samplers;
/*    */   }
/*    */   
/*    */   public static Sampler createTickTimeTracker(LongSupplier nanoTimeSupplier) {
/* 59 */     Stopwatch stopwatch = Stopwatch.createUnstarted(new Ticker(nanoTimeSupplier)
/*    */         {
/*    */           public long read() {
/* 62 */             return this.field_29592.getAsLong();
/*    */           }
/*    */         });
/* 65 */     ToDoubleFunction<Stopwatch> toDoubleFunction = watch -> {
/*    */         if (watch.isRunning()) {
/*    */           watch.stop();
/*    */         }
/*    */         
/*    */         long l = watch.elapsed(TimeUnit.NANOSECONDS);
/*    */         watch.reset();
/*    */         return l;
/*    */       };
/* 74 */     Sampler.RatioDeviationChecker ratioDeviationChecker = new Sampler.RatioDeviationChecker(2.0F);
/* 75 */     return Sampler.<Stopwatch>builder("ticktime", SampleType.TICK_LOOP, toDoubleFunction, stopwatch)
/* 76 */       .startAction(Stopwatch::start)
/* 77 */       .deviationChecker(ratioDeviationChecker)
/* 78 */       .build();
/*    */   }
/*    */   
/*    */   static class CpuUsageFetcher {
/*    */     private final SystemInfo systemInfo = new SystemInfo();
/*    */     private final CentralProcessor processor = this.systemInfo.getHardware().getProcessor();
/*    */     public final int logicalProcessorCount = this.processor.getLogicalProcessorCount();
/*    */     private long[][] loadTicks = this.processor.getProcessorCpuLoadTicks();
/*    */     private double[] loadBetweenTicks = this.processor.getProcessorCpuLoadBetweenTicks(this.loadTicks);
/*    */     private long lastCheckTime;
/*    */     
/*    */     public double getCpuUsage(int index) {
/* 90 */       long l = System.currentTimeMillis();
/* 91 */       if (this.lastCheckTime == 0L || this.lastCheckTime + 501L < l) {
/* 92 */         this.loadBetweenTicks = this.processor.getProcessorCpuLoadBetweenTicks(this.loadTicks);
/* 93 */         this.loadTicks = this.processor.getProcessorCpuLoadTicks();
/* 94 */         this.lastCheckTime = l;
/*    */       } 
/*    */       
/* 97 */       return this.loadBetweenTicks[index] * 100.0D;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiler\ServerSamplerSource.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */