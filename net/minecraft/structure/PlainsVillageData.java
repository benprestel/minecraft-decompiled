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
/*     */ public class PlainsVillageData {
/*     */   public static final RegistryKey<StructurePool> TOWN_CENTERS_KEY = StructurePools.ofVanilla("village/plains/town_centers");
/*     */   
/*     */   public static void bootstrap(Registerable<StructurePool> poolRegisterable) {
/*  23 */     RegistryEntryLookup<PlacedFeature> registryEntryLookup = poolRegisterable.getRegistryLookup(RegistryKeys.PLACED_FEATURE);
/*  24 */     RegistryEntry.Reference reference1 = registryEntryLookup.getOrThrow(VillagePlacedFeatures.OAK);
/*  25 */     RegistryEntry.Reference reference2 = registryEntryLookup.getOrThrow(VillagePlacedFeatures.FLOWER_PLAIN);
/*  26 */     RegistryEntry.Reference reference3 = registryEntryLookup.getOrThrow(VillagePlacedFeatures.PILE_HAY);
/*  27 */     RegistryEntryLookup<StructureProcessorList> registryEntryLookup2 = poolRegisterable.getRegistryLookup(RegistryKeys.PROCESSOR_LIST);
/*  28 */     RegistryEntry.Reference reference4 = registryEntryLookup2.getOrThrow(StructureProcessorLists.MOSSIFY_10_PERCENT);
/*  29 */     RegistryEntry.Reference reference5 = registryEntryLookup2.getOrThrow(StructureProcessorLists.MOSSIFY_20_PERCENT);
/*  30 */     RegistryEntry.Reference reference6 = registryEntryLookup2.getOrThrow(StructureProcessorLists.MOSSIFY_70_PERCENT);
/*  31 */     RegistryEntry.Reference reference7 = registryEntryLookup2.getOrThrow(StructureProcessorLists.ZOMBIE_PLAINS);
/*  32 */     RegistryEntry.Reference reference8 = registryEntryLookup2.getOrThrow(StructureProcessorLists.STREET_PLAINS);
/*  33 */     RegistryEntry.Reference reference9 = registryEntryLookup2.getOrThrow(StructureProcessorLists.FARM_PLAINS);
/*  34 */     RegistryEntryLookup<StructurePool> registryEntryLookup3 = poolRegisterable.getRegistryLookup(RegistryKeys.TEMPLATE_POOL);
/*  35 */     RegistryEntry.Reference reference10 = registryEntryLookup3.getOrThrow(StructurePools.EMPTY);
/*  36 */     RegistryEntry.Reference reference11 = registryEntryLookup3.getOrThrow(TERMINATORS_KEY);
/*  37 */     poolRegisterable.register(TOWN_CENTERS_KEY, new StructurePool((RegistryEntry)reference10, 
/*     */ 
/*     */ 
/*     */           
/*  41 */           (List)ImmutableList.of(
/*  42 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/town_centers/plains_fountain_01", (RegistryEntry)reference5), Integer.valueOf(50)), 
/*  43 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/town_centers/plains_meeting_point_1", (RegistryEntry)reference5), Integer.valueOf(50)), 
/*  44 */             Pair.of(StructurePoolElement.ofLegacySingle("village/plains/town_centers/plains_meeting_point_2"), Integer.valueOf(50)), 
/*  45 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/town_centers/plains_meeting_point_3", (RegistryEntry)reference6), Integer.valueOf(50)), 
/*  46 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/town_centers/plains_fountain_01", (RegistryEntry)reference7), Integer.valueOf(1)), 
/*  47 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/town_centers/plains_meeting_point_1", (RegistryEntry)reference7), Integer.valueOf(1)), 
/*  48 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/town_centers/plains_meeting_point_2", (RegistryEntry)reference7), Integer.valueOf(1)), 
/*  49 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/town_centers/plains_meeting_point_3", (RegistryEntry)reference7), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  54 */     StructurePools.register(poolRegisterable, "village/plains/streets", new StructurePool((RegistryEntry)reference11, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  59 */           (List)ImmutableList.of(
/*  60 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/streets/corner_01", (RegistryEntry)reference8), Integer.valueOf(2)), 
/*  61 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/streets/corner_02", (RegistryEntry)reference8), Integer.valueOf(2)), 
/*  62 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/streets/corner_03", (RegistryEntry)reference8), Integer.valueOf(2)), 
/*  63 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/streets/straight_01", (RegistryEntry)reference8), Integer.valueOf(4)), 
/*  64 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/streets/straight_02", (RegistryEntry)reference8), Integer.valueOf(4)), 
/*  65 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/streets/straight_03", (RegistryEntry)reference8), Integer.valueOf(7)), 
/*  66 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/streets/straight_04", (RegistryEntry)reference8), Integer.valueOf(7)), 
/*  67 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/streets/straight_05", (RegistryEntry)reference8), Integer.valueOf(3)), 
/*  68 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/streets/straight_06", (RegistryEntry)reference8), Integer.valueOf(4)), 
/*  69 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/streets/crossroad_01", (RegistryEntry)reference8), Integer.valueOf(2)), 
/*  70 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/streets/crossroad_02", (RegistryEntry)reference8), Integer.valueOf(1)), 
/*  71 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/streets/crossroad_03", (RegistryEntry)reference8), Integer.valueOf(2)), (Object[])new Pair[] {
/*  72 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/streets/crossroad_04", (RegistryEntry)reference8), Integer.valueOf(2)), 
/*  73 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/streets/crossroad_05", (RegistryEntry)reference8), Integer.valueOf(2)), 
/*  74 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/streets/crossroad_06", (RegistryEntry)reference8), Integer.valueOf(2)), 
/*  75 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/streets/turn_01", (RegistryEntry)reference8), Integer.valueOf(3))
/*     */             }), StructurePool.Projection.TERRAIN_MATCHING));
/*     */ 
/*     */ 
/*     */     
/*  80 */     StructurePools.register(poolRegisterable, "village/plains/zombie/streets", new StructurePool((RegistryEntry)reference11, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  85 */           (List)ImmutableList.of(
/*  86 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/streets/corner_01", (RegistryEntry)reference8), Integer.valueOf(2)), 
/*  87 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/streets/corner_02", (RegistryEntry)reference8), Integer.valueOf(2)), 
/*  88 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/streets/corner_03", (RegistryEntry)reference8), Integer.valueOf(2)), 
/*  89 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/streets/straight_01", (RegistryEntry)reference8), Integer.valueOf(4)), 
/*  90 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/streets/straight_02", (RegistryEntry)reference8), Integer.valueOf(4)), 
/*  91 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/streets/straight_03", (RegistryEntry)reference8), Integer.valueOf(7)), 
/*  92 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/streets/straight_04", (RegistryEntry)reference8), Integer.valueOf(7)), 
/*  93 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/streets/straight_05", (RegistryEntry)reference8), Integer.valueOf(3)), 
/*  94 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/streets/straight_06", (RegistryEntry)reference8), Integer.valueOf(4)), 
/*  95 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/streets/crossroad_01", (RegistryEntry)reference8), Integer.valueOf(2)), 
/*  96 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/streets/crossroad_02", (RegistryEntry)reference8), Integer.valueOf(1)), 
/*  97 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/streets/crossroad_03", (RegistryEntry)reference8), Integer.valueOf(2)), (Object[])new Pair[] {
/*  98 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/streets/crossroad_04", (RegistryEntry)reference8), Integer.valueOf(2)), 
/*  99 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/streets/crossroad_05", (RegistryEntry)reference8), Integer.valueOf(2)), 
/* 100 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/streets/crossroad_06", (RegistryEntry)reference8), Integer.valueOf(2)), 
/* 101 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/streets/turn_01", (RegistryEntry)reference8), Integer.valueOf(3))
/*     */             }), StructurePool.Projection.TERRAIN_MATCHING));
/*     */ 
/*     */ 
/*     */     
/* 106 */     StructurePools.register(poolRegisterable, "village/plains/houses", new StructurePool((RegistryEntry)reference11, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 111 */           (List)ImmutableList.of(
/* 112 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_small_house_1", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 113 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_small_house_2", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 114 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_small_house_3", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 115 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_small_house_4", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 116 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_small_house_5", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 117 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_small_house_6", (RegistryEntry)reference4), Integer.valueOf(1)), 
/* 118 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_small_house_7", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 119 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_small_house_8", (RegistryEntry)reference4), Integer.valueOf(3)), 
/* 120 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_medium_house_1", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 121 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_medium_house_2", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 122 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_big_house_1", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 123 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_butcher_shop_1", (RegistryEntry)reference4), Integer.valueOf(2)), (Object[])new Pair[] { 
/* 124 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_butcher_shop_2", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 125 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_tool_smith_1", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 126 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_fletcher_house_1", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 127 */               Pair.of(StructurePoolElement.ofLegacySingle("village/plains/houses/plains_shepherds_house_1"), Integer.valueOf(2)), 
/* 128 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_armorer_house_1", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 129 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_fisher_cottage_1", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 130 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_tannery_1", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 131 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_cartographer_1", (RegistryEntry)reference4), Integer.valueOf(1)), 
/* 132 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_library_1", (RegistryEntry)reference4), Integer.valueOf(5)), 
/* 133 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_library_2", (RegistryEntry)reference4), Integer.valueOf(1)), 
/* 134 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_masons_house_1", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 135 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_weaponsmith_1", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 136 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_temple_3", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 137 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_temple_4", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 138 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_stable_1", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 139 */               Pair.of(StructurePoolElement.ofLegacySingle("village/plains/houses/plains_stable_2"), Integer.valueOf(2)), 
/* 140 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_large_farm_1", (RegistryEntry)reference9), Integer.valueOf(4)), 
/* 141 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_small_farm_1", (RegistryEntry)reference9), Integer.valueOf(4)), 
/* 142 */               Pair.of(StructurePoolElement.ofLegacySingle("village/plains/houses/plains_animal_pen_1"), Integer.valueOf(1)), 
/* 143 */               Pair.of(StructurePoolElement.ofLegacySingle("village/plains/houses/plains_animal_pen_2"), Integer.valueOf(1)), 
/* 144 */               Pair.of(StructurePoolElement.ofLegacySingle("village/plains/houses/plains_animal_pen_3"), Integer.valueOf(5)), 
/* 145 */               Pair.of(StructurePoolElement.ofLegacySingle("village/plains/houses/plains_accessory_1"), Integer.valueOf(1)), 
/* 146 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_meeting_point_4", (RegistryEntry)reference6), Integer.valueOf(3)), 
/* 147 */               Pair.of(StructurePoolElement.ofLegacySingle("village/plains/houses/plains_meeting_point_5"), Integer.valueOf(1)), 
/* 148 */               Pair.of(StructurePoolElement.ofEmpty(), Integer.valueOf(10)) }), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 153 */     StructurePools.register(poolRegisterable, "village/plains/zombie/houses", new StructurePool((RegistryEntry)reference11, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 158 */           (List)ImmutableList.of(
/* 159 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/houses/plains_small_house_1", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 160 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/houses/plains_small_house_2", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 161 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/houses/plains_small_house_3", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 162 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/houses/plains_small_house_4", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 163 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/houses/plains_small_house_5", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 164 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/houses/plains_small_house_6", (RegistryEntry)reference7), Integer.valueOf(1)), 
/* 165 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/houses/plains_small_house_7", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 166 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/houses/plains_small_house_8", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 167 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/houses/plains_medium_house_1", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 168 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/houses/plains_medium_house_2", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 169 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/houses/plains_big_house_1", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 170 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_butcher_shop_1", (RegistryEntry)reference7), Integer.valueOf(2)), (Object[])new Pair[] { 
/* 171 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/houses/plains_butcher_shop_2", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 172 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_tool_smith_1", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 173 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/houses/plains_fletcher_house_1", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 174 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/houses/plains_shepherds_house_1", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 175 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_armorer_house_1", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 176 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_fisher_cottage_1", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 177 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_tannery_1", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 178 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_cartographer_1", (RegistryEntry)reference7), Integer.valueOf(1)), 
/* 179 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_library_1", (RegistryEntry)reference7), Integer.valueOf(3)), 
/* 180 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_library_2", (RegistryEntry)reference7), Integer.valueOf(1)), 
/* 181 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_masons_house_1", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 182 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_weaponsmith_1", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 183 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_temple_3", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 184 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_temple_4", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 185 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/houses/plains_stable_1", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 186 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_stable_2", (RegistryEntry)reference7), Integer.valueOf(2)), 
/* 187 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_large_farm_1", (RegistryEntry)reference7), Integer.valueOf(4)), 
/* 188 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_small_farm_1", (RegistryEntry)reference7), Integer.valueOf(4)), 
/* 189 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_animal_pen_1", (RegistryEntry)reference7), Integer.valueOf(1)), 
/* 190 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/houses/plains_animal_pen_2", (RegistryEntry)reference7), Integer.valueOf(1)), 
/* 191 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/houses/plains_animal_pen_3", (RegistryEntry)reference7), Integer.valueOf(5)), 
/* 192 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/houses/plains_meeting_point_4", (RegistryEntry)reference7), Integer.valueOf(3)), 
/* 193 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/zombie/houses/plains_meeting_point_5", (RegistryEntry)reference7), Integer.valueOf(1)), 
/* 194 */               Pair.of(StructurePoolElement.ofEmpty(), Integer.valueOf(10)) }), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 199 */     poolRegisterable.register(TERMINATORS_KEY, new StructurePool((RegistryEntry)reference10, 
/*     */ 
/*     */ 
/*     */           
/* 203 */           (List)ImmutableList.of(
/* 204 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/terminators/terminator_01", (RegistryEntry)reference8), Integer.valueOf(1)), 
/* 205 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/terminators/terminator_02", (RegistryEntry)reference8), Integer.valueOf(1)), 
/* 206 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/terminators/terminator_03", (RegistryEntry)reference8), Integer.valueOf(1)), 
/* 207 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/terminators/terminator_04", (RegistryEntry)reference8), Integer.valueOf(1))), StructurePool.Projection.TERRAIN_MATCHING));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 212 */     StructurePools.register(poolRegisterable, "village/plains/trees", new StructurePool((RegistryEntry)reference10, 
/*     */ 
/*     */           
/* 215 */           (List)ImmutableList.of(Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference1), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */     
/* 217 */     StructurePools.register(poolRegisterable, "village/plains/decor", new StructurePool((RegistryEntry)reference10, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 222 */           (List)ImmutableList.of(
/* 223 */             Pair.of(StructurePoolElement.ofLegacySingle("village/plains/plains_lamp_1"), Integer.valueOf(2)), 
/* 224 */             Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference1), Integer.valueOf(1)), 
/* 225 */             Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference2), Integer.valueOf(1)), 
/* 226 */             Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference3), Integer.valueOf(1)), 
/* 227 */             Pair.of(StructurePoolElement.ofEmpty(), Integer.valueOf(2))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 232 */     StructurePools.register(poolRegisterable, "village/plains/zombie/decor", new StructurePool((RegistryEntry)reference10, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 237 */           (List)ImmutableList.of(
/* 238 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/plains_lamp_1", (RegistryEntry)reference7), Integer.valueOf(1)), 
/* 239 */             Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference1), Integer.valueOf(1)), 
/* 240 */             Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference2), Integer.valueOf(1)), 
/* 241 */             Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference3), Integer.valueOf(1)), 
/* 242 */             Pair.of(StructurePoolElement.ofEmpty(), Integer.valueOf(2))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 247 */     StructurePools.register(poolRegisterable, "village/plains/villagers", new StructurePool((RegistryEntry)reference10, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 252 */           (List)ImmutableList.of(
/* 253 */             Pair.of(StructurePoolElement.ofLegacySingle("village/plains/villagers/nitwit"), Integer.valueOf(1)), 
/* 254 */             Pair.of(StructurePoolElement.ofLegacySingle("village/plains/villagers/baby"), Integer.valueOf(1)), 
/* 255 */             Pair.of(StructurePoolElement.ofLegacySingle("village/plains/villagers/unemployed"), Integer.valueOf(10))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 260 */     StructurePools.register(poolRegisterable, "village/plains/zombie/villagers", new StructurePool((RegistryEntry)reference10, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 265 */           (List)ImmutableList.of(
/* 266 */             Pair.of(StructurePoolElement.ofLegacySingle("village/plains/zombie/villagers/nitwit"), Integer.valueOf(1)), 
/* 267 */             Pair.of(StructurePoolElement.ofLegacySingle("village/plains/zombie/villagers/unemployed"), Integer.valueOf(10))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 272 */     StructurePools.register(poolRegisterable, "village/common/animals", new StructurePool((RegistryEntry)reference10, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 277 */           (List)ImmutableList.of(
/* 278 */             Pair.of(StructurePoolElement.ofLegacySingle("village/common/animals/cows_1"), Integer.valueOf(7)), 
/* 279 */             Pair.of(StructurePoolElement.ofLegacySingle("village/common/animals/pigs_1"), Integer.valueOf(7)), 
/* 280 */             Pair.of(StructurePoolElement.ofLegacySingle("village/common/animals/horses_1"), Integer.valueOf(1)), 
/* 281 */             Pair.of(StructurePoolElement.ofLegacySingle("village/common/animals/horses_2"), Integer.valueOf(1)), 
/* 282 */             Pair.of(StructurePoolElement.ofLegacySingle("village/common/animals/horses_3"), Integer.valueOf(1)), 
/* 283 */             Pair.of(StructurePoolElement.ofLegacySingle("village/common/animals/horses_4"), Integer.valueOf(1)), 
/* 284 */             Pair.of(StructurePoolElement.ofLegacySingle("village/common/animals/horses_5"), Integer.valueOf(1)), 
/* 285 */             Pair.of(StructurePoolElement.ofLegacySingle("village/common/animals/sheep_1"), Integer.valueOf(1)), 
/* 286 */             Pair.of(StructurePoolElement.ofLegacySingle("village/common/animals/sheep_2"), Integer.valueOf(1)), 
/* 287 */             Pair.of(StructurePoolElement.ofEmpty(), Integer.valueOf(5))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 292 */     StructurePools.register(poolRegisterable, "village/common/sheep", new StructurePool((RegistryEntry)reference10, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 297 */           (List)ImmutableList.of(
/* 298 */             Pair.of(StructurePoolElement.ofLegacySingle("village/common/animals/sheep_1"), Integer.valueOf(1)), 
/* 299 */             Pair.of(StructurePoolElement.ofLegacySingle("village/common/animals/sheep_2"), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 304 */     StructurePools.register(poolRegisterable, "village/common/cats", new StructurePool((RegistryEntry)reference10, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 309 */           (List)ImmutableList.of(
/* 310 */             Pair.of(StructurePoolElement.ofLegacySingle("village/common/animals/cat_black"), Integer.valueOf(1)), 
/* 311 */             Pair.of(StructurePoolElement.ofLegacySingle("village/common/animals/cat_british"), Integer.valueOf(1)), 
/* 312 */             Pair.of(StructurePoolElement.ofLegacySingle("village/common/animals/cat_calico"), Integer.valueOf(1)), 
/* 313 */             Pair.of(StructurePoolElement.ofLegacySingle("village/common/animals/cat_persian"), Integer.valueOf(1)), 
/* 314 */             Pair.of(StructurePoolElement.ofLegacySingle("village/common/animals/cat_ragdoll"), Integer.valueOf(1)), 
/* 315 */             Pair.of(StructurePoolElement.ofLegacySingle("village/common/animals/cat_red"), Integer.valueOf(1)), 
/* 316 */             Pair.of(StructurePoolElement.ofLegacySingle("village/common/animals/cat_siamese"), Integer.valueOf(1)), 
/* 317 */             Pair.of(StructurePoolElement.ofLegacySingle("village/common/animals/cat_tabby"), Integer.valueOf(1)), 
/* 318 */             Pair.of(StructurePoolElement.ofLegacySingle("village/common/animals/cat_white"), Integer.valueOf(1)), 
/* 319 */             Pair.of(StructurePoolElement.ofLegacySingle("village/common/animals/cat_jellie"), Integer.valueOf(1)), 
/* 320 */             Pair.of(StructurePoolElement.ofEmpty(), Integer.valueOf(3))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 325 */     StructurePools.register(poolRegisterable, "village/common/butcher_animals", new StructurePool((RegistryEntry)reference10, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 330 */           (List)ImmutableList.of(
/* 331 */             Pair.of(StructurePoolElement.ofLegacySingle("village/common/animals/cows_1"), Integer.valueOf(3)), 
/* 332 */             Pair.of(StructurePoolElement.ofLegacySingle("village/common/animals/pigs_1"), Integer.valueOf(3)), 
/* 333 */             Pair.of(StructurePoolElement.ofLegacySingle("village/common/animals/sheep_1"), Integer.valueOf(1)), 
/* 334 */             Pair.of(StructurePoolElement.ofLegacySingle("village/common/animals/sheep_2"), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 339 */     StructurePools.register(poolRegisterable, "village/common/iron_golem", new StructurePool((RegistryEntry)reference10, 
/*     */ 
/*     */ 
/*     */           
/* 343 */           (List)ImmutableList.of(Pair.of(StructurePoolElement.ofLegacySingle("village/common/iron_golem"), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */     
/* 346 */     StructurePools.register(poolRegisterable, "village/common/well_bottoms", new StructurePool((RegistryEntry)reference10, 
/*     */ 
/*     */ 
/*     */           
/* 350 */           (List)ImmutableList.of(Pair.of(StructurePoolElement.ofLegacySingle("village/common/well_bottom"), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */   }
/*     */   
/*     */   private static final RegistryKey<StructurePool> TERMINATORS_KEY = StructurePools.ofVanilla("village/plains/terminators");
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\PlainsVillageData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */