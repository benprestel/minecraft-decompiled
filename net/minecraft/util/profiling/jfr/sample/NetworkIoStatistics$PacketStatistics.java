/*    */ package net.minecraft.util.profiling.jfr.sample;
/*    */ 
/*    */ import java.util.Comparator;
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
/*    */ public final class PacketStatistics
/*    */   extends Record
/*    */ {
/*    */   final long totalCount;
/*    */   final long totalSize;
/*    */   static final Comparator<PacketStatistics> COMPARATOR = Comparator.comparing(PacketStatistics::totalSize).thenComparing(PacketStatistics::totalCount).reversed();
/*    */   
/*    */   public PacketStatistics(long l, long m) {
/*    */     this.totalCount = l;
/*    */     this.totalSize = m;
/*    */   }
/*    */   
/*    */   PacketStatistics add(PacketStatistics statistics) {
/* 50 */     return new PacketStatistics(this.totalCount + statistics.totalCount, this.totalSize + statistics.totalSize);
/*    */   }
/*    */   
/*    */   public float getAverageSize() {
/* 54 */     return (float)this.totalSize / (float)this.totalCount;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/profiling/jfr/sample/NetworkIoStatistics$PacketStatistics;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/NetworkIoStatistics$PacketStatistics;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/profiling/jfr/sample/NetworkIoStatistics$PacketStatistics;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/NetworkIoStatistics$PacketStatistics;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/profiling/jfr/sample/NetworkIoStatistics$PacketStatistics;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/util/profiling/jfr/sample/NetworkIoStatistics$PacketStatistics;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public long totalCount() {
/*    */     return this.totalCount;
/*    */   }
/*    */   
/*    */   public long totalSize() {
/*    */     return this.totalSize;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiling\jfr\sample\NetworkIoStatistics$PacketStatistics.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */