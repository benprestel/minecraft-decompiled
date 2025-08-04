/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.Maps;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.Map;
/*     */ import java.util.Objects;
/*     */ import java.util.function.BooleanSupplier;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.enums.WallShape;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.server.world.ServerWorld;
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
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class PaleMossCarpetBlock
/*     */   extends Block
/*     */   implements Fertilizable
/*     */ {
/*     */   public static final MapCodec<PaleMossCarpetBlock> CODEC = createCodec(PaleMossCarpetBlock::new);
/*     */   public static final BooleanProperty BOTTOM = Properties.BOTTOM;
/*     */   public static final EnumProperty<WallShape> NORTH = Properties.NORTH_WALL_SHAPE;
/*     */   public static final EnumProperty<WallShape> EAST = Properties.EAST_WALL_SHAPE;
/*     */   public static final EnumProperty<WallShape> SOUTH = Properties.SOUTH_WALL_SHAPE;
/*     */   public static final EnumProperty<WallShape> WEST = Properties.WEST_WALL_SHAPE;
/*     */   public static final Map<Direction, EnumProperty<WallShape>> WALL_SHAPE_PROPERTIES_BY_DIRECTION = (Map<Direction, EnumProperty<WallShape>>)ImmutableMap.copyOf(Maps.newEnumMap(Map.of(Direction.NORTH, NORTH, Direction.EAST, EAST, Direction.SOUTH, SOUTH, Direction.WEST, WEST)));
/*     */   private final Function<BlockState, VoxelShape> shapeFunction;
/*     */   
/*     */   public MapCodec<PaleMossCarpetBlock> getCodec() {
/*  48 */     return CODEC;
/*     */   }
/*     */   
/*     */   public PaleMossCarpetBlock(AbstractBlock.Settings settings) {
/*  52 */     super(settings);
/*  53 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)BOTTOM, Boolean.valueOf(true))).with((Property)NORTH, (Comparable)WallShape.NONE)).with((Property)EAST, (Comparable)WallShape.NONE)).with((Property)SOUTH, (Comparable)WallShape.NONE)).with((Property)WEST, (Comparable)WallShape.NONE));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  62 */     this.shapeFunction = createShapeFunction();
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getCullingShape(BlockState state) {
/*  67 */     return VoxelShapes.empty();
/*     */   }
/*     */   
/*     */   public Function<BlockState, VoxelShape> createShapeFunction() {
/*  71 */     Map<Direction, VoxelShape> map = VoxelShapes.createHorizontalFacingShapeMap(Block.createCuboidZShape(16.0D, 0.0D, 10.0D, 0.0D, 1.0D));
/*  72 */     Map<Direction, VoxelShape> map2 = VoxelShapes.createFacingShapeMap(Block.createCuboidZShape(16.0D, 0.0D, 1.0D));
/*  73 */     return createShapeFunction(state -> {
/*     */           VoxelShape voxelShape = ((Boolean)state.get((Property)BOTTOM)).booleanValue() ? (VoxelShape)map.get(Direction.DOWN) : VoxelShapes.empty();
/*     */           for (Map.Entry<Direction, EnumProperty<WallShape>> entry : WALL_SHAPE_PROPERTIES_BY_DIRECTION.entrySet()) {
/*     */             switch (null.field_54770[((WallShape)state.get((Property)entry.getValue())).ordinal()]) {
/*     */               case 2:
/*     */                 voxelShape = VoxelShapes.union(voxelShape, (VoxelShape)map2.get(entry.getKey()));
/*     */               case 3:
/*     */                 voxelShape = VoxelShapes.union(voxelShape, (VoxelShape)map.get(entry.getKey()));
/*     */             } 
/*     */           } 
/*     */           return voxelShape.isEmpty() ? VoxelShapes.fullCube() : voxelShape;
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  95 */     return this.shapeFunction.apply(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 100 */     return ((Boolean)state.get((Property)BOTTOM)).booleanValue() ? this.shapeFunction.apply(getDefaultState()) : VoxelShapes.empty();
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isTransparent(BlockState state) {
/* 105 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/* 110 */     BlockState blockState = world.getBlockState(pos.down());
/* 111 */     return ((Boolean)state.get((Property)BOTTOM)).booleanValue() ? (!blockState.isAir()) : ((blockState.isOf(this) && ((Boolean)blockState.get((Property)BOTTOM)).booleanValue()));
/*     */   }
/*     */   
/*     */   private static boolean hasAnyShape(BlockState state) {
/* 115 */     if (((Boolean)state.get((Property)BOTTOM)).booleanValue()) {
/* 116 */       return true;
/*     */     }
/* 118 */     for (EnumProperty<WallShape> enumProperty : WALL_SHAPE_PROPERTIES_BY_DIRECTION.values()) {
/* 119 */       if (state.get((Property)enumProperty) != WallShape.NONE) {
/* 120 */         return true;
/*     */       }
/*     */     } 
/*     */     
/* 124 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   private static boolean canGrowOnFace(BlockView world, BlockPos pos, Direction direction) {
/* 129 */     return (direction == Direction.UP) ? false : MultifaceBlock.canGrowOn(world, pos, direction);
/*     */   }
/*     */   
/*     */   private static BlockState updateState(BlockState state, BlockView world, BlockPos pos, boolean bl) {
/* 133 */     BlockState blockState = null;
/* 134 */     BlockState blockState2 = null;
/* 135 */     bl |= ((Boolean)state.get((Property)BOTTOM)).booleanValue();
/*     */     
/* 137 */     for (Direction direction : Direction.Type.HORIZONTAL) {
/* 138 */       EnumProperty<WallShape> enumProperty = getWallShape(direction);
/* 139 */       WallShape wallShape = canGrowOnFace(world, pos, direction) ? (bl ? WallShape.LOW : (WallShape)state.get((Property)enumProperty)) : WallShape.NONE;
/* 140 */       if (wallShape == WallShape.LOW) {
/* 141 */         if (blockState == null) {
/* 142 */           blockState = world.getBlockState(pos.up());
/*     */         }
/*     */         
/* 145 */         if (blockState.isOf(Blocks.PALE_MOSS_CARPET) && blockState.get((Property)enumProperty) != WallShape.NONE && !((Boolean)blockState.get((Property)BOTTOM)).booleanValue()) {
/* 146 */           wallShape = WallShape.TALL;
/*     */         }
/*     */         
/* 149 */         if (!((Boolean)state.get((Property)BOTTOM)).booleanValue()) {
/* 150 */           if (blockState2 == null) {
/* 151 */             blockState2 = world.getBlockState(pos.down());
/*     */           }
/*     */           
/* 154 */           if (blockState2.isOf(Blocks.PALE_MOSS_CARPET) && blockState2.get((Property)enumProperty) == WallShape.NONE) {
/* 155 */             wallShape = WallShape.NONE;
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 160 */       state = (BlockState)state.with((Property)enumProperty, (Comparable)wallShape);
/*     */     } 
/*     */     
/* 163 */     return state;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 169 */     return updateState(getDefaultState(), (BlockView)ctx.getWorld(), ctx.getBlockPos(), true);
/*     */   }
/*     */   
/*     */   public static void placeAt(WorldAccess world, BlockPos pos, Random random, int flags) {
/* 173 */     BlockState blockState = Blocks.PALE_MOSS_CARPET.getDefaultState();
/* 174 */     BlockState blockState2 = updateState(blockState, (BlockView)world, pos, true);
/* 175 */     world.setBlockState(pos, blockState2, flags);
/* 176 */     Objects.requireNonNull(random); BlockState blockState3 = createUpperState((BlockView)world, pos, random::nextBoolean);
/* 177 */     if (!blockState3.isAir()) {
/* 178 */       world.setBlockState(pos.up(), blockState3, flags);
/* 179 */       BlockState blockState4 = updateState(blockState2, (BlockView)world, pos, true);
/* 180 */       world.setBlockState(pos, blockState4, flags);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void onPlaced(World world, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack itemStack) {
/* 186 */     if (world.isClient)
/* 187 */       return;  Random random = world.getRandom();
/* 188 */     Objects.requireNonNull(random); BlockState blockState = createUpperState((BlockView)world, pos, random::nextBoolean);
/* 189 */     if (!blockState.isAir()) {
/* 190 */       world.setBlockState(pos.up(), blockState, 3);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private static BlockState createUpperState(BlockView world, BlockPos pos, BooleanSupplier booleanSupplier) {
/* 196 */     BlockPos blockPos = pos.up();
/* 197 */     BlockState blockState = world.getBlockState(blockPos);
/* 198 */     boolean bl = blockState.isOf(Blocks.PALE_MOSS_CARPET);
/* 199 */     if ((bl && ((Boolean)blockState.get((Property)BOTTOM)).booleanValue()) || (!bl && !blockState.isReplaceable()))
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
/*     */       
/* 212 */       return Blocks.AIR.getDefaultState();
/*     */     }
/*     */     BlockState blockState2 = (BlockState)Blocks.PALE_MOSS_CARPET.getDefaultState().with((Property)BOTTOM, Boolean.valueOf(false));
/*     */     BlockState blockState3 = updateState(blockState2, world, pos.up(), true);
/*     */     for (Direction direction : Direction.Type.HORIZONTAL) {
/*     */       EnumProperty<WallShape> enumProperty = getWallShape(direction);
/*     */       if (blockState3.get((Property)enumProperty) != WallShape.NONE && !booleanSupplier.getAsBoolean()) {
/*     */         blockState3 = (BlockState)blockState3.with((Property)enumProperty, (Comparable)WallShape.NONE);
/*     */       }
/*     */     } 
/*     */     return (hasAnyShape(blockState3) && blockState3 != blockState) ? blockState3 : Blocks.AIR.getDefaultState();
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/* 227 */     if (!state.canPlaceAt(world, pos)) {
/* 228 */       return Blocks.AIR.getDefaultState();
/*     */     }
/* 230 */     BlockState blockState = updateState(state, (BlockView)world, pos, false);
/* 231 */     return !hasAnyShape(blockState) ? Blocks.AIR.getDefaultState() : blockState;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 237 */     builder.add(new Property[] { (Property)BOTTOM, (Property)NORTH, (Property)EAST, (Property)SOUTH, (Property)WEST });
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 242 */     switch (null.field_54771[rotation.ordinal()]) { case 1: case 2: case 3:  }  return 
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
/* 255 */       state;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 261 */     switch (null.field_54772[mirror.ordinal()]) { case 1: case 2:  }  return 
/*     */ 
/*     */       
/* 264 */       super.mirror(state, mirror);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public static EnumProperty<WallShape> getWallShape(Direction face) {
/* 270 */     return WALL_SHAPE_PROPERTIES_BY_DIRECTION.get(face);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
/* 275 */     return (((Boolean)state.get((Property)BOTTOM)).booleanValue() && !createUpperState((BlockView)world, pos, () -> true).isAir());
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 280 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 285 */     BlockState blockState = createUpperState((BlockView)world, pos, () -> true);
/* 286 */     if (!blockState.isAir())
/* 287 */       world.setBlockState(pos.up(), blockState, 3); 
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\PaleMossCarpetBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */