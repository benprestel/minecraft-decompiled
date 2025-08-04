/*    */ package net.minecraft.util.profiling.jfr;
/*    */ import com.mojang.logging.LogUtils;
/*    */ import java.nio.file.Files;
/*    */ import java.nio.file.OpenOption;
/*    */ import java.nio.file.Path;
/*    */ import java.nio.file.StandardOpenOption;
/*    */ import java.util.Objects;
/*    */ import java.util.function.Supplier;
/*    */ import net.minecraft.Bootstrap;
/*    */ import org.apache.commons.lang3.StringUtils;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ import org.slf4j.Logger;
/*    */ 
/*    */ public class JfrListener {
/*    */   private static final Logger LOGGER = LogUtils.getLogger();
/*    */   
/*    */   protected JfrListener(Runnable stopCallback) {
/* 18 */     this.stopCallback = stopCallback;
/*    */   } private final Runnable stopCallback;
/*    */   public void stop(@Nullable Path dumpPath) {
/*    */     JfrProfile jfrProfile;
/* 22 */     if (dumpPath == null)
/* 23 */       return;  this.stopCallback.run();
/* 24 */     log(() -> "Dumped flight recorder profiling to " + String.valueOf(path));
/*    */ 
/*    */     
/*    */     try {
/* 28 */       jfrProfile = JfrProfileRecorder.readProfile(dumpPath);
/* 29 */     } catch (Throwable throwable) {
/* 30 */       warn(() -> "Failed to parse JFR recording", throwable);
/*    */       
/*    */       return;
/*    */     } 
/*    */     try {
/* 35 */       Objects.requireNonNull(jfrProfile); log(jfrProfile::toJson);
/* 36 */       Path path = dumpPath.resolveSibling("jfr-report-" + StringUtils.substringBefore(dumpPath.getFileName().toString(), ".jfr") + ".json");
/* 37 */       Files.writeString(path, jfrProfile.toJson(), new OpenOption[] { StandardOpenOption.CREATE });
/* 38 */       log(() -> "Dumped recording summary to " + String.valueOf(path));
/* 39 */     } catch (Throwable throwable) {
/* 40 */       warn(() -> "Failed to output JFR report", throwable);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   private static void log(Supplier<String> logSupplier) {
/* 46 */     if (LogUtils.isLoggerActive()) {
/* 47 */       LOGGER.info(logSupplier.get());
/*    */     } else {
/* 49 */       Bootstrap.println(logSupplier.get());
/*    */     } 
/*    */   }
/*    */   
/*    */   private static void warn(Supplier<String> logSupplier, Throwable throwable) {
/* 54 */     if (LogUtils.isLoggerActive()) {
/* 55 */       LOGGER.warn(logSupplier.get(), throwable);
/*    */     } else {
/* 57 */       Bootstrap.println(logSupplier.get());
/* 58 */       throwable.printStackTrace(Bootstrap.SYSOUT);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiling\jfr\JfrListener.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */