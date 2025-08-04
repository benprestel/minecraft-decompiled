/*     */ package net.minecraft.block;
/*     */ import com.mojang.serialization.MapCodec;
/*     */ import java.util.function.Function;
/*     */ import net.minecraft.block.entity.BlockEntity;
/*     */ import net.minecraft.block.enums.DoubleBlockHalf;
/*     */ import net.minecraft.entity.Entity;
/*     */ import net.minecraft.entity.LivingEntity;
/*     */ import net.minecraft.entity.player.PlayerEntity;
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.item.ItemPlacementContext;
/*     */ import net.minecraft.item.ItemStack;
/*     */ import net.minecraft.state.StateManager;
/*     */ import net.minecraft.state.property.EnumProperty;
/*     */ import net.minecraft.state.property.Properties;
/*     */ import net.minecraft.state.property.Property;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.MathHelper;
/*     */ import net.minecraft.util.math.random.Random;
/*     */ import net.minecraft.world.World;
/*     */ import net.minecraft.world.WorldAccess;
/*     */ import net.minecraft.world.WorldView;
/*     */ import net.minecraft.world.tick.ScheduledTickView;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public class TallPlantBlock extends PlantBlock {
/*     */   public static final MapCodec<TallPlantBlock> CODEC = createCodec(TallPlantBlock::new);
/*     */   
/*     */   public MapCodec<? extends TallPlantBlock> getCodec() {
/*  31 */     return CODEC;
/*     */   }
/*     */   public static final EnumProperty<DoubleBlockHalf> HALF = Properties.DOUBLE_BLOCK_HALF;
/*     */   public TallPlantBlock(AbstractBlock.Settings settings) {
/*  35 */     super(settings);
/*  36 */     setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with((Property)HALF, (Comparable)DoubleBlockHalf.LOWER));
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
/*  50 */     DoubleBlockHalf doubleBlockHalf = (DoubleBlockHalf)state.get((Property)HALF);
/*  51 */     if (direction.getAxis() == Direction.Axis.Y) if (((doubleBlockHalf == DoubleBlockHalf.LOWER) ? true : false) == ((direction == Direction.UP) ? true : false))
/*     */       {
/*  53 */         if (!neighborState.isOf(this) || neighborState.get((Property)HALF) == doubleBlockHalf)
/*     */         {
/*     */ 
/*     */ 
/*     */           
/*  58 */           return Blocks.AIR.getDefaultState(); }  }  
/*     */     if (doubleBlockHalf == DoubleBlockHalf.LOWER && direction == Direction.DOWN && !state.canPlaceAt(world, pos))
/*     */       return Blocks.AIR.getDefaultState(); 
/*     */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*     */   }
/*     */   @Nullable
/*     */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/*  65 */     BlockPos blockPos = ctx.getBlockPos();
/*  66 */     World world = ctx.getWorld();
/*  67 */     return (blockPos.getY() < world.getTopYInclusive() && world.getBlockState(blockPos.up()).canReplace(ctx)) ? super.getPlacementState(ctx) : null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void onPlaced(World world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack itemStack) {
/*  72 */     BlockPos blockPos = pos.up();
/*  73 */     world.setBlockState(blockPos, withWaterloggedState((WorldView)world, blockPos, (BlockState)getDefaultState().with((Property)HALF, (Comparable)DoubleBlockHalf.UPPER)), 3);
/*     */   }
/*     */ 
/*     */   
/*     */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/*  78 */     if (state.get((Property)HALF) == DoubleBlockHalf.UPPER) {
/*     */ 
/*     */       
/*  81 */       BlockState blockState = world.getBlockState(pos.down());
/*  82 */       return (blockState.isOf(this) && blockState.get((Property)HALF) == DoubleBlockHalf.LOWER);
/*     */     } 
/*     */     return super.canPlaceAt(state, world, pos);
/*     */   }
/*     */   public static void placeAt(WorldAccess world, BlockState state, BlockPos pos, int flags) {
/*  87 */     BlockPos blockPos = pos.up();
/*  88 */     world.setBlockState(pos, withWaterloggedState((WorldView)world, pos, (BlockState)state.with((Property)HALF, (Comparable)DoubleBlockHalf.LOWER)), flags);
/*  89 */     world.setBlockState(blockPos, withWaterloggedState((WorldView)world, blockPos, (BlockState)state.with((Property)HALF, (Comparable)DoubleBlockHalf.UPPER)), flags);
/*     */   }
/*     */   
/*     */   public static BlockState withWaterloggedState(WorldView world, BlockPos pos, BlockState state) {
/*  93 */     return state.contains((Property)Properties.WATERLOGGED) ? (BlockState)state.with((Property)Properties.WATERLOGGED, Boolean.valueOf(world.isWater(pos))) : state;
/*     */   }
/*     */ 
/*     */   
/*     */   public BlockState onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) {
/*  98 */     if (!world.isClient) {
/*  99 */       if (player.shouldSkipBlockDrops()) {
/* 100 */         onBreakInCreative(world, pos, state, player);
/*     */       } else {
/* 102 */         dropStacks(state, world, pos, (BlockEntity)null, (Entity)player, player.getMainHandStack());
/*     */       } 
/*     */     }
/*     */     
/* 106 */     return super.onBreak(world, pos, state, player);
/*     */   }
/*     */ 
/*     */   
/*     */   public void afterBreak(World world, PlayerEntity player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity, ItemStack tool) {
/* 111 */     super.afterBreak(world, player, pos, Blocks.AIR.getDefaultState(), blockEntity, tool);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected static void onBreakInCreative(World world, BlockPos pos, BlockState state, PlayerEntity player) {
/* 121 */     DoubleBlockHalf doubleBlockHalf = (DoubleBlockHalf)state.get((Property)HALF);
/* 122 */     if (doubleBlockHalf == DoubleBlockHalf.UPPER) {
/* 123 */       BlockPos blockPos = pos.down();
/* 124 */       BlockState blockState = world.getBlockState(blockPos);
/* 125 */       if (blockState.isOf(state.getBlock()) && blockState.get((Property)HALF) == DoubleBlockHalf.LOWER) {
/* 126 */         BlockState blockState2 = blockState.getFluidState().isOf((Fluid)Fluids.WATER) ? Blocks.WATER.getDefaultState() : Blocks.AIR.getDefaultState();
/* 127 */         world.setBlockState(blockPos, blockState2, 35);
/* 128 */         world.syncWorldEvent((Entity)player, 2001, blockPos, Block.getRawIdFromState(blockState));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
/* 135 */     builder.add(new Property[] { (Property)HALF });
/*     */   }
/*     */ 
/*     */   
/*     */   protected long getRenderingSeed(BlockState state, BlockPos pos) {
/* 140 */     return MathHelper.hashCode(pos.getX(), pos.down((state.get((Property)HALF) == DoubleBlockHalf.LOWER) ? 0 : 1).getY(), pos.getZ());
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\TallPlantBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */