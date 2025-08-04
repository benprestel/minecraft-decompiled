/*    */ package net.minecraft.world.gen.carver;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.registry.DynamicRegistryManager;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.HeightLimitView;
/*    */ import net.minecraft.world.biome.Biome;
/*    */ import net.minecraft.world.chunk.Chunk;
/*    */ import net.minecraft.world.gen.HeightContext;
/*    */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*    */ import net.minecraft.world.gen.chunk.ChunkNoiseSampler;
/*    */ import net.minecraft.world.gen.chunk.NoiseChunkGenerator;
/*    */ import net.minecraft.world.gen.noise.NoiseConfig;
/*    */ import net.minecraft.world.gen.surfacebuilder.MaterialRules;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CarverContext
/*    */   extends HeightContext
/*    */ {
/*    */   private final DynamicRegistryManager registryManager;
/*    */   private final ChunkNoiseSampler chunkNoiseSampler;
/*    */   private final NoiseConfig noiseConfig;
/*    */   private final MaterialRules.MaterialRule materialRule;
/*    */   
/*    */   public CarverContext(NoiseChunkGenerator noiseChunkGenerator, DynamicRegistryManager registryManager, HeightLimitView heightLimitView, ChunkNoiseSampler chunkNoiseSampler, NoiseConfig noiseConfig, MaterialRules.MaterialRule materialRule) {
/* 32 */     super((ChunkGenerator)noiseChunkGenerator, heightLimitView);
/* 33 */     this.registryManager = registryManager;
/* 34 */     this.chunkNoiseSampler = chunkNoiseSampler;
/* 35 */     this.noiseConfig = noiseConfig;
/* 36 */     this.materialRule = materialRule;
/*    */   }
/*    */   
/*    */   @Deprecated
/*    */   public Optional<BlockState> applyMaterialRule(Function<BlockPos, RegistryEntry<Biome>> posToBiome, Chunk chunk, BlockPos pos, boolean hasFluid) {
/* 41 */     return this.noiseConfig.getSurfaceBuilder().applyMaterialRule(this.materialRule, this, posToBiome, chunk, this.chunkNoiseSampler, pos, hasFluid);
/*    */   }
/*    */   
/*    */   @Deprecated
/*    */   public DynamicRegistryManager getRegistryManager() {
/* 46 */     return this.registryManager;
/*    */   }
/*    */   
/*    */   public NoiseConfig getNoiseConfig() {
/* 50 */     return this.noiseConfig;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\carver\CarverContext.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */