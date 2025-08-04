/*    */ package net.minecraft.util.packrat;
/*    */ 
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class UnquotedStringParsingRule implements ParsingRule<StringReader, String> {
/*    */   private final int minLength;
/*    */   private final CursorExceptionType<CommandSyntaxException> tooShortException;
/*    */   
/*    */   public UnquotedStringParsingRule(int minLength, CursorExceptionType<CommandSyntaxException> tooShortException) {
/* 12 */     this.minLength = minLength;
/* 13 */     this.tooShortException = tooShortException;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public String parse(ParsingState<StringReader> parsingState) {
/* 18 */     ((StringReader)parsingState.getReader()).skipWhitespace();
/* 19 */     int i = parsingState.getCursor();
/* 20 */     String string = ((StringReader)parsingState.getReader()).readUnquotedString();
/* 21 */     if (string.length() < this.minLength) {
/* 22 */       parsingState.getErrors().add(i, this.tooShortException);
/* 23 */       return null;
/*    */     } 
/* 25 */     return string;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\packrat\UnquotedStringParsingRule.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */