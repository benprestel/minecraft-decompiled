/*    */ package net.minecraft.world.gen.feature;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class RandomFeature extends Feature<RandomFeatureConfig> {
/*    */   public RandomFeature(Codec<RandomFeatureConfig> codec) {
/* 12 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<RandomFeatureConfig> context) {
/* 17 */     RandomFeatureConfig randomFeatureConfig = (RandomFeatureConfig)context.getConfig();
/* 18 */     Random random = context.getRandom();
/* 19 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 20 */     ChunkGenerator chunkGenerator = context.getGenerator();
/* 21 */     BlockPos blockPos = context.getOrigin();
/*    */     
/* 23 */     for (RandomFeatureEntry randomFeatureEntry : randomFeatureConfig.features) {
/* 24 */       if (random.nextFloat() < randomFeatureEntry.chance) {
/* 25 */         return randomFeatureEntry.generate(structureWorldAccess, chunkGenerator, random, blockPos);
/*    */       }
/*    */     } 
/*    */     
/* 29 */     return ((PlacedFeature)randomFeatureConfig.defaultFeature.value()).generateUnregistered(structureWorldAccess, chunkGenerator, random, blockPos);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\RandomFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */