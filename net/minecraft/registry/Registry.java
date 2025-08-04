/*     */ package net.minecraft.registry;
/*     */ 
/*     */ import com.mojang.datafixers.DataFixUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.Keyable;
/*     */ import com.mojang.serialization.Lifecycle;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.stream.Stream;
/*     */ import java.util.stream.StreamSupport;
/*     */ import net.fabricmc.fabric.api.event.registry.FabricRegistry;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryInfo;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.TagGroupLoader;
/*     */ import net.minecraft.registry.tag.TagKey;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.collection.IndexedIterable;
/*     */ import net.minecraft.util.dynamic.Codecs;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import org.jetbrains.annotations.Nullable;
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
/*     */ public interface Registry<T>
/*     */   extends Keyable, RegistryWrapper.Impl<T>, IndexedIterable<T>, FabricRegistry
/*     */ {
/*     */   default Codec<T> getCodec() {
/* 171 */     return getReferenceEntryCodec().flatComapMap(RegistryEntry.Reference::value, value -> validateReference(getEntry((T)value)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default Codec<RegistryEntry<T>> getEntryCodec() {
/* 180 */     return getReferenceEntryCodec().flatComapMap(entry -> entry, this::validateReference);
/*     */   }
/*     */   
/*     */   private Codec<RegistryEntry.Reference<T>> getReferenceEntryCodec() {
/* 184 */     Codec<RegistryEntry.Reference<T>> codec = Identifier.CODEC.comapFlatMap(id -> (DataResult)getEntry(id).<DataResult>map(DataResult::success).orElseGet(()), entry -> entry.registryKey().getValue());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 192 */     return Codecs.withLifecycle(codec, entry -> (Lifecycle)getEntryInfo(entry.registryKey()).<Lifecycle>map(RegistryEntryInfo::lifecycle).orElse(Lifecycle.experimental()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private DataResult<RegistryEntry.Reference<T>> validateReference(RegistryEntry<T> entry) {
/* 199 */     RegistryEntry.Reference<T> reference = (RegistryEntry.Reference<T>)entry; return (entry instanceof RegistryEntry.Reference) ? DataResult.success(reference) : DataResult.error(() -> "Unregistered holder in " + String.valueOf(getKey()) + ": " + String.valueOf(registryEntry));
/*     */   }
/*     */ 
/*     */   
/*     */   default <U> Stream<U> keys(DynamicOps<U> ops) {
/* 204 */     return getIds().stream().map(id -> dynamicOps.createString(id.toString()));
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
/*     */   default Optional<T> getOptionalValue(@Nullable Identifier id) {
/* 239 */     return Optional.ofNullable(get(id));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default Optional<T> getOptionalValue(@Nullable RegistryKey<T> key) {
/* 246 */     return Optional.ofNullable(get(key));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default T getValueOrThrow(RegistryKey<T> key) {
/* 257 */     T object = get(key);
/* 258 */     if (object == null) {
/* 259 */       throw new IllegalStateException("Missing key in " + String.valueOf(getKey()) + ": " + String.valueOf(key));
/*     */     }
/* 261 */     return object;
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
/*     */   default Stream<T> stream() {
/* 291 */     return StreamSupport.stream(spliterator(), false);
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
/*     */   static <T> T register(Registry<? super T> registry, String id, T entry) {
/* 305 */     return register(registry, Identifier.of(id), entry);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static <V, T extends V> T register(Registry<V> registry, Identifier id, T entry) {
/* 314 */     return register(registry, RegistryKey.of(registry.getKey(), id), entry);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static <V, T extends V> T register(Registry<V> registry, RegistryKey<V> key, T entry) {
/* 323 */     ((MutableRegistry<V>)registry).add(key, (V)entry, RegistryEntryInfo.DEFAULT);
/* 324 */     return entry;
/*     */   }
/*     */   
/*     */   static <T> RegistryEntry.Reference<T> registerReference(Registry<T> registry, RegistryKey<T> key, T entry) {
/* 328 */     return ((MutableRegistry<T>)registry).add(key, entry, RegistryEntryInfo.DEFAULT);
/*     */   }
/*     */   
/*     */   static <T> RegistryEntry.Reference<T> registerReference(Registry<T> registry, Identifier id, T entry) {
/* 332 */     return registerReference(registry, RegistryKey.of(registry.getKey(), id), entry);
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
/*     */   default Iterable<RegistryEntry<T>> iterateEntries(TagKey<T> tag) {
/* 358 */     return (Iterable<RegistryEntry<T>>)DataFixUtils.orElse(getOptional(tag), List.of());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   default Optional<RegistryEntry<T>> getRandomEntry(TagKey<T> tag, Random random) {
/* 366 */     return getOptional(tag).flatMap(entryList -> entryList.getRandom(random));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   default IndexedIterable<RegistryEntry<T>> getIndexedEntries() {
/* 372 */     return new IndexedIterable<RegistryEntry<T>>(this) {
/*     */         public int getRawId(RegistryEntry<T> registryEntry) {
/* 374 */           return this.field_40939.getRawId(registryEntry.value());
/*     */         }
/*     */         
/*     */         @Nullable
/*     */         public RegistryEntry<T> get(int i) {
/* 379 */           return this.field_40939.getEntry(i).orElse(null);
/*     */         }
/*     */ 
/*     */         
/*     */         public int size() {
/* 384 */           return this.field_40939.size();
/*     */         }
/*     */         
/*     */         public Iterator<RegistryEntry<T>> iterator() {
/* 388 */           return this.field_40939.streamEntries().map(entry -> entry).iterator();
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   RegistryKey<? extends Registry<T>> getKey();
/*     */   
/*     */   @Nullable
/*     */   Identifier getId(T paramT);
/*     */   
/*     */   Optional<RegistryKey<T>> getKey(T paramT);
/*     */   
/*     */   int getRawId(@Nullable T paramT);
/*     */   
/*     */   @Nullable
/*     */   T get(@Nullable RegistryKey<T> paramRegistryKey);
/*     */   
/*     */   @Nullable
/*     */   T get(@Nullable Identifier paramIdentifier);
/*     */   
/*     */   Optional<RegistryEntryInfo> getEntryInfo(RegistryKey<T> paramRegistryKey);
/*     */   
/*     */   Optional<RegistryEntry.Reference<T>> getDefaultEntry();
/*     */   
/*     */   Set<Identifier> getIds();
/*     */   
/*     */   Set<Map.Entry<RegistryKey<T>, T>> getEntrySet();
/*     */   
/*     */   Set<RegistryKey<T>> getKeys();
/*     */   
/*     */   Optional<RegistryEntry.Reference<T>> getRandom(Random paramRandom);
/*     */   
/*     */   boolean containsId(Identifier paramIdentifier);
/*     */   
/*     */   boolean contains(RegistryKey<T> paramRegistryKey);
/*     */   
/*     */   Registry<T> freeze();
/*     */   
/*     */   RegistryEntry.Reference<T> createEntry(T paramT);
/*     */   
/*     */   Optional<RegistryEntry.Reference<T>> getEntry(int paramInt);
/*     */   
/*     */   Optional<RegistryEntry.Reference<T>> getEntry(Identifier paramIdentifier);
/*     */   
/*     */   RegistryEntry<T> getEntry(T paramT);
/*     */   
/*     */   Stream<RegistryEntryList.Named<T>> streamTags();
/*     */   
/*     */   PendingTagLoad<T> startTagReload(TagGroupLoader.RegistryTags<T> paramRegistryTags);
/*     */   
/*     */   public static interface PendingTagLoad<T> {
/*     */     RegistryKey<? extends Registry<? extends T>> getKey();
/*     */     
/*     */     RegistryWrapper.Impl<T> getLookup();
/*     */     
/*     */     void apply();
/*     */     
/*     */     int size();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\Registry.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */