/*    */ package net.minecraft.server.command;
/*    */ import com.mojang.brigadier.CommandDispatcher;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import net.minecraft.command.argument.BlockPosArgumentType;
/*    */ import net.minecraft.entity.SpawnGroup;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.SpawnHelper;
/*    */ 
/*    */ public class DebugMobSpawningCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 13 */     LiteralArgumentBuilder<ServerCommandSource> literalArgumentBuilder = (LiteralArgumentBuilder<ServerCommandSource>)CommandManager.literal("debugmobspawning").requires((Predicate)CommandManager.requirePermissionLevel(2));
/*    */     
/* 15 */     for (SpawnGroup spawnGroup : SpawnGroup.values()) {
/* 16 */       literalArgumentBuilder.then(
/* 17 */           CommandManager.literal(spawnGroup.getName())
/* 18 */           .then(
/* 19 */             CommandManager.<T>argument("at", (ArgumentType<T>)BlockPosArgumentType.blockPos())
/* 20 */             .executes(context -> execute((ServerCommandSource)context.getSource(), spawnGroup, BlockPosArgumentType.getLoadedBlockPos(context, "at")))));
/*    */     }
/*    */ 
/*    */ 
/*    */     
/* 25 */     dispatcher.register(literalArgumentBuilder);
/*    */   }
/*    */   
/*    */   private static int execute(ServerCommandSource source, SpawnGroup group, BlockPos pos) {
/* 29 */     SpawnHelper.spawnEntitiesInChunk(group, source.getWorld(), pos);
/* 30 */     return 1;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\DebugMobSpawningCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */