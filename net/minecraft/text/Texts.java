/*     */ package net.minecraft.text;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.datafixers.DataFixUtils;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.screen.ScreenTexts;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.util.Formatting;
/*     */ import net.minecraft.util.Language;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class Texts {
/*     */   public static final String DEFAULT_SEPARATOR = ", ";
/*     */   public static final Text GRAY_DEFAULT_SEPARATOR_TEXT = Text.literal(", ").formatted(Formatting.GRAY);
/*     */   public static final Text DEFAULT_SEPARATOR_TEXT = Text.literal(", ");
/*     */   
/*     */   public static MutableText setStyleIfAbsent(MutableText text, Style style) {
/*  24 */     if (style.isEmpty()) {
/*  25 */       return text;
/*     */     }
/*  27 */     Style style2 = text.getStyle();
/*  28 */     if (style2.isEmpty()) {
/*  29 */       return text.setStyle(style);
/*     */     }
/*  31 */     return style2.equals(style) ? text : text.setStyle(style2.withParent(style));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Optional<MutableText> parse(@Nullable ServerCommandSource source, Optional<Text> text, @Nullable Entity sender, int depth) throws CommandSyntaxException {
/*  37 */     return text.isPresent() ? Optional.<MutableText>of(parse(source, text.get(), sender, depth)) : Optional.<MutableText>empty();
/*     */   }
/*     */   
/*     */   public static MutableText parse(@Nullable ServerCommandSource source, Text text, @Nullable Entity sender, int depth) throws CommandSyntaxException {
/*  41 */     if (depth > 100) {
/*  42 */       return text.copy();
/*     */     }
/*  44 */     MutableText mutableText = text.getContent().parse(source, sender, depth + 1);
/*     */     
/*  46 */     for (Text text2 : text.getSiblings()) {
/*  47 */       mutableText.append(parse(source, text2, sender, depth + 1));
/*     */     }
/*     */     
/*  50 */     return mutableText.fillStyle(parseStyle(source, text.getStyle(), sender, depth));
/*     */   }
/*     */ 
/*     */   
/*     */   private static Style parseStyle(@Nullable ServerCommandSource source, Style style, @Nullable Entity sender, int depth) throws CommandSyntaxException {
/*  55 */     HoverEvent hoverEvent = style.getHoverEvent(); if (hoverEvent instanceof HoverEvent.ShowText) { HoverEvent.ShowText showText = (HoverEvent.ShowText)hoverEvent; try { Text text1 = showText.value(), text = text1;
/*  56 */         HoverEvent hoverEvent2 = new HoverEvent.ShowText(parse(source, text, sender, depth + 1));
/*  57 */         return style.withHoverEvent(hoverEvent2); } catch (Throwable throwable) { throw new MatchException(throwable.toString(), throwable); }
/*     */        }
/*  59 */      return style;
/*     */   }
/*     */ 
/*     */   
/*     */   public static Text joinOrdered(Collection<String> strings) {
/*  64 */     return joinOrdered(strings, string -> Text.literal(string).formatted(Formatting.GREEN));
/*     */   }
/*     */   
/*     */   public static <T extends Comparable<T>> Text joinOrdered(Collection<T> elements, Function<T, Text> transformer) {
/*  68 */     if (elements.isEmpty())
/*  69 */       return ScreenTexts.EMPTY; 
/*  70 */     if (elements.size() == 1) {
/*  71 */       return transformer.apply((T)elements.iterator().next());
/*     */     }
/*  73 */     List<T> list = Lists.newArrayList(elements);
/*  74 */     list.sort(Comparable::compareTo);
/*  75 */     return join(list, transformer);
/*     */   }
/*     */ 
/*     */   
/*     */   public static <T> Text join(Collection<? extends T> elements, Function<T, Text> transformer) {
/*  80 */     return join(elements, GRAY_DEFAULT_SEPARATOR_TEXT, transformer);
/*     */   }
/*     */   
/*     */   public static <T> MutableText join(Collection<? extends T> elements, Optional<? extends Text> separator, Function<T, Text> transformer) {
/*  84 */     return join(elements, (Text)DataFixUtils.orElse(separator, GRAY_DEFAULT_SEPARATOR_TEXT), transformer);
/*     */   }
/*     */   
/*     */   public static Text join(Collection<? extends Text> texts, Text separator) {
/*  88 */     return join(texts, separator, Function.identity());
/*     */   }
/*     */   
/*     */   public static <T> MutableText join(Collection<? extends T> elements, Text separator, Function<T, Text> transformer) {
/*  92 */     if (elements.isEmpty())
/*  93 */       return Text.empty(); 
/*  94 */     if (elements.size() == 1) {
/*  95 */       return ((Text)transformer.apply(elements.iterator().next())).copy();
/*     */     }
/*  97 */     MutableText mutableText = Text.empty();
/*  98 */     boolean bl = true;
/*     */     
/* 100 */     for (T object : elements) {
/* 101 */       if (!bl) {
/* 102 */         mutableText.append(separator);
/*     */       }
/*     */       
/* 105 */       mutableText.append(transformer.apply(object));
/* 106 */       bl = false;
/*     */     } 
/*     */     
/* 109 */     return mutableText;
/*     */   }
/*     */ 
/*     */   
/*     */   public static MutableText bracketed(Text text) {
/* 114 */     return Text.translatable("chat.square_brackets", new Object[] { text });
/*     */   }
/*     */   
/*     */   public static Text toText(Message message) {
/* 118 */     return (message instanceof Text) ? (Text)message : Text.literal(message.getString());
/*     */   }
/*     */   
/*     */   public static boolean hasTranslation(@Nullable Text text) {
/* 122 */     if (text != null) { TextContent textContent = text.getContent(); if (textContent instanceof TranslatableTextContent) { TranslatableTextContent translatableTextContent = (TranslatableTextContent)textContent;
/* 123 */         String string = translatableTextContent.getKey();
/* 124 */         String string2 = translatableTextContent.getFallback();
/* 125 */         return (string2 != null || Language.getInstance().hasTranslation(string)); }
/*     */        }
/* 127 */      return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static MutableText bracketedCopyable(String string) {
/* 135 */     return bracketed(Text.literal(string).styled(style -> style.withColor(Formatting.GREEN).withClickEvent(new ClickEvent.CopyToClipboard(string)).withHoverEvent(new HoverEvent.ShowText(Text.translatable("chat.copy.click"))).withInsertion(string)));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\Texts.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */