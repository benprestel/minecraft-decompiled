/*    */ package net.minecraft.item;
/*    */ 
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.block.Blocks;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.world.World;
/*    */ 
/*    */ public class TallBlockItem extends BlockItem {
/*    */   public TallBlockItem(Block block, Item.Settings settings) {
/* 11 */     super(block, settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean place(ItemPlacementContext context, BlockState state) {
/* 16 */     World world = context.getWorld();
/* 17 */     BlockPos blockPos = context.getBlockPos().up();
/* 18 */     BlockState blockState = world.isWater(blockPos) ? Blocks.WATER.getDefaultState() : Blocks.AIR.getDefaultState();
/* 19 */     world.setBlockState(blockPos, blockState, 27);
/* 20 */     return super.place(context, state);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\TallBlockItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */