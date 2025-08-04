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
/*     */ public class SavannaVillageData
/*     */ {
/*     */   public static final RegistryKey<StructurePool> TOWN_CENTERS_KEY = StructurePools.ofVanilla("village/savanna/town_centers");
/*     */   
/*     */   public static void bootstrap(Registerable<StructurePool> poolRegisterable) {
/*  24 */     RegistryEntryLookup<PlacedFeature> registryEntryLookup = poolRegisterable.getRegistryLookup(RegistryKeys.PLACED_FEATURE);
/*  25 */     RegistryEntry.Reference reference1 = registryEntryLookup.getOrThrow(VillagePlacedFeatures.ACACIA);
/*  26 */     RegistryEntry.Reference reference2 = registryEntryLookup.getOrThrow(VillagePlacedFeatures.PILE_HAY);
/*  27 */     RegistryEntry.Reference reference3 = registryEntryLookup.getOrThrow(VillagePlacedFeatures.PILE_MELON);
/*  28 */     RegistryEntryLookup<StructureProcessorList> registryEntryLookup2 = poolRegisterable.getRegistryLookup(RegistryKeys.PROCESSOR_LIST);
/*  29 */     RegistryEntry.Reference reference4 = registryEntryLookup2.getOrThrow(StructureProcessorLists.ZOMBIE_SAVANNA);
/*  30 */     RegistryEntry.Reference reference5 = registryEntryLookup2.getOrThrow(StructureProcessorLists.STREET_SAVANNA);
/*  31 */     RegistryEntry.Reference reference6 = registryEntryLookup2.getOrThrow(StructureProcessorLists.FARM_SAVANNA);
/*  32 */     RegistryEntryLookup<StructurePool> registryEntryLookup3 = poolRegisterable.getRegistryLookup(RegistryKeys.TEMPLATE_POOL);
/*  33 */     RegistryEntry.Reference reference7 = registryEntryLookup3.getOrThrow(StructurePools.EMPTY);
/*  34 */     RegistryEntry.Reference reference8 = registryEntryLookup3.getOrThrow(TERMINATORS_KEY);
/*  35 */     RegistryEntry.Reference reference9 = registryEntryLookup3.getOrThrow(ZOMBIE_TERMINATORS_KEY);
/*  36 */     poolRegisterable.register(TOWN_CENTERS_KEY, new StructurePool((RegistryEntry)reference7, 
/*     */ 
/*     */ 
/*     */           
/*  40 */           (List)ImmutableList.of(
/*  41 */             Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/town_centers/savanna_meeting_point_1"), Integer.valueOf(100)), 
/*  42 */             Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/town_centers/savanna_meeting_point_2"), Integer.valueOf(50)), 
/*  43 */             Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/town_centers/savanna_meeting_point_3"), Integer.valueOf(150)), 
/*  44 */             Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/town_centers/savanna_meeting_point_4"), Integer.valueOf(150)), 
/*  45 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/town_centers/savanna_meeting_point_1", (RegistryEntry)reference4), Integer.valueOf(2)), 
/*  46 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/town_centers/savanna_meeting_point_2", (RegistryEntry)reference4), Integer.valueOf(1)), 
/*  47 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/town_centers/savanna_meeting_point_3", (RegistryEntry)reference4), Integer.valueOf(3)), 
/*  48 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/town_centers/savanna_meeting_point_4", (RegistryEntry)reference4), Integer.valueOf(3))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  53 */     StructurePools.register(poolRegisterable, "village/savanna/streets", new StructurePool((RegistryEntry)reference8, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  58 */           (List)ImmutableList.of(
/*  59 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/streets/corner_01", (RegistryEntry)reference5), Integer.valueOf(2)), 
/*  60 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/streets/corner_03", (RegistryEntry)reference5), Integer.valueOf(2)), 
/*  61 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/streets/straight_02", (RegistryEntry)reference5), Integer.valueOf(4)), 
/*  62 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/streets/straight_04", (RegistryEntry)reference5), Integer.valueOf(7)), 
/*  63 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/streets/straight_05", (RegistryEntry)reference5), Integer.valueOf(3)), 
/*  64 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/streets/straight_06", (RegistryEntry)reference5), Integer.valueOf(4)), 
/*  65 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/streets/straight_08", (RegistryEntry)reference5), Integer.valueOf(4)), 
/*  66 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/streets/straight_09", (RegistryEntry)reference5), Integer.valueOf(4)), 
/*  67 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/streets/straight_10", (RegistryEntry)reference5), Integer.valueOf(4)), 
/*  68 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/streets/straight_11", (RegistryEntry)reference5), Integer.valueOf(4)), 
/*  69 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/streets/crossroad_02", (RegistryEntry)reference5), Integer.valueOf(1)), 
/*  70 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/streets/crossroad_03", (RegistryEntry)reference5), Integer.valueOf(2)), (Object[])new Pair[] {
/*  71 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/streets/crossroad_04", (RegistryEntry)reference5), Integer.valueOf(2)), 
/*  72 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/streets/crossroad_05", (RegistryEntry)reference5), Integer.valueOf(2)), 
/*  73 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/streets/crossroad_06", (RegistryEntry)reference5), Integer.valueOf(2)), 
/*  74 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/streets/crossroad_07", (RegistryEntry)reference5), Integer.valueOf(2)), 
/*  75 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/streets/split_01", (RegistryEntry)reference5), Integer.valueOf(2)), 
/*  76 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/streets/split_02", (RegistryEntry)reference5), Integer.valueOf(2)), 
/*  77 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/streets/turn_01", (RegistryEntry)reference5), Integer.valueOf(3))
/*     */             }), StructurePool.Projection.TERRAIN_MATCHING));
/*     */ 
/*     */ 
/*     */     
/*  82 */     StructurePools.register(poolRegisterable, "village/savanna/zombie/streets", new StructurePool((RegistryEntry)reference9, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  87 */           (List)ImmutableList.of(
/*  88 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/streets/corner_01", (RegistryEntry)reference5), Integer.valueOf(2)), 
/*  89 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/streets/corner_03", (RegistryEntry)reference5), Integer.valueOf(2)), 
/*  90 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/streets/straight_02", (RegistryEntry)reference5), Integer.valueOf(4)), 
/*  91 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/streets/straight_04", (RegistryEntry)reference5), Integer.valueOf(7)), 
/*  92 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/streets/straight_05", (RegistryEntry)reference5), Integer.valueOf(3)), 
/*  93 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/streets/straight_06", (RegistryEntry)reference5), Integer.valueOf(4)), 
/*  94 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/streets/straight_08", (RegistryEntry)reference5), Integer.valueOf(4)), 
/*  95 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/streets/straight_09", (RegistryEntry)reference5), Integer.valueOf(4)), 
/*  96 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/streets/straight_10", (RegistryEntry)reference5), Integer.valueOf(4)), 
/*  97 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/streets/straight_11", (RegistryEntry)reference5), Integer.valueOf(4)), 
/*  98 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/streets/crossroad_02", (RegistryEntry)reference5), Integer.valueOf(1)), 
/*  99 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/streets/crossroad_03", (RegistryEntry)reference5), Integer.valueOf(2)), (Object[])new Pair[] {
/* 100 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/streets/crossroad_04", (RegistryEntry)reference5), Integer.valueOf(2)), 
/* 101 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/streets/crossroad_05", (RegistryEntry)reference5), Integer.valueOf(2)), 
/* 102 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/streets/crossroad_06", (RegistryEntry)reference5), Integer.valueOf(2)), 
/* 103 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/streets/crossroad_07", (RegistryEntry)reference5), Integer.valueOf(2)), 
/* 104 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/streets/split_01", (RegistryEntry)reference5), Integer.valueOf(2)), 
/* 105 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/streets/split_02", (RegistryEntry)reference5), Integer.valueOf(2)), 
/* 106 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/streets/turn_01", (RegistryEntry)reference5), Integer.valueOf(3))
/*     */             }), StructurePool.Projection.TERRAIN_MATCHING));
/*     */ 
/*     */ 
/*     */     
/* 111 */     StructurePools.register(poolRegisterable, "village/savanna/houses", new StructurePool((RegistryEntry)reference8, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 116 */           (List)ImmutableList.of(
/* 117 */             Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/houses/savanna_small_house_1"), Integer.valueOf(2)), 
/* 118 */             Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/houses/savanna_small_house_2"), Integer.valueOf(2)), 
/* 119 */             Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/houses/savanna_small_house_3"), Integer.valueOf(2)), 
/* 120 */             Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/houses/savanna_small_house_4"), Integer.valueOf(2)), 
/* 121 */             Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/houses/savanna_small_house_5"), Integer.valueOf(2)), 
/* 122 */             Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/houses/savanna_small_house_6"), Integer.valueOf(2)), 
/* 123 */             Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/houses/savanna_small_house_7"), Integer.valueOf(2)), 
/* 124 */             Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/houses/savanna_small_house_8"), Integer.valueOf(2)), 
/* 125 */             Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/houses/savanna_medium_house_1"), Integer.valueOf(2)), 
/* 126 */             Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/houses/savanna_medium_house_2"), Integer.valueOf(2)), 
/* 127 */             Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/houses/savanna_butchers_shop_1"), Integer.valueOf(2)), 
/* 128 */             Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/houses/savanna_butchers_shop_2"), Integer.valueOf(2)), (Object[])new Pair[] { 
/* 129 */               Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/houses/savanna_tool_smith_1"), Integer.valueOf(2)), 
/* 130 */               Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/houses/savanna_fletcher_house_1"), Integer.valueOf(2)), 
/* 131 */               Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/houses/savanna_shepherd_1"), Integer.valueOf(7)), 
/* 132 */               Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/houses/savanna_armorer_1"), Integer.valueOf(1)), 
/* 133 */               Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/houses/savanna_fisher_cottage_1"), Integer.valueOf(3)), 
/* 134 */               Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/houses/savanna_tannery_1"), Integer.valueOf(2)), 
/* 135 */               Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/houses/savanna_cartographer_1"), Integer.valueOf(2)), 
/* 136 */               Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/houses/savanna_library_1"), Integer.valueOf(2)), 
/* 137 */               Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/houses/savanna_mason_1"), Integer.valueOf(2)), 
/* 138 */               Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/houses/savanna_weaponsmith_1"), Integer.valueOf(2)), 
/* 139 */               Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/houses/savanna_weaponsmith_2"), Integer.valueOf(2)), 
/* 140 */               Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/houses/savanna_temple_1"), Integer.valueOf(2)), 
/* 141 */               Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/houses/savanna_temple_2"), Integer.valueOf(3)), 
/* 142 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/houses/savanna_large_farm_1", (RegistryEntry)reference6), Integer.valueOf(4)), 
/* 143 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/houses/savanna_large_farm_2", (RegistryEntry)reference6), Integer.valueOf(6)), 
/* 144 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/houses/savanna_small_farm", (RegistryEntry)reference6), Integer.valueOf(4)), 
/* 145 */               Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/houses/savanna_animal_pen_1"), Integer.valueOf(2)), 
/* 146 */               Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/houses/savanna_animal_pen_2"), Integer.valueOf(2)), 
/* 147 */               Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/houses/savanna_animal_pen_3"), Integer.valueOf(2)), 
/* 148 */               Pair.of(StructurePoolElement.ofEmpty(), Integer.valueOf(5)) }), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 153 */     StructurePools.register(poolRegisterable, "village/savanna/zombie/houses", new StructurePool((RegistryEntry)reference9, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 158 */           (List)ImmutableList.of(
/* 159 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/houses/savanna_small_house_1", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 160 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/houses/savanna_small_house_2", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 161 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/houses/savanna_small_house_3", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 162 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/houses/savanna_small_house_4", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 163 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/houses/savanna_small_house_5", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 164 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/houses/savanna_small_house_6", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 165 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/houses/savanna_small_house_7", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 166 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/houses/savanna_small_house_8", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 167 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/houses/savanna_medium_house_1", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 168 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/houses/savanna_medium_house_2", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 169 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/houses/savanna_butchers_shop_1", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 170 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/houses/savanna_butchers_shop_2", (RegistryEntry)reference4), Integer.valueOf(2)), (Object[])new Pair[] { 
/* 171 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/houses/savanna_tool_smith_1", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 172 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/houses/savanna_fletcher_house_1", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 173 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/houses/savanna_shepherd_1", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 174 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/houses/savanna_armorer_1", (RegistryEntry)reference4), Integer.valueOf(1)), 
/* 175 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/houses/savanna_fisher_cottage_1", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 176 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/houses/savanna_tannery_1", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 177 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/houses/savanna_cartographer_1", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 178 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/houses/savanna_library_1", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 179 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/houses/savanna_mason_1", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 180 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/houses/savanna_weaponsmith_1", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 181 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/houses/savanna_weaponsmith_2", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 182 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/houses/savanna_temple_1", (RegistryEntry)reference4), Integer.valueOf(1)), 
/* 183 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/houses/savanna_temple_2", (RegistryEntry)reference4), Integer.valueOf(3)), 
/* 184 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/houses/savanna_large_farm_1", (RegistryEntry)reference4), Integer.valueOf(4)), 
/* 185 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/houses/savanna_large_farm_2", (RegistryEntry)reference4), Integer.valueOf(4)), 
/* 186 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/houses/savanna_small_farm", (RegistryEntry)reference4), Integer.valueOf(4)), 
/* 187 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/houses/savanna_animal_pen_1", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 188 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/houses/savanna_animal_pen_2", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 189 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/houses/savanna_animal_pen_3", (RegistryEntry)reference4), Integer.valueOf(2)), 
/* 190 */               Pair.of(StructurePoolElement.ofEmpty(), Integer.valueOf(5)) }), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 195 */     poolRegisterable.register(TERMINATORS_KEY, new StructurePool((RegistryEntry)reference7, 
/*     */ 
/*     */ 
/*     */           
/* 199 */           (List)ImmutableList.of(
/* 200 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/terminators/terminator_01", (RegistryEntry)reference5), Integer.valueOf(1)), 
/* 201 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/terminators/terminator_02", (RegistryEntry)reference5), Integer.valueOf(1)), 
/* 202 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/terminators/terminator_03", (RegistryEntry)reference5), Integer.valueOf(1)), 
/* 203 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/terminators/terminator_04", (RegistryEntry)reference5), Integer.valueOf(1)), 
/* 204 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/terminators/terminator_05", (RegistryEntry)reference5), Integer.valueOf(1))), StructurePool.Projection.TERRAIN_MATCHING));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 209 */     poolRegisterable.register(ZOMBIE_TERMINATORS_KEY, new StructurePool((RegistryEntry)reference7, 
/*     */ 
/*     */ 
/*     */           
/* 213 */           (List)ImmutableList.of(
/* 214 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/terminators/terminator_01", (RegistryEntry)reference5), Integer.valueOf(1)), 
/* 215 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/terminators/terminator_02", (RegistryEntry)reference5), Integer.valueOf(1)), 
/* 216 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/terminators/terminator_03", (RegistryEntry)reference5), Integer.valueOf(1)), 
/* 217 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/terminators/terminator_04", (RegistryEntry)reference5), Integer.valueOf(1)), 
/* 218 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/zombie/terminators/terminator_05", (RegistryEntry)reference5), Integer.valueOf(1))), StructurePool.Projection.TERRAIN_MATCHING));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 223 */     StructurePools.register(poolRegisterable, "village/savanna/trees", new StructurePool((RegistryEntry)reference7, 
/*     */ 
/*     */           
/* 226 */           (List)ImmutableList.of(Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference1), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */     
/* 228 */     StructurePools.register(poolRegisterable, "village/savanna/decor", new StructurePool((RegistryEntry)reference7, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 233 */           (List)ImmutableList.of(
/* 234 */             Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/savanna_lamp_post_01"), Integer.valueOf(4)), 
/* 235 */             Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference1), Integer.valueOf(4)), 
/* 236 */             Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference2), Integer.valueOf(4)), 
/* 237 */             Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference3), Integer.valueOf(1)), 
/* 238 */             Pair.of(StructurePoolElement.ofEmpty(), Integer.valueOf(4))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 243 */     StructurePools.register(poolRegisterable, "village/savanna/zombie/decor", new StructurePool((RegistryEntry)reference7, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 248 */           (List)ImmutableList.of(
/* 249 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/savanna/savanna_lamp_post_01", (RegistryEntry)reference4), Integer.valueOf(4)), 
/* 250 */             Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference1), Integer.valueOf(4)), 
/* 251 */             Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference2), Integer.valueOf(4)), 
/* 252 */             Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference3), Integer.valueOf(1)), 
/* 253 */             Pair.of(StructurePoolElement.ofEmpty(), Integer.valueOf(4))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 258 */     StructurePools.register(poolRegisterable, "village/savanna/villagers", new StructurePool((RegistryEntry)reference7, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 263 */           (List)ImmutableList.of(
/* 264 */             Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/villagers/nitwit"), Integer.valueOf(1)), 
/* 265 */             Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/villagers/baby"), Integer.valueOf(1)), 
/* 266 */             Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/villagers/unemployed"), Integer.valueOf(10))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 271 */     StructurePools.register(poolRegisterable, "village/savanna/zombie/villagers", new StructurePool((RegistryEntry)reference7, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 276 */           (List)ImmutableList.of(
/* 277 */             Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/zombie/villagers/nitwit"), Integer.valueOf(1)), 
/* 278 */             Pair.of(StructurePoolElement.ofLegacySingle("village/savanna/zombie/villagers/unemployed"), Integer.valueOf(10))), StructurePool.Projection.RIGID));
/*     */   }
/*     */   
/*     */   private static final RegistryKey<StructurePool> TERMINATORS_KEY = StructurePools.ofVanilla("village/savanna/terminators");
/*     */   private static final RegistryKey<StructurePool> ZOMBIE_TERMINATORS_KEY = StructurePools.ofVanilla("village/savanna/zombie/terminators");
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\SavannaVillageData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */