/*    */ package net.minecraft.network.packet.c2s.play;
/*    */ 
/*    */ import com.mojang.datafixers.util.Function3;
/*    */ import net.minecraft.block.enums.TestBlockMode;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class SetTestBlockC2SPacket
/*    */   extends Record
/*    */   implements Packet<ServerPlayPacketListener>
/*    */ {
/*    */   private final BlockPos position;
/*    */   private final TestBlockMode mode;
/*    */   
/*    */   public PacketType<SetTestBlockC2SPacket> getPacketType() {
/* 26 */     return PlayPackets.SET_TEST_BLOCK;
/*    */   } private final String message; public static final PacketCodec<PacketByteBuf, SetTestBlockC2SPacket> CODEC = PacketCodec.tuple(BlockPos.PACKET_CODEC, SetTestBlockC2SPacket::position, TestBlockMode.PACKET_CODEC, SetTestBlockC2SPacket::mode, PacketCodecs.STRING, SetTestBlockC2SPacket::message, SetTestBlockC2SPacket::new); public SetTestBlockC2SPacket(BlockPos blockPos, TestBlockMode testBlockMode, String string) { this.position = blockPos;
/*    */     this.mode = testBlockMode;
/*    */     this.message = string; } public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 30 */     serverPlayPacketListener.onSetTestBlock(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/c2s/play/SetTestBlockC2SPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/play/SetTestBlockC2SPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/c2s/play/SetTestBlockC2SPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/play/SetTestBlockC2SPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/c2s/play/SetTestBlockC2SPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/c2s/play/SetTestBlockC2SPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public BlockPos position() {
/*    */     return this.position;
/*    */   }
/*    */   
/*    */   public TestBlockMode mode() {
/*    */     return this.mode;
/*    */   }
/*    */   
/*    */   public String message() {
/*    */     return this.message;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\SetTestBlockC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */