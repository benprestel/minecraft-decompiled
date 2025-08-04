/*    */ package net.minecraft.server.command;
/*    */ import com.mojang.brigadier.CommandDispatcher;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import net.minecraft.command.argument.MessageArgumentType;
/*    */ import net.minecraft.network.message.MessageType;
/*    */ import net.minecraft.network.message.SignedMessage;
/*    */ 
/*    */ public class MeCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 10 */     dispatcher.register((LiteralArgumentBuilder)CommandManager.literal("me").then(CommandManager.<T>argument("action", (ArgumentType<T>)MessageArgumentType.message()).executes(context -> {
/*    */               MessageArgumentType.getSignedMessage(context, "action", ());
/*    */               return 1;
/*    */             })));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\MeCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */