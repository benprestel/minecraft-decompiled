/*    */ package net.minecraft.util.packrat;
/*    */ 
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import it.unimi.dsi.fastutil.chars.CharList;
/*    */ import java.util.stream.Collectors;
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
/*    */ public abstract class CharacterLiteral
/*    */   implements Term<StringReader>
/*    */ {
/*    */   private final CursorExceptionType<CommandSyntaxException> exception;
/*    */   private final Suggestable<StringReader> suggestions;
/*    */   
/*    */   public CharacterLiteral(CharList values) {
/* 43 */     String string = values.intStream().<CharSequence>mapToObj(Character::toString).collect(Collectors.joining("|"));
/* 44 */     this.exception = CursorExceptionType.create(CommandSyntaxException.BUILT_IN_EXCEPTIONS.literalIncorrect(), String.valueOf(string));
/* 45 */     this.suggestions = (state -> charList.intStream().mapToObj(Character::toString));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean matches(ParsingState<StringReader> state, ParseResults results, Cut cut) {
/* 50 */     ((StringReader)state.getReader()).skipWhitespace();
/* 51 */     int i = state.getCursor();
/* 52 */     if (!((StringReader)state.getReader()).canRead() || !accepts(((StringReader)state.getReader()).read())) {
/*    */ 
/*    */       
/* 55 */       state.getErrors().add(i, this.suggestions, this.exception);
/* 56 */       return false;
/*    */     } 
/*    */     return true;
/*    */   }
/*    */   
/*    */   protected abstract boolean accepts(char paramChar);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\packrat\Literals$CharacterLiteral.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */