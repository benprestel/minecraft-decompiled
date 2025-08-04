/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ 
/*     */ public class PaneBlock extends HorizontalConnectingBlock {
/*     */   public MapCodec<? extends PaneBlock> getCodec() {
/*  24 */     return CODEC;
/*     */   }
/*     */   public static final MapCodec<PaneBlock> CODEC = createCodec(PaneBlock::new);
/*     */   public PaneBlock(AbstractBlock.Settings settings) {
/*  28 */     super(2.0F, 16.0F, 2.0F, 16.0F, 16.0F, settings);
/*  29 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)NORTH, Boolean.valueOf(false))).with((Property)EAST, Boolean.valueOf(false))).with((Property)SOUTH, Boolean.valueOf(false))).with((Property)WEST, Boolean.valueOf(false))).with((Property)WATERLOGGED, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  34 */     World world = ctx.getWorld();
/*  35 */     BlockPos blockPos = ctx.getBlockPos();
/*  36 */     FluidState fluidState = ctx.getWorld().getFluidState(ctx.getBlockPos());
/*  37 */     BlockPos blockPos2 = blockPos.north();
/*  38 */     BlockPos blockPos3 = blockPos.south();
/*  39 */     BlockPos blockPos4 = blockPos.west();
/*  40 */     BlockPos blockPos5 = blockPos.east();
/*  41 */     BlockState blockState = world.getBlockState(blockPos2);
/*  42 */     BlockState blockState2 = world.getBlockState(blockPos3);
/*  43 */     BlockState blockState3 = world.getBlockState(blockPos4);
/*  44 */     BlockState blockState4 = world.getBlockState(blockPos5);
/*  45 */     return (BlockState)((BlockState)((BlockState)((BlockState)((BlockState)getDefaultState()
/*  46 */       .with((Property)NORTH, Boolean.valueOf(connectsTo(blockState, blockState.isSideSolidFullSquare((BlockView)world, blockPos2, Direction.SOUTH)))))
/*  47 */       .with((Property)SOUTH, Boolean.valueOf(connectsTo(blockState2, blockState2.isSideSolidFullSquare((BlockView)world, blockPos3, Direction.NORTH)))))
/*  48 */       .with((Property)WEST, Boolean.valueOf(connectsTo(blockState3, blockState3.isSideSolidFullSquare((BlockView)world, blockPos4, Direction.EAST)))))
/*  49 */       .with((Property)EAST, Boolean.valueOf(connectsTo(blockState4, blockState4.isSideSolidFullSquare((BlockView)world, blockPos5, Direction.WEST)))))
/*  50 */       .with((Property)WATERLOGGED, Boolean.valueOf((fluidState.getFluid() == Fluids.WATER)));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/*  64 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/*  65 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*     */     }
/*     */     
/*  68 */     if (direction.getAxis().isHorizontal()) {
/*  69 */       return (BlockState)state.with((Property)FACING_PROPERTIES.get(direction), Boolean.valueOf(connectsTo(neighborState, neighborState.isSideSolidFullSquare((BlockView)world, neighborPos, direction.getOpposite()))));
/*     */     }
/*     */ 
/*     */     
/*  73 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getCameraCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  78 */     return VoxelShapes.empty();
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isSideInvisible(BlockState state, BlockState stateFrom, Direction direction) {
/*  83 */     if (stateFrom.isOf(this)) {
/*  84 */       if (!direction.getAxis().isHorizontal()) {
/*  85 */         return true;
/*     */       }
/*     */       
/*  88 */       if (((Boolean)state.get((Property)FACING_PROPERTIES.get(direction))).booleanValue() && ((Boolean)stateFrom.get((Property)FACING_PROPERTIES.get(direction.getOpposite()))).booleanValue()) {
/*  89 */         return true;
/*     */       }
/*     */     } 
/*     */     
/*  93 */     return super.isSideInvisible(state, stateFrom, direction);
/*     */   }
/*     */   
/*     */   public final boolean connectsTo(BlockState state, boolean sideSolidFullSquare) {
/*  97 */     return ((!cannotConnect(state) && sideSolidFullSquare) || state.getBlock() instanceof PaneBlock || state.isIn(BlockTags.WALLS));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 102 */     builder.add(new Property[] { (Property)NORTH, (Property)EAST, (Property)WEST, (Property)SOUTH, (Property)WATERLOGGED });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\PaneBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */