/*    */ package net.minecraft.server.command;
/*    */ 
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import net.minecraft.world.GameRules;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   implements GameRules.Visitor
/*    */ {
/*    */   null(LiteralArgumentBuilder literalArgumentBuilder) {}
/*    */   
/*    */   public <T extends GameRules.Rule<T>> void visit(GameRules.Key<T> key, GameRules.Type<T> type) {
/* 19 */     LiteralArgumentBuilder<ServerCommandSource> literalArgumentBuilder = CommandManager.literal(key.getName());
/* 20 */     this.field_19419.then(((LiteralArgumentBuilder)literalArgumentBuilder
/* 21 */         .executes(context -> GameRuleCommand.executeQuery((ServerCommandSource)context.getSource(), key)))
/* 22 */         .then(type.argument("value").executes(context -> GameRuleCommand.executeSet(context, key))));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\GameRuleCommand$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */