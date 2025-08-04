/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.util.profiler.log.DebugSampleType;
/*    */ 
/*    */ public final class DebugSampleS2CPacket extends Record implements Packet<ClientPlayPacketListener> {
/*    */   private final long[] sample;
/*    */   
/*    */   private DebugSampleS2CPacket(PacketByteBuf buf) {
/* 15 */     this(buf.readLongArray(), (DebugSampleType)buf.readEnumConstant(DebugSampleType.class));
/*    */   }
/*    */   private final DebugSampleType debugSampleType; public static final PacketCodec<PacketByteBuf, DebugSampleS2CPacket> CODEC = Packet.createCodec(DebugSampleS2CPacket::write, DebugSampleS2CPacket::new);
/*    */   private void write(PacketByteBuf buf) {
/* 19 */     buf.writeLongArray(this.sample);
/* 20 */     buf.writeEnumConstant((Enum)this.debugSampleType);
/*    */   } public DebugSampleS2CPacket(long[] ls, DebugSampleType debugSampleType) {
/*    */     this.sample = ls;
/*    */     this.debugSampleType = debugSampleType;
/*    */   } public PacketType<DebugSampleS2CPacket> getPacketType() {
/* 25 */     return PlayPackets.DEBUG_SAMPLE;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 29 */     clientPlayPacketListener.onDebugSample(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/DebugSampleS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/DebugSampleS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/DebugSampleS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/DebugSampleS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/DebugSampleS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/DebugSampleS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public long[] sample() {
/*    */     return this.sample;
/*    */   }
/*    */   
/*    */   public DebugSampleType debugSampleType() {
/*    */     return this.debugSampleType;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\DebugSampleS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */