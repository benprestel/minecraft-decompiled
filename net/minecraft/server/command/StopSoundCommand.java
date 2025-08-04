/*    */ package net.minecraft.server.command;
/*    */ import com.mojang.brigadier.CommandDispatcher;
/*    */ import com.mojang.brigadier.arguments.ArgumentType;
/*    */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*    */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*    */ import com.mojang.brigadier.context.CommandContext;
/*    */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*    */ import java.util.Collection;
/*    */ import net.minecraft.command.EntitySelector;
/*    */ import net.minecraft.command.argument.EntityArgumentType;
/*    */ import net.minecraft.command.argument.IdentifierArgumentType;
/*    */ import net.minecraft.command.suggestion.SuggestionProviders;
/*    */ import net.minecraft.network.packet.s2c.play.StopSoundS2CPacket;
/*    */ import net.minecraft.server.network.ServerPlayerEntity;
/*    */ import net.minecraft.sound.SoundCategory;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public class StopSoundCommand {
/*    */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/* 21 */     RequiredArgumentBuilder<ServerCommandSource, EntitySelector> requiredArgumentBuilder = (RequiredArgumentBuilder<ServerCommandSource, EntitySelector>)((RequiredArgumentBuilder)CommandManager.<T>argument("targets", (ArgumentType<T>)EntityArgumentType.players()).executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), null, null))).then(
/* 22 */         CommandManager.literal("*")
/* 23 */         .then(
/* 24 */           CommandManager.<T>argument("sound", (ArgumentType<T>)IdentifierArgumentType.identifier())
/* 25 */           .suggests(SuggestionProviders.cast(SuggestionProviders.AVAILABLE_SOUNDS))
/*    */           
/* 27 */           .executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), null, IdentifierArgumentType.getIdentifier(context, "sound")))));
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 32 */     for (SoundCategory soundCategory : SoundCategory.values()) {
/* 33 */       requiredArgumentBuilder.then((
/* 34 */           (LiteralArgumentBuilder)CommandManager.literal(soundCategory.getName())
/* 35 */           .executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), soundCategory, null)))
/* 36 */           .then(
/* 37 */             CommandManager.<T>argument("sound", (ArgumentType<T>)IdentifierArgumentType.identifier())
/* 38 */             .suggests(SuggestionProviders.cast(SuggestionProviders.AVAILABLE_SOUNDS))
/*    */ 
/*    */             
/* 41 */             .executes(context -> execute((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), soundCategory, IdentifierArgumentType.getIdentifier(context, "sound")))));
/*    */     }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 48 */     dispatcher.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("stopsound").requires((Predicate)CommandManager.requirePermissionLevel(2))).then((ArgumentBuilder)requiredArgumentBuilder));
/*    */   }
/*    */   
/*    */   private static int execute(ServerCommandSource source, Collection<ServerPlayerEntity> targets, @Nullable SoundCategory category, @Nullable Identifier sound) {
/* 52 */     StopSoundS2CPacket stopSoundS2CPacket = new StopSoundS2CPacket(sound, category);
/*    */     
/* 54 */     for (ServerPlayerEntity serverPlayerEntity : targets) {
/* 55 */       serverPlayerEntity.networkHandler.sendPacket((Packet)stopSoundS2CPacket);
/*    */     }
/*    */     
/* 58 */     if (category != null) {
/* 59 */       if (sound != null) {
/* 60 */         source.sendFeedback(() -> Text.translatable("commands.stopsound.success.source.sound", new Object[] { Text.of(identifier), soundCategory.getName() }), true);
/*    */       } else {
/* 62 */         source.sendFeedback(() -> Text.translatable("commands.stopsound.success.source.any", new Object[] { soundCategory.getName() }), true);
/*    */       } 
/* 64 */     } else if (sound != null) {
/* 65 */       source.sendFeedback(() -> Text.translatable("commands.stopsound.success.sourceless.sound", new Object[] { Text.of(identifier) }), true);
/*    */     } else {
/* 67 */       source.sendFeedback(() -> Text.translatable("commands.stopsound.success.sourceless.any"), true);
/*    */     } 
/*    */     
/* 70 */     return targets.size();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\StopSoundCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */