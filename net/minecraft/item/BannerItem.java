/*    */ package net.minecraft.item;
/*    */ 
/*    */ import net.minecraft.block.AbstractBannerBlock;
/*    */ import net.minecraft.block.Block;
/*    */ import net.minecraft.util.DyeColor;
/*    */ import net.minecraft.util.math.Direction;
/*    */ import org.apache.commons.lang3.Validate;
/*    */ 
/*    */ public class BannerItem extends VerticallyAttachableBlockItem {
/*    */   public BannerItem(Block bannerBlock, Block wallBannerBlock, Item.Settings settings) {
/* 11 */     super(bannerBlock, wallBannerBlock, Direction.DOWN, settings);
/* 12 */     Validate.isInstanceOf(AbstractBannerBlock.class, bannerBlock);
/* 13 */     Validate.isInstanceOf(AbstractBannerBlock.class, wallBannerBlock);
/*    */   }
/*    */   
/*    */   public DyeColor getColor() {
/* 17 */     return ((AbstractBannerBlock)getBlock()).getColor();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\BannerItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */