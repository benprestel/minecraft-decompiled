/*     */ package net.minecraft.world.gen.structure;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.stream.Collectors;
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnGroup;
/*     */ import net.minecraft.registry.Registerable;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.registry.entry.RegistryEntryList;
/*     */ import net.minecraft.registry.tag.BiomeTags;
/*     */ import net.minecraft.structure.BastionRemnantGenerator;
/*     */ import net.minecraft.structure.DesertVillageData;
/*     */ import net.minecraft.structure.PillagerOutpostGenerator;
/*     */ import net.minecraft.structure.PlainsVillageData;
/*     */ import net.minecraft.structure.RuinedPortalStructurePiece;
/*     */ import net.minecraft.structure.SavannaVillageData;
/*     */ import net.minecraft.structure.SnowyVillageData;
/*     */ import net.minecraft.structure.TaigaVillageData;
/*     */ import net.minecraft.structure.TrailRuinsGenerator;
/*     */ import net.minecraft.structure.TrialChamberData;
/*     */ import net.minecraft.structure.pool.StructurePool;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.collection.Pool;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.StructureSpawns;
/*     */ import net.minecraft.world.biome.Biome;
/*     */ import net.minecraft.world.biome.SpawnSettings;
/*     */ import net.minecraft.world.gen.GenerationStep;
/*     */ import net.minecraft.world.gen.StructureTerrainAdaptation;
/*     */ import net.minecraft.world.gen.YOffset;
/*     */ import net.minecraft.world.gen.heightprovider.ConstantHeightProvider;
/*     */ import net.minecraft.world.gen.heightprovider.HeightProvider;
/*     */ import net.minecraft.world.gen.heightprovider.UniformHeightProvider;
/*     */ 
/*     */ public class Structures {
/*     */   public static void bootstrap(Registerable<Structure> structureRegisterable) {
/*  41 */     RegistryEntryLookup<Biome> registryEntryLookup = structureRegisterable.getRegistryLookup(RegistryKeys.BIOME);
/*  42 */     RegistryEntryLookup<StructurePool> registryEntryLookup2 = structureRegisterable.getRegistryLookup(RegistryKeys.TEMPLATE_POOL);
/*  43 */     structureRegisterable.register(StructureKeys.PILLAGER_OUTPOST, new JigsawStructure((new Structure.Config.Builder((RegistryEntryList<Biome>)registryEntryLookup
/*     */ 
/*     */             
/*  46 */             .getOrThrow(BiomeTags.PILLAGER_OUTPOST_HAS_STRUCTURE)))
/*     */           
/*  48 */           .spawnOverrides(Map.of(SpawnGroup.MONSTER, new StructureSpawns(StructureSpawns.BoundingBox.STRUCTURE, Pool.of(new SpawnSettings.SpawnEntry(EntityType.PILLAGER, 1, 1)))))
/*     */           
/*  50 */           .terrainAdaptation(StructureTerrainAdaptation.BEARD_THIN)
/*  51 */           .build(), (RegistryEntry<StructurePool>)registryEntryLookup2
/*  52 */           .getOrThrow(PillagerOutpostGenerator.STRUCTURE_POOLS), 7, 
/*     */           
/*  54 */           (HeightProvider)ConstantHeightProvider.create(YOffset.fixed(0)), true, Heightmap.Type.WORLD_SURFACE_WG));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  59 */     structureRegisterable.register(StructureKeys.MINESHAFT, new MineshaftStructure((new Structure.Config.Builder((RegistryEntryList<Biome>)registryEntryLookup
/*     */ 
/*     */             
/*  62 */             .getOrThrow(BiomeTags.MINESHAFT_HAS_STRUCTURE))).step(GenerationStep.Feature.UNDERGROUND_STRUCTURES).build(), MineshaftStructure.Type.NORMAL));
/*     */ 
/*     */ 
/*     */     
/*  66 */     structureRegisterable.register(StructureKeys.MINESHAFT_MESA, new MineshaftStructure((new Structure.Config.Builder((RegistryEntryList<Biome>)registryEntryLookup
/*     */ 
/*     */             
/*  69 */             .getOrThrow(BiomeTags.MINESHAFT_MESA_HAS_STRUCTURE)))
/*  70 */           .step(GenerationStep.Feature.UNDERGROUND_STRUCTURES)
/*  71 */           .build(), MineshaftStructure.Type.MESA));
/*     */ 
/*     */ 
/*     */     
/*  75 */     structureRegisterable.register(StructureKeys.MANSION, new WoodlandMansionStructure(new Structure.Config((RegistryEntryList<Biome>)registryEntryLookup.getOrThrow(BiomeTags.WOODLAND_MANSION_HAS_STRUCTURE))));
/*     */ 
/*     */     
/*  78 */     structureRegisterable.register(StructureKeys.JUNGLE_PYRAMID, new JungleTempleStructure(new Structure.Config((RegistryEntryList<Biome>)registryEntryLookup.getOrThrow(BiomeTags.JUNGLE_TEMPLE_HAS_STRUCTURE))));
/*     */ 
/*     */     
/*  81 */     structureRegisterable.register(StructureKeys.DESERT_PYRAMID, new DesertPyramidStructure(new Structure.Config((RegistryEntryList<Biome>)registryEntryLookup.getOrThrow(BiomeTags.DESERT_PYRAMID_HAS_STRUCTURE))));
/*     */ 
/*     */     
/*  84 */     structureRegisterable.register(StructureKeys.IGLOO, new IglooStructure(new Structure.Config((RegistryEntryList<Biome>)registryEntryLookup.getOrThrow(BiomeTags.IGLOO_HAS_STRUCTURE))));
/*  85 */     structureRegisterable.register(StructureKeys.SHIPWRECK, new ShipwreckStructure(new Structure.Config((RegistryEntryList<Biome>)registryEntryLookup.getOrThrow(BiomeTags.SHIPWRECK_HAS_STRUCTURE)), false));
/*     */ 
/*     */     
/*  88 */     structureRegisterable.register(StructureKeys.SHIPWRECK_BEACHED, new ShipwreckStructure(new Structure.Config((RegistryEntryList<Biome>)registryEntryLookup.getOrThrow(BiomeTags.SHIPWRECK_BEACHED_HAS_STRUCTURE)), true));
/*     */ 
/*     */ 
/*     */     
/*  92 */     structureRegisterable.register(StructureKeys.SWAMP_HUT, new SwampHutStructure((new Structure.Config.Builder((RegistryEntryList<Biome>)registryEntryLookup
/*     */ 
/*     */             
/*  95 */             .getOrThrow(BiomeTags.SWAMP_HUT_HAS_STRUCTURE)))
/*     */           
/*  97 */           .spawnOverrides(Map.of(SpawnGroup.MONSTER, new StructureSpawns(StructureSpawns.BoundingBox.PIECE, 
/*     */                 
/*  99 */                 Pool.of(new SpawnSettings.SpawnEntry(EntityType.WITCH, 1, 1))), SpawnGroup.CREATURE, new StructureSpawns(StructureSpawns.BoundingBox.PIECE, 
/*     */                 
/* 101 */                 Pool.of(new SpawnSettings.SpawnEntry(EntityType.CAT, 1, 1)))))
/*     */ 
/*     */           
/* 104 */           .build()));
/*     */ 
/*     */     
/* 107 */     structureRegisterable.register(StructureKeys.STRONGHOLD, new StrongholdStructure((new Structure.Config.Builder((RegistryEntryList<Biome>)registryEntryLookup
/*     */ 
/*     */             
/* 110 */             .getOrThrow(BiomeTags.STRONGHOLD_HAS_STRUCTURE))).terrainAdaptation(StructureTerrainAdaptation.BURY).build()));
/*     */ 
/*     */     
/* 113 */     structureRegisterable.register(StructureKeys.MONUMENT, new OceanMonumentStructure((new Structure.Config.Builder((RegistryEntryList<Biome>)registryEntryLookup
/*     */ 
/*     */             
/* 116 */             .getOrThrow(BiomeTags.OCEAN_MONUMENT_HAS_STRUCTURE)))
/*     */           
/* 118 */           .spawnOverrides(Map.of(SpawnGroup.MONSTER, new StructureSpawns(StructureSpawns.BoundingBox.STRUCTURE, 
/*     */                 
/* 120 */                 Pool.of(new SpawnSettings.SpawnEntry(EntityType.GUARDIAN, 2, 4))), SpawnGroup.UNDERGROUND_WATER_CREATURE, new StructureSpawns(StructureSpawns.BoundingBox.STRUCTURE, SpawnSettings.EMPTY_ENTRY_POOL), SpawnGroup.AXOLOTLS, new StructureSpawns(StructureSpawns.BoundingBox.STRUCTURE, SpawnSettings.EMPTY_ENTRY_POOL)))
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 127 */           .build()));
/*     */ 
/*     */     
/* 130 */     structureRegisterable.register(StructureKeys.OCEAN_RUIN_COLD, new OceanRuinStructure(new Structure.Config((RegistryEntryList<Biome>)registryEntryLookup
/*     */ 
/*     */             
/* 133 */             .getOrThrow(BiomeTags.OCEAN_RUIN_COLD_HAS_STRUCTURE)), OceanRuinStructure.BiomeTemperature.COLD, 0.3F, 0.9F));
/*     */ 
/*     */     
/* 136 */     structureRegisterable.register(StructureKeys.OCEAN_RUIN_WARM, new OceanRuinStructure(new Structure.Config((RegistryEntryList<Biome>)registryEntryLookup
/*     */ 
/*     */             
/* 139 */             .getOrThrow(BiomeTags.OCEAN_RUIN_WARM_HAS_STRUCTURE)), OceanRuinStructure.BiomeTemperature.WARM, 0.3F, 0.9F));
/*     */ 
/*     */     
/* 142 */     structureRegisterable.register(StructureKeys.FORTRESS, new NetherFortressStructure((new Structure.Config.Builder((RegistryEntryList<Biome>)registryEntryLookup
/*     */ 
/*     */             
/* 145 */             .getOrThrow(BiomeTags.NETHER_FORTRESS_HAS_STRUCTURE)))
/* 146 */           .spawnOverrides(Map.of(SpawnGroup.MONSTER, new StructureSpawns(StructureSpawns.BoundingBox.PIECE, NetherFortressStructure.MONSTER_SPAWNS)))
/* 147 */           .step(GenerationStep.Feature.UNDERGROUND_DECORATION)
/* 148 */           .build()));
/*     */ 
/*     */     
/* 151 */     structureRegisterable.register(StructureKeys.NETHER_FOSSIL, new NetherFossilStructure((new Structure.Config.Builder((RegistryEntryList<Biome>)registryEntryLookup
/*     */ 
/*     */             
/* 154 */             .getOrThrow(BiomeTags.NETHER_FOSSIL_HAS_STRUCTURE)))
/* 155 */           .step(GenerationStep.Feature.UNDERGROUND_DECORATION)
/* 156 */           .terrainAdaptation(StructureTerrainAdaptation.BEARD_THIN)
/* 157 */           .build(), 
/* 158 */           (HeightProvider)UniformHeightProvider.create(YOffset.fixed(32), YOffset.belowTop(2))));
/*     */ 
/*     */     
/* 161 */     structureRegisterable.register(StructureKeys.END_CITY, new EndCityStructure(new Structure.Config((RegistryEntryList<Biome>)registryEntryLookup.getOrThrow(BiomeTags.END_CITY_HAS_STRUCTURE))));
/*     */ 
/*     */     
/* 164 */     structureRegisterable.register(StructureKeys.BURIED_TREASURE, new BuriedTreasureStructure((new Structure.Config.Builder((RegistryEntryList<Biome>)registryEntryLookup
/*     */ 
/*     */             
/* 167 */             .getOrThrow(BiomeTags.BURIED_TREASURE_HAS_STRUCTURE)))
/* 168 */           .step(GenerationStep.Feature.UNDERGROUND_STRUCTURES)
/* 169 */           .build()));
/*     */ 
/*     */     
/* 172 */     structureRegisterable.register(StructureKeys.BASTION_REMNANT, new JigsawStructure(new Structure.Config((RegistryEntryList<Biome>)registryEntryLookup
/*     */ 
/*     */             
/* 175 */             .getOrThrow(BiomeTags.BASTION_REMNANT_HAS_STRUCTURE)), (RegistryEntry<StructurePool>)registryEntryLookup2
/* 176 */           .getOrThrow(BastionRemnantGenerator.STRUCTURE_POOLS), 6, 
/*     */           
/* 178 */           (HeightProvider)ConstantHeightProvider.create(YOffset.fixed(33)), false));
/*     */ 
/*     */ 
/*     */     
/* 182 */     structureRegisterable.register(StructureKeys.VILLAGE_PLAINS, new JigsawStructure((new Structure.Config.Builder((RegistryEntryList<Biome>)registryEntryLookup
/*     */ 
/*     */             
/* 185 */             .getOrThrow(BiomeTags.VILLAGE_PLAINS_HAS_STRUCTURE)))
/* 186 */           .terrainAdaptation(StructureTerrainAdaptation.BEARD_THIN)
/* 187 */           .build(), (RegistryEntry<StructurePool>)registryEntryLookup2
/* 188 */           .getOrThrow(PlainsVillageData.TOWN_CENTERS_KEY), 6, 
/*     */           
/* 190 */           (HeightProvider)ConstantHeightProvider.create(YOffset.fixed(0)), true, Heightmap.Type.WORLD_SURFACE_WG));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 195 */     structureRegisterable.register(StructureKeys.VILLAGE_DESERT, new JigsawStructure((new Structure.Config.Builder((RegistryEntryList<Biome>)registryEntryLookup
/*     */ 
/*     */             
/* 198 */             .getOrThrow(BiomeTags.VILLAGE_DESERT_HAS_STRUCTURE)))
/* 199 */           .terrainAdaptation(StructureTerrainAdaptation.BEARD_THIN)
/* 200 */           .build(), (RegistryEntry<StructurePool>)registryEntryLookup2
/* 201 */           .getOrThrow(DesertVillageData.TOWN_CENTERS_KEY), 6, 
/*     */           
/* 203 */           (HeightProvider)ConstantHeightProvider.create(YOffset.fixed(0)), true, Heightmap.Type.WORLD_SURFACE_WG));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 208 */     structureRegisterable.register(StructureKeys.VILLAGE_SAVANNA, new JigsawStructure((new Structure.Config.Builder((RegistryEntryList<Biome>)registryEntryLookup
/*     */ 
/*     */             
/* 211 */             .getOrThrow(BiomeTags.VILLAGE_SAVANNA_HAS_STRUCTURE)))
/* 212 */           .terrainAdaptation(StructureTerrainAdaptation.BEARD_THIN)
/* 213 */           .build(), (RegistryEntry<StructurePool>)registryEntryLookup2
/* 214 */           .getOrThrow(SavannaVillageData.TOWN_CENTERS_KEY), 6, 
/*     */           
/* 216 */           (HeightProvider)ConstantHeightProvider.create(YOffset.fixed(0)), true, Heightmap.Type.WORLD_SURFACE_WG));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 221 */     structureRegisterable.register(StructureKeys.VILLAGE_SNOWY, new JigsawStructure((new Structure.Config.Builder((RegistryEntryList<Biome>)registryEntryLookup
/*     */ 
/*     */             
/* 224 */             .getOrThrow(BiomeTags.VILLAGE_SNOWY_HAS_STRUCTURE)))
/* 225 */           .terrainAdaptation(StructureTerrainAdaptation.BEARD_THIN)
/* 226 */           .build(), (RegistryEntry<StructurePool>)registryEntryLookup2
/* 227 */           .getOrThrow(SnowyVillageData.TOWN_CENTERS_KEY), 6, 
/*     */           
/* 229 */           (HeightProvider)ConstantHeightProvider.create(YOffset.fixed(0)), true, Heightmap.Type.WORLD_SURFACE_WG));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 234 */     structureRegisterable.register(StructureKeys.VILLAGE_TAIGA, new JigsawStructure((new Structure.Config.Builder((RegistryEntryList<Biome>)registryEntryLookup
/*     */ 
/*     */             
/* 237 */             .getOrThrow(BiomeTags.VILLAGE_TAIGA_HAS_STRUCTURE)))
/* 238 */           .terrainAdaptation(StructureTerrainAdaptation.BEARD_THIN)
/* 239 */           .build(), (RegistryEntry<StructurePool>)registryEntryLookup2
/* 240 */           .getOrThrow(TaigaVillageData.TOWN_CENTERS_KEY), 6, 
/*     */           
/* 242 */           (HeightProvider)ConstantHeightProvider.create(YOffset.fixed(0)), true, Heightmap.Type.WORLD_SURFACE_WG));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 247 */     structureRegisterable.register(StructureKeys.RUINED_PORTAL, new RuinedPortalStructure(new Structure.Config((RegistryEntryList<Biome>)registryEntryLookup
/*     */ 
/*     */             
/* 250 */             .getOrThrow(BiomeTags.RUINED_PORTAL_STANDARD_HAS_STRUCTURE)), 
/* 251 */           List.of(new RuinedPortalStructure.Setup(RuinedPortalStructurePiece.VerticalPlacement.UNDERGROUND, 1.0F, 0.2F, false, false, true, false, 0.5F), new RuinedPortalStructure.Setup(RuinedPortalStructurePiece.VerticalPlacement.ON_LAND_SURFACE, 0.5F, 0.2F, false, false, true, false, 0.5F))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 257 */     structureRegisterable.register(StructureKeys.RUINED_PORTAL_DESERT, new RuinedPortalStructure(new Structure.Config((RegistryEntryList<Biome>)registryEntryLookup
/*     */ 
/*     */             
/* 260 */             .getOrThrow(BiomeTags.RUINED_PORTAL_DESERT_HAS_STRUCTURE)), new RuinedPortalStructure.Setup(RuinedPortalStructurePiece.VerticalPlacement.PARTLY_BURIED, 0.0F, 0.0F, false, false, false, false, 1.0F)));
/*     */ 
/*     */ 
/*     */     
/* 264 */     structureRegisterable.register(StructureKeys.RUINED_PORTAL_JUNGLE, new RuinedPortalStructure(new Structure.Config((RegistryEntryList<Biome>)registryEntryLookup
/*     */ 
/*     */             
/* 267 */             .getOrThrow(BiomeTags.RUINED_PORTAL_JUNGLE_HAS_STRUCTURE)), new RuinedPortalStructure.Setup(RuinedPortalStructurePiece.VerticalPlacement.ON_LAND_SURFACE, 0.5F, 0.8F, true, true, false, false, 1.0F)));
/*     */ 
/*     */ 
/*     */     
/* 271 */     structureRegisterable.register(StructureKeys.RUINED_PORTAL_SWAMP, new RuinedPortalStructure(new Structure.Config((RegistryEntryList<Biome>)registryEntryLookup
/*     */ 
/*     */             
/* 274 */             .getOrThrow(BiomeTags.RUINED_PORTAL_SWAMP_HAS_STRUCTURE)), new RuinedPortalStructure.Setup(RuinedPortalStructurePiece.VerticalPlacement.ON_OCEAN_FLOOR, 0.0F, 0.5F, false, true, false, false, 1.0F)));
/*     */ 
/*     */ 
/*     */     
/* 278 */     structureRegisterable.register(StructureKeys.RUINED_PORTAL_MOUNTAIN, new RuinedPortalStructure(new Structure.Config((RegistryEntryList<Biome>)registryEntryLookup
/*     */ 
/*     */             
/* 281 */             .getOrThrow(BiomeTags.RUINED_PORTAL_MOUNTAIN_HAS_STRUCTURE)), 
/* 282 */           List.of(new RuinedPortalStructure.Setup(RuinedPortalStructurePiece.VerticalPlacement.IN_MOUNTAIN, 1.0F, 0.2F, false, false, true, false, 0.5F), new RuinedPortalStructure.Setup(RuinedPortalStructurePiece.VerticalPlacement.ON_LAND_SURFACE, 0.5F, 0.2F, false, false, true, false, 0.5F))));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 288 */     structureRegisterable.register(StructureKeys.RUINED_PORTAL_OCEAN, new RuinedPortalStructure(new Structure.Config((RegistryEntryList<Biome>)registryEntryLookup
/*     */ 
/*     */             
/* 291 */             .getOrThrow(BiomeTags.RUINED_PORTAL_OCEAN_HAS_STRUCTURE)), new RuinedPortalStructure.Setup(RuinedPortalStructurePiece.VerticalPlacement.ON_OCEAN_FLOOR, 0.0F, 0.8F, false, false, true, false, 1.0F)));
/*     */ 
/*     */ 
/*     */     
/* 295 */     structureRegisterable.register(StructureKeys.RUINED_PORTAL_NETHER, new RuinedPortalStructure(new Structure.Config((RegistryEntryList<Biome>)registryEntryLookup
/*     */ 
/*     */             
/* 298 */             .getOrThrow(BiomeTags.RUINED_PORTAL_NETHER_HAS_STRUCTURE)), new RuinedPortalStructure.Setup(RuinedPortalStructurePiece.VerticalPlacement.IN_NETHER, 0.5F, 0.0F, false, false, false, true, 1.0F)));
/*     */ 
/*     */ 
/*     */     
/* 302 */     structureRegisterable.register(StructureKeys.ANCIENT_CITY, new JigsawStructure((new Structure.Config.Builder((RegistryEntryList<Biome>)registryEntryLookup
/*     */ 
/*     */             
/* 305 */             .getOrThrow(BiomeTags.ANCIENT_CITY_HAS_STRUCTURE)))
/*     */           
/* 307 */           .spawnOverrides((Map<SpawnGroup, StructureSpawns>)Arrays.<SpawnGroup>stream(SpawnGroup.values()).collect(Collectors.toMap(spawnGroup -> spawnGroup, spawnGroup -> new StructureSpawns(StructureSpawns.BoundingBox.STRUCTURE, Pool.empty()))))
/*     */ 
/*     */           
/* 310 */           .step(GenerationStep.Feature.UNDERGROUND_DECORATION)
/* 311 */           .terrainAdaptation(StructureTerrainAdaptation.BEARD_BOX)
/* 312 */           .build(), (RegistryEntry<StructurePool>)registryEntryLookup2
/* 313 */           .getOrThrow(AncientCityGenerator.CITY_CENTER), 
/* 314 */           Optional.of(Identifier.ofVanilla("city_anchor")), 7, 
/*     */           
/* 316 */           (HeightProvider)ConstantHeightProvider.create(YOffset.fixed(-27)), false, 
/*     */           
/* 318 */           Optional.empty(), 116, 
/*     */           
/* 320 */           List.of(), JigsawStructure.DEFAULT_DIMENSION_PADDING, JigsawStructure.DEFAULT_LIQUID_SETTINGS));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 325 */     structureRegisterable.register(StructureKeys.TRAIL_RUINS, new JigsawStructure((new Structure.Config.Builder((RegistryEntryList<Biome>)registryEntryLookup
/*     */ 
/*     */             
/* 328 */             .getOrThrow(BiomeTags.TRAIL_RUINS_HAS_STRUCTURE)))
/* 329 */           .step(GenerationStep.Feature.UNDERGROUND_STRUCTURES)
/* 330 */           .terrainAdaptation(StructureTerrainAdaptation.BURY)
/* 331 */           .build(), (RegistryEntry<StructurePool>)registryEntryLookup2
/* 332 */           .getOrThrow(TrailRuinsGenerator.TOWER), 7, 
/*     */           
/* 334 */           (HeightProvider)ConstantHeightProvider.create(YOffset.fixed(-15)), false, Heightmap.Type.WORLD_SURFACE_WG));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 339 */     structureRegisterable.register(StructureKeys.TRIAL_CHAMBERS, new JigsawStructure((new Structure.Config.Builder((RegistryEntryList<Biome>)registryEntryLookup
/*     */ 
/*     */             
/* 342 */             .getOrThrow(BiomeTags.TRIAL_CHAMBERS_HAS_STRUCTURE)))
/* 343 */           .step(GenerationStep.Feature.UNDERGROUND_STRUCTURES)
/* 344 */           .terrainAdaptation(StructureTerrainAdaptation.ENCAPSULATE)
/*     */           
/* 346 */           .spawnOverrides((Map<SpawnGroup, StructureSpawns>)Arrays.<SpawnGroup>stream(SpawnGroup.values()).collect(Collectors.toMap(spawnGroup -> spawnGroup, spawnGroup -> new StructureSpawns(StructureSpawns.BoundingBox.PIECE, Pool.empty()))))
/*     */ 
/*     */           
/* 349 */           .build(), (RegistryEntry<StructurePool>)registryEntryLookup2
/* 350 */           .getOrThrow(TrialChamberData.CHAMBER_END_POOL_KEY), 
/* 351 */           Optional.empty(), 20, 
/*     */           
/* 353 */           (HeightProvider)UniformHeightProvider.create(YOffset.fixed(-40), YOffset.fixed(-20)), false, 
/*     */           
/* 355 */           Optional.empty(), 116, TrialChamberData.ALIAS_BINDINGS, new DimensionPadding(10), StructureLiquidSettings.IGNORE_WATERLOGGING));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\structure\Structures.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */