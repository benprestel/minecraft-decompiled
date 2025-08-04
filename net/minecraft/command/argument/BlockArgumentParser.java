/*     */ package net.minecraft.command.argument;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.brigadier.ImmutableStringReader;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
/*     */ import com.mojang.brigadier.exceptions.Dynamic3CommandExceptionType;
/*     */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import com.mojang.brigadier.suggestion.Suggestions;
/*     */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.Block;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.command.CommandSource;
/*     */ import net.minecraft.nbt.NbtCompound;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Identifier;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class BlockArgumentParser {
/*     */   public static final DynamicCommandExceptionType INVALID_BLOCK_ID_EXCEPTION;
/*     */   public static final Dynamic2CommandExceptionType UNKNOWN_PROPERTY_EXCEPTION;
/*     */   public static final Dynamic2CommandExceptionType DUPLICATE_PROPERTY_EXCEPTION;
/*     */   public static final Dynamic3CommandExceptionType INVALID_PROPERTY_EXCEPTION;
/*  39 */   public static final SimpleCommandExceptionType DISALLOWED_TAG_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("argument.block.tag.disallowed")); public static final Dynamic2CommandExceptionType EMPTY_PROPERTY_EXCEPTION; static { INVALID_BLOCK_ID_EXCEPTION = new DynamicCommandExceptionType(block -> Text.stringifiedTranslatable("argument.block.id.invalid", new Object[] { block }));
/*     */ 
/*     */     
/*  42 */     UNKNOWN_PROPERTY_EXCEPTION = new Dynamic2CommandExceptionType((block, property) -> Text.stringifiedTranslatable("argument.block.property.unknown", new Object[] { block, property }));
/*     */ 
/*     */     
/*  45 */     DUPLICATE_PROPERTY_EXCEPTION = new Dynamic2CommandExceptionType((block, property) -> Text.stringifiedTranslatable("argument.block.property.duplicate", new Object[] { property, block }));
/*     */ 
/*     */     
/*  48 */     INVALID_PROPERTY_EXCEPTION = new Dynamic3CommandExceptionType((block, property, value) -> Text.stringifiedTranslatable("argument.block.property.invalid", new Object[] { block, value, property }));
/*     */ 
/*     */     
/*  51 */     EMPTY_PROPERTY_EXCEPTION = new Dynamic2CommandExceptionType((block, property) -> Text.stringifiedTranslatable("argument.block.property.novalue", new Object[] { block, property })); } public static final SimpleCommandExceptionType UNCLOSED_PROPERTIES_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("argument.block.property.unclosed")); public static final DynamicCommandExceptionType UNKNOWN_BLOCK_TAG_EXCEPTION; private static final char PROPERTIES_OPENING = '[';
/*     */   private static final char NBT_OPENING = '{';
/*     */   private static final char PROPERTIES_CLOSING = ']';
/*     */   private static final char PROPERTY_DEFINER = '=';
/*     */   private static final char PROPERTY_SEPARATOR = ',';
/*     */   private static final char TAG_PREFIX = '#';
/*  57 */   private static final Function<SuggestionsBuilder, CompletableFuture<Suggestions>> SUGGEST_DEFAULT = SuggestionsBuilder::buildFuture; private final RegistryWrapper<Block> registryWrapper; static { UNKNOWN_BLOCK_TAG_EXCEPTION = new DynamicCommandExceptionType(tag -> Text.stringifiedTranslatable("arguments.block.tag.unknown", new Object[] { tag })); }
/*     */ 
/*     */ 
/*     */   
/*     */   private final StringReader reader;
/*     */   
/*     */   private final boolean allowTag;
/*     */   
/*     */   private final boolean allowSnbt;
/*     */   
/*     */   private final Map<Property<?>, Comparable<?>> blockProperties;
/*     */   
/*     */   private final Map<String, String> tagProperties;
/*     */   
/*     */   private Identifier blockId;
/*     */   
/*     */   @Nullable
/*     */   private StateManager<Block, BlockState> stateFactory;
/*     */   @Nullable
/*     */   private BlockState blockState;
/*     */   @Nullable
/*     */   private NbtCompound data;
/*     */   @Nullable
/*     */   private RegistryEntryList<Block> tagId;
/*     */   private Function<SuggestionsBuilder, CompletableFuture<Suggestions>> suggestions;
/*     */   
/*     */   private BlockArgumentParser(RegistryWrapper<Block> registryWrapper, StringReader reader, boolean allowTag, boolean allowSnbt) {
/*  84 */     this.blockProperties = Maps.newHashMap(); this.tagProperties = Maps.newHashMap(); this.blockId = Identifier.ofVanilla(""); this.suggestions = SUGGEST_DEFAULT; this.registryWrapper = registryWrapper;
/*  85 */     this.reader = reader;
/*  86 */     this.allowTag = allowTag;
/*  87 */     this.allowSnbt = allowSnbt;
/*     */   }
/*     */   
/*     */   public static BlockResult block(RegistryWrapper<Block> registryWrapper, String string, boolean allowSnbt) throws CommandSyntaxException {
/*  91 */     return block(registryWrapper, new StringReader(string), allowSnbt);
/*     */   }
/*     */   
/*     */   public static BlockResult block(RegistryWrapper<Block> registryWrapper, StringReader reader, boolean allowSnbt) throws CommandSyntaxException {
/*  95 */     int i = reader.getCursor();
/*     */     
/*     */     try {
/*  98 */       BlockArgumentParser blockArgumentParser = new BlockArgumentParser(registryWrapper, reader, false, allowSnbt);
/*  99 */       blockArgumentParser.parse();
/* 100 */       return new BlockResult(blockArgumentParser.blockState, blockArgumentParser.blockProperties, blockArgumentParser.data);
/* 101 */     } catch (CommandSyntaxException commandSyntaxException) {
/* 102 */       reader.setCursor(i);
/* 103 */       throw commandSyntaxException;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Either<BlockResult, TagResult> blockOrTag(RegistryWrapper<Block> registryWrapper, String string, boolean allowSnbt) throws CommandSyntaxException {
/* 110 */     return blockOrTag(registryWrapper, new StringReader(string), allowSnbt);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Either<BlockResult, TagResult> blockOrTag(RegistryWrapper<Block> registryWrapper, StringReader reader, boolean allowSnbt) throws CommandSyntaxException {
/* 116 */     int i = reader.getCursor();
/*     */     
/*     */     try {
/* 119 */       BlockArgumentParser blockArgumentParser = new BlockArgumentParser(registryWrapper, reader, true, allowSnbt);
/* 120 */       blockArgumentParser.parse();
/* 121 */       if (blockArgumentParser.tagId != null)
/* 122 */         return Either.right(new TagResult(blockArgumentParser.tagId, blockArgumentParser.tagProperties, blockArgumentParser.data)); 
/* 123 */       return Either.left(new BlockResult(blockArgumentParser.blockState, blockArgumentParser.blockProperties, blockArgumentParser.data));
/* 124 */     } catch (CommandSyntaxException commandSyntaxException) {
/* 125 */       reader.setCursor(i);
/* 126 */       throw commandSyntaxException;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static CompletableFuture<Suggestions> getSuggestions(RegistryWrapper<Block> registryWrapper, SuggestionsBuilder builder, boolean allowTag, boolean allowSnbt) {
/* 133 */     StringReader stringReader = new StringReader(builder.getInput());
/* 134 */     stringReader.setCursor(builder.getStart());
/* 135 */     BlockArgumentParser blockArgumentParser = new BlockArgumentParser(registryWrapper, stringReader, allowTag, allowSnbt);
/*     */     
/*     */     try {
/* 138 */       blockArgumentParser.parse();
/* 139 */     } catch (CommandSyntaxException commandSyntaxException) {}
/*     */ 
/*     */     
/* 142 */     return blockArgumentParser.suggestions.apply(builder.createOffset(stringReader.getCursor()));
/*     */   }
/*     */   
/*     */   private void parse() throws CommandSyntaxException {
/* 146 */     if (this.allowTag) {
/* 147 */       this.suggestions = this::suggestBlockOrTagId;
/*     */     } else {
/* 149 */       this.suggestions = this::suggestBlockId;
/*     */     } 
/*     */     
/* 152 */     if (this.reader.canRead() && this.reader.peek() == '#') {
/* 153 */       parseTagId();
/* 154 */       this.suggestions = this::suggestSnbtOrTagProperties;
/* 155 */       if (this.reader.canRead() && this.reader.peek() == '[') {
/* 156 */         parseTagProperties();
/* 157 */         this.suggestions = this::suggestSnbt;
/*     */       } 
/*     */     } else {
/* 160 */       parseBlockId();
/* 161 */       this.suggestions = this::suggestSnbtOrBlockProperties;
/* 162 */       if (this.reader.canRead() && this.reader.peek() == '[') {
/* 163 */         parseBlockProperties();
/* 164 */         this.suggestions = this::suggestSnbt;
/*     */       } 
/*     */     } 
/*     */     
/* 168 */     if (this.allowSnbt && this.reader.canRead() && this.reader.peek() == '{') {
/* 169 */       this.suggestions = SUGGEST_DEFAULT;
/* 170 */       parseSnbt();
/*     */     } 
/*     */   }
/*     */   
/*     */   private CompletableFuture<Suggestions> suggestBlockPropertiesOrEnd(SuggestionsBuilder builder) {
/* 175 */     if (builder.getRemaining().isEmpty()) {
/* 176 */       builder.suggest(String.valueOf(']'));
/*     */     }
/*     */     
/* 179 */     return suggestBlockProperties(builder);
/*     */   }
/*     */   
/*     */   private CompletableFuture<Suggestions> suggestTagPropertiesOrEnd(SuggestionsBuilder builder) {
/* 183 */     if (builder.getRemaining().isEmpty()) {
/* 184 */       builder.suggest(String.valueOf(']'));
/*     */     }
/*     */     
/* 187 */     return suggestTagProperties(builder);
/*     */   }
/*     */   
/*     */   private CompletableFuture<Suggestions> suggestBlockProperties(SuggestionsBuilder builder) {
/* 191 */     String string = builder.getRemaining().toLowerCase(Locale.ROOT);
/*     */     
/* 193 */     for (Property<?> property : (Iterable<Property<?>>)this.blockState.getProperties()) {
/* 194 */       if (!this.blockProperties.containsKey(property) && property.getName().startsWith(string)) {
/* 195 */         builder.suggest(property.getName() + "=");
/*     */       }
/*     */     } 
/*     */     
/* 199 */     return builder.buildFuture();
/*     */   }
/*     */   
/*     */   private CompletableFuture<Suggestions> suggestTagProperties(SuggestionsBuilder builder) {
/* 203 */     String string = builder.getRemaining().toLowerCase(Locale.ROOT);
/* 204 */     if (this.tagId != null) {
/* 205 */       for (RegistryEntry<Block> registryEntry : this.tagId) {
/* 206 */         for (Property<?> property : (Iterable<Property<?>>)((Block)registryEntry.value()).getStateManager().getProperties()) {
/* 207 */           if (!this.tagProperties.containsKey(property.getName()) && property.getName().startsWith(string)) {
/* 208 */             builder.suggest(property.getName() + "=");
/*     */           }
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/* 214 */     return builder.buildFuture();
/*     */   }
/*     */   
/*     */   private CompletableFuture<Suggestions> suggestSnbt(SuggestionsBuilder builder) {
/* 218 */     if (builder.getRemaining().isEmpty() && hasBlockEntity()) {
/* 219 */       builder.suggest(String.valueOf('{'));
/*     */     }
/*     */     
/* 222 */     return builder.buildFuture();
/*     */   }
/*     */   
/*     */   private boolean hasBlockEntity() {
/* 226 */     if (this.blockState != null) {
/* 227 */       return this.blockState.hasBlockEntity();
/*     */     }
/* 229 */     if (this.tagId != null) {
/* 230 */       for (RegistryEntry<Block> registryEntry : this.tagId) {
/* 231 */         if (((Block)registryEntry.value()).getDefaultState().hasBlockEntity()) {
/* 232 */           return true;
/*     */         }
/*     */       } 
/*     */     }
/*     */     
/* 237 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private CompletableFuture<Suggestions> suggestEqualsCharacter(SuggestionsBuilder builder) {
/* 242 */     if (builder.getRemaining().isEmpty()) {
/* 243 */       builder.suggest(String.valueOf('='));
/*     */     }
/*     */     
/* 246 */     return builder.buildFuture();
/*     */   }
/*     */   
/*     */   private CompletableFuture<Suggestions> suggestCommaOrEnd(SuggestionsBuilder builder) {
/* 250 */     if (builder.getRemaining().isEmpty()) {
/* 251 */       builder.suggest(String.valueOf(']'));
/*     */     }
/*     */     
/* 254 */     if (builder.getRemaining().isEmpty() && this.blockProperties.size() < this.blockState.getProperties().size()) {
/* 255 */       builder.suggest(String.valueOf(','));
/*     */     }
/*     */     
/* 258 */     return builder.buildFuture();
/*     */   }
/*     */   
/*     */   private static <T extends Comparable<T>> SuggestionsBuilder suggestPropertyValues(SuggestionsBuilder builder, Property<T> property) {
/* 262 */     for (Comparable comparable : property.getValues()) {
/* 263 */       if (comparable instanceof Integer) { Integer integer = (Integer)comparable;
/* 264 */         builder.suggest(integer.intValue()); continue; }
/*     */       
/* 266 */       builder.suggest(property.name(comparable));
/*     */     } 
/*     */ 
/*     */     
/* 270 */     return builder;
/*     */   }
/*     */   
/*     */   private CompletableFuture<Suggestions> suggestTagPropertyValues(SuggestionsBuilder builder, String name) {
/* 274 */     boolean bl = false;
/* 275 */     if (this.tagId != null) {
/* 276 */       for (RegistryEntry<Block> registryEntry : this.tagId) {
/* 277 */         Block block = (Block)registryEntry.value();
/* 278 */         Property<?> property = block.getStateManager().getProperty(name);
/* 279 */         if (property != null) {
/* 280 */           suggestPropertyValues(builder, property);
/*     */         }
/*     */         
/* 283 */         if (!bl) {
/* 284 */           for (Property<?> property2 : (Iterable<Property<?>>)block.getStateManager().getProperties()) {
/* 285 */             if (!this.tagProperties.containsKey(property2.getName())) {
/* 286 */               bl = true;
/*     */             }
/*     */           } 
/*     */         }
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 294 */     if (bl) {
/* 295 */       builder.suggest(String.valueOf(','));
/*     */     }
/*     */     
/* 298 */     builder.suggest(String.valueOf(']'));
/* 299 */     return builder.buildFuture();
/*     */   }
/*     */   
/*     */   private CompletableFuture<Suggestions> suggestSnbtOrTagProperties(SuggestionsBuilder builder) {
/* 303 */     if (builder.getRemaining().isEmpty() && this.tagId != null) {
/* 304 */       int i; boolean bl = false;
/* 305 */       boolean bl2 = false;
/*     */       
/* 307 */       for (RegistryEntry<Block> registryEntry : this.tagId) {
/* 308 */         Block block = (Block)registryEntry.value();
/* 309 */         i = bl | (!block.getStateManager().getProperties().isEmpty() ? 1 : 0);
/* 310 */         bl2 |= block.getDefaultState().hasBlockEntity();
/* 311 */         if (i != 0 && bl2) {
/*     */           break;
/*     */         }
/*     */       } 
/*     */       
/* 316 */       if (i != 0) {
/* 317 */         builder.suggest(String.valueOf('['));
/*     */       }
/*     */       
/* 320 */       if (bl2) {
/* 321 */         builder.suggest(String.valueOf('{'));
/*     */       }
/*     */     } 
/*     */     
/* 325 */     return builder.buildFuture();
/*     */   }
/*     */   
/*     */   private CompletableFuture<Suggestions> suggestSnbtOrBlockProperties(SuggestionsBuilder builder) {
/* 329 */     if (builder.getRemaining().isEmpty()) {
/* 330 */       if (!this.stateFactory.getProperties().isEmpty()) {
/* 331 */         builder.suggest(String.valueOf('['));
/*     */       }
/*     */       
/* 334 */       if (this.blockState.hasBlockEntity()) {
/* 335 */         builder.suggest(String.valueOf('{'));
/*     */       }
/*     */     } 
/*     */     
/* 339 */     return builder.buildFuture();
/*     */   }
/*     */   
/*     */   private CompletableFuture<Suggestions> suggestIdentifiers(SuggestionsBuilder builder) {
/* 343 */     return CommandSource.suggestIdentifiers(this.registryWrapper.streamTagKeys().map(TagKey::id), builder, String.valueOf('#'));
/*     */   }
/*     */   
/*     */   private CompletableFuture<Suggestions> suggestBlockId(SuggestionsBuilder builder) {
/* 347 */     return CommandSource.suggestIdentifiers(this.registryWrapper.streamKeys().map(RegistryKey::getValue), builder);
/*     */   }
/*     */   
/*     */   private CompletableFuture<Suggestions> suggestBlockOrTagId(SuggestionsBuilder builder) {
/* 351 */     suggestIdentifiers(builder);
/* 352 */     suggestBlockId(builder);
/* 353 */     return builder.buildFuture();
/*     */   }
/*     */   
/*     */   private void parseBlockId() throws CommandSyntaxException {
/* 357 */     int i = this.reader.getCursor();
/* 358 */     this.blockId = Identifier.fromCommandInput(this.reader);
/*     */ 
/*     */ 
/*     */     
/* 362 */     Block block = (Block)((RegistryEntry.Reference)this.registryWrapper.getOptional(RegistryKey.of(RegistryKeys.BLOCK, this.blockId)).orElseThrow(() -> { this.reader.setCursor(i); return INVALID_BLOCK_ID_EXCEPTION.createWithContext((ImmutableStringReader)this.reader, this.blockId.toString()); })).value();
/* 363 */     this.stateFactory = block.getStateManager();
/* 364 */     this.blockState = block.getDefaultState();
/*     */   }
/*     */   
/*     */   private void parseTagId() throws CommandSyntaxException {
/* 368 */     if (!this.allowTag) {
/* 369 */       throw DISALLOWED_TAG_EXCEPTION.createWithContext(this.reader);
/*     */     }
/* 371 */     int i = this.reader.getCursor();
/* 372 */     this.reader.expect('#');
/* 373 */     this.suggestions = this::suggestIdentifiers;
/* 374 */     Identifier identifier = Identifier.fromCommandInput(this.reader);
/* 375 */     this.tagId = (RegistryEntryList<Block>)this.registryWrapper.getOptional(TagKey.of(RegistryKeys.BLOCK, identifier)).orElseThrow(() -> {
/*     */           this.reader.setCursor(i);
/*     */           return UNKNOWN_BLOCK_TAG_EXCEPTION.createWithContext((ImmutableStringReader)this.reader, identifier.toString());
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   private void parseBlockProperties() throws CommandSyntaxException {
/* 383 */     this.reader.skip();
/* 384 */     this.suggestions = this::suggestBlockPropertiesOrEnd;
/* 385 */     this.reader.skipWhitespace();
/*     */     
/* 387 */     while (this.reader.canRead() && this.reader.peek() != ']') {
/* 388 */       this.reader.skipWhitespace();
/* 389 */       int i = this.reader.getCursor();
/* 390 */       String string = this.reader.readString();
/* 391 */       Property<?> property = this.stateFactory.getProperty(string);
/* 392 */       if (property == null) {
/* 393 */         this.reader.setCursor(i);
/* 394 */         throw UNKNOWN_PROPERTY_EXCEPTION.createWithContext(this.reader, this.blockId.toString(), string);
/*     */       } 
/*     */       
/* 397 */       if (this.blockProperties.containsKey(property)) {
/* 398 */         this.reader.setCursor(i);
/* 399 */         throw DUPLICATE_PROPERTY_EXCEPTION.createWithContext(this.reader, this.blockId.toString(), string);
/*     */       } 
/*     */       
/* 402 */       this.reader.skipWhitespace();
/* 403 */       this.suggestions = this::suggestEqualsCharacter;
/* 404 */       if (!this.reader.canRead() || this.reader.peek() != '=') {
/* 405 */         throw EMPTY_PROPERTY_EXCEPTION.createWithContext(this.reader, this.blockId.toString(), string);
/*     */       }
/*     */       
/* 408 */       this.reader.skip();
/* 409 */       this.reader.skipWhitespace();
/* 410 */       this.suggestions = (builder -> suggestPropertyValues(builder, property).buildFuture());
/* 411 */       int j = this.reader.getCursor();
/* 412 */       parsePropertyValue(property, this.reader.readString(), j);
/* 413 */       this.suggestions = this::suggestCommaOrEnd;
/* 414 */       this.reader.skipWhitespace();
/* 415 */       if (this.reader.canRead()) {
/* 416 */         if (this.reader.peek() == ',') {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 423 */           this.reader.skip();
/* 424 */           this.suggestions = this::suggestBlockProperties; continue;
/*     */         }  if (this.reader.peek() == ']')
/*     */           break;  throw UNCLOSED_PROPERTIES_EXCEPTION.createWithContext(this.reader);
/*     */       } 
/* 428 */     }  if (this.reader.canRead()) {
/* 429 */       this.reader.skip();
/*     */     } else {
/* 431 */       throw UNCLOSED_PROPERTIES_EXCEPTION.createWithContext(this.reader);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void parseTagProperties() throws CommandSyntaxException {
/* 436 */     this.reader.skip();
/* 437 */     this.suggestions = this::suggestTagPropertiesOrEnd;
/* 438 */     int i = -1;
/* 439 */     this.reader.skipWhitespace();
/*     */     
/* 441 */     while (this.reader.canRead() && this.reader.peek() != ']') {
/* 442 */       this.reader.skipWhitespace();
/* 443 */       int j = this.reader.getCursor();
/* 444 */       String string = this.reader.readString();
/* 445 */       if (this.tagProperties.containsKey(string)) {
/* 446 */         this.reader.setCursor(j);
/* 447 */         throw DUPLICATE_PROPERTY_EXCEPTION.createWithContext(this.reader, this.blockId.toString(), string);
/*     */       } 
/*     */       
/* 450 */       this.reader.skipWhitespace();
/* 451 */       if (!this.reader.canRead() || this.reader.peek() != '=') {
/* 452 */         this.reader.setCursor(j);
/* 453 */         throw EMPTY_PROPERTY_EXCEPTION.createWithContext(this.reader, this.blockId.toString(), string);
/*     */       } 
/*     */       
/* 456 */       this.reader.skip();
/* 457 */       this.reader.skipWhitespace();
/* 458 */       this.suggestions = (builder -> suggestTagPropertyValues(builder, string));
/* 459 */       i = this.reader.getCursor();
/* 460 */       String string2 = this.reader.readString();
/* 461 */       this.tagProperties.put(string, string2);
/* 462 */       this.reader.skipWhitespace();
/* 463 */       if (this.reader.canRead()) {
/* 464 */         i = -1;
/* 465 */         if (this.reader.peek() == ',') {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 472 */           this.reader.skip();
/* 473 */           this.suggestions = this::suggestTagProperties; continue;
/*     */         }  if (this.reader.peek() == ']')
/*     */           break;  throw UNCLOSED_PROPERTIES_EXCEPTION.createWithContext(this.reader);
/*     */       } 
/* 477 */     }  if (this.reader.canRead()) {
/* 478 */       this.reader.skip();
/*     */     } else {
/* 480 */       if (i >= 0) {
/* 481 */         this.reader.setCursor(i);
/*     */       }
/*     */       
/* 484 */       throw UNCLOSED_PROPERTIES_EXCEPTION.createWithContext(this.reader);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void parseSnbt() throws CommandSyntaxException {
/* 489 */     this.data = StringNbtReader.readCompoundAsArgument(this.reader);
/*     */   }
/*     */   
/*     */   private <T extends Comparable<T>> void parsePropertyValue(Property<T> property, String value, int cursor) throws CommandSyntaxException {
/* 493 */     Optional<T> optional = property.parse(value);
/* 494 */     if (optional.isPresent()) {
/* 495 */       this.blockState = (BlockState)this.blockState.with(property, (Comparable)optional.get());
/* 496 */       this.blockProperties.put(property, (Comparable)optional.get());
/*     */     } else {
/* 498 */       this.reader.setCursor(cursor);
/* 499 */       throw INVALID_PROPERTY_EXCEPTION.createWithContext(this.reader, this.blockId.toString(), property.getName(), value);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static String stringifyBlockState(BlockState state) {
/* 504 */     StringBuilder stringBuilder = new StringBuilder(state.getRegistryEntry().getKey().map(key -> key.getValue().toString()).orElse("air"));
/* 505 */     if (!state.getProperties().isEmpty()) {
/* 506 */       stringBuilder.append('[');
/* 507 */       boolean bl = false;
/*     */       
/* 509 */       for (Map.Entry<Property<?>, Comparable<?>> entry : (Iterable<Map.Entry<Property<?>, Comparable<?>>>)state.getEntries().entrySet()) {
/* 510 */         if (bl) {
/* 511 */           stringBuilder.append(',');
/*     */         }
/*     */         
/* 514 */         stringifyProperty(stringBuilder, (Property<Comparable>)entry.getKey(), entry.getValue());
/* 515 */         bl = true;
/*     */       } 
/*     */       
/* 518 */       stringBuilder.append(']');
/*     */     } 
/*     */     
/* 521 */     return stringBuilder.toString();
/*     */   }
/*     */   
/*     */   private static <T extends Comparable<T>> void stringifyProperty(StringBuilder builder, Property<T> property, Comparable<?> value) {
/* 525 */     builder.append(property.getName());
/* 526 */     builder.append('=');
/* 527 */     builder.append(property.name(value));
/*     */   }
/*     */   
/*     */   public static final class BlockResult extends Record {
/*     */     private final BlockState blockState;
/*     */     private final Map<Property<?>, Comparable<?>> properties;
/*     */     @Nullable
/*     */     private final NbtCompound nbt;
/*     */     
/*     */     public BlockResult(BlockState blockState, Map<Property<?>, Comparable<?>> map, @Nullable NbtCompound nbtCompound) {
/*     */       this.blockState = blockState;
/*     */       this.properties = map;
/*     */       this.nbt = nbtCompound;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/command/argument/BlockArgumentParser$BlockResult;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/BlockArgumentParser$BlockResult;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/command/argument/BlockArgumentParser$BlockResult;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/BlockArgumentParser$BlockResult;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/command/argument/BlockArgumentParser$BlockResult;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/command/argument/BlockArgumentParser$BlockResult;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public BlockState blockState() {
/*     */       return this.blockState;
/*     */     }
/*     */     
/*     */     public Map<Property<?>, Comparable<?>> properties() {
/*     */       return this.properties;
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     public NbtCompound nbt() {
/*     */       return this.nbt;
/*     */     }
/*     */   }
/*     */   
/*     */   public static final class TagResult extends Record {
/*     */     private final RegistryEntryList<Block> tag;
/*     */     private final Map<String, String> vagueProperties;
/*     */     @Nullable
/*     */     private final NbtCompound nbt;
/*     */     
/*     */     public TagResult(RegistryEntryList<Block> registryEntryList, Map<String, String> map, @Nullable NbtCompound nbtCompound) {
/*     */       this.tag = registryEntryList;
/*     */       this.vagueProperties = map;
/*     */       this.nbt = nbtCompound;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/command/argument/BlockArgumentParser$TagResult;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/BlockArgumentParser$TagResult;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/command/argument/BlockArgumentParser$TagResult;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/BlockArgumentParser$TagResult;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/command/argument/BlockArgumentParser$TagResult;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/command/argument/BlockArgumentParser$TagResult;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public RegistryEntryList<Block> tag() {
/*     */       return this.tag;
/*     */     }
/*     */     
/*     */     public Map<String, String> vagueProperties() {
/*     */       return this.vagueProperties;
/*     */     }
/*     */     
/*     */     @Nullable
/*     */     public NbtCompound nbt() {
/*     */       return this.nbt;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\BlockArgumentParser.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */