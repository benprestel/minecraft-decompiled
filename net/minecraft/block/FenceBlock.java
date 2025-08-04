/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.LeadItem;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ 
/*     */ public class FenceBlock extends HorizontalConnectingBlock {
/*     */   public static final MapCodec<FenceBlock> CODEC = createCodec(FenceBlock::new);
/*     */   private final Function<BlockState, VoxelShape> cullingShapeFunction;
/*     */   
/*     */   public MapCodec<FenceBlock> getCodec() {
/*  31 */     return CODEC;
/*     */   }
/*     */   
/*     */   public FenceBlock(AbstractBlock.Settings settings) {
/*  35 */     super(4.0F, 16.0F, 4.0F, 16.0F, 24.0F, settings);
/*  36 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)NORTH, Boolean.valueOf(false))).with((Property)EAST, Boolean.valueOf(false))).with((Property)SOUTH, Boolean.valueOf(false))).with((Property)WEST, Boolean.valueOf(false))).with((Property)WATERLOGGED, Boolean.valueOf(false)));
/*  37 */     this.cullingShapeFunction = createShapeFunction(4.0F, 16.0F, 2.0F, 6.0F, 15.0F);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getCullingShape(BlockState state) {
/*  42 */     return this.cullingShapeFunction.apply(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getCameraCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  47 */     return getOutlineShape(state, world, pos, context);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/*  52 */     return false;
/*     */   }
/*     */   
/*     */   public boolean canConnect(BlockState state, boolean neighborIsFullSquare, Direction dir) {
/*  56 */     Block block = state.getBlock();
/*  57 */     boolean bl = canConnectToFence(state);
/*  58 */     boolean bl2 = (block instanceof FenceGateBlock && FenceGateBlock.canWallConnect(state, dir));
/*  59 */     return ((!cannotConnect(state) && neighborIsFullSquare) || bl || bl2);
/*     */   }
/*     */   
/*     */   private boolean canConnectToFence(BlockState state) {
/*  63 */     return (state.isIn(BlockTags.FENCES) && state.isIn(BlockTags.WOODEN_FENCES) == getDefaultState().isIn(BlockTags.WOODEN_FENCES));
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
/*  68 */     return !world.isClient() ? LeadItem.attachHeldMobsToBlock(player, world, pos) : (ActionResult)ActionResult.PASS;
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  73 */     World world = ctx.getWorld();
/*  74 */     BlockPos blockPos = ctx.getBlockPos();
/*  75 */     FluidState fluidState = ctx.getWorld().getFluidState(ctx.getBlockPos());
/*  76 */     BlockPos blockPos2 = blockPos.north();
/*  77 */     BlockPos blockPos3 = blockPos.east();
/*  78 */     BlockPos blockPos4 = blockPos.south();
/*  79 */     BlockPos blockPos5 = blockPos.west();
/*  80 */     BlockState blockState = world.getBlockState(blockPos2);
/*  81 */     BlockState blockState2 = world.getBlockState(blockPos3);
/*  82 */     BlockState blockState3 = world.getBlockState(blockPos4);
/*  83 */     BlockState blockState4 = world.getBlockState(blockPos5);
/*  84 */     return (BlockState)((BlockState)((BlockState)((BlockState)((BlockState)super.getPlacementState(ctx)
/*  85 */       .with((Property)NORTH, Boolean.valueOf(canConnect(blockState, blockState.isSideSolidFullSquare((BlockView)world, blockPos2, Direction.SOUTH), Direction.SOUTH))))
/*  86 */       .with((Property)EAST, Boolean.valueOf(canConnect(blockState2, blockState2.isSideSolidFullSquare((BlockView)world, blockPos3, Direction.WEST), Direction.WEST))))
/*  87 */       .with((Property)SOUTH, Boolean.valueOf(canConnect(blockState3, blockState3.isSideSolidFullSquare((BlockView)world, blockPos4, Direction.NORTH), Direction.NORTH))))
/*  88 */       .with((Property)WEST, Boolean.valueOf(canConnect(blockState4, blockState4.isSideSolidFullSquare((BlockView)world, blockPos5, Direction.EAST), Direction.EAST))))
/*  89 */       .with((Property)WATERLOGGED, Boolean.valueOf((fluidState.getFluid() == Fluids.WATER)));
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
/* 103 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/* 104 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*     */     }
/*     */     
/* 107 */     if (direction.getAxis().isHorizontal()) {
/* 108 */       return (BlockState)state.with((Property)FACING_PROPERTIES.get(direction), Boolean.valueOf(canConnect(neighborState, neighborState.isSideSolidFullSquare((BlockView)world, neighborPos, direction.getOpposite()), direction.getOpposite())));
/*     */     }
/*     */ 
/*     */     
/* 112 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 117 */     builder.add(new Property[] { (Property)NORTH, (Property)EAST, (Property)WEST, (Property)SOUTH, (Property)WATERLOGGED });
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\FenceBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */