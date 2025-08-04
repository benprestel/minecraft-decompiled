/*    */ package net.minecraft.util.profiling.jfr.sample;public final class GcHeapSummarySample extends Record { private final Instant time;
/*    */   private final long heapUsed;
/*    */   private final SummaryType summaryType;
/*    */   
/*    */   public GcHeapSummarySample(Instant instant, long l, SummaryType summaryType) {
/*    */     this.time = instant;
/*    */     this.heapUsed = l;
/*    */     this.summaryType = summaryType;
/*    */   }
/*    */   
/*    */   public static GcHeapSummarySample fromEvent(RecordedEvent event) {
/* 12 */     return new GcHeapSummarySample(event.getStartTime(), event
/*    */         
/* 14 */         .getLong("heapUsed"), 
/* 15 */         event.getString("when").equalsIgnoreCase("before gc") ? SummaryType.BEFORE_GC : SummaryType.AFTER_GC);
/*    */   }
/*    */ 
/*    */   
/*    */   public static Statistics toStatistics(Duration duration, List<GcHeapSummarySample> samples, Duration gcDuration, int count) {
/* 20 */     return new Statistics(duration, gcDuration, count, getAllocatedBytesPerSecond(samples)); }
/*    */   public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/profiling/jfr/sample/GcHeapSummarySample;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/GcHeapSummarySample; }
/*    */   public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/profiling/jfr/sample/GcHeapSummarySample;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/GcHeapSummarySample; }
/*    */   public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/profiling/jfr/sample/GcHeapSummarySample;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/util/profiling/jfr/sample/GcHeapSummarySample;
/*    */     //   0	8	1	o	Ljava/lang/Object; }
/* 24 */   private static double getAllocatedBytesPerSecond(List<GcHeapSummarySample> samples) { long l = 0L;
/*    */     
/* 26 */     Map<SummaryType, List<GcHeapSummarySample>> map = (Map<SummaryType, List<GcHeapSummarySample>>)samples.stream().collect(Collectors.groupingBy(gcHeapSummarySample -> gcHeapSummarySample.summaryType));
/* 27 */     List<GcHeapSummarySample> list = map.get(SummaryType.BEFORE_GC);
/* 28 */     List<GcHeapSummarySample> list2 = map.get(SummaryType.AFTER_GC);
/*    */     
/* 30 */     for (int i = 1; i < list.size(); i++) {
/* 31 */       GcHeapSummarySample gcHeapSummarySample = list.get(i);
/* 32 */       GcHeapSummarySample gcHeapSummarySample2 = list2.get(i - 1);
/* 33 */       l += gcHeapSummarySample.heapUsed - gcHeapSummarySample2.heapUsed;
/*    */     } 
/*    */     
/* 36 */     Duration duration = Duration.between(((GcHeapSummarySample)samples.get(1)).time, ((GcHeapSummarySample)samples.get(samples.size() - 1)).time);
/* 37 */     return l / duration.getSeconds(); } public Instant time() { return this.time; } public long heapUsed() {
/*    */     return this.heapUsed;
/*    */   } public SummaryType summaryType() {
/*    */     return this.summaryType;
/*    */   } enum SummaryType {
/* 42 */     BEFORE_GC, AFTER_GC; } public static final class Statistics extends Record { private final Duration duration; private final Duration gcDuration; private final int count; private final double allocatedBytesPerSecond; public Statistics(Duration duration, Duration duration2, int i, double d) { this.duration = duration; this.gcDuration = duration2; this.count = i; this.allocatedBytesPerSecond = d; } public float getGcDurationRatio() { return (float)this.gcDuration.toMillis() / (float)this.duration.toMillis(); }
/*    */ 
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/profiling/jfr/sample/GcHeapSummarySample$Statistics;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/GcHeapSummarySample$Statistics;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/profiling/jfr/sample/GcHeapSummarySample$Statistics;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/GcHeapSummarySample$Statistics;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object o) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/profiling/jfr/sample/GcHeapSummarySample$Statistics;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/util/profiling/jfr/sample/GcHeapSummarySample$Statistics;
/*    */       //   0	8	1	o	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public Duration duration() {
/*    */       return this.duration;
/*    */     }
/*    */     
/*    */     public Duration gcDuration() {
/*    */       return this.gcDuration;
/*    */     }
/*    */     
/*    */     public int count() {
/*    */       return this.count;
/*    */     }
/*    */     
/*    */     public double allocatedBytesPerSecond() {
/*    */       return this.allocatedBytesPerSecond;
/*    */     } }
/*    */    }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiling\jfr\sample\GcHeapSummarySample.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */