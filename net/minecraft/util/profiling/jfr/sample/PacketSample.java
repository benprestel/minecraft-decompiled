/*   */ package net.minecraft.util.profiling.jfr.sample;
/*   */ 
/*   */ import jdk.jfr.consumer.RecordedEvent;
/*   */ 
/*   */ public final class PacketSample extends Record {
/*   */   public static PacketSample fromEvent(RecordedEvent event) {
/* 7 */     return new PacketSample(event.getString("packetDirection"), event.getString("protocolId"), event.getString("packetId"));
/*   */   }
/*   */   
/*   */   private final String side;
/*   */   private final String protocolId;
/*   */   private final String packetId;
/*   */   
/*   */   public PacketSample(String string, String string2, String string3) {
/*   */     this.side = string;
/*   */     this.protocolId = string2;
/*   */     this.packetId = string3;
/*   */   }
/*   */   
/*   */   public final String toString() {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/profiling/jfr/sample/PacketSample;)Ljava/lang/String;
/*   */     //   6: areturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/PacketSample;
/*   */   }
/*   */   
/*   */   public final int hashCode() {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/profiling/jfr/sample/PacketSample;)I
/*   */     //   6: ireturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	7	0	this	Lnet/minecraft/util/profiling/jfr/sample/PacketSample;
/*   */   }
/*   */   
/*   */   public final boolean equals(Object object) {
/*   */     // Byte code:
/*   */     //   0: aload_0
/*   */     //   1: aload_1
/*   */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/profiling/jfr/sample/PacketSample;Ljava/lang/Object;)Z
/*   */     //   7: ireturn
/*   */     // Local variable table:
/*   */     //   start	length	slot	name	descriptor
/*   */     //   0	8	0	this	Lnet/minecraft/util/profiling/jfr/sample/PacketSample;
/*   */     //   0	8	1	object	Ljava/lang/Object;
/*   */   }
/*   */   
/*   */   public String side() {
/*   */     return this.side;
/*   */   }
/*   */   
/*   */   public String protocolId() {
/*   */     return this.protocolId;
/*   */   }
/*   */   
/*   */   public String packetId() {
/*   */     return this.packetId;
/*   */   }
/*   */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\profiling\jfr\sample\PacketSample.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */