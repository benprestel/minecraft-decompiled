/*    */ package net.minecraft.item;
/*    */ 
/*    */ import it.unimi.dsi.fastutil.Hash;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ 
/*    */ class null
/*    */   implements Hash.Strategy<ItemStack>
/*    */ {
/*    */   public int hashCode(@Nullable ItemStack itemStack) {
/* 11 */     return ItemStack.hashCode(itemStack);
/*    */   }
/*    */   
/*    */   public boolean equals(@Nullable ItemStack itemStack, @Nullable ItemStack itemStack2) {
/* 15 */     return (itemStack == itemStack2 || (itemStack != null && itemStack2 != null && itemStack.isEmpty() == itemStack2.isEmpty() && ItemStack.areItemsAndComponentsEqual(itemStack, itemStack2)));
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\item\ItemStackSet$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */