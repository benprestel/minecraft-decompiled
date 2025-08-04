/*     */ package net.minecraft.world.gen.feature;
/*     */ 
/*     */ import java.util.List;
/*     */ import net.minecraft.registry.Registerable;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.math.intprovider.BiasedToBottomIntProvider;
/*     */ import net.minecraft.util.math.intprovider.IntProvider;
/*     */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*     */ import net.minecraft.world.gen.placementmodifier.BiomePlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.CountMultilayerPlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.CountPlacementModifier;
/*     */ import net.minecraft.world.gen.placementmodifier.PlacementModifier;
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
/*     */ public class NetherPlacedFeatures
/*     */ {
/*     */   public static final RegistryKey<PlacedFeature> DELTA = PlacedFeatures.of("delta");
/*     */   public static final RegistryKey<PlacedFeature> SMALL_BASALT_COLUMNS = PlacedFeatures.of("small_basalt_columns");
/*     */   public static final RegistryKey<PlacedFeature> LARGE_BASALT_COLUMNS = PlacedFeatures.of("large_basalt_columns");
/*     */   public static final RegistryKey<PlacedFeature> BASALT_BLOBS = PlacedFeatures.of("basalt_blobs");
/*     */   public static final RegistryKey<PlacedFeature> BLACKSTONE_BLOBS = PlacedFeatures.of("blackstone_blobs");
/*     */   public static final RegistryKey<PlacedFeature> GLOWSTONE_EXTRA = PlacedFeatures.of("glowstone_extra");
/*     */   public static final RegistryKey<PlacedFeature> GLOWSTONE = PlacedFeatures.of("glowstone");
/*     */   public static final RegistryKey<PlacedFeature> CRIMSON_FOREST_VEGETATION = PlacedFeatures.of("crimson_forest_vegetation");
/*     */   public static final RegistryKey<PlacedFeature> WARPED_FOREST_VEGETATION = PlacedFeatures.of("warped_forest_vegetation");
/*     */   public static final RegistryKey<PlacedFeature> NETHER_SPROUTS = PlacedFeatures.of("nether_sprouts");
/*     */   
/*     */   public static void bootstrap(Registerable<PlacedFeature> featureRegisterable) {
/*  40 */     RegistryEntryLookup<ConfiguredFeature<?, ?>> registryEntryLookup = featureRegisterable.getRegistryLookup(RegistryKeys.CONFIGURED_FEATURE);
/*  41 */     RegistryEntry.Reference reference1 = registryEntryLookup.getOrThrow(NetherConfiguredFeatures.DELTA);
/*  42 */     RegistryEntry.Reference reference2 = registryEntryLookup.getOrThrow(NetherConfiguredFeatures.SMALL_BASALT_COLUMNS);
/*  43 */     RegistryEntry.Reference reference3 = registryEntryLookup.getOrThrow(NetherConfiguredFeatures.SMALL_BASALT_COLUMNS_TEMP);
/*  44 */     RegistryEntry.Reference reference4 = registryEntryLookup.getOrThrow(NetherConfiguredFeatures.BASALT_BLOBS);
/*  45 */     RegistryEntry.Reference reference5 = registryEntryLookup.getOrThrow(NetherConfiguredFeatures.BLACKSTONE_BLOBS);
/*  46 */     RegistryEntry.Reference reference6 = registryEntryLookup.getOrThrow(NetherConfiguredFeatures.GLOWSTONE_EXTRA);
/*  47 */     RegistryEntry.Reference reference7 = registryEntryLookup.getOrThrow(NetherConfiguredFeatures.CRIMSON_FOREST_VEGETATION);
/*  48 */     RegistryEntry.Reference reference8 = registryEntryLookup.getOrThrow(NetherConfiguredFeatures.WARPED_FOREST_VEGETATION);
/*  49 */     RegistryEntry.Reference reference9 = registryEntryLookup.getOrThrow(NetherConfiguredFeatures.NETHER_SPROUTS);
/*  50 */     RegistryEntry.Reference reference10 = registryEntryLookup.getOrThrow(NetherConfiguredFeatures.TWISTING_VINES);
/*  51 */     RegistryEntry.Reference reference11 = registryEntryLookup.getOrThrow(NetherConfiguredFeatures.WEEPING_VINES);
/*  52 */     RegistryEntry.Reference reference12 = registryEntryLookup.getOrThrow(NetherConfiguredFeatures.PATCH_CRIMSON_ROOTS);
/*  53 */     RegistryEntry.Reference reference13 = registryEntryLookup.getOrThrow(NetherConfiguredFeatures.BASALT_PILLAR);
/*  54 */     RegistryEntry.Reference reference14 = registryEntryLookup.getOrThrow(NetherConfiguredFeatures.SPRING_LAVA_NETHER);
/*  55 */     RegistryEntry.Reference reference15 = registryEntryLookup.getOrThrow(NetherConfiguredFeatures.SPRING_NETHER_CLOSED);
/*  56 */     RegistryEntry.Reference reference16 = registryEntryLookup.getOrThrow(NetherConfiguredFeatures.SPRING_NETHER_OPEN);
/*  57 */     RegistryEntry.Reference reference17 = registryEntryLookup.getOrThrow(NetherConfiguredFeatures.PATCH_SOUL_FIRE);
/*  58 */     RegistryEntry.Reference reference18 = registryEntryLookup.getOrThrow(NetherConfiguredFeatures.PATCH_FIRE);
/*  59 */     PlacedFeatures.register(featureRegisterable, DELTA, (RegistryEntry<ConfiguredFeature<?, ?>>)reference1, new PlacementModifier[] { (PlacementModifier)CountMultilayerPlacementModifier.of(40), (PlacementModifier)BiomePlacementModifier.of() });
/*  60 */     PlacedFeatures.register(featureRegisterable, SMALL_BASALT_COLUMNS, (RegistryEntry<ConfiguredFeature<?, ?>>)reference2, new PlacementModifier[] { (PlacementModifier)CountMultilayerPlacementModifier.of(4), (PlacementModifier)BiomePlacementModifier.of() });
/*  61 */     PlacedFeatures.register(featureRegisterable, LARGE_BASALT_COLUMNS, (RegistryEntry<ConfiguredFeature<?, ?>>)reference3, new PlacementModifier[] { (PlacementModifier)CountMultilayerPlacementModifier.of(2), (PlacementModifier)BiomePlacementModifier.of() });
/*  62 */     PlacedFeatures.register(featureRegisterable, BASALT_BLOBS, (RegistryEntry<ConfiguredFeature<?, ?>>)reference4, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/*  66 */           (PlacementModifier)CountPlacementModifier.of(75), 
/*  67 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.BOTTOM_TO_TOP_RANGE, 
/*     */           
/*  69 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/*  71 */     PlacedFeatures.register(featureRegisterable, BLACKSTONE_BLOBS, (RegistryEntry<ConfiguredFeature<?, ?>>)reference5, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/*  75 */           (PlacementModifier)CountPlacementModifier.of(25), 
/*  76 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.BOTTOM_TO_TOP_RANGE, 
/*     */           
/*  78 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/*  80 */     PlacedFeatures.register(featureRegisterable, GLOWSTONE_EXTRA, (RegistryEntry<ConfiguredFeature<?, ?>>)reference6, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/*  84 */           (PlacementModifier)CountPlacementModifier.of((IntProvider)BiasedToBottomIntProvider.create(0, 9)), 
/*  85 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.FOUR_ABOVE_AND_BELOW_RANGE, 
/*     */           
/*  87 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/*  89 */     PlacedFeatures.register(featureRegisterable, GLOWSTONE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference6, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/*  93 */           (PlacementModifier)CountPlacementModifier.of(10), 
/*  94 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.BOTTOM_TO_TOP_RANGE, 
/*     */           
/*  96 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/*  98 */     PlacedFeatures.register(featureRegisterable, CRIMSON_FOREST_VEGETATION, (RegistryEntry<ConfiguredFeature<?, ?>>)reference7, new PlacementModifier[] { (PlacementModifier)CountMultilayerPlacementModifier.of(6), (PlacementModifier)BiomePlacementModifier.of() });
/*  99 */     PlacedFeatures.register(featureRegisterable, WARPED_FOREST_VEGETATION, (RegistryEntry<ConfiguredFeature<?, ?>>)reference8, new PlacementModifier[] { (PlacementModifier)CountMultilayerPlacementModifier.of(5), (PlacementModifier)BiomePlacementModifier.of() });
/* 100 */     PlacedFeatures.register(featureRegisterable, NETHER_SPROUTS, (RegistryEntry<ConfiguredFeature<?, ?>>)reference9, new PlacementModifier[] { (PlacementModifier)CountMultilayerPlacementModifier.of(4), (PlacementModifier)BiomePlacementModifier.of() });
/* 101 */     PlacedFeatures.register(featureRegisterable, TWISTING_VINES, (RegistryEntry<ConfiguredFeature<?, ?>>)reference10, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 105 */           (PlacementModifier)CountPlacementModifier.of(10), 
/* 106 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.BOTTOM_TO_TOP_RANGE, 
/*     */           
/* 108 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 110 */     PlacedFeatures.register(featureRegisterable, WEEPING_VINES, (RegistryEntry<ConfiguredFeature<?, ?>>)reference11, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 114 */           (PlacementModifier)CountPlacementModifier.of(10), 
/* 115 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.BOTTOM_TO_TOP_RANGE, 
/*     */           
/* 117 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 119 */     PlacedFeatures.register(featureRegisterable, PATCH_CRIMSON_ROOTS, (RegistryEntry<ConfiguredFeature<?, ?>>)reference12, new PlacementModifier[] { PlacedFeatures.BOTTOM_TO_TOP_RANGE, (PlacementModifier)BiomePlacementModifier.of() });
/* 120 */     PlacedFeatures.register(featureRegisterable, BASALT_PILLAR, (RegistryEntry<ConfiguredFeature<?, ?>>)reference13, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 124 */           (PlacementModifier)CountPlacementModifier.of(10), 
/* 125 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.BOTTOM_TO_TOP_RANGE, 
/*     */           
/* 127 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 129 */     PlacedFeatures.register(featureRegisterable, SPRING_DELTA, (RegistryEntry<ConfiguredFeature<?, ?>>)reference14, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 133 */           (PlacementModifier)CountPlacementModifier.of(16), 
/* 134 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.FOUR_ABOVE_AND_BELOW_RANGE, 
/*     */           
/* 136 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 138 */     PlacedFeatures.register(featureRegisterable, SPRING_CLOSED, (RegistryEntry<ConfiguredFeature<?, ?>>)reference15, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 142 */           (PlacementModifier)CountPlacementModifier.of(16), 
/* 143 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.TEN_ABOVE_AND_BELOW_RANGE, 
/*     */           
/* 145 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 147 */     PlacedFeatures.register(featureRegisterable, SPRING_CLOSED_DOUBLE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference15, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 151 */           (PlacementModifier)CountPlacementModifier.of(32), 
/* 152 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.TEN_ABOVE_AND_BELOW_RANGE, 
/*     */           
/* 154 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 156 */     PlacedFeatures.register(featureRegisterable, SPRING_OPEN, (RegistryEntry<ConfiguredFeature<?, ?>>)reference16, new PlacementModifier[] {
/*     */ 
/*     */ 
/*     */           
/* 160 */           (PlacementModifier)CountPlacementModifier.of(8), 
/* 161 */           (PlacementModifier)SquarePlacementModifier.of(), PlacedFeatures.FOUR_ABOVE_AND_BELOW_RANGE, 
/*     */           
/* 163 */           (PlacementModifier)BiomePlacementModifier.of()
/*     */         });
/* 165 */     List<PlacementModifier> list = (List)List.of(
/* 166 */         CountPlacementModifier.of((IntProvider)UniformIntProvider.create(0, 5)), 
/* 167 */         SquarePlacementModifier.of(), PlacedFeatures.FOUR_ABOVE_AND_BELOW_RANGE, 
/*     */         
/* 169 */         BiomePlacementModifier.of());
/*     */     
/* 171 */     PlacedFeatures.register(featureRegisterable, PATCH_SOUL_FIRE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference17, list);
/* 172 */     PlacedFeatures.register(featureRegisterable, PATCH_FIRE, (RegistryEntry<ConfiguredFeature<?, ?>>)reference18, list);
/*     */   }
/*     */   
/*     */   public static final RegistryKey<PlacedFeature> TWISTING_VINES = PlacedFeatures.of("twisting_vines");
/*     */   public static final RegistryKey<PlacedFeature> WEEPING_VINES = PlacedFeatures.of("weeping_vines");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_CRIMSON_ROOTS = PlacedFeatures.of("patch_crimson_roots");
/*     */   public static final RegistryKey<PlacedFeature> BASALT_PILLAR = PlacedFeatures.of("basalt_pillar");
/*     */   public static final RegistryKey<PlacedFeature> SPRING_DELTA = PlacedFeatures.of("spring_delta");
/*     */   public static final RegistryKey<PlacedFeature> SPRING_CLOSED = PlacedFeatures.of("spring_closed");
/*     */   public static final RegistryKey<PlacedFeature> SPRING_CLOSED_DOUBLE = PlacedFeatures.of("spring_closed_double");
/*     */   public static final RegistryKey<PlacedFeature> SPRING_OPEN = PlacedFeatures.of("spring_open");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_SOUL_FIRE = PlacedFeatures.of("patch_soul_fire");
/*     */   public static final RegistryKey<PlacedFeature> PATCH_FIRE = PlacedFeatures.of("patch_fire");
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\NetherPlacedFeatures.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */