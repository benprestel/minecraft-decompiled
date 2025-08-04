/*    */ package net.minecraft.util.profiling.jfr.sample;
/*    */ 
/*    */ import java.time.Duration;
/*    */ import java.time.Instant;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.TreeMap;
/*    */ import jdk.jfr.consumer.RecordedEvent;
/*    */ import jdk.jfr.consumer.RecordedThread;
/*    */ 
/*    */ public final class ThreadAllocationStatisticsSample extends Record {
/*    */   private final Instant time;
/*    */   private final String threadName;
/*    */   private final long allocated;
/*    */   private static final String UNKNOWN = "unknown";
/*    */   
/* 17 */   public static ThreadAllocationStatisticsSample fromEvent(RecordedEvent event) { RecordedThread recordedThread = event.getThread("thread");
/* 18 */     String string = (recordedThread == null) ? "unknown" : (String)MoreObjects.firstNonNull(recordedThread.getJavaName(), "unknown");
/* 19 */     return new ThreadAllocationStatisticsSample(event.getStartTime(), string, event.getLong("allocated")); } public ThreadAllocationStatisticsSample(Instant instant, String string, long l) { this.time = instant; this.threadName = string; this.allocated = l; }
/*    */   public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/profiling/jfr/sample/ThreadAllocationStatisticsSample;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/ThreadAllocationStatisticsSample; }
/*    */   public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/profiling/jfr/sample/ThreadAllocationStatisticsSample;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/ThreadAllocationStatisticsSample; }
/*    */   public final boolean equals(Object o) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/profiling/jfr/sample/ThreadAllocationStatisticsSample;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/util/profiling/jfr/sample/ThreadAllocationStatisticsSample;
/*    */     //   0	8	1	o	Ljava/lang/Object; }
/* 23 */   public static AllocationMap toAllocationMap(List<ThreadAllocationStatisticsSample> samples) { Map<String, Double> map = new TreeMap<>();
/*    */     
/* 25 */     Map<String, List<ThreadAllocationStatisticsSample>> map2 = (Map<String, List<ThreadAllocationStatisticsSample>>)samples.stream().collect(Collectors.groupingBy(sample -> sample.threadName));
/* 26 */     map2.forEach((threadName, groupedSamples) -> {
/*    */           if (groupedSamples.size() < 2)
/*    */             return; 
/*    */           ThreadAllocationStatisticsSample threadAllocationStatisticsSample = groupedSamples.get(0);
/*    */           ThreadAllocationStatisticsSample threadAllocationStatisticsSample2 = groupedSamples.get(groupedSamples.size() - 1);
/*    */           long l = Duration.between(threadAllocationStatisticsSample.time, threadAllocationStatisticsSample2.time).getSeconds();
/*    */           long m = threadAllocationStatisticsSample2.allocated - threadAllocationStatisticsSample.allocated;
/*    */           map.put(threadName, Double.valueOf(m / l));
/*    */         });
/* 35 */     return new AllocationMap(map); } public Instant time() { return this.time; } public String threadName() { return this.threadName; } public long allocated() { return this.allocated; } public static final class AllocationMap extends Record { public AllocationMap(Map<String, Double> map) { this.allocations = map; } private final Map<String, Double> allocations; public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/profiling/jfr/sample/ThreadAllocationStatisticsSample$AllocationMap;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #35	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/ThreadAllocationStatisticsSample$AllocationMap; } public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/profiling/jfr/sample/ThreadAllocationStatisticsSample$AllocationMap;)I
/*    */       //   6: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #35	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/ThreadAllocationStatisticsSample$AllocationMap; } public final boolean equals(Object o) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/profiling/jfr/sample/ThreadAllocationStatisticsSample$AllocationMap;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #35	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/util/profiling/jfr/sample/ThreadAllocationStatisticsSample$AllocationMap;
/* 35 */       //   0	8	1	o	Ljava/lang/Object; } public Map<String, Double> allocations() { return this.allocations; }
/*    */      }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiling\jfr\sample\ThreadAllocationStatisticsSample.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */