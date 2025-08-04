/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.OptionalInt;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.particle.ParticleEffect;
/*     */ import net.minecraft.particle.ParticleTypes;
/*     */ import net.minecraft.particle.ParticleUtil;
/*     */ import net.minecraft.registry.tag.BlockTags;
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
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ 
/*     */ public abstract class LeavesBlock
/*     */   extends Block
/*     */   implements Waterloggable {
/*     */   public static final int MAX_DISTANCE = 7;
/*     */   public static final IntProperty DISTANCE = Properties.DISTANCE_1_7;
/*     */   public static final BooleanProperty PERSISTENT = Properties.PERSISTENT;
/*     */   
/*     */   public LeavesBlock(float leafParticleChance, AbstractBlock.Settings settings) {
/*  39 */     super(settings);
/*  40 */     this.leafParticleChance = leafParticleChance;
/*  41 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)DISTANCE, Integer.valueOf(7))).with((Property)PERSISTENT, Boolean.valueOf(false))).with((Property)WATERLOGGED, Boolean.valueOf(false)));
/*     */   }
/*     */   public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED; protected final float leafParticleChance; private static final int field_31112 = 1;
/*     */   public abstract MapCodec<? extends LeavesBlock> getCodec();
/*     */   protected VoxelShape getSidesShape(BlockState state, BlockView world, BlockPos pos) {
/*  46 */     return VoxelShapes.empty();
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasRandomTicks(BlockState state) {
/*  51 */     return (((Integer)state.get((Property)DISTANCE)).intValue() == 7 && !((Boolean)state.get((Property)PERSISTENT)).booleanValue());
/*     */   }
/*     */ 
/*     */   
/*     */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  56 */     if (shouldDecay(state)) {
/*  57 */       dropStacks(state, (World)world, pos);
/*  58 */       world.removeBlock(pos, false);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected boolean shouldDecay(BlockState state) {
/*  63 */     return (!((Boolean)state.get((Property)PERSISTENT)).booleanValue() && ((Integer)state.get((Property)DISTANCE)).intValue() == 7);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  68 */     world.setBlockState(pos, updateDistanceFromLogs(state, (WorldAccess)world, pos), 3);
/*     */   }
/*     */ 
/*     */   
/*     */   protected int getOpacity(BlockState state) {
/*  73 */     return 1;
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
/*  87 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/*  88 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*     */     }
/*     */     
/*  91 */     int i = getDistanceFromLog(neighborState) + 1;
/*  92 */     if (i != 1 || ((Integer)state.get((Property)DISTANCE)).intValue() != i) {
/*  93 */       tickView.scheduleBlockTick(pos, this, 1);
/*     */     }
/*     */     
/*  96 */     return state;
/*     */   }
/*     */   
/*     */   private static BlockState updateDistanceFromLogs(BlockState state, WorldAccess world, BlockPos pos) {
/* 100 */     int i = 7;
/* 101 */     BlockPos.Mutable mutable = new BlockPos.Mutable();
/*     */     
/* 103 */     for (Direction direction : Direction.values()) {
/* 104 */       mutable.set((Vec3i)pos, direction);
/* 105 */       i = Math.min(i, getDistanceFromLog(world.getBlockState((BlockPos)mutable)) + 1);
/* 106 */       if (i == 1) {
/*     */         break;
/*     */       }
/*     */     } 
/*     */     
/* 111 */     return (BlockState)state.with((Property)DISTANCE, Integer.valueOf(i));
/*     */   }
/*     */   
/*     */   private static int getDistanceFromLog(BlockState state) {
/* 115 */     return getOptionalDistanceFromLog(state).orElse(7);
/*     */   }
/*     */   
/*     */   public static OptionalInt getOptionalDistanceFromLog(BlockState state) {
/* 119 */     if (state.isIn(BlockTags.LOGS)) {
/* 120 */       return OptionalInt.of(0);
/*     */     }
/* 122 */     return state.contains((Property)DISTANCE) ? OptionalInt.of(((Integer)state.get((Property)DISTANCE)).intValue()) : OptionalInt.empty();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected FluidState getFluidState(BlockState state) {
/* 128 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
/*     */   }
/*     */ 
/*     */   
/*     */   public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
/* 133 */     super.randomDisplayTick(state, world, pos, random);
/* 134 */     BlockPos blockPos = pos.down();
/* 135 */     BlockState blockState = world.getBlockState(blockPos);
/* 136 */     spawnWaterParticle(world, pos, random, blockState, blockPos);
/* 137 */     spawnLeafParticle(world, pos, random, blockState, blockPos);
/*     */   }
/*     */   
/*     */   private static void spawnWaterParticle(World world, BlockPos pos, Random random, BlockState state, BlockPos posBelow) {
/* 141 */     if (!world.hasRain(pos.up()))
/* 142 */       return;  if (random.nextInt(15) != 1)
/* 143 */       return;  if (state.isOpaque() && state.isSideSolidFullSquare((BlockView)world, posBelow, Direction.UP))
/* 144 */       return;  ParticleUtil.spawnParticle(world, pos, random, (ParticleEffect)ParticleTypes.DRIPPING_WATER);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void spawnLeafParticle(World world, BlockPos pos, Random random, BlockState state, BlockPos posBelow) {
/* 151 */     if (random.nextFloat() >= this.leafParticleChance)
/* 152 */       return;  if (isFaceFullSquare(state.getCollisionShape((BlockView)world, posBelow), Direction.UP))
/* 153 */       return;  spawnLeafParticle(world, pos, random);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected abstract void spawnLeafParticle(World paramWorld, BlockPos paramBlockPos, Random paramRandom);
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 162 */     builder.add(new Property[] { (Property)DISTANCE, (Property)PERSISTENT, (Property)WATERLOGGED });
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 167 */     FluidState fluidState = ctx.getWorld().getFluidState(ctx.getBlockPos());
/* 168 */     BlockState blockState = (BlockState)((BlockState)getDefaultState().with((Property)PERSISTENT, Boolean.valueOf(true))).with((Property)WATERLOGGED, Boolean.valueOf((fluidState.getFluid() == Fluids.WATER)));
/* 169 */     return updateDistanceFromLogs(blockState, (WorldAccess)ctx.getWorld(), ctx.getBlockPos());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\LeavesBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */