/*    */ package net.minecraft.server.command;
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import com.mojang.brigadier.arguments.IntegerArgumentType;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import java.util.Collection;
/*    */ import net.minecraft.block.entity.SculkShriekerWarningManager;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class WardenSpawnTrackerCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 13 */     dispatcher.register(
/* 14 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("warden_spawn_tracker")
/* 15 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/* 16 */         .then(CommandManager.literal("clear").executes(context -> clearTracker((ServerCommandSource)context.getSource(), (Collection<? extends PlayerEntity>)ImmutableList.of(((ServerCommandSource)context.getSource()).getPlayerOrThrow())))))
/* 17 */         .then(
/* 18 */           CommandManager.literal("set")
/* 19 */           .then(
/* 20 */             CommandManager.<T>argument("warning_level", (ArgumentType<T>)IntegerArgumentType.integer(0, 4))
/*    */ 
/*    */             
/* 23 */             .executes(context -> setWarningLevel((ServerCommandSource)context.getSource(), (Collection<? extends PlayerEntity>)ImmutableList.of(((ServerCommandSource)context.getSource()).getPlayerOrThrow()), IntegerArgumentType.getInteger(context, "warning_level"))))));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static int setWarningLevel(ServerCommandSource source, Collection<? extends PlayerEntity> players, int warningCount) {
/* 32 */     for (PlayerEntity playerEntity : players) {
/* 33 */       playerEntity.getSculkShriekerWarningManager().ifPresent(warningManager -> warningManager.setWarningLevel(i));
/*    */     }
/*    */     
/* 36 */     if (players.size() == 1) {
/*    */       
/* 38 */       source.sendFeedback(() -> Text.translatable("commands.warden_spawn_tracker.set.success.single", new Object[] { ((PlayerEntity)collection.iterator().next()).getDisplayName() }), true);
/*    */     } else {
/*    */       
/* 41 */       source.sendFeedback(() -> Text.translatable("commands.warden_spawn_tracker.set.success.multiple", new Object[] { Integer.valueOf(collection.size()) }), true);
/*    */     } 
/*    */     
/* 44 */     return players.size();
/*    */   }
/*    */   
/*    */   private static int clearTracker(ServerCommandSource source, Collection<? extends PlayerEntity> players) {
/* 48 */     for (PlayerEntity playerEntity : players) {
/* 49 */       playerEntity.getSculkShriekerWarningManager().ifPresent(SculkShriekerWarningManager::reset);
/*    */     }
/*    */     
/* 52 */     if (players.size() == 1) {
/*    */       
/* 54 */       source.sendFeedback(() -> Text.translatable("commands.warden_spawn_tracker.clear.success.single", new Object[] { ((PlayerEntity)collection.iterator().next()).getDisplayName() }), true);
/*    */     } else {
/*    */       
/* 57 */       source.sendFeedback(() -> Text.translatable("commands.warden_spawn_tracker.clear.success.multiple", new Object[] { Integer.valueOf(collection.size()) }), true);
/*    */     } 
/*    */     
/* 60 */     return players.size();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\WardenSpawnTrackerCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */