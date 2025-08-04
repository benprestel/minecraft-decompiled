/*    */ package net.minecraft.text;
/*    */ 
/*    */ import java.util.Locale;
/*    */ 
/*    */ public class TranslationException extends IllegalArgumentException {
/*    */   public TranslationException(TranslatableTextContent text, String message) {
/*  7 */     super(String.format(Locale.ROOT, "Error parsing: %s: %s", new Object[] { text, message }));
/*    */   }
/*    */   
/*    */   public TranslationException(TranslatableTextContent text, int index) {
/* 11 */     super(String.format(Locale.ROOT, "Invalid index %d requested for %s", new Object[] { Integer.valueOf(index), text }));
/*    */   }
/*    */   
/*    */   public TranslationException(TranslatableTextContent text, Throwable cause) {
/* 15 */     super(String.format(Locale.ROOT, "Error while parsing: %s", new Object[] { text }), cause);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\text\TranslationException.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */