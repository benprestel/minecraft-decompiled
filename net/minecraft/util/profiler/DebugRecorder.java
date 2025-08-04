/*     */ package net.minecraft.util.profiler;
/*     */ 
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.google.common.collect.Lists;
/*     */ import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
/*     */ import java.nio.file.Path;
/*     */ import java.time.Instant;
/*     */ import java.util.Collection;
/*     */ import java.util.HashSet;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.Executor;
/*     */ import java.util.concurrent.TimeUnit;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.LongSupplier;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DebugRecorder
/*     */   implements Recorder
/*     */ {
/*     */   public static final int MAX_DURATION_IN_SECONDS = 10;
/*     */   @Nullable
/*     */   private static Consumer<Path> globalDumpConsumer = null;
/*     */   private final Map<Sampler, List<Deviation>> deviations;
/*     */   private final TickTimeTracker timeTracker;
/*     */   private final Executor dumpExecutor;
/*     */   private final RecordDumper dumper;
/*     */   private final Consumer<ProfileResult> resultConsumer;
/*     */   private final Consumer<Path> dumpConsumer;
/*     */   private final SamplerSource samplerSource;
/*     */   private final LongSupplier timeGetter;
/*     */   private final long endTime;
/*     */   private int ticks;
/*     */   private ReadableProfiler profiler;
/*     */   private volatile boolean stopping;
/*     */   private Set<Sampler> samplers;
/*     */   
/*     */   private DebugRecorder(SamplerSource samplerSource, LongSupplier timeGetter, Executor dumpExecutor, RecordDumper dumper, Consumer<ProfileResult> resultConsumer, Consumer<Path> dumpConsumer) {
/*  45 */     this.deviations = (Map<Sampler, List<Deviation>>)new Object2ObjectOpenHashMap(); this.samplers = (Set<Sampler>)ImmutableSet.of(); this.samplerSource = samplerSource;
/*  46 */     this.timeGetter = timeGetter;
/*  47 */     this.timeTracker = new TickTimeTracker(timeGetter, () -> this.ticks, () -> false);
/*  48 */     this.dumpExecutor = dumpExecutor;
/*  49 */     this.dumper = dumper;
/*  50 */     this.resultConsumer = resultConsumer;
/*  51 */     this.dumpConsumer = (globalDumpConsumer == null) ? dumpConsumer : dumpConsumer.andThen(globalDumpConsumer);
/*  52 */     this.endTime = timeGetter.getAsLong() + TimeUnit.NANOSECONDS.convert(10L, TimeUnit.SECONDS);
/*  53 */     this.profiler = new ProfilerSystem(this.timeGetter, () -> this.ticks, () -> true);
/*  54 */     this.timeTracker.enable();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DebugRecorder of(SamplerSource source, LongSupplier timeGetter, Executor dumpExecutor, RecordDumper dumper, Consumer<ProfileResult> resultConsumer, Consumer<Path> dumpConsumer) {
/*  65 */     return new DebugRecorder(source, timeGetter, dumpExecutor, dumper, resultConsumer, dumpConsumer);
/*     */   }
/*     */ 
/*     */   
/*     */   public synchronized void stop() {
/*  70 */     if (!isActive())
/*  71 */       return;  this.stopping = true;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public synchronized void forceStop() {
/*  77 */     if (!isActive())
/*  78 */       return;  this.profiler = DummyProfiler.INSTANCE;
/*  79 */     this.resultConsumer.accept(EmptyProfileResult.INSTANCE);
/*  80 */     forceStop(this.samplers);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void startTick() {
/*  86 */     checkState();
/*  87 */     this.samplers = this.samplerSource.getSamplers(() -> this.profiler);
/*     */     
/*  89 */     for (Sampler sampler : this.samplers) {
/*  90 */       sampler.start();
/*     */     }
/*     */     
/*  93 */     this.ticks++;
/*     */   }
/*     */ 
/*     */   
/*     */   public void endTick() {
/*  98 */     checkState();
/*  99 */     if (this.ticks == 0)
/* 100 */       return;  for (Sampler sampler : this.samplers) {
/* 101 */       sampler.sample(this.ticks);
/* 102 */       if (sampler.hasDeviated()) {
/* 103 */         Deviation deviation = new Deviation(Instant.now(), this.ticks, this.profiler.getResult());
/* 104 */         ((List<Deviation>)this.deviations.computeIfAbsent(sampler, s -> Lists.newArrayList())).add(deviation);
/*     */       } 
/*     */     } 
/*     */     
/* 108 */     if (this.stopping || this.timeGetter.getAsLong() > this.endTime) {
/*     */ 
/*     */       
/* 111 */       this.stopping = false;
/* 112 */       ProfileResult profileResult = this.timeTracker.getResult();
/* 113 */       this.profiler = DummyProfiler.INSTANCE;
/* 114 */       this.resultConsumer.accept(profileResult);
/* 115 */       dump(profileResult);
/*     */       return;
/*     */     } 
/*     */     this.profiler = new ProfilerSystem(this.timeGetter, () -> this.ticks, () -> true);
/*     */   }
/*     */   
/*     */   public boolean isActive() {
/* 122 */     return this.timeTracker.isActive();
/*     */   }
/*     */ 
/*     */   
/*     */   public Profiler getProfiler() {
/* 127 */     return Profiler.union(this.timeTracker.getProfiler(), this.profiler);
/*     */   }
/*     */   
/*     */   private void checkState() {
/* 131 */     if (!isActive()) {
/* 132 */       throw new IllegalStateException("Not started!");
/*     */     }
/*     */   }
/*     */   
/*     */   private void dump(ProfileResult result) {
/* 137 */     HashSet<Sampler> hashSet = new HashSet<>(this.samplers);
/* 138 */     this.dumpExecutor.execute(() -> {
/*     */           Path path = this.dumper.createDump(hashSet, this.deviations, profileResult);
/*     */           forceStop(hashSet);
/*     */           this.dumpConsumer.accept(path);
/*     */         });
/*     */   }
/*     */   
/*     */   private void forceStop(Collection<Sampler> samplers) {
/* 146 */     for (Sampler sampler : samplers) {
/* 147 */       sampler.stop();
/*     */     }
/*     */     
/* 150 */     this.deviations.clear();
/* 151 */     this.timeTracker.disable();
/*     */   }
/*     */   
/*     */   public static void setGlobalDumpConsumer(Consumer<Path> consumer) {
/* 155 */     globalDumpConsumer = consumer;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiler\DebugRecorder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */