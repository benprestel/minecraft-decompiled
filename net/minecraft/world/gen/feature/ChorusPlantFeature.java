/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.block.ChorusFlowerBlock;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class ChorusPlantFeature extends Feature<DefaultFeatureConfig> {
/*    */   public ChorusPlantFeature(Codec<DefaultFeatureConfig> codec) {
/* 13 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
/* 18 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 19 */     BlockPos blockPos = context.getOrigin();
/* 20 */     Random random = context.getRandom();
/* 21 */     if (structureWorldAccess.isAir(blockPos) && structureWorldAccess.getBlockState(blockPos.down()).isOf(Blocks.END_STONE)) {
/* 22 */       ChorusFlowerBlock.generate((WorldAccess)structureWorldAccess, blockPos, random, 8);
/* 23 */       return true;
/*    */     } 
/* 25 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\ChorusPlantFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */