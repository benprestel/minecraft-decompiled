/*     */ package net.minecraft.world.gen;
/*     */ 
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.registry.Registerable;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryWrapper;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.structure.StructureSet;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.biome.BiomeKeys;
/*     */ import net.minecraft.world.biome.source.BiomeSource;
/*     */ import net.minecraft.world.biome.source.FixedBiomeSource;
/*     */ import net.minecraft.world.biome.source.MultiNoiseBiomeSource;
/*     */ import net.minecraft.world.biome.source.MultiNoiseBiomeSourceParameterList;
/*     */ import net.minecraft.world.biome.source.MultiNoiseBiomeSourceParameterLists;
/*     */ import net.minecraft.world.biome.source.TheEndBiomeSource;
/*     */ import net.minecraft.world.dimension.DimensionOptions;
/*     */ import net.minecraft.world.dimension.DimensionOptionsRegistryHolder;
/*     */ import net.minecraft.world.dimension.DimensionType;
/*     */ import net.minecraft.world.dimension.DimensionTypes;
/*     */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*     */ import net.minecraft.world.gen.chunk.ChunkGeneratorSettings;
/*     */ import net.minecraft.world.gen.chunk.DebugChunkGenerator;
/*     */ import net.minecraft.world.gen.chunk.FlatChunkGenerator;
/*     */ import net.minecraft.world.gen.chunk.FlatChunkGeneratorConfig;
/*     */ import net.minecraft.world.gen.chunk.NoiseChunkGenerator;
/*     */ import net.minecraft.world.gen.feature.PlacedFeature;
/*     */ 
/*     */ public class WorldPresets {
/*     */   public static final RegistryKey<WorldPreset> DEFAULT = of("normal");
/*     */   public static final RegistryKey<WorldPreset> FLAT = of("flat");
/*     */   public static final RegistryKey<WorldPreset> LARGE_BIOMES = of("large_biomes");
/*     */   public static final RegistryKey<WorldPreset> AMPLIFIED = of("amplified");
/*     */   public static final RegistryKey<WorldPreset> SINGLE_BIOME_SURFACE = of("single_biome_surface");
/*     */   public static final RegistryKey<WorldPreset> DEBUG_ALL_BLOCK_STATES = of("debug_all_block_states");
/*     */   
/*     */   public static void bootstrap(Registerable<WorldPreset> presetRegisterable) {
/*  42 */     (new Registrar(presetRegisterable)).bootstrap();
/*     */   }
/*     */   
/*     */   private static RegistryKey<WorldPreset> of(String id) {
/*  46 */     return RegistryKey.of(RegistryKeys.WORLD_PRESET, Identifier.ofVanilla(id));
/*     */   }
/*     */ 
/*     */   
/*     */   public static Optional<RegistryKey<WorldPreset>> getWorldPreset(DimensionOptionsRegistryHolder registry) {
/*  51 */     return registry.getOrEmpty(DimensionOptions.OVERWORLD).flatMap(overworld -> {
/*     */           // Byte code:
/*     */           //   0: aload_0
/*     */           //   1: invokevirtual chunkGenerator : ()Lnet/minecraft/world/gen/chunk/ChunkGenerator;
/*     */           //   4: dup
/*     */           //   5: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
/*     */           //   8: pop
/*     */           //   9: astore_1
/*     */           //   10: iconst_0
/*     */           //   11: istore_2
/*     */           //   12: aload_1
/*     */           //   13: iload_2
/*     */           //   14: <illegal opcode> typeSwitch : (Ljava/lang/Object;I)I
/*     */           //   19: tableswitch default -> 88, 0 -> 44, 1 -> 58, 2 -> 73
/*     */           //   44: aload_1
/*     */           //   45: checkcast net/minecraft/world/gen/chunk/FlatChunkGenerator
/*     */           //   48: astore_3
/*     */           //   49: getstatic net/minecraft/world/gen/WorldPresets.FLAT : Lnet/minecraft/registry/RegistryKey;
/*     */           //   52: invokestatic of : (Ljava/lang/Object;)Ljava/util/Optional;
/*     */           //   55: goto -> 91
/*     */           //   58: aload_1
/*     */           //   59: checkcast net/minecraft/world/gen/chunk/DebugChunkGenerator
/*     */           //   62: astore #4
/*     */           //   64: getstatic net/minecraft/world/gen/WorldPresets.DEBUG_ALL_BLOCK_STATES : Lnet/minecraft/registry/RegistryKey;
/*     */           //   67: invokestatic of : (Ljava/lang/Object;)Ljava/util/Optional;
/*     */           //   70: goto -> 91
/*     */           //   73: aload_1
/*     */           //   74: checkcast net/minecraft/world/gen/chunk/NoiseChunkGenerator
/*     */           //   77: astore #5
/*     */           //   79: getstatic net/minecraft/world/gen/WorldPresets.DEFAULT : Lnet/minecraft/registry/RegistryKey;
/*     */           //   82: invokestatic of : (Ljava/lang/Object;)Ljava/util/Optional;
/*     */           //   85: goto -> 91
/*     */           //   88: invokestatic empty : ()Ljava/util/Optional;
/*     */           //   91: areturn
/*     */           // Line number table:
/*     */           //   Java source line number -> byte code offset
/*     */           //   #51	-> 0
/*     */           //   #52	-> 44
/*     */           //   #53	-> 58
/*     */           //   #51	-> 73
/*     */           //   #55	-> 88
/*     */           //   #51	-> 91
/*     */           // Local variable table:
/*     */           //   start	length	slot	name	descriptor
/*     */           //   0	92	0	overworld	Lnet/minecraft/world/dimension/DimensionOptions;
/*     */           //   10	81	1	chunkGenerator	Lnet/minecraft/world/gen/chunk/ChunkGenerator;
/*     */           //   12	79	2	i	I
/*     */           //   49	9	3	flatChunkGenerator	Lnet/minecraft/world/gen/chunk/FlatChunkGenerator;
/*     */           //   64	9	4	debugChunkGenerator	Lnet/minecraft/world/gen/chunk/DebugChunkGenerator;
/*     */           //   79	9	5	noiseChunkGenerator	Lnet/minecraft/world/gen/chunk/NoiseChunkGenerator;
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static DimensionOptionsRegistryHolder createDemoOptions(RegistryWrapper.WrapperLookup registries) {
/*  61 */     return ((WorldPreset)registries.getOrThrow(RegistryKeys.WORLD_PRESET).getOrThrow(DEFAULT).value()).createDimensionsRegistryHolder();
/*     */   }
/*     */   
/*     */   public static DimensionOptions getDefaultOverworldOptions(RegistryWrapper.WrapperLookup registries) {
/*  65 */     return ((WorldPreset)registries.getOrThrow(RegistryKeys.WORLD_PRESET).getOrThrow(DEFAULT).value()).getOverworld().orElseThrow();
/*     */   }
/*     */ 
/*     */   
/*     */   private static class Registrar
/*     */   {
/*     */     private final Registerable<WorldPreset> presetRegisterable;
/*     */     
/*     */     private final RegistryEntryLookup<ChunkGeneratorSettings> chunkGeneratorSettingsLookup;
/*     */     
/*     */     private final RegistryEntryLookup<Biome> biomeLookup;
/*     */     private final RegistryEntryLookup<PlacedFeature> featureLookup;
/*     */     private final RegistryEntryLookup<StructureSet> structureSetLookup;
/*     */     private final RegistryEntryLookup<MultiNoiseBiomeSourceParameterList> multiNoisePresetLookup;
/*     */     private final RegistryEntry<DimensionType> overworldDimensionType;
/*     */     private final DimensionOptions netherDimensionOptions;
/*     */     private final DimensionOptions endDimensionOptions;
/*     */     
/*     */     Registrar(Registerable<WorldPreset> presetRegisterable) {
/*  84 */       this.presetRegisterable = presetRegisterable;
/*  85 */       RegistryEntryLookup<DimensionType> registryEntryLookup = presetRegisterable.getRegistryLookup(RegistryKeys.DIMENSION_TYPE);
/*  86 */       this.chunkGeneratorSettingsLookup = presetRegisterable.getRegistryLookup(RegistryKeys.CHUNK_GENERATOR_SETTINGS);
/*  87 */       this.biomeLookup = presetRegisterable.getRegistryLookup(RegistryKeys.BIOME);
/*  88 */       this.featureLookup = presetRegisterable.getRegistryLookup(RegistryKeys.PLACED_FEATURE);
/*  89 */       this.structureSetLookup = presetRegisterable.getRegistryLookup(RegistryKeys.STRUCTURE_SET);
/*  90 */       this.multiNoisePresetLookup = presetRegisterable.getRegistryLookup(RegistryKeys.MULTI_NOISE_BIOME_SOURCE_PARAMETER_LIST);
/*  91 */       this.overworldDimensionType = (RegistryEntry<DimensionType>)registryEntryLookup.getOrThrow(DimensionTypes.OVERWORLD);
/*  92 */       RegistryEntry.Reference reference1 = registryEntryLookup.getOrThrow(DimensionTypes.THE_NETHER);
/*  93 */       RegistryEntry.Reference reference2 = this.chunkGeneratorSettingsLookup.getOrThrow(ChunkGeneratorSettings.NETHER);
/*  94 */       RegistryEntry.Reference<MultiNoiseBiomeSourceParameterList> reference = this.multiNoisePresetLookup.getOrThrow(MultiNoiseBiomeSourceParameterLists.NETHER);
/*  95 */       this.netherDimensionOptions = new DimensionOptions((RegistryEntry)reference1, (ChunkGenerator)new NoiseChunkGenerator((BiomeSource)MultiNoiseBiomeSource.create((RegistryEntry)reference), (RegistryEntry)reference2));
/*  96 */       RegistryEntry.Reference reference3 = registryEntryLookup.getOrThrow(DimensionTypes.THE_END);
/*  97 */       RegistryEntry.Reference reference4 = this.chunkGeneratorSettingsLookup.getOrThrow(ChunkGeneratorSettings.END);
/*  98 */       this.endDimensionOptions = new DimensionOptions((RegistryEntry)reference3, (ChunkGenerator)new NoiseChunkGenerator((BiomeSource)TheEndBiomeSource.createVanilla(this.biomeLookup), (RegistryEntry)reference4));
/*     */     }
/*     */     
/*     */     private DimensionOptions createOverworldOptions(ChunkGenerator chunkGenerator) {
/* 102 */       return new DimensionOptions(this.overworldDimensionType, chunkGenerator);
/*     */     }
/*     */     
/*     */     private DimensionOptions createOverworldOptions(BiomeSource biomeSource, RegistryEntry<ChunkGeneratorSettings> chunkGeneratorSettings) {
/* 106 */       return createOverworldOptions((ChunkGenerator)new NoiseChunkGenerator(biomeSource, chunkGeneratorSettings));
/*     */     }
/*     */     
/*     */     private WorldPreset createPreset(DimensionOptions dimensionOptions) {
/* 110 */       return new WorldPreset(
/* 111 */           Map.of(DimensionOptions.OVERWORLD, dimensionOptions, DimensionOptions.NETHER, this.netherDimensionOptions, DimensionOptions.END, this.endDimensionOptions));
/*     */     }
/*     */ 
/*     */     
/*     */     private void register(RegistryKey<WorldPreset> key, DimensionOptions dimensionOptions) {
/* 116 */       this.presetRegisterable.register(key, createPreset(dimensionOptions));
/*     */     }
/*     */     
/*     */     private void bootstrap(BiomeSource biomeSource) {
/* 120 */       RegistryEntry.Reference reference1 = this.chunkGeneratorSettingsLookup.getOrThrow(ChunkGeneratorSettings.OVERWORLD);
/* 121 */       register(WorldPresets.DEFAULT, createOverworldOptions(biomeSource, (RegistryEntry<ChunkGeneratorSettings>)reference1));
/* 122 */       RegistryEntry.Reference reference2 = this.chunkGeneratorSettingsLookup.getOrThrow(ChunkGeneratorSettings.LARGE_BIOMES);
/* 123 */       register(WorldPresets.LARGE_BIOMES, createOverworldOptions(biomeSource, (RegistryEntry<ChunkGeneratorSettings>)reference2));
/* 124 */       RegistryEntry.Reference reference3 = this.chunkGeneratorSettingsLookup.getOrThrow(ChunkGeneratorSettings.AMPLIFIED);
/* 125 */       register(WorldPresets.AMPLIFIED, createOverworldOptions(biomeSource, (RegistryEntry<ChunkGeneratorSettings>)reference3));
/*     */     }
/*     */     
/*     */     public void bootstrap() {
/* 129 */       RegistryEntry.Reference<MultiNoiseBiomeSourceParameterList> reference = this.multiNoisePresetLookup.getOrThrow(MultiNoiseBiomeSourceParameterLists.OVERWORLD);
/*     */       
/* 131 */       bootstrap((BiomeSource)MultiNoiseBiomeSource.create((RegistryEntry)reference));
/* 132 */       RegistryEntry.Reference reference1 = this.chunkGeneratorSettingsLookup.getOrThrow(ChunkGeneratorSettings.OVERWORLD);
/* 133 */       RegistryEntry.Reference<Biome> reference2 = this.biomeLookup.getOrThrow(BiomeKeys.PLAINS);
/* 134 */       register(WorldPresets.SINGLE_BIOME_SURFACE, createOverworldOptions((BiomeSource)new FixedBiomeSource((RegistryEntry)reference2), (RegistryEntry<ChunkGeneratorSettings>)reference1));
/* 135 */       register(WorldPresets.FLAT, createOverworldOptions((ChunkGenerator)new FlatChunkGenerator(FlatChunkGeneratorConfig.getDefaultConfig(this.biomeLookup, this.structureSetLookup, this.featureLookup))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 141 */       register(WorldPresets.DEBUG_ALL_BLOCK_STATES, createOverworldOptions((ChunkGenerator)new DebugChunkGenerator(reference2))); } } public static DimensionOptionsRegistryHolder createTestOptions(RegistryWrapper.WrapperLookup registries) {
/* 142 */     return ((WorldPreset)registries.getOrThrow(RegistryKeys.WORLD_PRESET).getOrThrow(FLAT).value()).createDimensionsRegistryHolder();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\WorldPresets.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */