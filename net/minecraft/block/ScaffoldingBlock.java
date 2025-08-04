/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.entity.FallingBlockEntity;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.IntProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3i;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ScaffoldingBlock
/*     */   extends Block
/*     */   implements Waterloggable
/*     */ {
/*     */   public static final MapCodec<ScaffoldingBlock> CODEC = createCodec(ScaffoldingBlock::new);
/*     */   private static final int field_31238 = 1;
/*     */   private static final VoxelShape NORMAL_OUTLINE_SHAPE = VoxelShapes.union(Block.createColumnShape(16.0D, 14.0D, 16.0D), VoxelShapes.createHorizontalFacingShapeMap(Block.createCuboidShape(0.0D, 0.0D, 0.0D, 2.0D, 16.0D, 2.0D)).values().stream().reduce(VoxelShapes.empty(), VoxelShapes::union));
/*     */   private static final VoxelShape COLLISION_SHAPE = Block.createColumnShape(16.0D, 0.0D, 2.0D);
/*     */   private static final VoxelShape BOTTOM_OUTLINE_SHAPE = VoxelShapes.union(NORMAL_OUTLINE_SHAPE, new VoxelShape[] { COLLISION_SHAPE, VoxelShapes.createHorizontalFacingShapeMap(Block.createCuboidZShape(16.0D, 0.0D, 2.0D, 0.0D, 2.0D)).values().stream().reduce(VoxelShapes.empty(), VoxelShapes::union) });
/*     */   private static final VoxelShape OUTLINE_SHAPE = VoxelShapes.fullCube().offset(0.0D, -1.0D, 0.0D).simplify();
/*     */   public static final int MAX_DISTANCE = 7;
/*     */   public static final IntProperty DISTANCE = Properties.DISTANCE_0_7;
/*     */   public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED;
/*     */   public static final BooleanProperty BOTTOM = Properties.BOTTOM;
/*     */   
/*     */   public MapCodec<ScaffoldingBlock> getCodec() {
/*  50 */     return CODEC;
/*     */   }
/*     */   
/*     */   public ScaffoldingBlock(AbstractBlock.Settings settings) {
/*  54 */     super(settings);
/*  55 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)DISTANCE, Integer.valueOf(7))).with((Property)WATERLOGGED, Boolean.valueOf(false))).with((Property)BOTTOM, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/*  60 */     builder.add(new Property[] { (Property)DISTANCE, (Property)WATERLOGGED, (Property)BOTTOM });
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  65 */     if (!context.isHolding(state.getBlock().asItem())) {
/*  66 */       return ((Boolean)state.get((Property)BOTTOM)).booleanValue() ? BOTTOM_OUTLINE_SHAPE : NORMAL_OUTLINE_SHAPE;
/*     */     }
/*  68 */     return VoxelShapes.fullCube();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected VoxelShape getRaycastShape(BlockState state, BlockView world, BlockPos pos) {
/*  74 */     return VoxelShapes.fullCube();
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canReplace(BlockState state, ItemPlacementContext context) {
/*  79 */     return context.getStack().isOf(asItem());
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  84 */     BlockPos blockPos = ctx.getBlockPos();
/*  85 */     World world = ctx.getWorld();
/*  86 */     int i = calculateDistance((BlockView)world, blockPos);
/*  87 */     return (BlockState)((BlockState)((BlockState)getDefaultState()
/*  88 */       .with((Property)WATERLOGGED, Boolean.valueOf((world.getFluidState(blockPos).getFluid() == Fluids.WATER))))
/*  89 */       .with((Property)DISTANCE, Integer.valueOf(i)))
/*  90 */       .with((Property)BOTTOM, Boolean.valueOf(shouldBeBottom((BlockView)world, blockPos, i)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
/*  95 */     if (!world.isClient) {
/*  96 */       world.scheduleBlockTick(pos, this, 1);
/*     */     }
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
/* 111 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/* 112 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*     */     }
/*     */     
/* 115 */     if (!world.isClient()) {
/* 116 */       tickView.scheduleBlockTick(pos, this, 1);
/*     */     }
/*     */     
/* 119 */     return state;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 124 */     int i = calculateDistance((BlockView)world, pos);
/* 125 */     BlockState blockState = (BlockState)((BlockState)state.with((Property)DISTANCE, Integer.valueOf(i))).with((Property)BOTTOM, Boolean.valueOf(shouldBeBottom((BlockView)world, pos, i)));
/* 126 */     if (((Integer)blockState.get((Property)DISTANCE)).intValue() == 7) {
/* 127 */       if (((Integer)state.get((Property)DISTANCE)).intValue() == 7) {
/* 128 */         FallingBlockEntity.spawnFromBlock((World)world, pos, blockState);
/*     */       } else {
/* 130 */         world.breakBlock(pos, true);
/*     */       } 
/* 132 */     } else if (state != blockState) {
/* 133 */       world.setBlockState(pos, blockState, 3);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/* 139 */     return (calculateDistance((BlockView)world, pos) < 7);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 144 */     if (context.isPlacement())
/* 145 */       return VoxelShapes.empty(); 
/* 146 */     if (!context.isAbove(VoxelShapes.fullCube(), pos, true) || context.isDescending())
/*     */     {
/*     */       
/* 149 */       return (((Integer)state.get((Property)DISTANCE)).intValue() != 0 && ((Boolean)state.get((Property)BOTTOM)).booleanValue() && context.isAbove(OUTLINE_SHAPE, pos, true)) ? COLLISION_SHAPE : VoxelShapes.empty();
/*     */     }
/*     */     return NORMAL_OUTLINE_SHAPE;
/*     */   }
/*     */   
/*     */   protected FluidState getFluidState(BlockState state) {
/* 155 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
/*     */   }
/*     */   
/*     */   private boolean shouldBeBottom(BlockView world, BlockPos pos, int distance) {
/* 159 */     return (distance > 0 && !world.getBlockState(pos.down()).isOf(this));
/*     */   }
/*     */   
/*     */   public static int calculateDistance(BlockView world, BlockPos pos) {
/* 163 */     BlockPos.Mutable mutable = pos.mutableCopy().move(Direction.DOWN);
/* 164 */     BlockState blockState = world.getBlockState((BlockPos)mutable);
/* 165 */     int i = 7;
/* 166 */     if (blockState.isOf(Blocks.SCAFFOLDING)) {
/* 167 */       i = ((Integer)blockState.get((Property)DISTANCE)).intValue();
/* 168 */     } else if (blockState.isSideSolidFullSquare(world, (BlockPos)mutable, Direction.UP)) {
/* 169 */       return 0;
/*     */     } 
/*     */     
/* 172 */     for (Direction direction : Direction.Type.HORIZONTAL) {
/* 173 */       BlockState blockState2 = world.getBlockState((BlockPos)mutable.set((Vec3i)pos, direction));
/* 174 */       if (!blockState2.isOf(Blocks.SCAFFOLDING))
/* 175 */         continue;  i = Math.min(i, ((Integer)blockState2.get((Property)DISTANCE)).intValue() + 1);
/* 176 */       if (i == 1) {
/*     */         break;
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 182 */     return i;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\ScaffoldingBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */