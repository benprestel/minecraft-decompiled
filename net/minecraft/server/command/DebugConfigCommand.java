/*     */ package net.minecraft.server.command;
/*     */ import com.mojang.authlib.GameProfile;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*     */ import java.util.Set;
/*     */ import java.util.UUID;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import net.minecraft.command.CommandSource;
/*     */ import net.minecraft.command.argument.EntityArgumentType;
/*     */ import net.minecraft.command.argument.RegistryEntryArgumentType;
/*     */ import net.minecraft.command.argument.UuidArgumentType;
/*     */ import net.minecraft.network.ClientConnection;
/*     */ import net.minecraft.network.listener.PacketListener;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.server.MinecraftServer;
/*     */ import net.minecraft.server.network.ServerConfigurationNetworkHandler;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.text.Text;
/*     */ 
/*     */ public class DebugConfigCommand {
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess) {
/*  25 */     dispatcher.register(
/*  26 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("debugconfig")
/*  27 */         .requires((Predicate)CommandManager.requirePermissionLevel(3)))
/*  28 */         .then(
/*  29 */           CommandManager.literal("config")
/*  30 */           .then(
/*  31 */             CommandManager.<T>argument("target", (ArgumentType<T>)EntityArgumentType.player())
/*  32 */             .executes(context -> executeConfig((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayer(context, "target"))))))
/*     */ 
/*     */         
/*  35 */         .then(
/*  36 */           CommandManager.literal("unconfig")
/*  37 */           .then(
/*  38 */             CommandManager.<T>argument("target", (ArgumentType<T>)UuidArgumentType.uuid())
/*     */             
/*  40 */             .suggests((context, suggestionsBuilder) -> CommandSource.suggestMatching(collectConfiguringPlayers(((ServerCommandSource)context.getSource()).getServer()), suggestionsBuilder))
/*     */             
/*  42 */             .executes(context -> executeUnconfig((ServerCommandSource)context.getSource(), UuidArgumentType.getUuid(context, "target"))))))
/*     */ 
/*     */         
/*  45 */         .then(
/*  46 */           CommandManager.literal("dialog")
/*  47 */           .then(
/*  48 */             CommandManager.<T>argument("target", (ArgumentType<T>)UuidArgumentType.uuid())
/*     */             
/*  50 */             .suggests((context, suggestionsBuilder) -> CommandSource.suggestMatching(collectConfiguringPlayers(((ServerCommandSource)context.getSource()).getServer()), suggestionsBuilder))
/*     */             
/*  52 */             .then(
/*  53 */               CommandManager.<T>argument("dialog", (ArgumentType<T>)RegistryEntryArgumentType.dialog(registryAccess))
/*     */ 
/*     */               
/*  56 */               .executes(context -> executeDialog((ServerCommandSource)context.getSource(), UuidArgumentType.getUuid(context, "target"), RegistryEntryArgumentType.getDialog(context, "dialog")))))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Iterable<String> collectConfiguringPlayers(MinecraftServer server) {
/*  66 */     Set<String> set = new HashSet<>();
/*     */     
/*  68 */     for (ClientConnection clientConnection : server.getNetworkIo().getConnections()) {
/*  69 */       PacketListener packetListener = clientConnection.getPacketListener(); if (packetListener instanceof ServerConfigurationNetworkHandler) { ServerConfigurationNetworkHandler serverConfigurationNetworkHandler = (ServerConfigurationNetworkHandler)packetListener;
/*  70 */         set.add(serverConfigurationNetworkHandler.getDebugProfile().getId().toString()); }
/*     */     
/*     */     } 
/*     */     
/*  74 */     return set;
/*     */   }
/*     */   
/*     */   private static int executeConfig(ServerCommandSource source, ServerPlayerEntity player) {
/*  78 */     GameProfile gameProfile = player.getGameProfile();
/*  79 */     player.networkHandler.reconfigure();
/*  80 */     source.sendFeedback(() -> Text.literal("Switched player " + gameProfile.getName() + "(" + String.valueOf(gameProfile.getId()) + ") to config mode"), false);
/*  81 */     return 1;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static ServerConfigurationNetworkHandler findConfigurationNetworkHandler(MinecraftServer server, UUID uuid) {
/*  86 */     for (ClientConnection clientConnection : server.getNetworkIo().getConnections()) {
/*  87 */       PacketListener packetListener = clientConnection.getPacketListener(); if (packetListener instanceof ServerConfigurationNetworkHandler) { ServerConfigurationNetworkHandler serverConfigurationNetworkHandler = (ServerConfigurationNetworkHandler)packetListener;
/*  88 */         if (serverConfigurationNetworkHandler.getDebugProfile().getId().equals(uuid)) {
/*  89 */           return serverConfigurationNetworkHandler;
/*     */         } }
/*     */     
/*     */     } 
/*  93 */     return null;
/*     */   }
/*     */   
/*     */   private static int executeUnconfig(ServerCommandSource source, UUID uuid) {
/*  97 */     ServerConfigurationNetworkHandler serverConfigurationNetworkHandler = findConfigurationNetworkHandler(source.getServer(), uuid);
/*  98 */     if (serverConfigurationNetworkHandler != null) {
/*  99 */       serverConfigurationNetworkHandler.endConfiguration();
/* 100 */       return 1;
/*     */     } 
/* 102 */     source.sendError((Text)Text.literal("Can't find player to unconfig"));
/* 103 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeDialog(ServerCommandSource source, UUID uuid, RegistryEntry<Dialog> dialog) {
/* 108 */     ServerConfigurationNetworkHandler serverConfigurationNetworkHandler = findConfigurationNetworkHandler(source.getServer(), uuid);
/* 109 */     if (serverConfigurationNetworkHandler != null) {
/* 110 */       serverConfigurationNetworkHandler.sendPacket((Packet)new ShowDialogS2CPacket(dialog));
/* 111 */       return 1;
/*     */     } 
/* 113 */     source.sendError((Text)Text.literal("Can't find player to talk to"));
/* 114 */     return 0;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\DebugConfigCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */