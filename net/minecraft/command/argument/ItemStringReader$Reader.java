/*     */ package net.minecraft.command.argument;
/*     */ 
/*     */ import com.mojang.brigadier.ImmutableStringReader;
/*     */ import com.mojang.brigadier.StringReader;
/*     */ import com.mojang.brigadier.exceptions.CommandSyntaxException;
/*     */ import com.mojang.brigadier.suggestion.Suggestions;
/*     */ import com.mojang.brigadier.suggestion.SuggestionsBuilder;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import it.unimi.dsi.fastutil.objects.ReferenceArraySet;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import net.minecraft.command.CommandSource;
/*     */ import net.minecraft.component.ComponentType;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.nbt.StringNbtReader;
/*     */ import net.minecraft.registry.Registries;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryOps;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.Identifier;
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
/*     */ class Reader
/*     */ {
/*     */   private final StringReader reader;
/*     */   private final ItemStringReader.Callbacks callbacks;
/*     */   
/*     */   Reader(ItemStringReader itemStringReader, StringReader reader, ItemStringReader.Callbacks callbacks) {
/* 149 */     this.reader = reader;
/* 150 */     this.callbacks = callbacks;
/*     */   }
/*     */   
/*     */   public void read() throws CommandSyntaxException {
/* 154 */     this.callbacks.setSuggestor(this::suggestItems);
/* 155 */     readItem();
/* 156 */     this.callbacks.setSuggestor(this::suggestBracket);
/* 157 */     if (this.reader.canRead() && this.reader.peek() == '[') {
/* 158 */       this.callbacks.setSuggestor(ItemStringReader.SUGGEST_DEFAULT);
/* 159 */       readComponents();
/*     */     } 
/*     */   }
/*     */   
/*     */   private void readItem() throws CommandSyntaxException {
/* 164 */     int i = this.reader.getCursor();
/* 165 */     Identifier identifier = Identifier.fromCommandInput(this.reader);
/* 166 */     this.callbacks.onItem((RegistryEntry<Item>)this.field_48970.itemRegistry.getOptional(RegistryKey.of(RegistryKeys.ITEM, identifier)).orElseThrow(() -> {
/*     */             this.reader.setCursor(i);
/*     */             return ItemStringReader.INVALID_ITEM_ID_EXCEPTION.createWithContext((ImmutableStringReader)this.reader, identifier);
/*     */           }));
/*     */   }
/*     */   
/*     */   private void readComponents() throws CommandSyntaxException {
/* 173 */     this.reader.expect('[');
/* 174 */     this.callbacks.setSuggestor(this::suggestComponents);
/* 175 */     ReferenceArraySet<ComponentType<?>> referenceArraySet = new ReferenceArraySet();
/*     */     
/* 177 */     while (this.reader.canRead() && this.reader.peek() != ']') {
/* 178 */       this.reader.skipWhitespace();
/* 179 */       if (this.reader.canRead() && this.reader.peek() == '!') {
/* 180 */         this.reader.skip();
/* 181 */         this.callbacks.setSuggestor(this::suggestComponentsToRemove);
/* 182 */         ComponentType<?> componentType = readComponentType(this.reader);
/* 183 */         if (!referenceArraySet.add(componentType)) {
/* 184 */           throw ItemStringReader.REPEATED_COMPONENT_EXCEPTION.create(componentType);
/*     */         }
/*     */         
/* 187 */         this.callbacks.onComponentRemoved(componentType);
/* 188 */         this.callbacks.setSuggestor(ItemStringReader.SUGGEST_DEFAULT);
/* 189 */         this.reader.skipWhitespace();
/*     */       } else {
/* 191 */         ComponentType<?> componentType = readComponentType(this.reader);
/* 192 */         if (!referenceArraySet.add(componentType)) {
/* 193 */           throw ItemStringReader.REPEATED_COMPONENT_EXCEPTION.create(componentType);
/*     */         }
/*     */         
/* 196 */         this.callbacks.setSuggestor(this::suggestEqual);
/* 197 */         this.reader.skipWhitespace();
/* 198 */         this.reader.expect('=');
/* 199 */         this.callbacks.setSuggestor(ItemStringReader.SUGGEST_DEFAULT);
/* 200 */         this.reader.skipWhitespace();
/* 201 */         readComponentValue(this.field_48970.snbtReader, this.field_48970.ops, componentType);
/* 202 */         this.reader.skipWhitespace();
/*     */       } 
/*     */       
/* 205 */       this.callbacks.setSuggestor(this::suggestEndOfComponent);
/* 206 */       if (!this.reader.canRead() || this.reader.peek() != ',') {
/*     */         break;
/*     */       }
/*     */       
/* 210 */       this.reader.skip();
/* 211 */       this.reader.skipWhitespace();
/* 212 */       this.callbacks.setSuggestor(this::suggestComponents);
/* 213 */       if (!this.reader.canRead()) {
/* 214 */         throw ItemStringReader.COMPONENT_EXPECTED_EXCEPTION.createWithContext(this.reader);
/*     */       }
/*     */     } 
/*     */     
/* 218 */     this.reader.expect(']');
/* 219 */     this.callbacks.setSuggestor(ItemStringReader.SUGGEST_DEFAULT);
/*     */   }
/*     */   
/*     */   public static ComponentType<?> readComponentType(StringReader reader) throws CommandSyntaxException {
/* 223 */     if (!reader.canRead()) {
/* 224 */       throw ItemStringReader.COMPONENT_EXPECTED_EXCEPTION.createWithContext(reader);
/*     */     }
/* 226 */     int i = reader.getCursor();
/* 227 */     Identifier identifier = Identifier.fromCommandInput(reader);
/* 228 */     ComponentType<?> componentType = (ComponentType)Registries.DATA_COMPONENT_TYPE.get(identifier);
/* 229 */     if (componentType == null || componentType.shouldSkipSerialization()) {
/*     */ 
/*     */       
/* 232 */       reader.setCursor(i);
/* 233 */       throw ItemStringReader.UNKNOWN_COMPONENT_EXCEPTION.createWithContext(reader, identifier);
/*     */     } 
/*     */     return componentType;
/*     */   }
/*     */   
/*     */   private <T, O> void readComponentValue(StringNbtReader<O> snbtReader, RegistryOps<O> ops, ComponentType<T> type) throws CommandSyntaxException {
/* 239 */     int i = this.reader.getCursor();
/* 240 */     O object = (O)snbtReader.readAsArgument(this.reader);
/* 241 */     DataResult<T> dataResult = type.getCodecOrThrow().parse((DynamicOps)ops, object);
/* 242 */     this.callbacks.onComponentAdded(type, (T)dataResult.getOrThrow(error -> {
/*     */             this.reader.setCursor(i);
/*     */             return ItemStringReader.MALFORMED_COMPONENT_EXCEPTION.createWithContext((ImmutableStringReader)this.reader, componentType.toString(), error);
/*     */           }));
/*     */   }
/*     */   
/*     */   private CompletableFuture<Suggestions> suggestBracket(SuggestionsBuilder builder) {
/* 249 */     if (builder.getRemaining().isEmpty()) {
/* 250 */       builder.suggest(String.valueOf('['));
/*     */     }
/*     */     
/* 253 */     return builder.buildFuture();
/*     */   }
/*     */   
/*     */   private CompletableFuture<Suggestions> suggestEndOfComponent(SuggestionsBuilder builder) {
/* 257 */     if (builder.getRemaining().isEmpty()) {
/* 258 */       builder.suggest(String.valueOf(','));
/* 259 */       builder.suggest(String.valueOf(']'));
/*     */     } 
/*     */     
/* 262 */     return builder.buildFuture();
/*     */   }
/*     */   
/*     */   private CompletableFuture<Suggestions> suggestEqual(SuggestionsBuilder builder) {
/* 266 */     if (builder.getRemaining().isEmpty()) {
/* 267 */       builder.suggest(String.valueOf('='));
/*     */     }
/*     */     
/* 270 */     return builder.buildFuture();
/*     */   }
/*     */   
/*     */   private CompletableFuture<Suggestions> suggestItems(SuggestionsBuilder builder) {
/* 274 */     return CommandSource.suggestIdentifiers(this.field_48970.itemRegistry.streamKeys().map(RegistryKey::getValue), builder);
/*     */   }
/*     */   
/*     */   private CompletableFuture<Suggestions> suggestComponents(SuggestionsBuilder builder) {
/* 278 */     builder.suggest(String.valueOf('!'));
/* 279 */     return suggestComponents(builder, String.valueOf('='));
/*     */   }
/*     */   
/*     */   private CompletableFuture<Suggestions> suggestComponentsToRemove(SuggestionsBuilder builder) {
/* 283 */     return suggestComponents(builder, "");
/*     */   }
/*     */   
/*     */   private CompletableFuture<Suggestions> suggestComponents(SuggestionsBuilder builder, String suffix) {
/* 287 */     String string = builder.getRemaining().toLowerCase(Locale.ROOT);
/* 288 */     CommandSource.forEachMatching(Registries.DATA_COMPONENT_TYPE.getEntrySet(), string, entry -> ((RegistryKey)entry.getKey()).getValue(), entry -> {
/*     */           ComponentType<?> componentType = (ComponentType)entry.getValue();
/*     */           if (componentType.getCodec() != null) {
/*     */             Identifier identifier = ((RegistryKey)entry.getKey()).getValue();
/*     */             suggestionsBuilder.suggest(String.valueOf(identifier) + String.valueOf(identifier));
/*     */           } 
/*     */         });
/* 295 */     return builder.buildFuture();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\command\argument\ItemStringReader$Reader.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */