/*    */ package net.minecraft.item;
/*    */ 
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.WallHangingSignBlock;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import net.minecraft.world.WorldView;
/*    */ 
/*    */ public class HangingSignItem extends SignItem {
/*    */   public HangingSignItem(Block hangingSign, Block wallHangingSign, Item.Settings settings) {
/* 12 */     super(settings, hangingSign, wallHangingSign, Direction.UP);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPlaceAt(WorldView world, BlockState state, BlockPos pos) {
/* 17 */     Block block = state.getBlock(); if (block instanceof WallHangingSignBlock) { WallHangingSignBlock wallHangingSignBlock = (WallHangingSignBlock)block; if (!wallHangingSignBlock.canAttachAt(state, world, pos))
/* 18 */         return false;  }
/* 19 */      return super.canPlaceAt(world, state, pos);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\HangingSignItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */