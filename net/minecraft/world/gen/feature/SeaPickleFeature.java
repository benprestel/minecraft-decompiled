/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.serialization.Codec;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.block.SeaPickleBlock;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.Heightmap;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.gen.CountConfig;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class SeaPickleFeature extends Feature<CountConfig> {
/*    */   public SeaPickleFeature(Codec<CountConfig> codec) {
/* 17 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<CountConfig> context) {
/* 22 */     int i = 0;
/* 23 */     Random random = context.getRandom();
/* 24 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 25 */     BlockPos blockPos = context.getOrigin();
/* 26 */     int j = ((CountConfig)context.getConfig()).getCount().get(random);
/*    */     
/* 28 */     for (int k = 0; k < j; k++) {
/* 29 */       int l = random.nextInt(8) - random.nextInt(8);
/* 30 */       int m = random.nextInt(8) - random.nextInt(8);
/* 31 */       int n = structureWorldAccess.getTopY(Heightmap.Type.OCEAN_FLOOR, blockPos.getX() + l, blockPos.getZ() + m);
/* 32 */       BlockPos blockPos2 = new BlockPos(blockPos.getX() + l, n, blockPos.getZ() + m);
/* 33 */       BlockState blockState = (BlockState)Blocks.SEA_PICKLE.getDefaultState().with((Property)SeaPickleBlock.PICKLES, Integer.valueOf(random.nextInt(4) + 1));
/* 34 */       if (structureWorldAccess.getBlockState(blockPos2).isOf(Blocks.WATER) && blockState.canPlaceAt((WorldView)structureWorldAccess, blockPos2)) {
/* 35 */         structureWorldAccess.setBlockState(blockPos2, blockState, 2);
/* 36 */         i++;
/*    */       } 
/*    */     } 
/*    */     
/* 40 */     return (i > 0);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\SeaPickleFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */