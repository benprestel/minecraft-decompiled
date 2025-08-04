/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import java.util.function.BiFunction;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.text.TextCodecs;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ 
/*    */ 
/*    */ public final class TestInstanceBlockStatusS2CPacket
/*    */   extends Record
/*    */   implements Packet<ClientPlayPacketListener>
/*    */ {
/*    */   private final Text status;
/*    */   private final Optional<Vec3i> size;
/*    */   
/*    */   public PacketType<TestInstanceBlockStatusS2CPacket> getPacketType() {
/* 26 */     return PlayPackets.TEST_INSTANCE_BLOCK_STATUS; } public static final PacketCodec<RegistryByteBuf, TestInstanceBlockStatusS2CPacket> CODEC = PacketCodec.tuple(TextCodecs.REGISTRY_PACKET_CODEC, TestInstanceBlockStatusS2CPacket::status, PacketCodecs.optional(Vec3i.PACKET_CODEC), TestInstanceBlockStatusS2CPacket::size, TestInstanceBlockStatusS2CPacket::new); public TestInstanceBlockStatusS2CPacket(Text text, Optional<Vec3i> optional) {
/*    */     this.status = text;
/*    */     this.size = optional;
/*    */   } public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 30 */     clientPlayPacketListener.onTestInstanceBlockStatus(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/TestInstanceBlockStatusS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/TestInstanceBlockStatusS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/TestInstanceBlockStatusS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/TestInstanceBlockStatusS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/TestInstanceBlockStatusS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/TestInstanceBlockStatusS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Text status() {
/*    */     return this.status;
/*    */   }
/*    */   
/*    */   public Optional<Vec3i> size() {
/*    */     return this.size;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\TestInstanceBlockStatusS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */