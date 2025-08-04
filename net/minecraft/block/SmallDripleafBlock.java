/*     */ package net.minecraft.block;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.enums.DoubleBlockHalf;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.tag.BlockTags;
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
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class SmallDripleafBlock extends TallPlantBlock implements Fertilizable, Waterloggable {
/*     */   public static final MapCodec<SmallDripleafBlock> CODEC = createCodec(SmallDripleafBlock::new);
/*     */   private static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED;
/*     */   
/*     */   public MapCodec<SmallDripleafBlock> getCodec() {
/*  36 */     return CODEC;
/*     */   }
/*     */   public static final EnumProperty<Direction> FACING = Properties.HORIZONTAL_FACING; private static final VoxelShape SHAPE = Block.createColumnShape(12.0D, 0.0D, 13.0D);
/*     */   public SmallDripleafBlock(AbstractBlock.Settings settings) {
/*  40 */     super(settings);
/*  41 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)HALF, (Comparable)DoubleBlockHalf.LOWER)).with((Property)WATERLOGGED, Boolean.valueOf(false))).with((Property)FACING, (Comparable)Direction.NORTH));
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  46 */     return SHAPE;
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
/*  51 */     return (floor.isIn(BlockTags.SMALL_DRIPLEAF_PLACEABLE) || (world.getFluidState(pos.up()).isEqualAndStill((Fluid)Fluids.WATER) && super.canPlantOnTop(floor, world, pos)));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  58 */     BlockState blockState = super.getPlacementState(ctx);
/*  59 */     if (blockState != null)
/*  60 */       return withWaterloggedState((WorldView)ctx.getWorld(), ctx.getBlockPos(), (BlockState)blockState.with((Property)FACING, (Comparable)ctx.getHorizontalPlayerFacing().getOpposite())); 
/*  61 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onPlaced(World world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack itemStack) {
/*  66 */     if (!world.isClient()) {
/*  67 */       BlockPos blockPos = pos.up();
/*     */       
/*  69 */       BlockState blockState = TallPlantBlock.withWaterloggedState((WorldView)world, blockPos, (BlockState)((BlockState)getDefaultState().with((Property)HALF, (Comparable)DoubleBlockHalf.UPPER)).with((Property)FACING, state.get((Property)FACING)));
/*     */       
/*  71 */       world.setBlockState(blockPos, blockState, 3);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected FluidState getFluidState(BlockState state) {
/*  77 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/*  82 */     if (state.get((Property)HALF) == DoubleBlockHalf.UPPER) {
/*  83 */       return super.canPlaceAt(state, world, pos);
/*     */     }
/*  85 */     BlockPos blockPos = pos.down();
/*  86 */     BlockState blockState = world.getBlockState(blockPos);
/*  87 */     return canPlantOnTop(blockState, (BlockView)world, blockPos);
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
/* 102 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/* 103 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*     */     }
/*     */     
/* 106 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 111 */     builder.add(new Property[] { (Property)HALF, (Property)WATERLOGGED, (Property)FACING });
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
/* 116 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 121 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 126 */     if (state.get((Property)TallPlantBlock.HALF) == DoubleBlockHalf.LOWER) {
/* 127 */       BlockPos blockPos = pos.up();
/* 128 */       world.setBlockState(blockPos, world.getFluidState(blockPos).getBlockState(), 18);
/* 129 */       BigDripleafBlock.grow((WorldAccess)world, random, pos, (Direction)state.get((Property)FACING));
/*     */     } else {
/* 131 */       BlockPos blockPos = pos.down();
/* 132 */       grow(world, random, blockPos, world.getBlockState(blockPos));
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState rotate(BlockState state, BlockRotation rotation) {
/* 138 */     return (BlockState)state.with((Property)FACING, (Comparable)rotation.rotate((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected BlockState mirror(BlockState state, BlockMirror mirror) {
/* 143 */     return state.rotate(mirror.getRotation((Direction)state.get((Property)FACING)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected float getVerticalModelOffsetMultiplier() {
/* 148 */     return 0.1F;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SmallDripleafBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */