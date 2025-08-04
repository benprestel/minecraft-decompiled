/*    */ package net.minecraft.block;
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.Optional;
/*    */ import net.minecraft.fluid.Fluid;
/*    */ import net.minecraft.fluid.Fluids;
/*    */ import net.minecraft.item.ItemPlacementContext;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.BlockLocating;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldView;
/*    */ import net.minecraft.world.tick.ScheduledTickView;
/*    */ 
/*    */ public abstract class AbstractPlantBlock extends AbstractPlantPartBlock implements Fertilizable {
/*    */   protected AbstractPlantBlock(AbstractBlock.Settings settings, Direction direction, VoxelShape voxelShape, boolean bl) {
/* 21 */     super(settings, direction, voxelShape, bl);
/*    */   }
/*    */ 
/*    */   
/*    */   protected abstract MapCodec<? extends AbstractPlantBlock> getCodec();
/*    */   
/*    */   protected BlockState copyState(BlockState from, BlockState to) {
/* 28 */     return to;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) {
/* 42 */     if (direction == this.growthDirection.getOpposite() && !state.canPlaceAt(world, pos)) {
/* 43 */       tickView.scheduleBlockTick(pos, this, 1);
/*    */     }
/*    */     
/* 46 */     AbstractPlantStemBlock abstractPlantStemBlock = getStem();
/* 47 */     if (direction == this.growthDirection && !neighborState.isOf(this) && !neighborState.isOf(abstractPlantStemBlock)) {
/* 48 */       return copyState(state, abstractPlantStemBlock.getRandomGrowthState(random));
/*    */     }
/* 50 */     if (this.tickWater) {
/* 51 */       tickView.scheduleFluidTick(pos, (Fluid)Fluids.WATER, Fluids.WATER.getTickRate(world));
/*    */     }
/*    */     
/* 54 */     return super.getStateForNeighborUpdate(state, world, tickView, pos, direction, neighborPos, neighborState, random);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) {
/* 60 */     return new ItemStack(getStem());
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
/* 65 */     Optional<BlockPos> optional = getStemHeadPos((BlockView)world, pos, state.getBlock());
/* 66 */     return (optional.isPresent() && getStem().chooseStemState(world.getBlockState(((BlockPos)optional.get()).offset(this.growthDirection))));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
/* 71 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
/* 76 */     Optional<BlockPos> optional = getStemHeadPos((BlockView)world, pos, state.getBlock());
/* 77 */     if (optional.isPresent()) {
/* 78 */       BlockState blockState = world.getBlockState(optional.get());
/* 79 */       ((AbstractPlantStemBlock)blockState.getBlock()).grow(world, random, optional.get(), blockState);
/*    */     } 
/*    */   }
/*    */   
/*    */   private Optional<BlockPos> getStemHeadPos(BlockView world, BlockPos pos, Block block) {
/* 84 */     return BlockLocating.findColumnEnd(world, pos, block, this.growthDirection, getStem());
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canReplace(BlockState state, ItemPlacementContext context) {
/* 89 */     boolean bl = super.canReplace(state, context);
/* 90 */     return (bl && context.getStack().isOf(getStem().asItem())) ? false : bl;
/*    */   }
/*    */ 
/*    */   
/*    */   protected Block getPlant() {
/* 95 */     return this;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\AbstractPlantBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */