/*     */ package net.minecraft.server.command;
/*     */ 
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.brigadier.CommandDispatcher;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.arguments.BoolArgumentType;
/*     */ import com.mojang.brigadier.arguments.StringArgumentType;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.command.argument.ColorArgumentType;
/*     */ import net.minecraft.command.argument.ScoreHolderArgumentType;
/*     */ import net.minecraft.command.argument.TeamArgumentType;
/*     */ import net.minecraft.command.argument.TextArgumentType;
/*     */ import net.minecraft.scoreboard.AbstractTeam;
/*     */ import net.minecraft.scoreboard.ScoreHolder;
/*     */ import net.minecraft.scoreboard.ServerScoreboard;
/*     */ import net.minecraft.scoreboard.Team;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.Texts;
/*     */ import net.minecraft.util.Formatting;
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
/*     */ public class TeamCommand
/*     */ {
/*     */   private static final SimpleCommandExceptionType ADD_DUPLICATE_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.team.add.duplicate"));
/*     */   private static final SimpleCommandExceptionType EMPTY_UNCHANGED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.team.empty.unchanged"));
/*     */   private static final SimpleCommandExceptionType OPTION_NAME_UNCHANGED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.team.option.name.unchanged"));
/*     */   private static final SimpleCommandExceptionType OPTION_COLOR_UNCHANGED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.team.option.color.unchanged"));
/*     */   private static final SimpleCommandExceptionType OPTION_FRIENDLY_FIRE_ALREADY_ENABLED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.team.option.friendlyfire.alreadyEnabled"));
/*     */   private static final SimpleCommandExceptionType OPTION_FRIENDLY_FIRE_ALREADY_DISABLED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.team.option.friendlyfire.alreadyDisabled"));
/*     */   private static final SimpleCommandExceptionType OPTION_SEE_FRIENDLY_INVISIBLES_ALREADY_ENABLED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.team.option.seeFriendlyInvisibles.alreadyEnabled"));
/*     */   private static final SimpleCommandExceptionType OPTION_SEE_FRIENDLY_INVISIBLES_ALREADY_DISABLED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.team.option.seeFriendlyInvisibles.alreadyDisabled"));
/*     */   private static final SimpleCommandExceptionType OPTION_NAMETAG_VISIBILITY_UNCHANGED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.team.option.nametagVisibility.unchanged"));
/*     */   private static final SimpleCommandExceptionType OPTION_DEATH_MESSAGE_VISIBILITY_UNCHANGED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.team.option.deathMessageVisibility.unchanged"));
/*     */   private static final SimpleCommandExceptionType OPTION_COLLISION_RULE_UNCHANGED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.team.option.collisionRule.unchanged"));
/*     */   
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess) {
/*  56 */     dispatcher.register(
/*  57 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("team")
/*  58 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*  59 */         .then((
/*  60 */           (LiteralArgumentBuilder)CommandManager.literal("list")
/*  61 */           .executes(context -> executeListTeams((ServerCommandSource)context.getSource())))
/*  62 */           .then(
/*  63 */             CommandManager.<T>argument("team", (ArgumentType<T>)TeamArgumentType.team())
/*  64 */             .executes(context -> executeListMembers((ServerCommandSource)context.getSource(), TeamArgumentType.getTeam(context, "team"))))))
/*     */ 
/*     */         
/*  67 */         .then(
/*  68 */           CommandManager.literal("add")
/*  69 */           .then((
/*  70 */             (RequiredArgumentBuilder)CommandManager.<T>argument("team", (ArgumentType<T>)StringArgumentType.word())
/*  71 */             .executes(context -> executeAdd((ServerCommandSource)context.getSource(), StringArgumentType.getString(context, "team"))))
/*  72 */             .then(
/*  73 */               CommandManager.<T>argument("displayName", (ArgumentType<T>)TextArgumentType.text(registryAccess))
/*     */               
/*  75 */               .executes(context -> executeAdd((ServerCommandSource)context.getSource(), StringArgumentType.getString(context, "team"), TextArgumentType.parseTextArgument(context, "displayName")))))))
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  80 */         .then(
/*  81 */           CommandManager.literal("remove")
/*  82 */           .then(
/*  83 */             CommandManager.<T>argument("team", (ArgumentType<T>)TeamArgumentType.team())
/*  84 */             .executes(context -> executeRemove((ServerCommandSource)context.getSource(), TeamArgumentType.getTeam(context, "team"))))))
/*     */ 
/*     */         
/*  87 */         .then(
/*  88 */           CommandManager.literal("empty")
/*  89 */           .then(
/*  90 */             CommandManager.<T>argument("team", (ArgumentType<T>)TeamArgumentType.team())
/*  91 */             .executes(context -> executeEmpty((ServerCommandSource)context.getSource(), TeamArgumentType.getTeam(context, "team"))))))
/*     */ 
/*     */         
/*  94 */         .then(
/*  95 */           CommandManager.literal("join")
/*  96 */           .then((
/*  97 */             (RequiredArgumentBuilder)CommandManager.<T>argument("team", (ArgumentType<T>)TeamArgumentType.team())
/*     */             
/*  99 */             .executes(context -> executeJoin((ServerCommandSource)context.getSource(), TeamArgumentType.getTeam(context, "team"), (Collection)Collections.singleton(((ServerCommandSource)context.getSource()).getEntityOrThrow()))))
/*     */             
/* 101 */             .then(
/* 102 */               CommandManager.<T>argument("members", (ArgumentType<T>)ScoreHolderArgumentType.scoreHolders())
/* 103 */               .suggests(ScoreHolderArgumentType.SUGGESTION_PROVIDER)
/*     */ 
/*     */               
/* 106 */               .executes(context -> executeJoin((ServerCommandSource)context.getSource(), TeamArgumentType.getTeam(context, "team"), ScoreHolderArgumentType.getScoreboardScoreHolders(context, "members")))))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 112 */         .then(
/* 113 */           CommandManager.literal("leave")
/* 114 */           .then(
/* 115 */             CommandManager.<T>argument("members", (ArgumentType<T>)ScoreHolderArgumentType.scoreHolders())
/* 116 */             .suggests(ScoreHolderArgumentType.SUGGESTION_PROVIDER)
/* 117 */             .executes(context -> executeLeave((ServerCommandSource)context.getSource(), ScoreHolderArgumentType.getScoreboardScoreHolders(context, "members"))))))
/*     */ 
/*     */         
/* 120 */         .then(
/* 121 */           CommandManager.literal("modify")
/* 122 */           .then((
/* 123 */             (RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)CommandManager.<T>argument("team", (ArgumentType<T>)TeamArgumentType.team())
/* 124 */             .then(
/* 125 */               CommandManager.literal("displayName")
/* 126 */               .then(
/* 127 */                 CommandManager.<T>argument("displayName", (ArgumentType<T>)TextArgumentType.text(registryAccess))
/*     */ 
/*     */                 
/* 130 */                 .executes(context -> executeModifyDisplayName((ServerCommandSource)context.getSource(), TeamArgumentType.getTeam(context, "team"), TextArgumentType.parseTextArgument(context, "displayName"))))))
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 135 */             .then(
/* 136 */               CommandManager.literal("color")
/* 137 */               .then(
/* 138 */                 CommandManager.<T>argument("value", (ArgumentType<T>)ColorArgumentType.color())
/*     */                 
/* 140 */                 .executes(context -> executeModifyColor((ServerCommandSource)context.getSource(), TeamArgumentType.getTeam(context, "team"), ColorArgumentType.getColor(context, "value"))))))
/*     */ 
/*     */ 
/*     */             
/* 144 */             .then(
/* 145 */               CommandManager.literal("friendlyFire")
/* 146 */               .then(
/* 147 */                 CommandManager.<T>argument("allowed", (ArgumentType<T>)BoolArgumentType.bool())
/*     */                 
/* 149 */                 .executes(context -> executeModifyFriendlyFire((ServerCommandSource)context.getSource(), TeamArgumentType.getTeam(context, "team"), BoolArgumentType.getBool(context, "allowed"))))))
/*     */ 
/*     */ 
/*     */             
/* 153 */             .then(
/* 154 */               CommandManager.literal("seeFriendlyInvisibles")
/* 155 */               .then(
/* 156 */                 CommandManager.<T>argument("allowed", (ArgumentType<T>)BoolArgumentType.bool())
/*     */ 
/*     */                 
/* 159 */                 .executes(context -> executeModifySeeFriendlyInvisibles((ServerCommandSource)context.getSource(), TeamArgumentType.getTeam(context, "team"), BoolArgumentType.getBool(context, "allowed"))))))
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 164 */             .then((
/* 165 */               (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("nametagVisibility")
/*     */ 
/*     */ 
/*     */               
/* 169 */               .then(CommandManager.literal("never").executes(context -> executeModifyNametagVisibility((ServerCommandSource)context.getSource(), TeamArgumentType.getTeam(context, "team"), AbstractTeam.VisibilityRule.NEVER))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 176 */               .then(CommandManager.literal("hideForOtherTeams").executes(context -> executeModifyNametagVisibility((ServerCommandSource)context.getSource(), TeamArgumentType.getTeam(context, "team"), AbstractTeam.VisibilityRule.HIDE_FOR_OTHER_TEAMS))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 184 */               .then(CommandManager.literal("hideForOwnTeam").executes(context -> executeModifyNametagVisibility((ServerCommandSource)context.getSource(), TeamArgumentType.getTeam(context, "team"), AbstractTeam.VisibilityRule.HIDE_FOR_OWN_TEAM))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 191 */               .then(CommandManager.literal("always").executes(context -> executeModifyNametagVisibility((ServerCommandSource)context.getSource(), TeamArgumentType.getTeam(context, "team"), AbstractTeam.VisibilityRule.ALWAYS)))))
/*     */ 
/*     */ 
/*     */             
/* 195 */             .then((
/* 196 */               (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("deathMessageVisibility")
/*     */ 
/*     */ 
/*     */               
/* 200 */               .then(CommandManager.literal("never").executes(context -> executeModifyDeathMessageVisibility((ServerCommandSource)context.getSource(), TeamArgumentType.getTeam(context, "team"), AbstractTeam.VisibilityRule.NEVER))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 207 */               .then(CommandManager.literal("hideForOtherTeams").executes(context -> executeModifyDeathMessageVisibility((ServerCommandSource)context.getSource(), TeamArgumentType.getTeam(context, "team"), AbstractTeam.VisibilityRule.HIDE_FOR_OTHER_TEAMS))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 215 */               .then(CommandManager.literal("hideForOwnTeam").executes(context -> executeModifyDeathMessageVisibility((ServerCommandSource)context.getSource(), TeamArgumentType.getTeam(context, "team"), AbstractTeam.VisibilityRule.HIDE_FOR_OWN_TEAM))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 222 */               .then(CommandManager.literal("always").executes(context -> executeModifyDeathMessageVisibility((ServerCommandSource)context.getSource(), TeamArgumentType.getTeam(context, "team"), AbstractTeam.VisibilityRule.ALWAYS)))))
/*     */ 
/*     */ 
/*     */             
/* 226 */             .then((
/* 227 */               (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("collisionRule")
/*     */ 
/*     */               
/* 230 */               .then(CommandManager.literal("never").executes(context -> executeModifyCollisionRule((ServerCommandSource)context.getSource(), TeamArgumentType.getTeam(context, "team"), AbstractTeam.CollisionRule.NEVER))))
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 235 */               .then(CommandManager.literal("pushOwnTeam").executes(context -> executeModifyCollisionRule((ServerCommandSource)context.getSource(), TeamArgumentType.getTeam(context, "team"), AbstractTeam.CollisionRule.PUSH_OWN_TEAM))))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 241 */               .then(CommandManager.literal("pushOtherTeams").executes(context -> executeModifyCollisionRule((ServerCommandSource)context.getSource(), TeamArgumentType.getTeam(context, "team"), AbstractTeam.CollisionRule.PUSH_OTHER_TEAMS))))
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 246 */               .then(CommandManager.literal("always").executes(context -> executeModifyCollisionRule((ServerCommandSource)context.getSource(), TeamArgumentType.getTeam(context, "team"), AbstractTeam.CollisionRule.ALWAYS)))))
/*     */ 
/*     */             
/* 249 */             .then(
/* 250 */               CommandManager.literal("prefix")
/* 251 */               .then(
/* 252 */                 CommandManager.<T>argument("prefix", (ArgumentType<T>)TextArgumentType.text(registryAccess))
/*     */ 
/*     */                 
/* 255 */                 .executes(context -> executeModifyPrefix((ServerCommandSource)context.getSource(), TeamArgumentType.getTeam(context, "team"), TextArgumentType.parseTextArgument(context, "prefix"))))))
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 260 */             .then(
/* 261 */               CommandManager.literal("suffix")
/* 262 */               .then(
/* 263 */                 CommandManager.<T>argument("suffix", (ArgumentType<T>)TextArgumentType.text(registryAccess))
/*     */ 
/*     */                 
/* 266 */                 .executes(context -> executeModifySuffix((ServerCommandSource)context.getSource(), TeamArgumentType.getTeam(context, "team"), TextArgumentType.parseTextArgument(context, "suffix"))))))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static Text getMemberName(Collection<ScoreHolder> members) {
/* 277 */     return ((ScoreHolder)members.iterator().next()).getStyledDisplayName();
/*     */   }
/*     */   
/*     */   private static int executeLeave(ServerCommandSource source, Collection<ScoreHolder> members) {
/* 281 */     ServerScoreboard serverScoreboard = source.getServer().getScoreboard();
/*     */     
/* 283 */     for (ScoreHolder scoreHolder : members) {
/* 284 */       serverScoreboard.clearTeam(scoreHolder.getNameForScoreboard());
/*     */     }
/*     */     
/* 287 */     if (members.size() == 1) {
/* 288 */       source.sendFeedback(() -> Text.translatable("commands.team.leave.success.single", new Object[] { getMemberName(collection) }), true);
/*     */     } else {
/* 290 */       source.sendFeedback(() -> Text.translatable("commands.team.leave.success.multiple", new Object[] { Integer.valueOf(collection.size()) }), true);
/*     */     } 
/*     */     
/* 293 */     return members.size();
/*     */   }
/*     */   
/*     */   private static int executeJoin(ServerCommandSource source, Team team, Collection<ScoreHolder> members) {
/* 297 */     ServerScoreboard serverScoreboard = source.getServer().getScoreboard();
/*     */     
/* 299 */     for (ScoreHolder scoreHolder : members) {
/* 300 */       serverScoreboard.addScoreHolderToTeam(scoreHolder.getNameForScoreboard(), team);
/*     */     }
/*     */     
/* 303 */     if (members.size() == 1) {
/* 304 */       source.sendFeedback(() -> Text.translatable("commands.team.join.success.single", new Object[] { getMemberName(collection), team.getFormattedName() }), true);
/*     */     } else {
/* 306 */       source.sendFeedback(() -> Text.translatable("commands.team.join.success.multiple", new Object[] { Integer.valueOf(collection.size()), team.getFormattedName() }), true);
/*     */     } 
/*     */     
/* 309 */     return members.size();
/*     */   }
/*     */   
/*     */   private static int executeModifyNametagVisibility(ServerCommandSource source, Team team, AbstractTeam.VisibilityRule visibility) throws CommandSyntaxException {
/* 313 */     if (team.getNameTagVisibilityRule() == visibility) {
/* 314 */       throw OPTION_NAMETAG_VISIBILITY_UNCHANGED_EXCEPTION.create();
/*     */     }
/* 316 */     team.setNameTagVisibilityRule(visibility);
/* 317 */     source.sendFeedback(() -> Text.translatable("commands.team.option.nametagVisibility.success", new Object[] { team.getFormattedName(), visibilityRule.getDisplayName() }), true);
/* 318 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeModifyDeathMessageVisibility(ServerCommandSource source, Team team, AbstractTeam.VisibilityRule visibility) throws CommandSyntaxException {
/* 323 */     if (team.getDeathMessageVisibilityRule() == visibility) {
/* 324 */       throw OPTION_DEATH_MESSAGE_VISIBILITY_UNCHANGED_EXCEPTION.create();
/*     */     }
/* 326 */     team.setDeathMessageVisibilityRule(visibility);
/*     */     
/* 328 */     source.sendFeedback(() -> Text.translatable("commands.team.option.deathMessageVisibility.success", new Object[] { team.getFormattedName(), visibilityRule.getDisplayName() }), true);
/*     */     
/* 330 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeModifyCollisionRule(ServerCommandSource source, Team team, AbstractTeam.CollisionRule collisionRule) throws CommandSyntaxException {
/* 335 */     if (team.getCollisionRule() == collisionRule) {
/* 336 */       throw OPTION_COLLISION_RULE_UNCHANGED_EXCEPTION.create();
/*     */     }
/* 338 */     team.setCollisionRule(collisionRule);
/* 339 */     source.sendFeedback(() -> Text.translatable("commands.team.option.collisionRule.success", new Object[] { team.getFormattedName(), collisionRule.getDisplayName() }), true);
/* 340 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeModifySeeFriendlyInvisibles(ServerCommandSource source, Team team, boolean allowed) throws CommandSyntaxException {
/* 345 */     if (team.shouldShowFriendlyInvisibles() == allowed) {
/* 346 */       if (allowed) {
/* 347 */         throw OPTION_SEE_FRIENDLY_INVISIBLES_ALREADY_ENABLED_EXCEPTION.create();
/*     */       }
/* 349 */       throw OPTION_SEE_FRIENDLY_INVISIBLES_ALREADY_DISABLED_EXCEPTION.create();
/*     */     } 
/*     */     
/* 352 */     team.setShowFriendlyInvisibles(allowed);
/*     */     
/* 354 */     source.sendFeedback(() -> Text.translatable("commands.team.option.seeFriendlyInvisibles." + (bl ? "enabled" : "disabled"), new Object[] { team.getFormattedName() }), true);
/*     */     
/* 356 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeModifyFriendlyFire(ServerCommandSource source, Team team, boolean allowed) throws CommandSyntaxException {
/* 361 */     if (team.isFriendlyFireAllowed() == allowed) {
/* 362 */       if (allowed) {
/* 363 */         throw OPTION_FRIENDLY_FIRE_ALREADY_ENABLED_EXCEPTION.create();
/*     */       }
/* 365 */       throw OPTION_FRIENDLY_FIRE_ALREADY_DISABLED_EXCEPTION.create();
/*     */     } 
/*     */     
/* 368 */     team.setFriendlyFireAllowed(allowed);
/* 369 */     source.sendFeedback(() -> Text.translatable("commands.team.option.friendlyfire." + (bl ? "enabled" : "disabled"), new Object[] { team.getFormattedName() }), true);
/* 370 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeModifyDisplayName(ServerCommandSource source, Team team, Text displayName) throws CommandSyntaxException {
/* 375 */     if (team.getDisplayName().equals(displayName)) {
/* 376 */       throw OPTION_NAME_UNCHANGED_EXCEPTION.create();
/*     */     }
/* 378 */     team.setDisplayName(displayName);
/* 379 */     source.sendFeedback(() -> Text.translatable("commands.team.option.name.success", new Object[] { team.getFormattedName() }), true);
/* 380 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeModifyColor(ServerCommandSource source, Team team, Formatting color) throws CommandSyntaxException {
/* 385 */     if (team.getColor() == color) {
/* 386 */       throw OPTION_COLOR_UNCHANGED_EXCEPTION.create();
/*     */     }
/* 388 */     team.setColor(color);
/* 389 */     source.sendFeedback(() -> Text.translatable("commands.team.option.color.success", new Object[] { team.getFormattedName(), formatting.getName() }), true);
/* 390 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeEmpty(ServerCommandSource source, Team team) throws CommandSyntaxException {
/* 395 */     ServerScoreboard serverScoreboard = source.getServer().getScoreboard();
/* 396 */     Collection<String> collection = Lists.newArrayList(team.getPlayerList());
/* 397 */     if (collection.isEmpty()) {
/* 398 */       throw EMPTY_UNCHANGED_EXCEPTION.create();
/*     */     }
/* 400 */     for (String string : collection) {
/* 401 */       serverScoreboard.removeScoreHolderFromTeam(string, team);
/*     */     }
/*     */     
/* 404 */     source.sendFeedback(() -> Text.translatable("commands.team.empty.success", new Object[] { Integer.valueOf(collection.size()), team.getFormattedName() }), true);
/* 405 */     return collection.size();
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeRemove(ServerCommandSource source, Team team) {
/* 410 */     ServerScoreboard serverScoreboard = source.getServer().getScoreboard();
/* 411 */     serverScoreboard.removeTeam(team);
/* 412 */     source.sendFeedback(() -> Text.translatable("commands.team.remove.success", new Object[] { team.getFormattedName() }), true);
/* 413 */     return serverScoreboard.getTeams().size();
/*     */   }
/*     */   
/*     */   private static int executeAdd(ServerCommandSource source, String team) throws CommandSyntaxException {
/* 417 */     return executeAdd(source, team, (Text)Text.literal(team));
/*     */   }
/*     */   
/*     */   private static int executeAdd(ServerCommandSource source, String team, Text displayName) throws CommandSyntaxException {
/* 421 */     ServerScoreboard serverScoreboard = source.getServer().getScoreboard();
/* 422 */     if (serverScoreboard.getTeam(team) != null) {
/* 423 */       throw ADD_DUPLICATE_EXCEPTION.create();
/*     */     }
/* 425 */     Team team2 = serverScoreboard.addTeam(team);
/* 426 */     team2.setDisplayName(displayName);
/* 427 */     source.sendFeedback(() -> Text.translatable("commands.team.add.success", new Object[] { team.getFormattedName() }), true);
/* 428 */     return serverScoreboard.getTeams().size();
/*     */   }
/*     */ 
/*     */   
/*     */   private static int executeListMembers(ServerCommandSource source, Team team) {
/* 433 */     Collection<String> collection = team.getPlayerList();
/* 434 */     if (collection.isEmpty()) {
/* 435 */       source.sendFeedback(() -> Text.translatable("commands.team.list.members.empty", new Object[] { team.getFormattedName() }), false);
/*     */     } else {
/*     */       
/* 438 */       source.sendFeedback(() -> Text.translatable("commands.team.list.members.success", new Object[] { team.getFormattedName(), Integer.valueOf(collection.size()), Texts.joinOrdered(collection) }), false);
/*     */     } 
/*     */ 
/*     */     
/* 442 */     return collection.size();
/*     */   }
/*     */   
/*     */   private static int executeListTeams(ServerCommandSource source) {
/* 446 */     Collection<Team> collection = source.getServer().getScoreboard().getTeams();
/* 447 */     if (collection.isEmpty()) {
/* 448 */       source.sendFeedback(() -> Text.translatable("commands.team.list.teams.empty"), false);
/*     */     } else {
/* 450 */       source.sendFeedback(() -> Text.translatable("commands.team.list.teams.success", new Object[] { Integer.valueOf(collection.size()), Texts.join(collection, Team::getFormattedName) }), false);
/*     */     } 
/*     */     
/* 453 */     return collection.size();
/*     */   }
/*     */   
/*     */   private static int executeModifyPrefix(ServerCommandSource source, Team team, Text prefix) {
/* 457 */     team.setPrefix(prefix);
/* 458 */     source.sendFeedback(() -> Text.translatable("commands.team.option.prefix.success", new Object[] { text }), false);
/* 459 */     return 1;
/*     */   }
/*     */   
/*     */   private static int executeModifySuffix(ServerCommandSource source, Team team, Text suffix) {
/* 463 */     team.setSuffix(suffix);
/* 464 */     source.sendFeedback(() -> Text.translatable("commands.team.option.suffix.success", new Object[] { text }), false);
/* 465 */     return 1;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\TeamCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */