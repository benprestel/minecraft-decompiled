/*    */ package net.minecraft.command;
/*    */ 
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.builder.ArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.command.argument.BlockPosArgumentType;
/*    */ import net.minecraft.server.command.CommandManager;
/*    */ import net.minecraft.server.command.DataCommand;
/*    */ import net.minecraft.server.command.ServerCommandSource;
/*    */ import net.minecraft.util.math.BlockPos;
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
/*    */   implements DataCommand.ObjectType
/*    */ {
/*    */   null(String string) {}
/*    */   
/*    */   public DataCommandObject getObject(CommandContext<ServerCommandSource> context) throws CommandSyntaxException {
/* 33 */     BlockPos blockPos = BlockPosArgumentType.getLoadedBlockPos(context, this.argumentName + "Pos");
/* 34 */     BlockEntity blockEntity = ((ServerCommandSource)context.getSource()).getWorld().getBlockEntity(blockPos);
/* 35 */     if (blockEntity == null) {
/* 36 */       throw BlockDataObject.INVALID_BLOCK_EXCEPTION.create();
/*    */     }
/* 38 */     return new BlockDataObject(blockEntity, blockPos);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ArgumentBuilder<ServerCommandSource, ?> addArgumentsToBuilder(ArgumentBuilder<ServerCommandSource, ?> argument, Function<ArgumentBuilder<ServerCommandSource, ?>, ArgumentBuilder<ServerCommandSource, ?>> argumentAdder) {
/* 46 */     return argument.then(CommandManager.literal("block").then(argumentAdder.apply(CommandManager.argument(this.argumentName + "Pos", (ArgumentType)BlockPosArgumentType.blockPos()))));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\BlockDataObject$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */