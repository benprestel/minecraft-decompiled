/*     */ package net.minecraft.world.gen.feature;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.registry.Registerable;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.math.intprovider.IntProvider;
/*     */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*     */ import net.minecraft.world.gen.YOffset;
/*     */ import net.minecraft.world.gen.placementmodifier.BiomePlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.CountPlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.HeightRangePlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.PlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.RarityFilterPlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.SquarePlacementModifier;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class OrePlacedFeatures
/*     */ {
/*     */   public static final RegistryKey<PlacedFeature> ORE_MAGMA = PlacedFeatures.of("ore_magma");
/*     */   public static final RegistryKey<PlacedFeature> ORE_SOUL_SAND = PlacedFeatures.of("ore_soul_sand");
/*     */   public static final RegistryKey<PlacedFeature> ORE_GOLD_DELTAS = PlacedFeatures.of("ore_gold_deltas");
/*     */   public static final RegistryKey<PlacedFeature> ORE_QUARTZ_DELTAS = PlacedFeatures.of("ore_quartz_deltas");
/*     */   public static final RegistryKey<PlacedFeature> ORE_GOLD_NETHER = PlacedFeatures.of("ore_gold_nether");
/*     */   public static final RegistryKey<PlacedFeature> ORE_QUARTZ_NETHER = PlacedFeatures.of("ore_quartz_nether");
/*     */   public static final RegistryKey<PlacedFeature> ORE_GRAVEL_NETHER = PlacedFeatures.of("ore_gravel_nether");
/*     */   public static final RegistryKey<PlacedFeature> ORE_BLACKSTONE = PlacedFeatures.of("ore_blackstone");
/*     */   public static final RegistryKey<PlacedFeature> ORE_DIRT = PlacedFeatures.of("ore_dirt");
/*     */   public static final RegistryKey<PlacedFeature> ORE_GRAVEL = PlacedFeatures.of("ore_gravel");
/*     */   public static final RegistryKey<PlacedFeature> ORE_GRANITE_UPPER = PlacedFeatures.of("ore_granite_upper");
/*     */   public static final RegistryKey<PlacedFeature> ORE_GRANITE_LOWER = PlacedFeatures.of("ore_granite_lower");
/*     */   public static final RegistryKey<PlacedFeature> ORE_DIORITE_UPPER = PlacedFeatures.of("ore_diorite_upper");
/*     */   public static final RegistryKey<PlacedFeature> ORE_DIORITE_LOWER = PlacedFeatures.of("ore_diorite_lower");
/*     */   public static final RegistryKey<PlacedFeature> ORE_ANDESITE_UPPER = PlacedFeatures.of("ore_andesite_upper");
/*     */   public static final RegistryKey<PlacedFeature> ORE_ANDESITE_LOWER = PlacedFeatures.of("ore_andesite_lower");
/*     */   public static final RegistryKey<PlacedFeature> ORE_TUFF = PlacedFeatures.of("ore_tuff");
/*     */   public static final RegistryKey<PlacedFeature> ORE_COAL_UPPER = PlacedFeatures.of("ore_coal_upper");
/*     */   public static final RegistryKey<PlacedFeature> ORE_COAL_LOWER = PlacedFeatures.of("ore_coal_lower");
/*     */   public static final RegistryKey<PlacedFeature> ORE_IRON_UPPER = PlacedFeatures.of("ore_iron_upper");
/*     */   
/*     */   private static List<PlacementModifier> modifiers(PlacementModifier countModifier, PlacementModifier heightModifier) {
/*  61 */     return (List)List.of(countModifier, SquarePlacementModifier.of(), heightModifier, BiomePlacementModifier.of());
/*     */   }
/*     */   public static final RegistryKey<PlacedFeature> ORE_IRON_MIDDLE = PlacedFeatures.of("ore_iron_middle"); public static final RegistryKey<PlacedFeature> ORE_IRON_SMALL = PlacedFeatures.of("ore_iron_small"); public static final RegistryKey<PlacedFeature> ORE_GOLD_EXTRA = PlacedFeatures.of("ore_gold_extra"); public static final RegistryKey<PlacedFeature> ORE_GOLD = PlacedFeatures.of("ore_gold"); public static final RegistryKey<PlacedFeature> ORE_GOLD_LOWER = PlacedFeatures.of("ore_gold_lower"); public static final RegistryKey<PlacedFeature> ORE_REDSTONE = PlacedFeatures.of("ore_redstone"); public static final RegistryKey<PlacedFeature> ORE_REDSTONE_LOWER = PlacedFeatures.of("ore_redstone_lower"); public static final RegistryKey<PlacedFeature> ORE_DIAMOND = PlacedFeatures.of("ore_diamond"); public static final RegistryKey<PlacedFeature> ORE_DIAMOND_MEDIUM = PlacedFeatures.of("ore_diamond_medium"); public static final RegistryKey<PlacedFeature> ORE_DIAMOND_LARGE = PlacedFeatures.of("ore_diamond_large"); public static final RegistryKey<PlacedFeature> ORE_DIAMOND_BURIED = PlacedFeatures.of("ore_diamond_buried"); public static final RegistryKey<PlacedFeature> ORE_LAPIS = PlacedFeatures.of("ore_lapis"); public static final RegistryKey<PlacedFeature> ORE_LAPIS_BURIED = PlacedFeatures.of("ore_lapis_buried"); public static final RegistryKey<PlacedFeature> ORE_INFESTED = PlacedFeatures.of("ore_infested"); public static final RegistryKey<PlacedFeature> ORE_EMERALD = PlacedFeatures.of("ore_emerald"); public static final RegistryKey<PlacedFeature> ORE_ANCIENT_DEBRIS_LARGE = PlacedFeatures.of("ore_ancient_debris_large"); public static final RegistryKey<PlacedFeature> ORE_DEBRIS_SMALL = PlacedFeatures.of("ore_debris_small"); public static final RegistryKey<PlacedFeature> ORE_COPPER = PlacedFeatures.of("ore_copper"); public static final RegistryKey<PlacedFeature> ORE_COPPER_LARGE = PlacedFeatures.of("ore_copper_large"); public static final RegistryKey<PlacedFeature> ORE_CLAY = PlacedFeatures.of("ore_clay");
/*     */   private static List<PlacementModifier> modifiersWithCount(int count, PlacementModifier heightModifier) {
/*  65 */     return modifiers((PlacementModifier)CountPlacementModifier.of(count), heightModifier);
/*     */   }
/*     */   
/*     */   private static List<PlacementModifier> modifiersWithRarity(int chance, PlacementModifier heightModifier) {
/*  69 */     return modifiers((PlacementModifier)RarityFilterPlacementModifier.of(chance), heightModifier);
/*     */   }
/*     */   
/*     */   public static void bootstrap(Registerable<PlacedFeature> featureRegisterable) {
/*  73 */     RegistryEntryLookup<ConfiguredFeature<?, ?>> registryEntryLookup = featureRegisterable.getRegistryLookup(RegistryKeys.CONFIGURED_FEATURE);
/*  74 */     RegistryEntry.Reference reference1 = registryEntryLookup.getOrThrow(OreConfiguredFeatures.ORE_MAGMA);
/*  75 */     RegistryEntry.Reference reference2 = registryEntryLookup.getOrThrow(OreConfiguredFeatures.ORE_SOUL_SAND);
/*  76 */     RegistryEntry.Reference reference3 = registryEntryLookup.getOrThrow(OreConfiguredFeatures.ORE_NETHER_GOLD);
/*  77 */     RegistryEntry.Reference reference4 = registryEntryLookup.getOrThrow(OreConfiguredFeatures.ORE_QUARTZ);
/*  78 */     RegistryEntry.Reference reference5 = registryEntryLookup.getOrThrow(OreConfiguredFeatures.ORE_GRAVEL_NETHER);
/*  79 */     RegistryEntry.Reference reference6 = registryEntryLookup.getOrThrow(OreConfiguredFeatures.ORE_BLACKSTONE);
/*  80 */     RegistryEntry.Reference reference7 = registryEntryLookup.getOrThrow(OreConfiguredFeatures.ORE_DIRT);
/*  81 */     RegistryEntry.Reference reference8 = registryEntryLookup.getOrThrow(OreConfiguredFeatures.ORE_GRAVEL);
/*  82 */     RegistryEntry.Reference reference9 = registryEntryLookup.getOrThrow(OreConfiguredFeatures.ORE_GRANITE);
/*  83 */     RegistryEntry.Reference reference10 = registryEntryLookup.getOrThrow(OreConfiguredFeatures.ORE_DIORITE);
/*  84 */     RegistryEntry.Reference reference11 = registryEntryLookup.getOrThrow(OreConfiguredFeatures.ORE_ANDESITE);
/*  85 */     RegistryEntry.Reference reference12 = registryEntryLookup.getOrThrow(OreConfiguredFeatures.ORE_TUFF);
/*  86 */     RegistryEntry.Reference reference13 = registryEntryLookup.getOrThrow(OreConfiguredFeatures.ORE_COAL);
/*  87 */     RegistryEntry.Reference reference14 = registryEntryLookup.getOrThrow(OreConfiguredFeatures.ORE_COAL_BURIED);
/*  88 */     RegistryEntry.Reference reference15 = registryEntryLookup.getOrThrow(OreConfiguredFeatures.ORE_IRON);
/*  89 */     RegistryEntry.Reference reference16 = registryEntryLookup.getOrThrow(OreConfiguredFeatures.ORE_IRON_SMALL);
/*  90 */     RegistryEntry.Reference reference17 = registryEntryLookup.getOrThrow(OreConfiguredFeatures.ORE_GOLD);
/*  91 */     RegistryEntry.Reference reference18 = registryEntryLookup.getOrThrow(OreConfiguredFeatures.ORE_GOLD_BURIED);
/*  92 */     RegistryEntry.Reference reference19 = registryEntryLookup.getOrThrow(OreConfiguredFeatures.ORE_REDSTONE);
/*  93 */     RegistryEntry.Reference reference20 = registryEntryLookup.getOrThrow(OreConfiguredFeatures.ORE_DIAMOND_SMALL);
/*  94 */     RegistryEntry.Reference reference21 = registryEntryLookup.getOrThrow(OreConfiguredFeatures.ORE_DIAMOND_MEDIUM);
/*  95 */     RegistryEntry.Reference reference22 = registryEntryLookup.getOrThrow(OreConfiguredFeatures.ORE_DIAMOND_LARGE);
/*  96 */     RegistryEntry.Reference reference23 = registryEntryLookup.getOrThrow(OreConfiguredFeatures.ORE_DIAMOND_BURIED);
/*  97 */     RegistryEntry.Reference reference24 = registryEntryLookup.getOrThrow(OreConfiguredFeatures.ORE_LAPIS);
/*  98 */     RegistryEntry.Reference reference25 = registryEntryLookup.getOrThrow(OreConfiguredFeatures.ORE_LAPIS_BURIED);
/*  99 */     RegistryEntry.Reference reference26 = registryEntryLookup.getOrThrow(OreConfiguredFeatures.ORE_INFESTED);
/* 100 */     RegistryEntry.Reference reference27 = registryEntryLookup.getOrThrow(OreConfiguredFeatures.ORE_EMERALD);
/* 101 */     RegistryEntry.Reference reference28 = registryEntryLookup.getOrThrow(OreConfiguredFeatures.ORE_ANCIENT_DEBRIS_LARGE);
/* 102 */     RegistryEntry.Reference reference29 = registryEntryLookup.getOrThrow(OreConfiguredFeatures.ORE_ANCIENT_DEBRIS_SMALL);
/* 103 */     RegistryEntry.Reference reference30 = registryEntryLookup.getOrThrow(OreConfiguredFeatures.ORE_COPPER_SMALL);
/* 104 */     RegistryEntry.Reference reference31 = registryEntryLookup.getOrThrow(OreConfiguredFeatures.ORE_COPPER_LARGE);
/* 105 */     RegistryEntry.Reference reference32 = registryEntryLookup.getOrThrow(OreConfiguredFeatures.ORE_CLAY);
/* 106 */     PlacedFeatures.register(featureRegisterable, ORE_MAGMA, (RegistryEntry<ConfiguredFeature<?, ?>>)reference1, 
/* 107 */         modifiersWithCount(4, (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.fixed(27), YOffset.fixed(36))));
/*     */     
/* 109 */     PlacedFeatures.register(featureRegisterable, ORE_SOUL_SAND, (RegistryEntry<ConfiguredFeature<?, ?>>)reference2, 
/* 110 */         modifiersWithCount(12, (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.getBottom(), YOffset.fixed(31))));
/*     */     
/* 112 */     PlacedFeatures.register(featureRegisterable, ORE_GOLD_DELTAS, (RegistryEntry<ConfiguredFeature<?, ?>>)reference3, modifiersWithCount(20, PlacedFeatures.TEN_ABOVE_AND_BELOW_RANGE));
/* 113 */     PlacedFeatures.register(featureRegisterable, ORE_QUARTZ_DELTAS, (RegistryEntry<ConfiguredFeature<?, ?>>)reference4, modifiersWithCount(32, PlacedFeatures.TEN_ABOVE_AND_BELOW_RANGE));
/* 114 */     PlacedFeatures.register(featureRegisterable, ORE_GOLD_NETHER, (RegistryEntry<ConfiguredFeature<?, ?>>)reference3, modifiersWithCount(10, PlacedFeatures.TEN_ABOVE_AND_BELOW_RANGE));
/* 115 */     PlacedFeatures.register(featureRegisterable, ORE_QUARTZ_NETHER, (RegistryEntry<ConfiguredFeature<?, ?>>)reference4, modifiersWithCount(16, PlacedFeatures.TEN_ABOVE_AND_BELOW_RANGE));
/* 116 */     PlacedFeatures.register(featureRegisterable, ORE_GRAVEL_NETHER, (RegistryEntry<ConfiguredFeature<?, ?>>)reference5, 
/* 117 */         modifiersWithCount(2, (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.fixed(5), YOffset.fixed(41))));
/*     */     
/* 119 */     PlacedFeatures.register(featureRegisterable, ORE_BLACKSTONE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference6, 
/* 120 */         modifiersWithCount(2, (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.fixed(5), YOffset.fixed(31))));
/*     */     
/* 122 */     PlacedFeatures.register(featureRegisterable, ORE_DIRT, (RegistryEntry<ConfiguredFeature<?, ?>>)reference7, 
/* 123 */         modifiersWithCount(7, (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.fixed(0), YOffset.fixed(160))));
/*     */     
/* 125 */     PlacedFeatures.register(featureRegisterable, ORE_GRAVEL, (RegistryEntry<ConfiguredFeature<?, ?>>)reference8, 
/* 126 */         modifiersWithCount(14, (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.getBottom(), YOffset.getTop())));
/*     */     
/* 128 */     PlacedFeatures.register(featureRegisterable, ORE_GRANITE_UPPER, (RegistryEntry<ConfiguredFeature<?, ?>>)reference9, 
/* 129 */         modifiersWithRarity(6, (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.fixed(64), YOffset.fixed(128))));
/*     */     
/* 131 */     PlacedFeatures.register(featureRegisterable, ORE_GRANITE_LOWER, (RegistryEntry<ConfiguredFeature<?, ?>>)reference9, 
/* 132 */         modifiersWithCount(2, (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.fixed(0), YOffset.fixed(60))));
/*     */     
/* 134 */     PlacedFeatures.register(featureRegisterable, ORE_DIORITE_UPPER, (RegistryEntry<ConfiguredFeature<?, ?>>)reference10, 
/* 135 */         modifiersWithRarity(6, (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.fixed(64), YOffset.fixed(128))));
/*     */     
/* 137 */     PlacedFeatures.register(featureRegisterable, ORE_DIORITE_LOWER, (RegistryEntry<ConfiguredFeature<?, ?>>)reference10, 
/* 138 */         modifiersWithCount(2, (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.fixed(0), YOffset.fixed(60))));
/*     */     
/* 140 */     PlacedFeatures.register(featureRegisterable, ORE_ANDESITE_UPPER, (RegistryEntry<ConfiguredFeature<?, ?>>)reference11, 
/*     */ 
/*     */ 
/*     */         
/* 144 */         modifiersWithRarity(6, (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.fixed(64), YOffset.fixed(128))));
/*     */     
/* 146 */     PlacedFeatures.register(featureRegisterable, ORE_ANDESITE_LOWER, (RegistryEntry<ConfiguredFeature<?, ?>>)reference11, 
/* 147 */         modifiersWithCount(2, (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.fixed(0), YOffset.fixed(60))));
/*     */     
/* 149 */     PlacedFeatures.register(featureRegisterable, ORE_TUFF, (RegistryEntry<ConfiguredFeature<?, ?>>)reference12, 
/* 150 */         modifiersWithCount(2, (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.getBottom(), YOffset.fixed(0))));
/*     */     
/* 152 */     PlacedFeatures.register(featureRegisterable, ORE_COAL_UPPER, (RegistryEntry<ConfiguredFeature<?, ?>>)reference13, 
/* 153 */         modifiersWithCount(30, (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.fixed(136), YOffset.getTop())));
/*     */     
/* 155 */     PlacedFeatures.register(featureRegisterable, ORE_COAL_LOWER, (RegistryEntry<ConfiguredFeature<?, ?>>)reference14, 
/* 156 */         modifiersWithCount(20, (PlacementModifier)HeightRangePlacementModifier.trapezoid(YOffset.fixed(0), YOffset.fixed(192))));
/*     */     
/* 158 */     PlacedFeatures.register(featureRegisterable, ORE_IRON_UPPER, (RegistryEntry<ConfiguredFeature<?, ?>>)reference15, 
/* 159 */         modifiersWithCount(90, (PlacementModifier)HeightRangePlacementModifier.trapezoid(YOffset.fixed(80), YOffset.fixed(384))));
/*     */     
/* 161 */     PlacedFeatures.register(featureRegisterable, ORE_IRON_MIDDLE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference15, 
/* 162 */         modifiersWithCount(10, (PlacementModifier)HeightRangePlacementModifier.trapezoid(YOffset.fixed(-24), YOffset.fixed(56))));
/*     */     
/* 164 */     PlacedFeatures.register(featureRegisterable, ORE_IRON_SMALL, (RegistryEntry<ConfiguredFeature<?, ?>>)reference16, 
/* 165 */         modifiersWithCount(10, (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.getBottom(), YOffset.fixed(72))));
/*     */     
/* 167 */     PlacedFeatures.register(featureRegisterable, ORE_GOLD_EXTRA, (RegistryEntry<ConfiguredFeature<?, ?>>)reference17, 
/* 168 */         modifiersWithCount(50, (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.fixed(32), YOffset.fixed(256))));
/*     */     
/* 170 */     PlacedFeatures.register(featureRegisterable, ORE_GOLD, (RegistryEntry<ConfiguredFeature<?, ?>>)reference18, 
/* 171 */         modifiersWithCount(4, (PlacementModifier)HeightRangePlacementModifier.trapezoid(YOffset.fixed(-64), YOffset.fixed(32))));
/*     */     
/* 173 */     PlacedFeatures.register(featureRegisterable, ORE_GOLD_LOWER, (RegistryEntry<ConfiguredFeature<?, ?>>)reference18, 
/*     */ 
/*     */ 
/*     */         
/* 177 */         modifiers((PlacementModifier)CountPlacementModifier.of((IntProvider)UniformIntProvider.create(0, 1)), (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.fixed(-64), YOffset.fixed(-48))));
/*     */     
/* 179 */     PlacedFeatures.register(featureRegisterable, ORE_REDSTONE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference19, 
/* 180 */         modifiersWithCount(4, (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.getBottom(), YOffset.fixed(15))));
/*     */     
/* 182 */     PlacedFeatures.register(featureRegisterable, ORE_REDSTONE_LOWER, (RegistryEntry<ConfiguredFeature<?, ?>>)reference19, 
/*     */ 
/*     */ 
/*     */         
/* 186 */         modifiersWithCount(8, (PlacementModifier)HeightRangePlacementModifier.trapezoid(YOffset.aboveBottom(-32), YOffset.aboveBottom(32))));
/*     */     
/* 188 */     PlacedFeatures.register(featureRegisterable, ORE_DIAMOND, (RegistryEntry<ConfiguredFeature<?, ?>>)reference20, 
/*     */ 
/*     */ 
/*     */         
/* 192 */         modifiersWithCount(7, (PlacementModifier)HeightRangePlacementModifier.trapezoid(YOffset.aboveBottom(-80), YOffset.aboveBottom(80))));
/*     */     
/* 194 */     PlacedFeatures.register(featureRegisterable, ORE_DIAMOND_MEDIUM, (RegistryEntry<ConfiguredFeature<?, ?>>)reference21, 
/* 195 */         modifiersWithCount(2, (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.fixed(-64), YOffset.fixed(-4))));
/*     */     
/* 197 */     PlacedFeatures.register(featureRegisterable, ORE_DIAMOND_LARGE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference22, 
/*     */ 
/*     */ 
/*     */         
/* 201 */         modifiersWithRarity(9, (PlacementModifier)HeightRangePlacementModifier.trapezoid(YOffset.aboveBottom(-80), YOffset.aboveBottom(80))));
/*     */     
/* 203 */     PlacedFeatures.register(featureRegisterable, ORE_DIAMOND_BURIED, (RegistryEntry<ConfiguredFeature<?, ?>>)reference23, 
/*     */ 
/*     */ 
/*     */         
/* 207 */         modifiersWithCount(4, (PlacementModifier)HeightRangePlacementModifier.trapezoid(YOffset.aboveBottom(-80), YOffset.aboveBottom(80))));
/*     */     
/* 209 */     PlacedFeatures.register(featureRegisterable, ORE_LAPIS, (RegistryEntry<ConfiguredFeature<?, ?>>)reference24, 
/* 210 */         modifiersWithCount(2, (PlacementModifier)HeightRangePlacementModifier.trapezoid(YOffset.fixed(-32), YOffset.fixed(32))));
/*     */     
/* 212 */     PlacedFeatures.register(featureRegisterable, ORE_LAPIS_BURIED, (RegistryEntry<ConfiguredFeature<?, ?>>)reference25, 
/* 213 */         modifiersWithCount(4, (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.getBottom(), YOffset.fixed(64))));
/*     */     
/* 215 */     PlacedFeatures.register(featureRegisterable, ORE_INFESTED, (RegistryEntry<ConfiguredFeature<?, ?>>)reference26, 
/* 216 */         modifiersWithCount(14, (PlacementModifier)HeightRangePlacementModifier.uniform(YOffset.getBottom(), YOffset.fixed(63))));
/*     */     
/* 218 */     PlacedFeatures.register(featureRegisterable, ORE_EMERALD, (RegistryEntry<ConfiguredFeature<?, ?>>)reference27, 
/* 219 */         modifiersWithCount(100, (PlacementModifier)HeightRangePlacementModifier.trapezoid(YOffset.fixed(-16), YOffset.fixed(480))));
/*     */     
/* 221 */     PlacedFeatures.register(featureRegisterable, ORE_ANCIENT_DEBRIS_LARGE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference28, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 225 */           (PlacementModifier)SquarePlacementModifier.of(), 
/* 226 */           (PlacementModifier)HeightRangePlacementModifier.trapezoid(YOffset.fixed(8), YOffset.fixed(24)), 
/* 227 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 229 */     PlacedFeatures.register(featureRegisterable, ORE_DEBRIS_SMALL, (RegistryEntry<ConfiguredFeature<?, ?>>)reference29, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 233 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.EIGHT_ABOVE_AND_BELOW_RANGE, 
/*     */           
/* 235 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 237 */     PlacedFeatures.register(featureRegisterable, ORE_COPPER, (RegistryEntry<ConfiguredFeature<?, ?>>)reference30, 
/* 238 */         modifiersWithCount(16, (PlacementModifier)HeightRangePlacementModifier.trapezoid(YOffset.fixed(-16), YOffset.fixed(112))));
/*     */     
/* 240 */     PlacedFeatures.register(featureRegisterable, ORE_COPPER_LARGE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference31, 
/*     */ 
/*     */ 
/*     */         
/* 244 */         modifiersWithCount(16, (PlacementModifier)HeightRangePlacementModifier.trapezoid(YOffset.fixed(-16), YOffset.fixed(112))));
/*     */     
/* 246 */     PlacedFeatures.register(featureRegisterable, ORE_CLAY, (RegistryEntry<ConfiguredFeature<?, ?>>)reference32, modifiersWithCount(46, PlacedFeatures.BOTTOM_TO_120_RANGE));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\OrePlacedFeatures.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */