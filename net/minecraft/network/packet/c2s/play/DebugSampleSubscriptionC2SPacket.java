/*    */ package net.minecraft.network.packet.c2s.play;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.util.profiler.log.DebugSampleType;
/*    */ 
/*    */ public final class DebugSampleSubscriptionC2SPacket extends Record implements Packet<ServerPlayPacketListener> {
/*    */   private final DebugSampleType sampleType;
/*    */   public static final PacketCodec<PacketByteBuf, DebugSampleSubscriptionC2SPacket> CODEC = Packet.createCodec(DebugSampleSubscriptionC2SPacket::write, DebugSampleSubscriptionC2SPacket::new);
/*    */   
/*    */   private DebugSampleSubscriptionC2SPacket(PacketByteBuf buf) {
/* 17 */     this((DebugSampleType)buf.readEnumConstant(DebugSampleType.class));
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 21 */     buf.writeEnumConstant((Enum)this.sampleType);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<DebugSampleSubscriptionC2SPacket> getPacketType() {
/* 26 */     return PlayPackets.DEBUG_SAMPLE_SUBSCRIPTION;
/*    */   } public DebugSampleSubscriptionC2SPacket(DebugSampleType debugSampleType) {
/*    */     this.sampleType = debugSampleType;
/*    */   } public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 30 */     serverPlayPacketListener.onDebugSampleSubscription(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/c2s/play/DebugSampleSubscriptionC2SPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/play/DebugSampleSubscriptionC2SPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/c2s/play/DebugSampleSubscriptionC2SPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/play/DebugSampleSubscriptionC2SPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/c2s/play/DebugSampleSubscriptionC2SPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/c2s/play/DebugSampleSubscriptionC2SPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public DebugSampleType sampleType() {
/*    */     return this.sampleType;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\DebugSampleSubscriptionC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */