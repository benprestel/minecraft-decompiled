/*    */ package net.minecraft.network.packet.s2c.custom;
/*    */ 
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.packet.CustomPayload;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public final class DebugPoiRemovedCustomPayload extends Record implements CustomPayload {
/*    */   private final BlockPos pos;
/*    */   public static final PacketCodec<PacketByteBuf, DebugPoiRemovedCustomPayload> CODEC = CustomPayload.codecOf(DebugPoiRemovedCustomPayload::write, DebugPoiRemovedCustomPayload::new);
/*    */   public static final CustomPayload.Id<DebugPoiRemovedCustomPayload> ID = CustomPayload.id("debug/poi_removed");
/*    */   
/*    */   private DebugPoiRemovedCustomPayload(PacketByteBuf buf) {
/* 15 */     this(buf.readBlockPos());
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 19 */     buf.writeBlockPos(this.pos);
/*    */   }
/*    */ 
/*    */   
/*    */   public CustomPayload.Id<DebugPoiRemovedCustomPayload> getId() {
/* 24 */     return ID;
/*    */   }
/*    */   
/*    */   public DebugPoiRemovedCustomPayload(BlockPos blockPos) {
/*    */     this.pos = blockPos;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/custom/DebugPoiRemovedCustomPayload;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugPoiRemovedCustomPayload;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/custom/DebugPoiRemovedCustomPayload;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugPoiRemovedCustomPayload;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/custom/DebugPoiRemovedCustomPayload;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugPoiRemovedCustomPayload;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public BlockPos pos() {
/*    */     return this.pos;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\custom\DebugPoiRemovedCustomPayload.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */