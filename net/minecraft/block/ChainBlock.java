/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.Map;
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
/*    */ import net.minecraft.util.shape.VoxelShapes;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.tick.ScheduledTickView;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class ChainBlock extends PillarBlock implements Waterloggable {
/*    */   public static final MapCodec<ChainBlock> CODEC = createCodec(ChainBlock::new);
/*    */   
/*    */   public MapCodec<ChainBlock> getCodec() {
/* 29 */     return CODEC;
/*    */   }
/*    */   public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED; private static final Map<Direction.Axis, VoxelShape> SHAPES_BY_AXIS = VoxelShapes.createAxisShapeMap(Block.createCuboidShape(3.0D, 3.0D, 16.0D));
/*    */   public ChainBlock(AbstractBlock.Settings settings) {
/* 33 */     super(settings);
/* 34 */     setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)WATERLOGGED, Boolean.valueOf(false))).with((Property)AXIS, (Comparable)Direction.Axis.Y));
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 39 */     return SHAPES_BY_AXIS.get(state.get((Property)AXIS));
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 45 */     FluidState fluidState = ctx.getWorld().getFluidState(ctx.getBlockPos());
/* 46 */     boolean bl = (fluidState.getFluid() == Fluids.WATER);
/* 47 */     return (BlockState)super.getPlacementState(ctx).with((Property)WATERLOGGED, Boolean.valueOf(bl));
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
/* 61 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/* 62 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*    */     }
/*    */     
/* 65 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 70 */     builder.add(new Property[] { (Property)WATERLOGGED }).add(new Property[] { (Property)AXIS });
/*    */   }
/*    */ 
/*    */   
/*    */   protected FluidState getFluidState(BlockState state) {
/* 75 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 80 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\ChainBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */