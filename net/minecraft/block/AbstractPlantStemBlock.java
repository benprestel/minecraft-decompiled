/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.IntProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.util.shape.VoxelShape;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ 
/*     */ public abstract class AbstractPlantStemBlock extends AbstractPlantPartBlock implements Fertilizable {
/*     */   public static final IntProperty AGE = Properties.AGE_25;
/*     */   
/*     */   protected AbstractPlantStemBlock(AbstractBlock.Settings settings, Direction growthDirection, VoxelShape outlineShape, boolean tickWater, double growthChance) {
/*  23 */     super(settings, growthDirection, outlineShape, tickWater);
/*  24 */     this.growthChance = growthChance;
/*  25 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)AGE, Integer.valueOf(0)));
/*     */   }
/*     */ 
/*     */   
/*     */   public static final int MAX_AGE = 25;
/*     */ 
/*     */   
/*     */   public BlockState getRandomGrowthState(Random random) {
/*  33 */     return (BlockState)getDefaultState().with((Property)AGE, Integer.valueOf(random.nextInt(25)));
/*     */   }
/*     */   private final double growthChance;
/*     */   protected abstract MapCodec<? extends AbstractPlantStemBlock> getCodec();
/*     */   protected boolean hasRandomTicks(BlockState state) {
/*  38 */     return (((Integer)state.get((Property)AGE)).intValue() < 25);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/*  43 */     if (((Integer)state.get((Property)AGE)).intValue() < 25 && random.nextDouble() < this.growthChance) {
/*  44 */       BlockPos blockPos = pos.offset(this.growthDirection);
/*  45 */       if (chooseStemState(world.getBlockState(blockPos))) {
/*  46 */         world.setBlockState(blockPos, age(state, world.random));
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   protected BlockState age(BlockState state, Random random) {
/*  52 */     return (BlockState)state.cycle((Property)AGE);
/*     */   }
/*     */   
/*     */   public BlockState withMaxAge(BlockState state) {
/*  56 */     return (BlockState)state.with((Property)AGE, Integer.valueOf(25));
/*     */   }
/*     */   
/*     */   public boolean hasMaxAge(BlockState state) {
/*  60 */     return (((Integer)state.get((Property)AGE)).intValue() == 25);
/*     */   }
/*     */   
/*     */   protected BlockState copyState(BlockState from, BlockState to) {
/*  64 */     return to;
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
/*  78 */     if (direction == this.growthDirection.getOpposite()) {
/*  79 */       if (!state.canPlaceAt(world, pos)) {
/*  80 */         tickView.scheduleBlockTick(pos, this, 1);
/*     */       } else {
/*  82 */         BlockState blockState = world.getBlockState(pos.offset(this.growthDirection));
/*  83 */         if (blockState.isOf(this) || blockState.isOf(getPlant())) {
/*  84 */           return copyState(state, getPlant().getDefaultState());
/*     */         }
/*     */       } 
/*     */     }
/*     */     
/*  89 */     if (direction == this.growthDirection && (neighborState.isOf(this) || neighborState.isOf(getPlant())))
/*     */     {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  96 */       return copyState(state, getPlant().getDefaultState()); } 
/*     */     if (this.tickWater)
/*     */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world)); 
/*     */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 102 */     builder.add(new Property[] { (Property)AGE });
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
/* 107 */     return chooseStemState(world.getBlockState(pos.offset(this.growthDirection)));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 112 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 117 */     BlockPos blockPos = pos.offset(this.growthDirection);
/* 118 */     int i = Math.min(((Integer)state.get((Property)AGE)).intValue() + 1, 25);
/* 119 */     int j = getGrowthLength(random);
/*     */     
/* 121 */     for (int k = 0; k < j && chooseStemState(world.getBlockState(blockPos)); k++) {
/* 122 */       world.setBlockState(blockPos, (BlockState)state.with((Property)AGE, Integer.valueOf(i)));
/* 123 */       blockPos = blockPos.offset(this.growthDirection);
/* 124 */       i = Math.min(i + 1, 25);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected abstract int getGrowthLength(Random paramRandom);
/*     */   
/*     */   protected abstract boolean chooseStemState(BlockState paramBlockState);
/*     */   
/*     */   protected AbstractPlantStemBlock getStem() {
/* 134 */     return this;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\AbstractPlantStemBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */