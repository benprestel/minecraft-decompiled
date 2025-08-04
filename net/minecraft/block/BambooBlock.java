/*     */ package net.minecraft.block;
/*     */ 
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.enums.BambooLeaves;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.server.world.ServerWorld;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.IntProperty;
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
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BambooBlock
/*     */   extends Block
/*     */   implements Fertilizable
/*     */ {
/*     */   public static final MapCodec<BambooBlock> CODEC = createCodec(BambooBlock::new);
/*     */   private static final VoxelShape SMALL_LEAVES_SHAPE = Block.createColumnShape(6.0D, 0.0D, 16.0D);
/*     */   private static final VoxelShape LARGE_LEAVES_SHAPE = Block.createColumnShape(10.0D, 0.0D, 16.0D);
/*     */   private static final VoxelShape NO_LEAVES_SHAPE = Block.createColumnShape(3.0D, 0.0D, 16.0D);
/*     */   public static final IntProperty AGE = Properties.AGE_1;
/*     */   public static final EnumProperty<BambooLeaves> LEAVES = Properties.BAMBOO_LEAVES;
/*     */   
/*     */   public MapCodec<BambooBlock> getCodec() {
/*  40 */     return CODEC;
/*     */   }
/*     */   public static final IntProperty STAGE = Properties.STAGE; public static final int field_31000 = 16; public static final int field_31001 = 0; public static final int field_31002 = 1; public static final int field_31003 = 0; public static final int field_31004 = 1;
/*     */   public BambooBlock(AbstractBlock.Settings settings) {
/*  44 */     super(settings);
/*  45 */     setDefaultState((BlockState)((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)AGE, Integer.valueOf(0))).with((Property)LEAVES, (Comparable)BambooLeaves.NONE)).with((Property)STAGE, Integer.valueOf(0)));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/*  50 */     builder.add(new Property[] { (Property)AGE, (Property)LEAVES, (Property)STAGE });
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isTransparent(BlockState state) {
/*  55 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  60 */     VoxelShape voxelShape = (state.get((Property)LEAVES) == BambooLeaves.LARGE) ? LARGE_LEAVES_SHAPE : SMALL_LEAVES_SHAPE;
/*  61 */     return voxelShape.offset(state.getModelOffset(pos));
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/*  66 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/*  71 */     return NO_LEAVES_SHAPE.offset(state.getModelOffset(pos));
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean isShapeFullCube(BlockState state, BlockView world, BlockPos pos) {
/*  76 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  82 */     FluidState fluidState = ctx.getWorld().getFluidState(ctx.getBlockPos());
/*  83 */     if (!fluidState.isEmpty()) {
/*  84 */       return null;
/*     */     }
/*  86 */     BlockState blockState = ctx.getWorld().getBlockState(ctx.getBlockPos().down());
/*  87 */     if (blockState.isIn(BlockTags.BAMBOO_PLANTABLE_ON)) {
/*  88 */       if (blockState.isOf(Blocks.BAMBOO_SAPLING))
/*  89 */         return (BlockState)getDefaultState().with((Property)AGE, Integer.valueOf(0)); 
/*  90 */       if (blockState.isOf(Blocks.BAMBOO)) {
/*  91 */         int i = (((Integer)blockState.get((Property)AGE)).intValue() > 0) ? 1 : 0;
/*  92 */         return (BlockState)getDefaultState().with((Property)AGE, Integer.valueOf(i));
/*     */       } 
/*  94 */       BlockState blockState2 = ctx.getWorld().getBlockState(ctx.getBlockPos().up());
/*  95 */       return blockState2.isOf(Blocks.BAMBOO) ? (BlockState)getDefaultState().with((Property)AGE, blockState2.get((Property)AGE)) : Blocks.BAMBOO_SAPLING.getDefaultState();
/*     */     } 
/*     */     
/*  98 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 105 */     if (!state.canPlaceAt((WorldView)world, pos)) {
/* 106 */       world.breakBlock(pos, true);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean hasRandomTicks(BlockState state) {
/* 112 */     return (((Integer)state.get((Property)STAGE)).intValue() == 0);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 117 */     if (((Integer)state.get((Property)STAGE)).intValue() != 0)
/* 118 */       return;  if (random.nextInt(3) == 0 && world.isAir(pos.up()) && world.getBaseLightLevel(pos.up(), 0) >= 9) {
/* 119 */       int i = countBambooBelow((BlockView)world, pos) + 1;
/* 120 */       if (i < 16) {
/* 121 */         updateLeaves(state, (World)world, pos, random, i);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/* 129 */     return world.getBlockState(pos.down()).isIn(BlockTags.BAMBOO_PLANTABLE_ON);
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
/* 143 */     if (!state.canPlaceAt(world, pos)) {
/* 144 */       tickView.scheduleBlockTick(pos, this, 1);
/*     */     }
/*     */     
/* 147 */     if (direction == Direction.UP && neighborState.isOf(Blocks.BAMBOO) && ((Integer)neighborState.get((Property)AGE)).intValue() > ((Integer)state.get((Property)AGE)).intValue())
/* 148 */       return (BlockState)state.cycle((Property)AGE); 
/* 149 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
/* 154 */     int i = countBambooAbove((BlockView)world, pos);
/* 155 */     int j = countBambooBelow((BlockView)world, pos);
/* 156 */     return (i + j + 1 < 16 && ((Integer)world.getBlockState(pos.up(i)).get((Property)STAGE)).intValue() != 1);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 161 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 166 */     int i = countBambooAbove((BlockView)world, pos);
/* 167 */     int j = countBambooBelow((BlockView)world, pos);
/* 168 */     int k = i + j + 1;
/* 169 */     int l = 1 + random.nextInt(2);
/*     */     
/* 171 */     for (int m = 0; m < l; m++) {
/* 172 */       BlockPos blockPos = pos.up(i);
/* 173 */       BlockState blockState = world.getBlockState(blockPos);
/* 174 */       if (k >= 16 || ((Integer)blockState.get((Property)STAGE)).intValue() == 1 || !world.isAir(blockPos.up())) {
/*     */         return;
/*     */       }
/*     */       
/* 178 */       updateLeaves(blockState, (World)world, blockPos, random, k);
/* 179 */       i++;
/* 180 */       k++;
/*     */     } 
/*     */   }
/*     */   
/*     */   protected void updateLeaves(BlockState state, World world, BlockPos pos, Random random, int height) {
/* 185 */     BlockState blockState = world.getBlockState(pos.down());
/* 186 */     BlockPos blockPos = pos.down(2);
/* 187 */     BlockState blockState2 = world.getBlockState(blockPos);
/* 188 */     BambooLeaves bambooLeaves = BambooLeaves.NONE;
/* 189 */     if (height >= 1) {
/* 190 */       if (!blockState.isOf(Blocks.BAMBOO) || blockState.get((Property)LEAVES) == BambooLeaves.NONE) {
/* 191 */         bambooLeaves = BambooLeaves.SMALL;
/* 192 */       } else if (blockState.isOf(Blocks.BAMBOO) && blockState.get((Property)LEAVES) != BambooLeaves.NONE) {
/* 193 */         bambooLeaves = BambooLeaves.LARGE;
/* 194 */         if (blockState2.isOf(Blocks.BAMBOO)) {
/* 195 */           world.setBlockState(pos.down(), (BlockState)blockState.with((Property)LEAVES, (Comparable)BambooLeaves.SMALL), 3);
/* 196 */           world.setBlockState(blockPos, (BlockState)blockState2.with((Property)LEAVES, (Comparable)BambooLeaves.NONE), 3);
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/* 201 */     int i = (((Integer)state.get((Property)AGE)).intValue() == 1 || blockState2.isOf(Blocks.BAMBOO)) ? 1 : 0;
/* 202 */     int j = ((height >= 11 && random.nextFloat() < 0.25F) || height == 15) ? 1 : 0;
/* 203 */     world.setBlockState(pos.up(), (BlockState)((BlockState)((BlockState)getDefaultState().with((Property)AGE, Integer.valueOf(i))).with((Property)LEAVES, (Comparable)bambooLeaves)).with((Property)STAGE, Integer.valueOf(j)), 3);
/*     */   }
/*     */   
/*     */   protected int countBambooAbove(BlockView world, BlockPos pos) {
/* 207 */     int i = 0;
/*     */     
/* 209 */     while (i < 16 && world.getBlockState(pos.up(i + 1)).isOf(Blocks.BAMBOO)) {
/* 210 */       i++;
/*     */     }
/*     */     
/* 213 */     return i;
/*     */   }
/*     */   
/*     */   protected int countBambooBelow(BlockView world, BlockPos pos) {
/* 217 */     int i = 0;
/*     */     
/* 219 */     while (i < 16 && world.getBlockState(pos.down(i + 1)).isOf(Blocks.BAMBOO)) {
/* 220 */       i++;
/*     */     }
/*     */     
/* 223 */     return i;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\BambooBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */