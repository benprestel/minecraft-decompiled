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
/*    */ import net.minecraft.util.Formatting;
/*    */ 
/*    */ public class ColorArgumentType
/*    */   implements ArgumentType<Formatting> {
/* 21 */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "red", "green" }); static { INVALID_COLOR_EXCEPTION = new DynamicCommandExceptionType(color -> Text.stringifiedTranslatable("argument.color.invalid", new Object[] { color })); }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final DynamicCommandExceptionType INVALID_COLOR_EXCEPTION;
/*    */   
/*    */   public static ColorArgumentType color() {
/* 28 */     return new ColorArgumentType();
/*    */   }
/*    */   
/*    */   public static Formatting getColor(CommandContext<ServerCommandSource> context, String name) {
/* 32 */     return (Formatting)context.getArgument(name, Formatting.class);
/*    */   }
/*    */   
/*    */   public Formatting parse(StringReader stringReader) throws CommandSyntaxException {
/* 36 */     String string = stringReader.readUnquotedString();
/* 37 */     Formatting formatting = Formatting.byName(string);
/* 38 */     if (formatting == null || formatting.isModifier())
/*    */     {
/*    */       
/* 41 */       throw INVALID_COLOR_EXCEPTION.createWithContext(stringReader, string);
/*    */     }
/*    */     return formatting;
/*    */   }
/*    */   
/*    */   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
/* 47 */     return CommandSource.suggestMatching(Formatting.getNames(true, false), builder);
/*    */   }
/*    */ 
/*    */   
/*    */   public Collection<String> getExamples() {
/* 52 */     return EXAMPLES;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\ColorArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */