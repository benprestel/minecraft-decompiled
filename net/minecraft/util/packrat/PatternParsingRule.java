/*    */ package net.minecraft.util.packrat;
/*    */ 
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import java.util.regex.Matcher;
/*    */ import java.util.regex.Pattern;
/*    */ 
/*    */ public final class PatternParsingRule implements ParsingRule<StringReader, String> {
/*    */   private final Pattern pattern;
/*    */   private final CursorExceptionType<CommandSyntaxException> exception;
/*    */   
/*    */   public PatternParsingRule(Pattern pattern, CursorExceptionType<CommandSyntaxException> exception) {
/* 13 */     this.pattern = pattern;
/* 14 */     this.exception = exception;
/*    */   }
/*    */   
/*    */   public String parse(ParsingState<StringReader> parsingState) {
/* 18 */     StringReader stringReader = parsingState.getReader();
/* 19 */     String string = stringReader.getString();
/* 20 */     Matcher matcher = this.pattern.matcher(string).region(stringReader.getCursor(), string.length());
/* 21 */     if (!matcher.lookingAt()) {
/* 22 */       parsingState.getErrors().add(parsingState.getCursor(), this.exception);
/* 23 */       return null;
/*    */     } 
/* 25 */     stringReader.setCursor(matcher.end());
/* 26 */     return matcher.group(0);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\packrat\PatternParsingRule.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */