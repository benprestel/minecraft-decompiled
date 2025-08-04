/*     */ package net.minecraft.registry;
/*     */ 
/*     */ import com.google.gson.JsonElement;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.Decoder;
/*     */ import com.mojang.serialization.DynamicOps;
/*     */ import com.mojang.serialization.JsonOps;
/*     */ import com.mojang.serialization.Lifecycle;
/*     */ import java.io.IOException;
/*     */ import java.io.PrintWriter;
/*     */ import java.io.Reader;
/*     */ import java.io.StringWriter;
/*     */ import java.util.Comparator;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Locale;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.function.BiConsumer;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.block.entity.BannerPattern;
/*     */ import net.minecraft.block.jukebox.JukeboxSong;
/*     */ import net.minecraft.block.spawner.TrialSpawnerConfig;
/*     */ import net.minecraft.dialog.type.Dialog;
/*     */ import net.minecraft.enchantment.Enchantment;
/*     */ import net.minecraft.enchantment.provider.EnchantmentProvider;
/*     */ import net.minecraft.entity.damage.DamageType;
/*     */ import net.minecraft.entity.decoration.painting.PaintingVariant;
/*     */ import net.minecraft.entity.passive.CatVariant;
/*     */ import net.minecraft.entity.passive.ChickenVariant;
/*     */ import net.minecraft.entity.passive.CowVariant;
/*     */ import net.minecraft.entity.passive.FrogVariant;
/*     */ import net.minecraft.entity.passive.PigVariant;
/*     */ import net.minecraft.entity.passive.WolfSoundVariant;
/*     */ import net.minecraft.entity.passive.WolfVariant;
/*     */ import net.minecraft.item.Instrument;
/*     */ import net.minecraft.item.equipment.trim.ArmorTrimMaterial;
/*     */ import net.minecraft.item.equipment.trim.ArmorTrimPattern;
/*     */ import net.minecraft.nbt.NbtElement;
/*     */ import net.minecraft.nbt.NbtOps;
/*     */ import net.minecraft.network.message.MessageType;
/*     */ import net.minecraft.registry.entry.RegistryEntryInfo;
/*     */ import net.minecraft.registry.tag.TagGroupLoader;
/*     */ import net.minecraft.registry.tag.TagPacketSerializer;
/*     */ import net.minecraft.resource.Resource;
/*     */ import net.minecraft.resource.ResourceFactory;
/*     */ import net.minecraft.resource.ResourceFinder;
/*     */ import net.minecraft.resource.ResourceManager;
/*     */ import net.minecraft.structure.StructureSet;
/*     */ import net.minecraft.structure.pool.StructurePool;
/*     */ import net.minecraft.structure.processor.StructureProcessorList;
/*     */ import net.minecraft.structure.processor.StructureProcessorType;
/*     */ import net.minecraft.test.TestEnvironmentDefinition;
/*     */ import net.minecraft.test.TestInstance;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.StrictJsonParser;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.crash.CrashException;
/*     */ import net.minecraft.util.crash.CrashReport;
/*     */ import net.minecraft.util.crash.CrashReportSection;
/*     */ import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.biome.source.MultiNoiseBiomeSourceParameterList;
/*     */ import net.minecraft.world.dimension.DimensionOptions;
/*     */ import net.minecraft.world.dimension.DimensionType;
/*     */ import net.minecraft.world.gen.FlatLevelGeneratorPreset;
/*     */ import net.minecraft.world.gen.WorldPreset;
/*     */ import net.minecraft.world.gen.carver.ConfiguredCarver;
/*     */ import net.minecraft.world.gen.chunk.ChunkGeneratorSettings;
/*     */ import net.minecraft.world.gen.densityfunction.DensityFunction;
/*     */ import net.minecraft.world.gen.feature.ConfiguredFeature;
/*     */ import net.minecraft.world.gen.feature.PlacedFeature;
/*     */ import net.minecraft.world.gen.structure.Structure;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RegistryLoader
/*     */ {
/*     */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */   private static final Comparator<RegistryKey<?>> KEY_COMPARATOR = Comparator.comparing(RegistryKey::getRegistry).thenComparing(RegistryKey::getValue);
/*     */   private static final RegistryEntryInfo EXPERIMENTAL_ENTRY_INFO = new RegistryEntryInfo(Optional.empty(), Lifecycle.experimental());
/*     */   private static final Function<Optional<VersionedIdentifier>, RegistryEntryInfo> RESOURCE_ENTRY_INFO_GETTER;
/*     */   public static final List<Entry<?>> DYNAMIC_REGISTRIES = List.of((Entry<?>[])new Entry[] { 
/*     */         new Entry<>(RegistryKeys.DIMENSION_TYPE, DimensionType.CODEC), new Entry<>(RegistryKeys.BIOME, Biome.CODEC), new Entry<>(RegistryKeys.MESSAGE_TYPE, MessageType.CODEC), new Entry<>(RegistryKeys.CONFIGURED_CARVER, ConfiguredCarver.CODEC), new Entry<>(RegistryKeys.CONFIGURED_FEATURE, ConfiguredFeature.CODEC), new Entry<>(RegistryKeys.PLACED_FEATURE, PlacedFeature.CODEC), new Entry<>(RegistryKeys.STRUCTURE, Structure.STRUCTURE_CODEC), new Entry<>(RegistryKeys.STRUCTURE_SET, StructureSet.CODEC), new Entry<>(RegistryKeys.PROCESSOR_LIST, StructureProcessorType.PROCESSORS_CODEC), new Entry<>(RegistryKeys.TEMPLATE_POOL, StructurePool.CODEC), 
/*     */         new Entry<>(RegistryKeys.CHUNK_GENERATOR_SETTINGS, ChunkGeneratorSettings.CODEC), new Entry<>(RegistryKeys.NOISE_PARAMETERS, DoublePerlinNoiseSampler.NoiseParameters.CODEC), new Entry<>(RegistryKeys.DENSITY_FUNCTION, DensityFunction.CODEC), new Entry<>(RegistryKeys.WORLD_PRESET, WorldPreset.CODEC), new Entry<>(RegistryKeys.FLAT_LEVEL_GENERATOR_PRESET, FlatLevelGeneratorPreset.CODEC), new Entry<>(RegistryKeys.TRIM_PATTERN, ArmorTrimPattern.CODEC), new Entry<>(RegistryKeys.TRIM_MATERIAL, ArmorTrimMaterial.CODEC), new Entry<>(RegistryKeys.TRIAL_SPAWNER, TrialSpawnerConfig.CODEC), new Entry<>(RegistryKeys.WOLF_VARIANT, WolfVariant.CODEC, true), new Entry<>(RegistryKeys.WOLF_SOUND_VARIANT, WolfSoundVariant.CODEC, true), 
/*     */         new Entry<>(RegistryKeys.PIG_VARIANT, PigVariant.CODEC, true), new Entry<>(RegistryKeys.FROG_VARIANT, FrogVariant.CODEC, true), new Entry<>(RegistryKeys.CAT_VARIANT, CatVariant.CODEC, true), new Entry<>(RegistryKeys.COW_VARIANT, CowVariant.CODEC, true), new Entry<>(RegistryKeys.CHICKEN_VARIANT, ChickenVariant.CODEC, true), new Entry<>(RegistryKeys.PAINTING_VARIANT, PaintingVariant.CODEC, true), new Entry<>(RegistryKeys.DAMAGE_TYPE, DamageType.CODEC), new Entry<>(RegistryKeys.MULTI_NOISE_BIOME_SOURCE_PARAMETER_LIST, MultiNoiseBiomeSourceParameterList.CODEC), new Entry<>(RegistryKeys.BANNER_PATTERN, BannerPattern.CODEC), new Entry<>(RegistryKeys.ENCHANTMENT, Enchantment.CODEC), 
/*     */         new Entry<>(RegistryKeys.ENCHANTMENT_PROVIDER, EnchantmentProvider.CODEC), new Entry<>(RegistryKeys.JUKEBOX_SONG, JukeboxSong.CODEC), new Entry<>(RegistryKeys.INSTRUMENT, Instrument.CODEC), new Entry<>(RegistryKeys.TEST_ENVIRONMENT, TestEnvironmentDefinition.CODEC), new Entry<>(RegistryKeys.TEST_INSTANCE, TestInstance.CODEC), new Entry<>(RegistryKeys.DIALOG, Dialog.CODEC) });
/*     */   public static final List<Entry<?>> DIMENSION_REGISTRIES = List.of(new Entry(RegistryKeys.DIMENSION, DimensionOptions.CODEC));
/*     */   public static final List<Entry<?>> SYNCED_REGISTRIES = List.of((Entry<?>[])new Entry[] { 
/*     */         new Entry<>(RegistryKeys.BIOME, Biome.NETWORK_CODEC), new Entry<>(RegistryKeys.MESSAGE_TYPE, MessageType.CODEC), new Entry<>(RegistryKeys.TRIM_PATTERN, ArmorTrimPattern.CODEC), new Entry<>(RegistryKeys.TRIM_MATERIAL, ArmorTrimMaterial.CODEC), new Entry<>(RegistryKeys.WOLF_VARIANT, WolfVariant.NETWORK_CODEC, true), new Entry<>(RegistryKeys.WOLF_SOUND_VARIANT, WolfSoundVariant.NETWORK_CODEC, true), new Entry<>(RegistryKeys.PIG_VARIANT, PigVariant.NETWORK_CODEC, true), new Entry<>(RegistryKeys.FROG_VARIANT, FrogVariant.NETWORK_CODEC, true), new Entry<>(RegistryKeys.CAT_VARIANT, CatVariant.NETWORK_CODEC, true), new Entry<>(RegistryKeys.COW_VARIANT, CowVariant.NETWORK_CODEC, true), 
/*     */         new Entry<>(RegistryKeys.CHICKEN_VARIANT, ChickenVariant.NETWORK_CODEC, true), new Entry<>(RegistryKeys.PAINTING_VARIANT, PaintingVariant.CODEC, true), new Entry<>(RegistryKeys.DIMENSION_TYPE, DimensionType.CODEC), new Entry<>(RegistryKeys.DAMAGE_TYPE, DamageType.CODEC), new Entry<>(RegistryKeys.BANNER_PATTERN, BannerPattern.CODEC), new Entry<>(RegistryKeys.ENCHANTMENT, Enchantment.CODEC), new Entry<>(RegistryKeys.JUKEBOX_SONG, JukeboxSong.CODEC), new Entry<>(RegistryKeys.INSTRUMENT, Instrument.CODEC), new Entry<>(RegistryKeys.TEST_ENVIRONMENT, TestEnvironmentDefinition.CODEC), new Entry<>(RegistryKeys.TEST_INSTANCE, TestInstance.CODEC), 
/*     */         new Entry<>(RegistryKeys.DIALOG, Dialog.CODEC) });
/*     */   
/*     */   public static DynamicRegistryManager.Immutable loadFromResource(ResourceManager resourceManager, List<RegistryWrapper.Impl<?>> registries, List<Entry<?>> entries) {
/* 154 */     return load((loader, infoGetter) -> loader.loadFromResource(resourceManager, infoGetter), registries, entries);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DynamicRegistryManager.Immutable loadFromNetwork(Map<RegistryKey<? extends Registry<?>>, ElementsAndTags> data, ResourceFactory factory, List<RegistryWrapper.Impl<?>> registries, List<Entry<?>> entries) {
/* 163 */     return load((loader, infoGetter) -> loader.loadFromNetwork(map, resourceFactory, infoGetter), registries, entries);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static DynamicRegistryManager.Immutable load(RegistryLoadable loadable, List<RegistryWrapper.Impl<?>> registries, List<Entry<?>> entries) {
/* 169 */     Map<RegistryKey<?>, Exception> map = new HashMap<>();
/*     */     
/* 171 */     List<Loader<?>> list = (List<Loader<?>>)entries.stream().map(entry -> entry.getLoader(Lifecycle.stable(), map)).collect(Collectors.toUnmodifiableList());
/*     */     
/* 173 */     RegistryOps.RegistryInfoGetter registryInfoGetter = createInfoGetter(registries, list);
/* 174 */     list.forEach(loader -> registryLoadable.apply(loader, registryInfoGetter));
/* 175 */     list.forEach(loader -> {
/*     */           Registry<?> registry = loader.registry();
/*     */           
/*     */           try {
/*     */             registry.freeze();
/* 180 */           } catch (Exception exception) {
/*     */             map.put(registry.getKey(), exception);
/*     */           } 
/*     */           
/*     */           if (loader.data.requiredNonEmpty && registry.size() == 0) {
/*     */             map.put(registry.getKey(), new IllegalStateException("Registry must be non-empty: " + String.valueOf(registry.getKey().getValue())));
/*     */           }
/*     */         });
/* 188 */     if (!map.isEmpty()) {
/* 189 */       throw writeAndCreateLoadingException(map);
/*     */     }
/* 191 */     return (new DynamicRegistryManager.ImmutableImpl(list.stream().map(Loader::registry).toList())).toImmutable();
/*     */   }
/*     */ 
/*     */   
/*     */   private static RegistryOps.RegistryInfoGetter createInfoGetter(List<RegistryWrapper.Impl<?>> registries, List<Loader<?>> additionalRegistries) {
/* 196 */     Map<RegistryKey<? extends Registry<?>>, RegistryOps.RegistryInfo<?>> map = new HashMap<>();
/* 197 */     registries.forEach(registry -> map.put(registry.getKey(), createInfo(registry)));
/* 198 */     additionalRegistries.forEach(loader -> map.put(loader.registry.getKey(), createInfo(loader.registry)));
/* 199 */     return new RegistryOps.RegistryInfoGetter(map)
/*     */       {
/*     */         public <T> Optional<RegistryOps.RegistryInfo<T>> getRegistryInfo(RegistryKey<? extends Registry<? extends T>> registryRef) {
/* 202 */           return Optional.ofNullable((RegistryOps.RegistryInfo<T>)this.field_40851.get(registryRef));
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   private static <T> RegistryOps.RegistryInfo<T> createInfo(MutableRegistry<T> registry) {
/* 208 */     return new RegistryOps.RegistryInfo<>(registry, registry.createMutableRegistryLookup(), registry.getLifecycle());
/*     */   }
/*     */   
/*     */   private static <T> RegistryOps.RegistryInfo<T> createInfo(RegistryWrapper.Impl<T> registry) {
/* 212 */     return new RegistryOps.RegistryInfo<>(registry, registry, registry.getLifecycle());
/*     */   }
/*     */   
/*     */   private static CrashException writeAndCreateLoadingException(Map<RegistryKey<?>, Exception> exceptions) {
/* 216 */     writeLoadingError(exceptions);
/* 217 */     return createLoadingException(exceptions);
/*     */   }
/*     */   
/*     */   private static void writeLoadingError(Map<RegistryKey<?>, Exception> exceptions) {
/* 221 */     StringWriter stringWriter = new StringWriter();
/* 222 */     PrintWriter printWriter = new PrintWriter(stringWriter);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 227 */     Map<Identifier, Map<Identifier, Exception>> map = (Map<Identifier, Map<Identifier, Exception>>)exceptions.entrySet().stream().collect(Collectors.groupingBy(entry -> ((RegistryKey)entry.getKey()).getRegistry(), Collectors.toMap(entry -> ((RegistryKey)entry.getKey()).getValue(), Map.Entry::getValue)));
/*     */ 
/*     */     
/* 230 */     map.entrySet().stream().sorted(Map.Entry.comparingByKey()).forEach(entry -> {
/*     */           printWriter.printf("> Errors in registry %s:%n", new Object[] { entry.getKey() });
/*     */ 
/*     */           
/*     */           ((Map)entry.getValue()).entrySet().stream().sorted(Map.Entry.comparingByKey()).forEach(());
/*     */         });
/*     */     
/* 237 */     printWriter.flush();
/* 238 */     LOGGER.error("Registry loading errors:\n{}", stringWriter);
/*     */   }
/*     */   
/*     */   private static CrashException createLoadingException(Map<RegistryKey<?>, Exception> exceptions) {
/* 242 */     CrashReport crashReport = CrashReport.create(new IllegalStateException("Failed to load registries due to errors"), "Registry Loading");
/* 243 */     CrashReportSection crashReportSection = crashReport.addElement("Loading info");
/* 244 */     crashReportSection.add("Errors", () -> {
/*     */           StringBuilder stringBuilder = new StringBuilder();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           map.entrySet().stream().sorted(Map.Entry.comparingByKey(KEY_COMPARATOR)).forEach(());
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           return stringBuilder.toString();
/*     */         });
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 262 */     return new CrashException(crashReport);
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
/*     */   private static <E> void parseAndAdd(MutableRegistry<E> registry, Decoder<E> decoder, RegistryOps<JsonElement> ops, RegistryKey<E> key, Resource resource, RegistryEntryInfo entryInfo) throws IOException {
/* 275 */     Reader reader = resource.getReader();
/*     */ 
/*     */     
/*     */     try {
/*     */       JsonElement jsonElement = StrictJsonParser.parse(reader);
/*     */       
/*     */       DataResult<E> dataResult = decoder.parse((DynamicOps)ops, jsonElement);
/*     */       
/*     */       E object = (E)dataResult.getOrThrow();
/*     */       
/*     */       registry.add(key, object, entryInfo);
/*     */       
/* 287 */       if (reader != null) reader.close(); 
/*     */     } catch (Throwable throwable) {
/*     */       if (reader != null)
/*     */         try {
/*     */           reader.close();
/*     */         } catch (Throwable throwable1) {
/*     */           throwable.addSuppressed(throwable1);
/*     */         }  
/*     */       throw throwable;
/*     */     } 
/*     */   }
/*     */   static <E> void loadFromResource(ResourceManager resourceManager, RegistryOps.RegistryInfoGetter infoGetter, MutableRegistry<E> registry, Decoder<E> elementDecoder, Map<RegistryKey<?>, Exception> errors) {
/* 299 */     ResourceFinder resourceFinder = ResourceFinder.json(registry.getKey());
/* 300 */     RegistryOps<JsonElement> registryOps = RegistryOps.of((DynamicOps<JsonElement>)JsonOps.INSTANCE, infoGetter);
/*     */     
/* 302 */     for (Map.Entry<Identifier, Resource> entry : (Iterable<Map.Entry<Identifier, Resource>>)resourceFinder.findResources(resourceManager).entrySet()) {
/* 303 */       Identifier identifier = entry.getKey();
/* 304 */       RegistryKey<E> registryKey = RegistryKey.of(registry.getKey(), resourceFinder.toResourceId(identifier));
/* 305 */       Resource resource = entry.getValue();
/* 306 */       RegistryEntryInfo registryEntryInfo = RESOURCE_ENTRY_INFO_GETTER.apply(resource.getKnownPackInfo());
/*     */       
/*     */       try {
/* 309 */         parseAndAdd(registry, elementDecoder, registryOps, registryKey, resource, registryEntryInfo);
/* 310 */       } catch (Exception exception) {
/* 311 */         errors.put(registryKey, new IllegalStateException(String.format(Locale.ROOT, "Failed to parse %s from pack %s", new Object[] { identifier, resource.getPackId() }), exception));
/*     */       } 
/*     */     } 
/*     */     
/* 315 */     TagGroupLoader.loadInitial(resourceManager, registry);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   static <E> void loadFromNetwork(Map<RegistryKey<? extends Registry<?>>, ElementsAndTags> data, ResourceFactory factory, RegistryOps.RegistryInfoGetter infoGetter, MutableRegistry<E> registry, Decoder<E> decoder, Map<RegistryKey<?>, Exception> loadingErrors) {
/* 326 */     ElementsAndTags elementsAndTags = data.get(registry.getKey());
/* 327 */     if (elementsAndTags == null)
/* 328 */       return;  RegistryOps<NbtElement> registryOps = RegistryOps.of((DynamicOps<NbtElement>)NbtOps.INSTANCE, infoGetter);
/* 329 */     RegistryOps<JsonElement> registryOps2 = RegistryOps.of((DynamicOps<JsonElement>)JsonOps.INSTANCE, infoGetter);
/* 330 */     ResourceFinder resourceFinder = ResourceFinder.json(registry.getKey());
/*     */     
/* 332 */     for (SerializableRegistries.SerializedRegistryEntry serializedRegistryEntry : elementsAndTags.elements) {
/* 333 */       RegistryKey<E> registryKey = RegistryKey.of(registry.getKey(), serializedRegistryEntry.id());
/* 334 */       Optional<NbtElement> optional = serializedRegistryEntry.data();
/* 335 */       if (optional.isPresent()) {
/*     */         try {
/* 337 */           DataResult<E> dataResult = decoder.parse((DynamicOps)registryOps, optional.get());
/* 338 */           E object = (E)dataResult.getOrThrow();
/* 339 */           registry.add(registryKey, object, EXPERIMENTAL_ENTRY_INFO);
/* 340 */         } catch (Exception exception) {
/* 341 */           loadingErrors.put(registryKey, new IllegalStateException(String.format(Locale.ROOT, "Failed to parse value %s from server", new Object[] { optional.get() }), exception));
/*     */         }  continue;
/*     */       } 
/* 344 */       Identifier identifier = resourceFinder.toResourcePath(serializedRegistryEntry.id());
/*     */       
/*     */       try {
/* 347 */         Resource resource = factory.getResourceOrThrow(identifier);
/* 348 */         parseAndAdd(registry, decoder, registryOps2, registryKey, resource, EXPERIMENTAL_ENTRY_INFO);
/* 349 */       } catch (Exception exception2) {
/* 350 */         loadingErrors.put(registryKey, new IllegalStateException("Failed to parse local data", exception2));
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 355 */     TagGroupLoader.loadFromNetwork(elementsAndTags.tags, registry);
/*     */   }
/*     */   static {
/*     */     RESOURCE_ENTRY_INFO_GETTER = Util.memoize(knownPacks -> {
/*     */           Lifecycle lifecycle = knownPacks.map(VersionedIdentifier::isVanilla).map(()).orElse(Lifecycle.experimental());
/*     */           return (Function)new RegistryEntryInfo(knownPacks, lifecycle);
/*     */         });
/*     */   }
/*     */   public static final class Entry<T> extends Record { private final RegistryKey<? extends Registry<T>> key; final Codec<T> elementCodec; final boolean requiredNonEmpty;
/*     */     
/* 365 */     Entry(RegistryKey<? extends Registry<T>> key, Codec<T> codec) { this(key, codec, false); }
/*     */     public Entry(RegistryKey<? extends Registry<T>> registryKey, Codec<T> codec, boolean bl) { this.key = registryKey;
/*     */       this.elementCodec = codec;
/*     */       this.requiredNonEmpty = bl; }
/* 369 */     RegistryLoader.Loader<T> getLoader(Lifecycle lifecycle, Map<RegistryKey<?>, Exception> errors) { MutableRegistry<T> mutableRegistry = new SimpleRegistry<>(this.key, lifecycle);
/* 370 */       return new RegistryLoader.Loader<>(this, mutableRegistry, errors); }
/*     */     public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/registry/RegistryLoader$Entry;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryLoader$Entry;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryLoader$Entry<TT;>; }
/*     */     public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/RegistryLoader$Entry;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryLoader$Entry;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryLoader$Entry<TT;>; }
/*     */     public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/registry/RegistryLoader$Entry;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/registry/RegistryLoader$Entry;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/registry/RegistryLoader$Entry<TT;>; }
/* 374 */     public void addToCloner(BiConsumer<RegistryKey<? extends Registry<T>>, Codec<T>> callback) { callback.accept(this.key, this.elementCodec); } public RegistryKey<? extends Registry<T>> key() {
/*     */       return this.key;
/*     */     } public Codec<T> elementCodec() {
/*     */       return this.elementCodec;
/*     */     } public boolean requiredNonEmpty() {
/*     */       return this.requiredNonEmpty;
/*     */     } } private static final class Loader<T> extends Record { final RegistryLoader.Entry<T> data; public void loadFromResource(ResourceManager resourceManager, RegistryOps.RegistryInfoGetter infoGetter) {
/* 381 */       RegistryLoader.loadFromResource(resourceManager, infoGetter, this.registry, (Decoder<T>)this.data.elementCodec, this.loadingErrors);
/*     */     } final MutableRegistry<T> registry; private final Map<RegistryKey<?>, Exception> loadingErrors; Loader(RegistryLoader.Entry<T> entry, MutableRegistry<T> mutableRegistry, Map<RegistryKey<?>, Exception> map) {
/*     */       this.data = entry;
/*     */       this.registry = mutableRegistry;
/*     */       this.loadingErrors = map;
/*     */     } public void loadFromNetwork(Map<RegistryKey<? extends Registry<?>>, RegistryLoader.ElementsAndTags> data, ResourceFactory factory, RegistryOps.RegistryInfoGetter infoGetter) {
/* 387 */       RegistryLoader.loadFromNetwork(data, factory, infoGetter, this.registry, (Decoder<T>)this.data.elementCodec, this.loadingErrors);
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/registry/RegistryLoader$Loader;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryLoader$Loader;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryLoader$Loader<TT;>;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/RegistryLoader$Loader;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryLoader$Loader;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryLoader$Loader<TT;>;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/registry/RegistryLoader$Loader;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/registry/RegistryLoader$Loader;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */       // Local variable type table:
/*     */       //   start	length	slot	name	signature
/*     */       //   0	8	0	this	Lnet/minecraft/registry/RegistryLoader$Loader<TT;>;
/*     */     }
/*     */     
/*     */     public RegistryLoader.Entry<T> data() {
/*     */       return this.data;
/*     */     }
/*     */     
/*     */     public MutableRegistry<T> registry() {
/*     */       return this.registry;
/*     */     }
/*     */     
/*     */     public Map<RegistryKey<?>, Exception> loadingErrors() {
/*     */       return this.loadingErrors;
/*     */     } }
/*     */ 
/*     */   
/*     */   @FunctionalInterface
/*     */   private static interface RegistryLoadable {
/*     */     void apply(RegistryLoader.Loader<?> param1Loader, RegistryOps.RegistryInfoGetter param1RegistryInfoGetter);
/*     */   }
/*     */   
/*     */   public static final class ElementsAndTags extends Record {
/*     */     final List<SerializableRegistries.SerializedRegistryEntry> elements;
/*     */     final TagPacketSerializer.Serialized tags;
/*     */     
/*     */     public ElementsAndTags(List<SerializableRegistries.SerializedRegistryEntry> list, TagPacketSerializer.Serialized serialized) {
/*     */       this.elements = list;
/*     */       this.tags = serialized;
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/registry/RegistryLoader$ElementsAndTags;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryLoader$ElementsAndTags;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/registry/RegistryLoader$ElementsAndTags;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/registry/RegistryLoader$ElementsAndTags;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/registry/RegistryLoader$ElementsAndTags;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/registry/RegistryLoader$ElementsAndTags;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public List<SerializableRegistries.SerializedRegistryEntry> elements() {
/*     */       return this.elements;
/*     */     }
/*     */     
/*     */     public TagPacketSerializer.Serialized tags() {
/*     */       return this.tags;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\RegistryLoader.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */