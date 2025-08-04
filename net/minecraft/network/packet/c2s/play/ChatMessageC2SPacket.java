/*    */ package net.minecraft.network.packet.c2s.play;
/*    */ 
/*    */ import java.time.Instant;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.listener.ServerPlayPacketListener;
/*    */ import net.minecraft.network.message.LastSeenMessageList;
/*    */ import net.minecraft.network.message.MessageSignatureData;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import org.jetbrains.annotations.Nullable;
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
/*    */ public final class ChatMessageC2SPacket
/*    */   extends Record
/*    */   implements Packet<ServerPlayPacketListener>
/*    */ {
/*    */   private final String chatMessage;
/*    */   private final Instant timestamp;
/*    */   private final long salt;
/*    */   @Nullable
/*    */   private final MessageSignatureData signature;
/*    */   private final LastSeenMessageList.Acknowledgment acknowledgment;
/*    */   public static final PacketCodec<PacketByteBuf, ChatMessageC2SPacket> CODEC = Packet.createCodec(ChatMessageC2SPacket::write, ChatMessageC2SPacket::new);
/*    */   
/*    */   private ChatMessageC2SPacket(PacketByteBuf buf) {
/* 44 */     this(buf.readString(256), buf.readInstant(), buf.readLong(), (MessageSignatureData)buf.readNullable(MessageSignatureData::fromBuf), new LastSeenMessageList.Acknowledgment(buf));
/*    */   }
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 48 */     buf.writeString(this.chatMessage, 256);
/* 49 */     buf.writeInstant(this.timestamp);
/* 50 */     buf.writeLong(this.salt);
/* 51 */     buf.writeNullable(this.signature, MessageSignatureData::write);
/* 52 */     this.acknowledgment.write(buf);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<ChatMessageC2SPacket> getPacketType() {
/* 57 */     return PlayPackets.CHAT; }
/*    */   public ChatMessageC2SPacket(String string, Instant timestamp, long salt, @Nullable MessageSignatureData signature, LastSeenMessageList.Acknowledgment acknowledgment) { this.chatMessage = string; this.timestamp = timestamp;
/*    */     this.salt = salt;
/*    */     this.signature = signature;
/* 61 */     this.acknowledgment = acknowledgment; } public void apply(ServerPlayPacketListener serverPlayPacketListener) { serverPlayPacketListener.onChatMessage(this); }
/*    */ 
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/c2s/play/ChatMessageC2SPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/play/ChatMessageC2SPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/c2s/play/ChatMessageC2SPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/c2s/play/ChatMessageC2SPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/c2s/play/ChatMessageC2SPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/c2s/play/ChatMessageC2SPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public String chatMessage() {
/*    */     return this.chatMessage;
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
/*    */   @Nullable
/*    */   public MessageSignatureData signature() {
/*    */     return this.signature;
/*    */   }
/*    */   
/*    */   public LastSeenMessageList.Acknowledgment acknowledgment() {
/*    */     return this.acknowledgment;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\c2s\play\ChatMessageC2SPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */