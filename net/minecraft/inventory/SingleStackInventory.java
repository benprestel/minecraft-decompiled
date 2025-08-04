/*    */ package net.minecraft.inventory;
/*    */ 
/*    */ import net.minecraft.block.entity.BlockEntity;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.item.ItemStack;
/*    */ 
/*    */ 
/*    */ public interface SingleStackInventory
/*    */   extends Inventory
/*    */ {
/*    */   ItemStack getStack();
/*    */   
/*    */   default ItemStack decreaseStack(int count) {
/* 14 */     return getStack().split(count);
/*    */   }
/*    */   
/*    */   void setStack(ItemStack paramItemStack);
/*    */   
/*    */   default ItemStack emptyStack() {
/* 20 */     return decreaseStack(getMaxCountPerStack());
/*    */   }
/*    */ 
/*    */   
/*    */   default int size() {
/* 25 */     return 1;
/*    */   }
/*    */ 
/*    */   
/*    */   default boolean isEmpty() {
/* 30 */     return getStack().isEmpty();
/*    */   }
/*    */ 
/*    */   
/*    */   default void clear() {
/* 35 */     emptyStack();
/*    */   }
/*    */ 
/*    */   
/*    */   default ItemStack removeStack(int slot) {
/* 40 */     return removeStack(slot, getMaxCountPerStack());
/*    */   }
/*    */ 
/*    */   
/*    */   default ItemStack getStack(int slot) {
/* 45 */     return (slot == 0) ? getStack() : ItemStack.EMPTY;
/*    */   }
/*    */ 
/*    */   
/*    */   default ItemStack removeStack(int slot, int amount) {
/* 50 */     return (slot != 0) ? ItemStack.EMPTY : decreaseStack(amount);
/*    */   }
/*    */ 
/*    */   
/*    */   default void setStack(int slot, ItemStack stack) {
/* 55 */     if (slot == 0)
/* 56 */       setStack(stack); 
/*    */   }
/*    */   
/*    */   public static interface SingleStackBlockEntityInventory
/*    */     extends SingleStackInventory
/*    */   {
/*    */     BlockEntity asBlockEntity();
/*    */     
/*    */     default boolean canPlayerUse(PlayerEntity player) {
/* 65 */       return Inventory.canPlayerUse(asBlockEntity(), player);
/*    */     }
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\inventory\SingleStackInventory.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */