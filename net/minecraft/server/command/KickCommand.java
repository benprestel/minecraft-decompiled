/*    */ package net.minecraft.server.command;
/*    */ import com.mojang.brigadier.CommandDispatcher;
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*    */ import java.util.Collection;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.command.argument.EntityArgumentType;
/*    */ import net.minecraft.command.argument.MessageArgumentType;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class KickCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 19 */     dispatcher.register(
/* 20 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("kick")
/* 21 */         .requires((Predicate)CommandManager.requirePermissionLevel(3)))
/* 22 */         .then((
/* 23 */           (RequiredArgumentBuilder)CommandManager.<T>argument("targets", (ArgumentType<T>)EntityArgumentType.players())
/* 24 */           .executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), (Text)Text.translatable("multiplayer.disconnect.kicked"))))
/* 25 */           .then(
/* 26 */             CommandManager.<T>argument("reason", (ArgumentType<T>)MessageArgumentType.message())
/* 27 */             .executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), MessageArgumentType.getMessage(context, "reason"))))));
/*    */   }
/*    */   
/*    */   private static final SimpleCommandExceptionType CANNOT_KICK_OWNER_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.kick.owner.failed"));
/*    */   private static final SimpleCommandExceptionType CANNOT_KICK_SINGLEPLAYER_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.kick.singleplayer.failed"));
/*    */   
/*    */   private static int execute(ServerCommandSource source, Collection<ServerPlayerEntity> targets, Text reason) throws CommandSyntaxException {
/* 34 */     if (!source.getServer().isRemote()) {
/* 35 */       throw CANNOT_KICK_SINGLEPLAYER_EXCEPTION.create();
/*    */     }
/* 37 */     int i = 0;
/*    */     
/* 39 */     for (ServerPlayerEntity serverPlayerEntity : targets) {
/* 40 */       if (source.getServer().isHost(serverPlayerEntity.getGameProfile()))
/* 41 */         continue;  serverPlayerEntity.networkHandler.disconnect(reason);
/* 42 */       source.sendFeedback(() -> Text.translatable("commands.kick.success", new Object[] { serverPlayerEntity.getDisplayName(), text }), true);
/* 43 */       i++;
/*    */     } 
/*    */ 
/*    */     
/* 47 */     if (i == 0) {
/* 48 */       throw CANNOT_KICK_OWNER_EXCEPTION.create();
/*    */     }
/* 50 */     return i;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\KickCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */