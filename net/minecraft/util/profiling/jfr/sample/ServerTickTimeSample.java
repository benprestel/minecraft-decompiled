/*   */ package net.minecraft.util.profiling.jfr.sample;
/*   */ 
/*   */ import java.time.Duration;
/*   */ import java.time.Instant;
/*   */ import jdk.jfr.consumer.RecordedEvent;
/*   */ 
/*   */ public final class ServerTickTimeSample extends Record {
/*   */   public static ServerTickTimeSample fromEvent(RecordedEvent event) {
/* 9 */     return new ServerTickTimeSample(event.getStartTime(), event.getDuration("averageTickDuration"));
/*   */   }
/*   */   
/*   */   private final Instant time;
/*   */   private final Duration averageTickMs;
/*   */   
/*   */   public ServerTickTimeSample(Instant instant, Duration duration) {
/*   */     this.time = instant;
/*   */     this.averageTickMs = duration;
/*   */   }
/*   */   
/*   */   public final String toString() {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/profiling/jfr/sample/ServerTickTimeSample;)Ljava/lang/String;
/*   */     //   6: areturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/ServerTickTimeSample;
/*   */   }
/*   */   
/*   */   public final int hashCode() {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/profiling/jfr/sample/ServerTickTimeSample;)I
/*   */     //   6: ireturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/ServerTickTimeSample;
/*   */   }
/*   */   
/*   */   public final boolean equals(Object o) {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: aload_1
/*   */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/profiling/jfr/sample/ServerTickTimeSample;Ljava/lang/Object;)Z
/*   */     //   7: ireturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	8	0	this	Lnet/minecraft/util/profiling/jfr/sample/ServerTickTimeSample;
/*   */     //   0	8	1	o	Ljava/lang/Object;
/*   */   }
/*   */   
/*   */   public Instant time() {
/*   */     return this.time;
/*   */   }
/*   */   
/*   */   public Duration averageTickMs() {
/*   */     return this.averageTickMs;
/*   */   }
/*   */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiling\jfr\sample\ServerTickTimeSample.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */