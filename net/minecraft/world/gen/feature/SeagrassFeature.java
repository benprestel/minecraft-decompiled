/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.block.TallSeagrassBlock;
/*    */ import net.minecraft.block.enums.DoubleBlockHalf;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.Heightmap;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.gen.ProbabilityConfig;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class SeagrassFeature extends Feature<ProbabilityConfig> {
/*    */   public SeagrassFeature(Codec<ProbabilityConfig> codec) {
/* 18 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<ProbabilityConfig> context) {
/* 23 */     boolean bl = false;
/* 24 */     Random random = context.getRandom();
/* 25 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 26 */     BlockPos blockPos = context.getOrigin();
/* 27 */     ProbabilityConfig probabilityConfig = (ProbabilityConfig)context.getConfig();
/* 28 */     int i = random.nextInt(8) - random.nextInt(8);
/* 29 */     int j = random.nextInt(8) - random.nextInt(8);
/* 30 */     int k = structureWorldAccess.getTopY(Heightmap.Type.OCEAN_FLOOR, blockPos.getX() + i, blockPos.getZ() + j);
/* 31 */     BlockPos blockPos2 = new BlockPos(blockPos.getX() + i, k, blockPos.getZ() + j);
/* 32 */     if (structureWorldAccess.getBlockState(blockPos2).isOf(Blocks.WATER)) {
/* 33 */       boolean bl2 = (random.nextDouble() < probabilityConfig.probability);
/* 34 */       BlockState blockState = bl2 ? Blocks.TALL_SEAGRASS.getDefaultState() : Blocks.SEAGRASS.getDefaultState();
/* 35 */       if (blockState.canPlaceAt((WorldView)structureWorldAccess, blockPos2)) {
/* 36 */         if (bl2) {
/* 37 */           BlockState blockState2 = (BlockState)blockState.with((Property)TallSeagrassBlock.HALF, (Comparable)DoubleBlockHalf.UPPER);
/* 38 */           BlockPos blockPos3 = blockPos2.up();
/* 39 */           if (structureWorldAccess.getBlockState(blockPos3).isOf(Blocks.WATER)) {
/* 40 */             structureWorldAccess.setBlockState(blockPos2, blockState, 2);
/* 41 */             structureWorldAccess.setBlockState(blockPos3, blockState2, 2);
/*    */           } 
/*    */         } else {
/* 44 */           structureWorldAccess.setBlockState(blockPos2, blockState, 2);
/*    */         } 
/*    */         
/* 47 */         bl = true;
/*    */       } 
/*    */     } 
/*    */     
/* 51 */     return bl;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\SeagrassFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */