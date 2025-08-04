/*    */ package net.minecraft.item;
/*    */ 
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.DyeColor;
/*    */ 
/*    */ public class ShieldItem extends Item {
/*    */   public ShieldItem(Item.Settings settings) {
/*  9 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public Text getName(ItemStack stack) {
/* 14 */     DyeColor dyeColor = (DyeColor)stack.get(DataComponentTypes.BASE_COLOR);
/* 15 */     return (Text)((dyeColor != null) ? Text.translatable(this.translationKey + "." + this.translationKey) : super.getName(stack));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\ShieldItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */