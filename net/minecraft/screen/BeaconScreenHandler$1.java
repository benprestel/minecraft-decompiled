/*    */ package net.minecraft.screen;
/*    */ 
/*    */ import net.minecraft.inventory.SimpleInventory;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.registry.tag.ItemTags;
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
/*    */   null(BeaconScreenHandler beaconScreenHandler, int i) {
/*    */     super(i);
/*    */   }
/*    */   
/*    */   public boolean isValid(int slot, ItemStack stack) {
/* 29 */     return stack.isIn(ItemTags.BEACON_PAYMENT_ITEMS);
/*    */   }
/*    */ 
/*    */   
/*    */   public int getMaxCountPerStack() {
/* 34 */     return 1;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\BeaconScreenHandler$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */