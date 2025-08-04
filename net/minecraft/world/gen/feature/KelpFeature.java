/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.block.KelpBlock;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.Heightmap;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class KelpFeature extends Feature<DefaultFeatureConfig> {
/*    */   public KelpFeature(Codec<DefaultFeatureConfig> codec) {
/* 16 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
/* 21 */     int i = 0;
/* 22 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 23 */     BlockPos blockPos = context.getOrigin();
/* 24 */     Random random = context.getRandom();
/* 25 */     int j = structureWorldAccess.getTopY(Heightmap.Type.OCEAN_FLOOR, blockPos.getX(), blockPos.getZ());
/* 26 */     BlockPos blockPos2 = new BlockPos(blockPos.getX(), j, blockPos.getZ());
/* 27 */     if (structureWorldAccess.getBlockState(blockPos2).isOf(Blocks.WATER)) {
/* 28 */       BlockState blockState = Blocks.KELP.getDefaultState();
/* 29 */       BlockState blockState2 = Blocks.KELP_PLANT.getDefaultState();
/* 30 */       int k = 1 + random.nextInt(10);
/*    */       
/* 32 */       for (int l = 0; l <= k; l++) {
/* 33 */         if (structureWorldAccess.getBlockState(blockPos2).isOf(Blocks.WATER) && structureWorldAccess.getBlockState(blockPos2.up()).isOf(Blocks.WATER) && blockState2.canPlaceAt((WorldView)structureWorldAccess, blockPos2)) {
/*    */ 
/*    */           
/* 36 */           if (l == k) {
/* 37 */             structureWorldAccess.setBlockState(blockPos2, (BlockState)blockState.with((Property)KelpBlock.AGE, Integer.valueOf(random.nextInt(4) + 20)), 2);
/* 38 */             i++;
/*    */           } else {
/* 40 */             structureWorldAccess.setBlockState(blockPos2, blockState2, 2);
/*    */           } 
/* 42 */         } else if (l > 0) {
/* 43 */           BlockPos blockPos3 = blockPos2.down();
/* 44 */           if (blockState.canPlaceAt((WorldView)structureWorldAccess, blockPos3) && !structureWorldAccess.getBlockState(blockPos3.down()).isOf(Blocks.KELP)) {
/* 45 */             structureWorldAccess.setBlockState(blockPos3, (BlockState)blockState.with((Property)KelpBlock.AGE, Integer.valueOf(random.nextInt(4) + 20)), 2);
/* 46 */             i++;
/*    */           } 
/*    */           
/*    */           break;
/*    */         } 
/* 51 */         blockPos2 = blockPos2.up();
/*    */       } 
/*    */     } 
/*    */     
/* 55 */     return (i > 0);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\KelpFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */