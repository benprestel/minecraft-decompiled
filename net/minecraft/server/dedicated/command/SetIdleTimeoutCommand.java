/*    */ package net.minecraft.server.dedicated.command;
/*    */ import com.mojang.brigadier.arguments.IntegerArgumentType;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import net.minecraft.server.command.CommandManager;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class SetIdleTimeoutCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 11 */     dispatcher.register(
/* 12 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("setidletimeout")
/* 13 */         .requires((Predicate)CommandManager.requirePermissionLevel(3)))
/* 14 */         .then(
/* 15 */           CommandManager.argument("minutes", (ArgumentType)IntegerArgumentType.integer(0))
/* 16 */           .executes(context -> execute((ServerCommandSource)context.getSource(), IntegerArgumentType.getInteger(context, "minutes")))));
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private static int execute(ServerCommandSource source, int minutes) {
/* 22 */     source.getServer().setPlayerIdleTimeout(minutes);
/* 23 */     if (minutes > 0) {
/* 24 */       source.sendFeedback(() -> Text.translatable("commands.setidletimeout.success", new Object[] { Integer.valueOf(i) }), true);
/*    */     } else {
/* 26 */       source.sendFeedback(() -> Text.translatable("commands.setidletimeout.success.disabled"), true);
/*    */     } 
/*    */     
/* 29 */     return minutes;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\dedicated\command\SetIdleTimeoutCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */