/*     */ package net.minecraft.block;
/*     */ 
/*     */ import net.minecraft.fluid.Fluid;
/*     */ import net.minecraft.fluid.FluidState;
/*     */ import net.minecraft.fluid.Fluids;
/*     */ import net.minecraft.registry.tag.BlockTags;
/*     */ import net.minecraft.util.math.BlockPos;
/*     */ import net.minecraft.util.math.Direction;
/*     */ import net.minecraft.util.math.Vec3i;
/*     */ import net.minecraft.world.BlockView;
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
/*     */ class SculkVeinGrowChecker
/*     */   extends MultifaceGrower.LichenGrowChecker
/*     */ {
/*     */   private final MultifaceGrower.GrowType[] growTypes;
/*     */   
/*     */   public SculkVeinGrowChecker(SculkVeinBlock block, MultifaceGrower.GrowType... growTypes) {
/* 149 */     super(block);
/* 150 */     this.growTypes = growTypes;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean canGrow(BlockView world, BlockPos pos, BlockPos growPos, Direction direction, BlockState state) {
/* 155 */     BlockState blockState = world.getBlockState(growPos.offset(direction));
/* 156 */     if (blockState.isOf(Blocks.SCULK) || blockState.isOf(Blocks.SCULK_CATALYST) || blockState.isOf(Blocks.MOVING_PISTON))
/*     */     {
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
/*     */ 
/*     */       
/* 171 */       return false; }  if (pos.getManhattanDistance((Vec3i)growPos) == 2) {
/*     */       BlockPos blockPos = pos.offset(direction.getOpposite()); if (world.getBlockState(blockPos).isSideSolidFullSquare(world, blockPos, direction))
/*     */         return false; 
/*     */     }  FluidState fluidState = state.getFluidState();
/*     */     if (!fluidState.isEmpty() && !fluidState.isOf((Fluid)Fluids.WATER))
/*     */       return false; 
/* 177 */     return state.isIn(BlockTags.FIRE) ? false : ((state.isReplaceable() || super.canGrow(world, pos, growPos, direction, state))); } public MultifaceGrower.GrowType[] getGrowTypes() { return this.growTypes; }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canGrow(BlockState state) {
/* 182 */     return !state.isOf(Blocks.SCULK_VEIN);
/*     */   }
/*     */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SculkVeinBlock$SculkVeinGrowChecker.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */