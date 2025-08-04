/*    */ package net.minecraft.server.dedicated.command;
/*    */ import com.mojang.brigadier.CommandDispatcher;
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.arguments.StringArgumentType;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*    */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*    */ import java.util.concurrent.CompletableFuture;
/*    */ import net.minecraft.command.CommandSource;
/*    */ import net.minecraft.server.BannedIpList;
/*    */ import net.minecraft.server.command.CommandManager;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class PardonIpCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 19 */     dispatcher.register(
/* 20 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("pardon-ip")
/* 21 */         .requires((Predicate)CommandManager.requirePermissionLevel(3)))
/* 22 */         .then(
/* 23 */           CommandManager.argument("target", (ArgumentType)StringArgumentType.word())
/* 24 */           .suggests((context, builder) -> CommandSource.suggestMatching(((ServerCommandSource)context.getSource()).getServer().getPlayerManager().getIpBanList().getNames(), builder))
/* 25 */           .executes(context -> pardonIp((ServerCommandSource)context.getSource(), StringArgumentType.getString(context, "target")))));
/*    */   }
/*    */   private static final SimpleCommandExceptionType INVALID_IP_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.pardonip.invalid"));
/*    */   private static final SimpleCommandExceptionType ALREADY_UNBANNED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.pardonip.failed"));
/*    */   
/*    */   private static int pardonIp(ServerCommandSource source, String target) throws CommandSyntaxException {
/* 31 */     if (!InetAddresses.isInetAddress(target)) {
/* 32 */       throw INVALID_IP_EXCEPTION.create();
/*    */     }
/* 34 */     BannedIpList bannedIpList = source.getServer().getPlayerManager().getIpBanList();
/* 35 */     if (!bannedIpList.isBanned(target)) {
/* 36 */       throw ALREADY_UNBANNED_EXCEPTION.create();
/*    */     }
/* 38 */     bannedIpList.remove(target);
/* 39 */     source.sendFeedback(() -> Text.translatable("commands.pardonip.success", new Object[] { string }), true);
/* 40 */     return 1;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\dedicated\command\PardonIpCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */