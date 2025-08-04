/*    */ package net.minecraft.server.command;
/*    */ import com.mojang.brigadier.CommandDispatcher;
/*    */ import com.mojang.brigadier.Message;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*    */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*    */ import net.minecraft.command.argument.EntityArgumentType;
/*    */ import net.minecraft.entity.Entity;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class SpectateCommand {
/* 16 */   private static final SimpleCommandExceptionType SPECTATE_SELF_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.spectate.self")); private static final DynamicCommandExceptionType NOT_SPECTATOR_EXCEPTION; static { NOT_SPECTATOR_EXCEPTION = new DynamicCommandExceptionType(playerName -> Text.stringifiedTranslatable("commands.spectate.not_spectator", new Object[] { playerName })); }
/*    */ 
/*    */   
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 20 */     dispatcher.register(
/* 21 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("spectate")
/* 22 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/* 23 */         .executes(context -> execute((ServerCommandSource)context.getSource(), null, ((ServerCommandSource)context.getSource()).getPlayerOrThrow())))
/* 24 */         .then((
/* 25 */           (RequiredArgumentBuilder)CommandManager.<T>argument("target", (ArgumentType<T>)EntityArgumentType.entity())
/* 26 */           .executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getEntity(context, "target"), ((ServerCommandSource)context.getSource()).getPlayerOrThrow())))
/* 27 */           .then(
/* 28 */             CommandManager.<T>argument("player", (ArgumentType<T>)EntityArgumentType.player())
/* 29 */             .executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getEntity(context, "target"), EntityArgumentType.getPlayer(context, "player"))))));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static int execute(ServerCommandSource source, @Nullable Entity entity, ServerPlayerEntity player) throws CommandSyntaxException {
/* 36 */     if (player == entity)
/* 37 */       throw SPECTATE_SELF_EXCEPTION.create(); 
/* 38 */     if (!player.isSpectator()) {
/* 39 */       throw NOT_SPECTATOR_EXCEPTION.create(player.getDisplayName());
/*    */     }
/* 41 */     player.setCameraEntity(entity);
/* 42 */     if (entity != null) {
/* 43 */       source.sendFeedback(() -> Text.translatable("commands.spectate.success.started", new Object[] { entity.getDisplayName() }), false);
/*    */     } else {
/* 45 */       source.sendFeedback(() -> Text.translatable("commands.spectate.success.stopped"), false);
/*    */     } 
/*    */     
/* 48 */     return 1;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\SpectateCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */