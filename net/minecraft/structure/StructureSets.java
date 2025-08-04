/*     */ package net.minecraft.structure;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import net.minecraft.registry.Registerable;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.BiomeTags;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.gen.chunk.placement.ConcentricRingsStructurePlacement;
/*     */ import net.minecraft.world.gen.chunk.placement.RandomSpreadStructurePlacement;
/*     */ import net.minecraft.world.gen.chunk.placement.SpreadType;
/*     */ import net.minecraft.world.gen.chunk.placement.StructurePlacement;
/*     */ import net.minecraft.world.gen.structure.Structure;
/*     */ import net.minecraft.world.gen.structure.StructureKeys;
/*     */ 
/*     */ public interface StructureSets {
/*     */   static void bootstrap(Registerable<StructureSet> structureSetRegisterable) {
/*  21 */     RegistryEntryLookup<Structure> registryEntryLookup = structureSetRegisterable.getRegistryLookup(RegistryKeys.STRUCTURE);
/*  22 */     RegistryEntryLookup<Biome> registryEntryLookup2 = structureSetRegisterable.getRegistryLookup(RegistryKeys.BIOME);
/*  23 */     RegistryEntry.Reference<StructureSet> reference = structureSetRegisterable.register(StructureSetKeys.VILLAGES, new StructureSet(
/*     */ 
/*     */           
/*  26 */           List.of(
/*  27 */             StructureSet.createEntry((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.VILLAGE_PLAINS)), 
/*  28 */             StructureSet.createEntry((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.VILLAGE_DESERT)), 
/*  29 */             StructureSet.createEntry((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.VILLAGE_SAVANNA)), 
/*  30 */             StructureSet.createEntry((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.VILLAGE_SNOWY)), 
/*  31 */             StructureSet.createEntry((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.VILLAGE_TAIGA))), (StructurePlacement)new RandomSpreadStructurePlacement(34, 8, SpreadType.LINEAR, 10387312)));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  36 */     structureSetRegisterable.register(StructureSetKeys.DESERT_PYRAMIDS, new StructureSet((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.DESERT_PYRAMID), (StructurePlacement)new RandomSpreadStructurePlacement(32, 8, SpreadType.LINEAR, 14357617)));
/*     */ 
/*     */ 
/*     */     
/*  40 */     structureSetRegisterable.register(StructureSetKeys.IGLOOS, new StructureSet((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.IGLOO), (StructurePlacement)new RandomSpreadStructurePlacement(32, 8, SpreadType.LINEAR, 14357618)));
/*     */ 
/*     */ 
/*     */     
/*  44 */     structureSetRegisterable.register(StructureSetKeys.JUNGLE_TEMPLES, new StructureSet((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.JUNGLE_PYRAMID), (StructurePlacement)new RandomSpreadStructurePlacement(32, 8, SpreadType.LINEAR, 14357619)));
/*     */ 
/*     */ 
/*     */     
/*  48 */     structureSetRegisterable.register(StructureSetKeys.SWAMP_HUTS, new StructureSet((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.SWAMP_HUT), (StructurePlacement)new RandomSpreadStructurePlacement(32, 8, SpreadType.LINEAR, 14357620)));
/*     */ 
/*     */ 
/*     */     
/*  52 */     structureSetRegisterable.register(StructureSetKeys.PILLAGER_OUTPOSTS, new StructureSet((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.PILLAGER_OUTPOST), (StructurePlacement)new RandomSpreadStructurePlacement(Vec3i.ZERO, StructurePlacement.FrequencyReductionMethod.LEGACY_TYPE_1, 0.2F, 165745296, Optional.of(new StructurePlacement.ExclusionZone((RegistryEntry)reference, 10)), 32, 8, SpreadType.LINEAR)));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  68 */     structureSetRegisterable.register(StructureSetKeys.ANCIENT_CITIES, new StructureSet((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.ANCIENT_CITY), (StructurePlacement)new RandomSpreadStructurePlacement(24, 8, SpreadType.LINEAR, 20083232)));
/*     */ 
/*     */ 
/*     */     
/*  72 */     structureSetRegisterable.register(StructureSetKeys.OCEAN_MONUMENTS, new StructureSet((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.MONUMENT), (StructurePlacement)new RandomSpreadStructurePlacement(32, 5, SpreadType.TRIANGULAR, 10387313)));
/*     */ 
/*     */ 
/*     */     
/*  76 */     structureSetRegisterable.register(StructureSetKeys.WOODLAND_MANSIONS, new StructureSet((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.MANSION), (StructurePlacement)new RandomSpreadStructurePlacement(80, 20, SpreadType.TRIANGULAR, 10387319)));
/*     */ 
/*     */ 
/*     */     
/*  80 */     structureSetRegisterable.register(StructureSetKeys.BURIED_TREASURES, new StructureSet((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.BURIED_TREASURE), (StructurePlacement)new RandomSpreadStructurePlacement(new Vec3i(9, 0, 9), StructurePlacement.FrequencyReductionMethod.LEGACY_TYPE_2, 0.01F, 0, Optional.empty(), 1, 0, SpreadType.LINEAR)));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  89 */     structureSetRegisterable.register(StructureSetKeys.MINESHAFTS, new StructureSet(
/*     */ 
/*     */           
/*  92 */           List.of(
/*  93 */             StructureSet.createEntry((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.MINESHAFT)), 
/*  94 */             StructureSet.createEntry((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.MINESHAFT_MESA))), (StructurePlacement)new RandomSpreadStructurePlacement(Vec3i.ZERO, StructurePlacement.FrequencyReductionMethod.LEGACY_TYPE_3, 0.004F, 0, 
/*     */ 
/*     */             
/*  97 */             Optional.empty(), 1, 0, SpreadType.LINEAR)));
/*     */ 
/*     */ 
/*     */     
/* 101 */     structureSetRegisterable.register(StructureSetKeys.RUINED_PORTALS, new StructureSet(
/*     */ 
/*     */           
/* 104 */           List.of(
/* 105 */             StructureSet.createEntry((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.RUINED_PORTAL)), 
/* 106 */             StructureSet.createEntry((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.RUINED_PORTAL_DESERT)), 
/* 107 */             StructureSet.createEntry((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.RUINED_PORTAL_JUNGLE)), 
/* 108 */             StructureSet.createEntry((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.RUINED_PORTAL_SWAMP)), 
/* 109 */             StructureSet.createEntry((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.RUINED_PORTAL_MOUNTAIN)), 
/* 110 */             StructureSet.createEntry((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.RUINED_PORTAL_OCEAN)), 
/* 111 */             StructureSet.createEntry((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.RUINED_PORTAL_NETHER))), (StructurePlacement)new RandomSpreadStructurePlacement(40, 15, SpreadType.LINEAR, 34222645)));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 116 */     structureSetRegisterable.register(StructureSetKeys.SHIPWRECKS, new StructureSet(
/*     */ 
/*     */           
/* 119 */           List.of(
/* 120 */             StructureSet.createEntry((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.SHIPWRECK)), 
/* 121 */             StructureSet.createEntry((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.SHIPWRECK_BEACHED))), (StructurePlacement)new RandomSpreadStructurePlacement(24, 4, SpreadType.LINEAR, 165745295)));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 126 */     structureSetRegisterable.register(StructureSetKeys.OCEAN_RUINS, new StructureSet(
/*     */ 
/*     */           
/* 129 */           List.of(
/* 130 */             StructureSet.createEntry((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.OCEAN_RUIN_COLD)), 
/* 131 */             StructureSet.createEntry((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.OCEAN_RUIN_WARM))), (StructurePlacement)new RandomSpreadStructurePlacement(20, 8, SpreadType.LINEAR, 14357621)));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 136 */     structureSetRegisterable.register(StructureSetKeys.NETHER_COMPLEXES, new StructureSet(
/*     */ 
/*     */           
/* 139 */           List.of(
/* 140 */             StructureSet.createEntry((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.FORTRESS), 2), 
/* 141 */             StructureSet.createEntry((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.BASTION_REMNANT), 3)), (StructurePlacement)new RandomSpreadStructurePlacement(27, 4, SpreadType.LINEAR, 30084232)));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 146 */     structureSetRegisterable.register(StructureSetKeys.NETHER_FOSSILS, new StructureSet((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.NETHER_FOSSIL), (StructurePlacement)new RandomSpreadStructurePlacement(2, 1, SpreadType.LINEAR, 14357921)));
/*     */ 
/*     */ 
/*     */     
/* 150 */     structureSetRegisterable.register(StructureSetKeys.END_CITIES, new StructureSet((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.END_CITY), (StructurePlacement)new RandomSpreadStructurePlacement(20, 11, SpreadType.TRIANGULAR, 10387313)));
/*     */ 
/*     */ 
/*     */     
/* 154 */     structureSetRegisterable.register(StructureSetKeys.STRONGHOLDS, new StructureSet((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.STRONGHOLD), (StructurePlacement)new ConcentricRingsStructurePlacement(32, 3, 128, (RegistryEntryList)registryEntryLookup2.getOrThrow(BiomeTags.STRONGHOLD_BIASED_TO))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 161 */     structureSetRegisterable.register(StructureSetKeys.TRAIL_RUINS, new StructureSet((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.TRAIL_RUINS), (StructurePlacement)new RandomSpreadStructurePlacement(34, 8, SpreadType.LINEAR, 83469867)));
/*     */ 
/*     */ 
/*     */     
/* 165 */     structureSetRegisterable.register(StructureSetKeys.TRIAL_CHAMBERS, new StructureSet((RegistryEntry<Structure>)registryEntryLookup.getOrThrow(StructureKeys.TRIAL_CHAMBERS), (StructurePlacement)new RandomSpreadStructurePlacement(34, 12, SpreadType.LINEAR, 94251327)));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\StructureSets.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */