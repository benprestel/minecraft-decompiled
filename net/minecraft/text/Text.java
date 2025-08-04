/*     */ package net.minecraft.text;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import java.net.URI;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.UUID;
/*     */ import net.minecraft.screen.ScreenTexts;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.math.ChunkPos;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ public interface Text
/*     */   extends Message, StringVisitable
/*     */ {
/*     */   default String getString() {
/*  43 */     return super.getString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default String asTruncatedString(int length) {
/*  53 */     StringBuilder stringBuilder = new StringBuilder();
/*  54 */     visit(string -> {
/*     */           int j = i - stringBuilder.length();
/*     */           
/*     */           if (j <= 0) {
/*     */             return TERMINATE_VISIT;
/*     */           }
/*     */           stringBuilder.append((string.length() <= j) ? string : string.substring(0, j));
/*     */           return Optional.empty();
/*     */         });
/*  63 */     return stringBuilder.toString();
/*     */   }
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
/*     */   @Nullable
/*     */   default String getLiteralString() {
/*  80 */     TextContent textContent = getContent(); if (textContent instanceof PlainTextContent) { PlainTextContent plainTextContent = (PlainTextContent)textContent; if (getSiblings().isEmpty() && getStyle().isEmpty())
/*  81 */         return plainTextContent.string();  }
/*  82 */      return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default MutableText copyContentOnly() {
/*  89 */     return MutableText.of(getContent());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default MutableText copy() {
/*  98 */     return new MutableText(getContent(), new ArrayList<>(getSiblings()), getStyle());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default <T> Optional<T> visit(StringVisitable.StyledVisitor<T> styledVisitor, Style style) {
/* 105 */     Style style2 = getStyle().withParent(style);
/* 106 */     Optional<T> optional = getContent().visit(styledVisitor, style2);
/* 107 */     if (optional.isPresent()) {
/* 108 */       return optional;
/*     */     }
/* 110 */     for (Text text : getSiblings()) {
/* 111 */       Optional<T> optional2 = text.visit(styledVisitor, style2);
/* 112 */       if (optional2.isPresent()) {
/* 113 */         return optional2;
/*     */       }
/*     */     } 
/*     */     
/* 117 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   default <T> Optional<T> visit(StringVisitable.Visitor<T> visitor) {
/* 123 */     Optional<T> optional = getContent().visit(visitor);
/* 124 */     if (optional.isPresent()) {
/* 125 */       return optional;
/*     */     }
/* 127 */     for (Text text : getSiblings()) {
/* 128 */       Optional<T> optional2 = text.visit(visitor);
/* 129 */       if (optional2.isPresent()) {
/* 130 */         return optional2;
/*     */       }
/*     */     } 
/*     */     
/* 134 */     return Optional.empty();
/*     */   }
/*     */ 
/*     */   
/*     */   default List<Text> withoutStyle() {
/* 139 */     return getWithStyle(Style.EMPTY);
/*     */   }
/*     */   
/*     */   default List<Text> getWithStyle(Style style) {
/* 143 */     List<Text> list = Lists.newArrayList();
/* 144 */     visit((styleOverride, text) -> { if (!text.isEmpty()) list.add(literal(text).fillStyle(styleOverride));  return Optional.empty(); }style);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 151 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default boolean contains(Text text) {
/* 158 */     if (equals(text)) {
/* 159 */       return true;
/*     */     }
/* 161 */     List<Text> list = withoutStyle();
/* 162 */     List<Text> list2 = text.getWithStyle(getStyle());
/* 163 */     return (Collections.indexOfSubList(list, list2) != -1);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static Text of(@Nullable String string) {
/* 171 */     return (string != null) ? literal(string) : ScreenTexts.EMPTY;
/*     */   }
/*     */   
/*     */   static MutableText literal(String string) {
/* 175 */     return MutableText.of(PlainTextContent.of(string));
/*     */   }
/*     */   
/*     */   static MutableText translatable(String key) {
/* 179 */     return MutableText.of(new TranslatableTextContent(key, null, TranslatableTextContent.EMPTY_ARGUMENTS));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static MutableText translatable(String key, Object... args) {
/* 191 */     return MutableText.of(new TranslatableTextContent(key, null, args));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static MutableText stringifiedTranslatable(String key, Object... args) {
/* 201 */     for (int i = 0; i < args.length; i++) {
/* 202 */       Object object = args[i];
/* 203 */       if (!TranslatableTextContent.isPrimitive(object) && !(object instanceof Text)) {
/* 204 */         args[i] = String.valueOf(object);
/*     */       }
/*     */     } 
/*     */     
/* 208 */     return translatable(key, args);
/*     */   }
/*     */   
/*     */   static MutableText translatableWithFallback(String key, @Nullable String fallback) {
/* 212 */     return MutableText.of(new TranslatableTextContent(key, fallback, TranslatableTextContent.EMPTY_ARGUMENTS));
/*     */   }
/*     */   
/*     */   static MutableText translatableWithFallback(String key, @Nullable String fallback, Object... args) {
/* 216 */     return MutableText.of(new TranslatableTextContent(key, fallback, args));
/*     */   }
/*     */   
/*     */   static MutableText empty() {
/* 220 */     return MutableText.of(PlainTextContent.EMPTY);
/*     */   }
/*     */   
/*     */   static MutableText keybind(String string) {
/* 224 */     return MutableText.of(new KeybindTextContent(string));
/*     */   }
/*     */   
/*     */   static MutableText nbt(String rawPath, boolean interpret, Optional<Text> separator, NbtDataSource dataSource) {
/* 228 */     return MutableText.of(new NbtTextContent(rawPath, interpret, separator, dataSource));
/*     */   }
/*     */   
/*     */   static MutableText score(ParsedSelector selector, String objective) {
/* 232 */     return MutableText.of(new ScoreTextContent(Either.left(selector), objective));
/*     */   }
/*     */   
/*     */   static MutableText score(String name, String objective) {
/* 236 */     return MutableText.of(new ScoreTextContent(Either.right(name), objective));
/*     */   }
/*     */   
/*     */   static MutableText selector(ParsedSelector selector, Optional<Text> separator) {
/* 240 */     return MutableText.of(new SelectorTextContent(selector, separator));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static Text of(Date date) {
/* 250 */     return literal(date.toString());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static Text of(Message message) {
/* 260 */     Text text = (Text)message; return (message instanceof Text) ? text : literal(message.getString());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static Text of(UUID uuid) {
/* 271 */     return literal(uuid.toString());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static Text of(Identifier id) {
/* 281 */     return literal(id.toString());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static Text of(ChunkPos pos) {
/* 290 */     return literal(pos.toString());
/*     */   }
/*     */   
/*     */   static Text of(URI uri) {
/* 294 */     return literal(uri.toString());
/*     */   }
/*     */   
/*     */   Style getStyle();
/*     */   
/*     */   TextContent getContent();
/*     */   
/*     */   List<Text> getSiblings();
/*     */   
/*     */   OrderedText asOrderedText();
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\Text.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */