/*    */ package net.minecraft.server.dedicated.command;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import net.minecraft.server.command.CommandManager;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class StopCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 10 */     dispatcher.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("stop").requires((Predicate)CommandManager.requirePermissionLevel(4))).executes(context -> {
/*    */             ((ServerCommandSource)context.getSource()).sendFeedback((), true);
/*    */             ((ServerCommandSource)context.getSource()).getServer().stop(false);
/*    */             return 1;
/*    */           }));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\dedicated\command\StopCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */