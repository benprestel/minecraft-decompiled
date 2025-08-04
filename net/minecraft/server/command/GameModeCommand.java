/*    */ package net.minecraft.server.command;
/*    */ import com.mojang.brigadier.CommandDispatcher;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import java.util.Collection;
/*    */ import java.util.Collections;
/*    */ import net.minecraft.command.argument.EntityArgumentType;
/*    */ import net.minecraft.command.argument.GameModeArgumentType;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.text.MutableText;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.world.GameMode;
/*    */ 
/*    */ public class GameModeCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 18 */     dispatcher.register(
/* 19 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("gamemode")
/* 20 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/* 21 */         .then((
/* 22 */           (RequiredArgumentBuilder)CommandManager.<T>argument("gamemode", (ArgumentType<T>)GameModeArgumentType.gameMode())
/*    */           
/* 24 */           .executes(context -> execute(context, Collections.singleton(((ServerCommandSource)context.getSource()).getPlayerOrThrow()), GameModeArgumentType.getGameMode(context, "gamemode"))))
/*    */           
/* 26 */           .then(
/* 27 */             CommandManager.<T>argument("target", (ArgumentType<T>)EntityArgumentType.players())
/* 28 */             .executes(context -> execute(context, EntityArgumentType.getPlayers(context, "target"), GameModeArgumentType.getGameMode(context, "gamemode"))))));
/*    */   }
/*    */ 
/*    */   
/*    */   public static final int REQUIRED_PERMISSION_LEVEL = 2;
/*    */   
/*    */   private static void sendFeedback(ServerCommandSource source, ServerPlayerEntity player, GameMode gameMode) {
/* 35 */     MutableText mutableText = Text.translatable("gameMode." + gameMode.getId());
/* 36 */     if (source.getEntity() == player) {
/* 37 */       source.sendFeedback(() -> Text.translatable("commands.gamemode.success.self", new Object[] { text }), true);
/*    */     } else {
/* 39 */       if (source.getWorld().getGameRules().getBoolean(GameRules.SEND_COMMAND_FEEDBACK)) {
/* 40 */         player.sendMessage((Text)Text.translatable("gameMode.changed", new Object[] { mutableText }));
/*    */       }
/*    */       
/* 43 */       source.sendFeedback(() -> Text.translatable("commands.gamemode.success.other", new Object[] { serverPlayerEntity.getDisplayName(), text }), true);
/*    */     } 
/*    */   }
/*    */   
/*    */   private static int execute(CommandContext<ServerCommandSource> context, Collection<ServerPlayerEntity> targets, GameMode gameMode) {
/* 48 */     int i = 0;
/*    */     
/* 50 */     for (ServerPlayerEntity serverPlayerEntity : targets) {
/* 51 */       if (execute((ServerCommandSource)context.getSource(), serverPlayerEntity, gameMode)) {
/* 52 */         i++;
/*    */       }
/*    */     } 
/*    */     
/* 56 */     return i;
/*    */   }
/*    */   
/*    */   public static void execute(ServerPlayerEntity target, GameMode gameMode) {
/* 60 */     execute(target.getCommandSource(), target, gameMode);
/*    */   }
/*    */   
/*    */   private static boolean execute(ServerCommandSource source, ServerPlayerEntity target, GameMode gameMode) {
/* 64 */     if (target.changeGameMode(gameMode)) {
/* 65 */       sendFeedback(source, target, gameMode);
/* 66 */       return true;
/*    */     } 
/* 68 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\GameModeCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */