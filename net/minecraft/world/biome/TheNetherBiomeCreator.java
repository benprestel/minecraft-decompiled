/*     */ package net.minecraft.world.biome;
/*     */ 
/*     */ import net.minecraft.entity.EntityType;
/*     */ import net.minecraft.entity.SpawnGroup;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.registry.RegistryEntryLookup;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.sound.BiomeAdditionsSound;
/*     */ import net.minecraft.sound.BiomeMoodSound;
/*     */ import net.minecraft.sound.MusicType;
/*     */ import net.minecraft.sound.SoundEvent;
/*     */ import net.minecraft.sound.SoundEvents;
/*     */ import net.minecraft.world.gen.GenerationStep;
/*     */ import net.minecraft.world.gen.carver.ConfiguredCarver;
/*     */ import net.minecraft.world.gen.carver.ConfiguredCarvers;
/*     */ import net.minecraft.world.gen.feature.DefaultBiomeFeatures;
/*     */ import net.minecraft.world.gen.feature.MiscPlacedFeatures;
/*     */ import net.minecraft.world.gen.feature.NetherPlacedFeatures;
/*     */ import net.minecraft.world.gen.feature.OrePlacedFeatures;
/*     */ import net.minecraft.world.gen.feature.PlacedFeature;
/*     */ import net.minecraft.world.gen.feature.TreePlacedFeatures;
/*     */ import net.minecraft.world.gen.feature.VegetationPlacedFeatures;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TheNetherBiomeCreator
/*     */ {
/*     */   public static Biome createNetherWastes(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) {
/*  31 */     SpawnSettings spawnSettings = (new SpawnSettings.Builder()).spawn(SpawnGroup.MONSTER, 50, new SpawnSettings.SpawnEntry(EntityType.GHAST, 4, 4)).spawn(SpawnGroup.MONSTER, 100, new SpawnSettings.SpawnEntry(EntityType.ZOMBIFIED_PIGLIN, 4, 4)).spawn(SpawnGroup.MONSTER, 2, new SpawnSettings.SpawnEntry(EntityType.MAGMA_CUBE, 4, 4)).spawn(SpawnGroup.MONSTER, 1, new SpawnSettings.SpawnEntry(EntityType.ENDERMAN, 4, 4)).spawn(SpawnGroup.MONSTER, 15, new SpawnSettings.SpawnEntry(EntityType.PIGLIN, 4, 4)).spawn(SpawnGroup.CREATURE, 60, new SpawnSettings.SpawnEntry(EntityType.STRIDER, 1, 2)).build();
/*     */ 
/*     */     
/*  34 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = (new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup)).carver(ConfiguredCarvers.NETHER_CAVE).feature(GenerationStep.Feature.VEGETAL_DECORATION, MiscPlacedFeatures.SPRING_LAVA);
/*  35 */     DefaultBiomeFeatures.addDefaultMushrooms(lookupBackedBuilder);
/*  36 */     lookupBackedBuilder.feature(GenerationStep.Feature.UNDERGROUND_DECORATION, NetherPlacedFeatures.SPRING_OPEN)
/*  37 */       .feature(GenerationStep.Feature.UNDERGROUND_DECORATION, NetherPlacedFeatures.PATCH_FIRE)
/*  38 */       .feature(GenerationStep.Feature.UNDERGROUND_DECORATION, NetherPlacedFeatures.PATCH_SOUL_FIRE)
/*  39 */       .feature(GenerationStep.Feature.UNDERGROUND_DECORATION, NetherPlacedFeatures.GLOWSTONE_EXTRA)
/*  40 */       .feature(GenerationStep.Feature.UNDERGROUND_DECORATION, NetherPlacedFeatures.GLOWSTONE)
/*  41 */       .feature(GenerationStep.Feature.UNDERGROUND_DECORATION, VegetationPlacedFeatures.BROWN_MUSHROOM_NETHER)
/*  42 */       .feature(GenerationStep.Feature.UNDERGROUND_DECORATION, VegetationPlacedFeatures.RED_MUSHROOM_NETHER)
/*  43 */       .feature(GenerationStep.Feature.UNDERGROUND_DECORATION, OrePlacedFeatures.ORE_MAGMA)
/*  44 */       .feature(GenerationStep.Feature.UNDERGROUND_DECORATION, NetherPlacedFeatures.SPRING_CLOSED);
/*  45 */     DefaultBiomeFeatures.addNetherMineables(lookupBackedBuilder);
/*  46 */     return (new Biome.Builder())
/*  47 */       .precipitation(false)
/*  48 */       .temperature(2.0F)
/*  49 */       .downfall(0.0F)
/*  50 */       .effects((new BiomeEffects.Builder())
/*     */         
/*  52 */         .waterColor(4159204)
/*  53 */         .waterFogColor(329011)
/*  54 */         .fogColor(3344392)
/*  55 */         .skyColor(OverworldBiomeCreator.getSkyColor(2.0F))
/*  56 */         .loopSound((RegistryEntry<SoundEvent>)SoundEvents.AMBIENT_NETHER_WASTES_LOOP)
/*  57 */         .moodSound(new BiomeMoodSound((RegistryEntry)SoundEvents.AMBIENT_NETHER_WASTES_MOOD, 6000, 8, 2.0D))
/*  58 */         .additionsSound(new BiomeAdditionsSound((RegistryEntry)SoundEvents.AMBIENT_NETHER_WASTES_ADDITIONS, 0.0111D))
/*  59 */         .music(MusicType.createIngameMusic((RegistryEntry)SoundEvents.MUSIC_NETHER_NETHER_WASTES))
/*  60 */         .build())
/*     */       
/*  62 */       .spawnSettings(spawnSettings)
/*  63 */       .generationSettings(lookupBackedBuilder.build())
/*  64 */       .build();
/*     */   }
/*     */   
/*     */   public static Biome createSoulSandValley(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) {
/*  68 */     double d = 0.7D;
/*  69 */     double e = 0.15D;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  79 */     SpawnSettings spawnSettings = (new SpawnSettings.Builder()).spawn(SpawnGroup.MONSTER, 20, new SpawnSettings.SpawnEntry(EntityType.SKELETON, 5, 5)).spawn(SpawnGroup.MONSTER, 50, new SpawnSettings.SpawnEntry(EntityType.GHAST, 4, 4)).spawn(SpawnGroup.MONSTER, 1, new SpawnSettings.SpawnEntry(EntityType.ENDERMAN, 4, 4)).spawn(SpawnGroup.CREATURE, 60, new SpawnSettings.SpawnEntry(EntityType.STRIDER, 1, 2)).spawnCost(EntityType.SKELETON, 0.7D, 0.15D).spawnCost(EntityType.GHAST, 0.7D, 0.15D).spawnCost(EntityType.ENDERMAN, 0.7D, 0.15D).spawnCost(EntityType.STRIDER, 0.7D, 0.15D).build();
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
/*  92 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = (new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup)).carver(ConfiguredCarvers.NETHER_CAVE).feature(GenerationStep.Feature.VEGETAL_DECORATION, MiscPlacedFeatures.SPRING_LAVA).feature(GenerationStep.Feature.LOCAL_MODIFICATIONS, NetherPlacedFeatures.BASALT_PILLAR).feature(GenerationStep.Feature.UNDERGROUND_DECORATION, NetherPlacedFeatures.SPRING_OPEN).feature(GenerationStep.Feature.UNDERGROUND_DECORATION, NetherPlacedFeatures.PATCH_FIRE).feature(GenerationStep.Feature.UNDERGROUND_DECORATION, NetherPlacedFeatures.PATCH_SOUL_FIRE).feature(GenerationStep.Feature.UNDERGROUND_DECORATION, NetherPlacedFeatures.GLOWSTONE_EXTRA).feature(GenerationStep.Feature.UNDERGROUND_DECORATION, NetherPlacedFeatures.GLOWSTONE).feature(GenerationStep.Feature.UNDERGROUND_DECORATION, NetherPlacedFeatures.PATCH_CRIMSON_ROOTS).feature(GenerationStep.Feature.UNDERGROUND_DECORATION, OrePlacedFeatures.ORE_MAGMA).feature(GenerationStep.Feature.UNDERGROUND_DECORATION, NetherPlacedFeatures.SPRING_CLOSED).feature(GenerationStep.Feature.UNDERGROUND_DECORATION, OrePlacedFeatures.ORE_SOUL_SAND);
/*  93 */     DefaultBiomeFeatures.addNetherMineables(lookupBackedBuilder);
/*  94 */     return (new Biome.Builder())
/*  95 */       .precipitation(false)
/*  96 */       .temperature(2.0F)
/*  97 */       .downfall(0.0F)
/*  98 */       .effects((new BiomeEffects.Builder())
/*     */         
/* 100 */         .waterColor(4159204)
/* 101 */         .waterFogColor(329011)
/* 102 */         .fogColor(1787717)
/* 103 */         .skyColor(OverworldBiomeCreator.getSkyColor(2.0F))
/* 104 */         .particleConfig(new BiomeParticleConfig((ParticleEffect)ParticleTypes.ASH, 0.00625F))
/* 105 */         .loopSound((RegistryEntry<SoundEvent>)SoundEvents.AMBIENT_SOUL_SAND_VALLEY_LOOP)
/* 106 */         .moodSound(new BiomeMoodSound((RegistryEntry)SoundEvents.AMBIENT_SOUL_SAND_VALLEY_MOOD, 6000, 8, 2.0D))
/* 107 */         .additionsSound(new BiomeAdditionsSound((RegistryEntry)SoundEvents.AMBIENT_SOUL_SAND_VALLEY_ADDITIONS, 0.0111D))
/* 108 */         .music(MusicType.createIngameMusic((RegistryEntry)SoundEvents.MUSIC_NETHER_SOUL_SAND_VALLEY))
/* 109 */         .build())
/*     */       
/* 111 */       .spawnSettings(spawnSettings)
/* 112 */       .generationSettings(lookupBackedBuilder.build())
/* 113 */       .build();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Biome createBasaltDeltas(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) {
/* 121 */     SpawnSettings spawnSettings = (new SpawnSettings.Builder()).spawn(SpawnGroup.MONSTER, 40, new SpawnSettings.SpawnEntry(EntityType.GHAST, 1, 1)).spawn(SpawnGroup.MONSTER, 100, new SpawnSettings.SpawnEntry(EntityType.MAGMA_CUBE, 2, 5)).spawn(SpawnGroup.CREATURE, 60, new SpawnSettings.SpawnEntry(EntityType.STRIDER, 1, 2)).build();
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
/*     */ 
/*     */     
/* 139 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = (new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup)).carver(ConfiguredCarvers.NETHER_CAVE).feature(GenerationStep.Feature.SURFACE_STRUCTURES, NetherPlacedFeatures.DELTA).feature(GenerationStep.Feature.SURFACE_STRUCTURES, NetherPlacedFeatures.SMALL_BASALT_COLUMNS).feature(GenerationStep.Feature.SURFACE_STRUCTURES, NetherPlacedFeatures.LARGE_BASALT_COLUMNS).feature(GenerationStep.Feature.UNDERGROUND_DECORATION, NetherPlacedFeatures.BASALT_BLOBS).feature(GenerationStep.Feature.UNDERGROUND_DECORATION, NetherPlacedFeatures.BLACKSTONE_BLOBS).feature(GenerationStep.Feature.UNDERGROUND_DECORATION, NetherPlacedFeatures.SPRING_DELTA).feature(GenerationStep.Feature.UNDERGROUND_DECORATION, NetherPlacedFeatures.PATCH_FIRE).feature(GenerationStep.Feature.UNDERGROUND_DECORATION, NetherPlacedFeatures.PATCH_SOUL_FIRE).feature(GenerationStep.Feature.UNDERGROUND_DECORATION, NetherPlacedFeatures.GLOWSTONE_EXTRA).feature(GenerationStep.Feature.UNDERGROUND_DECORATION, NetherPlacedFeatures.GLOWSTONE).feature(GenerationStep.Feature.UNDERGROUND_DECORATION, VegetationPlacedFeatures.BROWN_MUSHROOM_NETHER).feature(GenerationStep.Feature.UNDERGROUND_DECORATION, VegetationPlacedFeatures.RED_MUSHROOM_NETHER).feature(GenerationStep.Feature.UNDERGROUND_DECORATION, OrePlacedFeatures.ORE_MAGMA).feature(GenerationStep.Feature.UNDERGROUND_DECORATION, NetherPlacedFeatures.SPRING_CLOSED_DOUBLE).feature(GenerationStep.Feature.UNDERGROUND_DECORATION, OrePlacedFeatures.ORE_GOLD_DELTAS).feature(GenerationStep.Feature.UNDERGROUND_DECORATION, OrePlacedFeatures.ORE_QUARTZ_DELTAS);
/* 140 */     DefaultBiomeFeatures.addAncientDebris(lookupBackedBuilder);
/* 141 */     return (new Biome.Builder())
/* 142 */       .precipitation(false)
/* 143 */       .temperature(2.0F)
/* 144 */       .downfall(0.0F)
/* 145 */       .effects((new BiomeEffects.Builder())
/*     */         
/* 147 */         .waterColor(4159204)
/* 148 */         .waterFogColor(329011)
/* 149 */         .fogColor(6840176)
/* 150 */         .skyColor(OverworldBiomeCreator.getSkyColor(2.0F))
/* 151 */         .particleConfig(new BiomeParticleConfig((ParticleEffect)ParticleTypes.WHITE_ASH, 0.118093334F))
/* 152 */         .loopSound((RegistryEntry<SoundEvent>)SoundEvents.AMBIENT_BASALT_DELTAS_LOOP)
/* 153 */         .moodSound(new BiomeMoodSound((RegistryEntry)SoundEvents.AMBIENT_BASALT_DELTAS_MOOD, 6000, 8, 2.0D))
/* 154 */         .additionsSound(new BiomeAdditionsSound((RegistryEntry)SoundEvents.AMBIENT_BASALT_DELTAS_ADDITIONS, 0.0111D))
/* 155 */         .music(MusicType.createIngameMusic((RegistryEntry)SoundEvents.MUSIC_NETHER_BASALT_DELTAS))
/* 156 */         .build())
/*     */       
/* 158 */       .spawnSettings(spawnSettings)
/* 159 */       .generationSettings(lookupBackedBuilder.build())
/* 160 */       .build();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Biome createCrimsonForest(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) {
/* 169 */     SpawnSettings spawnSettings = (new SpawnSettings.Builder()).spawn(SpawnGroup.MONSTER, 1, new SpawnSettings.SpawnEntry(EntityType.ZOMBIFIED_PIGLIN, 2, 4)).spawn(SpawnGroup.MONSTER, 9, new SpawnSettings.SpawnEntry(EntityType.HOGLIN, 3, 4)).spawn(SpawnGroup.MONSTER, 5, new SpawnSettings.SpawnEntry(EntityType.PIGLIN, 3, 4)).spawn(SpawnGroup.CREATURE, 60, new SpawnSettings.SpawnEntry(EntityType.STRIDER, 1, 2)).build();
/*     */ 
/*     */     
/* 172 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = (new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup)).carver(ConfiguredCarvers.NETHER_CAVE).feature(GenerationStep.Feature.VEGETAL_DECORATION, MiscPlacedFeatures.SPRING_LAVA);
/* 173 */     DefaultBiomeFeatures.addDefaultMushrooms(lookupBackedBuilder);
/* 174 */     lookupBackedBuilder.feature(GenerationStep.Feature.UNDERGROUND_DECORATION, NetherPlacedFeatures.SPRING_OPEN)
/* 175 */       .feature(GenerationStep.Feature.UNDERGROUND_DECORATION, NetherPlacedFeatures.PATCH_FIRE)
/* 176 */       .feature(GenerationStep.Feature.UNDERGROUND_DECORATION, NetherPlacedFeatures.GLOWSTONE_EXTRA)
/* 177 */       .feature(GenerationStep.Feature.UNDERGROUND_DECORATION, NetherPlacedFeatures.GLOWSTONE)
/* 178 */       .feature(GenerationStep.Feature.UNDERGROUND_DECORATION, OrePlacedFeatures.ORE_MAGMA)
/* 179 */       .feature(GenerationStep.Feature.UNDERGROUND_DECORATION, NetherPlacedFeatures.SPRING_CLOSED)
/* 180 */       .feature(GenerationStep.Feature.VEGETAL_DECORATION, NetherPlacedFeatures.WEEPING_VINES)
/* 181 */       .feature(GenerationStep.Feature.VEGETAL_DECORATION, TreePlacedFeatures.CRIMSON_FUNGI)
/* 182 */       .feature(GenerationStep.Feature.VEGETAL_DECORATION, NetherPlacedFeatures.CRIMSON_FOREST_VEGETATION);
/* 183 */     DefaultBiomeFeatures.addNetherMineables(lookupBackedBuilder);
/* 184 */     return (new Biome.Builder())
/* 185 */       .precipitation(false)
/* 186 */       .temperature(2.0F)
/* 187 */       .downfall(0.0F)
/* 188 */       .effects((new BiomeEffects.Builder())
/*     */         
/* 190 */         .waterColor(4159204)
/* 191 */         .waterFogColor(329011)
/* 192 */         .fogColor(3343107)
/* 193 */         .skyColor(OverworldBiomeCreator.getSkyColor(2.0F))
/* 194 */         .particleConfig(new BiomeParticleConfig((ParticleEffect)ParticleTypes.CRIMSON_SPORE, 0.025F))
/* 195 */         .loopSound((RegistryEntry<SoundEvent>)SoundEvents.AMBIENT_CRIMSON_FOREST_LOOP)
/* 196 */         .moodSound(new BiomeMoodSound((RegistryEntry)SoundEvents.AMBIENT_CRIMSON_FOREST_MOOD, 6000, 8, 2.0D))
/* 197 */         .additionsSound(new BiomeAdditionsSound((RegistryEntry)SoundEvents.AMBIENT_CRIMSON_FOREST_ADDITIONS, 0.0111D))
/* 198 */         .music(MusicType.createIngameMusic((RegistryEntry)SoundEvents.MUSIC_NETHER_CRIMSON_FOREST))
/* 199 */         .build())
/*     */       
/* 201 */       .spawnSettings(spawnSettings)
/* 202 */       .generationSettings(lookupBackedBuilder.build())
/* 203 */       .build();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Biome createWarpedForest(RegistryEntryLookup<PlacedFeature> featureLookup, RegistryEntryLookup<ConfiguredCarver<?>> carverLookup) {
/* 211 */     SpawnSettings spawnSettings = (new SpawnSettings.Builder()).spawn(SpawnGroup.MONSTER, 1, new SpawnSettings.SpawnEntry(EntityType.ENDERMAN, 4, 4)).spawn(SpawnGroup.CREATURE, 60, new SpawnSettings.SpawnEntry(EntityType.STRIDER, 1, 2)).spawnCost(EntityType.ENDERMAN, 1.0D, 0.12D).build();
/*     */ 
/*     */     
/* 214 */     GenerationSettings.LookupBackedBuilder lookupBackedBuilder = (new GenerationSettings.LookupBackedBuilder(featureLookup, carverLookup)).carver(ConfiguredCarvers.NETHER_CAVE).feature(GenerationStep.Feature.VEGETAL_DECORATION, MiscPlacedFeatures.SPRING_LAVA);
/* 215 */     DefaultBiomeFeatures.addDefaultMushrooms(lookupBackedBuilder);
/* 216 */     lookupBackedBuilder.feature(GenerationStep.Feature.UNDERGROUND_DECORATION, NetherPlacedFeatures.SPRING_OPEN)
/* 217 */       .feature(GenerationStep.Feature.UNDERGROUND_DECORATION, NetherPlacedFeatures.PATCH_FIRE)
/* 218 */       .feature(GenerationStep.Feature.UNDERGROUND_DECORATION, NetherPlacedFeatures.PATCH_SOUL_FIRE)
/* 219 */       .feature(GenerationStep.Feature.UNDERGROUND_DECORATION, NetherPlacedFeatures.GLOWSTONE_EXTRA)
/* 220 */       .feature(GenerationStep.Feature.UNDERGROUND_DECORATION, NetherPlacedFeatures.GLOWSTONE)
/* 221 */       .feature(GenerationStep.Feature.UNDERGROUND_DECORATION, OrePlacedFeatures.ORE_MAGMA)
/* 222 */       .feature(GenerationStep.Feature.UNDERGROUND_DECORATION, NetherPlacedFeatures.SPRING_CLOSED)
/* 223 */       .feature(GenerationStep.Feature.VEGETAL_DECORATION, TreePlacedFeatures.WARPED_FUNGI)
/* 224 */       .feature(GenerationStep.Feature.VEGETAL_DECORATION, NetherPlacedFeatures.WARPED_FOREST_VEGETATION)
/* 225 */       .feature(GenerationStep.Feature.VEGETAL_DECORATION, NetherPlacedFeatures.NETHER_SPROUTS)
/* 226 */       .feature(GenerationStep.Feature.VEGETAL_DECORATION, NetherPlacedFeatures.TWISTING_VINES);
/* 227 */     DefaultBiomeFeatures.addNetherMineables(lookupBackedBuilder);
/* 228 */     return (new Biome.Builder())
/* 229 */       .precipitation(false)
/* 230 */       .temperature(2.0F)
/* 231 */       .downfall(0.0F)
/* 232 */       .effects((new BiomeEffects.Builder())
/*     */         
/* 234 */         .waterColor(4159204)
/* 235 */         .waterFogColor(329011)
/* 236 */         .fogColor(1705242)
/* 237 */         .skyColor(OverworldBiomeCreator.getSkyColor(2.0F))
/* 238 */         .particleConfig(new BiomeParticleConfig((ParticleEffect)ParticleTypes.WARPED_SPORE, 0.01428F))
/* 239 */         .loopSound((RegistryEntry<SoundEvent>)SoundEvents.AMBIENT_WARPED_FOREST_LOOP)
/* 240 */         .moodSound(new BiomeMoodSound((RegistryEntry)SoundEvents.AMBIENT_WARPED_FOREST_MOOD, 6000, 8, 2.0D))
/* 241 */         .additionsSound(new BiomeAdditionsSound((RegistryEntry)SoundEvents.AMBIENT_WARPED_FOREST_ADDITIONS, 0.0111D))
/* 242 */         .music(MusicType.createIngameMusic((RegistryEntry)SoundEvents.MUSIC_NETHER_WARPED_FOREST))
/* 243 */         .build())
/*     */       
/* 245 */       .spawnSettings(spawnSettings)
/* 246 */       .generationSettings(lookupBackedBuilder.build())
/* 247 */       .build();
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\biome\TheNetherBiomeCreator.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */