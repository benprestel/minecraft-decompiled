/*    */ package net.minecraft.structure;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import java.util.function.Predicate;
/*    */ import net.minecraft.registry.DynamicRegistryManager;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.math.ChunkPos;
/*    */ import net.minecraft.world.HeightLimitView;
/*    */ import net.minecraft.world.Heightmap;
/*    */ import net.minecraft.world.biome.Biome;
/*    */ import net.minecraft.world.biome.source.BiomeCoords;
/*    */ import net.minecraft.world.biome.source.BiomeSource;
/*    */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*    */ import net.minecraft.world.gen.feature.FeatureConfig;
/*    */ import net.minecraft.world.gen.noise.NoiseConfig;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @FunctionalInterface
/*    */ public interface StructureGeneratorFactory<C extends FeatureConfig>
/*    */ {
/*    */   static <C extends FeatureConfig> StructureGeneratorFactory<C> simple(Predicate<Context<C>> predicate, StructurePiecesGenerator<C> generator) {
/* 24 */     Optional<StructurePiecesGenerator<C>> optional = Optional.of(generator);
/* 25 */     return context -> predicate.test(context) ? optional : Optional.empty();
/*    */   }
/*    */   
/*    */   static <C extends FeatureConfig> Predicate<Context<C>> checkForBiomeOnTop(Heightmap.Type heightmapType) {
/* 29 */     return context -> context.isBiomeValid(type);
/*    */   }
/*    */ 
/*    */   
/*    */   Optional<StructurePiecesGenerator<C>> createGenerator(Context<C> paramContext);
/*    */   
/*    */   public static final class Context<C extends FeatureConfig>
/*    */     extends Record
/*    */   {
/*    */     private final ChunkGenerator chunkGenerator;
/*    */     private final BiomeSource biomeSource;
/*    */     private final NoiseConfig noiseConfig;
/*    */     private final long seed;
/*    */     private final ChunkPos chunkPos;
/*    */     
/*    */     public boolean isBiomeValid(Heightmap.Type heightmapType) {
/* 45 */       int i = this.chunkPos.getCenterX();
/* 46 */       int j = this.chunkPos.getCenterZ();
/* 47 */       int k = this.chunkGenerator.getHeightInGround(i, j, heightmapType, this.world, this.noiseConfig);
/* 48 */       RegistryEntry<Biome> registryEntry = this.chunkGenerator.getBiomeSource().getBiome(BiomeCoords.fromBlock(i), BiomeCoords.fromBlock(k), BiomeCoords.fromBlock(j), this.noiseConfig.getMultiNoiseSampler());
/*    */ 
/*    */       
/* 51 */       return this.validBiome.test(registryEntry);
/*    */     }
/*    */     
/*    */     private final C config;
/*    */     private final HeightLimitView world;
/*    */     private final Predicate<RegistryEntry<Biome>> validBiome;
/*    */     private final StructureTemplateManager structureTemplateManager;
/*    */     private final DynamicRegistryManager registryManager;
/*    */     
/*    */     public Context(ChunkGenerator chunkGenerator, BiomeSource biomeSource, NoiseConfig noiseConfig, long l, ChunkPos chunkPos, C featureConfig, HeightLimitView heightLimitView, Predicate<RegistryEntry<Biome>> predicate, StructureTemplateManager structureTemplateManager, DynamicRegistryManager dynamicRegistryManager) {
/*    */       this.chunkGenerator = chunkGenerator;
/*    */       this.biomeSource = biomeSource;
/*    */       this.noiseConfig = noiseConfig;
/*    */       this.seed = l;
/*    */       this.chunkPos = chunkPos;
/*    */       this.config = featureConfig;
/*    */       this.world = heightLimitView;
/*    */       this.validBiome = predicate;
/*    */       this.structureTemplateManager = structureTemplateManager;
/*    */       this.registryManager = dynamicRegistryManager;
/*    */     }
/*    */     
/*    */     public final String toString() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> toString : (Lnet/minecraft/structure/StructureGeneratorFactory$Context;)Ljava/lang/String;
/*    */       //   6: areturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/structure/StructureGeneratorFactory$Context;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/structure/StructureGeneratorFactory$Context<TC;>;
/*    */     }
/*    */     
/*    */     public final int hashCode() {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: <illegal opcode> hashCode : (Lnet/minecraft/structure/StructureGeneratorFactory$Context;)I
/*    */       //   6: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	7	0	this	Lnet/minecraft/structure/StructureGeneratorFactory$Context;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	7	0	this	Lnet/minecraft/structure/StructureGeneratorFactory$Context<TC;>;
/*    */     }
/*    */     
/*    */     public final boolean equals(Object object) {
/*    */       // Byte code:
/*    */       //   0: aload_0
/*    */       //   1: aload_1
/*    */       //   2: <illegal opcode> equals : (Lnet/minecraft/structure/StructureGeneratorFactory$Context;Ljava/lang/Object;)Z
/*    */       //   7: ireturn
/*    */       // Local variable table:
/*    */       //   start	length	slot	name	descriptor
/*    */       //   0	8	0	this	Lnet/minecraft/structure/StructureGeneratorFactory$Context;
/*    */       //   0	8	1	object	Ljava/lang/Object;
/*    */       // Local variable type table:
/*    */       //   start	length	slot	name	signature
/*    */       //   0	8	0	this	Lnet/minecraft/structure/StructureGeneratorFactory$Context<TC;>;
/*    */     }
/*    */     
/*    */     public ChunkGenerator chunkGenerator() {
/*    */       return this.chunkGenerator;
/*    */     }
/*    */     
/*    */     public BiomeSource biomeSource() {
/*    */       return this.biomeSource;
/*    */     }
/*    */     
/*    */     public NoiseConfig noiseConfig() {
/*    */       return this.noiseConfig;
/*    */     }
/*    */     
/*    */     public long seed() {
/*    */       return this.seed;
/*    */     }
/*    */     
/*    */     public ChunkPos chunkPos() {
/*    */       return this.chunkPos;
/*    */     }
/*    */     
/*    */     public C config() {
/*    */       return this.config;
/*    */     }
/*    */     
/*    */     public HeightLimitView world() {
/*    */       return this.world;
/*    */     }
/*    */     
/*    */     public Predicate<RegistryEntry<Biome>> validBiome() {
/*    */       return this.validBiome;
/*    */     }
/*    */     
/*    */     public StructureTemplateManager structureTemplateManager() {
/*    */       return this.structureTemplateManager;
/*    */     }
/*    */     
/*    */     public DynamicRegistryManager registryManager() {
/*    */       return this.registryManager;
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\structure\StructureGeneratorFactory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */