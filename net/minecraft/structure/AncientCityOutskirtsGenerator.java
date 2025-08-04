/*     */ package net.minecraft.structure;
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.mojang.datafixers.util.Pair;
/*     */ import java.util.List;
/*     */ import net.minecraft.registry.Registerable;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.structure.pool.StructurePool;
/*     */ import net.minecraft.structure.pool.StructurePoolElement;
/*     */ import net.minecraft.structure.pool.StructurePools;
/*     */ import net.minecraft.structure.processor.StructureProcessorList;
/*     */ import net.minecraft.structure.processor.StructureProcessorLists;
/*     */ import net.minecraft.world.gen.feature.PlacedFeature;
/*     */ import net.minecraft.world.gen.feature.UndergroundPlacedFeatures;
/*     */ 
/*     */ public class AncientCityOutskirtsGenerator {
/*     */   public static void bootstrap(Registerable<StructurePool> poolRegisterable) {
/*  19 */     RegistryEntryLookup<PlacedFeature> registryEntryLookup = poolRegisterable.getRegistryLookup(RegistryKeys.PLACED_FEATURE);
/*  20 */     RegistryEntry.Reference reference1 = registryEntryLookup.getOrThrow(UndergroundPlacedFeatures.SCULK_PATCH_ANCIENT_CITY);
/*  21 */     RegistryEntryLookup<StructureProcessorList> registryEntryLookup2 = poolRegisterable.getRegistryLookup(RegistryKeys.PROCESSOR_LIST);
/*  22 */     RegistryEntry.Reference reference2 = registryEntryLookup2.getOrThrow(StructureProcessorLists.ANCIENT_CITY_GENERIC_DEGRADATION);
/*  23 */     RegistryEntry.Reference reference3 = registryEntryLookup2.getOrThrow(StructureProcessorLists.ANCIENT_CITY_WALLS_DEGRADATION);
/*  24 */     RegistryEntryLookup<StructurePool> registryEntryLookup3 = poolRegisterable.getRegistryLookup(RegistryKeys.TEMPLATE_POOL);
/*  25 */     RegistryEntry.Reference reference4 = registryEntryLookup3.getOrThrow(StructurePools.EMPTY);
/*  26 */     StructurePools.register(poolRegisterable, "ancient_city/structures", new StructurePool((RegistryEntry)reference4, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  31 */           (List)ImmutableList.of(
/*  32 */             Pair.of(StructurePoolElement.ofEmpty(), Integer.valueOf(7)), 
/*  33 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/structures/barracks", (RegistryEntry)reference2), Integer.valueOf(4)), 
/*  34 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/structures/chamber_1", (RegistryEntry)reference2), Integer.valueOf(4)), 
/*  35 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/structures/chamber_2", (RegistryEntry)reference2), Integer.valueOf(4)), 
/*  36 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/structures/chamber_3", (RegistryEntry)reference2), Integer.valueOf(4)), 
/*  37 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/structures/sauna_1", (RegistryEntry)reference2), Integer.valueOf(4)), 
/*  38 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/structures/small_statue", (RegistryEntry)reference2), Integer.valueOf(4)), 
/*  39 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/structures/large_ruin_1", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  40 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/structures/tall_ruin_1", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  41 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/structures/tall_ruin_2", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  42 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/structures/tall_ruin_3", (RegistryEntry)reference2), Integer.valueOf(2)), 
/*  43 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/structures/tall_ruin_4", (RegistryEntry)reference2), Integer.valueOf(2)), (Object[])new Pair[] {
/*  44 */               Pair.of(StructurePoolElement.ofList((List)ImmutableList.of(
/*     */ 
/*     */                     
/*  47 */                     StructurePoolElement.ofProcessedSingle("ancient_city/structures/camp_1", (RegistryEntry)reference2), 
/*  48 */                     StructurePoolElement.ofProcessedSingle("ancient_city/structures/camp_2", (RegistryEntry)reference2), 
/*  49 */                     StructurePoolElement.ofProcessedSingle("ancient_city/structures/camp_3", (RegistryEntry)reference2))), 
/*     */ 
/*     */                 
/*  52 */                 Integer.valueOf(1)), 
/*     */               
/*  54 */               Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/structures/medium_ruin_1", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  55 */               Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/structures/medium_ruin_2", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  56 */               Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/structures/small_ruin_1", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  57 */               Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/structures/small_ruin_2", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  58 */               Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/structures/large_pillar_1", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  59 */               Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/structures/medium_pillar_1", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  60 */               Pair.of(StructurePoolElement.ofList((List)ImmutableList.of(StructurePoolElement.ofSingle("ancient_city/structures/ice_box_1"))), Integer.valueOf(1))
/*     */             }), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */     
/*  65 */     StructurePools.register(poolRegisterable, "ancient_city/sculk", new StructurePool((RegistryEntry)reference4, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  70 */           (List)ImmutableList.of(Pair.of(StructurePoolElement.ofFeature((RegistryEntry)reference1), Integer.valueOf(6)), Pair.of(StructurePoolElement.ofEmpty(), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */     
/*  74 */     StructurePools.register(poolRegisterable, "ancient_city/walls", new StructurePool((RegistryEntry)reference4, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  79 */           (List)ImmutableList.of(
/*  80 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/walls/intact_corner_wall_1", (RegistryEntry)reference3), Integer.valueOf(1)), 
/*  81 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/walls/intact_intersection_wall_1", (RegistryEntry)reference3), Integer.valueOf(1)), 
/*  82 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/walls/intact_lshape_wall_1", (RegistryEntry)reference3), Integer.valueOf(1)), 
/*  83 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/walls/intact_horizontal_wall_1", (RegistryEntry)reference3), Integer.valueOf(1)), 
/*  84 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/walls/intact_horizontal_wall_2", (RegistryEntry)reference3), Integer.valueOf(1)), 
/*  85 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/walls/intact_horizontal_wall_stairs_1", (RegistryEntry)reference3), Integer.valueOf(1)), 
/*  86 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/walls/intact_horizontal_wall_stairs_2", (RegistryEntry)reference3), Integer.valueOf(1)), 
/*  87 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/walls/intact_horizontal_wall_stairs_3", (RegistryEntry)reference3), Integer.valueOf(1)), 
/*  88 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/walls/intact_horizontal_wall_stairs_4", (RegistryEntry)reference3), Integer.valueOf(4)), 
/*  89 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/walls/intact_horizontal_wall_passage_1", (RegistryEntry)reference3), Integer.valueOf(3)), 
/*  90 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/walls/ruined_corner_wall_1", (RegistryEntry)reference3), Integer.valueOf(1)), 
/*  91 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/walls/ruined_corner_wall_2", (RegistryEntry)reference3), Integer.valueOf(1)), (Object[])new Pair[] {
/*  92 */               Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/walls/ruined_horizontal_wall_stairs_1", (RegistryEntry)reference3), Integer.valueOf(2)), 
/*  93 */               Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/walls/ruined_horizontal_wall_stairs_2", (RegistryEntry)reference3), Integer.valueOf(2)), 
/*  94 */               Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/walls/ruined_horizontal_wall_stairs_3", (RegistryEntry)reference3), Integer.valueOf(3)), 
/*  95 */               Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/walls/ruined_horizontal_wall_stairs_4", (RegistryEntry)reference3), Integer.valueOf(3))
/*     */             }), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */     
/* 100 */     StructurePools.register(poolRegisterable, "ancient_city/walls/no_corners", new StructurePool((RegistryEntry)reference4, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 105 */           (List)ImmutableList.of(
/* 106 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/walls/intact_horizontal_wall_1", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 107 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/walls/intact_horizontal_wall_2", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 108 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/walls/intact_horizontal_wall_stairs_1", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 109 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/walls/intact_horizontal_wall_stairs_2", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 110 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/walls/intact_horizontal_wall_stairs_3", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 111 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/walls/intact_horizontal_wall_stairs_4", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 112 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/walls/intact_horizontal_wall_stairs_5", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 113 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/walls/intact_horizontal_wall_bridge", (RegistryEntry)reference3), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 118 */     StructurePools.register(poolRegisterable, "ancient_city/city_center/walls", new StructurePool((RegistryEntry)reference4, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 123 */           (List)ImmutableList.of(
/* 124 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/city_center/walls/bottom_1", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 125 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/city_center/walls/bottom_2", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 126 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/city_center/walls/bottom_left_corner", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 127 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/city_center/walls/bottom_right_corner_1", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 128 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/city_center/walls/bottom_right_corner_2", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 129 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/city_center/walls/left", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 130 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/city_center/walls/right", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 131 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/city_center/walls/top", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 132 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/city_center/walls/top_right_corner", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 133 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/city_center/walls/top_left_corner", (RegistryEntry)reference2), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 138 */     StructurePools.register(poolRegisterable, "ancient_city/city/entrance", new StructurePool((RegistryEntry)reference4, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 143 */           (List)ImmutableList.of(
/* 144 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/city/entrance/entrance_connector", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 145 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/city/entrance/entrance_path_1", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 146 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/city/entrance/entrance_path_2", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 147 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/city/entrance/entrance_path_3", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 148 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/city/entrance/entrance_path_4", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 149 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/city/entrance/entrance_path_5", (RegistryEntry)reference2), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\AncientCityOutskirtsGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */