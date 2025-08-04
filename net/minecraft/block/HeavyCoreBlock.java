/*    */ package net.minecraft.block;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.ai.pathing.NavigationType;
/*    */ import net.minecraft.fluid.Fluid;
/*    */ import net.minecraft.fluid.FluidState;
/*    */ import net.minecraft.fluid.Fluids;
/*    */ import net.minecraft.item.ItemPlacementContext;
/*    */ import net.minecraft.state.StateManager;
/*    */ import net.minecraft.state.property.BooleanProperty;
/*    */ import net.minecraft.state.property.Properties;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.tick.ScheduledTickView;
/*    */ 
/*    */ public class HeavyCoreBlock extends Block implements Waterloggable {
/*    */   public static final MapCodec<HeavyCoreBlock> CODEC = createCodec(HeavyCoreBlock::new);
/*    */   
/*    */   public HeavyCoreBlock(AbstractBlock.Settings settings) {
/* 25 */     super(settings);
/* 26 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)WATERLOGGED, Boolean.valueOf(false)));
/*    */   }
/*    */   public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED; private static final VoxelShape OUTLINE_SHAPE = Block.createColumnShape(8.0D, 0.0D, 8.0D);
/*    */   
/*    */   public MapCodec<HeavyCoreBlock> getCodec() {
/* 31 */     return CODEC;
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 36 */     builder.add(new Property[] { (Property)WATERLOGGED });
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
/* 50 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/* 51 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*    */     }
/*    */     
/* 54 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*    */   }
/*    */ 
/*    */   
/*    */   protected FluidState getFluidState(BlockState state) {
/* 59 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 64 */     FluidState fluidState = ctx.getWorld().getFluidState(ctx.getBlockPos());
/* 65 */     return (BlockState)getDefaultState().with((Property)WATERLOGGED, Boolean.valueOf(fluidState.isOf((Fluid)Fluids.WATER)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 70 */     return OUTLINE_SHAPE;
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 75 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\HeavyCoreBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */