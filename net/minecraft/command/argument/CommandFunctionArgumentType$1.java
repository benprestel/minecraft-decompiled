/*    */ package net.minecraft.command.argument;
/*    */ 
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.datafixers.util.Either;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import java.util.Collection;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.server.function.CommandFunction;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   implements CommandFunctionArgumentType.FunctionArgument
/*    */ {
/*    */   null(CommandFunctionArgumentType commandFunctionArgumentType, Identifier identifier) {}
/*    */   
/*    */   public Collection<CommandFunction<ServerCommandSource>> getFunctions(CommandContext<ServerCommandSource> context) throws CommandSyntaxException {
/* 38 */     return CommandFunctionArgumentType.getFunctionTag(context, this.field_10785);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Pair<Identifier, Either<CommandFunction<ServerCommandSource>, Collection<CommandFunction<ServerCommandSource>>>> getFunctionOrTag(CommandContext<ServerCommandSource> context) throws CommandSyntaxException {
/* 45 */     return Pair.of(this.field_10785, Either.right(CommandFunctionArgumentType.getFunctionTag(context, this.field_10785)));
/*    */   }
/*    */ 
/*    */   
/*    */   public Pair<Identifier, Collection<CommandFunction<ServerCommandSource>>> getIdentifiedFunctions(CommandContext<ServerCommandSource> context) throws CommandSyntaxException {
/* 50 */     return Pair.of(this.field_10785, CommandFunctionArgumentType.getFunctionTag(context, this.field_10785));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\CommandFunctionArgumentType$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */