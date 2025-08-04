/*     */ package net.minecraft.util.crash;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.PrintWriter;
/*     */ import java.io.StringWriter;
/*     */ import java.io.Writer;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.time.ZonedDateTime;
/*     */ import java.time.format.DateTimeFormatter;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import net.minecraft.util.SystemDetails;
/*     */ import net.minecraft.util.path.PathUtil;
/*     */ import org.apache.commons.io.IOUtils;
/*     */ import org.apache.commons.lang3.ArrayUtils;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class CrashReport
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss", Locale.ROOT);
/*     */   private final String message;
/*     */   private final Throwable cause;
/*     */   private final List<CrashReportSection> otherSections;
/*     */   @Nullable
/*     */   private Path file;
/*     */   private boolean hasStackTrace;
/*     */   private StackTraceElement[] stackTrace;
/*     */   private final SystemDetails systemDetailsSection;
/*     */   
/*     */   public CrashReport(String message, Throwable cause) {
/*  36 */     this.otherSections = Lists.newArrayList(); this.hasStackTrace = true; this.stackTrace = new StackTraceElement[0]; this.systemDetailsSection = new SystemDetails(); this.message = message;
/*  37 */     this.cause = cause;
/*     */   }
/*     */   
/*     */   public String getMessage() {
/*  41 */     return this.message;
/*     */   }
/*     */   
/*     */   public Throwable getCause() {
/*  45 */     return this.cause;
/*     */   }
/*     */   
/*     */   public String getStackTrace() {
/*  49 */     StringBuilder stringBuilder = new StringBuilder();
/*  50 */     addDetails(stringBuilder);
/*  51 */     return stringBuilder.toString();
/*     */   }
/*     */   
/*     */   public void addDetails(StringBuilder crashReportBuilder) {
/*  55 */     if ((this.stackTrace == null || this.stackTrace.length <= 0) && !this.otherSections.isEmpty()) {
/*  56 */       this.stackTrace = (StackTraceElement[])ArrayUtils.subarray((Object[])((CrashReportSection)this.otherSections.get(0)).getStackTrace(), 0, 1);
/*     */     }
/*     */     
/*  59 */     if (this.stackTrace != null && this.stackTrace.length > 0) {
/*  60 */       crashReportBuilder.append("-- Head --\n");
/*  61 */       crashReportBuilder.append("Thread: ").append(Thread.currentThread().getName()).append("\n");
/*  62 */       crashReportBuilder.append("Stacktrace:\n");
/*     */       
/*  64 */       for (StackTraceElement stackTraceElement : this.stackTrace) {
/*  65 */         crashReportBuilder.append("\t").append("at ").append(stackTraceElement);
/*  66 */         crashReportBuilder.append("\n");
/*     */       } 
/*     */       
/*  69 */       crashReportBuilder.append("\n");
/*     */     } 
/*     */     
/*  72 */     for (CrashReportSection crashReportSection : this.otherSections) {
/*  73 */       crashReportSection.addStackTrace(crashReportBuilder);
/*  74 */       crashReportBuilder.append("\n\n");
/*     */     } 
/*     */     
/*  77 */     this.systemDetailsSection.writeTo(crashReportBuilder);
/*     */   }
/*     */   
/*     */   public String getCauseAsString() {
/*  81 */     StringWriter stringWriter = null;
/*  82 */     PrintWriter printWriter = null;
/*  83 */     Throwable throwable = this.cause;
/*  84 */     if (throwable.getMessage() == null) {
/*  85 */       if (throwable instanceof NullPointerException) {
/*  86 */         throwable = new NullPointerException(this.message);
/*  87 */       } else if (throwable instanceof StackOverflowError) {
/*  88 */         throwable = new StackOverflowError(this.message);
/*  89 */       } else if (throwable instanceof OutOfMemoryError) {
/*  90 */         throwable = new OutOfMemoryError(this.message);
/*     */       } 
/*     */       
/*  93 */       throwable.setStackTrace(this.cause.getStackTrace());
/*     */     } 
/*     */ 
/*     */     
/*     */     try {
/*  98 */       stringWriter = new StringWriter();
/*  99 */       printWriter = new PrintWriter(stringWriter);
/* 100 */       throwable.printStackTrace(printWriter);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 107 */       return stringWriter.toString();
/*     */     } finally {
/*     */       IOUtils.closeQuietly(stringWriter);
/*     */       IOUtils.closeQuietly(printWriter);
/* 111 */     }  } public String asString(ReportType type, List<String> extraInfo) { StringBuilder stringBuilder = new StringBuilder();
/* 112 */     type.addHeaderAndNugget(stringBuilder, extraInfo);
/* 113 */     stringBuilder.append("Time: ");
/* 114 */     stringBuilder.append(DATE_TIME_FORMATTER.format(ZonedDateTime.now()));
/* 115 */     stringBuilder.append("\n");
/* 116 */     stringBuilder.append("Description: ");
/* 117 */     stringBuilder.append(this.message);
/* 118 */     stringBuilder.append("\n\n");
/* 119 */     stringBuilder.append(getCauseAsString());
/* 120 */     stringBuilder.append("\n\nA detailed walkthrough of the error, its code path and all known details is as follows:\n");
/*     */     
/* 122 */     for (int i = 0; i < 87; i++) {
/* 123 */       stringBuilder.append("-");
/*     */     }
/*     */     
/* 126 */     stringBuilder.append("\n\n");
/* 127 */     addDetails(stringBuilder);
/* 128 */     return stringBuilder.toString(); }
/*     */ 
/*     */   
/*     */   public String asString(ReportType type) {
/* 132 */     return asString(type, List.of());
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Path getFile() {
/* 137 */     return this.file;
/*     */   }
/*     */   
/*     */   public boolean writeToFile(Path path, ReportType type, List<String> extraInfo) {
/* 141 */     if (this.file != null) {
/* 142 */       return false;
/*     */     }
/*     */     try {
/* 145 */       if (path.getParent() != null) {
/* 146 */         PathUtil.createDirectories(path.getParent());
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 153 */       Writer writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8, new java.nio.file.OpenOption[0]);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       try { writer.write(asString(type, extraInfo));
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 165 */         if (writer != null) writer.close();  } catch (Throwable throwable) { if (writer != null)
/*     */           try { writer.close(); }
/*     */           catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */             throw throwable; }
/* 169 */        this.file = path;
/* 170 */       return true;
/* 171 */     } catch (Throwable throwable) {
/* 172 */       LOGGER.error("Could not save crash report to {}", path, throwable);
/* 173 */       return false;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean writeToFile(Path path, ReportType type) {
/* 179 */     return writeToFile(path, type, List.of());
/*     */   }
/*     */   
/*     */   public SystemDetails getSystemDetailsSection() {
/* 183 */     return this.systemDetailsSection;
/*     */   }
/*     */   
/*     */   public CrashReportSection addElement(String name) {
/* 187 */     return addElement(name, 1);
/*     */   }
/*     */   
/*     */   public CrashReportSection addElement(String name, int ignoredStackTraceCallCount) {
/* 191 */     CrashReportSection crashReportSection = new CrashReportSection(name);
/* 192 */     if (this.hasStackTrace) {
/* 193 */       int i = crashReportSection.initStackTrace(ignoredStackTraceCallCount);
/* 194 */       StackTraceElement[] stackTraceElements = this.cause.getStackTrace();
/* 195 */       StackTraceElement stackTraceElement = null;
/* 196 */       StackTraceElement stackTraceElement2 = null;
/* 197 */       int j = stackTraceElements.length - i;
/* 198 */       if (j < 0) {
/* 199 */         LOGGER.error("Negative index in crash report handler ({}/{})", Integer.valueOf(stackTraceElements.length), Integer.valueOf(i));
/*     */       }
/*     */       
/* 202 */       if (stackTraceElements != null && 0 <= j && j < stackTraceElements.length) {
/* 203 */         stackTraceElement = stackTraceElements[j];
/* 204 */         if (stackTraceElements.length + 1 - i < stackTraceElements.length) {
/* 205 */           stackTraceElement2 = stackTraceElements[stackTraceElements.length + 1 - i];
/*     */         }
/*     */       } 
/*     */       
/* 209 */       this.hasStackTrace = crashReportSection.shouldGenerateStackTrace(stackTraceElement, stackTraceElement2);
/* 210 */       if (stackTraceElements != null && stackTraceElements.length >= i && 0 <= j && j < stackTraceElements.length) {
/* 211 */         this.stackTrace = new StackTraceElement[j];
/* 212 */         System.arraycopy(stackTraceElements, 0, this.stackTrace, 0, this.stackTrace.length);
/*     */       } else {
/* 214 */         this.hasStackTrace = false;
/*     */       } 
/*     */     } 
/*     */     
/* 218 */     this.otherSections.add(crashReportSection);
/* 219 */     return crashReportSection;
/*     */   }
/*     */   public static CrashReport create(Throwable cause, String title) {
/*     */     CrashReport crashReport;
/* 223 */     while (cause instanceof java.util.concurrent.CompletionException && cause.getCause() != null) {
/* 224 */       cause = cause.getCause();
/*     */     }
/*     */ 
/*     */     
/* 228 */     if (cause instanceof CrashException) { CrashException crashException = (CrashException)cause;
/* 229 */       crashReport = crashException.getReport(); }
/*     */     else
/* 231 */     { crashReport = new CrashReport(title, cause); }
/*     */ 
/*     */     
/* 234 */     return crashReport;
/*     */   }
/*     */   
/*     */   public static void initCrashReport() {
/* 238 */     CrashMemoryReserve.reserveMemory();
/* 239 */     (new CrashReport("Don't panic!", new Throwable())).asString(ReportType.MINECRAFT_CRASH_REPORT);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\crash\CrashReport.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */