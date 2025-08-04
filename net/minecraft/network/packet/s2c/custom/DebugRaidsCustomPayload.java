/*    */ package net.minecraft.network.packet.s2c.custom;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.codec.PacketEncoder;
/*    */ import net.minecraft.network.packet.CustomPayload;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public final class DebugRaidsCustomPayload
/*    */   extends Record implements CustomPayload {
/*    */   private final List<BlockPos> raidCenters;
/*    */   
/*    */   private DebugRaidsCustomPayload(PacketByteBuf buf) {
/* 16 */     this(buf.readList((PacketDecoder)BlockPos.PACKET_CODEC));
/*    */   }
/*    */   public static final PacketCodec<PacketByteBuf, DebugRaidsCustomPayload> CODEC = CustomPayload.codecOf(DebugRaidsCustomPayload::write, DebugRaidsCustomPayload::new); public static final CustomPayload.Id<DebugRaidsCustomPayload> ID = CustomPayload.id("debug/raids");
/*    */   private void write(PacketByteBuf buf) {
/* 20 */     buf.writeCollection(this.raidCenters, (PacketEncoder)BlockPos.PACKET_CODEC);
/*    */   }
/*    */ 
/*    */   
/*    */   public CustomPayload.Id<DebugRaidsCustomPayload> getId() {
/* 25 */     return ID;
/*    */   }
/*    */   
/*    */   public DebugRaidsCustomPayload(List<BlockPos> list) {
/*    */     this.raidCenters = list;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/custom/DebugRaidsCustomPayload;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugRaidsCustomPayload;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/custom/DebugRaidsCustomPayload;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugRaidsCustomPayload;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/custom/DebugRaidsCustomPayload;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/custom/DebugRaidsCustomPayload;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public List<BlockPos> raidCenters() {
/*    */     return this.raidCenters;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\custom\DebugRaidsCustomPayload.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */