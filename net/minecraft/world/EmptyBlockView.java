/*    */ package net.minecraft.world;
/*    */ 
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.fluid.FluidState;
/*    */ import net.minecraft.fluid.Fluids;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public enum EmptyBlockView
/*    */   implements BlockView {
/*    */   INSTANCE;
/*    */   
/*    */   @Nullable
/*    */   public BlockEntity getBlockEntity(BlockPos pos) {
/* 17 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState getBlockState(BlockPos pos) {
/* 22 */     return Blocks.AIR.getDefaultState();
/*    */   }
/*    */ 
/*    */   
/*    */   public FluidState getFluidState(BlockPos pos) {
/* 27 */     return Fluids.EMPTY.getDefaultState();
/*    */   }
/*    */ 
/*    */   
/*    */   public int getBottomY() {
/* 32 */     return 0;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getHeight() {
/* 37 */     return 0;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\EmptyBlockView.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */