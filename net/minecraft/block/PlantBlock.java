/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.entity.ai.pathing.NavigationType;
/*    */ import net.minecraft.registry.tag.BlockTags;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.tick.ScheduledTickView;
/*    */ 
/*    */ public abstract class PlantBlock extends Block {
/*    */   protected PlantBlock(AbstractBlock.Settings settings) {
/* 15 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected abstract MapCodec<? extends PlantBlock> getCodec();
/*    */   
/*    */   protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
/* 22 */     return (floor.isIn(BlockTags.DIRT) || floor.isOf(Blocks.FARMLAND));
/*    */   }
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
/*    */   protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/* 36 */     if (!state.canPlaceAt(world, pos))
/* 37 */       return Blocks.AIR.getDefaultState(); 
/* 38 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/* 43 */     BlockPos blockPos = pos.down();
/* 44 */     return canPlantOnTop(world.getBlockState(blockPos), (BlockView)world, blockPos);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean isTransparent(BlockState state) {
/* 49 */     return state.getFluidState().isEmpty();
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 54 */     return (type == NavigationType.AIR && !this.collidable) ? true : super.canPathfindThrough(state, type);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\PlantBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */