/*    */ package net.minecraft.block;
/*    */ 
/*    */ import java.util.Collection;
/*    */ import net.minecraft.block.entity.SculkSpreadManager;
/*    */ import net.minecraft.fluid.Fluid;
/*    */ import net.minecraft.fluid.Fluids;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.random.Random;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ class null
/*    */   implements SculkSpreadable {
/*    */   public boolean spread(WorldAccess world, BlockPos pos, BlockState state, @Nullable Collection<Direction> directions, boolean markForPostProcessing) {
/* 16 */     if (directions == null)
/* 17 */       return (((SculkVeinBlock)Blocks.SCULK_VEIN).getSamePositionOnlyGrower().grow(world.getBlockState(pos), world, pos, markForPostProcessing) > 0L); 
/* 18 */     if (!directions.isEmpty()) {
/* 19 */       return (state.isAir() || state.getFluidState().isOf((Fluid)Fluids.WATER)) ? SculkVeinBlock.place(world, pos, state, directions) : false;
/*    */     }
/* 21 */     return super.spread(world, pos, state, directions, markForPostProcessing);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int spread(SculkSpreadManager.Cursor cursor, WorldAccess world, BlockPos catalystPos, Random random, SculkSpreadManager spreadManager, boolean shouldConvertToBlock) {
/* 29 */     return (cursor.getDecay() > 0) ? cursor.getCharge() : 0;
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
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public int getDecay(int oldDecay) {
/* 58 */     return Math.max(oldDecay - 1, 0);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SculkSpreadable$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */