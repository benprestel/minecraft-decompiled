/*    */ package net.minecraft.server.command;
/*    */ import com.mojang.brigadier.CommandDispatcher;
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.command.argument.BlockPosArgumentType;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.entity.ai.pathing.MobNavigation;
/*    */ import net.minecraft.entity.ai.pathing.Path;
/*    */ import net.minecraft.entity.mob.MobEntity;
/*    */ import net.minecraft.server.network.DebugInfoSender;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class DebugPathCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 21 */     dispatcher.register(
/* 22 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("debugpath")
/* 23 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/* 24 */         .then(
/* 25 */           CommandManager.<T>argument("to", (ArgumentType<T>)BlockPosArgumentType.blockPos())
/* 26 */           .executes(context -> execute((ServerCommandSource)context.getSource(), BlockPosArgumentType.getLoadedBlockPos(context, "to")))));
/*    */   }
/*    */   private static final SimpleCommandExceptionType SOURCE_NOT_MOB_EXCEPTION = new SimpleCommandExceptionType((Message)Text.literal("Source is not a mob")); private static final SimpleCommandExceptionType PATH_NOT_FOUND_EXCEPTION = new SimpleCommandExceptionType((Message)Text.literal("Path not found"));
/*    */   private static final SimpleCommandExceptionType TARGET_NOT_REACHED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.literal("Target not reached"));
/*    */   
/*    */   private static int execute(ServerCommandSource source, BlockPos pos) throws CommandSyntaxException {
/* 32 */     Entity entity = source.getEntity(); if (!(entity instanceof MobEntity))
/* 33 */       throw SOURCE_NOT_MOB_EXCEPTION.create(); 
/*    */     MobEntity mobEntity = (MobEntity)entity;
/* 35 */     MobNavigation mobNavigation = new MobNavigation(mobEntity, (World)source.getWorld());
/* 36 */     Path path = mobNavigation.findPathTo(pos, 0);
/* 37 */     DebugInfoSender.sendPathfindingData((World)source.getWorld(), mobEntity, path, mobNavigation.getNodeReachProximity());
/* 38 */     if (path == null)
/* 39 */       throw PATH_NOT_FOUND_EXCEPTION.create(); 
/* 40 */     if (!path.reachesTarget()) {
/* 41 */       throw TARGET_NOT_REACHED_EXCEPTION.create();
/*    */     }
/* 43 */     source.sendFeedback(() -> Text.literal("Made path"), true);
/* 44 */     return 1;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\DebugPathCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */