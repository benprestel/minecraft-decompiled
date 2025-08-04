/*     */ package net.minecraft.block;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.Map;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class LadderBlock extends Block implements Waterloggable {
/*     */   public static final MapCodec<LadderBlock> CODEC = createCodec(LadderBlock::new);
/*     */   public static final EnumProperty<Direction> FACING = HorizontalFacingBlock.FACING;
/*     */   
/*     */   public MapCodec<LadderBlock> getCodec() {
/*  32 */     return CODEC;
/*     */   }
/*     */   public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED; public static final Map<Direction, VoxelShape> SHAPES_BY_DIRECTION = VoxelShapes.createHorizontalFacingShapeMap(Block.createCuboidZShape(16.0D, 13.0D, 16.0D));
/*     */   public LadderBlock(AbstractBlock.Settings settings) {
/*  36 */     super(settings);
/*  37 */     setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH)).with((Property)WATERLOGGED, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  42 */     return SHAPES_BY_DIRECTION.get(state.get((Property)FACING));
/*     */   }
/*     */   
/*     */   private boolean canPlaceOn(BlockView world, BlockPos pos, Direction side) {
/*  46 */     BlockState blockState = world.getBlockState(pos);
/*  47 */     return blockState.isSideSolidFullSquare(world, pos, side);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/*  52 */     Direction direction = (Direction)state.get((Property)FACING);
/*  53 */     return canPlaceOn((BlockView)world, pos.offset(direction.getOpposite()), direction);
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
/*  67 */     if (direction.getOpposite() == state.get((Property)FACING) && !state.canPlaceAt(world, pos)) {
/*  68 */       return Blocks.AIR.getDefaultState();
/*     */     }
/*  70 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/*  71 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*     */     }
/*     */     
/*  74 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  81 */     if (!ctx.canReplaceExisting()) {
/*  82 */       BlockState blockState1 = ctx.getWorld().getBlockState(ctx.getBlockPos().offset(ctx.getSide().getOpposite()));
/*  83 */       if (blockState1.isOf(this) && blockState1.get((Property)FACING) == ctx.getSide()) {
/*  84 */         return null;
/*     */       }
/*     */     } 
/*     */     
/*  88 */     BlockState blockState = getDefaultState();
/*  89 */     World world = ctx.getWorld();
/*  90 */     BlockPos blockPos = ctx.getBlockPos();
/*  91 */     FluidState fluidState = ctx.getWorld().getFluidState(ctx.getBlockPos());
/*     */     
/*  93 */     for (Direction direction : ctx.getPlacementDirections()) {
/*  94 */       if (direction.getAxis().isHorizontal()) {
/*  95 */         blockState = (BlockState)blockState.with((Property)FACING, (Comparable)direction.getOpposite());
/*  96 */         if (blockState.canPlaceAt((WorldView)world, blockPos)) {
/*  97 */           return (BlockState)blockState.with((Property)WATERLOGGED, Boolean.valueOf((fluidState.getFluid() == Fluids.WATER)));
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 102 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 107 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 112 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 117 */     builder.add(new Property[] { (Property)FACING, (Property)WATERLOGGED });
/*     */   }
/*     */ 
/*     */   
/*     */   protected FluidState getFluidState(BlockState state) {
/* 122 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\LadderBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */