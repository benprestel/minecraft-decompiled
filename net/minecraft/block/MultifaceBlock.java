/*     */ package net.minecraft.block;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collection;
/*     */ import java.util.EnumSet;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.Set;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Predicate;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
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
/*     */ public class MultifaceBlock extends Block implements Waterloggable {
/*     */   public static final MapCodec<MultifaceBlock> CODEC = createCodec(MultifaceBlock::new);
/*     */   public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED;
/*     */   private static final Map<Direction, BooleanProperty> FACING_PROPERTIES = ConnectingBlock.FACING_PROPERTIES;
/*     */   protected static final Direction[] DIRECTIONS = Direction.values();
/*     */   private final Function<BlockState, VoxelShape> shapeFunction;
/*     */   private final boolean hasAllHorizontalDirections;
/*     */   private final boolean canMirrorX;
/*     */   private final boolean canMirrorZ;
/*     */   
/*     */   protected MapCodec<? extends MultifaceBlock> getCodec() {
/*  43 */     return CODEC;
/*     */   }
/*     */   
/*     */   public MultifaceBlock(AbstractBlock.Settings settings) {
/*  47 */     super(settings);
/*  48 */     setDefaultState(withAllDirections(this.stateManager));
/*  49 */     this.shapeFunction = createShapeFunction();
/*  50 */     this.hasAllHorizontalDirections = Direction.Type.HORIZONTAL.stream().allMatch(this::canHaveDirection);
/*  51 */     this.canMirrorX = (Direction.Type.HORIZONTAL.stream().filter((Predicate)Direction.Axis.X).filter(this::canHaveDirection).count() % 2L == 0L);
/*  52 */     this.canMirrorZ = (Direction.Type.HORIZONTAL.stream().filter((Predicate)Direction.Axis.Z).filter(this::canHaveDirection).count() % 2L == 0L);
/*     */   }
/*     */   
/*     */   private Function<BlockState, VoxelShape> createShapeFunction() {
/*  56 */     Map<Direction, VoxelShape> map = VoxelShapes.createFacingShapeMap(Block.createCuboidZShape(16.0D, 0.0D, 1.0D));
/*  57 */     return createShapeFunction(state -> { VoxelShape voxelShape = VoxelShapes.empty(); for (Direction direction : DIRECTIONS) { if (hasDirection(state, direction)) voxelShape = VoxelShapes.union(voxelShape, (VoxelShape)map.get(direction));  }  return voxelShape.isEmpty() ? VoxelShapes.fullCube() : voxelShape; }(Property<?>[])new Property[] { (Property)WATERLOGGED });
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
/*     */   public static Set<Direction> collectDirections(BlockState state) {
/*  71 */     if (!(state.getBlock() instanceof MultifaceBlock)) {
/*  72 */       return Set.of();
/*     */     }
/*  74 */     Set<Direction> set = EnumSet.noneOf(Direction.class);
/*     */     
/*  76 */     for (Direction direction : Direction.values()) {
/*  77 */       if (hasDirection(state, direction)) {
/*  78 */         set.add(direction);
/*     */       }
/*     */     } 
/*     */     
/*  82 */     return set;
/*     */   }
/*     */ 
/*     */   
/*     */   public static Set<Direction> flagToDirections(byte flag) {
/*  87 */     Set<Direction> set = EnumSet.noneOf(Direction.class);
/*     */     
/*  89 */     for (Direction direction : Direction.values()) {
/*  90 */       if ((flag & (byte)(1 << direction.ordinal())) > 0) {
/*  91 */         set.add(direction);
/*     */       }
/*     */     } 
/*     */     
/*  95 */     return set;
/*     */   }
/*     */   
/*     */   public static byte directionsToFlag(Collection<Direction> directions) {
/*  99 */     byte b = 0;
/*     */     
/* 101 */     for (Direction direction : directions) {
/* 102 */       b = (byte)(b | 1 << direction.ordinal());
/*     */     }
/*     */     
/* 105 */     return b;
/*     */   }
/*     */   
/*     */   protected boolean canHaveDirection(Direction direction) {
/* 109 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 114 */     for (Direction direction : DIRECTIONS) {
/* 115 */       if (canHaveDirection(direction)) {
/* 116 */         builder.add(new Property[] { (Property)getProperty(direction) });
/*     */       }
/*     */     } 
/*     */     
/* 120 */     builder.add(new Property[] { (Property)WATERLOGGED });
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
/* 134 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/* 135 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*     */     }
/*     */     
/* 138 */     if (!hasAnyDirection(state)) {
/* 139 */       return Blocks.AIR.getDefaultState();
/*     */     }
/* 141 */     return (!hasDirection(state, direction) || canGrowOn((BlockView)world, direction, neighborPos, neighborState)) ? state : disableDirection(state, getProperty(direction));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected FluidState getFluidState(BlockState state) {
/* 147 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 152 */     return this.shapeFunction.apply(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/* 157 */     boolean bl = false;
/*     */     
/* 159 */     for (Direction direction : DIRECTIONS) {
/* 160 */       if (hasDirection(state, direction)) {
/* 161 */         if (!canGrowOn((BlockView)world, pos, direction)) {
/* 162 */           return false;
/*     */         }
/*     */         
/* 165 */         bl = true;
/*     */       } 
/*     */     } 
/*     */     
/* 169 */     return bl;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canReplace(BlockState state, ItemPlacementContext context) {
/* 174 */     return (!context.getStack().isOf(asItem()) || isNotFullBlock(state));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 180 */     World world = ctx.getWorld();
/* 181 */     BlockPos blockPos = ctx.getBlockPos();
/* 182 */     BlockState blockState = world.getBlockState(blockPos);
/* 183 */     return Arrays.<Direction>stream(ctx.getPlacementDirections())
/* 184 */       .map(direction -> withDirection(blockState, (BlockView)world, blockPos, direction))
/* 185 */       .filter(Objects::nonNull)
/* 186 */       .findFirst()
/* 187 */       .orElse(null);
/*     */   }
/*     */   
/*     */   public boolean canGrowWithDirection(BlockView world, BlockState state, BlockPos pos, Direction direction) {
/* 191 */     if (!canHaveDirection(direction) || (state.isOf(this) && hasDirection(state, direction)))
/*     */     {
/*     */ 
/*     */       
/* 195 */       return false; } 
/*     */     BlockPos blockPos = pos.offset(direction);
/*     */     return canGrowOn(world, direction, blockPos, world.getBlockState(blockPos));
/*     */   } @Nullable
/*     */   public BlockState withDirection(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/*     */     BlockState blockState;
/* 201 */     if (!canGrowWithDirection(world, state, pos, direction)) {
/* 202 */       return null;
/*     */     }
/*     */     
/* 205 */     if (state.isOf(this)) {
/* 206 */       blockState = state;
/* 207 */     } else if (state.getFluidState().isEqualAndStill((Fluid)Fluids.WATER)) {
/* 208 */       blockState = (BlockState)getDefaultState().with((Property)Properties.WATERLOGGED, Boolean.valueOf(true));
/*     */     } else {
/* 210 */       blockState = getDefaultState();
/*     */     } 
/*     */     
/* 213 */     return (BlockState)blockState.with((Property)getProperty(direction), Boolean.valueOf(true));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 219 */     if (!this.hasAllHorizontalDirections) return state;  Objects.requireNonNull(rotation); return mirror(state, rotation::rotate);
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 224 */     if (mirror == BlockMirror.FRONT_BACK && !this.canMirrorX) {
/* 225 */       return state;
/*     */     }
/* 227 */     if (mirror == BlockMirror.LEFT_RIGHT && !this.canMirrorZ) return state;  Objects.requireNonNull(mirror); return mirror(state, mirror::apply);
/*     */   }
/*     */ 
/*     */   
/*     */   private BlockState mirror(BlockState state, Function<Direction, Direction> mirror) {
/* 232 */     BlockState blockState = state;
/*     */     
/* 234 */     for (Direction direction : DIRECTIONS) {
/* 235 */       if (canHaveDirection(direction)) {
/* 236 */         blockState = (BlockState)blockState.with((Property)getProperty(mirror.apply(direction)), state.get((Property)getProperty(direction)));
/*     */       }
/*     */     } 
/*     */     
/* 240 */     return blockState;
/*     */   }
/*     */   
/*     */   public static boolean hasDirection(BlockState state, Direction direction) {
/* 244 */     BooleanProperty booleanProperty = getProperty(direction);
/* 245 */     return ((Boolean)state.get((Property)booleanProperty, Boolean.valueOf(false))).booleanValue();
/*     */   }
/*     */   
/*     */   public static boolean canGrowOn(BlockView world, BlockPos pos, Direction direction) {
/* 249 */     BlockPos blockPos = pos.offset(direction);
/* 250 */     BlockState blockState = world.getBlockState(blockPos);
/* 251 */     return canGrowOn(world, direction, blockPos, blockState);
/*     */   }
/*     */   
/*     */   public static boolean canGrowOn(BlockView world, Direction direction, BlockPos pos, BlockState state) {
/* 255 */     return (Block.isFaceFullSquare(state.getSidesShape(world, pos), direction.getOpposite()) || 
/* 256 */       Block.isFaceFullSquare(state.getCollisionShape(world, pos), direction.getOpposite()));
/*     */   }
/*     */   
/*     */   private static BlockState disableDirection(BlockState state, BooleanProperty direction) {
/* 260 */     BlockState blockState = (BlockState)state.with((Property)direction, Boolean.valueOf(false));
/* 261 */     return hasAnyDirection(blockState) ? blockState : Blocks.AIR.getDefaultState();
/*     */   }
/*     */   
/*     */   public static BooleanProperty getProperty(Direction direction) {
/* 265 */     return FACING_PROPERTIES.get(direction);
/*     */   }
/*     */   
/*     */   private static BlockState withAllDirections(StateManager<Block, BlockState> stateManager) {
/* 269 */     BlockState blockState = (BlockState)((BlockState)stateManager.getDefaultState()).with((Property)WATERLOGGED, Boolean.valueOf(false));
/*     */     
/* 271 */     for (BooleanProperty booleanProperty : FACING_PROPERTIES.values()) {
/* 272 */       blockState = (BlockState)blockState.withIfExists((Property)booleanProperty, Boolean.valueOf(false));
/*     */     }
/*     */     
/* 275 */     return blockState;
/*     */   }
/*     */   
/*     */   protected static boolean hasAnyDirection(BlockState state) {
/* 279 */     for (Direction direction : DIRECTIONS) {
/* 280 */       if (hasDirection(state, direction)) {
/* 281 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 285 */     return false;
/*     */   }
/*     */   
/*     */   private static boolean isNotFullBlock(BlockState state) {
/* 289 */     for (Direction direction : DIRECTIONS) {
/* 290 */       if (!hasDirection(state, direction)) {
/* 291 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 295 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\MultifaceBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */