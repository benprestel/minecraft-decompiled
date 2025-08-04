/*     */ package net.minecraft.server.command;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.arguments.BoolArgumentType;
/*     */ import com.mojang.brigadier.arguments.IntegerArgumentType;
/*     */ import com.mojang.brigadier.builder.ArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import com.mojang.brigadier.suggestion.Suggestions;
/*     */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.command.CommandSource;
/*     */ import net.minecraft.command.argument.IdentifierArgumentType;
/*     */ import net.minecraft.command.argument.NumberRangeArgumentType;
/*     */ import net.minecraft.predicate.NumberRange;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.math.random.RandomSequence;
/*     */ import net.minecraft.util.math.random.RandomSequencesState;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class RandomCommand
/*     */ {
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/*  35 */     dispatcher.register(
/*  36 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("random")
/*  37 */         .then((ArgumentBuilder)random("value", false)))
/*  38 */         .then((ArgumentBuilder)random("roll", true)))
/*  39 */         .then((
/*  40 */           (LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("reset")
/*  41 */           .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*  42 */           .then((
/*  43 */             (LiteralArgumentBuilder)CommandManager.literal("*")
/*  44 */             .executes(context -> executeReset((ServerCommandSource)context.getSource())))
/*  45 */             .then((
/*  46 */               (RequiredArgumentBuilder)CommandManager.<T>argument("seed", (ArgumentType<T>)IntegerArgumentType.integer())
/*  47 */               .executes(context -> executeReset((ServerCommandSource)context.getSource(), IntegerArgumentType.getInteger(context, "seed"), true, true)))
/*  48 */               .then((
/*  49 */                 (RequiredArgumentBuilder)CommandManager.<T>argument("includeWorldSeed", (ArgumentType<T>)BoolArgumentType.bool())
/*  50 */                 .executes(context -> executeReset((ServerCommandSource)context.getSource(), IntegerArgumentType.getInteger(context, "seed"), BoolArgumentType.getBool(context, "includeWorldSeed"), true)))
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/*  55 */                 .then(
/*  56 */                   CommandManager.<T>argument("includeSequenceId", (ArgumentType<T>)BoolArgumentType.bool())
/*  57 */                   .executes(context -> executeReset((ServerCommandSource)context.getSource(), IntegerArgumentType.getInteger(context, "seed"), BoolArgumentType.getBool(context, "includeWorldSeed"), BoolArgumentType.getBool(context, "includeSequenceId"))))))))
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
/*  69 */           .then((
/*  70 */             (RequiredArgumentBuilder)CommandManager.<T>argument("sequence", (ArgumentType<T>)IdentifierArgumentType.identifier())
/*  71 */             .suggests(RandomCommand::suggestSequences)
/*  72 */             .executes(context -> executeReset((ServerCommandSource)context.getSource(), IdentifierArgumentType.getIdentifier(context, "sequence"))))
/*  73 */             .then((
/*  74 */               (RequiredArgumentBuilder)CommandManager.<T>argument("seed", (ArgumentType<T>)IntegerArgumentType.integer())
/*  75 */               .executes(context -> executeReset((ServerCommandSource)context.getSource(), IdentifierArgumentType.getIdentifier(context, "sequence"), IntegerArgumentType.getInteger(context, "seed"), true, true)))
/*     */ 
/*     */ 
/*     */ 
/*     */               
/*  80 */               .then((
/*  81 */                 (RequiredArgumentBuilder)CommandManager.<T>argument("includeWorldSeed", (ArgumentType<T>)BoolArgumentType.bool())
/*  82 */                 .executes(context -> executeReset((ServerCommandSource)context.getSource(), IdentifierArgumentType.getIdentifier(context, "sequence"), IntegerArgumentType.getInteger(context, "seed"), BoolArgumentType.getBool(context, "includeWorldSeed"), true)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/*  91 */                 .then(
/*  92 */                   CommandManager.<T>argument("includeSequenceId", (ArgumentType<T>)BoolArgumentType.bool())
/*  93 */                   .executes(context -> executeReset((ServerCommandSource)context.getSource(), IdentifierArgumentType.getIdentifier(context, "sequence"), IntegerArgumentType.getInteger(context, "seed"), BoolArgumentType.getBool(context, "includeWorldSeed"), BoolArgumentType.getBool(context, "includeSequenceId")))))))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final SimpleCommandExceptionType RANGE_TOO_LARGE_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.random.error.range_too_large"));
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static final SimpleCommandExceptionType RANGE_TOO_SMALL_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.random.error.range_too_small"));
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static LiteralArgumentBuilder<ServerCommandSource> random(String argumentName, boolean roll) {
/* 111 */     return (LiteralArgumentBuilder<ServerCommandSource>)CommandManager.literal(argumentName)
/* 112 */       .then((
/* 113 */         (RequiredArgumentBuilder)CommandManager.<T>argument("range", (ArgumentType<T>)NumberRangeArgumentType.intRange())
/* 114 */         .executes(context -> execute((ServerCommandSource)context.getSource(), NumberRangeArgumentType.IntRangeArgumentType.getRangeArgument(context, "range"), null, bl)))
/* 115 */         .then((
/* 116 */           (RequiredArgumentBuilder)CommandManager.<T>argument("sequence", (ArgumentType<T>)IdentifierArgumentType.identifier())
/* 117 */           .suggests(RandomCommand::suggestSequences)
/* 118 */           .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*     */ 
/*     */           
/* 121 */           .executes(context -> execute((ServerCommandSource)context.getSource(), NumberRangeArgumentType.IntRangeArgumentType.getRangeArgument(context, "range"), IdentifierArgumentType.getIdentifier(context, "sequence"), bl))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static CompletableFuture<Suggestions> suggestSequences(CommandContext<ServerCommandSource> context, SuggestionsBuilder suggestionsBuilder) {
/* 132 */     List<String> list = Lists.newArrayList();
/* 133 */     ((ServerCommandSource)context.getSource()).getWorld().getRandomSequences().forEachSequence((id, sequence) -> list.add(id.toString()));
/* 134 */     return CommandSource.suggestMatching(list, suggestionsBuilder);
/*     */   }
/*     */   
/*     */   private static int execute(ServerCommandSource source, NumberRange.IntRange range, @Nullable Identifier sequenceId, boolean roll) throws CommandSyntaxException {
/*     */     Random random;
/* 139 */     if (sequenceId != null) {
/* 140 */       random = source.getWorld().getOrCreateRandom(sequenceId);
/*     */     } else {
/* 142 */       random = source.getWorld().getRandom();
/*     */     } 
/*     */     
/* 145 */     int i = ((Integer)range.min().orElse(Integer.valueOf(-2147483648))).intValue();
/* 146 */     int j = ((Integer)range.max().orElse(Integer.valueOf(2147483647))).intValue();
/* 147 */     long l = j - i;
/* 148 */     if (l == 0L)
/* 149 */       throw RANGE_TOO_SMALL_EXCEPTION.create(); 
/* 150 */     if (l >= 2147483647L) {
/* 151 */       throw RANGE_TOO_LARGE_EXCEPTION.create();
/*     */     }
/* 153 */     int k = MathHelper.nextBetween(random, i, j);
/* 154 */     if (roll) {
/* 155 */       source.getServer().getPlayerManager().broadcast((Text)Text.translatable("commands.random.roll", new Object[] { source.getDisplayName(), Integer.valueOf(k), Integer.valueOf(i), Integer.valueOf(j) }), false);
/*     */     } else {
/* 157 */       source.sendFeedback(() -> Text.translatable("commands.random.sample.success", new Object[] { Integer.valueOf(i) }), false);
/*     */     } 
/*     */     
/* 160 */     return k;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeReset(ServerCommandSource source, Identifier sequenceId) throws CommandSyntaxException {
/* 165 */     source.getWorld().getRandomSequences().reset(sequenceId);
/* 166 */     source.sendFeedback(() -> Text.translatable("commands.random.reset.success", new Object[] { Text.of(identifier) }), false);
/* 167 */     return 1;
/*     */   }
/*     */   
/*     */   private static int executeReset(ServerCommandSource source, Identifier sequenceId, int salt, boolean includeWorldSeed, boolean includeSequenceId) throws CommandSyntaxException {
/* 171 */     source.getWorld().getRandomSequences().reset(sequenceId, salt, includeWorldSeed, includeSequenceId);
/* 172 */     source.sendFeedback(() -> Text.translatable("commands.random.reset.success", new Object[] { Text.of(identifier) }), false);
/* 173 */     return 1;
/*     */   }
/*     */   
/*     */   private static int executeReset(ServerCommandSource source) {
/* 177 */     int i = source.getWorld().getRandomSequences().resetAll();
/* 178 */     source.sendFeedback(() -> Text.translatable("commands.random.reset.all.success", new Object[] { Integer.valueOf(i) }), false);
/* 179 */     return i;
/*     */   }
/*     */   
/*     */   private static int executeReset(ServerCommandSource source, int salt, boolean includeWorldSeed, boolean includeSequenceId) {
/* 183 */     RandomSequencesState randomSequencesState = source.getWorld().getRandomSequences();
/* 184 */     randomSequencesState.setDefaultParameters(salt, includeWorldSeed, includeSequenceId);
/* 185 */     int i = randomSequencesState.resetAll();
/* 186 */     source.sendFeedback(() -> Text.translatable("commands.random.reset.all.success", new Object[] { Integer.valueOf(i) }), false);
/* 187 */     return i;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\RandomCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */