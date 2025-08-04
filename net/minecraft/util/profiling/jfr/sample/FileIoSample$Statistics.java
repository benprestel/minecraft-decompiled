/*    */ package net.minecraft.util.profiling.jfr.sample;
/*    */ 
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import java.time.Duration;
/*    */ import java.util.List;
/*    */ 
/*    */ public final class Statistics extends Record {
/*    */   private final long totalBytes;
/*    */   private final double bytesPerSecond;
/*    */   private final long count;
/*    */   private final double countPerSecond;
/*    */   private final Duration totalDuration;
/*    */   private final List<Pair<String, Long>> topContributors;
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/profiling/jfr/sample/FileIoSample$Statistics;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #28	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/FileIoSample$Statistics;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/profiling/jfr/sample/FileIoSample$Statistics;)I
/*    */     //   6: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #28	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/FileIoSample$Statistics;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/profiling/jfr/sample/FileIoSample$Statistics;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Line number table:
/*    */     //   Java source line number -> byte code offset
/*    */     //   #28	-> 0
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/util/profiling/jfr/sample/FileIoSample$Statistics;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Statistics(long l, double d, long m, double e, Duration duration, List<Pair<String, Long>> list) {
/* 28 */     this.totalBytes = l; this.bytesPerSecond = d; this.count = m; this.countPerSecond = e; this.totalDuration = duration; this.topContributors = list; } public long totalBytes() { return this.totalBytes; } public double bytesPerSecond() { return this.bytesPerSecond; } public long count() { return this.count; } public double countPerSecond() { return this.countPerSecond; } public Duration totalDuration() { return this.totalDuration; } public List<Pair<String, Long>> topContributors() { return this.topContributors; }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiling\jfr\sample\FileIoSample$Statistics.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */