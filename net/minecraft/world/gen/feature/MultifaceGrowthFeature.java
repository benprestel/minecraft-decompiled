/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.List;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.Vec3i;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public class MultifaceGrowthFeature extends Feature<MultifaceGrowthFeatureConfig> {
/*    */   public MultifaceGrowthFeature(Codec<MultifaceGrowthFeatureConfig> codec) {
/* 16 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<MultifaceGrowthFeatureConfig> context) {
/* 21 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 22 */     BlockPos blockPos = context.getOrigin();
/* 23 */     Random random = context.getRandom();
/* 24 */     MultifaceGrowthFeatureConfig multifaceGrowthFeatureConfig = (MultifaceGrowthFeatureConfig)context.getConfig();
/* 25 */     if (!isAirOrWater(structureWorldAccess.getBlockState(blockPos))) {
/* 26 */       return false;
/*    */     }
/* 28 */     List<Direction> list = multifaceGrowthFeatureConfig.shuffleDirections(random);
/* 29 */     if (generate(structureWorldAccess, blockPos, structureWorldAccess.getBlockState(blockPos), multifaceGrowthFeatureConfig, random, list)) {
/* 30 */       return true;
/*    */     }
/* 32 */     BlockPos.Mutable mutable = blockPos.mutableCopy();
/*    */     
/* 34 */     for (Direction direction : list) {
/* 35 */       mutable.set((Vec3i)blockPos);
/* 36 */       List<Direction> list2 = multifaceGrowthFeatureConfig.shuffleDirections(random, direction.getOpposite());
/*    */       
/* 38 */       for (int i = 0; i < multifaceGrowthFeatureConfig.searchRange; i++) {
/* 39 */         mutable.set((Vec3i)blockPos, direction);
/* 40 */         BlockState blockState = structureWorldAccess.getBlockState((BlockPos)mutable);
/* 41 */         if (!isAirOrWater(blockState) && !blockState.isOf((Block)multifaceGrowthFeatureConfig.block)) {
/*    */           break;
/*    */         }
/*    */         
/* 45 */         if (generate(structureWorldAccess, (BlockPos)mutable, blockState, multifaceGrowthFeatureConfig, random, list2)) {
/* 46 */           return true;
/*    */         }
/*    */       } 
/*    */     } 
/*    */     
/* 51 */     return false;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static boolean generate(StructureWorldAccess world, BlockPos pos, BlockState state, MultifaceGrowthFeatureConfig config, Random random, List<Direction> directions) {
/* 59 */     BlockPos.Mutable mutable = pos.mutableCopy();
/*    */     
/* 61 */     for (Direction direction : directions) {
/* 62 */       BlockState blockState = world.getBlockState((BlockPos)mutable.set((Vec3i)pos, direction));
/* 63 */       if (blockState.isIn(config.canPlaceOn)) {
/* 64 */         BlockState blockState2 = config.block.withDirection(state, (BlockView)world, pos, direction);
/* 65 */         if (blockState2 == null) {
/* 66 */           return false;
/*    */         }
/*    */         
/* 69 */         world.setBlockState(pos, blockState2, 3);
/* 70 */         world.getChunk(pos).markBlockForPostProcessing(pos);
/* 71 */         if (random.nextFloat() < config.spreadChance) {
/* 72 */           config.block.getGrower().grow(blockState2, (WorldAccess)world, pos, direction, random, true);
/*    */         }
/*    */         
/* 75 */         return true;
/*    */       } 
/*    */     } 
/*    */     
/* 79 */     return false;
/*    */   }
/*    */   
/*    */   private static boolean isAirOrWater(BlockState state) {
/* 83 */     return (state.isAir() || state.isOf(Blocks.WATER));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\MultifaceGrowthFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */