/*    */ package net.minecraft.network.packet.c2s.play;
/*    */ 
/*    */ import java.time.Instant;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*    */ import net.minecraft.network.message.ArgumentSignatureDataMap;
/*    */ import net.minecraft.network.message.LastSeenMessageList;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class ChatCommandSignedC2SPacket
/*    */   extends Record
/*    */   implements Packet<ServerPlayPacketListener>
/*    */ {
/*    */   private final String command;
/*    */   private final Instant timestamp;
/*    */   private final long salt;
/*    */   private final ArgumentSignatureDataMap argumentSignatures;
/*    */   private final LastSeenMessageList.Acknowledgment lastSeenMessages;
/*    */   public static final PacketCodec<PacketByteBuf, ChatCommandSignedC2SPacket> CODEC = Packet.createCodec(ChatCommandSignedC2SPacket::write, ChatCommandSignedC2SPacket::new);
/*    */   
/*    */   private ChatCommandSignedC2SPacket(PacketByteBuf buf) {
/* 45 */     this(buf.readString(), buf.readInstant(), buf.readLong(), new ArgumentSignatureDataMap(buf), new LastSeenMessageList.Acknowledgment(buf));
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 49 */     buf.writeString(this.command);
/* 50 */     buf.writeInstant(this.timestamp);
/* 51 */     buf.writeLong(this.salt);
/* 52 */     this.argumentSignatures.write(buf);
/* 53 */     this.lastSeenMessages.write(buf);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<ChatCommandSignedC2SPacket> getPacketType() {
/* 58 */     return PlayPackets.CHAT_COMMAND_SIGNED; }
/*    */   public ChatCommandSignedC2SPacket(String string, Instant instant, long l, ArgumentSignatureDataMap argumentSignatureDataMap, LastSeenMessageList.Acknowledgment acknowledgment) { this.command = string; this.timestamp = instant;
/*    */     this.salt = l;
/*    */     this.argumentSignatures = argumentSignatureDataMap;
/* 62 */     this.lastSeenMessages = acknowledgment; } public void apply(ServerPlayPacketListener serverPlayPacketListener) { serverPlayPacketListener.onChatCommandSigned(this); }
/*    */ 
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/c2s/play/ChatCommandSignedC2SPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/play/ChatCommandSignedC2SPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/c2s/play/ChatCommandSignedC2SPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/play/ChatCommandSignedC2SPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/c2s/play/ChatCommandSignedC2SPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/c2s/play/ChatCommandSignedC2SPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public String command() {
/*    */     return this.command;
/*    */   }
/*    */   
/*    */   public Instant timestamp() {
/*    */     return this.timestamp;
/*    */   }
/*    */   
/*    */   public long salt() {
/*    */     return this.salt;
/*    */   }
/*    */   
/*    */   public ArgumentSignatureDataMap argumentSignatures() {
/*    */     return this.argumentSignatures;
/*    */   }
/*    */   
/*    */   public LastSeenMessageList.Acknowledgment lastSeenMessages() {
/*    */     return this.lastSeenMessages;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\ChatCommandSignedC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */