/*     */ package net.minecraft.structure;
/*     */ 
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
/*     */ 
/*     */ public class TrailRuinsGenerator {
/*     */   public static final RegistryKey<StructurePool> TOWER = StructurePools.ofVanilla("trail_ruins/tower");
/*     */   
/*     */   public static void bootstrap(Registerable<StructurePool> poolRegisterable) {
/*  20 */     RegistryEntryLookup<StructurePool> registryEntryLookup = poolRegisterable.getRegistryLookup(RegistryKeys.TEMPLATE_POOL);
/*  21 */     RegistryEntry.Reference reference1 = registryEntryLookup.getOrThrow(StructurePools.EMPTY);
/*  22 */     RegistryEntryLookup<StructureProcessorList> registryEntryLookup2 = poolRegisterable.getRegistryLookup(RegistryKeys.PROCESSOR_LIST);
/*  23 */     RegistryEntry.Reference reference2 = registryEntryLookup2.getOrThrow(StructureProcessorLists.TRAIL_RUINS_HOUSES_ARCHAEOLOGY);
/*  24 */     RegistryEntry.Reference reference3 = registryEntryLookup2.getOrThrow(StructureProcessorLists.TRAIL_RUINS_ROADS_ARCHAEOLOGY);
/*  25 */     RegistryEntry.Reference reference4 = registryEntryLookup2.getOrThrow(StructureProcessorLists.TRAIL_RUINS_TOWER_TOP_ARCHAEOLOGY);
/*  26 */     poolRegisterable.register(TOWER, new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */           
/*  30 */           List.of(
/*  31 */             Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/tower_1", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  32 */             Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/tower_2", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  33 */             Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/tower_3", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  34 */             Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/tower_4", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  35 */             Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/tower_5", (RegistryEntry)reference2), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  40 */     StructurePools.register(poolRegisterable, "trail_ruins/tower/tower_top", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  45 */           List.of(
/*  46 */             Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/tower_top_1", (RegistryEntry)reference4), Integer.valueOf(1)), 
/*  47 */             Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/tower_top_2", (RegistryEntry)reference4), Integer.valueOf(1)), 
/*  48 */             Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/tower_top_3", (RegistryEntry)reference4), Integer.valueOf(1)), 
/*  49 */             Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/tower_top_4", (RegistryEntry)reference4), Integer.valueOf(1)), 
/*  50 */             Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/tower_top_5", (RegistryEntry)reference4), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  55 */     StructurePools.register(poolRegisterable, "trail_ruins/tower/additions", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  60 */           List.of(new Pair[] { 
/*  61 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/hall_1", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  62 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/hall_2", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  63 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/hall_3", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  64 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/hall_4", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  65 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/hall_5", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  66 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/large_hall_1", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  67 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/large_hall_2", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  68 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/large_hall_3", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  69 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/large_hall_4", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  70 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/large_hall_5", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  71 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/one_room_1", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  72 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/one_room_2", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  73 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/one_room_3", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  74 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/one_room_4", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  75 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/one_room_5", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  76 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/platform_1", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  77 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/platform_2", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  78 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/platform_3", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  79 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/platform_4", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  80 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/platform_5", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  81 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/stable_1", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  82 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/stable_2", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  83 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/stable_3", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  84 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/stable_4", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  85 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/tower/stable_5", (RegistryEntry)reference2), Integer.valueOf(1)) }), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  90 */     StructurePools.register(poolRegisterable, "trail_ruins/roads", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  95 */           List.of(
/*  96 */             Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/roads/long_road_end", (RegistryEntry)reference3), Integer.valueOf(1)), 
/*  97 */             Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/roads/road_end_1", (RegistryEntry)reference3), Integer.valueOf(1)), 
/*  98 */             Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/roads/road_section_1", (RegistryEntry)reference3), Integer.valueOf(1)), 
/*  99 */             Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/roads/road_section_2", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 100 */             Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/roads/road_section_3", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 101 */             Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/roads/road_section_4", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 102 */             Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/roads/road_spacer_1", (RegistryEntry)reference3), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 107 */     StructurePools.register(poolRegisterable, "trail_ruins/buildings", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 112 */           List.of(new Pair[] { 
/* 113 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/group_hall_1", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 114 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/group_hall_2", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 115 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/group_hall_3", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 116 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/group_hall_4", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 117 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/group_hall_5", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 118 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/large_room_1", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 119 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/large_room_2", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 120 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/large_room_3", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 121 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/large_room_4", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 122 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/large_room_5", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 123 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/one_room_1", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 124 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/one_room_2", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 125 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/one_room_3", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 126 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/one_room_4", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 127 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/one_room_5", (RegistryEntry)reference2), Integer.valueOf(1)) }), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 132 */     StructurePools.register(poolRegisterable, "trail_ruins/buildings/grouped", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 137 */           List.of(new Pair[] { 
/* 138 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/group_full_1", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 139 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/group_full_2", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 140 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/group_full_3", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 141 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/group_full_4", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 142 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/group_full_5", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 143 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/group_lower_1", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 144 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/group_lower_2", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 145 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/group_lower_3", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 146 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/group_lower_4", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 147 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/group_lower_5", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 148 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/group_upper_1", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 149 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/group_upper_2", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 150 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/group_upper_3", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 151 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/group_upper_4", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 152 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/group_upper_5", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 153 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/group_room_1", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 154 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/group_room_2", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 155 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/group_room_3", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 156 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/group_room_4", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 157 */               Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/buildings/group_room_5", (RegistryEntry)reference2), Integer.valueOf(1)) }), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 162 */     StructurePools.register(poolRegisterable, "trail_ruins/decor", new StructurePool((RegistryEntry)reference1, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 167 */           List.of(
/* 168 */             Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/decor/decor_1", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 169 */             Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/decor/decor_2", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 170 */             Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/decor/decor_3", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 171 */             Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/decor/decor_4", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 172 */             Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/decor/decor_5", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 173 */             Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/decor/decor_6", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 174 */             Pair.of(StructurePoolElement.ofProcessedSingle("trail_ruins/decor/decor_7", (RegistryEntry)reference2), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\TrailRuinsGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */