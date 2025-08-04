/*     */ package net.minecraft.block;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import net.minecraft.block.enums.RailShape;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.BlockMirror;
/*     */ import net.minecraft.util.BlockRotation;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.block.WireOrientation;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class AbstractRailBlock extends Block implements Waterloggable {
/*     */   public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED;
/*     */   private static final VoxelShape STRAIGHT_SHAPE = Block.createColumnShape(16.0D, 0.0D, 2.0D);
/*     */   private static final VoxelShape ASCENDING_SHAPE = Block.createColumnShape(16.0D, 0.0D, 8.0D);
/*     */   private final boolean forbidCurves;
/*     */   
/*     */   public static boolean isRail(World world, BlockPos pos) {
/*  33 */     return isRail(world.getBlockState(pos));
/*     */   }
/*     */   
/*     */   public static boolean isRail(BlockState state) {
/*  37 */     return (state.isIn(BlockTags.RAILS) && state.getBlock() instanceof AbstractRailBlock);
/*     */   }
/*     */   
/*     */   protected AbstractRailBlock(boolean forbidCurves, AbstractBlock.Settings settings) {
/*  41 */     super(settings);
/*  42 */     this.forbidCurves = forbidCurves;
/*     */   }
/*     */ 
/*     */   
/*     */   protected abstract MapCodec<? extends AbstractRailBlock> getCodec();
/*     */   
/*     */   public boolean cannotMakeCurves() {
/*  49 */     return this.forbidCurves;
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  54 */     return ((RailShape)state.get(getShapeProperty())).isAscending() ? ASCENDING_SHAPE : STRAIGHT_SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/*  59 */     return hasTopRim((BlockView)world, pos.down());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
/*  64 */     if (oldState.isOf(state.getBlock()))
/*  65 */       return;  updateCurves(state, world, pos, notify);
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState updateCurves(BlockState state, World world, BlockPos pos, boolean notify) {
/*  70 */     state = updateBlockState(world, pos, state, true);
/*  71 */     if (this.forbidCurves) {
/*  72 */       world.updateNeighbor(state, pos, this, null, notify);
/*     */     }
/*     */     
/*  75 */     return state;
/*     */   }
/*     */ 
/*     */   
/*     */   protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, @Nullable WireOrientation wireOrientation, boolean notify) {
/*  80 */     if (world.isClient || !world.getBlockState(pos).isOf(this))
/*  81 */       return;  RailShape railShape = (RailShape)state.get(getShapeProperty());
/*  82 */     if (shouldDropRail(pos, world, railShape)) {
/*  83 */       dropStacks(state, world, pos);
/*  84 */       world.removeBlock(pos, notify);
/*     */     } else {
/*  86 */       updateBlockState(state, world, pos, sourceBlock);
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
/*     */   private static boolean shouldDropRail(BlockPos pos, World world, RailShape shape) {
/*  99 */     if (!hasTopRim((BlockView)world, pos.down())) {
/* 100 */       return true;
/*     */     }
/* 102 */     switch (null.field_11372[shape.ordinal()]) {
/*     */       case 1:
/* 104 */         return !hasTopRim((BlockView)world, pos.east());
/*     */       case 2:
/* 106 */         return !hasTopRim((BlockView)world, pos.west());
/*     */       case 3:
/* 108 */         return !hasTopRim((BlockView)world, pos.north());
/*     */       case 4:
/* 110 */         return !hasTopRim((BlockView)world, pos.south());
/*     */     } 
/* 112 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void updateBlockState(BlockState state, World world, BlockPos pos, Block neighbor) {}
/*     */ 
/*     */   
/*     */   protected BlockState updateBlockState(World world, BlockPos pos, BlockState state, boolean forceUpdate) {
/* 121 */     if (world.isClient) {
/* 122 */       return state;
/*     */     }
/* 124 */     RailShape railShape = (RailShape)state.get(getShapeProperty());
/* 125 */     return (new RailPlacementHelper(world, pos, state)).updateBlockState(world.isReceivingRedstonePower(pos), forceUpdate, railShape).getBlockState();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) {
/* 131 */     if (moved)
/* 132 */       return;  if (((RailShape)state.get(getShapeProperty())).isAscending()) {
/* 133 */       world.updateNeighbors(pos.up(), this);
/*     */     }
/*     */     
/* 136 */     if (this.forbidCurves) {
/* 137 */       world.updateNeighbors(pos, this);
/* 138 */       world.updateNeighbors(pos.down(), this);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 145 */     FluidState fluidState = ctx.getWorld().getFluidState(ctx.getBlockPos());
/* 146 */     boolean bl = (fluidState.getFluid() == Fluids.WATER);
/* 147 */     BlockState blockState = getDefaultState();
/* 148 */     Direction direction = ctx.getHorizontalPlayerFacing();
/* 149 */     boolean bl2 = (direction == Direction.EAST || direction == Direction.WEST);
/* 150 */     return (BlockState)((BlockState)blockState.with(getShapeProperty(), bl2 ? (Comparable)RailShape.EAST_WEST : (Comparable)RailShape.NORTH_SOUTH)).with((Property)WATERLOGGED, Boolean.valueOf(bl));
/*     */   }
/*     */   
/*     */   public abstract Property<RailShape> getShapeProperty();
/*     */   
/*     */   protected RailShape rotateShape(RailShape shape, BlockRotation rotation) {
/* 156 */     switch (null.field_11371[rotation.ordinal()]) {
/*     */       case 1:
/* 158 */         switch (null.field_11372[shape.ordinal()]) { default: throw new MatchException(null, null);
/*     */           
/*     */           case 5:
/*     */           
/*     */           
/*     */           case 6:
/*     */           
/*     */           
/*     */           case 1:
/*     */           
/*     */           case 2:
/*     */           
/*     */           case 3:
/*     */           
/*     */           case 4:
/*     */           
/*     */           case 7:
/*     */           
/*     */           case 8:
/*     */           
/*     */           case 9:
/*     */           
/*     */           case 10:
/*     */             break; }
/*     */       
/*     */       case 2:
/* 184 */         switch (null.field_11372[shape.ordinal()]) { default: throw new MatchException(null, null);
/*     */           
/*     */           case 5:
/*     */           
/*     */           
/*     */           case 6:
/*     */           
/*     */           
/*     */           case 1:
/*     */           
/*     */           case 2:
/*     */           
/*     */           case 3:
/*     */           
/*     */           case 4:
/*     */           
/*     */           case 7:
/*     */           
/*     */           case 8:
/*     */           
/*     */           case 9:
/*     */           
/*     */           case 10:
/*     */             break; }
/*     */       
/*     */       case 3:
/* 210 */         switch (null.field_11372[shape.ordinal()]) { default: throw new MatchException(null, null);
/*     */           
/*     */           case 5:
/*     */           
/*     */           
/*     */           case 6:
/*     */           
/*     */           case 1:
/*     */           
/*     */           case 2:
/*     */           
/*     */           case 3:
/*     */           
/*     */           case 4:
/*     */           
/*     */           case 7:
/*     */           
/*     */           case 8:
/*     */           
/*     */           case 9:
/*     */           
/*     */           case 10:
/*     */             break; }
/*     */       
/*     */     } 
/* 235 */     return shape;
/*     */   }
/*     */ 
/*     */   
/*     */   protected RailShape mirrorShape(RailShape shape, BlockMirror mirror) {
/* 240 */     switch (null.field_11370[mirror.ordinal()]) {
/*     */       case 1:
/* 242 */         switch (null.field_11372[shape.ordinal()]) {
/*     */           case 3:
/*     */           
/*     */           
/*     */           case 4:
/*     */           
/*     */           
/*     */           case 7:
/*     */           
/*     */           
/*     */           case 8:
/*     */           
/*     */           
/*     */           case 9:
/*     */           
/*     */           
/*     */           case 10:
/*     */           
/*     */         } 
/*     */       case 2:
/* 262 */         switch (null.field_11372[shape.ordinal()]) {
/*     */           case 1:
/*     */           
/*     */           
/*     */           case 2:
/*     */           
/*     */           
/*     */           case 7:
/*     */           
/*     */           
/*     */           case 8:
/*     */           
/*     */           
/*     */           case 9:
/*     */           
/*     */           
/*     */           case 10:
/*     */           
/*     */         } 
/*     */       
/*     */     } 
/* 283 */     return shape;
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
/*     */   protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/* 298 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/* 299 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*     */     }
/*     */     
/* 302 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected FluidState getFluidState(BlockState state) {
/* 307 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\AbstractRailBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */