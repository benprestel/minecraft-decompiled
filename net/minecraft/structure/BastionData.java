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
/*    */ 
/*    */ public class BastionData {
/*    */   public static void bootstrap(Registerable<StructurePool> poolRegisterable) {
/* 15 */     RegistryEntryLookup<StructurePool> registryEntryLookup = poolRegisterable.getRegistryLookup(RegistryKeys.TEMPLATE_POOL);
/* 16 */     RegistryEntry.Reference reference = registryEntryLookup.getOrThrow(StructurePools.EMPTY);
/* 17 */     StructurePools.register(poolRegisterable, "bastion/mobs/piglin", new StructurePool((RegistryEntry)reference, 
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 22 */           (List)ImmutableList.of(
/* 23 */             Pair.of(StructurePoolElement.ofSingle("bastion/mobs/melee_piglin"), Integer.valueOf(1)), 
/* 24 */             Pair.of(StructurePoolElement.ofSingle("bastion/mobs/sword_piglin"), Integer.valueOf(4)), 
/* 25 */             Pair.of(StructurePoolElement.ofSingle("bastion/mobs/crossbow_piglin"), Integer.valueOf(4)), 
/* 26 */             Pair.of(StructurePoolElement.ofSingle("bastion/mobs/empty"), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 31 */     StructurePools.register(poolRegisterable, "bastion/mobs/hoglin", new StructurePool((RegistryEntry)reference, 
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 36 */           (List)ImmutableList.of(Pair.of(StructurePoolElement.ofSingle("bastion/mobs/hoglin"), Integer.valueOf(2)), Pair.of(StructurePoolElement.ofSingle("bastion/mobs/empty"), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*    */ 
/*    */ 
/*    */     
/* 40 */     StructurePools.register(poolRegisterable, "bastion/blocks/gold", new StructurePool((RegistryEntry)reference, 
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 45 */           (List)ImmutableList.of(Pair.of(StructurePoolElement.ofSingle("bastion/blocks/air"), Integer.valueOf(3)), Pair.of(StructurePoolElement.ofSingle("bastion/blocks/gold"), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*    */ 
/*    */ 
/*    */     
/* 49 */     StructurePools.register(poolRegisterable, "bastion/mobs/piglin_melee", new StructurePool((RegistryEntry)reference, 
/*    */ 
/*    */ 
/*    */ 
/*    */           
/* 54 */           (List)ImmutableList.of(
/* 55 */             Pair.of(StructurePoolElement.ofSingle("bastion/mobs/melee_piglin_always"), Integer.valueOf(1)), 
/* 56 */             Pair.of(StructurePoolElement.ofSingle("bastion/mobs/melee_piglin"), Integer.valueOf(5)), 
/* 57 */             Pair.of(StructurePoolElement.ofSingle("bastion/mobs/sword_piglin"), Integer.valueOf(1))), StructurePool.Projection.RIGID));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\BastionData.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */