/*    */ package net.minecraft.server.command;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import net.minecraft.command.argument.AngleArgumentType;
/*    */ import net.minecraft.command.argument.BlockPosArgumentType;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public class SetWorldSpawnCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 13 */     dispatcher.register(
/* 14 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("setworldspawn")
/* 15 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/* 16 */         .executes(context -> execute((ServerCommandSource)context.getSource(), BlockPos.ofFloored((Position)((ServerCommandSource)context.getSource()).getPosition()), 0.0F)))
/* 17 */         .then((
/* 18 */           (RequiredArgumentBuilder)CommandManager.<T>argument("pos", (ArgumentType<T>)BlockPosArgumentType.blockPos())
/* 19 */           .executes(context -> execute((ServerCommandSource)context.getSource(), BlockPosArgumentType.getValidBlockPos(context, "pos"), 0.0F)))
/* 20 */           .then(
/* 21 */             CommandManager.<T>argument("angle", (ArgumentType<T>)AngleArgumentType.angle())
/* 22 */             .executes(context -> execute((ServerCommandSource)context.getSource(), BlockPosArgumentType.getValidBlockPos(context, "pos"), AngleArgumentType.getAngle(context, "angle"))))));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static int execute(ServerCommandSource source, BlockPos pos, float angle) {
/* 29 */     ServerWorld serverWorld = source.getWorld();
/* 30 */     if (serverWorld.getRegistryKey() != World.OVERWORLD) {
/* 31 */       source.sendError((Text)Text.translatable("commands.setworldspawn.failure.not_overworld"));
/* 32 */       return 0;
/*    */     } 
/* 34 */     serverWorld.setSpawnPos(pos, angle);
/* 35 */     source.sendFeedback(() -> Text.translatable("commands.setworldspawn.success", new Object[] { Integer.valueOf(blockPos.getX()), Integer.valueOf(blockPos.getY()), Integer.valueOf(blockPos.getZ()), Float.valueOf(f) }), true);
/* 36 */     return 1;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\SetWorldSpawnCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */