/*    */ package net.minecraft.server.dedicated.command;
/*    */ import com.mojang.brigadier.CommandDispatcher;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import java.util.Collection;
/*    */ import net.minecraft.server.BanEntry;
/*    */ import net.minecraft.server.PlayerManager;
/*    */ import net.minecraft.server.command.CommandManager;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class BanListCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 15 */     dispatcher.register(
/* 16 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("banlist")
/* 17 */         .requires((Predicate)CommandManager.requirePermissionLevel(3)))
/* 18 */         .executes(context -> {
/*    */             PlayerManager playerManager = ((ServerCommandSource)context.getSource()).getServer().getPlayerManager();
/*    */             
/*    */             return execute((ServerCommandSource)context.getSource(), Lists.newArrayList(Iterables.concat(playerManager.getUserBanList().values(), playerManager.getIpBanList().values())));
/* 22 */           })).then(
/* 23 */           CommandManager.literal("ips")
/* 24 */           .executes(context -> execute((ServerCommandSource)context.getSource(), ((ServerCommandSource)context.getSource()).getServer().getPlayerManager().getIpBanList().values()))))
/*    */         
/* 26 */         .then(
/* 27 */           CommandManager.literal("players")
/* 28 */           .executes(context -> execute((ServerCommandSource)context.getSource(), ((ServerCommandSource)context.getSource()).getServer().getPlayerManager().getUserBanList().values()))));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private static int execute(ServerCommandSource source, Collection<? extends BanEntry<?>> targets) {
/* 34 */     if (targets.isEmpty()) {
/* 35 */       source.sendFeedback(() -> Text.translatable("commands.banlist.none"), false);
/*    */     } else {
/* 37 */       source.sendFeedback(() -> Text.translatable("commands.banlist.list", new Object[] { Integer.valueOf(collection.size()) }), false);
/*    */       
/* 39 */       for (BanEntry<?> banEntry : targets) {
/* 40 */         source.sendFeedback(() -> Text.translatable("commands.banlist.entry", new Object[] { banEntry.toText(), banEntry.getSource(), banEntry.getReason() }), false);
/*    */       } 
/*    */     } 
/*    */     
/* 44 */     return targets.size();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\dedicated\command\BanListCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */