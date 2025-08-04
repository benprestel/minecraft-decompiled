/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.world.tick.TickManager;
/*    */ 
/*    */ public final class TickStepS2CPacket extends Record implements Packet<ClientPlayPacketListener> {
/*    */   private final int tickSteps;
/*    */   public static final PacketCodec<PacketByteBuf, TickStepS2CPacket> CODEC = Packet.createCodec(TickStepS2CPacket::write, TickStepS2CPacket::new);
/*    */   
/*    */   private TickStepS2CPacket(PacketByteBuf buf) {
/* 15 */     this(buf.readVarInt());
/*    */   }
/*    */   
/*    */   public static TickStepS2CPacket create(TickManager tickManager) {
/* 19 */     return new TickStepS2CPacket(tickManager.getStepTicks());
/*    */   } public TickStepS2CPacket(int i) {
/*    */     this.tickSteps = i;
/*    */   } private void write(PacketByteBuf buf) {
/* 23 */     buf.writeVarInt(this.tickSteps);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<TickStepS2CPacket> getPacketType() {
/* 28 */     return PlayPackets.TICKING_STEP;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 32 */     clientPlayPacketListener.onTickStep(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/TickStepS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/TickStepS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/TickStepS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/TickStepS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/TickStepS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/TickStepS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int tickSteps() {
/*    */     return this.tickSteps;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\TickStepS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */