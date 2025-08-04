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
/*    */ import net.minecraft.scoreboard.ServerScoreboard;
/*    */ import net.minecraft.scoreboard.Team;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class TeamArgumentType
/*    */   implements ArgumentType<String> {
/* 22 */   private static final Collection<String> EXAMPLES = Arrays.asList(new String[] { "foo", "123" }); static { UNKNOWN_TEAM_EXCEPTION = new DynamicCommandExceptionType(name -> Text.stringifiedTranslatable("team.notFound", new Object[] { name })); }
/*    */   
/*    */   private static final DynamicCommandExceptionType UNKNOWN_TEAM_EXCEPTION;
/*    */   public static TeamArgumentType team() {
/* 26 */     return new TeamArgumentType();
/*    */   }
/*    */   
/*    */   public static Team getTeam(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/* 30 */     String string = (String)context.getArgument(name, String.class);
/* 31 */     ServerScoreboard serverScoreboard = ((ServerCommandSource)context.getSource()).getServer().getScoreboard();
/* 32 */     Team team = serverScoreboard.getTeam(string);
/* 33 */     if (team == null) {
/* 34 */       throw UNKNOWN_TEAM_EXCEPTION.create(string);
/*    */     }
/* 36 */     return team;
/*    */   }
/*    */ 
/*    */   
/*    */   public String parse(StringReader stringReader) throws CommandSyntaxException {
/* 41 */     return stringReader.readUnquotedString();
/*    */   }
/*    */ 
/*    */   
/*    */   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
/* 46 */     if (context.getSource() instanceof CommandSource)
/* 47 */       return CommandSource.suggestMatching(((CommandSource)context.getSource()).getTeamNames(), builder); 
/* 48 */     return Suggestions.empty();
/*    */   }
/*    */ 
/*    */   
/*    */   public Collection<String> getExamples() {
/* 53 */     return EXAMPLES;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\TeamArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */