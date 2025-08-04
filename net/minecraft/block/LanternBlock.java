/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.util.shape.VoxelShapes;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class LanternBlock
/*     */   extends Block implements Waterloggable {
/*     */   public static final MapCodec<LanternBlock> CODEC = createCodec(LanternBlock::new);
/*     */   public static final BooleanProperty HANGING = Properties.HANGING;
/*     */   
/*     */   public MapCodec<LanternBlock> getCodec() {
/*  30 */     return CODEC;
/*     */   }
/*     */   public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED; private static final VoxelShape STANDING_SHAPE = VoxelShapes.union(Block.createColumnShape(4.0D, 7.0D, 9.0D), Block.createColumnShape(6.0D, 0.0D, 7.0D)); private static final VoxelShape HANGING_SHAPE = STANDING_SHAPE.offset(0.0D, 0.0625D, 0.0D).simplify();
/*     */   public LanternBlock(AbstractBlock.Settings settings) {
/*  34 */     super(settings);
/*  35 */     setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)HANGING, Boolean.valueOf(false))).with((Property)WATERLOGGED, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  41 */     FluidState fluidState = ctx.getWorld().getFluidState(ctx.getBlockPos());
/*     */     
/*  43 */     for (Direction direction : ctx.getPlacementDirections()) {
/*  44 */       if (direction.getAxis() == Direction.Axis.Y) {
/*  45 */         BlockState blockState = (BlockState)getDefaultState().with((Property)HANGING, Boolean.valueOf((direction == Direction.UP)));
/*  46 */         if (blockState.canPlaceAt((WorldView)ctx.getWorld(), ctx.getBlockPos())) {
/*  47 */           return (BlockState)blockState.with((Property)WATERLOGGED, Boolean.valueOf((fluidState.getFluid() == Fluids.WATER)));
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/*  52 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  57 */     return ((Boolean)state.get((Property)HANGING)).booleanValue() ? HANGING_SHAPE : STANDING_SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/*  62 */     builder.add(new Property[] { (Property)HANGING, (Property)WATERLOGGED });
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/*  67 */     Direction direction = attachedDirection(state).getOpposite();
/*  68 */     return Block.sideCoversSmallSquare(world, pos.offset(direction), direction.getOpposite());
/*     */   }
/*     */   
/*     */   protected static Direction attachedDirection(BlockState state) {
/*  72 */     return ((Boolean)state.get((Property)HANGING)).booleanValue() ? Direction.DOWN : Direction.UP;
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
/*  86 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/*  87 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*     */     }
/*     */     
/*  90 */     if (attachedDirection(state).getOpposite() == direction && !state.canPlaceAt(world, pos))
/*  91 */       return Blocks.AIR.getDefaultState(); 
/*  92 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected FluidState getFluidState(BlockState state) {
/*  97 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 102 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\LanternBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */