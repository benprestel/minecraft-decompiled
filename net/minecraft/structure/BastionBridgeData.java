/*    */ package net.minecraft.structure;
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import java.util.List;
/*    */ import net.minecraft.registry.Registerable;
/*    */ import net.minecraft.registry.RegistryEntryLookup;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.structure.pool.StructurePool;
/*    */ import net.minecraft.structure.pool.StructurePoolElement;
/*    */ import net.minecraft.structure.pool.StructurePools;
/*    */ import net.minecraft.structure.processor.StructureProcessorList;
/*    */ import net.minecraft.structure.processor.StructureProcessorLists;
/*    */ 
/*    */ public class BastionBridgeData {
/*    */   public static void bootstrap(Registerable<StructurePool> poolRegisterable) {
/* 17 */     RegistryEntryLookup<StructureProcessorList> registryEntryLookup = poolRegisterable.getRegistryLookup(RegistryKeys.PROCESSOR_LIST);
/* 18 */     RegistryEntry.Reference reference1 = registryEntryLookup.getOrThrow(StructureProcessorLists.ENTRANCE_REPLACEMENT);
/* 19 */     RegistryEntry.Reference reference2 = registryEntryLookup.getOrThrow(StructureProcessorLists.BASTION_GENERIC_DEGRADATION);
/* 20 */     RegistryEntry.Reference reference3 = registryEntryLookup.getOrThrow(StructureProcessorLists.BRIDGE);
/* 21 */     RegistryEntry.Reference reference4 = registryEntryLookup.getOrThrow(StructureProcessorLists.RAMPART_DEGRADATION);
/* 22 */     RegistryEntryLookup<StructurePool> registryEntryLookup2 = poolRegisterable.getRegistryLookup(RegistryKeys.TEMPLATE_POOL);
/* 23 */     RegistryEntry.Reference reference5 = registryEntryLookup2.getOrThrow(StructurePools.EMPTY);
/* 24 */     StructurePools.register(poolRegisterable, "bastion/bridge/starting_pieces", new StructurePool((RegistryEntry)reference5, 
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 29 */           (List)ImmutableList.of(
/* 30 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/bridge/starting_pieces/entrance", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 31 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/bridge/starting_pieces/entrance_face", (RegistryEntry)reference2), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 36 */     StructurePools.register(poolRegisterable, "bastion/bridge/bridge_pieces", new StructurePool((RegistryEntry)reference5, 
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 41 */           (List)ImmutableList.of(Pair.of(StructurePoolElement.ofProcessedSingle("bastion/bridge/bridge_pieces/bridge", (RegistryEntry)reference3), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*    */ 
/*    */ 
/*    */     
/* 45 */     StructurePools.register(poolRegisterable, "bastion/bridge/legs", new StructurePool((RegistryEntry)reference5, 
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 50 */           (List)ImmutableList.of(
/* 51 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/bridge/legs/leg_0", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 52 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/bridge/legs/leg_1", (RegistryEntry)reference2), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 57 */     StructurePools.register(poolRegisterable, "bastion/bridge/walls", new StructurePool((RegistryEntry)reference5, 
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 62 */           (List)ImmutableList.of(
/* 63 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/bridge/walls/wall_base_0", (RegistryEntry)reference4), Integer.valueOf(1)), 
/* 64 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/bridge/walls/wall_base_1", (RegistryEntry)reference4), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 69 */     StructurePools.register(poolRegisterable, "bastion/bridge/ramparts", new StructurePool((RegistryEntry)reference5, 
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 74 */           (List)ImmutableList.of(
/* 75 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/bridge/ramparts/rampart_0", (RegistryEntry)reference4), Integer.valueOf(1)), 
/* 76 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/bridge/ramparts/rampart_1", (RegistryEntry)reference4), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 81 */     StructurePools.register(poolRegisterable, "bastion/bridge/rampart_plates", new StructurePool((RegistryEntry)reference5, 
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 86 */           (List)ImmutableList.of(Pair.of(StructurePoolElement.ofProcessedSingle("bastion/bridge/rampart_plates/plate_0", (RegistryEntry)reference4), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*    */ 
/*    */ 
/*    */     
/* 90 */     StructurePools.register(poolRegisterable, "bastion/bridge/connectors", new StructurePool((RegistryEntry)reference5, 
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 95 */           (List)ImmutableList.of(
/* 96 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/bridge/connectors/back_bridge_top", (RegistryEntry)reference2), Integer.valueOf(1)), 
/* 97 */             Pair.of(StructurePoolElement.ofProcessedSingle("bastion/bridge/connectors/back_bridge_bottom", (RegistryEntry)reference2), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\BastionBridgeData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */