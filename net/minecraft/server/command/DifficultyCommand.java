/*    */ package net.minecraft.server.command;
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*    */ import net.minecraft.server.MinecraftServer;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.world.Difficulty;
/*    */ 
/*    */ public class DifficultyCommand {
/*    */   static {
/* 13 */     FAILURE_EXCEPTION = new DynamicCommandExceptionType(difficulty -> Text.stringifiedTranslatable("commands.difficulty.failure", new Object[] { difficulty }));
/*    */   }
/*    */   private static final DynamicCommandExceptionType FAILURE_EXCEPTION;
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 17 */     LiteralArgumentBuilder<ServerCommandSource> literalArgumentBuilder = CommandManager.literal("difficulty");
/*    */     
/* 19 */     for (Difficulty difficulty : Difficulty.values()) {
/* 20 */       literalArgumentBuilder.then(CommandManager.literal(difficulty.getName()).executes(context -> execute((ServerCommandSource)context.getSource(), difficulty)));
/*    */     }
/*    */     
/* 23 */     dispatcher.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)literalArgumentBuilder.requires((Predicate)CommandManager.requirePermissionLevel(2))).executes(context -> {
/*    */             Difficulty difficulty = ((ServerCommandSource)context.getSource()).getWorld().getDifficulty();
/*    */             ((ServerCommandSource)context.getSource()).sendFeedback((), false);
/*    */             return difficulty.getId();
/*    */           }));
/*    */   }
/*    */   
/*    */   public static int execute(ServerCommandSource source, Difficulty difficulty) throws CommandSyntaxException {
/* 31 */     MinecraftServer minecraftServer = source.getServer();
/* 32 */     if (minecraftServer.getSaveProperties().getDifficulty() == difficulty) {
/* 33 */       throw FAILURE_EXCEPTION.create(difficulty.getName());
/*    */     }
/* 35 */     minecraftServer.setDifficulty(difficulty, true);
/* 36 */     source.sendFeedback(() -> Text.translatable("commands.difficulty.success", new Object[] { difficulty.getTranslatableName() }), true);
/* 37 */     return 0;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\DifficultyCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */