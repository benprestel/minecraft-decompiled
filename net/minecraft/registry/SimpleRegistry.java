/*     */ package net.minecraft.registry;
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.mojang.serialization.Lifecycle;
/*     */ import it.unimi.dsi.fastutil.objects.ObjectList;
/*     */ import it.unimi.dsi.fastutil.objects.Reference2IntMap;
/*     */ import it.unimi.dsi.fastutil.objects.Reference2IntOpenHashMap;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collections;
/*     */ import java.util.HashMap;
/*     */ import java.util.IdentityHashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryInfo;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.TagGroupLoader;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Util;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class SimpleRegistry<T> implements MutableRegistry<T> {
/*     */   private final RegistryKey<? extends Registry<T>> key;
/*     */   private final ObjectList<RegistryEntry.Reference<T>> rawIdToEntry;
/*     */   private final Reference2IntMap<T> entryToRawId;
/*     */   private final Map<Identifier, RegistryEntry.Reference<T>> idToEntry;
/*     */   private final Map<RegistryKey<T>, RegistryEntry.Reference<T>> keyToEntry;
/*     */   private final Map<T, RegistryEntry.Reference<T>> valueToEntry;
/*     */   private final Map<RegistryKey<T>, RegistryEntryInfo> keyToEntryInfo;
/*     */   private Lifecycle lifecycle;
/*     */   private final Map<TagKey<T>, RegistryEntryList.Named<T>> tags;
/*     */   TagLookup<T> tagLookup;
/*     */   private boolean frozen;
/*     */   @Nullable
/*     */   private Map<T, RegistryEntry.Reference<T>> intrusiveValueToEntry;
/*     */   
/*     */   public SimpleRegistry(RegistryKey<? extends Registry<T>> key, Lifecycle lifecycle, boolean intrusive) {
/*  43 */     this.rawIdToEntry = (ObjectList<RegistryEntry.Reference<T>>)new ObjectArrayList(256); this.entryToRawId = (Reference2IntMap<T>)Util.make(new Reference2IntOpenHashMap(), map -> map.defaultReturnValue(-1)); this.idToEntry = new HashMap<>(); this.keyToEntry = new HashMap<>(); this.valueToEntry = new IdentityHashMap<>(); this.keyToEntryInfo = new IdentityHashMap<>(); this.tags = new IdentityHashMap<>(); this.tagLookup = TagLookup.ofUnbound();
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
/*  65 */     this.key = key;
/*  66 */     this.lifecycle = lifecycle;
/*  67 */     if (intrusive)
/*  68 */       this.intrusiveValueToEntry = new IdentityHashMap<>(); 
/*     */   } public Stream<RegistryEntryList.Named<T>> getTags() {
/*     */     return streamTags();
/*     */   } public SimpleRegistry(RegistryKey<? extends Registry<T>> key, Lifecycle lifecycle) {
/*     */     this(key, lifecycle, false);
/*     */   } public RegistryKey<? extends Registry<T>> getKey() {
/*  74 */     return this.key;
/*     */   }
/*     */   
/*     */   public String toString() {
/*  78 */     return "Registry[" + String.valueOf(this.key) + " (" + String.valueOf(this.lifecycle) + ")]";
/*     */   }
/*     */   
/*     */   private void assertNotFrozen() {
/*  82 */     if (this.frozen) {
/*  83 */       throw new IllegalStateException("Registry is already frozen");
/*     */     }
/*     */   }
/*     */   
/*     */   private void assertNotFrozen(RegistryKey<T> key) {
/*  88 */     if (this.frozen) {
/*  89 */       throw new IllegalStateException("Registry is already frozen (trying to add key " + String.valueOf(key) + ")");
/*     */     }
/*     */   }
/*     */   
/*     */   public RegistryEntry.Reference<T> add(RegistryKey<T> key, T value, RegistryEntryInfo info) {
/*     */     RegistryEntry.Reference<T> reference;
/*  95 */     assertNotFrozen(key);
/*  96 */     Objects.requireNonNull(key);
/*  97 */     Objects.requireNonNull(value);
/*  98 */     if (this.idToEntry.containsKey(key.getValue()))
/*  99 */       throw (IllegalStateException)Util.getFatalOrPause(new IllegalStateException("Adding duplicate key '" + String.valueOf(key) + "' to registry")); 
/* 100 */     if (this.valueToEntry.containsKey(value)) {
/* 101 */       throw (IllegalStateException)Util.getFatalOrPause(new IllegalStateException("Adding duplicate value '" + String.valueOf(value) + "' to registry"));
/*     */     }
/*     */     
/* 104 */     if (this.intrusiveValueToEntry != null) {
/* 105 */       reference = this.intrusiveValueToEntry.remove(value);
/* 106 */       if (reference == null) {
/* 107 */         throw new AssertionError("Missing intrusive holder for " + String.valueOf(key) + ":" + String.valueOf(value));
/*     */       }
/*     */       
/* 110 */       reference.setRegistryKey(key);
/*     */     } else {
/* 112 */       reference = this.keyToEntry.computeIfAbsent(key, k -> RegistryEntry.Reference.standAlone(this, k));
/*     */     } 
/*     */     
/* 115 */     this.keyToEntry.put(key, reference);
/* 116 */     this.idToEntry.put(key.getValue(), reference);
/* 117 */     this.valueToEntry.put(value, reference);
/* 118 */     int i = this.rawIdToEntry.size();
/* 119 */     this.rawIdToEntry.add(reference);
/* 120 */     this.entryToRawId.put(value, i);
/* 121 */     this.keyToEntryInfo.put(key, info);
/* 122 */     this.lifecycle = this.lifecycle.add(info.lifecycle());
/* 123 */     return reference;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public Identifier getId(T value) {
/* 130 */     RegistryEntry.Reference<T> reference = this.valueToEntry.get(value);
/* 131 */     return (reference != null) ? reference.registryKey().getValue() : null;
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<RegistryKey<T>> getKey(T entry) {
/* 136 */     return Optional.<RegistryEntry.Reference>ofNullable(this.valueToEntry.get(entry)).map(RegistryEntry.Reference::registryKey);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getRawId(@Nullable T value) {
/* 141 */     return this.entryToRawId.getInt(value);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public T get(@Nullable RegistryKey<T> key) {
/* 147 */     return getValue(this.keyToEntry.get(key));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public T get(int index) {
/* 153 */     return (T)((index < 0 || index >= this.rawIdToEntry.size()) ? null : ((RegistryEntry.Reference)this.rawIdToEntry.get(index)).value());
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<RegistryEntry.Reference<T>> getEntry(int rawId) {
/* 158 */     return (rawId < 0 || rawId >= this.rawIdToEntry.size()) ? Optional.empty() : Optional.ofNullable((RegistryEntry.Reference<T>)this.rawIdToEntry.get(rawId));
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<RegistryEntry.Reference<T>> getEntry(Identifier id) {
/* 163 */     return Optional.ofNullable(this.idToEntry.get(id));
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<RegistryEntry.Reference<T>> getOptional(RegistryKey<T> key) {
/* 168 */     return Optional.ofNullable(this.keyToEntry.get(key));
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<RegistryEntry.Reference<T>> getDefaultEntry() {
/* 173 */     return this.rawIdToEntry.isEmpty() ? Optional.<RegistryEntry.Reference<T>>empty() : Optional.<RegistryEntry.Reference<T>>of((RegistryEntry.Reference<T>)this.rawIdToEntry.getFirst());
/*     */   }
/*     */ 
/*     */   
/*     */   public RegistryEntry<T> getEntry(T value) {
/* 178 */     RegistryEntry.Reference<T> reference = this.valueToEntry.get(value);
/* 179 */     return (reference != null) ? (RegistryEntry<T>)reference : RegistryEntry.of(value);
/*     */   }
/*     */   
/*     */   RegistryEntry.Reference<T> getOrCreateEntry(RegistryKey<T> key) {
/* 183 */     return this.keyToEntry.computeIfAbsent(key, key2 -> {
/*     */           if (this.intrusiveValueToEntry != null) {
/*     */             throw new IllegalStateException("This registry can't create new holders without value");
/*     */           }
/*     */           assertNotFrozen(key2);
/*     */           return RegistryEntry.Reference.standAlone(this, key2);
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public int size() {
/* 195 */     return this.keyToEntry.size();
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<RegistryEntryInfo> getEntryInfo(RegistryKey<T> key) {
/* 200 */     return Optional.ofNullable(this.keyToEntryInfo.get(key));
/*     */   }
/*     */ 
/*     */   
/*     */   public Lifecycle getLifecycle() {
/* 205 */     return this.lifecycle;
/*     */   }
/*     */   
/*     */   public Iterator<T> iterator() {
/* 209 */     return Iterators.transform((Iterator)this.rawIdToEntry.iterator(), RegistryEntry::value);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public T get(@Nullable Identifier id) {
/* 215 */     RegistryEntry.Reference<T> reference = this.idToEntry.get(id);
/* 216 */     return getValue(reference);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static <T> T getValue(@Nullable RegistryEntry.Reference<T> entry) {
/* 221 */     return (entry != null) ? (T)entry.value() : null;
/*     */   }
/*     */ 
/*     */   
/*     */   public Set<Identifier> getIds() {
/* 226 */     return Collections.unmodifiableSet(this.idToEntry.keySet());
/*     */   }
/*     */ 
/*     */   
/*     */   public Set<RegistryKey<T>> getKeys() {
/* 231 */     return Collections.unmodifiableSet(this.keyToEntry.keySet());
/*     */   }
/*     */ 
/*     */   
/*     */   public Set<Map.Entry<RegistryKey<T>, T>> getEntrySet() {
/* 236 */     return Collections.unmodifiableSet(Util.transformMapValuesLazy(this.keyToEntry, RegistryEntry::value).entrySet());
/*     */   }
/*     */ 
/*     */   
/*     */   public Stream<RegistryEntry.Reference<T>> streamEntries() {
/* 241 */     return this.rawIdToEntry.stream();
/*     */   }
/*     */ 
/*     */   
/*     */   public Stream<RegistryEntryList.Named<T>> streamTags() {
/* 246 */     return this.tagLookup.stream();
/*     */   }
/*     */   
/*     */   RegistryEntryList.Named<T> getTag(TagKey<T> key) {
/* 250 */     return this.tags.computeIfAbsent(key, this::createNamedEntryList);
/*     */   }
/*     */   
/*     */   private RegistryEntryList.Named<T> createNamedEntryList(TagKey<T> tag) {
/* 254 */     return new RegistryEntryList.Named(this, tag);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isEmpty() {
/* 259 */     return this.keyToEntry.isEmpty();
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<RegistryEntry.Reference<T>> getRandom(Random random) {
/* 264 */     return Util.getRandomOrEmpty((List)this.rawIdToEntry, random);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean containsId(Identifier id) {
/* 269 */     return this.idToEntry.containsKey(id);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean contains(RegistryKey<T> key) {
/* 274 */     return this.keyToEntry.containsKey(key);
/*     */   }
/*     */ 
/*     */   
/*     */   public Registry<T> freeze() {
/* 279 */     if (this.frozen) {
/* 280 */       return this;
/*     */     }
/* 282 */     this.frozen = true;
/* 283 */     this.valueToEntry.forEach((value, entry) -> entry.setValue(value));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 288 */     List<Identifier> list = this.keyToEntry.entrySet().stream().filter(entry -> !((RegistryEntry.Reference)entry.getValue()).hasKeyAndValue()).map(entry -> ((RegistryKey)entry.getKey()).getValue()).sorted().toList();
/*     */ 
/*     */     
/* 291 */     if (!list.isEmpty()) {
/* 292 */       throw new IllegalStateException("Unbound values in registry " + String.valueOf(getKey()) + ": " + String.valueOf(list));
/*     */     }
/* 294 */     if (this.intrusiveValueToEntry != null) {
/* 295 */       if (!this.intrusiveValueToEntry.isEmpty()) {
/* 296 */         throw new IllegalStateException("Some intrusive holders were not registered: " + String.valueOf(this.intrusiveValueToEntry.values()));
/*     */       }
/*     */       
/* 299 */       this.intrusiveValueToEntry = null;
/*     */     } 
/*     */     
/* 302 */     if (this.tagLookup.isBound()) {
/* 303 */       throw new IllegalStateException("Tags already present before freezing");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 309 */     List<Identifier> list2 = this.tags.entrySet().stream().filter(entry -> !((RegistryEntryList.Named)entry.getValue()).isBound()).map(entry -> ((TagKey)entry.getKey()).id()).sorted().toList();
/*     */ 
/*     */     
/* 312 */     if (!list2.isEmpty()) {
/* 313 */       throw new IllegalStateException("Unbound tags in registry " + String.valueOf(getKey()) + ": " + String.valueOf(list2));
/*     */     }
/* 315 */     this.tagLookup = TagLookup.fromMap(this.tags);
/* 316 */     refreshTags();
/* 317 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RegistryEntry.Reference<T> createEntry(T value) {
/* 326 */     if (this.intrusiveValueToEntry == null) {
/* 327 */       throw new IllegalStateException("This registry can't create intrusive holders");
/*     */     }
/* 329 */     assertNotFrozen();
/* 330 */     return this.intrusiveValueToEntry.computeIfAbsent(value, valuex -> RegistryEntry.Reference.intrusive(this, valuex));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Optional<RegistryEntryList.Named<T>> getOptional(TagKey<T> tag) {
/* 336 */     return this.tagLookup.getOptional(tag);
/*     */   }
/*     */   
/*     */   private RegistryEntry.Reference<T> ensureTagable(TagKey<T> key, RegistryEntry<T> entry) {
/* 340 */     if (!entry.ownerEquals(this))
/* 341 */       throw new IllegalStateException("Can't create named set " + String.valueOf(key) + " containing value " + String.valueOf(entry) + " from outside registry " + String.valueOf(this)); 
/* 342 */     if (entry instanceof RegistryEntry.Reference) { RegistryEntry.Reference<T> reference = (RegistryEntry.Reference<T>)entry;
/* 343 */       return reference; }
/*     */     
/* 345 */     throw new IllegalStateException("Found direct holder " + String.valueOf(entry) + " value in tag " + String.valueOf(key));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void setEntries(TagKey<T> tag, List<RegistryEntry<T>> entries) {
/* 351 */     assertNotFrozen();
/* 352 */     getTag(tag).setEntries(entries);
/*     */   }
/*     */   
/*     */   void refreshTags() {
/* 356 */     Map<RegistryEntry.Reference<T>, List<TagKey<T>>> map = new IdentityHashMap<>();
/* 357 */     this.keyToEntry.values().forEach(key -> map.put(key, new ArrayList()));
/* 358 */     this.tagLookup.forEach((key, value) -> {
/*     */           for (RegistryEntry<T> registryEntry : (Iterable<RegistryEntry<T>>)value) {
/*     */             RegistryEntry.Reference<T> reference = ensureTagable(key, registryEntry);
/*     */             ((List<TagKey<T>>)map.get(reference)).add(key);
/*     */           } 
/*     */         });
/* 364 */     map.forEach(RegistryEntry.Reference::setTags);
/*     */   }
/*     */   
/*     */   public void resetTagEntries() {
/* 368 */     assertNotFrozen();
/* 369 */     this.tags.values().forEach(tag -> tag.setEntries(List.of()));
/*     */   }
/*     */ 
/*     */   
/*     */   public RegistryEntryLookup<T> createMutableRegistryLookup() {
/* 374 */     assertNotFrozen();
/* 375 */     return new RegistryEntryLookup<T>(this)
/*     */       {
/*     */         public Optional<RegistryEntry.Reference<T>> getOptional(RegistryKey<T> key) {
/* 378 */           return Optional.of(getOrThrow(key));
/*     */         }
/*     */ 
/*     */         
/*     */         public RegistryEntry.Reference<T> getOrThrow(RegistryKey<T> key) {
/* 383 */           return this.field_36468.getOrCreateEntry(key);
/*     */         }
/*     */ 
/*     */         
/*     */         public Optional<RegistryEntryList.Named<T>> getOptional(TagKey<T> tag) {
/* 388 */           return Optional.of(getOrThrow(tag));
/*     */         }
/*     */ 
/*     */         
/*     */         public RegistryEntryList.Named<T> getOrThrow(TagKey<T> tag) {
/* 393 */           return this.field_36468.getTag(tag);
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   public Registry.PendingTagLoad<T> startTagReload(TagGroupLoader.RegistryTags<T> tags) {
/* 400 */     if (!this.frozen) {
/* 401 */       throw new IllegalStateException("Invalid method used for tag loading");
/*     */     }
/* 403 */     ImmutableMap.Builder<TagKey<T>, RegistryEntryList.Named<T>> builder = ImmutableMap.builder();
/* 404 */     Map<TagKey<T>, List<RegistryEntry<T>>> map = new HashMap<>();
/* 405 */     tags.tags().forEach((key, values) -> {
/*     */           RegistryEntryList.Named<T> named = this.tags.get(key);
/*     */           
/*     */           if (named == null) {
/*     */             named = createNamedEntryList(key);
/*     */           }
/*     */           builder.put(key, named);
/*     */           map.put(key, List.copyOf(values));
/*     */         });
/* 414 */     ImmutableMap<TagKey<T>, RegistryEntryList.Named<T>> immutableMap = builder.build();
/* 415 */     RegistryWrapper.Impl<T> impl = new RegistryWrapper.Impl.Delegating<T>(this, immutableMap)
/*     */       {
/*     */         public RegistryWrapper.Impl<T> getBase() {
/* 418 */           return this.field_54029;
/*     */         }
/*     */ 
/*     */         
/*     */         public Optional<RegistryEntryList.Named<T>> getOptional(TagKey<T> tag) {
/* 423 */           return Optional.ofNullable((RegistryEntryList.Named<T>)this.field_54028.get(tag));
/*     */         }
/*     */ 
/*     */         
/*     */         public Stream<RegistryEntryList.Named<T>> getTags() {
/* 428 */           return this.field_54028.values().stream();
/*     */         }
/*     */       };
/* 431 */     return new Registry.PendingTagLoad<T>(this, map, impl, immutableMap)
/*     */       {
/*     */         public RegistryKey<? extends Registry<? extends T>> getKey() {
/* 434 */           return this.field_53689.getKey();
/*     */         }
/*     */ 
/*     */         
/*     */         public int size() {
/* 439 */           return this.field_54031.size();
/*     */         }
/*     */ 
/*     */         
/*     */         public RegistryWrapper.Impl<T> getLookup() {
/* 444 */           return this.field_54030;
/*     */         }
/*     */ 
/*     */         
/*     */         public void apply() {
/* 449 */           this.field_53688.forEach((tagKey, named) -> {
/*     */                 List<RegistryEntry<T>> list = (List<RegistryEntry<T>>)map.getOrDefault(tagKey, List.of());
/*     */                 named.setEntries(list);
/*     */               });
/* 453 */           this.field_53689.tagLookup = SimpleRegistry.TagLookup.fromMap((Map<TagKey<?>, RegistryEntryList.Named<?>>)this.field_53688);
/* 454 */           this.field_53689.refreshTags();
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   private static interface TagLookup<T>
/*     */   {
/*     */     static <T> TagLookup<T> ofUnbound() {
/* 462 */       return new TagLookup<T>()
/*     */         {
/*     */           public boolean isBound() {
/* 465 */             return false;
/*     */           }
/*     */ 
/*     */           
/*     */           public Optional<RegistryEntryList.Named<T>> getOptional(TagKey<T> key) {
/* 470 */             throw new IllegalStateException("Tags not bound, trying to access " + String.valueOf(key));
/*     */           }
/*     */ 
/*     */           
/*     */           public void forEach(BiConsumer<? super TagKey<T>, ? super RegistryEntryList.Named<T>> consumer) {
/* 475 */             throw new IllegalStateException("Tags not bound");
/*     */           }
/*     */ 
/*     */           
/*     */           public Stream<RegistryEntryList.Named<T>> stream() {
/* 480 */             throw new IllegalStateException("Tags not bound");
/*     */           }
/*     */         };
/*     */     }
/*     */     
/*     */     static <T> TagLookup<T> fromMap(Map<TagKey<T>, RegistryEntryList.Named<T>> map) {
/* 486 */       return new TagLookup<T>(map)
/*     */         {
/*     */           public boolean isBound() {
/* 489 */             return true;
/*     */           }
/*     */ 
/*     */           
/*     */           public Optional<RegistryEntryList.Named<T>> getOptional(TagKey<T> key) {
/* 494 */             return Optional.ofNullable((RegistryEntryList.Named<T>)this.field_53694.get(key));
/*     */           }
/*     */ 
/*     */           
/*     */           public void forEach(BiConsumer<? super TagKey<T>, ? super RegistryEntryList.Named<T>> consumer) {
/* 499 */             this.field_53694.forEach(consumer);
/*     */           }
/*     */           
/*     */           public Stream<RegistryEntryList.Named<T>> stream()
/*     */           {
/* 504 */             return this.field_53694.values().stream(); } }; } boolean isBound(); Optional<RegistryEntryList.Named<T>> getOptional(TagKey<T> param1TagKey); void forEach(BiConsumer<? super TagKey<T>, ? super RegistryEntryList.Named<T>> param1BiConsumer); Stream<RegistryEntryList.Named<T>> stream(); } class null implements TagLookup<T> { public boolean isBound() { return false; } public Optional<RegistryEntryList.Named<T>> getOptional(TagKey<T> key) { throw new IllegalStateException("Tags not bound, trying to access " + String.valueOf(key)); } public void forEach(BiConsumer<? super TagKey<T>, ? super RegistryEntryList.Named<T>> consumer) { throw new IllegalStateException("Tags not bound"); } public Stream<RegistryEntryList.Named<T>> stream() { throw new IllegalStateException("Tags not bound"); } } class null implements TagLookup<T> { public Stream<RegistryEntryList.Named<T>> stream() { return this.field_53694.values().stream(); }
/*     */ 
/*     */     
/*     */     null(Map map) {}
/*     */     
/*     */     public boolean isBound() {
/*     */       return true;
/*     */     }
/*     */     
/*     */     public Optional<RegistryEntryList.Named<T>> getOptional(TagKey<T> key) {
/*     */       return Optional.ofNullable((RegistryEntryList.Named<T>)this.field_53694.get(key));
/*     */     }
/*     */     
/*     */     public void forEach(BiConsumer<? super TagKey<T>, ? super RegistryEntryList.Named<T>> consumer) {
/*     */       this.field_53694.forEach(consumer);
/*     */     } }
/*     */ 
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\SimpleRegistry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */