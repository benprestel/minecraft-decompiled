/*    */ package net.minecraft.util.packrat;
/*    */ 
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.suggestion.Suggestions;
/*    */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import java.util.function.Function;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   implements Parser<S>
/*    */ {
/*    */   null(Parser parser, Function function) {}
/*    */   
/*    */   public S parse(StringReader reader) throws CommandSyntaxException {
/* 23 */     return (S)this.field_57536.apply(this.field_57537.parse(reader));
/*    */   }
/*    */ 
/*    */   
/*    */   public CompletableFuture<Suggestions> listSuggestions(SuggestionsBuilder builder) {
/* 28 */     return this.field_57537.listSuggestions(builder);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraf\\util\packrat\Parser$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */