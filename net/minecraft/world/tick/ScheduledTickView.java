/*    */ package net.minecraft.world.tick;
/*    */ 
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.fluid.Fluid;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ 
/*    */ public interface ScheduledTickView {
/*    */   <T> OrderedTick<T> createOrderedTick(BlockPos paramBlockPos, T paramT, int paramInt, TickPriority paramTickPriority);
/*    */   
/*    */   <T> OrderedTick<T> createOrderedTick(BlockPos paramBlockPos, T paramT, int paramInt);
/*    */   
/*    */   QueryableTickScheduler<Block> getBlockTickScheduler();
/*    */   
/*    */   default void scheduleBlockTick(BlockPos pos, Block block, int delay, TickPriority priority) {
/* 15 */     getBlockTickScheduler().scheduleTick(createOrderedTick(pos, block, delay, priority));
/*    */   }
/*    */   
/*    */   default void scheduleBlockTick(BlockPos pos, Block block, int delay) {
/* 19 */     getBlockTickScheduler().scheduleTick(createOrderedTick(pos, block, delay));
/*    */   }
/*    */   
/*    */   QueryableTickScheduler<Fluid> getFluidTickScheduler();
/*    */   
/*    */   default void scheduleFluidTick(BlockPos pos, Fluid fluid, int delay, TickPriority priority) {
/* 25 */     getFluidTickScheduler().scheduleTick(createOrderedTick(pos, fluid, delay, priority));
/*    */   }
/*    */   
/*    */   default void scheduleFluidTick(BlockPos pos, Fluid fluid, int delay) {
/* 29 */     getFluidTickScheduler().scheduleTick(createOrderedTick(pos, fluid, delay));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\tick\ScheduledTickView.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */