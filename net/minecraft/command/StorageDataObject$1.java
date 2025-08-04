/*    */ package net.minecraft.command;
/*    */ 
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.builder.ArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.command.argument.IdentifierArgumentType;
/*    */ import net.minecraft.server.command.CommandManager;
/*    */ import net.minecraft.server.command.DataCommand;
/*    */ import net.minecraft.server.command.ServerCommandSource;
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
/*    */   implements DataCommand.ObjectType
/*    */ {
/*    */   null(String string) {}
/*    */   
/*    */   public DataCommandObject getObject(CommandContext<ServerCommandSource> context) {
/* 26 */     return new StorageDataObject(StorageDataObject.of(context), IdentifierArgumentType.getIdentifier(context, this.argumentName));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ArgumentBuilder<ServerCommandSource, ?> addArgumentsToBuilder(ArgumentBuilder<ServerCommandSource, ?> argument, Function<ArgumentBuilder<ServerCommandSource, ?>, ArgumentBuilder<ServerCommandSource, ?>> argumentAdder) {
/* 33 */     return argument.then(CommandManager.literal("storage").then(argumentAdder.apply(CommandManager.argument(this.argumentName, (ArgumentType)IdentifierArgumentType.identifier()).suggests(StorageDataObject.SUGGESTION_PROVIDER))));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\StorageDataObject$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */