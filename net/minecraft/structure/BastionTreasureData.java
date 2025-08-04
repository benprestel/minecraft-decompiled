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
/*     */ 
/*     */ public class BastionTreasureData {
/*     */   public static void bootstrap(Registerable<StructurePool> poolRegisterable) {
/*  17 */     RegistryEntryLookup<StructureProcessorList> registryEntryLookup = poolRegisterable.getRegistryLookup(RegistryKeys.PROCESSOR_LIST);
/*  18 */     RegistryEntry.Reference reference1 = registryEntryLookup.getOrThrow(StructureProcessorLists.TREASURE_ROOMS);
/*  19 */     RegistryEntry.Reference reference2 = registryEntryLookup.getOrThrow(StructureProcessorLists.HIGH_WALL);
/*  20 */     RegistryEntry.Reference reference3 = registryEntryLookup.getOrThrow(StructureProcessorLists.BOTTOM_RAMPART);
/*  21 */     RegistryEntry.Reference reference4 = registryEntryLookup.getOrThrow(StructureProcessorLists.HIGH_RAMPART);
/*  22 */     RegistryEntry.Reference reference5 = registryEntryLookup.getOrThrow(StructureProcessorLists.ROOF);
/*  23 */     RegistryEntryLookup<StructurePool> registryEntryLookup2 = poolRegisterable.getRegistryLookup(RegistryKeys.TEMPLATE_POOL);
/*  24 */     RegistryEntry.Reference reference6 = registryEntryLookup2.getOrThrow(StructurePools.EMPTY);
/*  25 */     StructurePools.register(poolRegisterable, "bastion/treasure/bases", new StructurePool((RegistryEntry)reference6, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  30 */           (List)ImmutableList.of(Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/bases/lava_basin", (RegistryEntry)reference1), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */     
/*  34 */     StructurePools.register(poolRegisterable, "bastion/treasure/stairs", new StructurePool((RegistryEntry)reference6, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  39 */           (List)ImmutableList.of(Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/stairs/lower_stairs", (RegistryEntry)reference1), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */     
/*  43 */     StructurePools.register(poolRegisterable, "bastion/treasure/bases/centers", new StructurePool((RegistryEntry)reference6, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  48 */           (List)ImmutableList.of(
/*  49 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/bases/centers/center_0", (RegistryEntry)reference1), Integer.valueOf(1)), 
/*  50 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/bases/centers/center_1", (RegistryEntry)reference1), Integer.valueOf(1)), 
/*  51 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/bases/centers/center_2", (RegistryEntry)reference1), Integer.valueOf(1)), 
/*  52 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/bases/centers/center_3", (RegistryEntry)reference1), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  57 */     StructurePools.register(poolRegisterable, "bastion/treasure/brains", new StructurePool((RegistryEntry)reference6, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  62 */           (List)ImmutableList.of(Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/brains/center_brain", (RegistryEntry)reference1), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */     
/*  66 */     StructurePools.register(poolRegisterable, "bastion/treasure/walls", new StructurePool((RegistryEntry)reference6, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  71 */           (List)ImmutableList.of(
/*  72 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/walls/lava_wall", (RegistryEntry)reference1), Integer.valueOf(1)), 
/*  73 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/walls/entrance_wall", (RegistryEntry)reference2), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  78 */     StructurePools.register(poolRegisterable, "bastion/treasure/walls/outer", new StructurePool((RegistryEntry)reference6, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  83 */           (List)ImmutableList.of(
/*  84 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/walls/outer/top_corner", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  85 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/walls/outer/mid_corner", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  86 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/walls/outer/bottom_corner", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  87 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/walls/outer/outer_wall", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  88 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/walls/outer/medium_outer_wall", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  89 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/walls/outer/tall_outer_wall", (RegistryEntry)reference2), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  94 */     StructurePools.register(poolRegisterable, "bastion/treasure/walls/bottom", new StructurePool((RegistryEntry)reference6, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  99 */           (List)ImmutableList.of(
/* 100 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/walls/bottom/wall_0", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 101 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/walls/bottom/wall_1", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 102 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/walls/bottom/wall_2", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 103 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/walls/bottom/wall_3", (RegistryEntry)reference1), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 108 */     StructurePools.register(poolRegisterable, "bastion/treasure/walls/mid", new StructurePool((RegistryEntry)reference6, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 113 */           (List)ImmutableList.of(
/* 114 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/walls/mid/wall_0", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 115 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/walls/mid/wall_1", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 116 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/walls/mid/wall_2", (RegistryEntry)reference1), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 121 */     StructurePools.register(poolRegisterable, "bastion/treasure/walls/top", new StructurePool((RegistryEntry)reference6, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 126 */           (List)ImmutableList.of(
/* 127 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/walls/top/main_entrance", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 128 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/walls/top/wall_0", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 129 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/walls/top/wall_1", (RegistryEntry)reference1), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 134 */     StructurePools.register(poolRegisterable, "bastion/treasure/connectors", new StructurePool((RegistryEntry)reference6, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 139 */           (List)ImmutableList.of(
/* 140 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/connectors/center_to_wall_middle", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 141 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/connectors/center_to_wall_top", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 142 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/connectors/center_to_wall_top_entrance", (RegistryEntry)reference1), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 147 */     StructurePools.register(poolRegisterable, "bastion/treasure/entrances", new StructurePool((RegistryEntry)reference6, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 152 */           (List)ImmutableList.of(Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/entrances/entrance_0", (RegistryEntry)reference1), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */     
/* 156 */     StructurePools.register(poolRegisterable, "bastion/treasure/ramparts", new StructurePool((RegistryEntry)reference6, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 161 */           (List)ImmutableList.of(
/* 162 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/ramparts/mid_wall_main", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 163 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/ramparts/mid_wall_side", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 164 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/ramparts/bottom_wall_0", (RegistryEntry)reference3), Integer.valueOf(1)), 
/* 165 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/ramparts/top_wall", (RegistryEntry)reference4), Integer.valueOf(1)), 
/* 166 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/ramparts/lava_basin_side", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 167 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/ramparts/lava_basin_main", (RegistryEntry)reference1), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 172 */     StructurePools.register(poolRegisterable, "bastion/treasure/corners/bottom", new StructurePool((RegistryEntry)reference6, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 177 */           (List)ImmutableList.of(
/* 178 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/corners/bottom/corner_0", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 179 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/corners/bottom/corner_1", (RegistryEntry)reference1), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 184 */     StructurePools.register(poolRegisterable, "bastion/treasure/corners/edges", new StructurePool((RegistryEntry)reference6, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 189 */           (List)ImmutableList.of(
/* 190 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/corners/edges/bottom", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 191 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/corners/edges/middle", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 192 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/corners/edges/top", (RegistryEntry)reference2), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 197 */     StructurePools.register(poolRegisterable, "bastion/treasure/corners/middle", new StructurePool((RegistryEntry)reference6, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 202 */           (List)ImmutableList.of(
/* 203 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/corners/middle/corner_0", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 204 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/corners/middle/corner_1", (RegistryEntry)reference1), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 209 */     StructurePools.register(poolRegisterable, "bastion/treasure/corners/top", new StructurePool((RegistryEntry)reference6, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 214 */           (List)ImmutableList.of(
/* 215 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/corners/top/corner_0", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 216 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/corners/top/corner_1", (RegistryEntry)reference1), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 221 */     StructurePools.register(poolRegisterable, "bastion/treasure/extensions/large_pool", new StructurePool((RegistryEntry)reference6, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 226 */           (List)ImmutableList.of(
/* 227 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/extensions/empty", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 228 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/extensions/empty", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 229 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/extensions/fire_room", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 230 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/extensions/large_bridge_0", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 231 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/extensions/large_bridge_1", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 232 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/extensions/large_bridge_2", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 233 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/extensions/large_bridge_3", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 234 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/extensions/roofed_bridge", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 235 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/extensions/empty", (RegistryEntry)reference1), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 240 */     StructurePools.register(poolRegisterable, "bastion/treasure/extensions/small_pool", new StructurePool((RegistryEntry)reference6, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 245 */           (List)ImmutableList.of(
/* 246 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/extensions/empty", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 247 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/extensions/fire_room", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 248 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/extensions/empty", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 249 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/extensions/small_bridge_0", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 250 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/extensions/small_bridge_1", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 251 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/extensions/small_bridge_2", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 252 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/extensions/small_bridge_3", (RegistryEntry)reference1), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 257 */     StructurePools.register(poolRegisterable, "bastion/treasure/extensions/houses", new StructurePool((RegistryEntry)reference6, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 262 */           (List)ImmutableList.of(
/* 263 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/extensions/house_0", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 264 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/extensions/house_1", (RegistryEntry)reference1), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 269 */     StructurePools.register(poolRegisterable, "bastion/treasure/roofs", new StructurePool((RegistryEntry)reference6, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 274 */           (List)ImmutableList.of(
/* 275 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/roofs/wall_roof", (RegistryEntry)reference5), Integer.valueOf(1)), 
/* 276 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/roofs/corner_roof", (RegistryEntry)reference5), Integer.valueOf(1)), 
/* 277 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/roofs/center_roof", (RegistryEntry)reference5), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\BastionTreasureData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */