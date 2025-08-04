/*    */ package net.minecraft.server.dedicated.command;
/*    */ import com.mojang.brigadier.CommandDispatcher;
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.arguments.StringArgumentType;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*    */ import java.util.List;
/*    */ import net.minecraft.command.EntitySelector;
/*    */ import net.minecraft.command.argument.MessageArgumentType;
/*    */ import net.minecraft.server.BannedIpEntry;
/*    */ import net.minecraft.server.BannedIpList;
/*    */ import net.minecraft.server.command.CommandManager;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.text.Text;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class BanIpCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 24 */     dispatcher.register(
/* 25 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("ban-ip")
/* 26 */         .requires((Predicate)CommandManager.requirePermissionLevel(3)))
/* 27 */         .then((
/* 28 */           (RequiredArgumentBuilder)CommandManager.argument("target", (ArgumentType)StringArgumentType.word())
/* 29 */           .executes(context -> checkIp((ServerCommandSource)context.getSource(), StringArgumentType.getString(context, "target"), null)))
/* 30 */           .then(
/* 31 */             CommandManager.argument("reason", (ArgumentType)MessageArgumentType.message())
/* 32 */             .executes(context -> checkIp((ServerCommandSource)context.getSource(), StringArgumentType.getString(context, "target"), MessageArgumentType.getMessage(context, "reason"))))));
/*    */   }
/*    */   
/*    */   private static final SimpleCommandExceptionType INVALID_IP_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.banip.invalid"));
/*    */   private static final SimpleCommandExceptionType ALREADY_BANNED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.banip.failed"));
/*    */   
/*    */   private static int checkIp(ServerCommandSource source, String target, @Nullable Text reason) throws CommandSyntaxException {
/* 39 */     if (InetAddresses.isInetAddress(target)) {
/* 40 */       return banIp(source, target, reason);
/*    */     }
/* 42 */     ServerPlayerEntity serverPlayerEntity = source.getServer().getPlayerManager().getPlayer(target);
/* 43 */     if (serverPlayerEntity != null) {
/* 44 */       return banIp(source, serverPlayerEntity.getIp(), reason);
/*    */     }
/* 46 */     throw INVALID_IP_EXCEPTION.create();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private static int banIp(ServerCommandSource source, String targetIp, @Nullable Text reason) throws CommandSyntaxException {
/* 52 */     BannedIpList bannedIpList = source.getServer().getPlayerManager().getIpBanList();
/* 53 */     if (bannedIpList.isBanned(targetIp)) {
/* 54 */       throw ALREADY_BANNED_EXCEPTION.create();
/*    */     }
/* 56 */     List<ServerPlayerEntity> list = source.getServer().getPlayerManager().getPlayersByIp(targetIp);
/* 57 */     BannedIpEntry bannedIpEntry = new BannedIpEntry(targetIp, null, source.getName(), null, (reason == null) ? null : reason.getString());
/* 58 */     bannedIpList.add((ServerConfigEntry)bannedIpEntry);
/* 59 */     source.sendFeedback(() -> Text.translatable("commands.banip.success", new Object[] { string, bannedIpEntry.getReason() }), true);
/* 60 */     if (!list.isEmpty()) {
/* 61 */       source.sendFeedback(() -> Text.translatable("commands.banip.info", new Object[] { Integer.valueOf(list.size()), EntitySelector.getNames(list) }), true);
/*    */     }
/*    */     
/* 64 */     for (ServerPlayerEntity serverPlayerEntity : list) {
/* 65 */       serverPlayerEntity.networkHandler.disconnect((Text)Text.translatable("multiplayer.disconnect.ip_banned"));
/*    */     }
/*    */     
/* 68 */     return list.size();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\dedicated\command\BanIpCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */