/*    */ package net.minecraft.screen.slot;
/*    */ 
/*    */ import net.minecraft.inventory.Inventory;
/*    */ import net.minecraft.item.ItemStack;
/*    */ 
/*    */ public class ShulkerBoxSlot extends Slot {
/*    */   public ShulkerBoxSlot(Inventory inventory, int i, int j, int k) {
/*  8 */     super(inventory, i, j, k);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canInsert(ItemStack stack) {
/* 13 */     return stack.getItem().canBeNested();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\slot\ShulkerBoxSlot.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */