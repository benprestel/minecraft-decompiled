/*    */ package net.minecraft.util.profiling.jfr.sample;
/*    */ 
/*    */ import java.time.Duration;
/*    */ import java.util.Comparator;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import net.minecraft.util.math.Quantiles;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public final class LongRunningSampleStatistics<T extends LongRunningSample> extends Record {
/*    */   private final T fastestSample;
/*    */   
/*    */   public static <T extends LongRunningSample> LongRunningSampleStatistics<T> fromSamples(List<T> samples) {
/* 14 */     if (samples.isEmpty()) {
/* 15 */       throw new IllegalArgumentException("No values");
/*    */     }
/* 17 */     List<T> list = samples.stream().sorted(Comparator.comparing(LongRunningSample::duration)).toList();
/* 18 */     Duration duration = list.stream().map(LongRunningSample::duration).reduce(Duration::plus).orElse(Duration.ZERO);
/* 19 */     LongRunningSample longRunningSample1 = (LongRunningSample)list.get(0);
/* 20 */     LongRunningSample longRunningSample2 = (LongRunningSample)list.get(list.size() - 1);
/* 21 */     LongRunningSample longRunningSample3 = (list.size() > 1) ? (LongRunningSample)list.get(list.size() - 2) : null;
/* 22 */     int i = list.size();
/* 23 */     Map<Integer, Double> map = Quantiles.create(list.stream().mapToLong(sample -> sample.duration().toNanos()).toArray());
/* 24 */     return new LongRunningSampleStatistics<>((T)longRunningSample1, (T)longRunningSample2, (T)longRunningSample3, i, map, duration);
/*    */   }
/*    */   
/*    */   private final T slowestSample;
/*    */   @Nullable
/*    */   private final T secondSlowestSample;
/*    */   private final int count;
/*    */   private final Map<Integer, Double> quantiles;
/*    */   private final Duration totalDuration;
/*    */   
/*    */   public LongRunningSampleStatistics(T longRunningSample, T longRunningSample2, @Nullable T longRunningSample3, int i, Map<Integer, Double> map, Duration duration) {
/*    */     this.fastestSample = longRunningSample;
/*    */     this.slowestSample = longRunningSample2;
/*    */     this.secondSlowestSample = longRunningSample3;
/*    */     this.count = i;
/*    */     this.quantiles = map;
/*    */     this.totalDuration = duration;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/profiling/jfr/sample/LongRunningSampleStatistics;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/LongRunningSampleStatistics;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/LongRunningSampleStatistics<TT;>;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/profiling/jfr/sample/LongRunningSampleStatistics;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/LongRunningSampleStatistics;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/LongRunningSampleStatistics<TT;>;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/profiling/jfr/sample/LongRunningSampleStatistics;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/util/profiling/jfr/sample/LongRunningSampleStatistics;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/util/profiling/jfr/sample/LongRunningSampleStatistics<TT;>;
/*    */   }
/*    */   
/*    */   public T fastestSample() {
/*    */     return this.fastestSample;
/*    */   }
/*    */   
/*    */   public T slowestSample() {
/*    */     return this.slowestSample;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public T secondSlowestSample() {
/*    */     return this.secondSlowestSample;
/*    */   }
/*    */   
/*    */   public int count() {
/*    */     return this.count;
/*    */   }
/*    */   
/*    */   public Map<Integer, Double> quantiles() {
/*    */     return this.quantiles;
/*    */   }
/*    */   
/*    */   public Duration totalDuration() {
/*    */     return this.totalDuration;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiling\jfr\sample\LongRunningSampleStatistics.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */