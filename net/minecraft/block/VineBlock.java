/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.Map;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.GameRules;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class VineBlock
/*     */   extends Block
/*     */ {
/*  36 */   public static final MapCodec<VineBlock> CODEC = createCodec(VineBlock::new); public static final BooleanProperty UP = ConnectingBlock.UP; public static final BooleanProperty NORTH = ConnectingBlock.NORTH; public static final BooleanProperty EAST = ConnectingBlock.EAST; public static final BooleanProperty SOUTH = ConnectingBlock.SOUTH; public static final BooleanProperty WEST = ConnectingBlock.WEST; static { FACING_PROPERTIES = (Map<Direction, BooleanProperty>)ConnectingBlock.FACING_PROPERTIES.entrySet().stream().filter(entry -> (entry.getKey() != Direction.DOWN)).collect(Util.toMap()); }
/*     */   
/*     */   public static final Map<Direction, BooleanProperty> FACING_PROPERTIES;
/*     */   private final Function<BlockState, VoxelShape> shapeFunction;
/*     */   
/*     */   public MapCodec<VineBlock> getCodec() {
/*  42 */     return CODEC;
/*     */   }
/*     */   
/*     */   public VineBlock(AbstractBlock.Settings settings) {
/*  46 */     super(settings);
/*  47 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)UP, Boolean.valueOf(false))).with((Property)NORTH, Boolean.valueOf(false))).with((Property)EAST, Boolean.valueOf(false))).with((Property)SOUTH, Boolean.valueOf(false))).with((Property)WEST, Boolean.valueOf(false)));
/*  48 */     this.shapeFunction = createShapeFunction();
/*     */   }
/*     */   
/*     */   private Function<BlockState, VoxelShape> createShapeFunction() {
/*  52 */     Map<Direction, VoxelShape> map = VoxelShapes.createFacingShapeMap(Block.createCuboidZShape(16.0D, 0.0D, 1.0D));
/*  53 */     return createShapeFunction(state -> {
/*     */           VoxelShape voxelShape = VoxelShapes.empty();
/*     */           for (Map.Entry<Direction, BooleanProperty> entry : FACING_PROPERTIES.entrySet()) {
/*     */             if (((Boolean)state.get((Property)entry.getValue())).booleanValue()) {
/*     */               voxelShape = VoxelShapes.union(voxelShape, (VoxelShape)map.get(entry.getKey()));
/*     */             }
/*     */           } 
/*     */           return voxelShape.isEmpty() ? VoxelShapes.fullCube() : voxelShape;
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  68 */     return this.shapeFunction.apply(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isTransparent(BlockState state) {
/*  73 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/*  78 */     return hasAdjacentBlocks(getPlacementShape(state, (BlockView)world, pos));
/*     */   }
/*     */   
/*     */   private boolean hasAdjacentBlocks(BlockState state) {
/*  82 */     return (getAdjacentBlockCount(state) > 0);
/*     */   }
/*     */   
/*     */   private int getAdjacentBlockCount(BlockState state) {
/*  86 */     int i = 0;
/*     */     
/*  88 */     for (BooleanProperty booleanProperty : FACING_PROPERTIES.values()) {
/*  89 */       if (((Boolean)state.get((Property)booleanProperty)).booleanValue()) {
/*  90 */         i++;
/*     */       }
/*     */     } 
/*     */     
/*  94 */     return i;
/*     */   }
/*     */   
/*     */   private boolean shouldHaveSide(BlockView world, BlockPos pos, Direction side) {
/*  98 */     if (side == Direction.DOWN) {
/*  99 */       return false;
/*     */     }
/* 101 */     BlockPos blockPos = pos.offset(side);
/* 102 */     if (shouldConnectTo(world, blockPos, side))
/* 103 */       return true; 
/* 104 */     if (side.getAxis() != Direction.Axis.Y) {
/*     */ 
/*     */       
/* 107 */       BooleanProperty booleanProperty = FACING_PROPERTIES.get(side);
/* 108 */       BlockState blockState = world.getBlockState(pos.up());
/* 109 */       return (blockState.isOf(this) && ((Boolean)blockState.get((Property)booleanProperty)).booleanValue());
/*     */     } 
/*     */     return false;
/*     */   }
/*     */   
/*     */   public static boolean shouldConnectTo(BlockView world, BlockPos pos, Direction direction) {
/* 115 */     return MultifaceBlock.canGrowOn(world, direction, pos, world.getBlockState(pos));
/*     */   }
/*     */   
/*     */   private BlockState getPlacementShape(BlockState state, BlockView world, BlockPos pos) {
/* 119 */     BlockPos blockPos = pos.up();
/* 120 */     if (((Boolean)state.get((Property)UP)).booleanValue()) {
/* 121 */       state = (BlockState)state.with((Property)UP, Boolean.valueOf(shouldConnectTo(world, blockPos, Direction.DOWN)));
/*     */     }
/*     */     
/* 124 */     BlockState blockState = null;
/*     */     
/* 126 */     for (Direction direction : Direction.Type.HORIZONTAL) {
/* 127 */       BooleanProperty booleanProperty = getFacingProperty(direction);
/* 128 */       if (((Boolean)state.get((Property)booleanProperty)).booleanValue()) {
/* 129 */         boolean bl = shouldHaveSide(world, pos, direction);
/* 130 */         if (!bl) {
/* 131 */           if (blockState == null) {
/* 132 */             blockState = world.getBlockState(blockPos);
/*     */           }
/*     */           
/* 135 */           bl = (blockState.isOf(this) && ((Boolean)blockState.get((Property)booleanProperty)).booleanValue());
/*     */         } 
/*     */         
/* 138 */         state = (BlockState)state.with((Property)booleanProperty, Boolean.valueOf(bl));
/*     */       } 
/*     */     } 
/*     */     
/* 142 */     return state;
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
/* 156 */     if (direction == Direction.DOWN) {
/* 157 */       return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */     }
/* 159 */     BlockState blockState = getPlacementShape(state, (BlockView)world, pos);
/* 160 */     return !hasAdjacentBlocks(blockState) ? Blocks.AIR.getDefaultState() : blockState;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 166 */     if (!world.getGameRules().getBoolean(GameRules.DO_VINES_SPREAD))
/* 167 */       return;  if (random.nextInt(4) != 0)
/* 168 */       return;  Direction direction = Direction.random(random);
/* 169 */     BlockPos blockPos = pos.up();
/* 170 */     if (direction.getAxis().isHorizontal() && !((Boolean)state.get((Property)getFacingProperty(direction))).booleanValue()) {
/* 171 */       if (!canGrowAt((BlockView)world, pos))
/* 172 */         return;  BlockPos blockPos2 = pos.offset(direction);
/* 173 */       BlockState blockState = world.getBlockState(blockPos2);
/* 174 */       if (blockState.isAir()) {
/* 175 */         Direction direction2 = direction.rotateYClockwise();
/* 176 */         Direction direction3 = direction.rotateYCounterclockwise();
/* 177 */         boolean bl = ((Boolean)state.get((Property)getFacingProperty(direction2))).booleanValue();
/* 178 */         boolean bl2 = ((Boolean)state.get((Property)getFacingProperty(direction3))).booleanValue();
/* 179 */         BlockPos blockPos3 = blockPos2.offset(direction2);
/* 180 */         BlockPos blockPos4 = blockPos2.offset(direction3);
/* 181 */         if (bl && shouldConnectTo((BlockView)world, blockPos3, direction2)) {
/* 182 */           world.setBlockState(blockPos2, (BlockState)getDefaultState().with((Property)getFacingProperty(direction2), Boolean.valueOf(true)), 2);
/* 183 */         } else if (bl2 && shouldConnectTo((BlockView)world, blockPos4, direction3)) {
/* 184 */           world.setBlockState(blockPos2, (BlockState)getDefaultState().with((Property)getFacingProperty(direction3), Boolean.valueOf(true)), 2);
/*     */         } else {
/* 186 */           Direction direction4 = direction.getOpposite();
/* 187 */           if (bl && world.isAir(blockPos3) && shouldConnectTo((BlockView)world, pos.offset(direction2), direction4)) {
/* 188 */             world.setBlockState(blockPos3, (BlockState)getDefaultState().with((Property)getFacingProperty(direction4), Boolean.valueOf(true)), 2);
/* 189 */           } else if (bl2 && world.isAir(blockPos4) && shouldConnectTo((BlockView)world, pos.offset(direction3), direction4)) {
/* 190 */             world.setBlockState(blockPos4, (BlockState)getDefaultState().with((Property)getFacingProperty(direction4), Boolean.valueOf(true)), 2);
/* 191 */           } else if (random.nextFloat() < 0.05D && shouldConnectTo((BlockView)world, blockPos2.up(), Direction.UP)) {
/* 192 */             world.setBlockState(blockPos2, (BlockState)getDefaultState().with((Property)UP, Boolean.valueOf(true)), 2);
/*     */           } 
/*     */         } 
/* 195 */       } else if (shouldConnectTo((BlockView)world, blockPos2, direction)) {
/* 196 */         world.setBlockState(pos, (BlockState)state.with((Property)getFacingProperty(direction), Boolean.valueOf(true)), 2);
/*     */       } 
/*     */       return;
/*     */     } 
/* 200 */     if (direction == Direction.UP && pos.getY() < world.getTopYInclusive()) {
/* 201 */       if (shouldHaveSide((BlockView)world, pos, direction)) {
/* 202 */         world.setBlockState(pos, (BlockState)state.with((Property)UP, Boolean.valueOf(true)), 2);
/*     */         
/*     */         return;
/*     */       } 
/* 206 */       if (world.isAir(blockPos)) {
/* 207 */         if (!canGrowAt((BlockView)world, pos)) {
/*     */           return;
/*     */         }
/*     */         
/* 211 */         BlockState blockState2 = state;
/*     */         
/* 213 */         for (Direction direction2 : Direction.Type.HORIZONTAL) {
/* 214 */           if (random.nextBoolean() || !shouldConnectTo((BlockView)world, blockPos.offset(direction2), direction2)) {
/* 215 */             blockState2 = (BlockState)blockState2.with((Property)getFacingProperty(direction2), Boolean.valueOf(false));
/*     */           }
/*     */         } 
/*     */         
/* 219 */         if (hasHorizontalSide(blockState2)) {
/* 220 */           world.setBlockState(blockPos, blockState2, 2);
/*     */         }
/*     */         
/*     */         return;
/*     */       } 
/*     */     } 
/*     */     
/* 227 */     if (pos.getY() > world.getBottomY()) {
/* 228 */       BlockPos blockPos2 = pos.down();
/* 229 */       BlockState blockState = world.getBlockState(blockPos2);
/* 230 */       if (blockState.isAir() || blockState.isOf(this)) {
/* 231 */         BlockState blockState3 = blockState.isAir() ? getDefaultState() : blockState;
/* 232 */         BlockState blockState4 = getGrownState(state, blockState3, random);
/* 233 */         if (blockState3 != blockState4 && hasHorizontalSide(blockState4)) {
/* 234 */           world.setBlockState(blockPos2, blockState4, 2);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private BlockState getGrownState(BlockState above, BlockState state, Random random) {
/* 244 */     for (Direction direction : Direction.Type.HORIZONTAL) {
/* 245 */       if (random.nextBoolean()) {
/* 246 */         BooleanProperty booleanProperty = getFacingProperty(direction);
/* 247 */         if (((Boolean)above.get((Property)booleanProperty)).booleanValue()) {
/* 248 */           state = (BlockState)state.with((Property)booleanProperty, Boolean.valueOf(true));
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 253 */     return state;
/*     */   }
/*     */   
/*     */   private boolean hasHorizontalSide(BlockState state) {
/* 257 */     return (((Boolean)state.get((Property)NORTH)).booleanValue() || ((Boolean)state.get((Property)EAST)).booleanValue() || ((Boolean)state.get((Property)SOUTH)).booleanValue() || ((Boolean)state.get((Property)WEST)).booleanValue());
/*     */   }
/*     */   
/*     */   private boolean canGrowAt(BlockView world, BlockPos pos) {
/* 261 */     int i = 4;
/* 262 */     Iterable<BlockPos> iterable = BlockPos.iterate(pos.getX() - 4, pos.getY() - 1, pos.getZ() - 4, pos.getX() + 4, pos.getY() + 1, pos.getZ() + 4);
/* 263 */     int j = 5;
/*     */     
/* 265 */     for (BlockPos blockPos : iterable) {
/* 266 */       if (world.getBlockState(blockPos).isOf(this) && 
/* 267 */         --j <= 0) {
/* 268 */         return false;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 273 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canReplace(BlockState state, ItemPlacementContext context) {
/* 278 */     BlockState blockState = context.getWorld().getBlockState(context.getBlockPos());
/* 279 */     return blockState.isOf(this) ? ((getAdjacentBlockCount(blockState) < FACING_PROPERTIES.size())) : super.canReplace(state, context);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 285 */     BlockState blockState = ctx.getWorld().getBlockState(ctx.getBlockPos());
/* 286 */     boolean bl = blockState.isOf(this);
/* 287 */     BlockState blockState2 = bl ? blockState : getDefaultState();
/*     */     
/* 289 */     for (Direction direction : ctx.getPlacementDirections()) {
/* 290 */       if (direction != Direction.DOWN) {
/* 291 */         BooleanProperty booleanProperty = getFacingProperty(direction);
/* 292 */         boolean bl2 = (bl && ((Boolean)blockState.get((Property)booleanProperty)).booleanValue());
/* 293 */         if (!bl2 && shouldHaveSide((BlockView)ctx.getWorld(), ctx.getBlockPos(), direction)) {
/* 294 */           return (BlockState)blockState2.with((Property)booleanProperty, Boolean.valueOf(true));
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 299 */     return bl ? blockState2 : null;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 304 */     builder.add(new Property[] { (Property)UP, (Property)NORTH, (Property)EAST, (Property)SOUTH, (Property)WEST });
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 309 */     switch (null.field_11708[rotation.ordinal()]) {
/*     */       case 1:
/* 311 */         return (BlockState)((BlockState)((BlockState)((BlockState)state.with((Property)NORTH, state.get((Property)SOUTH))).with((Property)EAST, state.get((Property)WEST))).with((Property)SOUTH, state.get((Property)NORTH))).with((Property)WEST, state.get((Property)EAST));
/*     */ 
/*     */ 
/*     */       
/*     */       case 2:
/* 316 */         return (BlockState)((BlockState)((BlockState)((BlockState)state.with((Property)NORTH, state.get((Property)EAST))).with((Property)EAST, state.get((Property)SOUTH))).with((Property)SOUTH, state.get((Property)WEST))).with((Property)WEST, state.get((Property)NORTH));
/*     */ 
/*     */ 
/*     */       
/*     */       case 3:
/* 321 */         return (BlockState)((BlockState)((BlockState)((BlockState)state.with((Property)NORTH, state.get((Property)WEST))).with((Property)EAST, state.get((Property)NORTH))).with((Property)SOUTH, state.get((Property)EAST))).with((Property)WEST, state.get((Property)SOUTH));
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 326 */     return state;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 332 */     switch (null.field_11707[mirror.ordinal()]) {
/*     */       case 1:
/* 334 */         return (BlockState)((BlockState)state.with((Property)NORTH, state.get((Property)SOUTH))).with((Property)SOUTH, state.get((Property)NORTH));
/*     */       case 2:
/* 336 */         return (BlockState)((BlockState)state.with((Property)EAST, state.get((Property)WEST))).with((Property)WEST, state.get((Property)EAST));
/*     */     } 
/* 338 */     return super.mirror(state, mirror);
/*     */   }
/*     */ 
/*     */   
/*     */   public static BooleanProperty getFacingProperty(Direction direction) {
/* 343 */     return FACING_PROPERTIES.get(direction);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\VineBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */