/*    */ package net.minecraft.screen.slot;
/*    */ 
/*    */ import net.minecraft.inventory.Inventory;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.item.Items;
/*    */ import net.minecraft.screen.AbstractFurnaceScreenHandler;
/*    */ 
/*    */ public class FurnaceFuelSlot extends Slot {
/*    */   private final AbstractFurnaceScreenHandler handler;
/*    */   
/*    */   public FurnaceFuelSlot(AbstractFurnaceScreenHandler handler, Inventory inventory, int index, int x, int y) {
/* 12 */     super(inventory, index, x, y);
/* 13 */     this.handler = handler;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canInsert(ItemStack stack) {
/* 18 */     return (this.handler.isFuel(stack) || isBucket(stack));
/*    */   }
/*    */ 
/*    */   
/*    */   public int getMaxItemCount(ItemStack stack) {
/* 23 */     return isBucket(stack) ? 1 : super.getMaxItemCount(stack);
/*    */   }
/*    */   
/*    */   public static boolean isBucket(ItemStack stack) {
/* 27 */     return stack.isOf(Items.BUCKET);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\slot\FurnaceFuelSlot.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */