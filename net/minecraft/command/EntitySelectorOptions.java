/*     */ package net.minecraft.command;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*     */ import java.util.Arrays;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.advancement.AdvancementEntry;
/*     */ import net.minecraft.advancement.AdvancementProgress;
/*     */ import net.minecraft.advancement.PlayerAdvancementTracker;
/*     */ import net.minecraft.advancement.criterion.CriterionProgress;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.loot.condition.LootCondition;
/*     */ import net.minecraft.loot.context.LootContext;
/*     */ import net.minecraft.loot.context.LootContextParameters;
/*     */ import net.minecraft.loot.context.LootContextTypes;
/*     */ import net.minecraft.loot.context.LootWorldContext;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtHelper;
/*     */ import net.minecraft.nbt.StringNbtReader;
/*     */ import net.minecraft.predicate.NumberRange;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.scoreboard.ReadableScoreboardScore;
/*     */ import net.minecraft.scoreboard.ScoreHolder;
/*     */ import net.minecraft.scoreboard.ScoreboardObjective;
/*     */ import net.minecraft.scoreboard.ServerScoreboard;
/*     */ import net.minecraft.scoreboard.Team;
/*     */ import net.minecraft.server.ServerAdvancementLoader;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.storage.NbtWriteView;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.ErrorReporter;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.world.GameMode;
/*     */ 
/*     */ public class EntitySelectorOptions {
/*  56 */   private static final Logger LOGGER = LogUtils.getLogger(); private static final Map<String, SelectorOption> OPTIONS = Maps.newHashMap(); public static final DynamicCommandExceptionType UNKNOWN_OPTION_EXCEPTION; public static final DynamicCommandExceptionType INAPPLICABLE_OPTION_EXCEPTION; static { UNKNOWN_OPTION_EXCEPTION = new DynamicCommandExceptionType(option -> Text.stringifiedTranslatable("argument.entity.options.unknown", new Object[] { option }));
/*     */ 
/*     */     
/*  59 */     INAPPLICABLE_OPTION_EXCEPTION = new DynamicCommandExceptionType(option -> Text.stringifiedTranslatable("argument.entity.options.inapplicable", new Object[] { option })); } public static final SimpleCommandExceptionType NEGATIVE_DISTANCE_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("argument.entity.options.distance.negative")); public static final SimpleCommandExceptionType NEGATIVE_LEVEL_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("argument.entity.options.level.negative")); public static final SimpleCommandExceptionType TOO_SMALL_LEVEL_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("argument.entity.options.limit.toosmall"));
/*     */ 
/*     */   
/*     */   public static final DynamicCommandExceptionType IRREVERSIBLE_SORT_EXCEPTION;
/*     */ 
/*     */   
/*     */   public static final DynamicCommandExceptionType INVALID_MODE_EXCEPTION;
/*     */   
/*     */   public static final DynamicCommandExceptionType INVALID_TYPE_EXCEPTION;
/*     */ 
/*     */   
/*     */   static {
/*  71 */     IRREVERSIBLE_SORT_EXCEPTION = new DynamicCommandExceptionType(sortType -> Text.stringifiedTranslatable("argument.entity.options.sort.irreversible", new Object[] { sortType }));
/*     */ 
/*     */     
/*  74 */     INVALID_MODE_EXCEPTION = new DynamicCommandExceptionType(gameMode -> Text.stringifiedTranslatable("argument.entity.options.mode.invalid", new Object[] { gameMode }));
/*     */ 
/*     */     
/*  77 */     INVALID_TYPE_EXCEPTION = new DynamicCommandExceptionType(entity -> Text.stringifiedTranslatable("argument.entity.options.type.invalid", new Object[] { entity }));
/*     */   }
/*     */   
/*     */   private static void putOption(String id, SelectorHandler handler, Predicate<EntitySelectorReader> condition, Text description) {
/*  81 */     OPTIONS.put(id, new SelectorOption(handler, condition, description));
/*     */   }
/*     */   
/*     */   public static void register() {
/*  85 */     if (!OPTIONS.isEmpty())
/*  86 */       return;  putOption("name", reader -> {
/*     */           int i = reader.getReader().getCursor();
/*     */           
/*     */           boolean bl = reader.readNegationCharacter();
/*     */           
/*     */           String string = reader.getReader().readString();
/*     */           if (reader.excludesName() && !bl) {
/*     */             reader.getReader().setCursor(i);
/*     */             throw INAPPLICABLE_OPTION_EXCEPTION.createWithContext(reader.getReader(), "name");
/*     */           } 
/*     */           if (bl) {
/*     */             reader.setExcludesName(true);
/*     */           } else {
/*     */             reader.setSelectsName(true);
/*     */           } 
/*     */           reader.addPredicate(());
/* 102 */         }reader -> !reader.selectsName(), (Text)Text.translatable("argument.entity.options.name.description"));
/* 103 */     putOption("distance", reader -> {
/*     */           int i = reader.getReader().getCursor();
/*     */           
/*     */           NumberRange.DoubleRange doubleRange = NumberRange.DoubleRange.parse(reader.getReader());
/*     */           
/*     */           if ((doubleRange.min().isPresent() && ((Double)doubleRange.min().get()).doubleValue() < 0.0D) || (doubleRange.max().isPresent() && ((Double)doubleRange.max().get()).doubleValue() < 0.0D)) {
/*     */             reader.getReader().setCursor(i);
/*     */             
/*     */             throw NEGATIVE_DISTANCE_EXCEPTION.createWithContext(reader.getReader());
/*     */           } 
/*     */           
/*     */           reader.setDistance(doubleRange);
/*     */           
/*     */           reader.setLocalWorldOnly();
/* 117 */         }reader -> reader.getDistance().isDummy(), (Text)Text.translatable("argument.entity.options.distance.description"));
/*     */ 
/*     */     
/* 120 */     putOption("level", reader -> {
/*     */           int i = reader.getReader().getCursor();
/*     */           
/*     */           NumberRange.IntRange intRange = NumberRange.IntRange.parse(reader.getReader());
/*     */           if ((intRange.min().isPresent() && ((Integer)intRange.min().get()).intValue() < 0) || (intRange.max().isPresent() && ((Integer)intRange.max().get()).intValue() < 0)) {
/*     */             reader.getReader().setCursor(i);
/*     */             throw NEGATIVE_LEVEL_EXCEPTION.createWithContext(reader.getReader());
/*     */           } 
/*     */           reader.setLevelRange(intRange);
/*     */           reader.setIncludesNonPlayers(false);
/* 130 */         }reader -> reader.getLevelRange().isDummy(), (Text)Text.translatable("argument.entity.options.level.description"));
/* 131 */     putOption("x", reader -> {
/*     */           reader.setLocalWorldOnly();
/*     */           reader.setX(reader.getReader().readDouble());
/* 134 */         }reader -> (reader.getX() == null), (Text)Text.translatable("argument.entity.options.x.description"));
/* 135 */     putOption("y", reader -> {
/*     */           reader.setLocalWorldOnly();
/*     */           reader.setY(reader.getReader().readDouble());
/* 138 */         }reader -> (reader.getY() == null), (Text)Text.translatable("argument.entity.options.y.description"));
/* 139 */     putOption("z", reader -> {
/*     */           reader.setLocalWorldOnly();
/*     */           reader.setZ(reader.getReader().readDouble());
/* 142 */         }reader -> (reader.getZ() == null), (Text)Text.translatable("argument.entity.options.z.description"));
/* 143 */     putOption("dx", reader -> {
/*     */           reader.setLocalWorldOnly();
/*     */           reader.setDx(reader.getReader().readDouble());
/* 146 */         }reader -> (reader.getDx() == null), (Text)Text.translatable("argument.entity.options.dx.description"));
/* 147 */     putOption("dy", reader -> {
/*     */           reader.setLocalWorldOnly();
/*     */           reader.setDy(reader.getReader().readDouble());
/* 150 */         }reader -> (reader.getDy() == null), (Text)Text.translatable("argument.entity.options.dy.description"));
/* 151 */     putOption("dz", reader -> {
/*     */           reader.setLocalWorldOnly();
/*     */           reader.setDz(reader.getReader().readDouble());
/* 154 */         }reader -> (reader.getDz() == null), (Text)Text.translatable("argument.entity.options.dz.description"));
/* 155 */     putOption("x_rotation", reader -> reader.setPitchRange(FloatRangeArgument.parse(reader.getReader(), true, MathHelper::wrapDegrees)), reader -> (reader.getPitchRange() == FloatRangeArgument.ANY), 
/*     */ 
/*     */         
/* 158 */         (Text)Text.translatable("argument.entity.options.x_rotation.description"));
/*     */ 
/*     */     
/* 161 */     putOption("y_rotation", reader -> reader.setYawRange(FloatRangeArgument.parse(reader.getReader(), true, MathHelper::wrapDegrees)), reader -> (reader.getYawRange() == FloatRangeArgument.ANY), 
/*     */ 
/*     */         
/* 164 */         (Text)Text.translatable("argument.entity.options.y_rotation.description"));
/*     */ 
/*     */     
/* 167 */     putOption("limit", reader -> {
/*     */           int i = reader.getReader().getCursor();
/*     */           
/*     */           int j = reader.getReader().readInt();
/*     */           if (j < 1) {
/*     */             reader.getReader().setCursor(i);
/*     */             throw TOO_SMALL_LEVEL_EXCEPTION.createWithContext(reader.getReader());
/*     */           } 
/*     */           reader.setLimit(j);
/*     */           reader.setHasLimit(true);
/* 177 */         }reader -> (!reader.isSenderOnly() && !reader.hasLimit()), (Text)Text.translatable("argument.entity.options.limit.description"));
/* 178 */     putOption("sort", reader -> {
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
/*     */           // Byte code:
/*     */           //   0: aload_0
/*     */           //   1: invokevirtual getReader : ()Lcom/mojang/brigadier/StringReader;
/*     */           //   4: invokevirtual getCursor : ()I
/*     */           //   7: istore_1
/*     */           //   8: aload_0
/*     */           //   9: invokevirtual getReader : ()Lcom/mojang/brigadier/StringReader;
/*     */           //   12: invokevirtual readUnquotedString : ()Ljava/lang/String;
/*     */           //   15: astore_2
/*     */           //   16: aload_0
/*     */           //   17: <illegal opcode> apply : ()Ljava/util/function/BiFunction;
/*     */           //   22: invokevirtual setSuggestionProvider : (Ljava/util/function/BiFunction;)V
/*     */           //   25: aload_0
/*     */           //   26: aload_2
/*     */           //   27: astore_3
/*     */           //   28: iconst_m1
/*     */           //   29: istore #4
/*     */           //   31: aload_3
/*     */           //   32: invokevirtual hashCode : ()I
/*     */           //   35: lookupswitch default -> 137, -938285885 -> 108, 1510793967 -> 92, 1780188658 -> 124, 1825779806 -> 76
/*     */           //   76: aload_3
/*     */           //   77: ldc_w 'nearest'
/*     */           //   80: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */           //   83: ifeq -> 137
/*     */           //   86: iconst_0
/*     */           //   87: istore #4
/*     */           //   89: goto -> 137
/*     */           //   92: aload_3
/*     */           //   93: ldc_w 'furthest'
/*     */           //   96: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */           //   99: ifeq -> 137
/*     */           //   102: iconst_1
/*     */           //   103: istore #4
/*     */           //   105: goto -> 137
/*     */           //   108: aload_3
/*     */           //   109: ldc_w 'random'
/*     */           //   112: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */           //   115: ifeq -> 137
/*     */           //   118: iconst_2
/*     */           //   119: istore #4
/*     */           //   121: goto -> 137
/*     */           //   124: aload_3
/*     */           //   125: ldc_w 'arbitrary'
/*     */           //   128: invokevirtual equals : (Ljava/lang/Object;)Z
/*     */           //   131: ifeq -> 137
/*     */           //   134: iconst_3
/*     */           //   135: istore #4
/*     */           //   137: iload #4
/*     */           //   139: tableswitch default -> 192, 0 -> 168, 1 -> 174, 2 -> 180, 3 -> 186
/*     */           //   168: getstatic net/minecraft/command/EntitySelectorReader.NEAREST : Ljava/util/function/BiConsumer;
/*     */           //   171: goto -> 212
/*     */           //   174: getstatic net/minecraft/command/EntitySelectorReader.FURTHEST : Ljava/util/function/BiConsumer;
/*     */           //   177: goto -> 212
/*     */           //   180: getstatic net/minecraft/command/EntitySelectorReader.RANDOM : Ljava/util/function/BiConsumer;
/*     */           //   183: goto -> 212
/*     */           //   186: getstatic net/minecraft/command/EntitySelector.ARBITRARY : Ljava/util/function/BiConsumer;
/*     */           //   189: goto -> 212
/*     */           //   192: aload_0
/*     */           //   193: invokevirtual getReader : ()Lcom/mojang/brigadier/StringReader;
/*     */           //   196: iload_1
/*     */           //   197: invokevirtual setCursor : (I)V
/*     */           //   200: getstatic net/minecraft/command/EntitySelectorOptions.IRREVERSIBLE_SORT_EXCEPTION : Lcom/mojang/brigadier/exceptions/DynamicCommandExceptionType;
/*     */           //   203: aload_0
/*     */           //   204: invokevirtual getReader : ()Lcom/mojang/brigadier/StringReader;
/*     */           //   207: aload_2
/*     */           //   208: invokevirtual createWithContext : (Lcom/mojang/brigadier/ImmutableStringReader;Ljava/lang/Object;)Lcom/mojang/brigadier/exceptions/CommandSyntaxException;
/*     */           //   211: athrow
/*     */           //   212: invokevirtual setSorter : (Ljava/util/function/BiConsumer;)V
/*     */           //   215: aload_0
/*     */           //   216: iconst_1
/*     */           //   217: invokevirtual setHasSorter : (Z)V
/*     */           //   220: return
/*     */           // Line number table:
/*     */           //   Java source line number -> byte code offset
/*     */           //   #179	-> 0
/*     */           //   #180	-> 8
/*     */           //   #181	-> 16
/*     */           //   #183	-> 25
/*     */           //   #184	-> 168
/*     */           //   #185	-> 174
/*     */           //   #186	-> 180
/*     */           //   #187	-> 186
/*     */           //   #189	-> 192
/*     */           //   #190	-> 200
/*     */           //   #183	-> 212
/*     */           //   #193	-> 215
/*     */           //   #194	-> 220
/*     */           // Local variable table:
/*     */           //   start	length	slot	name	descriptor
/*     */           //   0	221	0	reader	Lnet/minecraft/command/EntitySelectorReader;
/*     */           //   8	213	1	i	I
/*     */           //   16	205	2	string	Ljava/lang/String;
/* 194 */         }reader -> (!reader.isSenderOnly() && !reader.hasSorter()), (Text)Text.translatable("argument.entity.options.sort.description"));
/* 195 */     putOption("gamemode", reader -> {
/*     */           reader.setSuggestionProvider(());
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           int i = reader.getReader().getCursor();
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           boolean bl = reader.readNegationCharacter();
/*     */ 
/*     */ 
/*     */           
/*     */           if (reader.excludesGameMode() && !bl) {
/*     */             reader.getReader().setCursor(i);
/*     */ 
/*     */ 
/*     */             
/*     */             throw INAPPLICABLE_OPTION_EXCEPTION.createWithContext(reader.getReader(), "gamemode");
/*     */           } 
/*     */ 
/*     */ 
/*     */           
/*     */           String string = reader.getReader().readUnquotedString();
/*     */ 
/*     */ 
/*     */           
/*     */           GameMode gameMode = GameMode.byId(string, null);
/*     */ 
/*     */ 
/*     */           
/*     */           if (gameMode == null) {
/*     */             reader.getReader().setCursor(i);
/*     */ 
/*     */ 
/*     */             
/*     */             throw INVALID_MODE_EXCEPTION.createWithContext(reader.getReader(), string);
/*     */           } 
/*     */ 
/*     */ 
/*     */           
/*     */           reader.setIncludesNonPlayers(false);
/*     */ 
/*     */ 
/*     */           
/*     */           reader.addPredicate(());
/*     */ 
/*     */ 
/*     */           
/*     */           if (bl) {
/*     */             reader.setExcludesGameMode(true);
/*     */           } else {
/*     */             reader.setSelectsGameMode(true);
/*     */           } 
/* 251 */         }reader -> !reader.selectsGameMode(), (Text)Text.translatable("argument.entity.options.gamemode.description"));
/* 252 */     putOption("team", reader -> {
/*     */           boolean bl = reader.readNegationCharacter();
/*     */ 
/*     */           
/*     */           String string = reader.getReader().readUnquotedString();
/*     */           
/*     */           reader.addPredicate(());
/*     */           
/*     */           if (bl) {
/*     */             reader.setExcludesTeam(true);
/*     */           } else {
/*     */             reader.setSelectsTeam(true);
/*     */           } 
/* 265 */         }reader -> !reader.selectsTeam(), (Text)Text.translatable("argument.entity.options.team.description"));
/* 266 */     putOption("type", reader -> {
/*     */           reader.setSuggestionProvider(());
/*     */ 
/*     */           
/*     */           int i = reader.getReader().getCursor();
/*     */ 
/*     */           
/*     */           boolean bl = reader.readNegationCharacter();
/*     */ 
/*     */           
/*     */           if (reader.excludesEntityType() && !bl) {
/*     */             reader.getReader().setCursor(i);
/*     */ 
/*     */             
/*     */             throw INAPPLICABLE_OPTION_EXCEPTION.createWithContext(reader.getReader(), "type");
/*     */           } 
/*     */           
/*     */           if (bl) {
/*     */             reader.setExcludesEntityType();
/*     */           }
/*     */           
/*     */           if (reader.readTagCharacter()) {
/*     */             TagKey<EntityType<?>> tagKey = TagKey.of(RegistryKeys.ENTITY_TYPE, Identifier.fromCommandInput(reader.getReader()));
/*     */             
/*     */             reader.addPredicate(());
/*     */           } else {
/*     */             Identifier identifier = Identifier.fromCommandInput(reader.getReader());
/*     */             
/*     */             EntityType<?> entityType = (EntityType)Registries.ENTITY_TYPE.getOptionalValue(identifier).orElseThrow(());
/*     */             
/*     */             if (Objects.equals(EntityType.PLAYER, entityType) && !bl) {
/*     */               reader.setIncludesNonPlayers(false);
/*     */             }
/*     */             
/*     */             reader.addPredicate(());
/*     */             
/*     */             if (!bl) {
/*     */               reader.setEntityType(entityType);
/*     */             }
/*     */           } 
/* 306 */         }reader -> !reader.selectsEntityType(), (Text)Text.translatable("argument.entity.options.type.description"));
/* 307 */     putOption("tag", reader -> {
/*     */           boolean bl = reader.readNegationCharacter();
/*     */           String string = reader.getReader().readUnquotedString();
/*     */           reader.addPredicate(());
/* 311 */         }reader -> true, (Text)Text.translatable("argument.entity.options.tag.description"));
/* 312 */     putOption("nbt", reader -> {
/*     */           boolean bl = reader.readNegationCharacter();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           NbtCompound nbtCompound = StringNbtReader.readCompoundAsArgument(reader.getReader());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           reader.addPredicate(());
/* 332 */         }reader -> true, (Text)Text.translatable("argument.entity.options.nbt.description"));
/* 333 */     putOption("scores", reader -> {
/*     */           StringReader stringReader = reader.getReader();
/*     */ 
/*     */           
/*     */           Map<String, NumberRange.IntRange> map = Maps.newHashMap();
/*     */ 
/*     */           
/*     */           stringReader.expect('{');
/*     */ 
/*     */           
/*     */           stringReader.skipWhitespace();
/*     */ 
/*     */           
/*     */           while (stringReader.canRead() && stringReader.peek() != '}') {
/*     */             stringReader.skipWhitespace();
/*     */ 
/*     */             
/*     */             String string = stringReader.readUnquotedString();
/*     */ 
/*     */             
/*     */             stringReader.skipWhitespace();
/*     */ 
/*     */             
/*     */             stringReader.expect('=');
/*     */ 
/*     */             
/*     */             stringReader.skipWhitespace();
/*     */             
/*     */             NumberRange.IntRange intRange = NumberRange.IntRange.parse(stringReader);
/*     */             
/*     */             map.put(string, intRange);
/*     */             
/*     */             stringReader.skipWhitespace();
/*     */             
/*     */             if (stringReader.canRead() && stringReader.peek() == ',') {
/*     */               stringReader.skip();
/*     */             }
/*     */           } 
/*     */           
/*     */           stringReader.expect('}');
/*     */           
/*     */           if (!map.isEmpty()) {
/*     */             reader.addPredicate(());
/*     */           }
/*     */           
/*     */           reader.setSelectsScores(true);
/* 379 */         }reader -> !reader.selectsScores(), (Text)Text.translatable("argument.entity.options.scores.description"));
/* 380 */     putOption("advancements", reader -> {
/*     */           StringReader stringReader = reader.getReader();
/*     */           
/*     */           Map<Identifier, Predicate<AdvancementProgress>> map = Maps.newHashMap();
/*     */           
/*     */           stringReader.expect('{');
/*     */           
/*     */           stringReader.skipWhitespace();
/*     */           
/*     */           while (stringReader.canRead() && stringReader.peek() != '}') {
/*     */             stringReader.skipWhitespace();
/*     */             
/*     */             Identifier identifier = Identifier.fromCommandInput(stringReader);
/*     */             
/*     */             stringReader.skipWhitespace();
/*     */             
/*     */             stringReader.expect('=');
/*     */             
/*     */             stringReader.skipWhitespace();
/*     */             
/*     */             if (stringReader.canRead() && stringReader.peek() == '{') {
/*     */               Map<String, Predicate<CriterionProgress>> map2 = Maps.newHashMap();
/*     */               
/*     */               stringReader.skipWhitespace();
/*     */               
/*     */               stringReader.expect('{');
/*     */               
/*     */               stringReader.skipWhitespace();
/*     */               
/*     */               while (stringReader.canRead() && stringReader.peek() != '}') {
/*     */                 stringReader.skipWhitespace();
/*     */                 
/*     */                 String string = stringReader.readUnquotedString();
/*     */                 
/*     */                 stringReader.skipWhitespace();
/*     */                 
/*     */                 stringReader.expect('=');
/*     */                 
/*     */                 stringReader.skipWhitespace();
/*     */                 
/*     */                 boolean bl = stringReader.readBoolean();
/*     */                 
/*     */                 map2.put(string, ());
/*     */                 
/*     */                 stringReader.skipWhitespace();
/*     */                 
/*     */                 if (stringReader.canRead() && stringReader.peek() == ',') {
/*     */                   stringReader.skip();
/*     */                 }
/*     */               } 
/*     */               
/*     */               stringReader.skipWhitespace();
/*     */               
/*     */               stringReader.expect('}');
/*     */               
/*     */               stringReader.skipWhitespace();
/*     */               
/*     */               map.put(identifier, ());
/*     */             } else {
/*     */               boolean bl2 = stringReader.readBoolean();
/*     */               
/*     */               map.put(identifier, ());
/*     */             } 
/*     */             
/*     */             stringReader.skipWhitespace();
/*     */             
/*     */             if (stringReader.canRead() && stringReader.peek() == ',') {
/*     */               stringReader.skip();
/*     */             }
/*     */           } 
/*     */           
/*     */           stringReader.expect('}');
/*     */           
/*     */           if (!map.isEmpty()) {
/*     */             reader.addPredicate(());
/*     */             
/*     */             reader.setIncludesNonPlayers(false);
/*     */           } 
/*     */           reader.setSelectsAdvancements(true);
/* 459 */         }reader -> !reader.selectsAdvancements(), (Text)Text.translatable("argument.entity.options.advancements.description"));
/* 460 */     putOption("predicate", reader -> {
/*     */           boolean bl = reader.readNegationCharacter();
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
/*     */           RegistryKey<LootCondition> registryKey = RegistryKey.of(RegistryKeys.PREDICATE, Identifier.fromCommandInput(reader.getReader()));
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
/*     */           reader.addPredicate(());
/* 491 */         }reader -> true, (Text)Text.translatable("argument.entity.options.predicate.description"));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static SelectorHandler getHandler(EntitySelectorReader reader, String option, int restoreCursor) throws CommandSyntaxException {
/* 498 */     SelectorOption selectorOption = OPTIONS.get(option);
/* 499 */     if (selectorOption != null) {
/* 500 */       if (selectorOption.condition.test(reader)) {
/* 501 */         return selectorOption.handler;
/*     */       }
/* 503 */       throw INAPPLICABLE_OPTION_EXCEPTION.createWithContext(reader.getReader(), option);
/*     */     } 
/*     */     
/* 506 */     reader.getReader().setCursor(restoreCursor);
/* 507 */     throw UNKNOWN_OPTION_EXCEPTION.createWithContext(reader.getReader(), option);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void suggestOptions(EntitySelectorReader reader, SuggestionsBuilder suggestionBuilder) {
/* 512 */     String string = suggestionBuilder.getRemaining().toLowerCase(Locale.ROOT);
/*     */     
/* 514 */     for (Map.Entry<String, SelectorOption> entry : OPTIONS.entrySet()) {
/* 515 */       if (((SelectorOption)entry.getValue()).condition.test(reader) && ((String)entry.getKey()).toLowerCase(Locale.ROOT).startsWith(string))
/* 516 */         suggestionBuilder.suggest((String)entry.getKey() + "=", (Message)((SelectorOption)entry.getValue()).description); 
/*     */     } 
/*     */   } private static final class SelectorOption extends Record { final EntitySelectorOptions.SelectorHandler handler; final Predicate<EntitySelectorReader> condition; final Text description;
/* 519 */     SelectorOption(EntitySelectorOptions.SelectorHandler handler, Predicate<EntitySelectorReader> condition, Text description) { this.handler = handler; this.condition = condition; this.description = description; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/command/EntitySelectorOptions$SelectorOption;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #519	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/* 519 */       //   0	7	0	this	Lnet/minecraft/command/EntitySelectorOptions$SelectorOption; } public EntitySelectorOptions.SelectorHandler handler() { return this.handler; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/command/EntitySelectorOptions$SelectorOption;)I
/*     */       //   6: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #519	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/command/EntitySelectorOptions$SelectorOption; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/command/EntitySelectorOptions$SelectorOption;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Line number table:
/*     */       //   Java source line number -> byte code offset
/*     */       //   #519	-> 0
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/command/EntitySelectorOptions$SelectorOption;
/* 519 */       //   0	8	1	object	Ljava/lang/Object; } public Predicate<EntitySelectorReader> condition() { return this.condition; } public Text description() { return this.description; }
/*     */      }
/*     */ 
/*     */   
/*     */   public static interface SelectorHandler {
/*     */     void handle(EntitySelectorReader param1EntitySelectorReader) throws CommandSyntaxException;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\EntitySelectorOptions.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */