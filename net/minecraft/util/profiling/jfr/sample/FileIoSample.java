/*    */ package net.minecraft.util.profiling.jfr.sample;
/*    */ public final class FileIoSample extends Record { private final Duration duration; @Nullable
/*    */   private final String path; private final long bytes; public FileIoSample(Duration duration, @Nullable String string, long l) {
/*    */     this.duration = duration;
/*    */     this.path = string;
/*    */     this.bytes = l;
/*    */   } public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/profiling/jfr/sample/FileIoSample;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/FileIoSample;
/*    */   } public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/profiling/jfr/sample/FileIoSample;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/FileIoSample;
/*    */   } public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/profiling/jfr/sample/FileIoSample;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/util/profiling/jfr/sample/FileIoSample;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/* 13 */   } public static Statistics toStatistics(Duration duration, List<FileIoSample> samples) { long l = samples.stream().mapToLong(sample -> sample.bytes).sum();
/* 14 */     return new Statistics(l, l / duration
/*    */         
/* 16 */         .getSeconds(), samples
/* 17 */         .size(), samples
/* 18 */         .size() / duration.getSeconds(), samples
/* 19 */         .stream().map(FileIoSample::duration).reduce(Duration.ZERO, Duration::plus), ((Map)samples
/*    */ 
/*    */         
/* 22 */         .stream().filter(sample -> (sample.path != null)).collect(Collectors.groupingBy(sample -> sample.path, Collectors.summingLong(sample -> sample.bytes))))
/* 23 */         .entrySet().stream()
/*    */         
/* 25 */         .sorted(Map.Entry.comparingByValue().reversed())
/* 26 */         .map(entry -> Pair.of(entry.getKey(), entry.getValue()))
/* 27 */         .limit(10L)
/* 28 */         .toList()); } public Duration duration() { return this.duration; } @Nullable public String path() { return this.path; } public long bytes() { return this.bytes; } public static final class Statistics extends Record { private final long totalBytes; private final double bytesPerSecond; private final long count; private final double countPerSecond; private final Duration totalDuration; private final List<Pair<String, Long>> topContributors; public Statistics(long l, double d, long m, double e, Duration duration, List<Pair<String, Long>> list) { this.totalBytes = l; this.bytesPerSecond = d; this.count = m; this.countPerSecond = e; this.totalDuration = duration; this.topContributors = list; } public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/util/profiling/jfr/sample/FileIoSample$Statistics;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #28	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/FileIoSample$Statistics; } public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/profiling/jfr/sample/FileIoSample$Statistics;)I
/*    */       //   6: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #28	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/FileIoSample$Statistics; } public final boolean equals(Object o) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/util/profiling/jfr/sample/FileIoSample$Statistics;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #28	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/util/profiling/jfr/sample/FileIoSample$Statistics;
/* 28 */       //   0	8	1	o	Ljava/lang/Object; } public long totalBytes() { return this.totalBytes; } public double bytesPerSecond() { return this.bytesPerSecond; } public long count() { return this.count; } public double countPerSecond() { return this.countPerSecond; } public Duration totalDuration() { return this.totalDuration; } public List<Pair<String, Long>> topContributors() { return this.topContributors; }
/*    */      }
/*    */    }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiling\jfr\sample\FileIoSample.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */