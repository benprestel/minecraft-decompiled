/*     */ package net.minecraft.util;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.regex.Pattern;
/*     */ import java.util.stream.Collectors;
/*     */ import org.jetbrains.annotations.Contract;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public enum Formatting
/*     */   implements StringIdentifiable
/*     */ {
/*     */   public static final Codec<Formatting> CODEC;
/*     */   public static final Codec<Formatting> COLOR_CODEC;
/*  50 */   BLACK("BLACK", '0', 0, Integer.valueOf(0)), DARK_BLUE("DARK_BLUE", '1', 1, Integer.valueOf(170)), DARK_GREEN("DARK_GREEN", '2', 2, Integer.valueOf(43520)), DARK_AQUA("DARK_AQUA", '3', 3, Integer.valueOf(43690)), DARK_RED("DARK_RED", '4', 4, Integer.valueOf(11141120)), DARK_PURPLE("DARK_PURPLE", '5', 5, Integer.valueOf(11141290)), GOLD("GOLD", '6', 6, Integer.valueOf(16755200)), GRAY("GRAY", '7', 7, Integer.valueOf(11184810)), DARK_GRAY("DARK_GRAY", '8', 8, Integer.valueOf(5592405)), BLUE("BLUE", '9', 9, Integer.valueOf(5592575)), GREEN("GREEN", 'a', 10, Integer.valueOf(5635925)), AQUA("AQUA", 'b', 11, Integer.valueOf(5636095)), RED("RED", 'c', 12, Integer.valueOf(16733525)), LIGHT_PURPLE("LIGHT_PURPLE", 'd', 13, Integer.valueOf(16733695)), YELLOW("YELLOW", 'e', 14, Integer.valueOf(16777045)), WHITE("WHITE", 'f', 15, Integer.valueOf(16777215)), OBFUSCATED("OBFUSCATED", 'k', true), BOLD("BOLD", 'l', true), STRIKETHROUGH("STRIKETHROUGH", 'm', true), UNDERLINE("UNDERLINE", 'n', true), ITALIC("ITALIC", 'o', true), RESET("RESET", 'r', -1, null); static { CODEC = StringIdentifiable.createCodec(Formatting::values); COLOR_CODEC = CODEC.validate(formatting -> formatting.isModifier() ? DataResult.error(()) : DataResult.success(formatting));
/*     */ 
/*     */ 
/*     */     
/*  54 */     BY_NAME = (Map<String, Formatting>)Arrays.<Formatting>stream(values()).collect(Collectors.toMap(f -> sanitize(f.name), f -> f)); FORMATTING_CODE_PATTERN = Pattern.compile("(?i)§[0-9A-FK-OR]"); }
/*     */   
/*     */   public static final char FORMATTING_CODE_PREFIX = '§';
/*     */   private static final Map<String, Formatting> BY_NAME;
/*     */   private static final Pattern FORMATTING_CODE_PATTERN;
/*     */   private final String name;
/*     */   private final char code;
/*     */   private final boolean modifier;
/*     */   private final String stringValue;
/*     */   private final int colorIndex;
/*     */   @Nullable
/*     */   private final Integer colorValue;
/*     */   
/*     */   private static String sanitize(String name) {
/*  68 */     return name.toLowerCase(Locale.ROOT).replaceAll("[^a-z]", "");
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
/*     */   Formatting(String name, char code, @Nullable boolean modifier, int colorIndex, Integer colorValue) {
/*  80 */     this.name = name;
/*  81 */     this.code = code;
/*  82 */     this.modifier = modifier;
/*  83 */     this.colorIndex = colorIndex;
/*  84 */     this.colorValue = colorValue;
/*  85 */     this.stringValue = "§" + String.valueOf(code);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public char getCode() {
/*  92 */     return this.code;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getColorIndex() {
/* 101 */     return this.colorIndex;
/*     */   }
/*     */   
/*     */   public boolean isModifier() {
/* 105 */     return this.modifier;
/*     */   }
/*     */   
/*     */   public boolean isColor() {
/* 109 */     return (!this.modifier && this != RESET);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Integer getColorValue() {
/* 117 */     return this.colorValue;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/* 124 */     return name().toLowerCase(Locale.ROOT);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 128 */     return this.stringValue;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   @Contract("!null->!null;_->_")
/*     */   public static String strip(@Nullable String string) {
/* 139 */     return (string == null) ? null : FORMATTING_CODE_PATTERN.matcher(string).replaceAll("");
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static Formatting byName(@Nullable String name) {
/* 144 */     return (name == null) ? null : BY_NAME.get(sanitize(name));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Formatting byColorIndex(int colorIndex) {
/* 153 */     if (colorIndex < 0) {
/* 154 */       return RESET;
/*     */     }
/* 156 */     for (Formatting formatting : values()) {
/* 157 */       if (formatting.getColorIndex() == colorIndex) {
/* 158 */         return formatting;
/*     */       }
/*     */     } 
/*     */     
/* 162 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static Formatting byCode(char code) {
/* 168 */     char c = Character.toLowerCase(code);
/*     */     
/* 170 */     for (Formatting formatting : values()) {
/* 171 */       if (formatting.code == c) {
/* 172 */         return formatting;
/*     */       }
/*     */     } 
/*     */     
/* 176 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Collection<String> getNames(boolean colors, boolean modifiers) {
/* 186 */     List<String> list = Lists.newArrayList();
/*     */     
/* 188 */     for (Formatting formatting : values()) {
/* 189 */       if ((!formatting.isColor() || colors) && (!formatting.isModifier() || modifiers)) {
/* 190 */         list.add(formatting.getName());
/*     */       }
/*     */     } 
/*     */     
/* 194 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public String asString() {
/* 199 */     return getName();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\Formatting.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */