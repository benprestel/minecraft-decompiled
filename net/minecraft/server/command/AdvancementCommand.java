/*     */ package net.minecraft.server.command;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.arguments.StringArgumentType;
/*     */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
/*     */ import net.minecraft.advancement.Advancement;
/*     */ import net.minecraft.advancement.AdvancementEntry;
/*     */ import net.minecraft.advancement.AdvancementProgress;
/*     */ import net.minecraft.advancement.PlacedAdvancement;
/*     */ import net.minecraft.command.argument.EntityArgumentType;
/*     */ import net.minecraft.command.argument.RegistryKeyArgumentType;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.text.Text;
/*     */ 
/*     */ public class AdvancementCommand {
/*     */   private static final DynamicCommandExceptionType GENERIC_EXCEPTION;
/*     */   private static final Dynamic2CommandExceptionType CRITERION_NOT_FOUND_EXCEPTION;
/*     */   
/*     */   static {
/*  25 */     GENERIC_EXCEPTION = new DynamicCommandExceptionType(message -> (Message)message);
/*     */     
/*  27 */     CRITERION_NOT_FOUND_EXCEPTION = new Dynamic2CommandExceptionType((advancement, criterion) -> Text.stringifiedTranslatable("commands.advancement.criterionNotFound", new Object[] { advancement, criterion }));
/*     */   }
/*     */   
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
/*  31 */     dispatcher.register(
/*  32 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("advancement")
/*  33 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*  34 */         .then(
/*  35 */           CommandManager.literal("grant")
/*  36 */           .then((
/*  37 */             (RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)CommandManager.<T>argument("targets", (ArgumentType<T>)EntityArgumentType.players())
/*  38 */             .then(
/*  39 */               CommandManager.literal("only")
/*  40 */               .then((
/*  41 */                 (RequiredArgumentBuilder)CommandManager.<T>argument("advancement", (ArgumentType<T>)RegistryKeyArgumentType.registryKey(RegistryKeys.ADVANCEMENT))
/*     */ 
/*     */                 
/*  44 */                 .executes(context -> executeAdvancement((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), Operation.GRANT, select(context, RegistryKeyArgumentType.getAdvancementEntry(context, "advancement"), Selection.ONLY))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/*  50 */                 .then(
/*  51 */                   CommandManager.<T>argument("criterion", (ArgumentType<T>)StringArgumentType.greedyString())
/*     */ 
/*     */                   
/*  54 */                   .suggests((context, builder) -> CommandSource.suggestMatching(RegistryKeyArgumentType.getAdvancementEntry(context, "advancement").value().criteria().keySet(), builder))
/*     */ 
/*     */ 
/*     */ 
/*     */                   
/*  59 */                   .executes(context -> executeCriterion((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), Operation.GRANT, RegistryKeyArgumentType.getAdvancementEntry(context, "advancement"), StringArgumentType.getString(context, "criterion")))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*  69 */             .then(
/*  70 */               CommandManager.literal("from")
/*  71 */               .then(
/*  72 */                 CommandManager.<T>argument("advancement", (ArgumentType<T>)RegistryKeyArgumentType.registryKey(RegistryKeys.ADVANCEMENT))
/*     */ 
/*     */                 
/*  75 */                 .executes(context -> executeAdvancement((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), Operation.GRANT, select(context, RegistryKeyArgumentType.getAdvancementEntry(context, "advancement"), Selection.FROM))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*  83 */             .then(
/*  84 */               CommandManager.literal("until")
/*  85 */               .then(
/*  86 */                 CommandManager.<T>argument("advancement", (ArgumentType<T>)RegistryKeyArgumentType.registryKey(RegistryKeys.ADVANCEMENT))
/*     */ 
/*     */                 
/*  89 */                 .executes(context -> executeAdvancement((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), Operation.GRANT, select(context, RegistryKeyArgumentType.getAdvancementEntry(context, "advancement"), Selection.UNTIL))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*  97 */             .then(
/*  98 */               CommandManager.literal("through")
/*  99 */               .then(
/* 100 */                 CommandManager.<T>argument("advancement", (ArgumentType<T>)RegistryKeyArgumentType.registryKey(RegistryKeys.ADVANCEMENT))
/*     */ 
/*     */                 
/* 103 */                 .executes(context -> executeAdvancement((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), Operation.GRANT, select(context, RegistryKeyArgumentType.getAdvancementEntry(context, "advancement"), Selection.THROUGH))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 111 */             .then(
/* 112 */               CommandManager.literal("everything")
/*     */ 
/*     */               
/* 115 */               .executes(context -> executeAdvancement((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), Operation.GRANT, ((ServerCommandSource)context.getSource()).getServer().getAdvancementLoader().getAdvancements(), false))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 125 */         .then(
/* 126 */           CommandManager.literal("revoke")
/* 127 */           .then((
/* 128 */             (RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)CommandManager.<T>argument("targets", (ArgumentType<T>)EntityArgumentType.players())
/* 129 */             .then(
/* 130 */               CommandManager.literal("only")
/* 131 */               .then((
/* 132 */                 (RequiredArgumentBuilder)CommandManager.<T>argument("advancement", (ArgumentType<T>)RegistryKeyArgumentType.registryKey(RegistryKeys.ADVANCEMENT))
/*     */ 
/*     */                 
/* 135 */                 .executes(context -> executeAdvancement((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), Operation.REVOKE, select(context, RegistryKeyArgumentType.getAdvancementEntry(context, "advancement"), Selection.ONLY))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 141 */                 .then(
/* 142 */                   CommandManager.<T>argument("criterion", (ArgumentType<T>)StringArgumentType.greedyString())
/*     */ 
/*     */                   
/* 145 */                   .suggests((context, builder) -> CommandSource.suggestMatching(RegistryKeyArgumentType.getAdvancementEntry(context, "advancement").value().criteria().keySet(), builder))
/*     */ 
/*     */ 
/*     */ 
/*     */                   
/* 150 */                   .executes(context -> executeCriterion((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), Operation.REVOKE, RegistryKeyArgumentType.getAdvancementEntry(context, "advancement"), StringArgumentType.getString(context, "criterion")))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 160 */             .then(
/* 161 */               CommandManager.literal("from")
/* 162 */               .then(
/* 163 */                 CommandManager.<T>argument("advancement", (ArgumentType<T>)RegistryKeyArgumentType.registryKey(RegistryKeys.ADVANCEMENT))
/*     */ 
/*     */                 
/* 166 */                 .executes(context -> executeAdvancement((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), Operation.REVOKE, select(context, RegistryKeyArgumentType.getAdvancementEntry(context, "advancement"), Selection.FROM))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 174 */             .then(
/* 175 */               CommandManager.literal("until")
/* 176 */               .then(
/* 177 */                 CommandManager.<T>argument("advancement", (ArgumentType<T>)RegistryKeyArgumentType.registryKey(RegistryKeys.ADVANCEMENT))
/*     */ 
/*     */                 
/* 180 */                 .executes(context -> executeAdvancement((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), Operation.REVOKE, select(context, RegistryKeyArgumentType.getAdvancementEntry(context, "advancement"), Selection.UNTIL))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 188 */             .then(
/* 189 */               CommandManager.literal("through")
/* 190 */               .then(
/* 191 */                 CommandManager.<T>argument("advancement", (ArgumentType<T>)RegistryKeyArgumentType.registryKey(RegistryKeys.ADVANCEMENT))
/*     */ 
/*     */                 
/* 194 */                 .executes(context -> executeAdvancement((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), Operation.REVOKE, select(context, RegistryKeyArgumentType.getAdvancementEntry(context, "advancement"), Selection.THROUGH))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 202 */             .then(
/* 203 */               CommandManager.literal("everything")
/*     */ 
/*     */               
/* 206 */               .executes(context -> executeAdvancement((ServerCommandSource)context.getSource(), EntityArgumentType.getPlayers(context, "targets"), Operation.REVOKE, ((ServerCommandSource)context.getSource()).getServer().getAdvancementLoader().getAdvancements()))))));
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
/*     */   private static int executeAdvancement(ServerCommandSource source, Collection<ServerPlayerEntity> targets, Operation operation, Collection<AdvancementEntry> selection) throws CommandSyntaxException {
/* 221 */     return executeAdvancement(source, targets, operation, selection, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int executeAdvancement(ServerCommandSource source, Collection<ServerPlayerEntity> targets, Operation operation, Collection<AdvancementEntry> selection, boolean skipSync) throws CommandSyntaxException {
/* 231 */     int i = 0;
/*     */     
/* 233 */     for (ServerPlayerEntity serverPlayerEntity : targets) {
/* 234 */       i += operation.processAll(serverPlayerEntity, selection, skipSync);
/*     */     }
/*     */     
/* 237 */     if (i == 0) {
/* 238 */       if (selection.size() == 1) {
/* 239 */         if (targets.size() == 1) {
/* 240 */           throw GENERIC_EXCEPTION.create(Text.translatable(operation.getCommandPrefix() + ".one.to.one.failure", new Object[] { Advancement.getNameFromIdentity((AdvancementEntry)selection.iterator().next()), ((ServerPlayerEntity)targets.iterator().next()).getDisplayName() }));
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 248 */         throw GENERIC_EXCEPTION.create(Text.translatable(operation.getCommandPrefix() + ".one.to.many.failure", new Object[] { Advancement.getNameFromIdentity((AdvancementEntry)selection.iterator().next()), Integer.valueOf(targets.size()) }));
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 254 */       if (targets.size() == 1) {
/* 255 */         throw GENERIC_EXCEPTION.create(Text.translatable(operation.getCommandPrefix() + ".many.to.one.failure", new Object[] { Integer.valueOf(selection.size()), ((ServerPlayerEntity)targets.iterator().next()).getDisplayName() }));
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 261 */       throw GENERIC_EXCEPTION.create(Text.translatable(operation.getCommandPrefix() + ".many.to.many.failure", new Object[] { Integer.valueOf(selection.size()), Integer.valueOf(targets.size()) }));
/*     */     } 
/*     */     
/* 264 */     if (selection.size() == 1) {
/* 265 */       if (targets.size() == 1)
/*     */       {
/*     */         
/* 268 */         source.sendFeedback(() -> Text.translatable(operation.getCommandPrefix() + ".one.to.one.success", new Object[] { Advancement.getNameFromIdentity(collection.iterator().next()), ((ServerPlayerEntity)collection2.iterator().next()).getDisplayName() }), true);
/*     */ 
/*     */ 
/*     */       
/*     */       }
/*     */       else
/*     */       {
/*     */ 
/*     */         
/* 277 */         source.sendFeedback(() -> Text.translatable(operation.getCommandPrefix() + ".one.to.many.success", new Object[] { Advancement.getNameFromIdentity(collection.iterator().next()), Integer.valueOf(collection2.size()) }), true);
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 282 */     else if (targets.size() == 1) {
/*     */ 
/*     */       
/* 285 */       source.sendFeedback(() -> Text.translatable(operation.getCommandPrefix() + ".many.to.one.success", new Object[] { Integer.valueOf(collection.size()), ((ServerPlayerEntity)collection2.iterator().next()).getDisplayName() }), true);
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 290 */       source.sendFeedback(() -> Text.translatable(operation.getCommandPrefix() + ".many.to.many.success", new Object[] { Integer.valueOf(collection.size()), Integer.valueOf(collection2.size()) }), true);
/*     */     } 
/*     */     
/* 293 */     return i;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int executeCriterion(ServerCommandSource source, Collection<ServerPlayerEntity> targets, Operation operation, AdvancementEntry advancement, String criterion) throws CommandSyntaxException {
/* 300 */     int i = 0;
/* 301 */     Advancement advancement2 = advancement.value();
/* 302 */     if (!advancement2.criteria().containsKey(criterion)) {
/* 303 */       throw CRITERION_NOT_FOUND_EXCEPTION.create(Advancement.getNameFromIdentity(advancement), criterion);
/*     */     }
/* 305 */     for (ServerPlayerEntity serverPlayerEntity : targets) {
/* 306 */       if (operation.processEachCriterion(serverPlayerEntity, advancement, criterion)) {
/* 307 */         i++;
/*     */       }
/*     */     } 
/*     */     
/* 311 */     if (i == 0) {
/* 312 */       if (targets.size() == 1) {
/* 313 */         throw GENERIC_EXCEPTION.create(Text.translatable(operation.getCommandPrefix() + ".criterion.to.one.failure", new Object[] { criterion, Advancement.getNameFromIdentity(advancement), ((ServerPlayerEntity)targets.iterator().next()).getDisplayName() }));
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 322 */       throw GENERIC_EXCEPTION.create(Text.translatable(operation.getCommandPrefix() + ".criterion.to.many.failure", new Object[] { criterion, Advancement.getNameFromIdentity(advancement), Integer.valueOf(targets.size()) }));
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 327 */     if (targets.size() == 1) {
/*     */ 
/*     */       
/* 330 */       source.sendFeedback(() -> Text.translatable(operation.getCommandPrefix() + ".criterion.to.one.success", new Object[] { string, Advancement.getNameFromIdentity(advancementEntry), ((ServerPlayerEntity)collection.iterator().next()).getDisplayName() }), true);
/*     */ 
/*     */ 
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 340 */       source.sendFeedback(() -> Text.translatable(operation.getCommandPrefix() + ".criterion.to.many.success", new Object[] { string, Advancement.getNameFromIdentity(advancementEntry), Integer.valueOf(collection.size()) }), true);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 346 */     return i;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static List<AdvancementEntry> select(CommandContext<ServerCommandSource> context, AdvancementEntry advancement, Selection selection) {
/* 352 */     AdvancementManager advancementManager = ((ServerCommandSource)context.getSource()).getServer().getAdvancementLoader().getManager();
/* 353 */     PlacedAdvancement placedAdvancement = advancementManager.get(advancement);
/* 354 */     if (placedAdvancement == null) {
/* 355 */       return List.of(advancement);
/*     */     }
/* 357 */     List<AdvancementEntry> list = new ArrayList<>();
/* 358 */     if (selection.before) {
/* 359 */       for (PlacedAdvancement placedAdvancement2 = placedAdvancement.getParent(); placedAdvancement2 != null; placedAdvancement2 = placedAdvancement2.getParent()) {
/* 360 */         list.add(placedAdvancement2.getAdvancementEntry());
/*     */       }
/*     */     }
/*     */     
/* 364 */     list.add(advancement);
/* 365 */     if (selection.after) {
/* 366 */       addChildrenRecursivelyToList(placedAdvancement, list);
/*     */     }
/*     */     
/* 369 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   private static void addChildrenRecursivelyToList(PlacedAdvancement parent, List<AdvancementEntry> childList) {
/* 374 */     for (PlacedAdvancement placedAdvancement : parent.getChildren()) {
/* 375 */       childList.add(placedAdvancement.getAdvancementEntry());
/* 376 */       addChildrenRecursivelyToList(placedAdvancement, childList);
/*     */     } 
/*     */   }
/*     */   
/*     */   private enum Operation
/*     */   {
/*     */     GRANT("grant") {
/*     */       protected boolean processEach(ServerPlayerEntity player, AdvancementEntry advancement) {
/* 384 */         AdvancementProgress advancementProgress = player.getAdvancementTracker().getProgress(advancement);
/* 385 */         if (advancementProgress.isDone()) {
/* 386 */           return false;
/*     */         }
/* 388 */         for (String string : advancementProgress.getUnobtainedCriteria()) {
/* 389 */           player.getAdvancementTracker().grantCriterion(advancement, string);
/*     */         }
/*     */         
/* 392 */         return true;
/*     */       }
/*     */ 
/*     */ 
/*     */       
/*     */       protected boolean processEachCriterion(ServerPlayerEntity player, AdvancementEntry advancement, String criterion) {
/* 398 */         return player.getAdvancementTracker().grantCriterion(advancement, criterion);
/*     */       }
/*     */     },
/*     */     REVOKE("revoke")
/*     */     {
/*     */       protected boolean processEach(ServerPlayerEntity player, AdvancementEntry advancement) {
/* 404 */         AdvancementProgress advancementProgress = player.getAdvancementTracker().getProgress(advancement);
/* 405 */         if (!advancementProgress.isAnyObtained()) {
/* 406 */           return false;
/*     */         }
/* 408 */         for (String string : advancementProgress.getObtainedCriteria()) {
/* 409 */           player.getAdvancementTracker().revokeCriterion(advancement, string);
/*     */         }
/*     */         
/* 412 */         return true;
/*     */       }
/*     */ 
/*     */ 
/*     */       
/*     */       protected boolean processEachCriterion(ServerPlayerEntity player, AdvancementEntry advancement, String criterion) {
/* 418 */         return player.getAdvancementTracker().revokeCriterion(advancement, criterion);
/*     */       }
/*     */     };
/*     */     
/*     */     private final String commandPrefix;
/*     */     
/*     */     Operation(String name) {
/* 425 */       this.commandPrefix = "commands.advancement." + name;
/*     */     }
/*     */     
/*     */     public int processAll(ServerPlayerEntity player, Iterable<AdvancementEntry> advancements, boolean skipSync) {
/* 429 */       int i = 0;
/* 430 */       if (!skipSync) {
/* 431 */         player.getAdvancementTracker().sendUpdate(player, true);
/*     */       }
/*     */       
/* 434 */       for (AdvancementEntry advancementEntry : advancements) {
/* 435 */         if (processEach(player, advancementEntry)) {
/* 436 */           i++;
/*     */         }
/*     */       } 
/*     */       
/* 440 */       if (!skipSync) {
/* 441 */         player.getAdvancementTracker().sendUpdate(player, false);
/*     */       }
/*     */       
/* 444 */       return i;
/*     */     }
/*     */     
/*     */     protected abstract boolean processEach(ServerPlayerEntity param1ServerPlayerEntity, AdvancementEntry param1AdvancementEntry);
/*     */     
/*     */     protected abstract boolean processEachCriterion(ServerPlayerEntity param1ServerPlayerEntity, AdvancementEntry param1AdvancementEntry, String param1String);
/*     */     
/*     */     protected String getCommandPrefix() {
/* 452 */       return this.commandPrefix;
/*     */     }
/*     */   } enum null {
/*     */     protected boolean processEach(ServerPlayerEntity player, AdvancementEntry advancement) { AdvancementProgress advancementProgress = player.getAdvancementTracker().getProgress(advancement); if (advancementProgress.isDone())
/*     */         return false; 
/*     */       for (String string : advancementProgress.getUnobtainedCriteria())
/*     */         player.getAdvancementTracker().grantCriterion(advancement, string); 
/*     */       return true; } protected boolean processEachCriterion(ServerPlayerEntity player, AdvancementEntry advancement, String criterion) { return player.getAdvancementTracker().grantCriterion(advancement, criterion); }
/*     */   } enum null {
/*     */     protected boolean processEach(ServerPlayerEntity player, AdvancementEntry advancement) { AdvancementProgress advancementProgress = player.getAdvancementTracker().getProgress(advancement);
/*     */       if (!advancementProgress.isAnyObtained())
/*     */         return false; 
/*     */       for (String string : advancementProgress.getObtainedCriteria())
/*     */         player.getAdvancementTracker().revokeCriterion(advancement, string); 
/*     */       return true; } protected boolean processEachCriterion(ServerPlayerEntity player, AdvancementEntry advancement, String criterion) { return player.getAdvancementTracker().revokeCriterion(advancement, criterion); }
/* 467 */   } private enum Selection { Selection(boolean before, boolean after) { this.before = before;
/* 468 */       this.after = after; }
/*     */ 
/*     */     
/*     */     ONLY(false, false),
/*     */     THROUGH(true, true),
/*     */     FROM(false, true),
/*     */     UNTIL(true, false),
/*     */     EVERYTHING(true, true);
/*     */     final boolean before;
/*     */     final boolean after; }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\AdvancementCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */