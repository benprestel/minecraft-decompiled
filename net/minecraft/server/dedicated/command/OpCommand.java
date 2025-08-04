/*    */ package net.minecraft.server.dedicated.command;
/*    */ import com.mojang.authlib.GameProfile;
/*    */ import com.mojang.brigadier.CommandDispatcher;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*    */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*    */ import java.util.Collection;
/*    */ import net.minecraft.command.argument.GameProfileArgumentType;
/*    */ import net.minecraft.server.PlayerManager;
/*    */ import net.minecraft.server.command.CommandManager;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class OpCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 19 */     dispatcher.register(
/* 20 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("op")
/* 21 */         .requires((Predicate)CommandManager.requirePermissionLevel(3)))
/* 22 */         .then(
/* 23 */           CommandManager.argument("targets", (ArgumentType)GameProfileArgumentType.gameProfile())
/* 24 */           .suggests((context, builder) -> {
/*    */               PlayerManager playerManager = ((ServerCommandSource)context.getSource()).getServer().getPlayerManager();
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */               
/*    */               return CommandSource.suggestMatching(playerManager.getPlayerList().stream().filter(()).map(()), builder);
/* 36 */             }).executes(context -> op((ServerCommandSource)context.getSource(), GameProfileArgumentType.getProfileArgument(context, "targets")))));
/*    */   }
/*    */   
/*    */   private static final SimpleCommandExceptionType ALREADY_OPPED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.op.failed"));
/*    */   
/*    */   private static int op(ServerCommandSource source, Collection<GameProfile> targets) throws CommandSyntaxException {
/* 42 */     PlayerManager playerManager = source.getServer().getPlayerManager();
/* 43 */     int i = 0;
/*    */     
/* 45 */     for (GameProfile gameProfile : targets) {
/* 46 */       if (!playerManager.isOperator(gameProfile)) {
/* 47 */         playerManager.addToOperators(gameProfile);
/* 48 */         i++;
/* 49 */         source.sendFeedback(() -> Text.translatable("commands.op.success", new Object[] { gameProfile.getName() }), true);
/*    */       } 
/*    */     } 
/*    */     
/* 53 */     if (i == 0) {
/* 54 */       throw ALREADY_OPPED_EXCEPTION.create();
/*    */     }
/* 56 */     return i;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\dedicated\command\OpCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */