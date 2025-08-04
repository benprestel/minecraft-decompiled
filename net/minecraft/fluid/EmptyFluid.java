/*    */ package net.minecraft.fluid;
/*    */ 
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.math.Vec3d;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.util.shape.VoxelShapes;
/*    */ import net.minecraft.world.BlockView;
/*    */ import net.minecraft.world.WorldView;
/*    */ 
/*    */ public class EmptyFluid
/*    */   extends Fluid {
/*    */   public Item getBucketItem() {
/* 18 */     return Items.AIR;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canBeReplacedWith(FluidState state, BlockView world, BlockPos pos, Fluid fluid, Direction direction) {
/* 23 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   public Vec3d getVelocity(BlockView world, BlockPos pos, FluidState state) {
/* 28 */     return Vec3d.ZERO;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getTickRate(WorldView world) {
/* 33 */     return 0;
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean isEmpty() {
/* 38 */     return true;
/*    */   }
/*    */ 
/*    */   
/*    */   protected float getBlastResistance() {
/* 43 */     return 0.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public float getHeight(FluidState state, BlockView world, BlockPos pos) {
/* 48 */     return 0.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   public float getHeight(FluidState state) {
/* 53 */     return 0.0F;
/*    */   }
/*    */ 
/*    */   
/*    */   protected BlockState toBlockState(FluidState state) {
/* 58 */     return Blocks.AIR.getDefaultState();
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean isStill(FluidState state) {
/* 63 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getLevel(FluidState state) {
/* 68 */     return 0;
/*    */   }
/*    */ 
/*    */   
/*    */   public VoxelShape getShape(FluidState state, BlockView world, BlockPos pos) {
/* 73 */     return VoxelShapes.empty();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\fluid\EmptyFluid.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */