/*     */ package net.minecraft.block;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.Map;
/*     */ import net.minecraft.block.enums.BlockHalf;
/*     */ import net.minecraft.block.enums.StairShape;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.math.AxisRotation;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.DirectionTransformation;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ 
/*     */ public class StairsBlock extends Block implements Waterloggable {
/*     */   public static final MapCodec<StairsBlock> CODEC;
/*  31 */   public static final EnumProperty<Direction> FACING = HorizontalFacingBlock.FACING; public static final EnumProperty<BlockHalf> HALF = Properties.BLOCK_HALF; public static final EnumProperty<StairShape> SHAPE = Properties.STAIR_SHAPE; public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED; private static final VoxelShape OUTER_SHAPE = VoxelShapes.union(Block.createColumnShape(16.0D, 0.0D, 8.0D), Block.createCuboidShape(0.0D, 8.0D, 0.0D, 8.0D, 16.0D, 8.0D)); private static final VoxelShape STRAIGHT_SHAPE = VoxelShapes.union(OUTER_SHAPE, VoxelShapes.transform(OUTER_SHAPE, DirectionTransformation.fromRotations(AxisRotation.R0, AxisRotation.R90))); private static final VoxelShape INNER_SHAPE = VoxelShapes.union(STRAIGHT_SHAPE, VoxelShapes.transform(STRAIGHT_SHAPE, DirectionTransformation.fromRotations(AxisRotation.R0, AxisRotation.R90))); private static final Map<Direction, VoxelShape> OUTER_BOTTOM_SHAPES = VoxelShapes.createHorizontalFacingShapeMap(OUTER_SHAPE); private static final Map<Direction, VoxelShape> STRAIGHT_BOTTOM_SHAPES = VoxelShapes.createHorizontalFacingShapeMap(STRAIGHT_SHAPE); private static final Map<Direction, VoxelShape> INNER_BOTTOM_SHAPES = VoxelShapes.createHorizontalFacingShapeMap(INNER_SHAPE); private static final Map<Direction, VoxelShape> OUTER_TOP_SHAPES = VoxelShapes.createHorizontalFacingShapeMap(VoxelShapes.transform(OUTER_SHAPE, DirectionTransformation.INVERT_Y)); private static final Map<Direction, VoxelShape> STRAIGHT_TOP_SHAPES = VoxelShapes.createHorizontalFacingShapeMap(VoxelShapes.transform(STRAIGHT_SHAPE, DirectionTransformation.INVERT_Y)); private static final Map<Direction, VoxelShape> INNER_TOP_SHAPES = VoxelShapes.createHorizontalFacingShapeMap(VoxelShapes.transform(INNER_SHAPE, DirectionTransformation.INVERT_Y)); private final Block baseBlock; protected final BlockState baseBlockState; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)BlockState.CODEC.fieldOf("base_state").forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, StairsBlock::new)); }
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MapCodec<? extends StairsBlock> getCodec() {
/*  64 */     return CODEC;
/*     */   }
/*     */   
/*     */   public StairsBlock(BlockState baseBlockState, AbstractBlock.Settings settings) {
/*  68 */     super(settings);
/*  69 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH)).with((Property)HALF, (Comparable)BlockHalf.BOTTOM)).with((Property)SHAPE, (Comparable)StairShape.STRAIGHT)).with((Property)WATERLOGGED, Boolean.valueOf(false)));
/*     */ 
/*     */     
/*  72 */     this.baseBlock = baseBlockState.getBlock();
/*  73 */     this.baseBlockState = baseBlockState;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasSidedTransparency(BlockState state) {
/*  78 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  83 */     boolean bl = (state.get((Property)HALF) == BlockHalf.BOTTOM);
/*  84 */     Direction direction = (Direction)state.get((Property)FACING);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  92 */     switch (null.field_11581[((StairShape)state.get((Property)SHAPE)).ordinal()]) { default: throw new MatchException(null, null);case 1: if (bl);case 3: case 4: if (bl);case 2: case 5: if (bl); break; }  switch (null.field_11581[((StairShape)state.get((Property)SHAPE)).ordinal()]) { default: throw new MatchException(null, null);case 1: case 2: case 3: case 4: case 5: break; }  return OUTER_TOP_SHAPES.get(
/*     */ 
/*     */         
/*  95 */         direction.rotateYClockwise());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public float getBlastResistance() {
/* 101 */     return this.baseBlock.getBlastResistance();
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 106 */     Direction direction = ctx.getSide();
/* 107 */     BlockPos blockPos = ctx.getBlockPos();
/* 108 */     FluidState fluidState = ctx.getWorld().getFluidState(blockPos);
/*     */ 
/*     */ 
/*     */     
/* 112 */     BlockState blockState = (BlockState)((BlockState)((BlockState)getDefaultState().with((Property)FACING, (Comparable)ctx.getHorizontalPlayerFacing())).with((Property)HALF, (direction == Direction.DOWN || (direction != Direction.UP && (ctx.getHitPos()).y - blockPos.getY() > 0.5D)) ? (Comparable)BlockHalf.TOP : (Comparable)BlockHalf.BOTTOM)).with((Property)WATERLOGGED, Boolean.valueOf((fluidState.getFluid() == Fluids.WATER)));
/* 113 */     return (BlockState)blockState.with((Property)SHAPE, (Comparable)getStairShape(blockState, (BlockView)ctx.getWorld(), blockPos));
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
/* 127 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/* 128 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*     */     }
/*     */     
/* 131 */     if (direction.getAxis().isHorizontal())
/* 132 */       return (BlockState)state.with((Property)SHAPE, (Comparable)getStairShape(state, (BlockView)world, pos)); 
/* 133 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */   
/*     */   private static StairShape getStairShape(BlockState state, BlockView world, BlockPos pos) {
/* 137 */     Direction direction = (Direction)state.get((Property)FACING);
/* 138 */     BlockState blockState = world.getBlockState(pos.offset(direction));
/* 139 */     if (isStairs(blockState) && state.get((Property)HALF) == blockState.get((Property)HALF)) {
/* 140 */       Direction direction2 = (Direction)blockState.get((Property)FACING);
/* 141 */       if (direction2.getAxis() != ((Direction)state.get((Property)FACING)).getAxis() && isDifferentOrientation(state, world, pos, direction2.getOpposite())) {
/* 142 */         if (direction2 == direction.rotateYCounterclockwise()) {
/* 143 */           return StairShape.OUTER_LEFT;
/*     */         }
/*     */         
/* 146 */         return StairShape.OUTER_RIGHT;
/*     */       } 
/*     */     } 
/*     */     
/* 150 */     BlockState blockState2 = world.getBlockState(pos.offset(direction.getOpposite()));
/* 151 */     if (isStairs(blockState2) && state.get((Property)HALF) == blockState2.get((Property)HALF)) {
/* 152 */       Direction direction3 = (Direction)blockState2.get((Property)FACING);
/* 153 */       if (direction3.getAxis() != ((Direction)state.get((Property)FACING)).getAxis() && isDifferentOrientation(state, world, pos, direction3)) {
/* 154 */         if (direction3 == direction.rotateYCounterclockwise()) {
/* 155 */           return StairShape.INNER_LEFT;
/*     */         }
/*     */         
/* 158 */         return StairShape.INNER_RIGHT;
/*     */       } 
/*     */     } 
/*     */     
/* 162 */     return StairShape.STRAIGHT;
/*     */   }
/*     */   
/*     */   private static boolean isDifferentOrientation(BlockState state, BlockView world, BlockPos pos, Direction dir) {
/* 166 */     BlockState blockState = world.getBlockState(pos.offset(dir));
/* 167 */     return (!isStairs(blockState) || blockState.get((Property)FACING) != state.get((Property)FACING) || blockState.get((Property)HALF) != state.get((Property)HALF));
/*     */   }
/*     */   
/*     */   public static boolean isStairs(BlockState state) {
/* 171 */     return state.getBlock() instanceof StairsBlock;
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 176 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 181 */     Direction direction = (Direction)state.get((Property)FACING);
/* 182 */     StairShape stairShape = (StairShape)state.get((Property)SHAPE);
/* 183 */     switch (null.field_11580[mirror.ordinal()]) {
/*     */       case 1:
/* 185 */         if (direction.getAxis() == Direction.Axis.Z) {
/* 186 */           switch (null.field_11581[stairShape.ordinal()]) {
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             case 4:
/* 192 */               return (BlockState)state.rotate(BlockRotation.CLOCKWISE_180).with((Property)SHAPE, (Comparable)StairShape.INNER_RIGHT);case 3: return (BlockState)state.rotate(BlockRotation.CLOCKWISE_180).with((Property)SHAPE, (Comparable)StairShape.INNER_LEFT);
/*     */             case 2: return (BlockState)state.rotate(BlockRotation.CLOCKWISE_180).with((Property)SHAPE, (Comparable)StairShape.OUTER_RIGHT);
/* 194 */             case 5: return (BlockState)state.rotate(BlockRotation.CLOCKWISE_180).with((Property)SHAPE, (Comparable)StairShape.OUTER_LEFT);
/*     */           } 
/* 196 */           return state.rotate(BlockRotation.CLOCKWISE_180);
/*     */         } 
/*     */         break;
/*     */       
/*     */       case 2:
/* 201 */         if (direction.getAxis() == Direction.Axis.X)
/* 202 */           switch (null.field_11581[stairShape.ordinal()]) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             case 4:
/* 210 */               return (BlockState)state.rotate(BlockRotation.CLOCKWISE_180).with((Property)SHAPE, (Comparable)StairShape.INNER_LEFT);case 3: return (BlockState)state.rotate(BlockRotation.CLOCKWISE_180).with((Property)SHAPE, (Comparable)StairShape.INNER_RIGHT);
/*     */             case 2: return (BlockState)state.rotate(BlockRotation.CLOCKWISE_180).with((Property)SHAPE, (Comparable)StairShape.OUTER_RIGHT);
/* 212 */             case 5: return (BlockState)state.rotate(BlockRotation.CLOCKWISE_180).with((Property)SHAPE, (Comparable)StairShape.OUTER_LEFT);
/*     */             case 1:
/*     */               return state.rotate(BlockRotation.CLOCKWISE_180);
/*     */           }   break;
/*     */     } 
/* 217 */     return super.mirror(state, mirror);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 222 */     builder.add(new Property[] { (Property)FACING, (Property)HALF, (Property)SHAPE, (Property)WATERLOGGED });
/*     */   }
/*     */ 
/*     */   
/*     */   protected FluidState getFluidState(BlockState state) {
/* 227 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 232 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\StairsBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */