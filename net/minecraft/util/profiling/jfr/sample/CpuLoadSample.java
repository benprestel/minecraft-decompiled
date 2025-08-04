/*   */ package net.minecraft.util.profiling.jfr.sample;
/*   */ 
/*   */ import jdk.jfr.consumer.RecordedEvent;
/*   */ 
/*   */ public final class CpuLoadSample extends Record {
/*   */   public static CpuLoadSample fromEvent(RecordedEvent event) {
/* 7 */     return new CpuLoadSample(event.getFloat("jvmSystem"), event.getFloat("jvmUser"), event.getFloat("machineTotal"));
/*   */   }
/*   */   
/*   */   private final double jvm;
/*   */   private final double userJvm;
/*   */   private final double system;
/*   */   
/*   */   public CpuLoadSample(double d, double e, double f) {
/*   */     this.jvm = d;
/*   */     this.userJvm = e;
/*   */     this.system = f;
/*   */   }
/*   */   
/*   */   public final String toString() {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/profiling/jfr/sample/CpuLoadSample;)Ljava/lang/String;
/*   */     //   6: areturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/CpuLoadSample;
/*   */   }
/*   */   
/*   */   public final int hashCode() {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/profiling/jfr/sample/CpuLoadSample;)I
/*   */     //   6: ireturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/CpuLoadSample;
/*   */   }
/*   */   
/*   */   public final boolean equals(Object o) {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: aload_1
/*   */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/profiling/jfr/sample/CpuLoadSample;Ljava/lang/Object;)Z
/*   */     //   7: ireturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	8	0	this	Lnet/minecraft/util/profiling/jfr/sample/CpuLoadSample;
/*   */     //   0	8	1	o	Ljava/lang/Object;
/*   */   }
/*   */   
/*   */   public double jvm() {
/*   */     return this.jvm;
/*   */   }
/*   */   
/*   */   public double userJvm() {
/*   */     return this.userJvm;
/*   */   }
/*   */   
/*   */   public double system() {
/*   */     return this.system;
/*   */   }
/*   */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiling\jfr\sample\CpuLoadSample.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */