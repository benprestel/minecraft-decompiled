/*    */ package net.minecraft.structure;
/*    */ 
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import java.util.List;
/*    */ import net.minecraft.registry.Registerable;
/*    */ import net.minecraft.registry.RegistryEntryLookup;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.structure.pool.StructurePool;
/*    */ import net.minecraft.structure.pool.StructurePoolElement;
/*    */ import net.minecraft.structure.pool.StructurePools;
/*    */ import net.minecraft.structure.processor.StructureProcessorList;
/*    */ import net.minecraft.structure.processor.StructureProcessorLists;
/*    */ 
/*    */ public class PillagerOutpostGenerator
/*    */ {
/*    */   public static void bootstrap(Registerable<StructurePool> poolRegisterable) {
/* 20 */     RegistryEntryLookup<StructureProcessorList> registryEntryLookup = poolRegisterable.getRegistryLookup(RegistryKeys.PROCESSOR_LIST);
/* 21 */     RegistryEntry.Reference reference1 = registryEntryLookup.getOrThrow(StructureProcessorLists.OUTPOST_ROT);
/* 22 */     RegistryEntryLookup<StructurePool> registryEntryLookup2 = poolRegisterable.getRegistryLookup(RegistryKeys.TEMPLATE_POOL);
/* 23 */     RegistryEntry.Reference reference2 = registryEntryLookup2.getOrThrow(StructurePools.EMPTY);
/* 24 */     poolRegisterable.register(STRUCTURE_POOLS, new StructurePool((RegistryEntry)reference2, 
/*    */ 
/*    */           
/* 27 */           (List)ImmutableList.of(Pair.of(StructurePoolElement.ofLegacySingle("pillager_outpost/base_plate"), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*    */ 
/*    */     
/* 30 */     StructurePools.register(poolRegisterable, "pillager_outpost/towers", new StructurePool((RegistryEntry)reference2, 
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 35 */           (List)ImmutableList.of(
/* 36 */             Pair.of(StructurePoolElement.ofList((List)ImmutableList.of(
/*    */ 
/*    */                   
/* 39 */                   StructurePoolElement.ofLegacySingle("pillager_outpost/watchtower"), 
/* 40 */                   StructurePoolElement.ofProcessedLegacySingle("pillager_outpost/watchtower_overgrown", (RegistryEntry)reference1))), 
/*    */ 
/*    */               
/* 43 */               Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 49 */     StructurePools.register(poolRegisterable, "pillager_outpost/feature_plates", new StructurePool((RegistryEntry)reference2, 
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 54 */           (List)ImmutableList.of(Pair.of(StructurePoolElement.ofLegacySingle("pillager_outpost/feature_plate"), Integer.valueOf(1))), StructurePool.Projection.TERRAIN_MATCHING));
/*    */ 
/*    */ 
/*    */     
/* 58 */     StructurePools.register(poolRegisterable, "pillager_outpost/features", new StructurePool((RegistryEntry)reference2, 
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 63 */           (List)ImmutableList.of(
/* 64 */             Pair.of(StructurePoolElement.ofLegacySingle("pillager_outpost/feature_cage1"), Integer.valueOf(1)), 
/* 65 */             Pair.of(StructurePoolElement.ofLegacySingle("pillager_outpost/feature_cage2"), Integer.valueOf(1)), 
/* 66 */             Pair.of(StructurePoolElement.ofLegacySingle("pillager_outpost/feature_cage_with_allays"), Integer.valueOf(1)), 
/* 67 */             Pair.of(StructurePoolElement.ofLegacySingle("pillager_outpost/feature_logs"), Integer.valueOf(1)), 
/* 68 */             Pair.of(StructurePoolElement.ofLegacySingle("pillager_outpost/feature_tent1"), Integer.valueOf(1)), 
/* 69 */             Pair.of(StructurePoolElement.ofLegacySingle("pillager_outpost/feature_tent2"), Integer.valueOf(1)), 
/* 70 */             Pair.of(StructurePoolElement.ofLegacySingle("pillager_outpost/feature_targets"), Integer.valueOf(1)), 
/* 71 */             Pair.of(StructurePoolElement.ofEmpty(), Integer.valueOf(6))), StructurePool.Projection.RIGID));
/*    */   }
/*    */   
/*    */   public static final RegistryKey<StructurePool> STRUCTURE_POOLS = StructurePools.ofVanilla("pillager_outpost/base_plates");
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\PillagerOutpostGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */