/*    */ package net.minecraft.util.packrat;
/*    */ 
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import it.unimi.dsi.fastutil.chars.CharList;
/*    */ import java.util.stream.Collectors;
/*    */ import java.util.stream.Stream;
/*    */ 
/*    */ public interface Literals {
/*    */   static Term<StringReader> string(String string) {
/* 11 */     return new StringLiteral(string);
/*    */   }
/*    */   
/*    */   static Term<StringReader> character(char c) {
/* 15 */     return new CharacterLiteral(CharList.of(c), c)
/*    */       {
/*    */         protected boolean accepts(char c) {
/* 18 */           return (this.field_57551 == c);
/*    */         }
/*    */       };
/*    */   }
/*    */   
/*    */   static Term<StringReader> character(char c1, char c2) {
/* 24 */     return new CharacterLiteral(CharList.of(c1, c2), c1, c2)
/*    */       {
/*    */         protected boolean accepts(char c) {
/* 27 */           return (c == this.field_57552 || c == this.field_57553);
/*    */         }
/*    */       };
/*    */   }
/*    */   
/*    */   static StringReader createReader(String string, int cursor) {
/* 33 */     StringReader stringReader = new StringReader(string);
/* 34 */     stringReader.setCursor(cursor);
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
/* 88 */     return stringReader; } public static abstract class CharacterLiteral implements Term<StringReader> { private final CursorExceptionType<CommandSyntaxException> exception; private final Suggestable<StringReader> suggestions; public CharacterLiteral(CharList values) { String string = values.intStream().<CharSequence>mapToObj(Character::toString).collect(Collectors.joining("|")); this.exception = CursorExceptionType.create(CommandSyntaxException.BUILT_IN_EXCEPTIONS.literalIncorrect(), String.valueOf(string)); this.suggestions = (state -> charList.intStream().mapToObj(Character::toString)); } public boolean matches(ParsingState<StringReader> state, ParseResults results, Cut cut) { ((StringReader)state.getReader()).skipWhitespace(); int i = state.getCursor(); if (!((StringReader)state.getReader()).canRead() || !accepts(((StringReader)state.getReader()).read())) { state.getErrors().add(i, this.suggestions, this.exception); return false; }  return true; } protected abstract boolean accepts(char param1Char); } public static final class StringLiteral implements Term<StringReader> { public String toString() { return "terminal[" + this.value + "]"; }
/*    */ 
/*    */     
/*    */     private final String value;
/*    */     private final CursorExceptionType<CommandSyntaxException> exception;
/*    */     private final Suggestable<StringReader> suggestions;
/*    */     
/*    */     public StringLiteral(String value) {
/*    */       this.value = value;
/*    */       this.exception = CursorExceptionType.create(CommandSyntaxException.BUILT_IN_EXCEPTIONS.literalIncorrect(), value);
/*    */       this.suggestions = (state -> Stream.of(string));
/*    */     }
/*    */     
/*    */     public boolean matches(ParsingState<StringReader> state, ParseResults results, Cut cut) {
/*    */       ((StringReader)state.getReader()).skipWhitespace();
/*    */       int i = state.getCursor();
/*    */       String string = ((StringReader)state.getReader()).readUnquotedString();
/*    */       if (!string.equals(this.value)) {
/*    */         state.getErrors().add(i, this.suggestions, this.exception);
/*    */         return false;
/*    */       } 
/*    */       return true;
/*    */     } }
/*    */ 
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\packrat\Literals.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */