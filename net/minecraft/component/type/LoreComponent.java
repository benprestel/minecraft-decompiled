/*    */ package net.minecraft.component.type;
/*    */ 
/*    */ import com.google.common.collect.Lists;
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.List;
/*    */ import java.util.function.Consumer;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.component.ComponentsAccess;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.tooltip.TooltipAppender;
/*    */ import net.minecraft.item.tooltip.TooltipType;
/*    */ import net.minecraft.network.RegistryByteBuf;
/*    */ import net.minecraft.network.codec.PacketCodec;
/*    */ import net.minecraft.network.codec.PacketCodecs;
/*    */ import net.minecraft.text.Style;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.text.TextCodecs;
/*    */ import net.minecraft.text.Texts;
/*    */ import net.minecraft.util.Formatting;
/*    */ import net.minecraft.util.Util;
/*    */ 
/*    */ public final class LoreComponent
/*    */   extends Record
/*    */   implements TooltipAppender
/*    */ {
/*    */   private final List<Text> lines;
/*    */   private final List<Text> styledLines;
/*    */   public static final LoreComponent DEFAULT = new LoreComponent(List.of());
/*    */   
/*    */   public LoreComponent(List<Text> lines) {
/* 31 */     this(lines, Lists.transform(lines, style -> Texts.setStyleIfAbsent(style.copy(), STYLE)));
/*    */   }
/*    */   public static final int MAX_LORES = 256; private static final Style STYLE = Style.EMPTY.withColor(Formatting.DARK_PURPLE).withItalic(Boolean.valueOf(true)); public static final Codec<LoreComponent> CODEC = TextCodecs.CODEC.sizeLimitedListOf(256).xmap(LoreComponent::new, LoreComponent::lines); public static final PacketCodec<RegistryByteBuf, LoreComponent> PACKET_CODEC = TextCodecs.REGISTRY_PACKET_CODEC.collect(PacketCodecs.toList(256)).xmap(LoreComponent::new, LoreComponent::lines);
/*    */   public LoreComponent(List<Text> lines, List<Text> styledLines) {
/* 35 */     if (lines.size() > 256) {
/* 36 */       throw new IllegalArgumentException("Got " + lines.size() + " lines, but maximum is 256");
/*    */     }
/* 38 */     this.lines = lines; this.styledLines = styledLines;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public LoreComponent with(Text line) {
/* 44 */     return new LoreComponent(Util.withAppended(this.lines, line));
/*    */   }
/*    */ 
/*    */   
/*    */   public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) {
/* 49 */     this.styledLines.forEach(textConsumer);
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/component/type/LoreComponent;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/LoreComponent;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/component/type/LoreComponent;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/component/type/LoreComponent;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/component/type/LoreComponent;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/component/type/LoreComponent;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */   }
/*    */   
/*    */   public List<Text> lines() {
/*    */     return this.lines;
/*    */   }
/*    */   
/*    */   public List<Text> styledLines() {
/*    */     return this.styledLines;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\component\type\LoreComponent.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */