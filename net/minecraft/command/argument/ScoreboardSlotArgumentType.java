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
/*    */ import net.minecraft.scoreboard.ScoreboardDisplaySlot;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class ScoreboardSlotArgumentType
/*    */   implements ArgumentType<ScoreboardDisplaySlot> {
/* 21 */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "sidebar", "foo.bar" }); static { INVALID_SLOT_EXCEPTION = new DynamicCommandExceptionType(name -> Text.stringifiedTranslatable("argument.scoreboardDisplaySlot.invalid", new Object[] { name })); }
/*    */ 
/*    */ 
/*    */   
/*    */   public static final DynamicCommandExceptionType INVALID_SLOT_EXCEPTION;
/*    */   
/*    */   public static ScoreboardSlotArgumentType scoreboardSlot() {
/* 28 */     return new ScoreboardSlotArgumentType();
/*    */   }
/*    */   
/*    */   public static ScoreboardDisplaySlot getScoreboardSlot(CommandContext<ServerCommandSource> context, String name) {
/* 32 */     return (ScoreboardDisplaySlot)context.getArgument(name, ScoreboardDisplaySlot.class);
/*    */   }
/*    */   
/*    */   public ScoreboardDisplaySlot parse(StringReader stringReader) throws CommandSyntaxException {
/* 36 */     String string = stringReader.readUnquotedString();
/* 37 */     ScoreboardDisplaySlot scoreboardDisplaySlot = (ScoreboardDisplaySlot)ScoreboardDisplaySlot.CODEC.byId(string);
/* 38 */     if (scoreboardDisplaySlot == null) {
/* 39 */       throw INVALID_SLOT_EXCEPTION.createWithContext(stringReader, string);
/*    */     }
/* 41 */     return scoreboardDisplaySlot;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
/* 47 */     return CommandSource.suggestMatching(Arrays.<ScoreboardDisplaySlot>stream(ScoreboardDisplaySlot.values()).map(ScoreboardDisplaySlot::asString), builder);
/*    */   }
/*    */ 
/*    */   
/*    */   public Collection<String> getExamples() {
/* 52 */     return EXAMPLES;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\ScoreboardSlotArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */