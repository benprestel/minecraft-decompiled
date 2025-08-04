/*     */ package net.minecraft.world.gen;
/*     */ 
/*     */ import java.util.Map;
/*     */ import net.minecraft.registry.Registerable;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.structure.StructureSet;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.biome.BiomeKeys;
/*     */ import net.minecraft.world.biome.source.BiomeSource;
/*     */ import net.minecraft.world.biome.source.FixedBiomeSource;
/*     */ import net.minecraft.world.biome.source.MultiNoiseBiomeSource;
/*     */ import net.minecraft.world.biome.source.MultiNoiseBiomeSourceParameterList;
/*     */ import net.minecraft.world.biome.source.MultiNoiseBiomeSourceParameterLists;
/*     */ import net.minecraft.world.biome.source.TheEndBiomeSource;
/*     */ import net.minecraft.world.dimension.DimensionOptions;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ class Registrar
/*     */ {
/*     */   private final Registerable<WorldPreset> presetRegisterable;
/*     */   private final RegistryEntryLookup<ChunkGeneratorSettings> chunkGeneratorSettingsLookup;
/*     */   private final RegistryEntryLookup<Biome> biomeLookup;
/*     */   private final RegistryEntryLookup<PlacedFeature> featureLookup;
/*     */   private final RegistryEntryLookup<StructureSet> structureSetLookup;
/*     */   private final RegistryEntryLookup<MultiNoiseBiomeSourceParameterList> multiNoisePresetLookup;
/*     */   private final RegistryEntry<DimensionType> overworldDimensionType;
/*     */   private final DimensionOptions netherDimensionOptions;
/*     */   private final DimensionOptions endDimensionOptions;
/*     */   
/*     */   Registrar(Registerable<WorldPreset> presetRegisterable) {
/*  84 */     this.presetRegisterable = presetRegisterable;
/*  85 */     RegistryEntryLookup<DimensionType> registryEntryLookup = presetRegisterable.getRegistryLookup(RegistryKeys.DIMENSION_TYPE);
/*  86 */     this.chunkGeneratorSettingsLookup = presetRegisterable.getRegistryLookup(RegistryKeys.CHUNK_GENERATOR_SETTINGS);
/*  87 */     this.biomeLookup = presetRegisterable.getRegistryLookup(RegistryKeys.BIOME);
/*  88 */     this.featureLookup = presetRegisterable.getRegistryLookup(RegistryKeys.PLACED_FEATURE);
/*  89 */     this.structureSetLookup = presetRegisterable.getRegistryLookup(RegistryKeys.STRUCTURE_SET);
/*  90 */     this.multiNoisePresetLookup = presetRegisterable.getRegistryLookup(RegistryKeys.MULTI_NOISE_BIOME_SOURCE_PARAMETER_LIST);
/*  91 */     this.overworldDimensionType = (RegistryEntry<DimensionType>)registryEntryLookup.getOrThrow(DimensionTypes.OVERWORLD);
/*  92 */     RegistryEntry.Reference reference1 = registryEntryLookup.getOrThrow(DimensionTypes.THE_NETHER);
/*  93 */     RegistryEntry.Reference reference2 = this.chunkGeneratorSettingsLookup.getOrThrow(ChunkGeneratorSettings.NETHER);
/*  94 */     RegistryEntry.Reference<MultiNoiseBiomeSourceParameterList> reference = this.multiNoisePresetLookup.getOrThrow(MultiNoiseBiomeSourceParameterLists.NETHER);
/*  95 */     this.netherDimensionOptions = new DimensionOptions((RegistryEntry)reference1, (ChunkGenerator)new NoiseChunkGenerator((BiomeSource)MultiNoiseBiomeSource.create((RegistryEntry)reference), (RegistryEntry)reference2));
/*  96 */     RegistryEntry.Reference reference3 = registryEntryLookup.getOrThrow(DimensionTypes.THE_END);
/*  97 */     RegistryEntry.Reference reference4 = this.chunkGeneratorSettingsLookup.getOrThrow(ChunkGeneratorSettings.END);
/*  98 */     this.endDimensionOptions = new DimensionOptions((RegistryEntry)reference3, (ChunkGenerator)new NoiseChunkGenerator((BiomeSource)TheEndBiomeSource.createVanilla(this.biomeLookup), (RegistryEntry)reference4));
/*     */   }
/*     */   
/*     */   private DimensionOptions createOverworldOptions(ChunkGenerator chunkGenerator) {
/* 102 */     return new DimensionOptions(this.overworldDimensionType, chunkGenerator);
/*     */   }
/*     */   
/*     */   private DimensionOptions createOverworldOptions(BiomeSource biomeSource, RegistryEntry<ChunkGeneratorSettings> chunkGeneratorSettings) {
/* 106 */     return createOverworldOptions((ChunkGenerator)new NoiseChunkGenerator(biomeSource, chunkGeneratorSettings));
/*     */   }
/*     */   
/*     */   private WorldPreset createPreset(DimensionOptions dimensionOptions) {
/* 110 */     return new WorldPreset(
/* 111 */         Map.of(DimensionOptions.OVERWORLD, dimensionOptions, DimensionOptions.NETHER, this.netherDimensionOptions, DimensionOptions.END, this.endDimensionOptions));
/*     */   }
/*     */ 
/*     */   
/*     */   private void register(RegistryKey<WorldPreset> key, DimensionOptions dimensionOptions) {
/* 116 */     this.presetRegisterable.register(key, createPreset(dimensionOptions));
/*     */   }
/*     */   
/*     */   private void bootstrap(BiomeSource biomeSource) {
/* 120 */     RegistryEntry.Reference reference1 = this.chunkGeneratorSettingsLookup.getOrThrow(ChunkGeneratorSettings.OVERWORLD);
/* 121 */     register(WorldPresets.DEFAULT, createOverworldOptions(biomeSource, (RegistryEntry<ChunkGeneratorSettings>)reference1));
/* 122 */     RegistryEntry.Reference reference2 = this.chunkGeneratorSettingsLookup.getOrThrow(ChunkGeneratorSettings.LARGE_BIOMES);
/* 123 */     register(WorldPresets.LARGE_BIOMES, createOverworldOptions(biomeSource, (RegistryEntry<ChunkGeneratorSettings>)reference2));
/* 124 */     RegistryEntry.Reference reference3 = this.chunkGeneratorSettingsLookup.getOrThrow(ChunkGeneratorSettings.AMPLIFIED);
/* 125 */     register(WorldPresets.AMPLIFIED, createOverworldOptions(biomeSource, (RegistryEntry<ChunkGeneratorSettings>)reference3));
/*     */   }
/*     */   
/*     */   public void bootstrap() {
/* 129 */     RegistryEntry.Reference<MultiNoiseBiomeSourceParameterList> reference = this.multiNoisePresetLookup.getOrThrow(MultiNoiseBiomeSourceParameterLists.OVERWORLD);
/*     */     
/* 131 */     bootstrap((BiomeSource)MultiNoiseBiomeSource.create((RegistryEntry)reference));
/* 132 */     RegistryEntry.Reference reference1 = this.chunkGeneratorSettingsLookup.getOrThrow(ChunkGeneratorSettings.OVERWORLD);
/* 133 */     RegistryEntry.Reference<Biome> reference2 = this.biomeLookup.getOrThrow(BiomeKeys.PLAINS);
/* 134 */     register(WorldPresets.SINGLE_BIOME_SURFACE, createOverworldOptions((BiomeSource)new FixedBiomeSource((RegistryEntry)reference2), (RegistryEntry<ChunkGeneratorSettings>)reference1));
/* 135 */     register(WorldPresets.FLAT, createOverworldOptions((ChunkGenerator)new FlatChunkGenerator(FlatChunkGeneratorConfig.getDefaultConfig(this.biomeLookup, this.structureSetLookup, this.featureLookup))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 141 */     register(WorldPresets.DEBUG_ALL_BLOCK_STATES, createOverworldOptions((ChunkGenerator)new DebugChunkGenerator(reference2)));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\WorldPresets$Registrar.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */