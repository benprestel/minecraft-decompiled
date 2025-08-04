/*    */ package net.minecraft.util.packrat;
/*    */ 
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public abstract class NumeralParsingRule
/*    */   implements ParsingRule<StringReader, String>
/*    */ {
/*    */   private final CursorExceptionType<CommandSyntaxException> invalidCharException;
/*    */   private final CursorExceptionType<CommandSyntaxException> unexpectedUnderscoreException;
/*    */   
/*    */   public NumeralParsingRule(CursorExceptionType<CommandSyntaxException> invalidCharException, CursorExceptionType<CommandSyntaxException> unexpectedUnderscoreException) {
/* 14 */     this.invalidCharException = invalidCharException;
/* 15 */     this.unexpectedUnderscoreException = unexpectedUnderscoreException;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public String parse(ParsingState<StringReader> parsingState) {
/* 20 */     StringReader stringReader = parsingState.getReader();
/* 21 */     stringReader.skipWhitespace();
/* 22 */     String string = stringReader.getString();
/* 23 */     int i = stringReader.getCursor();
/* 24 */     int j = i;
/*    */     
/* 26 */     while (j < string.length() && accepts(string.charAt(j))) {
/* 27 */       j++;
/*    */     }
/*    */     
/* 30 */     int k = j - i;
/* 31 */     if (k == 0) {
/* 32 */       parsingState.getErrors().add(parsingState.getCursor(), this.invalidCharException);
/* 33 */       return null;
/* 34 */     }  if (string.charAt(i) == '_' || string.charAt(j - 1) == '_')
/*    */     
/*    */     { 
/*    */       
/* 38 */       parsingState.getErrors().add(parsingState.getCursor(), this.unexpectedUnderscoreException);
/* 39 */       return null; }  stringReader.setCursor(j); return string.substring(i, j);
/*    */   }
/*    */   
/*    */   protected abstract boolean accepts(char paramChar);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\packrat\NumeralParsingRule.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */