/*     */ package net.minecraft.server.dedicated;
/*     */ 
/*     */ import com.google.common.collect.Streams;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.lang.management.ManagementFactory;
/*     */ import java.lang.management.ThreadInfo;
/*     */ import java.lang.management.ThreadMXBean;
/*     */ import java.nio.file.Path;
/*     */ import java.util.Locale;
/*     */ import java.util.Timer;
/*     */ import java.util.TimerTask;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.Bootstrap;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.util.TimeHelper;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.crash.CrashReport;
/*     */ import net.minecraft.util.crash.CrashReportSection;
/*     */ import net.minecraft.util.crash.ReportType;
/*     */ import net.minecraft.world.GameRules;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class DedicatedServerWatchdog implements Runnable {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final long field_29664 = 10000L;
/*     */   private static final int field_29665 = 1;
/*     */   private final MinecraftDedicatedServer server;
/*     */   private final long maxTickTime;
/*     */   
/*     */   public DedicatedServerWatchdog(MinecraftDedicatedServer server) {
/*  31 */     this.server = server;
/*  32 */     this.maxTickTime = server.getMaxTickTime() * TimeHelper.MILLI_IN_NANOS;
/*     */   }
/*     */   
/*     */   public void run() {
/*  36 */     while (this.server.isRunning()) {
/*  37 */       long l = this.server.getTimeReference();
/*  38 */       long m = Util.getMeasuringTimeNano();
/*  39 */       long n = m - l;
/*  40 */       if (n > this.maxTickTime) {
/*  41 */         LOGGER.error(LogUtils.FATAL_MARKER, "A single server tick took {} seconds (should be max {})", String.format(Locale.ROOT, "%.2f", new Object[] { Float.valueOf((float)n / (float)TimeHelper.SECOND_IN_NANOS) }), String.format(Locale.ROOT, "%.2f", new Object[] { Float.valueOf(this.server.getTickManager().getMillisPerTick() / (float)TimeHelper.SECOND_IN_MILLIS) }));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  47 */         LOGGER.error(LogUtils.FATAL_MARKER, "Considering it to be crashed, server will forcibly shutdown.");
/*  48 */         CrashReport crashReport = createCrashReport("Watching Server", this.server.getThread().threadId());
/*  49 */         this.server.addSystemDetails(crashReport.getSystemDetailsSection());
/*  50 */         CrashReportSection crashReportSection = crashReport.addElement("Performance stats");
/*     */         
/*  52 */         crashReportSection.add("Random tick rate", () -> ((GameRules.IntRule)this.server.getSaveProperties().getGameRules().get(GameRules.RANDOM_TICK_SPEED)).toString());
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  57 */         crashReportSection.add("Level stats", () -> (String)Streams.stream(this.server.getWorlds()).map(()).collect(Collectors.joining(",\n")));
/*     */ 
/*     */         
/*  60 */         Bootstrap.println("Crash report:\n" + crashReport.asString(ReportType.MINECRAFT_CRASH_REPORT));
/*  61 */         Path path = this.server.getRunDirectory().resolve("crash-reports").resolve("crash-" + Util.getFormattedCurrentTime() + "-server.txt");
/*  62 */         if (crashReport.writeToFile(path, ReportType.MINECRAFT_CRASH_REPORT)) {
/*  63 */           LOGGER.error("This crash report has been saved to: {}", path.toAbsolutePath());
/*     */         } else {
/*  65 */           LOGGER.error("We were unable to save this crash report to disk.");
/*     */         } 
/*     */         
/*  68 */         shutdown();
/*     */       } 
/*     */       
/*     */       try {
/*  72 */         Thread.sleep((l + this.maxTickTime - m) / TimeHelper.MILLI_IN_NANOS);
/*  73 */       } catch (InterruptedException interruptedException) {}
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static CrashReport createCrashReport(String message, long threadId) {
/*  79 */     ThreadMXBean threadMXBean = ManagementFactory.getThreadMXBean();
/*  80 */     ThreadInfo[] threadInfos = threadMXBean.dumpAllThreads(true, true);
/*  81 */     StringBuilder stringBuilder = new StringBuilder();
/*  82 */     Error error = new Error("Watchdog");
/*     */     
/*  84 */     for (ThreadInfo threadInfo : threadInfos) {
/*  85 */       if (threadInfo.getThreadId() == threadId) {
/*  86 */         error.setStackTrace(threadInfo.getStackTrace());
/*     */       }
/*     */       
/*  89 */       stringBuilder.append(threadInfo);
/*  90 */       stringBuilder.append("\n");
/*     */     } 
/*     */     
/*  93 */     CrashReport crashReport = new CrashReport(message, error);
/*  94 */     CrashReportSection crashReportSection = crashReport.addElement("Thread Dump");
/*  95 */     crashReportSection.add("Threads", stringBuilder);
/*  96 */     return crashReport;
/*     */   }
/*     */   
/*     */   private void shutdown() {
/*     */     try {
/* 101 */       Timer timer = new Timer();
/* 102 */       timer.schedule(new TimerTask(this) {
/*     */             public void run() {
/* 104 */               Runtime.getRuntime().halt(1);
/*     */             }
/*     */           },  10000L);
/* 107 */       System.exit(1);
/* 108 */     } catch (Throwable throwable) {
/* 109 */       Runtime.getRuntime().halt(1);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\dedicated\DedicatedServerWatchdog.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */