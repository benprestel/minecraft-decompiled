/*    */ package net.minecraft.network.packet.s2c.custom;
/*    */ 
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.packet.CustomPayload;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public final class DebugNeighborsUpdateCustomPayload
/*    */   extends Record implements CustomPayload {
/*    */   private final long time;
/*    */   private final BlockPos pos;
/*    */   
/*    */   private DebugNeighborsUpdateCustomPayload(PacketByteBuf buf) {
/* 15 */     this(buf.readVarLong(), buf.readBlockPos());
/*    */   }
/*    */   public static final PacketCodec<PacketByteBuf, DebugNeighborsUpdateCustomPayload> CODEC = CustomPayload.codecOf(DebugNeighborsUpdateCustomPayload::write, DebugNeighborsUpdateCustomPayload::new); public static final CustomPayload.Id<DebugNeighborsUpdateCustomPayload> ID = CustomPayload.id("debug/neighbors_update");
/*    */   private void write(PacketByteBuf buf) {
/* 19 */     buf.writeVarLong(this.time);
/* 20 */     buf.writeBlockPos(this.pos);
/*    */   }
/*    */ 
/*    */   
/*    */   public CustomPayload.Id<DebugNeighborsUpdateCustomPayload> getId() {
/* 25 */     return ID;
/*    */   }
/*    */   
/*    */   public DebugNeighborsUpdateCustomPayload(long l, BlockPos blockPos) {
/*    */     this.time = l;
/*    */     this.pos = blockPos;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/custom/DebugNeighborsUpdateCustomPayload;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugNeighborsUpdateCustomPayload;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/custom/DebugNeighborsUpdateCustomPayload;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugNeighborsUpdateCustomPayload;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/custom/DebugNeighborsUpdateCustomPayload;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugNeighborsUpdateCustomPayload;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public long time() {
/*    */     return this.time;
/*    */   }
/*    */   
/*    */   public BlockPos pos() {
/*    */     return this.pos;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\custom\DebugNeighborsUpdateCustomPayload.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */