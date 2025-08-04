/*    */ package net.minecraft.world.gen.feature;
/*    */ 
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.gen.chunk.ChunkGenerator;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class RandomBooleanFeature extends Feature<RandomBooleanFeatureConfig> {
/*    */   public RandomBooleanFeature(Codec<RandomBooleanFeatureConfig> codec) {
/* 12 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<RandomBooleanFeatureConfig> context) {
/* 17 */     Random random = context.getRandom();
/* 18 */     RandomBooleanFeatureConfig randomBooleanFeatureConfig = (RandomBooleanFeatureConfig)context.getConfig();
/* 19 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 20 */     ChunkGenerator chunkGenerator = context.getGenerator();
/* 21 */     BlockPos blockPos = context.getOrigin();
/* 22 */     boolean bl = random.nextBoolean();
/* 23 */     return ((PlacedFeature)(bl ? randomBooleanFeatureConfig.featureTrue : randomBooleanFeatureConfig.featureFalse).value()).generateUnregistered(structureWorldAccess, chunkGenerator, random, blockPos);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\RandomBooleanFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */