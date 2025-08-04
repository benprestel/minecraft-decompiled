/*    */ package net.minecraft.item;
/*    */ 
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.block.BlockState;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class OperatorOnlyBlockItem extends BlockItem {
/*    */   public OperatorOnlyBlockItem(Block block, Item.Settings settings) {
/* 10 */     super(block, settings);
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   protected BlockState getPlacementState(ItemPlacementContext context) {
/* 16 */     PlayerEntity playerEntity = context.getPlayer();
/* 17 */     return (playerEntity == null || playerEntity.isCreativeLevelTwoOp()) ? super.getPlacementState(context) : null;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\OperatorOnlyBlockItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */