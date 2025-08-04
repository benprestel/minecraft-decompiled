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
/*    */ import java.util.stream.Collectors;
/*    */ import java.util.stream.Stream;
/*    */ import net.minecraft.command.CommandSource;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.world.GameMode;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class GameModeArgumentType
/*    */   implements ArgumentType<GameMode>
/*    */ {
/* 26 */   private static final Collection<String> EXAMPLES = (Collection<String>)Stream.<GameMode>of(new GameMode[] { GameMode.SURVIVAL, GameMode.CREATIVE }).map(GameMode::getId).collect(Collectors.toList()); private static final GameMode[] VALUES = GameMode.values(); static { INVALID_GAME_MODE_EXCEPTION = new DynamicCommandExceptionType(gameMode -> Text.stringifiedTranslatable("argument.gamemode.invalid", new Object[] { gameMode })); }
/*    */   
/*    */   private static final DynamicCommandExceptionType INVALID_GAME_MODE_EXCEPTION;
/*    */   public GameMode parse(StringReader stringReader) throws CommandSyntaxException {
/* 30 */     String string = stringReader.readUnquotedString();
/* 31 */     GameMode gameMode = GameMode.byId(string, null);
/* 32 */     if (gameMode == null) {
/* 33 */       throw INVALID_GAME_MODE_EXCEPTION.createWithContext(stringReader, string);
/*    */     }
/* 35 */     return gameMode;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
/* 41 */     if (context.getSource() instanceof CommandSource)
/* 42 */       return CommandSource.suggestMatching(Arrays.<GameMode>stream(VALUES).map(GameMode::getId), builder); 
/* 43 */     return Suggestions.empty();
/*    */   }
/*    */ 
/*    */   
/*    */   public Collection<String> getExamples() {
/* 48 */     return EXAMPLES;
/*    */   }
/*    */   
/*    */   public static GameModeArgumentType gameMode() {
/* 52 */     return new GameModeArgumentType();
/*    */   }
/*    */   
/*    */   public static GameMode getGameMode(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException {
/* 56 */     return (GameMode)context.getArgument(name, GameMode.class);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\GameModeArgumentType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */