/*    */ package net.minecraft.server.command;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import net.minecraft.command.CommandRegistryAccess;
/*    */ import net.minecraft.command.argument.EntityArgumentType;
/*    */ import net.minecraft.command.argument.TextArgumentType;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ 
/*    */ public class TellRawCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess) {
/* 11 */     dispatcher.register(
/* 12 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("tellraw")
/* 13 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/* 14 */         .then(
/* 15 */           CommandManager.<T>argument("targets", (ArgumentType<T>)EntityArgumentType.players())
/* 16 */           .then(CommandManager.<T>argument("message", (ArgumentType<T>)TextArgumentType.text(registryAccess)).executes(context -> {
/*    */                 int i = 0;
/*    */                 for (ServerPlayerEntity serverPlayerEntity : EntityArgumentType.getPlayers(context, "targets")) {
/*    */                   serverPlayerEntity.sendMessageToClient(TextArgumentType.parseTextArgument(context, "message", (Entity)serverPlayerEntity), false);
/*    */                   i++;
/*    */                 } 
/*    */                 return i;
/*    */               }))));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\TellRawCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */