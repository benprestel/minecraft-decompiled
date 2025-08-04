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
/*    */ public class BastionRemnantGenerator
/*    */ {
/*    */   public static void bootstrap(Registerable<StructurePool> poolRegisterable) {
/* 20 */     RegistryEntryLookup<StructureProcessorList> registryEntryLookup = poolRegisterable.getRegistryLookup(RegistryKeys.PROCESSOR_LIST);
/* 21 */     RegistryEntry.Reference reference1 = registryEntryLookup.getOrThrow(StructureProcessorLists.BASTION_GENERIC_DEGRADATION);
/* 22 */     RegistryEntryLookup<StructurePool> registryEntryLookup2 = poolRegisterable.getRegistryLookup(RegistryKeys.TEMPLATE_POOL);
/* 23 */     RegistryEntry.Reference reference2 = registryEntryLookup2.getOrThrow(StructurePools.EMPTY);
/* 24 */     poolRegisterable.register(STRUCTURE_POOLS, new StructurePool((RegistryEntry)reference2, 
/*    */ 
/*    */ 
/*    */           
/* 28 */           (List)ImmutableList.of(
/* 29 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/units/air_base", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 30 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/hoglin_stable/air_base", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 31 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/treasure/big_air_full", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 32 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/bridge/starting_pieces/entrance_base", (RegistryEntry)reference1), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 37 */     BastionUnitsData.bootstrap(poolRegisterable);
/* 38 */     BastionHoglinStableData.bootstrap(poolRegisterable);
/* 39 */     BastionTreasureData.bootstrap(poolRegisterable);
/* 40 */     BastionBridgeData.bootstrap(poolRegisterable);
/* 41 */     BastionData.bootstrap(poolRegisterable);
/*    */   }
/*    */   
/*    */   public static final RegistryKey<StructurePool> STRUCTURE_POOLS = StructurePools.ofVanilla("bastion/starts");
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\BastionRemnantGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */