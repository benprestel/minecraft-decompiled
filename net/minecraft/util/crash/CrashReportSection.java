/*     */ package net.minecraft.util.crash;
/*     */ import com.google.common.collect.Lists;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Objects;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ChunkSectionPos;
/*     */ import net.minecraft.world.HeightLimitView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class CrashReportSection {
/*     */   private final String title;
/*     */   private final List<Element> elements;
/*     */   private StackTraceElement[] stackTrace;
/*     */   
/*     */   public CrashReportSection(String title) {
/*  18 */     this.elements = Lists.newArrayList(); this.stackTrace = new StackTraceElement[0]; this.title = title;
/*     */   }
/*     */   
/*     */   public static String createPositionString(HeightLimitView world, double x, double y, double z) {
/*  22 */     return String.format(Locale.ROOT, "%.2f,%.2f,%.2f - %s", new Object[] { Double.valueOf(x), Double.valueOf(y), Double.valueOf(z), createPositionString(world, BlockPos.ofFloored(x, y, z)) });
/*     */   }
/*     */   
/*     */   public static String createPositionString(HeightLimitView world, BlockPos pos) {
/*  26 */     return createPositionString(world, pos.getX(), pos.getY(), pos.getZ());
/*     */   }
/*     */   
/*     */   public static String createPositionString(HeightLimitView world, int x, int y, int z) {
/*  30 */     StringBuilder stringBuilder = new StringBuilder();
/*     */     
/*     */     try {
/*  33 */       stringBuilder.append(String.format(Locale.ROOT, "World: (%d,%d,%d)", new Object[] { Integer.valueOf(x), Integer.valueOf(y), Integer.valueOf(z) }));
/*  34 */     } catch (Throwable throwable) {
/*  35 */       stringBuilder.append("(Error finding world loc)");
/*     */     } 
/*     */     
/*  38 */     stringBuilder.append(", ");
/*     */     
/*     */     try {
/*  41 */       int i = ChunkSectionPos.getSectionCoord(x);
/*  42 */       int j = ChunkSectionPos.getSectionCoord(y);
/*  43 */       int k = ChunkSectionPos.getSectionCoord(z);
/*  44 */       int l = x & 0xF;
/*  45 */       int m = y & 0xF;
/*  46 */       int n = z & 0xF;
/*  47 */       int o = ChunkSectionPos.getBlockCoord(i);
/*  48 */       int p = world.getBottomY();
/*  49 */       int q = ChunkSectionPos.getBlockCoord(k);
/*  50 */       int r = ChunkSectionPos.getBlockCoord(i + 1) - 1;
/*  51 */       int s = world.getTopYInclusive();
/*  52 */       int t = ChunkSectionPos.getBlockCoord(k + 1) - 1;
/*  53 */       stringBuilder.append(String.format(Locale.ROOT, "Section: (at %d,%d,%d in %d,%d,%d; chunk contains blocks %d,%d,%d to %d,%d,%d)", new Object[] { Integer.valueOf(l), Integer.valueOf(m), Integer.valueOf(n), Integer.valueOf(i), Integer.valueOf(j), Integer.valueOf(k), Integer.valueOf(o), Integer.valueOf(p), Integer.valueOf(q), Integer.valueOf(r), Integer.valueOf(s), Integer.valueOf(t) }));
/*     */     
/*     */     }
/*  56 */     catch (Throwable throwable) {
/*  57 */       stringBuilder.append("(Error finding chunk loc)");
/*     */     } 
/*     */     
/*  60 */     stringBuilder.append(", ");
/*     */     
/*     */     try {
/*  63 */       int i = x >> 9;
/*  64 */       int j = z >> 9;
/*  65 */       int k = i << 5;
/*  66 */       int l = j << 5;
/*  67 */       int m = (i + 1 << 5) - 1;
/*  68 */       int n = (j + 1 << 5) - 1;
/*  69 */       int o = i << 9;
/*  70 */       int p = world.getBottomY();
/*  71 */       int q = j << 9;
/*  72 */       int r = (i + 1 << 9) - 1;
/*  73 */       int s = world.getTopYInclusive();
/*  74 */       int t = (j + 1 << 9) - 1;
/*  75 */       stringBuilder.append(String.format(Locale.ROOT, "Region: (%d,%d; contains chunks %d,%d to %d,%d, blocks %d,%d,%d to %d,%d,%d)", new Object[] { Integer.valueOf(i), Integer.valueOf(j), Integer.valueOf(k), Integer.valueOf(l), Integer.valueOf(m), Integer.valueOf(n), Integer.valueOf(o), Integer.valueOf(p), Integer.valueOf(q), Integer.valueOf(r), Integer.valueOf(s), Integer.valueOf(t) }));
/*     */     
/*     */     }
/*  78 */     catch (Throwable throwable) {
/*  79 */       stringBuilder.append("(Error finding world loc)");
/*     */     } 
/*     */     
/*  82 */     return stringBuilder.toString();
/*     */   }
/*     */   
/*     */   public CrashReportSection add(String name, CrashCallable<String> callable) {
/*     */     try {
/*  87 */       add(name, callable.call());
/*  88 */     } catch (Throwable throwable) {
/*  89 */       add(name, throwable);
/*     */     } 
/*     */     
/*  92 */     return this;
/*     */   }
/*     */   
/*     */   public CrashReportSection add(String name, Object detail) {
/*  96 */     this.elements.add(new Element(name, detail));
/*  97 */     return this;
/*     */   }
/*     */   
/*     */   public void add(String name, Throwable throwable) {
/* 101 */     add(name, throwable);
/*     */   }
/*     */   
/*     */   public int initStackTrace(int ignoredCallCount) {
/* 105 */     StackTraceElement[] stackTraceElements = Thread.currentThread().getStackTrace();
/* 106 */     if (stackTraceElements.length <= 0) {
/* 107 */       return 0;
/*     */     }
/* 109 */     this.stackTrace = new StackTraceElement[stackTraceElements.length - 3 - ignoredCallCount];
/* 110 */     System.arraycopy(stackTraceElements, 3 + ignoredCallCount, this.stackTrace, 0, this.stackTrace.length);
/* 111 */     return this.stackTrace.length;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean shouldGenerateStackTrace(StackTraceElement prev, StackTraceElement next) {
/* 116 */     if (this.stackTrace.length == 0 || prev == null)
/*     */     {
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
/* 134 */       return false; }  StackTraceElement stackTraceElement = this.stackTrace[0]; if (stackTraceElement.isNativeMethod() != prev.isNativeMethod() || !stackTraceElement.getClassName().equals(prev.getClassName()) || !stackTraceElement.getFileName().equals(prev.getFileName()) || !stackTraceElement.getMethodName().equals(prev.getMethodName()))
/*     */       return false;  if (((next != null) ? true : false) != ((this.stackTrace.length > 1) ? true : false))
/*     */       return false;  if (next != null && !this.stackTrace[1].equals(next))
/*     */       return false; 
/*     */     this.stackTrace[0] = prev;
/* 139 */     return true; } public void trimStackTraceEnd(int callCount) { StackTraceElement[] stackTraceElements = new StackTraceElement[this.stackTrace.length - callCount];
/* 140 */     System.arraycopy(this.stackTrace, 0, stackTraceElements, 0, stackTraceElements.length);
/* 141 */     this.stackTrace = stackTraceElements; }
/*     */ 
/*     */   
/*     */   public void addStackTrace(StringBuilder crashReportBuilder) {
/* 145 */     crashReportBuilder.append("-- ").append(this.title).append(" --\n");
/* 146 */     crashReportBuilder.append("Details:");
/*     */     
/* 148 */     for (Element element : this.elements) {
/* 149 */       crashReportBuilder.append("\n\t");
/* 150 */       crashReportBuilder.append(element.getName());
/* 151 */       crashReportBuilder.append(": ");
/* 152 */       crashReportBuilder.append(element.getDetail());
/*     */     } 
/*     */     
/* 155 */     if (this.stackTrace != null && this.stackTrace.length > 0) {
/* 156 */       crashReportBuilder.append("\nStacktrace:");
/*     */       
/* 158 */       for (StackTraceElement stackTraceElement : this.stackTrace) {
/* 159 */         crashReportBuilder.append("\n\tat ");
/* 160 */         crashReportBuilder.append(stackTraceElement);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public StackTraceElement[] getStackTrace() {
/* 166 */     return this.stackTrace;
/*     */   }
/*     */   
/*     */   public static void addBlockInfo(CrashReportSection element, HeightLimitView world, BlockPos pos, BlockState state) {
/* 170 */     Objects.requireNonNull(state); element.add("Block", state::toString);
/* 171 */     addBlockLocation(element, world, pos);
/*     */   }
/*     */   
/*     */   public static CrashReportSection addBlockLocation(CrashReportSection element, HeightLimitView world, BlockPos pos) {
/* 175 */     return element.add("Block location", () -> createPositionString(heightLimitView, blockPos));
/*     */   }
/*     */   
/*     */   private static class Element {
/*     */     private final String name;
/*     */     private final String detail;
/*     */     
/*     */     public Element(String name, @Nullable Object detail) {
/* 183 */       this.name = name;
/* 184 */       if (detail == null)
/* 185 */       { this.detail = "~~NULL~~"; }
/* 186 */       else if (detail instanceof Throwable) { Throwable throwable = (Throwable)detail;
/* 187 */         this.detail = "~~ERROR~~ " + throwable.getClass().getSimpleName() + ": " + throwable.getMessage(); }
/*     */       else
/* 189 */       { this.detail = detail.toString(); }
/*     */     
/*     */     }
/*     */     
/*     */     public String getName() {
/* 194 */       return this.name;
/*     */     }
/*     */     
/*     */     public String getDetail() {
/* 198 */       return this.detail;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\crash\CrashReportSection.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */