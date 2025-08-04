/*    */ package net.minecraft.server.command;
/*    */ import com.mojang.brigadier.CommandDispatcher;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.tree.LiteralCommandNode;
/*    */ import java.util.Collection;
/*    */ import net.minecraft.command.argument.EntityArgumentType;
/*    */ import net.minecraft.command.argument.MessageArgumentType;
/*    */ import net.minecraft.network.message.MessageType;
/*    */ import net.minecraft.network.message.SentMessage;
/*    */ import net.minecraft.network.message.SignedMessage;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ 
/*    */ public class MessageCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 16 */     LiteralCommandNode<ServerCommandSource> literalCommandNode = dispatcher.register(
/* 17 */         (LiteralArgumentBuilder)CommandManager.literal("msg")
/* 18 */         .then(
/* 19 */           CommandManager.<T>argument("targets", (ArgumentType<T>)EntityArgumentType.players())
/* 20 */           .then(CommandManager.<T>argument("message", (ArgumentType<T>)MessageArgumentType.message()).executes(context -> {
/*    */                 Collection<ServerPlayerEntity> collection = EntityArgumentType.getPlayers(context, "targets");
/*    */                 
/*    */                 if (!collection.isEmpty()) {
/*    */                   MessageArgumentType.getSignedMessage(context, "message", ());
/*    */                 }
/*    */                 
/*    */                 return collection.size();
/*    */               }))));
/*    */     
/* 30 */     dispatcher.register((LiteralArgumentBuilder)CommandManager.literal("tell").redirect((CommandNode)literalCommandNode));
/* 31 */     dispatcher.register((LiteralArgumentBuilder)CommandManager.literal("w").redirect((CommandNode)literalCommandNode));
/*    */   }
/*    */   private static void execute(ServerCommandSource source, Collection<ServerPlayerEntity> targets, SignedMessage message) {
/*    */     int i;
/* 35 */     MessageType.Parameters parameters = MessageType.params(MessageType.MSG_COMMAND_INCOMING, source);
/* 36 */     SentMessage sentMessage = SentMessage.of(message);
/* 37 */     boolean bl = false;
/*    */     
/* 39 */     for (ServerPlayerEntity serverPlayerEntity : targets) {
/* 40 */       MessageType.Parameters parameters2 = MessageType.params(MessageType.MSG_COMMAND_OUTGOING, source).withTargetName(serverPlayerEntity.getDisplayName());
/* 41 */       source.sendChatMessage(sentMessage, false, parameters2);
/* 42 */       boolean bl2 = source.shouldFilterText(serverPlayerEntity);
/* 43 */       serverPlayerEntity.sendChatMessage(sentMessage, bl2, parameters);
/* 44 */       i = bl | ((bl2 && message.isFullyFiltered()) ? 1 : 0);
/*    */     } 
/*    */     
/* 47 */     if (i != 0)
/* 48 */       source.sendMessage(PlayerManager.FILTERED_FULL_TEXT); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\MessageCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */