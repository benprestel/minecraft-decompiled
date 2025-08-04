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
/*     */ public class BastionHoglinStableData {
/*     */   public static void bootstrap(Registerable<StructurePool> poolRegisterable) {
/*  17 */     RegistryEntryLookup<StructureProcessorList> registryEntryLookup = poolRegisterable.getRegistryLookup(RegistryKeys.PROCESSOR_LIST);
/*  18 */     RegistryEntry.Reference reference1 = registryEntryLookup.getOrThrow(StructureProcessorLists.STABLE_DEGRADATION);
/*  19 */     RegistryEntry.Reference reference2 = registryEntryLookup.getOrThrow(StructureProcessorLists.SIDE_WALL_DEGRADATION);
/*  20 */     RegistryEntryLookup<StructurePool> registryEntryLookup2 = poolRegisterable.getRegistryLookup(RegistryKeys.TEMPLATE_POOL);
/*  21 */     RegistryEntry.Reference reference3 = registryEntryLookup2.getOrThrow(StructurePools.EMPTY);
/*  22 */     StructurePools.register(poolRegisterable, "bastion/hoglin_stable/starting_pieces", new StructurePool((RegistryEntry)reference3, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  27 */           (List)ImmutableList.of(
/*  28 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/starting_pieces/starting_stairs_0", (RegistryEntry)reference1), Integer.valueOf(1)), 
/*  29 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/starting_pieces/starting_stairs_1", (RegistryEntry)reference1), Integer.valueOf(1)), 
/*  30 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/starting_pieces/starting_stairs_2", (RegistryEntry)reference1), Integer.valueOf(1)), 
/*  31 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/starting_pieces/starting_stairs_3", (RegistryEntry)reference1), Integer.valueOf(1)), 
/*  32 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/starting_pieces/starting_stairs_4", (RegistryEntry)reference1), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  37 */     StructurePools.register(poolRegisterable, "bastion/hoglin_stable/mirrored_starting_pieces", new StructurePool((RegistryEntry)reference3, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  42 */           (List)ImmutableList.of(
/*  43 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/starting_pieces/stairs_0_mirrored", (RegistryEntry)reference1), Integer.valueOf(1)), 
/*  44 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/starting_pieces/stairs_1_mirrored", (RegistryEntry)reference1), Integer.valueOf(1)), 
/*  45 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/starting_pieces/stairs_2_mirrored", (RegistryEntry)reference1), Integer.valueOf(1)), 
/*  46 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/starting_pieces/stairs_3_mirrored", (RegistryEntry)reference1), Integer.valueOf(1)), 
/*  47 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/starting_pieces/stairs_4_mirrored", (RegistryEntry)reference1), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  52 */     StructurePools.register(poolRegisterable, "bastion/hoglin_stable/wall_bases", new StructurePool((RegistryEntry)reference3, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  57 */           (List)ImmutableList.of(Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/walls/wall_base", (RegistryEntry)reference1), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */     
/*  61 */     StructurePools.register(poolRegisterable, "bastion/hoglin_stable/walls", new StructurePool((RegistryEntry)reference3, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  66 */           (List)ImmutableList.of(
/*  67 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/walls/side_wall_0", (RegistryEntry)reference2), Integer.valueOf(1)), 
/*  68 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/walls/side_wall_1", (RegistryEntry)reference2), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  73 */     StructurePools.register(poolRegisterable, "bastion/hoglin_stable/stairs", new StructurePool((RegistryEntry)reference3, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*  78 */           (List)ImmutableList.of(
/*  79 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/stairs/stairs_1_0", (RegistryEntry)reference1), Integer.valueOf(1)), 
/*  80 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/stairs/stairs_1_1", (RegistryEntry)reference1), Integer.valueOf(1)), 
/*  81 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/stairs/stairs_1_2", (RegistryEntry)reference1), Integer.valueOf(1)), 
/*  82 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/stairs/stairs_1_3", (RegistryEntry)reference1), Integer.valueOf(1)), 
/*  83 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/stairs/stairs_1_4", (RegistryEntry)reference1), Integer.valueOf(1)), 
/*  84 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/stairs/stairs_2_0", (RegistryEntry)reference1), Integer.valueOf(1)), 
/*  85 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/stairs/stairs_2_1", (RegistryEntry)reference1), Integer.valueOf(1)), 
/*  86 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/stairs/stairs_2_2", (RegistryEntry)reference1), Integer.valueOf(1)), 
/*  87 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/stairs/stairs_2_3", (RegistryEntry)reference1), Integer.valueOf(1)), 
/*  88 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/stairs/stairs_2_4", (RegistryEntry)reference1), Integer.valueOf(1)), 
/*  89 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/stairs/stairs_3_0", (RegistryEntry)reference1), Integer.valueOf(1)), 
/*  90 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/stairs/stairs_3_1", (RegistryEntry)reference1), Integer.valueOf(1)), (Object[])new Pair[] {
/*  91 */               Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/stairs/stairs_3_2", (RegistryEntry)reference1), Integer.valueOf(1)), 
/*  92 */               Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/stairs/stairs_3_3", (RegistryEntry)reference1), Integer.valueOf(1)), 
/*  93 */               Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/stairs/stairs_3_4", (RegistryEntry)reference1), Integer.valueOf(1))
/*     */             }), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */     
/*  98 */     StructurePools.register(poolRegisterable, "bastion/hoglin_stable/small_stables/inner", new StructurePool((RegistryEntry)reference3, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 103 */           (List)ImmutableList.of(
/* 104 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/small_stables/inner_0", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 105 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/small_stables/inner_1", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 106 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/small_stables/inner_2", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 107 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/small_stables/inner_3", (RegistryEntry)reference1), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 112 */     StructurePools.register(poolRegisterable, "bastion/hoglin_stable/small_stables/outer", new StructurePool((RegistryEntry)reference3, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 117 */           (List)ImmutableList.of(
/* 118 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/small_stables/outer_0", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 119 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/small_stables/outer_1", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 120 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/small_stables/outer_2", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 121 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/small_stables/outer_3", (RegistryEntry)reference1), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 126 */     StructurePools.register(poolRegisterable, "bastion/hoglin_stable/large_stables/inner", new StructurePool((RegistryEntry)reference3, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 131 */           (List)ImmutableList.of(
/* 132 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/large_stables/inner_0", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 133 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/large_stables/inner_1", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 134 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/large_stables/inner_2", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 135 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/large_stables/inner_3", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 136 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/large_stables/inner_4", (RegistryEntry)reference1), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 141 */     StructurePools.register(poolRegisterable, "bastion/hoglin_stable/large_stables/outer", new StructurePool((RegistryEntry)reference3, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 146 */           (List)ImmutableList.of(
/* 147 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/large_stables/outer_0", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 148 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/large_stables/outer_1", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 149 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/large_stables/outer_2", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 150 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/large_stables/outer_3", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 151 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/large_stables/outer_4", (RegistryEntry)reference1), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 156 */     StructurePools.register(poolRegisterable, "bastion/hoglin_stable/posts", new StructurePool((RegistryEntry)reference3, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 161 */           (List)ImmutableList.of(
/* 162 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/posts/stair_post", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 163 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/posts/end_post", (RegistryEntry)reference1), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 168 */     StructurePools.register(poolRegisterable, "bastion/hoglin_stable/ramparts", new StructurePool((RegistryEntry)reference3, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 173 */           (List)ImmutableList.of(
/* 174 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/ramparts/ramparts_1", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 175 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/ramparts/ramparts_2", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 176 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/ramparts/ramparts_3", (RegistryEntry)reference1), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 181 */     StructurePools.register(poolRegisterable, "bastion/hoglin_stable/rampart_plates", new StructurePool((RegistryEntry)reference3, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 186 */           (List)ImmutableList.of(Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/rampart_plates/rampart_plate_1", (RegistryEntry)reference1), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */ 
/*     */ 
/*     */     
/* 190 */     StructurePools.register(poolRegisterable, "bastion/hoglin_stable/connectors", new StructurePool((RegistryEntry)reference3, 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 195 */           (List)ImmutableList.of(Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/connectors/end_post_connector", (RegistryEntry)reference1), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\BastionHoglinStableData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */