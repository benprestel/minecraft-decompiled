/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockLocating;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.HeightLimitView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ 
/*     */ public class BigDripleafStemBlock
/*     */   extends HorizontalFacingBlock implements Fertilizable, Waterloggable {
/*     */   public static final MapCodec<BigDripleafStemBlock> CODEC = createCodec(BigDripleafStemBlock::new);
/*     */   
/*     */   public MapCodec<BigDripleafStemBlock> getCodec() {
/*  35 */     return CODEC;
/*     */   }
/*     */   private static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED; private static final Map<Direction, VoxelShape> SHAPES_BY_DIRECTION = VoxelShapes.createHorizontalFacingShapeMap(Block.createColumnShape(6.0D, 0.0D, 16.0D).offset(0.0D, 0.0D, 0.25D).simplify());
/*     */   public BigDripleafStemBlock(AbstractBlock.Settings settings) {
/*  39 */     super(settings);
/*  40 */     setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)WATERLOGGED, Boolean.valueOf(false))).with((Property)FACING, (Comparable)Direction.NORTH));
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  45 */     return SHAPES_BY_DIRECTION.get(state.get((Property)FACING));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/*  50 */     builder.add(new Property[] { (Property)WATERLOGGED, (Property)FACING });
/*     */   }
/*     */ 
/*     */   
/*     */   protected FluidState getFluidState(BlockState state) {
/*  55 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/*  60 */     BlockPos blockPos = pos.down();
/*  61 */     BlockState blockState = world.getBlockState(blockPos);
/*  62 */     BlockState blockState2 = world.getBlockState(pos.up());
/*  63 */     return ((blockState.isOf(this) || blockState.isIn(BlockTags.BIG_DRIPLEAF_PLACEABLE)) && (blockState2.isOf(this) || blockState2.isOf(Blocks.BIG_DRIPLEAF)));
/*     */   }
/*     */   
/*     */   protected static boolean placeStemAt(WorldAccess world, BlockPos pos, FluidState fluidState, Direction direction) {
/*  67 */     BlockState blockState = (BlockState)((BlockState)Blocks.BIG_DRIPLEAF_STEM.getDefaultState().with((Property)WATERLOGGED, Boolean.valueOf(fluidState.isEqualAndStill((Fluid)Fluids.WATER)))).with((Property)FACING, (Comparable)direction);
/*  68 */     return world.setBlockState(pos, blockState, 3);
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
/*  82 */     if ((direction == Direction.DOWN || direction == Direction.UP) && !state.canPlaceAt(world, pos)) {
/*  83 */       tickView.scheduleBlockTick(pos, this, 1);
/*     */     }
/*     */     
/*  86 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/*  87 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*     */     }
/*     */     
/*  90 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  95 */     if (!state.canPlaceAt((WorldView)world, pos)) {
/*  96 */       world.breakBlock(pos, true);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
/* 102 */     Optional<BlockPos> optional = BlockLocating.findColumnEnd((BlockView)world, pos, state.getBlock(), Direction.UP, Blocks.BIG_DRIPLEAF);
/* 103 */     if (optional.isEmpty()) {
/* 104 */       return false;
/*     */     }
/* 106 */     BlockPos blockPos = ((BlockPos)optional.get()).up();
/* 107 */     BlockState blockState = world.getBlockState(blockPos);
/* 108 */     return BigDripleafBlock.canGrowInto((HeightLimitView)world, blockPos, blockState);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 114 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 119 */     Optional<BlockPos> optional = BlockLocating.findColumnEnd((BlockView)world, pos, state.getBlock(), Direction.UP, Blocks.BIG_DRIPLEAF);
/* 120 */     if (optional.isEmpty())
/* 121 */       return;  BlockPos blockPos = optional.get();
/* 122 */     BlockPos blockPos2 = blockPos.up();
/* 123 */     Direction direction = (Direction)state.get((Property)FACING);
/* 124 */     placeStemAt((WorldAccess)world, blockPos, world.getFluidState(blockPos), direction);
/* 125 */     BigDripleafBlock.placeDripleafAt((WorldAccess)world, blockPos2, world.getFluidState(blockPos2), direction);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) {
/* 131 */     return new ItemStack(Blocks.BIG_DRIPLEAF);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\BigDripleafStemBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */