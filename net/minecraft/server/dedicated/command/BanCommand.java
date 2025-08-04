/*    */ package net.minecraft.server.dedicated.command;
/*    */ import com.mojang.authlib.GameProfile;
/*    */ import com.mojang.brigadier.CommandDispatcher;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*    */ import java.util.Collection;
/*    */ import net.minecraft.command.argument.GameProfileArgumentType;
/*    */ import net.minecraft.command.argument.MessageArgumentType;
/*    */ import net.minecraft.server.BannedPlayerEntry;
/*    */ import net.minecraft.server.BannedPlayerList;
/*    */ import net.minecraft.server.command.CommandManager;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class BanCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 22 */     dispatcher.register(
/* 23 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("ban")
/* 24 */         .requires((Predicate)CommandManager.requirePermissionLevel(3)))
/* 25 */         .then((
/* 26 */           (RequiredArgumentBuilder)CommandManager.argument("targets", (ArgumentType)GameProfileArgumentType.gameProfile())
/* 27 */           .executes(context -> ban((ServerCommandSource)context.getSource(), GameProfileArgumentType.getProfileArgument(context, "targets"), null)))
/* 28 */           .then(
/* 29 */             CommandManager.argument("reason", (ArgumentType)MessageArgumentType.message())
/*    */             
/* 31 */             .executes(context -> ban((ServerCommandSource)context.getSource(), GameProfileArgumentType.getProfileArgument(context, "targets"), MessageArgumentType.getMessage(context, "reason"))))));
/*    */   }
/*    */ 
/*    */   
/*    */   private static final SimpleCommandExceptionType ALREADY_BANNED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.ban.failed"));
/*    */ 
/*    */   
/*    */   private static int ban(ServerCommandSource source, Collection<GameProfile> targets, @Nullable Text reason) throws CommandSyntaxException {
/* 39 */     BannedPlayerList bannedPlayerList = source.getServer().getPlayerManager().getUserBanList();
/* 40 */     int i = 0;
/*    */     
/* 42 */     for (GameProfile gameProfile : targets) {
/* 43 */       if (!bannedPlayerList.contains(gameProfile)) {
/* 44 */         BannedPlayerEntry bannedPlayerEntry = new BannedPlayerEntry(gameProfile, null, source.getName(), null, (reason == null) ? null : reason.getString());
/* 45 */         bannedPlayerList.add((ServerConfigEntry)bannedPlayerEntry);
/* 46 */         i++;
/* 47 */         source.sendFeedback(() -> Text.translatable("commands.ban.success", new Object[] { Text.literal(gameProfile.getName()), bannedPlayerEntry.getReason() }), true);
/* 48 */         ServerPlayerEntity serverPlayerEntity = source.getServer().getPlayerManager().getPlayer(gameProfile.getId());
/* 49 */         if (serverPlayerEntity != null) {
/* 50 */           serverPlayerEntity.networkHandler.disconnect((Text)Text.translatable("multiplayer.disconnect.banned"));
/*    */         }
/*    */       } 
/*    */     } 
/*    */     
/* 55 */     if (i == 0) {
/* 56 */       throw ALREADY_BANNED_EXCEPTION.create();
/*    */     }
/* 58 */     return i;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\dedicated\command\BanCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */