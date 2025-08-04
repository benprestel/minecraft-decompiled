/*    */ package net.minecraft.util.packrat;
/*    */ 
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public abstract class TokenParsingRule implements ParsingRule<StringReader, String> {
/*    */   private final int minLength;
/*    */   private final int maxLength;
/*    */   private final CursorExceptionType<CommandSyntaxException> tooShortException;
/*    */   
/*    */   public TokenParsingRule(int minLength, CursorExceptionType<CommandSyntaxException> tooShortException) {
/* 13 */     this(minLength, 2147483647, tooShortException);
/*    */   }
/*    */   
/*    */   public TokenParsingRule(int minLength, int maxLength, CursorExceptionType<CommandSyntaxException> tooShortException) {
/* 17 */     this.minLength = minLength;
/* 18 */     this.maxLength = maxLength;
/* 19 */     this.tooShortException = tooShortException;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public String parse(ParsingState<StringReader> parsingState) {
/* 24 */     StringReader stringReader = parsingState.getReader();
/* 25 */     String string = stringReader.getString();
/* 26 */     int i = stringReader.getCursor();
/* 27 */     int j = i;
/*    */     
/* 29 */     while (j < string.length() && isValidChar(string.charAt(j)) && j - i < this.maxLength) {
/* 30 */       j++;
/*    */     }
/*    */     
/* 33 */     int k = j - i;
/* 34 */     if (k < this.minLength) {
/* 35 */       parsingState.getErrors().add(parsingState.getCursor(), this.tooShortException);
/* 36 */       return null;
/*    */     } 
/* 38 */     stringReader.setCursor(j);
/* 39 */     return string.substring(i, j);
/*    */   }
/*    */   
/*    */   protected abstract boolean isValidChar(char paramChar);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\packrat\TokenParsingRule.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */