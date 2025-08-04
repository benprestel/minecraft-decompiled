/*    */ package net.minecraft.world.block;
/*    */ 
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.World;
/*    */ import net.minecraft.world.WorldAccess;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class SimpleNeighborUpdater
/*    */   implements NeighborUpdater {
/*    */   public SimpleNeighborUpdater(World world) {
/* 14 */     this.world = world;
/*    */   }
/*    */   private final World world;
/*    */   
/*    */   public void replaceWithStateForNeighborUpdate(Direction direction, BlockState neighborState, BlockPos pos, BlockPos neighborPos, int flags, int maxUpdateDepth) {
/* 19 */     NeighborUpdater.replaceWithStateForNeighborUpdate((WorldAccess)this.world, direction, pos, neighborPos, neighborState, flags, maxUpdateDepth - 1);
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateNeighbor(BlockPos pos, Block sourceBlock, @Nullable WireOrientation orientation) {
/* 24 */     BlockState blockState = this.world.getBlockState(pos);
/* 25 */     updateNeighbor(blockState, pos, sourceBlock, orientation, false);
/*    */   }
/*    */ 
/*    */   
/*    */   public void updateNeighbor(BlockState state, BlockPos pos, Block sourceBlock, @Nullable WireOrientation orientation, boolean notify) {
/* 30 */     NeighborUpdater.tryNeighborUpdate(this.world, state, pos, sourceBlock, orientation, notify);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\world\block\SimpleNeighborUpdater.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */