/*    */ package net.minecraft.server.command;
/*    */ import com.mojang.brigadier.CommandDispatcher;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import net.minecraft.command.argument.MessageArgumentType;
/*    */ import net.minecraft.network.message.SignedMessage;
/*    */ 
/*    */ public class SayCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 10 */     dispatcher.register(
/* 11 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("say")
/* 12 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/* 13 */         .then(CommandManager.<T>argument("message", (ArgumentType<T>)MessageArgumentType.message()).executes(context -> {
/*    */               MessageArgumentType.getSignedMessage(context, "message", ());
/*    */               return 1;
/*    */             })));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\SayCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */