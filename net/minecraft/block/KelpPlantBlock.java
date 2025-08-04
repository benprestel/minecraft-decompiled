/*    */ package net.minecraft.block;
/*    */ 
/*    */ import com.mojang.serialization.MapCodec;
/*    */ import java.util.function.Function;
/*    */ import net.minecraft.entity.LivingEntity;
/*    */ import net.minecraft.fluid.Fluid;
/*    */ import net.minecraft.fluid.FluidState;
/*    */ import net.minecraft.fluid.Fluids;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.shape.VoxelShapes;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class KelpPlantBlock extends AbstractPlantBlock implements FluidFillable {
/*    */   public static final MapCodec<KelpPlantBlock> CODEC = createCodec(KelpPlantBlock::new);
/*    */   
/*    */   public MapCodec<KelpPlantBlock> getCodec() {
/* 20 */     return CODEC;
/*    */   }
/*    */   
/*    */   public KelpPlantBlock(AbstractBlock.Settings settings) {
/* 24 */     super(settings, Direction.UP, VoxelShapes.fullCube(), true);
/*    */   }
/*    */ 
/*    */   
/*    */   protected AbstractPlantStemBlock getStem() {
/* 29 */     return (AbstractPlantStemBlock)Blocks.KELP;
/*    */   }
/*    */ 
/*    */   
/*    */   protected FluidState getFluidState(BlockState state) {
/* 34 */     return Fluids.WATER.getStill(false);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canAttachTo(BlockState state) {
/* 39 */     return getStem().canAttachTo(state);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canFillWithFluid(@Nullable LivingEntity filler, BlockView world, BlockPos pos, BlockState state, Fluid fluid) {
/* 44 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean tryFillWithFluid(WorldAccess world, BlockPos pos, BlockState state, FluidState fluidState) {
/* 49 */     return false;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\KelpPlantBlock.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */