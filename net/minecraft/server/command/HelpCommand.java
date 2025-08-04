/*    */ package net.minecraft.server.command;
/*    */ import com.google.common.collect.Iterables;
/*    */ import com.mojang.brigadier.CommandDispatcher;
/*    */ import com.mojang.brigadier.ParseResults;
/*    */ import com.mojang.brigadier.arguments.StringArgumentType;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.context.ParsedCommandNode;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*    */ import com.mojang.brigadier.tree.CommandNode;
/*    */ import java.util.Map;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class HelpCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 17 */     dispatcher.register(
/* 18 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("help")
/* 19 */         .executes(context -> {
/*    */             Map<CommandNode<ServerCommandSource>, String> map = commandDispatcher.getSmartUsage((CommandNode)commandDispatcher.getRoot(), context.getSource());
/*    */ 
/*    */             
/*    */             for (String string : map.values()) {
/*    */               ((ServerCommandSource)context.getSource()).sendFeedback((), false);
/*    */             }
/*    */             
/*    */             return map.size();
/* 28 */           })).then(
/* 29 */           CommandManager.<T>argument("command", (ArgumentType<T>)StringArgumentType.greedyString())
/* 30 */           .executes(context -> {
/*    */               ParseResults<ServerCommandSource> parseResults = commandDispatcher.parse(StringArgumentType.getString(context, "command"), context.getSource());
/*    */               if (parseResults.getContext().getNodes().isEmpty())
/*    */                 throw FAILED_EXCEPTION.create(); 
/*    */               Map<CommandNode<ServerCommandSource>, String> map = commandDispatcher.getSmartUsage(((ParsedCommandNode)Iterables.getLast(parseResults.getContext().getNodes())).getNode(), context.getSource());
/*    */               for (String string : map.values())
/*    */                 ((ServerCommandSource)context.getSource()).sendFeedback((), false); 
/*    */               return map.size();
/*    */             })));
/*    */   }
/*    */   
/*    */   private static final SimpleCommandExceptionType FAILED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.help.failed"));
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\HelpCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */