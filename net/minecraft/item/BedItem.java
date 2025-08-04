/*    */ package net.minecraft.item;
/*    */ 
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ 
/*    */ public class BedItem extends BlockItem {
/*    */   public BedItem(Block block, Item.Settings settings) {
/*  8 */     super(block, settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean place(ItemPlacementContext context, BlockState state) {
/* 13 */     return context.getWorld().setBlockState(context.getBlockPos(), state, 26);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\BedItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */