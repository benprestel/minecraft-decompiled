/*     */ package net.minecraft.command;
/*     */ 
/*     */ import com.google.common.primitives.Doubles;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import com.mojang.brigadier.suggestion.Suggestions;
/*     */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.UUID;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Predicate;
/*     */ import java.util.function.ToDoubleFunction;
/*     */ import net.fabricmc.fabric.api.command.v2.FabricEntitySelectorReader;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.predicate.NumberRange;
/*     */ import net.minecraft.server.network.ServerPlayerEntity;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.math.Box;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class EntitySelectorReader
/*     */   implements FabricEntitySelectorReader {
/*     */   public static final char SELECTOR_PREFIX = '@';
/*     */   private static final char ARGUMENTS_OPENING = '[';
/*     */   private static final char ARGUMENTS_CLOSING = ']';
/*     */   public static final char ARGUMENT_DEFINER = '=';
/*     */   private static final char ARGUMENT_SEPARATOR = ',';
/*     */   public static final char INVERT_MODIFIER = '!';
/*     */   public static final char TAG_MODIFIER = '#';
/*     */   private static final char NEAREST_PLAYER = 'p';
/*     */   private static final char ALL_PLAYERS = 'a';
/*     */   private static final char RANDOM_PLAYER = 'r';
/*     */   private static final char SELF = 's';
/*     */   private static final char ALL_ENTITIES = 'e';
/*     */   private static final char NEAREST_ENTITY = 'n';
/*  48 */   public static final SimpleCommandExceptionType INVALID_ENTITY_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("argument.entity.invalid")); public static final DynamicCommandExceptionType UNKNOWN_SELECTOR_EXCEPTION; public static final SimpleCommandExceptionType NOT_ALLOWED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("argument.entity.selector.not_allowed")); public static final SimpleCommandExceptionType MISSING_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("argument.entity.selector.missing")); public static final DynamicCommandExceptionType VALUELESS_EXCEPTION; public static final BiConsumer<Vec3d, List<? extends Entity>> NEAREST; public static final BiConsumer<Vec3d, List<? extends Entity>> FURTHEST; public static final BiConsumer<Vec3d, List<? extends Entity>> RANDOM; public static final BiFunction<SuggestionsBuilder, Consumer<SuggestionsBuilder>, CompletableFuture<Suggestions>> DEFAULT_SUGGESTION_PROVIDER; private final StringReader reader; private final boolean atAllowed; private int limit; private boolean includesNonPlayers; private boolean localWorldOnly; public static final SimpleCommandExceptionType UNTERMINATED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("argument.entity.options.unterminated")); private NumberRange.DoubleRange distance; private NumberRange.IntRange levelRange; @Nullable private Double x; @Nullable private Double y; @Nullable private Double z; @Nullable private Double dx; @Nullable private Double dy; @Nullable private Double dz; private FloatRangeArgument pitchRange; private FloatRangeArgument yawRange; static { UNKNOWN_SELECTOR_EXCEPTION = new DynamicCommandExceptionType(selectorType -> Text.stringifiedTranslatable("argument.entity.selector.unknown", new Object[] { selectorType })); }
/*     */   
/*     */   private final List<Predicate<Entity>> predicates; private BiConsumer<Vec3d, List<? extends Entity>> sorter; private boolean senderOnly; @Nullable
/*     */   private String playerName; private int startCursor; @Nullable
/*     */   private UUID uuid; private BiFunction<SuggestionsBuilder, Consumer<SuggestionsBuilder>, CompletableFuture<Suggestions>> suggestionProvider; private boolean selectsName; private boolean excludesName; private boolean hasLimit; private boolean hasSorter; private boolean selectsGameMode; private boolean excludesGameMode; private boolean selectsTeam; private boolean excludesTeam; @Nullable
/*     */   private EntityType<?> entityType; private boolean excludesEntityType; private boolean selectsScores;
/*     */   private boolean selectsAdvancements;
/*     */   private boolean usesAt;
/*     */   
/*     */   static {
/*  58 */     VALUELESS_EXCEPTION = new DynamicCommandExceptionType(option -> Text.stringifiedTranslatable("argument.entity.options.valueless", new Object[] { option }));
/*     */ 
/*     */     
/*  61 */     NEAREST = ((pos, entities) -> entities.sort(()));
/*     */ 
/*     */     
/*  64 */     FURTHEST = ((pos, entities) -> entities.sort(()));
/*     */     
/*  66 */     RANDOM = ((pos, entities) -> Collections.shuffle(entities));
/*  67 */     DEFAULT_SUGGESTION_PROVIDER = ((builder, consumer) -> builder.buildFuture());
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public EntitySelectorReader(StringReader reader, boolean atAllowed) {
/* 114 */     this.distance = NumberRange.DoubleRange.ANY; this.levelRange = NumberRange.IntRange.ANY; this.pitchRange = FloatRangeArgument.ANY; this.yawRange = FloatRangeArgument.ANY; this.predicates = new ArrayList<>(); this.sorter = EntitySelector.ARBITRARY; this.suggestionProvider = DEFAULT_SUGGESTION_PROVIDER; this.reader = reader;
/* 115 */     this.atAllowed = atAllowed;
/*     */   }
/*     */   
/*     */   public static <S> boolean shouldAllowAtSelectors(S source) {
/* 119 */     if (source instanceof PermissionLevelSource) { PermissionLevelSource permissionLevelSource = (PermissionLevelSource)source; if (permissionLevelSource.hasElevatedPermissions()); }  return false;
/*     */   }
/*     */   public EntitySelector build() {
/*     */     Box box;
/*     */     Function<Vec3d, Vec3d> function;
/* 124 */     if (this.dx != null || this.dy != null || this.dz != null)
/*     */     
/*     */     { 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 132 */       box = createBox((this.dx == null) ? 0.0D : this.dx.doubleValue(), (this.dy == null) ? 0.0D : this.dy.doubleValue(), (this.dz == null) ? 0.0D : this.dz.doubleValue()); }
/*     */     else if (this.distance.max().isPresent()) { double d = ((Double)this.distance.max().get()).doubleValue(); box = new Box(-d, -d, -d, d + 1.0D, d + 1.0D, d + 1.0D); }
/*     */     else
/*     */     { box = null; }
/* 136 */      if (this.x == null && this.y == null && this.z == null) {
/* 137 */       function = (pos -> pos);
/*     */     } else {
/* 139 */       function = (pos -> new Vec3d((this.x == null) ? pos.x : this.x.doubleValue(), (this.y == null) ? pos.y : this.y.doubleValue(), (this.z == null) ? pos.z : this.z.doubleValue()));
/*     */     } 
/*     */ 
/*     */     
/* 143 */     return new EntitySelector(this.limit, this.includesNonPlayers, this.localWorldOnly, List.copyOf(this.predicates), this.distance, function, box, this.sorter, this.senderOnly, this.playerName, this.uuid, this.entityType, this.usesAt);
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
/*     */   private Box createBox(double x, double y, double z) {
/* 160 */     boolean bl = (x < 0.0D);
/* 161 */     boolean bl2 = (y < 0.0D);
/* 162 */     boolean bl3 = (z < 0.0D);
/* 163 */     double d = bl ? x : 0.0D;
/* 164 */     double e = bl2 ? y : 0.0D;
/* 165 */     double f = bl3 ? z : 0.0D;
/* 166 */     double g = (bl ? 0.0D : x) + 1.0D;
/* 167 */     double h = (bl2 ? 0.0D : y) + 1.0D;
/* 168 */     double i = (bl3 ? 0.0D : z) + 1.0D;
/* 169 */     return new Box(d, e, f, g, h, i);
/*     */   }
/*     */   
/*     */   private void buildPredicate() {
/* 173 */     if (this.pitchRange != FloatRangeArgument.ANY) {
/* 174 */       this.predicates.add(rotationPredicate(this.pitchRange, Entity::getPitch));
/*     */     }
/*     */     
/* 177 */     if (this.yawRange != FloatRangeArgument.ANY) {
/* 178 */       this.predicates.add(rotationPredicate(this.yawRange, Entity::getYaw));
/*     */     }
/*     */     
/* 181 */     if (!this.levelRange.isDummy()) {
/* 182 */       this.predicates.add(entity -> !(entity instanceof ServerPlayerEntity) ? false : this.levelRange.test(((ServerPlayerEntity)entity).experienceLevel));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private Predicate<Entity> rotationPredicate(FloatRangeArgument angleRange, ToDoubleFunction<Entity> entityToAngle) {
/* 188 */     double d = MathHelper.wrapDegrees((angleRange.min() == null) ? 0.0F : angleRange.min().floatValue());
/* 189 */     double e = MathHelper.wrapDegrees((angleRange.max() == null) ? 359.0F : angleRange.max().floatValue());
/* 190 */     return entity -> {
/*     */         double f = MathHelper.wrapDegrees(toDoubleFunction.applyAsDouble(entity));
/* 192 */         return (d > e) ? ((f >= d || f <= e)) : ((f >= d && f <= e));
/*     */       };
/*     */   }
/*     */   protected void readAtVariable() throws CommandSyntaxException {
/*     */     boolean bl;
/* 197 */     this.usesAt = true;
/* 198 */     this.suggestionProvider = this::suggestSelectorRest;
/* 199 */     if (!this.reader.canRead()) {
/* 200 */       throw MISSING_EXCEPTION.createWithContext(this.reader);
/*     */     }
/* 202 */     int i = this.reader.getCursor();
/* 203 */     char c = this.reader.read();
/*     */     
/* 205 */     switch (c)
/*     */     
/*     */     { 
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
/*     */ 
/*     */ 
/*     */       
/*     */       case 'p':
/* 230 */         this.limit = 1;
/* 231 */         this.includesNonPlayers = false;
/* 232 */         this.sorter = NEAREST;
/* 233 */         setEntityType(EntityType.PLAYER);
/* 234 */         bl = false; break;
/*     */       case 'a': this.limit = Integer.MAX_VALUE; this.includesNonPlayers = false; this.sorter = EntitySelector.ARBITRARY; setEntityType(EntityType.PLAYER); bl = false; break;
/*     */       case 'r':
/* 237 */         this.limit = 1;
/* 238 */         this.includesNonPlayers = false;
/* 239 */         this.sorter = RANDOM;
/* 240 */         setEntityType(EntityType.PLAYER);
/* 241 */         bl = false;
/*     */         break;
/*     */       case 's':
/* 244 */         this.limit = 1;
/* 245 */         this.includesNonPlayers = true;
/* 246 */         this.senderOnly = true;
/* 247 */         bl = false; break;case 'e': this.limit = Integer.MAX_VALUE; this.includesNonPlayers = true; this.sorter = EntitySelector.ARBITRARY; bl = true; break;
/*     */       case 'n': this.limit = 1; this.includesNonPlayers = true; this.sorter = NEAREST; bl = true; break;
/*     */       default: this.reader.setCursor(i); throw UNKNOWN_SELECTOR_EXCEPTION.createWithContext(this.reader, "@" + String.valueOf(c)); }  if (bl) {
/* 250 */       this.predicates.add(Entity::isAlive);
/*     */     }
/*     */     
/* 253 */     this.suggestionProvider = this::suggestOpen;
/* 254 */     if (this.reader.canRead() && this.reader.peek() == '[') {
/* 255 */       this.reader.skip();
/* 256 */       this.suggestionProvider = this::suggestOptionOrEnd;
/* 257 */       readArguments();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void readRegular() throws CommandSyntaxException {
/* 263 */     if (this.reader.canRead()) {
/* 264 */       this.suggestionProvider = this::suggestNormal;
/*     */     }
/*     */     
/* 267 */     int i = this.reader.getCursor();
/* 268 */     String string = this.reader.readString();
/*     */     
/*     */     try {
/* 271 */       this.uuid = UUID.fromString(string);
/* 272 */       this.includesNonPlayers = true;
/* 273 */     } catch (IllegalArgumentException illegalArgumentException) {
/* 274 */       if (string.isEmpty() || string.length() > 16) {
/* 275 */         this.reader.setCursor(i);
/* 276 */         throw INVALID_ENTITY_EXCEPTION.createWithContext(this.reader);
/*     */       } 
/*     */       
/* 279 */       this.includesNonPlayers = false;
/* 280 */       this.playerName = string;
/*     */     } 
/*     */     
/* 283 */     this.limit = 1;
/*     */   }
/*     */   
/*     */   protected void readArguments() throws CommandSyntaxException {
/* 287 */     this.suggestionProvider = this::suggestOption;
/* 288 */     this.reader.skipWhitespace();
/*     */     
/* 290 */     while (this.reader.canRead() && this.reader.peek() != ']') {
/* 291 */       this.reader.skipWhitespace();
/* 292 */       int i = this.reader.getCursor();
/* 293 */       String string = this.reader.readString();
/* 294 */       EntitySelectorOptions.SelectorHandler selectorHandler = EntitySelectorOptions.getHandler(this, string, i);
/* 295 */       this.reader.skipWhitespace();
/* 296 */       if (!this.reader.canRead() || this.reader.peek() != '=') {
/* 297 */         this.reader.setCursor(i);
/* 298 */         throw VALUELESS_EXCEPTION.createWithContext(this.reader, string);
/*     */       } 
/*     */       
/* 301 */       this.reader.skip();
/* 302 */       this.reader.skipWhitespace();
/* 303 */       this.suggestionProvider = DEFAULT_SUGGESTION_PROVIDER;
/* 304 */       selectorHandler.handle(this);
/* 305 */       this.reader.skipWhitespace();
/* 306 */       this.suggestionProvider = this::suggestEndNext;
/* 307 */       if (this.reader.canRead()) {
/* 308 */         if (this.reader.peek() == ',') {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 315 */           this.reader.skip();
/* 316 */           this.suggestionProvider = this::suggestOption; continue;
/*     */         }  if (this.reader.peek() == ']')
/*     */           break;  throw UNTERMINATED_EXCEPTION.createWithContext(this.reader);
/*     */       } 
/* 320 */     }  if (this.reader.canRead()) {
/* 321 */       this.reader.skip();
/* 322 */       this.suggestionProvider = DEFAULT_SUGGESTION_PROVIDER;
/*     */     } else {
/* 324 */       throw UNTERMINATED_EXCEPTION.createWithContext(this.reader);
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean readNegationCharacter() {
/* 329 */     this.reader.skipWhitespace();
/* 330 */     if (this.reader.canRead() && this.reader.peek() == '!') {
/* 331 */       this.reader.skip();
/* 332 */       this.reader.skipWhitespace();
/* 333 */       return true;
/*     */     } 
/* 335 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean readTagCharacter() {
/* 340 */     this.reader.skipWhitespace();
/* 341 */     if (this.reader.canRead() && this.reader.peek() == '#') {
/* 342 */       this.reader.skip();
/* 343 */       this.reader.skipWhitespace();
/* 344 */       return true;
/*     */     } 
/* 346 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public StringReader getReader() {
/* 351 */     return this.reader;
/*     */   }
/*     */   
/*     */   public void addPredicate(Predicate<Entity> predicate) {
/* 355 */     this.predicates.add(predicate);
/*     */   }
/*     */   
/*     */   public void setLocalWorldOnly() {
/* 359 */     this.localWorldOnly = true;
/*     */   }
/*     */   
/*     */   public NumberRange.DoubleRange getDistance() {
/* 363 */     return this.distance;
/*     */   }
/*     */   
/*     */   public void setDistance(NumberRange.DoubleRange distance) {
/* 367 */     this.distance = distance;
/*     */   }
/*     */   
/*     */   public NumberRange.IntRange getLevelRange() {
/* 371 */     return this.levelRange;
/*     */   }
/*     */   
/*     */   public void setLevelRange(NumberRange.IntRange levelRange) {
/* 375 */     this.levelRange = levelRange;
/*     */   }
/*     */   
/*     */   public FloatRangeArgument getPitchRange() {
/* 379 */     return this.pitchRange;
/*     */   }
/*     */   
/*     */   public void setPitchRange(FloatRangeArgument pitchRange) {
/* 383 */     this.pitchRange = pitchRange;
/*     */   }
/*     */   
/*     */   public FloatRangeArgument getYawRange() {
/* 387 */     return this.yawRange;
/*     */   }
/*     */   
/*     */   public void setYawRange(FloatRangeArgument yawRange) {
/* 391 */     this.yawRange = yawRange;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Double getX() {
/* 396 */     return this.x;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Double getY() {
/* 401 */     return this.y;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Double getZ() {
/* 406 */     return this.z;
/*     */   }
/*     */   
/*     */   public void setX(double x) {
/* 410 */     this.x = Double.valueOf(x);
/*     */   }
/*     */   
/*     */   public void setY(double y) {
/* 414 */     this.y = Double.valueOf(y);
/*     */   }
/*     */   
/*     */   public void setZ(double z) {
/* 418 */     this.z = Double.valueOf(z);
/*     */   }
/*     */   
/*     */   public void setDx(double dx) {
/* 422 */     this.dx = Double.valueOf(dx);
/*     */   }
/*     */   
/*     */   public void setDy(double dy) {
/* 426 */     this.dy = Double.valueOf(dy);
/*     */   }
/*     */   
/*     */   public void setDz(double dz) {
/* 430 */     this.dz = Double.valueOf(dz);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Double getDx() {
/* 435 */     return this.dx;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Double getDy() {
/* 440 */     return this.dy;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public Double getDz() {
/* 445 */     return this.dz;
/*     */   }
/*     */   
/*     */   public void setLimit(int limit) {
/* 449 */     this.limit = limit;
/*     */   }
/*     */   
/*     */   public void setIncludesNonPlayers(boolean includesNonPlayers) {
/* 453 */     this.includesNonPlayers = includesNonPlayers;
/*     */   }
/*     */   
/*     */   public BiConsumer<Vec3d, List<? extends Entity>> getSorter() {
/* 457 */     return this.sorter;
/*     */   }
/*     */   
/*     */   public void setSorter(BiConsumer<Vec3d, List<? extends Entity>> sorter) {
/* 461 */     this.sorter = sorter;
/*     */   }
/*     */   
/*     */   public EntitySelector read() throws CommandSyntaxException {
/* 465 */     this.startCursor = this.reader.getCursor();
/* 466 */     this.suggestionProvider = this::suggestSelector;
/* 467 */     if (this.reader.canRead() && this.reader.peek() == '@') {
/* 468 */       if (!this.atAllowed) {
/* 469 */         throw NOT_ALLOWED_EXCEPTION.createWithContext(this.reader);
/*     */       }
/*     */       
/* 472 */       this.reader.skip();
/* 473 */       readAtVariable();
/*     */     } else {
/* 475 */       readRegular();
/*     */     } 
/*     */     
/* 478 */     buildPredicate();
/* 479 */     return build();
/*     */   }
/*     */   
/*     */   private static void suggestSelector(SuggestionsBuilder builder) {
/* 483 */     builder.suggest("@p", (Message)Text.translatable("argument.entity.selector.nearestPlayer"));
/* 484 */     builder.suggest("@a", (Message)Text.translatable("argument.entity.selector.allPlayers"));
/* 485 */     builder.suggest("@r", (Message)Text.translatable("argument.entity.selector.randomPlayer"));
/* 486 */     builder.suggest("@s", (Message)Text.translatable("argument.entity.selector.self"));
/* 487 */     builder.suggest("@e", (Message)Text.translatable("argument.entity.selector.allEntities"));
/* 488 */     builder.suggest("@n", (Message)Text.translatable("argument.entity.selector.nearestEntity"));
/*     */   }
/*     */   
/*     */   private CompletableFuture<Suggestions> suggestSelector(SuggestionsBuilder builder, Consumer<SuggestionsBuilder> consumer) {
/* 492 */     consumer.accept(builder);
/* 493 */     if (this.atAllowed) {
/* 494 */       suggestSelector(builder);
/*     */     }
/*     */     
/* 497 */     return builder.buildFuture();
/*     */   }
/*     */   
/*     */   private CompletableFuture<Suggestions> suggestNormal(SuggestionsBuilder builder, Consumer<SuggestionsBuilder> consumer) {
/* 501 */     SuggestionsBuilder suggestionsBuilder = builder.createOffset(this.startCursor);
/* 502 */     consumer.accept(suggestionsBuilder);
/* 503 */     return builder.add(suggestionsBuilder).buildFuture();
/*     */   }
/*     */   
/*     */   private CompletableFuture<Suggestions> suggestSelectorRest(SuggestionsBuilder builder, Consumer<SuggestionsBuilder> consumer) {
/* 507 */     SuggestionsBuilder suggestionsBuilder = builder.createOffset(builder.getStart() - 1);
/* 508 */     suggestSelector(suggestionsBuilder);
/* 509 */     builder.add(suggestionsBuilder);
/* 510 */     return builder.buildFuture();
/*     */   }
/*     */   
/*     */   private CompletableFuture<Suggestions> suggestOpen(SuggestionsBuilder builder, Consumer<SuggestionsBuilder> consumer) {
/* 514 */     builder.suggest(String.valueOf('['));
/* 515 */     return builder.buildFuture();
/*     */   }
/*     */   
/*     */   private CompletableFuture<Suggestions> suggestOptionOrEnd(SuggestionsBuilder builder, Consumer<SuggestionsBuilder> consumer) {
/* 519 */     builder.suggest(String.valueOf(']'));
/* 520 */     EntitySelectorOptions.suggestOptions(this, builder);
/* 521 */     return builder.buildFuture();
/*     */   }
/*     */   
/*     */   private CompletableFuture<Suggestions> suggestOption(SuggestionsBuilder builder, Consumer<SuggestionsBuilder> consumer) {
/* 525 */     EntitySelectorOptions.suggestOptions(this, builder);
/* 526 */     return builder.buildFuture();
/*     */   }
/*     */   
/*     */   private CompletableFuture<Suggestions> suggestEndNext(SuggestionsBuilder builder, Consumer<SuggestionsBuilder> consumer) {
/* 530 */     builder.suggest(String.valueOf(','));
/* 531 */     builder.suggest(String.valueOf(']'));
/* 532 */     return builder.buildFuture();
/*     */   }
/*     */   
/*     */   private CompletableFuture<Suggestions> suggestDefinerNext(SuggestionsBuilder builder, Consumer<SuggestionsBuilder> consumer) {
/* 536 */     builder.suggest(String.valueOf('='));
/* 537 */     return builder.buildFuture();
/*     */   }
/*     */   
/*     */   public boolean isSenderOnly() {
/* 541 */     return this.senderOnly;
/*     */   }
/*     */   
/*     */   public void setSuggestionProvider(BiFunction<SuggestionsBuilder, Consumer<SuggestionsBuilder>, CompletableFuture<Suggestions>> suggestionProvider) {
/* 545 */     this.suggestionProvider = suggestionProvider;
/*     */   }
/*     */   
/*     */   public CompletableFuture<Suggestions> listSuggestions(SuggestionsBuilder builder, Consumer<SuggestionsBuilder> consumer) {
/* 549 */     return this.suggestionProvider.apply(builder.createOffset(this.reader.getCursor()), consumer);
/*     */   }
/*     */   
/*     */   public boolean selectsName() {
/* 553 */     return this.selectsName;
/*     */   }
/*     */   
/*     */   public void setSelectsName(boolean selectsName) {
/* 557 */     this.selectsName = selectsName;
/*     */   }
/*     */   
/*     */   public boolean excludesName() {
/* 561 */     return this.excludesName;
/*     */   }
/*     */   
/*     */   public void setExcludesName(boolean excludesName) {
/* 565 */     this.excludesName = excludesName;
/*     */   }
/*     */   
/*     */   public boolean hasLimit() {
/* 569 */     return this.hasLimit;
/*     */   }
/*     */   
/*     */   public void setHasLimit(boolean hasLimit) {
/* 573 */     this.hasLimit = hasLimit;
/*     */   }
/*     */   
/*     */   public boolean hasSorter() {
/* 577 */     return this.hasSorter;
/*     */   }
/*     */   
/*     */   public void setHasSorter(boolean hasSorter) {
/* 581 */     this.hasSorter = hasSorter;
/*     */   }
/*     */   
/*     */   public boolean selectsGameMode() {
/* 585 */     return this.selectsGameMode;
/*     */   }
/*     */   
/*     */   public void setSelectsGameMode(boolean selectsGameMode) {
/* 589 */     this.selectsGameMode = selectsGameMode;
/*     */   }
/*     */   
/*     */   public boolean excludesGameMode() {
/* 593 */     return this.excludesGameMode;
/*     */   }
/*     */   
/*     */   public void setExcludesGameMode(boolean excludesGameMode) {
/* 597 */     this.excludesGameMode = excludesGameMode;
/*     */   }
/*     */   
/*     */   public boolean selectsTeam() {
/* 601 */     return this.selectsTeam;
/*     */   }
/*     */   
/*     */   public void setSelectsTeam(boolean selectsTeam) {
/* 605 */     this.selectsTeam = selectsTeam;
/*     */   }
/*     */   
/*     */   public boolean excludesTeam() {
/* 609 */     return this.excludesTeam;
/*     */   }
/*     */   
/*     */   public void setExcludesTeam(boolean excludesTeam) {
/* 613 */     this.excludesTeam = excludesTeam;
/*     */   }
/*     */   
/*     */   public void setEntityType(EntityType<?> entityType) {
/* 617 */     this.entityType = entityType;
/*     */   }
/*     */   
/*     */   public void setExcludesEntityType() {
/* 621 */     this.excludesEntityType = true;
/*     */   }
/*     */   
/*     */   public boolean selectsEntityType() {
/* 625 */     return (this.entityType != null);
/*     */   }
/*     */   
/*     */   public boolean excludesEntityType() {
/* 629 */     return this.excludesEntityType;
/*     */   }
/*     */   
/*     */   public boolean selectsScores() {
/* 633 */     return this.selectsScores;
/*     */   }
/*     */   
/*     */   public void setSelectsScores(boolean selectsScores) {
/* 637 */     this.selectsScores = selectsScores;
/*     */   }
/*     */   
/*     */   public boolean selectsAdvancements() {
/* 641 */     return this.selectsAdvancements;
/*     */   }
/*     */   
/*     */   public void setSelectsAdvancements(boolean selectsAdvancements) {
/* 645 */     this.selectsAdvancements = selectsAdvancements;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\EntitySelectorReader.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */