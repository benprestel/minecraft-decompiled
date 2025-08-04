/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.Map;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.EnumProperty;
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
/*     */ public class DeadCoralWallFanBlock
/*     */   extends DeadCoralFanBlock {
/*     */   public static final MapCodec<DeadCoralWallFanBlock> CODEC = createCodec(DeadCoralWallFanBlock::new);
/*     */   
/*     */   public MapCodec<? extends DeadCoralWallFanBlock> getCodec() {
/*  30 */     return CODEC;
/*     */   }
/*     */   public static final EnumProperty<Direction> FACING = HorizontalFacingBlock.FACING; private static final Map<Direction, VoxelShape> SHAPES_BY_DIRECTION = VoxelShapes.createHorizontalFacingShapeMap(Block.createCuboidZShape(16.0D, 8.0D, 5.0D, 16.0D));
/*     */   public DeadCoralWallFanBlock(AbstractBlock.Settings settings) {
/*  34 */     super(settings);
/*  35 */     setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.NORTH)).with((Property)WATERLOGGED, Boolean.valueOf(true)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  40 */     return SHAPES_BY_DIRECTION.get(state.get((Property)FACING));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/*  45 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/*  50 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/*  55 */     builder.add(new Property[] { (Property)FACING, (Property)WATERLOGGED });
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
/*  69 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/*  70 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*     */     }
/*     */     
/*  73 */     return (direction.getOpposite() == state.get((Property)FACING) && !state.canPlaceAt(world, pos)) ? Blocks.AIR.getDefaultState() : state;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/*  78 */     Direction direction = (Direction)state.get((Property)FACING);
/*  79 */     BlockPos blockPos = pos.offset(direction.getOpposite());
/*  80 */     BlockState blockState = world.getBlockState(blockPos);
/*  81 */     return blockState.isSideSolidFullSquare((BlockView)world, blockPos, direction);
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  87 */     BlockState blockState = super.getPlacementState(ctx);
/*  88 */     World world = ctx.getWorld();
/*  89 */     BlockPos blockPos = ctx.getBlockPos();
/*  90 */     Direction[] directions = ctx.getPlacementDirections();
/*     */     
/*  92 */     for (Direction direction : directions) {
/*  93 */       if (direction.getAxis().isHorizontal()) {
/*  94 */         blockState = (BlockState)blockState.with((Property)FACING, (Comparable)direction.getOpposite());
/*  95 */         if (blockState.canPlaceAt((WorldView)world, blockPos)) {
/*  96 */           return blockState;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 101 */     return null;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\DeadCoralWallFanBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */