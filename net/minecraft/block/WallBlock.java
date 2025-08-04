/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.Map;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.enums.WallShape;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.function.BooleanBiFunction;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class WallBlock
/*     */   extends Block
/*     */   implements Waterloggable
/*     */ {
/*     */   public static final MapCodec<WallBlock> CODEC = createCodec(WallBlock::new);
/*     */   public static final BooleanProperty UP = Properties.UP;
/*     */   public static final EnumProperty<WallShape> EAST_WALL_SHAPE = Properties.EAST_WALL_SHAPE;
/*     */   public static final EnumProperty<WallShape> NORTH_WALL_SHAPE = Properties.NORTH_WALL_SHAPE;
/*     */   public static final EnumProperty<WallShape> SOUTH_WALL_SHAPE = Properties.SOUTH_WALL_SHAPE;
/*     */   public static final EnumProperty<WallShape> WEST_WALL_SHAPE = Properties.WEST_WALL_SHAPE;
/*     */   public static final Map<Direction, EnumProperty<WallShape>> WALL_SHAPE_PROPERTIES_BY_DIRECTION = (Map<Direction, EnumProperty<WallShape>>)ImmutableMap.copyOf(Maps.newEnumMap(Map.of(Direction.NORTH, NORTH_WALL_SHAPE, Direction.EAST, EAST_WALL_SHAPE, Direction.SOUTH, SOUTH_WALL_SHAPE, Direction.WEST, WEST_WALL_SHAPE)));
/*     */   public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED;
/*     */   private final Function<BlockState, VoxelShape> outlineShapeFunction;
/*     */   private final Function<BlockState, VoxelShape> collisionShapeFunction;
/*     */   private static final VoxelShape POST_SHAPE_FOR_TALL_TEST = Block.createColumnShape(2.0D, 0.0D, 16.0D);
/*     */   private static final Map<Direction, VoxelShape> WALL_SHAPES_FOR_TALL_TEST_BY_DIRECTION = VoxelShapes.createHorizontalFacingShapeMap(Block.createCuboidZShape(2.0D, 16.0D, 0.0D, 9.0D));
/*     */   
/*     */   public MapCodec<WallBlock> getCodec() {
/*  54 */     return CODEC;
/*     */   }
/*     */   
/*     */   public WallBlock(AbstractBlock.Settings settings) {
/*  58 */     super(settings);
/*  59 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)UP, Boolean.valueOf(true))).with((Property)NORTH_WALL_SHAPE, (Comparable)WallShape.NONE)).with((Property)EAST_WALL_SHAPE, (Comparable)WallShape.NONE)).with((Property)SOUTH_WALL_SHAPE, (Comparable)WallShape.NONE)).with((Property)WEST_WALL_SHAPE, (Comparable)WallShape.NONE)).with((Property)WATERLOGGED, Boolean.valueOf(false)));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  69 */     this.outlineShapeFunction = createShapeFunction(16.0F, 14.0F);
/*  70 */     this.collisionShapeFunction = createShapeFunction(24.0F, 24.0F);
/*     */   }
/*     */   
/*     */   private Function<BlockState, VoxelShape> createShapeFunction(float tallHeight, float lowHeight) {
/*  74 */     VoxelShape voxelShape = Block.createColumnShape(8.0D, 0.0D, tallHeight);
/*  75 */     int i = 6;
/*  76 */     Map<Direction, VoxelShape> map = VoxelShapes.createHorizontalFacingShapeMap(Block.createCuboidZShape(6.0D, 0.0D, lowHeight, 0.0D, 11.0D));
/*  77 */     Map<Direction, VoxelShape> map2 = VoxelShapes.createHorizontalFacingShapeMap(Block.createCuboidZShape(6.0D, 0.0D, tallHeight, 0.0D, 11.0D));
/*  78 */     return createShapeFunction(state -> { VoxelShape voxelShape2 = ((Boolean)state.get((Property)UP)).booleanValue() ? voxelShape : VoxelShapes.empty(); for (Map.Entry<Direction, EnumProperty<WallShape>> entry : WALL_SHAPE_PROPERTIES_BY_DIRECTION.entrySet()) { switch (null.field_55821[((WallShape)state.get((Property)entry.getValue())).ordinal()]) { default: throw new MatchException(null, null);case 1: case 2: case 3: break; }  voxelShape2 = VoxelShapes.union(voxelShape2, (VoxelShape)map2.get(entry.getKey())); }  return voxelShape2; }(Property<?>[])new Property[] { (Property)WATERLOGGED });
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
/*     */ 
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  95 */     return this.outlineShapeFunction.apply(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 100 */     return this.collisionShapeFunction.apply(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 105 */     return false;
/*     */   }
/*     */   
/*     */   private boolean shouldConnectTo(BlockState state, boolean faceFullSquare, Direction side) {
/* 109 */     Block block = state.getBlock();
/* 110 */     boolean bl = (block instanceof FenceGateBlock && FenceGateBlock.canWallConnect(state, side));
/* 111 */     return (state.isIn(BlockTags.WALLS) || (!cannotConnect(state) && faceFullSquare) || block instanceof PaneBlock || bl);
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 116 */     World world = ctx.getWorld();
/* 117 */     BlockPos blockPos = ctx.getBlockPos();
/* 118 */     FluidState fluidState = ctx.getWorld().getFluidState(ctx.getBlockPos());
/* 119 */     BlockPos blockPos2 = blockPos.north();
/* 120 */     BlockPos blockPos3 = blockPos.east();
/* 121 */     BlockPos blockPos4 = blockPos.south();
/* 122 */     BlockPos blockPos5 = blockPos.west();
/* 123 */     BlockPos blockPos6 = blockPos.up();
/* 124 */     BlockState blockState = world.getBlockState(blockPos2);
/* 125 */     BlockState blockState2 = world.getBlockState(blockPos3);
/* 126 */     BlockState blockState3 = world.getBlockState(blockPos4);
/* 127 */     BlockState blockState4 = world.getBlockState(blockPos5);
/* 128 */     BlockState blockState5 = world.getBlockState(blockPos6);
/* 129 */     boolean bl = shouldConnectTo(blockState, blockState.isSideSolidFullSquare((BlockView)world, blockPos2, Direction.SOUTH), Direction.SOUTH);
/* 130 */     boolean bl2 = shouldConnectTo(blockState2, blockState2.isSideSolidFullSquare((BlockView)world, blockPos3, Direction.WEST), Direction.WEST);
/* 131 */     boolean bl3 = shouldConnectTo(blockState3, blockState3.isSideSolidFullSquare((BlockView)world, blockPos4, Direction.NORTH), Direction.NORTH);
/* 132 */     boolean bl4 = shouldConnectTo(blockState4, blockState4.isSideSolidFullSquare((BlockView)world, blockPos5, Direction.EAST), Direction.EAST);
/* 133 */     BlockState blockState6 = (BlockState)getDefaultState().with((Property)WATERLOGGED, Boolean.valueOf((fluidState.getFluid() == Fluids.WATER)));
/* 134 */     return getStateWith((WorldView)world, blockState6, blockPos6, blockState5, bl, bl2, bl3, bl4);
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
/* 148 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/* 149 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*     */     }
/*     */     
/* 152 */     if (direction == Direction.DOWN) {
/* 153 */       return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */     }
/* 155 */     if (direction == Direction.UP)
/* 156 */       return getStateAt(world, state, neighborPos, neighborState); 
/* 157 */     return getStateWithNeighbor(world, pos, state, neighborPos, neighborState, direction);
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean isConnected(BlockState state, Property<WallShape> property) {
/* 162 */     return (state.get(property) != WallShape.NONE);
/*     */   }
/*     */   
/*     */   private static boolean shouldUseTallShape(VoxelShape aboveShape, VoxelShape tallShape) {
/* 166 */     return !VoxelShapes.matchesAnywhere(tallShape, aboveShape, BooleanBiFunction.ONLY_FIRST);
/*     */   }
/*     */   
/*     */   private BlockState getStateAt(WorldView world, BlockState state, BlockPos pos, BlockState aboveState) {
/* 170 */     boolean bl = isConnected(state, (Property<WallShape>)NORTH_WALL_SHAPE);
/* 171 */     boolean bl2 = isConnected(state, (Property<WallShape>)EAST_WALL_SHAPE);
/* 172 */     boolean bl3 = isConnected(state, (Property<WallShape>)SOUTH_WALL_SHAPE);
/* 173 */     boolean bl4 = isConnected(state, (Property<WallShape>)WEST_WALL_SHAPE);
/* 174 */     return getStateWith(world, state, pos, aboveState, bl, bl2, bl3, bl4);
/*     */   }
/*     */   
/*     */   private BlockState getStateWithNeighbor(WorldView world, BlockPos pos, BlockState state, BlockPos neighborPos, BlockState neighborState, Direction direction) {
/* 178 */     Direction direction2 = direction.getOpposite();
/* 179 */     boolean bl = (direction == Direction.NORTH) ? shouldConnectTo(neighborState, neighborState.isSideSolidFullSquare((BlockView)world, neighborPos, direction2), direction2) : isConnected(state, (Property<WallShape>)NORTH_WALL_SHAPE);
/*     */ 
/*     */     
/* 182 */     boolean bl2 = (direction == Direction.EAST) ? shouldConnectTo(neighborState, neighborState.isSideSolidFullSquare((BlockView)world, neighborPos, direction2), direction2) : isConnected(state, (Property<WallShape>)EAST_WALL_SHAPE);
/*     */ 
/*     */     
/* 185 */     boolean bl3 = (direction == Direction.SOUTH) ? shouldConnectTo(neighborState, neighborState.isSideSolidFullSquare((BlockView)world, neighborPos, direction2), direction2) : isConnected(state, (Property<WallShape>)SOUTH_WALL_SHAPE);
/*     */ 
/*     */     
/* 188 */     boolean bl4 = (direction == Direction.WEST) ? shouldConnectTo(neighborState, neighborState.isSideSolidFullSquare((BlockView)world, neighborPos, direction2), direction2) : isConnected(state, (Property<WallShape>)WEST_WALL_SHAPE);
/*     */ 
/*     */     
/* 191 */     BlockPos blockPos = pos.up();
/* 192 */     BlockState blockState = world.getBlockState(blockPos);
/* 193 */     return getStateWith(world, state, blockPos, blockState, bl, bl2, bl3, bl4);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private BlockState getStateWith(WorldView world, BlockState state, BlockPos pos, BlockState aboveState, boolean north, boolean east, boolean south, boolean west) {
/* 199 */     VoxelShape voxelShape = aboveState.getCollisionShape((BlockView)world, pos).getFace(Direction.DOWN);
/* 200 */     BlockState blockState = getStateWith(state, north, east, south, west, voxelShape);
/* 201 */     return (BlockState)blockState.with((Property)UP, Boolean.valueOf(shouldHavePost(blockState, aboveState, voxelShape)));
/*     */   }
/*     */   
/*     */   private boolean shouldHavePost(BlockState state, BlockState aboveState, VoxelShape aboveShape) {
/* 205 */     boolean bl = (aboveState.getBlock() instanceof WallBlock && ((Boolean)aboveState.get((Property)UP)).booleanValue());
/* 206 */     if (bl) {
/* 207 */       return true;
/*     */     }
/* 209 */     WallShape wallShape = (WallShape)state.get((Property)NORTH_WALL_SHAPE);
/* 210 */     WallShape wallShape2 = (WallShape)state.get((Property)SOUTH_WALL_SHAPE);
/* 211 */     WallShape wallShape3 = (WallShape)state.get((Property)EAST_WALL_SHAPE);
/* 212 */     WallShape wallShape4 = (WallShape)state.get((Property)WEST_WALL_SHAPE);
/* 213 */     boolean bl2 = (wallShape2 == WallShape.NONE);
/* 214 */     boolean bl3 = (wallShape4 == WallShape.NONE);
/* 215 */     boolean bl4 = (wallShape3 == WallShape.NONE);
/* 216 */     boolean bl5 = (wallShape == WallShape.NONE);
/* 217 */     boolean bl6 = ((bl5 && bl2 && bl3 && bl4) || bl5 != bl2 || bl3 != bl4);
/* 218 */     if (bl6) {
/* 219 */       return true;
/*     */     }
/* 221 */     boolean bl7 = ((wallShape == WallShape.TALL && wallShape2 == WallShape.TALL) || (wallShape3 == WallShape.TALL && wallShape4 == WallShape.TALL));
/* 222 */     return bl7 ? false : ((aboveState.isIn(BlockTags.WALL_POST_OVERRIDE) || shouldUseTallShape(aboveShape, POST_SHAPE_FOR_TALL_TEST)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private BlockState getStateWith(BlockState state, boolean north, boolean east, boolean south, boolean west, VoxelShape aboveShape) {
/* 228 */     return (BlockState)((BlockState)((BlockState)((BlockState)state.with((Property)NORTH_WALL_SHAPE, (Comparable)getWallShape(north, aboveShape, WALL_SHAPES_FOR_TALL_TEST_BY_DIRECTION.get(Direction.NORTH))))
/* 229 */       .with((Property)EAST_WALL_SHAPE, (Comparable)getWallShape(east, aboveShape, WALL_SHAPES_FOR_TALL_TEST_BY_DIRECTION.get(Direction.EAST))))
/* 230 */       .with((Property)SOUTH_WALL_SHAPE, (Comparable)getWallShape(south, aboveShape, WALL_SHAPES_FOR_TALL_TEST_BY_DIRECTION.get(Direction.SOUTH))))
/* 231 */       .with((Property)WEST_WALL_SHAPE, (Comparable)getWallShape(west, aboveShape, WALL_SHAPES_FOR_TALL_TEST_BY_DIRECTION.get(Direction.WEST)));
/*     */   }
/*     */   
/*     */   private WallShape getWallShape(boolean connected, VoxelShape aboveShape, VoxelShape tallShape) {
/* 235 */     if (connected) {
/* 236 */       return shouldUseTallShape(aboveShape, tallShape) ? WallShape.TALL : WallShape.LOW;
/*     */     }
/* 238 */     return WallShape.NONE;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected FluidState getFluidState(BlockState state) {
/* 244 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isTransparent(BlockState state) {
/* 249 */     return !((Boolean)state.get((Property)WATERLOGGED)).booleanValue();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 254 */     builder.add(new Property[] { (Property)UP, (Property)NORTH_WALL_SHAPE, (Property)EAST_WALL_SHAPE, (Property)WEST_WALL_SHAPE, (Property)SOUTH_WALL_SHAPE, (Property)WATERLOGGED });
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 259 */     switch (null.field_22168[rotation.ordinal()]) {
/*     */       case 1:
/* 261 */         return (BlockState)((BlockState)((BlockState)((BlockState)state.with((Property)NORTH_WALL_SHAPE, state.get((Property)SOUTH_WALL_SHAPE))).with((Property)EAST_WALL_SHAPE, state.get((Property)WEST_WALL_SHAPE))).with((Property)SOUTH_WALL_SHAPE, state.get((Property)NORTH_WALL_SHAPE))).with((Property)WEST_WALL_SHAPE, state.get((Property)EAST_WALL_SHAPE));
/*     */ 
/*     */ 
/*     */       
/*     */       case 2:
/* 266 */         return (BlockState)((BlockState)((BlockState)((BlockState)state.with((Property)NORTH_WALL_SHAPE, state.get((Property)EAST_WALL_SHAPE))).with((Property)EAST_WALL_SHAPE, state.get((Property)SOUTH_WALL_SHAPE))).with((Property)SOUTH_WALL_SHAPE, state.get((Property)WEST_WALL_SHAPE))).with((Property)WEST_WALL_SHAPE, state.get((Property)NORTH_WALL_SHAPE));
/*     */ 
/*     */ 
/*     */       
/*     */       case 3:
/* 271 */         return (BlockState)((BlockState)((BlockState)((BlockState)state.with((Property)NORTH_WALL_SHAPE, state.get((Property)WEST_WALL_SHAPE))).with((Property)EAST_WALL_SHAPE, state.get((Property)NORTH_WALL_SHAPE))).with((Property)SOUTH_WALL_SHAPE, state.get((Property)EAST_WALL_SHAPE))).with((Property)WEST_WALL_SHAPE, state.get((Property)SOUTH_WALL_SHAPE));
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 276 */     return state;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 282 */     switch (null.field_22169[mirror.ordinal()]) {
/*     */       case 1:
/* 284 */         return (BlockState)((BlockState)state.with((Property)NORTH_WALL_SHAPE, state.get((Property)SOUTH_WALL_SHAPE))).with((Property)SOUTH_WALL_SHAPE, state.get((Property)NORTH_WALL_SHAPE));
/*     */       case 2:
/* 286 */         return (BlockState)((BlockState)state.with((Property)EAST_WALL_SHAPE, state.get((Property)WEST_WALL_SHAPE))).with((Property)WEST_WALL_SHAPE, state.get((Property)EAST_WALL_SHAPE));
/*     */     } 
/* 288 */     return super.mirror(state, mirror);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\WallBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */