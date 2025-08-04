/*     */ package net.minecraft.command.argument;
/*     */ 
/*     */ import com.mojang.brigadier.ImmutableStringReader;
/*     */ import com.mojang.brigadier.Message;
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
/*     */ import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
/*     */ import com.mojang.brigadier.suggestion.Suggestions;
/*     */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import it.unimi.dsi.fastutil.objects.ReferenceArraySet;
/*     */ import java.util.Map;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.command.CommandSource;
/*     */ import net.minecraft.component.ComponentChanges;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.component.MergedComponentMap;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.StringNbtReader;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryOps;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.text.Text;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Unit;
/*     */ import org.apache.commons.lang3.mutable.MutableObject;
/*     */ 
/*     */ public class ItemStringReader {
/*     */   static final DynamicCommandExceptionType INVALID_ITEM_ID_EXCEPTION;
/*     */   static final DynamicCommandExceptionType UNKNOWN_COMPONENT_EXCEPTION;
/*     */   static final Dynamic2CommandExceptionType MALFORMED_COMPONENT_EXCEPTION;
/*     */   
/*  40 */   static { INVALID_ITEM_ID_EXCEPTION = new DynamicCommandExceptionType(id -> Text.stringifiedTranslatable("argument.item.id.invalid", new Object[] { id }));
/*     */ 
/*     */     
/*  43 */     UNKNOWN_COMPONENT_EXCEPTION = new DynamicCommandExceptionType(id -> Text.stringifiedTranslatable("arguments.item.component.unknown", new Object[] { id }));
/*     */ 
/*     */     
/*  46 */     MALFORMED_COMPONENT_EXCEPTION = new Dynamic2CommandExceptionType((type, error) -> Text.stringifiedTranslatable("arguments.item.component.malformed", new Object[] { type, error })); } static final SimpleCommandExceptionType COMPONENT_EXPECTED_EXCEPTION = new SimpleCommandExceptionType((Message)Text.translatable("arguments.item.component.expected")); static final DynamicCommandExceptionType REPEATED_COMPONENT_EXCEPTION; private static final DynamicCommandExceptionType MALFORMED_ITEM_EXCEPTION; public static final char OPEN_SQUARE_BRACKET = '['; public static final char CLOSED_SQUARE_BRACKET = ']'; public static final char COMMA = ',';
/*     */   public static final char EQUAL_SIGN = '=';
/*     */   public static final char EXCLAMATION_MARK = '!';
/*     */   
/*  50 */   static { REPEATED_COMPONENT_EXCEPTION = new DynamicCommandExceptionType(type -> Text.stringifiedTranslatable("arguments.item.component.repeated", new Object[] { type }));
/*     */ 
/*     */     
/*  53 */     MALFORMED_ITEM_EXCEPTION = new DynamicCommandExceptionType(error -> Text.stringifiedTranslatable("arguments.item.malformed", new Object[] { error })); } static final Function<SuggestionsBuilder, CompletableFuture<Suggestions>> SUGGEST_DEFAULT = SuggestionsBuilder::buildFuture;
/*     */ 
/*     */   
/*     */   final RegistryWrapper.Impl<Item> itemRegistry;
/*     */ 
/*     */   
/*     */   final RegistryOps<NbtElement> ops;
/*     */ 
/*     */   
/*     */   final StringNbtReader<NbtElement> snbtReader;
/*     */ 
/*     */   
/*     */   public ItemStringReader(RegistryWrapper.WrapperLookup registries) {
/*  66 */     this.itemRegistry = registries.getOrThrow(RegistryKeys.ITEM);
/*  67 */     this.ops = registries.getOps((DynamicOps)NbtOps.INSTANCE);
/*  68 */     this.snbtReader = StringNbtReader.fromOps((DynamicOps)this.ops);
/*     */   }
/*     */   
/*     */   public ItemResult consume(StringReader reader) throws CommandSyntaxException {
/*  72 */     MutableObject<RegistryEntry<Item>> mutableObject = new MutableObject();
/*  73 */     ComponentChanges.Builder builder = ComponentChanges.builder();
/*  74 */     consume(reader, new Callbacks(this, mutableObject, builder)
/*     */         {
/*     */           public void onItem(RegistryEntry<Item> item) {
/*  77 */             this.field_48956.setValue(item);
/*     */           }
/*     */ 
/*     */           
/*     */           public <T> void onComponentAdded(ComponentType<T> type, T value) {
/*  82 */             this.field_49571.add(type, value);
/*     */           }
/*     */ 
/*     */           
/*     */           public <T> void onComponentRemoved(ComponentType<T> type) {
/*  87 */             this.field_49571.remove(type);
/*     */           }
/*     */         });
/*  90 */     RegistryEntry<Item> registryEntry = Objects.<RegistryEntry<Item>>requireNonNull((RegistryEntry<Item>)mutableObject.getValue(), "Parser gave no item");
/*  91 */     ComponentChanges componentChanges = builder.build();
/*  92 */     validate(reader, registryEntry, componentChanges);
/*  93 */     return new ItemResult(registryEntry, componentChanges);
/*     */   }
/*     */   
/*     */   private static void validate(StringReader reader, RegistryEntry<Item> item, ComponentChanges components) throws CommandSyntaxException {
/*  97 */     MergedComponentMap mergedComponentMap = MergedComponentMap.create(((Item)item.value()).getComponents(), components);
/*  98 */     DataResult<Unit> dataResult = ItemStack.validateComponents((ComponentMap)mergedComponentMap);
/*  99 */     dataResult.getOrThrow(error -> MALFORMED_ITEM_EXCEPTION.createWithContext((ImmutableStringReader)stringReader, error));
/*     */   }
/*     */   
/*     */   public void consume(StringReader reader, Callbacks callbacks) throws CommandSyntaxException {
/* 103 */     int i = reader.getCursor();
/*     */     
/*     */     try {
/* 106 */       (new Reader(this, reader, callbacks)).read();
/* 107 */     } catch (CommandSyntaxException commandSyntaxException) {
/* 108 */       reader.setCursor(i);
/* 109 */       throw commandSyntaxException;
/*     */     } 
/*     */   }
/*     */   
/*     */   public CompletableFuture<Suggestions> getSuggestions(SuggestionsBuilder builder) {
/* 114 */     StringReader stringReader = new StringReader(builder.getInput());
/* 115 */     stringReader.setCursor(builder.getStart());
/* 116 */     SuggestionCallbacks suggestionCallbacks = new SuggestionCallbacks();
/* 117 */     Reader reader = new Reader(this, stringReader, suggestionCallbacks);
/*     */     
/*     */     try {
/* 120 */       reader.read();
/* 121 */     } catch (CommandSyntaxException commandSyntaxException) {}
/*     */ 
/*     */     
/* 124 */     return suggestionCallbacks.getSuggestions(builder, stringReader);
/*     */   } public static interface Callbacks {
/*     */     default void onItem(RegistryEntry<Item> item) {} default <T> void onComponentAdded(ComponentType<T> type, T value) {} default <T> void onComponentRemoved(ComponentType<T> type) {} default void setSuggestor(Function<SuggestionsBuilder, CompletableFuture<Suggestions>> suggestor) {} } public static final class ItemResult extends Record {
/*     */     private final RegistryEntry<Item> item; private final ComponentChanges components;
/*     */     public ItemResult(RegistryEntry<Item> registryEntry, ComponentChanges componentChanges) {
/*     */       this.item = registryEntry;
/*     */       this.components = componentChanges;
/*     */     }
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/command/argument/ItemStringReader$ItemResult;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/ItemStringReader$ItemResult;
/*     */     }
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/command/argument/ItemStringReader$ItemResult;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/command/argument/ItemStringReader$ItemResult;
/*     */     }
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/command/argument/ItemStringReader$ItemResult;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/command/argument/ItemStringReader$ItemResult;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     public RegistryEntry<Item> item() {
/*     */       return this.item;
/*     */     }
/*     */     public ComponentChanges components() {
/*     */       return this.components;
/*     */     } }
/*     */   private class Reader { private final StringReader reader;
/*     */     Reader(ItemStringReader itemStringReader, StringReader reader, ItemStringReader.Callbacks callbacks) {
/* 149 */       this.reader = reader;
/* 150 */       this.callbacks = callbacks;
/*     */     }
/*     */     private final ItemStringReader.Callbacks callbacks;
/*     */     public void read() throws CommandSyntaxException {
/* 154 */       this.callbacks.setSuggestor(this::suggestItems);
/* 155 */       readItem();
/* 156 */       this.callbacks.setSuggestor(this::suggestBracket);
/* 157 */       if (this.reader.canRead() && this.reader.peek() == '[') {
/* 158 */         this.callbacks.setSuggestor(ItemStringReader.SUGGEST_DEFAULT);
/* 159 */         readComponents();
/*     */       } 
/*     */     }
/*     */     
/*     */     private void readItem() throws CommandSyntaxException {
/* 164 */       int i = this.reader.getCursor();
/* 165 */       Identifier identifier = Identifier.fromCommandInput(this.reader);
/* 166 */       this.callbacks.onItem((RegistryEntry<Item>)this.field_48970.itemRegistry.getOptional(RegistryKey.of(RegistryKeys.ITEM, identifier)).orElseThrow(() -> {
/*     */               this.reader.setCursor(i);
/*     */               return ItemStringReader.INVALID_ITEM_ID_EXCEPTION.createWithContext((ImmutableStringReader)this.reader, identifier);
/*     */             }));
/*     */     }
/*     */     
/*     */     private void readComponents() throws CommandSyntaxException {
/* 173 */       this.reader.expect('[');
/* 174 */       this.callbacks.setSuggestor(this::suggestComponents);
/* 175 */       ReferenceArraySet<ComponentType<?>> referenceArraySet = new ReferenceArraySet();
/*     */       
/* 177 */       while (this.reader.canRead() && this.reader.peek() != ']') {
/* 178 */         this.reader.skipWhitespace();
/* 179 */         if (this.reader.canRead() && this.reader.peek() == '!') {
/* 180 */           this.reader.skip();
/* 181 */           this.callbacks.setSuggestor(this::suggestComponentsToRemove);
/* 182 */           ComponentType<?> componentType = readComponentType(this.reader);
/* 183 */           if (!referenceArraySet.add(componentType)) {
/* 184 */             throw ItemStringReader.REPEATED_COMPONENT_EXCEPTION.create(componentType);
/*     */           }
/*     */           
/* 187 */           this.callbacks.onComponentRemoved(componentType);
/* 188 */           this.callbacks.setSuggestor(ItemStringReader.SUGGEST_DEFAULT);
/* 189 */           this.reader.skipWhitespace();
/*     */         } else {
/* 191 */           ComponentType<?> componentType = readComponentType(this.reader);
/* 192 */           if (!referenceArraySet.add(componentType)) {
/* 193 */             throw ItemStringReader.REPEATED_COMPONENT_EXCEPTION.create(componentType);
/*     */           }
/*     */           
/* 196 */           this.callbacks.setSuggestor(this::suggestEqual);
/* 197 */           this.reader.skipWhitespace();
/* 198 */           this.reader.expect('=');
/* 199 */           this.callbacks.setSuggestor(ItemStringReader.SUGGEST_DEFAULT);
/* 200 */           this.reader.skipWhitespace();
/* 201 */           readComponentValue(this.field_48970.snbtReader, this.field_48970.ops, componentType);
/* 202 */           this.reader.skipWhitespace();
/*     */         } 
/*     */         
/* 205 */         this.callbacks.setSuggestor(this::suggestEndOfComponent);
/* 206 */         if (!this.reader.canRead() || this.reader.peek() != ',') {
/*     */           break;
/*     */         }
/*     */         
/* 210 */         this.reader.skip();
/* 211 */         this.reader.skipWhitespace();
/* 212 */         this.callbacks.setSuggestor(this::suggestComponents);
/* 213 */         if (!this.reader.canRead()) {
/* 214 */           throw ItemStringReader.COMPONENT_EXPECTED_EXCEPTION.createWithContext(this.reader);
/*     */         }
/*     */       } 
/*     */       
/* 218 */       this.reader.expect(']');
/* 219 */       this.callbacks.setSuggestor(ItemStringReader.SUGGEST_DEFAULT);
/*     */     }
/*     */     
/*     */     public static ComponentType<?> readComponentType(StringReader reader) throws CommandSyntaxException {
/* 223 */       if (!reader.canRead()) {
/* 224 */         throw ItemStringReader.COMPONENT_EXPECTED_EXCEPTION.createWithContext(reader);
/*     */       }
/* 226 */       int i = reader.getCursor();
/* 227 */       Identifier identifier = Identifier.fromCommandInput(reader);
/* 228 */       ComponentType<?> componentType = (ComponentType)Registries.DATA_COMPONENT_TYPE.get(identifier);
/* 229 */       if (componentType == null || componentType.shouldSkipSerialization()) {
/*     */ 
/*     */         
/* 232 */         reader.setCursor(i);
/* 233 */         throw ItemStringReader.UNKNOWN_COMPONENT_EXCEPTION.createWithContext(reader, identifier);
/*     */       } 
/*     */       return componentType;
/*     */     }
/*     */     
/*     */     private <T, O> void readComponentValue(StringNbtReader<O> snbtReader, RegistryOps<O> ops, ComponentType<T> type) throws CommandSyntaxException {
/* 239 */       int i = this.reader.getCursor();
/* 240 */       O object = (O)snbtReader.readAsArgument(this.reader);
/* 241 */       DataResult<T> dataResult = type.getCodecOrThrow().parse((DynamicOps)ops, object);
/* 242 */       this.callbacks.onComponentAdded(type, (T)dataResult.getOrThrow(error -> {
/*     */               this.reader.setCursor(i);
/*     */               return ItemStringReader.MALFORMED_COMPONENT_EXCEPTION.createWithContext((ImmutableStringReader)this.reader, componentType.toString(), error);
/*     */             }));
/*     */     }
/*     */     
/*     */     private CompletableFuture<Suggestions> suggestBracket(SuggestionsBuilder builder) {
/* 249 */       if (builder.getRemaining().isEmpty()) {
/* 250 */         builder.suggest(String.valueOf('['));
/*     */       }
/*     */       
/* 253 */       return builder.buildFuture();
/*     */     }
/*     */     
/*     */     private CompletableFuture<Suggestions> suggestEndOfComponent(SuggestionsBuilder builder) {
/* 257 */       if (builder.getRemaining().isEmpty()) {
/* 258 */         builder.suggest(String.valueOf(','));
/* 259 */         builder.suggest(String.valueOf(']'));
/*     */       } 
/*     */       
/* 262 */       return builder.buildFuture();
/*     */     }
/*     */     
/*     */     private CompletableFuture<Suggestions> suggestEqual(SuggestionsBuilder builder) {
/* 266 */       if (builder.getRemaining().isEmpty()) {
/* 267 */         builder.suggest(String.valueOf('='));
/*     */       }
/*     */       
/* 270 */       return builder.buildFuture();
/*     */     }
/*     */     
/*     */     private CompletableFuture<Suggestions> suggestItems(SuggestionsBuilder builder) {
/* 274 */       return CommandSource.suggestIdentifiers(this.field_48970.itemRegistry.streamKeys().map(RegistryKey::getValue), builder);
/*     */     }
/*     */     
/*     */     private CompletableFuture<Suggestions> suggestComponents(SuggestionsBuilder builder) {
/* 278 */       builder.suggest(String.valueOf('!'));
/* 279 */       return suggestComponents(builder, String.valueOf('='));
/*     */     }
/*     */     
/*     */     private CompletableFuture<Suggestions> suggestComponentsToRemove(SuggestionsBuilder builder) {
/* 283 */       return suggestComponents(builder, "");
/*     */     }
/*     */     
/*     */     private CompletableFuture<Suggestions> suggestComponents(SuggestionsBuilder builder, String suffix) {
/* 287 */       String string = builder.getRemaining().toLowerCase(Locale.ROOT);
/* 288 */       CommandSource.forEachMatching(Registries.DATA_COMPONENT_TYPE.getEntrySet(), string, entry -> ((RegistryKey)entry.getKey()).getValue(), entry -> {
/*     */             ComponentType<?> componentType = (ComponentType)entry.getValue();
/*     */             if (componentType.getCodec() != null) {
/*     */               Identifier identifier = ((RegistryKey)entry.getKey()).getValue();
/*     */               suggestionsBuilder.suggest(String.valueOf(identifier) + String.valueOf(identifier));
/*     */             } 
/*     */           });
/* 295 */       return builder.buildFuture();
/*     */     } }
/*     */ 
/*     */   
/*     */   private static class SuggestionCallbacks
/*     */     implements Callbacks {
/*     */     private Function<SuggestionsBuilder, CompletableFuture<Suggestions>> suggestor = ItemStringReader.SUGGEST_DEFAULT;
/*     */     
/*     */     public void setSuggestor(Function<SuggestionsBuilder, CompletableFuture<Suggestions>> suggestor) {
/* 304 */       this.suggestor = suggestor;
/*     */     }
/*     */     
/*     */     public CompletableFuture<Suggestions> getSuggestions(SuggestionsBuilder builder, StringReader reader) {
/* 308 */       return this.suggestor.apply(builder.createOffset(reader.getCursor()));
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\ItemStringReader.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */