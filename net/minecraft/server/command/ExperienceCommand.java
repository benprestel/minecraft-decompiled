/*     */ package net.minecraft.server.command;
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.arguments.IntegerArgumentType;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import com.mojang.brigadier.tree.LiteralCommandNode;
/*     */ import java.util.Collection;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.BiPredicate;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.function.ToIntFunction;
/*     */ import net.minecraft.command.argument.EntityArgumentType;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ 
/*     */ public class ExperienceCommand {
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/*  24 */     LiteralCommandNode<ServerCommandSource> literalCommandNode = dispatcher.register(
/*  25 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("experience")
/*  26 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*  27 */         .then(
/*  28 */           CommandManager.literal("add")
/*  29 */           .then(
/*  30 */             CommandManager.<T>argument("target", (ArgumentType<T>)EntityArgumentType.players())
/*  31 */             .then((
/*  32 */               (RequiredArgumentBuilder)((RequiredArgumentBuilder)CommandManager.<T>argument("amount", (ArgumentType<T>)IntegerArgumentType.integer())
/*     */ 
/*     */               
/*  35 */               .executes(context -> executeAdd((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "target"), IntegerArgumentType.getInteger(context, "amount"), Component.POINTS)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/*  41 */               .then(
/*  42 */                 CommandManager.literal("points")
/*     */ 
/*     */                 
/*  45 */                 .executes(context -> executeAdd((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "target"), IntegerArgumentType.getInteger(context, "amount"), Component.POINTS))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/*  52 */               .then(
/*  53 */                 CommandManager.literal("levels")
/*     */ 
/*     */                 
/*  56 */                 .executes(context -> executeAdd((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "target"), IntegerArgumentType.getInteger(context, "amount"), Component.LEVELS)))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  66 */         .then(
/*  67 */           CommandManager.literal("set")
/*  68 */           .then(
/*  69 */             CommandManager.<T>argument("target", (ArgumentType<T>)EntityArgumentType.players())
/*  70 */             .then((
/*  71 */               (RequiredArgumentBuilder)((RequiredArgumentBuilder)CommandManager.<T>argument("amount", (ArgumentType<T>)IntegerArgumentType.integer(0))
/*     */ 
/*     */               
/*  74 */               .executes(context -> executeSet((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "target"), IntegerArgumentType.getInteger(context, "amount"), Component.POINTS)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/*  80 */               .then(
/*  81 */                 CommandManager.literal("points")
/*     */ 
/*     */                 
/*  84 */                 .executes(context -> executeSet((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "target"), IntegerArgumentType.getInteger(context, "amount"), Component.POINTS))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/*  91 */               .then(
/*  92 */                 CommandManager.literal("levels")
/*     */ 
/*     */                 
/*  95 */                 .executes(context -> executeSet((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "target"), IntegerArgumentType.getInteger(context, "amount"), Component.LEVELS)))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 105 */         .then(
/* 106 */           CommandManager.literal("query")
/* 107 */           .then((
/* 108 */             (RequiredArgumentBuilder)CommandManager.<T>argument("target", (ArgumentType<T>)EntityArgumentType.player())
/* 109 */             .then(
/* 110 */               CommandManager.literal("points")
/* 111 */               .executes(context -> executeQuery((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayer(context, "target"), Component.POINTS))))
/*     */             
/* 113 */             .then(
/* 114 */               CommandManager.literal("levels")
/* 115 */               .executes(context -> executeQuery((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayer(context, "target"), Component.LEVELS))))));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 120 */     dispatcher.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("xp").requires((Predicate)CommandManager.requirePermissionLevel(2))).redirect((CommandNode)literalCommandNode));
/*     */   }
/*     */   private static final SimpleCommandExceptionType SET_POINT_INVALID_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.experience.set.points.invalid"));
/*     */   private static int executeQuery(ServerCommandSource source, ServerPlayerEntity player, Component component) {
/* 124 */     int i = component.getter.applyAsInt(player);
/* 125 */     source.sendFeedback(() -> Text.translatable("commands.experience.query." + component.name, new Object[] { serverPlayerEntity.getDisplayName(), Integer.valueOf(i) }), false);
/* 126 */     return i;
/*     */   }
/*     */   
/*     */   private static int executeAdd(ServerCommandSource source, Collection<? extends ServerPlayerEntity> targets, int amount, Component component) {
/* 130 */     for (ServerPlayerEntity serverPlayerEntity : targets) {
/* 131 */       component.adder.accept(serverPlayerEntity, Integer.valueOf(amount));
/*     */     }
/*     */     
/* 134 */     if (targets.size() == 1) {
/*     */ 
/*     */       
/* 137 */       source.sendFeedback(() -> Text.translatable("commands.experience.add." + component.name + ".success.single", new Object[] { Integer.valueOf(i), ((ServerPlayerEntity)collection.iterator().next()).getDisplayName() }), true);
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 142 */       source.sendFeedback(() -> Text.translatable("commands.experience.add." + component.name + ".success.multiple", new Object[] { Integer.valueOf(i), Integer.valueOf(collection.size()) }), true);
/*     */     } 
/*     */     
/* 145 */     return targets.size();
/*     */   }
/*     */   
/*     */   private static int executeSet(ServerCommandSource source, Collection<? extends ServerPlayerEntity> targets, int amount, Component component) throws CommandSyntaxException {
/* 149 */     int i = 0;
/*     */     
/* 151 */     for (ServerPlayerEntity serverPlayerEntity : targets) {
/* 152 */       if (component.setter.test(serverPlayerEntity, Integer.valueOf(amount))) {
/* 153 */         i++;
/*     */       }
/*     */     } 
/*     */     
/* 157 */     if (i == 0) {
/* 158 */       throw SET_POINT_INVALID_EXCEPTION.create();
/*     */     }
/* 160 */     if (targets.size() == 1) {
/*     */ 
/*     */       
/* 163 */       source.sendFeedback(() -> Text.translatable("commands.experience.set." + component.name + ".success.single", new Object[] { Integer.valueOf(i), ((ServerPlayerEntity)collection.iterator().next()).getDisplayName() }), true);
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 168 */       source.sendFeedback(() -> Text.translatable("commands.experience.set." + component.name + ".success.multiple", new Object[] { Integer.valueOf(i), Integer.valueOf(collection.size()) }), true);
/*     */     } 
/*     */     
/* 171 */     return targets.size();
/*     */   }
/*     */ 
/*     */   
/*     */   private enum Component
/*     */   {
/*     */     POINTS, LEVELS;
/*     */     
/*     */     public final BiConsumer<ServerPlayerEntity, Integer> adder;
/*     */     
/*     */     public final BiPredicate<ServerPlayerEntity, Integer> setter;
/*     */     public final String name;
/*     */     final ToIntFunction<ServerPlayerEntity> getter;
/*     */     
/*     */     static {
/*     */       POINTS = new Component("POINTS", 0, "points", PlayerEntity::addExperience, (player, experience) -> {
/*     */             if (experience.intValue() >= player.getNextLevelExperience()) {
/*     */               return false;
/*     */             }
/*     */             player.setExperiencePoints(experience.intValue());
/*     */             return true;
/*     */           }player -> MathHelper.floor(player.experienceProgress * player.getNextLevelExperience()));
/*     */       LEVELS = new Component("LEVELS", 1, "levels", ServerPlayerEntity::addExperienceLevels, (player, level) -> {
/*     */             player.setExperienceLevel(level.intValue());
/*     */             return true;
/*     */           }player -> player.experienceLevel);
/*     */     }
/*     */     
/*     */     Component(String name, BiConsumer<ServerPlayerEntity, Integer> adder, BiPredicate<ServerPlayerEntity, Integer> setter, ToIntFunction<ServerPlayerEntity> getter) {
/* 200 */       this.adder = adder;
/* 201 */       this.name = name;
/* 202 */       this.setter = setter;
/* 203 */       this.getter = getter;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\ExperienceCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */