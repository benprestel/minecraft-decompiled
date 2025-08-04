/*    */ package net.minecraft.util.packrat;
/*    */ 
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import java.util.stream.Stream;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class StringLiteral
/*    */   implements Term<StringReader>
/*    */ {
/*    */   private final String value;
/*    */   private final CursorExceptionType<CommandSyntaxException> exception;
/*    */   private final Suggestable<StringReader> suggestions;
/*    */   
/*    */   public StringLiteral(String value) {
/* 69 */     this.value = value;
/* 70 */     this.exception = CursorExceptionType.create(CommandSyntaxException.BUILT_IN_EXCEPTIONS.literalIncorrect(), value);
/* 71 */     this.suggestions = (state -> Stream.of(string));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean matches(ParsingState<StringReader> state, ParseResults results, Cut cut) {
/* 76 */     ((StringReader)state.getReader()).skipWhitespace();
/* 77 */     int i = state.getCursor();
/* 78 */     String string = ((StringReader)state.getReader()).readUnquotedString();
/* 79 */     if (!string.equals(this.value)) {
/* 80 */       state.getErrors().add(i, this.suggestions, this.exception);
/* 81 */       return false;
/*    */     } 
/* 83 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 88 */     return "terminal[" + this.value + "]";
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\packrat\Literals$StringLiteral.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */