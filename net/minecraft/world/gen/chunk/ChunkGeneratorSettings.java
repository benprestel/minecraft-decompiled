/*     */ package net.minecraft.world.gen.chunk;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.datafixers.util.Function11;
/*     */ import com.mojang.serialization.Codec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.List;
/*     */ import net.minecraft.block.BlockState;
/*     */ import net.minecraft.block.Blocks;
/*     */ import net.minecraft.registry.Registerable;
/*     */ import net.minecraft.registry.RegistryKey;
/*     */ import net.minecraft.registry.RegistryKeys;
/*     */ import net.minecraft.registry.entry.RegistryElementCodec;
/*     */ import net.minecraft.registry.entry.RegistryEntry;
/*     */ import net.minecraft.util.Identifier;
/*     */ import net.minecraft.util.math.random.ChunkRandom;
/*     */ import net.minecraft.world.biome.source.util.MultiNoiseUtil;
/*     */ import net.minecraft.world.gen.densityfunction.DensityFunctions;
/*     */ import net.minecraft.world.gen.noise.NoiseRouter;
/*     */ import net.minecraft.world.gen.surfacebuilder.MaterialRules;
/*     */ import net.minecraft.world.gen.surfacebuilder.VanillaSurfaceRules;
/*     */ 
/*     */ public final class ChunkGeneratorSettings extends Record {
/*     */   private final GenerationShapeConfig generationShapeConfig;
/*     */   private final BlockState defaultBlock;
/*     */   private final BlockState defaultFluid;
/*     */   private final NoiseRouter noiseRouter;
/*     */   private final MaterialRules.MaterialRule surfaceRule;
/*     */   private final List<MultiNoiseUtil.NoiseHypercube> spawnTarget;
/*     */   private final int seaLevel;
/*     */   private final boolean mobGenerationDisabled;
/*     */   private final boolean aquifers;
/*     */   private final boolean oreVeins;
/*     */   private final boolean usesLegacyRandom;
/*     */   public static final Codec<ChunkGeneratorSettings> CODEC;
/*  36 */   public static final Codec<RegistryEntry<ChunkGeneratorSettings>> REGISTRY_CODEC = (Codec<RegistryEntry<ChunkGeneratorSettings>>)RegistryElementCodec.of(RegistryKeys.CHUNK_GENERATOR_SETTINGS, CODEC); public static final RegistryKey<ChunkGeneratorSettings> OVERWORLD = RegistryKey.of(RegistryKeys.CHUNK_GENERATOR_SETTINGS, Identifier.ofVanilla("overworld")), LARGE_BIOMES = RegistryKey.of(RegistryKeys.CHUNK_GENERATOR_SETTINGS, Identifier.ofVanilla("large_biomes")), AMPLIFIED = RegistryKey.of(RegistryKeys.CHUNK_GENERATOR_SETTINGS, Identifier.ofVanilla("amplified")), NETHER = RegistryKey.of(RegistryKeys.CHUNK_GENERATOR_SETTINGS, Identifier.ofVanilla("nether")), END = RegistryKey.of(RegistryKeys.CHUNK_GENERATOR_SETTINGS, Identifier.ofVanilla("end")), CAVES = RegistryKey.of(RegistryKeys.CHUNK_GENERATOR_SETTINGS, Identifier.ofVanilla("caves")), FLOATING_ISLANDS = RegistryKey.of(RegistryKeys.CHUNK_GENERATOR_SETTINGS, Identifier.ofVanilla("floating_islands")); static { CODEC = RecordCodecBuilder.create(instance -> instance.group((App)GenerationShapeConfig.CODEC.fieldOf("noise").forGetter(ChunkGeneratorSettings::generationShapeConfig), (App)BlockState.CODEC.fieldOf("default_block").forGetter(ChunkGeneratorSettings::defaultBlock), (App)BlockState.CODEC.fieldOf("default_fluid").forGetter(ChunkGeneratorSettings::defaultFluid), (App)NoiseRouter.CODEC.fieldOf("noise_router").forGetter(ChunkGeneratorSettings::noiseRouter), (App)MaterialRules.MaterialRule.CODEC.fieldOf("surface_rule").forGetter(ChunkGeneratorSettings::surfaceRule), (App)MultiNoiseUtil.NoiseHypercube.CODEC.listOf().fieldOf("spawn_target").forGetter(ChunkGeneratorSettings::spawnTarget), (App)Codec.INT.fieldOf("sea_level").forGetter(ChunkGeneratorSettings::seaLevel), (App)Codec.BOOL.fieldOf("disable_mob_generation").forGetter(ChunkGeneratorSettings::mobGenerationDisabled), (App)Codec.BOOL.fieldOf("aquifers_enabled").forGetter(ChunkGeneratorSettings::hasAquifers), (App)Codec.BOOL.fieldOf("ore_veins_enabled").forGetter(ChunkGeneratorSettings::oreVeins), (App)Codec.BOOL.fieldOf("legacy_random_source").forGetter(ChunkGeneratorSettings::usesLegacyRandom)).apply((Applicative)instance, ChunkGeneratorSettings::new)); }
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
/*     */   public boolean hasAquifers() {
/*  65 */     return this.aquifers;
/*     */   }
/*     */   
/*     */   public ChunkRandom.RandomProvider getRandomProvider() {
/*  69 */     return this.usesLegacyRandom ? ChunkRandom.RandomProvider.LEGACY : ChunkRandom.RandomProvider.XOROSHIRO;
/*     */   }
/*     */   
/*     */   public static void bootstrap(Registerable<ChunkGeneratorSettings> chunkGenerationSettingsRegisterable) {
/*  73 */     chunkGenerationSettingsRegisterable.register(OVERWORLD, createSurfaceSettings(chunkGenerationSettingsRegisterable, false, false));
/*  74 */     chunkGenerationSettingsRegisterable.register(LARGE_BIOMES, createSurfaceSettings(chunkGenerationSettingsRegisterable, false, true));
/*  75 */     chunkGenerationSettingsRegisterable.register(AMPLIFIED, createSurfaceSettings(chunkGenerationSettingsRegisterable, true, false));
/*  76 */     chunkGenerationSettingsRegisterable.register(NETHER, createNetherSettings(chunkGenerationSettingsRegisterable));
/*  77 */     chunkGenerationSettingsRegisterable.register(END, createEndSettings(chunkGenerationSettingsRegisterable));
/*  78 */     chunkGenerationSettingsRegisterable.register(CAVES, createCavesSettings(chunkGenerationSettingsRegisterable));
/*  79 */     chunkGenerationSettingsRegisterable.register(FLOATING_ISLANDS, createFloatingIslandsSettings(chunkGenerationSettingsRegisterable));
/*     */   }
/*     */   
/*     */   private static ChunkGeneratorSettings createEndSettings(Registerable<?> registerable) {
/*  83 */     return new ChunkGeneratorSettings(GenerationShapeConfig.END, Blocks.END_STONE
/*     */         
/*  85 */         .getDefaultState(), Blocks.AIR
/*  86 */         .getDefaultState(), 
/*  87 */         DensityFunctions.createEndNoiseRouter(registerable.getRegistryLookup(RegistryKeys.DENSITY_FUNCTION)), 
/*  88 */         VanillaSurfaceRules.getEndStoneRule(), 
/*  89 */         List.of(), 0, true, false, false, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static ChunkGeneratorSettings createNetherSettings(Registerable<?> registerable) {
/*  99 */     return new ChunkGeneratorSettings(GenerationShapeConfig.NETHER, Blocks.NETHERRACK
/*     */         
/* 101 */         .getDefaultState(), Blocks.LAVA
/* 102 */         .getDefaultState(), 
/*     */         
/* 104 */         DensityFunctions.createNetherNoiseRouter(registerable.getRegistryLookup(RegistryKeys.DENSITY_FUNCTION), registerable.getRegistryLookup(RegistryKeys.NOISE_PARAMETERS)), 
/*     */         
/* 106 */         VanillaSurfaceRules.createNetherSurfaceRule(), 
/* 107 */         List.of(), 32, false, false, false, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static ChunkGeneratorSettings createSurfaceSettings(Registerable<?> registerable, boolean amplified, boolean largeBiomes) {
/* 117 */     return new ChunkGeneratorSettings(GenerationShapeConfig.SURFACE, Blocks.STONE
/*     */         
/* 119 */         .getDefaultState(), Blocks.WATER
/* 120 */         .getDefaultState(), 
/*     */         
/* 122 */         DensityFunctions.createSurfaceNoiseRouter(registerable.getRegistryLookup(RegistryKeys.DENSITY_FUNCTION), registerable.getRegistryLookup(RegistryKeys.NOISE_PARAMETERS), largeBiomes, amplified), 
/*     */         
/* 124 */         VanillaSurfaceRules.createOverworldSurfaceRule(), (new VanillaBiomeParameters())
/* 125 */         .getSpawnSuitabilityNoises(), 63, false, true, true, false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static ChunkGeneratorSettings createCavesSettings(Registerable<?> registerable) {
/* 135 */     return new ChunkGeneratorSettings(GenerationShapeConfig.CAVES, Blocks.STONE
/*     */         
/* 137 */         .getDefaultState(), Blocks.WATER
/* 138 */         .getDefaultState(), 
/*     */         
/* 140 */         DensityFunctions.createCavesNoiseRouter(registerable.getRegistryLookup(RegistryKeys.DENSITY_FUNCTION), registerable.getRegistryLookup(RegistryKeys.NOISE_PARAMETERS)), 
/*     */         
/* 142 */         VanillaSurfaceRules.createDefaultRule(false, true, true), 
/* 143 */         List.of(), 32, false, false, false, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static ChunkGeneratorSettings createFloatingIslandsSettings(Registerable<?> registerable) {
/* 153 */     return new ChunkGeneratorSettings(GenerationShapeConfig.FLOATING_ISLANDS, Blocks.STONE
/*     */         
/* 155 */         .getDefaultState(), Blocks.WATER
/* 156 */         .getDefaultState(), 
/*     */         
/* 158 */         DensityFunctions.createFloatingIslandsNoiseRouter(registerable.getRegistryLookup(RegistryKeys.DENSITY_FUNCTION), registerable.getRegistryLookup(RegistryKeys.NOISE_PARAMETERS)), 
/*     */         
/* 160 */         VanillaSurfaceRules.createDefaultRule(false, false, false), 
/* 161 */         List.of(), -64, false, false, false, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static ChunkGeneratorSettings createMissingSettings() {
/* 171 */     return new ChunkGeneratorSettings(GenerationShapeConfig.SURFACE, Blocks.STONE
/*     */         
/* 173 */         .getDefaultState(), Blocks.AIR
/* 174 */         .getDefaultState(), 
/* 175 */         DensityFunctions.createMissingNoiseRouter(), 
/* 176 */         VanillaSurfaceRules.getAirRule(), 
/* 177 */         List.of(), 63, true, false, false, false);
/*     */   }
/*     */   
/*     */   public ChunkGeneratorSettings(GenerationShapeConfig generationShapeConfig, BlockState blockState, BlockState blockState2, NoiseRouter noiseRouter, MaterialRules.MaterialRule surfaceRule, List<MultiNoiseUtil.NoiseHypercube> list, int i, boolean bl, boolean bl2, boolean bl3, boolean bl4) {
/*     */     this.generationShapeConfig = generationShapeConfig;
/*     */     this.defaultBlock = blockState;
/*     */     this.defaultFluid = blockState2;
/*     */     this.noiseRouter = noiseRouter;
/*     */     this.surfaceRule = surfaceRule;
/*     */     this.spawnTarget = list;
/*     */     this.seaLevel = i;
/*     */     this.mobGenerationDisabled = bl;
/*     */     this.aquifers = bl2;
/*     */     this.oreVeins = bl3;
/*     */     this.usesLegacyRandom = bl4;
/*     */   }
/*     */   
/*     */   @Deprecated
/*     */   public boolean mobGenerationDisabled() {
/*     */     return this.mobGenerationDisabled;
/*     */   }
/*     */   
/*     */   public boolean oreVeins() {
/*     */     return this.oreVeins;
/*     */   }
/*     */   
/*     */   public final String toString() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> toString : (Lnet/minecraft/world/gen/chunk/ChunkGeneratorSettings;)Ljava/lang/String;
/*     */     //   6: areturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/world/gen/chunk/ChunkGeneratorSettings;
/*     */   }
/*     */   
/*     */   public final int hashCode() {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: <illegal opcode> hashCode : (Lnet/minecraft/world/gen/chunk/ChunkGeneratorSettings;)I
/*     */     //   6: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	7	0	this	Lnet/minecraft/world/gen/chunk/ChunkGeneratorSettings;
/*     */   }
/*     */   
/*     */   public final boolean equals(Object object) {
/*     */     // Byte code:
/*     */     //   0: aload_0
/*     */     //   1: aload_1
/*     */     //   2: <illegal opcode> equals : (Lnet/minecraft/world/gen/chunk/ChunkGeneratorSettings;Ljava/lang/Object;)Z
/*     */     //   7: ireturn
/*     */     // Local variable table:
/*     */     //   start	length	slot	name	descriptor
/*     */     //   0	8	0	this	Lnet/minecraft/world/gen/chunk/ChunkGeneratorSettings;
/*     */     //   0	8	1	object	Ljava/lang/Object;
/*     */   }
/*     */   
/*     */   public GenerationShapeConfig generationShapeConfig() {
/*     */     return this.generationShapeConfig;
/*     */   }
/*     */   
/*     */   public BlockState defaultBlock() {
/*     */     return this.defaultBlock;
/*     */   }
/*     */   
/*     */   public BlockState defaultFluid() {
/*     */     return this.defaultFluid;
/*     */   }
/*     */   
/*     */   public NoiseRouter noiseRouter() {
/*     */     return this.noiseRouter;
/*     */   }
/*     */   
/*     */   public MaterialRules.MaterialRule surfaceRule() {
/*     */     return this.surfaceRule;
/*     */   }
/*     */   
/*     */   public List<MultiNoiseUtil.NoiseHypercube> spawnTarget() {
/*     */     return this.spawnTarget;
/*     */   }
/*     */   
/*     */   public int seaLevel() {
/*     */     return this.seaLevel;
/*     */   }
/*     */   
/*     */   public boolean aquifers() {
/*     */     return this.aquifers;
/*     */   }
/*     */   
/*     */   public boolean usesLegacyRandom() {
/*     */     return this.usesLegacyRandom;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\chunk\ChunkGeneratorSettings.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */