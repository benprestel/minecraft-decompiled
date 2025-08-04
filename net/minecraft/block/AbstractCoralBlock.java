/*    */ package net.minecraft.block;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.fluid.Fluid;
/*    */ import net.minecraft.fluid.FluidState;
/*    */ import net.minecraft.fluid.Fluids;
/*    */ import net.minecraft.item.ItemPlacementContext;
/*    */ import net.minecraft.registry.tag.FluidTags;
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
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public abstract class AbstractCoralBlock extends Block implements Waterloggable {
/*    */   public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED;
/*    */   
/*    */   protected AbstractCoralBlock(AbstractBlock.Settings settings) {
/* 25 */     super(settings);
/* 26 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)WATERLOGGED, Boolean.valueOf(true)));
/*    */   }
/*    */   private static final VoxelShape SHAPE = Block.createColumnShape(12.0D, 0.0D, 4.0D);
/*    */   
/*    */   protected abstract MapCodec<? extends AbstractCoralBlock> getCodec();
/*    */   
/*    */   protected void checkLivingConditions(BlockState state, BlockView world, ScheduledTickView tickView, Random random, BlockPos pos) {
/* 33 */     if (!isInWater(state, world, pos)) {
/* 34 */       tickView.scheduleBlockTick(pos, this, 60 + random.nextInt(40));
/*    */     }
/*    */   }
/*    */   
/*    */   protected static boolean isInWater(BlockState state, BlockView world, BlockPos pos) {
/* 39 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/* 40 */       return true;
/*    */     }
/* 42 */     for (Direction direction : Direction.values()) {
/* 43 */       if (world.getFluidState(pos.offset(direction)).isIn(FluidTags.WATER)) {
/* 44 */         return true;
/*    */       }
/*    */     } 
/*    */     
/* 48 */     return false;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 55 */     FluidState fluidState = ctx.getWorld().getFluidState(ctx.getBlockPos());
/* 56 */     return (BlockState)getDefaultState().with((Property)WATERLOGGED, Boolean.valueOf((fluidState.isIn(FluidTags.WATER) && fluidState.getLevel() == 8)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 61 */     return SHAPE;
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
/* 75 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/* 76 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*    */     }
/*    */     
/* 79 */     if (direction == Direction.DOWN && !canPlaceAt(state, world, pos))
/* 80 */       return Blocks.AIR.getDefaultState(); 
/* 81 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/* 86 */     BlockPos blockPos = pos.down();
/* 87 */     return world.getBlockState(blockPos).isSideSolidFullSquare((BlockView)world, blockPos, Direction.UP);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 92 */     builder.add(new Property[] { (Property)WATERLOGGED });
/*    */   }
/*    */ 
/*    */   
/*    */   protected FluidState getFluidState(BlockState state) {
/* 97 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\AbstractCoralBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */