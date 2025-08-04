/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class RandomPatchFeature extends Feature<RandomPatchFeatureConfig> {
/*    */   public RandomPatchFeature(Codec<RandomPatchFeatureConfig> codec) {
/* 11 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<RandomPatchFeatureConfig> context) {
/* 16 */     RandomPatchFeatureConfig randomPatchFeatureConfig = (RandomPatchFeatureConfig)context.getConfig();
/* 17 */     Random random = context.getRandom();
/* 18 */     BlockPos blockPos = context.getOrigin();
/* 19 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 20 */     int i = 0;
/* 21 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/* 22 */     int j = randomPatchFeatureConfig.xzSpread() + 1;
/* 23 */     int k = randomPatchFeatureConfig.ySpread() + 1;
/*    */     
/* 25 */     for (int l = 0; l < randomPatchFeatureConfig.tries(); l++) {
/* 26 */       mutable.set((Vec3i)blockPos, random.nextInt(j) - random.nextInt(j), random.nextInt(k) - random.nextInt(k), random.nextInt(j) - random.nextInt(j));
/* 27 */       if (((PlacedFeature)randomPatchFeatureConfig.feature().value()).generateUnregistered(structureWorldAccess, context.getGenerator(), random, (BlockPos)mutable)) {
/* 28 */         i++;
/*    */       }
/*    */     } 
/*    */     
/* 32 */     return (i > 0);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\RandomPatchFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */