/*    */ package net.minecraft.item;
/*    */ 
/*    */ import net.minecraft.entity.EntityType;
/*    */ import net.minecraft.entity.decoration.AbstractDecorationEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.util.math.BlockPos;
/*    */ import net.minecraft.util.math.Direction;
/*    */ 
/*    */ public class ItemFrameItem extends DecorationItem {
/*    */   public ItemFrameItem(EntityType<? extends AbstractDecorationEntity> entityType, Item.Settings settings) {
/* 11 */     super(entityType, settings);
/*    */   }
/*    */ 
/*    */   
/*    */   protected boolean canPlaceOn(PlayerEntity player, Direction side, ItemStack stack, BlockPos pos) {
/* 16 */     return (!player.getWorld().isOutOfHeightLimit(pos) && player.canPlaceOn(pos, side, stack));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\ItemFrameItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */