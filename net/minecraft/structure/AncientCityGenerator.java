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
/*    */ public class AncientCityGenerator
/*    */ {
/*    */   public static void bootstrap(Registerable<StructurePool> poolRegisterable) {
/* 20 */     RegistryEntryLookup<StructureProcessorList> registryEntryLookup = poolRegisterable.getRegistryLookup(RegistryKeys.PROCESSOR_LIST);
/* 21 */     RegistryEntry.Reference reference1 = registryEntryLookup.getOrThrow(StructureProcessorLists.ANCIENT_CITY_START_DEGRADATION);
/* 22 */     RegistryEntryLookup<StructurePool> registryEntryLookup2 = poolRegisterable.getRegistryLookup(RegistryKeys.TEMPLATE_POOL);
/* 23 */     RegistryEntry.Reference reference2 = registryEntryLookup2.getOrThrow(StructurePools.EMPTY);
/* 24 */     poolRegisterable.register(CITY_CENTER, new StructurePool((RegistryEntry)reference2, 
/*    */ 
/*    */ 
/*    */           
/* 28 */           (List)ImmutableList.of(
/* 29 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/city_center/city_center_1", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 30 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/city_center/city_center_2", (RegistryEntry)reference1), Integer.valueOf(1)), 
/* 31 */             Pair.of(StructurePoolElement.ofProcessedSingle("ancient_city/city_center/city_center_3", (RegistryEntry)reference1), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 36 */     AncientCityOutskirtsGenerator.bootstrap(poolRegisterable);
/*    */   }
/*    */   
/*    */   public static final RegistryKey<StructurePool> CITY_CENTER = StructurePools.ofVanilla("ancient_city/city_center");
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\AncientCityGenerator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */