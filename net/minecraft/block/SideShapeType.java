/*    */ package net.minecraft.block;
/*    */ 
/*    */ import net.minecraft.util.function.BooleanBiFunction;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.util.shape.VoxelShape;
/*    */ import net.minecraft.util.shape.VoxelShapes;
/*    */ import net.minecraft.world.BlockView;
/*    */ 
/*    */ public enum SideShapeType
/*    */ {
/*    */   FULL {
/*    */     public boolean matches(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/* 14 */       return Block.isFaceFullSquare(state.getSidesShape(world, pos), direction);
/*    */     }
/*    */   },
/*    */   CENTER
/*    */   {
/*    */     private final VoxelShape squareCuboid = Block.createColumnShape(2.0D, 0.0D, 10.0D);
/*    */     
/*    */     public boolean matches(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/* 22 */       return !VoxelShapes.matchesAnywhere(state.getSidesShape(world, pos).getFace(direction), this.squareCuboid, BooleanBiFunction.ONLY_SECOND);
/*    */     }
/*    */   },
/*    */   RIGID
/*    */   {
/*    */     private final VoxelShape hollowSquareCuboid = VoxelShapes.combineAndSimplify(VoxelShapes.fullCube(), Block.createColumnShape(12.0D, 0.0D, 16.0D), BooleanBiFunction.ONLY_FIRST);
/*    */ 
/*    */ 
/*    */     
/*    */     public boolean matches(BlockState state, BlockView world, BlockPos pos, Direction direction) {
/* 32 */       return !VoxelShapes.matchesAnywhere(state.getSidesShape(world, pos).getFace(direction), this.hollowSquareCuboid, BooleanBiFunction.ONLY_SECOND);
/*    */     }
/*    */   };
/*    */   
/*    */   public abstract boolean matches(BlockState paramBlockState, BlockView paramBlockView, BlockPos paramBlockPos, Direction paramDirection);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\SideShapeType.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */