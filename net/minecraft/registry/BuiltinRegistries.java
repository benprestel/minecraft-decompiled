/*     */ package net.minecraft.registry;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.block.entity.BannerPattern;
/*     */ import net.minecraft.block.entity.BannerPatterns;
/*     */ import net.minecraft.block.jukebox.JukeboxSong;
/*     */ import net.minecraft.block.jukebox.JukeboxSongs;
/*     */ import net.minecraft.block.spawner.TrialSpawnerConfig;
/*     */ import net.minecraft.block.spawner.TrialSpawnerConfigs;
/*     */ import net.minecraft.dialog.Dialogs;
/*     */ import net.minecraft.enchantment.Enchantment;
/*     */ import net.minecraft.enchantment.Enchantments;
/*     */ import net.minecraft.enchantment.provider.EnchantmentProvider;
/*     */ import net.minecraft.enchantment.provider.EnchantmentProviders;
/*     */ import net.minecraft.entity.damage.DamageType;
/*     */ import net.minecraft.entity.damage.DamageTypes;
/*     */ import net.minecraft.entity.decoration.painting.PaintingVariant;
/*     */ import net.minecraft.entity.decoration.painting.PaintingVariants;
/*     */ import net.minecraft.entity.passive.CatVariant;
/*     */ import net.minecraft.entity.passive.CatVariants;
/*     */ import net.minecraft.entity.passive.ChickenVariant;
/*     */ import net.minecraft.entity.passive.ChickenVariants;
/*     */ import net.minecraft.entity.passive.CowVariant;
/*     */ import net.minecraft.entity.passive.CowVariants;
/*     */ import net.minecraft.entity.passive.FrogVariant;
/*     */ import net.minecraft.entity.passive.FrogVariants;
/*     */ import net.minecraft.entity.passive.PigVariant;
/*     */ import net.minecraft.entity.passive.PigVariants;
/*     */ import net.minecraft.entity.passive.WolfSoundVariant;
/*     */ import net.minecraft.entity.passive.WolfSoundVariants;
/*     */ import net.minecraft.entity.passive.WolfVariant;
/*     */ import net.minecraft.entity.passive.WolfVariants;
/*     */ import net.minecraft.item.Instrument;
/*     */ import net.minecraft.item.Instruments;
/*     */ import net.minecraft.item.equipment.trim.ArmorTrimMaterial;
/*     */ import net.minecraft.item.equipment.trim.ArmorTrimMaterials;
/*     */ import net.minecraft.item.equipment.trim.ArmorTrimPattern;
/*     */ import net.minecraft.item.equipment.trim.ArmorTrimPatterns;
/*     */ import net.minecraft.network.message.MessageType;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.structure.StructureSet;
/*     */ import net.minecraft.structure.StructureSets;
/*     */ import net.minecraft.structure.pool.StructurePool;
/*     */ import net.minecraft.structure.pool.StructurePools;
/*     */ import net.minecraft.structure.processor.StructureProcessorList;
/*     */ import net.minecraft.structure.processor.StructureProcessorLists;
/*     */ import net.minecraft.test.TestEnvironmentDefinition;
/*     */ import net.minecraft.test.TestEnvironments;
/*     */ import net.minecraft.test.TestInstance;
/*     */ import net.minecraft.test.TestInstances;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.biome.BuiltinBiomes;
/*     */ import net.minecraft.world.biome.source.MultiNoiseBiomeSourceParameterList;
/*     */ import net.minecraft.world.biome.source.MultiNoiseBiomeSourceParameterLists;
/*     */ import net.minecraft.world.dimension.DimensionType;
/*     */ import net.minecraft.world.dimension.DimensionTypeRegistrar;
/*     */ import net.minecraft.world.gen.FlatLevelGeneratorPreset;
/*     */ import net.minecraft.world.gen.FlatLevelGeneratorPresets;
/*     */ import net.minecraft.world.gen.WorldPreset;
/*     */ import net.minecraft.world.gen.WorldPresets;
/*     */ import net.minecraft.world.gen.carver.ConfiguredCarver;
/*     */ import net.minecraft.world.gen.carver.ConfiguredCarvers;
/*     */ import net.minecraft.world.gen.chunk.ChunkGeneratorSettings;
/*     */ import net.minecraft.world.gen.densityfunction.DensityFunction;
/*     */ import net.minecraft.world.gen.densityfunction.DensityFunctions;
/*     */ import net.minecraft.world.gen.feature.ConfiguredFeature;
/*     */ import net.minecraft.world.gen.feature.ConfiguredFeatures;
/*     */ import net.minecraft.world.gen.feature.PlacedFeature;
/*     */ import net.minecraft.world.gen.feature.PlacedFeatures;
/*     */ import net.minecraft.world.gen.noise.BuiltinNoiseParameters;
/*     */ import net.minecraft.world.gen.placementmodifier.BiomePlacementModifier;
/*     */ import net.minecraft.world.gen.structure.Structure;
/*     */ import net.minecraft.world.gen.structure.Structures;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BuiltinRegistries
/*     */ {
/*     */   private static final RegistryBuilder REGISTRY_BUILDER = (new RegistryBuilder()).<DimensionType>addRegistry(RegistryKeys.DIMENSION_TYPE, DimensionTypeRegistrar::bootstrap).<ConfiguredCarver<?>>addRegistry(RegistryKeys.CONFIGURED_CARVER, ConfiguredCarvers::bootstrap).<ConfiguredFeature<?, ?>>addRegistry(RegistryKeys.CONFIGURED_FEATURE, ConfiguredFeatures::bootstrap).<PlacedFeature>addRegistry(RegistryKeys.PLACED_FEATURE, PlacedFeatures::bootstrap).<Structure>addRegistry(RegistryKeys.STRUCTURE, Structures::bootstrap).<StructureSet>addRegistry(RegistryKeys.STRUCTURE_SET, StructureSets::bootstrap).<StructureProcessorList>addRegistry(RegistryKeys.PROCESSOR_LIST, StructureProcessorLists::bootstrap).<StructurePool>addRegistry(RegistryKeys.TEMPLATE_POOL, StructurePools::bootstrap).<Biome>addRegistry(RegistryKeys.BIOME, BuiltinBiomes::bootstrap).<MultiNoiseBiomeSourceParameterList>addRegistry(RegistryKeys.MULTI_NOISE_BIOME_SOURCE_PARAMETER_LIST, MultiNoiseBiomeSourceParameterLists::bootstrap).<DoublePerlinNoiseSampler.NoiseParameters>addRegistry(RegistryKeys.NOISE_PARAMETERS, BuiltinNoiseParameters::bootstrap).<DensityFunction>addRegistry(RegistryKeys.DENSITY_FUNCTION, DensityFunctions::bootstrap).<ChunkGeneratorSettings>addRegistry(RegistryKeys.CHUNK_GENERATOR_SETTINGS, ChunkGeneratorSettings::bootstrap).<WorldPreset>addRegistry(RegistryKeys.WORLD_PRESET, WorldPresets::bootstrap).<FlatLevelGeneratorPreset>addRegistry(RegistryKeys.FLAT_LEVEL_GENERATOR_PRESET, FlatLevelGeneratorPresets::bootstrap).<MessageType>addRegistry(RegistryKeys.MESSAGE_TYPE, MessageType::bootstrap).<ArmorTrimPattern>addRegistry(RegistryKeys.TRIM_PATTERN, ArmorTrimPatterns::bootstrap).<ArmorTrimMaterial>addRegistry(RegistryKeys.TRIM_MATERIAL, ArmorTrimMaterials::bootstrap).<TrialSpawnerConfig>addRegistry(RegistryKeys.TRIAL_SPAWNER, TrialSpawnerConfigs::bootstrap).<WolfVariant>addRegistry(RegistryKeys.WOLF_VARIANT, WolfVariants::bootstrap).<WolfSoundVariant>addRegistry(RegistryKeys.WOLF_SOUND_VARIANT, WolfSoundVariants::bootstrap).<PaintingVariant>addRegistry(RegistryKeys.PAINTING_VARIANT, PaintingVariants::bootstrap).<DamageType>addRegistry(RegistryKeys.DAMAGE_TYPE, DamageTypes::bootstrap).<BannerPattern>addRegistry(RegistryKeys.BANNER_PATTERN, BannerPatterns::bootstrap).<Enchantment>addRegistry(RegistryKeys.ENCHANTMENT, Enchantments::bootstrap).<EnchantmentProvider>addRegistry(RegistryKeys.ENCHANTMENT_PROVIDER, EnchantmentProviders::bootstrap).<JukeboxSong>addRegistry(RegistryKeys.JUKEBOX_SONG, JukeboxSongs::bootstrap).<Instrument>addRegistry(RegistryKeys.INSTRUMENT, Instruments::bootstrap).<PigVariant>addRegistry(RegistryKeys.PIG_VARIANT, PigVariants::bootstrap).<CowVariant>addRegistry(RegistryKeys.COW_VARIANT, CowVariants::bootstrap).<ChickenVariant>addRegistry(RegistryKeys.CHICKEN_VARIANT, ChickenVariants::bootstrap).<TestEnvironmentDefinition>addRegistry(RegistryKeys.TEST_ENVIRONMENT, TestEnvironments::bootstrap).<TestInstance>addRegistry(RegistryKeys.TEST_INSTANCE, TestInstances::bootstrap).<FrogVariant>addRegistry(RegistryKeys.FROG_VARIANT, FrogVariants::bootstrap).<CatVariant>addRegistry(RegistryKeys.CAT_VARIANT, CatVariants::bootstrap).addRegistry(RegistryKeys.DIALOG, Dialogs::bootstrap);
/*     */   
/*     */   private static void validate(RegistryWrapper.WrapperLookup registries) {
/*  88 */     validate(registries.getOrThrow(RegistryKeys.PLACED_FEATURE), registries.getOrThrow(RegistryKeys.BIOME));
/*     */   }
/*     */   
/*     */   public static void validate(RegistryEntryLookup<PlacedFeature> placedFeatureLookup, RegistryWrapper<Biome> biomeLookup) {
/*  92 */     biomeLookup.streamEntries().forEach(biome -> {
/*     */           Identifier identifier = biome.registryKey().getValue();
/*     */           List<RegistryEntryList<PlacedFeature>> list = ((Biome)biome.value()).getGenerationSettings().getFeatures();
/*     */           list.stream().flatMap(RegistryEntryList::stream).forEach(());
/*     */         });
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
/*     */   private static boolean hasBiomePlacementModifier(PlacedFeature placedFeature) {
/* 109 */     return placedFeature.placementModifiers().contains(BiomePlacementModifier.of());
/*     */   }
/*     */   
/*     */   public static RegistryWrapper.WrapperLookup createWrapperLookup() {
/* 113 */     DynamicRegistryManager.Immutable immutable = DynamicRegistryManager.of(Registries.REGISTRIES);
/* 114 */     RegistryWrapper.WrapperLookup wrapperLookup = REGISTRY_BUILDER.createWrapperLookup(immutable);
/* 115 */     validate(wrapperLookup);
/* 116 */     return wrapperLookup;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\registry\BuiltinRegistries.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */