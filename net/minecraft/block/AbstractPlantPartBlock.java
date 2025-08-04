/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import net.minecraft.item.ItemPlacementContext;
/*    */ import net.minecraft.server.world.ServerWorld;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.WorldView;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public abstract class AbstractPlantPartBlock extends Block {
/*    */   protected final Direction growthDirection;
/*    */   protected final boolean tickWater;
/*    */   protected final VoxelShape outlineShape;
/*    */   
/*    */   protected AbstractPlantPartBlock(AbstractBlock.Settings settings, Direction growthDirection, VoxelShape outlineShape, boolean tickWater) {
/* 20 */     super(settings);
/* 21 */     this.growthDirection = growthDirection;
/* 22 */     this.outlineShape = outlineShape;
/* 23 */     this.tickWater = tickWater;
/*    */   }
/*    */ 
/*    */   
/*    */   protected abstract MapCodec<? extends AbstractPlantPartBlock> getCodec();
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 32 */     BlockState blockState = ctx.getWorld().getBlockState(ctx.getBlockPos().offset(this.growthDirection));
/* 33 */     if (blockState.isOf(getStem()) || blockState.isOf(getPlant()))
/*    */     {
/* 35 */       return getPlant().getDefaultState(); } 
/*    */     return getRandomGrowthState((ctx.getWorld()).random);
/*    */   }
/*    */   public BlockState getRandomGrowthState(Random random) {
/* 39 */     return getDefaultState();
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/* 44 */     BlockPos blockPos = pos.offset(this.growthDirection.getOpposite());
/* 45 */     BlockState blockState = world.getBlockState(blockPos);
/* 46 */     if (!canAttachTo(blockState))
/* 47 */       return false; 
/* 48 */     return (blockState.isOf(getStem()) || blockState.isOf(getPlant()) || blockState.isSideSolidFullSquare((BlockView)world, blockPos, this.growthDirection));
/*    */   }
/*    */ 
/*    */   
/*    */   protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
/* 53 */     if (!state.canPlaceAt((WorldView)world, pos)) {
/* 54 */       world.breakBlock(pos, true);
/*    */     }
/*    */   }
/*    */   
/*    */   protected boolean canAttachTo(BlockState state) {
/* 59 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 64 */     return this.outlineShape;
/*    */   }
/*    */   
/*    */   protected abstract AbstractPlantStemBlock getStem();
/*    */   
/*    */   protected abstract Block getPlant();
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\AbstractPlantPartBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */