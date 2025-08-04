/*     */ package net.minecraft.server.command;
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.arguments.IntegerArgumentType;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import com.mojang.brigadier.suggestion.Suggestions;
/*     */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import net.minecraft.command.CommandSource;
/*     */ import net.minecraft.command.argument.ScoreboardObjectiveArgumentType;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.scoreboard.ReadableScoreboardScore;
/*     */ import net.minecraft.scoreboard.ScoreAccess;
/*     */ import net.minecraft.scoreboard.ScoreHolder;
/*     */ import net.minecraft.scoreboard.Scoreboard;
/*     */ import net.minecraft.scoreboard.ScoreboardCriterion;
/*     */ import net.minecraft.scoreboard.ScoreboardObjective;
/*     */ import net.minecraft.scoreboard.ServerScoreboard;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.text.Text;
/*     */ 
/*     */ public class TriggerCommand {
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/*  30 */     dispatcher.register(
/*  31 */         (LiteralArgumentBuilder)CommandManager.literal("trigger")
/*  32 */         .then((
/*  33 */           (RequiredArgumentBuilder)((RequiredArgumentBuilder)CommandManager.<T>argument("objective", (ArgumentType<T>)ScoreboardObjectiveArgumentType.scoreboardObjective())
/*  34 */           .suggests((context, builder) -> suggestObjectives((ServerCommandSource)context.getSource(), builder))
/*     */           
/*  36 */           .executes(context -> executeSimple((ServerCommandSource)context.getSource(), ((ServerCommandSource)context.getSource()).getPlayerOrThrow(), ScoreboardObjectiveArgumentType.getObjective(context, "objective"))))
/*     */           
/*  38 */           .then(
/*  39 */             CommandManager.literal("add")
/*  40 */             .then(
/*  41 */               CommandManager.<T>argument("value", (ArgumentType<T>)IntegerArgumentType.integer())
/*     */ 
/*     */               
/*  44 */               .executes(context -> executeAdd((ServerCommandSource)context.getSource(), ((ServerCommandSource)context.getSource()).getPlayerOrThrow(), ScoreboardObjectiveArgumentType.getObjective(context, "objective"), IntegerArgumentType.getInteger(context, "value"))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  52 */           .then(
/*  53 */             CommandManager.literal("set")
/*  54 */             .then(
/*  55 */               CommandManager.<T>argument("value", (ArgumentType<T>)IntegerArgumentType.integer())
/*     */ 
/*     */               
/*  58 */               .executes(context -> executeSet((ServerCommandSource)context.getSource(), ((ServerCommandSource)context.getSource()).getPlayerOrThrow(), ScoreboardObjectiveArgumentType.getObjective(context, "objective"), IntegerArgumentType.getInteger(context, "value")))))));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static final SimpleCommandExceptionType FAILED_UNPRIMED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.trigger.failed.unprimed"));
/*     */ 
/*     */   
/*     */   private static final SimpleCommandExceptionType FAILED_INVALID_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.trigger.failed.invalid"));
/*     */ 
/*     */ 
/*     */   
/*     */   public static CompletableFuture<Suggestions> suggestObjectives(ServerCommandSource source, SuggestionsBuilder builder) {
/*  71 */     Entity entity = source.getEntity();
/*  72 */     List<String> list = Lists.newArrayList();
/*  73 */     if (entity != null) {
/*  74 */       ServerScoreboard serverScoreboard = source.getServer().getScoreboard();
/*     */       
/*  76 */       for (ScoreboardObjective scoreboardObjective : serverScoreboard.getObjectives()) {
/*  77 */         if (scoreboardObjective.getCriterion() == ScoreboardCriterion.TRIGGER) {
/*  78 */           ReadableScoreboardScore readableScoreboardScore = serverScoreboard.getScore((ScoreHolder)entity, scoreboardObjective);
/*  79 */           if (readableScoreboardScore != null && !readableScoreboardScore.isLocked()) {
/*  80 */             list.add(scoreboardObjective.getName());
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  86 */     return CommandSource.suggestMatching(list, builder);
/*     */   }
/*     */   
/*     */   private static int executeAdd(ServerCommandSource source, ServerPlayerEntity player, ScoreboardObjective objective, int amount) throws CommandSyntaxException {
/*  90 */     ScoreAccess scoreAccess = getScore((Scoreboard)source.getServer().getScoreboard(), (ScoreHolder)player, objective);
/*  91 */     int i = scoreAccess.incrementScore(amount);
/*  92 */     source.sendFeedback(() -> Text.translatable("commands.trigger.add.success", new Object[] { scoreboardObjective.toHoverableText(), Integer.valueOf(i) }), true);
/*  93 */     return i;
/*     */   }
/*     */   
/*     */   private static int executeSet(ServerCommandSource source, ServerPlayerEntity player, ScoreboardObjective objective, int value) throws CommandSyntaxException {
/*  97 */     ScoreAccess scoreAccess = getScore((Scoreboard)source.getServer().getScoreboard(), (ScoreHolder)player, objective);
/*  98 */     scoreAccess.setScore(value);
/*  99 */     source.sendFeedback(() -> Text.translatable("commands.trigger.set.success", new Object[] { scoreboardObjective.toHoverableText(), Integer.valueOf(i) }), true);
/* 100 */     return value;
/*     */   }
/*     */   
/*     */   private static int executeSimple(ServerCommandSource source, ServerPlayerEntity player, ScoreboardObjective objective) throws CommandSyntaxException {
/* 104 */     ScoreAccess scoreAccess = getScore((Scoreboard)source.getServer().getScoreboard(), (ScoreHolder)player, objective);
/* 105 */     int i = scoreAccess.incrementScore(1);
/* 106 */     source.sendFeedback(() -> Text.translatable("commands.trigger.simple.success", new Object[] { scoreboardObjective.toHoverableText() }), true);
/* 107 */     return i;
/*     */   }
/*     */   
/*     */   private static ScoreAccess getScore(Scoreboard scoreboard, ScoreHolder scoreHolder, ScoreboardObjective objective) throws CommandSyntaxException {
/* 111 */     if (objective.getCriterion() != ScoreboardCriterion.TRIGGER) {
/* 112 */       throw FAILED_INVALID_EXCEPTION.create();
/*     */     }
/* 114 */     ReadableScoreboardScore readableScoreboardScore = scoreboard.getScore(scoreHolder, objective);
/* 115 */     if (readableScoreboardScore == null || readableScoreboardScore.isLocked())
/*     */     {
/*     */ 
/*     */ 
/*     */       
/* 120 */       throw FAILED_UNPRIMED_EXCEPTION.create(); }  ScoreAccess scoreAccess = scoreboard.getOrCreateScore(scoreHolder, objective); scoreAccess.lock(); return scoreAccess;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\TriggerCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */