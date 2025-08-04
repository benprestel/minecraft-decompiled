/*    */ package net.minecraft.block;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.ai.pathing.NavigationType;
/*    */ import net.minecraft.item.ItemPlacementContext;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.tick.ScheduledTickView;
/*    */ 
/*    */ public class DirtPathBlock extends Block {
/*    */   public static final MapCodec<DirtPathBlock> CODEC = createCodec(DirtPathBlock::new);
/*    */   
/*    */   public MapCodec<DirtPathBlock> getCodec() {
/* 21 */     return CODEC;
/*    */   }
/*    */   private static final VoxelShape SHAPE = Block.createColumnShape(16.0D, 0.0D, 15.0D);
/*    */   public DirtPathBlock(AbstractBlock.Settings settings) {
/* 25 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean hasSidedTransparency(BlockState state) {
/* 30 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 35 */     if (!getDefaultState().canPlaceAt((WorldView)ctx.getWorld(), ctx.getBlockPos()))
/* 36 */       return Block.pushEntitiesUpBeforeBlockChange(getDefaultState(), Blocks.DIRT.getDefaultState(), (WorldAccess)ctx.getWorld(), ctx.getBlockPos()); 
/* 37 */     return super.getPlacementState(ctx);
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
/* 51 */     if (direction == Direction.UP && !state.canPlaceAt(world, pos)) {
/* 52 */       tickView.scheduleBlockTick(pos, this, 1);
/*    */     }
/*    */     
/* 55 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 60 */     FarmlandBlock.setToDirt(null, state, (World)world, pos);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/* 65 */     BlockState blockState = world.getBlockState(pos.up());
/* 66 */     return (!blockState.isSolid() || blockState.getBlock() instanceof FenceGateBlock);
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 71 */     return SHAPE;
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 76 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\DirtPathBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */