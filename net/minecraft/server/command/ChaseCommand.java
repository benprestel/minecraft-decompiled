/*     */ package net.minecraft.server.command;
/*     */ 
/*     */ import com.google.common.collect.BiMap;
/*     */ import com.google.common.collect.ImmutableBiMap;
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.arguments.IntegerArgumentType;
/*     */ import com.mojang.brigadier.arguments.StringArgumentType;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import java.io.IOException;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.server.chase.ChaseClient;
/*     */ import net.minecraft.server.chase.ChaseServer;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.world.World;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class ChaseCommand
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final String LOCALHOST = "localhost";
/*     */   private static final String BIND_ALL = "0.0.0.0";
/*     */   private static final int DEFAULT_PORT = 10000;
/*     */   
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/*  31 */     dispatcher.register(
/*  32 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("chase")
/*  33 */         .then((
/*  34 */           (LiteralArgumentBuilder)CommandManager.literal("follow")
/*  35 */           .then(((RequiredArgumentBuilder)CommandManager.<T>argument("host", (ArgumentType<T>)StringArgumentType.string())
/*     */             
/*  37 */             .executes(context -> startClient((ServerCommandSource)context.getSource(), StringArgumentType.getString(context, "host"), 10000)))
/*  38 */             .then(CommandManager.<T>argument("port", (ArgumentType<T>)IntegerArgumentType.integer(1, 65535))
/*     */               
/*  40 */               .executes(context -> startClient((ServerCommandSource)context.getSource(), StringArgumentType.getString(context, "host"), IntegerArgumentType.getInteger(context, "port"))))))
/*     */ 
/*     */           
/*  43 */           .executes(context -> startClient((ServerCommandSource)context.getSource(), "localhost", 10000))))
/*     */         
/*  45 */         .then((
/*  46 */           (LiteralArgumentBuilder)CommandManager.literal("lead")
/*  47 */           .then(((RequiredArgumentBuilder)CommandManager.<T>argument("bind_address", (ArgumentType<T>)StringArgumentType.string())
/*     */             
/*  49 */             .executes(context -> startServer((ServerCommandSource)context.getSource(), StringArgumentType.getString(context, "bind_address"), 10000)))
/*  50 */             .then(CommandManager.<T>argument("port", (ArgumentType<T>)IntegerArgumentType.integer(1024, 65535))
/*     */ 
/*     */               
/*  53 */               .executes(context -> startServer((ServerCommandSource)context.getSource(), StringArgumentType.getString(context, "bind_address"), IntegerArgumentType.getInteger(context, "port"))))))
/*     */ 
/*     */ 
/*     */           
/*  57 */           .executes(context -> startServer((ServerCommandSource)context.getSource(), "0.0.0.0", 10000))))
/*     */         
/*  59 */         .then(CommandManager.literal("stop").executes(context -> stop((ServerCommandSource)context.getSource()))));
/*     */   } private static final int INTERVAL = 100; public static BiMap<String, RegistryKey<World>> DIMENSIONS = (BiMap<String, RegistryKey<World>>)ImmutableBiMap.of("o", World.OVERWORLD, "n", World.NETHER, "e", World.END); @Nullable
/*     */   private static ChaseServer server; @Nullable
/*     */   private static ChaseClient client;
/*     */   private static int stop(ServerCommandSource source) {
/*  64 */     if (client != null) {
/*  65 */       client.stop();
/*  66 */       source.sendFeedback(() -> Text.literal("You have now stopped chasing"), false);
/*  67 */       client = null;
/*     */     } 
/*     */     
/*  70 */     if (server != null) {
/*  71 */       server.stop();
/*  72 */       source.sendFeedback(() -> Text.literal("You are no longer being chased"), false);
/*  73 */       server = null;
/*     */     } 
/*     */     
/*  76 */     return 0;
/*     */   }
/*     */   
/*     */   private static boolean isRunning(ServerCommandSource source) {
/*  80 */     if (server != null) {
/*  81 */       source.sendError((Text)Text.literal("Chase server is already running. Stop it using /chase stop"));
/*  82 */       return true;
/*  83 */     }  if (client != null) {
/*  84 */       source.sendError((Text)Text.literal("You are already chasing someone. Stop it using /chase stop"));
/*  85 */       return true;
/*     */     } 
/*  87 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int startServer(ServerCommandSource source, String ip, int port) {
/*  92 */     if (isRunning(source)) {
/*  93 */       return 0;
/*     */     }
/*  95 */     server = new ChaseServer(ip, port, source.getServer().getPlayerManager(), 100);
/*     */     
/*     */     try {
/*  98 */       server.start();
/*  99 */       source.sendFeedback(() -> Text.literal("Chase server is now running on port " + i + ". Clients can follow you using /chase follow <ip> <port>"), false);
/* 100 */     } catch (IOException iOException) {
/* 101 */       LOGGER.error("Failed to start chase server", iOException);
/* 102 */       source.sendError((Text)Text.literal("Failed to start chase server on port " + port));
/* 103 */       server = null;
/*     */     } 
/*     */     
/* 106 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int startClient(ServerCommandSource source, String ip, int port) {
/* 111 */     if (isRunning(source)) {
/* 112 */       return 0;
/*     */     }
/* 114 */     client = new ChaseClient(ip, port, source.getServer());
/* 115 */     client.start();
/*     */ 
/*     */ 
/*     */     
/* 119 */     source.sendFeedback(() -> Text.literal("You are now chasing " + string + ":" + i + ". If that server does '/chase lead' then you will automatically go to the same position. Use '/chase stop' to stop chasing."), false);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 126 */     return 0;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\ChaseCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */