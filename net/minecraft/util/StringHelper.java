/*     */ package net.minecraft.util;
/*     */ 
/*     */ import java.util.Locale;
/*     */ import java.util.regex.Matcher;
/*     */ import java.util.regex.Pattern;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import org.apache.commons.lang3.StringUtils;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class StringHelper
/*     */ {
/*     */   private static final Pattern FORMATTING_CODE = Pattern.compile("(?i)\\u00A7[0-9A-FK-OR]");
/*     */   private static final Pattern LINE_BREAK = Pattern.compile("\\r\\n|\\v");
/*     */   private static final Pattern ENDS_WITH_LINE_BREAK = Pattern.compile("(?:\\r\\n|\\v)$");
/*     */   
/*     */   public static String formatTicks(int ticks, float tickRate) {
/*  23 */     int i = MathHelper.floor(ticks / tickRate);
/*  24 */     int j = i / 60;
/*  25 */     i %= 60;
/*  26 */     int k = j / 60;
/*  27 */     j %= 60;
/*  28 */     return (k > 0) ? String.format(Locale.ROOT, "%02d:%02d:%02d", new Object[] { Integer.valueOf(k), Integer.valueOf(j), Integer.valueOf(i) }) : String.format(Locale.ROOT, "%02d:%02d", new Object[] { Integer.valueOf(j), Integer.valueOf(i) });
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
/*     */   public static String stripTextFormat(String text) {
/*  40 */     return FORMATTING_CODE.matcher(text).replaceAll("");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isEmpty(@Nullable String text) {
/*  47 */     return StringUtils.isEmpty(text);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String truncate(String text, int maxLength, boolean addEllipsis) {
/*  55 */     if (text.length() <= maxLength) {
/*  56 */       return text;
/*     */     }
/*  58 */     return (addEllipsis && maxLength > 3) ? (text.substring(0, maxLength - 3) + "...") : text.substring(0, maxLength);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static int countLines(String text) {
/*  68 */     if (text.isEmpty()) {
/*  69 */       return 0;
/*     */     }
/*  71 */     Matcher matcher = LINE_BREAK.matcher(text);
/*  72 */     int i = 1;
/*     */     
/*  74 */     while (matcher.find()) {
/*  75 */       i++;
/*     */     }
/*     */     
/*  78 */     return i;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean endsWithLineBreak(String text) {
/*  88 */     return ENDS_WITH_LINE_BREAK.matcher(text).find();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String truncateChat(String text) {
/*  97 */     return truncate(text, 256, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static boolean isValidChar(char c) {
/* 106 */     return (c != '§' && c >= ' ' && c != '');
/*     */   }
/*     */   
/*     */   public static boolean isValidPlayerName(String name) {
/* 110 */     return (name.length() > 16) ? false : name.chars().filter(c -> (c <= 32 || c >= 127)).findAny().isEmpty();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String stripInvalidChars(String string) {
/* 118 */     return stripInvalidChars(string, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String stripInvalidChars(String string, boolean allowLinebreak) {
/* 126 */     StringBuilder stringBuilder = new StringBuilder();
/*     */     
/* 128 */     for (char c : string.toCharArray()) {
/* 129 */       if (isValidChar(c)) {
/* 130 */         stringBuilder.append(c);
/* 131 */       } else if (allowLinebreak && c == '\n') {
/* 132 */         stringBuilder.append(c);
/*     */       } 
/*     */     } 
/*     */     
/* 136 */     return stringBuilder.toString();
/*     */   }
/*     */   
/*     */   public static boolean isWhitespace(int c) {
/* 140 */     return (Character.isWhitespace(c) || Character.isSpaceChar(c));
/*     */   }
/*     */   
/*     */   public static boolean isBlank(@Nullable String string) {
/* 144 */     return (string == null || string.isEmpty()) ? true : string.chars().allMatch(StringHelper::isWhitespace);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\StringHelper.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */