/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import io.netty.buffer.ByteBuf;
/*    */ import java.util.UUID;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.codec.PacketEncoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.message.FilterMask;
/*    */ import net.minecraft.network.message.MessageBody;
/*    */ import net.minecraft.network.message.MessageSignatureData;
/*    */ import net.minecraft.network.message.MessageType;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PacketType;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.text.TextCodecs;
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
/*    */ public final class ChatMessageS2CPacket
/*    */   extends Record
/*    */   implements Packet<ClientPlayPacketListener>
/*    */ {
/*    */   private final int globalIndex;
/*    */   private final UUID sender;
/*    */   private final int index;
/*    */   @Nullable
/*    */   private final MessageSignatureData signature;
/*    */   private final MessageBody.Serialized body;
/*    */   @Nullable
/*    */   private final Text unsignedContent;
/*    */   private final FilterMask filterMask;
/*    */   private final MessageType.Parameters serializedParameters;
/*    */   public static final PacketCodec<RegistryByteBuf, ChatMessageS2CPacket> CODEC = Packet.createCodec(ChatMessageS2CPacket::write, ChatMessageS2CPacket::new);
/*    */   
/*    */   private ChatMessageS2CPacket(RegistryByteBuf buf) {
/* 54 */     this(buf
/* 55 */         .readVarInt(), buf
/* 56 */         .readUuid(), buf
/* 57 */         .readVarInt(), (MessageSignatureData)buf
/* 58 */         .readNullable(MessageSignatureData::fromBuf), new MessageBody.Serialized((PacketByteBuf)buf), 
/*    */         
/* 60 */         (Text)PacketByteBuf.readNullable((ByteBuf)buf, (PacketDecoder)TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC), 
/* 61 */         FilterMask.readMask((PacketByteBuf)buf), (MessageType.Parameters)MessageType.Parameters.CODEC
/* 62 */         .decode(buf));
/*    */   }
/*    */ 
/*    */   
/*    */   private void write(RegistryByteBuf buf) {
/* 67 */     buf.writeVarInt(this.globalIndex);
/* 68 */     buf.writeUuid(this.sender);
/* 69 */     buf.writeVarInt(this.index);
/* 70 */     buf.writeNullable(this.signature, MessageSignatureData::write);
/* 71 */     this.body.write((PacketByteBuf)buf);
/* 72 */     PacketByteBuf.writeNullable((ByteBuf)buf, this.unsignedContent, (PacketEncoder)TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC);
/* 73 */     FilterMask.writeMask((PacketByteBuf)buf, this.filterMask);
/* 74 */     MessageType.Parameters.CODEC.encode(buf, this.serializedParameters); }
/*    */   public ChatMessageS2CPacket(int i, UUID uUID, int j, @Nullable MessageSignatureData messageSignatureData, MessageBody.Serialized serialized, @Nullable Text text, FilterMask filterMask, MessageType.Parameters parameters) { this.globalIndex = i; this.sender = uUID; this.index = j; this.signature = messageSignatureData;
/*    */     this.body = serialized;
/*    */     this.unsignedContent = text;
/*    */     this.filterMask = filterMask;
/* 79 */     this.serializedParameters = parameters; } public PacketType<ChatMessageS2CPacket> getPacketType() { return PlayPackets.PLAYER_CHAT; }
/*    */ 
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 83 */     clientPlayPacketListener.onChatMessage(this);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isWritingErrorSkippable() {
/* 88 */     return true;
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/ChatMessageS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/ChatMessageS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/ChatMessageS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/ChatMessageS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/ChatMessageS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/ChatMessageS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public int globalIndex() {
/*    */     return this.globalIndex;
/*    */   }
/*    */   
/*    */   public UUID sender() {
/*    */     return this.sender;
/*    */   }
/*    */   
/*    */   public int index() {
/*    */     return this.index;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public MessageSignatureData signature() {
/*    */     return this.signature;
/*    */   }
/*    */   
/*    */   public MessageBody.Serialized body() {
/*    */     return this.body;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public Text unsignedContent() {
/*    */     return this.unsignedContent;
/*    */   }
/*    */   
/*    */   public FilterMask filterMask() {
/*    */     return this.filterMask;
/*    */   }
/*    */   
/*    */   public MessageType.Parameters serializedParameters() {
/*    */     return this.serializedParameters;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\ChatMessageS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */