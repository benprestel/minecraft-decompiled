/*     */ package net.minecraft.server.command;
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.arguments.IntegerArgumentType;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import java.util.Collection;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.command.argument.EntityArgumentType;
/*     */ import net.minecraft.command.argument.TextArgumentType;
/*     */ import net.minecraft.command.argument.TimeArgumentType;
/*     */ import net.minecraft.network.packet.Packet;
/*     */ import net.minecraft.network.packet.s2c.play.ClearTitleS2CPacket;
/*     */ import net.minecraft.network.packet.s2c.play.TitleFadeS2CPacket;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.Texts;
/*     */ 
/*     */ public class TitleCommand {
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess) {
/*  24 */     dispatcher.register(
/*  25 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("title")
/*  26 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*  27 */         .then((
/*  28 */           (RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)CommandManager.<T>argument("targets", (ArgumentType<T>)EntityArgumentType.players())
/*  29 */           .then(CommandManager.literal("clear").executes(context -> executeClear((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets")))))
/*  30 */           .then(CommandManager.literal("reset").executes(context -> executeReset((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets")))))
/*  31 */           .then(
/*  32 */             CommandManager.literal("title")
/*  33 */             .then(
/*  34 */               CommandManager.<T>argument("title", (ArgumentType<T>)TextArgumentType.text(registryAccess))
/*     */ 
/*     */               
/*  37 */               .executes(context -> executeTitle((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), TextArgumentType.getTextArgument(context, "title"), "title", net.minecraft.network.packet.s2c.play.TitleS2CPacket::new)))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  46 */           .then(
/*  47 */             CommandManager.literal("subtitle")
/*  48 */             .then(
/*  49 */               CommandManager.<T>argument("title", (ArgumentType<T>)TextArgumentType.text(registryAccess))
/*     */ 
/*     */               
/*  52 */               .executes(context -> executeTitle((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), TextArgumentType.getTextArgument(context, "title"), "subtitle", net.minecraft.network.packet.s2c.play.SubtitleS2CPacket::new)))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  61 */           .then(
/*  62 */             CommandManager.literal("actionbar")
/*  63 */             .then(
/*  64 */               CommandManager.<T>argument("title", (ArgumentType<T>)TextArgumentType.text(registryAccess))
/*     */ 
/*     */               
/*  67 */               .executes(context -> executeTitle((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), TextArgumentType.getTextArgument(context, "title"), "actionbar", net.minecraft.network.packet.s2c.play.OverlayMessageS2CPacket::new)))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  76 */           .then(
/*  77 */             CommandManager.literal("times")
/*  78 */             .then(
/*  79 */               CommandManager.<T>argument("fadeIn", (ArgumentType<T>)TimeArgumentType.time())
/*  80 */               .then(
/*  81 */                 CommandManager.<T>argument("stay", (ArgumentType<T>)TimeArgumentType.time())
/*  82 */                 .then(
/*  83 */                   CommandManager.<T>argument("fadeOut", (ArgumentType<T>)TimeArgumentType.time())
/*     */ 
/*     */                   
/*  86 */                   .executes(context -> executeTimes((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), IntegerArgumentType.getInteger(context, "fadeIn"), IntegerArgumentType.getInteger(context, "stay"), IntegerArgumentType.getInteger(context, "fadeOut")))))))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int executeClear(ServerCommandSource source, Collection<ServerPlayerEntity> targets) {
/* 102 */     ClearTitleS2CPacket clearTitleS2CPacket = new ClearTitleS2CPacket(false);
/*     */     
/* 104 */     for (ServerPlayerEntity serverPlayerEntity : targets) {
/* 105 */       serverPlayerEntity.networkHandler.sendPacket((Packet)clearTitleS2CPacket);
/*     */     }
/*     */     
/* 108 */     if (targets.size() == 1) {
/* 109 */       source.sendFeedback(() -> Text.translatable("commands.title.cleared.single", new Object[] { ((ServerPlayerEntity)collection.iterator().next()).getDisplayName() }), true);
/*     */     } else {
/* 111 */       source.sendFeedback(() -> Text.translatable("commands.title.cleared.multiple", new Object[] { Integer.valueOf(collection.size()) }), true);
/*     */     } 
/*     */     
/* 114 */     return targets.size();
/*     */   }
/*     */   
/*     */   private static int executeReset(ServerCommandSource source, Collection<ServerPlayerEntity> targets) {
/* 118 */     ClearTitleS2CPacket clearTitleS2CPacket = new ClearTitleS2CPacket(true);
/*     */     
/* 120 */     for (ServerPlayerEntity serverPlayerEntity : targets) {
/* 121 */       serverPlayerEntity.networkHandler.sendPacket((Packet)clearTitleS2CPacket);
/*     */     }
/*     */     
/* 124 */     if (targets.size() == 1) {
/* 125 */       source.sendFeedback(() -> Text.translatable("commands.title.reset.single", new Object[] { ((ServerPlayerEntity)collection.iterator().next()).getDisplayName() }), true);
/*     */     } else {
/* 127 */       source.sendFeedback(() -> Text.translatable("commands.title.reset.multiple", new Object[] { Integer.valueOf(collection.size()) }), true);
/*     */     } 
/*     */     
/* 130 */     return targets.size();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static int executeTitle(ServerCommandSource source, Collection<ServerPlayerEntity> targets, Text title, String titleType, Function<Text, Packet<?>> constructor) throws CommandSyntaxException {
/* 136 */     for (ServerPlayerEntity serverPlayerEntity : targets) {
/* 137 */       serverPlayerEntity.networkHandler.sendPacket(constructor.apply(Texts.parse(source, title, (Entity)serverPlayerEntity, 0)));
/*     */     }
/*     */     
/* 140 */     if (targets.size() == 1) {
/*     */       
/* 142 */       source.sendFeedback(() -> Text.translatable("commands.title.show." + string + ".single", new Object[] { ((ServerPlayerEntity)collection.iterator().next()).getDisplayName() }), true);
/*     */     } else {
/*     */       
/* 145 */       source.sendFeedback(() -> Text.translatable("commands.title.show." + string + ".multiple", new Object[] { Integer.valueOf(collection.size()) }), true);
/*     */     } 
/*     */     
/* 148 */     return targets.size();
/*     */   }
/*     */   
/*     */   private static int executeTimes(ServerCommandSource source, Collection<ServerPlayerEntity> targets, int fadeIn, int stay, int fadeOut) {
/* 152 */     TitleFadeS2CPacket titleFadeS2CPacket = new TitleFadeS2CPacket(fadeIn, stay, fadeOut);
/*     */     
/* 154 */     for (ServerPlayerEntity serverPlayerEntity : targets) {
/* 155 */       serverPlayerEntity.networkHandler.sendPacket((Packet)titleFadeS2CPacket);
/*     */     }
/*     */     
/* 158 */     if (targets.size() == 1) {
/* 159 */       source.sendFeedback(() -> Text.translatable("commands.title.times.single", new Object[] { ((ServerPlayerEntity)collection.iterator().next()).getDisplayName() }), true);
/*     */     } else {
/* 161 */       source.sendFeedback(() -> Text.translatable("commands.title.times.multiple", new Object[] { Integer.valueOf(collection.size()) }), true);
/*     */     } 
/*     */     
/* 164 */     return targets.size();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\TitleCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */