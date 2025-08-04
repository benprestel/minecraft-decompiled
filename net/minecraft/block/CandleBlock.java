/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
/*     */ import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
/*     */ import java.util.List;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.ToIntFunction;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.IntProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.ActionResult;
/*     */ import net.minecraft.util.Hand;
/*     */ import net.minecraft.util.Util;
/*     */ import net.minecraft.util.hit.BlockHitResult;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3d;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ 
/*     */ public class CandleBlock
/*     */   extends AbstractCandleBlock
/*     */   implements Waterloggable
/*     */ {
/*  40 */   public static final MapCodec<CandleBlock> CODEC = createCodec(CandleBlock::new); public static final int field_31050 = 1; public static final int MAX_CANDLE_AMOUNT = 4; public static final IntProperty CANDLES = Properties.CANDLES; public static final BooleanProperty LIT = AbstractCandleBlock.LIT; public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED; public static final ToIntFunction<BlockState> STATE_TO_LUMINANCE; private static final Int2ObjectMap<List<Vec3d>> CANDLES_TO_PARTICLE_OFFSETS; private static final VoxelShape[] SHAPES_BY_CANDLES = new VoxelShape[] { Block.createColumnShape(2.0D, 0.0D, 6.0D), Block.createCuboidShape(5.0D, 0.0D, 6.0D, 11.0D, 6.0D, 9.0D), Block.createCuboidShape(5.0D, 0.0D, 6.0D, 10.0D, 6.0D, 11.0D), Block.createCuboidShape(5.0D, 0.0D, 5.0D, 11.0D, 6.0D, 10.0D) }; static { STATE_TO_LUMINANCE = (state -> ((Boolean)state.get((Property)LIT)).booleanValue() ? (3 * ((Integer)state.get((Property)CANDLES)).intValue()) : 0); CANDLES_TO_PARTICLE_OFFSETS = (Int2ObjectMap<List<Vec3d>>)Util.make(new Int2ObjectOpenHashMap(4), int2ObjectOpenHashMap -> {
/*     */           float f = 0.0625F;
/*     */           int2ObjectOpenHashMap.put(1, List.of((new Vec3d(8.0D, 8.0D, 8.0D)).multiply(0.0625D)));
/*     */           int2ObjectOpenHashMap.put(2, List.of((new Vec3d(6.0D, 7.0D, 8.0D)).multiply(0.0625D), (new Vec3d(10.0D, 8.0D, 7.0D)).multiply(0.0625D)));
/*     */           int2ObjectOpenHashMap.put(3, List.of((new Vec3d(8.0D, 5.0D, 10.0D)).multiply(0.0625D), (new Vec3d(6.0D, 7.0D, 8.0D)).multiply(0.0625D), (new Vec3d(9.0D, 8.0D, 7.0D)).multiply(0.0625D)));
/*     */           int2ObjectOpenHashMap.put(4, List.of((new Vec3d(7.0D, 5.0D, 9.0D)).multiply(0.0625D), (new Vec3d(10.0D, 7.0D, 9.0D)).multiply(0.0625D), (new Vec3d(6.0D, 7.0D, 6.0D)).multiply(0.0625D), (new Vec3d(9.0D, 8.0D, 6.0D)).multiply(0.0625D)));
/*     */         }); }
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
/*     */   public MapCodec<CandleBlock> getCodec() {
/*  70 */     return CODEC;
/*     */   }
/*     */   
/*     */   public CandleBlock(AbstractBlock.Settings settings) {
/*  74 */     super(settings);
/*  75 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)CANDLES, Integer.valueOf(1))).with((Property)LIT, Boolean.valueOf(false))).with((Property)WATERLOGGED, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
/*  80 */     if (stack.isEmpty() && (player.getAbilities()).allowModifyWorld && ((Boolean)state.get((Property)LIT)).booleanValue()) {
/*  81 */       extinguish(player, state, (WorldAccess)world, pos);
/*  82 */       return (ActionResult)ActionResult.SUCCESS;
/*     */     } 
/*  84 */     return super.onUseWithItem(stack, state, world, pos, player, hand, hit);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean canReplace(BlockState state, ItemPlacementContext context) {
/*  90 */     if (!context.shouldCancelInteraction() && context.getStack().getItem() == asItem() && ((Integer)state.get((Property)CANDLES)).intValue() < 4)
/*  91 */       return true; 
/*  92 */     return super.canReplace(state, context);
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  97 */     BlockState blockState = ctx.getWorld().getBlockState(ctx.getBlockPos());
/*  98 */     if (blockState.isOf(this)) {
/*  99 */       return (BlockState)blockState.cycle((Property)CANDLES);
/*     */     }
/* 101 */     FluidState fluidState = ctx.getWorld().getFluidState(ctx.getBlockPos());
/* 102 */     boolean bl = (fluidState.getFluid() == Fluids.WATER);
/* 103 */     return (BlockState)super.getPlacementState(ctx).with((Property)WATERLOGGED, Boolean.valueOf(bl));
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
/* 118 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/* 119 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*     */     }
/*     */     
/* 122 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected FluidState getFluidState(BlockState state) {
/* 127 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 132 */     return SHAPES_BY_CANDLES[((Integer)state.get((Property)CANDLES)).intValue() - 1];
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 137 */     builder.add(new Property[] { (Property)CANDLES, (Property)LIT, (Property)WATERLOGGED });
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean tryFillWithFluid(WorldAccess world, BlockPos pos, BlockState state, FluidState fluidState) {
/* 142 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue() || fluidState.getFluid() != Fluids.WATER)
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
/* 153 */       return false; }  BlockState blockState = (BlockState)state.with((Property)WATERLOGGED, Boolean.valueOf(true)); if (((Boolean)state.get((Property)LIT)).booleanValue()) {
/*     */       extinguish((PlayerEntity)null, blockState, world, pos);
/*     */     } else {
/*     */       world.setBlockState(pos, blockState, 3);
/*     */     }  world.scheduleFluidTick(pos, fluidState.getFluid(), fluidState.getFluid().getTickRate((WorldView)world));
/* 158 */     return true; } public static boolean canBeLit(BlockState state) { return (state.isIn(BlockTags.CANDLES, statex -> (statex.contains((Property)LIT) && statex.contains((Property)WATERLOGGED))) && !((Boolean)state.get((Property)LIT)).booleanValue() && !((Boolean)state.get((Property)WATERLOGGED)).booleanValue()); }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected Iterable<Vec3d> getParticleOffsets(BlockState state) {
/* 165 */     return (Iterable<Vec3d>)CANDLES_TO_PARTICLE_OFFSETS.get(((Integer)state.get((Property)CANDLES)).intValue());
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isNotLit(BlockState state) {
/* 170 */     return (!((Boolean)state.get((Property)WATERLOGGED)).booleanValue() && super.isNotLit(state));
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/* 175 */     return Block.sideCoversSmallSquare(world, pos.down(), Direction.UP);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\CandleBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */