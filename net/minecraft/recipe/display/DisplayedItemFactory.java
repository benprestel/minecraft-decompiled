/*    */ package net.minecraft.recipe.display;
/*    */ import java.util.List;
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ 
/*    */ public interface DisplayedItemFactory<T> {
/*    */   public static interface FromRemainder<T> extends DisplayedItemFactory<T> {
/*    */     T toDisplayed(T param1T, List<T> param1List);
/*    */   }
/*    */   
/*    */   public static interface FromStack<T> extends DisplayedItemFactory<T> {
/*    */     default T toDisplayed(RegistryEntry<Item> item) {
/* 15 */       return toDisplayed(new ItemStack(item));
/*    */     }
/*    */     
/*    */     default T toDisplayed(Item item) {
/* 19 */       return toDisplayed(new ItemStack((ItemConvertible)item));
/*    */     }
/*    */     
/*    */     T toDisplayed(ItemStack param1ItemStack);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\display\DisplayedItemFactory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */