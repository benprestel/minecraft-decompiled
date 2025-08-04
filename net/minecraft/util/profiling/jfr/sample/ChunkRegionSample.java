/*   */ package net.minecraft.util.profiling.jfr.sample;
/*   */ 
/*   */ import jdk.jfr.consumer.RecordedEvent;
/*   */ 
/*   */ public final class ChunkRegionSample extends Record {
/*   */   public static ChunkRegionSample fromEvent(RecordedEvent event) {
/* 7 */     return new ChunkRegionSample(event.getString("level"), event.getString("dimension"), event.getInt("chunkPosX"), event.getInt("chunkPosZ"));
/*   */   }
/*   */   
/*   */   private final String level;
/*   */   private final String dimension;
/*   */   private final int x;
/*   */   private final int z;
/*   */   
/*   */   public ChunkRegionSample(String string, String string2, int i, int j) {
/*   */     this.level = string;
/*   */     this.dimension = string2;
/*   */     this.x = i;
/*   */     this.z = j;
/*   */   }
/*   */   
/*   */   public final String toString() {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/profiling/jfr/sample/ChunkRegionSample;)Ljava/lang/String;
/*   */     //   6: areturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/ChunkRegionSample;
/*   */   }
/*   */   
/*   */   public final int hashCode() {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/profiling/jfr/sample/ChunkRegionSample;)I
/*   */     //   6: ireturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/ChunkRegionSample;
/*   */   }
/*   */   
/*   */   public final boolean equals(Object object) {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: aload_1
/*   */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/profiling/jfr/sample/ChunkRegionSample;Ljava/lang/Object;)Z
/*   */     //   7: ireturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	8	0	this	Lnet/minecraft/util/profiling/jfr/sample/ChunkRegionSample;
/*   */     //   0	8	1	object	Ljava/lang/Object;
/*   */   }
/*   */   
/*   */   public String level() {
/*   */     return this.level;
/*   */   }
/*   */   
/*   */   public String dimension() {
/*   */     return this.dimension;
/*   */   }
/*   */   
/*   */   public int x() {
/*   */     return this.x;
/*   */   }
/*   */   
/*   */   public int z() {
/*   */     return this.z;
/*   */   }
/*   */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiling\jfr\sample\ChunkRegionSample.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */