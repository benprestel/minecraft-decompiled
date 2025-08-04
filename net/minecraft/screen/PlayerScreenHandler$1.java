/*    */ package net.minecraft.screen;
/*    */ 
/*    */ import net.minecraft.entity.EquipmentSlot;
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.inventory.Inventory;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.screen.slot.Slot;
/*    */ import net.minecraft.util.Identifier;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ class null
/*    */   extends Slot
/*    */ {
/*    */   null(PlayerScreenHandler playerScreenHandler, Inventory inventory, int i, int j, int k, PlayerEntity playerEntity) {
/* 68 */     super(inventory, i, j, k);
/*    */   }
/*    */   public void setStack(ItemStack stack, ItemStack previousStack) {
/* 71 */     this.field_39410.onEquipStack(EquipmentSlot.OFFHAND, previousStack, stack);
/* 72 */     super.setStack(stack, previousStack);
/*    */   }
/*    */ 
/*    */   
/*    */   public Identifier getBackgroundSprite() {
/* 77 */     return PlayerScreenHandler.EMPTY_OFF_HAND_SLOT_TEXTURE;
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\PlayerScreenHandler$1.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */