/*    */ package net.minecraft.network.packet.s2c.custom;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.List;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.network.packet.CustomPayload;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.block.WireOrientation;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class DebugRedstoneUpdateOrderCustomPayload
/*    */   extends Record
/*    */   implements CustomPayload
/*    */ {
/*    */   private final long time;
/*    */   private final List<Wire> wires;
/*    */   
/*    */   public CustomPayload.Id<DebugRedstoneUpdateOrderCustomPayload> getId() {
/* 24 */     return ID;
/*    */   }
/*    */   
/*    */   public static final CustomPayload.Id<DebugRedstoneUpdateOrderCustomPayload> ID = CustomPayload.id("debug/redstone_update_order");
/*    */   public static final PacketCodec<PacketByteBuf, DebugRedstoneUpdateOrderCustomPayload> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.VAR_LONG, DebugRedstoneUpdateOrderCustomPayload::time, Wire.PACKET_CODEC.collect(PacketCodecs.toList()), DebugRedstoneUpdateOrderCustomPayload::wires, DebugRedstoneUpdateOrderCustomPayload::new);
/*    */   
/*    */   public DebugRedstoneUpdateOrderCustomPayload(long l, List<Wire> list) {
/*    */     this.time = l;
/*    */     this.wires = list;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/custom/DebugRedstoneUpdateOrderCustomPayload;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugRedstoneUpdateOrderCustomPayload;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/custom/DebugRedstoneUpdateOrderCustomPayload;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugRedstoneUpdateOrderCustomPayload;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/custom/DebugRedstoneUpdateOrderCustomPayload;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugRedstoneUpdateOrderCustomPayload;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public long time() {
/*    */     return this.time;
/*    */   }
/*    */   
/*    */   public List<Wire> wires() {
/*    */     return this.wires;
/*    */   }
/*    */   
/*    */   public static final class Wire extends Record {
/*    */     private final BlockPos pos;
/*    */     private final WireOrientation orientation;
/*    */     public static final PacketCodec<ByteBuf, Wire> PACKET_CODEC = PacketCodec.tuple(BlockPos.PACKET_CODEC, Wire::pos, WireOrientation.PACKET_CODEC, Wire::orientation, Wire::new);
/*    */     
/*    */     public Wire(BlockPos blockPos, WireOrientation wireOrientation) {
/*    */       this.pos = blockPos;
/*    */       this.orientation = wireOrientation;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/custom/DebugRedstoneUpdateOrderCustomPayload$Wire;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugRedstoneUpdateOrderCustomPayload$Wire;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/custom/DebugRedstoneUpdateOrderCustomPayload$Wire;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugRedstoneUpdateOrderCustomPayload$Wire;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/custom/DebugRedstoneUpdateOrderCustomPayload$Wire;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugRedstoneUpdateOrderCustomPayload$Wire;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */     }
/*    */     
/*    */     public BlockPos pos() {
/*    */       return this.pos;
/*    */     }
/*    */     
/*    */     public WireOrientation orientation() {
/*    */       return this.orientation;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\custom\DebugRedstoneUpdateOrderCustomPayload.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */