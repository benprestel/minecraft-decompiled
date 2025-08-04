/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.Map;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.entity.BlockEntityTicker;
/*     */ import net.minecraft.block.entity.BlockEntityType;
/*     */ import net.minecraft.block.entity.HopperBlockEntity;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.EntityCollisionHandler;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.screen.NamedScreenHandlerFactory;
/*     */ import net.minecraft.screen.ScreenHandler;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.stat.Stats;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.ItemScatterer;
/*     */ import net.minecraft.util.function.BooleanBiFunction;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.block.WireOrientation;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class HopperBlock extends BlockWithEntity {
/*     */   public static final MapCodec<HopperBlock> CODEC = createCodec(HopperBlock::new);
/*     */   public static final EnumProperty<Direction> FACING = Properties.HOPPER_FACING;
/*     */   public static final BooleanProperty ENABLED = Properties.ENABLED;
/*     */   private final Function<BlockState, VoxelShape> shapeFunction;
/*     */   private final Map<Direction, VoxelShape> shapesByDirection;
/*     */   
/*     */   public MapCodec<HopperBlock> getCodec() {
/*  49 */     return CODEC;
/*     */   }
/*     */   
/*     */   public HopperBlock(AbstractBlock.Settings settings) {
/*  53 */     super(settings);
/*  54 */     setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.DOWN)).with((Property)ENABLED, Boolean.valueOf(true)));
/*  55 */     VoxelShape voxelShape = Block.createColumnShape(12.0D, 11.0D, 16.0D);
/*  56 */     this.shapeFunction = createShapeFunction(voxelShape);
/*  57 */     this
/*     */ 
/*     */       
/*  60 */       .shapesByDirection = (Map<Direction, VoxelShape>)ImmutableMap.builderWithExpectedSize(5).putAll(VoxelShapes.createHorizontalFacingShapeMap(VoxelShapes.union(voxelShape, Block.createCuboidZShape(4.0D, 8.0D, 10.0D, 0.0D, 4.0D)))).put(Direction.DOWN, voxelShape).build();
/*     */   }
/*     */   
/*     */   private Function<BlockState, VoxelShape> createShapeFunction(VoxelShape shape) {
/*  64 */     VoxelShape voxelShape = VoxelShapes.union(Block.createColumnShape(16.0D, 10.0D, 16.0D), Block.createColumnShape(8.0D, 4.0D, 10.0D));
/*  65 */     VoxelShape voxelShape2 = VoxelShapes.combineAndSimplify(voxelShape, shape, BooleanBiFunction.ONLY_FIRST);
/*     */     
/*  67 */     Map<Direction, VoxelShape> map = VoxelShapes.createFacingShapeMap(Block.createCuboidZShape(4.0D, 4.0D, 8.0D, 0.0D, 8.0D), (new Vec3d(8.0D, 6.0D, 8.0D)).multiply(0.0625D));
/*     */ 
/*     */     
/*  70 */     return createShapeFunction(state -> VoxelShapes.union(voxelShape, VoxelShapes.combineAndSimplify((VoxelShape)map.get(state.get((Property)FACING)), VoxelShapes.fullCube(), BooleanBiFunction.AND)), (Property<?>[])new Property[] { (Property)ENABLED });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  79 */     return this.shapeFunction.apply(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getRaycastShape(BlockState state, BlockView world, BlockPos pos) {
/*  84 */     return this.shapesByDirection.get(state.get((Property)FACING));
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  89 */     Direction direction = ctx.getSide().getOpposite();
/*  90 */     return (BlockState)((BlockState)getDefaultState().with((Property)FACING, (direction.getAxis() == Direction.Axis.Y) ? (Comparable)Direction.DOWN : (Comparable)direction)).with((Property)ENABLED, Boolean.valueOf(true));
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
/*  95 */     return (BlockEntity)new HopperBlockEntity(pos, state);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
/* 101 */     return world.isClient ? null : validateTicker(type, BlockEntityType.HOPPER, HopperBlockEntity::serverTick);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
/* 106 */     if (oldState.isOf(state.getBlock()))
/* 107 */       return;  updateEnabled(world, pos, state);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/* 113 */     if (!world.isClient) { BlockEntity blockEntity = world.getBlockEntity(pos); if (blockEntity instanceof HopperBlockEntity) { HopperBlockEntity hopperBlockEntity = (HopperBlockEntity)blockEntity;
/* 114 */         player.openHandledScreen((NamedScreenHandlerFactory)hopperBlockEntity);
/* 115 */         player.incrementStat(Stats.INSPECT_HOPPER); }
/*     */        }
/*     */     
/* 118 */     return (ActionResult)ActionResult.SUCCESS;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, @Nullable WireOrientation wireOrientation, boolean notify) {
/* 123 */     updateEnabled(world, pos, state);
/*     */   }
/*     */   
/*     */   private void updateEnabled(World world, BlockPos pos, BlockState state) {
/* 127 */     boolean bl = !world.isReceivingRedstonePower(pos);
/* 128 */     if (bl != ((Boolean)state.get((Property)ENABLED)).booleanValue()) {
/* 129 */       world.setBlockState(pos, (BlockState)state.with((Property)ENABLED, Boolean.valueOf(bl)), 2);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) {
/* 135 */     ItemScatterer.onStateReplaced(state, (World)world, pos);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasComparatorOutput(BlockState state) {
/* 140 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
/* 145 */     return ScreenHandler.calculateComparatorOutput(world.getBlockEntity(pos));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 150 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 155 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 160 */     builder.add(new Property[] { (Property)FACING, (Property)ENABLED });
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) {
/* 165 */     BlockEntity blockEntity = world.getBlockEntity(pos);
/* 166 */     if (blockEntity instanceof HopperBlockEntity) {
/* 167 */       HopperBlockEntity.onEntityCollided(world, pos, state, entity, (HopperBlockEntity)blockEntity);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 173 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\HopperBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */