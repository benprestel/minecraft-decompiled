/*    */ package net.minecraft.server.dedicated.command;
/*    */ import com.mojang.authlib.GameProfile;
/*    */ import com.mojang.brigadier.CommandDispatcher;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*    */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*    */ import java.util.Collection;
/*    */ import net.minecraft.command.CommandSource;
/*    */ import net.minecraft.command.argument.GameProfileArgumentType;
/*    */ import net.minecraft.server.PlayerManager;
/*    */ import net.minecraft.server.command.CommandManager;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class DeOpCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 19 */     dispatcher.register(
/* 20 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("deop")
/* 21 */         .requires((Predicate)CommandManager.requirePermissionLevel(3)))
/* 22 */         .then(
/* 23 */           CommandManager.argument("targets", (ArgumentType)GameProfileArgumentType.gameProfile())
/* 24 */           .suggests((context, builder) -> CommandSource.suggestMatching(((ServerCommandSource)context.getSource()).getServer().getPlayerManager().getOpNames(), builder))
/* 25 */           .executes(context -> deop((ServerCommandSource)context.getSource(), GameProfileArgumentType.getProfileArgument(context, "targets")))));
/*    */   }
/*    */   
/*    */   private static final SimpleCommandExceptionType ALREADY_DEOPPED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.deop.failed"));
/*    */   
/*    */   private static int deop(ServerCommandSource source, Collection<GameProfile> targets) throws CommandSyntaxException {
/* 31 */     PlayerManager playerManager = source.getServer().getPlayerManager();
/* 32 */     int i = 0;
/*    */     
/* 34 */     for (GameProfile gameProfile : targets) {
/* 35 */       if (playerManager.isOperator(gameProfile)) {
/* 36 */         playerManager.removeFromOperators(gameProfile);
/* 37 */         i++;
/* 38 */         source.sendFeedback(() -> Text.translatable("commands.deop.success", new Object[] { ((GameProfile)collection.iterator().next()).getName() }), true);
/*    */       } 
/*    */     } 
/*    */     
/* 42 */     if (i == 0) {
/* 43 */       throw ALREADY_DEOPPED_EXCEPTION.create();
/*    */     }
/* 45 */     source.getServer().kickNonWhitelistedPlayers(source);
/* 46 */     return i;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\dedicated\command\DeOpCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */