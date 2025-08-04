/*    */ package net.minecraft.screen;
/*    */ 
/*    */ import net.minecraft.inventory.Inventory;
/*    */ import net.minecraft.screen.slot.Slot;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   extends Slot
/*    */ {
/*    */   null(LecternScreenHandler lecternScreenHandler, Inventory inventory, int i, int j, int k) {
/* 29 */     super(inventory, i, j, k);
/*    */   }
/*    */   public void markDirty() {
/* 32 */     super.markDirty();
/* 33 */     this.field_17315.onContentChanged(this.inventory);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\LecternScreenHandler$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */