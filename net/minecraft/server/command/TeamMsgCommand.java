/*    */ package net.minecraft.server.command;
/*    */ import com.mojang.brigadier.CommandDispatcher;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*    */ import com.mojang.brigadier.tree.CommandNode;
/*    */ import com.mojang.brigadier.tree.LiteralCommandNode;
/*    */ import java.util.List;
/*    */ import net.minecraft.command.argument.MessageArgumentType;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.network.message.MessageType;
/*    */ import net.minecraft.network.message.SentMessage;
/*    */ import net.minecraft.network.message.SignedMessage;
/*    */ import net.minecraft.scoreboard.Team;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.text.ClickEvent;
/*    */ import net.minecraft.text.HoverEvent;
/*    */ import net.minecraft.text.MutableText;
/*    */ import net.minecraft.text.Style;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class TeamMsgCommand {
/*    */   private static final Style STYLE = Style.EMPTY.withHoverEvent((HoverEvent)new HoverEvent.ShowText((Text)Text.translatable("chat.type.team.hover"))).withClickEvent((ClickEvent)new ClickEvent.SuggestCommand("/teammsg "));
/*    */   
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 27 */     LiteralCommandNode<ServerCommandSource> literalCommandNode = dispatcher.register(
/* 28 */         (LiteralArgumentBuilder)CommandManager.literal("teammsg")
/* 29 */         .then(
/* 30 */           CommandManager.<T>argument("message", (ArgumentType<T>)MessageArgumentType.message())
/* 31 */           .executes(context -> {
/*    */               ServerCommandSource serverCommandSource = (ServerCommandSource)context.getSource();
/*    */ 
/*    */               
/*    */               Entity entity = serverCommandSource.getEntityOrThrow();
/*    */ 
/*    */               
/*    */               Team team = entity.getScoreboardTeam();
/*    */ 
/*    */               
/*    */               if (team == null) {
/*    */                 throw NO_TEAM_EXCEPTION.create();
/*    */               }
/*    */ 
/*    */               
/*    */               List<ServerPlayerEntity> list = serverCommandSource.getServer().getPlayerManager().getPlayerList().stream().filter(()).toList();
/*    */               
/*    */               if (!list.isEmpty()) {
/*    */                 MessageArgumentType.getSignedMessage(context, "message", ());
/*    */               }
/*    */               
/*    */               return list.size();
/*    */             })));
/*    */     
/* 55 */     dispatcher.register((LiteralArgumentBuilder)CommandManager.literal("tm").redirect((CommandNode)literalCommandNode));
/*    */   } private static final SimpleCommandExceptionType NO_TEAM_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.teammsg.failed.noteam"));
/*    */   private static void execute(ServerCommandSource source, Entity entity, Team team, List<ServerPlayerEntity> recipients, SignedMessage message) {
/*    */     int i;
/* 59 */     MutableText mutableText = team.getFormattedName().fillStyle(STYLE);
/* 60 */     MessageType.Parameters parameters = MessageType.params(MessageType.TEAM_MSG_COMMAND_INCOMING, source).withTargetName((Text)mutableText);
/* 61 */     MessageType.Parameters parameters2 = MessageType.params(MessageType.TEAM_MSG_COMMAND_OUTGOING, source).withTargetName((Text)mutableText);
/* 62 */     SentMessage sentMessage = SentMessage.of(message);
/* 63 */     boolean bl = false;
/*    */     
/* 65 */     for (ServerPlayerEntity serverPlayerEntity : recipients) {
/* 66 */       MessageType.Parameters parameters3 = (serverPlayerEntity == entity) ? parameters2 : parameters;
/* 67 */       boolean bl2 = source.shouldFilterText(serverPlayerEntity);
/* 68 */       serverPlayerEntity.sendChatMessage(sentMessage, bl2, parameters3);
/* 69 */       i = bl | ((bl2 && message.isFullyFiltered()) ? 1 : 0);
/*    */     } 
/*    */     
/* 72 */     if (i != 0)
/* 73 */       source.sendMessage(PlayerManager.FILTERED_FULL_TEXT); 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\TeamMsgCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */