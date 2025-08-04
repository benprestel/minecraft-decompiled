/*     */ package net.minecraft.text;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.Lifecycle;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.util.Formatting;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class TextColor
/*     */ {
/*     */   private static final String RGB_PREFIX = "#";
/*     */   private static final Map<Formatting, TextColor> FORMATTING_TO_COLOR;
/*     */   private static final Map<String, TextColor> BY_NAME;
/*  27 */   public static final Codec<TextColor> CODEC = Codec.STRING.comapFlatMap(TextColor::parse, TextColor::getName); static { FORMATTING_TO_COLOR = (Map<Formatting, TextColor>)Stream.<Formatting>of(Formatting.values()).filter(Formatting::isColor).collect(ImmutableMap.toImmutableMap(Function.identity(), formatting -> new TextColor(formatting.getColorValue().intValue(), formatting.getName())));
/*     */ 
/*     */     
/*  30 */     BY_NAME = (Map<String, TextColor>)FORMATTING_TO_COLOR.values().stream().collect(ImmutableMap.toImmutableMap(textColor -> textColor.name, Function.identity())); }
/*     */   
/*     */   private final int rgb; @Nullable
/*     */   private final String name;
/*     */   
/*     */   private TextColor(int rgb, String name) {
/*  36 */     this.rgb = rgb & 0xFFFFFF;
/*  37 */     this.name = name;
/*     */   }
/*     */   
/*     */   private TextColor(int rgb) {
/*  41 */     this.rgb = rgb & 0xFFFFFF;
/*  42 */     this.name = null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int getRgb() {
/*  52 */     return this.rgb;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getName() {
/*  59 */     return (this.name != null) ? this.name : getHexCode();
/*     */   }
/*     */   
/*     */   public final String getHexCode() {
/*  63 */     return String.format(Locale.ROOT, "#%06X", new Object[] { Integer.valueOf(this.rgb) });
/*     */   }
/*     */   
/*     */   public boolean equals(Object o) {
/*  67 */     if (this == o)
/*  68 */       return true; 
/*  69 */     if (o == null || getClass() != o.getClass())
/*     */     {
/*     */ 
/*     */       
/*  73 */       return false; } 
/*     */     TextColor textColor = (TextColor)o;
/*     */     return (this.rgb == textColor.rgb);
/*     */   }
/*     */   public int hashCode() {
/*  78 */     return Objects.hash(new Object[] { Integer.valueOf(this.rgb), this.name });
/*     */   }
/*     */   
/*     */   public String toString() {
/*  82 */     return getName();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static TextColor fromFormatting(Formatting formatting) {
/*  92 */     return FORMATTING_TO_COLOR.get(formatting);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static TextColor fromRgb(int rgb) {
/* 101 */     return new TextColor(rgb);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DataResult<TextColor> parse(String name) {
/* 110 */     if (name.startsWith("#")) {
/*     */       try {
/* 112 */         int i = Integer.parseInt(name.substring(1), 16);
/* 113 */         return (i < 0 || i > 16777215) ? DataResult.error(() -> "Color value out of range: " + string) : DataResult.success(fromRgb(i), Lifecycle.stable());
/* 114 */       } catch (NumberFormatException numberFormatException) {
/* 115 */         return DataResult.error(() -> "Invalid color value: " + string);
/*     */       } 
/*     */     }
/* 118 */     TextColor textColor = BY_NAME.get(name);
/* 119 */     return (textColor == null) ? DataResult.error(() -> "Invalid color name: " + string) : DataResult.success(textColor, Lifecycle.stable());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\TextColor.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */