/*     */ package net.minecraft.server.command;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.arguments.BoolArgumentType;
/*     */ import com.mojang.brigadier.arguments.IntegerArgumentType;
/*     */ import com.mojang.brigadier.arguments.StringArgumentType;
/*     */ import com.mojang.brigadier.builder.ArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import com.mojang.brigadier.suggestion.Suggestions;
/*     */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMap;
/*     */ import it.unimi.dsi.fastutil.objects.Object2IntMaps;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.command.CommandSource;
/*     */ import net.minecraft.command.argument.OperationArgumentType;
/*     */ import net.minecraft.command.argument.ScoreHolderArgumentType;
/*     */ import net.minecraft.command.argument.ScoreboardCriterionArgumentType;
/*     */ import net.minecraft.command.argument.ScoreboardObjectiveArgumentType;
/*     */ import net.minecraft.command.argument.ScoreboardSlotArgumentType;
/*     */ import net.minecraft.command.argument.StyleArgumentType;
/*     */ import net.minecraft.command.argument.TextArgumentType;
/*     */ import net.minecraft.scoreboard.ReadableScoreboardScore;
/*     */ import net.minecraft.scoreboard.ScoreAccess;
/*     */ import net.minecraft.scoreboard.ScoreHolder;
/*     */ import net.minecraft.scoreboard.ScoreboardCriterion;
/*     */ import net.minecraft.scoreboard.ScoreboardDisplaySlot;
/*     */ import net.minecraft.scoreboard.ScoreboardObjective;
/*     */ import net.minecraft.scoreboard.ServerScoreboard;
/*     */ import net.minecraft.scoreboard.number.BlankNumberFormat;
/*     */ import net.minecraft.scoreboard.number.FixedNumberFormat;
/*     */ import net.minecraft.scoreboard.number.NumberFormat;
/*     */ import net.minecraft.scoreboard.number.StyledNumberFormat;
/*     */ import net.minecraft.text.Style;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.Texts;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ public class ScoreboardCommand
/*     */ {
/*  63 */   private static final SimpleCommandExceptionType OBJECTIVES_ADD_DUPLICATE_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.scoreboard.objectives.add.duplicate")); private static final SimpleCommandExceptionType OBJECTIVES_DISPLAY_ALREADY_EMPTY_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.scoreboard.objectives.display.alreadyEmpty")); private static final SimpleCommandExceptionType OBJECTIVES_DISPLAY_ALREADY_SET_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.scoreboard.objectives.display.alreadySet")); private static final SimpleCommandExceptionType PLAYERS_ENABLE_FAILED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.scoreboard.players.enable.failed")); private static final SimpleCommandExceptionType PLAYERS_ENABLE_INVALID_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.scoreboard.players.enable.invalid")); static { PLAYERS_GET_NULL_EXCEPTION = new Dynamic2CommandExceptionType((objective, target) -> Text.stringifiedTranslatable("commands.scoreboard.players.get.null", new Object[] { objective, target })); }
/*     */   
/*     */   private static final Dynamic2CommandExceptionType PLAYERS_GET_NULL_EXCEPTION;
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess) {
/*  67 */     dispatcher.register(
/*  68 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("scoreboard")
/*  69 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*  70 */         .then((
/*  71 */           (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("objectives")
/*  72 */           .then(CommandManager.literal("list").executes(context -> executeListObjectives((ServerCommandSource)context.getSource()))))
/*  73 */           .then(
/*  74 */             CommandManager.literal("add")
/*  75 */             .then(
/*  76 */               CommandManager.<T>argument("objective", (ArgumentType<T>)StringArgumentType.word())
/*  77 */               .then((
/*  78 */                 (RequiredArgumentBuilder)CommandManager.<T>argument("criteria", (ArgumentType<T>)ScoreboardCriterionArgumentType.scoreboardCriterion())
/*     */ 
/*     */                 
/*  81 */                 .executes(context -> executeAddObjective((ServerCommandSource)context.getSource(), StringArgumentType.getString(context, "objective"), ScoreboardCriterionArgumentType.getCriterion(context, "criteria"), (Text)Text.literal(StringArgumentType.getString(context, "objective")))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/*  87 */                 .then(
/*  88 */                   CommandManager.<T>argument("displayName", (ArgumentType<T>)TextArgumentType.text(registryAccess))
/*     */ 
/*     */                   
/*  91 */                   .executes(context -> executeAddObjective((ServerCommandSource)context.getSource(), StringArgumentType.getString(context, "objective"), ScoreboardCriterionArgumentType.getCriterion(context, "criteria"), TextArgumentType.parseTextArgument(context, "displayName"))))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 101 */           .then(
/* 102 */             CommandManager.literal("modify")
/* 103 */             .then((
/* 104 */               (RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)CommandManager.<T>argument("objective", (ArgumentType<T>)ScoreboardObjectiveArgumentType.scoreboardObjective())
/* 105 */               .then(
/* 106 */                 CommandManager.literal("displayname")
/* 107 */                 .then(
/* 108 */                   CommandManager.<T>argument("displayName", (ArgumentType<T>)TextArgumentType.text(registryAccess))
/*     */ 
/*     */                   
/* 111 */                   .executes(context -> executeModifyObjective((ServerCommandSource)context.getSource(), ScoreboardObjectiveArgumentType.getObjective(context, "objective"), TextArgumentType.parseTextArgument(context, "displayName"))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 118 */               .then((ArgumentBuilder)makeRenderTypeArguments()))
/* 119 */               .then(
/* 120 */                 CommandManager.literal("displayautoupdate")
/* 121 */                 .then(
/* 122 */                   CommandManager.<T>argument("value", (ArgumentType<T>)BoolArgumentType.bool())
/*     */ 
/*     */                   
/* 125 */                   .executes(commandContext -> executeModifyDisplayAutoUpdate((ServerCommandSource)commandContext.getSource(), ScoreboardObjectiveArgumentType.getObjective(commandContext, "objective"), BoolArgumentType.getBool(commandContext, "value"))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 132 */               .then(
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 137 */                 makeNumberFormatArguments(registryAccess, (ArgumentBuilder)CommandManager.literal("numberformat"), (commandContext, numberFormat) -> executeModifyObjectiveFormat((ServerCommandSource)commandContext.getSource(), ScoreboardObjectiveArgumentType.getObjective(commandContext, "objective"), numberFormat))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 143 */           .then(
/* 144 */             CommandManager.literal("remove")
/* 145 */             .then(
/* 146 */               CommandManager.<T>argument("objective", (ArgumentType<T>)ScoreboardObjectiveArgumentType.scoreboardObjective())
/* 147 */               .executes(context -> executeRemoveObjective((ServerCommandSource)context.getSource(), ScoreboardObjectiveArgumentType.getObjective(context, "objective"))))))
/*     */ 
/*     */           
/* 150 */           .then(
/* 151 */             CommandManager.literal("setdisplay")
/* 152 */             .then((
/* 153 */               (RequiredArgumentBuilder)CommandManager.<T>argument("slot", (ArgumentType<T>)ScoreboardSlotArgumentType.scoreboardSlot())
/* 154 */               .executes(context -> executeClearDisplay((ServerCommandSource)context.getSource(), ScoreboardSlotArgumentType.getScoreboardSlot(context, "slot"))))
/* 155 */               .then(
/* 156 */                 CommandManager.<T>argument("objective", (ArgumentType<T>)ScoreboardObjectiveArgumentType.scoreboardObjective())
/*     */ 
/*     */                 
/* 159 */                 .executes(context -> executeSetDisplay((ServerCommandSource)context.getSource(), ScoreboardSlotArgumentType.getScoreboardSlot(context, "slot"), ScoreboardObjectiveArgumentType.getObjective(context, "objective"))))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 168 */         .then((
/* 169 */           (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("players")
/* 170 */           .then((
/* 171 */             (LiteralArgumentBuilder)CommandManager.literal("list")
/* 172 */             .executes(context -> executeListPlayers((ServerCommandSource)context.getSource())))
/* 173 */             .then(
/* 174 */               CommandManager.<T>argument("target", (ArgumentType<T>)ScoreHolderArgumentType.scoreHolder())
/* 175 */               .suggests(ScoreHolderArgumentType.SUGGESTION_PROVIDER)
/* 176 */               .executes(context -> executeListScores((ServerCommandSource)context.getSource(), ScoreHolderArgumentType.getScoreHolder(context, "target"))))))
/*     */ 
/*     */           
/* 179 */           .then(
/* 180 */             CommandManager.literal("set")
/* 181 */             .then(
/* 182 */               CommandManager.<T>argument("targets", (ArgumentType<T>)ScoreHolderArgumentType.scoreHolders())
/* 183 */               .suggests(ScoreHolderArgumentType.SUGGESTION_PROVIDER)
/* 184 */               .then(
/* 185 */                 CommandManager.<T>argument("objective", (ArgumentType<T>)ScoreboardObjectiveArgumentType.scoreboardObjective())
/* 186 */                 .then(
/* 187 */                   CommandManager.<T>argument("score", (ArgumentType<T>)IntegerArgumentType.integer())
/*     */ 
/*     */                   
/* 190 */                   .executes(context -> executeSet((ServerCommandSource)context.getSource(), ScoreHolderArgumentType.getScoreboardScoreHolders(context, "targets"), ScoreboardObjectiveArgumentType.getWritableObjective(context, "objective"), IntegerArgumentType.getInteger(context, "score"))))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 200 */           .then(
/* 201 */             CommandManager.literal("get")
/* 202 */             .then(
/* 203 */               CommandManager.<T>argument("target", (ArgumentType<T>)ScoreHolderArgumentType.scoreHolder())
/* 204 */               .suggests(ScoreHolderArgumentType.SUGGESTION_PROVIDER)
/* 205 */               .then(
/* 206 */                 CommandManager.<T>argument("objective", (ArgumentType<T>)ScoreboardObjectiveArgumentType.scoreboardObjective())
/*     */ 
/*     */                 
/* 209 */                 .executes(context -> executeGet((ServerCommandSource)context.getSource(), ScoreHolderArgumentType.getScoreHolder(context, "target"), ScoreboardObjectiveArgumentType.getObjective(context, "objective")))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 217 */           .then(
/* 218 */             CommandManager.literal("add")
/* 219 */             .then(
/* 220 */               CommandManager.<T>argument("targets", (ArgumentType<T>)ScoreHolderArgumentType.scoreHolders())
/* 221 */               .suggests(ScoreHolderArgumentType.SUGGESTION_PROVIDER)
/* 222 */               .then(
/* 223 */                 CommandManager.<T>argument("objective", (ArgumentType<T>)ScoreboardObjectiveArgumentType.scoreboardObjective())
/* 224 */                 .then(
/* 225 */                   CommandManager.<T>argument("score", (ArgumentType<T>)IntegerArgumentType.integer(0))
/*     */ 
/*     */                   
/* 228 */                   .executes(context -> executeAdd((ServerCommandSource)context.getSource(), ScoreHolderArgumentType.getScoreboardScoreHolders(context, "targets"), ScoreboardObjectiveArgumentType.getWritableObjective(context, "objective"), IntegerArgumentType.getInteger(context, "score"))))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 238 */           .then(
/* 239 */             CommandManager.literal("remove")
/* 240 */             .then(
/* 241 */               CommandManager.<T>argument("targets", (ArgumentType<T>)ScoreHolderArgumentType.scoreHolders())
/* 242 */               .suggests(ScoreHolderArgumentType.SUGGESTION_PROVIDER)
/* 243 */               .then(
/* 244 */                 CommandManager.<T>argument("objective", (ArgumentType<T>)ScoreboardObjectiveArgumentType.scoreboardObjective())
/* 245 */                 .then(
/* 246 */                   CommandManager.<T>argument("score", (ArgumentType<T>)IntegerArgumentType.integer(0))
/*     */ 
/*     */                   
/* 249 */                   .executes(context -> executeRemove((ServerCommandSource)context.getSource(), ScoreHolderArgumentType.getScoreboardScoreHolders(context, "targets"), ScoreboardObjectiveArgumentType.getWritableObjective(context, "objective"), IntegerArgumentType.getInteger(context, "score"))))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 259 */           .then(
/* 260 */             CommandManager.literal("reset")
/* 261 */             .then((
/* 262 */               (RequiredArgumentBuilder)CommandManager.<T>argument("targets", (ArgumentType<T>)ScoreHolderArgumentType.scoreHolders())
/* 263 */               .suggests(ScoreHolderArgumentType.SUGGESTION_PROVIDER)
/* 264 */               .executes(context -> executeReset((ServerCommandSource)context.getSource(), ScoreHolderArgumentType.getScoreboardScoreHolders(context, "targets"))))
/* 265 */               .then(
/* 266 */                 CommandManager.<T>argument("objective", (ArgumentType<T>)ScoreboardObjectiveArgumentType.scoreboardObjective())
/*     */ 
/*     */                 
/* 269 */                 .executes(context -> executeReset((ServerCommandSource)context.getSource(), ScoreHolderArgumentType.getScoreboardScoreHolders(context, "targets"), ScoreboardObjectiveArgumentType.getObjective(context, "objective")))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 277 */           .then(
/* 278 */             CommandManager.literal("enable")
/* 279 */             .then(
/* 280 */               CommandManager.<T>argument("targets", (ArgumentType<T>)ScoreHolderArgumentType.scoreHolders())
/* 281 */               .suggests(ScoreHolderArgumentType.SUGGESTION_PROVIDER)
/* 282 */               .then(
/* 283 */                 CommandManager.<T>argument("objective", (ArgumentType<T>)ScoreboardObjectiveArgumentType.scoreboardObjective())
/*     */                 
/* 285 */                 .suggests((context, builder) -> suggestDisabled((ServerCommandSource)context.getSource(), ScoreHolderArgumentType.getScoreboardScoreHolders(context, "targets"), builder))
/*     */ 
/*     */ 
/*     */                 
/* 289 */                 .executes(context -> executeEnable((ServerCommandSource)context.getSource(), ScoreHolderArgumentType.getScoreboardScoreHolders(context, "targets"), ScoreboardObjectiveArgumentType.getObjective(context, "objective")))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 297 */           .then((
/* 298 */             (LiteralArgumentBuilder)CommandManager.literal("display")
/* 299 */             .then(
/* 300 */               CommandManager.literal("name")
/* 301 */               .then(
/* 302 */                 CommandManager.<T>argument("targets", (ArgumentType<T>)ScoreHolderArgumentType.scoreHolders())
/* 303 */                 .suggests(ScoreHolderArgumentType.SUGGESTION_PROVIDER)
/* 304 */                 .then((
/* 305 */                   (RequiredArgumentBuilder)CommandManager.<T>argument("objective", (ArgumentType<T>)ScoreboardObjectiveArgumentType.scoreboardObjective())
/* 306 */                   .then(
/* 307 */                     CommandManager.<T>argument("name", (ArgumentType<T>)TextArgumentType.text(registryAccess))
/*     */ 
/*     */                     
/* 310 */                     .executes(commandContext -> executeSetDisplayName((ServerCommandSource)commandContext.getSource(), ScoreHolderArgumentType.getScoreboardScoreHolders(commandContext, "targets"), ScoreboardObjectiveArgumentType.getObjective(commandContext, "objective"), TextArgumentType.parseTextArgument(commandContext, "name")))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                   
/* 319 */                   .executes(commandContext -> executeSetDisplayName((ServerCommandSource)commandContext.getSource(), ScoreHolderArgumentType.getScoreboardScoreHolders(commandContext, "targets"), ScoreboardObjectiveArgumentType.getObjective(commandContext, "objective"), null))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 328 */             .then(
/* 329 */               CommandManager.literal("numberformat")
/* 330 */               .then(
/* 331 */                 CommandManager.<T>argument("targets", (ArgumentType<T>)ScoreHolderArgumentType.scoreHolders())
/* 332 */                 .suggests(ScoreHolderArgumentType.SUGGESTION_PROVIDER)
/* 333 */                 .then(
/*     */ 
/*     */                   
/* 336 */                   makeNumberFormatArguments(registryAccess, (ArgumentBuilder<ServerCommandSource, ?>)CommandManager.argument("objective", (ArgumentType<?>)ScoreboardObjectiveArgumentType.scoreboardObjective()), (commandContext, numberFormat) -> executeSetNumberFormat((ServerCommandSource)commandContext.getSource(), ScoreHolderArgumentType.getScoreboardScoreHolders(commandContext, "targets"), ScoreboardObjectiveArgumentType.getObjective(commandContext, "objective"), numberFormat)))))))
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
/* 348 */           .then(
/* 349 */             CommandManager.literal("operation")
/* 350 */             .then(
/* 351 */               CommandManager.<T>argument("targets", (ArgumentType<T>)ScoreHolderArgumentType.scoreHolders())
/* 352 */               .suggests(ScoreHolderArgumentType.SUGGESTION_PROVIDER)
/* 353 */               .then(
/* 354 */                 CommandManager.<T>argument("targetObjective", (ArgumentType<T>)ScoreboardObjectiveArgumentType.scoreboardObjective())
/* 355 */                 .then(
/* 356 */                   CommandManager.<T>argument("operation", (ArgumentType<T>)OperationArgumentType.operation())
/* 357 */                   .then(
/* 358 */                     CommandManager.<T>argument("source", (ArgumentType<T>)ScoreHolderArgumentType.scoreHolders())
/* 359 */                     .suggests(ScoreHolderArgumentType.SUGGESTION_PROVIDER)
/* 360 */                     .then(
/* 361 */                       CommandManager.<T>argument("sourceObjective", (ArgumentType<T>)ScoreboardObjectiveArgumentType.scoreboardObjective())
/*     */ 
/*     */                       
/* 364 */                       .executes(context -> executeOperation((ServerCommandSource)context.getSource(), ScoreHolderArgumentType.getScoreboardScoreHolders(context, "targets"), ScoreboardObjectiveArgumentType.getWritableObjective(context, "targetObjective"), OperationArgumentType.getOperation(context, "operation"), ScoreHolderArgumentType.getScoreboardScoreHolders(context, "source"), ScoreboardObjectiveArgumentType.getObjective(context, "sourceObjective")))))))))));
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static ArgumentBuilder<ServerCommandSource, ?> makeNumberFormatArguments(CommandRegistryAccess registryAccess, ArgumentBuilder<ServerCommandSource, ?> argumentBuilder, NumberFormatCommandExecutor executor) {
/* 385 */     return argumentBuilder.then(CommandManager.literal("blank").executes(context -> numberFormatCommandExecutor.run(context, (NumberFormat)BlankNumberFormat.INSTANCE)))
/* 386 */       .then(CommandManager.literal("fixed").then(CommandManager.<T>argument("contents", (ArgumentType<T>)TextArgumentType.text(registryAccess)).executes(context -> {
/*     */               Text text = TextArgumentType.parseTextArgument(context, "contents");
/*     */               
/*     */               return numberFormatCommandExecutor.run(context, (NumberFormat)new FixedNumberFormat(text));
/* 390 */             }))).then(CommandManager.literal("styled").then(CommandManager.<T>argument("style", (ArgumentType<T>)StyleArgumentType.style(registryAccess)).executes(context -> {
/*     */               Style style = StyleArgumentType.getStyle(context, "style");
/*     */               
/*     */               return numberFormatCommandExecutor.run(context, (NumberFormat)new StyledNumberFormat(style));
/* 394 */             }))).executes(context -> numberFormatCommandExecutor.run(context, null));
/*     */   }
/*     */   
/*     */   private static LiteralArgumentBuilder<ServerCommandSource> makeRenderTypeArguments() {
/* 398 */     LiteralArgumentBuilder<ServerCommandSource> literalArgumentBuilder = CommandManager.literal("rendertype");
/*     */     
/* 400 */     for (ScoreboardCriterion.RenderType renderType : ScoreboardCriterion.RenderType.values()) {
/* 401 */       literalArgumentBuilder.then(CommandManager.literal(renderType.getName())
/*     */           
/* 403 */           .executes(context -> executeModifyRenderType((ServerCommandSource)context.getSource(), ScoreboardObjectiveArgumentType.getObjective(context, "objective"), renderType)));
/*     */     }
/*     */ 
/*     */     
/* 407 */     return literalArgumentBuilder;
/*     */   }
/*     */   
/*     */   private static CompletableFuture<Suggestions> suggestDisabled(ServerCommandSource source, Collection<ScoreHolder> targets, SuggestionsBuilder builder) {
/* 411 */     List<String> list = Lists.newArrayList();
/* 412 */     ServerScoreboard serverScoreboard = source.getServer().getScoreboard();
/*     */     
/* 414 */     for (ScoreboardObjective scoreboardObjective : serverScoreboard.getObjectives()) {
/* 415 */       if (scoreboardObjective.getCriterion() == ScoreboardCriterion.TRIGGER) {
/* 416 */         boolean bl = false;
/*     */         
/* 418 */         for (ScoreHolder scoreHolder : targets) {
/* 419 */           ReadableScoreboardScore readableScoreboardScore = serverScoreboard.getScore(scoreHolder, scoreboardObjective);
/* 420 */           if (readableScoreboardScore == null || readableScoreboardScore.isLocked()) {
/* 421 */             bl = true;
/*     */             
/*     */             break;
/*     */           } 
/*     */         } 
/* 426 */         if (bl) {
/* 427 */           list.add(scoreboardObjective.getName());
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 432 */     return CommandSource.suggestMatching(list, builder);
/*     */   }
/*     */   
/*     */   private static int executeGet(ServerCommandSource source, ScoreHolder scoreHolder, ScoreboardObjective objective) throws CommandSyntaxException {
/* 436 */     ServerScoreboard serverScoreboard = source.getServer().getScoreboard();
/* 437 */     ReadableScoreboardScore readableScoreboardScore = serverScoreboard.getScore(scoreHolder, objective);
/* 438 */     if (readableScoreboardScore == null) {
/* 439 */       throw PLAYERS_GET_NULL_EXCEPTION.create(objective.getName(), scoreHolder.getStyledDisplayName());
/*     */     }
/*     */ 
/*     */     
/* 443 */     source.sendFeedback(() -> Text.translatable("commands.scoreboard.players.get.success", new Object[] { scoreHolder.getStyledDisplayName(), Integer.valueOf(readableScoreboardScore.getScore()), scoreboardObjective.toHoverableText() }), false);
/*     */ 
/*     */ 
/*     */     
/* 447 */     return readableScoreboardScore.getScore();
/*     */   }
/*     */ 
/*     */   
/*     */   private static Text getNextDisplayName(Collection<ScoreHolder> targets) {
/* 452 */     return ((ScoreHolder)targets.iterator().next()).getStyledDisplayName();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int executeOperation(ServerCommandSource source, Collection<ScoreHolder> targets, ScoreboardObjective targetObjective, OperationArgumentType.Operation operation, Collection<ScoreHolder> sources, ScoreboardObjective sourceObjectives) throws CommandSyntaxException {
/* 463 */     ServerScoreboard serverScoreboard = source.getServer().getScoreboard();
/* 464 */     int i = 0;
/*     */     
/* 466 */     for (ScoreHolder scoreHolder : targets) {
/* 467 */       ScoreAccess scoreAccess = serverScoreboard.getOrCreateScore(scoreHolder, targetObjective);
/*     */       
/* 469 */       for (ScoreHolder scoreHolder2 : sources) {
/* 470 */         ScoreAccess scoreAccess2 = serverScoreboard.getOrCreateScore(scoreHolder2, sourceObjectives);
/* 471 */         operation.apply(scoreAccess, scoreAccess2);
/*     */       } 
/*     */       
/* 474 */       i += scoreAccess.getScore();
/*     */     } 
/*     */     
/* 477 */     if (targets.size() == 1) {
/* 478 */       int j = i;
/*     */       
/* 480 */       source.sendFeedback(() -> Text.translatable("commands.scoreboard.players.operation.success.single", new Object[] { scoreboardObjective.toHoverableText(), getNextDisplayName(collection), Integer.valueOf(i) }), true);
/*     */     }
/*     */     else {
/*     */       
/* 484 */       source.sendFeedback(() -> Text.translatable("commands.scoreboard.players.operation.success.multiple", new Object[] { scoreboardObjective.toHoverableText(), Integer.valueOf(collection.size()) }), true);
/*     */     } 
/*     */ 
/*     */     
/* 488 */     return i;
/*     */   }
/*     */   
/*     */   private static int executeEnable(ServerCommandSource source, Collection<ScoreHolder> targets, ScoreboardObjective objective) throws CommandSyntaxException {
/* 492 */     if (objective.getCriterion() != ScoreboardCriterion.TRIGGER) {
/* 493 */       throw PLAYERS_ENABLE_INVALID_EXCEPTION.create();
/*     */     }
/* 495 */     ServerScoreboard serverScoreboard = source.getServer().getScoreboard();
/* 496 */     int i = 0;
/*     */     
/* 498 */     for (ScoreHolder scoreHolder : targets) {
/* 499 */       ScoreAccess scoreAccess = serverScoreboard.getOrCreateScore(scoreHolder, objective);
/* 500 */       if (scoreAccess.isLocked()) {
/* 501 */         scoreAccess.unlock();
/* 502 */         i++;
/*     */       } 
/*     */     } 
/*     */     
/* 506 */     if (i == 0) {
/* 507 */       throw PLAYERS_ENABLE_FAILED_EXCEPTION.create();
/*     */     }
/* 509 */     if (targets.size() == 1) {
/*     */       
/* 511 */       source.sendFeedback(() -> Text.translatable("commands.scoreboard.players.enable.success.single", new Object[] { scoreboardObjective.toHoverableText(), getNextDisplayName(collection) }), true);
/*     */     } else {
/*     */       
/* 514 */       source.sendFeedback(() -> Text.translatable("commands.scoreboard.players.enable.success.multiple", new Object[] { scoreboardObjective.toHoverableText(), Integer.valueOf(collection.size()) }), true);
/*     */     } 
/*     */     
/* 517 */     return i;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static int executeReset(ServerCommandSource source, Collection<ScoreHolder> targets) {
/* 523 */     ServerScoreboard serverScoreboard = source.getServer().getScoreboard();
/*     */     
/* 525 */     for (ScoreHolder scoreHolder : targets) {
/* 526 */       serverScoreboard.removeScores(scoreHolder);
/*     */     }
/*     */     
/* 529 */     if (targets.size() == 1) {
/* 530 */       source.sendFeedback(() -> Text.translatable("commands.scoreboard.players.reset.all.single", new Object[] { getNextDisplayName(collection) }), true);
/*     */     } else {
/* 532 */       source.sendFeedback(() -> Text.translatable("commands.scoreboard.players.reset.all.multiple", new Object[] { Integer.valueOf(collection.size()) }), true);
/*     */     } 
/*     */     
/* 535 */     return targets.size();
/*     */   }
/*     */   
/*     */   private static int executeReset(ServerCommandSource source, Collection<ScoreHolder> targets, ScoreboardObjective objective) {
/* 539 */     ServerScoreboard serverScoreboard = source.getServer().getScoreboard();
/*     */     
/* 541 */     for (ScoreHolder scoreHolder : targets) {
/* 542 */       serverScoreboard.removeScore(scoreHolder, objective);
/*     */     }
/*     */     
/* 545 */     if (targets.size() == 1) {
/*     */       
/* 547 */       source.sendFeedback(() -> Text.translatable("commands.scoreboard.players.reset.specific.single", new Object[] { scoreboardObjective.toHoverableText(), getNextDisplayName(collection) }), true);
/*     */     } else {
/*     */       
/* 550 */       source.sendFeedback(() -> Text.translatable("commands.scoreboard.players.reset.specific.multiple", new Object[] { scoreboardObjective.toHoverableText(), Integer.valueOf(collection.size()) }), true);
/*     */     } 
/*     */     
/* 553 */     return targets.size();
/*     */   }
/*     */   
/*     */   private static int executeSet(ServerCommandSource source, Collection<ScoreHolder> targets, ScoreboardObjective objective, int score) {
/* 557 */     ServerScoreboard serverScoreboard = source.getServer().getScoreboard();
/*     */     
/* 559 */     for (ScoreHolder scoreHolder : targets) {
/* 560 */       serverScoreboard.getOrCreateScore(scoreHolder, objective).setScore(score);
/*     */     }
/*     */     
/* 563 */     if (targets.size() == 1) {
/*     */       
/* 565 */       source.sendFeedback(() -> Text.translatable("commands.scoreboard.players.set.success.single", new Object[] { scoreboardObjective.toHoverableText(), getNextDisplayName(collection), Integer.valueOf(i) }), true);
/*     */     } else {
/*     */       
/* 568 */       source.sendFeedback(() -> Text.translatable("commands.scoreboard.players.set.success.multiple", new Object[] { scoreboardObjective.toHoverableText(), Integer.valueOf(collection.size()), Integer.valueOf(i) }), true);
/*     */     } 
/*     */     
/* 571 */     return score * targets.size();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static int executeSetDisplayName(ServerCommandSource source, Collection<ScoreHolder> targets, ScoreboardObjective objective, @Nullable Text displayName) {
/* 577 */     ServerScoreboard serverScoreboard = source.getServer().getScoreboard();
/*     */     
/* 579 */     for (ScoreHolder scoreHolder : targets) {
/* 580 */       serverScoreboard.getOrCreateScore(scoreHolder, objective).setDisplayText(displayName);
/*     */     }
/*     */     
/* 583 */     if (displayName == null) {
/* 584 */       if (targets.size() == 1)
/*     */       {
/* 586 */         source.sendFeedback(() -> Text.translatable("commands.scoreboard.players.display.name.clear.success.single", new Object[] { getNextDisplayName(collection), scoreboardObjective.toHoverableText() }), true);
/*     */       }
/*     */       else
/*     */       {
/* 590 */         source.sendFeedback(() -> Text.translatable("commands.scoreboard.players.display.name.clear.success.multiple", new Object[] { Integer.valueOf(collection.size()), scoreboardObjective.toHoverableText() }), true);
/*     */       }
/*     */     
/* 593 */     } else if (targets.size() == 1) {
/*     */ 
/*     */       
/* 596 */       source.sendFeedback(() -> Text.translatable("commands.scoreboard.players.display.name.set.success.single", new Object[] { text, getNextDisplayName(collection), scoreboardObjective.toHoverableText() }), true);
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */       
/* 602 */       source.sendFeedback(() -> Text.translatable("commands.scoreboard.players.display.name.set.success.multiple", new Object[] { text, Integer.valueOf(collection.size()), scoreboardObjective.toHoverableText() }), true);
/*     */     } 
/*     */ 
/*     */     
/* 606 */     return targets.size();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static int executeSetNumberFormat(ServerCommandSource source, Collection<ScoreHolder> targets, ScoreboardObjective objective, @Nullable NumberFormat numberFormat) {
/* 612 */     ServerScoreboard serverScoreboard = source.getServer().getScoreboard();
/*     */     
/* 614 */     for (ScoreHolder scoreHolder : targets) {
/* 615 */       serverScoreboard.getOrCreateScore(scoreHolder, objective).setNumberFormat(numberFormat);
/*     */     }
/*     */     
/* 618 */     if (numberFormat == null) {
/* 619 */       if (targets.size() == 1)
/*     */       {
/* 621 */         source.sendFeedback(() -> Text.translatable("commands.scoreboard.players.display.numberFormat.clear.success.single", new Object[] { getNextDisplayName(collection), scoreboardObjective.toHoverableText() }), true);
/*     */       
/*     */       }
/*     */       else
/*     */       {
/* 626 */         source.sendFeedback(() -> Text.translatable("commands.scoreboard.players.display.numberFormat.clear.success.multiple", new Object[] { Integer.valueOf(collection.size()), scoreboardObjective.toHoverableText() }), true);
/*     */       }
/*     */     
/* 629 */     } else if (targets.size() == 1) {
/*     */       
/* 631 */       source.sendFeedback(() -> Text.translatable("commands.scoreboard.players.display.numberFormat.set.success.single", new Object[] { getNextDisplayName(collection), scoreboardObjective.toHoverableText() }), true);
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 636 */       source.sendFeedback(() -> Text.translatable("commands.scoreboard.players.display.numberFormat.set.success.multiple", new Object[] { Integer.valueOf(collection.size()), scoreboardObjective.toHoverableText() }), true);
/*     */     } 
/*     */ 
/*     */     
/* 640 */     return targets.size();
/*     */   }
/*     */   
/*     */   private static int executeAdd(ServerCommandSource source, Collection<ScoreHolder> targets, ScoreboardObjective objective, int score) {
/* 644 */     ServerScoreboard serverScoreboard = source.getServer().getScoreboard();
/* 645 */     int i = 0;
/*     */     
/* 647 */     for (ScoreHolder scoreHolder : targets) {
/* 648 */       ScoreAccess scoreAccess = serverScoreboard.getOrCreateScore(scoreHolder, objective);
/* 649 */       scoreAccess.setScore(scoreAccess.getScore() + score);
/* 650 */       i += scoreAccess.getScore();
/*     */     } 
/*     */     
/* 653 */     if (targets.size() == 1) {
/* 654 */       int j = i;
/*     */       
/* 656 */       source.sendFeedback(() -> Text.translatable("commands.scoreboard.players.add.success.single", new Object[] { Integer.valueOf(i), scoreboardObjective.toHoverableText(), getNextDisplayName(collection), Integer.valueOf(j) }), true);
/*     */     } else {
/*     */       
/* 659 */       source.sendFeedback(() -> Text.translatable("commands.scoreboard.players.add.success.multiple", new Object[] { Integer.valueOf(i), scoreboardObjective.toHoverableText(), Integer.valueOf(collection.size()) }), true);
/*     */     } 
/*     */     
/* 662 */     return i;
/*     */   }
/*     */   
/*     */   private static int executeRemove(ServerCommandSource source, Collection<ScoreHolder> targets, ScoreboardObjective objective, int score) {
/* 666 */     ServerScoreboard serverScoreboard = source.getServer().getScoreboard();
/* 667 */     int i = 0;
/*     */     
/* 669 */     for (ScoreHolder scoreHolder : targets) {
/* 670 */       ScoreAccess scoreAccess = serverScoreboard.getOrCreateScore(scoreHolder, objective);
/* 671 */       scoreAccess.setScore(scoreAccess.getScore() - score);
/* 672 */       i += scoreAccess.getScore();
/*     */     } 
/*     */     
/* 675 */     if (targets.size() == 1) {
/* 676 */       int j = i;
/*     */       
/* 678 */       source.sendFeedback(() -> Text.translatable("commands.scoreboard.players.remove.success.single", new Object[] { Integer.valueOf(i), scoreboardObjective.toHoverableText(), getNextDisplayName(collection), Integer.valueOf(j) }), true);
/*     */     } else {
/*     */       
/* 681 */       source.sendFeedback(() -> Text.translatable("commands.scoreboard.players.remove.success.multiple", new Object[] { Integer.valueOf(i), scoreboardObjective.toHoverableText(), Integer.valueOf(collection.size()) }), true);
/*     */     } 
/*     */     
/* 684 */     return i;
/*     */   }
/*     */   
/*     */   private static int executeListPlayers(ServerCommandSource source) {
/* 688 */     Collection<ScoreHolder> collection = source.getServer().getScoreboard().getKnownScoreHolders();
/* 689 */     if (collection.isEmpty()) {
/* 690 */       source.sendFeedback(() -> Text.translatable("commands.scoreboard.players.list.empty"), false);
/*     */     } else {
/*     */       
/* 693 */       source.sendFeedback(() -> Text.translatable("commands.scoreboard.players.list.success", new Object[] { Integer.valueOf(collection.size()), Texts.join(collection, ScoreHolder::getStyledDisplayName) }), false);
/*     */     } 
/*     */ 
/*     */     
/* 697 */     return collection.size();
/*     */   }
/*     */   
/*     */   private static int executeListScores(ServerCommandSource source, ScoreHolder scoreHolder) {
/* 701 */     Object2IntMap<ScoreboardObjective> object2IntMap = source.getServer().getScoreboard().getScoreHolderObjectives(scoreHolder);
/* 702 */     if (object2IntMap.isEmpty()) {
/* 703 */       source.sendFeedback(() -> Text.translatable("commands.scoreboard.players.list.entity.empty", new Object[] { scoreHolder.getStyledDisplayName() }), false);
/*     */     } else {
/*     */       
/* 706 */       source.sendFeedback(() -> Text.translatable("commands.scoreboard.players.list.entity.success", new Object[] { scoreHolder.getStyledDisplayName(), Integer.valueOf(object2IntMap.size()) }), false);
/*     */ 
/*     */       
/* 709 */       Object2IntMaps.fastForEach(object2IntMap, entry -> serverCommandSource.sendFeedback((), false));
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 717 */     return object2IntMap.size();
/*     */   }
/*     */   
/*     */   private static int executeClearDisplay(ServerCommandSource source, ScoreboardDisplaySlot slot) throws CommandSyntaxException {
/* 721 */     ServerScoreboard serverScoreboard = source.getServer().getScoreboard();
/* 722 */     if (serverScoreboard.getObjectiveForSlot(slot) == null) {
/* 723 */       throw OBJECTIVES_DISPLAY_ALREADY_EMPTY_EXCEPTION.create();
/*     */     }
/* 725 */     serverScoreboard.setObjectiveSlot(slot, null);
/* 726 */     source.sendFeedback(() -> Text.translatable("commands.scoreboard.objectives.display.cleared", new Object[] { scoreboardDisplaySlot.asString() }), true);
/* 727 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeSetDisplay(ServerCommandSource source, ScoreboardDisplaySlot slot, ScoreboardObjective objective) throws CommandSyntaxException {
/* 732 */     ServerScoreboard serverScoreboard = source.getServer().getScoreboard();
/* 733 */     if (serverScoreboard.getObjectiveForSlot(slot) == objective) {
/* 734 */       throw OBJECTIVES_DISPLAY_ALREADY_SET_EXCEPTION.create();
/*     */     }
/* 736 */     serverScoreboard.setObjectiveSlot(slot, objective);
/* 737 */     source.sendFeedback(() -> Text.translatable("commands.scoreboard.objectives.display.set", new Object[] { scoreboardDisplaySlot.asString(), scoreboardObjective.getDisplayName() }), true);
/* 738 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeModifyObjective(ServerCommandSource source, ScoreboardObjective objective, Text displayName) {
/* 743 */     if (!objective.getDisplayName().equals(displayName)) {
/* 744 */       objective.setDisplayName(displayName);
/* 745 */       source.sendFeedback(() -> Text.translatable("commands.scoreboard.objectives.modify.displayname", new Object[] { scoreboardObjective.getName(), scoreboardObjective.toHoverableText() }), true);
/*     */     } 
/*     */     
/* 748 */     return 0;
/*     */   }
/*     */   
/*     */   private static int executeModifyDisplayAutoUpdate(ServerCommandSource source, ScoreboardObjective objective, boolean enable) {
/* 752 */     if (objective.shouldDisplayAutoUpdate() != enable) {
/* 753 */       objective.setDisplayAutoUpdate(enable);
/* 754 */       if (enable) {
/*     */         
/* 756 */         source.sendFeedback(() -> Text.translatable("commands.scoreboard.objectives.modify.displayAutoUpdate.enable", new Object[] { scoreboardObjective.getName(), scoreboardObjective.toHoverableText() }), true);
/*     */       }
/*     */       else {
/*     */         
/* 760 */         source.sendFeedback(() -> Text.translatable("commands.scoreboard.objectives.modify.displayAutoUpdate.disable", new Object[] { scoreboardObjective.getName(), scoreboardObjective.toHoverableText() }), true);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 765 */     return 0;
/*     */   }
/*     */   
/*     */   private static int executeModifyObjectiveFormat(ServerCommandSource source, ScoreboardObjective objective, @Nullable NumberFormat format) {
/* 769 */     objective.setNumberFormat(format);
/* 770 */     if (format != null) {
/* 771 */       source.sendFeedback(() -> Text.translatable("commands.scoreboard.objectives.modify.objectiveFormat.set", new Object[] { scoreboardObjective.getName() }), true);
/*     */     } else {
/* 773 */       source.sendFeedback(() -> Text.translatable("commands.scoreboard.objectives.modify.objectiveFormat.clear", new Object[] { scoreboardObjective.getName() }), true);
/*     */     } 
/*     */     
/* 776 */     return 0;
/*     */   }
/*     */   
/*     */   private static int executeModifyRenderType(ServerCommandSource source, ScoreboardObjective objective, ScoreboardCriterion.RenderType type) {
/* 780 */     if (objective.getRenderType() != type) {
/* 781 */       objective.setRenderType(type);
/* 782 */       source.sendFeedback(() -> Text.translatable("commands.scoreboard.objectives.modify.rendertype", new Object[] { scoreboardObjective.toHoverableText() }), true);
/*     */     } 
/*     */     
/* 785 */     return 0;
/*     */   }
/*     */   
/*     */   private static int executeRemoveObjective(ServerCommandSource source, ScoreboardObjective objective) {
/* 789 */     ServerScoreboard serverScoreboard = source.getServer().getScoreboard();
/* 790 */     serverScoreboard.removeObjective(objective);
/* 791 */     source.sendFeedback(() -> Text.translatable("commands.scoreboard.objectives.remove.success", new Object[] { scoreboardObjective.toHoverableText() }), true);
/* 792 */     return serverScoreboard.getObjectives().size();
/*     */   }
/*     */   
/*     */   private static int executeAddObjective(ServerCommandSource source, String objective, ScoreboardCriterion criteria, Text displayName) throws CommandSyntaxException {
/* 796 */     ServerScoreboard serverScoreboard = source.getServer().getScoreboard();
/* 797 */     if (serverScoreboard.getNullableObjective(objective) != null) {
/* 798 */       throw OBJECTIVES_ADD_DUPLICATE_EXCEPTION.create();
/*     */     }
/* 800 */     serverScoreboard.addObjective(objective, criteria, displayName, criteria.getDefaultRenderType(), false, null);
/* 801 */     ScoreboardObjective scoreboardObjective = serverScoreboard.getNullableObjective(objective);
/* 802 */     source.sendFeedback(() -> Text.translatable("commands.scoreboard.objectives.add.success", new Object[] { scoreboardObjective.toHoverableText() }), true);
/* 803 */     return serverScoreboard.getObjectives().size();
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeListObjectives(ServerCommandSource source) {
/* 808 */     Collection<ScoreboardObjective> collection = source.getServer().getScoreboard().getObjectives();
/* 809 */     if (collection.isEmpty()) {
/* 810 */       source.sendFeedback(() -> Text.translatable("commands.scoreboard.objectives.list.empty"), false);
/*     */     } else {
/*     */       
/* 813 */       source.sendFeedback(() -> Text.translatable("commands.scoreboard.objectives.list.success", new Object[] { Integer.valueOf(collection.size()), Texts.join(collection, ScoreboardObjective::toHoverableText) }), false);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 818 */     return collection.size();
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface NumberFormatCommandExecutor {
/*     */     int run(CommandContext<ServerCommandSource> param1CommandContext, @Nullable NumberFormat param1NumberFormat) throws CommandSyntaxException;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\ScoreboardCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */