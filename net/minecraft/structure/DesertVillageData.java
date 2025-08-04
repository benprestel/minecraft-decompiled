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
/*     */ public class DesertVillageData
/*     */ {
/*     */   public static final RegistryKey<StructurePool> TOWN_CENTERS_KEY = StructurePools.ofVanilla("village/desert/town_centers");
/*     */   
/*     */   public static void bootstrap(Registerable<StructurePool> poolRegisterable) {
/*  24 */     RegistryEntryLookup<PlacedFeature> registryEntryLookup = poolRegisterable.getRegistryLookup(RegistryKeys.PLACED_FEATURE);
/*  25 */     RegistryEntry.Reference reference1 = registryEntryLookup.getOrThrow(VillagePlacedFeatures.PATCH_CACTUS);
/*  26 */     RegistryEntry.Reference reference2 = registryEntryLookup.getOrThrow(VillagePlacedFeatures.PILE_HAY);
/*  27 */     RegistryEntryLookup<StructureProcessorList> registryEntryLookup2 = poolRegisterable.getRegistryLookup(RegistryKeys.PROCESSOR_LIST);
/*  28 */     RegistryEntry.Reference reference3 = registryEntryLookup2.getOrThrow(StructureProcessorLists.ZOMBIE_DESERT);
/*  29 */     RegistryEntry.Reference reference4 = registryEntryLookup2.getOrThrow(StructureProcessorLists.FARM_DESERT);
/*  30 */     RegistryEntryLookup<StructurePool> registryEntryLookup3 = poolRegisterable.getRegistryLookup(RegistryKeys.TEMPLATE_POOL);
/*  31 */     RegistryEntry.Reference reference5 = registryEntryLookup3.getOrThrow(StructurePools.EMPTY);
/*  32 */     RegistryEntry.Reference reference6 = registryEntryLookup3.getOrThrow(TERMINATORS_KEY);
/*  33 */     RegistryEntry.Reference reference7 = registryEntryLookup3.getOrThrow(ZOMBIE_TERMINATORS_KEY);
/*  34 */     poolRegisterable.register(TOWN_CENTERS_KEY, new StructurePool((RegistryEntry)reference5, 
/*     */ 
/*     */ 
/*     */           
/*  38 */           (List)ImmutableList.of(
/*  39 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/town_centers/desert_meeting_point_1"), Integer.valueOf(98)), 
/*  40 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/town_centers/desert_meeting_point_2"), Integer.valueOf(98)), 
/*  41 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/town_centers/desert_meeting_point_3"), Integer.valueOf(49)), 
/*  42 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/zombie/town_centers/desert_meeting_point_1", (RegistryEntry)reference3), Integer.valueOf(2)), 
/*  43 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/zombie/town_centers/desert_meeting_point_2", (RegistryEntry)reference3), Integer.valueOf(2)), 
/*  44 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/zombie/town_centers/desert_meeting_point_3", (RegistryEntry)reference3), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  49 */     StructurePools.register(poolRegisterable, "village/desert/streets", new StructurePool((RegistryEntry)reference6, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  54 */           (List)ImmutableList.of(
/*  55 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/streets/corner_01"), Integer.valueOf(3)), 
/*  56 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/streets/corner_02"), Integer.valueOf(3)), 
/*  57 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/streets/straight_01"), Integer.valueOf(4)), 
/*  58 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/streets/straight_02"), Integer.valueOf(4)), 
/*  59 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/streets/straight_03"), Integer.valueOf(3)), 
/*  60 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/streets/crossroad_01"), Integer.valueOf(3)), 
/*  61 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/streets/crossroad_02"), Integer.valueOf(3)), 
/*  62 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/streets/crossroad_03"), Integer.valueOf(3)), 
/*  63 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/streets/square_01"), Integer.valueOf(3)), 
/*  64 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/streets/square_02"), Integer.valueOf(3)), 
/*  65 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/streets/turn_01"), Integer.valueOf(3))), StructurePool.Projection.TERRAIN_MATCHING));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  70 */     StructurePools.register(poolRegisterable, "village/desert/zombie/streets", new StructurePool((RegistryEntry)reference7, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  75 */           (List)ImmutableList.of(
/*  76 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/zombie/streets/corner_01"), Integer.valueOf(3)), 
/*  77 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/zombie/streets/corner_02"), Integer.valueOf(3)), 
/*  78 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/zombie/streets/straight_01"), Integer.valueOf(4)), 
/*  79 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/zombie/streets/straight_02"), Integer.valueOf(4)), 
/*  80 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/zombie/streets/straight_03"), Integer.valueOf(3)), 
/*  81 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/zombie/streets/crossroad_01"), Integer.valueOf(3)), 
/*  82 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/zombie/streets/crossroad_02"), Integer.valueOf(3)), 
/*  83 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/zombie/streets/crossroad_03"), Integer.valueOf(3)), 
/*  84 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/zombie/streets/square_01"), Integer.valueOf(3)), 
/*  85 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/zombie/streets/square_02"), Integer.valueOf(3)), 
/*  86 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/zombie/streets/turn_01"), Integer.valueOf(3))), StructurePool.Projection.TERRAIN_MATCHING));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  91 */     StructurePools.register(poolRegisterable, "village/desert/houses", new StructurePool((RegistryEntry)reference6, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  96 */           (List)ImmutableList.of(
/*  97 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/houses/desert_small_house_1"), Integer.valueOf(2)), 
/*  98 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/houses/desert_small_house_2"), Integer.valueOf(2)), 
/*  99 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/houses/desert_small_house_3"), Integer.valueOf(2)), 
/* 100 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/houses/desert_small_house_4"), Integer.valueOf(2)), 
/* 101 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/houses/desert_small_house_5"), Integer.valueOf(2)), 
/* 102 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/houses/desert_small_house_6"), Integer.valueOf(1)), 
/* 103 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/houses/desert_small_house_7"), Integer.valueOf(2)), 
/* 104 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/houses/desert_small_house_8"), Integer.valueOf(2)), 
/* 105 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/houses/desert_medium_house_1"), Integer.valueOf(2)), 
/* 106 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/houses/desert_medium_house_2"), Integer.valueOf(2)), 
/* 107 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/houses/desert_butcher_shop_1"), Integer.valueOf(2)), 
/* 108 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/houses/desert_tool_smith_1"), Integer.valueOf(2)), (Object[])new Pair[] { 
/* 109 */               Pair.of(StructurePoolElement.ofLegacySingle("village/desert/houses/desert_fletcher_house_1"), Integer.valueOf(2)), 
/* 110 */               Pair.of(StructurePoolElement.ofLegacySingle("village/desert/houses/desert_shepherd_house_1"), Integer.valueOf(2)), 
/* 111 */               Pair.of(StructurePoolElement.ofLegacySingle("village/desert/houses/desert_armorer_1"), Integer.valueOf(1)), 
/* 112 */               Pair.of(StructurePoolElement.ofLegacySingle("village/desert/houses/desert_fisher_1"), Integer.valueOf(2)), 
/* 113 */               Pair.of(StructurePoolElement.ofLegacySingle("village/desert/houses/desert_tannery_1"), Integer.valueOf(2)), 
/* 114 */               Pair.of(StructurePoolElement.ofLegacySingle("village/desert/houses/desert_cartographer_house_1"), Integer.valueOf(2)), 
/* 115 */               Pair.of(StructurePoolElement.ofLegacySingle("village/desert/houses/desert_library_1"), Integer.valueOf(2)), 
/* 116 */               Pair.of(StructurePoolElement.ofLegacySingle("village/desert/houses/desert_mason_1"), Integer.valueOf(2)), 
/* 117 */               Pair.of(StructurePoolElement.ofLegacySingle("village/desert/houses/desert_weaponsmith_1"), Integer.valueOf(2)), 
/* 118 */               Pair.of(StructurePoolElement.ofLegacySingle("village/desert/houses/desert_temple_1"), Integer.valueOf(2)), 
/* 119 */               Pair.of(StructurePoolElement.ofLegacySingle("village/desert/houses/desert_temple_2"), Integer.valueOf(2)), 
/* 120 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/houses/desert_large_farm_1", (RegistryEntry)reference4), Integer.valueOf(11)), 
/* 121 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/houses/desert_farm_1", (RegistryEntry)reference4), Integer.valueOf(4)), 
/* 122 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/houses/desert_farm_2", (RegistryEntry)reference4), Integer.valueOf(4)), 
/* 123 */               Pair.of(StructurePoolElement.ofLegacySingle("village/desert/houses/desert_animal_pen_1"), Integer.valueOf(2)), 
/* 124 */               Pair.of(StructurePoolElement.ofLegacySingle("village/desert/houses/desert_animal_pen_2"), Integer.valueOf(2)), 
/* 125 */               Pair.of(StructurePoolElement.ofEmpty(), Integer.valueOf(5)) }), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 130 */     StructurePools.register(poolRegisterable, "village/desert/zombie/houses", new StructurePool((RegistryEntry)reference7, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 135 */           (List)ImmutableList.of(
/* 136 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/zombie/houses/desert_small_house_1", (RegistryEntry)reference3), Integer.valueOf(2)), 
/* 137 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/zombie/houses/desert_small_house_2", (RegistryEntry)reference3), Integer.valueOf(2)), 
/* 138 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/zombie/houses/desert_small_house_3", (RegistryEntry)reference3), Integer.valueOf(2)), 
/* 139 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/zombie/houses/desert_small_house_4", (RegistryEntry)reference3), Integer.valueOf(2)), 
/* 140 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/zombie/houses/desert_small_house_5", (RegistryEntry)reference3), Integer.valueOf(2)), 
/* 141 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/zombie/houses/desert_small_house_6", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 142 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/zombie/houses/desert_small_house_7", (RegistryEntry)reference3), Integer.valueOf(2)), 
/* 143 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/zombie/houses/desert_small_house_8", (RegistryEntry)reference3), Integer.valueOf(2)), 
/* 144 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/zombie/houses/desert_medium_house_1", (RegistryEntry)reference3), Integer.valueOf(2)), 
/* 145 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/zombie/houses/desert_medium_house_2", (RegistryEntry)reference3), Integer.valueOf(2)), 
/* 146 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/houses/desert_butcher_shop_1", (RegistryEntry)reference3), Integer.valueOf(2)), 
/* 147 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/houses/desert_tool_smith_1", (RegistryEntry)reference3), Integer.valueOf(2)), (Object[])new Pair[] { 
/* 148 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/houses/desert_fletcher_house_1", (RegistryEntry)reference3), Integer.valueOf(2)), 
/* 149 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/houses/desert_shepherd_house_1", (RegistryEntry)reference3), Integer.valueOf(2)), 
/* 150 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/houses/desert_armorer_1", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 151 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/houses/desert_fisher_1", (RegistryEntry)reference3), Integer.valueOf(2)), 
/* 152 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/houses/desert_tannery_1", (RegistryEntry)reference3), Integer.valueOf(2)), 
/* 153 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/houses/desert_cartographer_house_1", (RegistryEntry)reference3), Integer.valueOf(2)), 
/* 154 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/houses/desert_library_1", (RegistryEntry)reference3), Integer.valueOf(2)), 
/* 155 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/houses/desert_mason_1", (RegistryEntry)reference3), Integer.valueOf(2)), 
/* 156 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/houses/desert_weaponsmith_1", (RegistryEntry)reference3), Integer.valueOf(2)), 
/* 157 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/houses/desert_temple_1", (RegistryEntry)reference3), Integer.valueOf(2)), 
/* 158 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/houses/desert_temple_2", (RegistryEntry)reference3), Integer.valueOf(2)), 
/* 159 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/houses/desert_large_farm_1", (RegistryEntry)reference3), Integer.valueOf(7)), 
/* 160 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/houses/desert_farm_1", (RegistryEntry)reference3), Integer.valueOf(4)), 
/* 161 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/houses/desert_farm_2", (RegistryEntry)reference3), Integer.valueOf(4)), 
/* 162 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/houses/desert_animal_pen_1", (RegistryEntry)reference3), Integer.valueOf(2)), 
/* 163 */               Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/houses/desert_animal_pen_2", (RegistryEntry)reference3), Integer.valueOf(2)), 
/* 164 */               Pair.of(StructurePoolElement.ofEmpty(), Integer.valueOf(5)) }), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 169 */     poolRegisterable.register(TERMINATORS_KEY, new StructurePool((RegistryEntry)reference5, 
/*     */ 
/*     */ 
/*     */           
/* 173 */           (List)ImmutableList.of(
/* 174 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/terminators/terminator_01"), Integer.valueOf(1)), 
/* 175 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/terminators/terminator_02"), Integer.valueOf(1))), StructurePool.Projection.TERRAIN_MATCHING));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 180 */     poolRegisterable.register(ZOMBIE_TERMINATORS_KEY, new StructurePool((RegistryEntry)reference5, 
/*     */ 
/*     */ 
/*     */           
/* 184 */           (List)ImmutableList.of(
/* 185 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/terminators/terminator_01"), Integer.valueOf(1)), 
/* 186 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/zombie/terminators/terminator_02"), Integer.valueOf(1))), StructurePool.Projection.TERRAIN_MATCHING));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 191 */     StructurePools.register(poolRegisterable, "village/desert/decor", new StructurePool((RegistryEntry)reference5, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 196 */           (List)ImmutableList.of(
/* 197 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/desert_lamp_1"), Integer.valueOf(10)), 
/* 198 */             Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference1), Integer.valueOf(4)), 
/* 199 */             Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference2), Integer.valueOf(4)), 
/* 200 */             Pair.of(StructurePoolElement.ofEmpty(), Integer.valueOf(10))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 205 */     StructurePools.register(poolRegisterable, "village/desert/zombie/decor", new StructurePool((RegistryEntry)reference5, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 210 */           (List)ImmutableList.of(
/* 211 */             Pair.of(StructurePoolElement.ofProcessedLegacySingle("village/desert/desert_lamp_1", (RegistryEntry)reference3), Integer.valueOf(10)), 
/* 212 */             Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference1), Integer.valueOf(4)), 
/* 213 */             Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference2), Integer.valueOf(4)), 
/* 214 */             Pair.of(StructurePoolElement.ofEmpty(), Integer.valueOf(10))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 219 */     StructurePools.register(poolRegisterable, "village/desert/villagers", new StructurePool((RegistryEntry)reference5, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 224 */           (List)ImmutableList.of(
/* 225 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/villagers/nitwit"), Integer.valueOf(1)), 
/* 226 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/villagers/baby"), Integer.valueOf(1)), 
/* 227 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/villagers/unemployed"), Integer.valueOf(10))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 232 */     StructurePools.register(poolRegisterable, "village/desert/camel", new StructurePool((RegistryEntry)reference5, 
/*     */ 
/*     */ 
/*     */           
/* 236 */           (List)ImmutableList.of(Pair.of(StructurePoolElement.ofLegacySingle("village/desert/camel_spawn"), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */     
/* 239 */     StructurePools.register(poolRegisterable, "village/desert/zombie/villagers", new StructurePool((RegistryEntry)reference5, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 244 */           (List)ImmutableList.of(
/* 245 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/zombie/villagers/nitwit"), Integer.valueOf(1)), 
/* 246 */             Pair.of(StructurePoolElement.ofLegacySingle("village/desert/zombie/villagers/unemployed"), Integer.valueOf(10))), StructurePool.Projection.RIGID));
/*     */   }
/*     */   
/*     */   private static final RegistryKey<StructurePool> TERMINATORS_KEY = StructurePools.ofVanilla("village/desert/terminators");
/*     */   private static final RegistryKey<StructurePool> ZOMBIE_TERMINATORS_KEY = StructurePools.ofVanilla("village/desert/zombie/terminators");
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\DesertVillageData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */