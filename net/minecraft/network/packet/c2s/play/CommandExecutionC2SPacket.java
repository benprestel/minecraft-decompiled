/*    */ package net.minecraft.network.packet.c2s.play;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ public final class CommandExecutionC2SPacket extends Record implements Packet<ServerPlayPacketListener> {
/*    */   private final String command;
/*    */   public static final PacketCodec<PacketByteBuf, CommandExecutionC2SPacket> CODEC = Packet.createCodec(CommandExecutionC2SPacket::write, CommandExecutionC2SPacket::new);
/*    */   
/*    */   private CommandExecutionC2SPacket(PacketByteBuf buf) {
/* 16 */     this(buf.readString());
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 20 */     buf.writeString(this.command);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<CommandExecutionC2SPacket> getPacketType() {
/* 25 */     return PlayPackets.CHAT_COMMAND;
/*    */   } public CommandExecutionC2SPacket(String string) {
/*    */     this.command = string;
/*    */   } public void apply(ServerPlayPacketListener serverPlayPacketListener) {
/* 29 */     serverPlayPacketListener.onCommandExecution(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/c2s/play/CommandExecutionC2SPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/play/CommandExecutionC2SPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/c2s/play/CommandExecutionC2SPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/play/CommandExecutionC2SPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/c2s/play/CommandExecutionC2SPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/c2s/play/CommandExecutionC2SPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public String command() {
/*    */     return this.command;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\CommandExecutionC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */