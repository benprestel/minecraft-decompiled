/*     */ package net.minecraft.text;
/*     */ 
/*     */ import com.mojang.serialization.Codec;
/*     */ import io.netty.buffer.ByteBuf;
/*     */ import java.util.function.IntFunction;
/*     */ import net.minecraft.network.codec.PacketCodec;
/*     */ import net.minecraft.network.codec.PacketCodecs;
/*     */ import net.minecraft.network.message.MessageType;
/*     */ import net.minecraft.screen.ScreenTexts;
/*     */ import net.minecraft.util.StringIdentifiable;
/*     */ import net.minecraft.util.function.ValueLists;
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
/*     */ public enum Parameter
/*     */   implements StringIdentifiable
/*     */ {
/*     */   SENDER, TARGET, CONTENT;
/*     */   private static final IntFunction<Parameter> BY_ID;
/*     */   public static final Codec<Parameter> CODEC;
/*     */   public static final PacketCodec<ByteBuf, Parameter> PACKET_CODEC;
/*     */   private final int id;
/*     */   private final String name;
/*     */   private final Selector selector;
/*     */   
/*     */   static {
/* 116 */     SENDER = new Parameter("SENDER", 0, 0, "sender", (content, params) -> params.name());
/* 117 */     TARGET = new Parameter("TARGET", 1, 1, "target", (content, params) -> (Text)params.targetName().orElse(ScreenTexts.EMPTY));
/* 118 */     CONTENT = new Parameter("CONTENT", 2, 2, "content", (content, params) -> content);
/*     */   }
/*     */   static {
/* 121 */     BY_ID = ValueLists.createIndexToValueFunction(parameter -> parameter.id, (Object[])values(), ValueLists.OutOfBoundsHandling.ZERO); CODEC = (Codec<Parameter>)StringIdentifiable.createCodec(Parameter::values);
/*     */ 
/*     */     
/* 124 */     PACKET_CODEC = PacketCodecs.indexed(BY_ID, parameter -> parameter.id);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   Parameter(int id, String name, Selector selector) {
/* 130 */     this.id = id;
/* 131 */     this.name = name;
/* 132 */     this.selector = selector;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Text apply(Text content, MessageType.Parameters params) {
/* 139 */     return this.selector.select(content, params);
/*     */   }
/*     */ 
/*     */   
/*     */   public String asString() {
/* 144 */     return this.name;
/*     */   }
/*     */   
/*     */   public static interface Selector {
/*     */     Text select(Text param2Text, MessageType.Parameters param2Parameters);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\Decoration$Parameter.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */