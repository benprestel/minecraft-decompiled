/*    */ package net.minecraft.util.packrat;
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*    */ import java.util.List;
/*    */ import java.util.Optional;
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.command.CommandSource;
/*    */ 
/*    */ public final class PackratParser<T> extends Record implements Parser<T> {
/*    */   private final ParsingRules<StringReader> rules;
/*    */   private final ParsingRuleEntry<StringReader, T> top;
/*    */   
/*    */   public PackratParser(ParsingRules<StringReader> parsingRules, ParsingRuleEntry<StringReader, T> parsingRuleEntry) {
/* 15 */     parsingRules.ensureBound();
/* 16 */     this.rules = parsingRules; this.top = parsingRuleEntry;
/*    */   }
/*    */ 
/*    */   
/*    */   public Optional<T> startParsing(ParsingState<StringReader> state) {
/* 21 */     return state.startParsing(this.top);
/*    */   }
/*    */ 
/*    */   
/*    */   public T parse(StringReader reader) throws CommandSyntaxException {
/* 26 */     ParseErrorList.Impl<StringReader> impl = new ParseErrorList.Impl<>();
/* 27 */     ReaderBackedParsingState readerBackedParsingState = new ReaderBackedParsingState(impl, reader);
/* 28 */     Optional<T> optional = startParsing(readerBackedParsingState);
/* 29 */     if (optional.isPresent()) {
/* 30 */       return optional.get();
/*    */     }
/* 32 */     List<ParseError<StringReader>> list = impl.getErrors();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 39 */     List<Exception> list2 = list.stream().mapMulti((error, callback) -> { Object object = error.reason(); if (object instanceof CursorExceptionType) { CursorExceptionType<?> cursorExceptionType = (CursorExceptionType)object; callback.accept(cursorExceptionType.create(stringReader.getString(), error.cursor())); } else { object = error.reason(); if (object instanceof Exception) { Exception exception = (Exception)object; callback.accept(exception); }  }  }).toList();
/*    */     
/* 41 */     for (Exception exception : list2) {
/* 42 */       if (exception instanceof CommandSyntaxException) { CommandSyntaxException commandSyntaxException = (CommandSyntaxException)exception;
/* 43 */         throw commandSyntaxException; }
/*    */     
/*    */     } 
/*    */     
/* 47 */     if (list2.size() == 1) { RuntimeException runtimeException = (RuntimeException)list2.get(0); if (runtimeException instanceof RuntimeException) { RuntimeException runtimeException1 = runtimeException;
/* 48 */         throw runtimeException1; }
/*    */        }
/* 50 */      throw new IllegalStateException("Failed to parse: " + (String)list.stream().map(ParseError::toString).collect(Collectors.joining(", ")));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public CompletableFuture<Suggestions> listSuggestions(SuggestionsBuilder builder) {
/* 57 */     StringReader stringReader = new StringReader(builder.getInput());
/* 58 */     stringReader.setCursor(builder.getStart());
/* 59 */     ParseErrorList.Impl<StringReader> impl = new ParseErrorList.Impl<>();
/* 60 */     ReaderBackedParsingState readerBackedParsingState = new ReaderBackedParsingState(impl, stringReader);
/* 61 */     startParsing(readerBackedParsingState);
/* 62 */     List<ParseError<StringReader>> list = impl.getErrors();
/* 63 */     if (list.isEmpty()) {
/* 64 */       return builder.buildFuture();
/*    */     }
/* 66 */     SuggestionsBuilder suggestionsBuilder = builder.createOffset(impl.getCursor());
/*    */     
/* 68 */     for (ParseError<StringReader> parseError : list) {
/* 69 */       Suggestable<StringReader> suggestable = parseError.suggestions(); if (suggestable instanceof IdentifierSuggestable) { IdentifierSuggestable identifierSuggestable = (IdentifierSuggestable)suggestable;
/* 70 */         CommandSource.suggestIdentifiers(identifierSuggestable.possibleIds(), suggestionsBuilder); continue; }
/*    */       
/* 72 */       CommandSource.suggestMatching(parseError.suggestions().possibleValues(readerBackedParsingState), suggestionsBuilder);
/*    */     } 
/*    */ 
/*    */     
/* 76 */     return suggestionsBuilder.buildFuture();
/*    */   }
/*    */   
/*    */   public final String toString() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> toString : (Lnet/minecraft/util/packrat/PackratParser;)Ljava/lang/String;
/*    */     //   6: areturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/packrat/PackratParser;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/util/packrat/PackratParser<TT;>;
/*    */   }
/*    */   
/*    */   public final int hashCode() {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/util/packrat/PackratParser;)I
/*    */     //   6: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	7	0	this	Lnet/minecraft/util/packrat/PackratParser;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	7	0	this	Lnet/minecraft/util/packrat/PackratParser<TT;>;
/*    */   }
/*    */   
/*    */   public final boolean equals(Object object) {
/*    */     // Byte code:
/*    */     //   0: aload_0
/*    */     //   1: aload_1
/*    */     //   2: <illegal opcode> equals : (Lnet/minecraft/util/packrat/PackratParser;Ljava/lang/Object;)Z
/*    */     //   7: ireturn
/*    */     // Local variable table:
/*    */     //   start	length	slot	name	descriptor
/*    */     //   0	8	0	this	Lnet/minecraft/util/packrat/PackratParser;
/*    */     //   0	8	1	object	Ljava/lang/Object;
/*    */     // Local variable type table:
/*    */     //   start	length	slot	name	signature
/*    */     //   0	8	0	this	Lnet/minecraft/util/packrat/PackratParser<TT;>;
/*    */   }
/*    */   
/*    */   public ParsingRules<StringReader> rules() {
/*    */     return this.rules;
/*    */   }
/*    */   
/*    */   public ParsingRuleEntry<StringReader, T> top() {
/*    */     return this.top;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\packrat\PackratParser.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */