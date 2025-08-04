/*     */ package net.minecraft.text;
/*     */ 
/*     */ import java.util.Optional;
/*     */ import net.minecraft.util.Formatting;
/*     */ import net.minecraft.util.Unit;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TextVisitFactory
/*     */ {
/*     */   private static final char REPLACEMENT_CHARACTER = '�';
/*     */   private static final Optional<Object> VISIT_TERMINATED = Optional.of(Unit.INSTANCE);
/*     */   
/*     */   private static boolean visitRegularCharacter(Style style, CharacterVisitor visitor, int index, char c) {
/*  16 */     return Character.isSurrogate(c) ? visitor.accept(index, style, 65533) : visitor.accept(index, style, c);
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
/*     */   public static boolean visitForwards(String text, Style style, CharacterVisitor visitor) {
/*  30 */     int i = text.length();
/*     */     
/*  32 */     for (int j = 0; j < i; j++) {
/*  33 */       char c = text.charAt(j);
/*  34 */       if (Character.isHighSurrogate(c)) {
/*  35 */         if (j + 1 >= i) {
/*  36 */           if (!visitor.accept(j, style, 65533)) {
/*  37 */             return false;
/*     */           }
/*     */           
/*     */           break;
/*     */         } 
/*  42 */         char d = text.charAt(j + 1);
/*  43 */         if (Character.isLowSurrogate(d)) {
/*  44 */           if (!visitor.accept(j, style, Character.toCodePoint(c, d))) {
/*  45 */             return false;
/*     */           }
/*     */           
/*  48 */           j++;
/*  49 */         } else if (!visitor.accept(j, style, 65533)) {
/*  50 */           return false;
/*     */         } 
/*  52 */       } else if (!visitRegularCharacter(style, visitor, j, c)) {
/*  53 */         return false;
/*     */       } 
/*     */     } 
/*     */     
/*  57 */     return true;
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
/*     */   public static boolean visitBackwards(String text, Style style, CharacterVisitor visitor) {
/*  71 */     int i = text.length();
/*     */     
/*  73 */     for (int j = i - 1; j >= 0; j--) {
/*  74 */       char c = text.charAt(j);
/*  75 */       if (Character.isLowSurrogate(c)) {
/*  76 */         if (j - 1 < 0) {
/*  77 */           if (!visitor.accept(0, style, 65533)) {
/*  78 */             return false;
/*     */           }
/*     */           
/*     */           break;
/*     */         } 
/*  83 */         char d = text.charAt(j - 1);
/*  84 */         if (Character.isHighSurrogate(d)) {
/*  85 */           if (!visitor.accept(--j, style, Character.toCodePoint(d, c))) {
/*  86 */             return false;
/*     */           }
/*  88 */         } else if (!visitor.accept(j, style, 65533)) {
/*  89 */           return false;
/*     */         } 
/*  91 */       } else if (!visitRegularCharacter(style, visitor, j, c)) {
/*  92 */         return false;
/*     */       } 
/*     */     } 
/*     */     
/*  96 */     return true;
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
/*     */   public static boolean visitFormatted(String text, Style style, CharacterVisitor visitor) {
/* 112 */     return visitFormatted(text, 0, style, visitor);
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
/*     */   public static boolean visitFormatted(String text, int startIndex, Style style, CharacterVisitor visitor) {
/* 128 */     return visitFormatted(text, startIndex, style, style, visitor);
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
/*     */ 
/*     */   
/*     */   public static boolean visitFormatted(String text, int startIndex, Style startingStyle, Style resetStyle, CharacterVisitor visitor) {
/* 146 */     int i = text.length();
/* 147 */     Style style = startingStyle;
/*     */     
/* 149 */     for (int j = startIndex; j < i; j++) {
/* 150 */       char c = text.charAt(j);
/* 151 */       if (c == '§') {
/* 152 */         if (j + 1 >= i) {
/*     */           break;
/*     */         }
/*     */         
/* 156 */         char d = text.charAt(j + 1);
/* 157 */         Formatting formatting = Formatting.byCode(d);
/* 158 */         if (formatting != null) {
/* 159 */           style = (formatting == Formatting.RESET) ? resetStyle : style.withExclusiveFormatting(formatting);
/*     */         }
/*     */         
/* 162 */         j++;
/* 163 */       } else if (Character.isHighSurrogate(c)) {
/* 164 */         if (j + 1 >= i) {
/* 165 */           if (!visitor.accept(j, style, 65533)) {
/* 166 */             return false;
/*     */           }
/*     */           
/*     */           break;
/*     */         } 
/* 171 */         char d = text.charAt(j + 1);
/* 172 */         if (Character.isLowSurrogate(d)) {
/* 173 */           if (!visitor.accept(j, style, Character.toCodePoint(c, d))) {
/* 174 */             return false;
/*     */           }
/*     */           
/* 177 */           j++;
/* 178 */         } else if (!visitor.accept(j, style, 65533)) {
/* 179 */           return false;
/*     */         } 
/* 181 */       } else if (!visitRegularCharacter(style, visitor, j, c)) {
/* 182 */         return false;
/*     */       } 
/*     */     } 
/*     */     
/* 186 */     return true;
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
/*     */   public static boolean visitFormatted(StringVisitable text, Style style, CharacterVisitor visitor) {
/* 200 */     return text.visit((stylex, string) -> visitFormatted(string, 0, stylex, characterVisitor) ? Optional.empty() : VISIT_TERMINATED, style).isEmpty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String validateSurrogates(String text) {
/* 210 */     StringBuilder stringBuilder = new StringBuilder();
/* 211 */     visitForwards(text, Style.EMPTY, (index, style, codePoint) -> {
/*     */           stringBuilder.appendCodePoint(codePoint);
/*     */           return true;
/*     */         });
/* 215 */     return stringBuilder.toString();
/*     */   }
/*     */   
/*     */   public static String removeFormattingCodes(StringVisitable text) {
/* 219 */     StringBuilder stringBuilder = new StringBuilder();
/* 220 */     visitFormatted(text, Style.EMPTY, (index, style, codePoint) -> {
/*     */           stringBuilder.appendCodePoint(codePoint);
/*     */           return true;
/*     */         });
/* 224 */     return stringBuilder.toString();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\TextVisitFactory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */