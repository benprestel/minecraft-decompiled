/*    */ package net.minecraft.recipe.display;
/*    */ 
/*    */ import net.minecraft.item.Item;
/*    */ import net.minecraft.item.ItemConvertible;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.registry.entry.RegistryEntry;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface FromStack<T>
/*    */   extends DisplayedItemFactory<T>
/*    */ {
/*    */   default T toDisplayed(RegistryEntry<Item> item) {
/* 15 */     return toDisplayed(new ItemStack(item));
/*    */   }
/*    */   
/*    */   default T toDisplayed(Item item) {
/* 19 */     return toDisplayed(new ItemStack((ItemConvertible)item));
/*    */   }
/*    */   
/*    */   T toDisplayed(ItemStack paramItemStack);
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\recipe\display\DisplayedItemFactory$FromStack.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */