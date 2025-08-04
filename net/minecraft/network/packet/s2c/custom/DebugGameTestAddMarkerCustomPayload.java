/*    */ package net.minecraft.network.packet.s2c.custom;
/*    */ 
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.packet.CustomPayload;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public final class DebugGameTestAddMarkerCustomPayload extends Record implements CustomPayload {
/*    */   private final BlockPos pos;
/*    */   private final int color;
/*    */   private final String text;
/*    */   
/*    */   private DebugGameTestAddMarkerCustomPayload(PacketByteBuf buf) {
/* 15 */     this(buf.readBlockPos(), buf.readInt(), buf.readString(), buf.readInt());
/*    */   }
/*    */   private final int durationMs; public static final PacketCodec<PacketByteBuf, DebugGameTestAddMarkerCustomPayload> CODEC = CustomPayload.codecOf(DebugGameTestAddMarkerCustomPayload::write, DebugGameTestAddMarkerCustomPayload::new); public static final CustomPayload.Id<DebugGameTestAddMarkerCustomPayload> ID = CustomPayload.id("debug/game_test_add_marker");
/*    */   private void write(PacketByteBuf buf) {
/* 19 */     buf.writeBlockPos(this.pos);
/* 20 */     buf.writeInt(this.color);
/* 21 */     buf.writeString(this.text);
/* 22 */     buf.writeInt(this.durationMs);
/*    */   }
/*    */ 
/*    */   
/*    */   public CustomPayload.Id<DebugGameTestAddMarkerCustomPayload> getId() {
/* 27 */     return ID;
/*    */   }
/*    */   
/*    */   public DebugGameTestAddMarkerCustomPayload(BlockPos blockPos, int i, String string, int j) {
/*    */     this.pos = blockPos;
/*    */     this.color = i;
/*    */     this.text = string;
/*    */     this.durationMs = j;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/custom/DebugGameTestAddMarkerCustomPayload;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugGameTestAddMarkerCustomPayload;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/custom/DebugGameTestAddMarkerCustomPayload;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugGameTestAddMarkerCustomPayload;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/custom/DebugGameTestAddMarkerCustomPayload;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugGameTestAddMarkerCustomPayload;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public BlockPos pos() {
/*    */     return this.pos;
/*    */   }
/*    */   
/*    */   public int color() {
/*    */     return this.color;
/*    */   }
/*    */   
/*    */   public String text() {
/*    */     return this.text;
/*    */   }
/*    */   
/*    */   public int durationMs() {
/*    */     return this.durationMs;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\custom\DebugGameTestAddMarkerCustomPayload.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */