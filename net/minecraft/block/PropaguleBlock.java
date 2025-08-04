/*     */ package net.minecraft.block;
/*     */ import com.mojang.datafixers.kinds.App;
/*     */ import com.mojang.datafixers.kinds.Applicative;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import com.mojang.serialization.codecs.RecordCodecBuilder;
/*     */ import java.util.function.BiFunction;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ 
/*     */ public class PropaguleBlock extends SaplingBlock implements Waterloggable {
/*  25 */   public static final IntProperty AGE = Properties.AGE_4; public static final MapCodec<PropaguleBlock> CODEC; public static final int field_37589 = 4; private static final int[] MIN_Y_BY_AGE = new int[] { 13, 10, 7, 3, 0 }; private static final VoxelShape[] SHAPES_BY_AGE; static { CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group((App)SaplingGenerator.CODEC.fieldOf("tree").forGetter(()), (App)createSettingsCodec()).apply((Applicative)instance, PropaguleBlock::new)); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  31 */   private static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED; public static final BooleanProperty HANGING = Properties.HANGING; static { SHAPES_BY_AGE = Block.createShapeArray(4, age -> Block.createColumnShape(2.0D, MIN_Y_BY_AGE[age], 16.0D)); }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MapCodec<PropaguleBlock> getCodec() {
/*  37 */     return CODEC;
/*     */   }
/*     */   
/*     */   public PropaguleBlock(SaplingGenerator saplingGenerator, AbstractBlock.Settings settings) {
/*  41 */     super(saplingGenerator, settings);
/*  42 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)STAGE, Integer.valueOf(0))).with((Property)AGE, Integer.valueOf(0))).with((Property)WATERLOGGED, Boolean.valueOf(false))).with((Property)HANGING, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/*  47 */     builder.add(new Property[] { (Property)STAGE }).add(new Property[] { (Property)AGE }).add(new Property[] { (Property)WATERLOGGED }).add(new Property[] { (Property)HANGING });
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
/*  52 */     return (super.canPlantOnTop(floor, world, pos) || floor.isOf(Blocks.CLAY));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  58 */     FluidState fluidState = ctx.getWorld().getFluidState(ctx.getBlockPos());
/*  59 */     boolean bl = (fluidState.getFluid() == Fluids.WATER);
/*  60 */     return (BlockState)((BlockState)super.getPlacementState(ctx).with((Property)WATERLOGGED, Boolean.valueOf(bl))).with((Property)AGE, Integer.valueOf(4));
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  65 */     int i = ((Boolean)state.get((Property)HANGING)).booleanValue() ? ((Integer)state.get((Property)AGE)).intValue() : 4;
/*  66 */     return SHAPES_BY_AGE[i].offset(state.getModelOffset(pos));
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/*  71 */     return isHanging(state) ? world.getBlockState(pos.up()).isOf(Blocks.MANGROVE_LEAVES) : super.canPlaceAt(state, world, pos);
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
/*  85 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/*  86 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*     */     }
/*     */     
/*  89 */     if (direction == Direction.UP && !state.canPlaceAt(world, pos))
/*  90 */       return Blocks.AIR.getDefaultState(); 
/*  91 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected FluidState getFluidState(BlockState state) {
/*  96 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 101 */     if (!isHanging(state)) {
/* 102 */       if (random.nextInt(7) == 0)
/* 103 */         generate(world, pos, state, random); 
/*     */       return;
/*     */     } 
/* 106 */     if (!isFullyGrown(state)) {
/* 107 */       world.setBlockState(pos, (BlockState)state.cycle((Property)AGE), 2);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
/* 114 */     return (!isHanging(state) || !isFullyGrown(state));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 119 */     return isHanging(state) ? (!isFullyGrown(state)) : super.canGrow(world, random, pos, state);
/*     */   }
/*     */ 
/*     */   
/*     */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 124 */     if (isHanging(state) && !isFullyGrown(state)) {
/* 125 */       world.setBlockState(pos, (BlockState)state.cycle((Property)AGE), 2);
/*     */     } else {
/* 127 */       super.grow(world, random, pos, state);
/*     */     } 
/*     */   }
/*     */   
/*     */   private static boolean isHanging(BlockState state) {
/* 132 */     return ((Boolean)state.get((Property)HANGING)).booleanValue();
/*     */   }
/*     */   
/*     */   private static boolean isFullyGrown(BlockState state) {
/* 136 */     return (((Integer)state.get((Property)AGE)).intValue() == 4);
/*     */   }
/*     */   
/*     */   public static BlockState getDefaultHangingState() {
/* 140 */     return getHangingState(0);
/*     */   }
/*     */   
/*     */   public static BlockState getHangingState(int age) {
/* 144 */     return (BlockState)((BlockState)Blocks.MANGROVE_PROPAGULE.getDefaultState().with((Property)HANGING, Boolean.valueOf(true))).with((Property)AGE, Integer.valueOf(age));
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\PropaguleBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */