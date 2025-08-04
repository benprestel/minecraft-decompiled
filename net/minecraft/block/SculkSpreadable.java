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
/*    */ public interface SculkSpreadable {
/*    */   public static final SculkSpreadable VEIN_ONLY_SPREADER = new SculkSpreadable() {
/*    */       public boolean spread(WorldAccess world, BlockPos pos, BlockState state, @Nullable Collection<Direction> directions, boolean markForPostProcessing) {
/* 16 */         if (directions == null)
/* 17 */           return (((SculkVeinBlock)Blocks.SCULK_VEIN).getSamePositionOnlyGrower().grow(world.getBlockState(pos), world, pos, markForPostProcessing) > 0L); 
/* 18 */         if (!directions.isEmpty()) {
/* 19 */           return (state.isAir() || state.getFluidState().isOf((Fluid)Fluids.WATER)) ? SculkVeinBlock.place(world, pos, state, directions) : false;
/*    */         }
/* 21 */         return super.spread(world, pos, state, directions, markForPostProcessing);
/*    */       }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/*    */       public int spread(SculkSpreadManager.Cursor cursor, WorldAccess world, BlockPos catalystPos, Random random, SculkSpreadManager spreadManager, boolean shouldConvertToBlock) {
/* 29 */         return (cursor.getDecay() > 0) ? cursor.getCharge() : 0;
/*    */       }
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
/*    */       public int getDecay(int oldDecay)
/*    */       {
/* 58 */         return Math.max(oldDecay - 1, 0); } }; default int getDecay(int oldDecay) { return 1; }
/*    */ 
/*    */   
/*    */   default byte getUpdate() {
/*    */     return 1;
/*    */   }
/*    */   
/*    */   default void spreadAtSamePosition(WorldAccess world, BlockState state, BlockPos pos, Random random) {}
/*    */   
/*    */   default boolean method_41470(WorldAccess world, BlockPos pos, Random random) {
/*    */     return false;
/*    */   }
/*    */   
/*    */   default boolean spread(WorldAccess world, BlockPos pos, BlockState state, @Nullable Collection<Direction> directions, boolean markForPostProcessing) {
/*    */     return (((MultifaceGrowthBlock)Blocks.SCULK_VEIN).getGrower().grow(state, world, pos, markForPostProcessing) > 0L);
/*    */   }
/*    */   
/*    */   default boolean shouldConvertToSpreadable() {
/*    */     return true;
/*    */   }
/*    */   
/*    */   int spread(SculkSpreadManager.Cursor paramCursor, WorldAccess paramWorldAccess, BlockPos paramBlockPos, Random paramRandom, SculkSpreadManager paramSculkSpreadManager, boolean paramBoolean);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SculkSpreadable.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */