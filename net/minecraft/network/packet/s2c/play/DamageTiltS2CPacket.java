/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ public final class DamageTiltS2CPacket extends Record implements Packet<ClientPlayPacketListener> {
/*    */   private final int id;
/*    */   
/*    */   public DamageTiltS2CPacket(LivingEntity entity) {
/* 15 */     this(entity.getId(), entity.getDamageTiltYaw());
/*    */   }
/*    */   private final float yaw; public static final PacketCodec<PacketByteBuf, DamageTiltS2CPacket> CODEC = Packet.createCodec(DamageTiltS2CPacket::write, DamageTiltS2CPacket::new);
/*    */   private DamageTiltS2CPacket(PacketByteBuf buf) {
/* 19 */     this(buf.readVarInt(), buf.readFloat());
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 23 */     buf.writeVarInt(this.id);
/* 24 */     buf.writeFloat(this.yaw);
/*    */   } public DamageTiltS2CPacket(int i, float f) {
/*    */     this.id = i;
/*    */     this.yaw = f;
/*    */   } public PacketType<DamageTiltS2CPacket> getPacketType() {
/* 29 */     return PlayPackets.HURT_ANIMATION;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 33 */     clientPlayPacketListener.onDamageTilt(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/DamageTiltS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/DamageTiltS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/DamageTiltS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/DamageTiltS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/DamageTiltS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/DamageTiltS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int id() {
/*    */     return this.id;
/*    */   }
/*    */   
/*    */   public float yaw() {
/*    */     return this.yaw;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\DamageTiltS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */