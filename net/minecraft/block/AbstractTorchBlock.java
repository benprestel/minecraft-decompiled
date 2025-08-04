/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.tick.ScheduledTickView;
/*    */ 
/*    */ public abstract class AbstractTorchBlock extends Block {
/*    */   private static final VoxelShape SHAPE = Block.createColumnShape(4.0D, 0.0D, 10.0D);
/*    */   
/*    */   protected AbstractTorchBlock(AbstractBlock.Settings settings) {
/* 16 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected abstract MapCodec<? extends AbstractTorchBlock> getCodec();
/*    */ 
/*    */   
/*    */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 24 */     return SHAPE;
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
/* 38 */     if (direction == Direction.DOWN && !canPlaceAt(state, world, pos))
/* 39 */       return Blocks.AIR.getDefaultState(); 
/* 40 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/* 45 */     return sideCoversSmallSquare(world, pos.down(), Direction.UP);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\AbstractTorchBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */