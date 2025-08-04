/*    */ package net.minecraft.server.dedicated.command;
/*    */ import com.mojang.brigadier.CommandDispatcher;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.arguments.IntegerArgumentType;
/*    */ import com.mojang.brigadier.arguments.StringArgumentType;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*    */ import java.util.Collection;
/*    */ import java.util.List;
/*    */ import net.minecraft.command.argument.EntityArgumentType;
/*    */ import net.minecraft.server.command.CommandManager;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class TransferCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 21 */     dispatcher.register(
/* 22 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("transfer")
/* 23 */         .requires((Predicate)CommandManager.requirePermissionLevel(3)))
/* 24 */         .then((
/* 25 */           (RequiredArgumentBuilder)CommandManager.argument("hostname", (ArgumentType)StringArgumentType.string())
/*    */ 
/*    */           
/* 28 */           .executes(context -> executeTransfer((ServerCommandSource)context.getSource(), StringArgumentType.getString(context, "hostname"), 25565, List.of(((ServerCommandSource)context.getSource()).getPlayerOrThrow()))))
/*    */ 
/*    */           
/* 31 */           .then((
/* 32 */             (RequiredArgumentBuilder)CommandManager.argument("port", (ArgumentType)IntegerArgumentType.integer(1, 65535))
/*    */ 
/*    */             
/* 35 */             .executes(context -> executeTransfer((ServerCommandSource)context.getSource(), StringArgumentType.getString(context, "hostname"), IntegerArgumentType.getInteger(context, "port"), List.of(((ServerCommandSource)context.getSource()).getPlayerOrThrow()))))
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */             
/* 41 */             .then(
/* 42 */               CommandManager.argument("players", (ArgumentType)EntityArgumentType.players())
/*    */ 
/*    */               
/* 45 */               .executes(context -> executeTransfer((ServerCommandSource)context.getSource(), StringArgumentType.getString(context, "hostname"), IntegerArgumentType.getInteger(context, "port"), EntityArgumentType.getPlayers(context, "players")))))));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static final SimpleCommandExceptionType NO_PLAYERS_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.transfer.error.no_players"));
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static int executeTransfer(ServerCommandSource source, String host, int port, Collection<ServerPlayerEntity> players) throws CommandSyntaxException {
/* 58 */     if (players.isEmpty()) {
/* 59 */       throw NO_PLAYERS_EXCEPTION.create();
/*    */     }
/* 61 */     for (ServerPlayerEntity serverPlayerEntity : players) {
/* 62 */       serverPlayerEntity.networkHandler.sendPacket((Packet)new ServerTransferS2CPacket(host, port));
/*    */     }
/*    */     
/* 65 */     if (players.size() == 1) {
/*    */       
/* 67 */       source.sendFeedback(() -> Text.translatable("commands.transfer.success.single", new Object[] { ((ServerPlayerEntity)collection.iterator().next()).getDisplayName(), string, Integer.valueOf(i) }), true);
/*    */     } else {
/*    */       
/* 70 */       source.sendFeedback(() -> Text.translatable("commands.transfer.success.multiple", new Object[] { Integer.valueOf(collection.size()), string, Integer.valueOf(i) }), true);
/*    */     } 
/*    */     
/* 73 */     return players.size();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\dedicated\command\TransferCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */