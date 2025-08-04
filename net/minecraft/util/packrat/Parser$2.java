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
/*    */ class null
/*    */   implements Parser<T>
/*    */ {
/*    */   null(Parser parser, Parser parser2, Codec codec, DynamicOps dynamicOps, DynamicCommandExceptionType dynamicCommandExceptionType) {}
/*    */   
/*    */   public T parse(StringReader reader) throws CommandSyntaxException {
/* 37 */     int i = reader.getCursor();
/* 38 */     O object = this.field_57538.parse(reader);
/* 39 */     DataResult<T> dataResult = this.field_57539.parse(this.field_57540, object);
/* 40 */     return (T)dataResult.getOrThrow(error -> {
/*    */           stringReader.setCursor(i);
/*    */           return dynamicCommandExceptionType.createWithContext((ImmutableStringReader)stringReader, error);
/*    */         });
/*    */   }
/*    */ 
/*    */   
/*    */   public CompletableFuture<Suggestions> listSuggestions(SuggestionsBuilder builder) {
/* 48 */     return this.field_57542.listSuggestions(builder);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\packrat\Parser$2.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */