/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.Map;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.enums.WireConnection;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.particle.DustParticleEffect;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.resource.featuretoggle.FeatureFlags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.IntProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.ColorHelper;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.DefaultRedstoneController;
/*     */ import net.minecraft.world.ExperimentalRedstoneController;
/*     */ import net.minecraft.world.RedstoneController;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.block.OrientationHelper;
/*     */ import net.minecraft.world.block.WireOrientation;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RedstoneWireBlock
/*     */   extends Block
/*     */ {
/*     */   public static final MapCodec<RedstoneWireBlock> CODEC = createCodec(RedstoneWireBlock::new);
/*     */   public static final EnumProperty<WireConnection> WIRE_CONNECTION_NORTH = Properties.NORTH_WIRE_CONNECTION;
/*     */   public static final EnumProperty<WireConnection> WIRE_CONNECTION_EAST = Properties.EAST_WIRE_CONNECTION;
/*     */   public static final EnumProperty<WireConnection> WIRE_CONNECTION_SOUTH = Properties.SOUTH_WIRE_CONNECTION;
/*     */   public static final EnumProperty<WireConnection> WIRE_CONNECTION_WEST = Properties.WEST_WIRE_CONNECTION;
/*     */   public static final IntProperty POWER = Properties.POWER;
/*     */   public static final Map<Direction, EnumProperty<WireConnection>> DIRECTION_TO_WIRE_CONNECTION_PROPERTY = (Map<Direction, EnumProperty<WireConnection>>)ImmutableMap.copyOf(Maps.newEnumMap(Map.of(Direction.NORTH, WIRE_CONNECTION_NORTH, Direction.EAST, WIRE_CONNECTION_EAST, Direction.SOUTH, WIRE_CONNECTION_SOUTH, Direction.WEST, WIRE_CONNECTION_WEST)));
/*     */   private static final int[] COLORS;
/*     */   private static final float field_31221 = 0.2F;
/*     */   private final Function<BlockState, VoxelShape> shapeFunction;
/*     */   private final BlockState dotState;
/*     */   private final RedstoneController redstoneController;
/*     */   private boolean wiresGivePower;
/*     */   
/*     */   public MapCodec<RedstoneWireBlock> getCodec() {
/*  75 */     return CODEC;
/*     */   }
/*     */   
/*     */   public RedstoneWireBlock(AbstractBlock.Settings settings) {
/*  79 */     super(settings); this.redstoneController = (RedstoneController)new DefaultRedstoneController(this); this.wiresGivePower = true;
/*  80 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)WIRE_CONNECTION_NORTH, (Comparable)WireConnection.NONE)).with((Property)WIRE_CONNECTION_EAST, (Comparable)WireConnection.NONE)).with((Property)WIRE_CONNECTION_SOUTH, (Comparable)WireConnection.NONE)).with((Property)WIRE_CONNECTION_WEST, (Comparable)WireConnection.NONE)).with((Property)POWER, Integer.valueOf(0)));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  89 */     this.shapeFunction = createShapeFunction();
/*  90 */     this.dotState = (BlockState)((BlockState)((BlockState)((BlockState)getDefaultState().with((Property)WIRE_CONNECTION_NORTH, (Comparable)WireConnection.SIDE)).with((Property)WIRE_CONNECTION_EAST, (Comparable)WireConnection.SIDE)).with((Property)WIRE_CONNECTION_SOUTH, (Comparable)WireConnection.SIDE)).with((Property)WIRE_CONNECTION_WEST, (Comparable)WireConnection.SIDE);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Function<BlockState, VoxelShape> createShapeFunction() {
/*  98 */     int i = 1;
/*  99 */     int j = 10;
/* 100 */     VoxelShape voxelShape = Block.createColumnShape(10.0D, 0.0D, 1.0D);
/* 101 */     Map<Direction, VoxelShape> map = VoxelShapes.createHorizontalFacingShapeMap(Block.createCuboidZShape(10.0D, 0.0D, 1.0D, 0.0D, 8.0D));
/* 102 */     Map<Direction, VoxelShape> map2 = VoxelShapes.createHorizontalFacingShapeMap(Block.createCuboidZShape(10.0D, 16.0D, 0.0D, 1.0D));
/* 103 */     return createShapeFunction(state -> { VoxelShape voxelShape2 = voxelShape; for (Map.Entry<Direction, EnumProperty<WireConnection>> entry : DIRECTION_TO_WIRE_CONNECTION_PROPERTY.entrySet()) { switch (null.field_24467[((WireConnection)state.get((Property)entry.getValue())).ordinal()]) { default: throw new MatchException(null, null);case 1: case 2: case 3: break; }  voxelShape2 = voxelShape2; }  return voxelShape2; }(Property<?>[])new Property[] { (Property)POWER });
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
/* 120 */     return this.shapeFunction.apply(state);
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 125 */     return getPlacementState((BlockView)ctx.getWorld(), this.dotState, ctx.getBlockPos());
/*     */   }
/*     */   
/*     */   private BlockState getPlacementState(BlockView world, BlockState state, BlockPos pos) {
/* 129 */     boolean bl = isNotConnected(state);
/* 130 */     state = getDefaultWireState(world, (BlockState)getDefaultState().with((Property)POWER, state.get((Property)POWER)), pos);
/* 131 */     if (bl && isNotConnected(state)) {
/* 132 */       return state;
/*     */     }
/* 134 */     boolean bl2 = ((WireConnection)state.get((Property)WIRE_CONNECTION_NORTH)).isConnected();
/* 135 */     boolean bl3 = ((WireConnection)state.get((Property)WIRE_CONNECTION_SOUTH)).isConnected();
/* 136 */     boolean bl4 = ((WireConnection)state.get((Property)WIRE_CONNECTION_EAST)).isConnected();
/* 137 */     boolean bl5 = ((WireConnection)state.get((Property)WIRE_CONNECTION_WEST)).isConnected();
/* 138 */     boolean bl6 = (!bl2 && !bl3);
/* 139 */     boolean bl7 = (!bl4 && !bl5);
/* 140 */     if (!bl5 && bl6) {
/* 141 */       state = (BlockState)state.with((Property)WIRE_CONNECTION_WEST, (Comparable)WireConnection.SIDE);
/*     */     }
/*     */     
/* 144 */     if (!bl4 && bl6) {
/* 145 */       state = (BlockState)state.with((Property)WIRE_CONNECTION_EAST, (Comparable)WireConnection.SIDE);
/*     */     }
/*     */     
/* 148 */     if (!bl2 && bl7) {
/* 149 */       state = (BlockState)state.with((Property)WIRE_CONNECTION_NORTH, (Comparable)WireConnection.SIDE);
/*     */     }
/*     */     
/* 152 */     if (!bl3 && bl7) {
/* 153 */       state = (BlockState)state.with((Property)WIRE_CONNECTION_SOUTH, (Comparable)WireConnection.SIDE);
/*     */     }
/*     */     
/* 156 */     return state;
/*     */   }
/*     */ 
/*     */   
/*     */   private BlockState getDefaultWireState(BlockView world, BlockState state, BlockPos pos) {
/* 161 */     boolean bl = !world.getBlockState(pos.up()).isSolidBlock(world, pos);
/*     */     
/* 163 */     for (Direction direction : Direction.Type.HORIZONTAL) {
/* 164 */       if (!((WireConnection)state.get((Property)DIRECTION_TO_WIRE_CONNECTION_PROPERTY.get(direction))).isConnected()) {
/* 165 */         WireConnection wireConnection = getRenderConnectionType(world, pos, direction, bl);
/* 166 */         state = (BlockState)state.with((Property)DIRECTION_TO_WIRE_CONNECTION_PROPERTY.get(direction), (Comparable)wireConnection);
/*     */       } 
/*     */     } 
/*     */     
/* 170 */     return state;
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
/* 184 */     if (direction == Direction.DOWN)
/* 185 */       return !canRunOnTop((BlockView)world, neighborPos, neighborState) ? Blocks.AIR.getDefaultState() : state; 
/* 186 */     if (direction == Direction.UP) {
/* 187 */       return getPlacementState((BlockView)world, state, pos);
/*     */     }
/* 189 */     WireConnection wireConnection = getRenderConnectionType((BlockView)world, pos, direction);
/* 190 */     if (wireConnection.isConnected() == ((WireConnection)state.get((Property)DIRECTION_TO_WIRE_CONNECTION_PROPERTY.get(direction))).isConnected() && !isFullyConnected(state))
/*     */     {
/* 192 */       return (BlockState)state.with((Property)DIRECTION_TO_WIRE_CONNECTION_PROPERTY.get(direction), (Comparable)wireConnection); } 
/* 193 */     return getPlacementState((BlockView)world, (BlockState)((BlockState)this.dotState.with((Property)POWER, state.get((Property)POWER))).with((Property)DIRECTION_TO_WIRE_CONNECTION_PROPERTY.get(direction), (Comparable)wireConnection), pos);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean isFullyConnected(BlockState state) {
/* 200 */     return (((WireConnection)state.get((Property)WIRE_CONNECTION_NORTH)).isConnected() && ((WireConnection)state.get((Property)WIRE_CONNECTION_SOUTH)).isConnected() && ((WireConnection)state.get((Property)WIRE_CONNECTION_EAST)).isConnected() && ((WireConnection)state.get((Property)WIRE_CONNECTION_WEST)).isConnected());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean isNotConnected(BlockState state) {
/* 207 */     return (!((WireConnection)state.get((Property)WIRE_CONNECTION_NORTH)).isConnected() && !((WireConnection)state.get((Property)WIRE_CONNECTION_SOUTH)).isConnected() && !((WireConnection)state.get((Property)WIRE_CONNECTION_EAST)).isConnected() && !((WireConnection)state.get((Property)WIRE_CONNECTION_WEST)).isConnected());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void prepare(BlockState state, WorldAccess world, BlockPos pos, int flags, int maxUpdateDepth) {
/* 215 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */     
/* 217 */     for (Direction direction : Direction.Type.HORIZONTAL) {
/* 218 */       WireConnection wireConnection = (WireConnection)state.get((Property)DIRECTION_TO_WIRE_CONNECTION_PROPERTY.get(direction));
/* 219 */       if (wireConnection != WireConnection.NONE && !world.getBlockState((BlockPos)mutable.set((Vec3i)pos, direction)).isOf(this)) {
/* 220 */         mutable.move(Direction.DOWN);
/* 221 */         BlockState blockState = world.getBlockState((BlockPos)mutable);
/* 222 */         if (blockState.isOf(this)) {
/* 223 */           BlockPos blockPos = mutable.offset(direction.getOpposite());
/* 224 */           world.replaceWithStateForNeighborUpdate(direction.getOpposite(), (BlockPos)mutable, blockPos, world.getBlockState(blockPos), flags, maxUpdateDepth);
/*     */         } 
/*     */         
/* 227 */         mutable.set((Vec3i)pos, direction).move(Direction.UP);
/* 228 */         BlockState blockState2 = world.getBlockState((BlockPos)mutable);
/* 229 */         if (blockState2.isOf(this)) {
/* 230 */           BlockPos blockPos2 = mutable.offset(direction.getOpposite());
/* 231 */           world.replaceWithStateForNeighborUpdate(direction.getOpposite(), (BlockPos)mutable, blockPos2, world.getBlockState(blockPos2), flags, maxUpdateDepth);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private WireConnection getRenderConnectionType(BlockView world, BlockPos pos, Direction direction) {
/* 238 */     return getRenderConnectionType(world, pos, direction, !world.getBlockState(pos.up()).isSolidBlock(world, pos));
/*     */   }
/*     */   
/*     */   private WireConnection getRenderConnectionType(BlockView world, BlockPos pos, Direction direction, boolean bl) {
/* 242 */     BlockPos blockPos = pos.offset(direction);
/* 243 */     BlockState blockState = world.getBlockState(blockPos);
/* 244 */     if (bl) {
/* 245 */       boolean bl2 = (blockState.getBlock() instanceof TrapdoorBlock || canRunOnTop(world, blockPos, blockState));
/* 246 */       if (bl2 && connectsTo(world.getBlockState(blockPos.up()))) {
/* 247 */         if (blockState.isSideSolidFullSquare(world, blockPos, direction.getOpposite())) {
/* 248 */           return WireConnection.UP;
/*     */         }
/*     */         
/* 251 */         return WireConnection.SIDE;
/*     */       } 
/*     */     } 
/*     */     
/* 255 */     if (connectsTo(blockState, direction) || (!blockState.isSolidBlock(world, blockPos) && connectsTo(world.getBlockState(blockPos.down()))))
/*     */     {
/* 257 */       return WireConnection.SIDE; } 
/*     */     return WireConnection.NONE;
/*     */   }
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/* 262 */     BlockPos blockPos = pos.down();
/* 263 */     BlockState blockState = world.getBlockState(blockPos);
/* 264 */     return canRunOnTop((BlockView)world, blockPos, blockState);
/*     */   }
/*     */   
/*     */   private boolean canRunOnTop(BlockView world, BlockPos pos, BlockState floor) {
/* 268 */     return (floor.isSideSolidFullSquare(world, pos, Direction.UP) || floor.isOf(Blocks.HOPPER));
/*     */   }
/*     */   
/*     */   private void update(World world, BlockPos pos, BlockState state, @Nullable WireOrientation orientation, boolean blockAdded) {
/* 272 */     if (areRedstoneExperimentsEnabled(world)) {
/* 273 */       (new ExperimentalRedstoneController(this)).update(world, pos, state, orientation, blockAdded);
/*     */     } else {
/* 275 */       this.redstoneController.update(world, pos, state, orientation, blockAdded);
/*     */     } 
/*     */   }
/*     */   
/*     */   public int getStrongPower(World world, BlockPos pos) {
/* 280 */     this.wiresGivePower = false;
/* 281 */     int i = world.getReceivedRedstonePower(pos);
/* 282 */     this.wiresGivePower = true;
/* 283 */     return i;
/*     */   }
/*     */   
/*     */   private void updateNeighbors(World world, BlockPos pos) {
/* 287 */     if (!world.getBlockState(pos).isOf(this))
/* 288 */       return;  world.updateNeighbors(pos, this);
/*     */     
/* 290 */     for (Direction direction : Direction.values()) {
/* 291 */       world.updateNeighbors(pos.offset(direction), this);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
/* 298 */     if (oldState.isOf(state.getBlock()) || world.isClient)
/* 299 */       return;  update(world, pos, state, (WireOrientation)null, true);
/*     */     
/* 301 */     for (Direction direction : Direction.Type.VERTICAL) {
/* 302 */       world.updateNeighbors(pos.offset(direction), this);
/*     */     }
/*     */     
/* 305 */     updateOffsetNeighbors(world, pos);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) {
/* 311 */     if (moved)
/* 312 */       return;  for (Direction direction : Direction.values()) {
/* 313 */       world.updateNeighbors(pos.offset(direction), this);
/*     */     }
/*     */     
/* 316 */     update((World)world, pos, state, (WireOrientation)null, false);
/* 317 */     updateOffsetNeighbors((World)world, pos);
/*     */   }
/*     */ 
/*     */   
/*     */   private void updateOffsetNeighbors(World world, BlockPos pos) {
/* 322 */     for (Direction direction : Direction.Type.HORIZONTAL) {
/* 323 */       updateNeighbors(world, pos.offset(direction));
/*     */     }
/*     */     
/* 326 */     for (Direction direction : Direction.Type.HORIZONTAL) {
/* 327 */       BlockPos blockPos = pos.offset(direction);
/* 328 */       if (world.getBlockState(blockPos).isSolidBlock((BlockView)world, blockPos)) {
/* 329 */         updateNeighbors(world, blockPos.up()); continue;
/*     */       } 
/* 331 */       updateNeighbors(world, blockPos.down());
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, @Nullable WireOrientation wireOrientation, boolean notify) {
/* 338 */     if (world.isClient)
/* 339 */       return;  if (sourceBlock == this && areRedstoneExperimentsEnabled(world))
/* 340 */       return;  if (state.canPlaceAt((WorldView)world, pos)) {
/* 341 */       update(world, pos, state, wireOrientation, false);
/*     */     } else {
/* 343 */       dropStacks(state, world, pos);
/* 344 */       world.removeBlock(pos, false);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static boolean areRedstoneExperimentsEnabled(World world) {
/* 351 */     return world.getEnabledFeatures().contains(FeatureFlags.REDSTONE_EXPERIMENTS);
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getStrongRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/* 356 */     return !this.wiresGivePower ? 0 : state.getWeakRedstonePower(world, pos, direction);
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/* 361 */     if (!this.wiresGivePower || direction == Direction.DOWN)
/*     */     {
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
/* 373 */       return 0; }  int i = ((Integer)state.get((Property)POWER)).intValue();
/*     */     if (i == 0)
/*     */       return 0; 
/*     */     if (direction == Direction.UP || ((WireConnection)getPlacementState(world, state, pos).get((Property)DIRECTION_TO_WIRE_CONNECTION_PROPERTY.get(direction.getOpposite()))).isConnected())
/*     */       return i; 
/* 378 */     return 0; } protected static boolean connectsTo(BlockState state) { return connectsTo(state, (Direction)null); }
/*     */ 
/*     */   
/*     */   protected static boolean connectsTo(BlockState state, @Nullable Direction dir) {
/* 382 */     if (state.isOf(Blocks.REDSTONE_WIRE))
/* 383 */       return true; 
/* 384 */     if (state.isOf(Blocks.REPEATER)) {
/* 385 */       Direction direction = (Direction)state.get((Property)RepeaterBlock.FACING);
/* 386 */       return (direction == dir || direction.getOpposite() == dir);
/*     */     } 
/* 388 */     return state.isOf(Blocks.OBSERVER) ? ((dir == state.get((Property)ObserverBlock.FACING))) : ((state.emitsRedstonePower() && dir != null));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean emitsRedstonePower(BlockState state) {
/* 394 */     return this.wiresGivePower;
/*     */   }
/*     */   
/*     */   public static int getWireColor(int powerLevel) {
/* 398 */     return COLORS[powerLevel];
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void addPoweredParticles(World world, Random random, BlockPos pos, int color, Direction perpendicular, Direction direction, float minOffset, float maxOffset) {
/* 404 */     float f = maxOffset - minOffset;
/* 405 */     if (random.nextFloat() >= 0.2F * f)
/* 406 */       return;  float g = 0.4375F;
/* 407 */     float h = minOffset + f * random.nextFloat();
/* 408 */     double d = 0.5D + (0.4375F * perpendicular.getOffsetX()) + (h * direction.getOffsetX());
/* 409 */     double e = 0.5D + (0.4375F * perpendicular.getOffsetY()) + (h * direction.getOffsetY());
/* 410 */     double i = 0.5D + (0.4375F * perpendicular.getOffsetZ()) + (h * direction.getOffsetZ());
/* 411 */     world.addParticleClient((ParticleEffect)new DustParticleEffect(color, 1.0F), pos.getX() + d, pos.getY() + e, pos.getZ() + i, 0.0D, 0.0D, 0.0D);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/* 417 */     int i = ((Integer)state.get((Property)POWER)).intValue();
/* 418 */     if (i == 0)
/* 419 */       return;  for (Direction direction : Direction.Type.HORIZONTAL) {
/* 420 */       WireConnection wireConnection = (WireConnection)state.get((Property)DIRECTION_TO_WIRE_CONNECTION_PROPERTY.get(direction));
/* 421 */       switch (null.field_24467[wireConnection.ordinal()]) {
/*     */         case 1:
/* 423 */           addPoweredParticles(world, random, pos, COLORS[i], direction, Direction.UP, -0.5F, 0.5F);
/*     */         case 2:
/* 425 */           addPoweredParticles(world, random, pos, COLORS[i], Direction.DOWN, direction, 0.0F, 0.5F);
/*     */           continue;
/*     */       } 
/*     */       
/* 429 */       addPoweredParticles(world, random, pos, COLORS[i], Direction.DOWN, direction, 0.0F, 0.3F);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 437 */     switch (null.field_11442[rotation.ordinal()]) {
/*     */       case 1:
/* 439 */         return (BlockState)((BlockState)((BlockState)((BlockState)state.with((Property)WIRE_CONNECTION_NORTH, state.get((Property)WIRE_CONNECTION_SOUTH))).with((Property)WIRE_CONNECTION_EAST, state.get((Property)WIRE_CONNECTION_WEST))).with((Property)WIRE_CONNECTION_SOUTH, state.get((Property)WIRE_CONNECTION_NORTH))).with((Property)WIRE_CONNECTION_WEST, state.get((Property)WIRE_CONNECTION_EAST));
/*     */ 
/*     */ 
/*     */       
/*     */       case 2:
/* 444 */         return (BlockState)((BlockState)((BlockState)((BlockState)state.with((Property)WIRE_CONNECTION_NORTH, state.get((Property)WIRE_CONNECTION_EAST))).with((Property)WIRE_CONNECTION_EAST, state.get((Property)WIRE_CONNECTION_SOUTH))).with((Property)WIRE_CONNECTION_SOUTH, state.get((Property)WIRE_CONNECTION_WEST))).with((Property)WIRE_CONNECTION_WEST, state.get((Property)WIRE_CONNECTION_NORTH));
/*     */ 
/*     */ 
/*     */       
/*     */       case 3:
/* 449 */         return (BlockState)((BlockState)((BlockState)((BlockState)state.with((Property)WIRE_CONNECTION_NORTH, state.get((Property)WIRE_CONNECTION_WEST))).with((Property)WIRE_CONNECTION_EAST, state.get((Property)WIRE_CONNECTION_NORTH))).with((Property)WIRE_CONNECTION_SOUTH, state.get((Property)WIRE_CONNECTION_EAST))).with((Property)WIRE_CONNECTION_WEST, state.get((Property)WIRE_CONNECTION_SOUTH));
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 454 */     return state;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 460 */     switch (null.field_11441[mirror.ordinal()]) {
/*     */       case 1:
/* 462 */         return (BlockState)((BlockState)state.with((Property)WIRE_CONNECTION_NORTH, state.get((Property)WIRE_CONNECTION_SOUTH))).with((Property)WIRE_CONNECTION_SOUTH, state.get((Property)WIRE_CONNECTION_NORTH));
/*     */       
/*     */       case 2:
/* 465 */         return (BlockState)((BlockState)state.with((Property)WIRE_CONNECTION_EAST, state.get((Property)WIRE_CONNECTION_WEST))).with((Property)WIRE_CONNECTION_WEST, state.get((Property)WIRE_CONNECTION_EAST));
/*     */     } 
/*     */     
/* 468 */     return super.mirror(state, mirror);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 474 */     builder.add(new Property[] { (Property)WIRE_CONNECTION_NORTH, (Property)WIRE_CONNECTION_EAST, (Property)WIRE_CONNECTION_SOUTH, (Property)WIRE_CONNECTION_WEST, (Property)POWER });
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/* 479 */     if (!(player.getAbilities()).allowModifyWorld) {
/* 480 */       return (ActionResult)ActionResult.PASS;
/*     */     }
/* 482 */     if (isFullyConnected(state) || isNotConnected(state)) {
/* 483 */       BlockState blockState = isFullyConnected(state) ? getDefaultState() : this.dotState;
/* 484 */       blockState = (BlockState)blockState.with((Property)POWER, state.get((Property)POWER));
/* 485 */       blockState = getPlacementState((BlockView)world, blockState, pos);
/* 486 */       if (blockState != state) {
/* 487 */         world.setBlockState(pos, blockState, 3);
/* 488 */         updateForNewState(world, pos, state, blockState);
/* 489 */         return (ActionResult)ActionResult.SUCCESS;
/*     */       } 
/*     */     } 
/*     */     
/* 493 */     return (ActionResult)ActionResult.PASS;
/*     */   }
/*     */ 
/*     */   
/*     */   private void updateForNewState(World world, BlockPos pos, BlockState oldState, BlockState newState) {
/* 498 */     WireOrientation wireOrientation = OrientationHelper.getEmissionOrientation(world, null, Direction.UP);
/*     */     
/* 500 */     for (Direction direction : Direction.Type.HORIZONTAL) {
/* 501 */       BlockPos blockPos = pos.offset(direction);
/* 502 */       if (((WireConnection)oldState.get((Property)DIRECTION_TO_WIRE_CONNECTION_PROPERTY.get(direction))).isConnected() != ((WireConnection)newState.get((Property)DIRECTION_TO_WIRE_CONNECTION_PROPERTY.get(direction))).isConnected() && world.getBlockState(blockPos).isSolidBlock((BlockView)world, blockPos))
/*     */       {
/*     */         
/* 505 */         world.updateNeighborsExcept(blockPos, newState.getBlock(), direction.getOpposite(), OrientationHelper.withFrontNullable(wireOrientation, direction));
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   static {
/*     */     COLORS = (int[])Util.make(new int[16], colors -> {
/*     */           for (int i = 0; i <= 15; i++) {
/*     */             float f = i / 15.0F;
/*     */             float g = f * 0.6F + ((f > 0.0F) ? 0.4F : 0.3F);
/*     */             float h = MathHelper.clamp(f * f * 0.7F - 0.5F, 0.0F, 1.0F);
/*     */             float j = MathHelper.clamp(f * f * 0.6F - 0.7F, 0.0F, 1.0F);
/*     */             colors[i] = ColorHelper.fromFloats(1.0F, g, h, j);
/*     */           } 
/*     */         });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\RedstoneWireBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */