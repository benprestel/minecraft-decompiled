/*    */ package net.minecraft.world.gen.feature.util;
/*    */ 
/*    */ import java.util.Optional;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*    */ import net.minecraft.world.gen.feature.ConfiguredFeature;
/*    */ import net.minecraft.world.gen.feature.FeatureConfig;
/*    */ 
/*    */ 
/*    */ public class FeatureContext<FC extends FeatureConfig>
/*    */ {
/*    */   private final Optional<ConfiguredFeature<?, ?>> feature;
/*    */   private final StructureWorldAccess world;
/*    */   private final ChunkGenerator generator;
/*    */   private final Random random;
/*    */   private final BlockPos origin;
/*    */   private final FC config;
/*    */   
/*    */   public FeatureContext(Optional<ConfiguredFeature<?, ?>> feature, StructureWorldAccess world, ChunkGenerator generator, Random random, BlockPos origin, FC config) {
/* 22 */     this.feature = feature;
/* 23 */     this.world = world;
/* 24 */     this.generator = generator;
/* 25 */     this.random = random;
/* 26 */     this.origin = origin;
/* 27 */     this.config = config;
/*    */   }
/*    */   
/*    */   public Optional<ConfiguredFeature<?, ?>> getFeature() {
/* 31 */     return this.feature;
/*    */   }
/*    */   
/*    */   public StructureWorldAccess getWorld() {
/* 35 */     return this.world;
/*    */   }
/*    */   
/*    */   public ChunkGenerator getGenerator() {
/* 39 */     return this.generator;
/*    */   }
/*    */   
/*    */   public Random getRandom() {
/* 43 */     return this.random;
/*    */   }
/*    */   
/*    */   public BlockPos getOrigin() {
/* 47 */     return this.origin;
/*    */   }
/*    */   
/*    */   public FC getConfig() {
/* 51 */     return this.config;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\featur\\util\FeatureContext.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */