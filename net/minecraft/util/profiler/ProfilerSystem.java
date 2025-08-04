/*     */ package net.minecraft.util.profiler;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import it.unimi.dsi.fastutil.longs.LongArrayList;
/*     */ import it.unimi.dsi.fastutil.longs.LongList;
/*     */ import it.unimi.dsi.fastutil.objects.Object2LongMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2LongMaps;
/*     */ import it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectArraySet;
/*     */ import java.time.Duration;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.function.BooleanSupplier;
/*     */ import java.util.function.IntSupplier;
/*     */ import java.util.function.LongSupplier;
/*     */ import java.util.function.Supplier;
/*     */ import net.minecraft.util.Util;
/*     */ import org.apache.commons.lang3.tuple.Pair;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class ProfilerSystem implements ReadableProfiler {
/*     */   private static final long TIMEOUT_NANOSECONDS = Duration.ofMillis(100L).toNanos();
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private final List<String> path;
/*     */   private final LongList timeList;
/*     */   private final Map<String, LocatedInfo> locationInfos;
/*     */   private final IntSupplier endTickGetter;
/*     */   private final LongSupplier timeGetter;
/*     */   private final long startTime;
/*     */   private final int startTick;
/*     */   private String fullPath;
/*     */   private boolean tickStarted;
/*     */   @Nullable
/*     */   private LocatedInfo currentInfo;
/*     */   private final BooleanSupplier timeoutDisabled;
/*     */   private final Set<Pair<String, SampleType>> sampleTypes;
/*     */   
/*     */   public ProfilerSystem(LongSupplier timeGetter, IntSupplier tickGetter, BooleanSupplier timeoutDisabled) {
/*  43 */     this.path = Lists.newArrayList(); this.timeList = (LongList)new LongArrayList(); this.locationInfos = Maps.newHashMap(); this.fullPath = ""; this.sampleTypes = (Set<Pair<String, SampleType>>)new ObjectArraySet(); this.startTime = timeGetter.getAsLong();
/*  44 */     this.timeGetter = timeGetter;
/*  45 */     this.startTick = tickGetter.getAsInt();
/*  46 */     this.endTickGetter = tickGetter;
/*  47 */     this.timeoutDisabled = timeoutDisabled;
/*     */   }
/*     */ 
/*     */   
/*     */   public void startTick() {
/*  52 */     if (this.tickStarted) {
/*  53 */       LOGGER.error("Profiler tick already started - missing endTick()?"); return;
/*     */     } 
/*  55 */     this.tickStarted = true;
/*  56 */     this.fullPath = "";
/*  57 */     this.path.clear();
/*  58 */     push("root");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void endTick() {
/*  64 */     if (!this.tickStarted) {
/*  65 */       LOGGER.error("Profiler tick already ended - missing startTick()?"); return;
/*     */     } 
/*  67 */     pop();
/*  68 */     this.tickStarted = false;
/*  69 */     if (!this.fullPath.isEmpty())
/*     */     {
/*     */       
/*  72 */       LOGGER.error("Profiler tick ended before path was fully popped (remainder: '{}'). Mismatched push/pop?", LogUtils.defer(() -> ProfileResult.getHumanReadableName(this.fullPath)));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void push(String location) {
/*  80 */     if (!this.tickStarted) {
/*  81 */       LOGGER.error("Cannot push '{}' to profiler if profiler tick hasn't started - missing startTick()?", location); return;
/*     */     } 
/*  83 */     if (!this.fullPath.isEmpty()) {
/*  84 */       this.fullPath += "\036";
/*     */     }
/*     */     
/*  87 */     this.fullPath += this.fullPath;
/*  88 */     this.path.add(this.fullPath);
/*  89 */     this.timeList.add(Util.getMeasuringTimeNano());
/*  90 */     this.currentInfo = null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void push(Supplier<String> locationGetter) {
/*  96 */     push(locationGetter.get());
/*     */   }
/*     */ 
/*     */   
/*     */   public void markSampleType(SampleType type) {
/* 101 */     this.sampleTypes.add(Pair.of(this.fullPath, type));
/*     */   }
/*     */ 
/*     */   
/*     */   public void pop() {
/* 106 */     if (!this.tickStarted) {
/* 107 */       LOGGER.error("Cannot pop from profiler if profiler tick hasn't started - missing startTick()?"); return;
/* 108 */     }  if (this.timeList.isEmpty()) {
/* 109 */       LOGGER.error("Tried to pop one too many times! Mismatched push() and pop()?"); return;
/*     */     } 
/* 111 */     long l = Util.getMeasuringTimeNano();
/* 112 */     long m = this.timeList.removeLong(this.timeList.size() - 1);
/* 113 */     this.path.remove(this.path.size() - 1);
/* 114 */     long n = l - m;
/* 115 */     LocatedInfo locatedInfo = getCurrentInfo();
/* 116 */     locatedInfo.totalTime += n;
/* 117 */     locatedInfo.visits++;
/* 118 */     locatedInfo.maxTime = Math.max(locatedInfo.maxTime, n);
/* 119 */     locatedInfo.minTime = Math.min(locatedInfo.minTime, n);
/* 120 */     if (n > TIMEOUT_NANOSECONDS && !this.timeoutDisabled.getAsBoolean())
/*     */     {
/*     */ 
/*     */       
/* 124 */       LOGGER.warn("Something's taking too long! '{}' took aprox {} ms", LogUtils.defer(() -> ProfileResult.getHumanReadableName(this.fullPath)), LogUtils.defer(() -> Double.valueOf(l / 1000000.0D)));
/*     */     }
/*     */ 
/*     */     
/* 128 */     this.fullPath = this.path.isEmpty() ? "" : this.path.get(this.path.size() - 1);
/* 129 */     this.currentInfo = null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void swap(String location) {
/* 135 */     pop();
/* 136 */     push(location);
/*     */   }
/*     */ 
/*     */   
/*     */   public void swap(Supplier<String> locationGetter) {
/* 141 */     pop();
/* 142 */     push(locationGetter);
/*     */   }
/*     */   
/*     */   private LocatedInfo getCurrentInfo() {
/* 146 */     if (this.currentInfo == null) {
/* 147 */       this.currentInfo = this.locationInfos.computeIfAbsent(this.fullPath, k -> new LocatedInfo());
/*     */     }
/*     */     
/* 150 */     return this.currentInfo;
/*     */   }
/*     */ 
/*     */   
/*     */   public void visit(String marker, int num) {
/* 155 */     (getCurrentInfo()).counts.addTo(marker, num);
/*     */   }
/*     */ 
/*     */   
/*     */   public void visit(Supplier<String> markerGetter, int num) {
/* 160 */     (getCurrentInfo()).counts.addTo(markerGetter.get(), num);
/*     */   }
/*     */ 
/*     */   
/*     */   public ProfileResult getResult() {
/* 165 */     return new ProfileResultImpl((Map)this.locationInfos, this.startTime, this.startTick, this.timeGetter.getAsLong(), this.endTickGetter.getAsInt());
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public LocatedInfo getInfo(String name) {
/* 171 */     return this.locationInfos.get(name);
/*     */   }
/*     */ 
/*     */   
/*     */   public Set<Pair<String, SampleType>> getSampleTargets() {
/* 176 */     return this.sampleTypes;
/*     */   }
/*     */   
/*     */   public static class LocatedInfo
/*     */     implements ProfileLocationInfo {
/*     */     long maxTime = Long.MIN_VALUE;
/*     */     long minTime = Long.MAX_VALUE;
/*     */     long totalTime;
/*     */     long visits;
/*     */     final Object2LongOpenHashMap<String> counts = new Object2LongOpenHashMap();
/*     */     
/*     */     public long getTotalTime() {
/* 188 */       return this.totalTime;
/*     */     }
/*     */ 
/*     */     
/*     */     public long getMaxTime() {
/* 193 */       return this.maxTime;
/*     */     }
/*     */ 
/*     */     
/*     */     public long getVisitCount() {
/* 198 */       return this.visits;
/*     */     }
/*     */ 
/*     */     
/*     */     public Object2LongMap<String> getCounts() {
/* 203 */       return Object2LongMaps.unmodifiable((Object2LongMap)this.counts);
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiler\ProfilerSystem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */