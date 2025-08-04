/*    */ package net.minecraft.server.command;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import java.util.Collection;
/*    */ import net.minecraft.command.argument.BlockPosArgumentType;
/*    */ import net.minecraft.command.argument.EntityArgumentType;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Position;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class SpawnPointCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 17 */     dispatcher.register(
/* 18 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("spawnpoint")
/* 19 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*    */ 
/*    */         
/* 22 */         .executes(context -> execute((ServerCommandSource)context.getSource(), Collections.singleton(((ServerCommandSource)context.getSource()).getPlayerOrThrow()), BlockPos.ofFloored((Position)((ServerCommandSource)context.getSource()).getPosition()), 0.0F)))
/*    */ 
/*    */         
/* 25 */         .then((
/* 26 */           (RequiredArgumentBuilder)CommandManager.<T>argument("targets", (ArgumentType<T>)EntityArgumentType.players())
/*    */           
/* 28 */           .executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), BlockPos.ofFloored((Position)((ServerCommandSource)context.getSource()).getPosition()), 0.0F)))
/*    */           
/* 30 */           .then((
/* 31 */             (RequiredArgumentBuilder)CommandManager.<T>argument("pos", (ArgumentType<T>)BlockPosArgumentType.blockPos())
/*    */             
/* 33 */             .executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), BlockPosArgumentType.getValidBlockPos(context, "pos"), 0.0F)))
/*    */             
/* 35 */             .then(
/* 36 */               CommandManager.<T>argument("angle", (ArgumentType<T>)AngleArgumentType.angle())
/*    */ 
/*    */               
/* 39 */               .executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), BlockPosArgumentType.getValidBlockPos(context, "pos"), AngleArgumentType.getAngle(context, "angle")))))));
/*    */   }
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
/*    */   private static int execute(ServerCommandSource source, Collection<ServerPlayerEntity> targets, BlockPos pos, float angle) {
/* 52 */     RegistryKey<World> registryKey = source.getWorld().getRegistryKey();
/*    */     
/* 54 */     for (ServerPlayerEntity serverPlayerEntity : targets) {
/* 55 */       serverPlayerEntity.setSpawnPoint(new ServerPlayerEntity.Respawn(registryKey, pos, angle, true), false);
/*    */     }
/*    */     
/* 58 */     String string = registryKey.getValue().toString();
/* 59 */     if (targets.size() == 1) {
/*    */ 
/*    */       
/* 62 */       source.sendFeedback(() -> Text.translatable("commands.spawnpoint.success.single", new Object[] { Integer.valueOf(blockPos.getX()), Integer.valueOf(blockPos.getY()), Integer.valueOf(blockPos.getZ()), Float.valueOf(f), string, ((ServerPlayerEntity)collection.iterator().next()).getDisplayName() }), true);
/*    */     
/*    */     }
/*    */     else {
/*    */       
/* 67 */       source.sendFeedback(() -> Text.translatable("commands.spawnpoint.success.multiple", new Object[] { Integer.valueOf(blockPos.getX()), Integer.valueOf(blockPos.getY()), Integer.valueOf(blockPos.getZ()), Float.valueOf(f), string, Integer.valueOf(collection.size()) }), true);
/*    */     } 
/*    */     
/* 70 */     return targets.size();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\SpawnPointCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */