/*    */ package net.minecraft.util.profiling.jfr.sample;
/*    */ 
/*    */ import java.time.Duration;
/*    */ import jdk.jfr.consumer.RecordedEvent;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.util.math.ColumnPos;
/*    */ import net.minecraft.world.chunk.ChunkStatus;
/*    */ 
/*    */ public final class ChunkGenerationSample
/*    */   extends Record implements LongRunningSample {
/*    */   public static ChunkGenerationSample fromEvent(RecordedEvent event) {
/* 12 */     return new ChunkGenerationSample(event.getDuration(), new ChunkPos(event
/*    */           
/* 14 */           .getInt("chunkPosX"), event.getInt("chunkPosX")), new ColumnPos(event
/* 15 */           .getInt("worldPosX"), event.getInt("worldPosZ")), 
/* 16 */         ChunkStatus.byId(event.getString("status")), event
/* 17 */         .getString("level"));
/*    */   }
/*    */   
/*    */   private final Duration duration;
/*    */   private final ChunkPos chunkPos;
/*    */   private final ColumnPos centerPos;
/*    */   private final ChunkStatus chunkStatus;
/*    */   private final String worldKey;
/*    */   
/*    */   public ChunkGenerationSample(Duration duration, ChunkPos chunkPos, ColumnPos columnPos, ChunkStatus chunkStatus, String string) {
/*    */     this.duration = duration;
/*    */     this.chunkPos = chunkPos;
/*    */     this.centerPos = columnPos;
/*    */     this.chunkStatus = chunkStatus;
/*    */     this.worldKey = string;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/profiling/jfr/sample/ChunkGenerationSample;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/ChunkGenerationSample;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/profiling/jfr/sample/ChunkGenerationSample;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/ChunkGenerationSample;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object o) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/profiling/jfr/sample/ChunkGenerationSample;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/util/profiling/jfr/sample/ChunkGenerationSample;
/*    */     //   0	8	1	o	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Duration duration() {
/*    */     return this.duration;
/*    */   }
/*    */   
/*    */   public ChunkPos chunkPos() {
/*    */     return this.chunkPos;
/*    */   }
/*    */   
/*    */   public ColumnPos centerPos() {
/*    */     return this.centerPos;
/*    */   }
/*    */   
/*    */   public ChunkStatus chunkStatus() {
/*    */     return this.chunkStatus;
/*    */   }
/*    */   
/*    */   public String worldKey() {
/*    */     return this.worldKey;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiling\jfr\sample\ChunkGenerationSample.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */