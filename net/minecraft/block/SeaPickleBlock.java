/*     */ package net.minecraft.block;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.entity.ai.pathing.NavigationType;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.registry.tag.BlockTags;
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
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class SeaPickleBlock extends PlantBlock implements Fertilizable, Waterloggable {
/*     */   public static final MapCodec<SeaPickleBlock> CODEC = createCodec(SeaPickleBlock::new);
/*     */   public static final int MAX_PICKLES = 4;
/*     */   public static final IntProperty PICKLES = Properties.PICKLES;
/*     */   public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED;
/*     */   private static final VoxelShape ONE_PICKLE_SHAPE = Block.createColumnShape(4.0D, 0.0D, 6.0D);
/*     */   private static final VoxelShape TWO_PICKLES_SHAPE = Block.createColumnShape(10.0D, 0.0D, 6.0D);
/*     */   private static final VoxelShape THREE_PICKLES_SHAPE = Block.createColumnShape(12.0D, 0.0D, 6.0D);
/*     */   private static final VoxelShape FOUR_PICKLES_SHAPE = Block.createColumnShape(12.0D, 0.0D, 7.0D);
/*     */   
/*     */   public MapCodec<SeaPickleBlock> getCodec() {
/*  36 */     return CODEC;
/*     */   }
/*     */   
/*     */   public SeaPickleBlock(AbstractBlock.Settings settings) {
/*  40 */     super(settings);
/*  41 */     setDefaultState((BlockState)((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)PICKLES, Integer.valueOf(1))).with((Property)WATERLOGGED, Boolean.valueOf(true)));
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  47 */     BlockState blockState = ctx.getWorld().getBlockState(ctx.getBlockPos());
/*  48 */     if (blockState.isOf(this)) {
/*  49 */       return (BlockState)blockState.with((Property)PICKLES, Integer.valueOf(Math.min(4, ((Integer)blockState.get((Property)PICKLES)).intValue() + 1)));
/*     */     }
/*  51 */     FluidState fluidState = ctx.getWorld().getFluidState(ctx.getBlockPos());
/*  52 */     boolean bl = (fluidState.getFluid() == Fluids.WATER);
/*  53 */     return (BlockState)super.getPlacementState(ctx).with((Property)WATERLOGGED, Boolean.valueOf(bl));
/*     */   }
/*     */ 
/*     */   
/*     */   public static boolean isDry(BlockState state) {
/*  58 */     return !((Boolean)state.get((Property)WATERLOGGED)).booleanValue();
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
/*  63 */     return (!floor.getCollisionShape(world, pos).getFace(Direction.UP).isEmpty() || floor.isSideSolidFullSquare(world, pos, Direction.UP));
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/*  68 */     BlockPos blockPos = pos.down();
/*  69 */     return canPlantOnTop(world.getBlockState(blockPos), (BlockView)world, blockPos);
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
/*  83 */     if (!state.canPlaceAt(world, pos)) {
/*  84 */       return Blocks.AIR.getDefaultState();
/*     */     }
/*  86 */     if (((Boolean)state.get((Property)WATERLOGGED)).booleanValue()) {
/*  87 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*     */     }
/*     */     
/*  90 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected boolean canReplace(BlockState state, ItemPlacementContext context) {
/*  96 */     return (!context.shouldCancelInteraction() && context.getStack().isOf(asItem()) && ((Integer)state.get((Property)PICKLES)).intValue() < 4) ? true : super.canReplace(state, context);
/*     */   }
/*     */ 
/*     */   
/*     */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 101 */     switch (((Integer)state.get((Property)PICKLES)).intValue()) { default: case 2: case 3: case 4: break; }  return 
/*     */ 
/*     */       
/* 104 */       FOUR_PICKLES_SHAPE;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected FluidState getFluidState(BlockState state) {
/* 111 */     return ((Boolean)state.get((Property)WATERLOGGED)).booleanValue() ? Fluids.WATER.getStill(false) : super.getFluidState(state);
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 116 */     builder.add(new Property[] { (Property)PICKLES, (Property)WATERLOGGED });
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
/* 121 */     return (!isDry(state) && world.getBlockState(pos.down()).isIn(BlockTags.CORAL_BLOCKS));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 126 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 131 */     int i = 5;
/* 132 */     int j = 1;
/* 133 */     int k = 2;
/* 134 */     int l = 0;
/* 135 */     int m = pos.getX() - 2;
/* 136 */     int n = 0;
/*     */     
/* 138 */     for (int o = 0; o < 5; o++) {
/* 139 */       for (int p = 0; p < j; p++) {
/* 140 */         int q = 2 + pos.getY() - 1;
/*     */         
/* 142 */         for (int r = q - 2; r < q; r++) {
/* 143 */           BlockPos blockPos = new BlockPos(m + o, r, pos.getZ() - n + p);
/* 144 */           if (blockPos != pos && random.nextInt(6) == 0 && world.getBlockState(blockPos).isOf(Blocks.WATER)) {
/* 145 */             BlockState blockState = world.getBlockState(blockPos.down());
/* 146 */             if (blockState.isIn(BlockTags.CORAL_BLOCKS)) {
/* 147 */               world.setBlockState(blockPos, (BlockState)Blocks.SEA_PICKLE.getDefaultState().with((Property)PICKLES, Integer.valueOf(random.nextInt(4) + 1)), 3);
/*     */             }
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 153 */       if (l < 2) {
/* 154 */         j += 2;
/* 155 */         n++;
/*     */       } else {
/* 157 */         j -= 2;
/* 158 */         n--;
/*     */       } 
/*     */       
/* 161 */       l++;
/*     */     } 
/*     */     
/* 164 */     world.setBlockState(pos, (BlockState)state.with((Property)PICKLES, Integer.valueOf(4)), 2);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPathfindThrough(BlockState state, NavigationType type) {
/* 169 */     return false;
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SeaPickleBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */