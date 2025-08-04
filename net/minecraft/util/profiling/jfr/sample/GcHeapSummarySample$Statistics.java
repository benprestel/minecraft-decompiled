/*    */ package net.minecraft.util.profiling.jfr.sample;
/*    */ 
/*    */ import java.time.Duration;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class Statistics
/*    */   extends Record
/*    */ {
/*    */   private final Duration duration;
/*    */   private final Duration gcDuration;
/*    */   private final int count;
/*    */   private final double allocatedBytesPerSecond;
/*    */   
/*    */   public Statistics(Duration duration, Duration duration2, int i, double d) {
/*    */     this.duration = duration;
/*    */     this.gcDuration = duration2;
/*    */     this.count = i;
/*    */     this.allocatedBytesPerSecond = d;
/*    */   }
/*    */   
/*    */   public float getGcDurationRatio() {
/* 42 */     return (float)this.gcDuration.toMillis() / (float)this.duration.toMillis();
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/profiling/jfr/sample/GcHeapSummarySample$Statistics;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/GcHeapSummarySample$Statistics;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/profiling/jfr/sample/GcHeapSummarySample$Statistics;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/GcHeapSummarySample$Statistics;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/profiling/jfr/sample/GcHeapSummarySample$Statistics;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/util/profiling/jfr/sample/GcHeapSummarySample$Statistics;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Duration duration() {
/*    */     return this.duration;
/*    */   }
/*    */   
/*    */   public Duration gcDuration() {
/*    */     return this.gcDuration;
/*    */   }
/*    */   
/*    */   public int count() {
/*    */     return this.count;
/*    */   }
/*    */   
/*    */   public double allocatedBytesPerSecond() {
/*    */     return this.allocatedBytesPerSecond;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiling\jfr\sample\GcHeapSummarySample$Statistics.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */