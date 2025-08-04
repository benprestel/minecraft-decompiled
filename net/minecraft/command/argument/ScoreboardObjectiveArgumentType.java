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
/*    */ import net.minecraft.scoreboard.ScoreboardObjective;
/*    */ import net.minecraft.scoreboard.ServerScoreboard;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class ScoreboardObjectiveArgumentType
/*    */   implements ArgumentType<String> {
/* 22 */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "foo", "*", "012" }); private static final DynamicCommandExceptionType UNKNOWN_OBJECTIVE_EXCEPTION; static { UNKNOWN_OBJECTIVE_EXCEPTION = new DynamicCommandExceptionType(name -> Text.stringifiedTranslatable("arguments.objective.notFound", new Object[] { name }));
/*    */ 
/*    */     
/* 25 */     READONLY_OBJECTIVE_EXCEPTION = new DynamicCommandExceptionType(name -> Text.stringifiedTranslatable("arguments.objective.readonly", new Object[] { name })); }
/*    */   
/*    */   private static final DynamicCommandExceptionType READONLY_OBJECTIVE_EXCEPTION;
/*    */   public static ScoreboardObjectiveArgumentType scoreboardObjective() {
/* 29 */     return new ScoreboardObjectiveArgumentType();
/*    */   }
/*    */   
/*    */   public static ScoreboardObjective getObjective(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/* 33 */     String string = (String)context.getArgument(name, String.class);
/* 34 */     ServerScoreboard serverScoreboard = ((ServerCommandSource)context.getSource()).getServer().getScoreboard();
/* 35 */     ScoreboardObjective scoreboardObjective = serverScoreboard.getNullableObjective(string);
/* 36 */     if (scoreboardObjective == null) {
/* 37 */       throw UNKNOWN_OBJECTIVE_EXCEPTION.create(string);
/*    */     }
/* 39 */     return scoreboardObjective;
/*    */   }
/*    */ 
/*    */   
/*    */   public static ScoreboardObjective getWritableObjective(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/* 44 */     ScoreboardObjective scoreboardObjective = getObjective(context, name);
/* 45 */     if (scoreboardObjective.getCriterion().isReadOnly()) {
/* 46 */       throw READONLY_OBJECTIVE_EXCEPTION.create(scoreboardObjective.getName());
/*    */     }
/* 48 */     return scoreboardObjective;
/*    */   }
/*    */ 
/*    */   
/*    */   public String parse(StringReader stringReader) throws CommandSyntaxException {
/* 53 */     return stringReader.readUnquotedString();
/*    */   }
/*    */ 
/*    */   
/*    */   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
/* 58 */     S object = (S)context.getSource();
/* 59 */     if (object instanceof ServerCommandSource) { ServerCommandSource serverCommandSource = (ServerCommandSource)object;
/* 60 */       return CommandSource.suggestMatching(serverCommandSource.getServer().getScoreboard().getObjectiveNames(), builder); }
/*    */     
/* 62 */     if (object instanceof CommandSource) { CommandSource commandSource = (CommandSource)object; return commandSource.getCompletions(context); }  return Suggestions.empty();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Collection<String> getExamples() {
/* 68 */     return EXAMPLES;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\ScoreboardObjectiveArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */