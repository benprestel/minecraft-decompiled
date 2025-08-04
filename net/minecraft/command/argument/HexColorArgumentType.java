/*    */ package net.minecraft.command.argument;
/*    */ 
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.StringReader;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*    */ import com.mojang.brigadier.suggestion.Suggestions;
/*    */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*    */ import java.util.Arrays;
/*    */ import java.util.Collection;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.command.CommandSource;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ 
/*    */ public class HexColorArgumentType
/*    */   implements ArgumentType<Integer>
/*    */ {
/* 22 */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "F00", "FF0000" }); static { INVALID_HEX_COLOR_EXCEPTION = new DynamicCommandExceptionType(hexColor -> Text.stringifiedTranslatable("argument.hexcolor.invalid", new Object[] { hexColor })); }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final DynamicCommandExceptionType INVALID_HEX_COLOR_EXCEPTION;
/*    */   
/*    */   public static HexColorArgumentType hexColor() {
/* 29 */     return new HexColorArgumentType();
/*    */   }
/*    */   
/*    */   public static Integer getArgbColor(CommandContext<ServerCommandSource> context, String hex) {
/* 33 */     return (Integer)context.getArgument(hex, Integer.class);
/*    */   }
/*    */   
/*    */   public Integer parse(StringReader stringReader) throws CommandSyntaxException {
/* 37 */     String string = stringReader.readUnquotedString();
/*    */     
/* 39 */     switch (string.length()) {
/*    */       case 3:
/*    */       
/*    */ 
/*    */       
/*    */       case 6:
/*    */       
/*    */     } 
/*    */     
/* 48 */     throw INVALID_HEX_COLOR_EXCEPTION.createWithContext(stringReader, string);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
/* 54 */     return CommandSource.suggestMatching(EXAMPLES, builder);
/*    */   }
/*    */ 
/*    */   
/*    */   public Collection<String> getExamples() {
/* 59 */     return EXAMPLES;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\HexColorArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */