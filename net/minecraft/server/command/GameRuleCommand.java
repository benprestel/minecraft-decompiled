/*    */ package net.minecraft.server.command;
/*    */ import com.mojang.brigadier.CommandDispatcher;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.command.CommandRegistryAccess;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.world.GameRules;
/*    */ 
/*    */ public class GameRuleCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess commandRegistryAccess) {
/* 13 */     LiteralArgumentBuilder<ServerCommandSource> literalArgumentBuilder = (LiteralArgumentBuilder<ServerCommandSource>)CommandManager.literal("gamerule").requires((Predicate)CommandManager.requirePermissionLevel(2));
/* 14 */     (new GameRules(commandRegistryAccess.getEnabledFeatures())).accept(new GameRules.Visitor(literalArgumentBuilder)
/*    */         {
/*    */           
/*    */           public <T extends GameRules.Rule<T>> void visit(GameRules.Key<T> key, GameRules.Type<T> type)
/*    */           {
/* 19 */             LiteralArgumentBuilder<ServerCommandSource> literalArgumentBuilder = CommandManager.literal(key.getName());
/* 20 */             this.field_19419.then(((LiteralArgumentBuilder)literalArgumentBuilder
/* 21 */                 .executes(context -> GameRuleCommand.executeQuery((ServerCommandSource)context.getSource(), key)))
/* 22 */                 .then(type.argument("value").executes(context -> GameRuleCommand.executeSet(context, key))));
/*    */           }
/*    */         });
/*    */ 
/*    */     
/* 27 */     dispatcher.register(literalArgumentBuilder);
/*    */   }
/*    */   
/*    */   static <T extends GameRules.Rule<T>> int executeSet(CommandContext<ServerCommandSource> context, GameRules.Key<T> key) {
/* 31 */     ServerCommandSource serverCommandSource = (ServerCommandSource)context.getSource();
/* 32 */     GameRules.Rule rule = serverCommandSource.getServer().getGameRules().get(key);
/* 33 */     rule.set(context, "value");
/* 34 */     serverCommandSource.sendFeedback(() -> Text.translatable("commands.gamerule.set", new Object[] { key.getName(), rule.toString() }), true);
/* 35 */     return rule.getCommandResult();
/*    */   }
/*    */   
/*    */   static <T extends GameRules.Rule<T>> int executeQuery(ServerCommandSource source, GameRules.Key<T> key) {
/* 39 */     GameRules.Rule rule = source.getServer().getGameRules().get(key);
/* 40 */     source.sendFeedback(() -> Text.translatable("commands.gamerule.query", new Object[] { key.getName(), rule.toString() }), false);
/* 41 */     return rule.getCommandResult();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\GameRuleCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */