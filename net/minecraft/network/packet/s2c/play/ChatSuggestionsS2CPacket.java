/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import java.util.List;
/*    */ import net.minecraft.network.PacketByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketDecoder;
/*    */ import net.minecraft.network.listener.ClientPlayPacketListener;
/*    */ import net.minecraft.network.listener.PacketListener;
/*    */ import net.minecraft.network.packet.Packet;
/*    */ import net.minecraft.network.packet.PlayPackets;
/*    */ 
/*    */ public final class ChatSuggestionsS2CPacket extends Record implements Packet<ClientPlayPacketListener> {
/*    */   private final Action action;
/*    */   private final List<String> entries;
/*    */   public static final PacketCodec<PacketByteBuf, ChatSuggestionsS2CPacket> CODEC = Packet.createCodec(ChatSuggestionsS2CPacket::write, ChatSuggestionsS2CPacket::new);
/*    */   
/* 17 */   private ChatSuggestionsS2CPacket(PacketByteBuf buf) { this((Action)buf.readEnumConstant(Action.class), buf.readList(PacketByteBuf::readString)); }
/*    */ 
/*    */   
/*    */   private void write(PacketByteBuf buf) {
/* 21 */     buf.writeEnumConstant(this.action);
/* 22 */     buf.writeCollection(this.entries, PacketByteBuf::writeString);
/*    */   }
/*    */ 
/*    */   
/*    */   public PacketType<ChatSuggestionsS2CPacket> getPacketType() {
/* 27 */     return PlayPackets.CUSTOM_CHAT_COMPLETIONS; } public ChatSuggestionsS2CPacket(Action action, List<String> list) {
/*    */     this.action = action;
/*    */     this.entries = list;
/*    */   } public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 31 */     clientPlayPacketListener.onChatSuggestions(this);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/ChatSuggestionsS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/ChatSuggestionsS2CPacket;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/ChatSuggestionsS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/ChatSuggestionsS2CPacket;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/ChatSuggestionsS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/ChatSuggestionsS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public Action action() {
/*    */     return this.action;
/*    */   }
/*    */   
/*    */   public List<String> entries() {
/*    */     return this.entries;
/*    */   }
/*    */   
/*    */   public enum Action {
/*    */     ADD, REMOVE, SET;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\ChatSuggestionsS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */