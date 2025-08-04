/*    */ package net.minecraft.server.command;
/*    */ import com.mojang.brigadier.CommandDispatcher;
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.arguments.BoolArgumentType;
/*    */ import com.mojang.brigadier.arguments.IntegerArgumentType;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*    */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*    */ import net.minecraft.command.argument.GameModeArgumentType;
/*    */ import net.minecraft.text.MutableText;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.NetworkUtils;
/*    */ import net.minecraft.world.GameMode;
/*    */ 
/*    */ public class PublishCommand {
/* 20 */   private static final SimpleCommandExceptionType FAILED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.publish.failed")); private static final DynamicCommandExceptionType ALREADY_PUBLISHED_EXCEPTION; static { ALREADY_PUBLISHED_EXCEPTION = new DynamicCommandExceptionType(port -> Text.stringifiedTranslatable("commands.publish.alreadyPublished", new Object[] { port })); }
/*    */ 
/*    */   
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 24 */     dispatcher.register(
/* 25 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("publish")
/* 26 */         .requires((Predicate)CommandManager.requirePermissionLevel(4)))
/* 27 */         .executes(context -> execute((ServerCommandSource)context.getSource(), NetworkUtils.findLocalPort(), false, null)))
/* 28 */         .then((
/* 29 */           (RequiredArgumentBuilder)CommandManager.<T>argument("allowCommands", (ArgumentType<T>)BoolArgumentType.bool())
/* 30 */           .executes(context -> execute((ServerCommandSource)context.getSource(), NetworkUtils.findLocalPort(), BoolArgumentType.getBool(context, "allowCommands"), null)))
/* 31 */           .then((
/* 32 */             (RequiredArgumentBuilder)CommandManager.<T>argument("gamemode", (ArgumentType<T>)GameModeArgumentType.gameMode())
/*    */ 
/*    */             
/* 35 */             .executes(context -> execute((ServerCommandSource)context.getSource(), NetworkUtils.findLocalPort(), BoolArgumentType.getBool(context, "allowCommands"), GameModeArgumentType.getGameMode(context, "gamemode"))))
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */             
/* 41 */             .then(
/* 42 */               CommandManager.<T>argument("port", (ArgumentType<T>)IntegerArgumentType.integer(0, 65535))
/*    */ 
/*    */               
/* 45 */               .executes(context -> execute((ServerCommandSource)context.getSource(), IntegerArgumentType.getInteger(context, "port"), BoolArgumentType.getBool(context, "allowCommands"), GameModeArgumentType.getGameMode(context, "gamemode")))))));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static int execute(ServerCommandSource source, int port, boolean allowCommands, @Nullable GameMode gameMode) throws CommandSyntaxException {
/* 58 */     if (source.getServer().isRemote())
/* 59 */       throw ALREADY_PUBLISHED_EXCEPTION.create(Integer.valueOf(source.getServer().getServerPort())); 
/* 60 */     if (!source.getServer().openToLan(gameMode, allowCommands, port)) {
/* 61 */       throw FAILED_EXCEPTION.create();
/*    */     }
/* 63 */     source.sendFeedback(() -> getStartedText(i), true);
/* 64 */     return port;
/*    */   }
/*    */ 
/*    */   
/*    */   public static MutableText getStartedText(int port) {
/* 69 */     MutableText mutableText = Texts.bracketedCopyable(String.valueOf(port));
/* 70 */     return Text.translatable("commands.publish.started", new Object[] { mutableText });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\PublishCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */