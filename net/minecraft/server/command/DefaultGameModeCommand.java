/*    */ package net.minecraft.server.command;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import net.minecraft.command.argument.GameModeArgumentType;
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.world.GameMode;
/*    */ 
/*    */ public class DefaultGameModeCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 12 */     dispatcher.register(
/* 13 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("defaultgamemode")
/* 14 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/* 15 */         .then(
/* 16 */           CommandManager.<T>argument("gamemode", (ArgumentType<T>)GameModeArgumentType.gameMode())
/* 17 */           .executes(commandContext -> execute((ServerCommandSource)commandContext.getSource(), GameModeArgumentType.getGameMode(commandContext, "gamemode")))));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private static int execute(ServerCommandSource source, GameMode defaultGameMode) {
/* 23 */     int i = 0;
/* 24 */     MinecraftServer minecraftServer = source.getServer();
/* 25 */     minecraftServer.setDefaultGameMode(defaultGameMode);
/* 26 */     GameMode gameMode = minecraftServer.getForcedGameMode();
/* 27 */     if (gameMode != null) {
/* 28 */       for (ServerPlayerEntity serverPlayerEntity : minecraftServer.getPlayerManager().getPlayerList()) {
/* 29 */         if (serverPlayerEntity.changeGameMode(gameMode)) {
/* 30 */           i++;
/*    */         }
/*    */       } 
/*    */     }
/*    */     
/* 35 */     source.sendFeedback(() -> Text.translatable("commands.defaultgamemode.success", new Object[] { gameMode.getTranslatableName() }), true);
/* 36 */     return i;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\DefaultGameModeCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */