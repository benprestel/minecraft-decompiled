/*     */ package net.minecraft.network.message;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.registry.Registerable;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.text.Decoration;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.TextCodecs;
/*     */ import net.minecraft.util.Identifier;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class MessageType
/*     */   extends Record
/*     */ {
/*     */   private final Decoration chat;
/*     */   private final Decoration narration;
/*     */   public static final Codec<MessageType> CODEC;
/*  42 */   public static final PacketCodec<RegistryByteBuf, MessageType> PACKET_CODEC = PacketCodec.tuple(Decoration.PACKET_CODEC, MessageType::chat, Decoration.PACKET_CODEC, MessageType::narration, MessageType::new); public static final PacketCodec<RegistryByteBuf, RegistryEntry<MessageType>> ENTRY_PACKET_CODEC = PacketCodecs.registryEntry(RegistryKeys.MESSAGE_TYPE, PACKET_CODEC); public static final Decoration CHAT_TEXT_DECORATION = Decoration.ofChat("chat.type.text"); public static final RegistryKey<MessageType> CHAT = register("chat"), SAY_COMMAND = register("say_command"), MSG_COMMAND_INCOMING = register("msg_command_incoming"), MSG_COMMAND_OUTGOING = register("msg_command_outgoing"), TEAM_MSG_COMMAND_INCOMING = register("team_msg_command_incoming"), TEAM_MSG_COMMAND_OUTGOING = register("team_msg_command_outgoing"), EMOTE_COMMAND = register("emote_command"); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Decoration.CODEC.fieldOf("chat").forGetter(MessageType::chat), (App)Decoration.CODEC.fieldOf("narration").forGetter(MessageType::narration)).apply((Applicative)instance, MessageType::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static RegistryKey<MessageType> register(String id) {
/* 112 */     return RegistryKey.of(RegistryKeys.MESSAGE_TYPE, Identifier.ofVanilla(id));
/*     */   }
/*     */   
/*     */   public static void bootstrap(Registerable<MessageType> messageTypeRegisterable) {
/* 116 */     messageTypeRegisterable.register(CHAT, new MessageType(CHAT_TEXT_DECORATION, Decoration.ofChat("chat.type.text.narrate")));
/* 117 */     messageTypeRegisterable.register(SAY_COMMAND, new MessageType(Decoration.ofChat("chat.type.announcement"), Decoration.ofChat("chat.type.text.narrate")));
/* 118 */     messageTypeRegisterable.register(MSG_COMMAND_INCOMING, new MessageType(
/* 119 */           Decoration.ofIncomingMessage("commands.message.display.incoming"), Decoration.ofChat("chat.type.text.narrate")));
/*     */     
/* 121 */     messageTypeRegisterable.register(MSG_COMMAND_OUTGOING, new MessageType(
/* 122 */           Decoration.ofOutgoingMessage("commands.message.display.outgoing"), Decoration.ofChat("chat.type.text.narrate")));
/*     */     
/* 124 */     messageTypeRegisterable.register(TEAM_MSG_COMMAND_INCOMING, new MessageType(
/* 125 */           Decoration.ofTeamMessage("chat.type.team.text"), Decoration.ofChat("chat.type.text.narrate")));
/*     */     
/* 127 */     messageTypeRegisterable.register(TEAM_MSG_COMMAND_OUTGOING, new MessageType(
/* 128 */           Decoration.ofTeamMessage("chat.type.team.sent"), Decoration.ofChat("chat.type.text.narrate")));
/*     */     
/* 130 */     messageTypeRegisterable.register(EMOTE_COMMAND, new MessageType(Decoration.ofChat("chat.type.emote"), Decoration.ofChat("chat.type.emote")));
/*     */   }
/*     */   
/*     */   public static Parameters params(RegistryKey<MessageType> typeKey, Entity entity) {
/* 134 */     return params(typeKey, entity.getWorld().getRegistryManager(), entity.getDisplayName());
/*     */   }
/*     */   
/*     */   public static Parameters params(RegistryKey<MessageType> typeKey, ServerCommandSource source) {
/* 138 */     return params(typeKey, source.getRegistryManager(), source.getDisplayName());
/*     */   }
/*     */   public MessageType(Decoration decoration, Decoration decoration2) { this.chat = decoration;
/*     */     this.narration = decoration2; }
/*     */   public final String toString() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/network/message/MessageType;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/network/message/MessageType; } public final int hashCode() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/message/MessageType;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/* 142 */     //   0	7	0	this	Lnet/minecraft/network/message/MessageType; } public static Parameters params(RegistryKey<MessageType> typeKey, DynamicRegistryManager registryManager, Text name) { Registry<MessageType> registry = registryManager.getOrThrow(RegistryKeys.MESSAGE_TYPE);
/* 143 */     return new Parameters((RegistryEntry<MessageType>)registry.getOrThrow(typeKey), name); }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/network/message/MessageType;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/network/message/MessageType;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   public Decoration chat() {
/*     */     return this.chat;
/*     */   }
/*     */   public Decoration narration() {
/*     */     return this.narration;
/*     */   }
/*     */   
/*     */   public static final class Parameters extends Record { private final RegistryEntry<MessageType> type;
/*     */     private final Text name;
/*     */     private final Optional<Text> targetName;
/*     */     public static final PacketCodec<RegistryByteBuf, Parameters> CODEC = PacketCodec.tuple(MessageType.ENTRY_PACKET_CODEC, Parameters::type, TextCodecs.UNLIMITED_REGISTRY_PACKET_CODEC, Parameters::name, TextCodecs.OPTIONAL_UNLIMITED_REGISTRY_PACKET_CODEC, Parameters::targetName, Parameters::new);
/*     */     
/*     */     Parameters(RegistryEntry<MessageType> type, Text name) {
/* 161 */       this(type, name, Optional.empty()); } public Parameters(RegistryEntry<MessageType> registryEntry, Text text, Optional<Text> optional) { this.type = registryEntry;
/*     */       this.name = text;
/*     */       this.targetName = optional; }
/*     */     public Text applyChatDecoration(Text content) {
/* 165 */       return ((MessageType)this.type.value()).chat().apply(content, this);
/*     */     }
/*     */     
/*     */     public Text applyNarrationDecoration(Text content) {
/* 169 */       return ((MessageType)this.type.value()).narration().apply(content, this);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Parameters withTargetName(Text targetName) {
/* 180 */       return new Parameters(this.type, this.name, Optional.of(targetName));
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/network/message/MessageType$Parameters;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/network/message/MessageType$Parameters;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/network/message/MessageType$Parameters;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/network/message/MessageType$Parameters;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/network/message/MessageType$Parameters;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/network/message/MessageType$Parameters;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public RegistryEntry<MessageType> type() {
/*     */       return this.type;
/*     */     }
/*     */     
/*     */     public Text name() {
/*     */       return this.name;
/*     */     }
/*     */     
/*     */     public Optional<Text> targetName() {
/*     */       return this.targetName;
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\network\message\MessageType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */