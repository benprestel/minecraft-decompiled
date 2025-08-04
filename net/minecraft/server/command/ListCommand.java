/*    */ package net.minecraft.server.command;
/*    */ import com.mojang.brigadier.CommandDispatcher;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.server.PlayerManager;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class ListCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 14 */     dispatcher.register(
/* 15 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("list")
/* 16 */         .executes(context -> executeNames((ServerCommandSource)context.getSource())))
/* 17 */         .then(CommandManager.literal("uuids").executes(context -> executeUuids((ServerCommandSource)context.getSource()))));
/*    */   }
/*    */ 
/*    */   
/*    */   private static int executeNames(ServerCommandSource source) {
/* 22 */     return execute(source, PlayerEntity::getDisplayName);
/*    */   }
/*    */   
/*    */   private static int executeUuids(ServerCommandSource source) {
/* 26 */     return execute(source, player -> Text.translatable("commands.list.nameAndId", new Object[] { player.getName(), Text.of(player.getGameProfile().getId()) }));
/*    */   }
/*    */   
/*    */   private static int execute(ServerCommandSource source, Function<ServerPlayerEntity, Text> nameProvider) {
/* 30 */     PlayerManager playerManager = source.getServer().getPlayerManager();
/* 31 */     List<ServerPlayerEntity> list = playerManager.getPlayerList();
/* 32 */     Text text = Texts.join(list, nameProvider);
/* 33 */     source.sendFeedback(() -> Text.translatable("commands.list.players", new Object[] { Integer.valueOf(list.size()), Integer.valueOf(playerManager.getMaxPlayerCount()), text }), false);
/* 34 */     return list.size();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\ListCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */