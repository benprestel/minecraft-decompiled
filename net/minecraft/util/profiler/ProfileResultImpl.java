/*     */ package net.minecraft.util.profiler;
/*     */ 
/*     */ import com.google.common.base.Splitter;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import it.unimi.dsi.fastutil.objects.Object2LongMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2LongMaps;
/*     */ import java.io.Writer;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.nio.file.attribute.FileAttribute;
/*     */ import java.util.Collections;
/*     */ import java.util.Comparator;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import net.minecraft.SharedConstants;
/*     */ import net.minecraft.util.crash.ReportType;
/*     */ import org.apache.commons.io.IOUtils;
/*     */ import org.apache.commons.lang3.ObjectUtils;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ProfileResultImpl
/*     */   implements ProfileResult
/*     */ {
/*  51 */   private static final Logger LOGGER = LogUtils.getLogger(); private static final ProfileLocationInfo EMPTY_INFO = new ProfileLocationInfo() { public long getTotalTime() { return 0L; } public long getMaxTime() { return 0L; } public long getVisitCount() { return 0L; } public Object2LongMap<String> getCounts() { return Object2LongMaps.emptyMap(); } }; private static final Splitter SPLITTER = Splitter.on('\036'); private static final Comparator<Map.Entry<String, CounterInfo>> COMPARATOR; private final Map<String, ? extends ProfileLocationInfo> locationInfos; private final long startTime; private final int startTick; private final long endTime; private final int endTick; private final int tickDuration; static { COMPARATOR = Map.Entry.<String, CounterInfo>comparingByValue(Comparator.comparingLong(counterInfo -> counterInfo.totalTime)).reversed(); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ProfileResultImpl(Map<String, ? extends ProfileLocationInfo> locationInfos, long startTime, int startTick, long endTime, int endTick) {
/*  62 */     this.locationInfos = locationInfos;
/*  63 */     this.startTime = startTime;
/*  64 */     this.startTick = startTick;
/*  65 */     this.endTime = endTime;
/*  66 */     this.endTick = endTick;
/*  67 */     this.tickDuration = endTick - startTick;
/*     */   }
/*     */   
/*     */   private ProfileLocationInfo getInfo(String path) {
/*  71 */     ProfileLocationInfo profileLocationInfo = this.locationInfos.get(path);
/*  72 */     return (profileLocationInfo != null) ? profileLocationInfo : EMPTY_INFO;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<ProfilerTiming> getTimings(String parentPath) {
/*  77 */     String string = parentPath;
/*  78 */     ProfileLocationInfo profileLocationInfo = getInfo("root");
/*  79 */     long l = profileLocationInfo.getTotalTime();
/*  80 */     ProfileLocationInfo profileLocationInfo2 = getInfo(parentPath);
/*  81 */     long m = profileLocationInfo2.getTotalTime();
/*  82 */     long n = profileLocationInfo2.getVisitCount();
/*  83 */     List<ProfilerTiming> list = Lists.newArrayList();
/*  84 */     if (!parentPath.isEmpty()) {
/*  85 */       parentPath = parentPath + "\036";
/*     */     }
/*     */     
/*  88 */     long o = 0L;
/*     */     
/*  90 */     for (String string2 : this.locationInfos.keySet()) {
/*  91 */       if (isSubpath(parentPath, string2)) {
/*  92 */         o += getInfo(string2).getTotalTime();
/*     */       }
/*     */     } 
/*     */     
/*  96 */     float f = (float)o;
/*  97 */     if (o < m) {
/*  98 */       o = m;
/*     */     }
/*     */     
/* 101 */     if (l < o) {
/* 102 */       l = o;
/*     */     }
/*     */     
/* 105 */     for (String string3 : this.locationInfos.keySet()) {
/* 106 */       if (isSubpath(parentPath, string3)) {
/* 107 */         ProfileLocationInfo profileLocationInfo3 = getInfo(string3);
/* 108 */         long p = profileLocationInfo3.getTotalTime();
/* 109 */         double d = p * 100.0D / o;
/* 110 */         double e = p * 100.0D / l;
/* 111 */         String string4 = string3.substring(parentPath.length());
/* 112 */         list.add(new ProfilerTiming(string4, d, e, profileLocationInfo3.getVisitCount()));
/*     */       } 
/*     */     } 
/*     */     
/* 116 */     if ((float)o > f) {
/* 117 */       list.add(new ProfilerTiming("unspecified", ((float)o - f) * 100.0D / o, ((float)o - f) * 100.0D / l, n));
/*     */     }
/*     */     
/* 120 */     Collections.sort(list);
/* 121 */     list.add(0, new ProfilerTiming(string, 100.0D, o * 100.0D / l, n));
/* 122 */     return list;
/*     */   }
/*     */   
/*     */   private static boolean isSubpath(String parent, String path) {
/* 126 */     return (path.length() > parent.length() && path.startsWith(parent) && path.indexOf('\036', parent.length() + 1) < 0);
/*     */   }
/*     */   
/*     */   private Map<String, CounterInfo> setupCounters() {
/* 130 */     Map<String, CounterInfo> map = Maps.newTreeMap();
/* 131 */     this.locationInfos.forEach((location, info) -> {
/*     */           Object2LongMap<String> object2LongMap = info.getCounts();
/*     */ 
/*     */           
/*     */           if (!object2LongMap.isEmpty()) {
/*     */             List<String> list = SPLITTER.splitToList(location);
/*     */ 
/*     */             
/*     */             object2LongMap.forEach(());
/*     */           } 
/*     */         });
/*     */     
/* 143 */     return map;
/*     */   }
/*     */ 
/*     */   
/*     */   public long getStartTime() {
/* 148 */     return this.startTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getStartTick() {
/* 153 */     return this.startTick;
/*     */   }
/*     */ 
/*     */   
/*     */   public long getEndTime() {
/* 158 */     return this.endTime;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getEndTick() {
/* 163 */     return this.endTick;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean save(Path path) {
/* 168 */     Writer writer = null;
/*     */ 
/*     */     
/*     */     try {
/* 172 */       Files.createDirectories(path.getParent(), (FileAttribute<?>[])new FileAttribute[0]);
/* 173 */       writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8, new java.nio.file.OpenOption[0]);
/* 174 */       writer.write(asString(getTimeSpan(), getTickSpan()));
/* 175 */       return true;
/* 176 */     } catch (Throwable throwable) {
/* 177 */       LOGGER.error("Could not save profiler results to {}", path, throwable);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 183 */       return false;
/*     */     } finally {
/*     */       IOUtils.closeQuietly(writer);
/*     */     }  } protected String asString(long timeSpan, int tickSpan) {
/* 187 */     StringBuilder stringBuilder = new StringBuilder();
/* 188 */     ReportType.MINECRAFT_PROFILER_RESULTS.addHeaderAndNugget(stringBuilder, List.of());
/* 189 */     stringBuilder.append("Version: ").append(SharedConstants.getGameVersion().id()).append('\n');
/* 190 */     stringBuilder.append("Time span: ").append(timeSpan / 1000000L).append(" ms\n");
/* 191 */     stringBuilder.append("Tick span: ").append(tickSpan).append(" ticks\n");
/* 192 */     stringBuilder.append("// This is approximately ").append(String.format(Locale.ROOT, "%.2f", new Object[] { Float.valueOf(tickSpan / (float)timeSpan / 1.0E9F) })).append(" ticks per second. It should be ").append(20).append(" ticks per second\n\n");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 197 */     stringBuilder.append("--- BEGIN PROFILE DUMP ---\n\n");
/* 198 */     appendTiming(0, "root", stringBuilder);
/* 199 */     stringBuilder.append("--- END PROFILE DUMP ---\n\n");
/* 200 */     Map<String, CounterInfo> map = setupCounters();
/* 201 */     if (!map.isEmpty()) {
/* 202 */       stringBuilder.append("--- BEGIN COUNTER DUMP ---\n\n");
/* 203 */       appendCounterDump(map, stringBuilder, tickSpan);
/* 204 */       stringBuilder.append("--- END COUNTER DUMP ---\n\n");
/*     */     } 
/*     */     
/* 207 */     return stringBuilder.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getRootTimings() {
/* 212 */     StringBuilder stringBuilder = new StringBuilder();
/* 213 */     appendTiming(0, "root", stringBuilder);
/* 214 */     return stringBuilder.toString();
/*     */   }
/*     */   
/*     */   private static StringBuilder indent(StringBuilder sb, int size) {
/* 218 */     sb.append(String.format(Locale.ROOT, "[%02d] ", new Object[] { Integer.valueOf(size) }));
/*     */     
/* 220 */     for (int i = 0; i < size; i++) {
/* 221 */       sb.append("|   ");
/*     */     }
/*     */     
/* 224 */     return sb;
/*     */   }
/*     */   
/*     */   private void appendTiming(int level, String name, StringBuilder sb) {
/* 228 */     List<ProfilerTiming> list = getTimings(name);
/* 229 */     Object2LongMap<String> object2LongMap = ((ProfileLocationInfo)ObjectUtils.firstNonNull((Object[])new ProfileLocationInfo[] { this.locationInfos.get(name), EMPTY_INFO })).getCounts();
/* 230 */     object2LongMap.forEach((marker, count) -> indent(stringBuilder, i).append('#').append(marker).append(' ').append(count).append('/').append(count.longValue() / this.tickDuration).append('\n'));
/*     */ 
/*     */     
/* 233 */     if (list.size() < 3)
/* 234 */       return;  for (int i = 1; i < list.size(); i++) {
/* 235 */       ProfilerTiming profilerTiming = list.get(i);
/* 236 */       indent(sb, level)
/* 237 */         .append(profilerTiming.name)
/* 238 */         .append('(')
/* 239 */         .append(profilerTiming.visitCount)
/* 240 */         .append('/')
/* 241 */         .append(String.format(Locale.ROOT, "%.0f", new Object[] { Float.valueOf((float)profilerTiming.visitCount / this.tickDuration)
/* 242 */             })).append(')')
/* 243 */         .append(" - ")
/* 244 */         .append(String.format(Locale.ROOT, "%.2f", new Object[] { Double.valueOf(profilerTiming.parentSectionUsagePercentage) })).append("%/")
/*     */         
/* 246 */         .append(String.format(Locale.ROOT, "%.2f", new Object[] { Double.valueOf(profilerTiming.totalUsagePercentage) })).append("%\n");
/*     */       
/* 248 */       if (!"unspecified".equals(profilerTiming.name)) {
/*     */         try {
/* 250 */           appendTiming(level + 1, name + "\036" + name, sb);
/* 251 */         } catch (Exception exception) {
/* 252 */           sb.append("[[ EXCEPTION ").append(exception).append(" ]]");
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void appendCounter(int depth, String name, CounterInfo info, int tickSpan, StringBuilder sb) {
/* 260 */     indent(sb, depth)
/* 261 */       .append(name).append(" total:")
/*     */       
/* 263 */       .append(info.selfTime).append('/')
/*     */       
/* 265 */       .append(info.totalTime).append(" average: ")
/*     */       
/* 267 */       .append(info.selfTime / tickSpan)
/* 268 */       .append('/')
/* 269 */       .append(info.totalTime / tickSpan)
/* 270 */       .append('\n');
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 275 */     info.subCounters.entrySet().stream().sorted(COMPARATOR).forEach(entry -> appendCounter(i + 1, (String)entry.getKey(), (CounterInfo)entry.getValue(), j, stringBuilder));
/*     */   }
/*     */   
/*     */   private void appendCounterDump(Map<String, CounterInfo> counters, StringBuilder sb, int tickSpan) {
/* 279 */     counters.forEach((name, info) -> {
/*     */           stringBuilder.append("-- Counter: ").append(name).append(" --\n");
/*     */           appendCounter(0, "root", info.subCounters.get("root"), i, stringBuilder);
/*     */           stringBuilder.append("\n\n");
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public int getTickSpan() {
/* 288 */     return this.tickDuration;
/*     */   }
/*     */   
/*     */   private static class CounterInfo {
/*     */     long selfTime;
/*     */     long totalTime;
/*     */     final Map<String, CounterInfo> subCounters = Maps.newHashMap();
/*     */     
/*     */     public void add(Iterator<String> pathIterator, long time) {
/* 297 */       this.totalTime += time;
/* 298 */       if (!pathIterator.hasNext()) {
/* 299 */         this.selfTime += time;
/*     */       } else {
/* 301 */         ((CounterInfo)this.subCounters.computeIfAbsent(pathIterator.next(), k -> new CounterInfo())).add(pathIterator, time);
/*     */       } 
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiler\ProfileResultImpl.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */