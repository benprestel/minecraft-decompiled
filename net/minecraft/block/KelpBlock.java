/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.fluid.Fluid;
/*    */ import net.minecraft.fluid.FluidState;
/*    */ import net.minecraft.fluid.Fluids;
/*    */ import net.minecraft.item.ItemPlacementContext;
/*    */ import net.minecraft.registry.tag.FluidTags;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class KelpBlock extends AbstractPlantStemBlock implements FluidFillable {
/*    */   public static final MapCodec<KelpBlock> CODEC = createCodec(KelpBlock::new);
/*    */   private static final double GROWTH_CHANCE = 0.14D;
/*    */   private static final VoxelShape SHAPE = Block.createColumnShape(16.0D, 0.0D, 9.0D);
/*    */   
/*    */   public MapCodec<KelpBlock> getCodec() {
/* 25 */     return CODEC;
/*    */   }
/*    */   
/*    */   public KelpBlock(AbstractBlock.Settings settings) {
/* 29 */     super(settings, Direction.UP, SHAPE, true, 0.14D);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean chooseStemState(BlockState state) {
/* 34 */     return state.isOf(Blocks.WATER);
/*    */   }
/*    */ 
/*    */   
/*    */   protected Block getPlant() {
/* 39 */     return Blocks.KELP_PLANT;
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canAttachTo(BlockState state) {
/* 44 */     return !state.isOf(Blocks.MAGMA_BLOCK);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canFillWithFluid(@Nullable LivingEntity filler, BlockView world, BlockPos pos, BlockState state, Fluid fluid) {
/* 49 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean tryFillWithFluid(WorldAccess world, BlockPos pos, BlockState state, FluidState fluidState) {
/* 54 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   protected int getGrowthLength(Random random) {
/* 59 */     return 1;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 65 */     FluidState fluidState = ctx.getWorld().getFluidState(ctx.getBlockPos());
/* 66 */     return (fluidState.isIn(FluidTags.WATER) && fluidState.getLevel() == 8) ? super.getPlacementState(ctx) : null;
/*    */   }
/*    */ 
/*    */   
/*    */   protected FluidState getFluidState(BlockState state) {
/* 71 */     return Fluids.WATER.getStill(false);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\KelpBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */