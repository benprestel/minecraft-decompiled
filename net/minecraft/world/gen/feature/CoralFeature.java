/*    */ package net.minecraft.world.gen.feature;
/*    */ import com.mojang.serialization.Codec;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.block.DeadCoralWallFanBlock;
/*    */ import net.minecraft.block.SeaPickleBlock;
/*    */ import net.minecraft.registry.Registries;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ import net.minecraft.registry.tag.BlockTags;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.StructureWorldAccess;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import net.minecraft.world.gen.feature.util.FeatureContext;
/*    */ 
/*    */ public abstract class CoralFeature extends Feature<DefaultFeatureConfig> {
/*    */   public CoralFeature(Codec<DefaultFeatureConfig> codec) {
/* 22 */     super(codec);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
/* 27 */     Random random = context.getRandom();
/* 28 */     StructureWorldAccess structureWorldAccess = context.getWorld();
/* 29 */     BlockPos blockPos = context.getOrigin();
/* 30 */     Optional<Block> optional = Registries.BLOCK.getRandomEntry(BlockTags.CORAL_BLOCKS, random).map(RegistryEntry::value);
/* 31 */     return optional.isEmpty() ? false : generateCoral((WorldAccess)structureWorldAccess, random, blockPos, ((Block)optional.get()).getDefaultState());
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected boolean generateCoralPiece(WorldAccess world, Random random, BlockPos pos, BlockState state) {
/* 37 */     BlockPos blockPos = pos.up();
/* 38 */     BlockState blockState = world.getBlockState(pos);
/* 39 */     if ((!blockState.isOf(Blocks.WATER) && !blockState.isIn(BlockTags.CORALS)) || !world.getBlockState(blockPos).isOf(Blocks.WATER))
/*    */     {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 68 */       return false; }  world.setBlockState(pos, state, 3); if (random.nextFloat() < 0.25F) { Registries.BLOCK.getRandomEntry(BlockTags.CORALS, random).map(RegistryEntry::value).ifPresent(block -> worldAccess.setBlockState(blockPos, block.getDefaultState(), 2)); } else if (random.nextFloat() < 0.05F) { world.setBlockState(blockPos, (BlockState)Blocks.SEA_PICKLE.getDefaultState().with((Property)SeaPickleBlock.PICKLES, Integer.valueOf(random.nextInt(4) + 1)), 2); }  for (Direction direction : Direction.Type.HORIZONTAL) { if (random.nextFloat() < 0.2F) { BlockPos blockPos2 = pos.offset(direction); if (world.getBlockState(blockPos2).isOf(Blocks.WATER)) Registries.BLOCK.getRandomEntry(BlockTags.WALL_CORALS, random).map(RegistryEntry::value).ifPresent(block -> { BlockState blockState = block.getDefaultState(); if (blockState.contains((Property)DeadCoralWallFanBlock.FACING)) blockState = (BlockState)blockState.with((Property)DeadCoralWallFanBlock.FACING, (Comparable)direction);  worldAccess.setBlockState(blockPos, blockState, 2); });  }  }  return true;
/*    */   }
/*    */   
/*    */   protected abstract boolean generateCoral(WorldAccess paramWorldAccess, Random paramRandom, BlockPos paramBlockPos, BlockState paramBlockState);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\gen\feature\CoralFeature.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */