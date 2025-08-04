/*    */ package net.minecraft.block.entity;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.TrappedChestBlock;
/*    */ import net.minecraft.state.property.Property;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.block.OrientationHelper;
/*    */ import net.minecraft.world.block.WireOrientation;
/*    */ 
/*    */ public class TrappedChestBlockEntity extends ChestBlockEntity {
/*    */   public TrappedChestBlockEntity(BlockPos blockPos, BlockState blockState) {
/* 14 */     super(BlockEntityType.TRAPPED_CHEST, blockPos, blockState);
/*    */   }
/*    */ 
/*    */   
/*    */   protected void onViewerCountUpdate(World world, BlockPos pos, BlockState state, int oldViewerCount, int newViewerCount) {
/* 19 */     super.onViewerCountUpdate(world, pos, state, oldViewerCount, newViewerCount);
/* 20 */     if (oldViewerCount != newViewerCount) {
/*    */       
/* 22 */       WireOrientation wireOrientation = OrientationHelper.getEmissionOrientation(world, ((Direction)state.get((Property)TrappedChestBlock.FACING)).getOpposite(), Direction.UP);
/*    */       
/* 24 */       Block block = state.getBlock();
/* 25 */       world.updateNeighborsAlways(pos, block, wireOrientation);
/* 26 */       world.updateNeighborsAlways(pos.down(), block, wireOrientation);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\block\entity\TrappedChestBlockEntity.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */