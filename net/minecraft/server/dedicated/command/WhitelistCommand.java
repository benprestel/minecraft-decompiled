/*     */ package net.minecraft.server.dedicated.command;
/*     */ import com.mojang.authlib.GameProfile;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*     */ import java.util.Collection;
/*     */ import net.minecraft.command.argument.GameProfileArgumentType;
/*     */ import net.minecraft.server.PlayerManager;
/*     */ import net.minecraft.server.Whitelist;
/*     */ import net.minecraft.server.WhitelistEntry;
/*     */ import net.minecraft.server.command.CommandManager;
/*     */ import net.minecraft.server.command.ServerCommandSource;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.text.Text;
/*     */ 
/*     */ public class WhitelistCommand {
/*     */   private static final SimpleCommandExceptionType ALREADY_ON_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.whitelist.alreadyOn"));
/*     */   private static final SimpleCommandExceptionType ALREADY_OFF_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.whitelist.alreadyOff"));
/*     */   
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/*  24 */     dispatcher.register(
/*  25 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("whitelist")
/*  26 */         .requires((Predicate)CommandManager.requirePermissionLevel(3)))
/*  27 */         .then(CommandManager.literal("on").executes(context -> executeOn((ServerCommandSource)context.getSource()))))
/*  28 */         .then(CommandManager.literal("off").executes(context -> executeOff((ServerCommandSource)context.getSource()))))
/*  29 */         .then(CommandManager.literal("list").executes(context -> executeList((ServerCommandSource)context.getSource()))))
/*  30 */         .then(
/*  31 */           CommandManager.literal("add")
/*  32 */           .then(
/*  33 */             CommandManager.argument("targets", (ArgumentType)GameProfileArgumentType.gameProfile())
/*  34 */             .suggests((context, builder) -> {
/*     */                 PlayerManager playerManager = ((ServerCommandSource)context.getSource()).getServer().getPlayerManager();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/*     */                 return CommandSource.suggestMatching(playerManager.getPlayerList().stream().filter(()).map(()), builder);
/*  46 */               }).executes(context -> executeAdd((ServerCommandSource)context.getSource(), GameProfileArgumentType.getProfileArgument(context, "targets"))))))
/*     */ 
/*     */         
/*  49 */         .then(
/*  50 */           CommandManager.literal("remove")
/*  51 */           .then(
/*  52 */             CommandManager.argument("targets", (ArgumentType)GameProfileArgumentType.gameProfile())
/*  53 */             .suggests((context, builder) -> CommandSource.suggestMatching(((ServerCommandSource)context.getSource()).getServer().getPlayerManager().getWhitelistedNames(), builder))
/*  54 */             .executes(context -> executeRemove((ServerCommandSource)context.getSource(), GameProfileArgumentType.getProfileArgument(context, "targets"))))))
/*     */ 
/*     */         
/*  57 */         .then(CommandManager.literal("reload").executes(context -> executeReload((ServerCommandSource)context.getSource()))));
/*     */   }
/*     */   private static final SimpleCommandExceptionType ADD_FAILED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.whitelist.add.failed")); private static final SimpleCommandExceptionType REMOVE_FAILED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.whitelist.remove.failed"));
/*     */   
/*     */   private static int executeReload(ServerCommandSource source) {
/*  62 */     source.getServer().getPlayerManager().reloadWhitelist();
/*  63 */     source.sendFeedback(() -> Text.translatable("commands.whitelist.reloaded"), true);
/*  64 */     source.getServer().kickNonWhitelistedPlayers(source);
/*  65 */     return 1;
/*     */   }
/*     */   
/*     */   private static int executeAdd(ServerCommandSource source, Collection<GameProfile> targets) throws CommandSyntaxException {
/*  69 */     Whitelist whitelist = source.getServer().getPlayerManager().getWhitelist();
/*  70 */     int i = 0;
/*     */     
/*  72 */     for (GameProfile gameProfile : targets) {
/*  73 */       if (!whitelist.isAllowed(gameProfile)) {
/*  74 */         WhitelistEntry whitelistEntry = new WhitelistEntry(gameProfile);
/*  75 */         whitelist.add((ServerConfigEntry)whitelistEntry);
/*  76 */         source.sendFeedback(() -> Text.translatable("commands.whitelist.add.success", new Object[] { Text.literal(gameProfile.getName()) }), true);
/*  77 */         i++;
/*     */       } 
/*     */     } 
/*     */     
/*  81 */     if (i == 0) {
/*  82 */       throw ADD_FAILED_EXCEPTION.create();
/*     */     }
/*  84 */     return i;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeRemove(ServerCommandSource source, Collection<GameProfile> targets) throws CommandSyntaxException {
/*  89 */     Whitelist whitelist = source.getServer().getPlayerManager().getWhitelist();
/*  90 */     int i = 0;
/*     */     
/*  92 */     for (GameProfile gameProfile : targets) {
/*  93 */       if (whitelist.isAllowed(gameProfile)) {
/*  94 */         WhitelistEntry whitelistEntry = new WhitelistEntry(gameProfile);
/*  95 */         whitelist.remove((ServerConfigEntry)whitelistEntry);
/*  96 */         source.sendFeedback(() -> Text.translatable("commands.whitelist.remove.success", new Object[] { Text.literal(gameProfile.getName()) }), true);
/*  97 */         i++;
/*     */       } 
/*     */     } 
/*     */     
/* 101 */     if (i == 0) {
/* 102 */       throw REMOVE_FAILED_EXCEPTION.create();
/*     */     }
/* 104 */     source.getServer().kickNonWhitelistedPlayers(source);
/* 105 */     return i;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeOn(ServerCommandSource source) throws CommandSyntaxException {
/* 110 */     PlayerManager playerManager = source.getServer().getPlayerManager();
/* 111 */     if (playerManager.isWhitelistEnabled()) {
/* 112 */       throw ALREADY_ON_EXCEPTION.create();
/*     */     }
/* 114 */     playerManager.setWhitelistEnabled(true);
/* 115 */     source.sendFeedback(() -> Text.translatable("commands.whitelist.enabled"), true);
/* 116 */     source.getServer().kickNonWhitelistedPlayers(source);
/* 117 */     return 1;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeOff(ServerCommandSource source) throws CommandSyntaxException {
/* 122 */     PlayerManager playerManager = source.getServer().getPlayerManager();
/* 123 */     if (!playerManager.isWhitelistEnabled()) {
/* 124 */       throw ALREADY_OFF_EXCEPTION.create();
/*     */     }
/* 126 */     playerManager.setWhitelistEnabled(false);
/* 127 */     source.sendFeedback(() -> Text.translatable("commands.whitelist.disabled"), true);
/* 128 */     return 1;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeList(ServerCommandSource source) {
/* 133 */     String[] strings = source.getServer().getPlayerManager().getWhitelistedNames();
/* 134 */     if (strings.length == 0) {
/* 135 */       source.sendFeedback(() -> Text.translatable("commands.whitelist.none"), false);
/*     */     } else {
/* 137 */       source.sendFeedback(() -> Text.translatable("commands.whitelist.list", new Object[] { Integer.valueOf(strings.length), String.join(", ", (CharSequence[])strings) }), false);
/*     */     } 
/*     */     
/* 140 */     return strings.length;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\dedicated\command\WhitelistCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */