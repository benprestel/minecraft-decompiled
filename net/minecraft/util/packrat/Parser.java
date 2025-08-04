/*    */ package net.minecraft.util.packrat;
/*    */ 
/*    */ import com.mojang.brigadier.ImmutableStringReader;
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*    */ import com.mojang.brigadier.suggestion.Suggestions;
/*    */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*    */ import com.mojang.serialization.Codec;
/*    */ import com.mojang.serialization.DataResult;
/*    */ import com.mojang.serialization.DynamicOps;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import java.util.function.Function;
/*    */ 
/*    */ public interface Parser<T>
/*    */ {
/*    */   T parse(StringReader paramStringReader) throws CommandSyntaxException;
/*    */   
/*    */   default <S> Parser<S> map(Function<T, S> mapper) {
/* 20 */     return new Parser<S>(this, mapper)
/*    */       {
/*    */         public S parse(StringReader reader) throws CommandSyntaxException {
/* 23 */           return (S)this.field_57536.apply(this.field_57537.parse(reader));
/*    */         }
/*    */ 
/*    */         
/*    */         public CompletableFuture<Suggestions> listSuggestions(SuggestionsBuilder builder) {
/* 28 */           return this.field_57537.listSuggestions(builder);
/*    */         }
/*    */       };
/*    */   }
/*    */   CompletableFuture<Suggestions> listSuggestions(SuggestionsBuilder paramSuggestionsBuilder);
/*    */   default <T, O> Parser<T> withDecoding(DynamicOps<O> ops, Parser<O> encodedParser, Codec<T> codec, DynamicCommandExceptionType invalidDataError) {
/* 34 */     return new Parser<T>(this, encodedParser, codec, ops, invalidDataError)
/*    */       {
/*    */         public T parse(StringReader reader) throws CommandSyntaxException {
/* 37 */           int i = reader.getCursor();
/* 38 */           O object = this.field_57538.parse(reader);
/* 39 */           DataResult<T> dataResult = this.field_57539.parse(this.field_57540, object);
/* 40 */           return (T)dataResult.getOrThrow(error -> {
/*    */                 stringReader.setCursor(i);
/*    */                 return dynamicCommandExceptionType.createWithContext((ImmutableStringReader)stringReader, error);
/*    */               });
/*    */         }
/*    */ 
/*    */         
/*    */         public CompletableFuture<Suggestions> listSuggestions(SuggestionsBuilder builder) {
/* 48 */           return this.field_57542.listSuggestions(builder);
/*    */         }
/*    */       };
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\packrat\Parser.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */