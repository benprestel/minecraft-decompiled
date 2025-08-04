/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.particle.ParticleUtil;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.BooleanProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.intprovider.UniformIntProvider;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.BlockView;
/*     */ import net.minecraft.world.Heightmap;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.block.OrientationHelper;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ 
/*     */ public class LightningRodBlock
/*     */   extends RodBlock
/*     */   implements Waterloggable
/*     */ {
/*     */   public static final MapCodec<LightningRodBlock> CODEC = createCodec(LightningRodBlock::new);
/*     */   public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED;
/*     */   public static final BooleanProperty POWERED = Properties.POWERED;
/*     */   private static final int SCHEDULED_TICK_DELAY = 8;
/*     */   public static final int MAX_REDIRECT_DISTANCE = 128;
/*     */   private static final int field_31191 = 200;
/*     */   
/*     */   public MapCodec<LightningRodBlock> getCodec() {
/*  40 */     return CODEC;
/*     */   }
/*     */   
/*     */   public LightningRodBlock(AbstractBlock.Settings settings) {
/*  44 */     super(settings);
/*  45 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)FACING, (Comparable)Direction.UP)).with((Property)WATERLOGGED, Boolean.valueOf(false))).with((Property)POWERED, Boolean.valueOf(false)));
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  50 */     FluidState fluidState = ctx.getWorld().getFluidState(ctx.getBlockPos());
/*  51 */     boolean bl = (fluidState.getFluid() == Fluids.WATER);
/*  52 */     return (BlockState)((BlockState)getDefaultState().with((Property)FACING, (Comparable)ctx.getSide())).with((Property)WATERLOGGED, Boolean.valueOf(bl));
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
/*  66 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/*  67 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*     */     }
/*     */     
/*  70 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   protected FluidState getFluidState(BlockState state) {
/*  75 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/*  80 */     return ((Boolean)state.get((Property)POWERED)).booleanValue() ? 15 : 0;
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getStrongRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/*  85 */     return (((Boolean)state.get((Property)POWERED)).booleanValue() && state.get((Property)FACING) == direction) ? 15 : 0;
/*     */   }
/*     */   
/*     */   public void setPowered(BlockState state, World world, BlockPos pos) {
/*  89 */     world.setBlockState(pos, (BlockState)state.with((Property)POWERED, Boolean.valueOf(true)), 3);
/*  90 */     updateNeighbors(state, world, pos);
/*  91 */     world.scheduleBlockTick(pos, this, 8);
/*  92 */     world.syncWorldEvent(3002, pos, ((Direction)state.get((Property)FACING)).getAxis().ordinal());
/*     */   }
/*     */   
/*     */   private void updateNeighbors(BlockState state, World world, BlockPos pos) {
/*  96 */     Direction direction = ((Direction)state.get((Property)FACING)).getOpposite();
/*  97 */     world.updateNeighborsAlways(pos.offset(direction), this, OrientationHelper.getEmissionOrientation(world, direction, null));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 102 */     world.setBlockState(pos, (BlockState)state.with((Property)POWERED, Boolean.valueOf(false)), 3);
/* 103 */     updateNeighbors(state, (World)world, pos);
/*     */   }
/*     */ 
/*     */   
/*     */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/* 108 */     if (!world.isThundering() || world.random
/* 109 */       .nextInt(200) > world.getTime() % 200L || pos
/* 110 */       .getY() != world.getTopY(Heightmap.Type.WORLD_SURFACE, pos.getX(), pos.getZ()) - 1)
/* 111 */       return;  ParticleUtil.spawnParticle(((Direction)state.get((Property)FACING)).getAxis(), world, pos, 0.125D, (ParticleEffect)ParticleTypes.ELECTRIC_SPARK, UniformIntProvider.create(1, 2));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void onStateReplaced(BlockState state, ServerWorld world, BlockPos pos, boolean moved) {
/* 117 */     if (((Boolean)state.get((Property)POWERED)).booleanValue()) {
/* 118 */       updateNeighbors(state, (World)world, pos);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
/* 124 */     if (state.isOf(oldState.getBlock()))
/* 125 */       return;  if (((Boolean)state.get((Property)POWERED)).booleanValue() && !world.getBlockTickScheduler().isQueued(pos, this)) {
/* 126 */       world.setBlockState(pos, (BlockState)state.with((Property)POWERED, Boolean.valueOf(false)), 18);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 133 */     builder.add(new Property[] { (Property)FACING, (Property)POWERED, (Property)WATERLOGGED });
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean emitsRedstonePower(BlockState state) {
/* 138 */     return true;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\LightningRodBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */