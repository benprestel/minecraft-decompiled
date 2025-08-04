/*    */ package net.minecraft.screen.slot;
/*    */ 
/*    */ import net.minecraft.inventory.Inventory;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.screen.CrafterScreenHandler;
/*    */ 
/*    */ public class CrafterInputSlot extends Slot {
/*    */   private final CrafterScreenHandler crafterScreenHandler;
/*    */   
/*    */   public CrafterInputSlot(Inventory inventory, int index, int x, int y, CrafterScreenHandler crafterScreenHandler) {
/* 11 */     super(inventory, index, x, y);
/* 12 */     this.crafterScreenHandler = crafterScreenHandler;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canInsert(ItemStack stack) {
/* 17 */     return (!this.crafterScreenHandler.isSlotDisabled(this.id) && super.canInsert(stack));
/*    */   }
/*    */ 
/*    */   
/*    */   public void markDirty() {
/* 22 */     super.markDirty();
/* 23 */     this.crafterScreenHandler.onContentChanged(this.inventory);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\slot\CrafterInputSlot.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */