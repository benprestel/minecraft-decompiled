/*    */ package net.minecraft.item;
/*    */ 
/*    */ import java.util.function.Consumer;
/*    */ import net.minecraft.component.type.TooltipDisplayComponent;
/*    */ import net.minecraft.item.tooltip.TooltipType;
/*    */ import net.minecraft.text.MutableText;
/*    */ import net.minecraft.text.Text;
/*    */ import net.minecraft.util.Formatting;
/*    */ 
/*    */ public class DiscFragmentItem extends Item {
/*    */   public DiscFragmentItem(Item.Settings settings) {
/* 12 */     super(settings);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void appendTooltip(ItemStack stack, Item.TooltipContext context, TooltipDisplayComponent displayComponent, Consumer<Text> textConsumer, TooltipType type) {
/* 19 */     textConsumer.accept(getDescription().formatted(Formatting.GRAY));
/*    */   }
/*    */   
/*    */   public MutableText getDescription() {
/* 23 */     return Text.translatable(this.translationKey + ".desc");
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\DiscFragmentItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */