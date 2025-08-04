/*    */ package net.minecraft.screen;
/*    */ 
/*    */ import net.minecraft.entity.player.PlayerEntity;
/*    */ import net.minecraft.entity.player.PlayerInventory;
/*    */ import net.minecraft.inventory.Inventory;
/*    */ import net.minecraft.inventory.SimpleInventory;
/*    */ import net.minecraft.item.ItemStack;
/*    */ import net.minecraft.screen.slot.ShulkerBoxSlot;
/*    */ import net.minecraft.screen.slot.Slot;
/*    */ 
/*    */ public class ShulkerBoxScreenHandler extends ScreenHandler {
/*    */   private static final int INVENTORY_SIZE = 27;
/*    */   private final Inventory inventory;
/*    */   
/*    */   public ShulkerBoxScreenHandler(int syncId, PlayerInventory playerInventory) {
/* 16 */     this(syncId, playerInventory, (Inventory)new SimpleInventory(27));
/*    */   }
/*    */   
/*    */   public ShulkerBoxScreenHandler(int syncId, PlayerInventory playerInventory, Inventory inventory) {
/* 20 */     super(ScreenHandlerType.SHULKER_BOX, syncId);
/* 21 */     checkSize(inventory, 27);
/* 22 */     this.inventory = inventory;
/* 23 */     inventory.onOpen(playerInventory.player);
/* 24 */     int i = 3;
/* 25 */     int j = 9;
/*    */     
/* 27 */     for (int k = 0; k < 3; k++) {
/* 28 */       for (int l = 0; l < 9; l++) {
/* 29 */         addSlot((Slot)new ShulkerBoxSlot(inventory, l + k * 9, 8 + l * 18, 18 + k * 18));
/*    */       }
/*    */     } 
/*    */     
/* 33 */     addPlayerSlots((Inventory)playerInventory, 8, 84);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean canUse(PlayerEntity player) {
/* 38 */     return this.inventory.canPlayerUse(player);
/*    */   }
/*    */ 
/*    */   
/*    */   public ItemStack quickMove(PlayerEntity player, int slot) {
/* 43 */     ItemStack itemStack = ItemStack.EMPTY;
/* 44 */     Slot slot2 = (Slot)this.slots.get(slot);
/* 45 */     if (slot2 != null && slot2.hasStack()) {
/* 46 */       ItemStack itemStack2 = slot2.getStack();
/* 47 */       itemStack = itemStack2.copy();
/* 48 */       if (slot < this.inventory.size()) {
/* 49 */         if (!insertItem(itemStack2, this.inventory.size(), this.slots.size(), true)) {
/* 50 */           return ItemStack.EMPTY;
/*    */         }
/* 52 */       } else if (!insertItem(itemStack2, 0, this.inventory.size(), false)) {
/* 53 */         return ItemStack.EMPTY;
/*    */       } 
/*    */       
/* 56 */       if (itemStack2.isEmpty()) {
/* 57 */         slot2.setStack(ItemStack.EMPTY);
/*    */       } else {
/* 59 */         slot2.markDirty();
/*    */       } 
/*    */     } 
/*    */     
/* 63 */     return itemStack;
/*    */   }
/*    */ 
/*    */   
/*    */   public void onClosed(PlayerEntity player) {
/* 68 */     super.onClosed(player);
/* 69 */     this.inventory.onClose(player);
/*    */   }
/*    */ }


/* Location:              C:\Users\benja\source\repos\fabric-example-mod-1.21\.gradle\loom-cache\minecraftMaven\net\minecraft\minecraft-common-077c1ca8a6\1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2\minecraft-common-077c1ca8a6-1.21.8-net.fabricmc.yarn.1_21_8.1.21.8+build.1-v2.jar!\net\minecraft\screen\ShulkerBoxScreenHandler.class
 * Java compiler version: 21 (65.0)
 * JD-Core Version:       1.1.3
 */