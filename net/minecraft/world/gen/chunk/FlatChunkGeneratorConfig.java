/*     */ package net.minecraft.world.gen.chunk;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function8;
/*     */ import com.mojang.logging.LogUtils;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.DataResult;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.registry.RegistryCodecs;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.RegistryOps;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.structure.StructureSet;
/*     */ import net.minecraft.structure.StructureSetKeys;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.biome.BiomeKeys;
/*     */ import net.minecraft.world.biome.GenerationSettings;
/*     */ import net.minecraft.world.dimension.DimensionType;
/*     */ import net.minecraft.world.gen.GenerationStep;
/*     */ import net.minecraft.world.gen.feature.Feature;
/*     */ import net.minecraft.world.gen.feature.FeatureConfig;
/*     */ import net.minecraft.world.gen.feature.FillLayerFeatureConfig;
/*     */ import net.minecraft.world.gen.feature.MiscPlacedFeatures;
/*     */ import net.minecraft.world.gen.feature.PlacedFeature;
/*     */ import net.minecraft.world.gen.feature.PlacedFeatures;
/*     */ import org.slf4j.Logger;
/*     */ 
/*     */ public class FlatChunkGeneratorConfig {
/*  37 */   private static final Logger LOGGER = LogUtils.getLogger();
/*     */ 
/*     */   
/*     */   public static final Codec<FlatChunkGeneratorConfig> CODEC;
/*     */ 
/*     */   
/*     */   private final Optional<RegistryEntryList<StructureSet>> structureOverrides;
/*     */ 
/*     */   
/*     */   static {
/*  47 */     CODEC = RecordCodecBuilder.create(instance -> instance.group((App)RegistryCodecs.entryList(RegistryKeys.STRUCTURE_SET).lenientOptionalFieldOf("structure_overrides").forGetter(()), (App)FlatChunkGeneratorLayer.CODEC.listOf().fieldOf("layers").forGetter(FlatChunkGeneratorConfig::getLayers), (App)Codec.BOOL.fieldOf("lakes").orElse(Boolean.valueOf(false)).forGetter(()), (App)Codec.BOOL.fieldOf("features").orElse(Boolean.valueOf(false)).forGetter(()), (App)Biome.REGISTRY_CODEC.lenientOptionalFieldOf("biome").orElseGet(Optional::empty).forGetter(()), (App)RegistryOps.getEntryCodec(BiomeKeys.PLAINS), (App)RegistryOps.getEntryCodec(MiscPlacedFeatures.LAKE_LAVA_UNDERGROUND), (App)RegistryOps.getEntryCodec(MiscPlacedFeatures.LAKE_LAVA_SURFACE)).apply((Applicative)instance, FlatChunkGeneratorConfig::new)).comapFlatMap(FlatChunkGeneratorConfig::checkHeight, Function.identity()).stable();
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
/*     */   private static DataResult<FlatChunkGeneratorConfig> checkHeight(FlatChunkGeneratorConfig config) {
/*  61 */     int i = config.layers.stream().mapToInt(FlatChunkGeneratorLayer::getThickness).sum();
/*  62 */     return (i > DimensionType.MAX_HEIGHT) ? DataResult.error(() -> "Sum of layer heights is > " + DimensionType.MAX_HEIGHT, config) : DataResult.success(config);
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
/*     */   private FlatChunkGeneratorConfig(Optional<RegistryEntryList<StructureSet>> structureOverrides, List<FlatChunkGeneratorLayer> layers, boolean lakes, boolean features, Optional<RegistryEntry<Biome>> biome, RegistryEntry.Reference<Biome> fallback, RegistryEntry<PlacedFeature> undergroundLavaLakeFeature, RegistryEntry<PlacedFeature> surfaceLavaLakeFeature) {
/*  75 */     this(structureOverrides, getBiome(biome, (RegistryEntry<Biome>)fallback), List.of(undergroundLavaLakeFeature, surfaceLavaLakeFeature));
/*  76 */     if (lakes) {
/*  77 */       enableLakes();
/*     */     }
/*     */     
/*  80 */     if (features) {
/*  81 */       enableFeatures();
/*     */     }
/*     */     
/*  84 */     this.layers.addAll(layers);
/*  85 */     updateLayerBlocks();
/*     */   }
/*     */   
/*     */   private static RegistryEntry<Biome> getBiome(Optional<? extends RegistryEntry<Biome>> biome, RegistryEntry<Biome> fallback) {
/*  89 */     if (biome.isEmpty()) {
/*  90 */       LOGGER.error("Unknown biome, defaulting to plains");
/*  91 */       return fallback;
/*     */     } 
/*  93 */     return biome.get();
/*     */   }
/*     */ 
/*     */   
/*     */   private final RegistryEntry<Biome> biome;
/*     */   private final List<BlockState> layerBlocks;
/*     */   private boolean hasNoTerrain;
/* 100 */   private final List<FlatChunkGeneratorLayer> layers = Lists.newArrayList(); public FlatChunkGeneratorConfig(Optional<RegistryEntryList<StructureSet>> structureOverrides, RegistryEntry<Biome> biome, List<RegistryEntry<PlacedFeature>> features) { this.structureOverrides = structureOverrides;
/* 101 */     this.biome = biome;
/* 102 */     this.layerBlocks = Lists.newArrayList();
/* 103 */     this.features = features; }
/*     */   
/*     */   private boolean hasFeatures; private boolean hasLakes;
/*     */   private final List<RegistryEntry<PlacedFeature>> features;
/*     */   
/*     */   public FlatChunkGeneratorConfig with(List<FlatChunkGeneratorLayer> layers, Optional<RegistryEntryList<StructureSet>> structureOverrides, RegistryEntry<Biome> biome) {
/* 109 */     FlatChunkGeneratorConfig flatChunkGeneratorConfig = new FlatChunkGeneratorConfig(structureOverrides, biome, this.features);
/*     */     
/* 111 */     for (FlatChunkGeneratorLayer flatChunkGeneratorLayer : layers) {
/* 112 */       flatChunkGeneratorConfig.layers.add(new FlatChunkGeneratorLayer(flatChunkGeneratorLayer.getThickness(), flatChunkGeneratorLayer.getBlockState().getBlock()));
/* 113 */       flatChunkGeneratorConfig.updateLayerBlocks();
/*     */     } 
/*     */     
/* 116 */     if (this.hasFeatures) {
/* 117 */       flatChunkGeneratorConfig.enableFeatures();
/*     */     }
/*     */     
/* 120 */     if (this.hasLakes) {
/* 121 */       flatChunkGeneratorConfig.enableLakes();
/*     */     }
/*     */     
/* 124 */     return flatChunkGeneratorConfig;
/*     */   }
/*     */   
/*     */   public void enableFeatures() {
/* 128 */     this.hasFeatures = true;
/*     */   }
/*     */   
/*     */   public void enableLakes() {
/* 132 */     this.hasLakes = true;
/*     */   }
/*     */   
/*     */   public GenerationSettings createGenerationSettings(RegistryEntry<Biome> biomeEntry) {
/* 136 */     if (!biomeEntry.equals(this.biome)) {
/* 137 */       return ((Biome)biomeEntry.value()).getGenerationSettings();
/*     */     }
/* 139 */     GenerationSettings generationSettings = ((Biome)getBiome().value()).getGenerationSettings();
/* 140 */     GenerationSettings.Builder builder = new GenerationSettings.Builder();
/* 141 */     if (this.hasLakes) {
/* 142 */       for (RegistryEntry<PlacedFeature> registryEntry : this.features) {
/* 143 */         builder.feature(GenerationStep.Feature.LAKES, registryEntry);
/*     */       }
/*     */     }
/*     */     
/* 147 */     boolean bl = ((!this.hasNoTerrain || biomeEntry.matchesKey(BiomeKeys.THE_VOID)) && this.hasFeatures);
/* 148 */     if (bl) {
/* 149 */       List<RegistryEntryList<PlacedFeature>> list1 = generationSettings.getFeatures();
/*     */       
/* 151 */       for (int j = 0; j < list1.size(); j++) {
/* 152 */         if (j != GenerationStep.Feature.UNDERGROUND_STRUCTURES.ordinal() && j != GenerationStep.Feature.SURFACE_STRUCTURES
/* 153 */           .ordinal() && (!this.hasLakes || j != GenerationStep.Feature.LAKES
/* 154 */           .ordinal())) {
/* 155 */           RegistryEntryList<PlacedFeature> registryEntryList = list1.get(j); for (RegistryEntry<PlacedFeature> registryEntry2 : registryEntryList) {
/* 156 */             builder.addFeature(j, registryEntry2);
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 162 */     List<BlockState> list = getLayerBlocks();
/*     */     
/* 164 */     for (int i = 0; i < list.size(); i++) {
/* 165 */       BlockState blockState = list.get(i);
/* 166 */       if (!Heightmap.Type.MOTION_BLOCKING.getBlockPredicate().test(blockState)) {
/* 167 */         list.set(i, null);
/* 168 */         builder.feature(GenerationStep.Feature.TOP_LAYER_MODIFICATION, PlacedFeatures.createEntry(Feature.FILL_LAYER, (FeatureConfig)new FillLayerFeatureConfig(i, blockState), new net.minecraft.world.gen.placementmodifier.PlacementModifier[0]));
/*     */       } 
/*     */     } 
/*     */     
/* 172 */     return builder.build();
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<RegistryEntryList<StructureSet>> getStructureOverrides() {
/* 177 */     return this.structureOverrides;
/*     */   }
/*     */   
/*     */   public RegistryEntry<Biome> getBiome() {
/* 181 */     return this.biome;
/*     */   }
/*     */   
/*     */   public List<FlatChunkGeneratorLayer> getLayers() {
/* 185 */     return this.layers;
/*     */   }
/*     */   
/*     */   public List<BlockState> getLayerBlocks() {
/* 189 */     return this.layerBlocks;
/*     */   }
/*     */   
/*     */   public void updateLayerBlocks() {
/* 193 */     this.layerBlocks.clear();
/*     */     
/* 195 */     for (FlatChunkGeneratorLayer flatChunkGeneratorLayer : this.layers) {
/* 196 */       for (int i = 0; i < flatChunkGeneratorLayer.getThickness(); i++) {
/* 197 */         this.layerBlocks.add(flatChunkGeneratorLayer.getBlockState());
/*     */       }
/*     */     } 
/*     */     
/* 201 */     this.hasNoTerrain = this.layerBlocks.stream().allMatch(state -> state.isOf(Blocks.AIR));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static FlatChunkGeneratorConfig getDefaultConfig(RegistryEntryLookup<Biome> biomeLookup, RegistryEntryLookup<StructureSet> structureSetLookup, RegistryEntryLookup<PlacedFeature> featureLookup) {
/* 207 */     RegistryEntryList.Direct direct = RegistryEntryList.of(new RegistryEntry[] { (RegistryEntry)structureSetLookup
/* 208 */           .getOrThrow(StructureSetKeys.STRONGHOLDS), (RegistryEntry)structureSetLookup.getOrThrow(StructureSetKeys.VILLAGES) });
/*     */ 
/*     */     
/* 211 */     FlatChunkGeneratorConfig flatChunkGeneratorConfig = new FlatChunkGeneratorConfig((Optional)Optional.of(direct), getPlains(biomeLookup), getLavaLakes(featureLookup));
/*     */     
/* 213 */     flatChunkGeneratorConfig.getLayers().add(new FlatChunkGeneratorLayer(1, Blocks.BEDROCK));
/* 214 */     flatChunkGeneratorConfig.getLayers().add(new FlatChunkGeneratorLayer(2, Blocks.DIRT));
/* 215 */     flatChunkGeneratorConfig.getLayers().add(new FlatChunkGeneratorLayer(1, Blocks.GRASS_BLOCK));
/* 216 */     flatChunkGeneratorConfig.updateLayerBlocks();
/* 217 */     return flatChunkGeneratorConfig;
/*     */   }
/*     */   
/*     */   public static RegistryEntry<Biome> getPlains(RegistryEntryLookup<Biome> biomeLookup) {
/* 221 */     return (RegistryEntry<Biome>)biomeLookup.getOrThrow(BiomeKeys.PLAINS);
/*     */   }
/*     */   
/*     */   public static List<RegistryEntry<PlacedFeature>> getLavaLakes(RegistryEntryLookup<PlacedFeature> featureLookup) {
/* 225 */     return (List)List.of(featureLookup.getOrThrow(MiscPlacedFeatures.LAKE_LAVA_UNDERGROUND), featureLookup.getOrThrow(MiscPlacedFeatures.LAKE_LAVA_SURFACE));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\chunk\FlatChunkGeneratorConfig.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */