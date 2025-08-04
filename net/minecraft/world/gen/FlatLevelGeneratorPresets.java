/*     */ package net.minecraft.world.gen;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import java.util.Objects;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.item.Item;
/*     */ import net.minecraft.item.ItemConvertible;
/*     */ import net.minecraft.item.Items;
/*     */ import net.minecraft.registry.Registerable;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.structure.StructureSet;
/*     */ import net.minecraft.structure.StructureSetKeys;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.biome.BiomeKeys;
/*     */ import net.minecraft.world.gen.chunk.FlatChunkGeneratorConfig;
/*     */ import net.minecraft.world.gen.chunk.FlatChunkGeneratorLayer;
/*     */ import net.minecraft.world.gen.feature.PlacedFeature;
/*     */ 
/*     */ public class FlatLevelGeneratorPresets {
/*     */   public static final RegistryKey<FlatLevelGeneratorPreset> CLASSIC_FLAT = of("classic_flat");
/*     */   public static final RegistryKey<FlatLevelGeneratorPreset> TUNNELERS_DREAM = of("tunnelers_dream");
/*     */   public static final RegistryKey<FlatLevelGeneratorPreset> WATER_WORLD = of("water_world");
/*     */   public static final RegistryKey<FlatLevelGeneratorPreset> OVERWORLD = of("overworld");
/*     */   public static final RegistryKey<FlatLevelGeneratorPreset> SNOWY_KINGDOM = of("snowy_kingdom");
/*     */   public static final RegistryKey<FlatLevelGeneratorPreset> BOTTOMLESS_PIT = of("bottomless_pit");
/*     */   public static final RegistryKey<FlatLevelGeneratorPreset> DESERT = of("desert");
/*     */   public static final RegistryKey<FlatLevelGeneratorPreset> REDSTONE_READY = of("redstone_ready");
/*     */   public static final RegistryKey<FlatLevelGeneratorPreset> THE_VOID = of("the_void");
/*     */   
/*     */   public static void bootstrap(Registerable<FlatLevelGeneratorPreset> presetRegisterable) {
/*  38 */     (new Registrar(presetRegisterable)).bootstrap();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static class Registrar
/*     */   {
/*     */     private final Registerable<FlatLevelGeneratorPreset> presetRegisterable;
/*     */ 
/*     */     
/*     */     Registrar(Registerable<FlatLevelGeneratorPreset> presetRegisterable) {
/*  49 */       this.presetRegisterable = presetRegisterable;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private void createAndRegister(RegistryKey<FlatLevelGeneratorPreset> registryKey, ItemConvertible icon, RegistryKey<Biome> biome, Set<RegistryKey<StructureSet>> structureSetKeys, boolean hasFeatures, boolean hasLakes, FlatChunkGeneratorLayer... layers) {
/*  61 */       RegistryEntryLookup<StructureSet> registryEntryLookup = this.presetRegisterable.getRegistryLookup(RegistryKeys.STRUCTURE_SET);
/*  62 */       RegistryEntryLookup<PlacedFeature> registryEntryLookup2 = this.presetRegisterable.getRegistryLookup(RegistryKeys.PLACED_FEATURE);
/*  63 */       RegistryEntryLookup<Biome> registryEntryLookup3 = this.presetRegisterable.getRegistryLookup(RegistryKeys.BIOME);
/*     */       
/*  65 */       Objects.requireNonNull(registryEntryLookup); RegistryEntryList.Direct<StructureSet> direct = RegistryEntryList.of((List)structureSetKeys.stream().map(registryEntryLookup::getOrThrow).collect(Collectors.toList()));
/*     */ 
/*     */       
/*  68 */       FlatChunkGeneratorConfig flatChunkGeneratorConfig = new FlatChunkGeneratorConfig(Optional.of(direct), (RegistryEntry)registryEntryLookup3.getOrThrow(biome), FlatChunkGeneratorConfig.getLavaLakes(registryEntryLookup2));
/*     */       
/*  70 */       if (hasFeatures) {
/*  71 */         flatChunkGeneratorConfig.enableFeatures();
/*     */       }
/*     */       
/*  74 */       if (hasLakes) {
/*  75 */         flatChunkGeneratorConfig.enableLakes();
/*     */       }
/*     */       
/*  78 */       for (int i = layers.length - 1; i >= 0; i--) {
/*  79 */         flatChunkGeneratorConfig.getLayers().add(layers[i]);
/*     */       }
/*     */       
/*  82 */       this.presetRegisterable.register(registryKey, new FlatLevelGeneratorPreset((RegistryEntry<Item>)icon.asItem().getRegistryEntry(), flatChunkGeneratorConfig));
/*     */     }
/*     */     
/*     */     public void bootstrap() {
/*  86 */       createAndRegister(FlatLevelGeneratorPresets.CLASSIC_FLAT, (ItemConvertible)Blocks.GRASS_BLOCK, BiomeKeys.PLAINS, 
/*     */ 
/*     */ 
/*     */           
/*  90 */           (Set<RegistryKey<StructureSet>>)ImmutableSet.of(StructureSetKeys.VILLAGES), false, false, new FlatChunkGeneratorLayer[] { new FlatChunkGeneratorLayer(1, Blocks.GRASS_BLOCK), new FlatChunkGeneratorLayer(2, Blocks.DIRT), new FlatChunkGeneratorLayer(1, Blocks.BEDROCK) });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  97 */       createAndRegister(FlatLevelGeneratorPresets.TUNNELERS_DREAM, (ItemConvertible)Blocks.STONE, BiomeKeys.WINDSWEPT_HILLS, 
/*     */ 
/*     */ 
/*     */           
/* 101 */           (Set<RegistryKey<StructureSet>>)ImmutableSet.of(StructureSetKeys.MINESHAFTS, StructureSetKeys.STRONGHOLDS), true, false, new FlatChunkGeneratorLayer[] { new FlatChunkGeneratorLayer(1, Blocks.GRASS_BLOCK), new FlatChunkGeneratorLayer(5, Blocks.DIRT), new FlatChunkGeneratorLayer(230, Blocks.STONE), new FlatChunkGeneratorLayer(1, Blocks.BEDROCK) });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 109 */       createAndRegister(FlatLevelGeneratorPresets.WATER_WORLD, (ItemConvertible)Items.WATER_BUCKET, BiomeKeys.DEEP_OCEAN, 
/*     */ 
/*     */ 
/*     */           
/* 113 */           (Set<RegistryKey<StructureSet>>)ImmutableSet.of(StructureSetKeys.OCEAN_RUINS, StructureSetKeys.SHIPWRECKS, StructureSetKeys.OCEAN_MONUMENTS), false, false, new FlatChunkGeneratorLayer[] { new FlatChunkGeneratorLayer(90, Blocks.WATER), new FlatChunkGeneratorLayer(5, Blocks.GRAVEL), new FlatChunkGeneratorLayer(5, Blocks.DIRT), new FlatChunkGeneratorLayer(5, Blocks.STONE), new FlatChunkGeneratorLayer(64, Blocks.DEEPSLATE), new FlatChunkGeneratorLayer(1, Blocks.BEDROCK) });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 123 */       createAndRegister(FlatLevelGeneratorPresets.OVERWORLD, (ItemConvertible)Blocks.SHORT_GRASS, BiomeKeys.PLAINS, 
/*     */ 
/*     */ 
/*     */           
/* 127 */           (Set<RegistryKey<StructureSet>>)ImmutableSet.of(StructureSetKeys.VILLAGES, StructureSetKeys.MINESHAFTS, StructureSetKeys.PILLAGER_OUTPOSTS, StructureSetKeys.RUINED_PORTALS, StructureSetKeys.STRONGHOLDS), true, true, new FlatChunkGeneratorLayer[] { new FlatChunkGeneratorLayer(1, Blocks.GRASS_BLOCK), new FlatChunkGeneratorLayer(3, Blocks.DIRT), new FlatChunkGeneratorLayer(59, Blocks.STONE), new FlatChunkGeneratorLayer(1, Blocks.BEDROCK) });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 137 */       createAndRegister(FlatLevelGeneratorPresets.SNOWY_KINGDOM, (ItemConvertible)Blocks.SNOW, BiomeKeys.SNOWY_PLAINS, 
/*     */ 
/*     */ 
/*     */           
/* 141 */           (Set<RegistryKey<StructureSet>>)ImmutableSet.of(StructureSetKeys.VILLAGES, StructureSetKeys.IGLOOS), false, false, new FlatChunkGeneratorLayer[] { new FlatChunkGeneratorLayer(1, Blocks.SNOW), new FlatChunkGeneratorLayer(1, Blocks.GRASS_BLOCK), new FlatChunkGeneratorLayer(3, Blocks.DIRT), new FlatChunkGeneratorLayer(59, Blocks.STONE), new FlatChunkGeneratorLayer(1, Blocks.BEDROCK) });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 150 */       createAndRegister(FlatLevelGeneratorPresets.BOTTOMLESS_PIT, (ItemConvertible)Items.FEATHER, BiomeKeys.PLAINS, 
/*     */ 
/*     */ 
/*     */           
/* 154 */           (Set<RegistryKey<StructureSet>>)ImmutableSet.of(StructureSetKeys.VILLAGES), false, false, new FlatChunkGeneratorLayer[] { new FlatChunkGeneratorLayer(1, Blocks.GRASS_BLOCK), new FlatChunkGeneratorLayer(3, Blocks.DIRT), new FlatChunkGeneratorLayer(2, Blocks.COBBLESTONE) });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 161 */       createAndRegister(FlatLevelGeneratorPresets.DESERT, (ItemConvertible)Blocks.SAND, BiomeKeys.DESERT, 
/*     */ 
/*     */ 
/*     */           
/* 165 */           (Set<RegistryKey<StructureSet>>)ImmutableSet.of(StructureSetKeys.VILLAGES, StructureSetKeys.DESERT_PYRAMIDS, StructureSetKeys.MINESHAFTS, StructureSetKeys.STRONGHOLDS), true, false, new FlatChunkGeneratorLayer[] { new FlatChunkGeneratorLayer(8, Blocks.SAND), new FlatChunkGeneratorLayer(52, Blocks.SANDSTONE), new FlatChunkGeneratorLayer(3, Blocks.STONE), new FlatChunkGeneratorLayer(1, Blocks.BEDROCK) });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 173 */       createAndRegister(FlatLevelGeneratorPresets.REDSTONE_READY, (ItemConvertible)Items.REDSTONE, BiomeKeys.DESERT, 
/*     */ 
/*     */ 
/*     */           
/* 177 */           (Set<RegistryKey<StructureSet>>)ImmutableSet.of(), false, false, new FlatChunkGeneratorLayer[] { new FlatChunkGeneratorLayer(116, Blocks.SANDSTONE), new FlatChunkGeneratorLayer(3, Blocks.STONE), new FlatChunkGeneratorLayer(1, Blocks.BEDROCK) });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 184 */       createAndRegister(FlatLevelGeneratorPresets.THE_VOID, (ItemConvertible)Blocks.BARRIER, BiomeKeys.THE_VOID, 
/* 185 */           (Set<RegistryKey<StructureSet>>)ImmutableSet.of(), true, false, new FlatChunkGeneratorLayer[] { new FlatChunkGeneratorLayer(1, Blocks.AIR) });
/*     */     } } private static RegistryKey<FlatLevelGeneratorPreset> of(String id) {
/* 187 */     return RegistryKey.of(RegistryKeys.FLAT_LEVEL_GENERATOR_PRESET, Identifier.ofVanilla(id));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\FlatLevelGeneratorPresets.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */