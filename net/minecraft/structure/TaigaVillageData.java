/*     */ package net.minecraft.structure;
/*     */ 
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import java.util.List;
/*     */ import net.minecraft.registry.Registerable;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.structure.pool.StructurePool;
/*     */ import net.minecraft.structure.pool.StructurePoolElement;
/*     */ import net.minecraft.structure.pool.StructurePools;
/*     */ import net.minecraft.structure.processor.StructureProcessorList;
/*     */ import net.minecraft.structure.processor.StructureProcessorLists;
/*     */ import net.minecraft.world.gen.feature.PlacedFeature;
/*     */ import net.minecraft.world.gen.feature.VillagePlacedFeatures;
/*     */ 
/*     */ public class TaigaVillageData {
/*     */   public static final RegistryKey<StructurePool> TOWN_CENTERS_KEY = StructurePools.ofVanilla("village/taiga/town_centers");
/*     */   
/*     */   public static void bootstrap(Registerable<StructurePool> poolRegisterable) {
/*  23 */     RegistryEntryLookup<PlacedFeature> registryEntryLookup = poolRegisterable.getRegistryLookup(RegistryKeys.PLACED_FEATURE);
/*  24 */     RegistryEntry.Reference reference1 = registryEntryLookup.getOrThrow(VillagePlacedFeatures.SPRUCE);
/*  25 */     RegistryEntry.Reference reference2 = registryEntryLookup.getOrThrow(VillagePlacedFeatures.PINE);
/*  26 */     RegistryEntry.Reference reference3 = registryEntryLookup.getOrThrow(VillagePlacedFeatures.PILE_PUMPKIN);
/*  27 */     RegistryEntry.Reference reference4 = registryEntryLookup.getOrThrow(VillagePlacedFeatures.PATCH_TAIGA_GRASS);
/*  28 */     RegistryEntry.Reference reference5 = registryEntryLookup.getOrThrow(VillagePlacedFeatures.PATCH_BERRY_BUSH);
/*  29 */     RegistryEntryLookup<StructureProcessorList> registryEntryLookup2 = poolRegisterable.getRegistryLookup(RegistryKeys.PROCESSOR_LIST);
/*  30 */     RegistryEntry.Reference reference6 = registryEntryLookup2.getOrThrow(StructureProcessorLists.MOSSIFY_10_PERCENT);
/*  31 */     RegistryEntry.Reference reference7 = registryEntryLookup2.getOrThrow(StructureProcessorLists.ZOMBIE_TAIGA);
/*  32 */     RegistryEntry.Reference reference8 = registryEntryLookup2.getOrThrow(StructureProcessorLists.STREET_SNOWY_OR_TAIGA);
/*  33 */     RegistryEntry.Reference reference9 = registryEntryLookup2.getOrThrow(StructureProcessorLists.FARM_TAIGA);
/*  34 */     RegistryEntryLookup<StructurePool> registryEntryLookup3 = poolRegisterable.getRegistryLookup(RegistryKeys.TEMPLATE_POOL);
/*  35 */     RegistryEntry.Reference reference10 = registryEntryLookup3.getOrThrow(StructurePools.EMPTY);
/*  36 */     RegistryEntry.Reference reference11 = registryEntryLookup3.getOrThrow(TERMINATORS_KEY);
/*  37 */     poolRegisterable.register(TOWN_CENTERS_KEY, new StructurePool((RegistryEntry)reference10, 
/*     */ 
/*     */ 
/*     */           
/*  41 */           (List)ImmutableList.of(
/*  42 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/town_centers/taiga_meeting_point_1", (RegistryEntry)reference6), Integer.valueOf(49)), 
/*  43 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/town_centers/taiga_meeting_point_2", (RegistryEntry)reference6), Integer.valueOf(49)), 
/*  44 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/town_centers/taiga_meeting_point_1", (RegistryEntry)reference7), Integer.valueOf(1)), 
/*  45 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/town_centers/taiga_meeting_point_2", (RegistryEntry)reference7), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  50 */     StructurePools.register(poolRegisterable, "village/taiga/streets", new StructurePool((RegistryEntry)reference11, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  55 */           (List)ImmutableList.of(
/*  56 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/streets/corner_01", (RegistryEntry)reference8), Integer.valueOf(2)), 
/*  57 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/streets/corner_02", (RegistryEntry)reference8), Integer.valueOf(2)), 
/*  58 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/streets/corner_03", (RegistryEntry)reference8), Integer.valueOf(2)), 
/*  59 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/streets/straight_01", (RegistryEntry)reference8), Integer.valueOf(4)), 
/*  60 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/streets/straight_02", (RegistryEntry)reference8), Integer.valueOf(4)), 
/*  61 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/streets/straight_03", (RegistryEntry)reference8), Integer.valueOf(4)), 
/*  62 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/streets/straight_04", (RegistryEntry)reference8), Integer.valueOf(7)), 
/*  63 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/streets/straight_05", (RegistryEntry)reference8), Integer.valueOf(7)), 
/*  64 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/streets/straight_06", (RegistryEntry)reference8), Integer.valueOf(4)), 
/*  65 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/streets/crossroad_01", (RegistryEntry)reference8), Integer.valueOf(1)), 
/*  66 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/streets/crossroad_02", (RegistryEntry)reference8), Integer.valueOf(1)), 
/*  67 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/streets/crossroad_03", (RegistryEntry)reference8), Integer.valueOf(2)), (Object[])new Pair[] {
/*  68 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/streets/crossroad_04", (RegistryEntry)reference8), Integer.valueOf(2)), 
/*  69 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/streets/crossroad_05", (RegistryEntry)reference8), Integer.valueOf(2)), 
/*  70 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/streets/crossroad_06", (RegistryEntry)reference8), Integer.valueOf(2)), 
/*  71 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/streets/turn_01", (RegistryEntry)reference8), Integer.valueOf(3))
/*     */             }), StructurePool.Projection.TERRAIN_MATCHING));
/*     */ 
/*     */ 
/*     */     
/*  76 */     StructurePools.register(poolRegisterable, "village/taiga/zombie/streets", new StructurePool((RegistryEntry)reference11, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  81 */           (List)ImmutableList.of(
/*  82 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/streets/corner_01", (RegistryEntry)reference8), Integer.valueOf(2)), 
/*  83 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/streets/corner_02", (RegistryEntry)reference8), Integer.valueOf(2)), 
/*  84 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/streets/corner_03", (RegistryEntry)reference8), Integer.valueOf(2)), 
/*  85 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/streets/straight_01", (RegistryEntry)reference8), Integer.valueOf(4)), 
/*  86 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/streets/straight_02", (RegistryEntry)reference8), Integer.valueOf(4)), 
/*  87 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/streets/straight_03", (RegistryEntry)reference8), Integer.valueOf(4)), 
/*  88 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/streets/straight_04", (RegistryEntry)reference8), Integer.valueOf(7)), 
/*  89 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/streets/straight_05", (RegistryEntry)reference8), Integer.valueOf(7)), 
/*  90 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/streets/straight_06", (RegistryEntry)reference8), Integer.valueOf(4)), 
/*  91 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/streets/crossroad_01", (RegistryEntry)reference8), Integer.valueOf(1)), 
/*  92 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/streets/crossroad_02", (RegistryEntry)reference8), Integer.valueOf(1)), 
/*  93 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/streets/crossroad_03", (RegistryEntry)reference8), Integer.valueOf(2)), (Object[])new Pair[] {
/*  94 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/streets/crossroad_04", (RegistryEntry)reference8), Integer.valueOf(2)), 
/*  95 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/streets/crossroad_05", (RegistryEntry)reference8), Integer.valueOf(2)), 
/*  96 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/streets/crossroad_06", (RegistryEntry)reference8), Integer.valueOf(2)), 
/*  97 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/streets/turn_01", (RegistryEntry)reference8), Integer.valueOf(3))
/*     */             }), StructurePool.Projection.TERRAIN_MATCHING));
/*     */ 
/*     */ 
/*     */     
/* 102 */     StructurePools.register(poolRegisterable, "village/taiga/houses", new StructurePool((RegistryEntry)reference11, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 107 */           (List)ImmutableList.of(
/* 108 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_small_house_1", (RegistryEntry)reference6), Integer.valueOf(4)), 
/* 109 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_small_house_2", (RegistryEntry)reference6), Integer.valueOf(4)), 
/* 110 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_small_house_3", (RegistryEntry)reference6), Integer.valueOf(4)), 
/* 111 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_small_house_4", (RegistryEntry)reference6), Integer.valueOf(4)), 
/* 112 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_small_house_5", (RegistryEntry)reference6), Integer.valueOf(4)), 
/* 113 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_medium_house_1", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 114 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_medium_house_2", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 115 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_medium_house_3", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 116 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_medium_house_4", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 117 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_butcher_shop_1", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 118 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_tool_smith_1", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 119 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_fletcher_house_1", (RegistryEntry)reference6), Integer.valueOf(2)), (Object[])new Pair[] { 
/* 120 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_shepherds_house_1", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 121 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_armorer_house_1", (RegistryEntry)reference6), Integer.valueOf(1)), 
/* 122 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_armorer_2", (RegistryEntry)reference6), Integer.valueOf(1)), 
/* 123 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_fisher_cottage_1", (RegistryEntry)reference6), Integer.valueOf(3)), 
/* 124 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_tannery_1", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 125 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_cartographer_house_1", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 126 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_library_1", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 127 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_masons_house_1", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 128 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_weaponsmith_1", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 129 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_weaponsmith_2", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 130 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_temple_1", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 131 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_large_farm_1", (RegistryEntry)reference9), Integer.valueOf(6)), 
/* 132 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_large_farm_2", (RegistryEntry)reference9), Integer.valueOf(6)), 
/* 133 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_small_farm_1", (RegistryEntry)reference6), Integer.valueOf(1)), 
/* 134 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_animal_pen_1", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 135 */               Pair.of(StructurePoolElement.ofEmpty(), Integer.valueOf(6)) }), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 140 */     StructurePools.register(poolRegisterable, "village/taiga/zombie/houses", new StructurePool((RegistryEntry)reference11, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 145 */           (List)ImmutableList.of(
/* 146 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/houses/taiga_small_house_1", (RegistryEntry)reference7), Integer.valueOf(4)), 
/* 147 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/houses/taiga_small_house_2", (RegistryEntry)reference7), Integer.valueOf(4)), 
/* 148 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/houses/taiga_small_house_3", (RegistryEntry)reference7), Integer.valueOf(4)), 
/* 149 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/houses/taiga_small_house_4", (RegistryEntry)reference7), Integer.valueOf(4)), 
/* 150 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/houses/taiga_small_house_5", (RegistryEntry)reference7), Integer.valueOf(4)), 
/* 151 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/houses/taiga_medium_house_1", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 152 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/houses/taiga_medium_house_2", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 153 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/houses/taiga_medium_house_3", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 154 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/houses/taiga_medium_house_4", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 155 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_butcher_shop_1", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 156 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/houses/taiga_tool_smith_1", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 157 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_fletcher_house_1", (RegistryEntry)reference7), Integer.valueOf(2)), (Object[])new Pair[] { 
/* 158 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/houses/taiga_shepherds_house_1", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 159 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_armorer_house_1", (RegistryEntry)reference7), Integer.valueOf(1)), 
/* 160 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/houses/taiga_fisher_cottage_1", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 161 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_tannery_1", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 162 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/houses/taiga_cartographer_house_1", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 163 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/houses/taiga_library_1", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 164 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_masons_house_1", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 165 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_weaponsmith_1", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 166 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/houses/taiga_weaponsmith_2", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 167 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/houses/taiga_temple_1", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 168 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_large_farm_1", (RegistryEntry)reference7), Integer.valueOf(6)), 
/* 169 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/zombie/houses/taiga_large_farm_2", (RegistryEntry)reference7), Integer.valueOf(6)), 
/* 170 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_small_farm_1", (RegistryEntry)reference7), Integer.valueOf(1)), 
/* 171 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/taiga/houses/taiga_animal_pen_1", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 172 */               Pair.of(StructurePoolElement.ofEmpty(), Integer.valueOf(6)) }), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 177 */     poolRegisterable.register(TERMINATORS_KEY, new StructurePool((RegistryEntry)reference10, 
/*     */ 
/*     */ 
/*     */           
/* 181 */           (List)ImmutableList.of(
/* 182 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/terminators/terminator_01", (RegistryEntry)reference8), Integer.valueOf(1)), 
/* 183 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/terminators/terminator_02", (RegistryEntry)reference8), Integer.valueOf(1)), 
/* 184 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/terminators/terminator_03", (RegistryEntry)reference8), Integer.valueOf(1)), 
/* 185 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/terminators/terminator_04", (RegistryEntry)reference8), Integer.valueOf(1))), StructurePool.Projection.TERRAIN_MATCHING));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 190 */     StructurePools.register(poolRegisterable, "village/taiga/decor", new StructurePool((RegistryEntry)reference10, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 195 */           (List)ImmutableList.of(
/* 196 */             Pair.of(StructurePoolElement.ofLegacySingle("village/taiga/taiga_lamp_post_1"), Integer.valueOf(10)), 
/* 197 */             Pair.of(StructurePoolElement.ofLegacySingle("village/taiga/taiga_decoration_1"), Integer.valueOf(4)), 
/* 198 */             Pair.of(StructurePoolElement.ofLegacySingle("village/taiga/taiga_decoration_2"), Integer.valueOf(1)), 
/* 199 */             Pair.of(StructurePoolElement.ofLegacySingle("village/taiga/taiga_decoration_3"), Integer.valueOf(1)), 
/* 200 */             Pair.of(StructurePoolElement.ofLegacySingle("village/taiga/taiga_decoration_4"), Integer.valueOf(1)), 
/* 201 */             Pair.of(StructurePoolElement.ofLegacySingle("village/taiga/taiga_decoration_5"), Integer.valueOf(2)), 
/* 202 */             Pair.of(StructurePoolElement.ofLegacySingle("village/taiga/taiga_decoration_6"), Integer.valueOf(1)), 
/* 203 */             Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference1), Integer.valueOf(4)), 
/* 204 */             Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference2), Integer.valueOf(4)), 
/* 205 */             Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference3), Integer.valueOf(2)), 
/* 206 */             Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference4), Integer.valueOf(4)), 
/* 207 */             Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference5), Integer.valueOf(1)), (Object[])new Pair[] {
/* 208 */               Pair.of(StructurePoolElement.ofEmpty(), Integer.valueOf(4))
/*     */             }), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */     
/* 213 */     StructurePools.register(poolRegisterable, "village/taiga/zombie/decor", new StructurePool((RegistryEntry)reference10, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 218 */           (List)ImmutableList.of(
/* 219 */             Pair.of(StructurePoolElement.ofLegacySingle("village/taiga/taiga_decoration_1"), Integer.valueOf(4)), 
/* 220 */             Pair.of(StructurePoolElement.ofLegacySingle("village/taiga/taiga_decoration_2"), Integer.valueOf(1)), 
/* 221 */             Pair.of(StructurePoolElement.ofLegacySingle("village/taiga/taiga_decoration_3"), Integer.valueOf(1)), 
/* 222 */             Pair.of(StructurePoolElement.ofLegacySingle("village/taiga/taiga_decoration_4"), Integer.valueOf(1)), 
/* 223 */             Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference1), Integer.valueOf(4)), 
/* 224 */             Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference2), Integer.valueOf(4)), 
/* 225 */             Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference3), Integer.valueOf(2)), 
/* 226 */             Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference4), Integer.valueOf(4)), 
/* 227 */             Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference5), Integer.valueOf(1)), 
/* 228 */             Pair.of(StructurePoolElement.ofEmpty(), Integer.valueOf(4))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 233 */     StructurePools.register(poolRegisterable, "village/taiga/villagers", new StructurePool((RegistryEntry)reference10, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 238 */           (List)ImmutableList.of(
/* 239 */             Pair.of(StructurePoolElement.ofLegacySingle("village/taiga/villagers/nitwit"), Integer.valueOf(1)), 
/* 240 */             Pair.of(StructurePoolElement.ofLegacySingle("village/taiga/villagers/baby"), Integer.valueOf(1)), 
/* 241 */             Pair.of(StructurePoolElement.ofLegacySingle("village/taiga/villagers/unemployed"), Integer.valueOf(10))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 246 */     StructurePools.register(poolRegisterable, "village/taiga/zombie/villagers", new StructurePool((RegistryEntry)reference10, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 251 */           (List)ImmutableList.of(
/* 252 */             Pair.of(StructurePoolElement.ofLegacySingle("village/taiga/zombie/villagers/nitwit"), Integer.valueOf(1)), 
/* 253 */             Pair.of(StructurePoolElement.ofLegacySingle("village/taiga/zombie/villagers/unemployed"), Integer.valueOf(10))), StructurePool.Projection.RIGID));
/*     */   }
/*     */   
/*     */   private static final RegistryKey<StructurePool> TERMINATORS_KEY = StructurePools.ofVanilla("village/taiga/terminators");
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\TaigaVillageData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */