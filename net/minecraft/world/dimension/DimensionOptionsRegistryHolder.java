/*     */ package net.minecraft.world.dimension;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.Lifecycle;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.Function;
/*     */ import java.util.stream.Collectors;
/*     */ import java.util.stream.Stream;
/*     */ import net.minecraft.registry.DynamicRegistryManager;
/*     */ import net.minecraft.registry.MutableRegistry;
/*     */ import net.minecraft.registry.Registry;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.SimpleRegistry;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryInfo;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.biome.source.BiomeSource;
/*     */ import net.minecraft.world.biome.source.MultiNoiseBiomeSource;
/*     */ import net.minecraft.world.biome.source.MultiNoiseBiomeSourceParameterLists;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ import net.minecraft.world.level.LevelProperties;
/*     */ 
/*     */ public final class DimensionOptionsRegistryHolder
/*     */   extends Record {
/*     */   private final Map<RegistryKey<DimensionOptions>, DimensionOptions> dimensions;
/*     */   public static final MapCodec<DimensionOptionsRegistryHolder> CODEC;
/*  39 */   private static final Set<RegistryKey<DimensionOptions>> VANILLA_KEYS = (Set<RegistryKey<DimensionOptions>>)ImmutableSet.of(DimensionOptions.OVERWORLD, DimensionOptions.NETHER, DimensionOptions.END); private static final int VANILLA_KEY_COUNT = VANILLA_KEYS.size(); static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)Codec.unboundedMap(RegistryKey.createCodec(RegistryKeys.DIMENSION), DimensionOptions.CODEC).fieldOf("dimensions").forGetter(DimensionOptionsRegistryHolder::dimensions)).apply((Applicative)instance, instance.stable(DimensionOptionsRegistryHolder::new))); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public DimensionOptionsRegistryHolder(Map<RegistryKey<DimensionOptions>, DimensionOptions> map) {
/*  52 */     DimensionOptions dimensionOptions = map.get(DimensionOptions.OVERWORLD);
/*  53 */     if (dimensionOptions == null) {
/*  54 */       throw new IllegalStateException("Overworld settings missing");
/*     */     }
/*  56 */     this.dimensions = map;
/*     */   }
/*     */ 
/*     */   
/*     */   public DimensionOptionsRegistryHolder(Registry<DimensionOptions> dimensionOptionsRegistry) {
/*  61 */     this((Map<RegistryKey<DimensionOptions>, DimensionOptions>)dimensionOptionsRegistry
/*  62 */         .streamEntries().collect(Collectors.toMap(RegistryEntry.Reference::registryKey, RegistryEntry.Reference::value)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Stream<RegistryKey<DimensionOptions>> streamAll(Stream<RegistryKey<DimensionOptions>> otherKeys) {
/*  68 */     return Stream.concat(VANILLA_KEYS.stream(), otherKeys.filter(key -> !VANILLA_KEYS.contains(key)));
/*     */   }
/*     */   
/*     */   public DimensionOptionsRegistryHolder with(RegistryWrapper.WrapperLookup registries, ChunkGenerator chunkGenerator) {
/*  72 */     RegistryWrapper.Impl impl = registries.getOrThrow(RegistryKeys.DIMENSION_TYPE);
/*  73 */     Map<RegistryKey<DimensionOptions>, DimensionOptions> map = createRegistry((RegistryWrapper<DimensionType>)impl, this.dimensions, chunkGenerator);
/*  74 */     return new DimensionOptionsRegistryHolder(map);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Map<RegistryKey<DimensionOptions>, DimensionOptions> createRegistry(RegistryWrapper<DimensionType> dimensionTypeRegistry, Map<RegistryKey<DimensionOptions>, DimensionOptions> dimensionOptions, ChunkGenerator chunkGenerator) {
/*  80 */     DimensionOptions dimensionOptions2 = dimensionOptions.get(DimensionOptions.OVERWORLD);
/*  81 */     RegistryEntry<DimensionType> registryEntry = (dimensionOptions2 == null) ? (RegistryEntry<DimensionType>)dimensionTypeRegistry.getOrThrow(DimensionTypes.OVERWORLD) : dimensionOptions2.dimensionTypeEntry();
/*     */ 
/*     */     
/*  84 */     return createRegistry(dimensionOptions, registryEntry, chunkGenerator);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Map<RegistryKey<DimensionOptions>, DimensionOptions> createRegistry(Map<RegistryKey<DimensionOptions>, DimensionOptions> dimensionOptions, RegistryEntry<DimensionType> overworld, ChunkGenerator chunkGenerator) {
/*  90 */     ImmutableMap.Builder<RegistryKey<DimensionOptions>, DimensionOptions> builder = ImmutableMap.builder();
/*  91 */     builder.putAll(dimensionOptions);
/*  92 */     builder.put(DimensionOptions.OVERWORLD, new DimensionOptions(overworld, chunkGenerator));
/*  93 */     return (Map<RegistryKey<DimensionOptions>, DimensionOptions>)builder.buildKeepingLast();
/*     */   }
/*     */   
/*     */   public ChunkGenerator getChunkGenerator() {
/*  97 */     DimensionOptions dimensionOptions = this.dimensions.get(DimensionOptions.OVERWORLD);
/*  98 */     if (dimensionOptions == null) {
/*  99 */       throw new IllegalStateException("Overworld settings missing");
/*     */     }
/* 101 */     return dimensionOptions.chunkGenerator();
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<DimensionOptions> getOrEmpty(RegistryKey<DimensionOptions> key) {
/* 106 */     return Optional.ofNullable(this.dimensions.get(key));
/*     */   }
/*     */   
/*     */   public ImmutableSet<RegistryKey<World>> getWorldKeys() {
/* 110 */     return (ImmutableSet<RegistryKey<World>>)dimensions().keySet().stream().map(RegistryKeys::toWorldKey).collect(ImmutableSet.toImmutableSet());
/*     */   }
/*     */   
/*     */   public boolean isDebug() {
/* 114 */     return getChunkGenerator() instanceof net.minecraft.world.gen.chunk.DebugChunkGenerator;
/*     */   }
/*     */   
/*     */   private static LevelProperties.SpecialProperty getSpecialProperty(Registry<DimensionOptions> dimensionOptionsRegistry) {
/* 118 */     return dimensionOptionsRegistry.getOptionalValue(DimensionOptions.OVERWORLD).map(overworldEntry -> {
/*     */           ChunkGenerator chunkGenerator = overworldEntry.chunkGenerator();
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           return (chunkGenerator instanceof net.minecraft.world.gen.chunk.DebugChunkGenerator) ? LevelProperties.SpecialProperty.DEBUG : ((chunkGenerator instanceof net.minecraft.world.gen.chunk.FlatChunkGenerator) ? LevelProperties.SpecialProperty.FLAT : LevelProperties.SpecialProperty.NONE);
/* 125 */         }).orElse(LevelProperties.SpecialProperty.NONE);
/*     */   }
/*     */   
/*     */   static Lifecycle getLifecycle(RegistryKey<DimensionOptions> key, DimensionOptions dimensionOptions) {
/* 129 */     return isVanilla(key, dimensionOptions) ? Lifecycle.stable() : Lifecycle.experimental();
/*     */   }
/*     */   
/*     */   private static boolean isVanilla(RegistryKey<DimensionOptions> key, DimensionOptions dimensionOptions) {
/* 133 */     if (key == DimensionOptions.OVERWORLD)
/* 134 */       return isOverworldVanilla(dimensionOptions); 
/* 135 */     if (key == DimensionOptions.NETHER) {
/* 136 */       return isNetherVanilla(dimensionOptions);
/*     */     }
/* 138 */     return (key == DimensionOptions.END) ? isTheEndVanilla(dimensionOptions) : false;
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean isOverworldVanilla(DimensionOptions dimensionOptions) {
/* 143 */     RegistryEntry<DimensionType> registryEntry = dimensionOptions.dimensionTypeEntry();
/* 144 */     if (!registryEntry.matchesKey(DimensionTypes.OVERWORLD) && !registryEntry.matchesKey(DimensionTypes.OVERWORLD_CAVES)) {
/* 145 */       return false;
/*     */     }
/* 147 */     BiomeSource biomeSource = dimensionOptions.chunkGenerator().getBiomeSource(); if (biomeSource instanceof MultiNoiseBiomeSource) { MultiNoiseBiomeSource multiNoiseBiomeSource = (MultiNoiseBiomeSource)biomeSource;
/* 148 */       if (!multiNoiseBiomeSource.matchesInstance(MultiNoiseBiomeSourceParameterLists.OVERWORLD)) return false;  }  return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean isNetherVanilla(DimensionOptions dimensionOptions) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: invokevirtual dimensionTypeEntry : ()Lnet/minecraft/registry/entry/RegistryEntry;
/*     */     //   4: getstatic net/minecraft/world/dimension/DimensionTypes.THE_NETHER : Lnet/minecraft/registry/RegistryKey;
/*     */     //   7: invokeinterface matchesKey : (Lnet/minecraft/registry/RegistryKey;)Z
/*     */     //   12: ifeq -> 73
/*     */     //   15: aload_0
/*     */     //   16: invokevirtual chunkGenerator : ()Lnet/minecraft/world/gen/chunk/ChunkGenerator;
/*     */     //   19: astore_3
/*     */     //   20: aload_3
/*     */     //   21: instanceof net/minecraft/world/gen/chunk/NoiseChunkGenerator
/*     */     //   24: ifeq -> 73
/*     */     //   27: aload_3
/*     */     //   28: checkcast net/minecraft/world/gen/chunk/NoiseChunkGenerator
/*     */     //   31: astore_2
/*     */     //   32: aload_2
/*     */     //   33: getstatic net/minecraft/world/gen/chunk/ChunkGeneratorSettings.NETHER : Lnet/minecraft/registry/RegistryKey;
/*     */     //   36: invokevirtual matchesSettings : (Lnet/minecraft/registry/RegistryKey;)Z
/*     */     //   39: ifeq -> 73
/*     */     //   42: aload_2
/*     */     //   43: invokevirtual getBiomeSource : ()Lnet/minecraft/world/biome/source/BiomeSource;
/*     */     //   46: astore_3
/*     */     //   47: aload_3
/*     */     //   48: instanceof net/minecraft/world/biome/source/MultiNoiseBiomeSource
/*     */     //   51: ifeq -> 73
/*     */     //   54: aload_3
/*     */     //   55: checkcast net/minecraft/world/biome/source/MultiNoiseBiomeSource
/*     */     //   58: astore_1
/*     */     //   59: aload_1
/*     */     //   60: getstatic net/minecraft/world/biome/source/MultiNoiseBiomeSourceParameterLists.NETHER : Lnet/minecraft/registry/RegistryKey;
/*     */     //   63: invokevirtual matchesInstance : (Lnet/minecraft/registry/RegistryKey;)Z
/*     */     //   66: ifeq -> 73
/*     */     //   69: iconst_1
/*     */     //   70: goto -> 74
/*     */     //   73: iconst_0
/*     */     //   74: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #157	-> 0
/*     */     //   #153	-> 1
/*     */     //   #154	-> 15
/*     */     //   #155	-> 36
/*     */     //   #156	-> 42
/*     */     //   #157	-> 63
/*     */     //   #153	-> 74
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	75	0	dimensionOptions	Lnet/minecraft/world/dimension/DimensionOptions;
/*     */     //   32	41	2	noiseChunkGenerator	Lnet/minecraft/world/gen/chunk/NoiseChunkGenerator;
/*     */     //   59	14	1	multiNoiseBiomeSource	Lnet/minecraft/world/biome/source/MultiNoiseBiomeSource;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean isTheEndVanilla(DimensionOptions dimensionOptions) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: invokevirtual dimensionTypeEntry : ()Lnet/minecraft/registry/entry/RegistryEntry;
/*     */     //   4: getstatic net/minecraft/world/dimension/DimensionTypes.THE_END : Lnet/minecraft/registry/RegistryKey;
/*     */     //   7: invokeinterface matchesKey : (Lnet/minecraft/registry/RegistryKey;)Z
/*     */     //   12: ifeq -> 56
/*     */     //   15: aload_0
/*     */     //   16: invokevirtual chunkGenerator : ()Lnet/minecraft/world/gen/chunk/ChunkGenerator;
/*     */     //   19: astore_2
/*     */     //   20: aload_2
/*     */     //   21: instanceof net/minecraft/world/gen/chunk/NoiseChunkGenerator
/*     */     //   24: ifeq -> 56
/*     */     //   27: aload_2
/*     */     //   28: checkcast net/minecraft/world/gen/chunk/NoiseChunkGenerator
/*     */     //   31: astore_1
/*     */     //   32: aload_1
/*     */     //   33: getstatic net/minecraft/world/gen/chunk/ChunkGeneratorSettings.END : Lnet/minecraft/registry/RegistryKey;
/*     */     //   36: invokevirtual matchesSettings : (Lnet/minecraft/registry/RegistryKey;)Z
/*     */     //   39: ifeq -> 56
/*     */     //   42: aload_1
/*     */     //   43: invokevirtual getBiomeSource : ()Lnet/minecraft/world/biome/source/BiomeSource;
/*     */     //   46: instanceof net/minecraft/world/biome/source/TheEndBiomeSource
/*     */     //   49: ifeq -> 56
/*     */     //   52: iconst_1
/*     */     //   53: goto -> 57
/*     */     //   56: iconst_0
/*     */     //   57: ireturn
/*     */     // Line number table:
/*     */     //   Java source line number -> byte code offset
/*     */     //   #164	-> 0
/*     */     //   #161	-> 1
/*     */     //   #162	-> 15
/*     */     //   #163	-> 36
/*     */     //   #164	-> 43
/*     */     //   #161	-> 57
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	58	0	dimensionOptions	Lnet/minecraft/world/dimension/DimensionOptions;
/*     */     //   32	24	1	noiseChunkGenerator	Lnet/minecraft/world/gen/chunk/NoiseChunkGenerator;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public DimensionsConfig toConfig(Registry<DimensionOptions> existingRegistry) {
/* 168 */     Stream<RegistryKey<DimensionOptions>> stream = Stream.<RegistryKey<DimensionOptions>>concat(existingRegistry.getKeys().stream(), this.dimensions.keySet().stream()).distinct();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 177 */     List<Entry> list = new ArrayList<>();
/* 178 */     streamAll(stream).forEach(key -> registry.getOptionalValue(key).or(()).ifPresent(()));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 184 */     Lifecycle lifecycle = (list.size() == VANILLA_KEY_COUNT) ? Lifecycle.stable() : Lifecycle.experimental();
/* 185 */     SimpleRegistry simpleRegistry = new SimpleRegistry(RegistryKeys.DIMENSION, lifecycle);
/* 186 */     list.forEach(entry -> mutableRegistry.add(entry.key, entry.value, entry.toEntryInfo()));
/* 187 */     Registry<DimensionOptions> registry = simpleRegistry.freeze();
/* 188 */     LevelProperties.SpecialProperty specialProperty = getSpecialProperty(registry);
/* 189 */     return new DimensionsConfig(registry.freeze(), specialProperty);
/*     */   }
/*     */   static final class Entry extends Record {
/*     */     final RegistryKey<DimensionOptions> key; final DimensionOptions value; Entry(RegistryKey<DimensionOptions> registryKey, DimensionOptions dimensionOptions) { this.key = registryKey; this.value = dimensionOptions; } RegistryEntryInfo toEntryInfo() { return new RegistryEntryInfo(Optional.empty(), DimensionOptionsRegistryHolder.getLifecycle(this.key, this.value)); } public final String toString() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/dimension/DimensionOptionsRegistryHolder$Entry;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/dimension/DimensionOptionsRegistryHolder$Entry; } public final int hashCode() { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/dimension/DimensionOptionsRegistryHolder$Entry;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/dimension/DimensionOptionsRegistryHolder$Entry; } public final boolean equals(Object object) { // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/dimension/DimensionOptionsRegistryHolder$Entry;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/dimension/DimensionOptionsRegistryHolder$Entry;
/*     */       //   0	8	1	object	Ljava/lang/Object; } public RegistryKey<DimensionOptions> key() { return this.key; } public DimensionOptions value() { return this.value; }
/*     */   } public final String toString() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/dimension/DimensionOptionsRegistryHolder;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/world/dimension/DimensionOptionsRegistryHolder; } public final int hashCode() { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/dimension/DimensionOptionsRegistryHolder;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/world/dimension/DimensionOptionsRegistryHolder; } public final boolean equals(Object object) { // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/dimension/DimensionOptionsRegistryHolder;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/world/dimension/DimensionOptionsRegistryHolder;
/*     */     //   0	8	1	object	Ljava/lang/Object; } public Map<RegistryKey<DimensionOptions>, DimensionOptions> dimensions() { return this.dimensions; } public static final class DimensionsConfig extends Record {
/* 194 */     private final Registry<DimensionOptions> dimensions; public Lifecycle getLifecycle() { return this.dimensions.getLifecycle(); } private final LevelProperties.SpecialProperty specialWorldProperty; public DimensionsConfig(Registry<DimensionOptions> registry, LevelProperties.SpecialProperty specialProperty) {
/*     */       this.dimensions = registry;
/*     */       this.specialWorldProperty = specialProperty;
/*     */     } public DynamicRegistryManager.Immutable toDynamicRegistryManager() {
/* 198 */       return (new DynamicRegistryManager.ImmutableImpl(List.of(this.dimensions))).toImmutable();
/*     */     }
/*     */     
/*     */     public final String toString() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> toString : (Lnet/minecraft/world/dimension/DimensionOptionsRegistryHolder$DimensionsConfig;)Ljava/lang/String;
/*     */       //   6: areturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/dimension/DimensionOptionsRegistryHolder$DimensionsConfig;
/*     */     }
/*     */     
/*     */     public final int hashCode() {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/dimension/DimensionOptionsRegistryHolder$DimensionsConfig;)I
/*     */       //   6: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	7	0	this	Lnet/minecraft/world/dimension/DimensionOptionsRegistryHolder$DimensionsConfig;
/*     */     }
/*     */     
/*     */     public final boolean equals(Object object) {
/*     */       // Byte code:
/*     */       //   0: aload_0
/*     */       //   1: aload_1
/*     */       //   2: <illegal opcode> equals : (Lnet/minecraft/world/dimension/DimensionOptionsRegistryHolder$DimensionsConfig;Ljava/lang/Object;)Z
/*     */       //   7: ireturn
/*     */       // Local variable table:
/*     */       //   start	length	slot	name	descriptor
/*     */       //   0	8	0	this	Lnet/minecraft/world/dimension/DimensionOptionsRegistryHolder$DimensionsConfig;
/*     */       //   0	8	1	object	Ljava/lang/Object;
/*     */     }
/*     */     
/*     */     public Registry<DimensionOptions> dimensions() {
/*     */       return this.dimensions;
/*     */     }
/*     */     
/*     */     public LevelProperties.SpecialProperty specialWorldProperty() {
/*     */       return this.specialWorldProperty;
/*     */     }
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\dimension\DimensionOptionsRegistryHolder.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */