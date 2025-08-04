/*     */ package net.minecraft.registry.tag;
/*     */ 
/*     */ import com.google.gson.JsonElement;
/*     */ import com.mojang.datafixers.util.Either;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Dynamic;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.JsonOps;
/*     */ import java.io.Reader;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.HashMap;
/*     */ import java.util.LinkedHashSet;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.registry.MutableRegistry;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.resource.DependencyTracker;
/*     */ import net.minecraft.resource.Resource;
/*     */ import net.minecraft.resource.ResourceFinder;
/*     */ import net.minecraft.resource.ResourceManager;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.StrictJsonParser;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class TagGroupLoader<T>
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   final EntrySupplier<T> entrySupplier;
/*     */   private final String dataType;
/*     */   
/*     */   public TagGroupLoader(EntrySupplier<T> entrySupplier, String dataType) {
/*  44 */     this.entrySupplier = entrySupplier;
/*  45 */     this.dataType = dataType;
/*     */   }
/*     */   
/*     */   public Map<Identifier, List<TrackedEntry>> loadTags(ResourceManager resourceManager) {
/*  49 */     Map<Identifier, List<TrackedEntry>> map = new HashMap<>();
/*  50 */     ResourceFinder resourceFinder = ResourceFinder.json(this.dataType);
/*     */     
/*  52 */     for (Map.Entry<Identifier, List<Resource>> entry : (Iterable<Map.Entry<Identifier, List<Resource>>>)resourceFinder.findAllResources(resourceManager).entrySet()) {
/*  53 */       Identifier identifier = entry.getKey();
/*  54 */       Identifier identifier2 = resourceFinder.toResourceId(identifier);
/*     */       
/*  56 */       for (Resource resource : entry.getValue()) {
/*     */ 
/*     */ 
/*     */         
/*     */         try { 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  70 */           Reader reader = resource.getReader();
/*     */ 
/*     */           
/*     */           try { JsonElement jsonElement = StrictJsonParser.parse(reader);
/*     */             
/*     */             List<TrackedEntry> list = map.computeIfAbsent(identifier2, id -> new ArrayList());
/*     */             
/*     */             TagFile tagFile = (TagFile)TagFile.CODEC.parse(new Dynamic((DynamicOps)JsonOps.INSTANCE, jsonElement)).getOrThrow();
/*     */             
/*     */             if (tagFile.replace()) {
/*     */               list.clear();
/*     */             }
/*     */             
/*     */             String string = resource.getPackId();
/*     */             tagFile.entries().forEach(entry -> list.add(new TrackedEntry(entry, string)));
/*  85 */             if (reader != null) reader.close();  } catch (Throwable throwable) { if (reader != null) try { reader.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (Exception exception)
/*  86 */         { LOGGER.error("Couldn't read tag list {} from {} in data pack {}", new Object[] { identifier2, identifier, resource.getPackId(), exception }); }
/*     */       
/*     */       } 
/*     */     } 
/*     */     
/*  91 */     return map;
/*     */   }
/*     */   
/*     */   private Either<List<TrackedEntry>, List<T>> resolveAll(TagEntry.ValueGetter<T> valueGetter, List<TrackedEntry> entries) {
/*  95 */     LinkedHashSet<?> linkedHashSet = new LinkedHashSet();
/*  96 */     List<TrackedEntry> list = new ArrayList<>();
/*     */     
/*  98 */     for (TrackedEntry trackedEntry : entries) {
/*  99 */       Objects.requireNonNull(linkedHashSet); if (!trackedEntry.entry().resolve(valueGetter, linkedHashSet::add)) {
/* 100 */         list.add(trackedEntry);
/*     */       }
/*     */     } 
/*     */     
/* 104 */     return list.isEmpty() ? Either.right(List.copyOf(linkedHashSet)) : Either.left(list);
/*     */   }
/*     */   
/*     */   public Map<Identifier, List<T>> buildGroup(Map<Identifier, List<TrackedEntry>> tags) {
/* 108 */     Map<Identifier, List<T>> map = new HashMap<>();
/* 109 */     TagEntry.ValueGetter<T> valueGetter = new TagEntry.ValueGetter<T>(this, map)
/*     */       {
/*     */         @Nullable
/*     */         public T direct(Identifier id, boolean required) {
/* 113 */           return this.field_39271.entrySupplier.get(id, required).orElse(null);
/*     */         }
/*     */ 
/*     */         
/*     */         @Nullable
/*     */         public Collection<T> tag(Identifier id) {
/* 119 */           return (Collection<T>)this.field_39270.get(id);
/*     */         }
/*     */       };
/* 122 */     DependencyTracker<Identifier, TagDependencies> dependencyTracker = new DependencyTracker();
/* 123 */     tags.forEach((id, entries) -> dependencyTracker.add(id, new TagDependencies(entries)));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 132 */     dependencyTracker.traverse((id, dependencies) -> resolveAll(valueGetter, dependencies.entries).ifLeft(()).ifRight(()));
/* 133 */     return map;
/*     */   }
/*     */   
/*     */   public static <T> void loadFromNetwork(TagPacketSerializer.Serialized tags, MutableRegistry<T> registry) {
/* 137 */     Objects.requireNonNull(registry); (tags.toRegistryTags((Registry<T>)registry)).tags.forEach(registry::setEntries);
/*     */   }
/*     */   
/*     */   public static List<Registry.PendingTagLoad<?>> startReload(ResourceManager resourceManager, DynamicRegistryManager registryManager) {
/* 141 */     return (List<Registry.PendingTagLoad<?>>)registryManager.streamAllRegistries()
/* 142 */       .map(registry -> startReload(resourceManager, registry.value()))
/* 143 */       .flatMap(Optional::stream)
/* 144 */       .collect(Collectors.toUnmodifiableList());
/*     */   }
/*     */   
/*     */   public static <T> void loadInitial(ResourceManager resourceManager, MutableRegistry<T> registry) {
/* 148 */     RegistryKey<? extends Registry<T>> registryKey = registry.getKey();
/*     */     
/* 150 */     TagGroupLoader<RegistryEntry<T>> tagGroupLoader = new TagGroupLoader<>(EntrySupplier.forInitial(registry), RegistryKeys.getTagPath(registryKey));
/*     */     
/* 152 */     tagGroupLoader.buildGroup(tagGroupLoader.loadTags(resourceManager)).forEach((id, entries) -> mutableRegistry.setEntries(TagKey.of(registryKey, id), entries));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static <T> Map<TagKey<T>, List<RegistryEntry<T>>> toTagKeyedMap(RegistryKey<? extends Registry<T>> registryRef, Map<Identifier, List<RegistryEntry<T>>> tags) {
/* 158 */     return (Map<TagKey<T>, List<RegistryEntry<T>>>)tags.entrySet().stream().collect(Collectors.toUnmodifiableMap(entry -> TagKey.of(registryKey, (Identifier)entry.getKey()), Map.Entry::getValue));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static <T> Optional<Registry.PendingTagLoad<T>> startReload(ResourceManager resourceManager, Registry<T> registry) {
/* 164 */     RegistryKey<? extends Registry<T>> registryKey = registry.getKey();
/*     */     
/* 166 */     TagGroupLoader<RegistryEntry<T>> tagGroupLoader = new TagGroupLoader<>((EntrySupplier)EntrySupplier.forReload(registry), RegistryKeys.getTagPath(registryKey));
/*     */ 
/*     */     
/* 169 */     RegistryTags<T> registryTags = new RegistryTags<>(registryKey, toTagKeyedMap(registry.getKey(), tagGroupLoader.buildGroup(tagGroupLoader.loadTags(resourceManager))));
/*     */     
/* 171 */     return registryTags.tags().isEmpty() ? Optional.<Registry.PendingTagLoad<T>>empty() : Optional.<Registry.PendingTagLoad<T>>of(registry.startTagReload(registryTags));
/*     */   }
/*     */   
/*     */   public static List<RegistryWrapper.Impl<?>> collectRegistries(DynamicRegistryManager.Immutable registryManager, List<Registry.PendingTagLoad<?>> tagLoads) {
/* 175 */     List<RegistryWrapper.Impl<?>> list = new ArrayList<>();
/* 176 */     registryManager.streamAllRegistries().forEach(registry -> {
/*     */           Registry.PendingTagLoad<?> pendingTagLoad = find(list, registry.key());
/*     */           list2.add((pendingTagLoad != null) ? pendingTagLoad.getLookup() : registry.value());
/*     */         });
/* 180 */     return list;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   private static Registry.PendingTagLoad<?> find(List<Registry.PendingTagLoad<?>> pendingTags, RegistryKey<? extends Registry<?>> registryRef) {
/* 185 */     for (Registry.PendingTagLoad<?> pendingTagLoad : pendingTags) {
/* 186 */       if (pendingTagLoad.getKey() == registryRef) {
/* 187 */         return pendingTagLoad;
/*     */       }
/*     */     } 
/*     */     
/* 191 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public static interface EntrySupplier<T>
/*     */   {
/*     */     static <T> EntrySupplier<? extends RegistryEntry<T>> forReload(Registry<T> registry) {
/* 198 */       return (id, required) -> registry.getEntry(id);
/*     */     }
/*     */     
/*     */     Optional<? extends T> get(Identifier param1Identifier, boolean param1Boolean);
/* 202 */     static <T> EntrySupplier<RegistryEntry<T>> forInitial(MutableRegistry<T> registry) { RegistryEntryLookup<T> registryEntryLookup = registry.createMutableRegistryLookup();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 226 */       return (id, required) -> (required ? registryEntryLookup : mutableRegistry).getOptional(RegistryKey.of(mutableRegistry.getKey(), id)); } } private static final class TagDependencies extends Record implements DependencyTracker.Dependencies<Identifier> { final List<TagGroupLoader.TrackedEntry> entries; public void forDependencies(Consumer<Identifier> callback) { this.entries.forEach(entry -> entry.entry.forEachRequiredTagId(consumer)); } public void forOptionalDependencies(Consumer<Identifier> callback) { this.entries.forEach(entry -> entry.entry.forEachOptionalTagId(consumer)); } TagDependencies(List<TagGroupLoader.TrackedEntry> list) { this.entries = list; } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/registry/tag/TagGroupLoader$TagDependencies;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/tag/TagGroupLoader$TagDependencies; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/tag/TagGroupLoader$TagDependencies;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/tag/TagGroupLoader$TagDependencies; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/registry/tag/TagGroupLoader$TagDependencies;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/registry/tag/TagGroupLoader$TagDependencies;
/* 226 */       //   0	8	1	object	Ljava/lang/Object; } public List<TagGroupLoader.TrackedEntry> entries() { return this.entries; } } public static final class TrackedEntry extends Record { public String toString() { return String.valueOf(this.entry) + " (from " + String.valueOf(this.entry) + ")"; }
/*     */ 
/*     */     
/*     */     final TagEntry entry;
/*     */     private final String source;
/*     */     
/*     */     public TrackedEntry(TagEntry tagEntry, String source) {
/*     */       this.entry = tagEntry;
/*     */       this.source = source;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/tag/TagGroupLoader$TrackedEntry;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/tag/TagGroupLoader$TrackedEntry;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/registry/tag/TagGroupLoader$TrackedEntry;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/registry/tag/TagGroupLoader$TrackedEntry;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public TagEntry entry() {
/*     */       return this.entry;
/*     */     }
/*     */     
/*     */     public String source() {
/*     */       return this.source;
/*     */     } }
/*     */ 
/*     */   
/*     */   public static final class RegistryTags<T> extends Record {
/*     */     private final RegistryKey<? extends Registry<T>> key;
/*     */     final Map<TagKey<T>, List<RegistryEntry<T>>> tags;
/*     */     
/*     */     public RegistryTags(RegistryKey<? extends Registry<T>> registryKey, Map<TagKey<T>, List<RegistryEntry<T>>> map) {
/*     */       this.key = registryKey;
/*     */       this.tags = map;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/registry/tag/TagGroupLoader$RegistryTags;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/tag/TagGroupLoader$RegistryTags;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/registry/tag/TagGroupLoader$RegistryTags<TT;>;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/tag/TagGroupLoader$RegistryTags;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/tag/TagGroupLoader$RegistryTags;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/registry/tag/TagGroupLoader$RegistryTags<TT;>;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/registry/tag/TagGroupLoader$RegistryTags;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/registry/tag/TagGroupLoader$RegistryTags;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/registry/tag/TagGroupLoader$RegistryTags<TT;>;
/*     */     }
/*     */     
/*     */     public RegistryKey<? extends Registry<T>> key() {
/*     */       return this.key;
/*     */     }
/*     */     
/*     */     public Map<TagKey<T>, List<RegistryEntry<T>>> tags() {
/*     */       return this.tags;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\tag\TagGroupLoader.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */