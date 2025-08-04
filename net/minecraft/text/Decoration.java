/*     */ package net.minecraft.text;
/*     */ 
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function3;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.List;
/*     */ import java.util.function.IntFunction;
/*     */ import net.minecraft.network.RegistryByteBuf;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.network.message.MessageType;
/*     */ import net.minecraft.screen.ScreenTexts;
/*     */ import net.minecraft.util.Formatting;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.function.ValueLists;
/*     */ 
/*     */ public final class Decoration extends Record {
/*     */   private final String translationKey;
/*     */   private final List<Parameter> parameters;
/*     */   private final Style style;
/*     */   public static final Codec<Decoration> CODEC;
/*  25 */   public static final PacketCodec<RegistryByteBuf, Decoration> PACKET_CODEC = PacketCodec.tuple(PacketCodecs.STRING, Decoration::translationKey, Parameter.PACKET_CODEC.collect(PacketCodecs.toList()), Decoration::parameters, Style.Codecs.PACKET_CODEC, Decoration::style, Decoration::new); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.STRING.fieldOf("translation_key").forGetter(Decoration::translationKey), (App)Parameter.CODEC.listOf().fieldOf("parameters").forGetter(Decoration::parameters), (App)Style.Codecs.CODEC.optionalFieldOf("style", Style.EMPTY).forGetter(Decoration::style)).apply((Applicative)instance, Decoration::new)); }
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
/*     */   public static Decoration ofChat(String translationKey) {
/*  48 */     return new Decoration(translationKey, List.of(Parameter.SENDER, Parameter.CONTENT), Style.EMPTY);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Decoration ofIncomingMessage(String translationKey) {
/*  59 */     Style style = Style.EMPTY.withColor(Formatting.GRAY).withItalic(Boolean.valueOf(true));
/*  60 */     return new Decoration(translationKey, List.of(Parameter.SENDER, Parameter.CONTENT), style);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Decoration ofOutgoingMessage(String translationKey) {
/*  71 */     Style style = Style.EMPTY.withColor(Formatting.GRAY).withItalic(Boolean.valueOf(true));
/*  72 */     return new Decoration(translationKey, List.of(Parameter.TARGET, Parameter.CONTENT), style);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Decoration ofTeamMessage(String translationKey) {
/*  82 */     return new Decoration(translationKey, List.of(Parameter.TARGET, Parameter.SENDER, Parameter.CONTENT), Style.EMPTY);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Text apply(Text content, MessageType.Parameters params) {
/*  91 */     Text[] arrayOfText = collectArguments(content, params);
/*  92 */     return Text.translatable(this.translationKey, (Object[])arrayOfText).fillStyle(this.style);
/*     */   } public Decoration(String string, List<Parameter> list, Style style) { this.translationKey = string;
/*     */     this.parameters = list;
/*     */     this.style = style; } public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/text/Decoration;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/text/Decoration;
/*     */   } public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/text/Decoration;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/text/Decoration;
/*     */   } public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/text/Decoration;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/text/Decoration;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/* 102 */   private Text[] collectArguments(Text content, MessageType.Parameters params) { Text[] texts = new Text[this.parameters.size()];
/*     */     
/* 104 */     for (int i = 0; i < texts.length; i++) {
/* 105 */       Parameter parameter = this.parameters.get(i);
/* 106 */       texts[i] = parameter.apply(content, params);
/*     */     } 
/*     */     
/* 109 */     return texts; } public String translationKey() {
/*     */     return this.translationKey;
/*     */   } public List<Parameter> parameters() {
/*     */     return this.parameters;
/*     */   } public Style style() {
/*     */     return this.style;
/*     */   } public enum Parameter implements StringIdentifiable { SENDER, TARGET, CONTENT; private static final IntFunction<Parameter> BY_ID; public static final Codec<Parameter> CODEC; static {
/* 116 */       SENDER = new Parameter("SENDER", 0, 0, "sender", (content, params) -> params.name());
/* 117 */       TARGET = new Parameter("TARGET", 1, 1, "target", (content, params) -> (Text)params.targetName().orElse(ScreenTexts.EMPTY));
/* 118 */       CONTENT = new Parameter("CONTENT", 2, 2, "content", (content, params) -> content);
/*     */     } public static final PacketCodec<ByteBuf, Parameter> PACKET_CODEC; private final int id; private final String name; private final Selector selector;
/*     */     static {
/* 121 */       BY_ID = ValueLists.createIndexToValueFunction(parameter -> parameter.id, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO); CODEC = (Codec<Parameter>)StringIdentifiable.createCodec(Parameter::values);
/*     */ 
/*     */       
/* 124 */       PACKET_CODEC = PacketCodecs.indexed(BY_ID, parameter -> parameter.id);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     Parameter(int id, String name, Selector selector) {
/* 130 */       this.id = id;
/* 131 */       this.name = name;
/* 132 */       this.selector = selector;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public Text apply(Text content, MessageType.Parameters params) {
/* 139 */       return this.selector.select(content, params);
/*     */     }
/*     */ 
/*     */     
/*     */     public String asString() {
/* 144 */       return this.name;
/*     */     }
/*     */     
/*     */     public static interface Selector {
/*     */       Text select(Text param2Text, MessageType.Parameters param2Parameters);
/*     */     } }
/*     */ 
/*     */   
/*     */   public static interface Selector {
/*     */     Text select(Text param1Text, MessageType.Parameters param1Parameters);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\Decoration.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */