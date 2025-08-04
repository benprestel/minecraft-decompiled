/*    */ package net.minecraft.util.profiling.jfr.sample;
/*    */ 
/*    */ import java.time.Duration;
/*    */ import jdk.jfr.consumer.RecordedEvent;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ 
/*    */ public final class StructureGenerationSample extends Record implements LongRunningSample {
/*    */   public static StructureGenerationSample fromEvent(RecordedEvent event) {
/*  9 */     return new StructureGenerationSample(event.getDuration(), new ChunkPos(event
/*    */           
/* 11 */           .getInt("chunkPosX"), event.getInt("chunkPosX")), event
/* 12 */         .getString("structure"), event
/* 13 */         .getString("level"), event
/* 14 */         .getBoolean("success"));
/*    */   }
/*    */   
/*    */   private final Duration duration;
/*    */   private final ChunkPos chunkPos;
/*    */   private final String structureName;
/*    */   private final String level;
/*    */   private final boolean success;
/*    */   
/*    */   public StructureGenerationSample(Duration duration, ChunkPos chunkPos, String string, String string2, boolean bl) {
/*    */     this.duration = duration;
/*    */     this.chunkPos = chunkPos;
/*    */     this.structureName = string;
/*    */     this.level = string2;
/*    */     this.success = bl;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/profiling/jfr/sample/StructureGenerationSample;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/StructureGenerationSample;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/profiling/jfr/sample/StructureGenerationSample;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/StructureGenerationSample;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/profiling/jfr/sample/StructureGenerationSample;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/util/profiling/jfr/sample/StructureGenerationSample;
/*    */     //   0	8	1	object	Ljava/lang/Object;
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
/*    */   public String structureName() {
/*    */     return this.structureName;
/*    */   }
/*    */   
/*    */   public String level() {
/*    */     return this.level;
/*    */   }
/*    */   
/*    */   public boolean success() {
/*    */     return this.success;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiling\jfr\sample\StructureGenerationSample.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */