/*     */ package net.minecraft.server.command;
/*     */ 
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.arguments.ArgumentType;
/*     */ import com.mojang.brigadier.arguments.IntegerArgumentType;
/*     */ import com.mojang.brigadier.builder.LiteralArgumentBuilder;
/*     */ import com.mojang.brigadier.builder.RequiredArgumentBuilder;
/*     */ import com.mojang.brigadier.context.CommandContext;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import java.util.Collection;
/*     */ import net.minecraft.command.CommandRegistryAccess;
/*     */ import net.minecraft.command.argument.EntityArgumentType;
/*     */ import net.minecraft.command.argument.IdentifierArgumentType;
/*     */ import net.minecraft.command.argument.TextArgumentType;
/*     */ import net.minecraft.entity.boss.BossBar;
/*     */ import net.minecraft.entity.boss.BossBarManager;
/*     */ import net.minecraft.entity.boss.CommandBossBar;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.text.MutableText;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.text.Texts;
/*     */ import net.minecraft.util.Identifier;
/*     */ 
/*     */ public class BossBarCommand {
/*     */   private static final DynamicCommandExceptionType CREATE_FAILED_EXCEPTION;
/*     */   
/*  29 */   static { CREATE_FAILED_EXCEPTION = new DynamicCommandExceptionType(name -> Text.stringifiedTranslatable("commands.bossbar.create.failed", new Object[] { name }));
/*     */ 
/*     */     
/*  32 */     UNKNOWN_EXCEPTION = new DynamicCommandExceptionType(name -> Text.stringifiedTranslatable("commands.bossbar.unknown", new Object[] { name })); } private static final DynamicCommandExceptionType UNKNOWN_EXCEPTION; private static final SimpleCommandExceptionType SET_PLAYERS_UNCHANGED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.bossbar.set.players.unchanged")); private static final SimpleCommandExceptionType SET_NAME_UNCHANGED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.bossbar.set.name.unchanged")); private static final SimpleCommandExceptionType SET_COLOR_UNCHANGED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.bossbar.set.color.unchanged")); private static final SimpleCommandExceptionType SET_STYLE_UNCHANGED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.bossbar.set.style.unchanged")); private static final SimpleCommandExceptionType SET_VALUE_UNCHANGED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.bossbar.set.value.unchanged")); private static final SimpleCommandExceptionType SET_MAX_UNCHANGED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.bossbar.set.max.unchanged")); private static final SimpleCommandExceptionType SET_VISIBILITY_UNCHANGED_HIDDEN_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.bossbar.set.visibility.unchanged.hidden")); private static final SimpleCommandExceptionType SET_VISIBILITY_UNCHANGED_VISIBLE_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("commands.bossbar.set.visibility.unchanged.visible"));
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
/*     */   public static final SuggestionProvider<ServerCommandSource> SUGGESTION_PROVIDER;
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
/*     */   static {
/*  59 */     SUGGESTION_PROVIDER = ((context, builder) -> CommandSource.suggestIdentifiers(((ServerCommandSource)context.getSource()).getServer().getBossBarManager().getIds(), builder));
/*     */   }
/*     */   
/*     */   public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess) {
/*  63 */     dispatcher.register(
/*  64 */         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("bossbar")
/*  65 */         .requires((Predicate)CommandManager.requirePermissionLevel(2)))
/*  66 */         .then(
/*  67 */           CommandManager.literal("add")
/*  68 */           .then(
/*  69 */             CommandManager.<T>argument("id", (ArgumentType<T>)IdentifierArgumentType.identifier())
/*  70 */             .then(
/*  71 */               CommandManager.<T>argument("name", (ArgumentType<T>)TextArgumentType.text(registryAccess))
/*     */               
/*  73 */               .executes(context -> addBossBar((ServerCommandSource)context.getSource(), IdentifierArgumentType.getIdentifier(context, "id"), TextArgumentType.parseTextArgument(context, "name")))))))
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  78 */         .then(
/*  79 */           CommandManager.literal("remove")
/*  80 */           .then(
/*  81 */             CommandManager.<T>argument("id", (ArgumentType<T>)IdentifierArgumentType.identifier())
/*  82 */             .suggests(SUGGESTION_PROVIDER)
/*  83 */             .executes(context -> removeBossBar((ServerCommandSource)context.getSource(), getBossBar(context))))))
/*     */ 
/*     */         
/*  86 */         .then(CommandManager.literal("list").executes(context -> listBossBars((ServerCommandSource)context.getSource()))))
/*  87 */         .then(
/*  88 */           CommandManager.literal("set")
/*  89 */           .then((
/*  90 */             (RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)CommandManager.<T>argument("id", (ArgumentType<T>)IdentifierArgumentType.identifier())
/*  91 */             .suggests(SUGGESTION_PROVIDER)
/*  92 */             .then(
/*  93 */               CommandManager.literal("name")
/*  94 */               .then(
/*  95 */                 CommandManager.<T>argument("name", (ArgumentType<T>)TextArgumentType.text(registryAccess))
/*  96 */                 .executes(context -> setName((ServerCommandSource)context.getSource(), getBossBar(context), TextArgumentType.parseTextArgument(context, "name"))))))
/*     */ 
/*     */             
/*  99 */             .then((
/* 100 */               (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("color")
/* 101 */               .then(CommandManager.literal("pink").executes(context -> setColor((ServerCommandSource)context.getSource(), getBossBar(context), BossBar.Color.PINK))))
/* 102 */               .then(CommandManager.literal("blue").executes(context -> setColor((ServerCommandSource)context.getSource(), getBossBar(context), BossBar.Color.BLUE))))
/* 103 */               .then(CommandManager.literal("red").executes(context -> setColor((ServerCommandSource)context.getSource(), getBossBar(context), BossBar.Color.RED))))
/* 104 */               .then(CommandManager.literal("green").executes(context -> setColor((ServerCommandSource)context.getSource(), getBossBar(context), BossBar.Color.GREEN))))
/* 105 */               .then(CommandManager.literal("yellow").executes(context -> setColor((ServerCommandSource)context.getSource(), getBossBar(context), BossBar.Color.YELLOW))))
/* 106 */               .then(CommandManager.literal("purple").executes(context -> setColor((ServerCommandSource)context.getSource(), getBossBar(context), BossBar.Color.PURPLE))))
/* 107 */               .then(CommandManager.literal("white").executes(context -> setColor((ServerCommandSource)context.getSource(), getBossBar(context), BossBar.Color.WHITE)))))
/*     */             
/* 109 */             .then((
/* 110 */               (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)CommandManager.literal("style")
/* 111 */               .then(CommandManager.literal("progress").executes(context -> setStyle((ServerCommandSource)context.getSource(), getBossBar(context), BossBar.Style.PROGRESS))))
/* 112 */               .then(CommandManager.literal("notched_6").executes(context -> setStyle((ServerCommandSource)context.getSource(), getBossBar(context), BossBar.Style.NOTCHED_6))))
/* 113 */               .then(CommandManager.literal("notched_10").executes(context -> setStyle((ServerCommandSource)context.getSource(), getBossBar(context), BossBar.Style.NOTCHED_10))))
/* 114 */               .then(CommandManager.literal("notched_12").executes(context -> setStyle((ServerCommandSource)context.getSource(), getBossBar(context), BossBar.Style.NOTCHED_12))))
/* 115 */               .then(CommandManager.literal("notched_20").executes(context -> setStyle((ServerCommandSource)context.getSource(), getBossBar(context), BossBar.Style.NOTCHED_20)))))
/*     */             
/* 117 */             .then(
/* 118 */               CommandManager.literal("value")
/* 119 */               .then(
/* 120 */                 CommandManager.<T>argument("value", (ArgumentType<T>)IntegerArgumentType.integer(0))
/* 121 */                 .executes(context -> setValue((ServerCommandSource)context.getSource(), getBossBar(context), IntegerArgumentType.getInteger(context, "value"))))))
/*     */ 
/*     */             
/* 124 */             .then(
/* 125 */               CommandManager.literal("max")
/* 126 */               .then(
/* 127 */                 CommandManager.<T>argument("max", (ArgumentType<T>)IntegerArgumentType.integer(1))
/* 128 */                 .executes(context -> setMaxValue((ServerCommandSource)context.getSource(), getBossBar(context), IntegerArgumentType.getInteger(context, "max"))))))
/*     */ 
/*     */             
/* 131 */             .then(
/* 132 */               CommandManager.literal("visible")
/* 133 */               .then(
/* 134 */                 CommandManager.<T>argument("visible", (ArgumentType<T>)BoolArgumentType.bool())
/* 135 */                 .executes(context -> setVisible((ServerCommandSource)context.getSource(), getBossBar(context), BoolArgumentType.getBool(context, "visible"))))))
/*     */ 
/*     */             
/* 138 */             .then((
/* 139 */               (LiteralArgumentBuilder)CommandManager.literal("players")
/* 140 */               .executes(context -> setPlayers((ServerCommandSource)context.getSource(), getBossBar(context), Collections.emptyList())))
/* 141 */               .then(
/* 142 */                 CommandManager.<T>argument("targets", (ArgumentType<T>)EntityArgumentType.players())
/* 143 */                 .executes(context -> setPlayers((ServerCommandSource)context.getSource(), getBossBar(context), EntityArgumentType.getOptionalPlayers(context, "targets"))))))))
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 148 */         .then(
/* 149 */           CommandManager.literal("get")
/* 150 */           .then((
/* 151 */             (RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)CommandManager.<T>argument("id", (ArgumentType<T>)IdentifierArgumentType.identifier())
/* 152 */             .suggests(SUGGESTION_PROVIDER)
/* 153 */             .then(CommandManager.literal("value").executes(context -> getValue((ServerCommandSource)context.getSource(), getBossBar(context)))))
/* 154 */             .then(CommandManager.literal("max").executes(context -> getMaxValue((ServerCommandSource)context.getSource(), getBossBar(context)))))
/* 155 */             .then(CommandManager.literal("visible").executes(context -> isVisible((ServerCommandSource)context.getSource(), getBossBar(context)))))
/* 156 */             .then(CommandManager.literal("players").executes(context -> getPlayers((ServerCommandSource)context.getSource(), getBossBar(context)))))));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static int getValue(ServerCommandSource source, CommandBossBar bossBar) {
/* 163 */     source.sendFeedback(() -> Text.translatable("commands.bossbar.get.value", new Object[] { commandBossBar.toHoverableText(), Integer.valueOf(commandBossBar.getValue()) }), true);
/* 164 */     return bossBar.getValue();
/*     */   }
/*     */   
/*     */   private static int getMaxValue(ServerCommandSource source, CommandBossBar bossBar) {
/* 168 */     source.sendFeedback(() -> Text.translatable("commands.bossbar.get.max", new Object[] { commandBossBar.toHoverableText(), Integer.valueOf(commandBossBar.getMaxValue()) }), true);
/* 169 */     return bossBar.getMaxValue();
/*     */   }
/*     */   
/*     */   private static int isVisible(ServerCommandSource source, CommandBossBar bossBar) {
/* 173 */     if (bossBar.isVisible()) {
/* 174 */       source.sendFeedback(() -> Text.translatable("commands.bossbar.get.visible.visible", new Object[] { commandBossBar.toHoverableText() }), true);
/* 175 */       return 1;
/*     */     } 
/* 177 */     source.sendFeedback(() -> Text.translatable("commands.bossbar.get.visible.hidden", new Object[] { commandBossBar.toHoverableText() }), true);
/* 178 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int getPlayers(ServerCommandSource source, CommandBossBar bossBar) {
/* 183 */     if (bossBar.getPlayers().isEmpty()) {
/* 184 */       source.sendFeedback(() -> Text.translatable("commands.bossbar.get.players.none", new Object[] { commandBossBar.toHoverableText() }), true);
/*     */     }
/*     */     else {
/*     */       
/* 188 */       source.sendFeedback(() -> Text.translatable("commands.bossbar.get.players.some", new Object[] { commandBossBar.toHoverableText(), Integer.valueOf(commandBossBar.getPlayers().size()), Texts.join(commandBossBar.getPlayers(), PlayerEntity::getDisplayName) }), true);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 197 */     return bossBar.getPlayers().size();
/*     */   }
/*     */   
/*     */   private static int setVisible(ServerCommandSource source, CommandBossBar bossBar, boolean visible) throws CommandSyntaxException {
/* 201 */     if (bossBar.isVisible() == visible) {
/* 202 */       if (visible) {
/* 203 */         throw SET_VISIBILITY_UNCHANGED_VISIBLE_EXCEPTION.create();
/*     */       }
/* 205 */       throw SET_VISIBILITY_UNCHANGED_HIDDEN_EXCEPTION.create();
/*     */     } 
/*     */     
/* 208 */     bossBar.setVisible(visible);
/* 209 */     if (visible) {
/* 210 */       source.sendFeedback(() -> Text.translatable("commands.bossbar.set.visible.success.visible", new Object[] { commandBossBar.toHoverableText() }), true);
/*     */     } else {
/* 212 */       source.sendFeedback(() -> Text.translatable("commands.bossbar.set.visible.success.hidden", new Object[] { commandBossBar.toHoverableText() }), true);
/*     */     } 
/*     */     
/* 215 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int setValue(ServerCommandSource source, CommandBossBar bossBar, int value) throws CommandSyntaxException {
/* 220 */     if (bossBar.getValue() == value) {
/* 221 */       throw SET_VALUE_UNCHANGED_EXCEPTION.create();
/*     */     }
/* 223 */     bossBar.setValue(value);
/* 224 */     source.sendFeedback(() -> Text.translatable("commands.bossbar.set.value.success", new Object[] { commandBossBar.toHoverableText(), Integer.valueOf(i) }), true);
/* 225 */     return value;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int setMaxValue(ServerCommandSource source, CommandBossBar bossBar, int value) throws CommandSyntaxException {
/* 230 */     if (bossBar.getMaxValue() == value) {
/* 231 */       throw SET_MAX_UNCHANGED_EXCEPTION.create();
/*     */     }
/* 233 */     bossBar.setMaxValue(value);
/* 234 */     source.sendFeedback(() -> Text.translatable("commands.bossbar.set.max.success", new Object[] { commandBossBar.toHoverableText(), Integer.valueOf(i) }), true);
/* 235 */     return value;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int setColor(ServerCommandSource source, CommandBossBar bossBar, BossBar.Color color) throws CommandSyntaxException {
/* 240 */     if (bossBar.getColor().equals(color)) {
/* 241 */       throw SET_COLOR_UNCHANGED_EXCEPTION.create();
/*     */     }
/* 243 */     bossBar.setColor(color);
/* 244 */     source.sendFeedback(() -> Text.translatable("commands.bossbar.set.color.success", new Object[] { commandBossBar.toHoverableText() }), true);
/* 245 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int setStyle(ServerCommandSource source, CommandBossBar bossBar, BossBar.Style style) throws CommandSyntaxException {
/* 250 */     if (bossBar.getStyle().equals(style)) {
/* 251 */       throw SET_STYLE_UNCHANGED_EXCEPTION.create();
/*     */     }
/* 253 */     bossBar.setStyle(style);
/* 254 */     source.sendFeedback(() -> Text.translatable("commands.bossbar.set.style.success", new Object[] { commandBossBar.toHoverableText() }), true);
/* 255 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int setName(ServerCommandSource source, CommandBossBar bossBar, Text name) throws CommandSyntaxException {
/* 260 */     MutableText mutableText = Texts.parse(source, name, null, 0);
/* 261 */     if (bossBar.getName().equals(mutableText)) {
/* 262 */       throw SET_NAME_UNCHANGED_EXCEPTION.create();
/*     */     }
/* 264 */     bossBar.setName((Text)mutableText);
/* 265 */     source.sendFeedback(() -> Text.translatable("commands.bossbar.set.name.success", new Object[] { commandBossBar.toHoverableText() }), true);
/* 266 */     return 0;
/*     */   }
/*     */ 
/*     */   
/*     */   private static int setPlayers(ServerCommandSource source, CommandBossBar bossBar, Collection<ServerPlayerEntity> players) throws CommandSyntaxException {
/* 271 */     boolean bl = bossBar.addPlayers(players);
/* 272 */     if (!bl) {
/* 273 */       throw SET_PLAYERS_UNCHANGED_EXCEPTION.create();
/*     */     }
/* 275 */     if (bossBar.getPlayers().isEmpty()) {
/* 276 */       source.sendFeedback(() -> Text.translatable("commands.bossbar.set.players.success.none", new Object[] { commandBossBar.toHoverableText() }), true);
/*     */     }
/*     */     else {
/*     */       
/* 280 */       source.sendFeedback(() -> Text.translatable("commands.bossbar.set.players.success.some", new Object[] { commandBossBar.toHoverableText(), Integer.valueOf(collection.size()), Texts.join(collection, PlayerEntity::getDisplayName) }), true);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 286 */     return bossBar.getPlayers().size();
/*     */   }
/*     */ 
/*     */   
/*     */   private static int listBossBars(ServerCommandSource source) {
/* 291 */     Collection<CommandBossBar> collection = source.getServer().getBossBarManager().getAll();
/* 292 */     if (collection.isEmpty()) {
/* 293 */       source.sendFeedback(() -> Text.translatable("commands.bossbar.list.bars.none"), false);
/*     */     } else {
/*     */       
/* 296 */       source.sendFeedback(() -> Text.translatable("commands.bossbar.list.bars.some", new Object[] { Integer.valueOf(collection.size()), Texts.join(collection, CommandBossBar::toHoverableText) }), false);
/*     */     } 
/*     */ 
/*     */     
/* 300 */     return collection.size();
/*     */   }
/*     */   
/*     */   private static int addBossBar(ServerCommandSource source, Identifier name, Text displayName) throws CommandSyntaxException {
/* 304 */     BossBarManager bossBarManager = source.getServer().getBossBarManager();
/* 305 */     if (bossBarManager.get(name) != null) {
/* 306 */       throw CREATE_FAILED_EXCEPTION.create(name.toString());
/*     */     }
/* 308 */     CommandBossBar commandBossBar = bossBarManager.add(name, (Text)Texts.parse(source, displayName, null, 0));
/* 309 */     source.sendFeedback(() -> Text.translatable("commands.bossbar.create.success", new Object[] { commandBossBar.toHoverableText() }), true);
/* 310 */     return bossBarManager.getAll().size();
/*     */   }
/*     */ 
/*     */   
/*     */   private static int removeBossBar(ServerCommandSource source, CommandBossBar bossBar) {
/* 315 */     BossBarManager bossBarManager = source.getServer().getBossBarManager();
/* 316 */     bossBar.clearPlayers();
/* 317 */     bossBarManager.remove(bossBar);
/* 318 */     source.sendFeedback(() -> Text.translatable("commands.bossbar.remove.success", new Object[] { commandBossBar.toHoverableText() }), true);
/* 319 */     return bossBarManager.getAll().size();
/*     */   }
/*     */   
/*     */   public static CommandBossBar getBossBar(CommandContext<ServerCommandSource> context) throws CommandSyntaxException {
/* 323 */     Identifier identifier = IdentifierArgumentType.getIdentifier(context, "id");
/* 324 */     CommandBossBar commandBossBar = ((ServerCommandSource)context.getSource()).getServer().getBossBarManager().get(identifier);
/* 325 */     if (commandBossBar == null) {
/* 326 */       throw UNKNOWN_EXCEPTION.create(identifier.toString());
/*     */     }
/* 328 */     return commandBossBar;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\server\command\BossBarCommand.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */