/*    */ package net.minecraft.world;
/*    */ 
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.fluid.FluidState;
/*    */ import net.minecraft.fluid.Fluids;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.biome.ColorResolver;
/*    */ import net.minecraft.world.chunk.light.LightingProvider;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public enum EmptyBlockRenderView
/*    */   implements BlockRenderView {
/*    */   INSTANCE;
/*    */   
/*    */   public float getBrightness(Direction direction, boolean shaded) {
/* 19 */     return 1.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public LightingProvider getLightingProvider() {
/* 24 */     return LightingProvider.DEFAULT;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getColor(BlockPos pos, ColorResolver colorResolver) {
/* 29 */     return -1;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public BlockEntity getBlockEntity(BlockPos pos) {
/* 35 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public BlockState getBlockState(BlockPos pos) {
/* 40 */     return Blocks.AIR.getDefaultState();
/*    */   }
/*    */ 
/*    */   
/*    */   public FluidState getFluidState(BlockPos pos) {
/* 45 */     return Fluids.EMPTY.getDefaultState();
/*    */   }
/*    */ 
/*    */   
/*    */   public int getHeight() {
/* 50 */     return 0;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getBottomY() {
/* 55 */     return 0;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\EmptyBlockRenderView.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */