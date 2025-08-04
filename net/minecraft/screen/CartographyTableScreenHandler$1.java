/*    */ package net.minecraft.screen;
/*    */ 
/*    */ import net.minecraft.inventory.Inventory;
/*    */ import net.minecraft.inventory.SimpleInventory;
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
/*    */   extends SimpleInventory
/*    */ {
/*    */   null(CartographyTableScreenHandler cartographyTableScreenHandler, int i) {
/*    */     super(i);
/*    */   }
/*    */   
/*    */   public void markDirty() {
/* 32 */     this.field_17298.onContentChanged((Inventory)this);
/* 33 */     super.markDirty();
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\CartographyTableScreenHandler$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */