/*    */ package net.minecraft.block;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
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
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.tick.ScheduledTickView;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class MangroveRootsBlock extends Block implements Waterloggable {
/*    */   public static final MapCodec<MangroveRootsBlock> CODEC = createCodec(MangroveRootsBlock::new);
/*    */   
/*    */   public MapCodec<MangroveRootsBlock> getCodec() {
/* 23 */     return CODEC;
/*    */   }
/*    */   public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED;
/*    */   public MangroveRootsBlock(AbstractBlock.Settings settings) {
/* 27 */     super(settings);
/* 28 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)WATERLOGGED, Boolean.valueOf(false)));
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean isSideInvisible(BlockState state, BlockState stateFrom, Direction direction) {
/* 33 */     return (stateFrom.isOf(Blocks.MANGROVE_ROOTS) && direction.getAxis() == Direction.Axis.Y);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 39 */     FluidState fluidState = ctx.getWorld().getFluidState(ctx.getBlockPos());
/* 40 */     boolean bl = (fluidState.getFluid() == Fluids.WATER);
/* 41 */     return (BlockState)super.getPlacementState(ctx).with((Property)WATERLOGGED, Boolean.valueOf(bl));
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
/* 55 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/* 56 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*    */     }
/*    */     
/* 59 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*    */   }
/*    */ 
/*    */   
/*    */   protected FluidState getFluidState(BlockState state) {
/* 64 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 69 */     builder.add(new Property[] { (Property)WATERLOGGED });
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\MangroveRootsBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */