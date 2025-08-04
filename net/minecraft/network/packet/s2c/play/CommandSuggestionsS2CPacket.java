/*    */ package net.minecraft.network.packet.s2c.play;
/*    */ 
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.context.StringRange;
/*    */ import com.mojang.brigadier.suggestion.Suggestions;
/*    */ import com.mojang.datafixers.util.Function4;
/*    */ import java.util.List;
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
/*    */ import net.minecraft.text.Texts;
/*    */ 
/*    */ 
/*    */ public final class CommandSuggestionsS2CPacket
/*    */   extends Record
/*    */   implements Packet<ClientPlayPacketListener>
/*    */ {
/*    */   private final int id;
/*    */   private final int start;
/*    */   private final int length;
/*    */   private final List<Suggestion> suggestions;
/*    */   public static final PacketCodec<RegistryByteBuf, CommandSuggestionsS2CPacket> CODEC = PacketCodec.tuple(PacketCodecs.VAR_INT, CommandSuggestionsS2CPacket::id, PacketCodecs.VAR_INT, CommandSuggestionsS2CPacket::start, PacketCodecs.VAR_INT, CommandSuggestionsS2CPacket::length, Suggestion.CODEC.collect(PacketCodecs.toList()), CommandSuggestionsS2CPacket::suggestions, CommandSuggestionsS2CPacket::new);
/*    */   
/*    */   public CommandSuggestionsS2CPacket(int completionId, Suggestions suggestions) {
/* 34 */     this(completionId, suggestions.getRange().getStart(), suggestions.getRange().getLength(), suggestions.getList().stream()
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */         
/* 40 */         .map(suggestion -> new Suggestion(suggestion.getText(), Optional.<Message>ofNullable(suggestion.getTooltip()).map(Texts::toText)))
/* 41 */         .toList());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public PacketType<CommandSuggestionsS2CPacket> getPacketType() {
/* 47 */     return PlayPackets.COMMAND_SUGGESTIONS;
/*    */   }
/*    */   
/*    */   public void apply(ClientPlayPacketListener clientPlayPacketListener) {
/* 51 */     clientPlayPacketListener.onCommandSuggestions(this);
/*    */   } public CommandSuggestionsS2CPacket(int i, int j, int k, List<Suggestion> list) { this.id = i; this.start = j; this.length = k; this.suggestions = list; } public final String toString() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/CommandSuggestionsS2CPacket;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/CommandSuggestionsS2CPacket; }
/*    */   public final int hashCode() { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/CommandSuggestionsS2CPacket;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/CommandSuggestionsS2CPacket; }
/*    */   public final boolean equals(Object object) { // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/CommandSuggestionsS2CPacket;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/CommandSuggestionsS2CPacket;
/*    */     //   0	8	1	object	Ljava/lang/Object; }
/* 55 */   public Suggestions getSuggestions() { StringRange stringRange = StringRange.between(this.start, this.start + this.length);
/* 56 */     return new Suggestions(stringRange, this.suggestions.stream()
/*    */ 
/*    */ 
/*    */         
/* 60 */         .map(suggestion -> new com.mojang.brigadier.suggestion.Suggestion(stringRange, suggestion.text(), (Message)suggestion.tooltip().orElse(null)))
/* 61 */         .toList()); } public int id() { return this.id; } public int start() { return this.start; } public int length() { return this.length; } public List<Suggestion> suggestions() { return this.suggestions; } public static final class Suggestion extends Record { private final String text; public static final PacketCodec<RegistryByteBuf, Suggestion> CODEC = PacketCodec.tuple(PacketCodecs.STRING, Suggestion::text, TextCodecs.OPTIONAL_UNLIMITED_REGISTRY_PACKET_CODEC, Suggestion::tooltip, Suggestion::new); private final Optional<Text> tooltip; public Suggestion(String string, Optional<Text> optional) { this.text = string; this.tooltip = optional; } public final String toString() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/network/packet/s2c/play/CommandSuggestionsS2CPacket$Suggestion;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #61	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/CommandSuggestionsS2CPacket$Suggestion; } public final int hashCode() { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/packet/s2c/play/CommandSuggestionsS2CPacket$Suggestion;)I
/*    */       //   6: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #61	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/network/packet/s2c/play/CommandSuggestionsS2CPacket$Suggestion; } public final boolean equals(Object object) { // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/network/packet/s2c/play/CommandSuggestionsS2CPacket$Suggestion;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Line number table:
/*    */       //   Java source line number -> byte code offset
/*    */       //   #61	-> 0
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/network/packet/s2c/play/CommandSuggestionsS2CPacket$Suggestion;
/* 61 */       //   0	8	1	object	Ljava/lang/Object; } public String text() { return this.text; } public Optional<Text> tooltip() { return this.tooltip; }
/*    */      }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\packet\s2c\play\CommandSuggestionsS2CPacket.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */