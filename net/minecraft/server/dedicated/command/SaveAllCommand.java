/*    */ package net.minecraft.server.dedicated.command;
/*    */ import com.mojang.brigadier.CommandDispatcher;
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ import net.minecraft.server.command.CommandManager;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class SaveAllCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 15 */     dispatcher.register(
/* 16 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("save-all")
/* 17 */         .requires((Predicate)CommandManager.requirePermissionLevel(4)))
/* 18 */         .executes(context -> saveAll((ServerCommandSource)context.getSource(), false)))
/* 19 */         .then(CommandManager.literal("flush").executes(context -> saveAll((ServerCommandSource)context.getSource(), true))));
/*    */   }
/*    */   private static final SimpleCommandExceptionType FAILED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.save.failed"));
/*    */   
/*    */   private static int saveAll(ServerCommandSource source, boolean flush) throws CommandSyntaxException {
/* 24 */     source.sendFeedback(() -> Text.translatable("commands.save.saving"), false);
/* 25 */     MinecraftServer minecraftServer = source.getServer();
/* 26 */     boolean bl = minecraftServer.saveAll(true, flush, true);
/* 27 */     if (!bl) {
/* 28 */       throw FAILED_EXCEPTION.create();
/*    */     }
/* 30 */     source.sendFeedback(() -> Text.translatable("commands.save.success"), true);
/* 31 */     return 1;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\dedicated\command\SaveAllCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */