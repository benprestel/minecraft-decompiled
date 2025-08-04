/*    */ package net.minecraft.item;
/*    */ 
/*    */ import net.minecraft.component.DataComponentTypes;
/*    */ import net.minecraft.component.type.PotionContentsComponent;
/*    */ import net.minecraft.potion.Potions;
/*    */ import net.minecraft.text.Text;
/*    */ 
/*    */ public class TippedArrowItem extends ArrowItem {
/*    */   public TippedArrowItem(Item.Settings settings) {
/* 10 */     super(settings);
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack getDefaultStack() {
/* 15 */     ItemStack itemStack = super.getDefaultStack();
/* 16 */     itemStack.set(DataComponentTypes.POTION_CONTENTS, new PotionContentsComponent(Potions.POISON));
/* 17 */     return itemStack;
/*    */   }
/*    */ 
/*    */   
/*    */   public Text getName(ItemStack stack) {
/* 22 */     PotionContentsComponent potionContentsComponent = (PotionContentsComponent)stack.get(DataComponentTypes.POTION_CONTENTS);
/* 23 */     return (potionContentsComponent != null) ? potionContentsComponent.getName(this.translationKey + ".effect.") : super.getName(stack);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\TippedArrowItem.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */