/*    */ package net.minecraft.screen;
/*    */ 
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.inventory.Inventory;
/*    */ import net.minecraft.item.ItemStack;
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
/*    */   null(ForgingScreenHandler forgingScreenHandler, Inventory inventory, int i, int j, int k) {
/* 62 */     super(inventory, i, j, k);
/*    */   }
/*    */   
/*    */   public boolean canInsert(ItemStack stack) {
/* 66 */     return false;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canTakeItems(PlayerEntity playerEntity) {
/* 71 */     return this.field_54951.canTakeOutput(playerEntity, hasStack());
/*    */   }
/*    */ 
/*    */   
/*    */   public void onTakeItem(PlayerEntity player, ItemStack stack) {
/* 76 */     this.field_54951.onTakeOutput(player, stack);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\ForgingScreenHandler$3.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */