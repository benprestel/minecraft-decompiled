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
/*     */ public class SnowyVillageData {
/*     */   public static final RegistryKey<StructurePool> TOWN_CENTERS_KEY = StructurePools.ofVanilla("village/snowy/town_centers");
/*     */   
/*     */   public static void bootstrap(Registerable<StructurePool> poolRegisterable) {
/*  23 */     RegistryEntryLookup<PlacedFeature> registryEntryLookup = poolRegisterable.getRegistryLookup(RegistryKeys.PLACED_FEATURE);
/*  24 */     RegistryEntry.Reference reference1 = registryEntryLookup.getOrThrow(VillagePlacedFeatures.SPRUCE);
/*  25 */     RegistryEntry.Reference reference2 = registryEntryLookup.getOrThrow(VillagePlacedFeatures.PILE_SNOW);
/*  26 */     RegistryEntry.Reference reference3 = registryEntryLookup.getOrThrow(VillagePlacedFeatures.PILE_ICE);
/*  27 */     RegistryEntryLookup<StructureProcessorList> registryEntryLookup2 = poolRegisterable.getRegistryLookup(RegistryKeys.PROCESSOR_LIST);
/*  28 */     RegistryEntry.Reference reference4 = registryEntryLookup2.getOrThrow(StructureProcessorLists.STREET_SNOWY_OR_TAIGA);
/*  29 */     RegistryEntry.Reference reference5 = registryEntryLookup2.getOrThrow(StructureProcessorLists.FARM_SNOWY);
/*  30 */     RegistryEntry.Reference reference6 = registryEntryLookup2.getOrThrow(StructureProcessorLists.ZOMBIE_SNOWY);
/*  31 */     RegistryEntryLookup<StructurePool> registryEntryLookup3 = poolRegisterable.getRegistryLookup(RegistryKeys.TEMPLATE_POOL);
/*  32 */     RegistryEntry.Reference reference7 = registryEntryLookup3.getOrThrow(StructurePools.EMPTY);
/*  33 */     RegistryEntry.Reference reference8 = registryEntryLookup3.getOrThrow(TERMINATORS_KEY);
/*  34 */     poolRegisterable.register(TOWN_CENTERS_KEY, new StructurePool((RegistryEntry)reference7, 
/*     */ 
/*     */ 
/*     */           
/*  38 */           (List)ImmutableList.of(
/*  39 */             Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/town_centers/snowy_meeting_point_1"), Integer.valueOf(100)), 
/*  40 */             Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/town_centers/snowy_meeting_point_2"), Integer.valueOf(50)), 
/*  41 */             Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/town_centers/snowy_meeting_point_3"), Integer.valueOf(150)), 
/*  42 */             Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/zombie/town_centers/snowy_meeting_point_1"), Integer.valueOf(2)), 
/*  43 */             Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/zombie/town_centers/snowy_meeting_point_2"), Integer.valueOf(1)), 
/*  44 */             Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/zombie/town_centers/snowy_meeting_point_3"), Integer.valueOf(3))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  49 */     StructurePools.register(poolRegisterable, "village/snowy/streets", new StructurePool((RegistryEntry)reference8, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  54 */           (List)ImmutableList.of(
/*  55 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/streets/corner_01", (RegistryEntry)reference4), Integer.valueOf(2)), 
/*  56 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/streets/corner_02", (RegistryEntry)reference4), Integer.valueOf(2)), 
/*  57 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/streets/corner_03", (RegistryEntry)reference4), Integer.valueOf(2)), 
/*  58 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/streets/square_01", (RegistryEntry)reference4), Integer.valueOf(2)), 
/*  59 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/streets/straight_01", (RegistryEntry)reference4), Integer.valueOf(4)), 
/*  60 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/streets/straight_02", (RegistryEntry)reference4), Integer.valueOf(4)), 
/*  61 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/streets/straight_03", (RegistryEntry)reference4), Integer.valueOf(4)), 
/*  62 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/streets/straight_04", (RegistryEntry)reference4), Integer.valueOf(7)), 
/*  63 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/streets/straight_06", (RegistryEntry)reference4), Integer.valueOf(4)), 
/*  64 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/streets/straight_08", (RegistryEntry)reference4), Integer.valueOf(4)), 
/*  65 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/streets/crossroad_02", (RegistryEntry)reference4), Integer.valueOf(1)), 
/*  66 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/streets/crossroad_03", (RegistryEntry)reference4), Integer.valueOf(2)), (Object[])new Pair[] {
/*  67 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/streets/crossroad_04", (RegistryEntry)reference4), Integer.valueOf(2)), 
/*  68 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/streets/crossroad_05", (RegistryEntry)reference4), Integer.valueOf(2)), 
/*  69 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/streets/crossroad_06", (RegistryEntry)reference4), Integer.valueOf(2)), 
/*  70 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/streets/turn_01", (RegistryEntry)reference4), Integer.valueOf(3))
/*     */             }), StructurePool.Projection.TERRAIN_MATCHING));
/*     */ 
/*     */ 
/*     */     
/*  75 */     StructurePools.register(poolRegisterable, "village/snowy/zombie/streets", new StructurePool((RegistryEntry)reference8, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  80 */           (List)ImmutableList.of(
/*  81 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/zombie/streets/corner_01", (RegistryEntry)reference4), Integer.valueOf(2)), 
/*  82 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/zombie/streets/corner_02", (RegistryEntry)reference4), Integer.valueOf(2)), 
/*  83 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/zombie/streets/corner_03", (RegistryEntry)reference4), Integer.valueOf(2)), 
/*  84 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/zombie/streets/square_01", (RegistryEntry)reference4), Integer.valueOf(2)), 
/*  85 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/zombie/streets/straight_01", (RegistryEntry)reference4), Integer.valueOf(4)), 
/*  86 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/zombie/streets/straight_02", (RegistryEntry)reference4), Integer.valueOf(4)), 
/*  87 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/zombie/streets/straight_03", (RegistryEntry)reference4), Integer.valueOf(4)), 
/*  88 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/zombie/streets/straight_04", (RegistryEntry)reference4), Integer.valueOf(7)), 
/*  89 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/zombie/streets/straight_06", (RegistryEntry)reference4), Integer.valueOf(4)), 
/*  90 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/zombie/streets/straight_08", (RegistryEntry)reference4), Integer.valueOf(4)), 
/*  91 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/zombie/streets/crossroad_02", (RegistryEntry)reference4), Integer.valueOf(1)), 
/*  92 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/zombie/streets/crossroad_03", (RegistryEntry)reference4), Integer.valueOf(2)), (Object[])new Pair[] {
/*  93 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/zombie/streets/crossroad_04", (RegistryEntry)reference4), Integer.valueOf(2)), 
/*  94 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/zombie/streets/crossroad_05", (RegistryEntry)reference4), Integer.valueOf(2)), 
/*  95 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/zombie/streets/crossroad_06", (RegistryEntry)reference4), Integer.valueOf(2)), 
/*  96 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/zombie/streets/turn_01", (RegistryEntry)reference4), Integer.valueOf(3))
/*     */             }), StructurePool.Projection.TERRAIN_MATCHING));
/*     */ 
/*     */ 
/*     */     
/* 101 */     StructurePools.register(poolRegisterable, "village/snowy/houses", new StructurePool((RegistryEntry)reference8, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 106 */           (List)ImmutableList.of(
/* 107 */             Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/houses/snowy_small_house_1"), Integer.valueOf(2)), 
/* 108 */             Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/houses/snowy_small_house_2"), Integer.valueOf(2)), 
/* 109 */             Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/houses/snowy_small_house_3"), Integer.valueOf(2)), 
/* 110 */             Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/houses/snowy_small_house_4"), Integer.valueOf(3)), 
/* 111 */             Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/houses/snowy_small_house_5"), Integer.valueOf(2)), 
/* 112 */             Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/houses/snowy_small_house_6"), Integer.valueOf(2)), 
/* 113 */             Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/houses/snowy_small_house_7"), Integer.valueOf(2)), 
/* 114 */             Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/houses/snowy_small_house_8"), Integer.valueOf(2)), 
/* 115 */             Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/houses/snowy_medium_house_1"), Integer.valueOf(2)), 
/* 116 */             Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/houses/snowy_medium_house_2"), Integer.valueOf(2)), 
/* 117 */             Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/houses/snowy_medium_house_3"), Integer.valueOf(2)), 
/* 118 */             Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/houses/snowy_butchers_shop_1"), Integer.valueOf(2)), (Object[])new Pair[] { 
/* 119 */               Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/houses/snowy_butchers_shop_2"), Integer.valueOf(2)), 
/* 120 */               Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/houses/snowy_tool_smith_1"), Integer.valueOf(2)), 
/* 121 */               Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/houses/snowy_fletcher_house_1"), Integer.valueOf(2)), 
/* 122 */               Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/houses/snowy_shepherds_house_1"), Integer.valueOf(3)), 
/* 123 */               Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/houses/snowy_armorer_house_1"), Integer.valueOf(1)), 
/* 124 */               Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/houses/snowy_armorer_house_2"), Integer.valueOf(1)), 
/* 125 */               Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/houses/snowy_fisher_cottage"), Integer.valueOf(2)), 
/* 126 */               Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/houses/snowy_tannery_1"), Integer.valueOf(2)), 
/* 127 */               Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/houses/snowy_cartographer_house_1"), Integer.valueOf(2)), 
/* 128 */               Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/houses/snowy_library_1"), Integer.valueOf(2)), 
/* 129 */               Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/houses/snowy_masons_house_1"), Integer.valueOf(2)), 
/* 130 */               Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/houses/snowy_masons_house_2"), Integer.valueOf(2)), 
/* 131 */               Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/houses/snowy_weapon_smith_1"), Integer.valueOf(2)), 
/* 132 */               Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/houses/snowy_temple_1"), Integer.valueOf(2)), 
/* 133 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/houses/snowy_farm_1", (RegistryEntry)reference5), Integer.valueOf(3)), 
/* 134 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/houses/snowy_farm_2", (RegistryEntry)reference5), Integer.valueOf(3)), 
/* 135 */               Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/houses/snowy_animal_pen_1"), Integer.valueOf(2)), 
/* 136 */               Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/houses/snowy_animal_pen_2"), Integer.valueOf(2)), 
/* 137 */               Pair.of(StructurePoolElement.ofEmpty(), Integer.valueOf(6)) }), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 142 */     StructurePools.register(poolRegisterable, "village/snowy/zombie/houses", new StructurePool((RegistryEntry)reference8, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 147 */           (List)ImmutableList.of(
/* 148 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/zombie/houses/snowy_small_house_1", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 149 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/zombie/houses/snowy_small_house_2", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 150 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/zombie/houses/snowy_small_house_3", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 151 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/zombie/houses/snowy_small_house_4", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 152 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/zombie/houses/snowy_small_house_5", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 153 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/zombie/houses/snowy_small_house_6", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 154 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/zombie/houses/snowy_small_house_7", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 155 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/zombie/houses/snowy_small_house_8", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 156 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/zombie/houses/snowy_medium_house_1", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 157 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/zombie/houses/snowy_medium_house_2", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 158 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/zombie/houses/snowy_medium_house_3", (RegistryEntry)reference6), Integer.valueOf(1)), 
/* 159 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/houses/snowy_butchers_shop_1", (RegistryEntry)reference6), Integer.valueOf(2)), (Object[])new Pair[] { 
/* 160 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/houses/snowy_butchers_shop_2", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 161 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/houses/snowy_tool_smith_1", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 162 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/houses/snowy_fletcher_house_1", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 163 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/houses/snowy_shepherds_house_1", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 164 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/houses/snowy_armorer_house_1", (RegistryEntry)reference6), Integer.valueOf(1)), 
/* 165 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/houses/snowy_armorer_house_2", (RegistryEntry)reference6), Integer.valueOf(1)), 
/* 166 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/houses/snowy_fisher_cottage", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 167 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/houses/snowy_tannery_1", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 168 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/houses/snowy_cartographer_house_1", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 169 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/houses/snowy_library_1", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 170 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/houses/snowy_masons_house_1", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 171 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/houses/snowy_masons_house_2", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 172 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/houses/snowy_weapon_smith_1", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 173 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/houses/snowy_temple_1", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 174 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/houses/snowy_farm_1", (RegistryEntry)reference6), Integer.valueOf(3)), 
/* 175 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/houses/snowy_farm_2", (RegistryEntry)reference6), Integer.valueOf(3)), 
/* 176 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/houses/snowy_animal_pen_1", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 177 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/houses/snowy_animal_pen_2", (RegistryEntry)reference6), Integer.valueOf(2)), 
/* 178 */               Pair.of(StructurePoolElement.ofEmpty(), Integer.valueOf(6)) }), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 183 */     poolRegisterable.register(TERMINATORS_KEY, new StructurePool((RegistryEntry)reference7, 
/*     */ 
/*     */ 
/*     */           
/* 187 */           (List)ImmutableList.of(
/* 188 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/terminators/terminator_01", (RegistryEntry)reference4), Integer.valueOf(1)), 
/* 189 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/terminators/terminator_02", (RegistryEntry)reference4), Integer.valueOf(1)), 
/* 190 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/terminators/terminator_03", (RegistryEntry)reference4), Integer.valueOf(1)), 
/* 191 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/plains/terminators/terminator_04", (RegistryEntry)reference4), Integer.valueOf(1))), StructurePool.Projection.TERRAIN_MATCHING));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 196 */     StructurePools.register(poolRegisterable, "village/snowy/trees", new StructurePool((RegistryEntry)reference7, 
/*     */ 
/*     */           
/* 199 */           (List)ImmutableList.of(Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference1), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */     
/* 201 */     StructurePools.register(poolRegisterable, "village/snowy/decor", new StructurePool((RegistryEntry)reference7, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 206 */           (List)ImmutableList.of(
/* 207 */             Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/snowy_lamp_post_01"), Integer.valueOf(4)), 
/* 208 */             Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/snowy_lamp_post_02"), Integer.valueOf(4)), 
/* 209 */             Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/snowy_lamp_post_03"), Integer.valueOf(1)), 
/* 210 */             Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference1), Integer.valueOf(4)), 
/* 211 */             Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference2), Integer.valueOf(4)), 
/* 212 */             Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference3), Integer.valueOf(1)), 
/* 213 */             Pair.of(StructurePoolElement.ofEmpty(), Integer.valueOf(9))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 218 */     StructurePools.register(poolRegisterable, "village/snowy/zombie/decor", new StructurePool((RegistryEntry)reference7, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 223 */           (List)ImmutableList.of(
/* 224 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/snowy_lamp_post_01", (RegistryEntry)reference6), Integer.valueOf(1)), 
/* 225 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/snowy_lamp_post_02", (RegistryEntry)reference6), Integer.valueOf(1)), 
/* 226 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/snowy/snowy_lamp_post_03", (RegistryEntry)reference6), Integer.valueOf(1)), 
/* 227 */             Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference1), Integer.valueOf(4)), 
/* 228 */             Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference2), Integer.valueOf(4)), 
/* 229 */             Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference3), Integer.valueOf(4)), 
/* 230 */             Pair.of(StructurePoolElement.ofEmpty(), Integer.valueOf(7))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 235 */     StructurePools.register(poolRegisterable, "village/snowy/villagers", new StructurePool((RegistryEntry)reference7, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 240 */           (List)ImmutableList.of(
/* 241 */             Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/villagers/nitwit"), Integer.valueOf(1)), 
/* 242 */             Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/villagers/baby"), Integer.valueOf(1)), 
/* 243 */             Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/villagers/unemployed"), Integer.valueOf(10))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 248 */     StructurePools.register(poolRegisterable, "village/snowy/zombie/villagers", new StructurePool((RegistryEntry)reference7, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 253 */           (List)ImmutableList.of(
/* 254 */             Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/zombie/villagers/nitwit"), Integer.valueOf(1)), 
/* 255 */             Pair.of(StructurePoolElement.ofLegacySingle("village/snowy/zombie/villagers/unemployed"), Integer.valueOf(10))), StructurePool.Projection.RIGID));
/*     */   }
/*     */   
/*     */   private static final RegistryKey<StructurePool> TERMINATORS_KEY = StructurePools.ofVanilla("village/snowy/terminators");
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\SnowyVillageData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */