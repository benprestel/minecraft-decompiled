/*    */ package net.minecraft.structure.pool;
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import com.mojang.datafixers.util.Pair;
/*    */ import java.util.List;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.registry.Registerable;
/*    */ import net.minecraft.registry.RegistryEntryLookup;
/*    */ import net.minecraft.registry.RegistryKey;
/*    */ import net.minecraft.registry.RegistryKeys;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.structure.AncientCityGenerator;
/*    */ import net.minecraft.structure.BastionRemnantGenerator;
/*    */ import net.minecraft.structure.PillagerOutpostGenerator;
/*    */ import net.minecraft.structure.TrailRuinsGenerator;
/*    */ import net.minecraft.structure.TrialChamberData;
/*    */ import net.minecraft.structure.VillageGenerator;
/*    */ import net.minecraft.util.Identifier;
/*    */ 
/*    */ public class StructurePools {
/*    */   public static RegistryKey<StructurePool> of(Identifier id) {
/* 21 */     return RegistryKey.of(RegistryKeys.TEMPLATE_POOL, id);
/*    */   }
/*    */   public static final RegistryKey<StructurePool> EMPTY = ofVanilla("empty");
/*    */   public static RegistryKey<StructurePool> ofVanilla(String id) {
/* 25 */     return of(Identifier.ofVanilla(id));
/*    */   }
/*    */   
/*    */   public static RegistryKey<StructurePool> of(String id) {
/* 29 */     return of(Identifier.of(id));
/*    */   }
/*    */   
/*    */   public static void register(Registerable<StructurePool> structurePoolsRegisterable, String id, StructurePool pool) {
/* 33 */     structurePoolsRegisterable.register(ofVanilla(id), pool);
/*    */   }
/*    */   
/*    */   public static void bootstrap(Registerable<StructurePool> structurePoolsRegisterable) {
/* 37 */     RegistryEntryLookup<StructurePool> registryEntryLookup = structurePoolsRegisterable.getRegistryLookup(RegistryKeys.TEMPLATE_POOL);
/* 38 */     RegistryEntry.Reference reference = registryEntryLookup.getOrThrow(EMPTY);
/* 39 */     structurePoolsRegisterable.register(EMPTY, new StructurePool((RegistryEntry<StructurePool>)reference, (List<Pair<Function<StructurePool.Projection, ? extends StructurePoolElement>, Integer>>)ImmutableList.of(), StructurePool.Projection.RIGID));
/* 40 */     BastionRemnantGenerator.bootstrap(structurePoolsRegisterable);
/* 41 */     PillagerOutpostGenerator.bootstrap(structurePoolsRegisterable);
/* 42 */     VillageGenerator.bootstrap(structurePoolsRegisterable);
/* 43 */     AncientCityGenerator.bootstrap(structurePoolsRegisterable);
/* 44 */     TrailRuinsGenerator.bootstrap(structurePoolsRegisterable);
/* 45 */     TrialChamberData.bootstrap(structurePoolsRegisterable);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\pool\StructurePools.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */