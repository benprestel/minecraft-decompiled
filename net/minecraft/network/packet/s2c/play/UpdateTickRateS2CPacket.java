/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.world.tick.TickManager;
/*    */ 
/*    */ public final class UpdateTickRateS2CPacket extends Record implements Packet<ClientPlayPacketListener> {
/*    */   private final float tickRate;
/*    */   private final boolean isFrozen;
/*    */   public static final PacketCodec<PacketByteBuf, UpdateTickRateS2CPacket> CODEC = Packet.createCodec(UpdateTickRateS2CPacket::write, UpdateTickRateS2CPacket::new);
/*    */   
/* 17 */   private UpdateTickRateS2CPacket(PacketByteBuf buf) { this(buf.readFloat(), buf.readBoolean()); }
/*    */ 
/*    */   
/*    */   public static UpdateTickRateS2CPacket create(TickManager tickManager) {
/* 21 */     return new UpdateTickRateS2CPacket(tickManager.getTickRate(), tickManager.isFrozen()); } public UpdateTickRateS2CPacket(float f, boolean bl) {
/*    */     this.tickRate = f;
/*    */     this.isFrozen = bl;
/*    */   } private void write(PacketByteBuf buf) {
/* 25 */     buf.writeFloat(this.tickRate);
/* 26 */     buf.writeBoolean(this.isFrozen);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<UpdateTickRateS2CPacket> getPacketType() {
/* 31 */     return PlayPackets.TICKING_STATE;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 35 */     clientPlayPacketListener.onUpdateTickRate(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/UpdateTickRateS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/UpdateTickRateS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/UpdateTickRateS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/UpdateTickRateS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/UpdateTickRateS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/UpdateTickRateS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public float tickRate() {
/*    */     return this.tickRate;
/*    */   }
/*    */   
/*    */   public boolean isFrozen() {
/*    */     return this.isFrozen;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\UpdateTickRateS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */