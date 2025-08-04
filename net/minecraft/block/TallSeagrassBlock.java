/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.block.enums.DoubleBlockHalf;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.fluid.Fluid;
/*    */ import net.minecraft.fluid.FluidState;
/*    */ import net.minecraft.fluid.Fluids;
/*    */ import net.minecraft.item.ItemPlacementContext;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.registry.tag.FluidTags;
/*    */ import net.minecraft.state.property.EnumProperty;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import net.minecraft.world.WorldView;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class TallSeagrassBlock
/*    */   extends TallPlantBlock implements FluidFillable {
/*    */   public static final MapCodec<TallSeagrassBlock> CODEC = createCodec(TallSeagrassBlock::new);
/*    */   
/*    */   public MapCodec<TallSeagrassBlock> getCodec() {
/* 28 */     return CODEC;
/*    */   }
/*    */   public static final EnumProperty<DoubleBlockHalf> HALF = TallPlantBlock.HALF; private static final VoxelShape SHAPE = Block.createColumnShape(12.0D, 0.0D, 16.0D);
/*    */   public TallSeagrassBlock(AbstractBlock.Settings settings) {
/* 32 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
/* 37 */     return SHAPE;
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
/* 42 */     return (floor.isSideSolidFullSquare(world, pos, Direction.UP) && !floor.isOf(Blocks.MAGMA_BLOCK));
/*    */   }
/*    */ 
/*    */   
/*    */   protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) {
/* 47 */     return new ItemStack(Blocks.SEAGRASS);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public BlockState getPlacementState(ItemPlacementContext ctx) {
/* 53 */     BlockState blockState = super.getPlacementState(ctx);
/* 54 */     if (blockState != null) {
/* 55 */       FluidState fluidState = ctx.getWorld().getFluidState(ctx.getBlockPos().up());
/* 56 */       if (fluidState.isIn(FluidTags.WATER) && fluidState.getLevel() == 8) {
/* 57 */         return blockState;
/*    */       }
/*    */     } 
/*    */     
/* 61 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
/* 66 */     if (state.get((Property)HALF) == DoubleBlockHalf.UPPER) {
/* 67 */       BlockState blockState = world.getBlockState(pos.down());
/* 68 */       return (blockState.isOf(this) && blockState.get((Property)HALF) == DoubleBlockHalf.LOWER);
/*    */     } 
/* 70 */     FluidState fluidState = world.getFluidState(pos);
/* 71 */     return (super.canPlaceAt(state, world, pos) && fluidState.isIn(FluidTags.WATER) && fluidState.getLevel() == 8);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected FluidState getFluidState(BlockState state) {
/* 77 */     return Fluids.WATER.getStill(false);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canFillWithFluid(@Nullable LivingEntity filler, BlockView world, BlockPos pos, BlockState state, Fluid fluid) {
/* 82 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean tryFillWithFluid(WorldAccess world, BlockPos pos, BlockState state, FluidState fluidState) {
/* 87 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\TallSeagrassBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */